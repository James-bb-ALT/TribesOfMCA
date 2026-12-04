package dev.arandu.tribes.inspector;

import dev.arandu.tribes.living.SettlementEnums;
import dev.arandu.tribes.living.SettlementRecord;
import net.minecraft.core.BlockPos;

import java.util.*;

/**
 * Administrative spatial snapshot modeling map layers for the Simulation Inspector:
 * territories, perimeters, trade corridors, roads, bridges, POIs, ruins, frontiers, defense, and LODs.
 */
public final class SpatialOverlaySnapshot {
    public enum Layer {
        TERRITORY_AND_PERIMETER,
        TRADE_CORRIDORS,
        DISCOVERED_TRAILS,
        PLANNED_ROADS,
        BUILT_ROADS_AND_BRIDGES,
        POIS_AND_RESERVES,
        HISTORICAL_RUINS,
        UNKNOWN_FRONTIER,
        DEFENSE_COVERAGE,
        ACTIVE_LOD
    }

    public record OverlayFeature(
        Layer layer,
        String id,
        String label,
        BlockPos from,
        BlockPos to,
        int radius,
        String metadata
    ) {}

    public final long capturedTick;
    public final List<OverlayFeature> features = new ArrayList<>();

    public SpatialOverlaySnapshot(long capturedTick) {
        this.capturedTick = capturedTick;
    }

    public void add(Layer layer, String id, String label, BlockPos from, BlockPos to, int radius, String metadata) {
        features.add(new OverlayFeature(
            layer, id, label,
            from != null ? from : BlockPos.ZERO,
            to != null ? to : (from != null ? from : BlockPos.ZERO),
            Math.max(0, radius),
            metadata != null ? metadata : ""
        ));
    }

    public List<OverlayFeature> byLayer(Layer layer) {
        List<OverlayFeature> out = new ArrayList<>();
        for (OverlayFeature f : features) {
            if (f.layer() == layer) out.add(f);
        }
        return out;
    }

    public static SpatialOverlaySnapshot captureSettlements(
        Collection<SettlementRecord> settlements,
        long nowTick
    ) {
        SpatialOverlaySnapshot snap = new SpatialOverlaySnapshot(nowTick);
        for (SettlementRecord s : settlements) {
            snap.add(
                s.ruinState ? Layer.HISTORICAL_RUINS : Layer.TERRITORY_AND_PERIMETER,
                s.settlementId,
                s.civilizationId + " pop=" + s.population + " lvl=" + s.developmentLevel,
                s.centerPos,
                s.centerPos,
                s.administrativeRadius,
                "decay=" + String.format(Locale.ROOT, "%.1f", s.decayScore)
            );
            SettlementEnums.SimulationLod lod = s.lastSimulatedTick == nowTick
                ? SettlementEnums.SimulationLod.LOD_0_PHYSICAL_FULL
                : SettlementEnums.SimulationLod.LOD_2_STRATEGIC_UNLOADED;
            snap.add(
                Layer.ACTIVE_LOD,
                "lod:" + s.settlementId,
                lod.name(),
                s.centerPos,
                s.centerPos,
                s.administrativeRadius,
                "security=" + String.format(Locale.ROOT, "%.2f", s.securityIndex)
            );
            for (var wt : s.watchtowers.values()) {
                snap.add(
                    Layer.DEFENSE_COVERAGE,
                    wt.towerId(),
                    wt.kind().name() + (wt.built() ? "(built)" : "(planned)"),
                    wt.pos(),
                    wt.pos(),
                    (int) Math.round(wt.observationRadius()),
                    "guard=" + (wt.assignedGuardId() != null)
                );
            }
            for (int i = 1; i < s.roadNodes.size(); i++) {
                snap.add(
                    Layer.BUILT_ROADS_AND_BRIDGES,
                    s.settlementId + "_road_" + i,
                    "local_road_segment",
                    s.roadNodes.get(i - 1),
                    s.roadNodes.get(i),
                    2,
                    "internal"
                );
            }
        }
        return snap;
    }
}
