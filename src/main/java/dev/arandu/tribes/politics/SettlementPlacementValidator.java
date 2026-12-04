package dev.arandu.tribes.politics;

import dev.arandu.tribes.politics.TerritorialAnalyzer.CandidateEvaluation;
import java.util.ArrayList;
import java.util.List;

/**
 * Pre-build placement validator and Simulation Inspector diagnostic recorder.
 * Rejects candidates with excessive exposed foundations, blocked/inaccessible entrances,
 * overlapping bounds, or dry-land structures intruding on navigable water.
 */
public final class SettlementPlacementValidator {
    public record ValidationResult(boolean valid, String structureName, CandidateEvaluation evaluation,
                                   ArchitecturalCategory category, String reason) {
        public String formatDiagnostic() {
            if (valid) {
                return "Structure: " + structureName + " | ACCEPTED targetY=" + evaluation.targetFloorY()
                    + " exposedFoundation=" + evaluation.maxExposedFoundation()
                    + " cut=" + evaluation.cutVolume() + " fill=" + evaluation.fillVolume()
                    + " cost=" + String.format("%.1f", evaluation.placementCost());
            }
            return "Structure: " + structureName + "\n  Candidate rejected:\n"
                + "    exposedFoundationHeight: " + evaluation.maxExposedFoundation() + "\n"
                + "    maximumAllowed: " + category.maxExposedFoundation() + "\n"
                + "    maxCut: " + evaluation.maxCut() + " (limit " + category.maxCut() + ")\n"
                + "    entranceDeltaY: " + evaluation.entranceDeltaY() + "\n"
                + "    waterCells: " + evaluation.waterCellsInFootprint() + "\n"
                + "    reason: " + reason;
        }
    }

    public static final class InspectorLog {
        private final List<ValidationResult> entries = new ArrayList<>();

        public void record(ValidationResult result) {
            entries.add(result);
        }

        public List<ValidationResult> entries() {
            return List.copyOf(entries);
        }

        public long acceptedCount() {
            return entries.stream().filter(ValidationResult::valid).count();
        }

        public long rejectedCount() {
            return entries.stream().filter(r -> !r.valid()).count();
        }
    }

    private SettlementPlacementValidator() {}

    public static ValidationResult validate(String structureName, CandidateEvaluation eval,
                                            ArchitecturalCategory category, boolean overlapsExisting) {
        if (overlapsExisting) {
            return new ValidationResult(false, structureName, eval, category, "buildingOverlap");
        }
        if (!category.waterAllowed() && eval.waterCellsInFootprint() > 0) {
            return new ValidationResult(false, structureName, eval, category, "waterHydrologyConflict");
        }
        if (category == ArchitecturalCategory.COASTAL_DOCK && !eval.bordersNavigableWater()) {
            return new ValidationResult(false, structureName, eval, category, "portWithoutNavigableWater");
        }
        if (eval.maxExposedFoundation() > category.maxExposedFoundation()) {
            String reason = eval.entranceDeltaY() > 6
                ? "excessiveFoundationAndInvalidAccess"
                : "excessiveFoundationHeight";
            return new ValidationResult(false, structureName, eval, category, reason);
        }
        if (eval.maxCut() > category.maxCut()) {
            return new ValidationResult(false, structureName, eval, category, "excessiveTerrainCut");
        }
        if (eval.entranceDeltaY() > 8) {
            return new ValidationResult(false, structureName, eval, category, "inaccessibleEntranceSlope");
        }
        return new ValidationResult(true, structureName, eval, category, "ok");
    }
}
