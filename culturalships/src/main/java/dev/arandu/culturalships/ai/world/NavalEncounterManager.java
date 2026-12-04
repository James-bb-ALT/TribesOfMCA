package dev.arandu.culturalships.ai.world;

import com.talhanation.smallships.world.entity.ship.ContainerShip;
import com.talhanation.smallships.world.entity.ship.Ship;
import dev.arandu.culturalships.ai.control.ShipControlAdapter;
import dev.arandu.culturalships.ai.model.CaptainPersonality;
import dev.arandu.culturalships.ai.model.CargoManifest;
import dev.arandu.culturalships.ai.model.NavalShipState;
import dev.arandu.culturalships.ai.navigation.NavalCollisionAvoidance;
import dev.arandu.culturalships.ai.strategy.NavalCrewManager;
import dev.arandu.culturalships.ai.strategy.NavalFleetManager;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Coordinates tactical maritime encounters: honest perception target acquisition,
 * merchant evasion, escort defense, Cannonable broadsides, cautious pirate retreat,
 * and non-duplicating vessel capture or tribute resolution.
 */
public final class NavalEncounterManager {
    public record PlayerProtectionPolicy(
        boolean allowPirateTargetingPlayers,
        boolean protectCreativeAndSpectator,
        boolean protectWhenPvpDisabled
    ) {
        public static PlayerProtectionPolicy safeDefault() {
            return new PlayerProtectionPolicy(false, true, true);
        }
    }

    private NavalEncounterManager() {
    }

    public static void evaluateEncounterPerception(
        ServerLevel level,
        NavalVesselRecord selfRec,
        @Nullable Ship selfShip,
        List<NavalCollisionAvoidance.PerceivedVessel> perceived,
        Map<UUID, NavalVesselRecord> allVessels,
        Map<String, NavalSettlementRecord> settlements,
        NavalFleetManager fleets,
        NavalDiplomacyAdapter diplomacy,
        PlayerProtectionPolicy playerPolicy,
        long nowTick
    ) {
        if (selfRec.operationalStatus().isTerminal() || selfRec.operationalStatus() == NavalShipState.DOCKED) {
            return;
        }
        CaptainPersonality personality = CaptainPersonality.seeded(selfRec.captainId() != null ? selfRec.captainId() : selfRec.shipId());

        // 1. Defensive retreat when hull condition falls below captain threshold
        if (selfRec.shipCondition() <= personality.retreatHealthRatio()) {
            if (selfRec.operationalStatus() != NavalShipState.RETREATING
                && selfRec.operationalStatus() != NavalShipState.RETURNING_HOME) {
                selfRec.setEncounterTargetShipId(null);
                selfRec.transitionState(NavalShipState.RETREATING, nowTick);
            }
            return;
        }

        NavalSettlementRecord home = settlements.get(selfRec.homeSettlementId());

        // 2. React to immediate threats
        for (NavalCollisionAvoidance.PerceivedVessel other : perceived) {
            NavalVesselRecord otherRec = allVessels.get(other.shipUuid());
            NavalSettlementRecord otherHome = otherRec != null ? settlements.get(otherRec.homeSettlementId()) : null;

            boolean otherHostile = otherRec != null
                ? diplomacy.isHostileTarget(otherRec.civilizationId(), otherHome, home, selfRec.civilizationId())
                : ("pirate".equalsIgnoreCase(other.factionId()) && !"pirate".equalsIgnoreCase(selfRec.civilizationId()));

            if (otherHostile) {
                if (selfRec.missionType() != null && !selfRec.missionType().isCombatCapable()) {
                    // Merchants/canoes flee hostile vessels!
                    if (selfRec.operationalStatus() != NavalShipState.EVADING && selfRec.operationalStatus() != NavalShipState.RETREATING) {
                        selfRec.setEncounterTargetShipId(other.shipUuid());
                        selfRec.transitionState(NavalShipState.EVADING, nowTick);
                        if (home != null) {
                            home.knowledge().reportHazard(other.x(), other.z(), 64.0, 0.85, nowTick);
                            home.triggerAlert(nowTick);
                        }
                    }
                    return;
                }
                // Patrol / Escort / Warship engages threat!
                if (selfRec.operationalStatus() != NavalShipState.NAVAL_ENCOUNTER && selfRec.operationalStatus() != NavalShipState.PURSUING) {
                    selfRec.setEncounterTargetShipId(other.shipUuid());
                    selfRec.transitionState(NavalShipState.PURSUING, nowTick);
                    return;
                }
            }

            // Player-driven ship check respecting strict safety rules
            if (other.playerDriven() && "pirate".equals(selfRec.civilizationId()) && playerPolicy.allowPirateTargetingPlayers()) {
                if (isPlayerProtected(level, other.shipUuid(), playerPolicy)) {
                    continue;
                }
            }

            // 3. Opportunistic pirate target evaluation (only when actively cruising & uninjured)
            if ("pirate".equals(selfRec.civilizationId()) && selfRec.isPiracyAggressor()
                && otherRec != null && !otherRec.operationalStatus().isTerminal()
                && otherRec.operationalStatus().isUnderway()
                && !"pirate".equals(otherRec.civilizationId())
                && (selfRec.operationalStatus() == NavalShipState.NAVIGATING || selfRec.operationalStatus() == NavalShipState.PATROLLING)) {

                // Check escort presence: cautious pirate skips heavily escorted target
                boolean escorted = hasNearbyEscort(otherRec, allVessels, fleets);
                if (escorted && personality.prudence() > 0.55 && personality.courage() < 0.70) {
                    continue;
                }
                selfRec.setEncounterTargetShipId(otherRec.shipId());
                selfRec.transitionState(NavalShipState.PURSUING, nowTick);
                return;
            }
        }

        // 4. Escort listens to guarded merchant distress even if pirate is slightly outside escort's own cone
        if (selfRec.operationalStatus() == NavalShipState.ESCORTING && selfRec.escortedShipId() != null) {
            NavalVesselRecord guarded = allVessels.get(selfRec.escortedShipId());
            if (guarded != null && guarded.encounterTargetShipId() != null) {
                NavalVesselRecord threat = allVessels.get(guarded.encounterTargetShipId());
                if (threat != null && !threat.operationalStatus().isTerminal() && distSq(selfRec, threat) <= 84.0 * 84.0) {
                    selfRec.setEncounterTargetShipId(threat.shipId());
                    selfRec.transitionState(NavalShipState.PURSUING, nowTick);
                }
            }
        }
    }

    /**
     * Resolve close naval combat (cannons or boarding) without entity cloning or item duplication.
     */
    public static boolean tickEncounterCombat(
        ServerLevel level,
        NavalVesselRecord attackerRec,
        @Nullable Ship attackerShip,
        NavalVesselRecord targetRec,
        @Nullable Ship targetShip,
        Map<String, NavalSettlementRecord> settlements,
        NavalDiplomacyAdapter diplomacy,
        long nowTick
    ) {
        if (targetRec == null || targetRec.operationalStatus().isTerminal()) {
            attackerRec.setEncounterTargetShipId(null);
            attackerRec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
            return true;
        }

        double distSq = distSq(attackerRec, targetRec);
        // Cannon exchange range (<= 48 blocks)
        if (attackerShip != null && targetShip != null && distSq <= 48.0 * 48.0 && (nowTick % 65L == 0)) {
            LivingEntity gunner = attackerRec.captainId() != null && level.getEntity(attackerRec.captainId()) instanceof LivingEntity le ? le : null;
            if (gunner != null) {
                ShipControlAdapter.fireBroadsideAt(attackerShip, gunner, targetShip.position().add(0.0, 1.0, 0.0));
            }
        }

        if (distSq <= 48.0 * 48.0 && attackerRec.captainId() != null) {
            var cp = NavalSimulationManager.data(level).professions().getProfile(attackerRec.captainId());
            if (cp != null) {
                dev.arandu.culturalships.ai.professions.NavalExperienceTracker.awardAction(
                    cp, dev.arandu.culturalships.ai.professions.NavalExperienceTracker.ActionOutcome.NAVAL_ENGAGEMENT,
                    attackerRec, dev.arandu.culturalships.ai.model.NavigationClass.COASTAL,
                    "engage:" + attackerRec.shipId() + ":" + (nowTick / 80L), 1, nowTick
                );
            }
        }

        // Boarding / tactical resolution at close range (< 11 blocks) when speeds moderated
        if (distSq <= 11.0 * 11.0) {
            if (attackerShip != null) {
                ShipControlAdapter.releaseAllControls(attackerShip);
            }
            if (targetShip != null) {
                ShipControlAdapter.releaseAllControls(targetShip);
            }

            // Apply controlled boarding damage step instead of instant teleport
            targetRec.setShipCondition(targetRec.shipCondition() - 0.12);
            if (targetShip != null) {
                targetShip.setDamage(Math.min(100.0F, (float) ((1.0 - targetRec.shipCondition()) * 100.0)));
            }

            NavalSettlementRecord atkHome = settlements.get(attackerRec.homeSettlementId());
            NavalSettlementRecord vicHome = settlements.get(targetRec.homeSettlementId());
            diplomacy.recordIntentionalAttackOrPiracy(vicHome, atkHome, 25, nowTick);

            if (targetRec.shipCondition() <= 0.35) {
                resolveSurrenderOrCapture(level, attackerRec, attackerShip, targetRec, targetShip, settlements, diplomacy, nowTick);
                return true;
            }
        }
        return false;
    }

    /**
     * Transfer authorized cargo stacks cleanly (zero duplication) and optionally capture ship ownership.
     */
    public static void resolveSurrenderOrCapture(
        ServerLevel level,
        NavalVesselRecord captorRec,
        @Nullable Ship captorShip,
        NavalVesselRecord prizeRec,
        @Nullable Ship prizeShip,
        Map<String, NavalSettlementRecord> settlements,
        NavalDiplomacyAdapter diplomacy,
        long nowTick
    ) {
        // Transfer up to half or full real cargo stacks from prize container -> captor container
        int transferred = 0;
        if (prizeShip instanceof ContainerShip prizeInv && captorShip instanceof ContainerShip) {
            for (int i = 0; i < prizeInv.getContainerSize(); i++) {
                ItemStack s = prizeInv.getItem(i);
                if (!s.isEmpty()) {
                    ItemStack copy = s.copy();
                    int moved = ShipControlAdapter.addCargoToShip(captorShip, copy);
                    if (moved > 0) {
                        s.shrink(moved);
                        prizeInv.setItem(i, s.isEmpty() ? ItemStack.EMPTY : s);
                        transferred += moved;
                    }
                }
            }
            prizeInv.setChanged();
        } else if (!prizeRec.cargoManifest().entries().isEmpty()) {
            for (CargoManifest.Entry e : prizeRec.cargoManifest().entries()) {
                captorRec.cargoManifest().addEntry(e.itemId(), e.count(), prizeRec.homeSettlementId());
                transferred += e.count();
            }
            prizeRec.cargoManifest().clear();
        }

        NavalSettlementRecord atkHome = settlements.get(captorRec.homeSettlementId());
        NavalSettlementRecord vicHome = settlements.get(prizeRec.homeSettlementId());
        if (vicHome != null) {
            vicHome.recordEconomicLoss();
            diplomacy.recordIntentionalAttackOrPiracy(vicHome, atkHome, 35, nowTick);
            NavalEconomyAdapter.reportToTribes(
                vicHome.communityUuid(), vicHome.civilizationId(), "NAVAL_SHIP_CAPTURED",
                "prize=" + prizeRec.shipTypeId() + " looted=" + transferred,
                atkHome != null ? atkHome.communityUuid() : null, nowTick, 65
            );
        }

        // Release defeated crew & convert ownership to captor's settlement without duplicating entity
        NavalCrewManager.releaseCrewToLand(level, prizeRec, prizeShip, null);
        prizeRec.setCivilizationId(captorRec.civilizationId());
        prizeRec.setFactionId(captorRec.factionId());
        prizeRec.setHomeSettlementId(captorRec.homeSettlementId());
        prizeRec.setTargetSettlementId(captorRec.homeSettlementId());
        prizeRec.setEncounterTargetShipId(null);
        prizeRec.transitionState(NavalShipState.RETURNING_HOME, nowTick);

        if (prizeShip != null) {
            prizeShip.getPersistentData().putString("cultural_faction_id", captorRec.factionId());
        }

        if (captorRec.escortedShipId() != null) {
            captorRec.setEncounterTargetShipId(null);
            captorRec.transitionState(NavalShipState.ESCORTING, nowTick);
        } else {
            captorRec.setEncounterTargetShipId(null);
            captorRec.transitionState(NavalShipState.RETURNING_HOME, nowTick);
        }
    }

    private static boolean hasNearbyEscort(NavalVesselRecord merchant, Map<UUID, NavalVesselRecord> allVessels, NavalFleetManager fleets) {
        if (merchant.fleetId() != null) {
            var fleet = fleets.get(merchant.fleetId());
            if (fleet != null) {
                for (UUID member : fleet.escortBindings.keySet()) {
                    NavalVesselRecord esc = allVessels.get(member);
                    if (esc != null && !esc.operationalStatus().isTerminal() && distSq(merchant, esc) <= 45.0 * 45.0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean isPlayerProtected(ServerLevel level, UUID shipUuid, PlayerProtectionPolicy policy) {
        if (policy.protectWhenPvpDisabled() && !level.getServer().isPvpAllowed()) {
            return true;
        }
        var entity = level.getEntity(shipUuid);
        if (entity instanceof Ship ship) {
            Player p = ship.getDriverAnySide();
            if (p != null) {
                return policy.protectCreativeAndSpectator() && (p.isCreative() || p.isSpectator());
            }
        }
        return false;
    }

    private static double distSq(NavalVesselRecord a, NavalVesselRecord b) {
        double dx = a.logicalX() - b.logicalX();
        double dz = a.logicalZ() - b.logicalZ();
        return dx * dx + dz * dz;
    }
}
