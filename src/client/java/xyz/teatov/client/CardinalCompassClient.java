package xyz.teatov.client;

import net.fabricmc.api.ClientModInitializer;

public class CardinalCompassClient implements ClientModInitializer {

  @Override
  public void onInitializeClient() {
    ModItemModelProperties.initialize();
  }
}
