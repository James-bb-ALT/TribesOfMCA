package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.DefenseDoctrine;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Configurable cultural profiles, thresholds (with hysteresis), and doctrine modifiers.
 * Supports datapack overrides while preserving safe defaults across all 6 civilizations.
 */
public final class SettlementDoctrineCatalog {
    public record DoctrineSettings(
        DefenseDoctrine doctrine,
        double guardRatioPerResident,
        double maxGuardFractionOfAdults,
        double observationRadius,
        int guardPursuitLimitBlocks,
        boolean civilianExternalHunting,
        boolean respondToHostileIntrusion,
        boolean civilianEmergencyDefense,
        boolean adaptiveWalls,
        boolean adaptiveGuardRecruitment,
        boolean externalWatchtowers,
        int initialWallHeight,
        int maximumWallHeight,
        double repairPriorityWeight,
        double wallInvestmentWeight,
        double towerInvestmentWeight,
        double equipmentReserveWeight,
        double externalDefensePreference
    ) {}

    public record GrowthThresholds(
        double housingTriggerRatio,
        double housingReleaseRatio,
        double housingUrgentRatio,
        int foodDaysTrigger,
        int foodDaysRelease,
        double storageTriggerRatio,
        double storageReleaseRatio,
        double landscapingTargetDensity,
        int maxConcurrentWorkOrders,
        int growthCooldownTicks,
        boolean expandPerimeterBeforeOccupation
    ) {
        public static GrowthThresholds defaults() {
            return new GrowthThresholds(
                0.85, 0.70, 0.95,
                3, 5,
                0.80, 0.65,
                0.28,
                3, 1200, true
            );
        }
    }

    public record CultureConfig(
        String civilizationId,
        double growthWeight,
        double tradeWeight,
        double landscapePreservation,
        DoctrineSettings doctrineSettings,
        GrowthThresholds thresholds
    ) {}

    private static final Map<DefenseDoctrine, DoctrineSettings> BY_DOCTRINE = new EnumMap<>(DefenseDoctrine.class);
    private static final Map<String, CultureConfig> BY_CULTURE = new ConcurrentHashMap<>();

    static {
        BY_DOCTRINE.put(DefenseDoctrine.AVOIDANT, new DoctrineSettings(
            DefenseDoctrine.AVOIDANT, 0.12, 0.25, 28.0, 14,
            false, true, false, false, true, false,
            3, 5, 1.15, 0.55, 0.45, 0.65, 0.15
        ));
        BY_DOCTRINE.put(DefenseDoctrine.PROTECTIVE, new DoctrineSettings(
            DefenseDoctrine.PROTECTIVE, 0.18, 0.35, 36.0, 20,
            false, true, true, true, true, true,
            4, 7, 1.35, 0.90, 0.85, 0.85, 0.25
        ));
        BY_DOCTRINE.put(DefenseDoctrine.BALANCED, new DoctrineSettings(
            DefenseDoctrine.BALANCED, 0.20, 0.38, 40.0, 24,
            false, true, true, true, true, true,
            4, 8, 1.25, 1.00, 0.95, 0.90, 0.40
        ));
        BY_DOCTRINE.put(DefenseDoctrine.MILITARIZED, new DoctrineSettings(
            DefenseDoctrine.MILITARIZED, 0.28, 0.45, 48.0, 28,
            false, true, true, true, true, true,
            5, 10, 1.35, 1.25, 1.25, 1.15, 0.65
        ));
        BY_DOCTRINE.put(DefenseDoctrine.FORTIFIED, new DoctrineSettings(
            DefenseDoctrine.FORTIFIED, 0.25, 0.42, 46.0, 22,
            false, true, true, true, true, true,
            6, 12, 1.50, 1.40, 1.30, 1.05, 0.35
        ));
        BY_DOCTRINE.put(DefenseDoctrine.MARITIME_DEFENSE, new DoctrineSettings(
            DefenseDoctrine.MARITIME_DEFENSE, 0.22, 0.40, 52.0, 26,
            false, true, true, true, true, true,
            5, 9, 1.30, 1.10, 1.35, 1.05, 0.55
        ));
        resetBuiltInCultures();
    }

    private SettlementDoctrineCatalog() {}

    public static void resetBuiltInCultures() {
        BY_CULTURE.clear();
        BY_CULTURE.put("guarani", new CultureConfig(
            "guarani", 0.68, 0.55, 0.92,
            BY_DOCTRINE.get(DefenseDoctrine.PROTECTIVE),
            new GrowthThresholds(0.85, 0.70, 0.95, 3, 5, 0.80, 0.65, 0.38, 3, 1200, true)
        ));
        BY_CULTURE.put("haudenosaunee", new CultureConfig(
            "haudenosaunee", 0.72, 0.66, 0.84,
            new DoctrineSettings(DefenseDoctrine.PROTECTIVE, 0.20, 0.36, 38.0, 22,
                false, true, true, true, true, true, 4, 8, 1.35, 1.05, 0.95, 0.90, 0.30),
            GrowthThresholds.defaults()
        ));
        BY_CULTURE.put("hausa", new CultureConfig(
            "hausa", 0.78, 0.92, 0.58,
            BY_DOCTRINE.get(DefenseDoctrine.FORTIFIED),
            GrowthThresholds.defaults()
        ));
        BY_CULTURE.put("maya", new CultureConfig(
            "maya", 0.76, 0.80, 0.66,
            BY_DOCTRINE.get(DefenseDoctrine.BALANCED),
            GrowthThresholds.defaults()
        ));
        BY_CULTURE.put("nordic", new CultureConfig(
            "nordic", 0.74, 0.72, 0.62,
            BY_DOCTRINE.get(DefenseDoctrine.MILITARIZED),
            GrowthThresholds.defaults()
        ));
        BY_CULTURE.put("pirates", new CultureConfig(
            "pirates", 0.66, 0.84, 0.42,
            BY_DOCTRINE.get(DefenseDoctrine.MARITIME_DEFENSE),
            GrowthThresholds.defaults()
        ));
    }

    public static void registerOverride(CultureConfig config) {
        if (config != null && config.civilizationId() != null) {
            BY_CULTURE.put(SettlementPersonalityProfile.normalizeCulture(config.civilizationId()), config);
        }
    }

    public static CultureConfig forCulture(String cultureId) {
        String key = SettlementPersonalityProfile.normalizeCulture(cultureId);
        return BY_CULTURE.getOrDefault(key, BY_CULTURE.get("guarani"));
    }

    public static DoctrineSettings forDoctrine(DefenseDoctrine doctrine) {
        return BY_DOCTRINE.getOrDefault(doctrine != null ? doctrine : DefenseDoctrine.BALANCED, BY_DOCTRINE.get(DefenseDoctrine.BALANCED));
    }

    public static Map<String, CultureConfig> allCultures() {
        return Collections.unmodifiableMap(BY_CULTURE);
    }
}
