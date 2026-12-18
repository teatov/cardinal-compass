package xyz.teatov.cardinalcompass;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItemPropertiesFabric {

  public static Item.Properties withId(
    Item.Properties settings,
    ResourceKey<Item> key
  ) {
    return settings.setId(key);
  }
}
