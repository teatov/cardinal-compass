package xyz.teatov.cardinalcompass.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import xyz.teatov.cardinalcompass.client.ModItemModelProperties;

public class CardinalCompassClientFabric implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    ModItemModelProperties.initialize();
  }
}
