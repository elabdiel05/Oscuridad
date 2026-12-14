package com.oscuridad.mod.item;

import com.oscuridad.mod.OscuridadMod;
import com.oscuridad.mod.block.ModBlocks;
import com.oscuridad.mod.block.WoodSet;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public final class ModItemGroup {
    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, OscuridadMod.id("main"), FabricCreativeModeTab.builder()
                .title(Component.translatable("itemGroup.oscuridad-mod.main"))
                .icon(() -> new ItemStack(ModItems.BLOOD_APPLE))
                .displayItems((context, entries) -> {
                    for (WoodSet set : new WoodSet[]{ModBlocks.BLOODWOOD, ModBlocks.ABYSSAL}) {
                        for (Block block : set.all()) entries.accept(block);
                    }
                    entries.accept(ModItems.BLOODWOOD_STICK);
                    entries.accept(ModItems.ABYSSAL_STICK);
                    entries.accept(ModItems.BLOOD_APPLE);
                    entries.accept(ModItems.DARK_BLUEBERRY);
                    entries.accept(ModItems.BLOOD_APPLE_SEEDS);
                    entries.accept(ModItems.DARK_BLUEBERRY_SEEDS);
                })
                .build());
    }

    private ModItemGroup() {}
}