package com.oscuridad.mod.block;

import com.oscuridad.mod.OscuridadMod;
import com.oscuridad.mod.blockentity.ModBlockEntities;
import com.oscuridad.mod.item.ModItems;
import com.oscuridad.mod.particle.ModParticles;
import com.oscuridad.mod.world.ModSaplingGenerators;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

import java.util.function.Function;

public final class ModBlocks {
    public static final TagKey<Block> BLOODWOOD_FRUIT_LOGS =
            TagKey.create(Registries.BLOCK, OscuridadMod.id("bloodwood_fruit_logs"));
    public static final TagKey<Block> ABYSSAL_FRUIT_LOGS =
            TagKey.create(Registries.BLOCK, OscuridadMod.id("abyssal_fruit_logs"));

    public static final WoodSet BLOODWOOD =
            createWoodSet("bloodwood", ModSaplingGenerators.BLOODWOOD, ModParticles.BLOOD_DRIP);
    public static final WoodSet ABYSSAL =
            createWoodSet("abyssal", ModSaplingGenerators.ABYSSAL, ModParticles.ABYSS_MOTE);

    public static final Block BLOOD_APPLE_CROP = register("blood_apple_crop",
            s -> new TrunkFruitBlock(BLOODWOOD_FRUIT_LOGS, () -> ModItems.BLOOD_APPLE_SEEDS, s),
            BlockBehaviour.Properties.ofFullCopy(Blocks.COCOA));
    public static final Block DARK_BLUEBERRY_CROP = register("dark_blueberry_crop",
            s -> new TrunkFruitBlock(ABYSSAL_FRUIT_LOGS, () -> ModItems.DARK_BLUEBERRY_SEEDS, s),
            BlockBehaviour.Properties.ofFullCopy(Blocks.COCOA));

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory,
                                  BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, OscuridadMod.id(name));
        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties.setId(key)));
    }

    private static BlockBehaviour.Properties copy(Block block) {
        return BlockBehaviour.Properties.ofFullCopy(block);
    }

    private static WoodSet createWoodSet(String n, TreeGrower generator, SimpleParticleType particle) {
        BlockSetType setType = BlockSetTypeBuilder.copyOf(BlockSetType.OAK).register(OscuridadMod.id(n));
        WoodType woodType = WoodTypeBuilder.copyOf(WoodType.OAK).register(OscuridadMod.id(n), setType);

        Block log = register(n + "_log", RotatedPillarBlock::new, copy(Blocks.OAK_LOG));
        Block strippedLog = register("stripped_" + n + "_log", RotatedPillarBlock::new, copy(Blocks.STRIPPED_OAK_LOG));
        Block wood = register(n + "_wood", RotatedPillarBlock::new, copy(Blocks.OAK_WOOD));
        Block strippedWood = register("stripped_" + n + "_wood", RotatedPillarBlock::new, copy(Blocks.STRIPPED_OAK_WOOD));
        Block planks = register(n + "_planks", Block::new, copy(Blocks.OAK_PLANKS));

        Block stairs = register(n + "_stairs",
                s -> new StairBlock(planks.defaultBlockState(), s) {}, copy(Blocks.OAK_STAIRS));
        Block slab = register(n + "_slab", SlabBlock::new, copy(Blocks.OAK_SLAB));
        Block fence = register(n + "_fence", FenceBlock::new, copy(Blocks.OAK_FENCE));
        Block fenceGate = register(n + "_fence_gate",
                s -> new FenceGateBlock(woodType, s), copy(Blocks.OAK_FENCE_GATE));
        Block door = register(n + "_door", s -> new DoorBlock(setType, s) {}, copy(Blocks.OAK_DOOR));
        Block trapdoor = register(n + "_trapdoor",
                s -> new TrapDoorBlock(setType, s) {}, copy(Blocks.OAK_TRAPDOOR));
        Block button = register(n + "_button",
                s -> new ButtonBlock(setType, 30, s) {}, copy(Blocks.OAK_BUTTON));
        Block plate = register(n + "_pressure_plate",
                s -> new PressurePlateBlock(setType, s) {}, copy(Blocks.OAK_PRESSURE_PLATE));

        Block leaves = register(n + "_leaves",
                s -> new DarkLeavesBlock(particle, s), copy(Blocks.OAK_LEAVES));
        Block sapling = register(n + "_sapling",
                s -> new SaplingBlock(generator, s) {}, copy(Blocks.OAK_SAPLING));
        Block table = register(n + "_crafting_table", DarkCraftingTableBlock::new, copy(Blocks.CRAFTING_TABLE));
        Block chest = register(n + "_chest",
                s -> new DarkChestBlock(() -> ModBlockEntities.DARK_CHEST, s), copy(Blocks.CHEST));

        return new WoodSet(n, log, strippedLog, wood, strippedWood, planks, stairs, slab, fence, fenceGate,
                door, trapdoor, button, plate, leaves, sapling, table, chest);
    }

    private static void registerBehaviors(WoodSet set) {
        StrippableBlockRegistry.register(set.log(), set.strippedLog());
        StrippableBlockRegistry.register(set.wood(), set.strippedWood());

        FlammableBlockRegistry fire = FlammableBlockRegistry.getDefaultInstance();
        for (Block b : new Block[]{set.log(), set.strippedLog(), set.wood(), set.strippedWood()}) {
            fire.add(b, 5, 5);
        }
        for (Block b : new Block[]{set.planks(), set.stairs(), set.slab(), set.fence(), set.fenceGate()}) {
            fire.add(b, 5, 20);
        }
        fire.add(set.leaves(), 30, 60);
    }

    public static void init() {
        registerBehaviors(BLOODWOOD);
        registerBehaviors(ABYSSAL);
    }

    public static boolean isModCraftingTable(BlockState state) {
        return state.is(BLOODWOOD.craftingTable()) || state.is(ABYSSAL.craftingTable());
    }

    private ModBlocks() {}
}