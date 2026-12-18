package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.world.item.Item;
import xyz.teatov.cardinalcompass.ModId;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public class ModModelPropertyRegisterFabric
  implements ModModelPropertyRegisterFabricCompat
{

  @Override
  public void register(String name, Item item, ModModelProperty property) {
    RangeSelectItemModelProperties.ID_MAPPER.put(
      ModId.id(name),
      property.type()
    );
  }
}
