//? if >=26.1 {
package com.yori3o.yo_trash.common.client;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class IqHandler {

    public static int maximumIq = 100;
    public static int iq = maximumIq;

    private static long lastDecrease = -99999;

    public static boolean barActive = false;

    public static boolean isFool = false;
    public static boolean isMoron = false;
    public static boolean isDumbfuck = false;

    public static Component text = Component.empty();

    private static int stepCounter = 0;
    private static int addOverMaximumCounter = 0;


    public static void decreaseFiveTower(long gameTime) {
        if (lastDecrease == gameTime) return; // если вдруг две вышки уменьшат одновременно. Проверка не позволит этого
        lastDecrease = gameTime;
        if (iq > 0) {
            iq--;
            barActive = true;
            Minecraft.getInstance().gui.hud.setOverlayMessage(Component.translatable("message.yo_trash.small_iq", iq).withColor(0xFFFF5555), true);
            checkForStupid();
        }
    }

    public static float getIqBarFill() {
        return (float)iq / (float)maximumIq;
    }

    private static void checkForStupid() {
        if (iq >= 90) {
            isFool = false;
            isMoron = false;
            isDumbfuck = false;
            text = Component.empty();
        } else {
            if (iq < 90) {
                isFool = true;
                text = Component.translatable("iq_level.yo_trash.fool");
            }
            if (iq < 60) {
                isMoron = true;
                text = Component.translatable("iq_level.yo_trash.moron");
            } else {
                isMoron = false;
            }
            if (iq < 30) {
                isDumbfuck = true;
                text = Component.translatable("iq_level.yo_trash.dumbfuck");
            } else {
                isDumbfuck = false;
            }
        }
    }

    public static void addIq(int amount) {
        iq += amount;
        if (iq > maximumIq) iq = maximumIq;
    }

    public static void tick() {
        if (Minecraft.getInstance().level.getGameTime() < lastDecrease + 200) return;
        stepCounter++;
        if (stepCounter == 160) { // чтобы было раз в 8 секунд
            stepCounter = 0;
            addIq(1);
            if (iq == maximumIq) {
                addOverMaximumCounter++;
                if (addOverMaximumCounter >= 3) {
                    barActive = false;
                }
            }
            checkForStupid();
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.client;
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.network.chat.Component;
//
//public class IqHandler {
//
//    public static int maximumIq = 100;
//    public static int iq = maximumIq;
//
//    private static long lastDecrease = -99999;
//
//    public static boolean barActive = false;
//
//    public static boolean isFool = false;
//    public static boolean isMoron = false;
//    public static boolean isDumbfuck = false;
//
//    public static Component text = Component.empty();
//
//    private static int stepCounter = 0;
//    private static int addOverMaximumCounter = 0;
//
//
//    public static void decreaseFiveTower(long gameTime) {
//        if (lastDecrease == gameTime) return; // если вдруг две вышки уменьшат одновременно. Проверка не позволит этого
//        lastDecrease = gameTime;
//        if (iq > 0) {
//            iq--;
//            barActive = true;
//            Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("message.yo_trash.small_iq", iq).withColor(0xFFFF5555), true);
//            checkForStupid();
//        }
//    }
//
//    public static float getIqBarFill() {
//        return (float)iq / (float)maximumIq;
//    }
//
//    private static void checkForStupid() {
//        if (iq >= 90) {
//            isFool = false;
//            isMoron = false;
//            isDumbfuck = false;
//            text = Component.empty();
//        } else {
//            if (iq < 90) {
//                isFool = true;
//                text = Component.translatable("iq_level.yo_trash.fool");
//            }
//            if (iq < 60) {
//                isMoron = true;
//                text = Component.translatable("iq_level.yo_trash.moron");
//            } else {
//                isMoron = false;
//            }
//            if (iq < 30) {
//                isDumbfuck = true;
//                text = Component.translatable("iq_level.yo_trash.dumbfuck");
//            } else {
//                isDumbfuck = false;
//            }
//        }
//    }
//
//    public static void addIq(int amount) {
//        iq += amount;
//        if (iq > maximumIq) iq = maximumIq;
//    }
//
//    public static void tick() {
//        if (Minecraft.getInstance().level.getGameTime() < lastDecrease + 200) return;
//        stepCounter++;
//        if (stepCounter == 160) { // чтобы было раз в 8 секунд
//            stepCounter = 0;
//            addIq(1);
//            if (iq == maximumIq) {
//                addOverMaximumCounter++;
//                if (addOverMaximumCounter >= 3) {
//                    barActive = false;
//                }
//            }
//            checkForStupid();
//        }
//    }
//
//}
//? }
