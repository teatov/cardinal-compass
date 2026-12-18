package xyz.teatov.cardinalcompass.neoforge.client;

import net.minecraftforge.eventbus.api.IEventBus;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;
import xyz.teatov.cardinalcompass.neoforge.CardinalCompassNeoForge;

public class ModItemModelPropertiesNeoForge {

  public static final ModModelPropertyRegisterNeoForge MODEL_PROPERTY_COMPAT =
    new ModModelPropertyRegisterNeoForge();

  public static void initialize(IEventBus modEventBus) {
    MODEL_PROPERTY_COMPAT.register(
      modEventBus,
      ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME,
      CardinalCompassNeoForge.CARDINAL_COMPASS,
      new CardinalCompassAngle()
    );
  }
}
