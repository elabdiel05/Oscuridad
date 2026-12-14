package com.oscuridad.duros.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class AbyssalVibrationParticle extends SingleQuadParticle {
    private final float baseScale;
    private final double phase;

    protected AbyssalVibrationParticle(ClientLevel level, double x, double y, double z,
                                       double vx, double vy, double vz, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;
        this.lifetime = 28 + this.random.nextInt(16);
        this.baseScale = 0.10f + this.random.nextFloat() * 0.07f;
        this.quadSize = this.baseScale;
        this.gravity = 0.0f;
        this.friction = 0.95f;
        this.hasPhysics = false;
        this.phase = this.random.nextDouble() * Math.PI * 2.0;
        this.alpha = 0.95f;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isAlive()) {
            float life = (float) this.age / (float) this.lifetime;
            this.alpha = 1.0f - life * life;
            this.quadSize = this.baseScale * (1.0f + 0.6f * life);
            this.xd += Math.sin(this.age * 0.35 + this.phase) * 0.0015;
            this.zd += Math.cos(this.age * 0.35 + this.phase) * 0.0015;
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
            return new AbyssalVibrationParticle(level, x, y, z, vx, vy, vz, sprites.get(random));
        }
    }
}