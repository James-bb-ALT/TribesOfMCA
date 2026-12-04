package dev.arandu.culturalships.ai.strategy;

import dev.arandu.culturalships.ai.model.NavigationClass;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

/**
 * Persistent descriptor of a navigable settlement participating in maritime/fluvial life.
 */
public final class NavalSettlementRecord {
    private final String settlementId;
    private final String civilizationId;
    private UUID communityUuid;
    private BlockPos centerPos;
    private BlockPos harborWaterPos;
    private BlockPos warehouseBarrelPos;
    private boolean waterAccess;
    private NavigationClass maxWaterwayClass;
    private int population;
    private int activeVesselCount;
    private long lastMissionAssignedTick;
    private long lastAlertTick;
    private int recordedEconomicLossCount;
    private final SettlementKnowledgeMap knowledgeMap;

    public NavalSettlementRecord(
        String settlementId,
        String civilizationId,
        UUID communityUuid,
        BlockPos centerPos,
        BlockPos harborWaterPos,
        BlockPos warehouseBarrelPos,
        boolean waterAccess,
        NavigationClass maxWaterwayClass,
        int population
    ) {
        this.settlementId = settlementId;
        this.civilizationId = CulturalNavalProfile.normalizeCultureKey(civilizationId);
        this.communityUuid = communityUuid;
        this.centerPos = centerPos.immutable();
        this.harborWaterPos = harborWaterPos != null ? harborWaterPos.immutable() : centerPos.immutable();
        this.warehouseBarrelPos = warehouseBarrelPos != null ? warehouseBarrelPos.immutable() : null;
        this.waterAccess = waterAccess;
        this.maxWaterwayClass = maxWaterwayClass != null ? maxWaterwayClass : NavigationClass.RIVER;
        this.population = Math.max(0, population);
        this.knowledgeMap = new SettlementKnowledgeMap();
    }

    public String settlementId() {
        return this.settlementId;
    }

    public String civilizationId() {
        return this.civilizationId;
    }

    public UUID communityUuid() {
        return this.communityUuid;
    }

    public void setCommunityUuid(UUID communityUuid) {
        this.communityUuid = communityUuid;
    }

    public BlockPos centerPos() {
        return this.centerPos;
    }

    public void setCenterPos(BlockPos pos) {
        this.centerPos = pos.immutable();
    }

    public BlockPos harborWaterPos() {
        return this.harborWaterPos;
    }

    public void setHarborWaterPos(BlockPos pos) {
        this.harborWaterPos = pos.immutable();
    }

    public BlockPos warehouseBarrelPos() {
        return this.warehouseBarrelPos;
    }

    public void setWarehouseBarrelPos(BlockPos pos) {
        this.warehouseBarrelPos = pos != null ? pos.immutable() : null;
    }

    public boolean hasWaterAccess() {
        return this.waterAccess;
    }

    public void setWaterAccess(boolean waterAccess) {
        this.waterAccess = waterAccess;
    }

    public NavigationClass maxWaterwayClass() {
        return this.maxWaterwayClass;
    }

    public void setMaxWaterwayClass(NavigationClass maxWaterwayClass) {
        this.maxWaterwayClass = maxWaterwayClass;
    }

    public int population() {
        return this.population;
    }

    public void setPopulation(int population) {
        this.population = Math.max(0, population);
    }

    public int activeVesselCount() {
        return this.activeVesselCount;
    }

    public void setActiveVesselCount(int count) {
        this.activeVesselCount = Math.max(0, count);
    }

    public long lastMissionAssignedTick() {
        return this.lastMissionAssignedTick;
    }

    public void setLastMissionAssignedTick(long tick) {
        this.lastMissionAssignedTick = tick;
    }

    public long lastAlertTick() {
        return this.lastAlertTick;
    }

    public void triggerAlert(long tick) {
        this.lastAlertTick = tick;
    }

    public int recordedEconomicLossCount() {
        return this.recordedEconomicLossCount;
    }

    public void recordEconomicLoss() {
        this.recordedEconomicLossCount++;
    }

    public SettlementKnowledgeMap knowledge() {
        return this.knowledgeMap;
    }

    public boolean canCommissionMoreShips(CulturalNavalProfile profile) {
        if (!this.waterAccess) {
            return false;
        }
        int cap = profile.shipCapForPopulation(this.population);
        return this.activeVesselCount < cap;
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putString("SettlementId", this.settlementId);
        tag.putString("CivilizationId", this.civilizationId);
        if (this.communityUuid != null) {
            tag.putUUID("CommunityUuid", this.communityUuid);
        }
        tag.putInt("CX", this.centerPos.getX());
        tag.putInt("CY", this.centerPos.getY());
        tag.putInt("CZ", this.centerPos.getZ());
        tag.putInt("HX", this.harborWaterPos.getX());
        tag.putInt("HY", this.harborWaterPos.getY());
        tag.putInt("HZ", this.harborWaterPos.getZ());
        if (this.warehouseBarrelPos != null) {
            tag.putBoolean("HasWh", true);
            tag.putInt("WX", this.warehouseBarrelPos.getX());
            tag.putInt("WY", this.warehouseBarrelPos.getY());
            tag.putInt("WZ", this.warehouseBarrelPos.getZ());
        }
        tag.putBoolean("WaterAccess", this.waterAccess);
        tag.putString("MaxClass", this.maxWaterwayClass.name());
        tag.putInt("Population", this.population);
        tag.putInt("ActiveVessels", this.activeVesselCount);
        tag.putLong("LastMissionTick", this.lastMissionAssignedTick);
        tag.putLong("LastAlertTick", this.lastAlertTick);
        tag.putInt("LossCount", this.recordedEconomicLossCount);
        tag.put("Knowledge", this.knowledgeMap.save());
        return tag;
    }

    public static NavalSettlementRecord load(CompoundTag tag) {
        NavalSettlementRecord rec = new NavalSettlementRecord(
            tag.getString("SettlementId"),
            tag.getString("CivilizationId"),
            tag.hasUUID("CommunityUuid") ? tag.getUUID("CommunityUuid") : null,
            new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ")),
            new BlockPos(tag.getInt("HX"), tag.getInt("HY"), tag.getInt("HZ")),
            tag.getBoolean("HasWh") ? new BlockPos(tag.getInt("WX"), tag.getInt("WY"), tag.getInt("WZ")) : null,
            tag.getBoolean("WaterAccess"),
            NavigationClass.valueOf(tag.getString("MaxClass")),
            tag.getInt("Population")
        );
        rec.activeVesselCount = tag.getInt("ActiveVessels");
        rec.lastMissionAssignedTick = tag.getLong("LastMissionTick");
        rec.lastAlertTick = tag.getLong("LastAlertTick");
        rec.recordedEconomicLossCount = tag.getInt("LossCount");
        if (tag.contains("Knowledge")) {
            var loaded = SettlementKnowledgeMap.load(tag.getCompound("Knowledge"));
            for (var ks : loaded.knownSettlements().values()) {
                rec.knowledgeMap.learnSettlement(ks.settlementId(), ks.cultureId(), ks.position(), ks.lastObservedTick());
            }
            for (var fp : loaded.knownFishingGrounds()) {
                rec.knowledgeMap.learnFishingGround(fp);
            }
        }
        return rec;
    }
}
