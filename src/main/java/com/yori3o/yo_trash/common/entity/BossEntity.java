//? if >=26.1 {
package com.yori3o.yo_trash.common.entity;


import com.yori3o.yo_trash.common.entity.ai.NearestAttackableTargetGoalWithSecondPhase;
import com.yori3o.yo_trash.common.network.ServerSender;
import com.yori3o.yo_trash.common.server.BossBattle;
import com.yori3o.yo_trash.common.server.SpellHandler;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;



public class BossEntity extends Monster {


    private final ServerBossEvent bossEvent = new ServerBossEvent(Mth.createInsecureUUID(this.random),
            this.getDisplayName(),
            BossEvent.BossBarColor.PINK,
            BossEvent.BossBarOverlay.PROGRESS);

    //public boolean keepAlive = false;
    public boolean secondPhase = false;
    public boolean thirdPhase = false;
    public BlockPos posOfAltar = new BlockPos(0, 0, 0);

    private int closeSpellCooldown = 80;
    private int rangedSpellCooldown = 240;

    private int ticksWithoutTarget = 0;


    public BossEntity(EntityType<? extends BossEntity> type, Level level) {
        super((EntityType<? extends Monster>) type, level);
        this.xpReward = 200;
    }

    @Override
    public void tick() {
        /*if (!this.level().isClientSide()) {
            if (!keepAlive) {
                this.discard();
            }
        }*/
        super.tick();

        if (!this.level().isClientSide()) {
            if (closeSpellCooldown > 0) closeSpellCooldown--;
            if (rangedSpellCooldown > 0) rangedSpellCooldown--;

            LivingEntity target = getTarget();

            if (target != null) {
                double distance = this.distanceTo(target);

                // Ближнее заклинание
                if (distance <= 8 && closeSpellCooldown <= 0) {
                    SpellHandler.spellCast(SpellHandler.FIRE_SPELL_ID, this);
                    closeSpellCooldown = 100; // 5 секунд (20 тиков = 1 сек)
                }

                // Дальнее
                if (distance > 8 && distance <= 20 && rangedSpellCooldown <= 0) {
                    if (target.getHealth() > 8) {
                        this.lookAt(target, 90, 90);
                        SpellHandler.spellCast(SpellHandler.NATURE_SPELL_ID, this);
                    }
                    rangedSpellCooldown = 300;
                }
                ticksWithoutTarget = 0;
            } else {
                ticksWithoutTarget++;
                /*if (ticksWithoutTarget >= 160) {
                    //BossBattle.beforeAttractionAttack();
                    level().playSound(null,
                    getX(), getY(), getZ(),
                    SoundEvents.CROSSBOW_LOADING_START,
                    SoundSource.PLAYERS,
                    0.90f,
                    0.93f
                );
                }*/
                if (ticksWithoutTarget >= 200) {
                    BossBattle.attractionAttack();
                    ticksWithoutTarget = 0;
                }
            }
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1000.0)
                .add(Attributes.FOLLOW_RANGE, 30.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.ARMOR, 10.0D)
                .add(Attributes.ATTACK_DAMAGE, 12.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.addBehaviourGoals();
    }

    protected void addBehaviourGoals() {
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, false));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoalWithSecondPhase<>(this, Player.class, true));
    }

    @Override
    public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
        Entity sourceEntity = source.getDirectEntity();
        if (sourceEntity instanceof AbstractArrow || sourceEntity instanceof WindCharge) {
            if (level.getRandom().nextFloat() < 0.5f) return false;
        }
        if (sourceEntity instanceof BossProjectile) {
            return false;
        }
        secondPhase = (this.getHealth() - damage <= this.getMaxHealth() * 0.5f);
        if (secondPhase) {
            if (!BossBattle.battle) {
                BossBattle.set(posOfAltar, level, this);
            }
            BossBattle.startSecondPhase();
            thirdPhase = (this.getHealth() - damage <= this.getMaxHealth() * 0.25f);
            if (thirdPhase) {
                BossBattle.startThirdPhase();
            }
        } else {
            BossBattle.secondPhase = false;
        }
        return super.hurtServer(level, source, damage);
    }

    @Override
    public void remove(final RemovalReason reason) {
        if (reason == RemovalReason.KILLED) {
            BossBattle.bossKilled();
        }
        super.remove(reason);
    }


    @Override
    protected void addAdditionalSaveData(ValueOutput tag) {
        tag.putInt("hook_pos_x", this.getPosX());
        tag.putInt("hook_pos_y", this.getPosY());
        tag.putInt("hook_pos_z", this.getPosZ());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput tag) {
        this.setBlockPos(new BlockPos(tag.getInt("hook_pos_x").get(), tag.getInt("hook_pos_y").get(), tag.getInt("hook_pos_z").get()));
    }

    // --- Block Pos ---
    public int getPosX() {
        return this.posOfAltar.getX();
    }
    public int getPosY() {
        return this.posOfAltar.getY();
    }
    public int getPosZ() {
        return this.posOfAltar.getZ();
    }
    public BlockPos getBlockPos() {
        return this.posOfAltar;
    }
    public void setBlockPos(BlockPos bp) {
        this.posOfAltar = bp;
    }

    @Override
    protected void customServerAiStep(ServerLevel serverLevel) {
        super.customServerAiStep(serverLevel);
        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
        ServerSender.bossEventUse(player, true, secondPhase);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
        ServerSender.bossEventUse(player, false, false);
    }

    @Override
    public void checkDespawn() {
        if (this.level().getDifficulty() == Difficulty.PEACEFUL && !this.getType().isAllowedInPeaceful()) {
            this.discard();
        }
    }

    protected SoundEvent getAmbientSound() {
        return SoundEvents.SALMON_AMBIENT;
    }

    protected SoundEvent getHurtSound(final DamageSource source) {
        return SoundEvents.SALMON_HURT;
    }

    protected SoundEvent getDeathSound() {
        return SoundEvents.VILLAGER_DEATH;
    }

    //? if <26.4 {
    @Override
    public boolean canBeAffected(final MobEffectInstance newEffect) {
        return newEffect.is(MobEffects.POISON) ? false : super.canBeAffected(newEffect);
    }
    //? }


    @Override
    public boolean canUsePortal(final boolean ignorePassenger) {
        return false;
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }
}
//? } else {
//package com.yori3o.yo_trash.common.entity;
//
//
//import com.yori3o.yo_trash.common.entity.ai.NearestAttackableTargetGoalWithSecondPhase;
//import com.yori3o.yo_trash.common.network.ServerSender;
//import com.yori3o.yo_trash.common.server.BossBattle;
//import com.yori3o.yo_trash.common.server.SpellHandler;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.nbt.CompoundTag;
//import net.minecraft.server.level.ServerBossEvent;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.sounds.SoundEvent;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.util.Mth;
//import net.minecraft.world.BossEvent;
//import net.minecraft.world.Difficulty;
//import net.minecraft.world.damagesource.DamageSource;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
//import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
//import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
//import net.minecraft.world.entity.monster.Monster;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.entity.projectile.AbstractArrow;
//import net.minecraft.world.entity.projectile.windcharge.WindCharge;
//import net.minecraft.world.level.Level;
//
//
//
//public class BossEntity extends Monster {
//
//
//    private final ServerBossEvent bossEvent = new ServerBossEvent(
//            this.getDisplayName(),
//            BossEvent.BossBarColor.PINK,
//            BossEvent.BossBarOverlay.PROGRESS);
//
//    //public boolean keepAlive = false;
//    public boolean secondPhase = false;
//    public boolean thirdPhase = false;
//    public BlockPos posOfAltar = new BlockPos(0, 0, 0);
//
//    private int closeSpellCooldown = 80;
//    private int rangedSpellCooldown = 240;
//
//    private int ticksWithoutTarget = 0;
//
//
//    public BossEntity(EntityType<? extends BossEntity> type, Level level) {
//        super((EntityType<? extends Monster>) type, level);
//        this.xpReward = 200;
//    }
//
//    @Override
//    public void tick() {
//        /*if (!this.level().isClientSide()) {
//            if (!keepAlive) {
//                this.discard();
//            }
//        }*/
//        super.tick();
//
//        if (!this.level().isClientSide()) {
//            if (closeSpellCooldown > 0) closeSpellCooldown--;
//            if (rangedSpellCooldown > 0) rangedSpellCooldown--;
//
//            LivingEntity target = getTarget();
//
//            if (target != null) {
//                double distance = this.distanceTo(target);
//
//                // Ближнее заклинание
//                if (distance <= 8 && closeSpellCooldown <= 0) {
//                    SpellHandler.spellCast(SpellHandler.FIRE_SPELL_ID, this);
//                    closeSpellCooldown = 100; // 5 секунд (20 тиков = 1 сек)
//                }
//
//                // Дальнее
//                if (distance > 8 && distance <= 20 && rangedSpellCooldown <= 0) {
//                    if (target.getHealth() > 8) {
//                        this.lookAt(target, 90, 90);
//                        SpellHandler.spellCast(SpellHandler.NATURE_SPELL_ID, this);
//                    }
//                    rangedSpellCooldown = 300;
//                }
//                ticksWithoutTarget = 0;
//            } else {
//                ticksWithoutTarget++;
//                /*if (ticksWithoutTarget >= 160) {
//                    //BossBattle.beforeAttractionAttack();
//                    level().playSound(null,
//                    getX(), getY(), getZ(),
//                    SoundEvents.CROSSBOW_LOADING_START,
//                    SoundSource.PLAYERS,
//                    0.90f,
//                    0.93f
//                );
//                }*/
//                if (ticksWithoutTarget >= 200) {
//                    BossBattle.attractionAttack();
//                    ticksWithoutTarget = 0;
//                }
//            }
//        }
//    }
//
//    public static AttributeSupplier.Builder createAttributes() {
//        return Monster.createMonsterAttributes()
//                .add(Attributes.MAX_HEALTH, 1000.0)
//                .add(Attributes.FOLLOW_RANGE, 30.0D)
//                .add(Attributes.KNOCKBACK_RESISTANCE, 10.0)
//                .add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE, 10.0)
//                .add(Attributes.MOVEMENT_SPEED, 0.24)
//                .add(Attributes.ARMOR, 10.0D)
//                .add(Attributes.ATTACK_DAMAGE, 12.0);
//    }
//
//    @Override
//    protected void registerGoals() {
//        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
//        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
//        this.addBehaviourGoals();
//    }
//
//    protected void addBehaviourGoals() {
//        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.0D, false));
//        this.targetSelector.addGoal(2, new NearestAttackableTargetGoalWithSecondPhase<>(this, Player.class, true));
//    }
//
//    @Override
//    public boolean hurt(final DamageSource source, final float damage) {
//        Entity sourceEntity = source.getDirectEntity();
//        if (sourceEntity instanceof AbstractArrow || sourceEntity instanceof WindCharge) {
//            if (level().getRandom().nextFloat() < 0.5f) return false;
//        }
//        if (sourceEntity instanceof BossProjectile) {
//            return false;
//        }
//        secondPhase = (this.getHealth() - damage <= this.getMaxHealth() * 0.5f);
//        if (secondPhase) {
//            if (!BossBattle.battle) {
//                BossBattle.set(posOfAltar, level(), this);
//            }
//            BossBattle.startSecondPhase();
//            thirdPhase = (this.getHealth() - damage <= this.getMaxHealth() * 0.25f);
//            if (thirdPhase) {
//                BossBattle.startThirdPhase();
//            }
//        } else {
//            BossBattle.secondPhase = false;
//        }
//        return super.hurt(source, damage);
//    }
//
//    @Override
//    public void remove(final RemovalReason reason) {
//        if (reason == RemovalReason.KILLED) {
//            BossBattle.bossKilled();
//        }
//        super.remove(reason);
//    }
//
//
//    @Override
//    public void addAdditionalSaveData(CompoundTag tag) {
//        tag.putInt("hook_pos_x", this.getPosX());
//        tag.putInt("hook_pos_y", this.getPosY());
//        tag.putInt("hook_pos_z", this.getPosZ());
//    }
//
//    @Override
//    public void readAdditionalSaveData(CompoundTag tag) {
//        this.setBlockPos(new BlockPos(tag.getInt("hook_pos_x"), tag.getInt("hook_pos_y"), tag.getInt("hook_pos_z")));
//    }
//
//    // --- Block Pos ---
//    public int getPosX() {
//        return this.posOfAltar.getX();
//    }
//    public int getPosY() {
//        return this.posOfAltar.getY();
//    }
//    public int getPosZ() {
//        return this.posOfAltar.getZ();
//    }
//    public BlockPos getBlockPos() {
//        return this.posOfAltar;
//    }
//    public void setBlockPos(BlockPos bp) {
//        this.posOfAltar = bp;
//    }
//
//    @Override
//    protected void customServerAiStep() {
//        super.customServerAiStep();
//        this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
//    }
//
//    @Override
//    public void startSeenByPlayer(ServerPlayer player) {
//        super.startSeenByPlayer(player);
//        this.bossEvent.addPlayer(player);
//        ServerSender.bossEventUse(player, true, secondPhase);
//    }
//
//    @Override
//    public void stopSeenByPlayer(ServerPlayer player) {
//        super.stopSeenByPlayer(player);
//        this.bossEvent.removePlayer(player);
//        ServerSender.bossEventUse(player, false, false);
//    }
//
//    @Override
//    public void checkDespawn() {
//        if (this.level().getDifficulty() == Difficulty.PEACEFUL) {
//            this.discard();
//        }
//    }
//
//    protected SoundEvent getAmbientSound() {
//        return SoundEvents.SALMON_AMBIENT;
//    }
//
//    protected SoundEvent getHurtSound(final DamageSource source) {
//        return SoundEvents.SALMON_HURT;
//    }
//
//    protected SoundEvent getDeathSound() {
//        return SoundEvents.VILLAGER_DEATH;
//    }
//
//    @Override
//    public boolean canBeAffected(final MobEffectInstance newEffect) {
//        return newEffect.is(MobEffects.POISON) ? false : super.canBeAffected(newEffect);
//    }
//
//    @Override
//    public boolean canUsePortal(final boolean ignorePassenger) {
//        return false;
//    }
//
//    @Override
//    protected Entity.MovementEmission getMovementEmission() {
//        return Entity.MovementEmission.NONE;
//    }
//}
//? }
