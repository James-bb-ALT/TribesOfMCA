package dev.arandu.tribes.naval;

import dev.arandu.tribes.naval.ShipboardCommunity.VesselEquipmentTier;
import dev.arandu.tribes.politics.CommunityLedger;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Coordinates mobile floating communities across ocean vessels, pirate ships, and flagship longships,
 * maintaining dynamic spatial coordinates, supply needs, rank continuity, and wreck survivor state.
 */
public final class MobileSettlementManager {
    private final Map<UUID, ShipboardCommunity> communitiesById = new LinkedHashMap<>();
    private final Map<UUID, UUID> communityIdByShipId = new LinkedHashMap<>();

    public Collection<ShipboardCommunity> communities() {
        return Collections.unmodifiableCollection(communitiesById.values());
    }

    public @Nullable ShipboardCommunity getByCommunityId(UUID communityId) {
        return communityId == null ? null : communitiesById.get(communityId);
    }

    public @Nullable ShipboardCommunity getByShipId(UUID shipId) {
        if (shipId == null) return null;
        UUID cid = communityIdByShipId.get(shipId);
        return cid == null ? null : communitiesById.get(cid);
    }

    public @Nullable ShipboardCommunity findNearest(BlockPos pos, double maxDist) {
        ShipboardCommunity best = null;
        double bestSq = maxDist * maxDist;
        for (ShipboardCommunity c : communitiesById.values()) {
            double dSq = c.currentPos.distSqr(pos);
            if (dSq <= bestSq) {
                bestSq = dSq;
                best = c;
            }
        }
        return best;
    }

    public ShipboardCommunity registerOrUpdate(ShipboardCommunity com) {
        communitiesById.put(com.communityId, com);
        communityIdByShipId.put(com.shipId, com.communityId);
        return com;
    }

    public void recommission(ShipboardCommunity com, UUID newShipId, String newShipTypeId, BlockPos harborPos, long nowTick) {
        communityIdByShipId.remove(com.shipId);
        CrewLeadershipManager.recommissionCommunityShip(com, newShipId, newShipTypeId, harborPos, nowTick);
        communityIdByShipId.put(newShipId, com.communityId);
    }

    public void syncFromRuntime(ServerLevel level, @Nullable CommunityLedger ledger, long nowTick) {
        if (!OptionalNavalIntegration.capabilities().mobileSettlementsActive()) {
            return;
        }
        List<TribesNavalBridge.VesselSnapshot> liveVessels = TribesNavalBridge.queryAllVessels(level);
        Set<UUID> liveShipIds = new HashSet<>();

        for (TribesNavalBridge.VesselSnapshot vs : liveVessels) {
            liveShipIds.add(vs.shipId());
            if (!isEligibleMobileCommunityVessel(vs.civilizationId(), vs.shipTypeId())) {
                continue;
            }
            ShipboardCommunity com = getByShipId(vs.shipId());
            BlockPos posePos = BlockPos.containing(vs.x(), vs.y(), vs.z());
            if (com == null) {
                UUID cid = UUID.nameUUIDFromBytes(("shipcom:" + vs.shipId()).getBytes());
                String displayName = buildShipTitle(vs.civilizationId(), vs.shipTypeId(), vs.shipId());
                com = new ShipboardCommunity(
                    cid, vs.shipId(), vs.shipTypeId(), displayName,
                    vs.civilizationId(), vs.homeSettlementId(), posePos, nowTick
                );
                com.equipmentTier = resolveDefaultTier(vs.civilizationId(), vs.shipTypeId());
                com.maxCannons = Math.max(vs.maxCannons(), com.equipmentTier.defaultMaxCannons);
                com.installedCannons = vs.installedCannons();
                com.npcCaptainId = vs.captainId();
                registerOrUpdate(com);
                ensureLedgerBacking(com, vs, ledger, nowTick);
            } else {
                com.currentPos = posePos;
                com.headingYaw = vs.yaw();
                com.installedCannons = vs.installedCannons();
                com.maxCannons = Math.max(com.maxCannons, vs.maxCannons());
                if (vs.captainId() != null) {
                    com.npcCaptainId = vs.captainId();
                }
                com.lastUpdatedTick = nowTick;
            }

            // Generate authentic supply needs grounded in ship state
            if (vs.healthRatio() < 0.78) {
                CrewMembershipService.ensureSupplyRequest(com, "minecraft:oak_planks", 16, "reparo_casco", nowTick);
            }
            if (com.installedCannons > 0 && vs.ammoCount() < com.installedCannons * 4) {
                CrewMembershipService.ensureSupplyRequest(com, "smallships:cannon_ball", 12, "municao_naval", nowTick);
            }
            if (com.requests.stream().noneMatch(r -> !r.completed && "minecraft:bread".equals(r.itemId))
                && (nowTick % 600L == 0L || com.requests.isEmpty())) {
                CrewMembershipService.ensureSupplyRequest(com, "minecraft:bread", 8, "provisoes_bordo", nowTick);
            }
        }

        // Handle vessels lost / sunk since last tick while preserving crew & player identity continuity
        for (ShipboardCommunity com : communitiesById.values()) {
            if (!com.wrecked && !liveShipIds.contains(com.shipId)
                && (nowTick - com.lastUpdatedTick) > 200L) {
                CrewLeadershipManager.handleShipWrecked(com, com.homePortSettlementId, com.currentPos, nowTick);
            }
        }
    }

    public static boolean isEligibleMobileCommunityVessel(String civId, String shipTypeId) {
        if (shipTypeId == null) return false;
        String t = shipTypeId.toLowerCase(Locale.ROOT);
        if ("pirate".equalsIgnoreCase(civId) || "pirates".equalsIgnoreCase(civId)) {
            return t.contains("sloop") || t.contains("schooner") || t.contains("brigantine")
                || t.contains("frigate") || t.contains("galleon") || t.contains("brigg") || t.contains("cog");
        }
        return t.contains("drakkar") || t.contains("longship") || t.contains("snekkja")
            || t.contains("maya_covered_merchant_canoe") || t.contains("hausa_river_merchant");
    }

    private static VesselEquipmentTier resolveDefaultTier(String civId, String shipTypeId) {
        String t = shipTypeId.toLowerCase(Locale.ROOT);
        if (t.contains("galleon") || t.contains("drakkar")) return VesselEquipmentTier.FLAGSHIP;
        if (t.contains("frigate") || t.contains("brigantine")) return VesselEquipmentTier.WARSHIP;
        if (t.contains("schooner") || t.contains("longship")) return VesselEquipmentTier.ARMED;
        if (t.contains("sloop") || t.contains("snekkja")) return VesselEquipmentTier.LIGHTLY_ARMED;
        return "pirates".equalsIgnoreCase(civId) || "pirate".equalsIgnoreCase(civId)
            ? VesselEquipmentTier.LIGHTLY_ARMED
            : VesselEquipmentTier.CIVILIAN;
    }

    private static String buildShipTitle(String civ, String shipTypeId, UUID shipId) {
        String base = shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId;
        String clean = base.replace('_', ' ');
        return Character.toUpperCase(clean.charAt(0)) + clean.substring(1) + " #" + shipId.toString().substring(0, 4);
    }

    private static void ensureLedgerBacking(
        ShipboardCommunity com,
        TribesNavalBridge.VesselSnapshot vs,
        @Nullable CommunityLedger ledger,
        long nowTick
    ) {
        if (ledger == null || ledger.community(com.communityId) != null) {
            return;
        }
        List<UUID> members = new ArrayList<>();
        if (vs.captainId() != null) members.add(vs.captainId());
        for (UUID cid : vs.crewRoles().keySet()) {
            if (!members.contains(cid)) members.add(cid);
        }
        if (members.size() >= 2) {
            try {
                ledger.shipCrew("mobile:" + com.shipId, members, nowTick);
            } catch (RuntimeException ignored) {
                // Non-fatal if NPC UUIDs belong to vanilla/non-MCA entities
            }
        }
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (ShipboardCommunity c : communitiesById.values()) {
            list.add(c.save());
        }
        t.put("Communities", list);
        return t;
    }

    public void load(CompoundTag t) {
        communitiesById.clear();
        communityIdByShipId.clear();
        ListTag list = t.getList("Communities", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            ShipboardCommunity c = ShipboardCommunity.load(list.getCompound(i));
            registerOrUpdate(c);
        }
    }
}
