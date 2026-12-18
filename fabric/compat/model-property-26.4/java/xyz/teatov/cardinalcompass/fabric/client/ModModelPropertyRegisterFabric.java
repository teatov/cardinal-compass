package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.world.item.Item;
import xyz.teatov.cardinalcompass.ModId;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public class ModModelPropertyRegisterFabric
  implements ModModelPropertyRegisterFabricCompat
{

  @Override
  public void register(String name, Item item, ModModelProperty property) {
    Registry.register(
      BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
      ModId.id(name),
      property.type()
    );
  }
}
