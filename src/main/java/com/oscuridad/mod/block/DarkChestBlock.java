package com.oscuridad.mod.block;

import com.mojang.serialization.MapCodec;
import com.oscuridad.mod.blockentity.DarkChestBlockEntity;
import com.oscuridad.mod.blockentity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class DarkChestBlock extends ChestBlock {
    public static final MapCodec<DarkChestBlock> CODEC =
            simpleCodec(s -> new DarkChestBlock(() -> ModBlockEntities.DARK_CHEST, s));

    public DarkChestBlock(Supplier<BlockEntityType<? extends ChestBlockEntity>> type, Properties properties) {
        super(type, SoundEvents.CHEST_OPEN, SoundEvents.CHEST_CLOSE, properties);
    }

    @Override
    public MapCodec<? extends ChestBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DarkChestBlockEntity(pos, state);
    }
}