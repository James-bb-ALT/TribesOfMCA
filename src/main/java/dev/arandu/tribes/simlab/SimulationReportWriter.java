package dev.arandu.tribes.simlab;

import dev.arandu.tribes.events.DomainEvent;
import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementWorkOrder;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Generates deterministic headless simulation artifacts: CSV time-series, JSON summaries/baselines,
 * event traces, invariant logs, performance profiles, replay logs, and self-contained offline HTML reports.
 */
public final class SimulationReportWriter {
    public record DayMetricRow(
        int day,
        long tick,
        int activeSettlements,
        int ruinedSettlements,
        int totalPopulation,
        int totalGuards,
        int totalStructures,
        int activeWorkOrders,
        int totalFoodStock,
        int totalWoodStock,
        long eventsPublished,
        long eventsDispatched,
        double stepMs,
        int activeCaravans,
        int completedRoutes,
        int builtBridges,
        int migrationsCount
    ) {}

    public record SimulationResult(
        SimulationScenarioCatalog.ScenarioConfig config,
        List<DayMetricRow> dailyMetrics,
        List<InvariantChecker.InvariantViolation> violations,
        List<DomainEvent> recordedEvents,
        long elapsedNanos,
        double avgStepMs,
        double p95StepMs,
        String deterministicDigest,
        Map<String, Object> summaryMap
    ) {}

    private SimulationReportWriter() {}

    public static void writeAllReports(Path outDir, SimulationResult result) throws IOException {
        Files.createDirectories(outDir);
        writeRunConfigJson(outDir.resolve("run-config.json"), result);
        writeEnvironmentJson(outDir.resolve("environment.json"));
        writeSummaryJson(outDir.resolve("summary.json"), result);
        writeMetricsCsv(outDir.resolve("metrics.csv"), result.dailyMetrics());
        writePopulationCsv(outDir.resolve("population.csv"), result.dailyMetrics());
        writeEconomyCsv(outDir.resolve("economy.csv"), result.dailyMetrics());
        writeCaravansCsv(outDir.resolve("caravans.csv"), result.dailyMetrics());
        writeExpeditionsCsv(outDir.resolve("expeditions.csv"), result.dailyMetrics());
        writeMigrationsCsv(outDir.resolve("migrations.csv"), result.dailyMetrics());
        writeEventsJsonl(outDir.resolve("events.jsonl"), result.recordedEvents());
        writeInvariantViolationsJson(outDir.resolve("invariant-violations.json"), result.violations());
        writePerformanceJson(outDir.resolve("performance.json"), result);
        writeFinalStateJson(outDir.resolve("final-state.json"), result);
        writeReplayJson(outDir.resolve("replay.json"), result);
        writeHtmlReport(outDir.resolve("report.html"), result);
    }

    public static void writeBaselineJson(Path path, SimulationResult result) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        writeSummaryJson(path, result);
    }

    public static String compareWithBaseline(Path baselinePath, SimulationResult current) throws IOException {
        if (!Files.exists(baselinePath)) {
            return "NO_BASELINE: " + baselinePath;
        }
        String raw = Files.readString(baselinePath, StandardCharsets.UTF_8);
        int baseViolations = extractJsonInt(raw, "\"fatalOrErrorViolations\":", 0);
        double baseP95 = extractJsonDouble(raw, "\"p95StepMs\":", 999.0);
        int curViolations = countFatalOrError(current.violations());
        StringBuilder sb = new StringBuilder();
        sb.append("Baseline Comparison against ").append(baselinePath.getFileName()).append(":\n");
        sb.append("- Fatal/Error violations: baseline=").append(baseViolations).append(" current=").append(curViolations).append('\n');
        sb.append(String.format(Locale.ROOT, "- p95 step ms: baseline=%.3f current=%.3f%n", baseP95, current.p95StepMs()));
        sb.append("- Digest: ").append(current.deterministicDigest());
        return sb.toString();
    }

    public static int countFatalOrError(List<InvariantChecker.InvariantViolation> violations) {
        int c = 0;
        for (var v : violations) {
            if (v.severity() != InvariantChecker.Severity.WARNING) c++;
        }
        return c;
    }

    private static void writeRunConfigJson(Path p, SimulationResult r) throws IOException {
        var c = r.config();
        String json = "{\n"
            + "  \"scenarioId\": \"" + esc(c.scenarioId()) + "\",\n"
            + "  \"seed\": " + c.seed() + ",\n"
            + "  \"days\": " + c.days() + ",\n"
            + "  \"settlementCount\": " + c.settlementCount() + ",\n"
            + "  \"optionalMods\": {\n"
            + "    \"icyBetterHorses\": " + c.optionalMods().icyBetterHorses() + ",\n"
            + "    \"astikorCartsRedux\": " + c.optionalMods().astikorCartsRedux() + ",\n"
            + "    \"smallShips\": " + c.optionalMods().smallShips() + ",\n"
            + "    \"guardVillagers\": " + c.optionalMods().guardVillagers() + "\n"
            + "  }\n"
            + "}\n";
        Files.writeString(p, json, StandardCharsets.UTF_8);
    }

    private static void writeEnvironmentJson(Path p) throws IOException {
        String json = "{\n"
            + "  \"javaVersion\": \"" + esc(System.getProperty("java.version", "17")) + "\",\n"
            + "  \"osName\": \"" + esc(System.getProperty("os.name", "unknown")) + "\",\n"
            + "  \"osArch\": \"" + esc(System.getProperty("os.arch", "unknown")) + "\",\n"
            + "  \"availableProcessors\": " + Runtime.getRuntime().availableProcessors() + "\n"
            + "}\n";
        Files.writeString(p, json, StandardCharsets.UTF_8);
    }

    private static void writeSummaryJson(Path p, SimulationResult r) throws IOException {
        DayMetricRow last = r.dailyMetrics().isEmpty() ? null : r.dailyMetrics().get(r.dailyMetrics().size() - 1);
        String json = "{\n"
            + "  \"scenarioId\": \"" + esc(r.config().scenarioId()) + "\",\n"
            + "  \"seed\": " + r.config().seed() + ",\n"
            + "  \"days\": " + r.config().days() + ",\n"
            + "  \"deterministicDigest\": \"" + esc(r.deterministicDigest()) + "\",\n"
            + "  \"totalViolations\": " + r.violations().size() + ",\n"
            + "  \"fatalOrErrorViolations\": " + countFatalOrError(r.violations()) + ",\n"
            + "  \"elapsedMs\": " + String.format(Locale.ROOT, "%.3f", r.elapsedNanos() / 1_000_000.0) + ",\n"
            + "  \"avgStepMs\": " + String.format(Locale.ROOT, "%.4f", r.avgStepMs()) + ",\n"
            + "  \"p95StepMs\": " + String.format(Locale.ROOT, "%.4f", r.p95StepMs()) + ",\n"
            + "  \"finalActiveSettlements\": " + (last != null ? last.activeSettlements() : 0) + ",\n"
            + "  \"finalRuinedSettlements\": " + (last != null ? last.ruinedSettlements() : 0) + ",\n"
            + "  \"finalPopulation\": " + (last != null ? last.totalPopulation() : 0) + ",\n"
            + "  \"finalGuards\": " + (last != null ? last.totalGuards() : 0) + ",\n"
            + "  \"finalStructures\": " + (last != null ? last.totalStructures() : 0) + ",\n"
            + "  \"finalEventsDispatched\": " + (last != null ? last.eventsDispatched() : 0) + ",\n"
            + "  \"finalActiveCaravans\": " + (last != null ? last.activeCaravans() : 0) + ",\n"
            + "  \"finalCompletedRoutes\": " + (last != null ? last.completedRoutes() : 0) + ",\n"
            + "  \"finalBuiltBridges\": " + (last != null ? last.builtBridges() : 0) + ",\n"
            + "  \"finalMigrations\": " + (last != null ? last.migrationsCount() : 0) + "\n"
            + "}\n";
        Files.writeString(p, json, StandardCharsets.UTF_8);
    }

    private static void writeMetricsCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,tick,activeSettlements,ruinedSettlements,totalPopulation,totalGuards,totalStructures,activeWorkOrders,totalFoodStock,totalWoodStock,eventsPublished,eventsDispatched,stepMs,activeCaravans,completedRoutes,builtBridges,migrationsCount\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.tick()).append(',')
              .append(r.activeSettlements()).append(',').append(r.ruinedSettlements()).append(',')
              .append(r.totalPopulation()).append(',').append(r.totalGuards()).append(',')
              .append(r.totalStructures()).append(',').append(r.activeWorkOrders()).append(',')
              .append(r.totalFoodStock()).append(',').append(r.totalWoodStock()).append(',')
              .append(r.eventsPublished()).append(',').append(r.eventsDispatched()).append(',')
              .append(String.format(Locale.ROOT, "%.4f", r.stepMs())).append(',')
              .append(r.activeCaravans()).append(',').append(r.completedRoutes()).append(',')
              .append(r.builtBridges()).append(',').append(r.migrationsCount()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writePopulationCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,activeSettlements,ruinedSettlements,totalPopulation,totalGuards\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.activeSettlements()).append(',').append(r.ruinedSettlements())
              .append(',').append(r.totalPopulation()).append(',').append(r.totalGuards()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeEconomyCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,totalFoodStock,totalWoodStock,activeWorkOrders,totalStructures\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.totalFoodStock()).append(',').append(r.totalWoodStock())
              .append(',').append(r.activeWorkOrders()).append(',').append(r.totalStructures()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeCaravansCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,activeCaravans,completedRoutes,builtBridges\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.activeCaravans()).append(',')
              .append(r.completedRoutes()).append(',').append(r.builtBridges()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeExpeditionsCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,eventsPublished,eventsDispatched,builtBridges\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.eventsPublished()).append(',')
              .append(r.eventsDispatched()).append(',').append(r.builtBridges()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeMigrationsCsv(Path p, List<DayMetricRow> rows) throws IOException {
        StringBuilder sb = new StringBuilder("day,migrationsCount,totalPopulation\n");
        for (DayMetricRow r : rows) {
            sb.append(r.day()).append(',').append(r.migrationsCount()).append(',').append(r.totalPopulation()).append('\n');
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeEventsJsonl(Path p, List<DomainEvent> events) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (DomainEvent ev : events) {
            sb.append("{\"tick\":").append(ev.gameTime)
              .append(",\"type\":\"").append(ev.eventType.name())
              .append("\",\"kind\":\"").append(ev.eventKind.name())
              .append("\",\"settlement\":\"").append(esc(ev.settlementId == null ? "" : ev.settlementId))
              .append("\",\"sig\":\"").append(ev.significance.name())
              .append("\"}\n");
        }
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeInvariantViolationsJson(Path p, List<InvariantChecker.InvariantViolation> violations) throws IOException {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < violations.size(); i++) {
            var v = violations.get(i);
            sb.append("  {\"category\":\"").append(esc(v.category()))
              .append("\",\"severity\":\"").append(v.severity().name())
              .append("\",\"tick\":").append(v.tick())
              .append(",\"settlementId\":\"").append(esc(v.settlementId() == null ? "" : v.settlementId()))
              .append("\",\"code\":\"").append(esc(v.code()))
              .append("\",\"message\":\"").append(esc(v.message())).append("\"}");
            if (i + 1 < violations.size()) sb.append(',');
            sb.append('\n');
        }
        sb.append("]\n");
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writePerformanceJson(Path p, SimulationResult r) throws IOException {
        String json = "{\n"
            + "  \"elapsedMs\": " + String.format(Locale.ROOT, "%.3f", r.elapsedNanos() / 1_000_000.0) + ",\n"
            + "  \"avgStepMs\": " + String.format(Locale.ROOT, "%.4f", r.avgStepMs()) + ",\n"
            + "  \"p95StepMs\": " + String.format(Locale.ROOT, "%.4f", r.p95StepMs()) + "\n"
            + "}\n";
        Files.writeString(p, json, StandardCharsets.UTF_8);
    }

    private static void writeFinalStateJson(Path p, SimulationResult r) throws IOException {
        StringBuilder sb = new StringBuilder("{\n  \"settlements\": [\n");
        @SuppressWarnings("unchecked")
        List<SettlementRecord> finals = (List<SettlementRecord>) r.summaryMap().getOrDefault("settlements", List.of());
        for (int i = 0; i < finals.size(); i++) {
            SettlementRecord s = finals.get(i);
            sb.append("    {\"id\":\"").append(esc(s.settlementId))
              .append("\",\"civ\":\"").append(esc(s.civilizationId))
              .append("\",\"pop\":").append(s.population)
              .append(",\"guards\":").append(s.knownGuardsCount)
              .append(",\"structures\":").append(s.structures.all().size())
              .append(",\"decay\":").append(String.format(Locale.ROOT, "%.2f", s.decayScore))
              .append(",\"ruin\":").append(s.ruinState)
              .append('}');
            if (i + 1 < finals.size()) sb.append(',');
            sb.append('\n');
        }
        sb.append("  ]\n}\n");
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8);
    }

    private static void writeReplayJson(Path p, SimulationResult r) throws IOException {
        String json = "{\n"
            + "  \"scenarioId\": \"" + esc(r.config().scenarioId()) + "\",\n"
            + "  \"seed\": " + r.config().seed() + ",\n"
            + "  \"days\": " + r.config().days() + ",\n"
            + "  \"digest\": \"" + esc(r.deterministicDigest()) + "\"\n"
            + "}\n";
        Files.writeString(p, json, StandardCharsets.UTF_8);
    }

    private static void writeHtmlReport(Path p, SimulationResult r) throws IOException {
        List<DayMetricRow> rows = r.dailyMetrics();
        StringBuilder popSvg = buildPolylineSvg(rows, "Population", "#2e7d32", DayMetricRow::totalPopulation);
        StringBuilder foodSvg = buildPolylineSvg(rows, "Food Stock", "#ef6c00", DayMetricRow::totalFoodStock);
        StringBuilder structSvg = buildPolylineSvg(rows, "Structures", "#1565c0", DayMetricRow::totalStructures);
        StringBuilder html = new StringBuilder();
        html.append("<!doctype html><html><head><meta charset='utf-8'><title>Tribes Simulation Lab Report</title>");
        html.append("<style>body{font-family:system-ui,sans-serif;margin:24px;background:#111418;color:#e6edf3;}");
        html.append(".card{background:#1b2028;border:1px solid #2d333b;border-radius:8px;padding:16px;margin-bottom:16px;}");
        html.append(".grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(280px,1fr));gap:16px;}");
        html.append("table{border-collapse:collapse;width:100%;font-size:13px;}th,td{border:1px solid #2d333b;padding:6px 8px;text-align:left;}</style></head><body>");
        html.append("<h1>Tribes Living World - Simulation Lab Report</h1>");
        html.append("<div class='card'><b>Scenario:</b> ").append(esc(r.config().scenarioId()))
            .append(" | <b>Seed:</b> ").append(r.config().seed())
            .append(" | <b>Days:</b> ").append(r.config().days())
            .append(" | <b>Violations (Fatal/Err):</b> ").append(countFatalOrError(r.violations()))
            .append(" | <b>p95 Step (ms):</b> ").append(String.format(Locale.ROOT, "%.3f", r.p95StepMs()))
            .append(" | <b>Digest:</b> <code>").append(esc(r.deterministicDigest())).append("</code></div>");
        html.append("<div class='grid'><div class='card'>").append(popSvg).append("</div>")
            .append("<div class='card'>").append(foodSvg).append("</div>")
            .append("<div class='card'>").append(structSvg).append("</div></div>");
        html.append("<div class='card'><h3>Settlements Summary</h3><table><tr><th>Settlement</th><th>Civ</th><th>Pop</th><th>Guards</th><th>Structures</th><th>Decay</th><th>Ruined</th></tr>");
        @SuppressWarnings("unchecked")
        List<SettlementRecord> finals = (List<SettlementRecord>) r.summaryMap().getOrDefault("settlements", List.of());
        for (SettlementRecord s : finals) {
            html.append("<tr><td>").append(esc(s.settlementId)).append("</td><td>").append(esc(s.civilizationId))
                .append("</td><td>").append(s.population).append("</td><td>").append(s.knownGuardsCount)
                .append("</td><td>").append(s.structures.all().size())
                .append("</td><td>").append(String.format(Locale.ROOT, "%.1f", s.decayScore))
                .append("</td><td>").append(s.ruinState).append("</td></tr>");
        }
        html.append("</table></div></body></html>");
        Files.writeString(p, html.toString(), StandardCharsets.UTF_8);
    }

    private static StringBuilder buildPolylineSvg(
        List<DayMetricRow> rows,
        String title,
        String stroke,
        java.util.function.ToIntFunction<DayMetricRow> getter
    ) {
        StringBuilder sb = new StringBuilder();
        sb.append("<h4>").append(title).append("</h4><svg viewBox='0 0 300 90' width='100%' height='90'>");
        sb.append("<rect x='0' y='0' width='300' height='90' fill='#0d1117'/>");
        if (!rows.isEmpty()) {
            int maxV = 1;
            for (DayMetricRow r : rows) maxV = Math.max(maxV, getter.applyAsInt(r));
            StringBuilder pts = new StringBuilder();
            for (int i = 0; i < rows.size(); i++) {
                double x = rows.size() == 1 ? 150.0 : (i * 280.0) / (rows.size() - 1) + 10.0;
                double y = 80.0 - (getter.applyAsInt(rows.get(i)) * 68.0) / maxV;
                pts.append(String.format(Locale.ROOT, "%.1f,%.1f ", x, y));
            }
            sb.append("<polyline fill='none' stroke='").append(stroke).append("' stroke-width='2' points='").append(pts).append("'/>");
        }
        sb.append("</svg>");
        return sb;
    }

    public static void writeCsvRowsForSettlements(Path path, Collection<SettlementRecord> settlements) throws IOException {
        StringBuilder sb = new StringBuilder("settlementId,civilizationId,population,guards,structures,decayScore,ruinState\n");
        for (SettlementRecord s : settlements) {
            sb.append(esc(s.settlementId)).append(',').append(esc(s.civilizationId)).append(',')
              .append(s.population).append(',').append(s.knownGuardsCount).append(',')
              .append(s.structures.all().size()).append(',')
              .append(String.format(Locale.ROOT, "%.2f", s.decayScore)).append(',')
              .append(s.ruinState).append('\n');
        }
        Files.writeString(path, sb.toString(), StandardCharsets.UTF_8);
    }

    private static int extractJsonInt(String json, String key, int def) {
        int idx = json.indexOf(key);
        if (idx < 0) return def;
        int start = idx + key.length();
        while (start < json.length() && !Character.isDigit(json.charAt(start)) && json.charAt(start) != '-') start++;
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) end++;
        try { return Integer.parseInt(json.substring(start, end)); } catch (Exception ignored) { return def; }
    }

    private static double extractJsonDouble(String json, String key, double def) {
        int idx = json.indexOf(key);
        if (idx < 0) return def;
        int start = idx + key.length();
        while (start < json.length() && !Character.isDigit(json.charAt(start)) && json.charAt(start) != '-') start++;
        int end = start;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '.' || json.charAt(end) == '-')) end++;
        try { return Double.parseDouble(json.substring(start, end)); } catch (Exception ignored) { return def; }
    }

    private static String esc(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
