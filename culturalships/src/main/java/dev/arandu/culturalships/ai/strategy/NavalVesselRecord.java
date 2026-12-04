package dev.arandu.culturalships.ai.strategy;

import dev.arandu.culturalships.ai.model.CargoManifest;
import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavalShipState;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.phys.Vec3;

import java.util.*;

/**
 * Full persistent vessel state required for both active loaded vessels (Level 0/1)
 * and abstract unloaded vessels (Level 2). Never duplicated across levels.
 */
public final class NavalVesselRecord {
    private final UUID shipId;
    private String shipTypeId;
    private String civilizationId;
    private String factionId;
    private String homeSettlementId;
    private UUID captainId;
    private final Map<UUID, CrewRole> crewIds = new LinkedHashMap<>();
    private UUID currentMissionId;
    private NavalMissionType missionType;
    private String targetSettlementId = "";
    private BlockPos currentDestination;
    private CargoManifest cargoManifest = new CargoManifest();
    private double shipCondition = 1.0;
    private NavalShipState operationalStatus = NavalShipState.IDLE;
    private String reservedBerthId = "";
    private UUID escortedShipId;
    private UUID fleetId;
    private UUID encounterTargetShipId;
    private boolean piracyAggressor;

    // 3-tier LOD state (0 = full physics, 1 = throttled loaded, 2 = unloaded abstract)
    private int simulationLevel;
    private double logicalX;
    private double logicalY;
    private double logicalZ;
    private float logicalYaw;
    private double progressFraction;
    private double totalRouteBlocks;
    private final List<Vec3> plannedRoute = new ArrayList<>();
    private final List<Vec3> returnRoute = new ArrayList<>();
    private long stateEnteredTick;
    private long lastActionTick;
    private long fishingTicksAccumulated;
    private int missionFailures;
    private String delegatedOrder = "";
    private @org.jetbrains.annotations.Nullable BlockPos delegatedTargetPos;
    private String lastDiscoverySummary = "";

    public NavalVesselRecord(
        UUID shipId,
        String shipTypeId,
        String civilizationId,
        String factionId,
        String homeSettlementId,
        double x,
        double y,
        double z
    ) {
        this.shipId = Objects.requireNonNull(shipId);
        this.shipTypeId = shipTypeId;
        this.civilizationId = CulturalNavalProfile.normalizeCultureKey(civilizationId);
        this.factionId = factionId != null ? factionId : this.civilizationId;
        this.homeSettlementId = homeSettlementId != null ? homeSettlementId : "";
        this.logicalX = x;
        this.logicalY = y;
        this.logicalZ = z;
    }

    public UUID shipId() {
        return this.shipId;
    }

    public String shipTypeId() {
        return this.shipTypeId;
    }

    public void setShipTypeId(String shipTypeId) {
        this.shipTypeId = shipTypeId;
    }

    public String civilizationId() {
        return this.civilizationId;
    }

    public void setCivilizationId(String civilizationId) {
        this.civilizationId = CulturalNavalProfile.normalizeCultureKey(civilizationId);
    }

    public String factionId() {
        return this.factionId;
    }

    public void setFactionId(String factionId) {
        this.factionId = factionId;
    }

    public String homeSettlementId() {
        return this.homeSettlementId;
    }

    public void setHomeSettlementId(String homeSettlementId) {
        this.homeSettlementId = homeSettlementId;
    }

    public UUID captainId() {
        return this.captainId;
    }

    public void setCaptainId(UUID captainId) {
        this.captainId = captainId;
        if (captainId != null) {
            this.crewIds.put(captainId, CrewRole.CAPTAIN);
        }
    }

    public Map<UUID, CrewRole> crewIds() {
        return Collections.unmodifiableMap(this.crewIds);
    }

    public void assignCrewMember(UUID npcId, CrewRole role) {
        if (npcId != null && role != null) {
            this.crewIds.put(npcId, role);
            if (role == CrewRole.CAPTAIN) {
                this.captainId = npcId;
            }
        }
    }

    public void removeCrewMember(UUID npcId) {
        if (npcId != null) {
            this.crewIds.remove(npcId);
            if (npcId.equals(this.captainId)) {
                this.captainId = null;
            }
        }
    }

    public void clearCrew() {
        this.crewIds.clear();
        this.captainId = null;
    }

    public UUID currentMissionId() {
        return this.currentMissionId;
    }

    public void setCurrentMissionId(UUID currentMissionId) {
        this.currentMissionId = currentMissionId;
    }

    public NavalMissionType missionType() {
        return this.missionType;
    }

    public void setMissionType(NavalMissionType missionType) {
        this.missionType = missionType;
    }

    public String targetSettlementId() {
        return this.targetSettlementId;
    }

    public void setTargetSettlementId(String targetSettlementId) {
        this.targetSettlementId = targetSettlementId != null ? targetSettlementId : "";
    }

    public BlockPos currentDestination() {
        return this.currentDestination;
    }

    public void setCurrentDestination(BlockPos currentDestination) {
        this.currentDestination = currentDestination != null ? currentDestination.immutable() : null;
    }

    public CargoManifest cargoManifest() {
        return this.cargoManifest;
    }

    public double shipCondition() {
        return this.shipCondition;
    }

    public void setShipCondition(double condition) {
        this.shipCondition = Math.max(0.0, Math.min(1.0, condition));
    }

    public NavalShipState operationalStatus() {
        return this.operationalStatus;
    }

    public void transitionState(NavalShipState next, long nowTick) {
        this.operationalStatus = next;
        this.stateEnteredTick = nowTick;
        this.lastActionTick = nowTick;
    }

    public long ticksInCurrentState(long nowTick) {
        return Math.max(0L, nowTick - this.stateEnteredTick);
    }

    public String reservedBerthId() {
        return this.reservedBerthId;
    }

    public void setReservedBerthId(String berthId) {
        this.reservedBerthId = berthId != null ? berthId : "";
    }

    public UUID escortedShipId() {
        return this.escortedShipId;
    }

    public void setEscortedShipId(UUID escortedShipId) {
        this.escortedShipId = escortedShipId;
    }

    public UUID fleetId() {
        return this.fleetId;
    }

    public void setFleetId(UUID fleetId) {
        this.fleetId = fleetId;
    }

    public UUID encounterTargetShipId() {
        return this.encounterTargetShipId;
    }

    public void setEncounterTargetShipId(UUID encounterTargetShipId) {
        this.encounterTargetShipId = encounterTargetShipId;
    }

    public boolean isPiracyAggressor() {
        return this.piracyAggressor;
    }

    public void setPiracyAggressor(boolean piracyAggressor) {
        this.piracyAggressor = piracyAggressor;
    }

    public int simulationLevel() {
        return this.simulationLevel;
    }

    public void setSimulationLevel(int level) {
        this.simulationLevel = Math.max(0, Math.min(2, level));
    }

    public double logicalX() {
        return this.logicalX;
    }

    public double logicalY() {
        return this.logicalY;
    }

    public double logicalZ() {
        return this.logicalZ;
    }

    public float logicalYaw() {
        return this.logicalYaw;
    }

    public void setLogicalPose(double x, double y, double z, float yaw) {
        this.logicalX = x;
        this.logicalY = y;
        this.logicalZ = z;
        this.logicalYaw = yaw;
    }

    public double progressFraction() {
        return this.progressFraction;
    }

    public void setProgressFraction(double progressFraction) {
        this.progressFraction = Math.max(0.0, Math.min(1.0, progressFraction));
    }

    public double totalRouteBlocks() {
        return this.totalRouteBlocks;
    }

    public void setTotalRouteBlocks(double totalRouteBlocks) {
        this.totalRouteBlocks = Math.max(0.0, totalRouteBlocks);
    }

    public List<Vec3> plannedRoute() {
        return this.plannedRoute;
    }

    public List<Vec3> returnRoute() {
        return this.returnRoute;
    }

    public long stateEnteredTick() {
        return this.stateEnteredTick;
    }

    public long lastActionTick() {
        return this.lastActionTick;
    }

    public void setLastActionTick(long tick) {
        this.lastActionTick = tick;
    }

    public long fishingTicksAccumulated() {
        return this.fishingTicksAccumulated;
    }

    public void addFishingTicks(long delta) {
        this.fishingTicksAccumulated += Math.max(0L, delta);
    }

    public void resetFishingTicks() {
        this.fishingTicksAccumulated = 0L;
    }

    public int missionFailures() {
        return this.missionFailures;
    }

    public void incrementFailures() {
        this.missionFailures++;
    }

    public void resetMissionState(long nowTick) {
        this.currentMissionId = null;
        this.missionType = null;
        this.targetSettlementId = "";
        this.currentDestination = null;
        this.reservedBerthId = "";
        this.escortedShipId = null;
        this.encounterTargetShipId = null;
        this.piracyAggressor = false;
        this.progressFraction = 0.0;
        this.totalRouteBlocks = 0.0;
        this.plannedRoute.clear();
        this.returnRoute.clear();
        this.fishingTicksAccumulated = 0L;
        transitionState(NavalShipState.IDLE, nowTick);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("ShipId", this.shipId);
        tag.putString("ShipType", this.shipTypeId);
        tag.putString("Civ", this.civilizationId);
        tag.putString("Faction", this.factionId);
        tag.putString("HomeSettlement", this.homeSettlementId);
        if (this.captainId != null) {
            tag.putUUID("Captain", this.captainId);
        }
        ListTag crewList = new ListTag();
        for (var entry : this.crewIds.entrySet()) {
            CompoundTag ct = new CompoundTag();
            ct.putUUID("Npc", entry.getKey());
            ct.putString("Role", entry.getValue().name());
            crewList.add(ct);
        }
        tag.put("Crew", crewList);
        if (this.currentMissionId != null) {
            tag.putUUID("MissionId", this.currentMissionId);
        }
        if (this.missionType != null) {
            tag.putString("MissionType", this.missionType.name());
        }
        tag.putString("TargetSettlement", this.targetSettlementId);
        if (this.currentDestination != null) {
            tag.putBoolean("HasDest", true);
            tag.putInt("DX", this.currentDestination.getX());
            tag.putInt("DY", this.currentDestination.getY());
            tag.putInt("DZ", this.currentDestination.getZ());
        }
        tag.put("Cargo", this.cargoManifest.save());
        tag.putDouble("Condition", this.shipCondition);
        tag.putString("Status", this.operationalStatus.name());
        tag.putString("Berth", this.reservedBerthId);
        if (this.escortedShipId != null) {
            tag.putUUID("Escorted", this.escortedShipId);
        }
        if (this.fleetId != null) {
            tag.putUUID("Fleet", this.fleetId);
        }
        if (this.encounterTargetShipId != null) {
            tag.putUUID("EncounterTarget", this.encounterTargetShipId);
        }
        tag.putBoolean("PiracyAggressor", this.piracyAggressor);
        tag.putInt("SimLevel", this.simulationLevel);
        tag.putDouble("LX", this.logicalX);
        tag.putDouble("LY", this.logicalY);
        tag.putDouble("LZ", this.logicalZ);
        tag.putFloat("LYaw", this.logicalYaw);
        tag.putDouble("Progress", this.progressFraction);
        tag.putDouble("TotalDist", this.totalRouteBlocks);
        tag.putLong("StateTick", this.stateEnteredTick);
        tag.putLong("ActionTick", this.lastActionTick);
        tag.putLong("FishTicks", this.fishingTicksAccumulated);
        tag.putInt("Failures", this.missionFailures);
        ListTag routeTag = new ListTag();
        for (Vec3 pt : this.plannedRoute) {
            CompoundTag p = new CompoundTag();
            p.putDouble("x", pt.x);
            p.putDouble("y", pt.y);
            p.putDouble("z", pt.z);
            routeTag.add(p);
        }
        tag.put("Route", routeTag);
        if (!this.delegatedOrder.isEmpty()) {
            tag.putString("DelegatedOrder", this.delegatedOrder);
        }
        if (this.delegatedTargetPos != null) {
            tag.putInt("DelX", this.delegatedTargetPos.getX());
            tag.putInt("DelY", this.delegatedTargetPos.getY());
            tag.putInt("DelZ", this.delegatedTargetPos.getZ());
        }
        if (!this.lastDiscoverySummary.isEmpty()) {
            tag.putString("DiscoverySummary", this.lastDiscoverySummary);
        }
        return tag;
    }

    public String delegatedOrder() {
        return this.delegatedOrder;
    }

    public boolean isDelegatedAiActive() {
        return !this.delegatedOrder.isEmpty();
    }

    public @org.jetbrains.annotations.Nullable BlockPos delegatedTargetPos() {
        return this.delegatedTargetPos;
    }

    public void setDelegatedCommand(String order, @org.jetbrains.annotations.Nullable BlockPos targetPos) {
        this.delegatedOrder = order != null ? order : "";
        this.delegatedTargetPos = targetPos != null ? targetPos.immutable() : null;
    }

    public String lastDiscoverySummary() {
        return this.lastDiscoverySummary;
    }

    public void setLastDiscoverySummary(String summary) {
        this.lastDiscoverySummary = summary != null ? summary : "";
    }

    public static NavalVesselRecord load(CompoundTag tag) {
        NavalVesselRecord rec = new NavalVesselRecord(
            tag.getUUID("ShipId"),
            tag.getString("ShipType"),
            tag.getString("Civ"),
            tag.getString("Faction"),
            tag.getString("HomeSettlement"),
            tag.getDouble("LX"),
            tag.getDouble("LY"),
            tag.getDouble("LZ")
        );
        if (tag.hasUUID("Captain")) {
            rec.captainId = tag.getUUID("Captain");
        }
        ListTag crewList = tag.getList("Crew", Tag.TAG_COMPOUND);
        for (int i = 0; i < crewList.size(); i++) {
            CompoundTag ct = crewList.getCompound(i);
            rec.crewIds.put(ct.getUUID("Npc"), CrewRole.valueOf(ct.getString("Role")));
        }
        if (tag.hasUUID("MissionId")) {
            rec.currentMissionId = tag.getUUID("MissionId");
        }
        if (tag.contains("MissionType")) {
            rec.missionType = NavalMissionType.valueOf(tag.getString("MissionType"));
        }
        rec.targetSettlementId = tag.getString("TargetSettlement");
        if (tag.getBoolean("HasDest")) {
            rec.currentDestination = new BlockPos(tag.getInt("DX"), tag.getInt("DY"), tag.getInt("DZ"));
        }
        if (tag.contains("Cargo")) {
            rec.cargoManifest = CargoManifest.load(tag.getCompound("Cargo"));
        }
        rec.shipCondition = tag.getDouble("Condition");
        if (tag.contains("Status")) {
            rec.operationalStatus = NavalShipState.valueOf(tag.getString("Status"));
        }
        rec.reservedBerthId = tag.getString("Berth");
        if (tag.hasUUID("Escorted")) {
            rec.escortedShipId = tag.getUUID("Escorted");
        }
        if (tag.hasUUID("Fleet")) {
            rec.fleetId = tag.getUUID("Fleet");
        }
        if (tag.hasUUID("EncounterTarget")) {
            rec.encounterTargetShipId = tag.getUUID("EncounterTarget");
        }
        rec.piracyAggressor = tag.getBoolean("PiracyAggressor");
        rec.simulationLevel = tag.getInt("SimLevel");
        rec.logicalYaw = tag.getFloat("LYaw");
        rec.progressFraction = tag.getDouble("Progress");
        rec.totalRouteBlocks = tag.getDouble("TotalDist");
        rec.stateEnteredTick = tag.getLong("StateTick");
        rec.lastActionTick = tag.getLong("ActionTick");
        rec.fishingTicksAccumulated = tag.getLong("FishTicks");
        rec.missionFailures = tag.getInt("Failures");
        ListTag routeTag = tag.getList("Route", Tag.TAG_COMPOUND);
        for (int i = 0; i < routeTag.size(); i++) {
            CompoundTag p = routeTag.getCompound(i);
            rec.plannedRoute.add(new Vec3(p.getDouble("x"), p.getDouble("y"), p.getDouble("z")));
        }
        rec.delegatedOrder = tag.getString("DelegatedOrder");
        if (tag.contains("DelX")) {
            rec.delegatedTargetPos = new BlockPos(tag.getInt("DelX"), tag.getInt("DelY"), tag.getInt("DelZ"));
        }
        rec.lastDiscoverySummary = tag.getString("DiscoverySummary");
        return rec;
    }
}
