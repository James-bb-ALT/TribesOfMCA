package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.IncidentType;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Coalesced collective incident memory, time-decaying vulnerability scoring,
 * and evidence-graded breach attribution (never attributing unknown intrusions as low walls blindly).
 */
public final class SettlementIncidentMemory {
    public static final int MAX_INCIDENTS = 128;
    public static final long COALESCENCE_WINDOW_TICKS = 200L; // Avoid recording every single monster tick as a separate attack

    public static final class DefenseIncident {
        public final UUID incidentId;
        public final String settlementId;
        public long lastGameTime;
        public final long firstGameTime;
        public final BlockPos position;
        public String wallSegmentId;
        public final String attackerType;
        public String observedBehavior;
        public IncidentType type;
        public int occurrenceCount;
        public double damageCaused;
        public boolean intrusionDetected;
        public int civilianCasualties;
        public int guardCasualties;
        public int structureDamageBlocks;
        public double evidenceConfidence;
        public String response;
        public String outcome;

        public DefenseIncident(
            UUID incidentId,
            String settlementId,
            long gameTime,
            BlockPos position,
            @Nullable String wallSegmentId,
            String attackerType,
            String observedBehavior,
            IncidentType type,
            double evidenceConfidence
        ) {
            this.incidentId = Objects.requireNonNull(incidentId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.firstGameTime = gameTime;
            this.lastGameTime = gameTime;
            this.position = position.immutable();
            this.wallSegmentId = wallSegmentId != null ? wallSegmentId : "";
            this.attackerType = attackerType != null ? attackerType : "unknown";
            this.observedBehavior = observedBehavior != null ? observedBehavior : "unknown";
            this.type = Objects.requireNonNull(type);
            this.occurrenceCount = 1;
            this.evidenceConfidence = Math.max(0.0, Math.min(1.0, evidenceConfidence));
            this.response = "pending";
            this.outcome = "active";
        }

        public double decayedWeight(long nowTick) {
            long age = Math.max(0L, nowTick - lastGameTime);
            // Half-life of ~4 Minecraft days (96000 ticks); old incidents decay so defense growth is never infinite
            double days = age / 24000.0;
            return Math.exp(-0.18 * days) * Math.max(0.25, evidenceConfidence);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("id", incidentId);
            t.putString("set", settlementId);
            t.putLong("ft", firstGameTime);
            t.putLong("lt", lastGameTime);
            t.putLong("pos", position.asLong());
            t.putString("seg", wallSegmentId);
            t.putString("att", attackerType);
            t.putString("beh", observedBehavior);
            t.putString("tp", type.name());
            t.putInt("cnt", occurrenceCount);
            t.putDouble("dmg", damageCaused);
            t.putBoolean("intr", intrusionDetected);
            t.putInt("ccas", civilianCasualties);
            t.putInt("gcas", guardCasualties);
            t.putInt("sdmg", structureDamageBlocks);
            t.putDouble("conf", evidenceConfidence);
            t.putString("resp", response);
            t.putString("out", outcome);
            return t;
        }

        public static DefenseIncident load(CompoundTag t) {
            DefenseIncident d = new DefenseIncident(
                t.getUUID("id"),
                t.getString("set"),
                t.getLong("lt"),
                BlockPos.of(t.getLong("pos")),
                t.getString("seg"),
                t.getString("att"),
                t.getString("beh"),
                IncidentType.valueOf(t.getString("tp")),
                t.getDouble("conf")
            );
            d.occurrenceCount = Math.max(1, t.getInt("cnt"));
            d.damageCaused = t.getDouble("dmg");
            d.intrusionDetected = t.getBoolean("intr");
            d.civilianCasualties = t.getInt("ccas");
            d.guardCasualties = t.getInt("gcas");
            d.structureDamageBlocks = t.getInt("sdmg");
            d.response = t.getString("resp");
            d.outcome = t.getString("out");
            return d;
        }
    }

    private final List<DefenseIncident> incidents = new ArrayList<>();

    public DefenseIncident recordOrCoalesce(
        String settlementId,
        long nowTick,
        BlockPos pos,
        @Nullable String wallSegmentId,
        String attackerType,
        String observedBehavior,
        IncidentType type,
        double evidenceConfidence,
        double damageCaused,
        boolean intrusionDetected,
        int civilianCasualties,
        int guardCasualties,
        int structureDamageBlocks
    ) {
        String seg = wallSegmentId != null ? wallSegmentId : "";
        for (int i = incidents.size() - 1; i >= 0; i--) {
            DefenseIncident existing = incidents.get(i);
            if (Math.abs(nowTick - existing.lastGameTime) <= COALESCENCE_WINDOW_TICKS
                && existing.type == type
                && existing.wallSegmentId.equals(seg)
                && existing.position.distSqr(pos) <= 18.0 * 18.0) {
                existing.lastGameTime = nowTick;
                existing.occurrenceCount++;
                existing.damageCaused += Math.max(0.0, damageCaused);
                existing.intrusionDetected |= intrusionDetected;
                existing.civilianCasualties += Math.max(0, civilianCasualties);
                existing.guardCasualties += Math.max(0, guardCasualties);
                existing.structureDamageBlocks += Math.max(0, structureDamageBlocks);
                existing.evidenceConfidence = Math.max(existing.evidenceConfidence, evidenceConfidence);
                return existing;
            }
        }
        DefenseIncident created = new DefenseIncident(
            UUID.randomUUID(), settlementId, nowTick, pos, seg, attackerType, observedBehavior, type, evidenceConfidence
        );
        created.damageCaused = Math.max(0.0, damageCaused);
        created.intrusionDetected = intrusionDetected;
        created.civilianCasualties = Math.max(0, civilianCasualties);
        created.guardCasualties = Math.max(0, guardCasualties);
        created.structureDamageBlocks = Math.max(0, structureDamageBlocks);
        incidents.add(created);
        while (incidents.size() > MAX_INCIDENTS) {
            incidents.remove(0);
        }
        return created;
    }

    public int countRecentByType(IncidentType type, long nowTick, long windowTicks) {
        int c = 0;
        for (DefenseIncident d : incidents) {
            if (d.type == type && nowTick - d.lastGameTime <= windowTicks) c++;
        }
        return c;
    }

    public int countRecentOnSegment(String segmentId, @Nullable IncidentType type, long nowTick, long windowTicks) {
        if (segmentId == null || segmentId.isEmpty()) return 0;
        int c = 0;
        for (DefenseIncident d : incidents) {
            if (segmentId.equals(d.wallSegmentId) && (type == null || d.type == type)
                && nowTick - d.lastGameTime <= windowTicks) {
                c++;
            }
        }
        return c;
    }

    public double sectorVulnerabilityScore(String segmentId, long nowTick) {
        if (segmentId == null || segmentId.isEmpty()) return 0.0;
        double sum = 0.0;
        for (DefenseIncident d : incidents) {
            if (!segmentId.equals(d.wallSegmentId)) continue;
            double base = 1.0 + d.structureDamageBlocks * 0.15 + d.guardCasualties * 0.8 + d.civilianCasualties * 1.1;
            sum += base * d.decayedWeight(nowTick);
        }
        return Math.min(10.0, sum);
    }

    public double settlementThreatPressure(long nowTick) {
        double sum = 0.0;
        for (DefenseIncident d : incidents) {
            sum += (0.4 + d.civilianCasualties * 0.5 + d.guardCasualties * 0.4 + (d.intrusionDetected ? 0.5 : 0.0))
                * d.decayedWeight(nowTick);
        }
        return Math.min(1.0, sum / 5.0);
    }

    public boolean hadRepeatedClimbOrOvertopOnSegment(String segmentId, long nowTick, long windowTicks) {
        int climb = countRecentOnSegment(segmentId, IncidentType.WALL_CLIMBED, nowTick, windowTicks);
        int over = countRecentOnSegment(segmentId, IncidentType.WALL_OVERTOPPED, nowTick, windowTicks);
        // Only count confirmed climb/overtop with evidence confidence >= 0.60
        if (climb + over < 3) return false;
        int confident = 0;
        for (DefenseIncident d : incidents) {
            if (segmentId.equals(d.wallSegmentId)
                && (d.type == IncidentType.WALL_CLIMBED || d.type == IncidentType.WALL_OVERTOPPED)
                && d.evidenceConfidence >= 0.60
                && nowTick - d.lastGameTime <= windowTicks) {
                confident++;
            }
        }
        return confident >= 3;
    }

    public List<DefenseIncident> all() {
        return Collections.unmodifiableList(incidents);
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (DefenseIncident d : incidents) list.add(d.save());
        t.put("inc", list);
        return t;
    }

    public void load(CompoundTag t) {
        incidents.clear();
        if (t == null) return;
        ListTag list = t.getList("inc", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            incidents.add(DefenseIncident.load(list.getCompound(i)));
        }
    }
}
