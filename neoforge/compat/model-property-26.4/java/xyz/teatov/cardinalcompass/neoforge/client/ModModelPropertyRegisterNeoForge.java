package xyz.teatov.cardinalcompass.neoforge.client;

import com.mojang.serialization.MapCodec;
import java.util.function.Supplier;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import xyz.teatov.cardinalcompass.CardinalCompass;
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
    DeferredRegister<
      MapCodec<? extends RangeSelectItemModelProperty>
    > register = DeferredRegister.create(
      ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
      CardinalCompass.MOD_ID
    );
    register.register(name, modelProperty::type);
    register.register(modEventBus);
  }
}
