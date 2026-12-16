package xyz.teatov.cardinalcompass.fabric.client;

import net.fabricmc.api.ClientModInitializer;

public class CardinalCompassClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    ModItemModelPropertiesFabric.initialize();
  }
}
