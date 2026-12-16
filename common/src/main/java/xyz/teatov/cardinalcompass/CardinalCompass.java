package xyz.teatov.cardinalcompass;

import net.minecraft.resources.Identifier;

public final class CardinalCompass {

  public static final String MOD_ID = "cardinalcompass";

  public static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }
}
