package com.androsa.ornamental.data;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.data.provider.OrnamentalItemTagProvider;
import com.androsa.ornamental.registry.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagAppender;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.google.common.collect.Lists;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import java.util.function.Supplier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class OrnamentalItemTags extends OrnamentalItemTagProvider {

    public static final List<Supplier<? extends Block>> BEAMS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> DOORS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> FENCES = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> FENCE_GATES = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> NETHER_BRICK_FENCES = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> PIGLIN_LOVED = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> POLES = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> SADDLE_DOORS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> SLABS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> STAIRS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> SUPPORTS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> TRAPDOORS = Lists.newArrayList();
    public static final List<Supplier<? extends Block>> WALLS = Lists.newArrayList();

    public OrnamentalItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, CompletableFuture<TagLookup<Block>> blockTags) {
        super(output, provider, OrnamentalMod.MODID, blockTags);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(ModTags.Blocks.BEAMS, ModTags.Items.BEAMS);
        copy(BlockTags.DOORS, BlockItemTags.DOORS.item());
        copy(BlockTags.FENCES, BlockItemTags.FENCES.item());
        copy(Tags.Blocks.FENCES, Tags.Items.FENCES);
        copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
        copy(Tags.Blocks.FENCE_GATES, Tags.Items.FENCE_GATES);
        copy(ModTags.Blocks.POLES, ModTags.Items.POLES);
        copy(ModTags.Blocks.SADDLE_DOORS, ModTags.Items.SADDLE_DOORS);
        copy(BlockTags.SLABS, BlockItemTags.SLABS.item());
        copy(BlockTags.STAIRS, BlockItemTags.STAIRS.item());
        copy(ModTags.Blocks.SUPPORTS, ModTags.Items.SUPPORTS);
        copy(BlockTags.TRAPDOORS, BlockItemTags.TRAPDOORS.item());
        copy(BlockTags.WALLS, ItemTags.WALLS);

        addToTag(Tags.Items.FENCES_NETHER_BRICK, NETHER_BRICK_FENCES);
        addToTag(ItemTags.PIGLIN_LOVED, PIGLIN_LOVED);
        tag(ModTags.Items.SUPPORT_FILLERS).addTags(ModTags.Items.POLES, ModTags.Items.BEAMS, ModTags.Items.SUPPORTS);
    }
}
