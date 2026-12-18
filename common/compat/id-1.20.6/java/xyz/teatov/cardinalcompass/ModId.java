package xyz.teatov.cardinalcompass;

import net.minecraft.resources.ResourceLocation;

public final class ModId {

  public static ResourceLocation id(String path) {
    return new ResourceLocation(CardinalCompass.MOD_ID, path);
  }
}
