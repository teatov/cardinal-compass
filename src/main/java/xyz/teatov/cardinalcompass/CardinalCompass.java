package xyz.teatov.cardinalcompass;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class CardinalCompass implements ModInitializer {

  public static final String MOD_ID = "cardinalcompass";

  @Override
  public void onInitialize() {
    ModItems.initialize();
  }

  public static Identifier id(String path) {
    return Identifier.fromNamespaceAndPath(MOD_ID, path);
  }
}
