package xyz.teatov.cardinalcompass;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class Compat {

  public static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(CardinalCompass.MOD_ID, path);
  }

  public static Item.Properties itemProperties(ResourceKey<Item> key) {
    return new Item.Properties().setId(key);
  }
}
