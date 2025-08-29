package codyhuh.meowls;

import codyhuh.meowls.registry.ModBlocks;
import codyhuh.meowls.registry.ModCreativeTabs;
import codyhuh.meowls.registry.ModEntities;
import codyhuh.meowls.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(MeowlsMain.MOD_ID)
public class MeowlsMain {
    public static final String MOD_ID = "meowls";
    public static final Logger LOGGER = LogManager.getLogger();

    public MeowlsMain() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(bus);
        ModEntities.ENTITY_TYPES.register(bus);
        ModCreativeTabs.CREATIVE_TABS.register(bus);
        ModBlocks.BLOCKS.register(bus);
    }
}
