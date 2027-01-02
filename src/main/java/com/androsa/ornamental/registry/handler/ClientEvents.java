package com.androsa.ornamental.registry.handler;

import com.androsa.ornamental.OrnamentalMod;
import com.androsa.ornamental.builder.Ornament;
import com.androsa.ornamental.entity.model.*;
import com.androsa.ornamental.entity.renderer.*;
import com.androsa.ornamental.particle.CastingParticle;
import com.androsa.ornamental.particle.ChargeSparkParticle;
import com.androsa.ornamental.particle.OrnamentalBreakingParticle;
import com.androsa.ornamental.registry.ModBlocks;
import com.androsa.ornamental.registry.ModEntities;
import com.androsa.ornamental.registry.ModParticles;
import com.androsa.ornamental.registry.ModelLocations;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.model.animal.golem.SnowGolemModel;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

import java.util.List;

@EventBusSubscriber(modid = OrnamentalMod.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void blockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(BlockTintSources.grassBlock()),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.STAIR).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SLAB).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.FENCE).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.TRAPDOOR).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.FENCE_GATE).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.DOOR).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.POLE).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.BEAM).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.WALL).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SADDLE_DOOR).get(),
                ModBlocks.GRASS_FAMILY.getOrnament(Ornament.SUPPORT).get());
    }

//    @SubscribeEvent
//    public static void itemColors(RegisterColorHandlersEvent.Item event) {
//        event.register((stack, index) -> event.getBlockColors().getColor(((BlockItem)stack.getItem()).getBlock().defaultBlockState(), null, null, index),
//                ModBlocks.grass_fence.get(),
//                ModBlocks.grass_fence_gate.get(),
//                ModBlocks.grass_slab.get(),
//                ModBlocks.grass_stairs.get(),
//                ModBlocks.grass_trapdoor.get(),
//                ModBlocks.grass_pole.get(),
//                ModBlocks.grass_beam.get(),
//                ModBlocks.grass_wall.get(),
//                ModBlocks.grass_saddle_door.get(),
//                ModBlocks.grass_support.get());
//    }

    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelLocations.GOLD_GOLEM, GoldGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.DIAMOND_GOLEM, DiamondGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.EMERALD_GOLEM, EmeraldGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.LAPIS_GOLEM, LapisGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.OBSIDIAN_GOLEM, ObsidianGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.COAL_GOLEM, CoalGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.REDSTONE_GOLEM, RedstoneGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.CLAY_GOLEM, ClayGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.DIRT_GOLEM, DirtGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.GRASS_GOLEM, DirtGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.HAY_GOLEM, HayGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.DIRT_PATH_GOLEM, DirtGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.BRICK_GOLEM, ClayGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.QUARTZ_GOLEM, QuartzGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.BONE_GOLEM, BoneGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.NETHER_BRICK_GOLEM, NetherBrickGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.RED_NETHER_BRICK_GOLEM, NetherBrickGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.ICE_GOLEM, SnowGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.PACKED_ICE_GOLEM, SnowGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.BLUE_ICE_GOLEM, SnowGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.NETHERITE_GOLEM, NetheriteGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.COPPER_GOLEM, CopperGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.AMETHYST_GOLEM, AmethystGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.MAGMA_GOLEM, MagmaGolemModel::createBodyLayer);
        event.registerLayerDefinition(ModelLocations.CALCITE_GOLEM, CalciteGolemModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenders(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.GOLD_GOLEM.golem().get(), m -> new FlowerGolemRenderer<>(m, new GoldGolemModel(m.bakeLayer(ModelLocations.GOLD_GOLEM)), "gold_golem", 0.6F));
        event.registerEntityRenderer(ModEntities.DIAMOND_GOLEM.golem().get(), m -> new FlowerGolemRenderer<>(m, new DiamondGolemModel(m.bakeLayer(ModelLocations.DIAMOND_GOLEM)), "diamond_golem", 0.4F));
        event.registerEntityRenderer(ModEntities.EMERALD_GOLEM.golem().get(), m -> new FlowerGolemRenderer<>(m, new EmeraldGolemModel(m.bakeLayer(ModelLocations.EMERALD_GOLEM)), "emerald_golem", 0.5F));
        event.registerEntityRenderer(ModEntities.LAPIS_GOLEM.golem().get(), m -> new ShootingGolemRender<>(m, new LapisGolemModel(m.bakeLayer(ModelLocations.LAPIS_GOLEM)), "lapis_golem", 0.5F ,true));
        event.registerEntityRenderer(ModEntities.OBSIDIAN_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new ObsidianGolemModel(m.bakeLayer(ModelLocations.OBSIDIAN_GOLEM)), "obsidian_golem", 0.8F, true));
        event.registerEntityRenderer(ModEntities.COAL_GOLEM.golem().get(), m -> new FlammableGolemRenderer<>(m, new CoalGolemModel(m.bakeLayer(ModelLocations.COAL_GOLEM)), "coal_golem", 0.4F));
        event.registerEntityRenderer(ModEntities.REDSTONE_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new RedstoneGolemModel(m.bakeLayer(ModelLocations.REDSTONE_GOLEM)), "redstone_golem", 0.5F, false));
        event.registerEntityRenderer(ModEntities.CLAY_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new ClayGolemModel(m.bakeLayer(ModelLocations.CLAY_GOLEM)), "clay_golem", 0.4F, false));
        event.registerEntityRenderer(ModEntities.DIRT_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new DirtGolemModel<>(m.bakeLayer(ModelLocations.DIRT_GOLEM)), "dirt_golem", 0.2F, false));
        event.registerEntityRenderer(ModEntities.GRASS_GOLEM.golem().get(), m -> new GrassGolemRenderer<>(m, new DirtGolemModel<>(m.bakeLayer(ModelLocations.GRASS_GOLEM)), 0.2F));
        event.registerEntityRenderer(ModEntities.HAY_GOLEM.golem().get(), m -> new FlammableGolemRenderer<>(m, new HayGolemModel(m.bakeLayer(ModelLocations.HAY_GOLEM)), "hay_golem", 0.3F));
        event.registerEntityRenderer(ModEntities.PATH_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new DirtGolemModel<>(m.bakeLayer(ModelLocations.DIRT_PATH_GOLEM)), "dirt_path_golem", 0.2F, false));
        event.registerEntityRenderer(ModEntities.BRICK_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new ClayGolemModel(m.bakeLayer(ModelLocations.BRICK_GOLEM)), "brick_golem", 0.4F, true));
        event.registerEntityRenderer(ModEntities.QUARTZ_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new QuartzGolemModel(m.bakeLayer(ModelLocations.QUARTZ_GOLEM)), "quartz_golem", 0.5F, false));
        event.registerEntityRenderer(ModEntities.BONE_GOLEM.golem().get(), m -> new ShootingGolemRender<>(m, new BoneGolemModel(m.bakeLayer(ModelLocations.BONE_GOLEM)), "bone_golem", 0.6F, true));
        event.registerEntityRenderer(ModEntities.NETHER_BRICK_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new NetherBrickGolemModel(m.bakeLayer(ModelLocations.NETHER_BRICK_GOLEM)), "nether_brick_golem", 0.4F, true));
        event.registerEntityRenderer(ModEntities.RED_NETHER_BRICK_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new NetherBrickGolemModel(m.bakeLayer(ModelLocations.RED_NETHER_BRICK_GOLEM)), "red_nether_brick_golem", 0.4F, true));
        event.registerEntityRenderer(ModEntities.ICE_GOLEM.golem().get(), IceGolemTransparentRenderer::new);
        event.registerEntityRenderer(ModEntities.PACKED_ICE_GOLEM.golem().get(), m -> new IceGolemRenderer<>(m, ModelLocations.PACKED_ICE_GOLEM, "packed_ice_golem"));
        event.registerEntityRenderer(ModEntities.BLUE_ICE_GOLEM.golem().get(), m -> new IceGolemRenderer<>(m, ModelLocations.BLUE_ICE_GOLEM, "blue_ice_golem"));
        event.registerEntityRenderer(ModEntities.NETHERITE_GOLEM.golem().get(), m -> new BasicGolemRenderer<>(m, new NetheriteGolemModel(m.bakeLayer(ModelLocations.NETHERITE_GOLEM)), "netherite_golem", 1.0F, false));
        event.registerEntityRenderer(ModEntities.COPPER_GOLEM.golem().get(), m -> new CopperGolemRenderer<>(m, new CopperGolemModel(m.bakeLayer(ModelLocations.COPPER_GOLEM)), 1.0F));
        event.registerEntityRenderer(ModEntities.AMETHYST_GOLEM.golem().get(), m -> new AmethystGolemRenderer(m, new AmethystGolemModel(m.bakeLayer(ModelLocations.AMETHYST_GOLEM)), 1.0F));
        event.registerEntityRenderer(ModEntities.MAGMA_GOLEM.golem().get(), m -> new MagmaGolemRenderer<>(m, new MagmaGolemModel(m.bakeLayer(ModelLocations.MAGMA_GOLEM)), 0.5F));
        event.registerEntityRenderer(ModEntities.CALCITE_GOLEM.golem().get(), m -> new CalciteGolemRenderer(m, new CalciteGolemModel(m.bakeLayer(ModelLocations.CALCITE_GOLEM)), 0.5F));

        event.registerEntityRenderer(ModEntities.LAPIS_BULLET.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.REDSTONE_BULLET.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.THROWN_BRICK.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.THROWN_NETHER_BRICK.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.PACKED_ICEBALL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.BLUE_ICEBALL.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(ModEntities.CHARGE_BALL.get(), ChargeBallRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpecial(ModParticles.ITEM_LAPIS.get(), new OrnamentalBreakingParticle.LapisFactory());
        event.registerSpecial(ModParticles.ITEM_REDSTONE.get(), new OrnamentalBreakingParticle.RedstoneFactory());
        event.registerSpecial(ModParticles.ITEM_BRICK.get(), new OrnamentalBreakingParticle.BrickFactory());
        event.registerSpecial(ModParticles.ITEM_NETHER_BRICK.get(), new OrnamentalBreakingParticle.NetherBrickFactory());

        event.registerSpriteSet(ModParticles.CHARGE_SPARK.get(), ChargeSparkParticle.ChargeSparkFactory::new);
        event.registerSpriteSet(ModParticles.AMETHYST_CAST.get(), CastingParticle.AmethystFactory::new);
    }
}
