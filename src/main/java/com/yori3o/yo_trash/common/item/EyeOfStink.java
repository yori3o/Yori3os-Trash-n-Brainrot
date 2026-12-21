//? if >=26.1 {
package com.yori3o.yo_trash.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;



public class EyeOfStink extends Item {
    public EyeOfStink(Item.Properties properties) {
        super(properties);
    }

    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
        return 0;
    }

    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        if (level instanceof ServerLevel) {
            BlockPos nearestMapFeature = ((ServerLevel)level).findNearestMapStructure(TagKey.create(Registries.STRUCTURE, Identifier.fromNamespaceAndPath("yo_trash", "eye_of_stink_located")), player.blockPosition(), 100, false);
            if (nearestMapFeature == null) {
                return InteractionResult.CONSUME;
            }

            EyeOfEnder eyeOfEnder = new EyeOfEnder(level, player.getX(), player.getY(0.5D), player.getZ());
            eyeOfEnder.setItem(itemStack);
            eyeOfEnder.signalTo(Vec3.atLowerCornerOf(nearestMapFeature));
            level.gameEvent(GameEvent.PROJECTILE_SHOOT, eyeOfEnder.position(), Context.of(player));
            level.addFreshEntity(eyeOfEnder);

            float pitch = Mth.lerp(level.getRandom().nextFloat(), 0.33F, 0.5F);
            level.playSound((Entity)null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDER_EYE_LAUNCH, SoundSource.NEUTRAL, 1.0F, pitch);
            itemStack.consume(1, player);
            player.awardStat(Stats.ITEM_USED.get(this));
        }

        return InteractionResult.SUCCESS_SERVER;
    }

}
//? } else {
//package com.yori3o.yo_trash.common.item;
//
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.InteractionResultHolder;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.entity.projectile.EyeOfEnder;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.gameevent.GameEvent;
//import net.minecraft.world.level.gameevent.GameEvent.Context;
//import net.minecraft.world.phys.Vec3;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.sounds.SoundSource;
//import net.minecraft.stats.Stats;
//import net.minecraft.tags.TagKey;
//import net.minecraft.util.Mth;
//
//
//
//public class EyeOfStink extends Item {
//    public EyeOfStink(Item.Properties properties) {
//        super(properties);
//    }
//
//    public int getUseDuration(final ItemStack itemStack, final LivingEntity user) {
//        return 0;
//    }
//
//    public InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand hand) {
//        ItemStack itemStack = player.getItemInHand(hand);
//        player.startUsingItem(hand);
//        if (level instanceof ServerLevel) {
//            BlockPos nearestMapFeature = ((ServerLevel)level).findNearestMapStructure(TagKey.create(Registries.STRUCTURE, ResourceLocation.fromNamespaceAndPath("yo_trash", "eye_of_stink_located")), player.blockPosition(), 100, false);
//            if (nearestMapFeature == null) {
//                return InteractionResultHolder.consume(itemStack);
//            }
//
//            EyeOfEnder eyeOfEnder = new EyeOfEnder(level, player.getX(), player.getY(0.5D), player.getZ());
//            eyeOfEnder.setItem(itemStack);
//            eyeOfEnder.signalTo(nearestMapFeature);
//            level.gameEvent(GameEvent.PROJECTILE_SHOOT, eyeOfEnder.position(), Context.of(player));
//            level.addFreshEntity(eyeOfEnder);
//
//            float pitch = Mth.lerp(level.getRandom().nextFloat(), 0.33F, 0.5F);
//            level.playSound((Player)null, player.getX(), player.getY(), player.getZ(), SoundEvents.ENDER_EYE_LAUNCH, SoundSource.NEUTRAL, 1.0F, pitch);
//            itemStack.consume(1, player);
//            player.awardStat(Stats.ITEM_USED.get(this));
//        }
//
//        return InteractionResultHolder.success(itemStack);
//    }
//
//}
//? }
