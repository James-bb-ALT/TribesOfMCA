package dev.arandu.tribes.simlab;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Standalone verification for Phase 3 Headless Simulation Lab:
 * - Same seed + days yields identical deterministic digest
 * - Invariants hold across scenarios
 * - CSV/JSON/HTML report artifacts are generated cleanly
 */
public final class SimulationLabRegressionTest {
    public static void main(String[] args) throws Exception {
        testDeterministicRepeatability();
        testMultiScenarioSuiteAndReports();
        System.out.println("PASS SimulationLabRegressionTest (2 suites)");
    }

    private static void testDeterministicRepeatability() {
        var cfg1 = SimulationScenarioCatalog.resolve("peaceful_growth", 424242L, 60, 6, null);
        var cfg2 = SimulationScenarioCatalog.resolve("peaceful_growth", 424242L, 60, 6, null);
        var r1 = SimulationEngine.run(cfg1);
        var r2 = SimulationEngine.run(cfg2);
        assert r1.deterministicDigest().equals(r2.deterministicDigest())
            : "Same seed must yield identical deterministic digest: " + r1.deterministicDigest() + " vs " + r2.deterministicDigest();
        assert SimulationReportWriter.countFatalOrError(r1.violations()) == 0
            : "Expected 0 fatal/error violations in peaceful_growth, got " + r1.violations();
    }

    private static void testMultiScenarioSuiteAndReports() throws Exception {
        Path tmpDir = Files.createTempDirectory("tribes-simlab-test-");
        for (String sc : new String[]{"peaceful_growth", "resource_scarcity", "hostile_frontier", "river_bridge_caravan"}) {
            var cfg = SimulationScenarioCatalog.resolve(sc, 98765L, 50, 6, null);
            var res = SimulationEngine.run(cfg);
            assert SimulationReportWriter.countFatalOrError(res.violations()) == 0
                : "Scenario " + sc + " had violations: " + res.violations();
            Path scDir = tmpDir.resolve(sc);
            SimulationReportWriter.writeAllReports(scDir, res);
            assert Files.exists(scDir.resolve("summary.json"));
            assert Files.exists(scDir.resolve("metrics.csv"));
            assert Files.exists(scDir.resolve("report.html"));
        }
    }
}
