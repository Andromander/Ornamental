package com.androsa.ornamental.data.provider;

import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.registry.ModTags;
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

import java.util.List;
import java.util.Optional;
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

    public <T extends Block> ManagerEntry<? extends T> add(Supplier<T> block, boolean override) {
        return new ManagerEntry<>(block, override);
    }

    /**
     * Using an AutoRecipeManager, generates an array of recipes without the need for manual input
     * @param manager An AutoRecipeManager containing all the required ingredients, outputs, and flags for overrides
     */
    public void autoRecipe(HolderGetter<Item> registry, AutoRecipeManager manager) {
        manager.stair().ifPresent(result -> stairs(registry, result.block(), manager.bigIngredient(), result.override(), manager.stonecutter()));
        manager.slab().ifPresent(result -> slab(registry, result.block(), manager.bigIngredient(), result.override(), manager.stonecutter()));
        manager.fence().ifPresent(result -> fence(registry, result.block(), manager.bigIngredient(), manager.smallIngredient(), result.override()));
        manager.trapdoor().ifPresent(result -> {
            if (manager.trapdoorWide()) {
                trapdoorWide(registry, result.block(), manager.smallIngredient(), result.override());
            } else {
                trapdoor(registry, result.block(), manager.smallIngredient(), result.override());
            }
        });
        manager.fencegate().ifPresent(result -> fencegate(registry, result.block(), manager.bigIngredient(), manager.smallIngredient(), result.override()));
        manager.door().ifPresent(result -> door(registry, result.block(), manager.smallIngredient(), result.override()));
        manager.pole().ifPresent(result -> manager.slab().ifPresent(s -> pole(registry, result.block(), manager.bigIngredient(), s.block().get(), result.override(), manager.stonecutter())));
        manager.beam().ifPresent(result -> manager.slab().ifPresent(s -> beam(registry, result.block(), manager.bigIngredient(), s.block().get(), result.override(), manager.stonecutter())));
        if (manager.pole().isPresent() && manager.beam().isPresent()) {
            convertPoleBeam(registry, manager.pole().get().block(), manager.beam().get().block());
        }
        manager.wall().ifPresent(result -> wall(registry, result.block(), manager.bigIngredient(), result.override(), manager.stonecutter()));
        manager.saddledoor().ifPresent(result -> {
            manager.trapdoor().ifPresent(sd -> saddleDoor(registry, result.block(), sd.block().get(), result.override()));
            manager.door().ifPresent(d -> saddleDoorFromDoor(registry, result.block(), d.block().get()));
        });
        manager.support().ifPresent(result -> {
            if (manager.pole().isPresent() && manager.beam().isPresent()) {
                support(registry, result.block(), manager.bigIngredient(), manager.pole().get().block().get(), manager.beam().get().block().get(), result.override(), manager.stonecutter());
            }
        });
    }

    /**
     * Generates Stairs recipes
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentStair
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe. If there's no Stone Cutter recipe, the recipe output will be 8
     */
    public void stairs(HolderGetter<Item> registry, Supplier<? extends OrnamentStair> result, ItemLike ingredient, boolean override, boolean stonecutter) {
        String suffix = "_stairs";
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), stonecutter ? 4 : 8);
        if (override) {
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

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, result, ingredient, 1, suffix);
        }
    }

    /**
     * Generates a Slab recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentSlab
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe
     */
    public void slab(HolderGetter<Item> registry, Supplier<? extends Block> result, ItemLike ingredient, boolean override, boolean stonecutter) {
        if (result.get() instanceof OrnamentalBlock ornament) {
            String suffix = "_slab";
            RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.BUILDING_BLOCKS, result.get(), 6);
            if (override) {
                recipe.define('/', BlockItemTags.SLABS.item())
                        .pattern(" / ")
                        .pattern("###");
            } else {
                recipe.pattern("###");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, ornament, List.of(ingredient), suffix);

            if (stonecutter) {
                stoneCutting(registry, category, result, ingredient, 2, suffix);
            }
        }
    }

    /**
     * Generates a Fence recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentFence
     * @param bigItem The ingredient required to craft this recipe. This is typically a "big" ingredient
     * @param smallItem The ingredient required to craft this recipe. This is typically a "small" ingredient
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void fence(HolderGetter<Item> registry, Supplier<? extends OrnamentFence> result, ItemLike bigItem, ItemLike smallItem, boolean override) {
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.DECORATIONS, result.get(), 3);
        if (override) {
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

        internalRecipeBuild(registry, recipe, result.get(), List.of(bigItem), "_fence");
    }

    /**
     * Generates a Trapdoor recipe. This formation is for "small" forms (2x2)
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentTrapDoor
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void trapdoor(HolderGetter<Item> registry, Supplier<? extends Block> result, ItemLike ingredient, boolean override) {
        if (result.get() instanceof OrnamentalBlock ornament) {
            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
            if (override) {
                recipe.define('/', BlockItemTags.TRAPDOORS.item())
                        .pattern(" /")
                        .pattern("##")
                        .pattern("##");
            } else {
                recipe.pattern("##")
                        .pattern("##");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, ornament, List.of(ingredient), "_trapdoor");
        }
    }

    /**
     * Generates a Trapdoor recipe. This formation is for "wide" forms (2x3)
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentTrapDoor
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void trapdoorWide(HolderGetter<Item> registry, Supplier<? extends Block> result, ItemLike ingredient, boolean override) {
        if (result.get() instanceof OrnamentalBlock ornament) {
            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
            if (override) {
                recipe.define('/', BlockItemTags.TRAPDOORS.item())
                        .pattern(" / ")
                        .pattern("###")
                        .pattern("###");
            } else {
                recipe.pattern("###")
                        .pattern("###");
            }
            recipe.define('#', ingredient);

            internalRecipeBuild(registry, recipe, ornament, List.of(ingredient), "_trapdoor");
        }
    }

    /**
     * Generates a Fence Gate recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentFenceGate
     * @param bigItem The ingredient required to craft this recipe. This is typically a "big" ingredient
     * @param smallItem The ingredient required to craft this recipe. This is typically a "small" ingredient
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void fencegate(HolderGetter<Item> registry, Supplier<? extends OrnamentFenceGate> result, ItemLike bigItem, ItemLike smallItem, boolean override) {
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
        if (override) {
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

        internalRecipeBuild(registry, recipe, result.get(), List.of(bigItem), "_fence_gate");
    }

    /**
     * Generates a Door recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentDoor
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void door(HolderGetter<Item> registry, Supplier<? extends Block> result, ItemLike ingredient, boolean override) {
        if (result.get() instanceof OrnamentalBlock ornament) {
            ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get());
            if (override) {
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

            internalRecipeBuild(registry, recipe, ornament, List.of(ingredient), "_door");
        }
    }

    /**
     * Generates a Pole recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentPole
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe
     */
    public void pole(HolderGetter<Item> registry, Supplier<? extends OrnamentPole> result, ItemLike block, ItemLike ingredient, boolean override, boolean stonecutter) {
        String suffix = "_pole";
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
        if (override)  {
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

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, result, block, 4, suffix);
        }
    }

    /**
     * Generates a Beam recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentBeam
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe
     */
    public void beam(HolderGetter<Item> registry, Supplier<? extends OrnamentBeam> result, ItemLike block, ItemLike ingredient, boolean override, boolean stonecutter) {
        String suffix = "_beam";
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
        if (override) {
            recipe.define('/', ModTags.Items.BEAMS)
                    .pattern(" / ")
                    .pattern("###");
        } else {
            recipe.pattern("###");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, result, block, 4, suffix);
        }
    }

    /**
     * Generates two recipes for converting between Poles and Beams
     * @param registry The Item registry getter
     * @param pole The OrnamentPole as an ingredient and output
     * @param beam the OrnamentBeam as an ingredient and output
     */
    public void convertPoleBeam(HolderGetter<Item> registry, Supplier<? extends OrnamentPole> pole, Supplier<? extends OrnamentBeam> beam) {
        ShapelessRecipeBuilder polerecipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.BUILDING_BLOCKS, beam.get())
                .requires(pole.get());
        ShapelessRecipeBuilder beamrecipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.BUILDING_BLOCKS, pole.get())
                .requires(beam.get());

        internalRecipeBuild(registry, polerecipe, beam.get(), List.of(pole.get()), "_pole_to_beam");
        internalRecipeBuild(registry, beamrecipe, pole.get(), List.of(beam.get()), "_beam_to_pole");
    }

    /**
     * Generates a Wall recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentWall
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe
     */
    public void wall(HolderGetter<Item> registry, Supplier<? extends OrnamentWall> result, ItemLike ingredient, boolean override, boolean stonecutter) {
        String suffix = "_wall";
        RecipeCategory category = RecipeCategory.DECORATIONS;
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, category, result.get(), 6);
        if (override) {
            recipe.define('/', ItemTags.WALLS)
                    .pattern(" / ")
                    .pattern("###")
                    .pattern("###");
        } else {
            recipe.pattern("###")
                    .pattern("###");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, result, ingredient, 1, suffix);
        }
    }

    /**
     * Generates a Saddle Door recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentSaddleDoor
     * @param ingredient The ingredient required to craft this recipe
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     */
    public void saddleDoor(HolderGetter<Item> registry, Supplier<? extends OrnamentSaddleDoor> result, ItemLike ingredient, boolean override) {
        ShapedRecipeBuilder recipe = ShapedRecipeBuilder.shaped(registry, RecipeCategory.REDSTONE, result.get(), 2);
        if (override) {
            recipe.define('/', ModTags.Items.SADDLE_DOORS)
                    .pattern(" / ")
                    .pattern("#")
                    .pattern("#");
        } else {
            recipe.pattern("#")
                    .pattern("#");
        }
        recipe.define('#', ingredient);

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), "_saddle_door");
    }

    /**
     * Generates a recipe for converting Doors to SaddleDoors
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentSaddleDoor
     * @param ingredient The ingredient required to craft this recipe
     */
    public void saddleDoorFromDoor(HolderGetter<Item> registry, Supplier<? extends OrnamentSaddleDoor> result, ItemLike ingredient) {
        ShapelessRecipeBuilder recipe = ShapelessRecipeBuilder.shapeless(registry, RecipeCategory.REDSTONE, result.get(), 2)
                .requires(ingredient);

        internalRecipeBuild(registry, recipe, result.get(), List.of(ingredient), "_saddle_door_from_door");
    }

    /**
     * Generates a Support recipe
     * @param registry The Item registry getter
     * @param result The result of the recipe. This must be an OrnamentSupport
     * @param bigItem The ingredient required to craft this recipe. This is typically a "big" ingredient
     * @param pole One ingredient necessary to craft a Support. An OrnamentPole is recommended
     * @param beam One ingredient necessary to craft a Support. An OrnamentBeam is recommended
     * @param override If the recipe is likely to conflict with another recipe, this will secure a less conflicting recipe
     * @param stonecutter If the block can have a Stone Cutter recipe
     */
    public void support(HolderGetter<Item> registry, Supplier<? extends OrnamentSupport> result, ItemLike bigItem, ItemLike pole, ItemLike beam, boolean override, boolean stonecutter) {
        RecipeCategory category = RecipeCategory.BUILDING_BLOCKS;
        String suffix = "_support";
        ShapelessRecipeBuilder recipe = ShapelessRecipeBuilder.shapeless(registry, category, result.get(), 2);
        if (override) {
            recipe.requires(ModTags.Items.SUPPORTS);
        }
        recipe.requires(pole);
        recipe.requires(beam);

        internalRecipeBuild(registry, recipe, result.get(), List.of(pole, beam), suffix);

        if (stonecutter) {
            stoneCutting(registry, category, result, bigItem, 1, suffix);
        }
    }

    /**
     * Generates a Stonecutter recipe. This does not apply to any specific block and can generate whatever input and output.
     * Note that AutoRecipeManager will only output Stairs, Slabs, Poles, Beams, and Walls. Any other blocks will have to be made manually.
     * @param registry The Item registry getter
     * @param category The RecipeCategory the recipe belongs to
     * @param result The result of the recipe. Any block may be used as the output
     * @param ingredient The ingredient required to stonecut this recipe
     * @param count How many the recipe will output
     * @param name A prefix for the recipe name
     */
    public void stoneCutting(HolderGetter<Item> registry, RecipeCategory category, Supplier<? extends Block> result, ItemLike ingredient, int count, String name) {
        if (result.get() instanceof OrnamentalBlock ornament) {
            SingleItemRecipeBuilder recipe = SingleItemRecipeBuilder.stonecutting(Ingredient.of(ingredient), category, result.get(), count);
            internalRecipeBuild(registry, recipe, ornament, List.of(ingredient), name + "_stone_cutting");
        }
    }

    private void internalRecipeBuild(HolderGetter<Item> registry, RecipeBuilder recipe, OrnamentalBlock result, List<ItemLike> criteria, String name) {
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
     * A Record helper for generating recipes in a batch. An Optional ensures no nulls and efficient method calling.
     * bigIngredient is for ingredients considered "large" such as blocks, while a smallIngredient is for ingredients considered "small" such as items or slab variants.
     * Ingredients accepting Slabs, Trap Doors, and Doors are for more specified recipes that don't use big or small ingredients.
     */
    public record AutoRecipeManager(ItemLike bigIngredient, ItemLike smallIngredient, boolean stonecutter,
                                    Optional<? extends ManagerEntry<? extends OrnamentStair>> stair,
                                    Optional<? extends ManagerEntry<? extends Block>> slab,
                                    Optional<? extends ManagerEntry<? extends OrnamentFence>> fence,
                                    Optional<? extends ManagerEntry<? extends Block>> trapdoor, boolean trapdoorWide,
                                    Optional<? extends ManagerEntry<? extends OrnamentFenceGate>> fencegate,
                                    Optional<? extends ManagerEntry<? extends Block>> door,
                                    Optional<? extends ManagerEntry<? extends OrnamentPole>> pole,
                                    Optional<? extends ManagerEntry<? extends OrnamentBeam>> beam,
                                    Optional<? extends ManagerEntry<? extends OrnamentWall>> wall,
                                    Optional<? extends ManagerEntry<? extends OrnamentSaddleDoor>> saddledoor,
                                    Optional<? extends ManagerEntry<? extends OrnamentSupport>> support) {

        @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
        public static class Builder {
            private final ItemLike bigIngredient;
            private final ItemLike smallIngredient;
            private final boolean stonecutter;
            private Optional<? extends ManagerEntry<? extends OrnamentStair>> stair;
            private Optional<? extends ManagerEntry<? extends Block>> slab;
            private Optional<? extends ManagerEntry<? extends OrnamentFence>> fence;
            private Optional<? extends ManagerEntry<? extends Block>> trapdoor;
            private boolean trapdoorWide;
            private Optional<? extends ManagerEntry<? extends OrnamentFenceGate>> fencegate;
            private Optional<? extends ManagerEntry<? extends Block>> door;
            private Optional<? extends ManagerEntry<? extends OrnamentPole>> pole;
            private Optional<? extends ManagerEntry<? extends OrnamentBeam>> beam;
            private Optional<? extends ManagerEntry<? extends OrnamentWall>> wall;
            private Optional<? extends ManagerEntry<? extends OrnamentSaddleDoor>> saddledoor;
            private Optional<? extends ManagerEntry<? extends OrnamentSupport>> support;


            /**
             * This class provides a more streamlined way to create an AutoRecipeManager.
             * Unlike manually creating an AutoRecipeManager, blocks can be omitted from being added, removing the need to specify empty Optionals.
             * On creating a Builder, all fields will be empty except for the required big and small ingredients, and if stonecutting recipes should be made.
             * Once building is complete, an AutoRecipeManager is created with Optionals of ManagerEntries or empty.
             */
            public Builder(ItemLike big, ItemLike small, boolean stonecut) {
                this.bigIngredient = big;
                this.smallIngredient = small;
                this.stonecutter = stonecut;
                this.stair = Optional.empty();
                this.slab = Optional.empty();
                this.fence = Optional.empty();
                this.trapdoor = Optional.empty();
                this.trapdoorWide = false;
                this.fencegate = Optional.empty();
                this.door = Optional.empty();
                this.pole = Optional.empty();
                this.beam = Optional.empty();
                this.wall = Optional.empty();
                this.saddledoor = Optional.empty();
                this.support = Optional.empty();
            }

            public Builder stairs(ManagerEntry<? extends OrnamentStair> stair) {
                this.stair = Optional.of(stair);
                return this;
            }

            public Builder slab(ManagerEntry<? extends Block> slab) {
                this.slab = Optional.of(slab);
                return this;
            }

            public Builder fence(ManagerEntry<? extends OrnamentFence> fence) {
                this.fence = Optional.of(fence);
                return this;
            }

            public Builder trapdoor(ManagerEntry<? extends Block> trapdoor, boolean wide) {
                this.trapdoor = Optional.of(trapdoor);
                this.trapdoorWide = wide;
                return this;
            }

            public Builder fencegate(ManagerEntry<? extends OrnamentFenceGate> fencegate) {
                this.fencegate = Optional.of(fencegate);
                return this;
            }

            public Builder door(ManagerEntry<? extends Block> door) {
                this.door = Optional.of(door);
                return this;
            }

            public Builder pole(ManagerEntry<? extends OrnamentPole> pole) {
                this.pole = Optional.of(pole);
                return this;
            }

            public Builder beam(ManagerEntry<? extends OrnamentBeam> beam) {
                this.beam = Optional.of(beam);
                return this;
            }

            public Builder wall(ManagerEntry<? extends OrnamentWall> wall) {
                this.wall = Optional.of(wall);
                return this;
            }

            public Builder saddledoor(ManagerEntry<? extends OrnamentSaddleDoor> saddledoor) {
                this.saddledoor = Optional.of(saddledoor);
                return this;
            }

            public Builder support(ManagerEntry<? extends OrnamentSupport> support) {
                this.support = Optional.of(support);
                return this;
            }

            public AutoRecipeManager build() {
                return new AutoRecipeManager(this.bigIngredient, this.smallIngredient, this.stonecutter,
                        this.stair, this.slab, this.fence, this.trapdoor, this.trapdoorWide, this.fencegate, this.door, this.pole, this.beam, this.wall, this.saddledoor, this.support);
            }
        }
    }

    public record ManagerEntry<T extends Block>(Supplier<? extends T> block, boolean override) {
    }
}