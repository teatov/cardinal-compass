package xyz.teatov.cardinalcompass.neoforge.client;

import java.util.function.Supplier;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import xyz.teatov.cardinalcompass.ModId;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public class ModModelPropertyRegisterNeoForge {

  public void register(
    IEventBus modEventBus,
    String name,
    Supplier<? extends Item> item,
    ModModelProperty property
  ) {
    modEventBus.addListener((FMLClientSetupEvent event) ->
      event.enqueueWork(() ->
        ItemProperties.register(item.get(), ModId.id(name), property)
      )
    );
  }
}
