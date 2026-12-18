package xyz.teatov.cardinalcompass.neoforge.client;

import java.util.function.Supplier;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import xyz.teatov.cardinalcompass.ModId;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public class ModModelPropertyRegisterNeoForge
  implements ModModelPropertyRegisterNeoForgeCompat
{

  @Override
  public void register(
    IEventBus modEventBus,
    String name,
    Supplier<? extends Item> item,
    ModModelProperty modelProperty
  ) {
    modEventBus.addListener((FMLClientSetupEvent event) ->
      event.enqueueWork(() ->
        ItemProperties.register(item.get(), ModId.id(name), modelProperty)
      )
    );
  }
}
