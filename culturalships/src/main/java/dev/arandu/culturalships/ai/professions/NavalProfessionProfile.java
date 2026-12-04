package dev.arandu.culturalships.ai.professions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;

import java.util.*;

/**
 * Cultural & datapack-configurable naval profession entry (Section 25).
 * Supports overriding cultural weights, eligible vessel classes, mission types, POIs, and caps via JSON.
 */
public record NavalProfessionProfile(
    String id,
    NavalProfession baseProfession,
    Set<String> civilizations,
    Set<NavalQualification> qualifications,
    Set<NavigationClass> eligibleShipClasses,
    Set<NavalMissionType> missionTypes,
    List<String> preferredPois,
    int workforceWeight,
    int minimumPopulation,
    int maximumPerSettlement,
    double demandPerUnitRatio,
    boolean requiresSailedVessels
) {
    public boolean appliesToCulture(String civId) {
        return this.civilizations.contains(CulturalNavalProfile.normalizeCultureKey(civId));
    }

    public static NavalProfessionProfile fromJson(String fallbackId, JsonObject json) {
        String id = json.has("id") ? json.get("id").getAsString() : fallbackId;
        NavalProfession prof = NavalProfession.fromId(json.has("base_profession") ? json.get("base_profession").getAsString() : id);

        Set<String> civs = new LinkedHashSet<>();
        if (json.has("civilizations") && json.get("civilizations").isJsonArray()) {
            for (JsonElement e : json.getAsJsonArray("civilizations")) {
                civs.add(CulturalNavalProfile.normalizeCultureKey(e.getAsString()));
            }
        }
        if (civs.isEmpty()) {
            civs.addAll(CulturalNavalProfile.builtInDefaults().keySet());
        }

        EnumSet<NavalQualification> quals = EnumSet.noneOf(NavalQualification.class);
        if (json.has("qualifications") && json.get("qualifications").isJsonArray()) {
            for (JsonElement e : json.getAsJsonArray("qualifications")) {
                NavalQualification q = NavalQualification.fromId(e.getAsString());
                if (q != null) quals.add(q);
            }
        }
        if (quals.isEmpty()) quals.addAll(prof.baseQualifications());

        EnumSet<NavigationClass> shipClasses = EnumSet.noneOf(NavigationClass.class);
        if (json.has("eligible_ship_classes") && json.get("eligible_ship_classes").isJsonArray()) {
            for (JsonElement e : json.getAsJsonArray("eligible_ship_classes")) {
                try {
                    shipClasses.add(NavigationClass.valueOf(e.getAsString().trim().toUpperCase(Locale.ROOT)));
                } catch (IllegalArgumentException ignored) {
                }
            }
        }
        if (shipClasses.isEmpty()) shipClasses.addAll(EnumSet.allOf(NavigationClass.class));

        EnumSet<NavalMissionType> missions = EnumSet.noneOf(NavalMissionType.class);
        if (json.has("mission_types") && json.get("mission_types").isJsonArray()) {
            for (JsonElement e : json.getAsJsonArray("mission_types")) {
                try {
                    missions.add(NavalMissionType.valueOf(e.getAsString().trim().toUpperCase(Locale.ROOT)));
                } catch (IllegalArgumentException ignored) {
                }
            }
        }

        List<String> pois = new ArrayList<>();
        if (json.has("preferred_pois") && json.get("preferred_pois").isJsonArray()) {
            for (JsonElement e : json.getAsJsonArray("preferred_pois")) {
                pois.add(e.getAsString());
            }
        }

        int weight = json.has("workforce_weight") ? Math.max(0, json.get("workforce_weight").getAsInt()) : 10;
        int minPop = json.has("minimum_population") ? Math.max(0, json.get("minimum_population").getAsInt()) : 4;
        int maxSettlement = json.has("maximum_per_settlement") ? Math.max(1, json.get("maximum_per_settlement").getAsInt()) : 12;
        double demandRatio = json.has("demand_ratio") ? Math.max(0.05, json.get("demand_ratio").getAsDouble()) : 0.5;
        boolean reqSails = json.has("requires_sailed_vessels") ? json.get("requires_sailed_vessels").getAsBoolean() : prof.requiresSailedCulture();

        return new NavalProfessionProfile(
            id, prof, Set.copyOf(civs), Set.copyOf(quals), Set.copyOf(shipClasses),
            Set.copyOf(missions), List.copyOf(pois), weight, minPop, maxSettlement, demandRatio, reqSails
        );
    }

    public JsonObject toJson() {
        JsonObject o = new JsonObject();
        o.addProperty("id", this.id);
        o.addProperty("base_profession", this.baseProfession.id());
        JsonArray ca = new JsonArray();
        this.civilizations.forEach(ca::add);
        o.add("civilizations", ca);
        JsonArray qa = new JsonArray();
        this.qualifications.forEach(q -> qa.add(q.id()));
        o.add("qualifications", qa);
        JsonArray sca = new JsonArray();
        this.eligibleShipClasses.forEach(sc -> sca.add(sc.name().toLowerCase(Locale.ROOT)));
        o.add("eligible_ship_classes", sca);
        JsonArray ma = new JsonArray();
        this.missionTypes.forEach(m -> ma.add(m.name().toLowerCase(Locale.ROOT)));
        o.add("mission_types", ma);
        JsonArray pa = new JsonArray();
        this.preferredPois.forEach(pa::add);
        o.add("preferred_pois", pa);
        o.addProperty("workforce_weight", this.workforceWeight);
        o.addProperty("minimum_population", this.minimumPopulation);
        o.addProperty("maximum_per_settlement", this.maximumPerSettlement);
        o.addProperty("demand_ratio", this.demandPerUnitRatio);
        o.addProperty("requires_sailed_vessels", this.requiresSailedVessels);
        return o;
    }
}
