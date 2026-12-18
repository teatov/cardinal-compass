package xyz.teatov.cardinalcompass.fabric.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import xyz.teatov.cardinalcompass.CardinalCompass;

public class ModModelPropertyRegisterFabric
  implements ModModelPropertyRegisterFabricCompat
{

  public <T extends RangeSelectItemModelProperty> void register(
    String name,
    MapCodec<T> codec
  ) {
    RangeSelectItemModelProperties.ID_MAPPER.put(
      CardinalCompass.id(name),
      codec
    );
  }
}
