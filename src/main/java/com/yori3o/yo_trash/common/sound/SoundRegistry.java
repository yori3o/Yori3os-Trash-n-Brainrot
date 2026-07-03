package com.yori3o.yo_trash.common.sound;


import com.yori3o.yo_trash.impl.PlatformSoundRegistry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;



public class SoundRegistry {

    
    public static final SoundEvent MUSIC_AFTER_BOSS = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("yo_trash", "music_after_boss_battle"));
    
    public static final SoundEvent FROG = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "frog"));
    public static final SoundEvent FISH = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "fish"));
    public static final SoundEvent FLY = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "fly"));
    
    public static final SoundEvent COMIN_OUT = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("yo_trash", "music_disc.comin_out"));
    public static final SoundEvent SWF_REMIX = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("yo_trash", "music_disc.swf_remix"));
    public static final SoundEvent BOSS_BATTLE = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("yo_trash", "music_disc.boss_battle"));
    public static final SoundEvent BOSS_BATTLE_2 = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("yo_trash", "music_disc.boss_battle_2"));
    
    public static final ResourceKey<JukeboxSong> COMIN_OUT_RK = ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath("yo_trash", "comin_out"));
    public static final ResourceKey<JukeboxSong> SWF_REMIX_RK = ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath("yo_trash", "swf_remix"));
    public static final ResourceKey<JukeboxSong> BOSS_BATTLE_RK = ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath("yo_trash", "boss_battle"));
    public static final ResourceKey<JukeboxSong> BOSS_BATTLE_2_RK = ResourceKey.create(Registries.JUKEBOX_SONG, Identifier.fromNamespaceAndPath("yo_trash", "boss_battle_2"));


    public static void register() {
        PlatformSoundRegistry.registerSound(MUSIC_AFTER_BOSS);

        PlatformSoundRegistry.registerSound(FROG);
        PlatformSoundRegistry.registerSound(FISH);
        PlatformSoundRegistry.registerSound(FLY);
        
        PlatformSoundRegistry.registerSound(COMIN_OUT);
        PlatformSoundRegistry.registerSound(SWF_REMIX);
        PlatformSoundRegistry.registerSound(BOSS_BATTLE);
        PlatformSoundRegistry.registerSound(BOSS_BATTLE_2);
    }

}