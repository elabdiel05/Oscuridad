package com.oscuridad.mobs.client;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.client.model.OrganicMobModel;
import com.oscuridad.mobs.client.renderer.SimpleOrganicRenderer;
import com.oscuridad.mobs.network.CarapaceMashPayload;
import com.oscuridad.mobs.network.CarapaceSyncPayload;
import com.oscuridad.mobs.registry.ModEntities;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.ChatFormatting;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.network.chat.Component;

public class MobsOscuridadClient {
    public static final ModelLayerLocation LARVA_LAYER = new ModelLayerLocation(MobsOscuridad.id("sonic_larva"), "main");
    public static final ModelLayerLocation ARTERY_LAYER = new ModelLayerLocation(MobsOscuridad.id("artery"), "main");
    public static final ModelLayerLocation BRAIN_LAYER = new ModelLayerLocation(MobsOscuridad.id("abyssal_brain"), "main");
    public static final ModelLayerLocation WATCHER_LAYER = new ModelLayerLocation(MobsOscuridad.id("abyssal_watcher"), "main");
    public static final ModelLayerLocation CARAPACE_LAYER = new ModelLayerLocation(MobsOscuridad.id("bone_carapace"), "main");

    private static boolean isGrabbed = false;
    private static float grabProgress = 0.0f;
    private static boolean spaceWasDown = false;

    public static void initClientModule() {
        ModelLayerRegistry.registerModelLayer(LARVA_LAYER, () -> OrganicMobModel.createBodyLayer(1));
        ModelLayerRegistry.registerModelLayer(ARTERY_LAYER, () -> OrganicMobModel.createBodyLayer(2));
        ModelLayerRegistry.registerModelLayer(BRAIN_LAYER, () -> OrganicMobModel.createBodyLayer(3));
        ModelLayerRegistry.registerModelLayer(WATCHER_LAYER, () -> OrganicMobModel.createBodyLayer(4));
        ModelLayerRegistry.registerModelLayer(CARAPACE_LAYER, () -> OrganicMobModel.createBodyLayer(5));

        EntityRendererRegistry.register(ModEntities.SONIC_LARVA, ctx -> new SimpleOrganicRenderer<>(ctx, new OrganicMobModel<>(ctx.bakeLayer(LARVA_LAYER), 1), "sonic_larva.png", 0.3f));
        EntityRendererRegistry.register(ModEntities.ARTERY, ctx -> new SimpleOrganicRenderer<>(ctx, new OrganicMobModel<>(ctx.bakeLayer(ARTERY_LAYER), 2), "artery.png", 0.35f));
        EntityRendererRegistry.register(ModEntities.ABYSSAL_BRAIN, ctx -> new SimpleOrganicRenderer<>(ctx, new OrganicMobModel<>(ctx.bakeLayer(BRAIN_LAYER), 3), "abyssal_brain.png", 0.4f));
        EntityRendererRegistry.register(ModEntities.ABYSSAL_WATCHER, ctx -> new SimpleOrganicRenderer<>(ctx, new OrganicMobModel<>(ctx.bakeLayer(WATCHER_LAYER), 4), "abyssal_watcher.png", 0.45f));
        EntityRendererRegistry.register(ModEntities.BONE_CARAPACE, ctx -> new SimpleOrganicRenderer<>(ctx, new OrganicMobModel<>(ctx.bakeLayer(CARAPACE_LAYER), 5), "bone_carapace.png", 0.5f));
        EntityRendererRegistry.register(ModEntities.WATCHER_BEAM, NoopRenderer::new);

        ClientPlayNetworking.registerGlobalReceiver(CarapaceSyncPayload.ID, (payload, context) -> {
            context.client().execute(() -> {
                isGrabbed = payload.grabbed();
                grabProgress = payload.progress();
            });
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (isGrabbed && client.player != null) {
                boolean spaceDown = client.options.keyJump.isDown();
                if (spaceDown && !spaceWasDown) {
                    ClientPlayNetworking.send(new CarapaceMashPayload());
                }
                spaceWasDown = spaceDown;
            } else {
                spaceWasDown = false;
            }
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mobs-oscuridad", "carapace_hud"), (guiGraphics, deltaTracker) -> renderCarapaceHud(guiGraphics));
    }

    private static void renderCarapaceHud(GuiGraphicsExtractor ctx) {
        if (!isGrabbed) return;
        Minecraft client = Minecraft.getInstance();
        int sw = client.getWindow().getGuiScaledWidth();
        int sh = client.getWindow().getGuiScaledHeight();

        int barW = 160;
        int barH = 12;
        int x = (sw - barW) / 2;
        int y = (sh / 2) + 26;

        ctx.fill(x - 2, y - 2, x + barW + 2, y + barH + 2, 0xCC120408);
        int fillW = (int) (barW * Math.min(1.0f, Math.max(0.0f, grabProgress)));
        ctx.fill(x, y, x + fillW, y + barH, 0xFFDC143C);

        Component label = Component.literal("[ESPACIO] ").withStyle(ChatFormatting.RED, ChatFormatting.BOLD)
                .append(Component.literal("PARA LIBERARTE").withStyle(ChatFormatting.WHITE));
        int textW = client.font.width(label);
        ctx.text(client.font, label, (sw - textW) / 2, y - 13, 0xFFFFFFFF);
    }
}