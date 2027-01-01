package com.androsa.ornamental.data.provider;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.registry.helper.OrnamentFamily;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.math.Quadrant;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.*;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public abstract class OrnamentalBlockStateProvider {

    protected final BlockModelGenerators blockModels;
    private final String modID;
    private final String parentID;

    public static final Map<Integer, Quadrant> INT_TO_ROT = ImmutableMap.of(
            0, Quadrant.R0,
            90, Quadrant.R90,
            180, Quadrant.R180,
            270, Quadrant.R270);

    public static final ModelTemplate FENCE_POST = makeUtilTemplate("fence_post", "_post", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate FENCE_INVENTORY = makeUtilTemplate("fence_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate FENCE_GATE_OPEN = makeUtilTemplate("fence_gate_open", "_open", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate FENCE_GATE_CLOSED = makeUtilTemplate("fence_gate", null, TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate FENCE_GATE_WALL_OPEN = makeUtilTemplate("fence_gate_wall_open", "_wall_open", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate FENCE_GATE_WALL_CLOSED = makeUtilTemplate("fence_gate_wall", "_wall", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_BOTTOM_LEFT = makeUtilTemplate("door_bottom_left", "_bottom_left", TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_BOTTOM_LEFT_OPEN = makeUtilTemplate("door_bottom_left_open", "_bottom_left_open", TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_BOTTOM_RIGHT = makeUtilTemplate("door_bottom_right", "_bottom_right", TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_BOTTOM_RIGHT_OPEN = makeUtilTemplate("door_bottom_right_open", "_bottom_right_open", TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_TOP_LEFT = makeUtilTemplate("door_top_left", "_top_left", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_TOP_LEFT_OPEN = makeUtilTemplate("door_top_left_open", "_top_left_open", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_TOP_RIGHT = makeUtilTemplate("door_top_right", "_top_right", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate DOOR_TOP_RIGHT_OPEN = makeUtilTemplate("door_top_right_open", "_top_right_open", TextureSlot.TOP, TextureSlot.SIDE);
    public static final ModelTemplate POLE_WHOLE = makeUtilTemplate("pole_whole", "_whole", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate POLE_HORIZONTAL = makeUtilTemplate("pole_horizontal", "_horizontal", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate POLE_VERTICAL = makeUtilTemplate("pole_vertical", "_vertical", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate POLE_CORNER = makeUtilTemplate("pole_corner", "_corner", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate POLE_INVENTORY = makeUtilTemplate("pole_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate BEAM_WHOLE = makeUtilTemplate("beam_whole", "_whole", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate BEAM_HORIZONTAL = makeUtilTemplate("beam_horizontal", "_horizontal", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate BEAM_VERTICAL = makeUtilTemplate("beam_vertical", "_vertical", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate BEAM_CORNER = makeUtilTemplate("beam_corner", "_corner", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate BEAM_INVENTORY = makeUtilTemplate("beam_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate WALL_POST = makeUtilTemplate("wall_post", "_post", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate WALL_SIDE = makeUtilTemplate("wall_side", "_side", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate WALL_SIDE_TALL = makeUtilTemplate("wall_side_tall", "_side_tall", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate WALL_INVENTORY = makeUtilTemplate("wall_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SADDLE_DOOR_LEFT = makeUtilTemplate("saddle_door_left", "_left", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SADDLE_DOOR_LEFT_OPEN = makeUtilTemplate("saddle_door_left_open", "_left_open", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SADDLE_DOOR_RIGHT = makeUtilTemplate("saddle_door_right", "_right", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SADDLE_DOOR_RIGHT_OPEN = makeUtilTemplate("saddle_door_right_open", "_right_open", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SADDLE_DOOR_INVENTORY = makeUtilTemplate("saddle_door_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_BASE = makeUtilTemplate("support_base", "_base", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_BASE_TOP = makeUtilTemplate("support_base_top", "_base_top", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_X = makeUtilTemplate("support_horizontal_x", "_horizontal_x", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_X_TOP = makeUtilTemplate("support_horizontal_x_top", "_horizontal_x_top", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_Z = makeUtilTemplate("support_horizontal_z", "_horizontal_z", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_Z_TOP = makeUtilTemplate("support_horizontal_z_top", "_horizontal_z_top", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_Y = makeUtilTemplate("support_vertical", "_vertical", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_Y_TOP = makeUtilTemplate("support_vertical_top", "_vertical_top", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);
    public static final ModelTemplate SUPPORT_INVENTORY = makeUtilTemplate("support_inventory", "_inventory", TextureSlot.TOP, TextureSlot.BOTTOM, TextureSlot.SIDE);

    private static ModelTemplate makeUtilTemplate(String model, String suffix, TextureSlot... slots) {
        return new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath(OrnamentalMod.MODID, "block/util/" + model)), suffix != null ? Optional.of(suffix) : Optional.empty(), slots);
    }

    public OrnamentalBlockStateProvider(BlockModelGenerators generator, String modid, String parent) {
        this.blockModels = generator;
        this.modID = modid;
        this.parentID = parent;
    }

    public abstract void runBlockGen();

    /**
     * Uses a BlockStateManager to generate a variety of block models. These models are templates and cover a majority of blocks.
     * @param manager The BlockStateManager with all the properties set for model datagen.
     */
    public void generateBlockStates(BlockStateManager manager) {
        if (manager.blockStates.containsKey(Ornament.STAIR)) {
            this.stairs(manager.blockStates.get(Ornament.STAIR), ModelTemplates.STAIRS_INNER, ModelTemplates.STAIRS_STRAIGHT, ModelTemplates.STAIRS_OUTER, manager.sideTexture, manager.bottomTexture, manager.topTexture);
        }
        if (manager.blockStates.containsKey(Ornament.SLAB)) {
            this.slab(manager.blockStates.get(Ornament.SLAB), ModelTemplates.SLAB_BOTTOM, ModelTemplates.SLAB_TOP, manager.fullBlockModel, manager.sideTexture, manager.bottomTexture, manager.topTexture);
        }
        if (manager.blockStates.containsKey(Ornament.FENCE)) {
            this.fence(manager.blockStates.get(Ornament.FENCE), FENCE_POST, ModelTemplates.CUSTOM_FENCE_SIDE_NORTH, ModelTemplates.CUSTOM_FENCE_SIDE_EAST, ModelTemplates.CUSTOM_FENCE_SIDE_SOUTH, ModelTemplates.CUSTOM_FENCE_SIDE_WEST, FENCE_INVENTORY, manager.sideTexture, manager.topTexture, manager.bottomTexture);
        }
        if (manager.blockStates.containsKey(Ornament.TRAPDOOR)) {
            this.trapdoor(manager.blockStates.get(Ornament.TRAPDOOR), manager.trapdoorTexture, manager.orientable);
        }
        if (manager.blockStates.containsKey(Ornament.FENCE_GATE)) {
            this.fenceGate(manager.blockStates.get(Ornament.FENCE_GATE), FENCE_GATE_CLOSED, FENCE_GATE_OPEN, FENCE_GATE_WALL_CLOSED, FENCE_GATE_WALL_OPEN, manager.sideTexture, manager.topTexture, manager.bottomTexture);
        }
        if (manager.blockStates.containsKey(Ornament.DOOR)) {
            this.door(manager.blockStates.get(Ornament.DOOR), DOOR_BOTTOM_LEFT, DOOR_BOTTOM_LEFT_OPEN, DOOR_BOTTOM_RIGHT, DOOR_BOTTOM_RIGHT_OPEN, DOOR_TOP_LEFT, DOOR_TOP_LEFT_OPEN, DOOR_TOP_RIGHT, DOOR_TOP_RIGHT_OPEN, manager.doorSideBottomTexture, manager.doorBottomTexture, manager.doorSideTopTexture, manager.doorTopTexture);
        }
        if (manager.blockStates.containsKey(Ornament.POLE)) {
            this.pole(manager.blockStates.get(Ornament.POLE), POLE_WHOLE, POLE_HORIZONTAL, POLE_VERTICAL, POLE_CORNER, manager.fullBlockModel, manager.topTexture, manager.bottomTexture, manager.sideTexture);
        }
        if (manager.blockStates.containsKey(Ornament.BEAM)) {
            this.beam(manager.blockStates.get(Ornament.BEAM), BEAM_WHOLE, BEAM_HORIZONTAL, BEAM_VERTICAL, BEAM_CORNER, manager.fullBlockModel, manager.topTexture, manager.bottomTexture, manager.sideTexture);
        }
        if (manager.blockStates.containsKey(Ornament.WALL)) {
            this.wall(manager.blockStates.get(Ornament.WALL), WALL_POST, WALL_SIDE, WALL_SIDE_TALL, manager.sideTexture, manager.topTexture, manager.bottomTexture);
        }
        if (manager.blockStates.containsKey(Ornament.SADDLE_DOOR)) {
            this.saddleDoor(manager.blockStates.get(Ornament.SADDLE_DOOR), SADDLE_DOOR_LEFT, SADDLE_DOOR_LEFT_OPEN, SADDLE_DOOR_RIGHT, SADDLE_DOOR_RIGHT_OPEN, manager.saddledoorSideTexture, manager.saddledoorBottomTexture, manager.saddledoorTopTexture);
        }
        if (manager.blockStates.containsKey(Ornament.SUPPORT)) {
            this.support(manager.blockStates.get(Ornament.SUPPORT), SUPPORT_BASE, SUPPORT_BASE_TOP, SUPPORT_Y, SUPPORT_Y_TOP, SUPPORT_X, SUPPORT_X_TOP, SUPPORT_Z, SUPPORT_Z_TOP, manager.sideTexture, manager.topTexture, manager.bottomTexture);
        }
    }

    protected Identifier locMod(String name) {
        return Identifier.fromNamespaceAndPath(modID, "block/" + name);
    }

    protected Identifier locParent(String name) {
        return Identifier.fromNamespaceAndPath(parentID, "block/" + name);
    }

    protected TextureMapping makeMapping(Identifier side, Identifier bottom, Identifier top) {
        return new TextureMapping()
                .put(TextureSlot.SIDE, new Material(side))
                .put(TextureSlot.BOTTOM, new Material(bottom))
                .put(TextureSlot.TOP, new Material(top));
    }

    /* Stairs */
    public void stairs(Supplier<? extends Block> block, ModelTemplate innerModel, ModelTemplate straightModel, ModelTemplate outerModel, Identifier side, Identifier bottom, Identifier top) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        Identifier inner = innerModel.create(block.get(), mapping, blockModels.modelOutput);
        Identifier straight = straightModel.create(block.get(), mapping, blockModels.modelOutput);
        Identifier outer = outerModel.create(block.get(), mapping, blockModels.modelOutput);

        blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(block.get(),
                BlockModelGenerators.plainVariant(inner),
                BlockModelGenerators.plainVariant(straight),
                BlockModelGenerators.plainVariant(outer)));
        blockModels.registerSimpleItemModel(block.get().asItem(), straight);
    }

    /* Slabs */
    public void slab(Supplier<? extends Block> block, ModelTemplate bottomModel, ModelTemplate topModel, Identifier doubleModel, Identifier side, Identifier bottom, Identifier top) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        Identifier bm, tm;
        bm = bottomModel.create(block.get(), mapping, blockModels.modelOutput);
        tm = topModel.create(block.get(), mapping, blockModels.modelOutput);

        BlockModelDefinitionGenerator slabgen = MultiVariantGenerator.dispatch(block.get())
                .with(PropertyDispatch.initial(BlockStateProperties.SLAB_TYPE)
                        .select(SlabType.BOTTOM, BlockModelGenerators.plainVariant(bm))
                        .select(SlabType.TOP, BlockModelGenerators.plainVariant(tm))
                        .select(SlabType.DOUBLE, BlockModelGenerators.plainVariant(doubleModel)));
        blockModels.blockStateOutput.accept(slabgen);
        blockModels.registerSimpleItemModel(block.get(), bm);
    }

    /* Fences */
    public void fence(Supplier<? extends Block> block, ModelTemplate post, ModelTemplate north, ModelTemplate east, ModelTemplate south, ModelTemplate west, ModelTemplate inventory, Identifier side, Identifier top, Identifier bottom) {
        TextureMapping postMapping = makeMapping(side, bottom, top).put(TextureSlot.PARTICLE, new Material(side));
        TextureMapping railMapping = new TextureMapping().put(TextureSlot.TEXTURE, new Material(side));
        MultiVariant p = BlockModelGenerators.plainVariant(post.create(block.get(), postMapping, blockModels.modelOutput));
        MultiVariant n = BlockModelGenerators.plainVariant(north.create(block.get(), railMapping, blockModels.modelOutput));
        MultiVariant e = BlockModelGenerators.plainVariant(east.create(block.get(), railMapping, blockModels.modelOutput));
        MultiVariant s = BlockModelGenerators.plainVariant(south.create(block.get(), railMapping, blockModels.modelOutput));
        MultiVariant w = BlockModelGenerators.plainVariant(west.create(block.get(), railMapping, blockModels.modelOutput));
        Identifier i = inventory.create(block.get(), postMapping, blockModels.modelOutput);

        blockModels.blockStateOutput.accept(BlockModelGenerators.createCustomFence(block.get(), p, n, e, s, w));
        blockModels.registerSimpleItemModel(block.get(), i);
    }

    /* Trapdoors */
    public void trapdoor(Supplier<? extends Block> block, Identifier texture, boolean orientable) {
        TextureMapping mapping = new TextureMapping().put(TextureSlot.TEXTURE, new Material(texture));
        Identifier top, bottom, open;
        if (orientable) {
            top = ModelTemplates.ORIENTABLE_TRAPDOOR_TOP.create(block.get(), mapping, blockModels.modelOutput);
            bottom = ModelTemplates.ORIENTABLE_TRAPDOOR_BOTTOM.create(block.get(), mapping, blockModels.modelOutput);
            open = ModelTemplates.ORIENTABLE_TRAPDOOR_OPEN.create(block.get(), mapping, blockModels.modelOutput);
        } else {
            top = ModelTemplates.TRAPDOOR_TOP.create(block.get(), mapping, blockModels.modelOutput);
            bottom = ModelTemplates.TRAPDOOR_BOTTOM.create(block.get(), mapping, blockModels.modelOutput);
            open = ModelTemplates.TRAPDOOR_OPEN.create(block.get(), mapping, blockModels.modelOutput);
        }
        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(block.get(),
                BlockModelGenerators.plainVariant(top),
                BlockModelGenerators.plainVariant(bottom),
                BlockModelGenerators.plainVariant(open)));
        this.blockModels.registerSimpleItemModel(block.get(), bottom);
    }

    /* Fence Gates */
    public void fenceGate(Supplier<? extends Block> block, ModelTemplate gate, ModelTemplate opengate, ModelTemplate wall, ModelTemplate openwall, Identifier side, Identifier top, Identifier bottom) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        Identifier g, go, w, wo;

        g = gate.create(block.get(), mapping, blockModels.modelOutput);
        go = opengate.create(block.get(), mapping, blockModels.modelOutput);
        w = wall.create(block.get(), mapping, blockModels.modelOutput);
        wo = openwall.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFenceGate(block.get(),
                BlockModelGenerators.plainVariant(go),
                BlockModelGenerators.plainVariant(g),
                BlockModelGenerators.plainVariant(wo),
                BlockModelGenerators.plainVariant(w),
                true));
        this.blockModels.registerSimpleItemModel(block.get(), g);
    }

    /* Doors */
    public void door(Supplier<? extends Block> block, ModelTemplate bl, ModelTemplate blo, ModelTemplate br, ModelTemplate bro, ModelTemplate tl, ModelTemplate tlo, ModelTemplate tr, ModelTemplate tro, Identifier bottomside, Identifier bottom, Identifier topside, Identifier top) {
        TextureMapping bottomTex = new TextureMapping()
                .put(TextureSlot.SIDE, new Material(bottomside))
                .put(TextureSlot.BOTTOM, new Material(bottom));
        TextureMapping topTex = new TextureMapping()
                .put(TextureSlot.SIDE, new Material(topside))
                .put(TextureSlot.TOP, new Material(top));

        MultiVariant bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen;
        bottomLeft = BlockModelGenerators.plainVariant(bl.create(block.get(), bottomTex, blockModels.modelOutput));
        bottomLeftOpen = BlockModelGenerators.plainVariant(blo.create(block.get(), bottomTex, blockModels.modelOutput));
        bottomRight = BlockModelGenerators.plainVariant(br.create(block.get(), bottomTex, blockModels.modelOutput));
        bottomRightOpen = BlockModelGenerators.plainVariant(bro.create(block.get(), bottomTex, blockModels.modelOutput));
        topLeft = BlockModelGenerators.plainVariant(tl.create(block.get(), topTex, blockModels.modelOutput));
        topLeftOpen = BlockModelGenerators.plainVariant(tlo.create(block.get(), topTex, blockModels.modelOutput));
        topRight = BlockModelGenerators.plainVariant(tr.create(block.get(), topTex, blockModels.modelOutput));
        topRightOpen = BlockModelGenerators.plainVariant(tro.create(block.get(), topTex, blockModels.modelOutput));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createDoor(block.get(), bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen));
        this.blockModels.registerSimpleFlatItemModel(block.get().asItem());
    }

    /* Poles */
    public void pole(Supplier<? extends Block> block, ModelTemplate w, ModelTemplate h, ModelTemplate v, ModelTemplate c, Identifier full, Identifier top, Identifier bottom, Identifier side) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        MultiVariant whole, horizon, vertical, corner, fullblock;
        Identifier inventory;

        whole = BlockModelGenerators.plainVariant(w.create(block.get(), mapping, blockModels.modelOutput));
        horizon = BlockModelGenerators.plainVariant(h.create(block.get(), mapping, blockModels.modelOutput));
        vertical = BlockModelGenerators.plainVariant(v.create(block.get(), mapping, blockModels.modelOutput));
        corner = BlockModelGenerators.plainVariant(c.create(block.get(), mapping, blockModels.modelOutput));
        fullblock = BlockModelGenerators.plainVariant(full);
        inventory = POLE_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(poleBlock(block, whole, horizon, vertical, corner, fullblock));
        this.blockModels.registerSimpleItemModel(block.get(), inventory);
    }

    /* Beams */
    public void beam(Supplier<? extends Block> block, ModelTemplate w, ModelTemplate h, ModelTemplate v, ModelTemplate c, Identifier full, Identifier top, Identifier bottom, Identifier side) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        MultiVariant whole, horizon, vertical, corner, fullblock;
        Identifier inventory;

        whole = BlockModelGenerators.plainVariant(w.create(block.get(), mapping, blockModels.modelOutput));
        horizon = BlockModelGenerators.plainVariant(h.create(block.get(), mapping, blockModels.modelOutput));
        vertical = BlockModelGenerators.plainVariant(v.create(block.get(), mapping, blockModels.modelOutput));
        corner = BlockModelGenerators.plainVariant(c.create(block.get(), mapping, blockModels.modelOutput));
        fullblock = BlockModelGenerators.plainVariant(full);
        inventory = BEAM_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(beamBlock(block, whole, horizon, vertical, corner, fullblock));
        this.blockModels.registerSimpleItemModel(block.get(), inventory);
    }

    /* Walls */
    public void wall(Supplier<? extends Block> block, ModelTemplate post, ModelTemplate sidewall, ModelTemplate sidetall, Identifier side, Identifier top, Identifier bottom) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        MultiVariant wallpost,  wallside, walltall;
        Identifier inventory;

        wallpost = BlockModelGenerators.plainVariant(post.create(block.get(), mapping, blockModels.modelOutput));
        wallside = BlockModelGenerators.plainVariant(sidewall.create(block.get(), mapping, blockModels.modelOutput));
        walltall = BlockModelGenerators.plainVariant(sidetall.create(block.get(), mapping, blockModels.modelOutput));
        inventory = WALL_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(block.get(), wallpost, wallside, walltall));
        this.blockModels.registerSimpleItemModel(block.get(), inventory);
    }

    /* Saddle Doors */
    public void saddleDoor(Supplier<? extends Block> block, ModelTemplate leftDoor, ModelTemplate leftDoorOpen, ModelTemplate rightDoor, ModelTemplate rightDoorOpen, Identifier side, Identifier bottom, Identifier top) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        MultiVariant left = BlockModelGenerators.plainVariant(leftDoor.create(block.get(), mapping, blockModels.modelOutput));
        MultiVariant leftOpen = BlockModelGenerators.plainVariant(leftDoorOpen.create(block.get(), mapping, blockModels.modelOutput));
        MultiVariant right = BlockModelGenerators.plainVariant(rightDoor.create(block.get(), mapping, blockModels.modelOutput));
        MultiVariant rightOpen = BlockModelGenerators.plainVariant(rightDoorOpen.create(block.get(), mapping, blockModels.modelOutput));
        Identifier inventory = SADDLE_DOOR_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(saddleDoorBlock(block, left, leftOpen, right, rightOpen));
        this.blockModels.registerSimpleItemModel(block.get(), inventory);
    }

    /* Supports */
    public void support(Supplier<? extends Block> block, ModelTemplate baseModel, ModelTemplate baseTModel, ModelTemplate yModel, ModelTemplate yTModel, ModelTemplate xModel, ModelTemplate xTModel, ModelTemplate zModel, ModelTemplate zTModel, Identifier side, Identifier bottom, Identifier top) {
        TextureMapping mapping = makeMapping(side, bottom, top);
        MultiVariant base, baseTop, vertical, verticalTop ,horizontalX, horizontalXTop, horizontalZ, horizontalZTop;
        Identifier inventory;

        base = BlockModelGenerators.plainVariant(baseModel.create(block.get(), mapping, blockModels.modelOutput));
        baseTop = BlockModelGenerators.plainVariant(baseTModel.create(block.get(), mapping, blockModels.modelOutput));
        vertical = BlockModelGenerators.plainVariant(yModel.create(block.get(), mapping, blockModels.modelOutput));
        verticalTop = BlockModelGenerators.plainVariant(yTModel.create(block.get(), mapping, blockModels.modelOutput));
        horizontalX = BlockModelGenerators.plainVariant(xModel.create(block.get(), mapping, blockModels.modelOutput));
        horizontalXTop = BlockModelGenerators.plainVariant(xTModel.create(block.get(), mapping, blockModels.modelOutput));
        horizontalZ = BlockModelGenerators.plainVariant(zModel.create(block.get(), mapping, blockModels.modelOutput));
        horizontalZTop = BlockModelGenerators.plainVariant(zTModel.create(block.get(), mapping, blockModels.modelOutput));
        inventory = SUPPORT_INVENTORY.create(block.get(), mapping, blockModels.modelOutput);

        this.blockModels.blockStateOutput.accept(supportBlock(block, base, baseTop, vertical, verticalTop, horizontalX, horizontalXTop, horizontalZ, horizontalZTop));
        this.blockModels.registerSimpleItemModel(block.get(), inventory);
    }

    public BlockModelDefinitionGenerator saddleDoorBlock(Supplier<? extends Block> block, MultiVariant left, MultiVariant leftOpen, MultiVariant right, MultiVariant rightOpen) {
        return MultiVariantGenerator.dispatch(block.get())
                .with(PropertyDispatch.initial(
                                OrnamentSaddleDoor.FACING,
                                OrnamentSaddleDoor.HINGE,
                                OrnamentSaddleDoor.OPEN)
                        .select(
                                Direction.EAST, DoorHingeSide.LEFT, false,
                                left)
                        .select(
                                Direction.EAST, DoorHingeSide.LEFT, true,
                                leftOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(
                                Direction.EAST, DoorHingeSide.RIGHT, false,
                                right)
                        .select(
                                Direction.EAST, DoorHingeSide.RIGHT, true,
                                rightOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(
                                Direction.NORTH, DoorHingeSide.LEFT, false,
                                left.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(
                                Direction.NORTH, DoorHingeSide.LEFT, true,
                                leftOpen)
                        .select(
                                Direction.NORTH, DoorHingeSide.RIGHT, false,
                                right.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(
                                Direction.NORTH, DoorHingeSide.RIGHT, true,
                                rightOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(
                                Direction.SOUTH, DoorHingeSide.LEFT, false,
                                left.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(
                                Direction.SOUTH, DoorHingeSide.LEFT, true,
                                leftOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(
                                Direction.SOUTH, DoorHingeSide.RIGHT, false,
                                right.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)))
                        .select(
                                Direction.SOUTH, DoorHingeSide.RIGHT, true,
                                rightOpen)
                        .select(
                                Direction.WEST, DoorHingeSide.LEFT, false,
                                left.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(
                                Direction.WEST, DoorHingeSide.LEFT, true,
                                leftOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)))
                        .select(
                                Direction.WEST, DoorHingeSide.RIGHT, false,
                                right.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)))
                        .select(
                                Direction.WEST, DoorHingeSide.RIGHT, true,
                                rightOpen.with(VariantMutator.Y_ROT.withValue(Quadrant.R90))));
    }

    public BlockModelDefinitionGenerator poleBlock(Supplier<? extends Block> block, MultiVariant whole, MultiVariant horizon, MultiVariant vertical, MultiVariant corner, MultiVariant fullblock) {
        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());
        poleModelWhole(builder, whole, Quadrant.R0, OrnamentPole.TOP_LEFT, OrnamentPole.TOP_RIGHT, OrnamentPole.BOTTOM_LEFT);
        poleModelWhole(builder, whole, Quadrant.R90, OrnamentPole.TOP_RIGHT, OrnamentPole.TOP_LEFT, OrnamentPole.BOTTOM_RIGHT);
        poleModelWhole(builder, whole, Quadrant.R180, OrnamentPole.BOTTOM_RIGHT, OrnamentPole.TOP_RIGHT, OrnamentPole.BOTTOM_LEFT);
        poleModelWhole(builder, whole, Quadrant.R270, OrnamentPole.BOTTOM_LEFT, OrnamentPole.TOP_LEFT, OrnamentPole.BOTTOM_RIGHT);
        poleModelLength(builder, horizon, Quadrant.R0, OrnamentPole.TOP_LEFT, OrnamentPole.TOP_RIGHT, OrnamentPole.BOTTOM_LEFT);
        poleModelLength(builder, horizon, Quadrant.R90, OrnamentPole.TOP_RIGHT, OrnamentPole.BOTTOM_RIGHT, OrnamentPole.TOP_LEFT);
        poleModelLength(builder, horizon, Quadrant.R180, OrnamentPole.BOTTOM_RIGHT, OrnamentPole.BOTTOM_LEFT, OrnamentPole.TOP_RIGHT);
        poleModelLength(builder, horizon, Quadrant.R270, OrnamentPole.BOTTOM_LEFT, OrnamentPole.TOP_LEFT, OrnamentPole.BOTTOM_RIGHT);
        poleModelLength(builder, vertical, Quadrant.R0, OrnamentPole.TOP_LEFT, OrnamentPole.BOTTOM_LEFT, OrnamentPole.TOP_RIGHT);
        poleModelLength(builder, vertical, Quadrant.R90, OrnamentPole.TOP_RIGHT, OrnamentPole.TOP_LEFT, OrnamentPole.BOTTOM_RIGHT);
        poleModelLength(builder, vertical, Quadrant.R180, OrnamentPole.BOTTOM_RIGHT, OrnamentPole.TOP_RIGHT, OrnamentPole.BOTTOM_LEFT);
        poleModelLength(builder, vertical, Quadrant.R270, OrnamentPole.BOTTOM_LEFT, OrnamentPole.BOTTOM_RIGHT, OrnamentPole.TOP_LEFT);
        poleModelCorner(builder, corner, Quadrant.R0, true, true, true, false);
        poleModelCorner(builder, corner, Quadrant.R90, true, true, false, true);
        poleModelCorner(builder, corner, Quadrant.R180, false, true, true, true);
        poleModelCorner(builder, corner, Quadrant.R270, true, false, true, true);

        return builder.with(
                BlockModelGenerators.condition().term(OrnamentPole.TOP_LEFT, true).term(OrnamentPole.TOP_RIGHT, true).term(OrnamentPole.BOTTOM_LEFT, true).term(OrnamentPole.BOTTOM_RIGHT, true),
                fullblock);
    }

    public void poleModelWhole(MultiPartGenerator builder, MultiVariant whole, Quadrant yRot, BooleanProperty main, BooleanProperty c1, BooleanProperty c2) {
        poleModelTri(builder, whole, yRot, main, true, c1, false, c2, false);
    }

    public void poleModelLength(MultiPartGenerator builder, MultiVariant length, Quadrant yRot, BooleanProperty main, BooleanProperty c1, BooleanProperty c2) {
        poleModelTri(builder, length, yRot, main, true, c1, true, c2, false);
    }

    public void poleModelTri(MultiPartGenerator builder, MultiVariant model, Quadrant yRot, BooleanProperty main, boolean mFlag, BooleanProperty c1, boolean c1Flag, BooleanProperty c2, boolean c2Flag) {
        builder.with(
                BlockModelGenerators.condition().term(main, mFlag).term(c1, c1Flag).term(c2, c2Flag),
                model.with(VariantMutator.Y_ROT.withValue(yRot))
                        .with(VariantMutator.UV_LOCK.withValue(yRot != Quadrant.R0)));
    }

    public void poleModelCorner(MultiPartGenerator builder, MultiVariant model, Quadrant yRot, boolean tlFlag, boolean trFlag, boolean blFlag, boolean brFlag) {
        builder.with(
                BlockModelGenerators.condition().term(OrnamentPole.TOP_LEFT, tlFlag).term(OrnamentPole.TOP_RIGHT, trFlag).term(OrnamentPole.BOTTOM_LEFT, blFlag).term(OrnamentPole.BOTTOM_RIGHT, brFlag),
                model.with(VariantMutator.Y_ROT.withValue(yRot))
                        .with(VariantMutator.UV_LOCK.withValue(yRot != Quadrant.R0)));
    }

    public BlockModelDefinitionGenerator beamBlock(Supplier<? extends Block> block, MultiVariant whole, MultiVariant horizon, MultiVariant vertical, MultiVariant corner, MultiVariant fullblock) {
        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());
        beamModelWhole(builder, whole, Quadrant.R180, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, whole, Quadrant.R180, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, whole, Quadrant.R180, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, whole, Quadrant.R180, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, whole, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, whole, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, whole, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, whole, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, horizon, Quadrant.R180, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, horizon, Quadrant.R180, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, horizon, Quadrant.R180, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, horizon, Quadrant.R180, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, horizon, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, horizon, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, horizon, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, horizon, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vertical, Quadrant.R180, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vertical, Quadrant.R180, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vertical, Quadrant.R180, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, vertical, Quadrant.R180, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, vertical, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, vertical, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, vertical, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, vertical, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelCorner(builder, corner, Quadrant.R180, Quadrant.R180, Direction.Axis.X, true, true, true, false);
        beamModelCorner(builder, corner, Quadrant.R180, Quadrant.R90, Direction.Axis.Z, true, true, true, false);
        beamModelCorner(builder, corner, Quadrant.R180, Quadrant.R0, Direction.Axis.X, true, true, false, true);
        beamModelCorner(builder, corner, Quadrant.R180, Quadrant.R270, Direction.Axis.Z, true, true, false, true);
        beamModelCorner(builder, corner, Quadrant.R0, Quadrant.R180, Direction.Axis.X, false, true, true, true);
        beamModelCorner(builder, corner, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, false, true, true, true);
        beamModelCorner(builder, corner, Quadrant.R0, Quadrant.R0, Direction.Axis.X, true, false, true, true);
        beamModelCorner(builder, corner, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, true, false, true, true);

        return builder.with(
                BlockModelGenerators.condition().term(OrnamentBeam.TOP_LEFT, true).term(OrnamentBeam.TOP_RIGHT, true).term(OrnamentBeam.BOTTOM_LEFT, true).term(OrnamentBeam.BOTTOM_RIGHT, true),
                fullblock);
    }

    public void beamModelWhole(MultiPartGenerator builder, MultiVariant model, Quadrant xRot, Quadrant yRot, Direction.Axis axis, BooleanProperty main, BooleanProperty c1, BooleanProperty c2) {
        beamModelTri(builder, model, xRot, yRot, axis, main, true, c1, false, c2, false);
    }

    public void beamModelLength(MultiPartGenerator builder, MultiVariant model, Quadrant xRot, Quadrant yRot, Direction.Axis axis, BooleanProperty main, BooleanProperty c1, BooleanProperty c2) {
        beamModelTri(builder, model, xRot, yRot, axis, main, true, c1, true, c2, false);
    }

    public void beamModelTri(MultiPartGenerator builder, MultiVariant model, Quadrant xRot, Quadrant yRot, Direction.Axis axis, BooleanProperty main, boolean mFlag, BooleanProperty c1, boolean c1Flag, BooleanProperty c2, boolean c2Flag) {
        builder.with(
                BlockModelGenerators.condition().term(BlockStateProperties.HORIZONTAL_AXIS, axis).term(main, mFlag).term(c1, c1Flag).term(c2, c2Flag),
                model.with(VariantMutator.X_ROT.withValue(xRot))
                        .with(VariantMutator.Y_ROT.withValue(yRot))
                        .with(VariantMutator.UV_LOCK.withValue(xRot != Quadrant.R0 || yRot != Quadrant.R0)));
    }

    public void beamModelCorner(MultiPartGenerator builder, MultiVariant model, Quadrant xRot, Quadrant yRot, Direction.Axis axis, boolean tlFlag, boolean trFlag, boolean blFlag, boolean brFlag) {
        builder.with(
                BlockModelGenerators.condition().term(BlockStateProperties.HORIZONTAL_AXIS, axis)
                        .term(OrnamentBeam.TOP_LEFT, tlFlag).term(OrnamentBeam.TOP_RIGHT, trFlag).term(OrnamentBeam.BOTTOM_LEFT, blFlag).term(OrnamentBeam.BOTTOM_RIGHT, brFlag),
                model.with(VariantMutator.X_ROT.withValue(xRot))
                        .with(VariantMutator.Y_ROT.withValue(yRot))
                        .with(VariantMutator.UV_LOCK.withValue(xRot != Quadrant.R0 || yRot != Quadrant.R0)));
    }

    public BlockModelDefinitionGenerator supportBlock(Supplier<? extends Block> block, MultiVariant base, MultiVariant basetop, MultiVariant vertical, MultiVariant verticaltop, MultiVariant horizontalX, MultiVariant horizontalXtop, MultiVariant horizontalZ, MultiVariant horizontalZtop) {
        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());
        supportModelBase(builder, base, OrnamentSupport.CornerType.TOP_LEFT, false, Quadrant.R0);
        supportModelBase(builder, base, OrnamentSupport.CornerType.TOP_RIGHT, false, Quadrant.R90);
        supportModelBase(builder, base, OrnamentSupport.CornerType.BOTTOM_RIGHT, false, Quadrant.R180);
        supportModelBase(builder, base, OrnamentSupport.CornerType.BOTTOM_LEFT, false, Quadrant.R270);
        supportModelBase(builder, basetop, OrnamentSupport.CornerType.TOP_LEFT, true, Quadrant.R0);
        supportModelBase(builder, basetop, OrnamentSupport.CornerType.TOP_RIGHT, true, Quadrant.R90);
        supportModelBase(builder, basetop, OrnamentSupport.CornerType.BOTTOM_RIGHT, true, Quadrant.R180);
        supportModelBase(builder, basetop, OrnamentSupport.CornerType.BOTTOM_LEFT, true, Quadrant.R270);
        supportModelConnect(builder, vertical, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.TB_CONNECT, false, Quadrant.R0);
        supportModelConnect(builder, vertical, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.TB_CONNECT, false, Quadrant.R90);
        supportModelConnect(builder, vertical, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.TB_CONNECT, false, Quadrant.R180);
        supportModelConnect(builder, vertical, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.TB_CONNECT, false, Quadrant.R270);
        supportModelConnect(builder, verticaltop, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.TB_CONNECT, true, Quadrant.R0);
        supportModelConnect(builder, verticaltop, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.TB_CONNECT, true, Quadrant.R90);
        supportModelConnect(builder, verticaltop, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.TB_CONNECT, true, Quadrant.R180);
        supportModelConnect(builder, verticaltop, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.TB_CONNECT, true, Quadrant.R270);
        supportModelConnect(builder, horizontalZ, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.NS_CONNECT, false, Quadrant.R0);
        supportModelConnect(builder, horizontalX, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.NS_CONNECT, false, Quadrant.R90);
        supportModelConnect(builder, horizontalZ, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.NS_CONNECT, false, Quadrant.R180);
        supportModelConnect(builder, horizontalX, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.NS_CONNECT, false, Quadrant.R270);
        supportModelConnect(builder, horizontalZtop, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.NS_CONNECT, true, Quadrant.R0);
        supportModelConnect(builder, horizontalXtop, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.NS_CONNECT, true, Quadrant.R90);
        supportModelConnect(builder, horizontalZtop, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.NS_CONNECT, true, Quadrant.R180);
        supportModelConnect(builder, horizontalXtop, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.NS_CONNECT, true, Quadrant.R270);
        supportModelConnect(builder, horizontalX, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.EW_CONNECT, false, Quadrant.R0);
        supportModelConnect(builder, horizontalZ, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.EW_CONNECT, false, Quadrant.R90);
        supportModelConnect(builder, horizontalX, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.EW_CONNECT, false, Quadrant.R180);
        supportModelConnect(builder, horizontalZ, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.EW_CONNECT, false, Quadrant.R270);
        supportModelConnect(builder, horizontalXtop, OrnamentSupport.CornerType.TOP_LEFT, OrnamentSupport.EW_CONNECT, true, Quadrant.R0);
        supportModelConnect(builder, horizontalZtop, OrnamentSupport.CornerType.TOP_RIGHT, OrnamentSupport.EW_CONNECT, true, Quadrant.R90);
        supportModelConnect(builder, horizontalXtop, OrnamentSupport.CornerType.BOTTOM_RIGHT, OrnamentSupport.EW_CONNECT, true, Quadrant.R180);
        supportModelConnect(builder, horizontalZtop, OrnamentSupport.CornerType.BOTTOM_LEFT, OrnamentSupport.EW_CONNECT, true, Quadrant.R270);
        return builder;
    }

    public void supportModelBase(MultiPartGenerator builder, MultiVariant model, OrnamentSupport.CornerType corner, boolean upper, Quadrant y) {
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, corner).term(OrnamentSupport.UPPER_HALF, upper),
                model.with(VariantMutator.Y_ROT.withValue(y)).with(VariantMutator.UV_LOCK.withValue(true)));
    }

    public void supportModelConnect(MultiPartGenerator builder, MultiVariant model, OrnamentSupport.CornerType corner, BooleanProperty connect, boolean upper, Quadrant y) {
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, corner).term(OrnamentSupport.UPPER_HALF, upper).term(connect, true),
                model.with(VariantMutator.Y_ROT.withValue(y)).with(VariantMutator.UV_LOCK.withValue(true)));
    }

    /**
     * A helper class for block model datagen.
     * blockStates is populated with all valid blocks in the provided OrnamentFamily, but blocks can be skipped for more custom models.
     * All blocks have a "top", "side", and "bottom" texture, unifying all blocks that have a full, column, or top-bottom texture.
     * Textures are provided separately for Trapdoors, Doors, and Saddle Doors. Helper methods exist for Saddle Doors that share a Trapdoor model.
     */
    public static class BlockStateManager {
        private final Map<Ornament, DeferredBlock<Block>> blockStates = Maps.newHashMap();
        private Identifier topTexture;
        private Identifier sideTexture;
        private Identifier bottomTexture;
        private Identifier fullBlockModel;
        private Identifier trapdoorTexture;
        private boolean orientable;
        private Identifier doorTopTexture;
        private Identifier doorSideTopTexture;
        private Identifier doorBottomTexture;
        private Identifier doorSideBottomTexture;
        private Identifier saddledoorTopTexture;
        private Identifier saddledoorSideTexture;
        private Identifier saddledoorBottomTexture;

        public static class Builder {
            BlockStateManager blockStateManager;

            public Builder(OrnamentFamily family) {
                this.blockStateManager = new BlockStateManager();
                this.blockStateManager.blockStates.putAll(family.getOrnaments());
            }

            /**
             * Skips a specified Ornament. Use this for special cases of generation. This won't do anything if there is no Ornament to skip.
             * @param ornament The ornament to skip.
             */
            public Builder skipBlock(Ornament ornament) {
                this.blockStateManager.blockStates.remove(ornament);
                return this;
            }

            /**
             * Use this if the block model only has one texture across all faces.
             */
            public Builder allTexture(Identifier identifier) {
                return topBottomTexture(identifier, identifier, identifier);
            }

            /**
             * Use this if the block model has the same texture on the top and bottom.
             */
            public Builder columnTexture(Identifier end, Identifier side) {
                return this.topBottomTexture(end, side, end);
            }

            /**
             * Use this if the block model has different top and bottom textures, but the same texture on the rest of the sides.
             */
            public Builder topBottomTexture(Identifier top, Identifier side, Identifier bottom) {
                this.blockStateManager.topTexture = top;
                this.blockStateManager.sideTexture = side;
                this.blockStateManager.bottomTexture = bottom;
                return this;
            }

            /**
             * For providing a full block model from
             * @param block The parent block model that should be referenced.
             */
            public Builder fullBlockModel(Supplier<? extends Block> block) {
                return this.fullBlockModel(ModelLocationUtils.getModelLocation(block.get()));
            }

            /**
             * For providing a full block if one does not exist prior. Ideally, this shouldn't be required since Ornamental relies on parent mods, but is an option.
             * @param location The block model location.
             */
            public Builder fullBlockModel(Identifier location) {
                this.blockStateManager.fullBlockModel = location;
                return this;
            }

            /**
             * Provides an individual Trapdoor texture.
             * @param texture The texture. Will apply to all faces.
             * @param orientable If the model should use the orientable Trapdoor models
             */
            public Builder trapdoorTextures(Identifier texture, boolean orientable) {
                this.blockStateManager.trapdoorTexture = texture;
                this.blockStateManager.orientable = orientable;
                return this;
            }

            /**
             * Provides a single texture that applies to both halves of the door.
             */
            public Builder doorMatchingHalf(Identifier identifier) {
                return this.doorTextures(identifier, identifier, identifier, identifier);
            }

            /**
             * Provides a single texture that applies to one half of each door.
             */
            public Builder doorTopAndBottom(Identifier topTexture, Identifier bottomTexture) {
                return this.doorTextures(topTexture, topTexture, bottomTexture, bottomTexture);
            }

            /**
             * Provides individual textures for each half of the door, such as if the door should have a separate top texture from the sides, and vice versa for the bottom half.
             */
            public Builder doorTextures(Identifier top, Identifier topSide, Identifier bottom, Identifier bottomSide) {
                this.blockStateManager.doorTopTexture = top;
                this.blockStateManager.doorSideTopTexture = topSide;
                this.blockStateManager.doorBottomTexture = bottom;
                this.blockStateManager.doorSideBottomTexture = bottomSide;
                return this;
            }

            /**
             * Provides a single texture for a Saddle Door.
             */
            public Builder saddleDoorTexture(Identifier texture) {
                return this.saddleDoorTextures(texture, texture, texture);
            }

            /**
             * Provides textures for the Saddle Door where the top and bottom are separate.
             */
            public Builder saddleDoorTextures(Identifier top, Identifier side, Identifier bottom) {
                this.blockStateManager.saddledoorTopTexture = top;
                this.blockStateManager.saddledoorSideTexture = side;
                this.blockStateManager.saddledoorBottomTexture = bottom;
                return this;
            }


            /**
             * Creates matching textures for a Trapdoor and Saddle Door.
             */
            public Builder trapdoorAndSaddledoor(Identifier texture, boolean orientable) {
                this.blockStateManager.trapdoorTexture = texture;
                this.blockStateManager.saddledoorTopTexture = this.blockStateManager.trapdoorTexture;
                this.blockStateManager.saddledoorSideTexture = this.blockStateManager.trapdoorTexture;
                this.blockStateManager.saddledoorBottomTexture = this.blockStateManager.trapdoorTexture;
                this.blockStateManager.orientable = orientable;
                return this;
            }

            public BlockStateManager build() {
                return this.blockStateManager;
            }
        }
    }
}
