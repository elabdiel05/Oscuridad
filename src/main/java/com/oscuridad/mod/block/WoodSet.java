package com.oscuridad.mod.block;

import net.minecraft.world.level.block.Block;
import java.util.List;

public record WoodSet(
        String name,
        Block log, Block strippedLog, Block wood, Block strippedWood,
        Block planks, Block stairs, Block slab, Block fence, Block fenceGate,
        Block door, Block trapdoor, Block button, Block pressurePlate,
        Block leaves, Block sapling, Block craftingTable, Block chest
) {
    public List<Block> all() {
        return List.of(log, strippedLog, wood, strippedWood, planks, stairs, slab, fence, fenceGate,
                door, trapdoor, button, pressurePlate, leaves, sapling, craftingTable, chest);
    }
}