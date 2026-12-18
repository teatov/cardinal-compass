package xyz.teatov.cardinalcompass.neoforge.client;

import net.neoforged.bus.api.IEventBus;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

public class ModItemModelPropertiesNeoForge {

  public static final ModModelPropertyRegisterNeoForge COMPAT =
    new ModModelPropertyRegisterNeoForge();

  public static void initialize(IEventBus modEventBus) {
    COMPAT.register(
      modEventBus,
      ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME,
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
