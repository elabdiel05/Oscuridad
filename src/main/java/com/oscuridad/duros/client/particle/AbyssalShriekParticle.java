package com.oscuridad.duros.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class AbyssalShriekParticle extends SingleQuadParticle {
    private final float baseScale;

    protected AbyssalShriekParticle(ClientLevel level, double x, double y, double z,
                                    double vx, double vy, double vz, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;
        this.lifetime = 30 + this.random.nextInt(10);
        this.baseScale = 0.16f + this.random.nextFloat() * 0.08f;
        this.quadSize = this.baseScale;
        this.gravity = 0.0f;
        this.friction = 1.0f;
        this.hasPhysics = false;
        this.alpha = 0.0f;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isAlive()) {
            float life = (float) this.age / (float) this.lifetime;
            this.alpha = life < 0.15f ? life / 0.15f : 1.0f - (life - 0.15f) / 0.85f;
            this.quadSize = this.baseScale * (0.7f + 0.8f * life);
            this.yd *= 1.02;
        }
    }

    @Override
    protected Layer getLayer() {
        return Layer.TRANSLUCENT;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Factory(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public Particle createParticle(SimpleParticleType parameters, ClientLevel level,
                                       double x, double y, double z, double vx, double vy, double vz, RandomSource random) {
            return new AbyssalShriekParticle(level, x, y, z, vx, vy, vz, sprites.get(random));
        }
    }
}