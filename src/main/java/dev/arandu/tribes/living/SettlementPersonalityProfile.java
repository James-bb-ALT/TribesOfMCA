package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.DefenseDoctrine;
import net.minecraft.nbt.CompoundTag;

import java.util.Locale;
import java.util.SplittableRandom;

/**
 * Collective settlement personality traits + cultural doctrine baselines.
 * Influences strategic weights while allowing authentic intra-cultural variation
 * and adaptation over time (e.g. an agrarian Guarani settlement hardening after repeated raids).
 */
public final class SettlementPersonalityProfile {
    private double defensiveAggression;
    private double prudence;
    private double expansionism;
    private double commercialInterest;
    private double economicDevelopment;
    private double environmentalPreservation;
    private double discipline;
    private double cooperation;
    private double riskTolerance;
    private double militarization;
    private double religiousPriority;
    private double communityPriority;

    public SettlementPersonalityProfile(
        double defensiveAggression,
        double prudence,
        double expansionism,
        double commercialInterest,
        double economicDevelopment,
        double environmentalPreservation,
        double discipline,
        double cooperation,
        double riskTolerance,
        double militarization,
        double religiousPriority,
        double communityPriority
    ) {
        this.defensiveAggression = clamp(defensiveAggression);
        this.prudence = clamp(prudence);
        this.expansionism = clamp(expansionism);
        this.commercialInterest = clamp(commercialInterest);
        this.economicDevelopment = clamp(economicDevelopment);
        this.environmentalPreservation = clamp(environmentalPreservation);
        this.discipline = clamp(discipline);
        this.cooperation = clamp(cooperation);
        this.riskTolerance = clamp(riskTolerance);
        this.militarization = clamp(militarization);
        this.religiousPriority = clamp(religiousPriority);
        this.communityPriority = clamp(communityPriority);
    }

    public static SettlementPersonalityProfile seededForCulture(String cultureId, String archetype, long seed) {
        String c = normalizeCulture(cultureId);
        SettlementPersonalityProfile base = switch (c) {
            case "guarani" -> new SettlementPersonalityProfile(
                0.35, 0.72, 0.42, 0.48, 0.58, 0.92, 0.56, 0.86, 0.34, 0.30, 0.78, 0.88
            );
            case "haudenosaunee" -> new SettlementPersonalityProfile(
                0.55, 0.66, 0.52, 0.60, 0.65, 0.78, 0.74, 0.84, 0.45, 0.54, 0.62, 0.84
            );
            case "hausa" -> new SettlementPersonalityProfile(
                0.56, 0.68, 0.62, 0.90, 0.86, 0.52, 0.76, 0.70, 0.50, 0.56, 0.66, 0.68
            );
            case "maya" -> new SettlementPersonalityProfile(
                0.52, 0.62, 0.66, 0.76, 0.78, 0.60, 0.74, 0.72, 0.48, 0.54, 0.88, 0.74
            );
            case "nordic" -> new SettlementPersonalityProfile(
                0.68, 0.54, 0.68, 0.66, 0.68, 0.55, 0.72, 0.74, 0.68, 0.70, 0.46, 0.70
            );
            case "pirates" -> new SettlementPersonalityProfile(
                0.64, 0.42, 0.60, 0.82, 0.64, 0.35, 0.48, 0.54, 0.82, 0.72, 0.22, 0.52
            );
            default -> new SettlementPersonalityProfile(
                0.50, 0.60, 0.50, 0.60, 0.60, 0.65, 0.60, 0.70, 0.50, 0.50, 0.50, 0.70
            );
        };

        // Authentic settlement-by-settlement variation around cultural baseline (e.g. farming Nordic vs fortified hub)
        SplittableRandom rng = new SplittableRandom(seed ^ c.hashCode() * 31L);
        double farmTilt = archetype != null && archetype.contains("agricultural") ? 0.12 : 0.0;
        double portTilt = archetype != null && (archetype.contains("port") || archetype.contains("commercial")) ? 0.14 : 0.0;
        double fortTilt = archetype != null && (archetype.contains("fort") || archetype.contains("city")) ? 0.15 : 0.0;

        return new SettlementPersonalityProfile(
            base.defensiveAggression + jitter(rng, 0.12) + fortTilt * 0.5 - farmTilt * 0.4,
            base.prudence + jitter(rng, 0.10) + farmTilt * 0.5,
            base.expansionism + jitter(rng, 0.14),
            base.commercialInterest + jitter(rng, 0.12) + portTilt,
            base.economicDevelopment + jitter(rng, 0.12) + portTilt * 0.5,
            base.environmentalPreservation + jitter(rng, 0.10) + farmTilt * 0.4,
            base.discipline + jitter(rng, 0.10) + fortTilt * 0.4,
            base.cooperation + jitter(rng, 0.10),
            base.riskTolerance + jitter(rng, 0.12) - farmTilt * 0.5,
            base.militarization + jitter(rng, 0.12) + fortTilt - farmTilt * 0.6,
            base.religiousPriority + jitter(rng, 0.10),
            base.communityPriority + jitter(rng, 0.10)
        );
    }

    public static DefenseDoctrine defaultDoctrineFor(String cultureId, String archetype, SettlementPersonalityProfile p) {
        String c = normalizeCulture(cultureId);
        if (archetype != null && (archetype.contains("port") || archetype.contains("cove"))
            && ("pirates".equals(c) || "nordic".equals(c))) {
            return p.commercialInterest() > 0.78 ? DefenseDoctrine.PROTECTIVE : DefenseDoctrine.MARITIME_DEFENSE;
        }
        if (p.militarization() >= 0.74) return DefenseDoctrine.MILITARIZED;
        if (p.discipline() >= 0.72 && p.prudence() >= 0.64 && archetype != null && (archetype.contains("fort") || archetype.contains("city"))) {
            return DefenseDoctrine.FORTIFIED;
        }
        if ("guarani".equals(c) && p.militarization() < 0.48) {
            return p.prudence() >= 0.78 ? DefenseDoctrine.AVOIDANT : DefenseDoctrine.PROTECTIVE;
        }
        if (p.prudence() >= 0.72 || p.communityPriority() >= 0.78) {
            return DefenseDoctrine.PROTECTIVE;
        }
        return DefenseDoctrine.BALANCED;
    }

    public void adaptAfterAttackWave(boolean wallBreached, int casualties) {
        double boost = wallBreached ? 0.08 : 0.04;
        boost += Math.min(0.10, casualties * 0.025);
        this.defensiveAggression = clamp(this.defensiveAggression + boost);
        this.militarization = clamp(this.militarization + boost * 0.85);
        this.prudence = clamp(this.prudence + boost * 0.40);
        this.discipline = clamp(this.discipline + boost * 0.35);
    }

    public void relaxDuringPeacePeriod(double factor) {
        double d = Math.max(0.0, Math.min(0.05, factor));
        this.militarization = clamp(this.militarization - d);
        this.defensiveAggression = clamp(this.defensiveAggression - d * 0.6);
    }

    public double defensiveAggression() { return defensiveAggression; }
    public double prudence() { return prudence; }
    public double expansionism() { return expansionism; }
    public double commercialInterest() { return commercialInterest; }
    public double economicDevelopment() { return economicDevelopment; }
    public double environmentalPreservation() { return environmentalPreservation; }
    public double discipline() { return discipline; }
    public double cooperation() { return cooperation; }
    public double riskTolerance() { return riskTolerance; }
    public double militarization() { return militarization; }
    public double religiousPriority() { return religiousPriority; }
    public double communityPriority() { return communityPriority; }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putDouble("defAggr", defensiveAggression);
        t.putDouble("prudence", prudence);
        t.putDouble("expans", expansionism);
        t.putDouble("commInt", commercialInterest);
        t.putDouble("econDev", economicDevelopment);
        t.putDouble("envPres", environmentalPreservation);
        t.putDouble("discip", discipline);
        t.putDouble("coop", cooperation);
        t.putDouble("riskTol", riskTolerance);
        t.putDouble("milit", militarization);
        t.putDouble("relig", religiousPriority);
        t.putDouble("commPrio", communityPriority);
        return t;
    }

    public static SettlementPersonalityProfile load(CompoundTag t) {
        return new SettlementPersonalityProfile(
            t.getDouble("defAggr"),
            t.getDouble("prudence"),
            t.getDouble("expans"),
            t.getDouble("commInt"),
            t.getDouble("econDev"),
            t.getDouble("envPres"),
            t.getDouble("discip"),
            t.getDouble("coop"),
            t.getDouble("riskTol"),
            t.getDouble("milit"),
            t.getDouble("relig"),
            t.getDouble("commPrio")
        );
    }

    public static String normalizeCulture(String raw) {
        if (raw == null || raw.isBlank()) return "guarani";
        String clean = raw.trim().toLowerCase(Locale.ROOT);
        int colon = clean.indexOf(':');
        if (colon >= 0) clean = clean.substring(colon + 1);
        if ("pirate".equals(clean)) return "pirates";
        return clean;
    }

    private static double jitter(SplittableRandom rng, double span) {
        return (rng.nextDouble() * 2.0 - 1.0) * span;
    }

    private static double clamp(double v) {
        return Math.max(0.05, Math.min(0.98, v));
    }
}
