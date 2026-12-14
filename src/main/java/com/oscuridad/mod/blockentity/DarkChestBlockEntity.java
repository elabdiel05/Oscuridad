package com.oscuridad.mod.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DarkChestBlockEntity extends ChestBlockEntity {
    public DarkChestBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.DARK_CHEST, pos, state);
    }

    @Override
    protected Component getDefaultName() {
        return getBlockState().getBlock().getName();
    }
}