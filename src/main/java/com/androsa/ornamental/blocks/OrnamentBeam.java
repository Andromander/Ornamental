package com.androsa.ornamental.blocks;

import com.androsa.ornamental.builder.BlockConverter;
import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.builder.Ornament;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.enums.BubbleColumnDirection;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import java.util.*;
import java.util.function.Supplier;

public class OrnamentBeam extends Block implements SimpleWaterloggedBlock, OrnamentalBlock {

    public static final MapCodec<OrnamentBeam> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(OrnamentBuilder.CODEC.fieldOf("ornament_builder").forGetter(OrnamentBeam::getBuilder),
                            propertiesCodec())
                    .apply(instance, OrnamentBeam::new));

    protected static final VoxelShape BL_SHAPE_X = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 8.0D, 8.0D);
    protected static final VoxelShape BR_SHAPE_X = Block.box(0.0D, 0.0D, 8.0D, 16.0D, 8.0D, 16.0D);
    protected static final VoxelShape TL_SHAPE_X = Block.box(0.0D, 8.0D, 0.0D, 16.0F, 16.0D, 8.0D);
    protected static final VoxelShape TR_SHAPE_X = Block.box(0.0D, 8.0D, 8.0D, 16.0D, 16.0D, 16.0D);
    protected static final VoxelShape BL_SHAPE_Z = Block.box(0.0D, 0.0D, 0.0D, 8.0D, 8.0D, 16.0D);
    protected static final VoxelShape BR_SHAPE_Z = Block.box(8.0D, 0.0D, 0.0D, 16.0D, 8.0D, 16.0D);
    protected static final VoxelShape TL_SHAPE_Z = Block.box(0.0D, 8.0D, 0.0D, 8.0F, 16.0D, 16.0D);
    protected static final VoxelShape TR_SHAPE_Z = Block.box(8.0D, 8.0D, 0.0D, 16.0D, 16.0D, 16.0D);
    protected static final VoxelShape BL_SHAPE_X_PATH = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 7.0D, 8.0D);
    protected static final VoxelShape BR_SHAPE_X_PATH = Block.box(0.0D, 0.0D, 8.0D, 16.0D, 7.0D, 16.0D);
    protected static final VoxelShape TL_SHAPE_X_PATH = Block.box(0.0D, 8.0D, 0.0D, 16.0F, 15.0D, 8.0D);
    protected static final VoxelShape TR_SHAPE_X_PATH = Block.box(0.0D, 8.0D, 8.0D, 16.0D, 15.0D, 16.0D);
    protected static final VoxelShape BL_SHAPE_Z_PATH = Block.box(0.0D, 0.0D, 0.0D, 8.0D, 7.0D, 16.0D);
    protected static final VoxelShape BR_SHAPE_Z_PATH = Block.box(8.0D, 0.0D, 0.0D, 16.0D, 7.0D, 16.0D);
    protected static final VoxelShape TL_SHAPE_Z_PATH = Block.box(0.0D, 8.0D, 0.0D, 8.0F, 15.0D, 16.0D);
    protected static final VoxelShape TR_SHAPE_Z_PATH = Block.box(8.0D, 8.0D, 0.0D, 16.0D, 15.0D, 16.0D);

    public static final BooleanProperty TOP_LEFT = BooleanProperty.create("top_left");
    public static final BooleanProperty TOP_RIGHT = BooleanProperty.create("top_right");
    public static final BooleanProperty BOTTOM_LEFT = BooleanProperty.create("bottom_left");
    public static final BooleanProperty BOTTOM_RIGHT = BooleanProperty.create("bottom_right");
    public static final EnumProperty<Direction.Axis> HORIZONTAL_AXIS = BlockStateProperties.HORIZONTAL_AXIS;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public static final BooleanProperty[] CORNERS = new BooleanProperty[]{ TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT };
    private static final Map<BooleanProperty, VoxelShape> BEAM_SHAPES_X = ImmutableMap.of(TOP_LEFT, TL_SHAPE_X, TOP_RIGHT, TR_SHAPE_X, BOTTOM_LEFT, BL_SHAPE_X, BOTTOM_RIGHT, BR_SHAPE_X);
    private static final Map<BooleanProperty, VoxelShape> BEAM_SHAPES_Z = ImmutableMap.of(TOP_LEFT, TL_SHAPE_Z, TOP_RIGHT, TR_SHAPE_Z, BOTTOM_LEFT, BL_SHAPE_Z, BOTTOM_RIGHT, BR_SHAPE_Z);
    private static final Map<BooleanProperty, VoxelShape> BEAM_SHAPES_X_PATH = ImmutableMap.of(TOP_LEFT, TL_SHAPE_X_PATH, TOP_RIGHT, TR_SHAPE_X_PATH, BOTTOM_LEFT, BL_SHAPE_X_PATH, BOTTOM_RIGHT, BR_SHAPE_X_PATH);
    private static final Map<BooleanProperty, VoxelShape> BEAM_SHAPES_Z_PATH = ImmutableMap.of(TOP_LEFT, TL_SHAPE_Z_PATH, TOP_RIGHT, TR_SHAPE_Z_PATH, BOTTOM_LEFT, BL_SHAPE_Z_PATH, BOTTOM_RIGHT, BR_SHAPE_Z_PATH);

    private final OrnamentBuilder builder;

    public OrnamentBeam(OrnamentBuilder builder, Properties props) {
        super(props);
        this.builder = builder;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(TOP_LEFT, false)
                .setValue(TOP_RIGHT, false)
                .setValue(BOTTOM_LEFT, false)
                .setValue(BOTTOM_RIGHT, false)
                .setValue(HORIZONTAL_AXIS, Direction.Axis.X)
                .setValue(WATERLOGGED, false));
    }

    @Override
    @NotNull
    protected MapCodec<? extends OrnamentBeam> codec() {
        return CODEC;
    }

    @Override
    public OrnamentBuilder getBuilder() {
        return builder;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT, HORIZONTAL_AXIS, WATERLOGGED);
    }

    @Override
    @Nonnull
    @Deprecated
    public VoxelShape getShape(BlockState state, BlockGetter reader, BlockPos pos, CollisionContext context) {
        List<VoxelShape> shapes = Lists.newArrayList();
        Direction.Axis axis = state.getValue(HORIZONTAL_AXIS);

        for (BooleanProperty property : CORNERS) {
            if (state.getValue(property)) {
                if (builder.pathShape) {
                    if (property == BOTTOM_LEFT) {
                        if (state.getValue(TOP_LEFT)) {
                            shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X.get(property) : BEAM_SHAPES_Z.get(property));
                        } else {
                            shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X_PATH.get(property) : BEAM_SHAPES_Z_PATH.get(property));
                        }
                    } else {
                        shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X_PATH.get(property) : BEAM_SHAPES_Z_PATH.get(property));
                    }
                    if (property == BOTTOM_RIGHT) {
                        if (state.getValue(TOP_RIGHT)) {
                            shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X.get(property) : BEAM_SHAPES_Z.get(property));
                        } else {
                            shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X_PATH.get(property) : BEAM_SHAPES_Z_PATH.get(property));
                        }
                    } else {
                        shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X_PATH.get(property) : BEAM_SHAPES_Z_PATH.get(property));
                    }
                } else {
                    shapes.add(axis == Direction.Axis.X ? BEAM_SHAPES_X.get(property) : BEAM_SHAPES_Z.get(property));
                }
            }
        }

        Optional<VoxelShape> optional = shapes.stream().reduce(Shapes::or);

        //Fall back on a full shape if the optional is empty
        return optional.orElseGet(Shapes::block);
    }

    public boolean isFull(BlockState state) {
        if (state.getBlock() instanceof OrnamentBeam) {
            return state.getValue(TOP_LEFT) && state.getValue(TOP_RIGHT) && state.getValue(BOTTOM_LEFT) && state.getValue(BOTTOM_RIGHT);
        }
        return false;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        /*
         * 1. Check the XZ and Axis of the block being placed.
         * 2. For specific cases, check Direction to override default XZ behaviour.
         * 3. Check for waterlogging
         */

        BlockPos pos = context.getClickedPos();
        BlockState state = context.getLevel().getBlockState(pos);
        //All true: TL. Z true: TR. X true: BL. No true: BR.
        boolean x = context.getClickLocation().x - (double)context.getClickedPos().getX() < 0.5D;
        boolean y = context.getClickLocation().y - (double)context.getClickedPos().getY() < 0.5D;
        boolean z = context.getClickLocation().z - (double)context.getClickedPos().getZ() < 0.5D;
        FluidState fluidstate = context.getLevel().getFluidState(pos);
        boolean filled = fluidstate.getType() == Fluids.WATER;
        Direction direction = context.getClickedFace();
        Direction.Axis facing = context.getHorizontalDirection().getAxis();

        //Are we placing inside a Beam?
        if (state.is(this)) {
            Direction.Axis stateAxis = state.getValue(HORIZONTAL_AXIS);

            if (((x && stateAxis == Direction.Axis.Z) || (z && stateAxis == Direction.Axis.X)) && y) {
                if (state.getValue(BOTTOM_LEFT)) {
                    if (direction == Direction.UP) {
                        return setState(state, TOP_LEFT, filled);
                    }
                }
                return setState(state, BOTTOM_LEFT, filled);
            }

            if (((!x && stateAxis == Direction.Axis.Z) || (!z && stateAxis == Direction.Axis.X)) && y) {
                if (state.getValue(BOTTOM_RIGHT)) {
                    if ((direction == Direction.NORTH && stateAxis == Direction.Axis.X) || (direction == Direction.WEST && stateAxis == Direction.Axis.Z)) {
                        return setState(state, BOTTOM_LEFT, filled);
                    }
                    if (direction == Direction.UP) {
                        return setState(state, TOP_RIGHT, filled);
                    }
                }
                return setState(state, BOTTOM_RIGHT, filled);
            }

            if (((x && stateAxis == Direction.Axis.Z) || (z && stateAxis == Direction.Axis.X)) && !y) {
                if (state.getValue(TOP_LEFT)) {
                    if (direction == Direction.DOWN) {
                        return setState(state, BOTTOM_LEFT, filled);
                    }
                }
                return setState(state, TOP_LEFT, filled);
            }

            if (((!x && stateAxis == Direction.Axis.Z) || (!z && stateAxis == Direction.Axis.X)) && !y) {
                if (state.getValue(TOP_RIGHT)) {
                    if ((direction == Direction.NORTH && stateAxis == Direction.Axis.X) || (direction == Direction.WEST && stateAxis == Direction.Axis.Z)) {
                        return setState(state, TOP_LEFT, filled);
                    }
                    if (direction == Direction.DOWN) {
                        return setState(state, BOTTOM_RIGHT, filled);
                    }
                }
                return setState(state, TOP_RIGHT, filled);
            }
        } else {
            if (facing == Direction.Axis.X) {
                if (x && y) return setState(defaultBlockState(), BOTTOM_LEFT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.Z);
                if (!x && y) return setState(defaultBlockState(), BOTTOM_RIGHT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.Z);
                if (x && !y) return setState(defaultBlockState(), TOP_LEFT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.Z);
                if (!x && !y) return setState(defaultBlockState(), TOP_RIGHT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.Z);
            } else {
                if (z && y) return setState(defaultBlockState(), BOTTOM_LEFT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.X);
                if (!z && y) return setState(defaultBlockState(), BOTTOM_RIGHT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.X);
                if (z && !y) return setState(defaultBlockState(), TOP_LEFT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.X);
                if (!z && !y) return setState(defaultBlockState(), TOP_RIGHT, filled).setValue(HORIZONTAL_AXIS, Direction.Axis.X);
            }
        }

        return state;
    }

    private BlockState setState(BlockState state, BooleanProperty corner, boolean isFilled) {
        BlockState blockstate = state.setValue(corner, true);
        if (isFull(blockstate)) {
            isFilled = false;
        }
        return blockstate.setValue(WATERLOGGED, isFilled);
    }

    @Override
    @Deprecated
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        ItemStack stack = context.getItemInHand();
        Direction.Axis axis = state.getValue(HORIZONTAL_AXIS);

        //Only Full shapes are non-replaceable.
        if (!isFull(state) && stack.getItem() == this.asItem()) {
            if (context.replacingClickedOnBlock()) {
                //All true: TL. Z true: TR. X true: BL. No true: BR.
                boolean x = context.getClickLocation().x - (double)context.getClickedPos().getX() < 0.5D;
                boolean z = context.getClickLocation().z - (double)context.getClickedPos().getZ() < 0.5D;
                boolean h = axis == Direction.Axis.X ? z : x;
                boolean y = context.getClickLocation().y - (double)context.getClickedPos().getY() < 0.5D;
                Direction direction = context.getClickedFace();

                if (h && y) {
                    if (direction == Direction.UP) {
                        return !state.getValue(TOP_LEFT);
                    }
                    return !state.getValue(BOTTOM_LEFT);
                }

                if (!h && y) {
                    if ((direction == Direction.NORTH && !z) || (direction == Direction.WEST && !x)) {
                        return !state.getValue(BOTTOM_LEFT);
                    }
                    if (direction == Direction.UP) {
                        return !state.getValue(TOP_RIGHT);
                    }
                    return !state.getValue(BOTTOM_RIGHT);
                }

                if (h && !y) {
                    if (direction == Direction.DOWN) {
                        return !state.getValue(BOTTOM_LEFT);
                    }
                    return !state.getValue(TOP_LEFT);
                }

                if (!h && !y) {
                    if ((direction == Direction.NORTH && !z) || (direction == Direction.WEST && !x)) {
                        return !state.getValue(TOP_LEFT);
                    }
                    if (direction == Direction.DOWN) {
                        return !state.getValue(BOTTOM_RIGHT);
                    }
                    return !state.getValue(TOP_RIGHT);
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override
    @Nonnull
    @Deprecated
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        int corners = (int) Arrays.stream(CORNERS).filter(state::getValue).count();

        if (corners <= 0) {
            return Collections.emptyList();
        } else {
            List<ItemStack> list = Lists.newArrayList();

            for (int i = 0; i < corners; i++) {
                list.addAll(super.getDrops(state, builder));
            }

            return list;
        }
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
    public void fallOn(Level world, BlockState state, BlockPos pos, Entity entity, double distance) {
        entity.causeFallDamage(distance, builder.fallMultiplier, world.damageSources().fall());
    }

    @Override
    public BubbleColumnDirection getBubbleColumnDirection(BlockState state) {
        return builder.bubbleDirection;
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
    public int getSignal(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        if (builder.hasPower) {
            int corners = (int) Arrays.stream(CORNERS).filter(state::getValue).count();
            return switch (corners) {
                case 1 -> 4;
                case 2 -> 8;
                case 3 -> 12;
                case 4 -> 15;
                default -> super.getSignal(state, world, pos, direction);
            };
        }
        return super.getSignal(state, world, pos, direction);
    }

    @Override
    @Nonnull
    @Deprecated
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public boolean placeLiquid(LevelAccessor worldIn, BlockPos pos, BlockState state, FluidState fluidStateIn) {
        return !isFull(state) && SimpleWaterloggedBlock.super.placeLiquid(worldIn, pos, state, fluidStateIn);
    }

    @Override
    public boolean canPlaceLiquid(LivingEntity player, BlockGetter worldIn, BlockPos pos, BlockState state, Fluid fluidIn) {
        return !isFull(state) && SimpleWaterloggedBlock.super.canPlaceLiquid(player, worldIn, pos, state, fluidIn);
    }

    @Override
    @Nonnull
    @Deprecated
    public BlockState updateShape(BlockState stateIn, LevelReader worldIn, ScheduledTickAccess ticker, BlockPos currentPos, Direction facing, BlockPos facingPos, BlockState facingState, RandomSource random) {
        if (stateIn.getValue(WATERLOGGED)) {
            ticker.scheduleTick(currentPos, Fluids.WATER, Fluids.WATER.getTickDelay(worldIn));
        }

        if (builder.bubbleDirection != BubbleColumnDirection.NONE) {
            if (facing == Direction.UP && stateIn.is(Blocks.WATER)) {
                ticker.scheduleTick(currentPos, this, builder.tickSchedule);
            }
        }

        return super.updateShape(stateIn, worldIn, ticker, currentPos, facing, facingPos, facingState, random);
    }

    @Override
    @Nonnull
    @Deprecated
    public InteractionResult useItemOn(ItemStack stack, BlockState state, Level worldIn, BlockPos pos, Player player, InteractionHand hand, BlockHitResult result) {
        if (builder.convertPredicates != null) {
            for (BlockConverter converter : builder.convertPredicates) {
                if (converter.predicate().test(state, worldIn, pos, player, hand, result)) {
                    return changeBlock(stack, converter.list().get().getOrnament(Ornament.BEAM), converter.sound(), worldIn, pos, player, hand);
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
            if (otherState.getBlock() instanceof OrnamentBeam otherBeam && state.getBlock() instanceof OrnamentBeam beam) {
                if (otherBeam.getBuilder() == beam.getBuilder() && isFull(otherState) && isFull(state)) {
                    return true;
                }
            }
        }
        return super.skipRendering(state, otherState, direction);
    }

    @Override
    @Deprecated
    public boolean isPathfindable(BlockState state, PathComputationType type) {
		if (type == PathComputationType.WATER) {
			return state.getFluidState().is(FluidTags.WATER);
		}
		return false;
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
