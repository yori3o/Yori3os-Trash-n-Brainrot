plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.2-fabric"

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    // Makes version- and loader-specific properties apply from `stoncutter.properties.toml`
    properties {
        tags(version, loader)
    }

    // Adds constants to Stonecutter comments (i.e. for `//? if fabric {...`)
    constants {
        match(loader, "fabric", "neoforge")
    }

    swaps["mod_version"] = "\"${properties.get<String>("mod.version")}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    swaps["target"] = "\"${current.project}\";"
    constants["release"] = properties.get<String>("mod.id") != "template"
    dependencies["fapi"] = properties.getOrNull<String>("deps.fabric_api") ?: "0"

    replacements {
        string(current.parsed >= "26.4") {
            replace("net.minecraft.world.level.block.SoundType", "net.minecraft.world.level.block.sounds.BlockSoundSets")
            replace("SoundType.", "BlockSoundSets.")
            replace("SimpleSoundInstance.forUI(bullshit.SOUND_EVENT, 1.0F)", "SimpleSoundInstance.forUI(net.minecraft.core.Holder.direct(bullshit.SOUND_EVENT))")
        }
        string(current.parsed >= "26.1") {
            replace("FMLLoader.getDist()", "FMLLoader.getCurrent().getDist()")
            replace("PacketDistributor.sendToServer(payload)", "net.neoforged.neoforge.client.network.ClientPacketDistributor.sendToServer(payload)")
        }
        string(current.parsed < "26.2") {
            replace("getInstance().gui.hud.", "getInstance().gui.")
        }
        string(current.parsed >= "26.3") {
            replace("player.hurtMarked = true", "player.syncVelocity = true")
            replace("this.owner, true);", "this.owner, true, this.getDeltaMovement());")
        }
        string(current.parsed >= "26.4") {
            replace("EntityRenderersEvent.RegisterRenderers event) {",
                "net.neoforged.neoforge.registries.RegisterEvent event) {\n" +
                    "        if (!event.getRegistryKey().equals(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER)) return;")
            replace("event.registerEntityRenderer(EntityRegistry.BOSS_ENTITY.get(), BossRenderer::new);", "event.register(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(EntityRegistry.BOSS_ENTITY.get()), () -> (net.minecraft.client.renderer.entity.EntityRendererProvider<com.yori3o.yo_trash.common.entity.BossEntity>) BossRenderer::new);")
            replace("event.registerEntityRenderer(EntityRegistry.BOSS_PROJECTILE.get(), BossProjectileRenderer::new);", "event.register(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(EntityRegistry.BOSS_PROJECTILE.get()), () -> (net.minecraft.client.renderer.entity.EntityRendererProvider<com.yori3o.yo_trash.common.entity.BossProjectile>) BossProjectileRenderer::new);")
        }
        string(current.parsed >= "26.4") {
            replace("RegisterGuiLayersEvent", "RegisterHudLayersEvent")
        }
        string(current.parsed >= "26.3") {
            replace("InputConstants.Type.KEYSYM", "InputConstants.Type.KEYBOARD")
        }
        string(current.parsed >= "26.4") {
            replace("net.minecraft.client.renderer.RenderPipelines", "net.minecraft.client.renderer.pipeline.RenderPipelines")
            replace("RenderPipelines.GUI_TEXTURED", "net.minecraft.client.gui.GuiPipeline.TEXTURED")
            replace("FFFWidget::render", "gui -> FFFWidget.render(gui, gui.deltaTracker())")
            replace("IqBarWidget::extractRenderState", "gui -> IqBarWidget.extractRenderState(gui, gui.deltaTracker())")
        }
        string(current.parsed < "26.1") {
            replace("Identifier", "ResourceLocation")
            replace("IqBarWidget::extractRenderState", "IqBarWidget::render")
            replace("event.location()", "event.getLocation()")
            replace("ServerTickEvents.START_LEVEL_TICK", "ServerTickEvents.START_WORLD_TICK")
            replace("PayloadTypeRegistry.clientboundPlay()", "PayloadTypeRegistry.playS2C()")
            replace("PayloadTypeRegistry.serverboundPlay()", "PayloadTypeRegistry.playC2S()")
            replace("net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents", "net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents")
            replace("net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab", "net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup")
            replace("FabricCreativeModeTab.builder()", "FabricItemGroup.builder()")
            replace("CreativeModeTabEvents.modifyOutputEvent", "ItemGroupEvents.modifyEntriesEvent")
            replace("KeyMappingHelper", "KeyBindingHelper")
            replace("client.keymapping.v1", "client.keybinding.v1")
            replace(".registerKeyMapping(keyMapping);", ".registerKeyBinding(keyMapping);")
            replace("FMLEnvironment.getDist()", "FMLEnvironment.dist")
        }
    }
}

tasks.register("buildAll") {
    group = "build"
    dependsOn(subprojects.map { ":${it.name}:buildAndCollect" })
}
