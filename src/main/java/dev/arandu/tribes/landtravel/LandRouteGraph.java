package dev.arandu.tribes.landtravel;

import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * 3-Level Hierarchical Land & Multimodal Navigation Graph:
 * - Level 1 (Strategic): settlements, bridges, ports, and overland corridors
 * - Level 2 (Regional): simplified terrain-aware polyline waypoints with obstacle & road stage checks
 * - Level 3 (Local): step-by-step passability check per NavigabilityProfile
 */
public final class LandRouteGraph {
    public enum NavigabilityProfile {
        PEDESTRIAN(3, false, 1.0),
        PACK_ANIMAL(2, false, 1.2),
        MOUNTED_RIDER(2, false, 1.45),
        LIGHT_CART(1, true, 1.22),
        HEAVY_WAGON(1, true, 1.08);

        public final int maxStepHeight;
        public final boolean requiresBridgedWater;
        public final double nominalSpeed;

        NavigabilityProfile(int maxStepHeight, boolean requiresBridgedWater, double nominalSpeed) {
            this.maxStepHeight = maxStepHeight;
            this.requiresBridgedWater = requiresBridgedWater;
            this.nominalSpeed = nominalSpeed;
        }
    }

    public enum LegMode {
        LAND_LEG,
        BRIDGE_CROSSING,
        RIVER_LEG,
        COASTAL_LEG,
        TRANSFER_PORT
    }

    public record RouteLeg(
        LegMode mode,
        BlockPos from,
        BlockPos to,
        double cost,
        @Nullable String bridgeId
    ) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Mode", mode.name());
            t.putLong("From", from.asLong());
            t.putLong("To", to.asLong());
            t.putDouble("Cost", cost);
            if (bridgeId != null) t.putString("Bridge", bridgeId);
            return t;
        }
        public static RouteLeg load(CompoundTag t) {
            return new RouteLeg(
                LegMode.valueOf(t.getString("Mode")),
                BlockPos.of(t.getLong("From")),
                BlockPos.of(t.getLong("To")),
                t.getDouble("Cost"),
                t.contains("Bridge") ? t.getString("Bridge") : null
            );
        }
    }

    public static final class RegionalRoute {
        public final String routeId;
        public final String originSettlementId;
        public final String destSettlementId;
        public final List<RouteLeg> legs = new ArrayList<>();
        public int usageCount = 0;
        public double safetyScore = 0.85;
        public boolean blockedByUncrossableWater = false;
        public @Nullable BlockPos blockingWaterPos;
        public long establishedTick;

        public RegionalRoute(String routeId, String originSettlementId, String destSettlementId, long establishedTick) {
            this.routeId = Objects.requireNonNull(routeId);
            this.originSettlementId = Objects.requireNonNull(originSettlementId);
            this.destSettlementId = Objects.requireNonNull(destSettlementId);
            this.establishedTick = establishedTick;
        }

        public double totalDistance() {
            double d = 0.0;
            for (RouteLeg leg : legs) d += Math.sqrt(leg.from().distSqr(leg.to()));
            return d;
        }

        public boolean isPassableFor(NavigabilityProfile profile) {
            if (!blockedByUncrossableWater) return true;
            // Even pedestrians prefer bridges/forays if wide river requires boat or bridge
            return !profile.requiresBridgedWater && legs.stream().anyMatch(l -> l.mode() == LegMode.RIVER_LEG);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("Id", routeId);
            t.putString("Orig", originSettlementId);
            t.putString("Dest", destSettlementId);
            t.putInt("Use", usageCount);
            t.putDouble("Safe", safetyScore);
            t.putBoolean("Blocked", blockedByUncrossableWater);
            if (blockingWaterPos != null) t.putLong("BlockPos", blockingWaterPos.asLong());
            t.putLong("Tick", establishedTick);
            ListTag ls = new ListTag();
            for (RouteLeg l : legs) ls.add(l.save());
            t.put("Legs", ls);
            return t;
        }

        public static RegionalRoute load(CompoundTag t) {
            RegionalRoute r = new RegionalRoute(
                t.getString("Id"), t.getString("Orig"), t.getString("Dest"), t.getLong("Tick")
            );
            r.usageCount = t.getInt("Use");
            r.safetyScore = t.getDouble("Safe");
            r.blockedByUncrossableWater = t.getBoolean("Blocked");
            if (t.contains("BlockPos")) r.blockingWaterPos = BlockPos.of(t.getLong("BlockPos"));
            ListTag ls = t.getList("Legs", Tag.TAG_COMPOUND);
            for (int i = 0; i < ls.size(); i++) r.legs.add(RouteLeg.load(ls.getCompound(i)));
            return r;
        }
    }

    private final Map<String, RegionalRoute> routes = new LinkedHashMap<>();

    public synchronized @Nullable RegionalRoute getRoute(String originId, String destId) {
        return routes.get(canonicalRouteId(originId, destId));
    }

    public static String canonicalRouteId(String a, String b) {
        return a.compareTo(b) <= 0 ? (a + "->" + b) : (b + "->" + a);
    }

    /**
     * Plans or updates a multi-leg regional route between two settlements using TerrainSnapshot
     * plus optional built Bridge anchor positions and Small Ships multimodal river/coastal legs.
     */
    public synchronized RegionalRoute planOrUpdateRoute(
        String originId,
        BlockPos originPos,
        String destId,
        BlockPos destPos,
        @Nullable BlockPos availableBridgePos,
        @Nullable String bridgeId,
        SimWorldSpi.TerrainSnapshot terrain,
        NavigabilityProfile profile,
        long nowTick
    ) {
        String id = canonicalRouteId(originId, destId);
        RegionalRoute route = routes.computeIfAbsent(id, k -> new RegionalRoute(k, originId, destId, nowTick));
        route.legs.clear();
        route.blockedByUncrossableWater = false;
        route.blockingWaterPos = null;

        boolean waterInWay = terrain != null && terrain.crossesNavigableWater(originPos, destPos);
        if (!waterInWay) {
            BlockPos mid = new BlockPos(
                (originPos.getX() + destPos.getX()) / 2,
                (originPos.getY() + destPos.getY()) / 2,
                (originPos.getZ() + destPos.getZ()) / 2
            );
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, originPos, mid, Math.sqrt(originPos.distSqr(mid)), null));
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, mid, destPos, Math.sqrt(mid.distSqr(destPos)), null));
            return route;
        }

        if (availableBridgePos != null && bridgeId != null) {
            BlockPos approachWest = new BlockPos(availableBridgePos.getX() - 16, availableBridgePos.getY(), availableBridgePos.getZ());
            BlockPos approachEast = new BlockPos(availableBridgePos.getX() + 16, availableBridgePos.getY(), availableBridgePos.getZ());
            if (originPos.distSqr(approachEast) < originPos.distSqr(approachWest)) {
                BlockPos tmp = approachWest;
                approachWest = approachEast;
                approachEast = tmp;
            }
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, originPos, approachWest, Math.sqrt(originPos.distSqr(approachWest)), null));
            route.legs.add(new RouteLeg(LegMode.BRIDGE_CROSSING, approachWest, approachEast, 32.0, bridgeId));
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, approachEast, destPos, Math.sqrt(approachEast.distSqr(destPos)), null));
            return route;
        }

        // No bridge yet: if Small Ships multimodal is enabled & profile isn't wagon-locked, create RIVER_LEG transfer
        BlockPos mid = new BlockPos((originPos.getX() + destPos.getX()) / 2, originPos.getY(), (originPos.getZ() + destPos.getZ()) / 2);
        if (!profile.requiresBridgedWater && TransportCapabilityRegistry.isSmallShipsActive()) {
            BlockPos bankA = mid.offset(-14, 0, 0);
            BlockPos bankB = mid.offset(14, 0, 0);
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, originPos, bankA, Math.sqrt(originPos.distSqr(bankA)), null));
            route.legs.add(new RouteLeg(LegMode.RIVER_LEG, bankA, bankB, 42.0, null));
            route.legs.add(new RouteLeg(LegMode.LAND_LEG, bankB, destPos, Math.sqrt(bankB.distSqr(destPos)), null));
            return route;
        }

        // Cart / heavy wagon without bridge -> record blocking water obstacle to trigger bridge planning!
        route.blockedByUncrossableWater = true;
        route.blockingWaterPos = mid;
        route.legs.add(new RouteLeg(LegMode.LAND_LEG, originPos, mid.offset(-16, 0, 0), 9999.0, null));
        return route;
    }

    public synchronized Collection<RegionalRoute> allRoutes() {
        return Collections.unmodifiableCollection(routes.values());
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag list = new ListTag();
        for (RegionalRoute r : routes.values()) list.add(r.save());
        tag.put("Routes", list);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        routes.clear();
        if (tag == null) return;
        ListTag list = tag.getList("Routes", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            RegionalRoute r = RegionalRoute.load(list.getCompound(i));
            routes.put(r.routeId, r);
        }
    }
}
