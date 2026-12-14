package com.oscuridad.mod.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class FallingDarkParticle extends SingleQuadParticle {
    protected FallingDarkParticle(ClientLevel level, double x, double y, double z, float gravity, TextureAtlasSprite sprite) {
        super(level, x, y, z, sprite);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.gravity = gravity * 5;
        this.lifetime = 40 + this.random.nextInt(30);
        this.quadSize = 0.08f + this.random.nextFloat() * 0.03f;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround && this.age < this.lifetime - 8) this.age = this.lifetime - 8;
    }

    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;
        private final float gravity;

        public Factory(SpriteSet sprites, float gravity) {
            this.sprites = sprites;
            this.gravity = gravity;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double vx, double vy, double vz, RandomSource random) {
            return new FallingDarkParticle(level, x, y, z, gravity, sprites.get(random));
        }
    }
}