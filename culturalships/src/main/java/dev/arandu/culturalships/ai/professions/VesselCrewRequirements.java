package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.NavalMissionType;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import dev.arandu.culturalships.registry.CulturalShipDefinition;
import dev.arandu.culturalships.registry.PropulsionKind;

import java.util.EnumSet;
import java.util.Set;

/**
 * Explicit separation between minimum movement crew, recommended operational crew,
 * and total passenger seat capacity, alongside required captain/crew qualifications.
 */
public record VesselCrewRequirements(
    String shipTypeId,
    int minimumCrew,
    int recommendedCrew,
    int maxPassengers,
    boolean requiresBoatswain,
    boolean recommendsNavigator,
    Set<NavalQualification> captainQualifications,
    Set<NavalQualification> supportCrewQualifications
) {
    public static VesselCrewRequirements forShipType(String shipTypeId, NavalMissionType mission) {
        String id = shipTypeId != null ? shipTypeId : "";
        CulturalShipDefinition def = findDef(id);

        int totalSeats = def != null && def.seatCount() > 0 ? def.seatCount() : inferSeats(id);
        PropulsionKind prop = def != null ? def.propulsion() : inferPropulsion(id);
        double len = def != null ? def.targetLengthBlocks() : inferLength(id);

        int minCrew;
        int recCrew;
        boolean boatswain = false;
        boolean navigator = false;

        if (id.contains("galleon")) {
            minCrew = 5;
            recCrew = 16;
            boatswain = true;
            navigator = true;
        } else if (id.contains("frigate")) {
            minCrew = 4;
            recCrew = 12;
            boatswain = true;
            navigator = true;
        } else if (id.contains("brigantine") || id.contains("brigg")) {
            minCrew = 3;
            recCrew = 8;
            boatswain = true;
            navigator = true;
        } else if (id.contains("drakkar")) {
            minCrew = 3;
            recCrew = 12;
            boatswain = true;
            navigator = true;
        } else if (id.contains("longship")) {
            minCrew = 2;
            recCrew = 8;
            navigator = true;
        } else if (id.contains("schooner") || id.contains("knarr") || id.contains("snekkja")) {
            minCrew = 2;
            recCrew = 6;
            navigator = id.contains("knarr");
        } else if (id.contains("sloop") || id.contains("karvi") || id.contains("covered_merchant_canoe") || id.contains("merchant_canoe") || id.contains("river_merchant")) {
            minCrew = 2;
            recCrew = Math.min(6, Math.max(2, totalSeats / 2));
            navigator = id.contains("covered_merchant_canoe");
        } else if (id.contains("igara_large") || id.contains("collective_canoe") || id.contains("abara") || len >= 6.5) {
            minCrew = 1;
            recCrew = Math.min(4, Math.max(2, totalSeats / 2));
        } else {
            // Small canoes, fishing boats, dinghies (1 person can operate & accumulate duties)
            minCrew = 1;
            recCrew = 1;
        }

        if (totalSeats > 0) {
            minCrew = Math.min(minCrew, Math.max(1, totalSeats));
            recCrew = Math.min(recCrew, Math.max(minCrew, totalSeats));
        }
        int maxPassengers = Math.max(1, Math.max(totalSeats - minCrew, minCrew == 1 && totalSeats <= 2 ? 1 : totalSeats / 2));

        EnumSet<NavalQualification> capQuals = EnumSet.noneOf(NavalQualification.class);
        EnumSet<NavalQualification> crewQuals = EnumSet.noneOf(NavalQualification.class);

        if (prop.hasSails()) {
            capQuals.add(NavalQualification.SAIL_OPERATION);
            crewQuals.add(NavalQualification.SAIL_OPERATION);
        } else {
            capQuals.add(NavalQualification.CANOE_OPERATION);
            crewQuals.add(NavalQualification.ROWING);
        }

        if (len >= 9.0 || id.contains("galleon") || id.contains("frigate") || id.contains("brig") || id.contains("drakkar")) {
            capQuals.add(NavalQualification.LARGE_SHIP_OPERATION);
            capQuals.add(NavalQualification.NAVAL_COMMAND);
            capQuals.add(NavalQualification.OCEAN_NAVIGATION);
        } else if (prop.hasSails()) {
            capQuals.add(NavalQualification.COASTAL_NAVIGATION);
        } else {
            capQuals.add(NavalQualification.RIVER_NAVIGATION);
        }

        if (mission != null) {
            switch (mission) {
                case FISHING -> crewQuals.add(NavalQualification.FISHING);
                case RIVER_TRADE, COASTAL_TRADE, OCEAN_TRADE -> capQuals.add(NavalQualification.NAVAL_TRADE);
                case MILITARY_TRANSPORT, COASTAL_RAID -> {
                    capQuals.add(NavalQualification.NAVAL_COMBAT);
                    crewQuals.add(NavalQualification.MILITARY_EMBARKATION);
                }
                case PIRATE_CRUISE, NAVAL_INTERCEPTION -> {
                    capQuals.add(NavalQualification.NAVAL_COMBAT);
                    crewQuals.add(NavalQualification.NAVAL_COMBAT);
                }
                default -> {
                }
            }
        }

        return new VesselCrewRequirements(
            id,
            minCrew,
            recCrew,
            maxPassengers,
            boatswain,
            navigator,
            Set.copyOf(capQuals),
            Set.copyOf(crewQuals)
        );
    }

    private static CulturalShipDefinition findDef(String shipTypeId) {
        if (shipTypeId == null || shipTypeId.isBlank()) {
            return null;
        }
        String strip = shipTypeId.contains(":") ? shipTypeId.substring(shipTypeId.indexOf(':') + 1) : shipTypeId;
        CulturalShipDefinition direct = CulturalShipCatalog.get(strip);
        if (direct != null) {
            return direct;
        }
        for (CulturalShipDefinition d : CulturalShipCatalog.all()) {
            if (d.targetEntityId().toString().equals(shipTypeId) || d.id().equals(strip)) {
                return d;
            }
        }
        return null;
    }

    private static int inferSeats(String id) {
        if (id.contains("galleon")) return 48;
        if (id.contains("frigate")) return 24;
        if (id.contains("drakkar")) return 16;
        if (id.contains("brig")) return 16;
        if (id.contains("longship")) return 20;
        if (id.contains("schooner") || id.contains("knarr")) return 10;
        if (id.contains("sloop")) return 8;
        return 4;
    }

    private static PropulsionKind inferPropulsion(String id) {
        if (id.contains("longship") || id.contains("karvi") || id.contains("snekkja") || id.contains("drakkar") || id.contains("galley")) {
            return PropulsionKind.OAR_AND_SAIL;
        }
        if (id.contains("sloop") || id.contains("schooner") || id.contains("brig") || id.contains("frigate") || id.contains("galleon") || id.contains("knarr") || id.contains("cog")) {
            return PropulsionKind.SAIL;
        }
        return PropulsionKind.OAR;
    }

    private static double inferLength(String id) {
        if (id.contains("galleon")) return 16.5;
        if (id.contains("frigate")) return 13.2;
        if (id.contains("drakkar")) return 14.5;
        if (id.contains("longship")) return 11.5;
        if (id.contains("brig")) return 11.0;
        return 6.0;
    }
}
