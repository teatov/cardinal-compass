package xyz.teatov.cardinalcompass;

import java.util.function.Function;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {

  public static final Item CARDINAL_COMPASS = register(
    ModItemIds.CARDINAL_COMPASS,
    Item::new,
    new Item.Properties()
  );

  public static void initialize() {
    CreativeModeTabEvents.modifyOutputEvent(
      CreativeModeTabs.TOOLS_AND_UTILITIES
    ).register(creativeTab -> creativeTab.accept(ModItems.CARDINAL_COMPASS));
  }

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
