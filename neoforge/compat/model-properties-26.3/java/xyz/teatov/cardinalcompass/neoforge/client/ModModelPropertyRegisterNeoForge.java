package xyz.teatov.cardinalcompass.neoforge.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterRangeSelectItemModelPropertyEvent;
import xyz.teatov.cardinalcompass.CardinalCompass;

public class ModModelPropertyRegisterNeoForge
  implements ModModelPropertyRegisterNeoForgeCompat
{

  @Override
  public void register(
    IEventBus modEventBus,
    String name,
    MapCodec<? extends RangeSelectItemModelProperty> codec
  ) {
    modEventBus.addListener((RegisterRangeSelectItemModelPropertyEvent event) ->
      event.register(CardinalCompass.id(name), codec)
    );
  }
}
