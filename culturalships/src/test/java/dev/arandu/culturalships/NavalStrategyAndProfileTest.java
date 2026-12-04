package dev.arandu.culturalships;

import com.google.gson.JsonParser;
import dev.arandu.culturalships.ai.model.CaptainPersonality;
import dev.arandu.culturalships.ai.model.CargoManifest;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalProfileRegistry;
import dev.arandu.culturalships.ai.strategy.NavalUtilityAI;
import dev.arandu.culturalships.ai.world.FishingGroundRegistry;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.nbt.CompoundTag;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

/**
 * Automated verification for cultural profiles (JSON + defaults), Utility AI hard gatekeeping,
 * captain personality determinism, idempotent cargo manifests, and fishing biomass regeneration.
 */
public final class NavalStrategyAndProfileTest {
    private NavalStrategyAndProfileTest() {
    }

    public static void main(String[] args) throws Exception {
        // 1. Datapack JSON verification for all 6 civilizations
        List<String> civs = List.of("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirate");
        for (String civ : civs) {
            Path jsonPath = Path.of("src/main/resources/data/culturalships/naval_profiles/" + civ + ".json");
            if (!Files.exists(jsonPath)) {
                jsonPath = Path.of("culturalships/src/main/resources/data/culturalships/naval_profiles/" + civ + ".json");
            }
            assertTrue(Files.exists(jsonPath), "Missing cultural naval profile JSON: " + civ);
            String raw = Files.readString(jsonPath, StandardCharsets.UTF_8);
            CulturalNavalProfile parsed = CulturalNavalProfile.fromJson(civ, JsonParser.parseString(raw).getAsJsonObject());
            assertTrue(parsed.civilizationId().equals(civ), "Parsed civilization id mismatch: " + civ);
            assertTrue(!parsed.preferredTradeGoods().isEmpty() || "pirate".equals(civ), "Preferred goods expected for " + civ);
        }

        CulturalNavalProfile guarani = NavalProfileRegistry.get("guarani");
        CulturalNavalProfile haud = NavalProfileRegistry.get("haudenosaunee");
        CulturalNavalProfile hausa = NavalProfileRegistry.get("hausa");
        CulturalNavalProfile maya = NavalProfileRegistry.get("maya");
        CulturalNavalProfile nordic = NavalProfileRegistry.get("nordic");
        CulturalNavalProfile pirate = NavalProfileRegistry.get("pirate");

        assertTrue(guarani.missionWeight(NavalMissionType.FISHING) > guarani.missionWeight(NavalMissionType.OCEAN_TRADE),
            "Guarani must prioritize fishing over ocean trade");
        assertTrue(haud.missionWeight(NavalMissionType.RIVER_TRANSPORT) > 0.7 && !haud.piracyEnabled(),
            "Haudenosaunee must prioritize river transport without piracy");
        assertTrue(hausa.missionWeight(NavalMissionType.RIVER_TRADE) >= 1.0,
            "Hausa must prioritize fluvial/regional trade");
        assertTrue(maya.merchantEscortEnabled() && maya.missionWeight(NavalMissionType.COASTAL_TRADE) >= 1.0,
            "Maya must prioritize coastal trade with escort support");
        assertTrue(nordic.missionWeight(NavalMissionType.EXPLORATION) > 0.7 && nordic.missionWeight(NavalMissionType.COASTAL_RAID) > 0.4,
            "Nordic profile must express exploration + conditional raid weights");
        assertTrue(pirate.piracyEnabled() && pirate.missionWeight(NavalMissionType.PIRATE_CRUISE) >= 1.2,
            "Pirate profile must enable piracy");

        // 2. Utility AI Hard Gatekeeping
        NavigabilityProfile igara = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("guarani_igara_small"));
        NavigabilityProfile galleon = NavigabilityProfile.fromDefinition(CulturalShipCatalog.get("pirate_galleon"));
        NavigabilityProfile longship = NavigabilityProfile.fromDefinition(CulturalShipCatalog.requireCustom("nordic_longship"));
        CaptainPersonality cap = CaptainPersonality.seeded(UUID.fromString("11111111-2222-3333-4444-555555555555"));

        // Landlocked settlement rejects everything cleanly
        var landlockedCtx = new NavalUtilityAI.MissionContext(
            hausa, igara, cap, 1.0, false, 4, 1, 0.9, 0.9, 0.0,
            true, true, true, true, true, false, true, 120.0, true
        );
        for (var cand : NavalUtilityAI.evaluateAll(landlockedCtx)) {
            assertTrue(!cand.eligible() && "NO_NAVIGABLE_WATER".equals(cand.rejectionReason()),
                "Landlocked settlement must fail mandatory water gate");
        }

        // Insufficient crew fails cleanly
        var noCrewCtx = new NavalUtilityAI.MissionContext(
            guarani, igara, cap, 1.0, true, 0, 2, 0.8, 0.2, 0.0,
            true, true, true, false, false, false, false, 60.0, true
        );
        assertTrue(!NavalUtilityAI.scoreMission(NavalMissionType.FISHING, noCrewCtx).eligible(),
            "Zero crew must reject fishing mission");

        // Open-ocean Galleon excluded from river trade
        var riverGalleon = new NavalUtilityAI.MissionContext(
            hausa, galleon, cap, 1.0, true, 8, 2, 0.2, 0.9, 0.1,
            true, false, true, false, false, false, false, 80.0, true
        );
        var riverRes = NavalUtilityAI.scoreMission(NavalMissionType.RIVER_TRADE, riverGalleon);
        assertTrue(!riverRes.eligible() && "OPEN_OCEAN_HULL_EXCLUDED_FROM_RIVER_TASK".equals(riverRes.rejectionReason()),
            "Open-ocean galleon must be rejected from river trade");

        // Nordic coastal raid strictly gated by military authorization
        var unauthNordic = new NavalUtilityAI.MissionContext(
            nordic, longship, cap, 1.0, true, 6, 3, 0.3, 0.4, 0.2,
            true, true, true, false, true, false, false, 180.0, true
        );
        assertTrue(!NavalUtilityAI.scoreMission(NavalMissionType.COASTAL_RAID, unauthNordic).eligible(),
            "Unauthorized settlement must block Nordic coastal raid");
        var authNordic = new NavalUtilityAI.MissionContext(
            nordic, longship, cap, 1.0, true, 6, 3, 0.3, 0.4, 0.2,
            true, true, false, true, true, false, false, 180.0, true
        );
        assertTrue(NavalUtilityAI.scoreMission(NavalMissionType.COASTAL_RAID, authNordic).eligible(),
            "Authorized wartime state must allow Nordic coastal raid");

        // Damaged hull forces repair priority
        var damagedHull = new NavalUtilityAI.MissionContext(
            maya, igara, cap, 0.18, true, 4, 1, 0.9, 0.9, 0.0,
            true, true, true, false, false, false, false, 60.0, true
        );
        assertTrue(!NavalUtilityAI.scoreMission(NavalMissionType.COASTAL_TRADE, damagedHull).eligible(),
            "Critically damaged hull must reject trade");
        assertTrue(NavalUtilityAI.scoreMission(NavalMissionType.REPAIR_AND_RESUPPLY, damagedHull).eligible(),
            "Critically damaged hull must permit repair");

        // 3. CaptainPersonality determinism & diversity
        CaptainPersonality capAgain = CaptainPersonality.seeded(UUID.fromString("11111111-2222-3333-4444-555555555555"));
        assertTrue(cap.courage() == capAgain.courage() && cap.mercantileInterest() == capAgain.mercantileInterest(),
            "Seeded CaptainPersonality must be deterministic");
        CaptainPersonality capOther = CaptainPersonality.seeded(UUID.fromString("aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee"));
        assertTrue(cap.courage() != capOther.courage() || cap.prudence() != capOther.prudence(),
            "Distinct UUIDs should yield distinct captain personalities");

        // 4. CargoManifest idempotent token across NBT save/load
        CargoManifest manifest = new CargoManifest();
        manifest.setSourceWarehouseKey("hausa_port");
        manifest.setTargetSettlementId("maya_port");
        manifest.addEntry("minecraft:gold_ingot", 16, "hausa_port");
        manifest.markCommitted();
        assertTrue(manifest.tryMarkSettled(), "First transaction settlement must succeed");
        assertTrue(!manifest.tryMarkSettled(), "Repeated settlement must reject duplicate execution");
        CompoundTag mTag = manifest.save();
        CargoManifest restored = CargoManifest.load(mTag);
        assertTrue(!restored.tryMarkSettled(), "Settled token must persist across NBT round-trip");
        assertTrue(restored.totalUnits() == 16, "Cargo unit count must survive NBT round-trip");

        // 5. Fishing biomass pool depletion & natural regeneration + persistence
        FishingGroundRegistry reg = new FishingGroundRegistry();
        var pool = reg.poolAt(100, -40, 0L);
        double initial = pool.stock;
        pool.stock = 0.25;
        pool.lastUpdatedTick = 0L;
        var regRestored = new FishingGroundRegistry();
        regRestored.load(reg.save());
        var reloadedPool = regRestored.poolAt(100, -40, 10000L);
        assertTrue(reloadedPool.stock > 0.25 && reloadedPool.stock <= initial,
            "Fishing biomass pool must regenerate naturally over time without losing state");

        System.out.println("PASS NavalStrategyAndProfileTest: 6 datapack profiles, hard gatekeeping, personality, idempotent manifest & fishing pool verified.");
    }

    private static void assertTrue(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
    }
}
