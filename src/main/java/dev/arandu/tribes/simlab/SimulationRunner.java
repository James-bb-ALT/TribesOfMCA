package dev.arandu.tribes.simlab;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * CLI & Gradle entrypoint for the Headless Simulation Lab.
 * Supports --days, --seed, --scenario, --settlements, --out, --baseline-out, --compare, --fail-on-regression.
 */
public final class SimulationRunner {
    private SimulationRunner() {}

    public static void main(String[] args) throws Exception {
        String scenario = "peaceful_growth";
        long seed = 202607L;
        int days = -1;
        int settlements = -1;
        Path outDir = null;
        Path settlementsCsvOut = null;
        Path baselineOut = null;
        Path compareWith = null;
        boolean failOnRegression = false;

        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if ("--scenario".equals(a) && i + 1 < args.length) scenario = args[++i];
            else if ("--seed".equals(a) && i + 1 < args.length) seed = Long.parseLong(args[++i]);
            else if ("--days".equals(a) && i + 1 < args.length) days = Integer.parseInt(args[++i]);
            else if ("--settlements".equals(a) && i + 1 < args.length) settlements = Integer.parseInt(args[++i]);
            else if ("--out".equals(a) && i + 1 < args.length) outDir = Paths.get(args[++i]);
            else if ("--baseline-out".equals(a) && i + 1 < args.length) baselineOut = Paths.get(args[++i]);
            else if ("--compare".equals(a) && i + 1 < args.length) compareWith = Paths.get(args[++i]);
            else if ("--fail-on-regression".equals(a)) failOnRegression = true;
            else if ("--replay".equals(a) && i + 1 < args.length) {
                Path rp = Paths.get(args[++i]);
                if (Files.exists(rp)) {
                    String raw = Files.readString(rp);
                    System.out.println("Loaded replay metadata from " + rp + ": " + raw.trim());
                }
            }
        }

        // Also allow JVM -D flags from Gradle tasks
        scenario = System.getProperty("sim.scenario", scenario);
        seed = Long.getLong("sim.seed", seed);
        days = Integer.getInteger("sim.days", days);
        settlements = Integer.getInteger("sim.settlements", settlements);
        if (System.getProperty("sim.out") != null) outDir = Paths.get(System.getProperty("sim.out"));
        if (System.getProperty("sim.baselineOut") != null) baselineOut = Paths.get(System.getProperty("sim.baselineOut"));
        if (System.getProperty("sim.compare") != null) compareWith = Paths.get(System.getProperty("sim.compare"));
        if (Boolean.getBoolean("sim.failOnRegression")) failOnRegression = true;

        var cfg = SimulationScenarioCatalog.resolve(scenario, seed, days, settlements, null);
        if (outDir == null) {
            outDir = Paths.get("build", "simulation-lab", cfg.scenarioId() + "_seed" + cfg.seed());
        }
        settlementsCsvOut = outDir.resolve("settlements.csv");

        var result = SimulationEngine.run(cfg, dev.arandu.tribes.livingworld.LivingWorldSimExtension.factory());
        dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry.setTestOverrideProfile(null);
        SimulationReportWriter.writeAllReports(outDir, result);
        @SuppressWarnings("unchecked")
        var settlementsList = (java.util.Collection<dev.arandu.tribes.living.SettlementRecord>) result.summaryMap().get("settlements");
        SimulationReportWriter.writeCsvRowsForSettlements(settlementsCsvOut, settlementsList);

        if (baselineOut != null) {
            SimulationReportWriter.writeBaselineJson(baselineOut, result);
        }
        if (compareWith != null) {
            String cmp = SimulationReportWriter.compareWithBaseline(compareWith, result);
            System.out.println(cmp);
        }

        int errors = SimulationReportWriter.countFatalOrError(result.violations());
        System.out.println("PASS SimulationRunner scenario=" + cfg.scenarioId()
            + " seed=" + cfg.seed()
            + " days=" + cfg.days()
            + " digest=" + result.deterministicDigest()
            + " violations(fatal/err)=" + errors
            + " out=" + outDir);
        if (failOnRegression && errors > 0) {
            throw new AssertionError("Simulation Lab detected " + errors + " fatal/error invariant violations!");
        }
    }
}
