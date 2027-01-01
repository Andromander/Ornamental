package com.androsa.ornamental.data.provider;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.registry.ModTags;
import com.androsa.ornamental.registry.helper.OrnamentFamily;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public abstract class OrnamentalRecipeProvider extends RecipeProvider {

    private final String modID;

    public OrnamentalRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput, String modid) {
        super(provider, recipeOutput);
        this.modID = modid;
    }

    private Identifier loc(String name) {
        return Identifier.fromNamespaceAndPath(modID, name);
    }

    /**
     * Using an AutoRecipeManager, generates an array of recipes without the need for manual input
     * @param manager An AutoRecipeManager containing all the required ingredients, outputs, and flags for overrides
     */
    public void autoRecipe(HolderGetter<Item> registry, AutoRecipeManager manager) {
        if (manager.recipeEntries.containsKey(Ornament.STAIR)) {
            stairs(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.SLAB)) {
            slab(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.FENCE)) {
            fence(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.TRAPDOOR)) {
            trapdoor(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.FENCE_GATE)) {
            fencegate(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.DOOR)) {
            door(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.POLE)) {
            pole(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.BEAM)) {
            beam(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.POLE) && manager.recipeEntries.containsKey(Ornament.BEAM)) {
            convertPoleBeam(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.WALL)) {
            wall(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.SADDLE_DOOR)) {
            saddleDoor(registry, manager);
        }
        if (manager.recipeEntries.containsKey(Ornament.SUPPORT)) {
            support(registry, manager);
        }
    }

    /**
     * Generates a Stairs recipe using AutoRecipeManager.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void stairs(HolderGetter<Item> registry, AutoRecipeManager manager) {
        String suffix = "_stairs";
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.STAIR);
        ItemLike ingredient = manager.getBigIngredient();
        boolean stonecutter = manager.useStoneCutter();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), stonecutter ? 4 : 8);
        if (manager.alternateRecipes.contains(Ornament.STAIR)) {
            recipe.define('/', BlockItemTags.STAIRS.item())
                    .pattern("# /")
                    .pattern("## ")
                    .pattern("###");
        } else {
            recipe.pattern("#  ")
                    .pattern("## ")
                    .pattern("###");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, manager, Ornament.STAIR, 1, suffix);
        }
    }

    /**
     * Generates a Slab recipe using AutoRecipeManager.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void slab(HolderGetter<Item> registry, AutoRecipeManager manager) {
        String suffix = "_slab";
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.SLAB);
        ItemLike ingredient = manager.getBigIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.BUILDING_BLOCKS, result.get(), 6);
        if (manager.alternateRecipes.contains(Ornament.SLAB)) {
            recipe.define('/', BlockItemTags.SLABS.item())
                    .pattern(" / ")
                    .pattern("###");
        } else {
            recipe.pattern("###");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), suffix);

        if (manager.useStoneCutter()) {
            stoneCutting(registry, category, manager, Ornament.SLAB, 2, suffix);
        }
    }

    /**
     * Generates a Fence recipe using AutoRecipeManager. Small ingredient can be overridden with AutoRecipeManager#getFenceIngredientOverride if provided.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void fence(HolderGetter<Item> registry, AutoRecipeManager manager) {
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.FENCE);
        ItemLike bigItem = manager.getBigIngredient();
        ItemLike smallItem = manager.getFenceIngredientOverride().isPresent() ? manager.getFenceIngredientOverride().get() : manager.getSmallIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.DECORATIONS, result.get(), 3);
        if (manager.alternateRecipes.contains(Ornament.FENCE)) {
            recipe.define('*', BlockItemTags.FENCES.item())
                    .pattern(" * ")
                    .pattern("#/#")
                    .pattern("#/#");
        } else {
            recipe.pattern("#/#")
                    .pattern("#/#");
        }
        recipe.define('#', bigItem)
                .define('/', smallItem);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(bigItem), "_fence");
    }

    /**
     * Generates a Trapdoor recipe using AutoRecipeManager. Width of the Trapdoor recipe is defined by AutoRecipeManager#isWideTrapdoor.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void trapdoor(HolderGetter<Item> registry, AutoRecipeManager manager) {
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.TRAPDOOR);
        ItemLike ingredient = manager.getSmallIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
        if (manager.alternateRecipes.contains(Ornament.TRAPDOOR)) {
            if (manager.isWideTrapdoor()) {
                recipe.define('/', BlockItemTags.TRAPDOORS.item())
                        .pattern(" / ");
            } else {
                recipe.define('/', BlockItemTags.TRAPDOORS.item())
                        .pattern(" /");
            }
        }
        if (manager.isWideTrapdoor()) {
            recipe.pattern("###")
                    .pattern("###");
        } else {
            recipe.pattern("##")
                    .pattern("##");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), "_trapdoor");
    }

    /**
     * Generates a Fence Gate recipe using AutoRecipeManager. Small ingredient can be overridden with AutoRecipeManager#getFenceIngredientOverride if provided.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void fencegate(HolderGetter<Item> registry, AutoRecipeManager manager) {
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.FENCE_GATE);
        ItemLike bigItem = manager.getBigIngredient();
        ItemLike smallItem = manager.getFenceIngredientOverride().isPresent() ? manager.getFenceIngredientOverride().get() : manager.getSmallIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
        if (manager.alternateRecipes.contains(Ornament.FENCE_GATE)) {
            recipe.define('*', Tags.Items.FENCE_GATES)
                    .pattern(" * ")
                    .pattern("/#/")
                    .pattern("/#/");
        } else {
            recipe.pattern("/#/")
                    .pattern("/#/");
        }
        recipe.define('#', bigItem)
                .define('/', smallItem);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(bigItem), "_fence_gate");
    }

    /**
     * Generates a Door recipe using AutoRecipeManager.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void door(HolderGetter<Item> registry, AutoRecipeManager manager) {
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.DOOR);
        ItemLike ingredient = manager.getSmallIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
        if (manager.alternateRecipes.contains(Ornament.DOOR)) {
            recipe.define('/', BlockItemTags.DOORS.item())
                    .pattern("## ")
                    .pattern("##/")
                    .pattern("## ");
        } else {
            recipe.pattern("##")
                    .pattern("##")
                    .pattern("##");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), "_door");
    }

    /**
     * Generates a Pole recipe using AutoRecipeManager. Will only generate one if a Slab is present.
     * For Ornamental Slabs, these will be taken from the OrnamentFamily. Slabs from parent mods must set one for AutoRecipeManager#getSlabIngredient.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void pole(HolderGetter<Item> registry, AutoRecipeManager manager) {
        if (manager.getSlabIngredient().isPresent()) {
            String suffix = "_pole";
            RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
            Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.POLE);
            ItemLike ingredient = manager.getSlabIngredient().get();

            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
            if (manager.alternateRecipes.contains(Ornament.POLE))  {
                recipe.define('/', ModTags.Items.POLES)
                        .pattern("# ")
                        .pattern("#/")
                        .pattern("# ");
            } else {
                recipe.pattern("#")
                        .pattern("#")
                        .pattern("#");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), suffix);

            if (manager.useStoneCutter()) {
                stoneCutting(registry, category, manager, Ornament.POLE, 4, suffix);
            }
        } else {
            OrnamentalMod.LOGGER.warn("No Slab is provided for Pole recipe generation. OrnamentFamily: {}", manager.getOrnamentFamily().getBuilder().name);
        }
    }

    /**
     * Generates a Beam recipe using AutoRecipeManager. Will only generate one if a Slab is present.
     * For Ornamental Slabs, these will be taken from the OrnamentFamily. Slabs from parent mods must set one for AutoRecipeManager#getSlabIngredient.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void beam(HolderGetter<Item> registry, AutoRecipeManager manager) {
        if (manager.getSlabIngredient().isPresent()) {
            String suffix = "_beam";
            RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
            Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.BEAM);
            ItemLike ingredient = manager.getSlabIngredient().get();

            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
            if (manager.alternateRecipes.contains(Ornament.BEAM)) {
                recipe.define('/', ModTags.Items.BEAMS)
                        .pattern(" / ")
                        .pattern("###");
            } else {
                recipe.pattern("###");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), suffix);

            if (manager.useStoneCutter()) {
                stoneCutting(registry, category, manager, Ornament.BEAM, 4, suffix);
            }
        } else {
            OrnamentalMod.LOGGER.warn("No Slab is provided for Beam recipe generation. OrnamentFamily: {}", manager.getOrnamentFamily().getBuilder().name);
        }
    }

    /**
     * Generates two recipes for converting between Poles and Beams.
     * There is an expectation that if you have a Pole and Beam, they can be converted. No error will be thrown if only one is provided.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void convertPoleBeam(HolderGetter<Item> registry, AutoRecipeManager manager) {
        if (manager.recipeEntries.containsKey(Ornament.POLE) && manager.recipeEntries.containsKey(Ornament.BEAM)) {
            Supplier<? extends Block> pole = manager.recipeEntries.get(Ornament.POLE);
            Supplier<? extends Block> beam = manager.recipeEntries.get(Ornament.BEAM);

            ShapelessRecipeBuilder polerecipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.BUILDING_BLOCKS, beam.get())
                    .requires(pole.get());
            ShapelessRecipeBuilder beamrecipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.BUILDING_BLOCKS, pole.get())
                    .requires(beam.get());

            internalRecipeBuild(registry, polerecipe, manager.getOrnamentFamily(), List.of(pole.get()), "_pole_to_beam");
            internalRecipeBuild(registry, beamrecipe, manager.getOrnamentFamily(), List.of(beam.get()), "_beam_to_pole");
        }
    }

    /**
     * Generates a Wall recipe using AutoRecipeManager.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void wall(HolderGetter<Item> registry, AutoRecipeManager manager) {
        String suffix = "_wall";
        RecipeCategory category = RecipeCategory.DECORATIONS;
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.WALL);
        ItemLike ingredient = manager.getBigIngredient();

        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
        if (manager.alternateRecipes.contains(Ornament.WALL)) {
            recipe.define('/', ItemTags.WALLS)
                    .pattern(" / ");
        }
        recipe.pattern("###")
                .pattern("###")
                .define('#', ingredient);

        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), suffix);

        if (manager.useStoneCutter()) {
            stoneCutting(registry, category, manager, Ornament.WALL, 1, suffix);
        }
    }

    /**
     * Generates a Saddle Door recipe using AutoRecipeManager.
     * A Trapdoor or Door is required. If one is provided through OrnamentFamily, this is automatically set.
     * Trapdoors or Doors can be set manually for AutoRecipeManger#getTrapdoorIngredient and AutoRecipeManager#getDoorIngredient
     * If neither Trapdoor nor Door is present, a warning will be thrown. None will be thrown if at least one recipe generates.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void saddleDoor(HolderGetter<Item> registry, AutoRecipeManager manager) {
        Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.SADDLE_DOOR);

        if (manager.getTrapdoorIngredient().isPresent()) {
            ItemLike ingredient = manager.getTrapdoorIngredient().get();

            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get(), 2);
            if (manager.alternateRecipes.contains(Ornament.SADDLE_DOOR)) {
                recipe.define('/', ModTags.Items.SADDLE_DOORS)
                        .pattern(" / ")
                        .pattern("#")
                        .pattern("#");
            } else {
                recipe.pattern("#")
                        .pattern("#");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), "_saddle_door");
        }
        if (manager.getDoorIngredient().isPresent()) {
            ItemLike ingredient = manager.getDoorIngredient().get();

            ShapelessRecipeBuilder recipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.REDSTONE, result.get(), 2)
                    .requires(ingredient);

            internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), "_saddle_door_from_door");
        }

        if (manager.getTrapdoorIngredient().isEmpty() && manager.getDoorIngredient().isEmpty()) {
            OrnamentalMod.LOGGER.warn("Could not generate a Saddle Door recipe. No Trapdoor or Door is present. OrnamentFamily: {}", manager.getOrnamentFamily().getBuilder().name);
        }
    }

    /**
     * Generates a Support recipe using AutoRecipeManager.
     * Unlike other recipes where another block is in use, Support recipes expect that a Pole and Beam are also created with Ornamental.
     * As such, there is no ingredient override for Supports. A warning will be thrown if a Pole and Beam are created but not a Support.
     * Native support for no Pole and Beam recipes will not be considered.
     * @param registry The Item registry getter
     * @param manager The AutoRecipeManager in use.
     */
    public void support(HolderGetter<Item> registry, AutoRecipeManager manager) {
        if (manager.recipeEntries.containsKey(Ornament.POLE) && manager.recipeEntries.containsKey(Ornament.BEAM)) {
            RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
            String suffix = "_support";
            Supplier<? extends Block> result = manager.recipeEntries.get(Ornament.SUPPORT);
            ItemLike pole = manager.recipeEntries.get(Ornament.POLE);
            ItemLike beam = manager.recipeEntries.get(Ornament.BEAM);

            ShapelessRecipeBuilder recipe = ShapelessRecipeBuilder.shapeless(registry, category, result.get(), 2);
            if (manager.alternateRecipes.contains(Ornament.SUPPORT)) {
                recipe.requires(ModTags.Items.SUPPORTS);
            }
            recipe.requires(pole).requires(beam);

            internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(pole, beam), suffix);

            if (manager.useStoneCutter()) {
                stoneCutting(registry, category, manager, Ornament.SUPPORT, 1, suffix);
            }
        } else {
            OrnamentalMod.LOGGER.warn("Supports require both a Pole and Beam, but one is not present. OrnamentFamily: {}", manager.getOrnamentFamily().getBuilder().name);
        }

    }

    /**
     * Generates a Stonecutter recipe. This does not apply to any specific block and can generate whatever input and output.
     * Note that AutoRecipeManager will only output Stairs, Slabs, Poles, Beams, and Walls. Any other blocks will have to be made manually.
     * There is an expectation that the ingredient will be the AutoRecipeManager's big ingredient.
     * @param registry The Item registry getter
     * @param category The RecipeCategory the recipe belongs to
     * @param manager The AutoRecipeManager in use.
     * @param ornament The Ornament being used for the recipe.
     * @param count How many the recipe will output
     * @param name A prefix for the recipe name
     */
    public void stoneCutting(HolderGetter<Item> registry, RecipeCategory category, AutoRecipeManager manager, Ornament ornament, int count, String name) {
        Supplier<? extends Block> result = manager.recipeEntries.get(ornament);
        ItemLike ingredient = manager.getBigIngredient();

        SingleItemRecipeBuilder recipe = SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), category, result.get(), count);
        internalRecipeBuild(registry, recipe, manager.getOrnamentFamily(), List.of(ingredient), name + "_stone_cutting");
    }

    private void internalRecipeBuild(HolderGetter<Item> registry, RecipeBuilder recipe, OrnamentFamily result, List<ItemLike> criteria, String name) {
        OrnamentBuilder builder = result.getBuilder();
        recipe = recipe.unlockedBy("has_" + builder.name, inventoryTrigger(ItemPredicate.Builder.item().of(registry, criteria.toArray(new ItemLike[0]))));
        Identifier location = loc(builder.name + name);

        if (!location.equals(recipe.defaultId().identifier())) {
            recipe.save(this.output, location.toString());
        } else {
            recipe.save(output);
        }
    }

    /**
     * A helper class for generating recipes in a batch.
     * recipeEntries will be populated with all of an OrnamentFamily's valid blocks and will then be used to determine which recipes to generate.
     * alternateRecipes will store any Ornaments that require an alternative recipe. This is empty but is populated when calling their respective methods.
     * bigIngredient is for ingredients considered "large" such as blocks, while a smallIngredient is for ingredients considered "small" such as items or slab variants.
     * Ingredients accepting Slabs, Trap Doors, and Doors are for more specified recipes that don't use big or small ingredients.
     * In the event a Slab, Trap Door, or Door is not available through an OrnamentFamily, one can be provided separate from the OrnamentFamily.
     * stonecutter determines if recipes can be generated through the Stonecutter.
     * wideTrapdoor is an option that determines if a recipe is 2x2 or 2x3. This is consistent with vanilla's inconsistency, and can also be used in the event of a recipe clash first.
     */
    public static class AutoRecipeManager {
        private final Map<Ornament, DeferredBlock<Block>> recipeEntries = Maps.newHashMap();
        private final Set<Ornament> alternateRecipes = Sets.newHashSet();
        private final OrnamentFamily ornamentFamily;
        private final ItemLike bigIngredient;
        private final ItemLike smallIngredient;
        private Optional<ItemLike> slabIngredient = Optional.empty();
        private Optional<ItemLike> trapdoorIngredient = Optional.empty();
        private Optional<ItemLike> doorIngredient = Optional.empty();
        private Optional<ItemLike> fenceIngredientOverride = Optional.empty();
        private final boolean stonecutter;
        private final boolean wideTrapdoor;

        public AutoRecipeManager(OrnamentFamily family, ItemLike bigIngredient, ItemLike smallIngredient, boolean stonecutter, boolean wideTrapdoor) {
            this.ornamentFamily = family;
            this.bigIngredient = bigIngredient;
            this.smallIngredient = smallIngredient;
            this.stonecutter = stonecutter;
            this.wideTrapdoor = wideTrapdoor;
        }

        public OrnamentFamily getOrnamentFamily() {
            return ornamentFamily;
        }

        public ItemLike getBigIngredient() {
            return bigIngredient;
        }

        public ItemLike getSmallIngredient() {
            return smallIngredient;
        }

        public Optional<ItemLike> getSlabIngredient() {
            return slabIngredient;
        }

        public Optional<ItemLike> getTrapdoorIngredient() {
            return trapdoorIngredient;
        }

        public Optional<ItemLike> getDoorIngredient() {
            return doorIngredient;
        }

        public Optional<ItemLike> getFenceIngredientOverride() {
            return fenceIngredientOverride;
        }

        public boolean useStoneCutter() {
            return stonecutter;
        }

        public boolean isWideTrapdoor() {
            return wideTrapdoor;
        }

        public static class Builder {
            private final AutoRecipeManager recipeManager;

            /**
             * This class provides a more streamlined way to create an AutoRecipeManager.
             * Unlike manually creating an AutoRecipeManager, blocks can be omitted from being added, removing the need to specify empty Optionals.
             * On creating a Builder, all fields will be empty except for the required big and small ingredients, and if stonecutting recipes should be made.
             * Once building is complete, an AutoRecipeManager is created with Optionals of ManagerEntries or empty.
             */
            public Builder(OrnamentFamily family, ItemLike big, ItemLike small, boolean stonecut, boolean wide) {
                this.recipeManager = new AutoRecipeManager(family, big, small, stonecut, wide);
                this.recipeManager.recipeEntries.putAll(family.getOrnaments());
            }

            /**
             * Provides a Slab for an ingredient to craft Poles and Beams.
             */
            public Builder slabIngredient(Supplier<? extends Block> slab) {
                this.recipeManager.slabIngredient = Optional.of(slab.get());
                return this;
            }

            /**
             * Provides a Trapdoor for an ingredient to craft Saddle Doors.
             */
            public Builder trapdoorIngredient(Supplier<? extends Block> trapdoor) {
                this.recipeManager.trapdoorIngredient = Optional.of(trapdoor.get());
                return this;
            }

            /**
             * Provides a Door for an ingredient to craft Saddle Doors.
             */
            public Builder doorIngredient(Supplier<? extends Block> door) {
                this.recipeManager.doorIngredient = Optional.of(door.get());
                return this;
            }

            /**
             * In the event a recipe needs a different ingredient for Fences and Fence Gates. Handy in the event of very similar blocks.
             */
            public Builder useAlternateFenceIngredient(ItemLike ingredient) {
                this.recipeManager.fenceIngredientOverride = Optional.of(ingredient);
                return this;
            }

            public Builder stairsAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.STAIR);
                return this;
            }

            public Builder slabAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.SLAB);
                return this;
            }

            public Builder fenceAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.FENCE);
                return this;
            }

            public Builder trapdoorAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.TRAPDOOR);
                return this;
            }

            public Builder fencegateAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.FENCE_GATE);
                return this;
            }

            public Builder doorAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.DOOR);
                return this;
            }

            public Builder poleAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.POLE);
                return this;
            }

            public Builder beamAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.BEAM);
                return this;
            }

            public Builder wallAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.WALL);
                return this;
            }

            public Builder saddledoorAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.SADDLE_DOOR);
                return this;
            }

            public Builder supportAlt() {
                this.recipeManager.alternateRecipes.add(Ornament.SUPPORT);
                return this;
            }

            public AutoRecipeManager build() {
                if (recipeManager.slabIngredient.isEmpty() && recipeManager.getOrnamentFamily().hasOrnament(Ornament.SLAB)) {
                    this.recipeManager.slabIngredient = Optional.of(recipeManager.getOrnamentFamily().getOrnament(Ornament.SLAB));
                }
                if (recipeManager.trapdoorIngredient.isEmpty() && recipeManager.getOrnamentFamily().hasOrnament(Ornament.TRAPDOOR)) {
                    this.recipeManager.trapdoorIngredient = Optional.of(recipeManager.getOrnamentFamily().getOrnament(Ornament.TRAPDOOR));
                }
                if (recipeManager.doorIngredient.isEmpty() && recipeManager.getOrnamentFamily().hasOrnament(Ornament.DOOR)) {
                    this.recipeManager.doorIngredient = Optional.of(recipeManager.getOrnamentFamily().getOrnament(Ornament.DOOR));
                }
                return recipeManager;
            }
        }
    }
}