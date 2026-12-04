package dev.arandu.culturalships.ai.professions;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import dev.arandu.culturalships.CulturalShipsMod;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Built-in & datapack-reloadable registry (`data/<ns>/naval_professions/*.json`) of
 * naval professions, cultural workforce weights (Section 17), and POI affinities (Section 18).
 */
@Mod.EventBusSubscriber(modid = CulturalShipsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class NavalProfessionRegistry extends SimpleJsonResourceReloadListener {
    private static final Gson GSON = new GsonBuilder().create();
    private static final Map<String, NavalProfessionProfile> ENTRIES = new ConcurrentHashMap<>();

    static {
        resetBuiltInDefaults();
    }

    public NavalProfessionRegistry() {
        super(GSON, "naval_professions");
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new NavalProfessionRegistry());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager manager, ProfilerFiller profiler) {
        resetBuiltInDefaults();
        for (var entry : objects.entrySet()) {
            if (!entry.getValue().isJsonObject()) {
                continue;
            }
            String fallbackId = entry.getKey().getPath();
            NavalProfessionProfile parsed = NavalProfessionProfile.fromJson(fallbackId, entry.getValue().getAsJsonObject());
            ENTRIES.put(parsed.id(), parsed);
        }
        CulturalShipsMod.LOGGER.info("Loaded {} cultural naval profession definitions.", ENTRIES.size());
    }

    public static void resetBuiltInDefaults() {
        ENTRIES.clear();
        // Cultural workforce distributions (Section 17), normalized only over eligible professions in settlement:

        // Guarani (small-scale river/fishing villages; 0 sailmakers, 0 dockworkers by default)
        add(p("guarani_fisherman", NavalProfession.FISHERMAN, "guarani", 45, 2, 10, 0.125, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.FISHING),
            List.of("kitchen_work_shelter", "small_pier", "natural_riverbank", "drying_rack")));
        add(p("guarani_canoeist", NavalProfession.CANOEIST, "guarani", 25, 2, 8, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.PASSENGER_TRANSPORT, NavalMissionType.RIVER_TRANSPORT, NavalMissionType.RESOURCE_TRANSPORT, NavalMissionType.FISHING),
            List.of("small_pier", "natural_riverbank", "tatyi_communal_house")));
        add(p("guarani_river_merchant", NavalProfession.RIVER_MERCHANT, "guarani", 10, 5, 4, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.RIVER_TRADE, NavalMissionType.RESOURCE_TRANSPORT),
            List.of("raised_granary", "small_pier")));
        add(p("guarani_canoe_builder", NavalProfession.CANOE_BUILDER, "guarani", 10, 4, 3, 0.20, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("kitchen_work_shelter", "canoe_yard", "wood_storage")));
        add(p("guarani_explorer", NavalProfession.NAVAL_EXPLORER, "guarani", 10, 5, 3, 0.25, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.EXPLORATION),
            List.of("small_pier", "natural_riverbank")));

        // Haudenosaunee (bark canoes: collective transport, trade, diplomacy)
        add(p("haudenosaunee_canoeist", NavalProfession.CANOEIST, "haudenosaunee", 30, 3, 10, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.PASSENGER_TRANSPORT, NavalMissionType.DIPLOMATIC_TRAVEL, NavalMissionType.RIVER_TRANSPORT),
            List.of("open_workshop", "arched_council_house", "embarkation_pier")));
        add(p("haudenosaunee_fisherman", NavalProfession.FISHERMAN, "haudenosaunee", 25, 2, 8, 0.125, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.FISHING),
            List.of("small_pier", "stilt_granary")));
        add(p("haudenosaunee_river_merchant", NavalProfession.RIVER_MERCHANT, "haudenosaunee", 25, 4, 6, 0.50, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.RIVER_TRADE, NavalMissionType.RESOURCE_TRANSPORT, NavalMissionType.DIPLOMATIC_TRAVEL),
            List.of("stilt_granary", "arched_council_house", "embarkation_pier")));
        add(p("haudenosaunee_canoe_builder", NavalProfession.CANOE_BUILDER, "haudenosaunee", 10, 4, 3, 0.20, false,
            EnumSet.of(NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("open_workshop", "canoe_yard")));
        add(p("haudenosaunee_explorer", NavalProfession.NAVAL_EXPLORER, "haudenosaunee", 10, 5, 3, 0.25, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.EXPLORATION, NavalMissionType.DIPLOMATIC_TRAVEL),
            List.of("arched_council_house", "embarkation_pier")));

        // Hausa (regional river commerce, portage & logistics complementing overland caravans)
        add(p("hausa_river_merchant", NavalProfession.RIVER_MERCHANT, "hausa", 35, 4, 10, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.RIVER_TRADE, NavalMissionType.RESOURCE_TRANSPORT),
            List.of("suq_market", "granary_court", "river_quay")));
        add(p("hausa_canoeist", NavalProfession.CANOEIST, "hausa", 25, 3, 8, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.RIVER_TRANSPORT, NavalMissionType.PASSENGER_TRANSPORT),
            List.of("river_quay", "suq_market")));
        add(p("hausa_dockworker", NavalProfession.DOCKWORKER, "hausa", 15, 6, 6, 0.50, false,
            EnumSet.of(NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.RESOURCE_TRANSPORT),
            List.of("river_quay", "granary_court", "suq_market")));
        add(p("hausa_fisherman", NavalProfession.FISHERMAN, "hausa", 15, 3, 6, 0.10, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.FISHING),
            List.of("river_quay", "granary_court")));
        add(p("hausa_canoe_builder", NavalProfession.CANOE_BUILDER, "hausa", 10, 5, 4, 0.20, false,
            EnumSet.of(NavigationClass.RIVER),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("wood_workshop", "river_quay")));

        // Maya (coastal merchant canoes, river/coastal dual-commerce, navigators & captains)
        add(p("maya_maritime_merchant", NavalProfession.MARITIME_MERCHANT, "maya", 15, 5, 8, 0.50, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.RIVER_TRADE),
            List.of("ceremonial_square", "terrace_workyard", "coastal_port")));
        add(p("maya_river_merchant", NavalProfession.RIVER_MERCHANT, "maya", 10, 4, 6, 0.50, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.RIVER_TRADE, NavalMissionType.RESOURCE_TRANSPORT),
            List.of("ceremonial_square", "terrace_workyard")));
        add(p("maya_fisherman", NavalProfession.FISHERMAN, "maya", 25, 3, 10, 0.10, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.FISHING),
            List.of("coastal_port", "small_pier")));
        add(p("maya_canoeist", NavalProfession.CANOEIST, "maya", 20, 3, 8, 0.50, false,
            EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.PASSENGER_TRANSPORT, NavalMissionType.COASTAL_TRADE, NavalMissionType.RIVER_TRANSPORT),
            List.of("coastal_port", "terrace_workyard")));
        add(p("maya_navigator", NavalProfession.NAVIGATOR, "maya", 10, 6, 4, 0.35, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.EXPLORATION),
            List.of("round_observatory", "coastal_port")));
        add(p("maya_canoe_builder", NavalProfession.CANOE_BUILDER, "maya", 10, 5, 4, 0.20, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("terrace_workyard", "canoe_yard")));
        add(p("maya_dockworker", NavalProfession.DOCKWORKER, "maya", 10, 6, 6, 0.50, false,
            EnumSet.of(NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.RESOURCE_TRANSPORT),
            List.of("coastal_port", "cargo_depot")));
        add(p("maya_escort_warrior", NavalProfession.LAND_WARRIOR, "maya", 10, 6, 4, 0.25, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.CONVOY_ESCORT, NavalMissionType.DEFENSIVE_PATROL, NavalMissionType.MILITARY_TRANSPORT),
            List.of("coastal_port", "ceremonial_square")));

        // Nordic (sailors, fishermen, ocean traders, shipwrights, navigators, sailmakers, trained warriors)
        add(p("nordic_sailor", NavalProfession.SAILOR, "nordic", 25, 4, 14, 1.0, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.OCEAN_TRADE, NavalMissionType.EXPLORATION, NavalMissionType.CONVOY_ESCORT),
            List.of("norse_harbor", "norse_shipyard")));
        add(p("nordic_fisherman", NavalProfession.FISHERMAN, "nordic", 20, 3, 10, 0.125, false,
            EnumSet.of(NavigationClass.RIVER, NavigationClass.COASTAL),
            EnumSet.of(NavalMissionType.FISHING),
            List.of("fishing_hut", "norse_harbor")));
        add(p("nordic_maritime_merchant", NavalProfession.MARITIME_MERCHANT, "nordic", 15, 5, 6, 0.50, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.OCEAN_TRADE),
            List.of("norse_harbor", "chieftain_hall")));
        add(p("nordic_shipwright", NavalProfession.SHIPWRIGHT, "nordic", 10, 5, 4, 0.30, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("norse_shipyard", "carpentry_workshop")));
        add(p("nordic_navigator", NavalProfession.NAVIGATOR, "nordic", 5, 6, 4, 0.35, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.EXPLORATION, NavalMissionType.OCEAN_TRADE, NavalMissionType.MILITARY_TRANSPORT),
            List.of("norse_harbor", "chieftain_hall")));
        add(p("nordic_explorer", NavalProfession.NAVAL_EXPLORER, "nordic", 5, 6, 4, 0.30, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.EXPLORATION),
            List.of("norse_harbor")));
        add(p("nordic_land_warrior", NavalProfession.LAND_WARRIOR, "nordic", 15, 6, 8, 0.50, false,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.MILITARY_TRANSPORT, NavalMissionType.COASTAL_RAID, NavalMissionType.DEFENSIVE_PATROL, NavalMissionType.CONVOY_ESCORT),
            List.of("chieftain_hall", "norse_harbor", "watchtower")));
        add(p("nordic_sailmaker", NavalProfession.SAILMAKER, "nordic", 5, 7, 3, 0.20, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("carpentry_workshop", "norse_shipyard")));

        // Pirate (privateers, sailors, navigators, shipwrights, dockworkers, sailmakers, harbor merchants)
        add(p("pirate_pirate", NavalProfession.PIRATE, "pirate", 35, 3, 18, 1.0, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.PIRATE_CRUISE, NavalMissionType.NAVAL_INTERCEPTION, NavalMissionType.COASTAL_RAID),
            List.of("captains_tavern", "coastal_fort", "signal_tower")));
        add(p("pirate_sailor", NavalProfession.SAILOR, "pirate", 25, 3, 14, 1.0, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.PIRATE_CRUISE, NavalMissionType.COASTAL_TRADE, NavalMissionType.OCEAN_TRADE),
            List.of("harbor_square", "captains_tavern")));
        add(p("pirate_navigator", NavalProfession.NAVIGATOR, "pirate", 5, 6, 4, 0.35, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.PIRATE_CRUISE, NavalMissionType.EXPLORATION, NavalMissionType.OCEAN_TRADE),
            List.of("signal_tower", "captains_residence")));
        add(p("pirate_explorer", NavalProfession.NAVAL_EXPLORER, "pirate", 5, 6, 4, 0.30, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.EXPLORATION, NavalMissionType.PIRATE_CRUISE),
            List.of("signal_tower", "harbor_square")));
        add(p("pirate_shipwright", NavalProfession.SHIPWRIGHT, "pirate", 10, 5, 4, 0.30, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("covered_shipyard")));
        add(p("pirate_dockworker", NavalProfession.DOCKWORKER, "pirate", 10, 5, 6, 0.50, false,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.RESOURCE_TRANSPORT),
            List.of("cargo_warehouse", "harbor_square")));
        add(p("pirate_merchant", NavalProfession.MARITIME_MERCHANT, "pirate", 5, 6, 4, 0.35, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.COASTAL_TRADE, NavalMissionType.OCEAN_TRADE),
            List.of("cargo_warehouse", "harbor_square")));
        add(p("pirate_sailmaker", NavalProfession.SAILMAKER, "pirate", 5, 6, 3, 0.20, true,
            EnumSet.of(NavigationClass.COASTAL, NavigationClass.OPEN_OCEAN),
            EnumSet.of(NavalMissionType.REPAIR_AND_RESUPPLY),
            List.of("sailmakers_loft", "covered_shipyard")));
    }

    private static void add(NavalProfessionProfile p) {
        ENTRIES.put(p.id(), p);
    }

    private static NavalProfessionProfile p(
        String id,
        NavalProfession prof,
        String civ,
        int weight,
        int minPop,
        int maxPerSettlement,
        double ratio,
        boolean reqSails,
        Set<NavigationClass> shipClasses,
        Set<NavalMissionType> missions,
        List<String> pois
    ) {
        return new NavalProfessionProfile(
            id, prof, Set.of(CulturalNavalProfile.normalizeCultureKey(civ)),
            prof.baseQualifications(), shipClasses, missions, pois,
            weight, minPop, maxPerSettlement, ratio, reqSails
        );
    }

    public static Collection<NavalProfessionProfile> all() {
        return Collections.unmodifiableCollection(ENTRIES.values());
    }

    public static NavalProfessionProfile get(String id) {
        return ENTRIES.get(id);
    }

    public static List<NavalProfessionProfile> forCulture(String civId) {
        String key = CulturalNavalProfile.normalizeCultureKey(civId);
        List<NavalProfessionProfile> out = new ArrayList<>();
        for (NavalProfessionProfile p : ENTRIES.values()) {
            if (p.appliesToCulture(key)) {
                out.add(p);
            }
        }
        out.sort(Comparator.comparingInt(NavalProfessionProfile::workforceWeight).reversed().thenComparing(NavalProfessionProfile::id));
        return out;
    }

    public static List<NavalProfessionProfile> matchingProfession(String civId, NavalProfession prof) {
        String key = CulturalNavalProfile.normalizeCultureKey(civId);
        List<NavalProfessionProfile> out = new ArrayList<>();
        for (NavalProfessionProfile p : ENTRIES.values()) {
            if (p.appliesToCulture(key) && p.baseProfession() == prof) {
                out.add(p);
            }
        }
        return out;
    }
}
