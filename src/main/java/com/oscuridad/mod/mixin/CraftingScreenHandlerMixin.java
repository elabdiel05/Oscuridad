package com.oscuridad.mod.mixin;

import com.oscuridad.mod.block.ModBlocks;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CraftingMenu.class)
public abstract class CraftingScreenHandlerMixin {
    @Shadow @Final private ContainerLevelAccess access;

    @Inject(method = "stillValid", at = @At("HEAD"), cancellable = true)
    private void oscuridad$allowModTables(Player player, CallbackInfoReturnable<Boolean> cir) {
        boolean valid = this.access.evaluate((level, pos) ->
                ModBlocks.isModCraftingTable(level.getBlockState(pos))
                        && player.isWithinBlockInteractionRange(pos, 4.0), false);
        if (valid) cir.setReturnValue(true);
    }
}