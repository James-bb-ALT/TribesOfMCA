package audit;

import dev.arandu.tribes.living.CompatCompositionPlanner;
import dev.arandu.tribes.living.CompatStructureRegistry;
import dev.arandu.tribes.politics.ArchitecturalCategory;
import dev.arandu.tribes.politics.RegionalCulturePolicy;
import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import dev.arandu.tribes.politics.SettlementPlacementValidator;
import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.WalledVillageZone;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Non-destructive Java Diagnostic Regression Suite (Phase 9).
 * Reproduces confirmed systemic planning, validation, zoning, and compatibility bugs
 * against the unmodified Tribes 16.0.8 APIs and records a machine-readable baseline JSON.
 */
public final class WorldgenAuditRegressionSuite {
    private static final List<String> CULTURES = List.of(
        "guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"
    );

    public static void main(String[] args) throws Exception {
        List<Map<String, Object>> tests = new ArrayList<>();

        // REG-JAVA-01: RegionalCulturePolicy COAST lock across coordinates
        int coastPirateCount = 0;
        for (int i = -10; i <= 10; i++) {
            String sel = RegionalCulturePolicy.select(713L, i * 1024, (i * 3) * 1024, RegionalCulturePolicy.Climate.COAST);
            if ("tribesofmca:pirates".equals(sel)) coastPirateCount++;
        }
        tests.add(record(
            "REG-JAVA-01",
            "RegionalCulturePolicy.COAST single-point lock",
            "EXHIBITS_DEFECT",
            coastPirateCount == 21,
            Map.of("samplesTested", 21, "piratesCountOnCoastClimate", coastPirateCount),
            "Any macro-region whose center pixel falls on river/ocean/beach returns tribesofmca:pirates 100% of the time (confirmed 44.2%-82.3% macro dominance live)."
        ));

        // REG-JAVA-02: CompatCompositionPlanner bounty duplication mechanism across 20 deterministic coordinates
        CompatCompositionPlanner.ModAvailability allMods = m -> true;
        int dupCountFalse = 0;
        int dupCountTrue = 0;
        for (int i = 0; i < 20; i++) {
            int cx = 592 + i * 64;
            var ctxFalse = new CompatCompositionPlanner.SettlementContext(
                "guarani", 713L, cx, 8432, 16, 2, "TOWN",
                true, true, false, true, true,
                false, false, false, 0, 0, 0, 0, 0, 4
            );
            var ctxTrue = new CompatCompositionPlanner.SettlementContext(
                "guarani", 713L, cx, 8432, 16, 2, "TOWN",
                true, true, false, true, true,
                true, false, false, 0, 0, 0, 0, 0, 4
            );
            if (CompatCompositionPlanner.plan(ctxFalse, allMods).selected().stream().anyMatch(e -> e.structureId().contains("bounty"))) {
                dupCountFalse++;
            }
            if (CompatCompositionPlanner.plan(ctxTrue, allMods).selected().stream().anyMatch(e -> e.structureId().contains("bounty"))) {
                dupCountTrue++;
            }
        }
        tests.add(record(
            "REG-JAVA-02",
            "CompatCompositionPlanner duplicate bounty trigger when CatalogSettlementPlacer hardcodes hasBountyBoardAlready=false",
            "EXHIBITS_DEFECT",
            dupCountFalse > 0 && dupCountTrue == 0,
            Map.of("samplesTested", 20, "bountySelectedWhenFlagFalse", dupCountFalse, "bountySelectedWhenFlagTrue", dupCountTrue),
            "CatalogSettlementPlacer:53 passes literal false for hasBountyBoardAlready, causing catalog_bounty_post to spawn beside rev16_bounty_board_kiosk."
        ));

        // REG-JAVA-03: CompatStructureRegistry uniform dimensions/maxFoundation across all 66 entries + exterior zone offsets
        List<CompatStructureRegistry.CompatEntry> guaraniCompat = CompatStructureRegistry.forCulture("guarani");
        boolean allDimensionsIdentical = true;
        for (String c : CULTURES) {
            List<CompatStructureRegistry.CompatEntry> entries = CompatStructureRegistry.forCulture(c);
            for (int i = 0; i < entries.size(); i++) {
                var a = guaraniCompat.get(i);
                var b = entries.get(i);
                if (a.width() != b.width() || a.height() != b.height() || a.depth() != b.depth() || b.maximumFoundationHeight() != 3) {
                    allDimensionsIdentical = false;
                }
            }
        }
        int exteriorZoneHits = 0;
        for (int[] off : CompatCompositionPlanner.offsetsForZone(CompatStructureRegistry.PreferredZone.AGRICULTURAL_VEGETATED)) {
            if (WalledVillageZone.normalizedDistance(0, 0, 45, 45, off[0] + (off[0] >= 0 ? 8 : -8), off[1]) > 1.0) {
                exteriorZoneHits++;
            }
        }
        tests.add(record(
            "REG-JAVA-03",
            "CompatStructureRegistry uniform cross-culture silhouettes & offsets extending beyond wall perimeter",
            "EXHIBITS_DEFECT",
            allDimensionsIdentical && exteriorZoneHits > 0,
            Map.of("all66DimensionsAndMaxFoundationUniform", allDimensionsIdentical, "agriculturalZoneWallBoundaryOverlaps", exteriorZoneHits,
                   "compatEntriesPerCulture", guaraniCompat.size()),
            "All 6 cultures share identical compat template footprints (no cultural geometry diversity) while offsets place apiaries/farms touching/outside rx=45."
        ));

        // REG-JAVA-04: Steep slope + elevated pedestal acceptance matching CatalogSettlementPlacer deltaY<=6 check
        int cols = 40, rows = 40;
        int[][] gY = new int[cols][rows];
        boolean[][] wMask = new boolean[cols][rows];
        int[][] wDepth = new int[cols][rows];
        for (int ix = 0; ix < cols; ix++) {
            for (int iz = 0; iz < rows; iz++) {
                // Step cliff: height jumps from 64 to 69 at x=40 (ix=20)
                gY[ix][iz] = ix < 20 ? 64 : 69;
            }
        }
        var snap = new TerritorialAnalyzer.TerrainSnapshot(0, 0, 2, cols, rows, 63, gY, wMask, wDepth);
        var eval = TerritorialAnalyzer.evaluateCandidate(snap, 38, 34, 7, 7, ArchitecturalCategory.MONUMENT, 64);
        var val = SettlementPlacementValidator.validate("catalog_waystone_monument", eval, ArchitecturalCategory.MONUMENT, false);
        tests.add(record(
            "REG-JAVA-04",
            "Steep 5-block terrain pedestal acceptance without entrance staircase continuity",
            "EXHIBITS_DEFECT",
            eval.targetFloorY() > 64 && eval.maxExposedFoundation() >= 4 && Math.abs(eval.targetFloorY() - 64) <= 6 && val.valid(),
            Map.of("targetFloorY", eval.targetFloorY(), "centerY", 64, "deltaY", eval.targetFloorY() - 64,
                   "maxExposedFoundation", eval.maxExposedFoundation(), "validatorValid", val.valid()),
            "Reproduces guarani_seed713_37_527 4-5 block vertical cobble pedestal placed at targetY up to +6 blocks above nearby road."
        ));

        // REG-JAVA-05: WalledVillageZone boundary check confirms offset>45 lies outside Haudenosaunee wall
        double farmDist = WalledVillageZone.normalizedDistance(0, 0, 48, 45, 0, 58);
        boolean farmOutsideWall = farmDist > 1.0;
        tests.add(record(
            "REG-JAVA-05",
            "WalledVillageZone confirms agricultural/fortified outlier placement outside oval palisade",
            "EXHIBITS_DEFECT",
            farmOutsideWall,
            Map.of("sampleFarmOffsetZ", 58, "palisadeRz", 45, "normalizedDistance", farmDist),
            "Matches live tectonic haudenosaunee_seed713_-28_-22 where Three Sisters fields & longhouse ends cross outside palisade."
        ));

        // REG-JAVA-06: Small hamlet (pop=6, dev=1) still over-allocates optional compat features when mods loaded
        var hamletCtx = new CompatCompositionPlanner.SettlementContext(
            "maya", 713L, 1024, 1024, 6, 1, "HAMLET",
            true, true, false, false, true,
            false, false, false, 0, 0, 0, 0, 0, 1
        );
        var hamletPlan = CompatCompositionPlanner.plan(hamletCtx, allMods);
        tests.add(record(
            "REG-JAVA-06",
            "Low-population hamlet receives optional compat structures despite workforce=1",
            "EXHIBITS_DEFECT",
            hamletPlan.selected().size() >= 2,
            Map.of("workforce", 1, "selectedCompatCount", hamletPlan.selected().size(),
                   "selectedIds", hamletPlan.selected().stream().map(CompatStructureRegistry.CompatEntry::structureId).toList()),
            "Hamlets with workforce=1 still accept multiple compat additions alongside native composition."
        ));

        // REG-JAVA-07: Pure Java planning determinism across identical repeated invocations
        String d1 = digestPlanning();
        String d2 = digestPlanning();
        tests.add(record(
            "REG-JAVA-07",
            "Isolated Java planning arithmetic determinism vs live chunk load-order divergence",
            "PASS_BASELINE_DETERMINISM",
            d1.equals(d2),
            Map.of("digestPass1", d1, "digestPass2", d2),
            "Pure Java planners are deterministic; therefore live NS!=EW worldgen divergence originates in chunk/tree/compat placement order."
        ));

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("suite", "WorldgenAuditRegressionSuite");
        out.put("totalTests", tests.size());
        out.put("confirmedReproductions", tests.stream().filter(t -> Boolean.TRUE.equals(t.get("reproduced"))).count());
        out.put("tests", tests);

        Path target = Path.of("validation", "worldgen_audit", "final_report", "regression_java.json");
        Files.createDirectories(target.getParent());
        Files.writeString(target, toJson(out, 0) + "\n", StandardCharsets.UTF_8);
        System.out.println("JAVA_REGRESSIONS_OK total=" + tests.size() + " reproduced=" + out.get("confirmedReproductions"));
    }

    private static String digestPlanning() throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        for (String c : CULTURES) {
            var res = SettlementCompositionCatalog.planForSettlement(c, 713L, 10, 20);
            String s = c + ":" + res.archetype() + ":" + res.plannedPopulation() + ":" + res.plan().counts().size();
            md.update(s.getBytes(StandardCharsets.UTF_8));
        }
        byte[] b = md.digest();
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x", x));
        return sb.toString();
    }

    private static Map<String, Object> record(String id, String name, String classification, boolean reproduced,
                                              Map<String, Object> metrics, String notes) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("id", id);
        m.put("name", name);
        m.put("classification", classification);
        m.put("reproduced", reproduced);
        m.put("metrics", metrics);
        m.put("notes", notes);
        return m;
    }

    private static String toJson(Object obj, int indent) {
        String pad = "  ".repeat(indent);
        if (obj == null) return "null";
        if (obj instanceof Boolean || obj instanceof Number) return obj.toString();
        if (obj instanceof String s) return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n") + "\"";
        if (obj instanceof Map<?, ?> map) {
            if (map.isEmpty()) return "{}";
            StringBuilder sb = new StringBuilder("{\n");
            int i = 0;
            for (var e : map.entrySet()) {
                sb.append("  ".repeat(indent + 1)).append(toJson(String.valueOf(e.getKey()), 0)).append(": ")
                  .append(toJson(e.getValue(), indent + 1));
                if (++i < map.size()) sb.append(",");
                sb.append("\n");
            }
            return sb.append(pad).append("}").toString();
        }
        if (obj instanceof List<?> list) {
            if (list.isEmpty()) return "[]";
            StringBuilder sb = new StringBuilder("[\n");
            for (int i = 0; i < list.size(); i++) {
                sb.append("  ".repeat(indent + 1)).append(toJson(list.get(i), indent + 1));
                if (i + 1 < list.size()) sb.append(",");
                sb.append("\n");
            }
            return sb.append(pad).append("]").toString();
        }
        return toJson(String.valueOf(obj), 0);
    }
}
