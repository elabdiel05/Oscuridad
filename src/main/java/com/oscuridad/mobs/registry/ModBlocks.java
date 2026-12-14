package com.oscuridad.mobs.registry;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.block.CoagulatedBloodBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModBlocks {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Block COAGULATED_BLOOD_BLOCK = register("coagulated_blood_block", CoagulatedBloodBlock::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED)
            .strength(1.2f)
            .sound(SoundType.SLIME_BLOCK));

    public static final Block LUNG_BLOCK = register("lung_block", Block::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.TERRACOTTA_RED)
            .strength(1.0f)
            .sound(SoundType.HONEY_BLOCK));

    public static final Block ORGANIC_TISSUE_BLOCK = register("organic_tissue_block", Block::new,
        BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_RED)
            .strength(1.1f)
            .sound(SoundType.MUD));

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        Identifier id = MobsOscuridad.id(name);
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
}