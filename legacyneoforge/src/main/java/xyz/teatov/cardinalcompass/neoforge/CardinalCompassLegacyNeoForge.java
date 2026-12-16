package xyz.teatov.cardinalcompass.neoforge;

import net.minecraft.world.item.Item;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import xyz.teatov.cardinalcompass.CardinalCompass;
import xyz.teatov.cardinalcompass.Compat;
import xyz.teatov.cardinalcompass.ModItemIds;
import xyz.teatov.cardinalcompass.ModItems;

@Mod(CardinalCompass.MOD_ID)
public class CardinalCompassLegacyNeoForge {

  public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(
    ForgeRegistries.ITEMS,
    CardinalCompass.MOD_ID
  );

  public static final RegistryObject<Item> CARDINAL_COMPASS = ITEMS.register(
    ModItemIds.CARDINAL_COMPASS_NAME,
    () -> new Item(Compat.itemProperties(ModItemIds.CARDINAL_COMPASS))
  );

  public CardinalCompassLegacyNeoForge() {
    IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
    ITEMS.register(modEventBus);
    modEventBus.addListener(this::addCreative);
  }

  private void addCreative(BuildCreativeModeTabContentsEvent event) {
    if (event.getTabKey() == ModItems.CARDINAL_COMPASS_CREATIVE_TAB) {
      event.accept(CARDINAL_COMPASS);
    }
  }
}
