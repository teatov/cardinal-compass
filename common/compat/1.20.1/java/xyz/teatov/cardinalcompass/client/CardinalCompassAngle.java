package xyz.teatov.cardinalcompass.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CardinalCompassAngle implements ClampedItemPropertyFunction {

  private final CompassNeedle needle = new CompassNeedle();

  @Override
  @SuppressWarnings("deprecation")
  public float unclampedCall(
    ItemStack itemStack,
    ClientLevel level,
    LivingEntity holder,
    int seed
  ) {
    Entity owner =
      holder != null ? holder : itemStack.getEntityRepresentation();
    if (owner == null) return 0.0F;

    float target = CompassNeedle.target(owner.getVisualRotationYInDegrees());

    Minecraft client = Minecraft.getInstance();
    if (client.level == null || owner != client.player) {
      return target;
    }

    return needle.wobbleTowards(target, client.level.getGameTime());
  }
}
