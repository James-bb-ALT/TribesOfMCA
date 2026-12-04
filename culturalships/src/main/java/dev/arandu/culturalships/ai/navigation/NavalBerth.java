package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.EnumSet;
import java.util.Set;
import java.util.UUID;

/**
 * Metadata and reservation state of a harbor berth, quay, pier, dockyard, or natural shoreline landing.
 */
public final class NavalBerth {
    public enum BerthKind {
        NATURAL_SHORE,
        BEACH_LANDING,
        RIVER_QUAY,
        PIER,
        COMMERCIAL_PORT,
        DOCKYARD
    }

    private final String berthId;
    private final String settlementId;
    private final BerthKind kind;
    private final BlockPos position;
    private final BlockPos approachPosition;
    private final BlockPos disembarkPosition;
    private final float facingYaw;
    private final double maxLength;
    private final double maxWidth;
    private final int minDepth;
    private final int capacity;
    private final Set<NavigationClass> allowedClasses;
    private UUID reservedByShip;
    private long reservedUntilTick;

    public NavalBerth(
        String berthId,
        String settlementId,
        BerthKind kind,
        BlockPos position,
        BlockPos approachPosition,
        BlockPos disembarkPosition,
        float facingYaw,
        double maxLength,
        double maxWidth,
        int minDepth,
        int capacity,
        Set<NavigationClass> allowedClasses
    ) {
        this.berthId = berthId;
        this.settlementId = settlementId;
        this.kind = kind;
        this.position = position.immutable();
        this.approachPosition = approachPosition.immutable();
        this.disembarkPosition = disembarkPosition.immutable();
        this.facingYaw = facingYaw;
        this.maxLength = maxLength;
        this.maxWidth = maxWidth;
        this.minDepth = minDepth;
        this.capacity = Math.max(1, capacity);
        this.allowedClasses = allowedClasses != null && !allowedClasses.isEmpty()
            ? EnumSet.copyOf(allowedClasses)
            : EnumSet.allOf(NavigationClass.class);
    }

    public String berthId() {
        return this.berthId;
    }

    public String settlementId() {
        return this.settlementId;
    }

    public BerthKind kind() {
        return this.kind;
    }

    public BlockPos position() {
        return this.position;
    }

    public BlockPos approachPosition() {
        return this.approachPosition;
    }

    public BlockPos disembarkPosition() {
        return this.disembarkPosition;
    }

    public float facingYaw() {
        return this.facingYaw;
    }

    public double maxLength() {
        return this.maxLength;
    }

    public double maxWidth() {
        return this.maxWidth;
    }

    public int minDepth() {
        return this.minDepth;
    }

    public int capacity() {
        return this.capacity;
    }

    public Set<NavigationClass> allowedClasses() {
        return Set.copyOf(this.allowedClasses);
    }

    public UUID reservedByShip() {
        return this.reservedByShip;
    }

    public long reservedUntilTick() {
        return this.reservedUntilTick;
    }

    public boolean canAccommodate(NavigabilityProfile profile) {
        return this.allowedClasses.contains(profile.navigationClass())
            && profile.hullLength() <= this.maxLength + 0.5
            && profile.hullWidth() <= this.maxWidth + 0.35
            && profile.minimumWaterDepth() <= this.minDepth;
    }

    public boolean isAvailableFor(UUID shipUuid, long nowTick) {
        if (this.reservedByShip == null || nowTick > this.reservedUntilTick) {
            return true;
        }
        return this.reservedByShip.equals(shipUuid);
    }

    public boolean tryReserve(UUID shipUuid, long nowTick, long leaseTicks) {
        if (!isAvailableFor(shipUuid, nowTick)) {
            return false;
        }
        this.reservedByShip = shipUuid;
        this.reservedUntilTick = nowTick + Math.max(100L, leaseTicks);
        return true;
    }

    public void release(UUID shipUuid) {
        if (this.reservedByShip != null && (shipUuid == null || this.reservedByShip.equals(shipUuid))) {
            this.reservedByShip = null;
            this.reservedUntilTick = 0L;
        }
    }

    public void expireIfNeeded(long nowTick) {
        if (this.reservedByShip != null && nowTick > this.reservedUntilTick) {
            this.reservedByShip = null;
            this.reservedUntilTick = 0L;
        }
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putString("BerthId", this.berthId);
        tag.putString("SettlementId", this.settlementId);
        tag.putString("Kind", this.kind.name());
        tag.putInt("X", this.position.getX());
        tag.putInt("Y", this.position.getY());
        tag.putInt("Z", this.position.getZ());
        tag.putInt("AX", this.approachPosition.getX());
        tag.putInt("AY", this.approachPosition.getY());
        tag.putInt("AZ", this.approachPosition.getZ());
        tag.putInt("DX", this.disembarkPosition.getX());
        tag.putInt("DY", this.disembarkPosition.getY());
        tag.putInt("DZ", this.disembarkPosition.getZ());
        tag.putFloat("Yaw", this.facingYaw);
        tag.putDouble("MaxLen", this.maxLength);
        tag.putDouble("MaxWid", this.maxWidth);
        tag.putInt("MinDepth", this.minDepth);
        tag.putInt("Capacity", this.capacity);
        if (this.reservedByShip != null) {
            tag.putUUID("ReservedBy", this.reservedByShip);
            tag.putLong("ReservedUntil", this.reservedUntilTick);
        }
        return tag;
    }

    public static NavalBerth load(CompoundTag tag) {
        NavalBerth berth = new NavalBerth(
            tag.getString("BerthId"),
            tag.getString("SettlementId"),
            BerthKind.valueOf(tag.getString("Kind")),
            new BlockPos(tag.getInt("X"), tag.getInt("Y"), tag.getInt("Z")),
            new BlockPos(tag.getInt("AX"), tag.getInt("AY"), tag.getInt("AZ")),
            new BlockPos(tag.getInt("DX"), tag.getInt("DY"), tag.getInt("DZ")),
            tag.getFloat("Yaw"),
            tag.getDouble("MaxLen"),
            tag.getDouble("MaxWid"),
            tag.getInt("MinDepth"),
            tag.getInt("Capacity"),
            EnumSet.allOf(NavigationClass.class)
        );
        if (tag.hasUUID("ReservedBy")) {
            berth.reservedByShip = tag.getUUID("ReservedBy");
            berth.reservedUntilTick = tag.getLong("ReservedUntil");
        }
        return berth;
    }
}
