//? if >=26.1 {
package com.yori3o.yo_trash.impl;


import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;



public class PlatformSoundRegistry {

    public static void registerSound(Identifier id, SoundEvent event) {
        Registry.register(BuiltInRegistries.SOUND_EVENT, id, event);
    }

    public static void registerSound(SoundEvent event) {
        Registry.register(BuiltInRegistries.SOUND_EVENT, event.location(), event);
    }

}

//? } else {
//package com.yori3o.yo_trash.impl;
//
//import net.minecraft.core.Registry;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.sounds.SoundEvent;
//
//public class PlatformSoundRegistry {
//
//    public static void registerSound(SoundEvent event) {
//        Registry.register(BuiltInRegistries.SOUND_EVENT, event.getLocation(), event);
//    }
//
//}
//? }
