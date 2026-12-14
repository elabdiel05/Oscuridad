package com.oscuridad.duros.registry;

import com.oscuridad.duros.BloquesDurosOscuridad;
import com.oscuridad.duros.block.entity.AbyssalSculkSensorBlockEntity;
import com.oscuridad.duros.block.entity.AbyssalSculkShriekerBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ModBlockEntities {
    public static final BlockEntityType<AbyssalSculkSensorBlockEntity> ABYSSAL_SCULK_SENSOR = register(
        "abyssal_sculk_sensor",
        FabricBlockEntityTypeBuilder.create(AbyssalSculkSensorBlockEntity::new, ModBlocks.ABYSSAL_SCULK_SENSOR).build());

    public static final BlockEntityType<AbyssalSculkShriekerBlockEntity> ABYSSAL_SCULK_SHRIEKER = register(
        "abyssal_sculk_shrieker",
        FabricBlockEntityTypeBuilder.create(AbyssalSculkShriekerBlockEntity::new, ModBlocks.ABYSSAL_SCULK_SHRIEKER).build());

    private static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType<T> type) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, BloquesDurosOscuridad.id(name), type);
    }

    public static void init() {}
    private ModBlockEntities() {}
}