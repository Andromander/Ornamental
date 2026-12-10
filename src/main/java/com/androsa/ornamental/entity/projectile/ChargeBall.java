package com.androsa.ornamental.entity.projectile;

import com.androsa.ornamental.registry.ModEntities;
import com.androsa.ornamental.registry.ModParticles;
import com.androsa.ornamental.registry.ModTags;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nonnull;

public class ChargeBall extends AbstractHurtingProjectile {

    public ChargeBall(EntityType<? extends ChargeBall> entity, Level level) {
        super(entity, level);
    }

    public ChargeBall(Level level, LivingEntity owner, Vec3 pos) {
        super(ModEntities.CHARGE_BALL.get(), owner, pos, level);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide()) {
            this.level().explode(null, getX(), getY(), getZ(), 1, Level.ExplosionInteraction.NONE);
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide()) {
            Entity target = result.getEntity();
            Entity owner = getOwner();
            DamageSource source = new DamageSource(level().registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(ModTags.DamageTypes.SHOCKED), this, owner);
            target.hurt(source, 5.0F);
            if (target instanceof LivingEntity) {
                ((LivingEntity) target).knockback(0.8F, Mth.sin(this.getYRot() * ((float)Math.PI / 180F)), -Mth.cos(this.getYRot() * ((float)Math.PI / 180F)), source, 5.0F);
            }
        }
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public boolean hurtServer(ServerLevel server, DamageSource source, float amount) {
        return false;
    }

    @Override
    @Nonnull
    protected ParticleOptions getTrailParticle() {
        return ModParticles.CHARGE_SPARK.get();
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }
}
