//? if >=26.1 {
package com.yori3o.yo_trash.common.client.render;



import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

import com.mojang.blaze3d.vertex.PoseStack;
import com.yori3o.yo_trash.common.client.model.Boss;
import com.yori3o.yo_trash.common.entity.BossEntity;



public class BossRenderer extends MobRenderer<BossEntity, BossRendererState, Boss> {

    private static final Identifier TEXTURE_LOCATION = Identifier.fromNamespaceAndPath("yo_trash", "textures/entity/boss.png");



    public BossRenderer(EntityRendererProvider.Context context, final Boss model, final float shadow) {
        super(context, model, shadow);
    }

    public BossRenderer(EntityRendererProvider.Context context) {
		super(context, new Boss(context.bakeLayer(Boss.LAYER_LOCATION)), 0.7F);
	}


    @Override
    public BossRendererState createRenderState() {
        return new BossRendererState();
    }

    @Override
    protected void setupRotations(BossRendererState renderState, PoseStack poseStack, float bodyRot, float scale) {
        super.setupRotations(renderState, poseStack, bodyRot, scale);
    }

    @Override
    public void extractRenderState(BossEntity hookEntity, BossRendererState state, float partialTicks) {
        super.extractRenderState(hookEntity, state, partialTicks);


    }


    /*@Override
    public void submit(HookRendererState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        super.submit(state, poseStack, collector, cameraState);
    }*/


    @Override
    public Identifier getTextureLocation(BossRendererState renderState) {
        return TEXTURE_LOCATION;
    }
}
//? } else {
//package com.yori3o.yo_trash.common.client.render;
//
//
//
//import net.minecraft.client.renderer.entity.EntityRendererProvider;
//import net.minecraft.client.renderer.entity.MobRenderer;
//import net.minecraft.resources.ResourceLocation;
//
//import com.mojang.blaze3d.vertex.PoseStack;
//import com.yori3o.yo_trash.common.client.model.Boss;
//import com.yori3o.yo_trash.common.entity.BossEntity;
//
//
//
//public class BossRenderer extends MobRenderer<BossEntity, Boss> {
//
//    private static final ResourceLocation TEXTURE_LOCATION = ResourceLocation.fromNamespaceAndPath("yo_trash", "textures/entity/boss.png");
//
//
//
//    public BossRenderer(EntityRendererProvider.Context context, final Boss model, final float shadow) {
//        super(context, model, shadow);
//    }
//
//    public BossRenderer(EntityRendererProvider.Context context) {
//		super(context, new Boss(context.bakeLayer(Boss.LAYER_LOCATION)), 0.7F);
//	}
//
//
//    /*@Override
//    protected void setupRotations(BossEntity renderState, PoseStack poseStack, float bodyRot, float scale) {
//        super.setupRotations(renderState, poseStack, bodyRot, scale);
//    }*/
//
//
//    /*@Override
//    public void submit(HookRendererState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
//        super.submit(state, poseStack, collector, cameraState);
//    }*/
//
//
//    @Override
//    public ResourceLocation getTextureLocation(BossEntity renderState) {
//        return TEXTURE_LOCATION;
//    }
//}
//? }
