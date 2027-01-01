package com.androsa.ornamental.registry.helper;

import com.androsa.ornamental.builder.OrnamentBuilder;
import com.androsa.ornamental.builder.Ornament;
import com.google.common.collect.Lists;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public abstract class MasterRegistryHelper {

    protected final DeferredRegister.Blocks blockRegistry;
    protected final DeferredRegister.Items itemRegistry;
    protected final RegistryFamily<OrnamentBuilder, BlockItem> registryFamily;

    /**
     * A helper class for registration. This covers the basics, but may also be extended for custom methods.
     * Always create your own RegistryHelper, otherwise blocks and items will get registered to the wrong mod ID.
     * @param blockreg Block DeferredRegister.
     * @param itemreg Item DeferredRegister.
     */
    public MasterRegistryHelper(DeferredRegister.Blocks blockreg, DeferredRegister.Items itemreg) {
        this.blockRegistry = blockreg;
        this.itemRegistry = itemreg;

        RegistryHolder<OrnamentBuilder, BlockItem> stairs = new RegistryHolder<>(
                Ornament.STAIR,
                this.stairTags(),
                this::stairProperties,
                this.stairsBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> slab = new RegistryHolder<>(
                Ornament.SLAB,
                this.slabTags(),
                this::slabProperties,
                this.slabBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> fence = new RegistryHolder<>(
                Ornament.FENCE,
                this.fenceTags(),
                this::fenceProperties,
                this.fenceBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> trapdoor = new RegistryHolder<>(
                Ornament.TRAPDOOR,
                this.trapdoorTags(),
                this::trapdoorProperties,
                this.trapDoorBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> fence_gate = new RegistryHolder<>(
                Ornament.FENCE_GATE,
                this.fencegateTags(),
                this::fencegateProperties,
                this.fenceGateBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> door = new RegistryHolder<>(
                Ornament.DOOR,
                this.doorTags(),
                this::doorProperties,
                this.doorBlock(),
                this.tallBlockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> pole = new RegistryHolder<>(
                Ornament.POLE,
                this.poleTags(),
                this::poleProperties,
                this.poleBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> beam = new RegistryHolder<>(
                Ornament.BEAM,
                this.beamTags(),
                this::beamProperties,
                this.beamBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> wall = new RegistryHolder<>(
                Ornament.WALL,
                this.wallTags(),
                this::wallProperties,
                this.wallBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> saddle_door = new RegistryHolder<>(
                Ornament.SADDLE_DOOR,
                this.saddledoorTags(),
                this::saddledoorProperties,
                this.saddleDoorBlock(),
                this.blockItem());
        RegistryHolder<OrnamentBuilder, BlockItem> support = new RegistryHolder<>(
                Ornament.SUPPORT,
                this.supportTags(),
                this::supportProperties,
                this.supportBlock(),
                this.blockItem());

        this.registryFamily = new RegistryFamily<>(stairs, slab, fence, trapdoor, fence_gate, door, pole, beam, wall, saddle_door, support);
    }

    /**
     * The block to use for creating a Stairs Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> stairsBlock();

    /**
     * The block to use for creating a Slab Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> slabBlock();

    /**
     * The block to use for creating a Fence Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> fenceBlock();

    /**
     * The block to use for creating a Trapdoor Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> trapDoorBlock();

    /**
     * The block to use for creating a Fence Gate Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> fenceGateBlock();

    /**
     * The block to use for creating a Door Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> doorBlock();

    /**
     * The block to use for creating a Pole Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> poleBlock();

    /**
     * The block to use for creating a Beam Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> beamBlock();

    /**
     * The block to use for creating a Wall Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> wallBlock();

    /**
     * The block to use for creating a Saddle Door Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> saddleDoorBlock();

    /**
     * The block to use for creating a Support Ornament.
     */
    public abstract <O extends OrnamentBuilder> BlockFactory<Block, O> supportBlock();

    /**
     * The BlockItem to use for most blocks.
     */
    public abstract ItemFactory<BlockItem> blockItem();

    /**
     * The BlockItem to use for blocks that are 2-blocks tall, such as Doors.
     */
    public abstract ItemFactory<BlockItem> tallBlockItem();

    /**
     * For creating properties for an OrnamentStair.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentStair.
     */
    protected BlockBehaviour.Properties stairProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentSlab.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentSlab.
     */
    protected BlockBehaviour.Properties slabProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentFence.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentFence.
     */
    protected BlockBehaviour.Properties fenceProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentTrapDoor.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentTrapDoor.
     */
    protected BlockBehaviour.Properties trapdoorProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name).noOcclusion().isValidSpawn((state, reader, pos, type) -> false);
    }

    /**
     * For creating properties for an OrnamentFenceGate.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentFenceGate.
     */
    protected BlockBehaviour.Properties fencegateProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentDoor.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentDoor.
     */
    protected BlockBehaviour.Properties doorProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name).noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    /**
     * For creating properties for an OrnamentPole.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentPole.
     */
    protected BlockBehaviour.Properties poleProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentBeam.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the Ornamentbeam.
     */
    protected BlockBehaviour.Properties beamProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentWall.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentWall.
     */
    protected BlockBehaviour.Properties wallProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating properties for an OrnamentSaddleDoor.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentSaddleDoor.
     */
    protected BlockBehaviour.Properties saddledoorProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name).noOcclusion();
    }

    /**
     * For creating properties for an OrnamentSupport.
     * @param builder OrnamentBuilder in the event of special handling, ie. a subclass of OrnamentBuilder.
     * @return Properties for the OrnamentSupport.
     */
    protected BlockBehaviour.Properties supportProperties(OrnamentBuilder builder, String name) {
        return PropertiesHelper.createProps(builder, blockRegistry.getNamespace(), name);
    }

    /**
     * For creating lists of default Block and Item Tags for an OrnamentStair.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper stairTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentSlab.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper slabTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentFence.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper fenceTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentTrapDoor.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper trapdoorTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentFenceGate.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper fencegateTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentDoor.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper doorTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentPole.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper poleTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentBeam.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper beamTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentWall.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper wallTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentSaddleDoor.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper saddledoorTags();

    /**
     * For creating lists of default Block and Item Tags for an OrnamentSupport.
     * @return TagHelper containing Block and Item Tags.
     */
    protected abstract TagHelper supportTags();

    /**
     * INTERNAL USE
     */
    public OrnamentFamily.Builder registerFamily(OrnamentBuilder builder) {
        OrnamentFamily.Builder family = new OrnamentFamily.Builder(builder);

        if (builder.validOrnaments.contains(Ornament.STAIR)) {
            family.stairs(register(registryFamily.stair(), builder));
            family.stairsTags(registryFamily.stair().tagHelper().blockTags(), registryFamily.stair().tagHelper().itemTags());
            family.stairsTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.SLAB)) {
            family.slab(register(registryFamily.slab(), builder));
            family.slabTags(registryFamily.slab().tagHelper().blockTags(), registryFamily.slab().tagHelper().itemTags());
            family.slabTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.FENCE)) {
            family.fence(register(registryFamily.fence(), builder));
            family.fenceTags(registryFamily.fence().tagHelper().blockTags(), registryFamily.fence().tagHelper().itemTags());
            family.fenceTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.TRAPDOOR)) {
            family.trapdoor(register(registryFamily.trapDoor(), builder));
            family.trapdoorTags(registryFamily.trapDoor().tagHelper().blockTags(), registryFamily.trapDoor().tagHelper().itemTags());
            family.trapdoorTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.FENCE_GATE)) {
            family.fencegate(register(registryFamily.fenceGate(), builder));
            family.fencegateTags(registryFamily.fenceGate().tagHelper().blockTags(), registryFamily.fenceGate().tagHelper().itemTags());
            family.fencegateTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.DOOR)) {
            family.door(register(registryFamily.door(), builder));
            family.doorTags(registryFamily.door().tagHelper().blockTags(), registryFamily.door().tagHelper().itemTags());
            family.doorTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.POLE)) {
            family.pole(register(registryFamily.pole(), builder));
            family.poleTags(registryFamily.pole().tagHelper().blockTags(), registryFamily.pole().tagHelper().itemTags());
            family.poleTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.BEAM)) {
            family.beam(register(registryFamily.beam(), builder));
            family.beamTags(registryFamily.beam().tagHelper().blockTags(), registryFamily.beam().tagHelper().itemTags());
            family.beamTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.WALL)) {
            family.wall(register(registryFamily.wall(), builder));
            family.wallTags(registryFamily.wall().tagHelper().blockTags(), registryFamily.wall().tagHelper().itemTags());
            family.wallTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.SADDLE_DOOR)) {
            family.saddledoor(register(registryFamily.saddleDoor(), builder));
            family.saddledoorTags(registryFamily.saddleDoor().tagHelper().blockTags(), registryFamily.saddleDoor().tagHelper().itemTags());
            family.saddledoorTags(builder.tags.blockTags(), builder.tags.itemTags());
        }
        if (builder.validOrnaments.contains(Ornament.SUPPORT)) {
            family.support(register(registryFamily.support(), builder));
            family.supportTags(registryFamily.support().tagHelper().blockTags(), registryFamily.support().tagHelper().itemTags());
            family.supportTags(builder.tags.blockTags(), builder.tags.itemTags());
        }

        return family;
    }

    public <O extends OrnamentBuilder> DeferredBlock<Block> register(RegistryHolder<O, BlockItem> registryHolder, O builder) {
        String name = builder.name + "_" + registryHolder.ornament().getSuffix();
        BlockBehaviour.Properties props = registryHolder.propertyFactory().create(builder, name);

        DeferredBlock<Block> reg = blockRegistry.register(name, () -> registryHolder.blockFactory().create(builder, props));
        Supplier<BlockItem> item = registerBlockItem(reg, name, builder, registryHolder.ornament().getFuelIndex(), registryHolder.itemFactory());
        itemRegistry.register(name, item);
        registryHolder.ornament().getCreativeTab().add(reg);

        return reg;
    }

    /**
     * The BlockItem for an ornament, so long as the BlockItem follows {@link ItemFactory#create(Block, Item.Properties, OrnamentBuilder, int)}.
     * @param block The Block ornament.
     * @param builder The OrnamentBuilder.
     * @param fuelindex The fuel index for the {@link OrnamentBuilder#burnTime}. See {@link OrnamentBuilder#burnTime(int...)} for block to index.
     * @param factory The BlockItem.
     * @return The BlockItem for the ornament.
     */
    protected <T extends Block, I extends BlockItem> Supplier<BlockItem> registerBlockItem(Supplier<T> block, String name, OrnamentBuilder builder, int fuelindex, ItemFactory<I> factory) {
        return () -> factory.create(block.get(), PropertiesHelper.createItem(builder, itemRegistry.getNamespace(), name), builder, fuelindex);
    }

    @SafeVarargs
    public final ArrayList<List<Supplier<? extends Block>>> array(List<Supplier<? extends Block>>... lists) {
        return Lists.newArrayList(lists);
    }

    @FunctionalInterface
    public interface PropertyFactory {
        BlockBehaviour.Properties create(OrnamentBuilder builder, String name);
    }

    @FunctionalInterface
    public interface BlockFactory<T extends Block, O extends OrnamentBuilder> {
        T create(O builder, BlockBehaviour.Properties props);
    }

    @FunctionalInterface
    public interface ItemFactory<T extends BlockItem> {
        T create(Block block, Item.Properties props, OrnamentBuilder builder, int index);
    }

    /**
     * For storing all Block and Item Tags. This just keeps everything together in one tidy space.
     * @param blockTags The Block Tags to provide.
     * @param itemTags the Item Tags to provide.
     */
    public record TagHelper(ArrayList<List<Supplier<? extends Block>>> blockTags, ArrayList<List<Supplier<? extends Block>>> itemTags) { }

    @NullMarked
    public record RegistryFamily<O extends OrnamentBuilder, I extends BlockItem>(
            RegistryHolder<O, I> stair, RegistryHolder<O, I> slab,
            RegistryHolder<O, I> fence, RegistryHolder<O, I> trapDoor,
            RegistryHolder<O, I> fenceGate, RegistryHolder<O, I> door,
            RegistryHolder<O, I> pole, RegistryHolder<O, I> beam,
            RegistryHolder<O, I> wall, RegistryHolder<O, I> saddleDoor,
            RegistryHolder<O, I> support) { }

    public record RegistryHolder<O extends OrnamentBuilder, I extends BlockItem>(Ornament ornament, TagHelper tagHelper, PropertyFactory propertyFactory, BlockFactory<Block, O> blockFactory, ItemFactory<I> itemFactory) { }
}
