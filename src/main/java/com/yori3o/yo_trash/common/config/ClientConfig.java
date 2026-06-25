package com.yori3o.yo_trash.common.config;


import net.minecraft.resources.Identifier;

import net.fabricmc.loader.api.FabricLoader;
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.AutoGen;
import dev.isxander.yacl3.config.v2.api.autogen.Boolean;
import dev.isxander.yacl3.config.v2.api.autogen.IntSlider;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;



public class ClientConfig {

    public static ConfigClassHandler<ClientConfig> HANDLER = ConfigClassHandler.createBuilder(ClientConfig.class)
            .id(Identifier.fromNamespaceAndPath(com.yori3o.yo_trash.common.YoTrash.MOD_ID, "client_config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().getConfigDir().resolve("yo_trash-client.json5"))
                    .setJson5(true)
                    .build())
            .build();
    
    @AutoGen(group = "gui", category = "client")
    @Boolean
    @SerialEntry
    public boolean showPicturesOnScreen = true;

    @AutoGen(group = "gui", category = "client")
    @IntSlider(min = 0, max = 1000, step = 1)
    @SerialEntry
    public int iqBarX = 672;

    @AutoGen(group = "gui", category = "client")
    @IntSlider(min = 0, max = 1000, step = 1)
    @SerialEntry
    public int iqBarY = 990;

    @AutoGen(group = "gui", category = "client")
    @IntSlider(min = 1, max = 5, step = 1)
    @SerialEntry
    public int iqBarScale = 1;

}