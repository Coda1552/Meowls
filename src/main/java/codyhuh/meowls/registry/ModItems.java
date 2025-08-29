package codyhuh.meowls.registry;

import codyhuh.meowls.MeowlsMain;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MeowlsMain.MOD_ID);

    public static final RegistryObject<Item> MEOWL_SPAWN_EGG = ITEMS.register("meowl_spawn_egg", () -> new ForgeSpawnEggItem(ModEntities.MEOWL, 0x817e83, 0xfffc73, new Item.Properties()));
}

