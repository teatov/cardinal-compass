package xyz.teatov.cardinalcompass.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import xyz.teatov.cardinalcompass.CardinalCompass;

@Mod(value = CardinalCompass.MOD_ID, dist = Dist.CLIENT)
public class CardinalCompassClientNeoForge {

  public CardinalCompassClientNeoForge(IEventBus modEventBus) {
    ModItemModelPropertiesNeoForge.initialize(modEventBus);
  }
}
