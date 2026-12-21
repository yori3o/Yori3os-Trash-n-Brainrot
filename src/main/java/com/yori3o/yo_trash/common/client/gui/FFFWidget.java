//? if >=26.1 {
package com.yori3o.yo_trash.common.client.gui;


import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;



public class FFFWidget {

    public static void render(GuiGraphicsExtractor guiGraphics, DeltaTracker tickDelta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        for (Bullshit bullshit : Bullshit.allBullshits) {
            if (bullshit.enabled) {
                guiGraphics.blit(RenderPipelines.GUI_TEXTURED, bullshit.IMAGE, bullshit.x, bullshit.y, 0, 0, bullshit.WIDTH, bullshit.HEIGHT, bullshit.WIDTH, bullshit.HEIGHT);
                bullshit.move();
                bullshit.ticksToLive--;
                if (bullshit.ticksToLive <= 0) {
                    bullshit.enabled = false;
                }
            }
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.client.gui;
//
//
//import net.minecraft.client.DeltaTracker;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//
//
//
//public class FFFWidget {
//
//    public static void render(GuiGraphics guiGraphics, DeltaTracker tickDelta) {
//        Minecraft mc = Minecraft.getInstance();
//        if (mc.player == null) return;
//
//        for (Bullshit bullshit : Bullshit.allBullshits) {
//            if (bullshit.enabled) {
//                guiGraphics.blit(bullshit.IMAGE, bullshit.x, bullshit.y, 0, 0, bullshit.WIDTH, bullshit.HEIGHT, bullshit.WIDTH, bullshit.HEIGHT);
//                bullshit.move();
//                bullshit.ticksToLive--;
//                if (bullshit.ticksToLive <= 0) {
//                    bullshit.enabled = false;
//                }
//            }
//        }
//    }
//
//}
//? }
