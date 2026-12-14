package com.oscuridad.mobs.entity;

import com.oscuridad.mobs.network.CarapaceSyncPayload;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

public class BoneCarapaceEntity extends Monster {
    private UUID grabbedPlayerId = null;
    private float escapeProgress = 0.0f;
    private int grabCooldown = 0;
    private int drainTimer = 0;

    public BoneCarapaceEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 10;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 24.0)
            .add(Attributes.MOVEMENT_SPEED, 0.34)
            .add(Attributes.ATTACK_DAMAGE, 4.0)
            .add(Attributes.ARMOR, 6.0)
            .add(Attributes.FOLLOW_RANGE, 22.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.9));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public boolean isGrabbing(Player player) {
        return grabbedPlayerId != null && grabbedPlayerId.equals(player.getUUID());
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit && target instanceof ServerPlayer player && grabbedPlayerId == null && grabCooldown <= 0) {
            grabbedPlayerId = player.getUUID();
            escapeProgress = 0.0f;
            drainTimer = 0;
            this.playSound(SoundEvents.SPIDER_STEP, 1.4f, 0.5f);
            ServerPlayNetworking.send(player, new CarapaceSyncPayload(true, escapeProgress));
        }
        return hit;
    }

    public void onPlayerMashSpace(ServerPlayer player) {
        if (!isGrabbing(player)) return;
        escapeProgress = Math.min(1.0f, escapeProgress + 0.13f);
        if (escapeProgress >= 1.0f) {
            releasePlayer(player, true);
        } else {
            ServerPlayNetworking.send(player, new CarapaceSyncPayload(true, escapeProgress));
        }
    }

    private void releasePlayer(ServerPlayer player, boolean escaped) {
        grabbedPlayerId = null;
        escapeProgress = 0.0f;
        grabCooldown = 200;
        ServerPlayNetworking.send(player, new CarapaceSyncPayload(false, 0.0f));
        if (escaped && this.level() instanceof ServerLevel sw) {
            Vec3 push = this.position().subtract(player.position()).normalize().scale(0.9);
            this.push(push.x, 0.35, push.z);
            this.hurtServer(sw, sw.damageSources().playerAttack(player), 8.0f);
            this.playSound(SoundEvents.ITEM_BREAK.value().value(), 1.2f, 0.8f);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) return;
        ServerLevel sw = (ServerLevel) this.level();

        if (grabCooldown > 0) grabCooldown--;

        if (grabbedPlayerId != null) {
            Player p = sw.getPlayerByUUID(grabbedPlayerId);
            if (!(p instanceof ServerPlayer player) || !player.isAlive() || this.distanceToSqr(player) > 16.0) {
                if (p instanceof ServerPlayer sp) releasePlayer(sp, false);
                else grabbedPlayerId = null;
                return;
            }
            this.snapTo(player.getX(), player.getY() + 0.3, player.getZ(), player.getYRot(), 0);
            player.setDeltaMovement(0, Math.min(0, player.getDeltaMovement().y), 0);
            player.hurtMarked = true;
            player.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 10, 10, false, false));

            if (++drainTimer >= 30) {
                drainTimer = 0;
                player.hurtServer(sw, sw.damageSources().mobAttack(this), 1.5f);
            }
            if (this.tickCount % 5 == 0) {
                ServerPlayNetworking.send(player, new CarapaceSyncPayload(true, escapeProgress));
            }
        }
    }

    @Override
    public void die(DamageSource source) {
        if (grabbedPlayerId != null && this.level() instanceof ServerLevel sw) {
            Player p = sw.getPlayerByUUID(grabbedPlayerId);
            if (p instanceof ServerPlayer sp) {
                ServerPlayNetworking.send(sp, new CarapaceSyncPayload(false, 0.0f));
            }
        }
        super.die(source);
    }
}