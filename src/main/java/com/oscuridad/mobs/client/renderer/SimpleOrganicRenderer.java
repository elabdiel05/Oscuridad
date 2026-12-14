package com.oscuridad.mobs.client.renderer;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.client.model.OrganicMobModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

public class SimpleOrganicRenderer<T extends Mob> extends MobRenderer<T, LivingEntityRenderState, OrganicMobModel<LivingEntityRenderState>> {
    private final Identifier texture;

    public SimpleOrganicRenderer(EntityRendererProvider.Context ctx, OrganicMobModel<LivingEntityRenderState> model, String texName, float shadowRadius) {
        super(ctx, model, shadowRadius);
        this.texture = MobsOscuridad.id("textures/entity/" + texName);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return texture;
    }
}