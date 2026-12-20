package com.idark.valoria.client.model.entity.fish;

import com.idark.valoria.registries.entity.living.fish.*;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.*;
import net.minecraftforge.api.distmarker.*;

@OnlyIn(Dist.CLIENT)
public class CorruptedGarModel<T extends CorruptedGar> extends ColorableHierarchicalModel<T>{
	private final ModelPart root;
	private final ModelPart upper_jaw;
	private final ModelPart jaw;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart right_fin;
	private final ModelPart left_fin;
	private final ModelPart fin_back;
	private final ModelPart fin;
	private final ModelPart upper_fin_back;
	private final ModelPart tail;
	private float partialTick;

	public CorruptedGarModel(ModelPart root) {
		this.root = root;
		this.upper_jaw = root.getChild("upper_jaw");
		this.jaw = root.getChild("jaw");
		this.head = root.getChild("head");
		this.body = root.getChild("body");
		this.right_fin = this.body.getChild("right_fin");
		this.left_fin = this.body.getChild("left_fin");
		this.fin_back = root.getChild("fin_back");
		this.fin = root.getChild("fin");
		this.upper_fin_back = root.getChild("upper_fin_back");
		this.tail = root.getChild("tail");
	}

	public static LayerDefinition createBodyLayer() {
		return createBodyLayer(0.0F);
	}

	public static LayerDefinition createBodyLayer(float inflate) {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition upper_jaw = partdefinition.addOrReplaceChild("upper_jaw", CubeListBuilder.create().texOffs(29, 4).addBox(-1.0F, -2.0F, -5.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.1F + inflate)), PartPose.offset(0.0F, 21.0F, -10.0F));

		PartDefinition jaw = partdefinition.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(43, 5).addBox(-1.0F, 1.0F, -4.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F + inflate))
		.texOffs(43, 11).addBox(-1.0F, 0.0F, -4.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F + inflate)), PartPose.offset(0.0F, 20.0F, -10.5F));

		PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(15, 1).addBox(-1.0F, -2.0F, -6.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 20.0F, -4.0F));

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -2.0F, -4.0F, 2.0F, 4.0F, 11.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 20.0F, 0.0F));

		PartDefinition right_fin = body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(12, 0).addBox(-2.0F, 1.0F, -2.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(inflate)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.7854F));

		PartDefinition left_fin = body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(12, 3).addBox(0.0F, 1.0F, -2.0F, 2.0F, 0.0F, 3.0F, new CubeDeformation(inflate)), PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition fin_back = partdefinition.addOrReplaceChild("fin_back", CubeListBuilder.create().texOffs(0, -4).addBox(0.0F, 4.0F, 2.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 18.0F, 0.0F));

		PartDefinition fin = partdefinition.addOrReplaceChild("fin", CubeListBuilder.create().texOffs(0, -4).addBox(0.0F, 4.0F, 2.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 18.0F, -11.0F));

		PartDefinition upper_fin_back = partdefinition.addOrReplaceChild("upper_fin_back", CubeListBuilder.create().texOffs(0, -2).addBox(0.0F, -2.0F, 2.0F, 0.0F, 2.0F, 5.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 18.0F, 0.0F));

		PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -3.0F, 0.0F, 0.0F, 6.0F, 5.0F, new CubeDeformation(inflate)), PartPose.offset(0.0F, 20.0F, 7.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void prepareMobModel(T entity, float limbSwing, float limbSwingAmount, float partialTick) {
		super.prepareMobModel(entity, limbSwing, limbSwingAmount, partialTick);
		this.partialTick = partialTick;
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		float speedMult = entity.isInWater() ? 1.0F : 1.5F;
		float swimWave = Mth.sin(0.6F * ageInTicks);

		this.tail.yRot = -speedMult * 0.45F * swimWave;

		float headYaw = speedMult * 0.15F * swimWave;
		this.head.yRot = headYaw;
		this.upper_jaw.yRot = headYaw;
		this.jaw.yRot = headYaw;
		float jawShiftX = -6.0F * Mth.sin(headYaw);
		this.upper_jaw.x += jawShiftX;
		this.jaw.x += jawShiftX;

		float finWave = 0.18F * speedMult * Mth.sin(0.6F * ageInTicks + 0.5F);
		this.right_fin.zRot -= finWave;
		this.left_fin.zRot += finWave;

		float idleOpen = 0.025F + 0.035F * Mth.sin(0.15F * ageInTicks);
		float huntOpen = entity.isHunting() ? 0.16F : 0.0F;
		float biteOpen = 0.0F;
		int attackTick = entity.getAttackAnimationTick();
		if (attackTick > 0) {
			float t = Mth.clamp((attackTick - this.partialTick) / 10.0F, 0.0F, 1.0F);
			biteOpen = Mth.sin(t * Mth.PI);
		}

		float jawAngle = idleOpen + huntOpen + 0.50F * biteOpen;
		this.upper_jaw.xRot -= jawAngle * 0.75F;
		this.jaw.xRot += jawAngle;
	}

	@Override
	public ModelPart root(){
		return this.root;
	}
}