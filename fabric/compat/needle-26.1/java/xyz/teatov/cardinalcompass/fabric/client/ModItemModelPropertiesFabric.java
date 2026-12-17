package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

public class ModItemModelPropertiesFabric {

  public static void initialize() {
    RangeSelectItemModelProperties.ID_MAPPER.put(
      Compat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
