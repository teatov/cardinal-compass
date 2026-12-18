package xyz.teatov.cardinalcompass.neoforge.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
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
    DeferredRegister<
      MapCodec<? extends RangeSelectItemModelProperty>
    > register = DeferredRegister.create(
      ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
      CardinalCompass.MOD_ID
    );
    register.register(name, () -> codec);
    register.register(modEventBus);
  }

  private void registerProperties(
    RegisterRangeSelectItemModelPropertyEvent event
  ) {
    event.register(
      IdCompat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
      CardinalCompassAngle.MAP_CODEC
    );
  }
}
