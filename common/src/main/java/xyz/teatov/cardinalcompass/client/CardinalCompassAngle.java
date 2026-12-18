package xyz.teatov.cardinalcompass.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.world.entity.ItemOwner;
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
    final @Nullable ItemOwner owner,
    final int seed
  ) {
    if (owner == null) return 0.0F;

    float target = CardinalCompassAngleState.target(
      owner.getVisualRotationYInDegrees()
    );

    Minecraft client = Minecraft.getInstance();
    if (client.level == null || owner.asLivingEntity() != client.player) {
      return target;
    }

    return state.wobbleTowards(target, client.level.getGameTime());
  }

  public MapCodec<CardinalCompassAngle> type() {
    return MAP_CODEC;
  }
}
