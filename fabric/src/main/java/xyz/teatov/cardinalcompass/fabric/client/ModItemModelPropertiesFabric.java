package xyz.teatov.cardinalcompass.fabric.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;

public class ModItemModelPropertiesFabric {

  public static void initialize() {
    register("compass_cardinal", CardinalCompassAngle.MAP_CODEC);
  }

  public static <T extends RangeSelectItemModelProperty> void register(
    String name,
    MapCodec<T> codec
  ) {
    Registry.register(
      BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
      CardinalCompass.id(name),
      codec
    );
  }
}
