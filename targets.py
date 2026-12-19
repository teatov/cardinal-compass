#!/usr/bin/env python3
"""Combine versions with no compat differences
from versions.json into targets.json.

  ./targets.py
"""

import hashlib
import json
from pathlib import Path
from typing import cast

ROOT = Path(__file__).resolve().parent
SOURCE = ROOT / "versions.json"
OUTPUT = ROOT / "targets.json"

JsonObj = dict[str, object]


def strings(value: object) -> list[str]:
    if not isinstance(value, list):
        return []
    return [item for item in cast(list[object], value) if isinstance(item, str)]


def version_key(mc: str) -> list[int]:
    return [int(part) for part in mc.split(".")]


def java_for(mc: str) -> int:
    if mc in ("1.20", "1.20.1", "1.20.2", "1.20.3", "1.20.4"):
        return 17
    return 21 if mc.startswith("1.") else 25


def source_hash(raw: str) -> str:
    return hashlib.sha256(raw.replace("\r\n", "\n").encode("utf-8")).hexdigest()


def combine(versions: dict[str, JsonObj]) -> list[JsonObj]:
    targets: list[JsonObj] = []
    open_groups: dict[str, tuple[JsonObj, tuple[object, ...]]] = {}
    for mc in sorted(versions, key=version_key):
        props = versions[mc]
        if props.get("ignore"):
            open_groups.clear()
            continue
        platforms = strings(props.get("platforms"))
        for platform in list(open_groups):
            if platform not in platforms:
                del open_groups[platform]
        for platform in platforms:
            platform_compat = sorted(strings(props.get(f"{platform}_compat")))
            has_pack = any(name.startswith("pack-") for name in platform_compat)
            key = (
                tuple(sorted(strings(props.get("compat")))),
                tuple(platform_compat),
                props.get("pack_format") if has_pack else None,
                java_for(mc),
            )
            group = open_groups.get(platform)
            if group is not None and group[1] == key:
                cast(list[str], group[0]["versions"]).append(mc)
                continue
            target: JsonObj = {
                "name": f"{platform}-{mc}",
                "platform": platform,
                "versions": [mc],
            }
            open_groups[platform] = (target, key)
            targets.append(target)
    for target in targets:
        found = cast(list[str], target["versions"])
        target["mc"] = found[0]
        target["java"] = java_for(found[0])
        target["label"] = found[0] if len(found) == 1 else f"{found[0]}-{found[-1]}"
    return targets


def main() -> None:
    raw = SOURCE.read_text(encoding="utf-8")
    parsed = cast(dict[str, JsonObj], json.loads(raw))
    targets = combine(parsed)
    output = {"source_sha256": source_hash(raw), "targets": targets}
    _ = OUTPUT.write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
    print(f"{len(parsed)} versions -> {len(targets)} targets in {OUTPUT.name}")


if __name__ == "__main__":
    main()
