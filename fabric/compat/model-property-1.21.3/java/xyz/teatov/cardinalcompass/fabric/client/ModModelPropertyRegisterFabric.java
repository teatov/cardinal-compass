package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.Item;
import xyz.teatov.cardinalcompass.ModId;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public class ModModelPropertyRegisterFabric
  implements ModModelPropertyRegisterFabricCompat
{

  @Override
  public void register(String name, Item item, ModModelProperty property) {
    ItemProperties.register(item, ModId.id(name), property);
  }
}
