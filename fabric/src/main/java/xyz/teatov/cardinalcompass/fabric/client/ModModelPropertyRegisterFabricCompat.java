package xyz.teatov.cardinalcompass.fabric.client;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;

public interface ModModelPropertyRegisterFabricCompat {
  <T extends RangeSelectItemModelProperty> void register(
    String name,
    MapCodec<T> codec
  );
}
