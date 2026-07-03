package com.yori3o.yo_trash.common.config;


//import com.yori3o.yo_trash.common.event.Events;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.YetAnotherConfigLib;

import java.util.ArrayList;
import java.util.List;



public final class ConfigScreenFactory {

    public static Screen create(Screen parent) {
        List<ConfigCategory> categories = new ArrayList<>(
                ClientConfig.HANDLER.generateGui().categories()
        );

        /*categories.add(
                ClientConfig.HANDLER.generateGui().categories().getFirst()
        );*/

        return YetAnotherConfigLib.createBuilder()
                .title(Component.literal("Yori3o's Trash 'n Brainrot"))
                .categories(categories)
                .save(() -> {
                    ClientConfig.HANDLER.save();
                })
                .build()
                .generateScreen(parent);
            }

}
