package xyz.teatov.cardinalcompass.neoforge.client;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;
import xyz.teatov.cardinalcompass.neoforge.CardinalCompassLegacyNeoForge;

@Mod.EventBusSubscriber(
  modid = CardinalCompass.MOD_ID,
  bus = Mod.EventBusSubscriber.Bus.MOD,
  value = Dist.CLIENT
)
public class CardinalCompassClientLegacyNeoForge {

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() ->
      ItemProperties.register(
        CardinalCompassLegacyNeoForge.CARDINAL_COMPASS.get(),
        Compat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
        new CardinalCompassAngle()
      )
    );
  }
}
