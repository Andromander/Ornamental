package com.androsa.ornamental.data;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.data.provider.OrnamentalLangProvider;
import com.androsa.ornamental.registry.ModBlocks;
import com.androsa.ornamental.registry.ModEntities;
import net.minecraft.data.PackOutput;

public class OrnamentalEnglishLang extends OrnamentalLangProvider {

    public OrnamentalEnglishLang(PackOutput output) {
        super(output, OrnamentalMod.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        translateFamily(ModBlocks.IRON_FAMILY, "Iron");
        translateFamily(ModBlocks.GOLD_FAMILY, "Gold");
        translateFamily(ModBlocks.DIAMOND_FAMILY, "Diamond");
        translateFamily(ModBlocks.EMERALD_FAMILY, "Emerald");
        translateFamily(ModBlocks.LAPIS_FAMILY, "Lapis Lazuli");
        translateFamily(ModBlocks.OBSIDIAN_FAMILY, "Obsidian");
        translateFamily(ModBlocks.COAL_FAMILY, "Coal");
        translateFamily(ModBlocks.REDSTONE_FAMILY, "Redstone");
        translateFamily(ModBlocks.MISSINGNO_FAMILY, "\u00A7kMissingno");
        translateFamily(ModBlocks.CLAY_FAMILY, "Clay");
        translateFamily(ModBlocks.DIRT_FAMILY, "Dirt");
        translateFamily(ModBlocks.GRASS_FAMILY, "Grass");
        translateFamily(ModBlocks.HAY_FAMILY, "Hay");
        translateFamily(ModBlocks.PATH_FAMILY, "Dirt Path");
        translateFamily(ModBlocks.BRICK_FAMILY, "Brick");
        translateFamily(ModBlocks.QUARTZ_FAMILY, "Quartz");
        translateFamily(ModBlocks.BONE_FAMILY, "Bone");
        translateFamily(ModBlocks.NETHER_BRICK_FAMILY, "Nether Brick");
        translateFamily(ModBlocks.RED_NETHER_BRICK_FAMILY, "Red Nether Brick");
        translateFamily(ModBlocks.SNOW_FAMILY, "Snow");
        translateFamily(ModBlocks.ICE_FAMILY, "Ice");
        translateFamily(ModBlocks.PACKED_ICE_FAMILY, "Packed Ice");
        translateFamily(ModBlocks.BLUE_ICE_FAMILY, "Blue Ice");
        translateFamily(ModBlocks.NETHERITE_FAMILY, "Netherite");
        translateFamily(ModBlocks.COPPER_FAMILY, "Copper");
        translateFamily(ModBlocks.EXPOSED_COPPER_FAMILY, "Exposed Copper");
        translateFamily(ModBlocks.WEATHERED_COPPER_FAMILY, "Weathered Copper");
        translateFamily(ModBlocks.OXIDIZED_COPPER_FAMILY, "Oxidized Copper");
        translateFamily(ModBlocks.AMETHYST_FAMILY, "Amethyst");
        translateFamily(ModBlocks.MAGMA_FAMILY, "Magma");
        translateFamily(ModBlocks.CALCITE_FAMILY, "Calcite");
        translateFamily(ModBlocks.CUT_COPPER_FAMILY, "Cut Copper");
        translateFamily(ModBlocks.EXPOSED_CUT_COPPER_FAMILY, "Exposed Cut Copper");
        translateFamily(ModBlocks.WEATHERED_CUT_COPPER_FAMILY, "Weathered Cut Copper");
        translateFamily(ModBlocks.OXIDIZED_CUT_COPPER_FAMILY, "Oxidized Cut Copper");

        translateGolem(ModEntities.GOLD_GOLEM, "Gold");
        translateGolem(ModEntities.DIAMOND_GOLEM, "Diamond");
        translateGolem(ModEntities.EMERALD_GOLEM, "Emerald");
        translateGolem(ModEntities.LAPIS_GOLEM, "Lapis Lazuli");
        translateGolem(ModEntities.OBSIDIAN_GOLEM, "Obsidian");
        translateGolem(ModEntities.COAL_GOLEM, "Coal");
        translateGolem(ModEntities.REDSTONE_GOLEM, "Redstone");
        translateGolem(ModEntities.CLAY_GOLEM, "Clay");
        translateGolem(ModEntities.DIRT_GOLEM, "Dirt");
        translateGolem(ModEntities.GRASS_GOLEM, "Grass");
        translateGolem(ModEntities.HAY_GOLEM, "Hay");
        translateGolem(ModEntities.PATH_GOLEM, "Dirt Path");
        translateGolem(ModEntities.BRICK_GOLEM, "Brick");
        translateGolem(ModEntities.QUARTZ_GOLEM, "Quartz");
        translateGolem(ModEntities.BONE_GOLEM, "Bone");
        translateGolem(ModEntities.NETHER_BRICK_GOLEM, "Nether Brick");
        translateGolem(ModEntities.RED_NETHER_BRICK_GOLEM, "Red Nether Brick");
        translateGolem(ModEntities.ICE_GOLEM, "Ice");
        translateGolem(ModEntities.PACKED_ICE_GOLEM, "Packed Ice");
        translateGolem(ModEntities.BLUE_ICE_GOLEM, "Blue Ice");
        translateGolem(ModEntities.NETHERITE_GOLEM, "Netherite");
        translateGolem(ModEntities.AMETHYST_GOLEM, "Amethyst");
        translateGolem(ModEntities.COPPER_GOLEM, "Copper");
        translateGolem(ModEntities.MAGMA_GOLEM, "Magma");
        translateGolem(ModEntities.CALCITE_GOLEM, "Calcite");

        addEntityType(ModEntities.LAPIS_BULLET, "Lapis Bullet");
        addEntityType(ModEntities.REDSTONE_BULLET, "Redstone Bullet");
        addEntityType(ModEntities.THROWN_BRICK, "Thrown Brick");
        addEntityType(ModEntities.THROWN_NETHER_BRICK, "Thrown Nether Brick");
        addEntityType(ModEntities.PACKED_ICEBALL, "Packed Iceball");
        addEntityType(ModEntities.BLUE_ICEBALL, "Blue Iceball");
        addEntityType(ModEntities.CHARGE_BALL, "Charge Ball");

        add("death.attack.ornamental.shocked", "%1$s was zapped");
        add("death.attack.ornamental.shocked.player", "%1$s was zapped whilst escaping %2$s");

        add("ornamental.tab.stair_ornaments", "Stair Ornaments");
        add("ornamental.tab.slab_ornaments", "Slab Ornaments");
        add("ornamental.tab.fence_ornaments", "Fence Ornaments");
        add("ornamental.tab.trapdoor_ornaments", "Trapdoor Ornaments");
        add("ornamental.tab.fence_gate_ornaments", "Fence Gate Ornaments");
        add("ornamental.tab.door_ornaments", "Door Ornaments");
        add("ornamental.tab.pole_ornaments", "Pole Ornaments");
        add("ornamental.tab.beam_ornaments", "Beam Ornaments");
        add("ornamental.tab.wall_ornaments", "Wall Ornaments");
        add("ornamental.tab.saddle_door_ornaments", "Saddle Door Ornaments");
        add("ornamental.tab.support_ornaments", "Support Ornaments");
    }

    @Override
    public String stairSuffix() {
        return "Stairs";
    }

    @Override
    public String slabSuffix() {
        return "Slab";
    }

    @Override
    public String fenceSuffix() {
        return "Fence";
    }

    @Override
    public String trapdoorSuffix() {
        return "Trapdoor";
    }

    @Override
    public String fenceGateSuffix() {
        return "Fence Gate";
    }

    @Override
    public String doorSuffix() {
        return "Door";
    }

    @Override
    public String poleSuffix() {
        return "Pole";
    }

    @Override
    public String beamSuffix() {
        return "Beam";
    }

    @Override
    public String wallSuffix() {
        return "Wall";
    }

    @Override
    public String saddleDoorSuffix() {
        return "Saddle Door";
    }

    @Override
    public String supportSuffix() {
        return "Support";
    }

    private void translateGolem(ModEntities.GolemHolder<?> golem, String name) {
        addEntityType(golem.golem(), name + " Golem");
        addItem(golem.spawnEgg(), name + " Spawn Egg");
    }
}
