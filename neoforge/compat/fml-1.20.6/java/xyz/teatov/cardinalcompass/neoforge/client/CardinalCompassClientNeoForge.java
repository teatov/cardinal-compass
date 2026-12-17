package xyz.teatov.cardinalcompass.neoforge.client;

import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;
import xyz.teatov.cardinalcompass.neoforge.CardinalCompassNeoForge;

@EventBusSubscriber(
  modid = CardinalCompass.MOD_ID,
  bus = EventBusSubscriber.Bus.MOD,
  value = Dist.CLIENT
)
public class CardinalCompassClientNeoForge {

  @SubscribeEvent
  public static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() ->
      ItemProperties.register(
        CardinalCompassNeoForge.CARDINAL_COMPASS.get(),
        Compat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
        new CardinalCompassAngle()
      )
    );
  }
}
