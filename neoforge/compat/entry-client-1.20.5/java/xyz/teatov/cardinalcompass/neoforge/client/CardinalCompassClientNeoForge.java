package xyz.teatov.cardinalcompass.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import xyz.teatov.cardinalcompass.CardinalCompass;

@Mod(CardinalCompass.MOD_ID)
public class CardinalCompassClientNeoForge {

  public CardinalCompassClientNeoForge(IEventBus modEventBus) {
    if (FMLEnvironment.dist == Dist.CLIENT) {
      ModItemModelPropertiesNeoForge.initialize(modEventBus);
    }
  }
}
