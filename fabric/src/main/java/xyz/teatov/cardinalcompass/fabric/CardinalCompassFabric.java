package xyz.teatov.cardinalcompass.fabric;

import net.fabricmc.api.ModInitializer;

public class CardinalCompassFabric implements ModInitializer {

  @Override
  public void onInitialize() {
    ModItemsFabric.initialize();
  }
}
