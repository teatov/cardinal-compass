package xyz.teatov.cardinalcompass.fabric;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import xyz.teatov.cardinalcompass.ModItems;

public class ModItemsFabric {

  public static void initialize() {
    ModItems.initialize();
    CreativeModeTabEvents.modifyOutputEvent(
      CreativeModeTabs.TOOLS_AND_UTILITIES
    ).register(creativeTab -> creativeTab.accept(ModItems.CARDINAL_COMPASS));
  }
}
