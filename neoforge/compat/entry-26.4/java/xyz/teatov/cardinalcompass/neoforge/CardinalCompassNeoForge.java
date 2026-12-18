package xyz.teatov.cardinalcompass.neoforge;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.ModItemIds;
import xyz.teatov.cardinalcompass.ModItems;
import xyz.teatov.cardinalcompass.neoforge.client.ModClientEntryNeoForge;

@Mod(CardinalCompass.MOD_ID)
public class CardinalCompassNeoForge {

  public static final DeferredRegister.Items ITEMS =
    DeferredRegister.createItems(CardinalCompass.MOD_ID);

  public static final DeferredItem<Item> CARDINAL_COMPASS =
    ITEMS.registerSimpleItem(ModItemIds.CARDINAL_COMPASS_NAME);

  public CardinalCompassNeoForge(
    IEventBus modEventBus,
    ModContainer modContainer
  ) {
    ITEMS.register(modEventBus);
    modEventBus.addListener(this::addCreative);
    ModClientEntryNeoForge.initialize(modEventBus);
  }

  private void addCreative(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == ModItems.CARDINAL_COMPASS_CREATIVE_TAB) {
      event.accept(CARDINAL_COMPASS);
    }
  }
}
