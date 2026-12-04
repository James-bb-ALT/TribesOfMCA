package dev.arandu.tribes.landtravel;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent state for autonomous land/multimodal caravans (Sec 49-53).
 * Preserves origin, destination, cargo ledger, crew roles, state machine, progress,
 * recovery attempts, and accompanying player participants.
 */
public final class CaravanRecord {
    public enum CaravanKind {
        TRADE,
        LOGISTICS_SUPPLY,
        DIPLOMATIC,
        PIONEER_SETTLEMENT,
        COLLECTIVE_EXPEDITION,
        RELIEF_AID
    }

    public enum CaravanRole {
        CARAVAN_LEADER,
        TEAMSTER_DRIVER,
        OUTRIDER_SCOUT,
        CARAVAN_GUARD,
        MERCHANT_FACTOR,
        ANIMAL_HANDLER,
        CARTOGRAPHER_GUIDE
    }

    public enum CaravanState {
        PLANNING,
        RECRUITING,
        LOADING,
        DEPARTING,
        EN_ROUTE,
        AT_WAYPOINT,
        RESTING_CAMP,
        FORCED_DETOUR,
        UNDER_ATTACK,
        UNLOADING,
        RETURNING,
        COMPLETED,
        CANCELLED,
        STRANDED
    }

    public final UUID caravanId;
    public final String originSettlementId;
    public final String destSettlementId;
    public final String civilizationId;
    public final CaravanKind kind;
    public CaravanState state = CaravanState.PLANNING;
    public String transportProviderId = "pedestrian_porter";
    public LandRouteGraph.NavigabilityProfile profile = LandRouteGraph.NavigabilityProfile.PEDESTRIAN;

    public BlockPos currentPos;
    public int currentLegIndex = 0;
    public double legProgressFraction = 0.0;
    public double accumulatedProgress = 0.0;
    public int stuckTicks = 0;
    public int detourCount = 0;
    public long createdTick;
    public long lastProgressTick;
    public boolean cargoReservedAtOrigin = false;
    public boolean cargoDeliveredToDest = false;

    public final Map<String, Integer> outboundCargo = new LinkedHashMap<>();
    public final Map<String, Integer> returnCargo = new LinkedHashMap<>();
    public final Map<UUID, CaravanRole> crewRoles = new LinkedHashMap<>();
    public final Set<UUID> accompanyingPlayers = new LinkedHashSet<>();
    public final List<LandRouteGraph.RouteLeg> plannedLegs = new ArrayList<>();
    public final List<BlockPos> temporaryCampPositions = new ArrayList<>();

    public CaravanRecord(
        UUID caravanId,
        String originSettlementId,
        String destSettlementId,
        String civilizationId,
        CaravanKind kind,
        BlockPos startPos,
        long createdTick
    ) {
        this.caravanId = Objects.requireNonNull(caravanId);
        this.originSettlementId = Objects.requireNonNull(originSettlementId);
        this.destSettlementId = Objects.requireNonNull(destSettlementId);
        this.civilizationId = civilizationId != null ? civilizationId : "guarani";
        this.kind = Objects.requireNonNull(kind);
        this.currentPos = startPos != null ? startPos : BlockPos.ZERO;
        this.createdTick = createdTick;
        this.lastProgressTick = createdTick;
    }

    public boolean isTerminal() {
        return state == CaravanState.COMPLETED || state == CaravanState.CANCELLED || state == CaravanState.STRANDED;
    }

    public @Nullable LandRouteGraph.RouteLeg activeLeg() {
        if (currentLegIndex < 0 || currentLegIndex >= plannedLegs.size()) return null;
        return plannedLegs.get(currentLegIndex);
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putUUID("Id", caravanId);
        t.putString("Orig", originSettlementId);
        t.putString("Dest", destSettlementId);
        t.putString("Civ", civilizationId);
        t.putString("Kind", kind.name());
        t.putString("State", state.name());
        t.putString("Prov", transportProviderId);
        t.putString("Prof", profile.name());
        t.putLong("Pos", currentPos.asLong());
        t.putInt("LegIdx", currentLegIndex);
        t.putDouble("LegProg", legProgressFraction);
        t.putInt("Stuck", stuckTicks);
        t.putInt("Detour", detourCount);
        t.putLong("Created", createdTick);
        t.putLong("LastProg", lastProgressTick);
        t.putBoolean("ResOrig", cargoReservedAtOrigin);
        t.putBoolean("DelDest", cargoDeliveredToDest);

        CompoundTag outTag = new CompoundTag();
        outboundCargo.forEach(outTag::putInt);
        t.put("OutCargo", outTag);

        CompoundTag retTag = new CompoundTag();
        returnCargo.forEach(retTag::putInt);
        t.put("RetCargo", retTag);

        CompoundTag rolesTag = new CompoundTag();
        crewRoles.forEach((k, v) -> rolesTag.putString(k.toString(), v.name()));
        t.put("CrewRoles", rolesTag);

        ListTag legsTag = new ListTag();
        for (var l : plannedLegs) legsTag.add(l.save());
        t.put("Legs", legsTag);
        return t;
    }

    public static CaravanRecord load(CompoundTag t) {
        CaravanRecord r = new CaravanRecord(
            t.getUUID("Id"), t.getString("Orig"), t.getString("Dest"),
            t.getString("Civ"), CaravanKind.valueOf(t.getString("Kind")),
            BlockPos.of(t.getLong("Pos")), t.getLong("Created")
        );
        r.state = CaravanState.valueOf(t.getString("State"));
        r.transportProviderId = t.getString("Prov");
        r.profile = LandRouteGraph.NavigabilityProfile.valueOf(t.getString("Prof"));
        r.currentLegIndex = t.getInt("LegIdx");
        r.legProgressFraction = t.getDouble("LegProg");
        r.stuckTicks = t.getInt("Stuck");
        r.detourCount = t.getInt("Detour");
        r.lastProgressTick = t.getLong("LastProg");
        r.cargoReservedAtOrigin = t.getBoolean("ResOrig");
        r.cargoDeliveredToDest = t.getBoolean("DelDest");
        CompoundTag outTag = t.getCompound("OutCargo");
        for (String k : outTag.getAllKeys()) r.outboundCargo.put(k, outTag.getInt(k));
        CompoundTag retTag = t.getCompound("RetCargo");
        for (String k : retTag.getAllKeys()) r.returnCargo.put(k, retTag.getInt(k));
        CompoundTag rolesTag = t.getCompound("CrewRoles");
        for (String k : rolesTag.getAllKeys()) {
            try { r.crewRoles.put(UUID.fromString(k), CaravanRole.valueOf(rolesTag.getString(k))); } catch (Exception ignored) {}
        }
        ListTag legsTag = t.getList("Legs", Tag.TAG_COMPOUND);
        for (int i = 0; i < legsTag.size(); i++) r.plannedLegs.add(LandRouteGraph.RouteLeg.load(legsTag.getCompound(i)));
        return r;
    }
}
