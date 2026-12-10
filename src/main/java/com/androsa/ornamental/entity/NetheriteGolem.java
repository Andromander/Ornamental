package com.androsa.ornamental.entity;

import com.androsa.ornamental.entity.task.ExplodingFireballAttackGoal;
import com.androsa.ornamental.entity.task.NextMeleeAttackGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import javax.annotation.Nullable;

public class NetheriteGolem extends OrnamentalGolem {

    private static final EntityDataAccessor<Boolean> TARGETING = SynchedEntityData.defineId(NetheriteGolem.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> FIREBALLS = SynchedEntityData.defineId(NetheriteGolem.class, EntityDataSerializers.INT);

    private int rechargeTimer = 1200;

    public NetheriteGolem(EntityType<? extends NetheriteGolem> entity, Level world) {
        super(entity, world);
        this.targetCreeper = true;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new ExplodingFireballAttackGoal(this));
        this.goalSelector.addGoal(2, new NextMeleeAttackGoal(this));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.4F));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(2, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, false, false));
    }

    public static AttributeSupplier.Builder registerAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 180.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.4D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3D)
                .add(Attributes.ATTACK_DAMAGE, 20.0D)
                .add(Attributes.STEP_HEIGHT, 1.5F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGETING, false);
        builder.define(FIREBALLS, 6);
    }

    public boolean isTargeting() {
        return entityData.get(TARGETING);
    }

    public void setTargeting(boolean flag) {
        entityData.set(TARGETING, flag);
    }

    public int getFireballs() {
        return entityData.get(FIREBALLS);
    }

    public void addFireball() {
        if (getFireballs() < 6)
            entityData.set(FIREBALLS, getFireballs() + 1);
    }

    public void shootFireball() {
        if (getFireballs() > 0) {
            entityData.set(FIREBALLS, getFireballs() - 1);
        }
    }

    public void setFireballs(int count) {
        if (count > 6)
            count = 6;
        entityData.set(FIREBALLS, count);
    }

    @Override
    public void addAdditionalSaveData(ValueOutput compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Fireballs", this.getFireballs());
    }

    @Override
    public void readAdditionalSaveData(ValueInput compound) {
        super.readAdditionalSaveData(compound);
        this.setFireballs(compound.getIntOr("Fireballs", 0));
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        setTargeting(target != null);
        super.setTarget(target);
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        return !target.is(EntityTypes.PLAYER) || target.getType().getCategory() != MobCategory.MISC;
    }

    private float getAttackDamage() {
        return (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    @Override
    public boolean hurtServer(ServerLevel server, DamageSource source, float multiplier) {
        return source != this.damageSources().wither() && !source.is(DamageTypeTags.IS_EXPLOSION) && !source.is(DamageTypeTags.IS_FIRE) && super.hurtServer(server, source, multiplier);
    }

    @Override
    public boolean doHurtTarget(ServerLevel server, Entity target) {
        this.attackTimer = 10;
        this.level().broadcastEntityEvent(this, (byte)4);
        float damage = this.getAttackDamage();
        float multiplier = damage > 0.0F ? damage / 2.0F + (float)this.random.nextInt((int)damage) : 0.0F;
        DamageSource source = this.damageSources().mobAttack(this);
        boolean flag = target.hurtServer(server, source, multiplier);
        if (flag) {
            target.setDeltaMovement(target.getDeltaMovement().add(0.0D, 0.5F, 0.0D));
            EnchantmentHelper.doPostAttackEffects(server, target, source);
        }

        this.playSound(SoundEvents.IRON_GOLEM_ATTACK, 1.0F, 1.0F);
        return flag;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.IRON_GOLEM_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.IRON_GOLEM_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 0.6F;
    }

    @Override
    public void aiStep() {
        super.aiStep();

        //Recharged. Add a fireball
        if (rechargeTimer < 0) {
            addFireball();
            rechargeTimer = 1200;
        } else {
            if (getFireballs() < 6) {
                if (!isTargeting()) {
                    rechargeTimer -= 2;
                } else {
                    rechargeTimer -= 1;
                }
            }
        }
    }

    @Override
    protected boolean canRepair(ItemStack stack) {
        return stack.is(Items.NETHERITE_INGOT);
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
    }
}
