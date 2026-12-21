//? if >=26.1 {
package com.yori3o.yo_trash.common.entity;


import com.yori3o.yo_trash.common.init.EntityRegistry;
import com.yori3o.yo_trash.common.server.BossBattle;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;



public class BossProjectile extends Projectile {


    private static final EntityDataAccessor<Integer> STATE =
            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> MAX_DISTANCE =
            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<BlockPos> VELOCITY =
            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.BLOCK_POS);

    public Vec3 startPos;

    private Vec3 velocity = new Vec3(1, 0, 1);
    private double maxDistance = 10;

    public static final int TELEGRAPH = 0;
    public static final int FLYING = 1;

    //private int telegraphProgress = 0;

    private static final int TELEGRAPH_TICKS = 30;
    private boolean telegraphSpawned = false;

    private int telegraphTicks = TELEGRAPH_TICKS;



    public BossProjectile(EntityType<? extends BossProjectile> type, Level level) {
        super((EntityType<? extends Projectile>) type, level);
        this.setNoGravity(true);
    }

    public BossProjectile(Level level, Vec3 velocity, double maxDistance) {
        this(EntityRegistry.BOSS_PROJECTILE.get(), level);

        this.velocity = velocity;
        this.maxDistance = maxDistance;
        //LoggerUtil.info("maxDistance " + maxDistance);
        setVelocity(new BlockPos((int)velocity.x, (int)velocity.y, (int)velocity.z));
        setMaxDistance((float)maxDistance);
    }




    @Override
    public void tick() {
        HitResult result = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        super.tick();
        if (this.isRemoved()) return;

        if (result.getType() != HitResult.Type.MISS && this.isAlive()) {
            this.hitTargetOrDeflectSelf(result);
        }
        this.setPos(this.position().add(this.getDeltaMovement()));

        if (level().isClientSide()) {
            if (getState() == TELEGRAPH) {

                if (!telegraphSpawned) {
                    telegraphSpawned = true;

                    spawnTelegraphParticles();
                }
                return;
            }

            if (getState() == FLYING && tickCount % 3 == 0) {
                level().addParticle(
                    ParticleTypes.FLAME,
                    this.getX(), this.getY(), this.getZ(),
                    getVelocity().getX(), 0, getVelocity().getZ()
                );
            }

        } else {
            if (getState() == TELEGRAPH) {
                if (--telegraphTicks <= 0) {
                    setState(FLYING);
                    setDeltaMovement(velocity);
                    /*LoggerUtil.info("setDeltaMovement(velocity);");
                    LoggerUtil.info(velocity.toString());
                    LoggerUtil.info(getDeltaMovement().toString());*/
                }

                return;
            }
            if (getState() == FLYING) {
                if (startPos != null && position().distanceToSqr(startPos) >= maxDistance * maxDistance) {
                    discard();
                    return;
                }
            }
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(STATE, TELEGRAPH);
        builder.define(MAX_DISTANCE, 10f);
        builder.define(VELOCITY, new BlockPos(1, 0, 1));
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected boolean canHitEntity(Entity entity) {

        if (!entity.isAlive()) return false;

        return entity instanceof LivingEntity;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (!level().isClientSide()) {
            Entity target = result.getEntity();

            if (target instanceof LivingEntity living) {
                if (BossBattle.boss != null) {
                    DamageSource source = this.damageSources().thrown(this, BossBattle.boss);

                    living.hurtServer((ServerLevel)this.level(), source, 16);
                }
            }
        }
    }

    @Override
    protected void onHit(final HitResult hitResult) {
      HitResult.Type type = hitResult.getType();
      if (type == HitResult.Type.ENTITY) {
         EntityHitResult entityHitResult = (EntityHitResult)hitResult;
         Entity entityHit = entityHitResult.getEntity();
         if (entityHit.is(EntityTypeTags.REDIRECTABLE_PROJECTILE) && entityHit instanceof Projectile) {
            Projectile projectile = (Projectile)entityHit;
            projectile.deflect(ProjectileDeflection.AIM_DEFLECT, this.getOwner(), this.owner, true);
         }

         this.onHitEntity(entityHitResult);
         this.level().gameEvent(GameEvent.PROJECTILE_LAND, hitResult.getLocation(), Context.of(this, (BlockState)null));
      }

   }

    @Override
    public void setPos(double x, double y, double z) {
        super.setPos(x, y, z);
    }


    // --- state ---
    private void setState(int state) {
        this.entityData.set(STATE, state);
    }
    public int getState() {
        return this.entityData.get(STATE);
    }

    // --- max distance ---
    private void setMaxDistance(float maxDistance) {
        this.entityData.set(MAX_DISTANCE, maxDistance);
    }
    public float getMaxDistance() {
        return this.entityData.get(MAX_DISTANCE);
    }

    // --- velocity ---
    private void setVelocity(BlockPos velocity) {
        this.entityData.set(VELOCITY, velocity);
    }
    public BlockPos getVelocity() {
        return this.entityData.get(VELOCITY);
    }




    private void spawnTelegraphParticles() {

        int points = (int)(getMaxDistance() * 2);

        //LoggerUtil.info("spawn particles " + points);

        for (int i = 0; i < points; i++) {

            double distance = i * 0.5;

            level().addParticle(
                    ParticleTypes.END_ROD,
                    getX() + getVelocity().getX() * distance,
                    getY(),
                    getZ() + getVelocity().getZ() * distance,
                    0,
                    0,
                    0
            );
        }
    }


    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.0D;
    }

    @Override
    public boolean shouldRender(double camX, double camY, double camZ) {
        return false;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    public boolean canUsePortal(boolean ignorePassenger) {
        return false;
    }
}
//? } else {
//package com.yori3o.yo_trash.common.entity;
//
//
//import com.yori3o.yo_trash.common.init.EntityRegistry;
//import com.yori3o.yo_trash.common.server.BossBattle;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.particles.ParticleTypes;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.damagesource.DamageSource;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.projectile.Projectile;
//import net.minecraft.world.entity.projectile.ProjectileDeflection;
//import net.minecraft.world.entity.projectile.ProjectileUtil;
//import net.minecraft.world.level.Level;
//import net.minecraft.network.syncher.EntityDataAccessor;
//import net.minecraft.network.syncher.EntityDataSerializers;
//import net.minecraft.network.syncher.SynchedEntityData;
//import net.minecraft.tags.EntityTypeTags;
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.world.level.gameevent.GameEvent;
//import net.minecraft.world.level.gameevent.GameEvent.Context;
//import net.minecraft.world.phys.EntityHitResult;
//import net.minecraft.world.phys.HitResult;
//import net.minecraft.world.phys.Vec3;
//
//
//
//public class BossProjectile extends Projectile {
//
//
//    private static final EntityDataAccessor<Integer> STATE =
//            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.INT);
//    private static final EntityDataAccessor<Float> MAX_DISTANCE =
//            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.FLOAT);
//    private static final EntityDataAccessor<BlockPos> VELOCITY =
//            SynchedEntityData.defineId(BossProjectile.class, EntityDataSerializers.BLOCK_POS);
//
//    public Vec3 startPos;
//
//    private Vec3 velocity = new Vec3(1, 0, 1);
//    private double maxDistance = 10;
//
//    public static final int TELEGRAPH = 0;
//    public static final int FLYING = 1;
//
//    //private int telegraphProgress = 0;
//
//    private static final int TELEGRAPH_TICKS = 30;
//    private boolean telegraphSpawned = false;
//
//    private int telegraphTicks = TELEGRAPH_TICKS;
//
//
//
//    public BossProjectile(EntityType<? extends BossProjectile> type, Level level) {
//        super((EntityType<? extends Projectile>) type, level);
//        this.setNoGravity(true);
//    }
//
//    public BossProjectile(Level level, Vec3 velocity, double maxDistance) {
//        this(EntityRegistry.BOSS_PROJECTILE.get(), level);
//
//        this.velocity = velocity;
//        this.maxDistance = maxDistance;
//        //LoggerUtil.info("maxDistance " + maxDistance);
//        setVelocity(new BlockPos((int)velocity.x, (int)velocity.y, (int)velocity.z));
//        setMaxDistance((float)maxDistance);
//    }
//
//
//
//
//    @Override
//    public void tick() {
//        HitResult result = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
//        super.tick();
//        if (this.isRemoved()) return;
//
//        if (result.getType() != HitResult.Type.MISS && this.isAlive()) {
//            this.hitTargetOrDeflectSelf(result);
//        }
//        this.setPos(this.position().add(this.getDeltaMovement()));
//
//        if (level().isClientSide()) {
//            if (getState() == TELEGRAPH) {
//
//                if (!telegraphSpawned) {
//                    telegraphSpawned = true;
//
//                    spawnTelegraphParticles();
//                }
//                return;
//            }
//
//            if (getState() == FLYING && tickCount % 3 == 0) {
//                level().addParticle(
//                    ParticleTypes.FLAME,
//                    this.getX(), this.getY(), this.getZ(),
//                    getVelocity().getX(), 0, getVelocity().getZ()
//                );
//            }
//
//        } else {
//            if (getState() == TELEGRAPH) {
//                if (--telegraphTicks <= 0) {
//                    setState(FLYING);
//                    setDeltaMovement(velocity);
//                    /*LoggerUtil.info("setDeltaMovement(velocity);");
//                    LoggerUtil.info(velocity.toString());
//                    LoggerUtil.info(getDeltaMovement().toString());*/
//                }
//
//                return;
//            }
//            if (getState() == FLYING) {
//                if (startPos != null && position().distanceToSqr(startPos) >= maxDistance * maxDistance) {
//                    discard();
//                    return;
//                }
//            }
//        }
//    }
//
//    @Override
//    protected void defineSynchedData(SynchedEntityData.Builder builder) {
//        builder.define(STATE, TELEGRAPH);
//        builder.define(MAX_DISTANCE, 10f);
//        builder.define(VELOCITY, new BlockPos(1, 0, 1));
//    }
//
//    @Override
//    public boolean fireImmune() {
//        return true;
//    }
//
//    @Override
//    protected boolean canHitEntity(Entity entity) {
//
//        if (!entity.isAlive()) return false;
//
//        return entity instanceof LivingEntity;
//    }
//
//    @Override
//    protected void onHitEntity(EntityHitResult result) {
//        if (!level().isClientSide()) {
//            Entity target = result.getEntity();
//
//            if (target instanceof LivingEntity living) {
//                if (BossBattle.boss != null) {
//                    DamageSource source = this.damageSources().thrown(this, BossBattle.boss);
//
//                    living.hurt(source, 16);
//                }
//            }
//        }
//    }
//
//    @Override
//    protected void onHit(final HitResult hitResult) {
//      HitResult.Type type = hitResult.getType();
//      if (type == HitResult.Type.ENTITY) {
//         EntityHitResult entityHitResult = (EntityHitResult)hitResult;
//         Entity entityHit = entityHitResult.getEntity();
//         if (entityHit.getType().is(EntityTypeTags.REDIRECTABLE_PROJECTILE) && entityHit instanceof Projectile) {
//            Projectile projectile = (Projectile)entityHit;
//            projectile.deflect(ProjectileDeflection.AIM_DEFLECT, this.getOwner(), this.getOwner(), true);
//         }
//
//         this.onHitEntity(entityHitResult);
//         this.level().gameEvent(GameEvent.PROJECTILE_LAND, hitResult.getLocation(), Context.of(this, (BlockState)null));
//      }
//
//   }
//
//    @Override
//    public void setPos(double x, double y, double z) {
//        super.setPos(x, y, z);
//    }
//
//
//    // --- state ---
//    private void setState(int state) {
//        this.entityData.set(STATE, state);
//    }
//    public int getState() {
//        return this.entityData.get(STATE);
//    }
//
//    // --- max distance ---
//    private void setMaxDistance(float maxDistance) {
//        this.entityData.set(MAX_DISTANCE, maxDistance);
//    }
//    public float getMaxDistance() {
//        return this.entityData.get(MAX_DISTANCE);
//    }
//
//    // --- velocity ---
//    private void setVelocity(BlockPos velocity) {
//        this.entityData.set(VELOCITY, velocity);
//    }
//    public BlockPos getVelocity() {
//        return this.entityData.get(VELOCITY);
//    }
//
//
//
//
//    private void spawnTelegraphParticles() {
//
//        int points = (int)(getMaxDistance() * 2);
//
//        //LoggerUtil.info("spawn particles " + points);
//
//        for (int i = 0; i < points; i++) {
//
//            double distance = i * 0.5;
//
//            level().addParticle(
//                    ParticleTypes.END_ROD,
//                    getX() + getVelocity().getX() * distance,
//                    getY(),
//                    getZ() + getVelocity().getZ() * distance,
//                    0,
//                    0,
//                    0
//            );
//        }
//    }
//
//
//    @Override
//    protected Entity.MovementEmission getMovementEmission() {
//        return Entity.MovementEmission.NONE;
//    }
//
//    @Override
//    protected double getDefaultGravity() {
//        return 0.0D;
//    }
//
//    @Override
//    public boolean shouldRender(double camX, double camY, double camZ) {
//        return false;
//    }
//
//    @Override
//    public boolean shouldBeSaved() {
//        return false;
//    }
//
//    @Override
//    public boolean canUsePortal(boolean ignorePassenger) {
//        return false;
//    }
//}
//? }
