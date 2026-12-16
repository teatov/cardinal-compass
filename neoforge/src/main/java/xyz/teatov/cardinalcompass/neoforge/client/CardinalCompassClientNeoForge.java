package xyz.teatov.cardinalcompass.neoforge;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

@Mod(value = CardinalCompass.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = CardinalCompass.MOD_ID, value = Dist.CLIENT)
public class CardinalCompassClientNeoForge {

  public static final DeferredRegister<
    MapCodec<? extends RangeSelectItemModelProperty>
  > RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES = DeferredRegister.create(
    ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
    CardinalCompass.MOD_ID
  );

  public static final DeferredHolder<
    MapCodec<? extends RangeSelectItemModelProperty>,
    MapCodec<CardinalCompassAngle>
  > POTION_FLASK_DOSAGE = RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES.register(
    ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME,
    () -> CardinalCompassAngle.MAP_CODEC
  );

  public CardinalCompassClientNeoForge(
    IEventBus modEventBus,
    ModContainer modContainer
  ) {
    RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPES.register(modEventBus);
  }
}
