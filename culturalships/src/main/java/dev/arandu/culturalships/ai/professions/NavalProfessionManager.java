package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.CrewRole;
import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.ai.model.NavigationClass;
import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Pure domain & state coordinator for naval careers, workforce indexes, smart crew selection,
 * supervised training, promotions, captain succession, and resource-bound dockyard build orders.
 */
public final class NavalProfessionManager {
    public record CrewSelectionResult(
        boolean success,
        String failureReason,
        @Nullable UUID captainId,
        Map<UUID, CrewRole> roles
    ) {
        public static CrewSelectionResult failed(String reason) {
            return new CrewSelectionResult(false, reason, null, Map.of());
        }
    }

    public static final class DockyardOrder {
        public final UUID orderId;
        public final String settlementId;
        public final String shipTypeId;
        public final int requiredWorkTicks;
        public int progressTicks;
        public boolean completed;
        public @Nullable UUID builderNpcId;

        public DockyardOrder(UUID orderId, String settlementId, String shipTypeId, int requiredWorkTicks) {
            this.orderId = orderId;
            this.settlementId = settlementId;
            this.shipTypeId = shipTypeId;
            this.requiredWorkTicks = Math.max(20, requiredWorkTicks);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("OrderId", this.orderId);
            t.putString("Settlement", this.settlementId);
            t.putString("ShipType", this.shipTypeId);
            t.putInt("Required", this.requiredWorkTicks);
            t.putInt("Progress", this.progressTicks);
            t.putBoolean("Done", this.completed);
            if (this.builderNpcId != null) {
                t.putUUID("Builder", this.builderNpcId);
            }
            return t;
        }

        public static DockyardOrder load(CompoundTag t) {
            DockyardOrder o = new DockyardOrder(
                t.getUUID("OrderId"),
                t.getString("Settlement"),
                t.getString("ShipType"),
                t.getInt("Required")
            );
            o.progressTicks = t.getInt("Progress");
            o.completed = t.getBoolean("Done");
            if (t.hasUUID("Builder")) {
                o.builderNpcId = t.getUUID("Builder");
            }
            return o;
        }
    }

    private final Map<UUID, NavalCareerProfile> profiles = new LinkedHashMap<>();
    private final Map<String, Set<UUID>> settlementIndex = new HashMap<>();
    private final Map<String, Set<NavalProfession>> indexDirtyFlags = new HashMap<>();
    private final NavalProfessionPoiRegistry poiRegistry = new NavalProfessionPoiRegistry();
    private final List<DockyardOrder> buildOrders = new ArrayList<>();

    public void clear() {
        this.profiles.clear();
        this.settlementIndex.clear();
        this.indexDirtyFlags.clear();
        this.poiRegistry.clear();
        this.buildOrders.clear();
    }

    public NavalProfessionPoiRegistry pois() {
        return this.poiRegistry;
    }

    public List<DockyardOrder> buildOrders() {
        return Collections.unmodifiableList(this.buildOrders);
    }

    public Collection<NavalCareerProfile> allProfiles() {
        return Collections.unmodifiableCollection(this.profiles.values());
    }

    public @Nullable NavalCareerProfile getProfile(UUID npcId) {
        return npcId == null ? null : this.profiles.get(npcId);
    }

    public NavalCareerProfile getOrCreateProfile(
        UUID npcId,
        String npcName,
        String civilizationId,
        String settlementId,
        boolean adult
    ) {
        NavalCareerProfile existing = this.profiles.get(npcId);
        if (existing != null) {
            if (npcName != null && !npcName.isBlank()) {
                existing.setNpcName(npcName);
            }
            existing.setAdult(adult);
            if (settlementId != null && !settlementId.isBlank() && existing.homeSettlementId().isBlank()) {
                existing.setHomeSettlementId(settlementId);
                indexMember(settlementId, npcId);
            }
            return existing;
        }
        NavalCareerProfile created = new NavalCareerProfile(npcId, npcName, civilizationId, settlementId, adult);
        this.profiles.put(npcId, created);
        indexMember(created.homeSettlementId(), npcId);
        return created;
    }

    private void indexMember(String settlementId, UUID npcId) {
        if (settlementId != null && !settlementId.isBlank() && npcId != null) {
            this.settlementIndex.computeIfAbsent(settlementId, k -> new LinkedHashSet<>()).add(npcId);
        }
    }

    public List<NavalCareerProfile> profilesInSettlement(String settlementId) {
        Set<UUID> ids = this.settlementIndex.get(settlementId);
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        List<NavalCareerProfile> out = new ArrayList<>(ids.size());
        for (UUID id : ids) {
            NavalCareerProfile p = this.profiles.get(id);
            if (p != null) {
                out.add(p);
            }
        }
        return out;
    }

    public void removeProfile(UUID npcId) {
        NavalCareerProfile p = this.profiles.remove(npcId);
        if (p != null && !p.homeSettlementId().isBlank()) {
            Set<UUID> set = this.settlementIndex.get(p.homeSettlementId());
            if (set != null) {
                set.remove(npcId);
            }
        }
    }

    /**
     * Event/interval-driven settlement workforce synchronization:
     * assigns permanent naval professions & POIs only up to genuine settlement/waterway demand.
     */
    public Map<NavalProfession, Integer> synchronizeSettlementWorkforce(
        NavalSettlementRecord settlement,
        Collection<NavalVesselRecord> vessels,
        int activeBerths,
        List<NavalCareerProfile> livingPool,
        long nowTick
    ) {
        if (settlement == null) {
            return Map.of();
        }
        this.poiRegistry.ensureDefaultSettlementPois(settlement);
        Map<NavalProfession, Integer> demand = NavalWorkforcePlanner.computeDesiredDemand(settlement, vessels, activeBerths);
        if (demand.isEmpty()) {
            // Clear stale active temporary roles in inland settlements without touching civilian crafts unnecessarily
            for (NavalCareerProfile p : livingPool) {
                if (p.homeSettlementId().isEmpty()) {
                    p.setHomeSettlementId(settlement.settlementId());
                    indexMember(settlement.settlementId(), p.npcId());
                }
            }
            return Map.of();
        }

        EnumMap<NavalProfession, Integer> currentCounts = new EnumMap<>(NavalProfession.class);
        List<NavalCareerProfile> unassignedAdults = new ArrayList<>();

        for (NavalCareerProfile p : livingPool) {
            if (p.homeSettlementId().isEmpty()) {
                p.setHomeSettlementId(settlement.settlementId());
                indexMember(settlement.settlementId(), p.npcId());
            }
            if (p.permanentProfession() != NavalProfession.NONE) {
                currentCounts.merge(p.permanentProfession(), 1, Integer::sum);
                if (p.associatedPoiId().isEmpty()) {
                    var poi = this.poiRegistry.pickBestPoi(settlement.settlementId(), p.permanentProfession(), livingPool);
                    if (poi != null) {
                        p.assignPoi(poi.poiId(), poi.pos());
                    }
                }
            } else if (p.isAdult()) {
                unassignedAdults.add(p);
            } else if (p.activeTraining() == null) {
                // Children safely learn benign shore apprenticeship without entering crews or combat
                p.setActiveTraining(new NavalCareerProfile.TrainingAssignment(
                    NavalProfession.FISHERMAN, NavalQualification.CANOE_OPERATION, null,
                    settlement.settlementId() + "_fishing_bank", nowTick, 0, 1200));
            }
        }

        // Fill deficits in priority order
        for (var entry : demand.entrySet()) {
            NavalProfession wanted = entry.getKey();
            int target = entry.getValue();
            int cur = currentCounts.getOrDefault(wanted, 0);
            while (cur < target && !unassignedAdults.isEmpty()) {
                NavalCareerProfile candidate = pickBestForNewProfession(unassignedAdults, wanted);
                unassignedAdults.remove(candidate);
                candidate.setPermanentProfession(wanted, nowTick, "forca_de_trabalho");
                var poi = this.poiRegistry.pickBestPoi(settlement.settlementId(), wanted, livingPool);
                if (poi != null) {
                    candidate.assignPoi(poi.poiId(), poi.pos());
                }
                seedCulturalStarterQualifications(candidate, settlement.civilizationId(), nowTick);
                cur++;
                currentCounts.put(wanted, cur);
            }
        }

        // Designate 1 qualified command captain per large/capital ship in harbor without converting all sailors to captains
        if (vessels != null) {
            int largeCount = 0;
            boolean anyCombatLarge = false;
            boolean anySailedHarborVessel = false;
            for (NavalVesselRecord v : vessels) {
                if (v.operationalStatus().isTerminal()) continue;
                var req = VesselCrewRequirements.forShipType(v.shipTypeId(), v.missionType());
                if (req.captainQualifications().contains(NavalQualification.SAIL_OPERATION)) {
                    anySailedHarborVessel = true;
                }
                if (req.captainQualifications().contains(NavalQualification.LARGE_SHIP_OPERATION)
                    || (req.minimumCrew() >= 2 && req.captainQualifications().contains(NavalQualification.SAIL_OPERATION))) {
                    largeCount++;
                    if (v.shipTypeId().contains("longship") || v.shipTypeId().contains("drakkar")
                        || v.shipTypeId().contains("frigate") || v.shipTypeId().contains("sloop") || v.shipTypeId().contains("brig") || v.shipTypeId().contains("knarr")) {
                        anyCombatLarge = true;
                    }
                }
            }
            if (anySailedHarborVessel) {
                for (NavalCareerProfile p : livingPool) {
                    if (p.isAdult() && !p.isShoreArtisan() && p.permanentProfession() != NavalProfession.NONE) {
                        p.grantQualification(NavalQualification.SAIL_OPERATION, nowTick, "treino_navio_vela_porto");
                    }
                }
            }
            int capSlots = Math.min(Math.max(1, livingPool.size() / 3), largeCount);
            int curCaptains = (int) livingPool.stream().filter(p -> p.permanentProfession().isCaptainProfession()).count();
            String civ = CulturalNavalProfile.normalizeCultureKey(settlement.civilizationId());
            while (curCaptains < capSlots) {
                NavalCareerProfile promo = null;
                for (NavalCareerProfile p : livingPool) {
                    if (p.isAdult() && !p.permanentProfession().isCaptainProfession() && !p.isShoreArtisan()
                        && p.permanentProfession() != NavalProfession.NONE) {
                        promo = p;
                        break;
                    }
                }
                if (promo == null) {
                    break;
                }
                NavalProfession nextCap = "pirate".equals(civ)
                    ? NavalProfession.PIRATE_CAPTAIN
                    : ("nordic".equals(civ) && anyCombatLarge ? NavalProfession.WARSHIP_CAPTAIN : NavalProfession.MERCHANT_CAPTAIN);
                promo.setPermanentProfession(nextCap, nowTick, "comando_navio_grande");
                if (anyCombatLarge) {
                    promo.grantQualification(NavalQualification.NAVAL_COMBAT, nowTick, "comando_escolta");
                }
                curCaptains++;
            }
        }
        return demand;
    }

    private static void seedCulturalStarterQualifications(NavalCareerProfile profile, String civId, long tick) {
        String civ = CulturalNavalProfile.normalizeCultureKey(civId);
        // Cultural synergy: Guarani/Haudenosaunee/Maya river fishermen cross-train in canoeing; Nordic sea-warriors sail longships
        if (("guarani".equals(civ) || "haudenosaunee".equals(civ) || "maya".equals(civ))
            && (profile.permanentProfession() == NavalProfession.FISHERMAN || profile.permanentProfession() == NavalProfession.RIVER_MERCHANT)) {
            profile.grantQualification(NavalQualification.CANOE_OPERATION, tick, "tradicao_fluvial");
            profile.grantQualification(NavalQualification.ROWING, tick, "tradicao_fluvial");
        } else if ("nordic".equals(civ) && profile.permanentProfession() == NavalProfession.LAND_WARRIOR) {
            profile.grantQualification(NavalQualification.SAIL_OPERATION, tick, "tradicao_nordica");
            profile.grantQualification(NavalQualification.COASTAL_NAVIGATION, tick, "tradicao_nordica");
        } else if ("nordic".equals(civ) && profile.permanentProfession() == NavalProfession.SAILOR) {
            profile.grantQualification(NavalQualification.NAVAL_COMBAT, tick, "tradicao_nordica");
        }
    }

    private static NavalCareerProfile pickBestForNewProfession(List<NavalCareerProfile> pool, NavalProfession wanted) {
        NavalCareerProfile best = pool.get(0);
        int bestScore = Integer.MIN_VALUE;
        NavalSkillComponent.Skill targetSkill = NavalSkillComponent.primarySkillFor(wanted);
        for (NavalCareerProfile c : pool) {
            int score = c.skills().level(targetSkill) * 15;
            if (c.hasAllQualifications(wanted.baseQualifications())) score += 25;
            if (c.activeTraining() != null && c.activeTraining().targetProfession() == wanted) score += 40;
            if (score > bestScore) {
                bestScore = score;
                best = c;
            }
        }
        return best;
    }

    /**
     * Qualification-gated & score-ranked crew selection strictly respecting VesselCrewRequirements,
     * keeping shore builders/shipwrights at port and leaving existing passengers untyped as SAILOR.
     */
    public CrewSelectionResult selectQualifiedCrew(
        NavalSettlementRecord settlement,
        NavalVesselRecord vessel,
        NavalMissionType mission,
        List<NavalCareerProfile> availableCandidates,
        Map<UUID, Double> distanceBlocksByNpc
    ) {
        if (settlement == null || vessel == null || mission == null) {
            return CrewSelectionResult.failed("INVALID_CONTEXT");
        }
        VesselCrewRequirements req = VesselCrewRequirements.forShipType(vessel.shipTypeId(), mission);
        List<NavalCareerProfile> adults = new ArrayList<>();
        for (NavalCareerProfile p : availableCandidates) {
            if (p.isAdult() && p.currentShipId() == null) {
                adults.add(p);
            }
        }
        if (adults.size() < req.minimumCrew()) {
            return CrewSelectionResult.failed("INSUFFICIENT_QUALIFIED_WORKFORCE");
        }

        // 1. Validate mandatory captain qualifications first before scoring!
        NavalCareerProfile chosenCaptain = null;
        double bestCapScore = -1e9;
        for (NavalCareerProfile p : adults) {
            if (!qualifiesAsCaptain(p, req, settlement.civilizationId(), mission)) {
                continue;
            }
            double score = scoreCandidate(p, CrewRole.CAPTAIN, mission, req, vessel,
                distanceBlocksByNpc.getOrDefault(p.npcId(), 12.0));
            if (score > bestCapScore) {
                bestCapScore = score;
                chosenCaptain = p;
            }
        }
        if (chosenCaptain == null) {
            return CrewSelectionResult.failed("NO_QUALIFIED_CAPTAIN");
        }

        Map<UUID, CrewRole> roles = new LinkedHashMap<>();
        roles.put(chosenCaptain.npcId(), CrewRole.CAPTAIN);
        List<NavalCareerProfile> remaining = new ArrayList<>(adults);
        remaining.remove(chosenCaptain);

        int desiredWorkingCount = Math.min(adults.size(), Math.max(req.minimumCrew(), Math.min(req.recommendedCrew(), 3)));
        List<CrewRole> neededRoles = planMissionCrewSlots(mission, req, settlement.civilizationId(), desiredWorkingCount - 1);

        for (CrewRole slotRole : neededRoles) {
            NavalCareerProfile best = null;
            double bestScore = -1e9;
            for (NavalCareerProfile p : remaining) {
                if (!qualifiesForSupportRole(p, slotRole, req, mission)) {
                    continue;
                }
                double s = scoreCandidate(p, slotRole, mission, req, vessel,
                    distanceBlocksByNpc.getOrDefault(p.npcId(), 12.0));
                if (chosenCaptain.habitualCrewmates().contains(p.npcId())) {
                    s += 14.0; // Persistent crew familiarity
                }
                if (s > bestScore) {
                    bestScore = s;
                    best = p;
                }
            }
            if (best != null) {
                roles.put(best.npcId(), slotRole);
                remaining.remove(best);
            }
        }

        if (roles.size() < req.minimumCrew()) {
            return CrewSelectionResult.failed("BELOW_MINIMUM_CREW:" + roles.size() + "<" + req.minimumCrew());
        }

        // Optional non-crew passengers for passenger/diplomatic missions (kept strictly CrewRole.PASSENGER)
        if ((mission == NavalMissionType.PASSENGER_TRANSPORT || mission == NavalMissionType.DIPLOMATIC_TRAVEL)
            && !remaining.isEmpty() && req.maxPassengers() > 0) {
            int maxPax = Math.min(2, req.maxPassengers());
            for (int i = 0; i < Math.min(maxPax, remaining.size()); i++) {
                NavalCareerProfile pax = remaining.get(i);
                if (!pax.isShoreArtisan()) {
                    roles.put(pax.npcId(), CrewRole.PASSENGER);
                }
            }
        }

        return new CrewSelectionResult(true, "", chosenCaptain.npcId(), Collections.unmodifiableMap(roles));
    }

    private static boolean qualifiesAsCaptain(NavalCareerProfile p, VesselCrewRequirements req, String civId, NavalMissionType mission) {
        if (!p.isAdult() || p.healthRatio() < 0.35) {
            return false;
        }
        if (mission.isHostileMission() && !p.hasQualification(NavalQualification.NAVAL_COMBAT)) {
            return false;
        }
        if (req.captainQualifications().contains(NavalQualification.LARGE_SHIP_OPERATION)) {
            return p.hasQualification(NavalQualification.LARGE_SHIP_OPERATION)
                && p.hasQualification(NavalQualification.NAVAL_COMMAND);
        }
        if (req.captainQualifications().contains(NavalQualification.SAIL_OPERATION)) {
            return p.hasQualification(NavalQualification.SAIL_OPERATION)
                && (p.permanentProfession().isCaptainProfession()
                || p.permanentProfession() == NavalProfession.NAVIGATOR
                || p.permanentProfession() == NavalProfession.PIRATE
                || p.permanentProfession() == NavalProfession.SAILOR
                || p.permanentProfession() == NavalProfession.MARITIME_MERCHANT
                || (p.permanentProfession() == NavalProfession.LAND_WARRIOR && mission.isCombatCapable()));
        }
        // Small river / coastal canoe: trader/explorer/fisherman with CANOE_OPERATION can command their own craft!
        return p.hasQualification(NavalQualification.CANOE_OPERATION) || p.hasQualification(NavalQualification.ROWING);
    }

    private static boolean qualifiesForSupportRole(NavalCareerProfile p, CrewRole role, VesselCrewRequirements req, NavalMissionType mission) {
        if (!p.isAdult() || p.healthRatio() < 0.30 || p.permanentProfession().isCaptainProfession()) {
            return false;
        }
        if (role == CrewRole.WARRIOR || (role == CrewRole.GUARD && mission.isHostileMission())) {
            return p.hasQualification(NavalQualification.MILITARY_EMBARKATION)
                || p.hasQualification(NavalQualification.NAVAL_COMBAT);
        }
        if (role == CrewRole.GUARD) {
            return p.hasQualification(NavalQualification.MILITARY_EMBARKATION)
                || p.hasQualification(NavalQualification.NAVAL_COMBAT)
                || p.hasAllQualifications(req.supportCrewQualifications());
        }
        if (role == CrewRole.BOATSWAIN) {
            return p.permanentProfession() == NavalProfession.BOATSWAIN
                || (p.hasQualification(NavalQualification.SAIL_OPERATION) && p.hasQualification(NavalQualification.CARGO_HANDLING));
        }
        if (role == CrewRole.NAVIGATOR) {
            return p.permanentProfession() == NavalProfession.NAVIGATOR
                || p.hasQualification(NavalQualification.COASTAL_NAVIGATION)
                || p.hasQualification(NavalQualification.OCEAN_NAVIGATION);
        }
        return p.hasAllQualifications(req.supportCrewQualifications())
            || p.hasQualification(NavalQualification.ROWING)
            || p.hasQualification(NavalQualification.SAIL_OPERATION);
    }

    private static List<CrewRole> planMissionCrewSlots(NavalMissionType mission, VesselCrewRequirements req, String civId, int additionalSlots) {
        List<CrewRole> slots = new ArrayList<>();
        if (additionalSlots <= 0) {
            return slots;
        }
        if (req.requiresBoatswain()) {
            slots.add(CrewRole.BOATSWAIN);
        }
        if (req.recommendsNavigator() && slots.size() < additionalSlots) {
            slots.add(CrewRole.NAVIGATOR);
        }
        while (slots.size() < additionalSlots) {
            CrewRole next = switch (mission) {
                case FISHING -> CrewRole.FISHERMAN;
                case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE -> slots.stream().noneMatch(r -> r == CrewRole.MERCHANT) ? CrewRole.MERCHANT : (req.captainQualifications().contains(NavalQualification.SAIL_OPERATION) ? CrewRole.SAILOR : CrewRole.ROWER);
                case MILITARY_TRANSPORT, COASTAL_RAID -> CrewRole.WARRIOR;
                case PIRATE_CRUISE, NAVAL_INTERCEPTION -> slots.size() % 2 == 0 ? CrewRole.GUARD : CrewRole.SAILOR;
                case CONVOY_ESCORT, DEFENSIVE_PATROL -> CrewRole.GUARD;
                case EXPLORATION -> CrewRole.EXPLORER;
                case REPAIR_AND_RESUPPLY -> CrewRole.REPAIRER;
                default -> req.captainQualifications().contains(NavalQualification.SAIL_OPERATION) ? CrewRole.SAILOR : CrewRole.ROWER;
            };
            slots.add(next);
        }
        return slots;
    }

    private static double scoreCandidate(
        NavalCareerProfile p,
        CrewRole role,
        NavalMissionType mission,
        VesselCrewRequirements req,
        NavalVesselRecord vessel,
        double distanceBlocks
    ) {
        double qualMatch = p.hasAllQualifications(role.isDriverSeat() ? req.captainQualifications() : req.supportCrewQualifications()) ? 45.0 : 12.0;
        double profMatch = professionAffinity(p.permanentProfession(), role, mission);
        double relevantExp = p.skills().level(NavalSkillComponent.primarySkillFor(p.permanentProfession())) * 10.0;
        if (role.isDriverSeat()) {
            relevantExp += p.skills().level(NavalSkillComponent.Skill.LEADERSHIP) * 14.0;
        }
        double availability = p.currentShipId() == null ? 20.0 : -100.0;
        double leadershipCompatibility = role.isDriverSeat() ? p.loyalty() * 18.0 : p.loyalty() * 8.0;
        double vesselBondBonus = vessel.shipId().equals(p.bondedVesselId()) ? 24.0 : 0.0;
        double travelCost = Math.min(25.0, distanceBlocks * 0.65);
        // Protect critical shore artisans from abandoning workshops/dockyards unless strictly necessary (Section 14)
        double settlementWorkforceImpact = p.isShoreArtisan() && role != CrewRole.REPAIRER ? 85.0 : 0.0;

        return qualMatch + profMatch + relevantExp + availability + leadershipCompatibility + vesselBondBonus - travelCost - settlementWorkforceImpact;
    }

    private static double professionAffinity(NavalProfession prof, CrewRole role, NavalMissionType mission) {
        return switch (role) {
            case CAPTAIN -> switch (prof) {
                case MERCHANT_CAPTAIN -> mission.isCargoMission() ? 55.0 : 35.0;
                case WARSHIP_CAPTAIN -> mission.isCombatCapable() ? 55.0 : 30.0;
                case PIRATE_CAPTAIN -> mission.isHostileMission() ? 55.0 : 25.0;
                case NAVIGATOR -> 32.0;
                case CANOEIST, RIVER_MERCHANT, MARITIME_MERCHANT, FISHERMAN -> 28.0;
                default -> 16.0;
            };
            case FISHERMAN -> prof == NavalProfession.FISHERMAN ? 42.0 : (prof == NavalProfession.CANOEIST ? 22.0 : 8.0);
            case MERCHANT -> (prof == NavalProfession.RIVER_MERCHANT || prof == NavalProfession.MARITIME_MERCHANT) ? 45.0 : 10.0;
            case NAVIGATOR -> prof == NavalProfession.NAVIGATOR ? 48.0 : (prof == NavalProfession.NAVAL_EXPLORER ? 30.0 : 8.0);
            case EXPLORER -> prof == NavalProfession.NAVAL_EXPLORER ? 45.0 : (prof == NavalProfession.NAVIGATOR ? 32.0 : 12.0);
            case BOATSWAIN -> prof == NavalProfession.BOATSWAIN ? 50.0 : 15.0;
            case WARRIOR -> prof == NavalProfession.LAND_WARRIOR ? 52.0 : (prof == NavalProfession.WARSHIP_CAPTAIN ? 24.0 : 6.0);
            case GUARD -> (prof == NavalProfession.PIRATE || prof == NavalProfession.LAND_WARRIOR || prof == NavalProfession.SAILOR) ? 35.0 : 10.0;
            case SAILOR -> prof == NavalProfession.SAILOR ? 40.0 : (prof == NavalProfession.PIRATE ? 28.0 : 12.0);
            case ROWER -> prof == NavalProfession.CANOEIST ? 42.0 : (prof == NavalProfession.FISHERMAN ? 22.0 : 14.0);
            default -> 15.0;
        };
    }

    /**
     * Promote or substitute qualified successor when a captain, boatswain, or master artisan is lost (Section 21).
     */
    public @Nullable UUID resolveSuccessionOnLoss(
        NavalSettlementRecord settlement,
        @Nullable NavalVesselRecord affectedVessel,
        UUID lostNpcId,
        long nowTick
    ) {
        NavalCareerProfile lost = this.profiles.get(lostNpcId);
        if (lost != null) {
            lost.clearTemporaryDuty(nowTick);
        }
        removeProfile(lostNpcId);
        if (settlement == null) {
            return null;
        }
        List<NavalCareerProfile> pool = profilesInSettlement(settlement.settlementId());
        if (affectedVessel == null) {
            return null;
        }
        VesselCrewRequirements req = VesselCrewRequirements.forShipType(affectedVessel.shipTypeId(), affectedVessel.missionType());

        // Prefer existing senior crew aboard same vessel first, then idle qualified settlement candidates
        NavalCareerProfile best = null;
        double bestScore = -1e9;
        for (NavalCareerProfile p : pool) {
            if (!p.isAdult() || p.isShoreArtisan()) continue;
            if (affectedVessel.missionType() != null && affectedVessel.missionType().isHostileMission()
                && !p.hasQualification(NavalQualification.NAVAL_COMBAT)) continue;
            boolean alreadyCap = qualifiesAsCaptain(p, req, settlement.civilizationId(),
                affectedVessel.missionType() != null ? affectedVessel.missionType() : NavalMissionType.COASTAL_TRADE);
            boolean canPromoteMate = (affectedVessel.crewIds().containsKey(p.npcId()) || p.permanentProfession() == NavalProfession.SAILOR
                || p.permanentProfession() == NavalProfession.NAVIGATOR || p.permanentProfession() == NavalProfession.BOATSWAIN
                || p.permanentProfession() == NavalProfession.LAND_WARRIOR || p.permanentProfession() == NavalProfession.PIRATE)
                && NavalWorkforcePlanner.eligibleForCaptainPromotion(p, settlement.civilizationId());
            if (!alreadyCap && !canPromoteMate) {
                continue;
            }
            double s = p.skills().level(NavalSkillComponent.Skill.LEADERSHIP) * 20.0
                + p.loyalty() * 15.0
                + (affectedVessel.crewIds().containsKey(p.npcId()) ? 45.0 : 0.0)
                + (p.permanentProfession().isCaptainProfession() ? 35.0 : 0.0)
                + (p.permanentProfession() == NavalProfession.BOATSWAIN ? 20.0 : 0.0);
            if (s > bestScore) {
                bestScore = s;
                best = p;
            }
        }
        if (best != null) {
            String civ = CulturalNavalProfile.normalizeCultureKey(settlement.civilizationId());
            if ("pirate".equals(civ) && !best.permanentProfession().isCaptainProfession()) {
                best.setPermanentProfession(NavalProfession.PIRATE_CAPTAIN, nowTick, "sucessao_comando");
            } else if ("nordic".equals(civ) && affectedVessel.missionType() != null && affectedVessel.missionType().isCombatCapable()
                && !best.permanentProfession().isCaptainProfession()) {
                best.setPermanentProfession(NavalProfession.WARSHIP_CAPTAIN, nowTick, "sucessao_comando");
            } else if (!best.permanentProfession().isCaptainProfession() && req.minimumCrew() >= 2) {
                best.setPermanentProfession(NavalProfession.MERCHANT_CAPTAIN, nowTick, "sucessao_comando");
            }
            best.grantQualification(NavalQualification.NAVAL_COMMAND, nowTick, "sucessao");
            best.bindToVessel(affectedVessel.shipId(), NavalCareerProfile.VesselLinkType.ASSIGNED_CAPTAIN);
            affectedVessel.setCaptainId(best.npcId());
            return best.npcId();
        }
        // No qualified captain found -> suspend mission cleanly & clear captain reference
        affectedVessel.setCaptainId(null);
        return null;
    }

    public boolean assignSupervisedTraining(
        NavalCareerProfile trainee,
        NavalProfession targetProf,
        @Nullable NavalQualification targetQual,
        @Nullable NavalCareerProfile mentor,
        String poiId,
        long nowTick
    ) {
        if (trainee == null || targetProf == null) {
            return false;
        }
        if (!trainee.isAdult() && targetProf.isCombatOrHazardous()) {
            return false; // Children never train into dangerous military/pirate assignments
        }
        int required = mentor != null ? 800 : 1400;
        trainee.setActiveTraining(new NavalCareerProfile.TrainingAssignment(
            targetProf, targetQual, mentor != null ? mentor.npcId() : null, poiId, nowTick, 0, required));
        trainee.recordHistory(nowTick, "Treino->" + targetProf.id());
        return true;
    }

    public boolean progressTrainingFromPractice(NavalCareerProfile trainee, long nowTick, int ticksToAdd) {
        if (trainee == null || trainee.activeTraining() == null || ticksToAdd <= 0) {
            return false;
        }
        NavalCareerProfile.TrainingAssignment cur = trainee.activeTraining();
        int nextProgress = cur.progressTicks() + ticksToAdd;
        if (nextProgress >= cur.requiredTicks()) {
            trainee.setActiveTraining(null);
            if (cur.targetQualification() != null) {
                trainee.grantQualification(cur.targetQualification(), nowTick, "treinamento");
            }
            if (trainee.isAdult() && cur.targetProfession() != NavalProfession.NONE && !cur.targetProfession().isCombatOrHazardous()
                || (trainee.isAdult() && trainee.skills().highestLevel() >= 2)) {
                trainee.setPermanentProfession(cur.targetProfession(), nowTick, "conclusao_treinamento");
            }
            return true;
        }
        trainee.setActiveTraining(new NavalCareerProfile.TrainingAssignment(
            cur.targetProfession(), cur.targetQualification(), cur.mentorNpcId(),
            cur.trainingPoiId(), cur.startedTick(), nextProgress, cur.requiredTicks()));
        return false;
    }

    public void queueBuildOrder(NavalSettlementRecord settlement, String shipTypeId) {
        if (settlement == null || shipTypeId == null) {
            return;
        }
        CulturalShipDefinition def = CulturalShipCatalog.get(shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId);
        int buildTime = def != null ? Math.max(120, def.dockyardBuildTime() / 5) : 300;
        this.buildOrders.add(new DockyardOrder(UUID.randomUUID(), settlement.settlementId(), shipTypeId, buildTime));
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag profs = new ListTag();
        for (NavalCareerProfile p : this.profiles.values()) {
            profs.add(p.save());
        }
        t.put("Profiles", profs);
        t.put("Pois", this.poiRegistry.save());
        ListTag orders = new ListTag();
        for (DockyardOrder o : this.buildOrders) {
            orders.add(o.save());
        }
        t.put("Orders", orders);
        return t;
    }

    public void load(CompoundTag t) {
        clear();
        if (t == null) {
            return;
        }
        ListTag profs = t.getList("Profiles", Tag.TAG_COMPOUND);
        for (int i = 0; i < profs.size(); i++) {
            NavalCareerProfile p = NavalCareerProfile.load(profs.getCompound(i));
            this.profiles.put(p.npcId(), p);
            indexMember(p.homeSettlementId(), p.npcId());
        }
        if (t.contains("Pois")) {
            this.poiRegistry.load(t.getCompound("Pois"));
        }
        ListTag orders = t.getList("Orders", Tag.TAG_COMPOUND);
        for (int i = 0; i < orders.size(); i++) {
            this.buildOrders.add(DockyardOrder.load(orders.getCompound(i)));
        }
    }
}
