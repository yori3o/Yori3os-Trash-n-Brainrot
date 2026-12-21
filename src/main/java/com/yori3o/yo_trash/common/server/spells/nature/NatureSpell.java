//? if >=26.1 {
package com.yori3o.yo_trash.common.server.spells.nature;


import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.server.damagesource.DamageTypes;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;



public class NatureSpell {

    public static void poisonEntitiesAround(BossEntity boss) {
        double range = 20;
        double radius = 2;

        for (LivingEntity entity : boss.level().getEntitiesOfClass(LivingEntity.class, boss.getBoundingBox().inflate(range))) {
            if (entity == boss) continue;

            if (entity.getFirstPassenger() == boss) continue;

            if (isInNatureCylinder(boss, entity, range, radius)) {

                //float damage = (float)(boss.getAttributeValue(AttributeRegistry.NATURE_SPELL_DAMAGE));

                entity.hurtServer((ServerLevel)boss.level(), boss.damageSources().source(DamageTypes.YO_TRASH_BOSS_SPELL, boss), 7.0f);
                entity.addEffect(new MobEffectInstance(
                    MobEffects.POISON,
                    100,
                    0,
                    false,
                    true
                ));
            }
        }
    }


    public static boolean isInNatureCylinder(BossEntity boss, LivingEntity target,
                                         double range, double radius) {

        Vec3 start = boss.position().add(0, 1.0, 0);
        Vec3 dir = boss.getLookAngle().normalize();

        Vec3 targetPos = target.position().add(0, target.getBbHeight() * 0.5, 0);
        Vec3 rel = targetPos.subtract(start);

        double forward = rel.dot(dir);
        if (forward < 0 || forward > range) return false;

        // расстояние от точки до оси луча:
        Vec3 projected = dir.scale(forward);
        Vec3 perpendicular = rel.subtract(projected);

        return perpendicular.lengthSqr() <= radius * radius;
    }




}
//? } else {
//package com.yori3o.yo_trash.common.server.spells.nature;
//
//
//import com.yori3o.yo_trash.common.entity.BossEntity;
//import com.yori3o.yo_trash.common.server.damagesource.DamageTypes;
//
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.phys.Vec3;
//
//
//
//public class NatureSpell {
//
//    public static void poisonEntitiesAround(BossEntity boss) {
//        double range = 20;
//        double radius = 2;
//
//        for (LivingEntity entity : boss.level().getEntitiesOfClass(LivingEntity.class, boss.getBoundingBox().inflate(range))) {
//            if (entity == boss) continue;
//
//            if (entity.getFirstPassenger() == boss) continue;
//
//            if (isInNatureCylinder(boss, entity, range, radius)) {
//
//                //float damage = (float)(boss.getAttributeValue(AttributeRegistry.NATURE_SPELL_DAMAGE));
//
//                entity.hurt(boss.damageSources().source(DamageTypes.YO_TRASH_BOSS_SPELL, boss), 7.0f);
//                entity.addEffect(new MobEffectInstance(
//                    MobEffects.POISON,
//                    100,
//                    0,
//                    false,
//                    true
//                ));
//            }
//        }
//    }
//
//
//    public static boolean isInNatureCylinder(BossEntity boss, LivingEntity target,
//                                         double range, double radius) {
//
//        Vec3 start = boss.position().add(0, 1.0, 0);
//        Vec3 dir = boss.getLookAngle().normalize();
//
//        Vec3 targetPos = target.position().add(0, target.getBbHeight() * 0.5, 0);
//        Vec3 rel = targetPos.subtract(start);
//
//        double forward = rel.dot(dir);
//        if (forward < 0 || forward > range) return false;
//
//        // расстояние от точки до оси луча:
//        Vec3 projected = dir.scale(forward);
//        Vec3 perpendicular = rel.subtract(projected);
//
//        return perpendicular.lengthSqr() <= radius * radius;
//    }
//
//
//
//
//}
//? }
