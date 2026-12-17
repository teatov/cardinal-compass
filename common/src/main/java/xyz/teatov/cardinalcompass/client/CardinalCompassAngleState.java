package xyz.teatov.cardinalcompass.client;

import net.minecraft.util.Mth;

public final class CardinalCompassAngleState {

  private float rotation;
  private float turnSpeed;
  private long lastTick;

  public static float target(float viewerYawDegrees) {
    return Mth.positiveModulo(0.5F - viewerYawDegrees / 360.0F, 1.0F);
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
