package xyz.teatov.cardinalcompass;

import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public final class Compat {

  public static ResourceLocation id(String path) {
    return new ResourceLocation(CardinalCompass.MOD_ID, path);
  }

  public static Item.Properties itemProperties(ResourceKey<Item> key) {
    return new Item.Properties();
  }
}
