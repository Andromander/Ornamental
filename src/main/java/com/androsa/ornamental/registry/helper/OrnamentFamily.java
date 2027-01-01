package com.androsa.ornamental.registry.helper;

import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.builder.Ornament;
import com.google.common.collect.Maps;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.apache.commons.compress.utils.Lists;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class OrnamentFamily {

    private final OrnamentBuilder builder;
    private final Map<Ornament, DeferredBlock<Block>> ornaments = Maps.newHashMap();
    private final TagPair stairsTags = new TagPair();
    private final TagPair slabTags = new TagPair();
    private final TagPair fenceTags = new TagPair();
    private final TagPair trapdoorTags = new TagPair();
    private final TagPair fencegateTags = new TagPair();
    private final TagPair doorTags = new TagPair();
    private final TagPair poleTags = new TagPair();
    private final TagPair beamTags = new TagPair();
    private final TagPair wallTags = new TagPair();
    private final TagPair saddledoorTags = new TagPair();
    private final TagPair supportTags = new TagPair();

    private OrnamentFamily(OrnamentBuilder builder) {
        this.builder = builder;
    }

    public OrnamentBuilder getBuilder() {
        return this.builder;
    }

    public Map<Ornament, DeferredBlock<Block>> getOrnaments() {
        return this.ornaments;
    }

    public DeferredBlock<Block> getOrnament(Ornament ornament) {
        return this.ornaments.get(ornament);
    }

    public boolean hasOrnament(Ornament ornament) {
        return this.ornaments.containsKey(ornament);
    }

    public static class Builder {
        private final OrnamentFamily family;

        public Builder(OrnamentBuilder builder) {
            this.family = new OrnamentFamily(builder);
        }

        public Builder stairs(DeferredBlock<Block> stairs) {
            this.family.ornaments.put(Ornament.STAIR, stairs);
            return this;
        }

        public Builder stairsBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.stairsTags.addBlockTags(tags);
            return this;
        }

        public Builder stairsItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.stairsTags.addItemTags(tags);
            return this;
        }

        public Builder stairsTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.stairsBlockTags(blocktags);
            this.stairsItemTags(itemtags);
            return this;
        }

        public Builder slab(DeferredBlock<Block> slab) {
            this.family.ornaments.put(Ornament.SLAB, slab);
            return this;
        }

        public Builder slabBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.slabTags.addBlockTags(tags);
            return this;
        }

        public Builder slabItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.slabTags.addItemTags(tags);
            return this;
        }

        public Builder slabTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.slabBlockTags(blocktags);
            this.slabItemTags(itemtags);
            return this;
        }

        public Builder fence(DeferredBlock<Block> fence) {
            this.family.ornaments.put(Ornament.FENCE, fence);
            return this;
        }

        public Builder fenceBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.fenceTags.addBlockTags(tags);
            return this;
        }

        public Builder fenceItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.fenceTags.addItemTags(tags);
            return this;
        }

        public Builder fenceTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.fenceBlockTags(blocktags);
            this.fenceItemTags(itemtags);
            return this;
        }

        public Builder trapdoor(DeferredBlock<Block> trapdoor) {
            this.family.ornaments.put(Ornament.TRAPDOOR, trapdoor);
            return this;
        }

        public Builder trapdoorBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.trapdoorTags.addBlockTags(tags);
            return this;
        }

        public Builder trapdoorItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.trapdoorTags.addItemTags(tags);
            return this;
        }

        public Builder trapdoorTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.trapdoorBlockTags(blocktags);
            this.trapdoorItemTags(itemtags);
            return this;
        }

        public Builder fencegate(DeferredBlock<Block> fencegate) {
            this.family.ornaments.put(Ornament.FENCE_GATE, fencegate);
            return this;
        }

        public Builder fencegateBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.fencegateTags.addBlockTags(tags);
            return this;
        }

        public Builder fencegateItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.fencegateTags.addItemTags(tags);
            return this;
        }

        public Builder fencegateTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.fencegateBlockTags(blocktags);
            this.fencegateItemTags(itemtags);
            return this;
        }

        public Builder door(DeferredBlock<Block> door) {
            this.family.ornaments.put(Ornament.DOOR, door);
            return this;
        }

        public Builder doorBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.doorTags.addBlockTags(tags);
            return this;
        }

        public Builder doorItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.doorTags.addItemTags(tags);
            return this;
        }

        public Builder doorTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.doorBlockTags(blocktags);
            this.doorItemTags(itemtags);
            return this;
        }

        public Builder pole(DeferredBlock<Block> pole) {
            this.family.ornaments.put(Ornament.POLE, pole);
            return this;
        }

        public Builder poleBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.poleTags.addBlockTags(tags);
            return this;
        }

        public Builder poleItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.poleTags.addItemTags(tags);
            return this;
        }

        public Builder poleTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.poleBlockTags(blocktags);
            this.poleItemTags(itemtags);
            return this;
        }

        public Builder beam(DeferredBlock<Block> beam) {
            this.family.ornaments.put(Ornament.BEAM, beam);
            return this;
        }

        public Builder beamBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.beamTags.addBlockTags(tags);
            return this;
        }

        public Builder beamItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.beamTags.addItemTags(tags);
            return this;
        }

        public Builder beamTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.beamBlockTags(blocktags);
            this.beamItemTags(itemtags);
            return this;
        }

        public Builder wall(DeferredBlock<Block> wall) {
            this.family.ornaments.put(Ornament.WALL, wall);
            return this;
        }

        public Builder wallBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.wallTags.addBlockTags(tags);
            return this;
        }

        public Builder wallItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.wallTags.addItemTags(tags);
            return this;
        }

        public Builder wallTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.wallBlockTags(blocktags);
            this.wallItemTags(itemtags);
            return this;
        }

        public Builder saddledoor(DeferredBlock<Block> saddledoor) {
            this.family.ornaments.put(Ornament.SADDLE_DOOR, saddledoor);
            return this;
        }

        public Builder saddledoorBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.saddledoorTags.addBlockTags(tags);
            return this;
        }

        public Builder saddledoorItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.saddledoorTags.addItemTags(tags);
            return this;
        }

        public Builder saddledoorTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.saddledoorBlockTags(blocktags);
            this.saddledoorItemTags(itemtags);
            return this;
        }

        public Builder support(DeferredBlock<Block> support) {
            this.family.ornaments.put(Ornament.SUPPORT, support);
            return this;
        }

        public Builder supportBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.supportTags.addBlockTags(tags);
            return this;
        }

        public Builder supportItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.family.supportTags.addItemTags(tags);
            return this;
        }

        public Builder supportTags(ArrayList<List<Supplier<? extends Block>>> blocktags, ArrayList<List<Supplier<? extends Block>>> itemtags) {
            this.supportBlockTags(blocktags);
            this.supportItemTags(itemtags);
            return this;
        }

        public OrnamentFamily getFamily() {
            this.addToTag(Ornament.STAIR, this.family.stairsTags);
            this.addToTag(Ornament.SLAB, this.family.slabTags);
            this.addToTag(Ornament.FENCE, this.family.fenceTags);
            this.addToTag(Ornament.TRAPDOOR, this.family.trapdoorTags);
            this.addToTag(Ornament.FENCE_GATE, this.family.fencegateTags);
            this.addToTag(Ornament.DOOR, this.family.doorTags);
            this.addToTag(Ornament.POLE, this.family.poleTags);
            this.addToTag(Ornament.BEAM, this.family.beamTags);
            this.addToTag(Ornament.WALL, this.family.wallTags);
            this.addToTag(Ornament.SADDLE_DOOR, this.family.saddledoorTags);
            this.addToTag(Ornament.SUPPORT, this.family.supportTags);
            return this.family;
        }

        private void addToTag(Ornament ornament, TagPair pair) {
            if (this.family.ornaments.containsKey(ornament)) {
                for (List<Supplier<? extends Block>> blocktag : pair.blockTags) {
                    blocktag.add(this.family.ornaments.get(ornament));
                }
                for (List<Supplier<? extends Block>> itemtag : pair.itemTags) {
                    itemtag.add(this.family.ornaments.get(ornament));
                }
            }
        }
    }

    public static class TagPair {
        ArrayList<List<Supplier<? extends Block>>> blockTags = Lists.newArrayList();
        ArrayList<List<Supplier<? extends Block>>> itemTags = Lists.newArrayList();

        public void addBlockTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.blockTags.addAll(tags);
        }

        public void addItemTags(ArrayList<List<Supplier<? extends Block>>> tags) {
            this.itemTags.addAll(tags);
        }
    }
}
