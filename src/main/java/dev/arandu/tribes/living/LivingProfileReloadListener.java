package dev.arandu.tribes.living;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

/**
 * Datapack reload listener (`data/<ns>/tribes_living_profiles/*.json`) allowing server admins
 * and modpacks to customize cultural doctrines, growth thresholds, pursuit limits, and wall heights.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class LivingProfileReloadListener extends SimpleJsonResourceReloadListener {
    private static final Gson GSON = new GsonBuilder().create();

    public LivingProfileReloadListener() {
        super(GSON, "tribes_living_profiles");
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new LivingProfileReloadListener());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager manager, ProfilerFiller profiler) {
        SettlementDoctrineCatalog.resetBuiltInCultures();
        for (var entry : objects.entrySet()) {
            if (!entry.getValue().isJsonObject()) continue;
            SettlementDoctrineCatalog.CultureConfig parsed = parseConfig(entry.getKey().getPath(), entry.getValue().getAsJsonObject());
            if (parsed != null) {
                SettlementDoctrineCatalog.registerOverride(parsed);
            }
        }
    }

    public static SettlementDoctrineCatalog.CultureConfig parseConfig(String fallbackCiv, JsonObject root) {
        String civ = root.has("civilization") ? root.get("civilization").getAsString() : fallbackCiv;
        SettlementDoctrineCatalog.CultureConfig base = SettlementDoctrineCatalog.forCulture(civ);

        double growthWeight = base.growthWeight();
        double tradeWeight = base.tradeWeight();
        double landscapePreservation = base.landscapePreservation();
        if (root.has("settlement_profile") && root.get("settlement_profile").isJsonObject()) {
            JsonObject sp = root.getAsJsonObject("settlement_profile");
            if (sp.has("growth_weight")) growthWeight = sp.get("growth_weight").getAsDouble();
            if (sp.has("trade_weight")) tradeWeight = sp.get("trade_weight").getAsDouble();
            if (sp.has("landscape_preservation")) landscapePreservation = sp.get("landscape_preservation").getAsDouble();
        }

        var dBase = base.doctrineSettings();
        var docEnum = dBase.doctrine();
        boolean civHunt = dBase.civilianExternalHunting();
        boolean respIntr = dBase.respondToHostileIntrusion();
        boolean civEmg = dBase.civilianEmergencyDefense();
        int pursuit = dBase.guardPursuitLimitBlocks();
        boolean adaptWalls = dBase.adaptiveWalls();
        boolean adaptGuards = dBase.adaptiveGuardRecruitment();
        boolean extTowers = dBase.externalWatchtowers();
        int maxWallH = dBase.maximumWallHeight();

        if (root.has("defense") && root.get("defense").isJsonObject()) {
            JsonObject def = root.getAsJsonObject("defense");
            if (def.has("doctrine")) docEnum = SettlementEnums.DefenseDoctrine.fromId(def.get("doctrine").getAsString());
            if (def.has("civilian_external_hunting")) civHunt = def.get("civilian_external_hunting").getAsBoolean();
            if (def.has("respond_to_hostile_intrusion")) respIntr = def.get("respond_to_hostile_intrusion").getAsBoolean();
            if (def.has("civilian_emergency_defense")) civEmg = def.get("civilian_emergency_defense").getAsBoolean();
            if (def.has("guard_pursuit_limit")) pursuit = def.get("guard_pursuit_limit").getAsInt();
            if (def.has("adaptive_walls")) adaptWalls = def.get("adaptive_walls").getAsBoolean();
            if (def.has("adaptive_guard_recruitment")) adaptGuards = def.get("adaptive_guard_recruitment").getAsBoolean();
            if (def.has("external_watchtowers")) extTowers = def.get("external_watchtowers").getAsBoolean();
            if (def.has("maximum_wall_height")) maxWallH = def.get("maximum_wall_height").getAsInt();
        }
        var docTemplate = SettlementDoctrineCatalog.forDoctrine(docEnum);
        var docSettings = new SettlementDoctrineCatalog.DoctrineSettings(
            docEnum, docTemplate.guardRatioPerResident(), docTemplate.maxGuardFractionOfAdults(),
            docTemplate.observationRadius(), Math.max(8, pursuit),
            civHunt, respIntr, civEmg, adaptWalls, adaptGuards, extTowers,
            docTemplate.initialWallHeight(), Math.max(docTemplate.initialWallHeight(), maxWallH),
            docTemplate.repairPriorityWeight(), docTemplate.wallInvestmentWeight(),
            docTemplate.towerInvestmentWeight(), docTemplate.equipmentReserveWeight(), docTemplate.externalDefensePreference()
        );

        var tBase = base.thresholds();
        double hTrig = tBase.housingTriggerRatio(), hRel = tBase.housingReleaseRatio();
        int maxConc = tBase.maxConcurrentWorkOrders();
        boolean expandFirst = tBase.expandPerimeterBeforeOccupation();
        if (root.has("growth") && root.get("growth").isJsonObject()) {
            JsonObject gr = root.getAsJsonObject("growth");
            if (gr.has("housing_trigger")) hTrig = gr.get("housing_trigger").getAsDouble();
            if (gr.has("housing_release_threshold")) hRel = gr.get("housing_release_threshold").getAsDouble();
            if (gr.has("maximum_concurrent_projects")) maxConc = gr.get("maximum_concurrent_projects").getAsInt();
            if (gr.has("expand_perimeter_before_occupation")) expandFirst = gr.get("expand_perimeter_before_occupation").getAsBoolean();
        }

        return new SettlementDoctrineCatalog.CultureConfig(
            civ, growthWeight, tradeWeight, landscapePreservation, docSettings,
            new SettlementDoctrineCatalog.GrowthThresholds(
                hTrig, hRel, tBase.housingUrgentRatio(),
                tBase.foodDaysTrigger(), tBase.foodDaysRelease(),
                tBase.storageTriggerRatio(), tBase.storageReleaseRatio(),
                tBase.landscapingTargetDensity(), Math.max(1, maxConc),
                tBase.growthCooldownTicks(), expandFirst
            )
        );
    }
}
