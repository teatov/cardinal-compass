package xyz.teatov.cardinalcompass.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class CardinalCompassAngle implements ModModelProperty {

  private final CardinalCompassAngleState state =
    new CardinalCompassAngleState();

  @Override
  public float unclampedCall(
    final ItemStack itemStack,
    final @Nullable ClientLevel level,
    final @Nullable LivingEntity livingEntity,
    final int seed
  ) {
    return state.get(
      level,
      livingEntity != null ? livingEntity : itemStack.getEntityRepresentation(),
      null
    );
  }
}
