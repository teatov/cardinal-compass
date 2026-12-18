package xyz.teatov.cardinalcompass.neoforge.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLEnvironment;

public final class ModClientEntryNeoForge {

  public static void initialize(IEventBus modEventBus) {
    if (FMLEnvironment.dist == Dist.CLIENT) {
      ModItemModelPropertiesNeoForge.initialize(modEventBus);
    }
  }
}
