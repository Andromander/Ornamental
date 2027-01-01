package com.androsa.ornamental.registry.helper;

import com.androsa.ornamental.blocks.*;
import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.data.OrnamentalBlockTags;
import com.androsa.ornamental.data.OrnamentalItemTags;
import com.androsa.ornamental.items.OrnamentBlockItem;
import com.androsa.ornamental.items.OrnamentTallBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RegistryHelper extends MasterRegistryHelper {

    public RegistryHelper(DeferredRegister.Blocks blockreg, DeferredRegister.Items itemreg) {
        super(blockreg, itemreg);
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> stairsBlock() {
        return OrnamentStair::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> slabBlock() {
        return OrnamentSlab::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> fenceBlock() {
        return OrnamentFence::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> trapDoorBlock() {
        return OrnamentTrapDoor::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> fenceGateBlock() {
        return OrnamentFenceGate::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> doorBlock() {
        return OrnamentDoor::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> poleBlock() {
        return OrnamentPole::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> beamBlock() {
        return OrnamentBeam::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> wallBlock() {
        return OrnamentWall::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> saddleDoorBlock() {
        return OrnamentSaddleDoor::new;
    }

    @Override
    public <O extends OrnamentBuilder> BlockFactory<Block, O> supportBlock() {
        return OrnamentSupport::new;
    }

    @Override
    public ItemFactory<BlockItem> blockItem() {
        return OrnamentBlockItem::new;
    }

    @Override
    public ItemFactory<BlockItem> tallBlockItem() {
        return OrnamentTallBlockItem::new;
    }

    @Override
    protected TagHelper stairTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.STAIRS),
                this.array(OrnamentalItemTags.STAIRS));
    }

    @Override
    protected TagHelper slabTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.SLABS),
                this.array(OrnamentalItemTags.SLABS));
    }

    @Override
    protected TagHelper fenceTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.FENCES),
                this.array(OrnamentalItemTags.FENCES));
    }

    @Override
    protected TagHelper trapdoorTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.TRAPDOORS),
                this.array(OrnamentalItemTags.TRAPDOORS));
    }

    @Override
    protected TagHelper fencegateTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.FENCE_GATES),
                this.array(OrnamentalItemTags.FENCE_GATES));
    }

    @Override
    protected TagHelper doorTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.DOORS),
                this.array(OrnamentalItemTags.DOORS));
    }

    @Override
    protected TagHelper poleTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.POLES),
                this.array(OrnamentalItemTags.POLES));
    }

    @Override
    protected TagHelper beamTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.BEAMS),
                this.array(OrnamentalItemTags.BEAMS));
    }

    @Override
    protected TagHelper wallTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.WALLS),
                this.array(OrnamentalItemTags.WALLS));
    }

    @Override
    protected TagHelper saddledoorTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.SADDLE_DOORS),
                this.array(OrnamentalItemTags.SADDLE_DOORS));
    }

    @Override
    protected TagHelper supportTags() {
        return new TagHelper(
                this.array(OrnamentalBlockTags.SUPPORTS),
                this.array(OrnamentalItemTags.SUPPORTS));
    }
}
