package dev.arandu.tribes.naval;

import dev.arandu.tribes.politics.CommunityLedger;
import dev.arandu.tribes.politics.CultureCatalog;
import dev.arandu.tribes.politics.McaRelationshipReader;
import dev.arandu.tribes.politics.TownsteadWorkerBridge;
import dev.arandu.tribes.politics.WardrobeCatalog;
import dev.arandu.tribes.politics.WorldDynamics;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.Villager;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Clean public integration bridge exposed by TribesOfMCA so Cultural Naval AI can query
 * live settlements, diplomatic stances, physical warehouses, and report maritime events
 * without modifying MCA/Townstead internals or TribesOfMCA village generation/interiors.
 */
public final class TribesNavalBridge {
    public record SettlementSnapshot(
        UUID communityId,
        String cultureId,
        String origin,
        boolean calm,
        boolean playerCaptain,
        int memberCount,
        int foodPoints,
        int materialPoints,
        int knowledgePoints,
        WorldDynamics.Warehouse warehouse
    ) {
    }

    public record MaritimeEventReport(
        UUID settlementId,
        String cultureId,
        String eventType,
        String detail,
        UUID targetSettlementId,
        long gameTick,
        int severity
    ) {
    }

    public record MissionSnapshot(
        UUID missionId,
        UUID shipId,
        String shipTypeId,
        String civilizationId,
        String homeSettlementId,
        String targetSettlementId,
        String missionTypeId,
        String operationalState,
        @Nullable UUID captainId,
        BlockPos originPos,
        @Nullable BlockPos destinationPos,
        double currentX,
        double currentY,
        double currentZ,
        int crewCount,
        int passengerSeatsFree,
        double hullLengthBlocks,
        boolean oceanCapable,
        boolean armed,
        int cannonSlotsMax,
        int cannonSlotsInstalled,
        long stateEnteredTick
    ) {}

    public record VesselSnapshot(
        UUID shipId,
        String shipTypeId,
        String civilizationId,
        String homeSettlementId,
        String operationalState,
        @Nullable UUID captainId,
        Map<UUID, String> crewRoles,
        double x,
        double y,
        double z,
        float yaw,
        double healthRatio,
        int simulationLevel,
        boolean delegatedAiActive,
        @Nullable String delegatedOrder,
        int installedCannons,
        int maxCannons,
        int ammoCount
    ) {}

    public record DiscoverySnapshot(
        String originSettlementId,
        String originCultureId,
        UUID shipId,
        @Nullable UUID captainId,
        String regionKey,
        String foundSettlementId,
        String foundCultureId,
        BlockPos location,
        String contextualDecision,
        long discoveredTick
    ) {}

    public record PrepareDisableReport(
        int disembarkedEntities,
        int suspendedMissions,
        int snapshottedCommunities,
        String message
    ) {}

    /**
     * Optional runtime SPI implemented inside `:culturalships` (which depends cleanly on Small Ships)
     * and bound into `TribesNavalBridge` at setup time only when `smallships` is present.
     */
    public interface NavalRuntimeProvider {
        boolean supportsShipCannons();
        boolean supportsGroundCannons();
        boolean supportsContainerShip();
        boolean supportsWalkableDeck();
        boolean supportsDelegatedSteer();

        List<MissionSnapshot> queryActiveMissions(ServerLevel level);
        @Nullable VesselSnapshot queryVessel(ServerLevel level, UUID shipId);
        List<VesselSnapshot> queryAllVessels(ServerLevel level);
        List<DiscoverySnapshot> drainCompletedDiscoveries(ServerLevel level);

        boolean boardEntity(ServerLevel level, UUID shipId, Entity entity, boolean asCrew, String roleName);
        boolean disembarkToSafeShore(ServerLevel level, Entity entity, @Nullable UUID shipId);
        boolean setDelegatedAiCommand(ServerLevel level, UUID shipId, @Nullable String orderType, @Nullable BlockPos targetPos, @Nullable UUID escortShipId);
        int countShipCannons(ServerLevel level, UUID shipId);
        boolean installShipCannons(ServerLevel level, UUID shipId, int targetCount);
        boolean loadShipAmmo(ServerLevel level, UUID shipId, int cannonBalls);
        boolean spawnPortGroundCannon(ServerLevel level, BlockPos pos, float yaw, String settlementId, int ammoCount);
        int transferShipCargo(ServerLevel level, UUID shipId, String itemId, int delta);
        boolean applyShipRepair(ServerLevel level, UUID shipId, double healAmount);
        PrepareDisableReport prepareDisableNavalIntegration(MinecraftServer server);
    }

    private static volatile CommunityLedger activeLedger;
    private static volatile @Nullable NavalRuntimeProvider runtimeProvider;
    private static final List<MaritimeEventReport> pendingReports = Collections.synchronizedList(new ArrayList<>());
    private static final Map<String, Set<UUID>> settlementCrewReservations = new ConcurrentHashMap<>();

    private TribesNavalBridge() {
    }

    public static void registerRuntimeProvider(@Nullable NavalRuntimeProvider provider) {
        runtimeProvider = provider;
    }

    public static @Nullable NavalRuntimeProvider runtimeProvider() {
        return runtimeProvider;
    }

    public static boolean isRuntimeProviderBound() {
        return runtimeProvider != null;
    }

    public static void bindLedger(CommunityLedger ledger) {
        activeLedger = ledger;
    }

    public static void unbindLedger() {
        activeLedger = null;
        pendingReports.clear();
        settlementCrewReservations.clear();
    }

    public static boolean isTribesLedgerActive() {
        return activeLedger != null;
    }

    public static List<SettlementSnapshot> snapshotSettlements() {
        CommunityLedger ledger = activeLedger;
        if (ledger == null) {
            return List.of();
        }
        List<SettlementSnapshot> out = new ArrayList<>();
        for (CommunityLedger.Community c : ledger.communities()) {
            var civic = ledger.civic().state(c.id);
            var wState = ledger.world().settlement(c.id);
            out.add(new SettlementSnapshot(
                c.id,
                c.culture,
                c.origin,
                c.phase == CommunityLedger.Phase.CALM,
                c.playerCaptain,
                c.members.size(),
                civic != null ? civic.food : 0,
                civic != null ? civic.materials : 0,
                civic != null ? civic.knowledge : 0,
                wState != null ? wState.warehouse : null
            ));
        }
        return out;
    }

    /**
     * Query diplomatic trust [-100..+100] and stance name between two TribesOfMCA communities.
     */
    public static int diplomaticTrust(UUID communityA, UUID communityB) {
        CommunityLedger ledger = activeLedger;
        if (ledger == null || communityA == null || communityB == null || communityA.equals(communityB)) {
            return 0;
        }
        var rel = ledger.existingRelation(communityA, communityB);
        return rel != null ? rel.trust : 0;
    }

    public static String diplomaticStance(UUID communityA, UUID communityB) {
        CommunityLedger ledger = activeLedger;
        if (ledger == null || communityA == null || communityB == null || communityA.equals(communityB)) {
            return "NEUTRAL";
        }
        var rel = ledger.existingRelation(communityA, communityB);
        return rel != null ? rel.stance().name() : "NEUTRAL";
    }

    public static boolean isMilitaryAuthorized(UUID attackerCommunityId, UUID targetCommunityId) {
        CommunityLedger ledger = activeLedger;
        if (ledger == null || attackerCommunityId == null || targetCommunityId == null) {
            return false;
        }
        var a = ledger.community(attackerCommunityId);
        var b = ledger.community(targetCommunityId);
        if (a == null || b == null || a.captain == null || a.phase != CommunityLedger.Phase.CALM) {
            return false;
        }
        var rel = ledger.existingRelation(attackerCommunityId, targetCommunityId);
        return rel != null && rel.stance() == CommunityLedger.Stance.RIVAL && rel.trust <= -60;
    }

    public static void reportMaritimeIncident(
        UUID settlementId,
        String cultureId,
        String eventType,
        String detail,
        UUID targetSettlementId,
        long gameTick,
        int severity
    ) {
        if (settlementId == null || eventType == null) {
            return;
        }
        pendingReports.add(new MaritimeEventReport(
            settlementId,
            CultureCatalog.supports(cultureId) ? cultureId : "tribesofmca:pirates",
            eventType,
            detail != null ? detail : "",
            targetSettlementId,
            Math.max(0L, gameTick),
            Math.max(0, Math.min(100, severity))
        ));
    }

    public static List<MaritimeEventReport> drainPendingReports() {
        synchronized (pendingReports) {
            if (pendingReports.isEmpty()) {
                return List.of();
            }
            List<MaritimeEventReport> copy = new ArrayList<>(pendingReports);
            pendingReports.clear();
            return copy;
        }
    }

    public static void flushReportsIntoLedger(CommunityLedger ledger) {
        if (ledger == null) {
            return;
        }
        for (MaritimeEventReport rep : drainPendingReports()) {
            var community = ledger.community(rep.settlementId());
            if (community == null || community.captain == null) {
                continue;
            }
            ledger.record(community, rep.eventType(), rep.detail(), community.captain, rep.targetSettlementId(), rep.gameTick(), rep.severity());
            if ("NAVAL_PIRATE_ATTACK".equals(rep.eventType()) || "NAVAL_SHIP_CAPTURED".equals(rep.eventType())) {
                if (rep.targetSettlementId() != null && !rep.targetSettlementId().equals(rep.settlementId())) {
                    var rel = ledger.existingRelation(rep.settlementId(), rep.targetSettlementId());
                    if (rel != null) {
                        rel.trust = Math.max(-100, rel.trust - Math.max(10, rep.severity() / 3));
                    }
                }
            }
        }
    }

    public static void markNpcEmbarked(String settlementKey, UUID npcId, boolean embarked) {
        if (settlementKey == null || npcId == null) {
            return;
        }
        if (embarked) {
            settlementCrewReservations.computeIfAbsent(settlementKey, k -> ConcurrentHashMap.newKeySet()).add(npcId);
        } else {
            Set<UUID> set = settlementCrewReservations.get(settlementKey);
            if (set != null) {
                set.remove(npcId);
            }
        }
    }

    public static boolean isNpcReservedForShip(UUID npcId) {
        if (npcId == null) {
            return false;
        }
        for (Set<UUID> set : settlementCrewReservations.values()) {
            if (set.contains(npcId)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNpcAdultForNaval(Entity npc) {
        if (npc == null) {
            return false;
        }
        if (npc instanceof Villager v && v.isBaby()) {
            return false;
        }
        String cls = npc.getClass().getName();
        if (cls.contains("VillagerEntityMCA")) {
            return McaRelationshipReader.isAdult(npc);
        }
        return true;
    }

    public static String queryNativeProfessionId(Entity npc) {
        var snap = TownsteadWorkerBridge.inspect(npc);
        return snap.known() ? snap.profession() : "";
    }

    /**
     * Softly forwards pirate/naval role appearance cues only for owned TribesOfMCA entities without
     * breaking existing MCA/Townstead locks or touching village generation.
     */
    public static void syncNavalNpcAppearance(Mob npc, String civilizationId, String navalProfessionId, boolean isCaptain, int skillLevel) {
        if (npc == null || !npc.isAlive()) {
            return;
        }
        npc.getPersistentData().putString("tribes_naval_profession", navalProfessionId != null ? navalProfessionId : "");
        npc.getPersistentData().putInt("tribes_naval_level", Math.max(1, Math.min(5, skillLevel)));
        if (isCaptain) {
            npc.getPersistentData().putBoolean("tribes_naval_captain_rank", true);
        } else {
            npc.getPersistentData().remove("tribes_naval_captain_rank");
        }
    }

    public static List<MissionSnapshot> queryActiveMissions(@Nullable ServerLevel level) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return List.of();
        }
        return p.queryActiveMissions(level);
    }

    public static @Nullable VesselSnapshot queryVessel(@Nullable ServerLevel level, @Nullable UUID shipId) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return null;
        }
        return p.queryVessel(level, shipId);
    }

    public static List<VesselSnapshot> queryAllVessels(@Nullable ServerLevel level) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return List.of();
        }
        return p.queryAllVessels(level);
    }

    public static List<DiscoverySnapshot> drainCompletedDiscoveries(@Nullable ServerLevel level) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return List.of();
        }
        return p.drainCompletedDiscoveries(level);
    }

    public static boolean boardEntity(@Nullable ServerLevel level, @Nullable UUID shipId, @Nullable Entity entity, boolean asCrew, String roleName) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || entity == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return false;
        }
        return p.boardEntity(level, shipId, entity, asCrew, roleName);
    }

    public static boolean disembarkToSafeShore(@Nullable ServerLevel level, @Nullable Entity entity, @Nullable UUID shipId) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || entity == null) {
            return false;
        }
        return p.disembarkToSafeShore(level, entity, shipId);
    }

    public static boolean setDelegatedAiCommand(@Nullable ServerLevel level, @Nullable UUID shipId, @Nullable String orderType, @Nullable BlockPos targetPos, @Nullable UUID escortShipId) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || !OptionalNavalIntegration.capabilities().delegatedSteerSupported()) {
            return false;
        }
        return p.setDelegatedAiCommand(level, shipId, orderType, targetPos, escortShipId);
    }

    public static int installShipCannons(@Nullable ServerLevel level, @Nullable UUID shipId, int targetCount) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || !OptionalNavalIntegration.capabilities().shipCannonsActive()) {
            return 0;
        }
        return p.installShipCannons(level, shipId, targetCount) ? p.countShipCannons(level, shipId) : 0;
    }

    public static boolean loadShipAmmo(@Nullable ServerLevel level, @Nullable UUID shipId, int cannonBalls) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || !OptionalNavalIntegration.capabilities().shipCannonsActive()) {
            return false;
        }
        return p.loadShipAmmo(level, shipId, cannonBalls);
    }

    public static boolean spawnPortGroundCannon(@Nullable ServerLevel level, @Nullable BlockPos pos, float yaw, String settlementId, int ammoCount) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || pos == null || !OptionalNavalIntegration.capabilities().portCannonsActive()) {
            return false;
        }
        return p.spawnPortGroundCannon(level, pos, yaw, settlementId, ammoCount);
    }

    public static int transferShipCargo(@Nullable ServerLevel level, @Nullable UUID shipId, String itemId, int delta) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || itemId == null || !OptionalNavalIntegration.capabilities().containerShipSupported()) {
            return 0;
        }
        return p.transferShipCargo(level, shipId, itemId, delta);
    }

    public static boolean applyShipRepair(@Nullable ServerLevel level, @Nullable UUID shipId, double healAmount) {
        NavalRuntimeProvider p = runtimeProvider;
        if (p == null || level == null || shipId == null || !OptionalNavalIntegration.isNavalSimulationActive()) {
            return false;
        }
        return p.applyShipRepair(level, shipId, healAmount);
    }
}
