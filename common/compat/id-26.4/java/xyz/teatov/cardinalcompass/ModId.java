package xyz.teatov.cardinalcompass;

import net.minecraft.resources.Identifier;

public final class ModId {

  public static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(CardinalCompass.MOD_ID, path);
  }
}
