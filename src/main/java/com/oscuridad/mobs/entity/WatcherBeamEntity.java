package com.oscuridad.mobs.entity;

import com.oscuridad.mobs.registry.ModEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class WatcherBeamEntity extends ThrowableProjectile {
    public WatcherBeamEntity(EntityType<? extends ThrowableProjectile> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    public WatcherBeamEntity(Level level, LivingEntity owner) {
        super(ModEntities.WATCHER_BEAM, owner.getX(), owner.getEyeY() - 0.1, owner.getZ(), level);
        this.setOwner(owner);
        this.setNoGravity(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {}

    @Override
    public void tick() {
        super.tick();
        if (this.level() instanceof ServerLevel sw) {
            sw.sendParticles(ParticleTypes.WITCH, this.getX(), this.getY(), this.getZ(), 2, 0.05, 0.05, 0.05, 0);
        }
        if (this.tickCount > 60) this.discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        if (!this.level().isClientSide() && hit.getEntity() instanceof LivingEntity target && target != this.getOwner()) {
            ServerLevel sw = (ServerLevel) this.level();
            target.hurtServer(sw, sw.damageSources().magic(), 4.0f);
            target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 80, 0));
            this.discard();
        }
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!this.level().isClientSide()) this.discard();
    }
}