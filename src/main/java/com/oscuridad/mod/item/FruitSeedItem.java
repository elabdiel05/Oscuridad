package com.oscuridad.mod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

public class FruitSeedItem extends Item {
    private final Block crop;
    private final TagKey<Block> logs;

    public FruitSeedItem(Block crop, TagKey<Block> logs, Properties properties) {
        super(properties);
        this.crop = crop;
        this.logs = logs;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos logPos = context.getClickedPos();
        Direction side = context.getClickedFace();

        if (!side.getAxis().isHorizontal() || !level.getBlockState(logPos).is(logs)) {
            return InteractionResult.PASS;
        }
        BlockPos target = logPos.relative(side);
        if (!level.getBlockState(target).isAir()) {
            return InteractionResult.PASS;
        }
        Player player = context.getPlayer();
        if (player != null && !player.mayUseItemAt(target, side, context.getItemInHand())) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            BlockState state = crop.defaultBlockState().setValue(CocoaBlock.FACING, side.getOpposite());
            level.setBlock(target, state, Block.UPDATE_ALL);
            level.gameEvent(GameEvent.BLOCK_PLACE, target, GameEvent.Context.of(player, state));
            level.playSound(null, target, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS, 1.0f, 0.8f);
            context.getItemInHand().consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }
}