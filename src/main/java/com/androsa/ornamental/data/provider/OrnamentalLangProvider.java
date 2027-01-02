package com.androsa.ornamental.data.provider;

import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.registry.helper.OrnamentFamily;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public abstract class OrnamentalLangProvider extends LanguageProvider {

    public OrnamentalLangProvider(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    /**
     * Translates an OrnamentFamily. The only thing that needs to be provided is the translated name of the Ornament material.
     * Do note that this will format translations in languages where the material is before the Ornament.
     * @param family The OrnamentFamily to translate.
     * @param prefix The translated prefix for each Ornament.
     */
    public void translateFamily(OrnamentFamily family, String prefix) {
        this.translate(family, Ornament.STAIR, prefix, stairSuffix());
        this.translate(family, Ornament.SLAB, prefix, slabSuffix());
        this.translate(family, Ornament.FENCE, prefix, fenceSuffix());
        this.translate(family, Ornament.TRAPDOOR, prefix, trapdoorSuffix());
        this.translate(family, Ornament.FENCE_GATE, prefix, fenceGateSuffix());
        this.translate(family, Ornament.DOOR, prefix, doorSuffix());
        this.translate(family, Ornament.POLE, prefix, poleSuffix());
        this.translate(family, Ornament.BEAM, prefix, beamSuffix());
        this.translate(family, Ornament.WALL, prefix, wallSuffix());
        this.translate(family, Ornament.SADDLE_DOOR, prefix, saddleDoorSuffix());
        this.translate(family, Ornament.SUPPORT, prefix, supportSuffix());
    }

    public void translate(OrnamentFamily family, Ornament ornament, String prefix, String suffix) {
        if (family.hasOrnament(ornament)) {
            this.addBlock(family.getOrnament(ornament), prefix + " " + suffix);
        }
    }

    /**
     * The translated suffix for Stairs.
     */
    public abstract String stairSuffix();

    /**
     * The translated suffix for Slabs.
     */
    public abstract String slabSuffix();

    /**
     * The translated suffix for Fences.
     */
    public abstract String fenceSuffix();

    /**
     * The translated suffix for Trapdoors.
     */
    public abstract String trapdoorSuffix();

    /**
     * The translated suffix for Fence Gates.
     */
    public abstract String fenceGateSuffix();

    /**
     * The translated suffix for Doors.
     */
    public abstract String doorSuffix();

    /**
     * The translated suffix for Poles.
     */
    public abstract String poleSuffix();

    /**
     * The translated suffix for Beams.
     */
    public abstract String beamSuffix();

    /**
     * The translated suffix for Walls.
     */
    public abstract String wallSuffix();

    /**
     * The translated suffix for Saddle Doors.
     */
    public abstract String saddleDoorSuffix();

    /**
     * The translated suffix for Supports.
     */
    public abstract String supportSuffix();
}
