package xyz.teatov.cardinalcompass.neoforge.client;

import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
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
    modEventBus.addListener((RegisterRangeSelectItemModelPropertyEvent event) ->
      event.register(ModId.id(name), modelProperty.type())
    );
  }
}
