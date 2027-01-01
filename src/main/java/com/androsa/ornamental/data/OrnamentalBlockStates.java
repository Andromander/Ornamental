package com.androsa.ornamental.data;

import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.registry.ModBlocks;
import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.data.provider.OrnamentalBlockStateProvider;
import com.mojang.math.Quadrant;
import net.minecraft.client.color.item.GrassColorSource;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.*;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.neoforged.neoforge.client.model.generators.template.ExtendedModelTemplateBuilder;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.function.Supplier;

public class OrnamentalBlockStates extends OrnamentalBlockStateProvider {

    public OrnamentalBlockStates(BlockModelGenerators blockModels) {
        super(blockModels, OrnamentalMod.MODID, "minecraft");
    }

    @Override
    public void runBlockGen() {
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.IRON_FAMILY)
                .allTexture(locParent("iron_block"))
                .fullBlockModel(() -> Blocks.IRON_BLOCK)
                .saddleDoorTexture(locParent("iron_trapdoor"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.GOLD_FAMILY)
                .allTexture(locParent("gold_block"))
                .fullBlockModel(() -> Blocks.GOLD_BLOCK)
                .trapdoorAndSaddledoor(locMod("gold_trapdoor"), true)
                .doorTopAndBottom(locMod("gold_door_top"), locMod("gold_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.DIAMOND_FAMILY)
                .allTexture(locParent("diamond_block"))
                .fullBlockModel(() -> Blocks.DIAMOND_BLOCK)
                .trapdoorAndSaddledoor(locMod("diamond_trapdoor"), true)
                .doorTopAndBottom(locMod("diamond_door_top"), locMod("diamond_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.EMERALD_FAMILY)
                .allTexture(locParent("emerald_block"))
                .fullBlockModel(() -> Blocks.EMERALD_BLOCK)
                .trapdoorAndSaddledoor(locMod("emerald_trapdoor"), true)
                .doorTopAndBottom(locMod("emerald_door_top"), locMod("emerald_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.LAPIS_FAMILY)
                .allTexture(locParent("lapis_block"))
                .fullBlockModel(() -> Blocks.LAPIS_BLOCK)
                .trapdoorAndSaddledoor(locMod("lapis_trapdoor"), true)
                .doorTopAndBottom(locMod("lapis_door_top"), locMod("lapis_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.OBSIDIAN_FAMILY)
                .allTexture(locParent("obsidian"))
                .fullBlockModel(() -> Blocks.OBSIDIAN)
                .trapdoorAndSaddledoor(locMod("obsidian_trapdoor"), true)
                .doorTopAndBottom(locMod("obsidian_door_top"), locMod("obsidian_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.COAL_FAMILY)
                .allTexture(locParent("coal_block"))
                .fullBlockModel(() -> Blocks.COAL_BLOCK)
                .trapdoorAndSaddledoor(locMod("coal_trapdoor"), true)
                .doorTopAndBottom(locMod("coal_door_top"), locMod("coal_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.REDSTONE_FAMILY)
                .allTexture(locParent("redstone_block"))
                .fullBlockModel(() -> Blocks.REDSTONE_BLOCK)
                .trapdoorAndSaddledoor(locMod("redstone_trapdoor"), true)
                .doorTopAndBottom(locMod("redstone_door_top"), locMod("redstone_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.MISSINGNO_FAMILY)
                .allTexture(locMod("missingno"))
                .fullBlockModel(locMod("missingno"))
                .trapdoorAndSaddledoor(locMod("missingno"), false)
                .doorMatchingHalf(locMod("missingno"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.CLAY_FAMILY)
                .allTexture(locParent("clay"))
                .fullBlockModel(() -> Blocks.CLAY)
                .trapdoorAndSaddledoor(locMod("clay_trapdoor"), true)
                .doorTopAndBottom(locMod("clay_door_top"), locMod("clay_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.DIRT_FAMILY)
                .allTexture(locParent("dirt"))
                .fullBlockModel(() -> Blocks.DIRT)
                .trapdoorAndSaddledoor(locParent("dirt"), false)
                .doorMatchingHalf(locParent("dirt"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.HAY_FAMILY)
                .columnTexture(locParent("hay_block_top"), locParent("hay_block_side"))
                .fullBlockModel(() -> Blocks.HAY_BLOCK)
                .trapdoorAndSaddledoor(locMod("hay_trapdoor"), true)
                .doorTopAndBottom(locMod("hay_door_top"), locMod("hay_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.BRICK_FAMILY)
                .allTexture(locParent("bricks"))
                .fullBlockModel(() -> Blocks.BRICKS)
                .trapdoorAndSaddledoor(locParent("bricks"), false)
                .doorMatchingHalf(locParent("bricks"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.QUARTZ_FAMILY)
                .columnTexture(locParent("quartz_block_top"), locParent("quartz_block_side"))
                .fullBlockModel(() -> Blocks.QUARTZ_BLOCK)
                .trapdoorAndSaddledoor(locMod("quartz_trapdoor"), true)
                .doorTopAndBottom(locMod("quartz_door_top"), locMod("quartz_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.BONE_FAMILY)
                .columnTexture(locParent("bone_block_top"), locParent("bone_block_side"))
                .fullBlockModel(() -> Blocks.BONE_BLOCK)
                .trapdoorAndSaddledoor(locMod("bone_trapdoor"), true)
                .doorTopAndBottom(locMod("bone_door_top"), locMod("bone_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.NETHER_BRICK_FAMILY)
                .allTexture(locParent("nether_bricks"))
                .fullBlockModel(() -> Blocks.NETHER_BRICKS)
                .trapdoorAndSaddledoor(locMod("nether_brick_trapdoor"), true)
                .doorTopAndBottom(locMod("nether_brick_door_top"), locMod("nether_brick_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.RED_NETHER_BRICK_FAMILY)
                .allTexture(locParent("red_nether_bricks"))
                .fullBlockModel(() -> Blocks.RED_NETHER_BRICKS)
                .trapdoorAndSaddledoor(locMod("red_nether_brick_trapdoor"), true)
                .doorTopAndBottom(locMod("red_nether_brick_door_top"), locMod("red_nether_brick_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.SNOW_FAMILY)
                .allTexture(locParent("snow"))
                .fullBlockModel(() -> Blocks.SNOW_BLOCK)
                .trapdoorAndSaddledoor(locMod("snow_trapdoor"), true)
                .doorTopAndBottom(locMod("snow_door_top"), locMod("snow_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.ICE_FAMILY)
                .skipBlock(Ornament.STAIR).skipBlock(Ornament.FENCE).skipBlock(Ornament.WALL)
                .allTexture(locParent("ice"))
                .fullBlockModel(() -> Blocks.ICE)
                .trapdoorAndSaddledoor(locMod("ice_trapdoor"), true)
                .doorTopAndBottom(locMod("ice_door_top"), locMod("ice_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.PACKED_ICE_FAMILY)
                .allTexture(locParent("packed_ice"))
                .fullBlockModel(() -> Blocks.PACKED_ICE)
                .trapdoorAndSaddledoor(locMod("packed_ice_trapdoor"), true)
                .doorTopAndBottom(locMod("packed_ice_door_top"), locMod("packed_ice_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.BLUE_ICE_FAMILY)
                .allTexture(locParent("blue_ice"))
                .fullBlockModel(() -> Blocks.BLUE_ICE)
                .trapdoorAndSaddledoor(locMod("blue_ice_trapdoor"), true)
                .doorTopAndBottom(locMod("blue_ice_door_top"), locMod("blue_ice_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.NETHERITE_FAMILY)
                .allTexture(locParent("netherite_block"))
                .fullBlockModel(() -> Blocks.NETHERITE_BLOCK)
                .trapdoorAndSaddledoor(locMod("netherite_trapdoor"), true)
                .doorTopAndBottom(locMod("netherite_door_top"), locMod("netherite_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.COPPER_FAMILY)
                .allTexture(locParent("copper_block"))
                .fullBlockModel(() -> Blocks.COPPER_BLOCK.weathering().unaffected())
                .saddleDoorTexture(locParent("copper_trapdoor"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.EXPOSED_COPPER_FAMILY)
                .allTexture(locParent("exposed_copper"))
                .fullBlockModel(() -> Blocks.COPPER_BLOCK.weathering().exposed())
                .saddleDoorTexture(locParent("exposed_copper_trapdoor"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.WEATHERED_COPPER_FAMILY)
                .allTexture(locParent("weathered_copper"))
                .fullBlockModel(() -> Blocks.COPPER_BLOCK.weathering().weathered())
                .saddleDoorTexture(locParent("weathered_copper_trapdoor"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.OXIDIZED_COPPER_FAMILY)
                .allTexture(locParent("oxidized_copper"))
                .fullBlockModel(() -> Blocks.COPPER_BLOCK.weathering().oxidized())
                .saddleDoorTexture(locParent("oxidized_copper_trapdoor"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.AMETHYST_FAMILY)
                .allTexture(locParent("amethyst_block"))
                .fullBlockModel(() -> Blocks.AMETHYST_BLOCK)
                .trapdoorAndSaddledoor(locMod("amethyst_trapdoor"), true)
                .doorTopAndBottom(locMod("amethyst_door_top"), locMod("amethyst_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.MAGMA_FAMILY)
                .allTexture(locParent("magma"))
                .fullBlockModel(() -> Blocks.MAGMA_BLOCK)
                .trapdoorAndSaddledoor(locMod("magma_trapdoor"), true)
                .doorTopAndBottom(locMod("magma_door_top"), locMod("magma_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.CALCITE_FAMILY)
                .allTexture(locParent("calcite"))
                .fullBlockModel(() -> Blocks.CALCITE)
                .trapdoorAndSaddledoor(locMod("calcite_trapdoor"), true)
                .doorTopAndBottom(locMod("calcite_door_top"), locMod("calcite_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.CUT_COPPER_FAMILY)
                .allTexture(locParent("cut_copper"))
                .fullBlockModel(() -> Blocks.CUT_COPPER.weathering().unaffected())
                .trapdoorAndSaddledoor(locMod("cut_copper_trapdoor"), true)
                .doorTopAndBottom(locMod("cut_copper_door_top"), locMod("cut_copper_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.EXPOSED_CUT_COPPER_FAMILY)
                .allTexture(locParent("exposed_cut_copper"))
                .fullBlockModel(() -> Blocks.CUT_COPPER.weathering().exposed())
                .trapdoorAndSaddledoor(locMod("exposed_cut_copper_trapdoor"), true)
                .doorTopAndBottom(locMod("exposed_cut_copper_door_top"), locMod("exposed_cut_copper_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.WEATHERED_CUT_COPPER_FAMILY)
                .allTexture(locParent("weathered_cut_copper"))
                .fullBlockModel(() -> Blocks.CUT_COPPER.weathering().weathered())
                .trapdoorAndSaddledoor(locMod("weathered_cut_copper_trapdoor"), true)
                .doorTopAndBottom(locMod("weathered_cut_copper_door_top"), locMod("weathered_cut_copper_door_bottom"))
                .build());
        generateBlockStates(new BlockStateManager.Builder(ModBlocks.OXIDIZED_CUT_COPPER_FAMILY)
                .allTexture(locParent("oxidized_cut_copper"))
                .fullBlockModel(() -> Blocks.CUT_COPPER.weathering().oxidized())
                .trapdoorAndSaddledoor(locMod("oxidized_cut_copper_trapdoor"), true)
                .doorTopAndBottom(locMod("oxidized_cut_copper_door_top"), locMod("oxidized_cut_copper_door_bottom"))
                .build());

        hexamodelStairsBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.STAIR), "grass", true);
        modelSlabBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SLAB), () -> Blocks.GRASS_BLOCK, "grass", true);
        modelFenceBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.FENCE), "grass", true);
        modelTrapdoorBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.TRAPDOOR), "grass", true);
        modelFenceGateBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.FENCE_GATE), "grass", true);
        halfDirtDoorBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.DOOR), "grass");
        modelPoleBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.POLE), "grass", () -> Blocks.GRASS_BLOCK, true);
        halfDirtBeamBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.BEAM), () -> Blocks.GRASS_BLOCK, "grass", true, true);
        modelWallBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.WALL), "grass", true);
        modelSaddleDoorBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SADDLE_DOOR), "grass", true);
        dirtSupportBlock(ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SUPPORT), "grass", true);

        hexamodelStairsBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.STAIR), "path", false);
        modelSlabBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.SLAB), () -> Blocks.DIRT_PATH, "path", false);
        modelFenceBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.FENCE), "path", false);
        modelTrapdoorBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.TRAPDOOR), "path", false);
        modelFenceGateBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.FENCE_GATE), "path", false);
        halfDirtDoorBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.DOOR), "path");
        modelPoleBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.POLE), "path", () -> Blocks.DIRT_PATH, false);
        halfDirtBeamBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.BEAM), () -> Blocks.DIRT_PATH, "path", false, false);
        modelWallBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.WALL), "path", false);
        modelSaddleDoorBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.SADDLE_DOOR), "path", false);
        dirtSupportBlock(ModBlocks.PATH_FAMILY.getOrnament(Ornament.SUPPORT), "path", false);

        modelStairsBlock(ModBlocks.ICE_FAMILY.getOrnament(Ornament.STAIR), "ice");
        modelFenceBlock(ModBlocks.ICE_FAMILY.getOrnament(Ornament.FENCE), "ice", false);
        modelIceWall(ModBlocks.ICE_FAMILY.getOrnament(Ornament.WALL));
    }

    public void modelStairsBlock(Supplier<? extends Block> block, String path) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier inventory = key.withPath(s -> dir + s);
        MultiVariant stairs = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s));
        MultiVariant innerstairs = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_inner"));
        MultiVariant outerstairs = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_outer"));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createStairs(block.get(), innerstairs, stairs, outerstairs));
        this.blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
    }

    public void hexamodelStairsBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier inventory = key.withPath(s -> dir + s + "_bottom_straight");
        MultiVariant bottomstraight = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_bottom_straight"));
        MultiVariant topstraight = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_straight"));
        MultiVariant bottominner = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_bottom_inner"));
        MultiVariant topinner = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_inner"));
        MultiVariant bottomouter = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_bottom_outer"));
        MultiVariant topouter = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_outer"));

        this.blockModels.blockStateOutput.accept(stairsBlock(block.get(), bottomstraight, topstraight, bottominner, topinner, bottomouter, topouter));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelSlabBlock(Supplier<? extends Block> block, Supplier<? extends Block> full, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier inventory = key.withPath(s -> dir + s);
        MultiVariant slab = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s));
        MultiVariant slabtop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top"));
        MultiVariant fullblock = BlockModelGenerators.plainVariant(new ExtendedModelTemplateBuilder()
                .parent(ModelLocationUtils.getModelLocation(full.get()))
                .suffix("_double")
                .build().create(block.get(), new TextureMapping().put(TextureSlot.PARTICLE, new Material(Identifier.withDefaultNamespace("dirt"))), blockModels.modelOutput));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createSlab(block.get(), slab, slabtop, fullblock));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelFenceBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier post = key.withPath(s -> dir + s + "_post");
        Identifier side = key.withPath(s -> dir + s + "_side");
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFence(block.get(), BlockModelGenerators.plainVariant(post), BlockModelGenerators.plainVariant(side)));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelTrapdoorBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier inventory = key.withPath(s -> dir + s + "_bottom");
        MultiVariant bottom = BlockModelGenerators.plainVariant(inventory);
        MultiVariant top = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top"));
        MultiVariant open = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_open"));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createTrapdoor(block.get(), top, bottom, open));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelFenceGateBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        Identifier inventory = key.withPath(s -> dir + s);
        MultiVariant gate = BlockModelGenerators.plainVariant(inventory);
        MultiVariant open = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_open"));
        MultiVariant wall = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_wall"));
        MultiVariant wallopen = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_wall_open"));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createFenceGate(block.get(), gate, open, wall, wallopen, false));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void halfDirtDoorBlock(Supplier<? extends Block> block, String path) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        DeferredBlock<Block> dirtdoor = ModBlocks.DIRT_FAMILY.getOrnament(Ornament.DOOR);
        MultiVariant bottomleft = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtdoor.get(), "_bottom_left"));
        MultiVariant bottomleftopen = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtdoor.get(), "_bottom_left_open"));
        MultiVariant bottomright = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtdoor.get(), "_bottom_right"));
        MultiVariant bottomrightopen = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtdoor.get(), "_bottom_right_open"));
        MultiVariant topleft = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_left"));
        MultiVariant topleftopen = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_left_open"));
        MultiVariant topright = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_right"));
        MultiVariant toprightopen = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_top_right_open"));

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createDoor(block.get(), bottomleft, bottomleftopen, bottomright, bottomrightopen, topleft, topleftopen, topright, toprightopen));
        this.blockModels.registerSimpleFlatItemModel(block.get().asItem());
    }

    public void modelPoleBlock(Supplier<? extends Block> block, String path, Supplier<? extends Block> full, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        MultiVariant whole = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_whole"));
        MultiVariant horizon = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal"));
        MultiVariant vertical = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_vertical"));
        MultiVariant corner = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_corner"));
        MultiVariant fullblock = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(full.get()));
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(poleBlock(block, whole, horizon, vertical, corner, fullblock));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void halfDirtBeamBlock(Supplier<? extends Block> block, Supplier<? extends Block> full, String path, boolean noface, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        DeferredBlock<Block> dirtbeam = ModBlocks.DIRT_FAMILY.getOrnament(Ornament.BEAM);
        MultiVariant wholetop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_whole_top"));
        MultiVariant wholebottom = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_whole_bottom"));
        MultiVariant horizontop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_top"));
        MultiVariant horizonbottom = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_bottom"));
        MultiVariant verticaltop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_vertical"));
        MultiVariant verticalbottom = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtbeam.get(), "_vertical"));
        MultiVariant cornertop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_corner"));
        MultiVariant cornerbottom = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(dirtbeam.get(), noface ? "_corner" : "_whole"));
        MultiVariant fullblock = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(full.get()));
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(beamBlock(block, wholetop, wholebottom, horizontop, horizonbottom, verticaltop, verticalbottom, cornertop, cornerbottom, fullblock));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelWallBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        MultiVariant post = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_post"));
        MultiVariant side = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_side"));
        MultiVariant tall = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_side_tall"));
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(BlockModelGenerators.createWall(block.get(), post, side, tall));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void modelIceWall(Supplier<? extends Block> block) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/ice/";
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(iceWall(block));
        blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
    }

    public void modelSaddleDoorBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        MultiVariant left = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_left"));
        MultiVariant leftOpen = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_left_open"));
        MultiVariant right = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_right"));
        MultiVariant rightOpen = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_right_open"));
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(saddleDoorBlock(block, left, leftOpen, right, rightOpen));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public void dirtSupportBlock(Supplier<? extends Block> block, String path, boolean tint) {
        Identifier dirt = BuiltInRegistries.BLOCK.getKey(ModBlocks.DIRT_FAMILY.getOrnament(Ornament.SUPPORT).get());
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/" + path + "/";
        MultiVariant base = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_base"));
        MultiVariant basetop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_base_top"));
        MultiVariant vertical = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_vertical"));
        MultiVariant verticaltop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_vertical_top"));
        MultiVariant x = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_x"));
        MultiVariant xtop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_x_top"));
        MultiVariant z = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_z"));
        MultiVariant ztop = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_horizontal_z_top"));
        Identifier inventory = key.withPath(s -> dir + s + "_inventory");

        this.blockModels.blockStateOutput.accept(dirtSupportBlock(block, base, basetop, vertical, verticaltop, x, xtop, z, ztop, BlockModelGenerators.plainVariant(dirt.withPath(s -> "block/" + s + "_base"))));
        if (tint) {
            blockModels.registerSimpleTintedItemModel(block.get(), inventory, new GrassColorSource());
        } else {
            blockModels.registerSimpleItemModel(block.get().asItem(), inventory);
        }
    }

    public BlockModelDefinitionGenerator stairsBlock(Block block, MultiVariant bs, MultiVariant ts, MultiVariant bi, MultiVariant ti, MultiVariant bo, MultiVariant to) {
        PropertyDispatch.C3<MultiVariant, Direction, Half, StairsShape> props = PropertyDispatch.initial(StairBlock.FACING, StairBlock.HALF, StairBlock.SHAPE);

        for (Direction dir : Direction.values()) {
            if (!dir.getAxis().isVertical()) {
                for (Half half : Half.values()) {
                    for (StairsShape shape: StairsShape.values()) {
                        if (shape == StairsShape.INNER_LEFT || shape == StairsShape.INNER_RIGHT)
                            selectStair(props, dir, half, shape, half == Half.TOP ? ti : bi);
                        if (shape == StairsShape.OUTER_LEFT || shape == StairsShape.OUTER_RIGHT)
                            selectStair(props, dir, half, shape, half == Half.TOP ? to : bo);
                        if (shape == StairsShape.STRAIGHT)
                            selectStair(props, dir, half, shape, half == Half.TOP ? ts : bs);
                    }
                }
            }
        }

        return MultiVariantGenerator.dispatch(block).with(props);
    }

    public void selectStair(PropertyDispatch.C3<MultiVariant, Direction, Half, StairsShape> props, Direction dir, Half half, StairsShape shape, MultiVariant model) {
        int rot = (int) dir.getClockWise().toYRot(); // Stairs model is rotated 90 degrees clockwise for some reason
        if (shape == StairsShape.INNER_LEFT || shape == StairsShape.OUTER_LEFT)
            rot += 270; // Left facing stairs are rotated 90 degrees clockwise
        if (shape == StairsShape.STRAIGHT && half == Half.TOP)
            rot += 90; // Top stairs are rotated 90 degrees clockwise
        Quadrant yRot = INT_TO_ROT.get(rot % 360);

        props.select(
                dir, half, shape,
                model.with(VariantMutator.X_ROT.withValue(half == Half.BOTTOM ? Quadrant.R0 : Quadrant.R180))
                        .with(VariantMutator.Y_ROT.withValue(yRot))
                        .with(VariantMutator.UV_LOCK.withValue(yRot != Quadrant.R0 || half == Half.TOP))); // Don't set uvlock for states that have no rotation
    }

    public BlockModelDefinitionGenerator beamBlock(Supplier<? extends Block> block, MultiVariant wt, MultiVariant wb, MultiVariant ht, MultiVariant hb, MultiVariant vt, MultiVariant vb, MultiVariant ct, MultiVariant cb, MultiVariant fullblock) {
        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());
        beamModelWhole(builder, wt, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, wt, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, wt, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, wt, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, wb, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, wb, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelWhole(builder, wb, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelWhole(builder, wb, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, ht, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, ht, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, ht, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, ht, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, hb, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, hb, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, hb, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, hb, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vt, Quadrant.R0, Quadrant.R0, Direction.Axis.X, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vt, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_RIGHT);
        beamModelLength(builder, vt, Quadrant.R0, Quadrant.R180, Direction.Axis.X, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, vt, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_LEFT);
        beamModelLength(builder, vb, Quadrant.R90, Quadrant.R90, Direction.Axis.X, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, vb, Quadrant.R90, Quadrant.R0, Direction.Axis.Z, OrnamentBeam.BOTTOM_LEFT, OrnamentBeam.TOP_LEFT, OrnamentBeam.BOTTOM_RIGHT);
        beamModelLength(builder, vb, Quadrant.R90, Quadrant.R270, Direction.Axis.X, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelLength(builder, vb, Quadrant.R90, Quadrant.R180, Direction.Axis.Z, OrnamentBeam.BOTTOM_RIGHT, OrnamentBeam.TOP_RIGHT, OrnamentBeam.BOTTOM_LEFT);
        beamModelCorner(builder, ct, Quadrant.R0, Quadrant.R0, Direction.Axis.X, true, true, true, false);
        beamModelCorner(builder, ct, Quadrant.R0, Quadrant.R270, Direction.Axis.Z, true, true, true, false);
        beamModelCorner(builder, ct, Quadrant.R0, Quadrant.R180, Direction.Axis.X, true, true, false, true);
        beamModelCorner(builder, ct, Quadrant.R0, Quadrant.R90, Direction.Axis.Z, true, true, false, true);
        beamModelCorner(builder, cb, Quadrant.R90, Quadrant.R270, Direction.Axis.X, false, true, true, true);
        beamModelCorner(builder, cb, Quadrant.R90, Quadrant.R180, Direction.Axis.Z, false, true, true, true);
        beamModelCorner(builder, cb, Quadrant.R90, Quadrant.R90, Direction.Axis.X, true, false, true, true);
        beamModelCorner(builder, cb, Quadrant.R90, Quadrant.R0, Direction.Axis.Z, true, false, true, true);

        return builder.with(
                BlockModelGenerators.condition().term(OrnamentBeam.TOP_LEFT, true).term(OrnamentBeam.TOP_RIGHT, true).term(OrnamentBeam.BOTTOM_LEFT, true).term(OrnamentBeam.BOTTOM_RIGHT, true),
                fullblock);
    }

    public BlockModelDefinitionGenerator iceWall(Supplier<? extends Block> block) {
        Identifier key = BuiltInRegistries.BLOCK.getKey(block.get());
        String dir = "block/ice/";

        MultiVariant post = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_post"));
        MultiVariant postside = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_post_side"));
        MultiVariant postsidetall = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_post_side_tall"));
        MultiVariant side = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_side"));
        MultiVariant sidetall = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_side_tall"));
        MultiVariant sidetallp = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_side_tall_piece"));
        MultiVariant seg = BlockModelGenerators.plainVariant(key.withPath(s -> dir + s + "_segment"));

        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());

        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, true),
                post);
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, false),
                seg);
        iceWallRotation(builder, OrnamentWall.EAST, Quadrant.R90, postside, side, postsidetall, sidetall, sidetallp);
        iceWallRotation(builder, OrnamentWall.NORTH, Quadrant.R0, postside, side, postsidetall, sidetall, sidetallp);
        iceWallRotation(builder, OrnamentWall.SOUTH, Quadrant.R180, postside, side, postsidetall, sidetall, sidetallp);
        iceWallRotation(builder, OrnamentWall.WEST, Quadrant.R270, postside, side, postsidetall, sidetall, sidetallp);

        return builder;
    }

    public void iceWallRotation(MultiPartGenerator builder, EnumProperty<WallSide> wallside, Quadrant rotation, MultiVariant postside, MultiVariant side, MultiVariant postsidetall, MultiVariant sidetall, MultiVariant sidetallp) {
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, true).term(wallside, WallSide.LOW),
                postside.with(VariantMutator.Y_ROT.withValue(rotation)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, false).term(wallside, WallSide.LOW),
                side.with(VariantMutator.Y_ROT.withValue(rotation)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, true).term(wallside, WallSide.TALL),
                postsidetall.with(VariantMutator.Y_ROT.withValue(rotation)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, false).term(wallside, WallSide.TALL),
                sidetall.with(VariantMutator.Y_ROT.withValue(rotation)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentWall.UP, false).term(wallside, WallSide.TALL),
                sidetallp.with(VariantMutator.Y_ROT.withValue(rotation)).with(VariantMutator.UV_LOCK.withValue(true)));
    }

    public BlockModelDefinitionGenerator dirtSupportBlock(Supplier<? extends Block> block, MultiVariant base, MultiVariant basetop, MultiVariant vertical, MultiVariant verticaltop, MultiVariant horizontalX, MultiVariant horizontalXtop, MultiVariant horizontalZ, MultiVariant horizontalZtop, MultiVariant dirt) {
        MultiPartGenerator builder = MultiPartGenerator.multiPart(block.get());
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, false),
                base.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, false),
                base.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, false),
                base.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, false),
                base.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, true),
                dirt.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, true),
                dirt.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, true),
                dirt.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.UPPER_HALF, false).term(OrnamentSupport.TB_CONNECT, true),
                dirt.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.UPPER_HALF, true),
                basetop.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.UPPER_HALF, true),
                basetop.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.UPPER_HALF, true),
                basetop.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.UPPER_HALF, true),
                basetop.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                vertical.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                vertical.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                vertical.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                vertical.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                verticaltop.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                verticaltop.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                verticaltop.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.TB_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                verticaltop.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalZ.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalX.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalZ.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalX.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalZtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalXtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalZtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.NS_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalXtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalX.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalZ.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalX.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, false),
                horizontalZ.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_LEFT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalXtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R0)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.TOP_RIGHT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalZtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R90)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_RIGHT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalXtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R180)).with(VariantMutator.UV_LOCK.withValue(true)));
        builder.with(
                BlockModelGenerators.condition().term(OrnamentSupport.CORNER, OrnamentSupport.CornerType.BOTTOM_LEFT).term(OrnamentSupport.EW_CONNECT, true).term(OrnamentSupport.UPPER_HALF, true),
                horizontalZtop.with(VariantMutator.Y_ROT.withValue(Quadrant.R270)).with(VariantMutator.UV_LOCK.withValue(true)));

        return builder;
    }
}
