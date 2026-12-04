package dev.arandu.culturalships.client.model.generated;

import com.talhanation.smallships.api.client.ShipRenderRegistry;
import dev.arandu.culturalships.client.renderer.CulturalShipRenderer;
import dev.arandu.culturalships.entity.CulturalShipEntities;
import dev.arandu.culturalships.registry.CulturalShipRegistry;
import net.minecraftforge.client.event.EntityRenderersEvent;

/** Auto-generated registration bridge for generated Cultural Ships models and sails. */
public final class GeneratedCulturalShipModels {
    private GeneratedCulturalShipModels() {
    }

    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GuaraniIgaraSmallModel.LAYER_LOCATION, GuaraniIgaraSmallModel::createBodyLayer);
        event.registerLayerDefinition(GuaraniIgaraMediumModel.LAYER_LOCATION, GuaraniIgaraMediumModel::createBodyLayer);
        event.registerLayerDefinition(GuaraniIgaraLargeModel.LAYER_LOCATION, GuaraniIgaraLargeModel::createBodyLayer);
        event.registerLayerDefinition(HaudenosauneeBarkCanoeSmallModel.LAYER_LOCATION, HaudenosauneeBarkCanoeSmallModel::createBodyLayer);
        event.registerLayerDefinition(HaudenosauneeTravelCanoeModel.LAYER_LOCATION, HaudenosauneeTravelCanoeModel::createBodyLayer);
        event.registerLayerDefinition(HaudenosauneeCollectiveCanoeModel.LAYER_LOCATION, HaudenosauneeCollectiveCanoeModel::createBodyLayer);
        event.registerLayerDefinition(HausaKwaleKwaleModel.LAYER_LOCATION, HausaKwaleKwaleModel::createBodyLayer);
        event.registerLayerDefinition(HausaAbaraModel.LAYER_LOCATION, HausaAbaraModel::createBodyLayer);
        event.registerLayerDefinition(HausaRiverMerchantModel.LAYER_LOCATION, HausaRiverMerchantModel::createBodyLayer);
        event.registerLayerDefinition(MayaFishingCanoeModel.LAYER_LOCATION, MayaFishingCanoeModel::createBodyLayer);
        event.registerLayerDefinition(MayaTransportCanoeModel.LAYER_LOCATION, MayaTransportCanoeModel::createBodyLayer);
        event.registerLayerDefinition(MayaMerchantCanoeModel.LAYER_LOCATION, MayaMerchantCanoeModel::createBodyLayer);
        event.registerLayerDefinition(MayaCoveredMerchantCanoeModel.LAYER_LOCATION, MayaCoveredMerchantCanoeModel::createBodyLayer);
        event.registerLayerDefinition(NordicFishingBoatModel.LAYER_LOCATION, NordicFishingBoatModel::createBodyLayer);
        event.registerLayerDefinition(NordicKarviModel.LAYER_LOCATION, NordicKarviModel::createBodyLayer);
        event.registerLayerDefinition(NordicKnarrModel.LAYER_LOCATION, NordicKnarrModel::createBodyLayer);
        event.registerLayerDefinition(NordicSnekkjaModel.LAYER_LOCATION, NordicSnekkjaModel::createBodyLayer);
        event.registerLayerDefinition(NordicLongshipModel.LAYER_LOCATION, NordicLongshipModel::createBodyLayer);
        event.registerLayerDefinition(PirateBoatModel.LAYER_LOCATION, PirateBoatModel::createBodyLayer);
        event.registerLayerDefinition(PirateSloopModel.LAYER_LOCATION, PirateSloopModel::createBodyLayer);
        event.registerLayerDefinition(PirateSchoonerModel.LAYER_LOCATION, PirateSchoonerModel::createBodyLayer);
        event.registerLayerDefinition(PirateBrigantineModel.LAYER_LOCATION, PirateBrigantineModel::createBodyLayer);
        event.registerLayerDefinition(PirateFrigateModel.LAYER_LOCATION, PirateFrigateModel::createBodyLayer);
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(CulturalShipRegistry.entityType("guarani_igara_small"), ctx -> new CulturalShipRenderer(ctx, "guarani_igara_small", GuaraniIgaraSmallModel.LAYER_LOCATION, GuaraniIgaraSmallModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("guarani_igara_medium"), ctx -> new CulturalShipRenderer(ctx, "guarani_igara_medium", GuaraniIgaraMediumModel.LAYER_LOCATION, GuaraniIgaraMediumModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("guarani_igara_large"), ctx -> new CulturalShipRenderer(ctx, "guarani_igara_large", GuaraniIgaraLargeModel.LAYER_LOCATION, GuaraniIgaraLargeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("haudenosaunee_bark_canoe_small"), ctx -> new CulturalShipRenderer(ctx, "haudenosaunee_bark_canoe_small", HaudenosauneeBarkCanoeSmallModel.LAYER_LOCATION, HaudenosauneeBarkCanoeSmallModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("haudenosaunee_travel_canoe"), ctx -> new CulturalShipRenderer(ctx, "haudenosaunee_travel_canoe", HaudenosauneeTravelCanoeModel.LAYER_LOCATION, HaudenosauneeTravelCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("haudenosaunee_collective_canoe"), ctx -> new CulturalShipRenderer(ctx, "haudenosaunee_collective_canoe", HaudenosauneeCollectiveCanoeModel.LAYER_LOCATION, HaudenosauneeCollectiveCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("hausa_kwale_kwale"), ctx -> new CulturalShipRenderer(ctx, "hausa_kwale_kwale", HausaKwaleKwaleModel.LAYER_LOCATION, HausaKwaleKwaleModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("hausa_abara"), ctx -> new CulturalShipRenderer(ctx, "hausa_abara", HausaAbaraModel.LAYER_LOCATION, HausaAbaraModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("hausa_river_merchant"), ctx -> new CulturalShipRenderer(ctx, "hausa_river_merchant", HausaRiverMerchantModel.LAYER_LOCATION, HausaRiverMerchantModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("maya_fishing_canoe"), ctx -> new CulturalShipRenderer(ctx, "maya_fishing_canoe", MayaFishingCanoeModel.LAYER_LOCATION, MayaFishingCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("maya_transport_canoe"), ctx -> new CulturalShipRenderer(ctx, "maya_transport_canoe", MayaTransportCanoeModel.LAYER_LOCATION, MayaTransportCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("maya_merchant_canoe"), ctx -> new CulturalShipRenderer(ctx, "maya_merchant_canoe", MayaMerchantCanoeModel.LAYER_LOCATION, MayaMerchantCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("maya_covered_merchant_canoe"), ctx -> new CulturalShipRenderer(ctx, "maya_covered_merchant_canoe", MayaCoveredMerchantCanoeModel.LAYER_LOCATION, MayaCoveredMerchantCanoeModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("nordic_fishing_boat"), ctx -> new CulturalShipRenderer(ctx, "nordic_fishing_boat", NordicFishingBoatModel.LAYER_LOCATION, NordicFishingBoatModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("nordic_karvi"), ctx -> new CulturalShipRenderer(ctx, "nordic_karvi", NordicKarviModel.LAYER_LOCATION, NordicKarviModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("nordic_knarr"), ctx -> new CulturalShipRenderer(ctx, "nordic_knarr", NordicKnarrModel.LAYER_LOCATION, NordicKnarrModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("nordic_snekkja"), ctx -> new CulturalShipRenderer(ctx, "nordic_snekkja", NordicSnekkjaModel.LAYER_LOCATION, NordicSnekkjaModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("nordic_longship"), ctx -> new CulturalShipRenderer(ctx, "nordic_longship", NordicLongshipModel.LAYER_LOCATION, NordicLongshipModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("pirate_boat"), ctx -> new CulturalShipRenderer(ctx, "pirate_boat", PirateBoatModel.LAYER_LOCATION, PirateBoatModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("pirate_sloop"), ctx -> new CulturalShipRenderer(ctx, "pirate_sloop", PirateSloopModel.LAYER_LOCATION, PirateSloopModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("pirate_schooner"), ctx -> new CulturalShipRenderer(ctx, "pirate_schooner", PirateSchoonerModel.LAYER_LOCATION, PirateSchoonerModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("pirate_brigantine"), ctx -> new CulturalShipRenderer(ctx, "pirate_brigantine", PirateBrigantineModel.LAYER_LOCATION, PirateBrigantineModel::new));
        event.registerEntityRenderer(CulturalShipRegistry.entityType("pirate_frigate"), ctx -> new CulturalShipRenderer(ctx, "pirate_frigate", PirateFrigateModel.LAYER_LOCATION, PirateFrigateModel::new));
    }

    public static void registerSails() {
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("nordic_karvi"), new NordicKarviSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("nordic_knarr"), new NordicKnarrSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("nordic_snekkja"), new NordicSnekkjaSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("nordic_longship"), new NordicLongshipSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("pirate_sloop"), new PirateSloopSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("pirate_schooner"), new PirateSchoonerSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("pirate_brigantine"), new PirateBrigantineSailModel());
        ShipRenderRegistry.registerSail(CulturalShipEntities.classFor("pirate_frigate"), new PirateFrigateSailModel());
    }
}
