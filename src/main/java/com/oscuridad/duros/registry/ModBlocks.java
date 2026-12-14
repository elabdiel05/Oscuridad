package com.oscuridad.duros.registry;

import com.oscuridad.duros.BloquesDurosOscuridad;
import com.oscuridad.duros.block.AbyssalSculkCatalystBlock;
import com.oscuridad.duros.block.AbyssalSculkSensorBlock;
import com.oscuridad.duros.block.AbyssalSculkShriekerBlock;
import com.oscuridad.duros.block.AbyssalSculkVeinBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModBlocks {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Block ABYSSAL_DEEPSLATE = register("abyssal_deepslate", Block::new,
        stone(3.0f, SoundType.DEEPSLATE));

    public static final Block POLISHED_ABYSSAL_DEEPSLATE = register("polished_abyssal_deepslate", Block::new,
        stone(3.5f, SoundType.POLISHED_DEEPSLATE));
    public static final Block POLISHED_ABYSSAL_DEEPSLATE_STAIRS = stairs("polished_abyssal_deepslate_stairs", POLISHED_ABYSSAL_DEEPSLATE);
    public static final Block POLISHED_ABYSSAL_DEEPSLATE_SLAB = slab("polished_abyssal_deepslate_slab", POLISHED_ABYSSAL_DEEPSLATE);
    public static final Block POLISHED_ABYSSAL_DEEPSLATE_WALL = wall("polished_abyssal_deepslate_wall", POLISHED_ABYSSAL_DEEPSLATE);

    public static final Block ABYSSAL_DEEPSLATE_BRICKS = register("abyssal_deepslate_bricks", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS));
    public static final Block ABYSSAL_DEEPSLATE_BRICKS_STAIRS = stairs("abyssal_deepslate_bricks_stairs", ABYSSAL_DEEPSLATE_BRICKS);
    public static final Block ABYSSAL_DEEPSLATE_BRICKS_SLAB = slab("abyssal_deepslate_bricks_slab", ABYSSAL_DEEPSLATE_BRICKS);
    public static final Block ABYSSAL_DEEPSLATE_BRICKS_WALL = wall("abyssal_deepslate_bricks_wall", ABYSSAL_DEEPSLATE_BRICKS);

    public static final Block ABYSSAL_DEEPSLATE_TILES = register("abyssal_deepslate_tiles", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_TILES));
    public static final Block ABYSSAL_DEEPSLATE_TILES_STAIRS = stairs("abyssal_deepslate_tiles_stairs", ABYSSAL_DEEPSLATE_TILES);
    public static final Block ABYSSAL_DEEPSLATE_TILES_SLAB = slab("abyssal_deepslate_tiles_slab", ABYSSAL_DEEPSLATE_TILES);
    public static final Block ABYSSAL_DEEPSLATE_TILES_WALL = wall("abyssal_deepslate_tiles_wall", ABYSSAL_DEEPSLATE_TILES);

    public static final Block CHISELED_ABYSSAL_DEEPSLATE = register("chiseled_abyssal_deepslate", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS));

    public static final Block BLOODY_DEEPSLATE_BRICKS = register("bloody_deepslate_bricks", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS).mapColor(MapColor.COLOR_RED));
    public static final Block BLOODY_DEEPSLATE_BRICKS_STAIRS = stairs("bloody_deepslate_bricks_stairs", BLOODY_DEEPSLATE_BRICKS);
    public static final Block BLOODY_DEEPSLATE_BRICKS_SLAB = slab("bloody_deepslate_bricks_slab", BLOODY_DEEPSLATE_BRICKS);
    public static final Block BLOODY_DEEPSLATE_BRICKS_WALL = wall("bloody_deepslate_bricks_wall", BLOODY_DEEPSLATE_BRICKS);

    public static final Block BLOODY_DEEPSLATE_TILES = register("bloody_deepslate_tiles", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_TILES).mapColor(MapColor.COLOR_RED));
    public static final Block BLOODY_DEEPSLATE_TILES_STAIRS = stairs("bloody_deepslate_tiles_stairs", BLOODY_DEEPSLATE_TILES);
    public static final Block BLOODY_DEEPSLATE_TILES_SLAB = slab("bloody_deepslate_tiles_slab", BLOODY_DEEPSLATE_TILES);
    public static final Block BLOODY_DEEPSLATE_TILES_WALL = wall("bloody_deepslate_tiles_wall", BLOODY_DEEPSLATE_TILES);

    public static final Block BLEEDING_DEEPSLATE = register("bleeding_deepslate", Block::new,
        stone(3.5f, SoundType.DEEPSLATE).mapColor(MapColor.COLOR_RED).lightLevel(state -> 2));

    public static final Block ABYSSAL_REINFORCED_DEEPSLATE = register("abyssal_reinforced_deepslate", Block::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(50.0f, 1200.0f)
            .sound(SoundType.DEEPSLATE));

    public static final Block DARK_CITY_BRICKS = register("dark_city_bricks", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS));
    public static final Block DARK_CITY_BRICKS_STAIRS = stairs("dark_city_bricks_stairs", DARK_CITY_BRICKS);
    public static final Block DARK_CITY_BRICKS_SLAB = slab("dark_city_bricks_slab", DARK_CITY_BRICKS);
    public static final Block DARK_CITY_BRICKS_WALL = wall("dark_city_bricks_wall", DARK_CITY_BRICKS);

    public static final Block DARK_CITY_PILLAR = register("dark_city_pillar", RotatedPillarBlock::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS));
    public static final Block CHISELED_DARK_CITY_STONE = register("chiseled_dark_city_stone", Block::new,
        stone(3.5f, SoundType.DEEPSLATE_BRICKS));

    public static final Block ABYSSAL_SCULK = register("abyssal_sculk", Block::new,
        BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).strength(0.6f).sound(SoundType.SCULK));

    public static final Block ABYSSAL_SCULK_VEIN = register("abyssal_sculk_vein", AbyssalSculkVeinBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .strength(0.2f)
            .sound(SoundType.SCULK_VEIN)
            .noCollision()
            .noOcclusion()
            .replaceable()
            .pushReaction(PushReaction.DESTROY));

    public static final Block ABYSSAL_SCULK_CATALYST = register("abyssal_sculk_catalyst", AbyssalSculkCatalystBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .strength(3.0f, 3.0f)
            .sound(SoundType.SCULK_CATALYST)
            .lightLevel(state -> 6));

    public static final Block ABYSSAL_SCULK_SENSOR = register("abyssal_sculk_sensor", AbyssalSculkSensorBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .strength(1.5f)
            .sound(SoundType.SCULK_SENSOR)
            .lightLevel(state -> 1)
            .noOcclusion());

    public static final Block ABYSSAL_SCULK_SHRIEKER = register("abyssal_sculk_shrieker", AbyssalSculkShriekerBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .strength(3.0f, 3.0f)
            .sound(SoundType.SCULK_SHRIEKER)
            .noOcclusion());

    private static BlockBehaviour.Properties stone(float hardness, SoundType sounds) {
        return BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BLACK)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(hardness, 6.0f)
            .sound(sounds);
    }

    private static Block stairs(String name, Block base) {
        return register(name, settings -> new StairBlock(base.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static Block slab(String name, Block base) {
        return register(name, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static Block wall(String name, Block base) {
        return register(name, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Identifier id = BloquesDurosOscuridad.id(name);

        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        Block block = factory.apply(properties.setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        BlockItem item = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        ITEMS.add(item);

        return block;
    }

    public static void init() {}
    private ModBlocks() {}
}