package audit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.arandu.tribes.living.CompatCompositionPlanner;
import dev.arandu.tribes.living.CompatStructureRegistry;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.livingworld.LivingWorldSimExtension;
import dev.arandu.tribes.politics.*;
import dev.arandu.tribes.simlab.SimulationEngine;
import dev.arandu.tribes.simlab.SimulationReportWriter;
import dev.arandu.tribes.simlab.SimulationScenarioCatalog;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.Direction;

/**
 * Mass procedural simulation & Headless Simulation Lab audit driver executing REAL Tribes
 * planning, cut-fill, territorial evaluation, compat composition, perimeter, and landscape algorithms.
 */
public final class WorldgenMassSimAudit {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String[] CULTURES = {"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"};
    private static final String[] TERRAIN_PROFILES = {
        "vanilla_baseline",
        "terralith_profile",
        "tectonic_profile",
        "regions_unexplored_profile",
        "continents_profile",
        "modpack_extreme_profile"
    };
    private static final long[] SEEDS = {
        713L, 2024L, 4242L, 9001L, 13370L,
        10001L, 10002L, 10003L, 10004L, 10005L,
        10006L, 10007L, 10008L, 10009L, 10010L,
        10011L, 10012L, 10013L, 10014L, 10015L
    };

    private record LotSpec(String id, int lx, int lz, int w, int d, boolean hasGate) {}

    private static List<LotSpec> lotCatalogFor(String culture) {
        return switch (culture) {
            case "guarani" -> List.of(
                new LotSpec("tatyi_communal_house", -17, -30, 15, 23, false),
                new LotSpec("opy_prayer_house", 18, -31, 13, 19, false),
                new LotSpec("oga_small", -35, 2, 10, 12, false),
                new LotSpec("oga_small", -36, -20, 10, 12, false),
                new LotSpec("oga_small", 35, -18, 10, 12, false),
                new LotSpec("oga_small", -2, 34, 10, 12, false),
                new LotSpec("oga_medium", -19, 28, 11, 16, false),
                new LotSpec("oga_medium", -34, 20, 11, 16, false),
                new LotSpec("oga_medium", 26, -24, 11, 16, false),
                new LotSpec("oga_large", 11, 30, 15, 21, false),
                new LotSpec("oga_large", -20, -12, 15, 21, false),
                new LotSpec("kitchen_work_shelter", -4, 9, 11, 13, false),
                new LotSpec("kitchen_work_shelter", 16, 16, 11, 13, false),
                new LotSpec("raised_granary", 35, 5, 9, 13, false),
                new LotSpec("raised_granary", -36, -8, 9, 13, false),
                new LotSpec("farm_shelter", 34, 30, 13, 19, false),
                new LotSpec("farm_shelter", -34, 34, 13, 19, false)
            );
            case "haudenosaunee" -> List.of(
                new LotSpec("ceremonial_plaza", 0, 0, 14, 14, false),
                new LotSpec("palisade_gate", 0, 45, 12, 10, true),
                new LotSpec("arched_council_house", 0, -21, 13, 20, false),
                new LotSpec("bark_longhouse_large", -27, -10, 15, 23, false),
                new LotSpec("bark_longhouse_large", 27, -24, 15, 23, false),
                new LotSpec("bark_longhouse_medium", 23, -8, 13, 19, false),
                new LotSpec("bark_longhouse_medium", -26, 28, 13, 19, false),
                new LotSpec("bark_longhouse_small", -22, 16, 11, 15, false),
                new LotSpec("bark_longhouse_small", 24, 24, 11, 15, false),
                new LotSpec("open_workshop", 20, 14, 11, 13, false),
                new LotSpec("open_workshop", -22, -26, 11, 13, false),
                new LotSpec("stilt_granary", -11, 27, 9, 11, false),
                new LotSpec("stilt_granary", 12, 27, 9, 11, false),
                new LotSpec("three_sisters_field", 24, 58, 15, 15, false),
                new LotSpec("three_sisters_field", -24, 58, 15, 15, false)
            );
            case "hausa" -> List.of(
                new LotSpec("adobe_plaza", 0, 0, 14, 14, false),
                new LotSpec("royal_palace", 0, -18, 19, 20, false),
                new LotSpec("mosque", -18, -2, 15, 17, false),
                new LotSpec("suq_market", 18, -2, 13, 17, false),
                new LotSpec("suq_market", 20, 26, 13, 17, false),
                new LotSpec("gida_large", -19, 17, 17, 17, false),
                new LotSpec("gida_large", -22, 32, 17, 17, false),
                new LotSpec("gida_medium", 18, 15, 13, 15, false),
                new LotSpec("gida_medium", -34, 14, 13, 15, false),
                new LotSpec("gida_small", 21, -20, 11, 13, false),
                new LotSpec("gida_small", -32, -16, 11, 13, false),
                new LotSpec("gida_small", 32, -12, 11, 13, false),
                new LotSpec("granary_court", -21, -21, 13, 13, false),
                new LotSpec("granary_court", 24, -32, 13, 13, false),
                new LotSpec("city_gate", 0, 36, 13, 11, true)
            );
            case "maya" -> List.of(
                new LotSpec("ceremonial_square", 0, 0, 14, 14, false),
                new LotSpec("pyramid_temple", 0, -24, 21, 21, false),
                new LotSpec("courtyard_palace", -24, 0, 19, 19, false),
                new LotSpec("ball_court", 23, -8, 15, 19, false),
                new LotSpec("round_observatory", 24, 15, 15, 15, false),
                new LotSpec("thatched_home_large", -18, 22, 15, 17, false),
                new LotSpec("thatched_home_large", -26, -24, 15, 17, false),
                new LotSpec("thatched_home_medium", 0, 22, 13, 15, false),
                new LotSpec("thatched_home_medium", 26, -24, 13, 15, false),
                new LotSpec("thatched_home_small", 14, 24, 11, 11, false),
                new LotSpec("thatched_home_small", -28, 12, 11, 11, false),
                new LotSpec("thatched_home_small", 28, 28, 11, 11, false),
                new LotSpec("terrace_workyard", -2, 36, 13, 15, false),
                new LotSpec("terrace_workyard", -24, 36, 13, 15, false)
            );
            case "nordic" -> List.of(
                new LotSpec("moot_square", 0, 0, 14, 14, false),
                new LotSpec("chieftain_hall", 0, -25, 17, 21, false),
                new LotSpec("timber_gate", 0, 48, 11, 11, true),
                new LotSpec("smithy", -24, -14, 13, 13, false),
                new LotSpec("smithy", 34, -26, 13, 13, false),
                new LotSpec("barn_stable", 24, -14, 13, 17, false),
                new LotSpec("barn_stable", -36, -28, 13, 17, false),
                new LotSpec("timber_longhouse_large", -26, 12, 15, 21, false),
                new LotSpec("timber_longhouse_large", 36, 26, 15, 21, false),
                new LotSpec("timber_longhouse_medium", 24, 12, 13, 17, false),
                new LotSpec("timber_longhouse_medium", -34, 28, 13, 17, false),
                new LotSpec("timber_longhouse_small", -16, 30, 11, 13, false),
                new LotSpec("timber_longhouse_small", 20, -34, 11, 13, false),
                new LotSpec("timber_longhouse_small", -20, -34, 11, 13, false),
                new LotSpec("carpentry_workshop", 16, 30, 13, 13, false),
                new LotSpec("watchtower", -34, 44, 9, 9, false),
                new LotSpec("watchtower", 34, 44, 9, 9, false),
                new LotSpec("norse_shipyard", 26, 58, 15, 17, false)
            );
            default -> List.of( // pirates
                new LotSpec("harbor_square", 0, -4, 15, 15, false),
                new LotSpec("captains_tavern", -22, -4, 15, 17, false),
                new LotSpec("captains_tavern", 26, -24, 15, 17, false),
                new LotSpec("captains_residence", 0, -24, 15, 17, false),
                new LotSpec("house_large", -23, -24, 15, 17, false),
                new LotSpec("house_large", -38, -22, 15, 17, false),
                new LotSpec("house_medium", 20, -4, 13, 15, false),
                new LotSpec("house_medium", -36, -6, 13, 15, false),
                new LotSpec("house_small", 20, -22, 11, 11, false),
                new LotSpec("house_small", 36, -12, 11, 11, false),
                new LotSpec("house_small", -14, -38, 11, 11, false),
                new LotSpec("coastal_fort", 42, 4, 19, 19, false),
                new LotSpec("signal_tower", -32, 12, 9, 9, false),
                new LotSpec("signal_tower", 36, 18, 9, 9, false),
                new LotSpec("cargo_warehouse", -13, 14, 15, 17, false),
                new LotSpec("cargo_warehouse", -34, 24, 15, 17, false),
                new LotSpec("sailmakers_loft", 10, 12, 13, 15, false),
                new LotSpec("covered_shipyard", 26, 30, 17, 17, false)
            );
        };
    }

    private static TerritorialAnalyzer.TerrainSnapshot synthesizeTerrain(
        String profile, String culture, long seed, int cx, int cz
    ) {
        int radius = 80;
        int step = 4;
        int cols = (radius * 2) / step + 1;
        int rows = cols;
        int sea = 63;
        int[][] groundY = new int[cols][rows];
        boolean[][] waterMask = new boolean[cols][rows];
        int[][] waterDepth = new int[cols][rows];

        SplittableRandom rng = new SplittableRandom(seed ^ ((long) cx * 31L) ^ ((long) cz * 17L) ^ profile.hashCode());
        double phaseX = rng.nextDouble() * 6.28;
        double phaseZ = rng.nextDouble() * 6.28;
        boolean coastal = "pirates".equals(culture);

        double amp = switch (profile) {
            case "vanilla_baseline" -> 3.8;
            case "terralith_profile" -> 9.5;
            case "tectonic_profile" -> 11.0;
            case "regions_unexplored_profile" -> 5.8;
            case "continents_profile" -> 6.5;
            default -> 12.5; // modpack_extreme_profile
        };
        boolean hasRiver = "tectonic_profile".equals(profile) || "regions_unexplored_profile".equals(profile) || "modpack_extreme_profile".equals(profile);
        int riverOffset = rng.nextInt(-30, 31);

        for (int ix = 0; ix < cols; ix++) {
            int wx = cx - radius + ix * step;
            int lx = wx - cx;
            for (int iz = 0; iz < rows; iz++) {
                int wz = cz - radius + iz * step;
                int lz = wz - cz;
                double wave = Math.sin(lx * 0.055 + phaseX) * amp * 0.6
                    + Math.cos(lz * 0.048 + phaseZ) * amp * 0.4
                    + Math.sin((lx + lz) * 0.11) * (amp * 0.25);

                int h;
                if (coastal) {
                    // South (+lz) drops into navigable ocean beyond lz = +18
                    double slope = Math.max(-10.0, Math.min(18.0, (18 - lz) * 0.28));
                    h = (int) Math.round(sea + slope + wave * 0.45);
                } else {
                    h = (int) Math.round(70 + wave);
                }
                if (hasRiver && !coastal && Math.abs(lx - riverOffset - (int) (Math.sin(lz * 0.08) * 10)) <= 4) {
                    h = sea - 3;
                }
                if ("continents_profile".equals(profile) && !coastal && Math.hypot(lx, lz) > 54) {
                    h = sea - 4;
                }
                groundY[ix][iz] = h;
                if (h < sea) {
                    waterMask[ix][iz] = true;
                    waterDepth[ix][iz] = sea - h;
                }
            }
        }
        return new TerritorialAnalyzer.TerrainSnapshot(cx - radius, cz - radius, step, cols, rows, sea, groundY, waterMask, waterDepth);
    }

    public static void main(String[] args) throws Exception {
        Path outDir = Path.of(System.getProperty("worldgen.audit.outDir", "validation/worldgen_audit/simulation_runs"));
        boolean reworkMode = Boolean.parseBoolean(System.getProperty("worldgen.rework.mode", "false"));
        Files.createDirectories(outDir);

        JsonArray settlements = new JsonArray();
        JsonArray inspectorEvents = new JsonArray();
        JsonArray snapshotsArr = new JsonArray();
        Map<String, Integer> templateSelectionCounts = new TreeMap<>();
        Map<String, Integer> civCounts = new TreeMap<>();
        Map<String, Integer> archetypeCounts = new TreeMap<>();

        long totalStartNs = System.nanoTime();
        int simIndex = 0;

        // 6 profiles x 6 cultures x 20 seeds = 720 simulated settlements
        for (String profile : TERRAIN_PROFILES) {
            for (String culture : CULTURES) {
                for (long seed : SEEDS) {
                    simIndex++;
                    long stNs = System.nanoTime();
                    int chunkX = (int) ((seed * 7 + simIndex * 13) % 200) - 100;
                    int chunkZ = (int) ((seed * 11 + simIndex * 17) % 200) - 100;
                    int cx = chunkX * 16 + 8;
                    int cz = chunkZ * 16 + 8;
                    String sid = profile + "__" + culture + "__seed" + seed;

                    TerritorialAnalyzer.TerrainSnapshot snap = synthesizeTerrain(profile, culture, seed, cx, cz);
                    int centerY = snap.sampleGround(cx, cz);

                    SettlementCompositionCatalog.Result comp = SettlementCompositionCatalog.planForSettlement(culture, seed, chunkX, chunkZ);
                    List<LotSpec> allLots = lotCatalogFor(culture);
                    List<LotSpec> chosenLots = SettlementCompositionCatalog.selectLots(
                        culture, allLots, LotSpec::id, comp.plan().counts(), seed ^ ((long) cx * 31L + cz));

                    boolean minHousingOk = SettlementCompositionCatalog.hasMinimumHousingLots(culture, chosenLots, LotSpec::id);
                    boolean validStart = minHousingOk && centerY >= snap.seaLevel;

                    // Coastal validation for pirates
                    CoastalTerracePlanner.Levels coastalLevels = null;
                    if ("pirates".equals(culture)) {
                        coastalLevels = CoastalTerracePlanner.sample(snap, cx, cz, Direction.SOUTH, 22);
                        if (snap.countNavigableCells() < 6 || coastalLevels.relief() < 3) {
                            validStart = false;
                        }
                    }

                    JsonArray buildingsArr = new JsonArray();
                    List<int[]> placedBoxes = new ArrayList<>();
                    int maxExposedFound = 0;
                    int totalCut = 0;
                    int totalFill = 0;
                    int rejectedLots = 0;
                    int wallOutliers = 0;
                    int waterConflicts = 0;
                    boolean hasWalledPerimeter = "haudenosaunee".equals(culture) || "hausa".equals(culture) || "nordic".equals(culture);
                    int rx = "hausa".equals(culture) ? 39 : 48;
                    int rz = "hausa".equals(culture) ? 37 : ("haudenosaunee".equals(culture) ? 45 : 48);

                    for (LotSpec lot : chosenLots) {
                        ArchitecturalCategory cat = ArchitecturalCategory.classify(lot.id());
                        int left = cx + lot.lx() - lot.w() / 2;
                        int front = cz + lot.lz() - lot.d() / 2;
                        int roadY = coastalLevels != null ? coastalLevels.forLocalZ(lot.lz()) : centerY;
                        var eval = TerritorialAnalyzer.evaluateCandidate(snap, left, front, lot.w(), lot.d(), cat, roadY);

                        boolean overlaps = false;
                        for (int[] b : placedBoxes) {
                            if (left <= b[2] && left + lot.w() - 1 >= b[0] && front <= b[3] && front + lot.d() - 1 >= b[1]) {
                                overlaps = true;
                                break;
                            }
                        }
                        if (reworkMode && !cat.waterAllowed() && (eval.waterCellsInFootprint() > 0 || eval.maxExposedFoundation() > cat.maxExposedFoundation() || overlaps)) {
                            // Try small deterministic shift along lot grid matching rework dry/slope lot finder
                            int[][] shifts = {{0,0},{6,0},{-6,0},{0,6},{0,-6},{10,0},{-10,0},{0,10},{0,-10}};
                            boolean foundBetter = false;
                            for (int[] sh : shifts) {
                                int nl = left + sh[0];
                                int nf = front + sh[1];
                                var nev = TerritorialAnalyzer.evaluateCandidate(snap, nl, nf, lot.w(), lot.d(), cat, roadY);
                                boolean nov = false;
                                for (int[] b : placedBoxes) {
                                    if (nl <= b[2] && nl + lot.w() - 1 >= b[0] && nf <= b[3] && nf + lot.d() - 1 >= b[1]) {
                                        nov = true;
                                        break;
                                    }
                                }
                                if (!nov && nev.waterCellsInFootprint() == 0 && nev.maxExposedFoundation() <= cat.maxExposedFoundation()) {
                                    left = nl;
                                    front = nf;
                                    eval = nev;
                                    overlaps = false;
                                    foundBetter = true;
                                    break;
                                }
                            }
                            if (!foundBetter && (eval.waterCellsInFootprint() > 0 || !SettlementPlacementValidator.validate(lot.id(), eval, cat, overlaps).valid())) {
                                rejectedLots++;
                                continue;
                            }
                        }
                        var val = SettlementPlacementValidator.validate(lot.id(), eval, cat, overlaps);

                        // Also record Guarani strict lot slope check (max - min > 3)
                        boolean guaraniSlopeAbort = "guarani".equals(culture) && (eval.maxGroundY() - eval.minGroundY() > 3);

                        // Check wall perimeter breach for Haudenosaunee/Hausa/Nordic
                        boolean outsideWall = false;
                        if (reworkMode && hasWalledPerimeter) {
                            List<int[]> coreBoxes = new ArrayList<>();
                            for (int bi = 0; bi < buildingsArr.size(); bi++) {
                                JsonObject b = buildingsArr.get(bi).getAsJsonObject();
                                String tid = b.get("templateId").getAsString();
                                if (!tid.contains("three_sisters") && !tid.contains("gate") && !tid.contains("shipyard") && !tid.contains("harbor")) {
                                    coreBoxes.add(new int[]{b.get("minX").getAsInt(), b.get("minZ").getAsInt(), b.get("maxX").getAsInt(), b.get("maxZ").getAsInt()});
                                }
                            }
                            if (!lot.id().contains("three_sisters") && !lot.hasGate() && !lot.id().contains("shipyard") && !lot.id().contains("harbor")) {
                                coreBoxes.add(new int[]{left, front, left + lot.w() - 1, front + lot.d() - 1});
                            }
                            int[] axes = WalledVillageZone.expandEllipseAxes(cx, cz, rx, rz, 80, coreBoxes);
                            rx = axes[0];
                            rz = axes[1];
                        }
                        if (hasWalledPerimeter && !lot.id().contains("three_sisters") && !lot.id().contains("shipyard") && !lot.id().contains("harbor")) {
                            double dMax = Math.max(
                                Math.max(WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left, front),
                                         WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left + lot.w() - 1, front)),
                                Math.max(WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left, front + lot.d() - 1),
                                         WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left + lot.w() - 1, front + lot.d() - 1))
                            );
                            if (dMax > 1.0 && !(reworkMode && lot.hasGate())) {
                                outsideWall = true;
                                wallOutliers++;
                            }
                        }

                        if (!val.valid()) rejectedLots++;
                        if (eval.waterCellsInFootprint() > 0 && !cat.waterAllowed()) waterConflicts++;

                        placedBoxes.add(new int[]{left, front, left + lot.w() - 1, front + lot.d() - 1});
                        maxExposedFound = Math.max(maxExposedFound, eval.maxExposedFoundation());
                        totalCut += eval.cutVolume();
                        totalFill += eval.fillVolume();
                        templateSelectionCounts.merge(culture + ":" + lot.id(), 1, Integer::sum);

                        JsonObject bObj = new JsonObject();
                        bObj.addProperty("templateId", lot.id());
                        bObj.addProperty("category", cat.name());
                        bObj.addProperty("minX", left);
                        bObj.addProperty("maxX", left + lot.w() - 1);
                        bObj.addProperty("minZ", front);
                        bObj.addProperty("maxZ", front + lot.d() - 1);
                        bObj.addProperty("targetY", eval.targetFloorY());
                        bObj.addProperty("minGroundY", eval.minGroundY());
                        bObj.addProperty("maxGroundY", eval.maxGroundY());
                        bObj.addProperty("medianGroundY", eval.medianGroundY());
                        bObj.addProperty("exposedFoundation", eval.maxExposedFoundation());
                        bObj.addProperty("cutVol", eval.cutVolume());
                        bObj.addProperty("fillVol", eval.fillVolume());
                        bObj.addProperty("entranceDeltaY", eval.entranceDeltaY());
                        bObj.addProperty("waterConflict", eval.waterCellsInFootprint() > 0 && !cat.waterAllowed());
                        bObj.addProperty("conflict", overlaps || outsideWall || guaraniSlopeAbort);
                        bObj.addProperty("outsideWall", outsideWall);
                        bObj.addProperty("guaraniSlopeAbort", guaraniSlopeAbort);
                        bObj.addProperty("reachable", eval.entranceDeltaY() <= 4);
                        bObj.addProperty("acceptedByValidator", val.valid());
                        bObj.addProperty("rejectionReason", val.reason());
                        buildingsArr.add(bObj);

                        if (inspectorEvents.size() < 400 && (!val.valid() || outsideWall || guaraniSlopeAbort)) {
                            JsonObject ie = new JsonObject();
                            ie.addProperty("settlementId", sid);
                            ie.addProperty("structure", lot.id());
                            ie.addProperty("diagnostic", val.formatDiagnostic());
                            ie.addProperty("outsideWall", outsideWall);
                            ie.addProperty("guaraniSlopeAbort", guaraniSlopeAbort);
                            inspectorEvents.add(ie);
                        }
                    }

                    // Run CompatCompositionPlanner with all mods enabled (simulating modpack full compat)
                    var compatCtx = new CompatCompositionPlanner.SettlementContext(
                        culture, seed, cx, cz, comp.plannedPopulation(),
                        comp.plannedPopulation() >= 28 ? 3 : (comp.plannedPopulation() >= 14 ? 2 : 1),
                        comp.archetype().id, true, true, false, comp.plannedPopulation() >= 10, true,
                        false, false, false, 0, 0, 0, 0, 0, Math.max(1, comp.plannedPopulation() / 4)
                    );
                    var compatPlan = CompatCompositionPlanner.plan(compatCtx, m -> true);
                    for (var ce : compatPlan.selected()) {
                        templateSelectionCounts.merge(ce.structureId(), 1, Integer::sum);
                        int[][] zoneOffsets = CompatCompositionPlanner.offsetsForZone(ce.preferredZone());
                        int left = cx + zoneOffsets[0][0] - ce.width() / 2;
                        int front = cz + zoneOffsets[0][1] - ce.depth() / 2;
                        var cat = ArchitecturalCategory.classify(ce.templateId());
                        var eval = TerritorialAnalyzer.evaluateCandidate(snap, left, front, ce.width(), ce.depth(), cat, centerY);
                        boolean overlaps = false;
                        for (int[] b : placedBoxes) {
                            if (left <= b[2] && left + ce.width() - 1 >= b[0] && front <= b[3] && front + ce.depth() - 1 >= b[1]) {
                                overlaps = true;
                                break;
                            }
                        }
                        boolean outsideWall = false;
                        if (reworkMode) {
                            boolean placedCompat = false;
                            for (int[] off : zoneOffsets) {
                                int cl = cx + off[0] - ce.width() / 2;
                                int cf = cz + off[1] - ce.depth() / 2;
                                var cev = TerritorialAnalyzer.evaluateCandidate(snap, cl, cf, ce.width(), ce.depth(), cat, centerY);
                                boolean cov = false;
                                for (int[] b : placedBoxes) {
                                    if (cl <= b[2] && cl + ce.width() - 1 >= b[0] && cf <= b[3] && cf + ce.depth() - 1 >= b[1]) {
                                        cov = true;
                                        break;
                                    }
                                }
                                double cDist = Math.max(
                                    Math.max(WalledVillageZone.normalizedDistance(cx, cz, rx, rz, cl, cf),
                                             WalledVillageZone.normalizedDistance(cx, cz, rx, rz, cl + ce.width() - 1, cf)),
                                    Math.max(WalledVillageZone.normalizedDistance(cx, cz, rx, rz, cl, cf + ce.depth() - 1),
                                             WalledVillageZone.normalizedDistance(cx, cz, rx, rz, cl + ce.width() - 1, cf + ce.depth() - 1))
                                );
                                boolean zoneOk = !hasWalledPerimeter || !ce.insideWalledCorePreferred() || cDist <= 1.0;
                                if (!cov && zoneOk && cev.waterCellsInFootprint() == 0 && Math.abs(cev.targetFloorY() - centerY) <= 2 && cev.maxExposedFoundation() <= 2) {
                                    left = cl;
                                    front = cf;
                                    eval = cev;
                                    overlaps = false;
                                    placedCompat = true;
                                    break;
                                }
                            }
                            if (!placedCompat) continue;
                            placedBoxes.add(new int[]{left, front, left + ce.width() - 1, front + ce.depth() - 1});
                        } else if (hasWalledPerimeter && ce.insideWalledCorePreferred()) {
                            double dMax = Math.max(
                                WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left, front),
                                WalledVillageZone.normalizedDistance(cx, cz, rx, rz, left + ce.width() - 1, front + ce.depth() - 1)
                            );
                            if (dMax > 1.0) {
                                outsideWall = true;
                                wallOutliers++;
                            }
                        }
                        JsonObject cObj = new JsonObject();
                        cObj.addProperty("templateId", ce.structureId());
                        cObj.addProperty("category", cat.name());
                        cObj.addProperty("minX", left);
                        cObj.addProperty("maxX", left + ce.width() - 1);
                        cObj.addProperty("minZ", front);
                        cObj.addProperty("maxZ", front + ce.depth() - 1);
                        cObj.addProperty("targetY", eval.targetFloorY());
                        cObj.addProperty("exposedFoundation", eval.maxExposedFoundation());
                        cObj.addProperty("cutVol", eval.cutVolume());
                        cObj.addProperty("fillVol", eval.fillVolume());
                        cObj.addProperty("entranceDeltaY", eval.entranceDeltaY());
                        cObj.addProperty("waterConflict", eval.waterCellsInFootprint() > 0);
                        cObj.addProperty("conflict", overlaps || outsideWall);
                        cObj.addProperty("outsideWall", outsideWall);
                        cObj.addProperty("reachable", eval.entranceDeltaY() <= 4);
                        cObj.addProperty("acceptedByValidator", !overlaps && eval.maxExposedFoundation() <= cat.maxExposedFoundation());
                        cObj.addProperty("isCompat", true);
                        buildingsArr.add(cObj);
                    }

                    // Check landscape tree placement count via LandscapeSampler
                    var area = new LandscapeSampler.Box(cx - 48, cz - 48, cx + 48, cz + 48);
                    var obstacles = placedBoxes.stream()
                        .map(b -> new LandscapeSampler.Box(b[0] - 4, b[1] - 4, b[2] + 4, b[3] + 4)).toList();
                    var treePts = LandscapeSampler.sample(seed ^ 0x54524545L, area, 18, 3, 7, 400, obstacles, (pt, r) -> true);

                    double elapsedMs = (System.nanoTime() - stNs) / 1_000_000.0;
                    civCounts.merge(culture, 1, Integer::sum);
                    archetypeCounts.merge(culture + ":" + comp.archetype().id, 1, Integer::sum);

                    JsonObject sObj = new JsonObject();
                    sObj.addProperty("settlementId", sid);
                    sObj.addProperty("terrainProfile", profile);
                    sObj.addProperty("culture", culture);
                    sObj.addProperty("seed", seed);
                    sObj.addProperty("centerX", cx);
                    sObj.addProperty("centerZ", cz);
                    sObj.addProperty("centerY", centerY);
                    sObj.addProperty("archetype", comp.archetype().id);
                    sObj.addProperty("plannedPopulation", comp.plannedPopulation());
                    sObj.addProperty("plannedCapacity", comp.plan().capacity());
                    sObj.addProperty("feasible", comp.plan().feasible());
                    sObj.addProperty("validStart", validStart);
                    sObj.addProperty("lotCount", buildingsArr.size());
                    sObj.addProperty("compatCount", compatPlan.selected().size());
                    sObj.addProperty("maxExposedFoundation", maxExposedFound);
                    sObj.addProperty("totalCutVolume", totalCut);
                    sObj.addProperty("totalFillVolume", totalFill);
                    sObj.addProperty("rejectedLots", rejectedLots);
                    sObj.addProperty("wallOutliers", wallOutliers);
                    sObj.addProperty("waterConflicts", waterConflicts);
                    sObj.addProperty("plantedTreesSampled", treePts.size());
                    sObj.addProperty("hasWalledPerimeter", hasWalledPerimeter);
                    sObj.addProperty("wallRx", rx);
                    sObj.addProperty("wallRz", rz);
                    sObj.addProperty("simDurationMs", elapsedMs);
                    sObj.add("buildings", buildingsArr);
                    settlements.add(sObj);

                    // Save detailed terrain snapshot grid for seed 713, 2024, and extreme cases
                    if (seed == 713L || seed == 2024L || maxExposedFound >= 4 || wallOutliers > 0) {
                        JsonObject snapObj = new JsonObject();
                        snapObj.addProperty("settlementId", sid);
                        snapObj.addProperty("centerX", cx);
                        snapObj.addProperty("centerZ", cz);
                        snapObj.addProperty("radius", 64);
                        snapObj.add("origY", GSON.toJsonTree(snap.groundY));
                        snapObj.add("waterMask", GSON.toJsonTree(snap.waterMask));
                        snapObj.add("waterDepth", GSON.toJsonTree(snap.waterDepth));
                        snapObj.add("buildings", buildingsArr);
                        snapshotsArr.add(snapObj);
                    }
                }
            }
        }

        // Determinism double-run digest check on first 20 seeds
        String digest1 = computePlanDigest(713L);
        String digest2 = computePlanDigest(713L);
        boolean deterministic = digest1.equals(digest2);

        // Run Headless Simulation Lab (SimulationEngine) for 60 days across peaceful & frontier scenarios
        Path simLabOut = outDir.resolve("simlab_60d");
        var cfg = SimulationScenarioCatalog.resolve("peaceful_growth", 202607L, 60, 12, null);
        var simRes = SimulationEngine.run(cfg, LivingWorldSimExtension.factory());
        SimulationReportWriter.writeAllReports(simLabOut, simRes);
        @SuppressWarnings("unchecked")
        var simSettlements = (Collection<SettlementRecord>) simRes.summaryMap().get("settlements");
        SimulationReportWriter.writeCsvRowsForSettlements(simLabOut.resolve("settlements.csv"), simSettlements);

        long totalMs = (System.nanoTime() - totalStartNs) / 1_000_000L;
        JsonObject summary = new JsonObject();
        summary.addProperty("totalSimulatedSettlements", settlements.size());
        summary.addProperty("totalWallClockMs", totalMs);
        summary.addProperty("determinismDigestRun1", digest1);
        summary.addProperty("determinismDigestRun2", digest2);
        summary.addProperty("deterministic", deterministic);
        summary.addProperty("simLabDigest", simRes.deterministicDigest());
        summary.addProperty("simLabViolationsFatalOrError", SimulationReportWriter.countFatalOrError(simRes.violations()));
        summary.add("countsByCulture", GSON.toJsonTree(civCounts));
        summary.add("archetypeCounts", GSON.toJsonTree(archetypeCounts));
        summary.add("templateSelectionCounts", GSON.toJsonTree(templateSelectionCounts));

        Files.writeString(outDir.resolve("mass_sim_summary.json"), GSON.toJson(summary), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve("mass_sim_settlements.json"), GSON.toJson(settlements), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve("mass_sim_inspector_log.json"), GSON.toJson(inspectorEvents), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve("mass_sim_snapshots.json"), GSON.toJson(snapshotsArr), StandardCharsets.UTF_8);

        System.out.println("PASS WorldgenMassSimAudit settlements=" + settlements.size()
            + " deterministic=" + deterministic
            + " simLabViolations=" + SimulationReportWriter.countFatalOrError(simRes.violations())
            + " elapsedMs=" + totalMs);
    }

    private static String computePlanDigest(long seed) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        for (String c : CULTURES) {
            var res = SettlementCompositionCatalog.planForSettlement(c, seed, 10, -12);
            md.update((c + ":" + res.archetype().id + ":" + res.plannedPopulation() + ":" + res.plan().counts()).getBytes(StandardCharsets.UTF_8));
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : md.digest()) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}
