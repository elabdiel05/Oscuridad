package com.oscuridad.mobs.registry;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.item.BandageItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public final class ModItems {
    public static final List<Item> ITEMS = new ArrayList<>();

    public static final Item BANDAGE = register("bandage", s -> new BandageItem(s.stacksTo(16), false));
    public static final Item GOLDEN_BANDAGE = register("golden_bandage", s -> new BandageItem(s.stacksTo(16), true));

    public static final Item BRAIN_ITEM = register("brain_item", Item::new);
    public static final Item LUNG_ITEM = register("lung_item", Item::new);
    public static final Item ORGANIC_TISSUE_ITEM = register("organic_tissue_item", Item::new);

    public static Item SONIC_LARVA_SPAWN_EGG;
    public static Item ARTERY_SPAWN_EGG;
    public static Item ABYSSAL_BRAIN_SPAWN_EGG;
    public static Item ABYSSAL_WATCHER_SPAWN_EGG;
    public static Item BONE_CARAPACE_SPAWN_EGG;

    public static Item register(String name, Function<Item.Properties, Item> factory) {
        Identifier id = MobsOscuridad.id(name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        Item item = factory.apply(new Item.Properties().setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        ITEMS.add(item);
        return item;
    }

    public static void registerSpawnEggs() {
        SONIC_LARVA_SPAWN_EGG = register("sonic_larva_spawn_egg", s -> new SpawnEggItem(s.spawnEgg(ModEntities.SONIC_LARVA)));
        ARTERY_SPAWN_EGG = register("artery_spawn_egg", s -> new SpawnEggItem(s.spawnEgg(ModEntities.ARTERY)));
        ABYSSAL_BRAIN_SPAWN_EGG = register("abyssal_brain_spawn_egg", s -> new SpawnEggItem(s.spawnEgg(ModEntities.ABYSSAL_BRAIN)));
        ABYSSAL_WATCHER_SPAWN_EGG = register("abyssal_watcher_spawn_egg", s -> new SpawnEggItem(s.spawnEgg(ModEntities.ABYSSAL_WATCHER)));
        BONE_CARAPACE_SPAWN_EGG = register("bone_carapace_spawn_egg", s -> new SpawnEggItem(s.spawnEgg(ModEntities.BONE_CARAPACE)));
    }

    public static void init() { registerSpawnEggs(); }
}