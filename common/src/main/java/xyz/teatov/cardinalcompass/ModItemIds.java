package xyz.teatov.cardinalcompass;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

  public static final String CARDINAL_COMPASS_NAME = "cardinal_compass";
  public static final ResourceKey<Item> CARDINAL_COMPASS = create(
    CARDINAL_COMPASS_NAME
  );

  public static ResourceKey<Item> create(String name) {
    return ResourceKey.create(Registries.ITEM, CardinalCompass.id(name));
  }
}
