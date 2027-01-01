package com.androsa.ornamental.blocks;

import com.androsa.ornamental.builder.BlockConverter;
import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.builder.Ornament;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.*;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.enums.BubbleColumnDirection;

import javax.annotation.Nonnull;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public class OrnamentWall extends WallBlock implements OrnamentalBlock {

    public static final MapCodec<OrnamentWall> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(OrnamentBuilder.CODEC.fieldOf("ornament_builder").forGetter(OrnamentWall::getBuilder),
                            propertiesCodec())
                    .apply(instance, OrnamentWall::new));

    protected final Function<BlockState, VoxelShape> pathShapes = this.createShapes(15.0F, 13.0F);
    protected final Function<BlockState, VoxelShape> pathCollisionShapes = this.createShapes(23.0F, 23.0F);
    private final OrnamentBuilder builder;

    public OrnamentWall(OrnamentBuilder builder, Properties props) {
        super(props);
        this.builder = builder;
    }

    @Override
    public MapCodec<WallBlock> codec() {
        return (MapCodec<WallBlock>)(MapCodec<?>)CODEC;
    }

    @Override
    public OrnamentBuilder getBuilder() {
        return builder;
    }

    private Function<BlockState, VoxelShape> createShapes(float topshape, float yLowMax) {
        VoxelShape post = Block.column(8.0, 0.0, topshape);
        Map<Direction, VoxelShape> low = Shapes.rotateHorizontal(Block.boxZ(6.0, 0.0, yLowMax, 0.0, 11.0));
        Map<Direction, VoxelShape> tall = Shapes.rotateHorizontal(Block.boxZ(6.0, 0.0, topshape, 0.0, 11.0));
        return this.getShapeForEachState(p_394478_ -> {
            VoxelShape shape = p_394478_.getValue(UP) ? post : Shapes.empty();

            for (Map.Entry<Direction, EnumProperty<WallSide>> entry : PROPERTY_BY_DIRECTION.entrySet()) {
                shape = Shapes.or(shape, switch (p_394478_.getValue(entry.getValue())) {
                    case NONE -> Shapes.empty();
                    case LOW -> low.get(entry.getKey());
                    case TALL -> tall.get(entry.getKey());
                });
            }

            return shape;
        }, WATERLOGGED);
    }

    @Override
    @Nonnull
    public VoxelShape getShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return builder.pathShape ? this.pathShapes.apply(state)
                : super.getShape(state, worldIn, pos, context);
    }

    @Override
    @Nonnull
    public VoxelShape getCollisionShape(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return builder.pathShape ? this.pathCollisionShapes.apply(state)
                : super.getCollisionShape(state, worldIn, pos, context);
    }

    @Override
    public void stepOn(Level level, BlockPos pos, BlockState state, Entity entity) {
        if (builder.floorHazard != null) {
            if (builder.floorHazard.predicate().test(level, pos, state, entity)) {
                entity.hurt(builder.floorHazard.damage().apply(level), builder.floorHazard.amount());
            }
        }

        super.stepOn(level, pos, state, entity);
    }

    @Override
    public void fallOn(Level worldIn, BlockState state, BlockPos pos, Entity entityIn, double fallDistance) {
        entityIn.causeFallDamage(fallDistance, builder.fallMultiplier, worldIn.damageSources().fall());
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        if (builder.spreadChance == -1) {
            return super.getFlammability(state, level, pos, direction);
        }
        return builder.spreadChance;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        if (builder.flammability == -1) {
            return super.getFireSpreadSpeed(state, level, pos, direction);
        }
        return builder.flammability;
    }

    @Override
    @Deprecated
    public boolean isSignalSource(BlockState state) {
        return builder.hasPower;
    }

    @Override
    @Deprecated
    public int getSignal(BlockState blockState, BlockGetter blockReader, BlockPos pos, Direction side) {
        return builder.hasPower ? 11 : 0;
    }

    @Override
    public BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess access, BlockPos currentPos, Direction direction, BlockPos nearPos, BlockState facing, RandomSource random) {
        if (builder.bubbleDirection != BubbleColumnDirection.NONE) {
            if (direction == Direction.UP && facing.is(Blocks.WATER)) {
                access.scheduleTick(currentPos, this, builder.tickSchedule);
            }
        }

        return super.updateShape(state, level, access, currentPos, direction, nearPos, facing, random);
    }

    @Override
    @Nonnull
    @Deprecated
    public InteractionResult useItemOn(ItemStack stack, BlockState state, Level worldIn, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (builder.convertPredicates != null) {
            for (BlockConverter converter : builder.convertPredicates) {
                if (converter.predicate().test(state, worldIn, pos, player, hand, result)) {
                    return changeBlock(itemstack, converter.list().get().getOrnament(Ornament.WALL), converter.sound(), worldIn, pos, player, hand);
                }
            }
        }

        return super.useItemOn(stack, state, worldIn, pos, player, hand, result);
    }

    private InteractionResult changeBlock(ItemStack itemstack, Supplier<? extends Block> newblock, SoundEvent sound, Level worldIn, BlockPos pos, Player player, InteractionHand hand) {
        worldIn.setBlockAndUpdate(pos, newblock.get().withPropertiesOf(worldIn.getBlockState(pos)));
        worldIn.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);

        if (!player.getAbilities().instabuild && !itemstack.isDamageableItem()) {
            itemstack.shrink(1);
        } else {
            itemstack.hurtAndBreak(1, player, hand.asEquipmentSlot());
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    @Deprecated
    public boolean skipRendering(BlockState state, BlockState otherState, Direction direction) {
        if (builder.breakableCull) {
            if (otherState.getBlock() instanceof OrnamentWall && state.getBlock() instanceof OrnamentWall) {
                boolean crossS = !state.getValue(UP) && state.getValue(EAST) == WallSide.TALL && state.getValue(WEST) == WallSide.TALL && state.getValue(NORTH) == WallSide.TALL && state.getValue(SOUTH) == WallSide.TALL;
                boolean crossO = !otherState.getValue(UP) && otherState.getValue(EAST) != WallSide.NONE && otherState.getValue(WEST) != WallSide.NONE && otherState.getValue(NORTH) != WallSide.NONE && otherState.getValue(SOUTH) != WallSide.NONE;
                if (direction == Direction.UP) {
                    if (state.getValue(UP) && otherState.getValue(UP))
                        return true;
                    if (crossS && crossO)
                        return true;
                    if (state.getValue(NORTH) == WallSide.TALL && state.getValue(SOUTH) == WallSide.TALL)
                        return otherState.getValue(NORTH) != WallSide.NONE && otherState.getValue(SOUTH) != WallSide.NONE;
                    if (state.getValue(WEST) == WallSide.TALL && state.getValue(EAST) == WallSide.TALL)
                        return otherState.getValue(WEST) != WallSide.NONE && otherState.getValue(EAST) != WallSide.NONE;
                } else if (direction == Direction.DOWN) {
                    if (state.getValue(UP) && otherState.getValue(UP))
                        return true;
                    if (state.getValue(NORTH) != WallSide.NONE && state.getValue(SOUTH) != WallSide.NONE)
                        return otherState.getValue(NORTH) != WallSide.NONE && state.getValue(SOUTH) != WallSide.NONE;
                    if (state.getValue(WEST) != WallSide.NONE && state.getValue(EAST) != WallSide.NONE)
                        return otherState.getValue(WEST) != WallSide.NONE && state.getValue(EAST) != WallSide.NONE;
                } else {
                    if (state.getValue(EAST) != WallSide.NONE && state.getValue(WEST) != WallSide.NONE)
                        return true;
                    if (state.getValue(NORTH) != WallSide.NONE && state.getValue(SOUTH) != WallSide.NONE)
                        return true;
                }
            }
        }
        return super.skipRendering(state, otherState, direction);
    }

    @Override
    @Deprecated
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (builder.bubbleDirection != BubbleColumnDirection.NONE) {
            BubbleColumnBlock.updateColumn(Blocks.BUBBLE_COLUMN, level, pos.above(), state);
        }
    }

    @Override
    @Deprecated
    public void randomTick(BlockState state, ServerLevel worldIn, BlockPos pos, RandomSource random) {
        super.randomTick(state, worldIn, pos, random);
        if (builder.canMelt) {
            if (worldIn.getBrightness(LightLayer.BLOCK, pos) > 11 - state.getLightDampening()) {
                this.turnIntoWater(worldIn, pos);
            }
        }

        if (builder.extinguishes) {
            BlockPos above = pos.above();
            if (worldIn.getFluidState(pos).canExtinguish(worldIn, pos)) {
                worldIn.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.5F, 2.6F + (random.nextFloat() - random.nextFloat()) * 0.8F);
                worldIn.sendParticles(ParticleTypes.LARGE_SMOKE, above.getX() + 0.5D, above.getY() + 0.25D, above.getZ() + 0.5D, 8, 0.5D, 0.25D, 0.5D, 0.0D);
            }
        }
    }

    protected void turnIntoWater(Level world, BlockPos pos) {
        if (world.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, pos) && builder.canVaporise) {
            world.removeBlock(pos, false);
        } else {
            world.setBlockAndUpdate(pos, builder.meltResult.defaultBlockState());
            world.neighborChanged(pos, builder.meltResult, null);
        }
    }

    @Override
    @Deprecated
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState nearstate, boolean moving) {
        if (builder.bubbleDirection != BubbleColumnDirection.NONE) {
            level.scheduleTick(pos, this, builder.tickSchedule);
        }
    }

    @Override
    @Deprecated
    public void onProjectileHit(Level level, BlockState state, BlockHitResult result, Projectile projectile) {
        if (!builder.projectileHitSounds.isEmpty()) {
            if (!level.isClientSide()) {
                BlockPos pos = result.getBlockPos();
                for (SoundEvent sound : builder.projectileHitSounds) {
                    level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 0.5F + level.getRandom().nextFloat() * 1.2F);
                }
            }
        }
    }
}
