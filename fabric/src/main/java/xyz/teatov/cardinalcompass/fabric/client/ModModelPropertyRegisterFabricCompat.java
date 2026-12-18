package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.world.item.Item;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public interface ModModelPropertyRegisterFabricCompat {
  void register(String name, Item item, ModModelProperty property);
}
