package com.androsa.ornamental.registry;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.entity.*;
import com.androsa.ornamental.entity.projectile.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jspecify.annotations.NullMarked;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@EventBusSubscriber(modid = OrnamentalMod.MODID)
@NullMarked
public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, OrnamentalMod.MODID);

    public static Map<Supplier<Item>, List<Integer>> ITEM_TO_INTS = new HashMap<>();

    public static final GolemHolder<GoldGolem> GOLD_GOLEM = makeEntity("gold", GoldGolem::new, 1.3F, 2.7F, 2.6F, false, 16768040, 6502914);
    public static final GolemHolder<DiamondGolem> DIAMOND_GOLEM = makeEntity("diamond", DiamondGolem::new, 1.0F, 1.5F, 1.1F, false, 7991036, 4548228);
    public static final GolemHolder<EmeraldGolem> EMERALD_GOLEM = makeEntity("emerald", EmeraldGolem::new, 1.3F, 2.6F, 2.2F, false, 3728178, 4364136);
    public static final GolemHolder<LapisGolem> LAPIS_GOLEM = makeEntity("lapis", LapisGolem::new, 1.2F, 2.3F, 2.1F, false, 1983113, 2239809);
    public static final GolemHolder<ObsidianGolem> OBSIDIAN_GOLEM = makeEntity("obsidian", ObsidianGolem::new, 2.0F, 2.9F, 2.7F, true, 1577769, 1975353);
    public static final GolemHolder<CoalGolem> COAL_GOLEM = makeEntity("coal", CoalGolem::new, 0.9F, 2.0F, 1.9F, false, 1839891, 8275712);
    public static final GolemHolder<RedstoneGolem> REDSTONE_GOLEM = makeEntity("redstone", RedstoneGolem::new, 0.8F, 1.8F, 1.8F, false, 7285799, 14819374);
    public static final GolemHolder<ClayGolem> CLAY_GOLEM = makeEntity("clay", ClayGolem::new, 1.0F, 1.9F, 1.9F, false, 10594225, 5857907);
    public static final GolemHolder<DirtGolem> DIRT_GOLEM = makeEntity("dirt", DirtGolem::new, 0.6F, 0.8F, 0.6F, false, 7951674, 12158300);
    public static final GolemHolder<GrassGolem> GRASS_GOLEM = makeEntity("grass", GrassGolem::new, 0.6F, 0.8F, 0.6F, false, 7951674, 1676846);
    public static final GolemHolder<HayGolem> HAY_GOLEM = makeEntity("hay", HayGolem::new, 0.7F, 2.5F, 2.5F, false, 12890413, 10768683);
    public static final GolemHolder<PathGolem> PATH_GOLEM = makeEntity("dirt_path", PathGolem::new, 0.6F, 0.8F, 0.6F, false, 7951674, 12428896);
    public static final GolemHolder<BrickGolem> BRICK_GOLEM = makeEntity("brick", BrickGolem::new, 1.0F, 1.9F, 1.9F, false, 126428457, 10651261);
    public static final GolemHolder<QuartzGolem> QUARTZ_GOLEM = makeEntity("quartz", QuartzGolem::new, 1.2F, 2.2F, 2.0F, true, 15722722, 13382949);
    public static final GolemHolder<BoneGolem> BONE_GOLEM = makeEntity("bone", BoneGolem::new, 1.0F, 3.1F, 2.7F, false, 15328980, 9537869);
    public static final GolemHolder<NetherBrickGolem> NETHER_BRICK_GOLEM = makeEntity("nether_brick", NetherBrickGolem::new, 1.0F, 2.5F, 1.7F, true, 4267300, 6181714);
    public static final GolemHolder<RedNetherBrickGolem> RED_NETHER_BRICK_GOLEM = makeEntity("red_nether_brick", RedNetherBrickGolem::new, 1.0F, 2.5F, 1.7F, true, 7017239, 6181714);
    public static final GolemHolder<IceGolem> ICE_GOLEM = makeEntity("ice", IceGolem::new, 0.7F, 1.9F, 1.7F, false, 9221118, 6325985);
    public static final GolemHolder<PackedIceGolem> PACKED_ICE_GOLEM = makeEntity("packed_ice", PackedIceGolem::new, 0.7F, 1.9F, 1.7F, false, 8168948, 4155339);
    public static final GolemHolder<BlueIceGolem> BLUE_ICE_GOLEM = makeEntity("blue_ice", BlueIceGolem::new, 0.7F, 1.9F, 1.7F, false, 7646206, 3301070);
    public static final GolemHolder<NetheriteGolem> NETHERITE_GOLEM = makeEntity("netherite", NetheriteGolem::new, 1.8F, 3.1F, 2.0F, true, 5065037, 3221802);
    public static final GolemHolder<CopperGolem> COPPER_GOLEM = makeEntity("copper", CopperGolem::new, 1.5F, 3.5F, 2.0F, false, 14056283, 5434879);
    public static final GolemHolder<AmethystGolem> AMETHYST_GOLEM = makeEntity("amethyst", AmethystGolem::new, 1.0F, 2.8F, 2.0F, false, 4472921, 13144304);
    public static final GolemHolder<MagmaGolem> MAGMA_GOLEM = makeEntity("magma", MagmaGolem::new, 0.9F, 2.5F, -1.0F, true, 6629416, 16024866);
    public static final GolemHolder<CalciteGolem> CALCITE_GOLEM = makeEntity("calcite", CalciteGolem::new, 1.0F, 3.0F, -1.0F, false, 15791604, 9473182);

    public static final Supplier<EntityType<LapisBullet>> LAPIS_BULLET = makeProjectile("lapis_bullet", LapisBullet::new, 0.25F, 0.25F, 4, 10);
    public static final Supplier<EntityType<RedstoneBullet>> REDSTONE_BULLET = makeProjectile("redstone_bullet", RedstoneBullet::new, 0.25F, 0.25F, 4, 10);
    public static final Supplier<EntityType<Brick>> THROWN_BRICK = makeProjectile("thrown_brick", Brick::new, 0.25F, 0.25F, 150, 2);
    public static final Supplier<EntityType<NetherBrick>> THROWN_NETHER_BRICK = makeProjectile("thrown_nether_brick", NetherBrick::new, 0.25F, 0.25F, 150, 2);
    public static final Supplier<EntityType<PackedIce>> PACKED_ICEBALL = makeProjectile("packed_iceball", PackedIce::new, 0.25F, 0.25F, 150, 2);
    public static final Supplier<EntityType<BlueIce>> BLUE_ICEBALL = makeProjectile("blue_iceball", BlueIce::new, 0.25F, 0.25F, 150, 2);
    public static final Supplier<EntityType<ChargeBall>> CHARGE_BALL = makeProjectile("charge_ball", ChargeBall::new, 0.25F, 0.35F, 150, 2);

    private static <T extends Mob> GolemHolder<T> makeEntity(String name, EntityType.EntityFactory<T> entity, float width, float height, float eye, boolean fireRes, int background, int highlight) {
        return makeEntity(name, entity, item -> makeEgg(item, name), width, height, eye, fireRes, background, highlight);
    }

    private static <T extends Mob> GolemHolder<T> makeEntity(String name, EntityType.EntityFactory<T> entity, Function<Supplier<EntityType<T>>, Supplier<SpawnEggItem>> spawnegg, float width, float height, float eye, boolean fireRes, int background, int highlight) {
        String regname = name + "_golem";
        EntityType.Builder<T> builder = EntityType.Builder.of(entity, MobCategory.MISC).sized(width, height);
        if (fireRes) builder.fireImmune();
        if (eye > 0.0F) builder.eyeHeight(eye);
        DeferredHolder<EntityType<?>, EntityType<T>> reg = ENTITIES.register(regname, () -> builder.build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(OrnamentalMod.MODID, regname))));
        DeferredItem<Item> item = ModBlocks.ITEMS.register(regname + "_spawn_egg", spawnegg.apply(reg));
        ITEM_TO_INTS.put(item, List.of(background, highlight));
        ModCreativeTabs.SPAWN_EGGS.add(item);
        return new GolemHolder<>(reg, item);
    }

    private static <T extends Entity> Supplier<EntityType<T>> makeProjectile(String name, EntityType.EntityFactory<T> entity, float width, float height, int tracking, int interval) {
        return ENTITIES.register(name, () ->
                EntityType.Builder.of(entity, MobCategory.MISC)
                        .noLootTable()
                        .sized(width, height)
                        .clientTrackingRange(tracking)
                        .updateInterval(interval)
                        .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(OrnamentalMod.MODID, name)))
        );
    }

    private static Supplier<SpawnEggItem> makeEgg(Supplier<? extends EntityType<? extends Mob>> entity, String name) {
        return () -> new SpawnEggItem(new Item.Properties().spawnEgg(entity.get()).setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(OrnamentalMod.MODID, name + "_golem_spawn_egg"))));
    }

    @SubscribeEvent
    public static void addEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(GOLD_GOLEM.golem().get(), GoldGolem.registerAttributes().build());
        event.put(DIAMOND_GOLEM.golem().get(), DiamondGolem.registerAttributes().build());
        event.put(EMERALD_GOLEM.golem().get(), EmeraldGolem.registerAttributes().build());
        event.put(LAPIS_GOLEM.golem().get(), LapisGolem.registerAttributes().build());
        event.put(OBSIDIAN_GOLEM.golem().get(), ObsidianGolem.registerAttributes().build());
        event.put(COAL_GOLEM.golem().get(), CoalGolem.registerAttributes().build());
        event.put(REDSTONE_GOLEM.golem().get(), RedstoneGolem.registerAttributes().build());
        event.put(CLAY_GOLEM.golem().get(), ClayGolem.registerAttributes().build());
        event.put(DIRT_GOLEM.golem().get(), DirtGolem.registerAttributes().build());
        event.put(GRASS_GOLEM.golem().get(), GrassGolem.registerAttributes().build());
        event.put(HAY_GOLEM.golem().get(), HayGolem.registerAttributes().build());
        event.put(PATH_GOLEM.golem().get(), PathGolem.registerAttributes().build());
        event.put(BRICK_GOLEM.golem().get(), BrickGolem.registerAttributes().build());
        event.put(QUARTZ_GOLEM.golem().get(), QuartzGolem.registerAttributes().build());
        event.put(BONE_GOLEM.golem().get(), BoneGolem.registerAttributes().build());
        event.put(NETHER_BRICK_GOLEM.golem().get(), NetherBrickGolem.registerAttributes().build());
        event.put(RED_NETHER_BRICK_GOLEM.golem().get(), RedNetherBrickGolem.registerAttributes().build());
        event.put(ICE_GOLEM.golem().get(), IceGolem.registerAttributes().build());
        event.put(PACKED_ICE_GOLEM.golem().get(), IceGolem.registerAttributes().build());
        event.put(BLUE_ICE_GOLEM.golem().get(), IceGolem.registerAttributes().build());
        event.put(NETHERITE_GOLEM.golem().get(), NetheriteGolem.registerAttributes().build());
        event.put(COPPER_GOLEM.golem().get(), CopperGolem.registerAttributes().build());
        event.put(AMETHYST_GOLEM.golem().get(), AmethystGolem.registerAttributes().build());
        event.put(MAGMA_GOLEM.golem().get(), MagmaGolem.registerAttributes().build());
        event.put(CALCITE_GOLEM.golem().get(), CalciteGolem.registerAttributes().build());
    }

    public record  GolemHolder<T extends Mob>(DeferredHolder<EntityType<?>, EntityType<T>> golem, DeferredItem<? extends Item> spawnEgg) {

    }
}
