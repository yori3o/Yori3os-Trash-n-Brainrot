//? if >=26.1 {
// Made with Blockbench 4.12.5
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
package com.yori3o.yo_trash.common.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.Identifier;
import com.yori3o.yo_trash.common.client.render.BossRendererState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.rendertype.RenderTypes;


public class Boss extends EntityModel<BossRendererState> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Identifier.fromNamespaceAndPath("yo_trash", "boss"), "main");
	@SuppressWarnings("unused")
    private final ModelPart bb_main;

	public Boss(ModelPart root) {
        super(root, RenderTypes::entityCutout);
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		@SuppressWarnings("unused")
        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-18.96F, -7.38F, -15.28F, 38.0F, 27.0F, 20.0F, new CubeDeformation(0.0F))
		.texOffs(72, 71).addBox(-4.96F, -11.38F, -7.28F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 47).addBox(-11.96F, -25.38F, -11.28F, 24.0F, 14.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(20, 90).addBox(11.04F, 19.62F, -6.28F, 4.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(68, 79).addBox(11.04F, 26.62F, -4.28F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(32, 91).addBox(-14.96F, 19.62F, -6.28F, 4.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 84).addBox(-14.96F, 26.62F, -4.28F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(44, 73).addBox(-28.96F, -5.38F, -6.28F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 91).addBox(-28.96F, -1.38F, -6.28F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(44, 79).addBox(19.04F, -5.38F, -6.28F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 92).addBox(25.04F, -1.38F, -6.28F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(72, 47).addBox(-17.96F, -6.38F, 4.72F, 16.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 59).addBox(2.04F, -6.38F, 4.72F, 16.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(68, 73).addBox(6.04F, 0.62F, 5.72F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(68, 75).addBox(-7.96F, 0.62F, 5.72F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 84).addBox(-9.96F, 6.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 85).addBox(-9.96F, 12.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(80, 87).addBox(1.04F, 6.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(60, 87).addBox(1.04F, 12.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(88, 79).addBox(-2.96F, -14.38F, 0.72F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(88, 82).addBox(-2.96F, -17.38F, 0.72F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 73).addBox(-13.96F, -28.38F, -2.28F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(22, 73).addBox(7.04F, -28.38F, -2.28F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(12, 92).addBox(10.04F, -25.38F, 1.72F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(56, 93).addBox(-12.96F, -27.38F, 1.72F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.04F, -4.62F, -4.72F, 0.0F, 3.1416F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

    /*@Override
	public void setupAnim(final WardenRenderState state) {
      super.setupAnim(state);
   }*/
}
//? } else {
//// Made with Blockbench 4.12.5
//// Exported for Minecraft version 1.17 or later with Mojang mappings
//// Paste this class into your mod and generate all required imports
//package com.yori3o.yo_trash.common.client.model;
//
//import net.minecraft.client.model.EntityModel;
//import net.minecraft.resources.ResourceLocation;
//
//import com.mojang.blaze3d.vertex.PoseStack;
//import com.mojang.blaze3d.vertex.VertexConsumer;
//import com.yori3o.yo_trash.common.entity.BossEntity;
//
//import net.minecraft.client.model.geom.ModelLayerLocation;
//import net.minecraft.client.model.geom.ModelPart;
//import net.minecraft.client.model.geom.PartPose;
//import net.minecraft.client.model.geom.builders.CubeDeformation;
//import net.minecraft.client.model.geom.builders.CubeListBuilder;
//import net.minecraft.client.model.geom.builders.LayerDefinition;
//import net.minecraft.client.model.geom.builders.MeshDefinition;
//import net.minecraft.client.model.geom.builders.PartDefinition;
//import net.minecraft.client.renderer.RenderType;
//
//
//public class Boss extends EntityModel<BossEntity> {
//	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
//	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("yo_trash", "boss"), "main");
//	@SuppressWarnings("unused")
//    private final ModelPart bb_main;
//
//	public Boss(ModelPart root) {
//        //super(root, RenderType.entityCutout);
//		this.bb_main = root.getChild("bb_main");
//	}
//
//	public static LayerDefinition createBodyLayer() {
//		MeshDefinition meshdefinition = new MeshDefinition();
//		PartDefinition partdefinition = meshdefinition.getRoot();
//
//		@SuppressWarnings("unused")
//        PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(0, 0).addBox(-18.96F, -7.38F, -15.28F, 38.0F, 27.0F, 20.0F, new CubeDeformation(0.0F))
//		.texOffs(72, 71).addBox(-4.96F, -11.38F, -7.28F, 10.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
//		.texOffs(0, 47).addBox(-11.96F, -25.38F, -11.28F, 24.0F, 14.0F, 12.0F, new CubeDeformation(0.0F))
//		.texOffs(20, 90).addBox(11.04F, 19.62F, -6.28F, 4.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(68, 79).addBox(11.04F, 26.62F, -4.28F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
//		.texOffs(32, 91).addBox(-14.96F, 19.62F, -6.28F, 4.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(0, 84).addBox(-14.96F, 26.62F, -4.28F, 4.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
//		.texOffs(44, 73).addBox(-28.96F, -5.38F, -6.28F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(44, 91).addBox(-28.96F, -1.38F, -6.28F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(44, 79).addBox(19.04F, -5.38F, -6.28F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(0, 92).addBox(25.04F, -1.38F, -6.28F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
//		.texOffs(72, 47).addBox(-17.96F, -6.38F, 4.72F, 16.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(72, 59).addBox(2.04F, -6.38F, 4.72F, 16.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(68, 73).addBox(6.04F, 0.62F, 5.72F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(68, 75).addBox(-7.96F, 0.62F, 5.72F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(20, 84).addBox(-9.96F, 6.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(40, 85).addBox(-9.96F, 12.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(80, 87).addBox(1.04F, 6.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(60, 87).addBox(1.04F, 12.62F, 4.72F, 9.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(88, 79).addBox(-2.96F, -14.38F, 0.72F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(88, 82).addBox(-2.96F, -17.38F, 0.72F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(0, 73).addBox(-13.96F, -28.38F, -2.28F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
//		.texOffs(22, 73).addBox(7.04F, -28.38F, -2.28F, 7.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
//		.texOffs(12, 92).addBox(10.04F, -25.38F, 1.72F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
//		.texOffs(56, 93).addBox(-12.96F, -27.38F, 1.72F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.04F, -4.62F, -4.72F, 0.0F, 3.1416F, 0.0F));
//
//		return LayerDefinition.create(meshdefinition, 128, 128);
//	}
//
//    @Override
//	public void setupAnim(BossEntity a, float b, float c , float d , float e, float f) {
//      //super.setupAnim(a, b, c, d, e, f);
//   }
//
//   public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int i, int j, int k) {}
//}
//? }
