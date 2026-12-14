package com.oscuridad.mobs.block;

import com.oscuridad.mobs.entity.ArteryEntity;
import com.oscuridad.mobs.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class CoagulatedBloodBlock extends Block {
    public CoagulatedBloodBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected void spawnAfterBreak(BlockState state, ServerLevel level, BlockPos pos, ItemStack tool, boolean dropExperience) {
        super.spawnAfterBreak(state, level, pos, tool, dropExperience);
        var silkTouch = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(Enchantments.SILK_TOUCH);
        boolean hasSilk = silkTouch.isPresent() && EnchantmentHelper.getItemEnchantmentLevel(silkTouch.get(), tool) > 0;
        if (!hasSilk) {
            int count = 1 + level.getRandom().nextInt(2);
            for (int i = 0; i < count; i++) {
                ArteryEntity artery = ModEntities.ARTERY.create(level, EntitySpawnReason.TRIGGERED);
                if (artery != null) {
                    artery.snapTo(pos.getX() + 0.5, pos.getY() + 0.1, pos.getZ() + 0.5, level.getRandom().nextFloat() * 360f, 0);
                    level.addFreshEntity(artery);
                }
            }
        }
    }
}