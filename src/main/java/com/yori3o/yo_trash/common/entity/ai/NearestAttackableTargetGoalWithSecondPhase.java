//? if >=26.1 {
package com.yori3o.yo_trash.common.entity.ai;


import com.yori3o.yo_trash.common.server.BossBattle;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions.Selector;



public class NearestAttackableTargetGoalWithSecondPhase<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {

    public NearestAttackableTargetGoalWithSecondPhase(final Mob mob, final Class<T> targetType, final boolean mustSee) {
        super(mob, targetType, 10, mustSee, false, (Selector)null);
    }

    @Override
    protected void findTarget() {
        if (!BossBattle.preventTargetSelect) {
            super.findTarget();
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.entity.ai;
//
//
//import java.util.function.Predicate;
//
//import com.yori3o.yo_trash.common.server.BossBattle;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.Mob;
//import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
////import net.minecraft.world.entity.ai.targeting.TargetingConditions.Selector;
//
//
//
//public class NearestAttackableTargetGoalWithSecondPhase<T extends LivingEntity> extends NearestAttackableTargetGoal<T> {
//
//    public NearestAttackableTargetGoalWithSecondPhase(final Mob mob, final Class<T> targetType, final boolean mustSee) {
//        super(mob, targetType, 10, mustSee, false, (Predicate)null);
//    }
//
//    @Override
//    protected void findTarget() {
//        if (!BossBattle.preventTargetSelect) {
//            super.findTarget();
//        }
//    }
//
//}
//? }
