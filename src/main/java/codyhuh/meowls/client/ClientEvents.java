package codyhuh.meowls.client;

import codyhuh.meowls.MeowlsMain;
import codyhuh.meowls.client.models.meowls.GrayMeowlModel;
import codyhuh.meowls.client.renders.MeowlRenderer;
import codyhuh.meowls.registry.ModEntities;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = MeowlsMain.MOD_ID)
public class ClientEvents {

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent e) {
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(ModLayers.GREAT_GRAY_MEOWL, GrayMeowlModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(ModEntities.MEOWL.get(), MeowlRenderer::new);
    }
}
