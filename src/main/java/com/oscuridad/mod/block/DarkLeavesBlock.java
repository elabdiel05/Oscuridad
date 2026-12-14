package com.oscuridad.mod.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class DarkLeavesBlock extends LeavesBlock {
    public static final MapCodec<DarkLeavesBlock> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    ParticleTypes.CODEC.fieldOf("particle").forGetter(b -> b.particle),
                    propertiesCodec()
            ).apply(instance, (p, props) -> new DarkLeavesBlock((SimpleParticleType) p, props))
    );

    private final SimpleParticleType particle;

    public DarkLeavesBlock(SimpleParticleType particle, Properties properties) {
        super(0.01f, properties);
        this.particle = particle;
    }

    @Override
    public MapCodec<? extends LeavesBlock> codec() {
        return CODEC;
    }

    @Override
    protected void spawnFallingLeavesParticle(Level level, BlockPos pos, RandomSource random) {
        if (random.nextInt(14) != 0) return;
        BlockPos below = pos.below();
        if (level.getBlockState(below).isSolidRender()) return;
        level.addParticle(particle,
                pos.getX() + random.nextDouble(), pos.getY() - 0.05, pos.getZ() + random.nextDouble(),
                0.0, 0.0, 0.0);
    }
}