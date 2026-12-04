package dev.arandu.tribes.migration;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Transactional population migration record preserving individual & family MCA identities,
 * origin heritage, and strict population accounting across origin -> transit -> destination.
 */
public final class MigrationRecord {
    public enum MigrationType {
        INDIVIDUAL,
        FAMILY,
        CRAFT_ARTISAN,
        EXODUS_GROUP,
        REFOUNDATION_GROUP
    }

    public enum MigrationState {
        RESIDENT,
        MIGRATION_APPROVED,
        DEPARTING,
        IN_TRANSIT,
        TEMPORARY_REFUGE,
        PENDING_INTEGRATION,
        RESIDENT_AT_DESTINATION,
        ABORTED_ROLLBACK
    }

    public final UUID migrationId;
    public final MigrationType type;
    public MigrationState state = MigrationState.MIGRATION_APPROVED;
    public final String originSettlementId;
    public final String destinationSettlementId;
    public final String originCultureId;
    public final String reason;
    public final List<UUID> memberNpcIds = new ArrayList<>();
    public final Map<UUID, String> memberFamilyGroupIds = new LinkedHashMap<>();
    public BlockPos currentPos;
    public BlockPos destinationPos;
    public double progressFraction = 0.0;
    public boolean deductedFromOrigin = false;
    public boolean addedToDestination = false;
    public final long createdTick;
    public long lastUpdatedTick;

    public MigrationRecord(
        UUID migrationId,
        MigrationType type,
        String originSettlementId,
        String destinationSettlementId,
        String originCultureId,
        String reason,
        BlockPos startPos,
        BlockPos destinationPos,
        long createdTick
    ) {
        this.migrationId = Objects.requireNonNull(migrationId);
        this.type = Objects.requireNonNull(type);
        this.originSettlementId = Objects.requireNonNull(originSettlementId);
        this.destinationSettlementId = Objects.requireNonNull(destinationSettlementId);
        this.originCultureId = originCultureId != null ? originCultureId : "guarani";
        this.reason = reason != null ? reason : "opportunity";
        this.currentPos = startPos != null ? startPos : BlockPos.ZERO;
        this.destinationPos = destinationPos != null ? destinationPos : BlockPos.ZERO;
        this.createdTick = createdTick;
        this.lastUpdatedTick = createdTick;
    }

    public int groupSize() {
        return Math.max(1, memberNpcIds.size());
    }

    public boolean isTerminal() {
        return state == MigrationState.RESIDENT_AT_DESTINATION || state == MigrationState.ABORTED_ROLLBACK;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("Id", migrationId);
        t.putString("Type", type.name());
        t.putString("State", state.name());
        t.putString("Orig", originSettlementId);
        t.putString("Dest", destinationSettlementId);
        t.putString("Civ", originCultureId);
        t.putString("Reason", reason);
        t.putLong("Pos", currentPos.asLong());
        t.putLong("DPos", destinationPos.asLong());
        t.putDouble("Prog", progressFraction);
        t.putBoolean("Ded", deductedFromOrigin);
        t.putBoolean("Add", addedToDestination);
        t.putLong("CTick", createdTick);
        t.putLong("UTick", lastUpdatedTick);
        ListTag mList = new ListTag();
        for (UUID u : memberNpcIds) mList.add(StringTag.valueOf(u.toString()));
        t.put("Members", mList);
        return t;
    }

    public static @Nullable MigrationRecord load(CompoundTag t) {
        if (t == null || !t.hasUUID("Id")) return null;
        MigrationRecord r = new MigrationRecord(
            t.getUUID("Id"),
            MigrationType.valueOf(t.getString("Type")),
            t.getString("Orig"),
            t.getString("Dest"),
            t.getString("Civ"),
            t.getString("Reason"),
            BlockPos.of(t.getLong("Pos")),
            BlockPos.of(t.getLong("DPos")),
            t.getLong("CTick")
        );
        r.state = MigrationState.valueOf(t.getString("State"));
        r.progressFraction = t.getDouble("Prog");
        r.deductedFromOrigin = t.getBoolean("Ded");
        r.addedToDestination = t.getBoolean("Add");
        r.lastUpdatedTick = t.getLong("UTick");
        ListTag mList = t.getList("Members", Tag.TAG_STRING);
        for (int i = 0; i < mList.size(); i++) {
            try { r.memberNpcIds.add(UUID.fromString(mList.getString(i))); } catch (Exception ignored) {}
        }
        return r;
    }
}
