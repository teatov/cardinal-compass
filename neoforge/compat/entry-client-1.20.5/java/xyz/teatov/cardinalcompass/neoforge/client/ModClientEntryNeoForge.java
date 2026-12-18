package xyz.teatov.cardinalcompass.neoforge.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;

public final class ModClientEntryNeoForge {

  public static void initialize(IEventBus modEventBus) {
    if (FMLEnvironment.dist == Dist.CLIENT) {
      ModItemModelPropertiesNeoForge.initialize(modEventBus);
    }
  }
}
