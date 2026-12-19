#!/usr/bin/env python3
"""Upload the jars from build/libs to Modrinth,
one version per (platform, Minecraft version).

Targets come from versions.json, mod_id/mod_name/mod_version
from gradle.properties, everything else from modrinth.json.
MODRINTH_TOKEN comes from the environment or .env.

  ./modrinth.py
  ./modrinth.py --only neoforge-1.20.1 fabric-26.4
  ./modrinth.py --exclude fabric-1.20.1
"""

import argparse
import json
import os
import sys
import time
from pathlib import Path
from typing import NoReturn, cast

import requests

ROOT = Path(__file__).resolve().parent
API = "https://api.modrinth.com/v2"
ENVIRONMENTS = {
    "both": "client_and_server",
    "client": "client_only",
    "server": "server_only",
}

JsonObj = dict[str, object]


class Failure(Exception):
    pass


def fail(message: str) -> NoReturn:
    raise Failure(message)


def obj(value: object) -> JsonObj:
    if not isinstance(value, dict):
        fail(f"expected a JSON object, got {value!r}")
    return cast(JsonObj, value)


def items(value: object) -> list[object]:
    if not isinstance(value, list):
        fail(f"expected a JSON array, got {value!r}")
    return cast(list[object], value)


def text(value: object) -> str:
    if not isinstance(value, str):
        fail(f"expected a string, got {value!r}")
    return value


def load_json(path: Path) -> object:
    return cast(object, json.loads(path.read_text(encoding="utf-8")))


def read_pairs(path: Path) -> dict[str, str]:
    pairs: dict[str, str] = {}
    if path.is_file():
        for raw in path.read_text(encoding="utf-8").splitlines():
            line = raw.strip().removeprefix("export ")
            if line and not line.startswith("#") and "=" in line:
                key, value = line.split("=", 1)
                pairs[key.strip()] = value.strip().strip("\"'")
    return pairs


def per_platform(cfg: JsonObj, key: str, platform: str) -> list[object]:
    raw = cfg.get(key)
    if isinstance(raw, dict):
        raw = cast(JsonObj, raw).get(platform)
    return items(raw) if raw else []


def main() -> None:
    parser = argparse.ArgumentParser(
        description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter
    )
    _ = parser.add_argument("--only", nargs="+", default=[], metavar="TARGET")
    _ = parser.add_argument("--skip", nargs="+", default=[], metavar="TARGET")
    args = parser.parse_args()
    only = cast(list[str], args.only)
    skip = cast(list[str], args.skip)

    versions = obj(load_json(ROOT / "versions.json"))
    config = obj(load_json(ROOT / "modrinth.json"))
    props = read_pairs(ROOT / "gradle.properties")
    mod_id, mod_name, mod_version = (
        props["mod_id"],
        props["mod_name"],
        props["mod_version"],
    )
    token = os.environ.get("MODRINTH_TOKEN") or read_pairs(ROOT / ".env").get(
        "MODRINTH_TOKEN"
    )
    if not token:
        fail("set MODRINTH_TOKEN in the environment or in .env")

    session = requests.Session()
    session.headers.update(
        {"Authorization": token, "User-Agent": f"{mod_id}-release-script/1.0"}
    )

    def get(path: str) -> requests.Response:
        return session.get(API + path, timeout=60)

    def project_id(slug: str) -> str:
        response = get(f"/project/{slug}")
        if response.status_code == 404:
            fail(f"project '{slug}' not found")
        response.raise_for_status()
        return text(obj(cast(object, response.json())).get("id"))

    def version_id(slug: str, number: str) -> str | None:
        response = get(f"/project/{slug}/version/{number}")
        if response.status_code == 404:
            return None
        response.raise_for_status()
        return text(obj(cast(object, response.json())).get("id"))

    slug = text(config["project"])
    pid = project_id(slug)
    response = get(f"/project/{pid}/version")
    response.raise_for_status()
    existing = {
        text(obj(v).get("version_number")) for v in items(cast(object, response.json()))
    }

    def key(mc: str) -> list[int]:
        return [int(part) if part.isdigit() else 0 for part in mc.split(".")]

    targets = [
        (platform, mc)
        for mc in sorted(versions, key=key)
        if "compat" in obj(versions[mc])
        for platform in map(text, items(obj(versions[mc]).get("platforms", [])))
    ]
    names = {f"{p}-{mc}" for p, mc in targets}
    for name in only + skip:
        if name not in names:
            fail(f"unknown target '{name}'. Targets: {', '.join(sorted(names))}")

    def upload(platform: str, mc: str) -> bool:
        target = f"{platform}-{mc}"

        cfg = {k: v for k, v in config.items() if k != "overrides"}
        overrides = obj(config.get("overrides", {}))
        for override in (platform, mc, target):
            cfg.update(obj(overrides.get(override, {})))

        variables = {
            "mod_name": mod_name,
            "mod_version": mod_version,
            "platform": platform,
            "platform_label": {"fabric": "Fabric", "neoforge": "NeoForge"}.get(
                platform, platform
            ),
            "mc": mc,
        }
        version_number = text(
            cfg.get("version_number_template", "{mod_version}+{platform}-{mc}")
        ).format(**variables)
        if version_number in existing:
            print(f"[skip] {target}: {version_number} already exists")
            return False
        jar = ROOT / "build" / "libs" / f"{mod_id}-{platform}-{mc}-{mod_version}.jar"
        if not jar.is_file():
            print(f"[skip] {target}: {jar} not found")
            return False

        dependencies: list[JsonObj] = []
        for dep in map(obj, per_platform(cfg, "dependencies", platform)):
            dep_slug = text(dep["project"])
            pinned = None
            if "version_from" in dep:
                number = text(obj(versions[mc]).get(text(dep["version_from"])))
                pinned = version_id(dep_slug, number) or version_id(
                    dep_slug, f"{number}+{mc}"
                )
                if pinned is None:
                    print(
                        f"  warning: {dep_slug} {number} not found, not pinning a version"
                    )
            dependencies.append(
                {
                    "project_id": project_id(dep_slug),
                    "version_id": pinned,
                    "dependency_type": text(dep.get("type", "required")),
                }
            )

        environment = text(cfg["environment"])
        data: JsonObj = {
            "project_id": pid,
            "name": text(
                cfg.get(
                    "name_template", "{mod_name} {mod_version} ({platform_label} {mc})"
                )
            ).format(**variables),
            "version_number": version_number,
            "changelog": text(cfg.get("changelog", "")),
            "dependencies": dependencies,
            "game_versions": [mc],
            "version_type": text(cfg.get("version_type", "release")),
            "loaders": list(map(text, per_platform(cfg, "loaders", platform)))
            or [platform],
            "environment": ENVIRONMENTS.get(environment, environment),
            "featured": bool(cfg.get("featured", False)),
            "file_parts": ["file0"],
            "primary_file": "file0",
        }

        print(f"[upload] {target}: {version_number}")
        with jar.open("rb") as handle:
            response = session.post(
                API + "/version",
                files={
                    "data": (None, json.dumps(data), "application/json"),
                    "file0": (jar.name, handle, "application/java-archive"),
                },
                timeout=300,
            )
        if not response.ok:
            fail(f"HTTP {response.status_code}: {response.text}")
        created = obj(cast(object, response.json())).get("id")
        print(f"  ok: https://modrinth.com/mod/{slug}/version/{created}")
        return True

    uploaded: list[str] = []
    skipped: list[str] = []
    failed: list[str] = []
    for platform, mc in targets:
        target = f"{platform}-{mc}"
        if (only and target not in only) or target in skip:
            continue
        try:
            if upload(platform, mc):
                uploaded.append(target)
                time.sleep(1)
            else:
                skipped.append(target)
        except (Failure, requests.RequestException, KeyError) as error:
            reason = (
                f"missing key {error}" if isinstance(error, KeyError) else str(error)
            )
            print(f"  FAILED: {reason}")
            failed.append(f"{target} ({reason})")

    print(f"\nuploaded {len(uploaded)}, skipped {len(skipped)}, failed {len(failed)}")
    for entry in failed:
        print(f"  failed: {entry}")
    if failed:
        sys.exit(1)


if __name__ == "__main__":
    try:
        main()
    except Failure as error:
        sys.exit(f"error: {error}")
