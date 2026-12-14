package com.oscuridad.mod.item;

import com.oscuridad.mod.OscuridadMod;
import com.oscuridad.mod.block.ModBlocks;
import com.oscuridad.mod.block.WoodSet;
import com.oscuridad.mod.effect.ModEffects;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.level.block.Block;

import java.util.function.Function;

public final class ModItems {
    private static final int SOULBOUND_TICKS = 36_000;
    private static final int NIGHT_VISION_TICKS = 6_000;

    public static final Item BLOODWOOD_STICK = register("bloodwood_stick", Item::new, new Item.Properties());
    public static final Item ABYSSAL_STICK = register("abyssal_stick", Item::new, new Item.Properties());

    public static final Item BLOOD_APPLE = register("blood_apple", Item::new, new Item.Properties().food(
            food(4, 0.6f),
            consumable(new MobEffectInstance(ModEffects.SOULBOUND, SOULBOUND_TICKS))));
    public static final Item DARK_BLUEBERRY = register("dark_blueberry", Item::new, new Item.Properties().food(
            food(2, 0.3f),
            consumable(new MobEffectInstance(MobEffects.NIGHT_VISION, NIGHT_VISION_TICKS))));

    public static final Item BLOOD_APPLE_SEEDS = register("blood_apple_seeds",
            s -> new FruitSeedItem(ModBlocks.BLOOD_APPLE_CROP, ModBlocks.BLOODWOOD_FRUIT_LOGS, s),
            new Item.Properties());
    public static final Item DARK_BLUEBERRY_SEEDS = register("dark_blueberry_seeds",
            s -> new FruitSeedItem(ModBlocks.DARK_BLUEBERRY_CROP, ModBlocks.ABYSSAL_FRUIT_LOGS, s),
            new Item.Properties());

    static {
        registerBlockItems(ModBlocks.BLOODWOOD);
        registerBlockItems(ModBlocks.ABYSSAL);
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodComponentBuilder(nutrition, saturation).build();
    }

    private static class FoodComponentBuilder {
        private final FoodProperties.Builder b;
        FoodComponentBuilder(int n, float s) { b = new FoodProperties.Builder().nutrition(n).saturationModifier(s).alwaysEdible(); }
        FoodProperties build() { return b.build(); }
    }

    private static Consumable consumable(MobEffectInstance effect) {
        return Consumables.defaultFood().onConsume(new ApplyStatusEffectsConsumeEffect(effect)).build();
    }

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, OscuridadMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    private static void registerBlockItems(WoodSet set) {
        for (Block block : set.all()) {
            String name = BuiltInRegistries.BLOCK.getKey(block).getPath();
            Item item = register(name,
                    s -> block == set.door() ? new DoubleHighBlockItem(block, s) : new BlockItem(block, s),
                    new Item.Properties().useBlockDescriptionPrefix());
            Item.BY_BLOCK.put(block, item);
        }
    }

    public static void init() {
        FuelRegistryEvents.BUILD.register((builder, context) -> {
            builder.add(BLOODWOOD_STICK, 100);
            builder.add(ABYSSAL_STICK, 100);
        });

        CompostingChanceRegistry compost = CompostingChanceRegistry.INSTANCE;
        for (WoodSet set : new WoodSet[]{ModBlocks.BLOODWOOD, ModBlocks.ABYSSAL}) {
            compost.add(set.leaves().asItem(), 0.3f);
            compost.add(set.sapling().asItem(), 0.3f);
        }
        compost.add(BLOOD_APPLE, 0.65f);
        compost.add(DARK_BLUEBERRY, 0.65f);
        compost.add(BLOOD_APPLE_SEEDS, 0.3f);
        compost.add(DARK_BLUEBERRY_SEEDS, 0.3f);
    }

    private ModItems() {}
}