package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import dev.arandu.culturalships.ai.model.NavigationClass;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Coordinates port berths, approach clearances, non-overlapping vessel assignments,
 * natural shoreline landing discovery, and lease expiration.
 */
public final class NavalDockingController {
    private final Map<String, NavalBerth> berths = new LinkedHashMap<>();

    public void registerBerth(NavalBerth berth) {
        if (berth != null) {
            this.berths.put(berth.berthId(), berth);
        }
    }

    public Collection<NavalBerth> allBerths() {
        return Collections.unmodifiableCollection(this.berths.values());
    }

    public void clear() {
        this.berths.clear();
    }

    public @Nullable NavalBerth get(String berthId) {
        return this.berths.get(berthId);
    }

    public List<NavalBerth> berthsForSettlement(String settlementId) {
        List<NavalBerth> out = new ArrayList<>();
        for (NavalBerth b : this.berths.values()) {
            if (b.settlementId().equals(settlementId)) {
                out.add(b);
            }
        }
        return out;
    }

    public void expireAll(long nowTick) {
        for (NavalBerth b : this.berths.values()) {
            b.expireIfNeeded(nowTick);
        }
    }

    /**
     * Reserve an eligible free berth at settlement for the given vessel profile.
     */
    public @Nullable NavalBerth reserveBestBerth(
        String settlementId,
        UUID shipUuid,
        NavigabilityProfile profile,
        long nowTick,
        long leaseTicks
    ) {
        expireAll(nowTick);
        NavalBerth best = null;
        int bestScore = Integer.MIN_VALUE;
        for (NavalBerth b : this.berths.values()) {
            if (!b.settlementId().equals(settlementId)) {
                continue;
            }
            if (!b.canAccommodate(profile) || !b.isAvailableFor(shipUuid, nowTick)) {
                continue;
            }
            // Prefer exact-fit piers/ports over oversized natural landings cleanly
            int score = switch (b.kind()) {
                case COMMERCIAL_PORT, PIER -> 40;
                case RIVER_QUAY, DOCKYARD -> 30;
                case BEACH_LANDING, NATURAL_SHORE -> 15;
            };
            if (shipUuid.equals(b.reservedByShip())) {
                score += 100;
            }
            if (score > bestScore) {
                bestScore = score;
                best = b;
            }
        }
        if (best != null && best.tryReserve(shipUuid, nowTick, leaseTicks)) {
            return best;
        }
        return null;
    }

    public void releaseShipReservations(UUID shipUuid) {
        if (shipUuid == null) {
            return;
        }
        for (NavalBerth b : this.berths.values()) {
            b.release(shipUuid);
        }
    }

    /**
     * Discover a natural water-edge landing berth for vessels without an explicit dock structure.
     */
    public @Nullable NavalBerth findNaturalLandingNear(
        WaterGridView grid,
        String settlementId,
        BlockPos anchorPos,
        NavigabilityProfile profile,
        int maxRadius
    ) {
        int seaY = anchorPos.getY();
        for (int r = 4; r <= maxRadius; r += 3) {
            for (int dx = -r; dx <= r; dx += 3) {
                for (int dz = -r; dz <= r; dz += 3) {
                    if (Math.abs(dx) < r - 2 && Math.abs(dz) < r - 2) {
                        continue;
                    }
                    int wx = anchorPos.getX() + dx;
                    int wz = anchorPos.getZ() + dz;
                    WaterCellInfo water = grid.sample(wx, wz);
                    if (!water.supports(profile.minimumWaterDepth(), profile.mastClearance())) {
                        continue;
                    }
                    // Look for adjacent solid dry bank next to this navigable water point
                    int[][] bankDirs = {{3, 0}, {-3, 0}, {0, 3}, {0, -3}};
                    for (int[] bd : bankDirs) {
                        int sx = wx + bd[0];
                        int sz = wz + bd[1];
                        WaterCellInfo shore = grid.sample(sx, sz);
                        if (!shore.navigableFluid()) {
                            String id = settlementId + "_nat_" + wx + "_" + wz;
                            return new NavalBerth(
                                id,
                                settlementId,
                                NavalBerth.BerthKind.NATURAL_SHORE,
                                new BlockPos(wx, water.waterSurfaceY(), wz),
                                new BlockPos(wx - bd[0] * 2, water.waterSurfaceY(), wz - bd[1] * 2),
                                new BlockPos(sx, Math.max(seaY, water.waterSurfaceY() + 1), sz),
                                (float) Math.toDegrees(Math.atan2(-bd[0], bd[1])),
                                Math.max(8.0, profile.hullLength() + 1.0),
                                Math.max(3.0, profile.hullWidth() + 0.8),
                                profile.minimumWaterDepth(),
                                1,
                                EnumSet.of(NavigationClass.SHALLOW_RIVER, NavigationClass.RIVER, NavigationClass.LAKE, NavigationClass.COASTAL)
                            );
                        }
                    }
                }
            }
        }
        return null;
    }
}
