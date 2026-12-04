package dev.arandu.tribes.living;

import java.util.Locale;

/**
 * Shared domain enumerations for Living Settlements, Autonomous Development & Adaptive Defense.
 */
public final class SettlementEnums {
    private SettlementEnums() {}

    public enum NeedType {
        HOUSING("housing"),
        HOUSING_URGENT("housing_urgent"),
        FOOD("food"),
        WATER("water"),
        STORAGE("storage"),
        PRODUCTION("production"),
        TRADE("trade"),
        INFRASTRUCTURE("infrastructure"),
        LANDSCAPING("landscaping"),
        SECURITY("security"),
        EXPANSION("expansion"),
        GUARDS("guards"),
        NAVAL_INFRASTRUCTURE("naval_infrastructure");

        public final String id;
        NeedType(String id) { this.id = id; }
    }

    public enum WorkOrderType {
        BUILD_STRUCTURE,
        UPGRADE_STRUCTURE,
        REPAIR_STRUCTURE,
        REBUILD_STRUCTURE,
        REMOVE_STRUCTURE,
        PREPARE_TERRAIN,
        BUILD_ROAD,
        REPAIR_ROAD,
        PLANT_TREE,
        REMOVE_CONFLICTING_TREE,
        LANDSCAPE_AREA,
        INSTALL_LIGHTING,
        BUILD_WALL,
        REPAIR_WALL,
        UPGRADE_WALL,
        HEIGHTEN_WALL,
        BUILD_GATE,
        REPAIR_GATE,
        BUILD_WATCHTOWER,
        EXPAND_PERIMETER,
        BUILD_DOCK,
        EXPAND_HARBOR,
        BUILD_SHIP,
        REPAIR_SHIP,
        RECRUIT_GUARD,
        EQUIP_GUARD,
        RESTORE_DEFENSIVE_POST;

        public boolean isDefenseOrRepairEmergency() {
            return switch (this) {
                case REPAIR_WALL, REPAIR_GATE, BUILD_WALL, BUILD_GATE, HEIGHTEN_WALL, UPGRADE_WALL,
                     BUILD_WATCHTOWER, RECRUIT_GUARD, EQUIP_GUARD, RESTORE_DEFENSIVE_POST -> true;
                default -> false;
            };
        }

        public boolean isCosmeticOrPrestige() {
            return switch (this) {
                case LANDSCAPE_AREA, PLANT_TREE, INSTALL_LIGHTING -> true;
                default -> false;
            };
        }
    }

    public enum WorkOrderState {
        PLANNED,
        APPROVED,
        WAITING_RESOURCES,
        WAITING_WORKERS,
        WAITING_DEPENDENCIES,
        PREPARING,
        IN_PROGRESS,
        PAUSED,
        VALIDATING,
        COMPLETED,
        CANCELLED,
        BLOCKED;

        public boolean isTerminal() {
            return this == COMPLETED || this == CANCELLED;
        }

        public boolean isActiveWork() {
            return !isTerminal();
        }
    }

    public enum ConstructionPhase {
        SITE_SURVEY,
        SITE_PREPARATION,
        VEGETATION_RESOLUTION,
        TERRAIN_ADAPTATION,
        FOUNDATION,
        STRUCTURAL_FRAME,
        WALLS,
        FLOORS,
        ROOF,
        INTERIOR,
        UTILITIES,
        DECORATION,
        ACCESS_ROADS,
        LANDSCAPING,
        FINAL_VALIDATION,
        POI_REGISTRATION
    }

    public enum DefenseDoctrine {
        AVOIDANT("avoidant"),
        PROTECTIVE("protective"),
        BALANCED("balanced"),
        MILITARIZED("militarized"),
        FORTIFIED("fortified"),
        MARITIME_DEFENSE("maritime_defense");

        public final String id;
        DefenseDoctrine(String id) { this.id = id; }

        public static DefenseDoctrine fromId(String raw) {
            if (raw == null || raw.isBlank()) return BALANCED;
            String clean = raw.trim().toLowerCase(Locale.ROOT);
            for (DefenseDoctrine d : values()) {
                if (d.id.equals(clean)) return d;
            }
            return BALANCED;
        }
    }

    public enum AlertState {
        PEACEFUL(0),
        WATCHFUL(1),
        ALERT(2),
        DEFENSIVE(3),
        UNDER_ATTACK(4),
        BREACHED(5),
        EMERGENCY(6),
        RECOVERY(2);

        public final int severityRank;
        AlertState(int severityRank) { this.severityRank = severityRank; }

        public boolean freezesCosmeticProjects() {
            return this == UNDER_ATTACK || this == BREACHED || this == EMERGENCY;
        }

        public boolean freezesExternalNonEssential() {
            return this == DEFENSIVE || this == UNDER_ATTACK || this == BREACHED || this == EMERGENCY;
        }
    }

    public enum ZoneType {
        ADMINISTRATIVE_TERRITORY,
        RESIDENTIAL_AREA,
        ECONOMIC_AREA,
        PROTECTED_CORE,
        ACTIVE_DEFENSIVE_PERIMETER,
        PLANNED_EXPANSION,
        EXTERNAL_WORK_AREA,
        PATROL_AREA,
        WATCHTOWER_AREA,
        AGRICULTURAL_OUTSKIRTS,
        NAVAL_AREA
    }

    public enum PerimeterVersionState {
        ACTIVE,
        PROPOSED,
        UNDER_CONSTRUCTION,
        VALIDATING,
        READY_TO_ACTIVATE,
        RETIRED
    }

    public enum IncidentType {
        WALL_CLIMBED,
        WALL_OVERTOPPED,
        WALL_DESTROYED,
        GATE_BREACHED,
        HOSTILE_INTRUSION,
        GUARD_KILLED,
        CIVILIAN_ATTACKED,
        TOWER_ATTACKED,
        NAVAL_INTRUSION,
        REPEATED_THREAT,
        UNRESOLVED_DAMAGE
    }

    public enum TowerKind {
        WALL_TOWER,
        CORNER_TOWER,
        GATE_TOWER,
        INTERNAL_WATCHTOWER,
        EXTERNAL_WATCHTOWER,
        COASTAL_WATCHTOWER,
        ROAD_OUTPOST,
        SIGNAL_TOWER;

        public boolean extendsSpawnProtectionCore() {
            // Isolated external towers provide lookout/early warning without artificially expanding safe core spawn zones.
            return this == WALL_TOWER || this == CORNER_TOWER || this == GATE_TOWER || this == INTERNAL_WATCHTOWER;
        }
    }

    public enum TraversalStrategy {
        HILBERT,
        LINEAR,
        LAYER_BASED,
        DEPENDENCY_BASED
    }

    public enum SimulationLod {
        LOD_0_PHYSICAL_FULL,
        LOD_1_INTERMEDIATE,
        LOD_2_STRATEGIC_UNLOADED
    }
}
