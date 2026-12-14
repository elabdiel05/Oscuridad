package com.oscuridad.mod.blockentity;

import com.oscuridad.mod.OscuridadMod;
import com.oscuridad.mod.block.ModBlocks;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ModBlockEntities {
    public static final BlockEntityType<DarkChestBlockEntity> DARK_CHEST = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            OscuridadMod.id("dark_chest"),
            FabricBlockEntityTypeBuilder.create(DarkChestBlockEntity::new,
                    ModBlocks.BLOODWOOD.chest(), ModBlocks.ABYSSAL.chest()).build());

    public static void init() {}
    private ModBlockEntities() {}
}