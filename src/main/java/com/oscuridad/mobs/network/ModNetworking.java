package com.oscuridad.mobs.network;

import com.oscuridad.mobs.entity.BoneCarapaceEntity;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public final class ModNetworking {
    public static void registerCommon() {
        PayloadTypeRegistry.clientboundPlay().register(CarapaceSyncPayload.ID, CarapaceSyncPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(CarapaceMashPayload.ID, CarapaceMashPayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(CarapaceMashPayload.ID, (payload, context) -> {
            ServerPlayer player = context.player();
            context.server().execute(() -> {
                player.level().getEntitiesOfClass(
                    BoneCarapaceEntity.class,
                    player.getBoundingBox().inflate(3.0),
                    c -> c.isGrabbing(player)
                ).forEach(carapace -> carapace.onPlayerMashSpace(player));
            });
        });
    }
}