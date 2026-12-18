package xyz.teatov.cardinalcompass.fabric;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

final class ModCreativeTabFabric implements ModCreativeTabFabricCompat {

  public void add(ResourceKey<CreativeModeTab> tab, Item item) {
    CreativeModeTabEvents.modifyOutputEvent(tab).register(entries ->
      entries.accept(item)
    );
  }
}
