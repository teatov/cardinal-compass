package xyz.teatov.cardinalcompass;

import net.minecraft.resources.ResourceLocation;

public final class ModId {

  public static ResourceLocation id(String path) {
    return ResourceLocation.fromNamespaceAndPath(CardinalCompass.MOD_ID, path);
  }
}
