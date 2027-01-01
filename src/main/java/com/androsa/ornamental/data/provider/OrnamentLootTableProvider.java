package com.androsa.ornamental.data.provider;

import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.registry.helper.OrnamentFamily;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class OrnamentLootTableProvider extends BlockLootSubProvider {

    protected OrnamentLootTableProvider(Set<Item> resistant, FeatureFlagSet features, HolderLookup.Provider provider) {
        super(resistant, features, provider);
    }

    public void autoLoot(OrnamentFamily family) {
        genOrnament(family, Ornament.STAIR, this::dropBlock);
        genOrnament(family, Ornament.SLAB, this::dropSlab);
        genOrnament(family, Ornament.FENCE, this::dropBlock);
        genOrnament(family, Ornament.TRAPDOOR, this::dropBlock);
        genOrnament(family, Ornament.FENCE_GATE, this::dropBlock);
        genOrnament(family, Ornament.DOOR, this::dropDoor);
        genOrnament(family, Ornament.POLE, this::dropBlock);
        genOrnament(family, Ornament.BEAM, this::dropBlock);
        genOrnament(family, Ornament.WALL, this::dropBlock);
        genOrnament(family, Ornament.SADDLE_DOOR, this::dropBlock);
        genOrnament(family, Ornament.SUPPORT, this::dropBlock);
    }

    private void genOrnament(OrnamentFamily family, Ornament ornament, Consumer<DeferredBlock<Block>> consumer) {
        if (family.hasOrnament(ornament)) {
            consumer.accept(family.getOrnament(ornament));
        }
    }

    public void dropBlock(DeferredBlock<Block> block) {
        super.dropSelf(block.get());
    }

    public void dropSlab(Supplier<? extends Block> block) {
        add(block.get(), this::createSlabItemTable);
    }

    public void dropDoor(Supplier<? extends Block> block) {
        add(block.get(), (result) -> createSinglePropConditionTable(result, DoorBlock.HALF, DoubleBlockHalf.LOWER));
    }
}
