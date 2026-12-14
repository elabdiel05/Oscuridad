package com.oscuridad.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class TrunkFruitBlock extends CocoaBlock {
    private final TagKey<Block> supportLogs;
    private final Supplier<Item> seed;

    public TrunkFruitBlock(TagKey<Block> supportLogs, Supplier<Item> seed, Properties properties) {
        super(properties);
        this.supportLogs = supportLogs;
        this.seed = seed;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.relative(state.getValue(FACING))).is(supportLogs);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(seed.get());
    }
}