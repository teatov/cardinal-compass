package xyz.teatov.cardinalcompass.neoforge.client;

import java.util.function.Supplier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import xyz.teatov.cardinalcompass.client.ModModelProperty;

public interface ModModelPropertyRegisterNeoForgeCompat {
  void register(
    IEventBus modEventBus,
    String name,
    Supplier<? extends Item> item,
    ModModelProperty modelProperty
  );
}
