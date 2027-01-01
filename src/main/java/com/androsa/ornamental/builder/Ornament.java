package com.androsa.ornamental.builder;

import com.androsa.ornamental.registry.ModCreativeTabs;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.function.Supplier;

public enum Ornament {
    STAIR("stairs" ,0, ModCreativeTabs.STAIR_ORNAMENTS),
    SLAB("slab", 1, ModCreativeTabs.SLAB_ORNAMENTS),
    FENCE("fence", 2, ModCreativeTabs.FENCE_ORNAMENTS),
    TRAPDOOR("trapdoor", 3, ModCreativeTabs.TRAPDOOR_ORNAMENTS),
    FENCE_GATE("fence_gate", 4, ModCreativeTabs.FENCE_GATE_ORNAMENTS),
    DOOR("door", 5, ModCreativeTabs.DOOR_ORNAMENTS),
    POLE("pole", 6, ModCreativeTabs.POLE_ORNAMENTS),
    BEAM("beam", 7, ModCreativeTabs.BEAM_ORNAMENTS),
    WALL("wall", 8, ModCreativeTabs.WALL_ORNAMENTS),
    SADDLE_DOOR("saddle_door", 9, ModCreativeTabs.SADDLE_DOOR_ORNAMENTS),
    SUPPORT("support", 10, ModCreativeTabs.SUPPORT_ORNAMENTS);

    final String suffix;
    final int fuelIndex;
    final List<Supplier<? extends Block>> creativeTab;

    Ornament(String suffix, int fuelindex, List<Supplier<? extends Block>> tab) {
        this.suffix = suffix;
        this.fuelIndex = fuelindex;
        this.creativeTab = tab;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public int getFuelIndex() {
        return this.fuelIndex;
    }

    public List<Supplier<? extends Block>> getCreativeTab() {
        return this.creativeTab;
    }
}
