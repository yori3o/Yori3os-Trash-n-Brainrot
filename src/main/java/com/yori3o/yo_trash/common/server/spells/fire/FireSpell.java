//? if >=26.1 {
package com.yori3o.yo_trash.common.server.spells.fire;


import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.server.damagesource.DamageTypes;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.List;



public class FireSpell {

    public static void fireEntitiesAround(BossEntity boss) {
        final double RADIUS = 9;

        AABB box = boss.getBoundingBox().inflate(RADIUS);

        List<LivingEntity> targets = boss.level().getEntitiesOfClass(
                LivingEntity.class,
                box,
                e -> e != boss && e.isAlive()
        );

        for (LivingEntity entity : targets) {

            if (entity.getFirstPassenger() == boss) continue;

            if (entity.distanceTo(boss) <= RADIUS) {

                //float damage = (float)(boss.getAttributeValue(AttributeRegistry.FIRE_SPELL_DAMAGE));

                entity.hurtServer((ServerLevel)boss.level(), boss.damageSources().source(DamageTypes.YO_TRASH_BOSS_SPELL, boss), 12.0f);
                entity.setRemainingFireTicks(40);
            }
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.server.spells.fire;
//
//
//import com.yori3o.yo_trash.common.entity.BossEntity;
//import com.yori3o.yo_trash.common.server.damagesource.DamageTypes;
//
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.phys.AABB;
//
//import java.util.List;
//
//
//
//public class FireSpell {
//
//    public static void fireEntitiesAround(BossEntity boss) {
//        final double RADIUS = 9;
//
//        AABB box = boss.getBoundingBox().inflate(RADIUS);
//
//        List<LivingEntity> targets = boss.level().getEntitiesOfClass(
//                LivingEntity.class,
//                box,
//                e -> e != boss && e.isAlive()
//        );
//
//        for (LivingEntity entity : targets) {
//
//            if (entity.getFirstPassenger() == boss) continue;
//
//            if (entity.distanceTo(boss) <= RADIUS) {
//
//                //float damage = (float)(boss.getAttributeValue(AttributeRegistry.FIRE_SPELL_DAMAGE));
//
//                entity.hurt(boss.damageSources().source(DamageTypes.YO_TRASH_BOSS_SPELL, boss), 12.0f);
//                entity.setRemainingFireTicks(40);
//            }
//        }
//    }
//
//}
//? }
