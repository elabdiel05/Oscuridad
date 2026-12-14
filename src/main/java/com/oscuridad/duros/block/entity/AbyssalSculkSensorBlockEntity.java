package com.oscuridad.duros.block.entity;

import com.oscuridad.duros.block.AbyssalSculkSensorBlock;
import com.oscuridad.duros.registry.ModBlockEntities;
import com.oscuridad.duros.registry.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class AbyssalSculkSensorBlockEntity extends BlockEntity {
    public static final int RANGE = 8;
    public static final int ACTIVE_TICKS = 40;

    private int cooldown;
    private final Map<UUID, Vec3> lastSeen = new HashMap<>();

    public AbyssalSculkSensorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ABYSSAL_SCULK_SENSOR, pos, state);
    }

    public void trigger(ServerLevel level, BlockPos pos, BlockState state, int power) {
        if (this.cooldown > 0 || !state.is(this.getBlockState().getBlock())) return;
        level.setBlock(pos, state.setValue(AbyssalSculkSensorBlock.POWER, Mth.clamp(power, 1, 15)), Block.UPDATE_ALL);
        this.cooldown = ACTIVE_TICKS;

        double x = pos.getX() + 0.5;
        double y = pos.getY() + 0.8;
        double z = pos.getZ() + 0.5;
        level.playSound(null, pos, SoundEvents.SCULK_CLICKING, SoundSource.BLOCKS, 1.0f, 0.6f);
        level.sendParticles(ModParticles.ABYSSAL_VIBRATION, x, y, z, 14, 0.35, 0.15, 0.35, 0.02);
        level.sendParticles(ParticleTypes.SCULK_SOUL, x, y, z, 2, 0.2, 0.1, 0.2, 0.02);
        this.setChanged();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, AbyssalSculkSensorBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        if (be.cooldown > 0) {
            be.cooldown--;
            if (be.cooldown == 0) {
                be.lastSeen.clear();
                BlockState current = serverLevel.getBlockState(pos);
                if (current.is(state.getBlock()) && current.getValue(AbyssalSculkSensorBlock.POWER) > 0) {
                    serverLevel.setBlock(pos, current.setValue(AbyssalSculkSensorBlock.POWER, 0), Block.UPDATE_ALL);
                    serverLevel.playSound(null, pos, SoundEvents.SCULK_CLICKING_STOP, SoundSource.BLOCKS, 1.0f, 0.6f);
                }
            } else if (be.cooldown % 8 == 0) {
                serverLevel.sendParticles(ModParticles.ABYSSAL_VIBRATION,
                    pos.getX() + 0.5, pos.getY() + 0.9, pos.getZ() + 0.5, 3, 0.3, 0.1, 0.3, 0.01);
            }
            return;
        }

        if (serverLevel.getGameTime() % 4 != 0) return;

        AABB area = new AABB(pos).inflate(RANGE);
        List<LivingEntity> entities = serverLevel.getEntitiesOfClass(LivingEntity.class, area,
            e -> e.isAlive() && !e.isSpectator() && !e.isSteppingCarefully());

        Vec3 center = Vec3.atCenterOf(pos);
        Set<UUID> present = new HashSet<>();
        double closest = Double.MAX_VALUE;
        boolean moved = false;

        for (LivingEntity entity : entities) {
            present.add(entity.getUUID());
            Vec3 now = entity.position();
            Vec3 previous = be.lastSeen.put(entity.getUUID(), now);
            if (previous != null && previous.distanceToSqr(now) > 0.01) {
                double distance = now.distanceTo(center);
                if (distance <= RANGE && distance < closest) {
                    closest = distance;
                    moved = true;
                }
            }
        }
        be.lastSeen.keySet().retainAll(present);

        if (moved) {
            int power = Mth.clamp(15 - (int) (closest * 1.7), 1, 15);
            be.trigger(serverLevel, pos, serverLevel.getBlockState(pos), power);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("Cooldown", this.cooldown);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.cooldown = input.getIntOr("Cooldown", 0);
    }
}