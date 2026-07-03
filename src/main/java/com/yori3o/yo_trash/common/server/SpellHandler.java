package com.yori3o.yo_trash.common.server;

 
import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.server.spells.fire.FireBurstManager;
import com.yori3o.yo_trash.common.server.spells.fire.FireSpell;
import com.yori3o.yo_trash.common.server.spells.nature.NatureBoltManager;
import com.yori3o.yo_trash.common.server.spells.nature.NatureSpell;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;



public class SpellHandler {

    public static final String FIRE_SPELL_ID = "fire";
    public static final String NATURE_SPELL_ID = "nature";



    public static void spellCast(String type, BossEntity boss) {
        // --------------------------------------------------------------------------------------------------------------------
        if (type.equals(FIRE_SPELL_ID)) {

            // --- sound ---
            boss.level().playSound(null,
                boss.getX(), boss.getY(), boss.getZ(),
                SoundEvents.BLAZE_SHOOT,
                SoundSource.HOSTILE,
                1.0f,
                0.66f
            );

            // --- spell damage logic ---
            FireSpell.fireEntitiesAround(boss);

            // --- draw particles logic ---
            FireBurstManager.add(boss);
        // --------------------------------------------------------------------------------------------------------------------
        } else if (type.equals(NATURE_SPELL_ID)) { 

            // --- sound ---
            boss.level().playSound(null,
                boss.getX(), boss.getY(), boss.getZ(),
                SoundEvents.BLAZE_SHOOT,
                SoundSource.HOSTILE,
                0.90f,
                0.93f
            );

            // --- spell damage logic ---
            NatureSpell.poisonEntitiesAround(boss);

            // --- draw particles logic ---
            NatureBoltManager.add(boss);
        }
    }


    public static void tick(ServerLevel serverLevel) {
        FireBurstManager.tick(serverLevel);
        NatureBoltManager.tick(serverLevel);
    }

}