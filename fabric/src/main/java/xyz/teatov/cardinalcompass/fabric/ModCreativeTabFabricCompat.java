package xyz.teatov.cardinalcompass.fabric;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

public interface ModCreativeTabFabricCompat {
  public void add(ResourceKey<CreativeModeTab> tab, Item item);
}
