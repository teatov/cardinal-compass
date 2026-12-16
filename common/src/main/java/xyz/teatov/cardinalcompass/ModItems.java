package xyz.teatov.cardinalcompass;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {

  public static final Item CARDINAL_COMPASS = register(
    ModItemIds.CARDINAL_COMPASS,
    Item::new,
    new Item.Properties()
  );

  public static void initialize() {}

  public static Item register(
    ResourceKey<Item> itemKey,
    Function<Item.Properties, Item> itemFactory,
    Item.Properties settings
  ) {
    Item item = itemFactory.apply(settings.setId(itemKey));
    Registry.register(BuiltInRegistries.ITEM, itemKey, item);
    return item;
  }
}
