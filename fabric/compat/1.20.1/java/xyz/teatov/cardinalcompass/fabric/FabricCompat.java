package xyz.teatov.cardinalcompass.fabric;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

final class FabricCompat {

  static void addToCreativeTab(ResourceKey<CreativeModeTab> tab, Item item) {
    ItemGroupEvents.modifyEntriesEvent(tab).register(entries ->
      entries.accept(item)
    );
  }
}
