//? if >=26.1 {
package com.yori3o.yo_trash.common.client.gui;


import org.joml.Matrix3x2fStack;

import com.yori3o.yo_trash.common.client.IqHandler;
import com.yori3o.yo_trash.common.config.ClientConfig;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;



public class IqBarWidget {

    private static final Identifier BG =
            Identifier.fromNamespaceAndPath("yo_trash", "textures/gui/iq_bar_bg.png");
    private static final Identifier FILL =
            Identifier.fromNamespaceAndPath("yo_trash", "textures/gui/iq_bar_fill.png");

    private static final int WIDTH = 32;
    private static final int HEIGHT = 8;
    private static final int SCALE = 1;
    private static final int FILL_INDENT = 2;

    //private static final int indent_y = 10;



    public static void extractRenderState(GuiGraphicsExtractor GuiGraphicsExtractor, DeltaTracker tickDelta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (!IqHandler.barActive) return;

        float percent = IqHandler.getIqBarFill(); // from 0 to 1


        // === gui variables ===
        int scale = SCALE * ClientConfig.HANDLER.instance().iqBarScale;


        int x = (int)((float)mc.getWindow().getGuiScaledWidth() * ((float)ClientConfig.HANDLER.instance().iqBarX / 1000f));
        int y = (int)((float)mc.getWindow().getGuiScaledHeight() * ((float)ClientConfig.HANDLER.instance().iqBarY / 1000f)) - HEIGHT * scale;
        /*if (on_the_right) {
            x = mc.getWindow().getGuiscaledWidth() - (indent_x + (BAR_NUMBER * (space + (width_texture * scale))));
        } else {
            x = indent_x + ( (space + (width_texture * scale)) * (BAR_NUMBER - 1) );
        }*/



        int width = WIDTH * scale;
        int height = HEIGHT * scale;

        // -- fill --
        int width_fill = (WIDTH - (FILL_INDENT * 2)) * scale;
        int height_fill = (HEIGHT - (FILL_INDENT * 2)) * scale;

        int x_fill = x + (FILL_INDENT * scale);
        int y_fill = y + (FILL_INDENT * scale);

        int x_fill_corrected = (int) (x_fill + ((1f - percent) * width_fill));
        int xOffset = (x_fill_corrected - x_fill);
        int width_fill_corrected = width_fill - xOffset;


        // === render ===
        GuiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, BG, x, y, 0, 0,
            width, height, width, height);

        GuiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, FILL, x_fill, y_fill, 0, 0,
            width_fill_corrected, height_fill, width_fill, height_fill);

        /*if (percent < 0.75) {
            String label = "дурак";
            if (percent < 0.50) label = "даун";
            if (percent < 0.25) label = "еблан";*/
            Matrix3x2fStack pose = GuiGraphicsExtractor.pose().pushMatrix();
            float textScale = scale * 0.5f;
            pose.scale(textScale, textScale);
            int textX = (int)((x + (width / 2)) * (1f / textScale));
            int textY = (int)((y - 8 * textScale) * (1f / textScale));
            GuiGraphicsExtractor.centeredText(mc.font, IqHandler.text, textX, textY, 0xCCFFFFFF);
            pose.popMatrix();
        //}
    }

}
//? } else {
//package com.yori3o.yo_trash.common.client.gui;
//
//
//import org.joml.Matrix3x2fStack;
//
//import com.yori3o.yo_trash.common.client.IqHandler;
//import com.yori3o.yo_trash.common.config.ClientConfig;
//
//import net.minecraft.client.DeltaTracker;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.resources.ResourceLocation;
//
//
//
//public class IqBarWidget {
//
//    private static final ResourceLocation BG =
//            ResourceLocation.fromNamespaceAndPath("yo_trash", "textures/gui/iq_bar_bg.png");
//    private static final ResourceLocation FILL =
//            ResourceLocation.fromNamespaceAndPath("yo_trash", "textures/gui/iq_bar_fill.png");
//
//    private static final int WIDTH = 32;
//    private static final int HEIGHT = 8;
//    private static final int SCALE = 1;
//    private static final int FILL_INDENT = 2;
//
//    //private static final int indent_y = 10;
//
//
//
//    public static void render(GuiGraphics GuiGraphics, DeltaTracker tickDelta) {
//        Minecraft mc = Minecraft.getInstance();
//        if (mc.player == null) return;
//
//        if (!IqHandler.barActive) return;
//
//        float percent = IqHandler.getIqBarFill(); // from 0 to 1
//
//
//        // === gui variables ===
//        int scale = SCALE * ClientConfig.HANDLER.instance().iqBarScale;
//
//
//        int x = (int)((float)mc.getWindow().getGuiScaledWidth() * ((float)ClientConfig.HANDLER.instance().iqBarX / 1000f));
//        int y = (int)((float)mc.getWindow().getGuiScaledHeight() * ((float)ClientConfig.HANDLER.instance().iqBarY / 1000f)) - HEIGHT * scale;
//        /*if (on_the_right) {
//            x = mc.getWindow().getGuiscaledWidth() - (indent_x + (BAR_NUMBER * (space + (width_texture * scale))));
//        } else {
//            x = indent_x + ( (space + (width_texture * scale)) * (BAR_NUMBER - 1) );
//        }*/
//
//
//
//        int width = WIDTH * scale;
//        int height = HEIGHT * scale;
//
//        // -- fill --
//        int width_fill = (WIDTH - (FILL_INDENT * 2)) * scale;
//        int height_fill = (HEIGHT - (FILL_INDENT * 2)) * scale;
//
//        int x_fill = x + (FILL_INDENT * scale);
//        int y_fill = y + (FILL_INDENT * scale);
//
//        int x_fill_corrected = (int) (x_fill + ((1f - percent) * width_fill));
//        int xOffset = (x_fill_corrected - x_fill);
//        int width_fill_corrected = width_fill - xOffset;
//
//
//        // === render ===
//        GuiGraphics.blit(BG, x, y, 0, 0,
//            width, height, width, height);
//
//        GuiGraphics.blit(FILL, x_fill, y_fill, 0, 0,
//            width_fill_corrected, height_fill, width_fill, height_fill);
//
//        /*if (percent < 0.75) {
//            String label = "дурак";
//            if (percent < 0.50) label = "даун";
//            if (percent < 0.25) label = "еблан";*/
//            GuiGraphics.pose().pushPose();;
//            float textScale = scale * 0.5f;
//            GuiGraphics.pose().scale(textScale, textScale, textScale);
//            int textX = (int)((x + (width / 2)) * (1f / textScale));
//            int textY = (int)((y - 8 * textScale) * (1f / textScale));
//            GuiGraphics.drawCenteredString(mc.font, IqHandler.text, textX, textY, 0xCCFFFFFF);
//            GuiGraphics.pose().popPose();
//        //}
//    }
//
//}
//? }
