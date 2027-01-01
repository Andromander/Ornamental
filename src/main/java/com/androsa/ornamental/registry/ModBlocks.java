package com.androsa.ornamental.registry;

import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.builder.*;
import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.data.OrnamentalBlockTags;
import com.androsa.ornamental.data.OrnamentalItemTags;
import com.androsa.ornamental.registry.helper.OrnamentFamily;
import com.androsa.ornamental.registry.helper.RegistryHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(OrnamentalMod.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OrnamentalMod.MODID);
    private static final RegistryHelper HELPER = new RegistryHelper(BLOCKS, ITEMS);

    public static final OrnamentFamily IRON_FAMILY = HELPER.registerFamily(OrnamentBuilders.IRON)
            .stairsBlockTags(HELPER.array(OrnamentalBlockTags.BEACON_BASES))
            .getFamily();
    public static final OrnamentFamily GOLD_FAMILY = HELPER.registerFamily(OrnamentBuilders.GOLD)
            .stairsBlockTags(HELPER.array(OrnamentalBlockTags.BEACON_BASES))
            .getFamily();
    public static final OrnamentFamily DIAMOND_FAMILY = HELPER.registerFamily(OrnamentBuilders.DIAMOND)
            .stairsBlockTags(HELPER.array(OrnamentalBlockTags.BEACON_BASES))
            .getFamily();
    public static final OrnamentFamily EMERALD_FAMILY = HELPER.registerFamily(OrnamentBuilders.EMERALD)
            .stairsBlockTags(HELPER.array(OrnamentalBlockTags.BEACON_BASES))
            .getFamily();
    public static final OrnamentFamily LAPIS_FAMILY = HELPER.registerFamily(OrnamentBuilders.LAPIS)
            .getFamily();
    public static final OrnamentFamily OBSIDIAN_FAMILY = HELPER.registerFamily(OrnamentBuilders.OBSIDIAN)
            .getFamily();
    public static final OrnamentFamily COAL_FAMILY = HELPER.registerFamily(OrnamentBuilders.COAL)
            .getFamily();
    public static final OrnamentFamily REDSTONE_FAMILY = HELPER.registerFamily(OrnamentBuilders.REDSTONE)
            .getFamily();
    public static final OrnamentFamily MISSINGNO_FAMILY = HELPER.registerFamily(OrnamentBuilders.MISSINGNO)
            .getFamily();
    public static final OrnamentFamily CLAY_FAMILY = HELPER.registerFamily(OrnamentBuilders.CLAY)
            .getFamily();
    public static final OrnamentFamily DIRT_FAMILY = HELPER.registerFamily(OrnamentBuilders.DIRT)
            .getFamily();
    public static final OrnamentFamily GRASS_FAMILY = HELPER.registerFamily(OrnamentBuilders.GRASS)
            .getFamily();
    public static final OrnamentFamily HAY_FAMILY = HELPER.registerFamily(OrnamentBuilders.HAY)
            .getFamily();
    public static final OrnamentFamily PATH_FAMILY = HELPER.registerFamily(OrnamentBuilders.PATH)
            .getFamily();
    public static final OrnamentFamily BRICK_FAMILY = HELPER.registerFamily(OrnamentBuilders.BRICK)
            .getFamily();
    public static final OrnamentFamily QUARTZ_FAMILY = HELPER.registerFamily(OrnamentBuilders.QUARTZ)
            .getFamily();
    public static final OrnamentFamily BONE_FAMILY = HELPER.registerFamily(OrnamentBuilders.BONE)
            .getFamily();
    public static final OrnamentFamily NETHER_BRICK_FAMILY = HELPER.registerFamily(OrnamentBuilders.NETHER_BRICK)
            .getFamily();
    public static final OrnamentFamily RED_NETHER_BRICK_FAMILY = HELPER.registerFamily(OrnamentBuilders.RED_NETHER_BRICK)
            .fenceTags(HELPER.array(OrnamentalBlockTags.NETHER_BRICK_FENCE), HELPER.array(OrnamentalItemTags.NETHER_BRICK_FENCES))
            .getFamily();
    public static final OrnamentFamily SNOW_FAMILY = HELPER.registerFamily(OrnamentBuilders.SNOW)
            .getFamily();
    public static final OrnamentFamily ICE_FAMILY = HELPER.registerFamily(OrnamentBuilders.ICE)
            .getFamily();
    public static final OrnamentFamily PACKED_ICE_FAMILY = HELPER.registerFamily(OrnamentBuilders.PACKED_ICE)
            .getFamily();
    public static final OrnamentFamily BLUE_ICE_FAMILY = HELPER.registerFamily(OrnamentBuilders.BLUE_ICE)
            .getFamily();
    public static final OrnamentFamily NETHERITE_FAMILY = HELPER.registerFamily(OrnamentBuilders.NETHERITE)
            .stairsBlockTags(HELPER.array(OrnamentalBlockTags.BEACON_BASES))
            .getFamily();
    public static final OrnamentFamily COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.COPPER)
            .getFamily();
    public static final OrnamentFamily EXPOSED_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.EXPOSED_COPPER)
            .getFamily();
    public static final OrnamentFamily WEATHERED_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.WEATHERED_COPPER)
            .getFamily();
    public static final OrnamentFamily OXIDIZED_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.OXIDIZED_COPPER)
            .getFamily();
    public static final OrnamentFamily AMETHYST_FAMILY = HELPER.registerFamily(OrnamentBuilders.AMETHYST)
            .getFamily();
    public static final OrnamentFamily MAGMA_FAMILY = HELPER.registerFamily(OrnamentBuilders.MAGMA)
            .getFamily();
    public static final OrnamentFamily CALCITE_FAMILY = HELPER.registerFamily(OrnamentBuilders.CALCITE)
            .getFamily();
    public static final OrnamentFamily CUT_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.CUT_COPPER)
            .getFamily();
    public static final OrnamentFamily EXPOSED_CUT_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.EXPOSED_CUT_COPPER)
            .getFamily();
    public static final OrnamentFamily WEATHERED_CUT_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.WEATHERED_CUT_COPPER)
            .getFamily();
    public static final OrnamentFamily OXIDIZED_CUT_COPPER_FAMILY = HELPER.registerFamily(OrnamentBuilders.OXIDIZED_CUT_COPPER)
            .getFamily();
}