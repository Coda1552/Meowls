package codyhuh.meowls.client.models.meowls;

import codyhuh.meowls.client.models.ModModel;
import codyhuh.meowls.common.entities.Meowl;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class GrayMeowlModel<T extends Meowl> extends ModModel<T> {
	private final ModelPart Base;
	private final ModelPart RightLeg;
	private final ModelPart LeftLeg;
	private final ModelPart Body;
	private final ModelPart Tail;
	private final ModelPart RightWing;
	private final ModelPart LeftWing;
	private final ModelPart Head;
	private final ModelPart RightEye;
	private final ModelPart LeftEye;

	public GrayMeowlModel(ModelPart root) {
		super(1.0F, 0.0F);
		this.Base = root.getChild("Base");
		this.RightLeg = this.Base.getChild("RightLeg");
		this.LeftLeg = this.Base.getChild("LeftLeg");
		this.Body = this.Base.getChild("Body");
		this.Tail = this.Body.getChild("Tail");
		this.RightWing = this.Body.getChild("RightWing");
		this.LeftWing = this.Body.getChild("LeftWing");
		this.Head = this.Body.getChild("Head");
		this.RightEye = this.Head.getChild("RightEye");
		this.LeftEye = this.Head.getChild("LeftEye");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition Base = partdefinition.addOrReplaceChild("Base", CubeListBuilder.create(), PartPose.offset(-3.0F, 21.0F, 0.0F));

		PartDefinition RightLeg = Base.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(40, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(40, 0).addBox(-1.0F, 2.9F, -3.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition LeftLeg = Base.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(40, 8).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(40, 0).addBox(-2.0F, 2.9F, -3.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, 0.0F, 0.0F));

		PartDefinition Body = Base.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 19).addBox(-5.5F, -7.0F, -5.5F, 11.0F, 7.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, 0.0F, 1.0F));

		PartDefinition Tail = Body.addOrReplaceChild("Tail", CubeListBuilder.create().texOffs(0, 35).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 10.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.5F, 1.9199F, 0.0F, 0.0F));

		PartDefinition RightWing = Body.addOrReplaceChild("RightWing", CubeListBuilder.create().texOffs(18, 35).mirror().addBox(-1.5F, 0.0F, -2.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-5.0F, -7.0F, -1.0F));

		PartDefinition LeftWing = Body.addOrReplaceChild("LeftWing", CubeListBuilder.create().texOffs(18, 35).addBox(0.5F, 0.0F, -2.0F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -7.0F, -1.0F));

		PartDefinition Head = Body.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-5.5F, -10.0F, -5.5F, 11.0F, 10.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(40, 18).addBox(-4.5F, -11.0F, -3.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(40, 18).addBox(1.5F, -11.0F, -3.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

		PartDefinition RightEye = Head.addOrReplaceChild("RightEye", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.5F, 0.0F, -0.51F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, -4.0F, -5.0F));

		PartDefinition LeftEye = Head.addOrReplaceChild("LeftEye", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, 0.0F, -0.51F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -4.0F, -5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}


	@Override
	public void setupAnim(Meowl pEntity, float pLimbSwing, float pLimbSwingAmount, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		if (pEntity.isFlying()) {
			//this.Base.xRot = pHeadPitch * ((float)Math.PI / 180F);
			//this.Base.yRot = pNetHeadYaw * (((float)Math.PI / 180F)/2);

			this.animateWalk(GrayMeowlAnimation.FLY, pAgeInTicks * 0.3F, 0.3F, 4f, 4f);
		}
		else {
			this.Base.resetPose();
		}

		this.animateIdle(pEntity.idleAnimationState, GrayMeowlAnimation.IDLE, pAgeInTicks, 1.0F, 1-Math.abs(pLimbSwingAmount));
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		poseStack.pushPose();

		Base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);

		poseStack.popPose();
	}

	@Override
	public ModelPart root() {
		return Base;
	}
}