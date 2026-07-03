package com.yori3o.yo_trash.common.server.damagesource;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;



public class DamageTypes {
    
    public static final ResourceKey<DamageType> YO_TRASH_BOSS_SPELL =
        ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath("yo_trash", "boss_spell"));

}