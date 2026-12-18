package xyz.teatov.cardinalcompass.neoforge.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.neoforged.bus.api.IEventBus;

public interface ModModelPropertyRegisterNeoForgeCompat {
  void register(
    IEventBus modEventBus,
    String name,
    MapCodec<? extends RangeSelectItemModelProperty> codec
  );
}
