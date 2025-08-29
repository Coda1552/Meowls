package codyhuh.meowls.registry;

import codyhuh.meowls.MeowlsMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class ModFeatures {
  public static final ResourceKey<ConfiguredFeature<?, ?>> CAT_TREE = ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(MeowlsMain.MOD_ID, "cat_tree"));
}
