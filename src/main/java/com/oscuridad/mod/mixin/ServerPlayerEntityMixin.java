package com.oscuridad.mod.mixin;

import com.oscuridad.mod.effect.SoulboundHolder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerEntityMixin {

    @Inject(method = "restoreFrom", at = @At("TAIL"))
    private void oscuridad$restore(ServerPlayer oldPlayer, boolean alive, CallbackInfo ci) {
        if (alive || !((SoulboundHolder) oldPlayer).oscuridad$isSoulSaved()) return;

        ServerPlayer self = (ServerPlayer) (Object) this;
        self.getInventory().replaceWith(oldPlayer.getInventory());
        self.experienceLevel = oldPlayer.experienceLevel;
        self.totalExperience = oldPlayer.totalExperience;
        self.experienceProgress = oldPlayer.experienceProgress;
        self.setScore(oldPlayer.getScore());
        self.displayClientMessage(Component.translatable("message.oscuridad-mod.soulbound_consumed")
                .withStyle(ChatFormatting.DARK_RED), true);
    }
}