//? if >=26.1 {
package com.yori3o.yo_trash.common.client.render;



import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import com.yori3o.yo_trash.common.entity.BossProjectile;



public class BossProjectileRenderer extends EntityRenderer<BossProjectile, BossProjectileState> {

    //private static final Identifier TEXTURE_LOCATION = Identifier.fromNamespaceAndPath("yo_trash", "textures/entity/boss.png");



    /*public BossProjectileRenderer(EntityRendererProvider.Context context, final Boss model, final float shadow) {
        super(context, model, shadow);
    }*/

    public BossProjectileRenderer(EntityRendererProvider.Context context) {
		super(context);
	}


    @Override
    public BossProjectileState createRenderState() {
        return new BossProjectileState();
    }

    @Override
    public void extractRenderState(BossProjectile hookEntity, BossProjectileState state, float partialTicks) {
        super.extractRenderState(hookEntity, state, partialTicks);
    }


    /*@Override
    public void submit(HookRendererState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        super.submit(state, poseStack, collector, cameraState);
    }*/


    /*@Override
    public Identifier getTextureLocation(BossRendererState renderState) {
        return TEXTURE_LOCATION;
    }*/
}
//? } else {
//package com.yori3o.yo_trash.common.client.render;
//
//
//
//import net.minecraft.client.renderer.entity.EntityRenderer;
//import net.minecraft.client.renderer.entity.EntityRendererProvider;
//import net.minecraft.resources.ResourceLocation;
//
//import com.yori3o.yo_trash.common.entity.BossProjectile;
//
//
//
//public class BossProjectileRenderer extends EntityRenderer<BossProjectile> {
//
//    //private static final ResourceLocation TEXTURE_LOCATION = ResourceLocation.fromNamespaceAndPath("yo_trash", "textures/entity/boss.png");
//
//
//
//    /*public BossProjectileRenderer(EntityRendererProvider.Context context, final Boss model, final float shadow) {
//        super(context, model, shadow);
//    }*/
//
//    public BossProjectileRenderer(EntityRendererProvider.Context context) {
//		super(context);
//	}
//
//
//
//
//    /*@Override
//    public void submit(HookRendererState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
//        super.submit(state, poseStack, collector, cameraState);
//    }*/
//
//
//    @Override
//    public ResourceLocation getTextureLocation(BossProjectile renderState) {
//        return null;
//    }
//}
//? }
