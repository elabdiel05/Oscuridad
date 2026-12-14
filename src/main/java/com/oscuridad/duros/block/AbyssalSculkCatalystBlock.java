package com.oscuridad.duros.block;

import com.mojang.serialization.MapCodec;
import com.oscuridad.duros.registry.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class AbyssalSculkCatalystBlock extends Block {
    public static final MapCodec<AbyssalSculkCatalystBlock> CODEC = simpleCodec(AbyssalSculkCatalystBlock::new);

    public AbyssalSculkCatalystBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(10) == 0) {
            double x = pos.getX() + 0.2 + random.nextDouble() * 0.6;
            double z = pos.getZ() + 0.2 + random.nextDouble() * 0.6;
            level.addParticle(ModParticles.ABYSSAL_VIBRATION, x, pos.getY() + 1.05, z, 0.0, 0.03, 0.0);
        }
        if (random.nextInt(40) == 0) {
            level.addParticle(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 0.0, 0.04, 0.0);
        }
    }
}