package codyhuh.meowls.client.renders;

import codyhuh.meowls.MeowlsMain;
import codyhuh.meowls.client.ModLayers;
import codyhuh.meowls.client.models.ModModel;
import codyhuh.meowls.client.models.meowls.GrayMeowlModel;
import codyhuh.meowls.common.entities.Meowl;
import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class MeowlRenderer extends MobRenderer<Meowl, ModModel<Meowl>> {
    private final GrayMeowlModel<Meowl> grayModel;
    public static final Map<Integer, ResourceLocation> TEXTURES = Util.make(Maps.newHashMap(), (hashMap) -> {
        hashMap.put(0, new ResourceLocation(MeowlsMain.MOD_ID, "textures/entity/meowls/gray.png"));
    });

    public MeowlRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new GrayMeowlModel<>(pContext.bakeLayer(ModLayers.GREAT_GRAY_MEOWL)), 0.5F);

        this.grayModel = new GrayMeowlModel<>(pContext.bakeLayer(ModLayers.GREAT_GRAY_MEOWL));
    }

    @Override
    public void render(Meowl entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        switch (entity.getVariant()) {
            case 0:
                this.model = grayModel;
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(Meowl pEntity) {
        return TEXTURES.getOrDefault(pEntity.getVariant(), TEXTURES.get(0));
    }

    @Override
    protected @Nullable RenderType getRenderType(Meowl pEntity, boolean pBodyVisible, boolean pTranslucent, boolean pGlowing) {
        return RenderType.entityTranslucent(getTextureLocation(pEntity));
    }

    @Override
    protected void setupRotations(Meowl pEntityLiving, PoseStack pPoseStack, float pAgeInTicks, float pRotationYaw, float pPartialTicks) {
        super.setupRotations(pEntityLiving, pPoseStack, pAgeInTicks, pRotationYaw, pPartialTicks);
    }
}