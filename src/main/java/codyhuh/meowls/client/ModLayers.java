package codyhuh.meowls.client;

import codyhuh.meowls.MeowlsMain;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModLayers {
    public static final ModelLayerLocation GREAT_GRAY_MEOWL = create("great_gray_meowl");

    public static ModelLayerLocation create(String name) {
        return new ModelLayerLocation(new ResourceLocation(MeowlsMain.MOD_ID, name), "main");
    }
}
