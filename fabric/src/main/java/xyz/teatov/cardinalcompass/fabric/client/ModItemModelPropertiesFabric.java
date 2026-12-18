package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

public class ModItemModelPropertiesFabric {

  public static final ModModelPropertyRegisterFabric COMPAT =
    new ModModelPropertyRegisterFabric();

  public static void initialize() {
    COMPAT.register(
      ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME,
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
