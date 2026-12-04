package dev.arandu.culturalships.ai.model;

import java.util.Random;
import java.util.UUID;

/**
 * Procedurally seeded per-captain traits that shape preference and tactical choices
 * independently of cultural identity. All values are normalized in [0.0, 1.0].
 */
public record CaptainPersonality(
    double prudence,
    double courage,
    double ambition,
    double experience,
    double mercantileInterest,
    double curiosity,
    double discipline,
    double loyalty,
    double riskTolerance
) {
    public static CaptainPersonality seeded(UUID npcId) {
        long seed = npcId != null ? (npcId.getMostSignificantBits() ^ npcId.getLeastSignificantBits()) : 1337L;
        Random rng = new Random(seed);
        return new CaptainPersonality(
            0.15 + rng.nextDouble() * 0.80,
            0.15 + rng.nextDouble() * 0.80,
            0.15 + rng.nextDouble() * 0.80,
            0.10 + rng.nextDouble() * 0.85,
            0.15 + rng.nextDouble() * 0.80,
            0.15 + rng.nextDouble() * 0.80,
            0.20 + rng.nextDouble() * 0.75,
            0.25 + rng.nextDouble() * 0.70,
            0.10 + rng.nextDouble() * 0.85
        );
    }

    public double routeRiskMultiplier() {
        return 1.35 - 0.65 * this.riskTolerance + 0.55 * this.prudence;
    }

    public double retreatHealthRatio() {
        // Cautious captains disengage sooner (~45% damage); bold ones push further (~20%).
        return Math.max(0.18, Math.min(0.65, 0.25 + 0.40 * this.prudence - 0.22 * this.courage));
    }
}
