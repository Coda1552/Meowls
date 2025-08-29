package codyhuh.meowls.registry;

import codyhuh.meowls.MeowlsMain;
import codyhuh.meowls.common.entities.Meowl;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MeowlsMain.MOD_ID);

    public static final RegistryObject<EntityType<Meowl>> MEOWL = ENTITY_TYPES.register("meowl", () -> EntityType.Builder.of(Meowl::new, MobCategory.CREATURE).sized(0.5F, 0.5F).build("meowl"));
}
