package xyz.teatov.cardinalcompass.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import xyz.teatov.cardinalcompass.CardinalCompass;

public class ModItemModelProperties {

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
