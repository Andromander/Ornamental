package com.androsa.ornamental.data;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.data.provider.OrnamentalRecipeProvider;
import com.androsa.ornamental.registry.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class OrnamentalRecipes extends OrnamentalRecipeProvider {

    public OrnamentalRecipes(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        super(provider, recipeOutput, OrnamentalMod.MODID);
    }

    @Override
    protected void buildRecipes() {
        HolderGetter<Item> registry = this.registries.lookupOrThrow(Registries.ITEM);

        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.IRON_FAMILY, Blocks.IRON_BLOCK, Items.IRON_INGOT, true, false)
                .trapdoorIngredient(() -> Blocks.IRON_TRAPDOOR)
                .doorIngredient(() -> Blocks.IRON_DOOR)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.GOLD_FAMILY, Blocks.GOLD_BLOCK, Items.GOLD_INGOT, true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.DIAMOND_FAMILY, Blocks.DIAMOND_BLOCK, Items.DIAMOND, true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.EMERALD_FAMILY, Blocks.EMERALD_BLOCK, Items.EMERALD, true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.LAPIS_FAMILY, Blocks.LAPIS_BLOCK, Items.LAPIS_LAZULI, true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.OBSIDIAN_FAMILY, Blocks.OBSIDIAN, ModBlocks.OBSIDIAN_FAMILY.getOrnament(Ornament.SLAB), true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.COAL_FAMILY, Blocks.COAL_BLOCK, Items.COAL, true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.REDSTONE_FAMILY, Blocks.REDSTONE_BLOCK, Items.REDSTONE, true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.CLAY_FAMILY, Blocks.CLAY, Items.CLAY_BALL, false, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.DIRT_FAMILY, Blocks.DIRT, ModBlocks.DIRT_FAMILY.getOrnament(Ornament.SLAB), false, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.GRASS_FAMILY, Blocks.GRASS_BLOCK, ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SLAB), false, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.HAY_FAMILY, Blocks.HAY_BLOCK, Items.WHEAT, false, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.PATH_FAMILY, Blocks.DIRT_PATH, ModBlocks.PATH_FAMILY.getOrnament(Ornament.SLAB), false, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.BRICK_FAMILY, Blocks.BRICKS, Items.BRICK, true, true)
                .slabIngredient(() -> Blocks.BRICK_SLAB)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.QUARTZ_FAMILY, Blocks.QUARTZ_BLOCK, Items.QUARTZ, true, true)
                .slabIngredient(() -> Blocks.QUARTZ_SLAB)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.BONE_FAMILY, Blocks.BONE_BLOCK, Items.BONE_MEAL, true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.NETHER_BRICK_FAMILY, Blocks.NETHER_BRICKS, Items.NETHER_BRICK, true, true)
                .slabIngredient(() -> Blocks.NETHER_BRICK_SLAB)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.RED_NETHER_BRICK_FAMILY, Blocks.RED_NETHER_BRICKS, Items.NETHER_WART, true, true)
                .slabIngredient(() -> Blocks.RED_NETHER_BRICK_SLAB)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.SNOW_FAMILY, Blocks.SNOW_BLOCK, Items.SNOWBALL, false, true)
                .slabAlt()
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.ICE_FAMILY, Blocks.ICE, ModBlocks.ICE_FAMILY.getOrnament(Ornament.SLAB), true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.PACKED_ICE_FAMILY, Blocks.PACKED_ICE, ModBlocks.PACKED_ICE_FAMILY.getOrnament(Ornament.SLAB), true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.BLUE_ICE_FAMILY, Blocks.BLUE_ICE, ModBlocks.BLUE_ICE_FAMILY.getOrnament(Ornament.SLAB), true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.NETHERITE_FAMILY, Blocks.NETHERITE_BLOCK, Items.NETHERITE_INGOT, true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.COPPER_FAMILY, Blocks.COPPER_BLOCK.weathering().unaffected(), Items.COPPER_INGOT, true, false)
                .trapdoorIngredient(() -> Blocks.COPPER_TRAPDOOR.weathering().unaffected())
                .doorIngredient(() -> Blocks.COPPER_DOOR.weathering().unaffected())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.EXPOSED_COPPER_FAMILY, Blocks.COPPER_BLOCK.weathering().exposed(), ModBlocks.EXPOSED_COPPER_FAMILY.getOrnament(Ornament.SLAB), true, false)
                .trapdoorIngredient(() -> Blocks.COPPER_TRAPDOOR.weathering().exposed())
                .doorIngredient(() -> Blocks.COPPER_DOOR.weathering().exposed())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.WEATHERED_COPPER_FAMILY, Blocks.COPPER_BLOCK.weathering().weathered(), ModBlocks.WEATHERED_COPPER_FAMILY.getOrnament(Ornament.SLAB), true, false)
                .trapdoorIngredient(() -> Blocks.COPPER_TRAPDOOR.weathering().weathered())
                .doorIngredient(() -> Blocks.COPPER_DOOR.weathering().weathered())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.OXIDIZED_COPPER_FAMILY, Blocks.COPPER_BLOCK.weathering().oxidized(), ModBlocks.OXIDIZED_COPPER_FAMILY.getOrnament(Ornament.SLAB), true, false)
                .trapdoorIngredient(() -> Blocks.COPPER_TRAPDOOR.weathering().oxidized())
                .doorIngredient(() -> Blocks.COPPER_DOOR.weathering().oxidized())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.AMETHYST_FAMILY, Blocks.AMETHYST_BLOCK, Items.AMETHYST_SHARD, true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.MAGMA_FAMILY, Blocks.MAGMA_BLOCK, Items.MAGMA_CREAM, true, true)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.CALCITE_FAMILY, Blocks.CALCITE, ModBlocks.CALCITE_FAMILY.getOrnament(Ornament.SLAB), true, false)
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.CUT_COPPER_FAMILY, Blocks.CUT_COPPER.weathering().unaffected(), Blocks.CUT_COPPER_SLAB.weathering().unaffected(), true, false)
                .slabIngredient(() -> Blocks.CUT_COPPER_SLAB.weathering().unaffected())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.EXPOSED_CUT_COPPER_FAMILY, Blocks.CUT_COPPER.weathering().exposed(), Blocks.CUT_COPPER_SLAB.weathering().exposed(), true, false)
                .slabIngredient(() -> Blocks.CUT_COPPER_SLAB.weathering().exposed())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.WEATHERED_CUT_COPPER_FAMILY, Blocks.CUT_COPPER.weathering().weathered(), Blocks.CUT_COPPER_SLAB.weathering().weathered(), true, false)
                .slabIngredient(() -> Blocks.CUT_COPPER_SLAB.weathering().weathered())
                .build());
        autoRecipe(registry, new AutoRecipeManager.Builder(ModBlocks.OXIDIZED_CUT_COPPER_FAMILY, Blocks.CUT_COPPER.weathering().oxidized(), Blocks.CUT_COPPER_SLAB.weathering().oxidized(), true, false)
                .slabIngredient(() -> Blocks.CUT_COPPER_SLAB.weathering().oxidized())
                .build());
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
            super(output, provider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
            return new OrnamentalRecipes(provider, output);
        }

        @Override
        public String getName() {
            return "Ornamental Recipes";
        }
    }
}