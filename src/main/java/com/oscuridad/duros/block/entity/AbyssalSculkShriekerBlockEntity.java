package com.oscuridad.duros.block.entity;

import com.oscuridad.duros.block.AbyssalSculkShriekerBlock;
import com.oscuridad.duros.registry.ModBlockEntities;
import com.oscuridad.duros.registry.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;

public class AbyssalSculkShriekerBlockEntity extends BlockEntity {
    public static final int RANGE = 16;
    public static final int DARKNESS_TICKS = 200;
    public static final int SHRIEK_DURATION = 60;
    public static final int COOLDOWN_TICKS = 80;

    private int shriekTicks;
    private int cooldown;
    private boolean wasPowered;

    public AbyssalSculkShriekerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ABYSSAL_SCULK_SHRIEKER, pos, state);
    }

    public void startShriek(ServerLevel level, BlockPos pos, BlockState state) {
        if (this.shriekTicks > 0 || this.cooldown > 0 || !state.is(this.getBlockState().getBlock())) return;
        this.shriekTicks = SHRIEK_DURATION;
        this.cooldown = SHRIEK_DURATION + COOLDOWN_TICKS;
        level.setBlock(pos, state.setValue(AbyssalSculkShriekerBlock.SHRIEKING, true), Block.UPDATE_ALL);

        level.playSound(null, pos, SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.BLOCKS, 2.0f, 0.5f);
        level.playSound(null, pos, SoundEvents.WARDEN_HEARTBEAT, SoundSource.BLOCKS, 1.5f, 0.7f);

        for (Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(RANGE),
            p -> p.isAlive() && !p.isSpectator())) {
            player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, DARKNESS_TICKS, 0, false, false, true));
        }
        this.setChanged();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, AbyssalSculkShriekerBlockEntity be) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        boolean powered = serverLevel.hasNeighborSignal(pos);
        if (powered && !be.wasPowered) {
            be.startShriek(serverLevel, pos, state);
        }
        be.wasPowered = powered;

        if (be.cooldown > 0) be.cooldown--;

        if (be.shriekTicks > 0) {
            int t = SHRIEK_DURATION - be.shriekTicks;
            double cx = pos.getX() + 0.5;
            double cz = pos.getZ() + 0.5;
            double y = pos.getY() + 0.6 + t * 0.045;
            double radius = 0.3 + 0.55 * Math.min(1.0, t / 30.0);
            double angle = t * 0.5;

            for (int arm = 0; arm < 2; arm++) {
                double a = angle + arm * Math.PI;
                serverLevel.sendParticles(ModParticles.ABYSSAL_SHRIEK,
                    cx + Math.cos(a) * radius, y, cz + Math.sin(a) * radius,
                    0, 0.0, 1.0, 0.0, 0.02);
            }
            if (t % 5 == 0) {
                serverLevel.sendParticles(ParticleTypes.SCULK_SOUL, cx, pos.getY() + 0.7, cz, 1, 0.15, 0.0, 0.15, 0.03);
            }

            be.shriekTicks--;
            if (be.shriekTicks == 0) {
                BlockState current = serverLevel.getBlockState(pos);
                if (current.is(state.getBlock())) {
                    serverLevel.setBlock(pos, current.setValue(AbyssalSculkShriekerBlock.SHRIEKING, false), Block.UPDATE_ALL);
                }
            }
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("ShriekTicks", this.shriekTicks);
        output.putInt("Cooldown", this.cooldown);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.shriekTicks = input.getIntOr("ShriekTicks", 0);
        this.cooldown = input.getIntOr("Cooldown", 0);
    }
}