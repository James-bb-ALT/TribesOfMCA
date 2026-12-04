package dev.arandu.tribes.cartography;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.Objects;
import java.util.UUID;

/**
 * Geographic obstacle, crossing opportunity, or natural resource reserve recorded by itinerant cartographers.
 */
public final class SurveyedObstacle {
    public enum ObstacleKind {
        WIDE_RIVER,
        SHALLOW_FORD,
        STEEP_ESCARPMENT,
        DENSE_FOREST,
        SWAMP_BASIN,
        LAVA_HAZARD,
        RUINED_OUTPOST,
        NATURAL_BRIDGE_SITE,
        FORESTRY_SITE,
        QUARRY_SITE
    }

    public final UUID surveyId;
    public final ObstacleKind kind;
    public final BlockPos position;
    public final int spanBlocks;
    public final String discoveredBySettlementId;
    public final long discoveredTick;
    public boolean resolvedByInfrastructure = false;

    public SurveyedObstacle(
        UUID surveyId,
        ObstacleKind kind,
        BlockPos position,
        int spanBlocks,
        String discoveredBySettlementId,
        long discoveredTick
    ) {
        this.surveyId = Objects.requireNonNull(surveyId);
        this.kind = Objects.requireNonNull(kind);
        this.position = position != null ? position : BlockPos.ZERO;
        this.spanBlocks = Math.max(1, spanBlocks);
        this.discoveredBySettlementId = discoveredBySettlementId != null ? discoveredBySettlementId : "";
        this.discoveredTick = discoveredTick;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("Id", surveyId);
        t.putString("Kind", kind.name());
        t.putLong("Pos", position.asLong());
        t.putInt("Span", spanBlocks);
        t.putString("Set", discoveredBySettlementId);
        t.putLong("Tick", discoveredTick);
        t.putBoolean("Res", resolvedByInfrastructure);
        return t;
    }

    public static SurveyedObstacle load(CompoundTag t) {
        SurveyedObstacle s = new SurveyedObstacle(
            t.getUUID("Id"), ObstacleKind.valueOf(t.getString("Kind")),
            BlockPos.of(t.getLong("Pos")), t.getInt("Span"),
            t.getString("Set"), t.getLong("Tick")
        );
        s.resolvedByInfrastructure = t.getBoolean("Res");
        return s;
    }
}
