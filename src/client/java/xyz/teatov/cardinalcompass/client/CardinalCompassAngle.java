package xyz.teatov.cardinalcompass.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class CardinalCompassAngle implements RangeSelectItemModelProperty {

  public static final MapCodec<CardinalCompassAngle> MAP_CODEC = MapCodec.unit(
    CardinalCompassAngle::new
  );

  private float rotation;
  private float turnSpeed;
  private long lastTick;

  @Override
  public float get(
    final ItemStack itemStack,
    final @Nullable ClientLevel level,
    final @Nullable ItemOwner owner,
    final int seed
  ) {
    if (owner == null) return 0.0F;

    float targetRotation = Mth.positiveModulo(
      0.5F - owner.getVisualRotationYInDegrees() / 360.0F,
      1.0F
    );

    Minecraft client = Minecraft.getInstance();
    if (client.level == null || owner.asLivingEntity() != client.player) {
      return targetRotation;
    }

    long tick = client.level.getGameTime();
    if (tick != lastTick) {
      lastTick = tick;
      float delta =
        Mth.positiveModulo(targetRotation - rotation + 0.5F, 1.0F) - 0.5F;
      turnSpeed = (turnSpeed + delta * 0.1F) * 0.8F;
      rotation = Mth.positiveModulo(rotation + turnSpeed, 1.0F);
    }

    return rotation;
  }

  public MapCodec<CardinalCompassAngle> type() {
    return MAP_CODEC;
  }
}
