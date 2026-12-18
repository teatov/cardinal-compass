package xyz.teatov.cardinalcompass.fabric.client;

import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

public class ModItemModelPropertiesFabric {

  public static final ModModelPropertyRegisterFabric MODEL_PROPERTY_COMPAT =
    new ModModelPropertyRegisterFabric();

  public static void initialize() {
    MODEL_PROPERTY_COMPAT.register(
      ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME,
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
