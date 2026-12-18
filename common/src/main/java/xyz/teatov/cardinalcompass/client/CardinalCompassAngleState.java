package xyz.teatov.cardinalcompass.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public final class CardinalCompassAngleState {

  private float rotation;
  private float turnSpeed;
  private long lastTick;

  public float get(
    final @Nullable ClientLevel level,
    final @Nullable Entity owner,
    @Nullable Float visualRotationY
  ) {
    if (owner == null && visualRotationY == null) return 0.0F;
    if (owner != null && visualRotationY == null) {
      visualRotationY = owner.getVisualRotationYInDegrees();
    }

    float target = Mth.positiveModulo(0.5F - visualRotationY / 360.0F, 1.0F);

    Minecraft client = Minecraft.getInstance();
    if (owner == null || client.level == null || owner != client.player) {
      return target;
    }

    return wobbleTowards(target, client.level.getGameTime());
  }

  public float wobbleTowards(float target, long tick) {
    if (tick != lastTick) {
      lastTick = tick;
      float delta = Mth.positiveModulo(target - rotation + 0.5F, 1.0F) - 0.5F;
      turnSpeed = (turnSpeed + delta * 0.1F) * 0.8F;
      rotation = Mth.positiveModulo(rotation + turnSpeed, 1.0F);
    }
    return rotation;
  }
}
