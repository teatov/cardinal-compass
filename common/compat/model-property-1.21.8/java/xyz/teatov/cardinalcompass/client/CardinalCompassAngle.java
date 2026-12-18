package xyz.teatov.cardinalcompass.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class CardinalCompassAngle implements RangeSelectItemModelProperty {

  public static final MapCodec<CardinalCompassAngle> MAP_CODEC = MapCodec.unit(
    CardinalCompassAngle::new
  );

  private final CardinalCompassAngleState state =
    new CardinalCompassAngleState();

  @Override
  public float get(
    final ItemStack itemStack,
    final @Nullable ClientLevel level,
    @Nullable LivingEntity livingEntity,
    final int seed
  ) {
    return state.get(
      level,
      livingEntity != null ? livingEntity : itemStack.getEntityRepresentation(),
      null
    );
  }

  public MapCodec<CardinalCompassAngle> type() {
    return MAP_CODEC;
  }
}
