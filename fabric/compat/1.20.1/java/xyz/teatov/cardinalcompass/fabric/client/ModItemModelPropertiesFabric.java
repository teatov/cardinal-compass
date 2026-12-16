package xyz.teatov.cardinalcompass.fabric.client;

import net.minecraft.client.renderer.item.ItemProperties;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.client.CardinalCompassAngle;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;
import xyz.teatov.cardinalcompass.fabric.ModItemsFabric;

public class ModItemModelPropertiesFabric {

  public static void initialize() {
    ItemProperties.register(
      ModItemsFabric.CARDINAL_COMPASS,
      Compat.id(ModItemModelProperties.CARDINAL_MODEL_PROPERTY_NAME),
      new CardinalCompassAngle()
    );
  }
}
