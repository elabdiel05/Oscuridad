package com.oscuridad.duros.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class AbyssalSculkVeinBlock extends Block {
    public static final MapCodec<AbyssalSculkVeinBlock> CODEC = simpleCodec(AbyssalSculkVeinBlock::new);

    private static final Map<Direction, BooleanProperty> PROPS = new EnumMap<>(Direction.class);
    private static final Map<Direction, VoxelShape> SHAPES = new EnumMap<>(Direction.class);

    static {
        PROPS.put(Direction.NORTH, BlockStateProperties.NORTH);
        PROPS.put(Direction.EAST, BlockStateProperties.EAST);
        PROPS.put(Direction.SOUTH, BlockStateProperties.SOUTH);
        PROPS.put(Direction.WEST, BlockStateProperties.WEST);
        PROPS.put(Direction.UP, BlockStateProperties.UP);
        PROPS.put(Direction.DOWN, BlockStateProperties.DOWN);

        SHAPES.put(Direction.DOWN, Block.box(0, 0, 0, 16, 1, 16));
        SHAPES.put(Direction.UP, Block.box(0, 15, 0, 16, 16, 16));
        SHAPES.put(Direction.NORTH, Block.box(0, 0, 0, 16, 16, 1));
        SHAPES.put(Direction.SOUTH, Block.box(0, 0, 15, 16, 16, 16));
        SHAPES.put(Direction.WEST, Block.box(0, 0, 0, 1, 16, 16));
        SHAPES.put(Direction.EAST, Block.box(15, 0, 0, 16, 16, 16));
    }

    public AbyssalSculkVeinBlock(Properties properties) {
        super(properties);
        BlockState state = this.getStateDefinition().any();
        for (BooleanProperty property : PROPS.values()) {
            state = state.setValue(property, false);
        }
        this.registerDefaultState(state);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        for (BooleanProperty property : PROPS.values()) {
            builder.add(property);
        }
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Shapes.empty();
        for (Direction direction : Direction.values()) {
            if (state.getValue(PROPS.get(direction))) {
                shape = Shapes.or(shape, SHAPES.get(direction));
            }
        }
        return shape;
    }

    private static boolean canAttach(BlockGetter level, BlockPos pos, Direction direction) {
        BlockPos neighborPos = pos.relative(direction);
        return level.getBlockState(neighborPos).isFaceSturdy(level, neighborPos, direction.getOpposite());
    }

    private static boolean hasAnyFace(BlockState state) {
        for (BooleanProperty property : PROPS.values()) {
            if (state.getValue(property)) return true;
        }
        return false;
    }

    private static boolean hasFreeFace(BlockState state) {
        for (BooleanProperty property : PROPS.values()) {
            if (!state.getValue(property)) return true;
        }
        return false;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (state.getValue(PROPS.get(direction)) && canAttach(level, pos, direction)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess tickAccess,
                                     BlockPos pos, Direction direction, BlockPos neighborPos,
                                     BlockState neighborState, RandomSource random) {
        BooleanProperty property = PROPS.get(direction);
        if (state.getValue(property) && !neighborState.isFaceSturdy(level, neighborPos, direction.getOpposite())) {
            state = state.setValue(property, false);
        }
        return hasAnyFace(state) ? state : Blocks.AIR.defaultBlockState();
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        if (context.getItemInHand().is(this.asItem())) {
            return hasFreeFace(state);
        }
        return state.canBeReplaced();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState existing = context.getLevel().getBlockState(context.getClickedPos());
        BlockState base = existing.is(this) ? existing : this.defaultBlockState();

        List<Direction> order = new ArrayList<>();
        order.add(context.getClickedFace().getOpposite());
        for (Direction direction : context.getNearestLookingDirections()) {
            if (!order.contains(direction)) order.add(direction);
        }

        for (Direction direction : order) {
            BooleanProperty property = PROPS.get(direction);
            if (!base.getValue(property) && canAttach(context.getLevel(), context.getClickedPos(), direction)) {
                return base.setValue(property, true);
            }
        }
        return null;
    }
}