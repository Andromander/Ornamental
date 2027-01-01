package com.androsa.ornamental.data;

import com.androsa.ornamental.registry.ModBlocks;
import com.androsa.ornamental.registry.ModEntities;
import com.androsa.ornamental.data.provider.GolemLootTableProvider;
import com.androsa.ornamental.data.provider.OrnamentLootTableProvider;
import com.google.common.collect.ImmutableList;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.WritableRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContextSource;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class OrnamentalLootTables extends LootTableProvider {

    public OrnamentalLootTables(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, Set.of(), List.of(
                new SubProviderEntry(BlockTables::new, LootContextParamSets.BLOCK),
                new SubProviderEntry(VanillaBlocks::new, LootContextParamSets.BLOCK),
                new SubProviderEntry(EntityTables::new, LootContextParamSets.ENTITY)
        ), provider);
    }

    @Override
    protected void validate(WritableRegistry<LootTable> registry, ValidationContextSource context, ProblemReporter.Collector collector) { }

    public static class BlockTables extends OrnamentLootTableProvider {

        protected BlockTables(HolderLookup.Provider provider) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
        }

        @Override
        protected void generate() {
            autoLoot(ModBlocks.IRON_FAMILY);
            autoLoot(ModBlocks.GOLD_FAMILY);
            autoLoot(ModBlocks.DIAMOND_FAMILY);
            autoLoot(ModBlocks.EMERALD_FAMILY);
            autoLoot(ModBlocks.LAPIS_FAMILY);
            autoLoot(ModBlocks.OBSIDIAN_FAMILY);
            autoLoot(ModBlocks.COAL_FAMILY);
            autoLoot(ModBlocks.REDSTONE_FAMILY);
            autoLoot(ModBlocks.MISSINGNO_FAMILY);
            autoLoot(ModBlocks.CLAY_FAMILY);
            autoLoot(ModBlocks.DIRT_FAMILY);
            autoLoot(ModBlocks.GRASS_FAMILY);
            autoLoot(ModBlocks.HAY_FAMILY);
            autoLoot(ModBlocks.PATH_FAMILY);
            autoLoot(ModBlocks.BRICK_FAMILY);
            autoLoot(ModBlocks.QUARTZ_FAMILY);
            autoLoot(ModBlocks.BONE_FAMILY);
            autoLoot(ModBlocks.NETHER_BRICK_FAMILY);
            autoLoot(ModBlocks.RED_NETHER_BRICK_FAMILY);
            autoLoot(ModBlocks.SNOW_FAMILY);
            autoLoot(ModBlocks.ICE_FAMILY);
            autoLoot(ModBlocks.PACKED_ICE_FAMILY);
            autoLoot(ModBlocks.BLUE_ICE_FAMILY);
            autoLoot(ModBlocks.NETHERITE_FAMILY);
            autoLoot(ModBlocks.COPPER_FAMILY);
            autoLoot(ModBlocks.EXPOSED_COPPER_FAMILY);
            autoLoot(ModBlocks.WEATHERED_COPPER_FAMILY);
            autoLoot(ModBlocks.OXIDIZED_COPPER_FAMILY);
            autoLoot(ModBlocks.AMETHYST_FAMILY);
            autoLoot(ModBlocks.MAGMA_FAMILY);
            autoLoot(ModBlocks.CALCITE_FAMILY);
            autoLoot(ModBlocks.CUT_COPPER_FAMILY);
            autoLoot(ModBlocks.EXPOSED_CUT_COPPER_FAMILY);
            autoLoot(ModBlocks.WEATHERED_CUT_COPPER_FAMILY);
            autoLoot(ModBlocks.OXIDIZED_CUT_COPPER_FAMILY);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream().map(Supplier::get).collect(Collectors.toList());
        }
    }

    public static class VanillaBlocks extends BlockLootSubProvider {

        protected VanillaBlocks(HolderLookup.Provider provider) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
        }

        @Override
        protected void generate() {
            add(Blocks.DIRT_PATH, block -> this.createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ImmutableList.of(Blocks.DIRT_PATH);
        }
    }

    public static class EntityTables extends GolemLootTableProvider {

        protected EntityTables(HolderLookup.Provider provider) {
            super(FeatureFlags.REGISTRY.allFlags(), provider);
        }

        @Override
        public void generate() {
            add(ModEntities.GOLD_GOLEM, flowerGolemTable(Blocks.DANDELION, Items.GOLD_INGOT));
            add(ModEntities.DIAMOND_GOLEM, flowerGolemTable(Blocks.BLUE_ORCHID, Items.DIAMOND));
            add(ModEntities.EMERALD_GOLEM, flowerGolemTable(Blocks.ALLIUM, Items.EMERALD));
            add(ModEntities.LAPIS_GOLEM, golemTable(Items.LAPIS_LAZULI));
            add(ModEntities.OBSIDIAN_GOLEM, golemTableBlock(Blocks.OBSIDIAN));
            add(ModEntities.COAL_GOLEM, golemTable(Items.COAL));
            add(ModEntities.REDSTONE_GOLEM, golemTable(Items.REDSTONE));
            add(ModEntities.CLAY_GOLEM, golemTable(Items.CLAY_BALL));
            add(ModEntities.DIRT_GOLEM, golemTableBlock(Blocks.DIRT));
            add(ModEntities.GRASS_GOLEM, golemTableBlock(Blocks.GRASS_BLOCK));
            add(ModEntities.HAY_GOLEM, golemTable(Items.WHEAT));
            add(ModEntities.PATH_GOLEM, golemTableBlock(Blocks.DIRT_PATH));
            add(ModEntities.BRICK_GOLEM, golemTable(Items.BRICK));
            add(ModEntities.QUARTZ_GOLEM, golemTable(Items.QUARTZ));
            add(ModEntities.BONE_GOLEM, golemTable(Items.BONE));
            add(ModEntities.NETHER_BRICK_GOLEM, golemTable(Items.NETHER_BRICK));
            add(ModEntities.RED_NETHER_BRICK_GOLEM, golemTable(Items.NETHER_WART));
            add(ModEntities.ICE_GOLEM, golemTableBlock(Blocks.ICE));
            add(ModEntities.PACKED_ICE_GOLEM, golemTableBlock(Blocks.PACKED_ICE));
            add(ModEntities.BLUE_ICE_GOLEM, golemTableBlock(Blocks.BLUE_ICE));
            add(ModEntities.NETHERITE_GOLEM, golemTable(Items.NETHERITE_INGOT));
            add(ModEntities.AMETHYST_GOLEM, golemTable(Items.AMETHYST_SHARD));
            add(ModEntities.COPPER_GOLEM, golemTable(Items.COPPER_INGOT));
            add(ModEntities.MAGMA_GOLEM, golemTable(Items.MAGMA_CREAM));
            add(ModEntities.CALCITE_GOLEM, golemTable(Blocks.CALCITE));
        }

        @Override
        protected Stream<EntityType<?>> getKnownEntityTypes() {
            return ModEntities.ENTITIES.getEntries().stream().map(Supplier::get);
        }
    }
}
