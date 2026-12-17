package xyz.teatov.cardinalcompass.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

@Mod(value = CardinalCompass.MOD_ID, dist = Dist.CLIENT)
public class CardinalCompassClientNeoForge {

  public CardinalCompassClientNeoForge(IEventBus modEventBus) {
    modEventBus.addListener(this::registerProperties);
  }

  private void registerProperties(
    RegisterRangeSelectItemModelPropertyEvent event
  ) {
    event.register(
      Compat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
