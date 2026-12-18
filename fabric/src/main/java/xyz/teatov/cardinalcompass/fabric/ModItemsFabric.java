package xyz.teatov.cardinalcompass.fabric;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import xyz.teatov.cardinalcompass.ModItemIds;
import xyz.teatov.cardinalcompass.ModItemPropertiesFabric;
import xyz.teatov.cardinalcompass.ModItems;

public class ModItemsFabric {

  public static final ModCreativeTabFabric CREATIVE_TAB_COMPAT =
    new ModCreativeTabFabric();

  public static final Item CARDINAL_COMPASS = register(
    ModItemIds.CARDINAL_COMPASS,
    Item::new,
    new Item.Properties()
  );

  public static void initialize() {
    CREATIVE_TAB_COMPAT.add(
      ModItems.CARDINAL_COMPASS_CREATIVE_TAB,
      CARDINAL_COMPASS
    );
  }

  public static Item register(
    ResourceKey<Item> itemKey,
    Function<Item.Properties, Item> itemFactory,
    Item.Properties settings
  ) {
    Item item = itemFactory.apply(
      ModItemPropertiesFabric.withId(settings, itemKey)
    );
    Registry.register(BuiltInRegistries.ITEM, itemKey, item);
    return item;
  }
}
