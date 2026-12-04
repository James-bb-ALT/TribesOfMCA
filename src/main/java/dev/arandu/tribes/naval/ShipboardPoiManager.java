package dev.arandu.tribes.naval;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Ship-entity-bound POI manager and 3-tier local deck navigation graph:
 * - Level A: station offsets only (fallback / tiny craft)
 * - Level B: validated seat/station graph (canoes & river boats)
 * - Level C: multi-node walkable local deck graph on large vessels (moving safely inside ship bounds)
 * Transforms local ship coordinates (right, up, forward) into live world positions without spawning blocks.
 */
public final class ShipboardPoiManager {
    public enum NavigationLevel {
        LEVEL_A_SEAT_ONLY,
        LEVEL_B_STATION_GRAPH,
        LEVEL_C_WALKABLE_DECK
    }

    public enum ShipboardPoiType {
        HELM("leme", 0.0, 1.1, -3.2),
        CAPTAIN_QUARTERS("camarote", 0.0, 1.3, -4.4),
        MAIN_DECK_CENTER("conves_central", 0.0, 1.0, 0.0),
        CARGO_HOLD("porao_carga", 0.0, 0.6, 1.8),
        CRAFTING_STATION("bancada", -1.1, 1.0, -1.2),
        FURNACE_STATION("fornalha", 1.1, 1.0, -1.2),
        SMOKER_STATION("cozinha", 1.1, 1.0, 0.8),
        HAMMOCK_BERTH("rede", -1.1, 1.0, 1.2),
        REPAIR_BENCH("carpintaria", 0.0, 1.0, 3.2),
        CANNON_PORT("canhao_bombordo", -1.6, 1.0, 0.4),
        CANNON_STARBOARD("canhao_estibordo", 1.6, 1.0, 0.4),
        LOOKOUT_BOW("proa_vigia", 0.0, 1.2, 4.5);

        public final String id;
        public final double defaultRight;
        public final double defaultUp;
        public final double defaultForward;

        ShipboardPoiType(String id, double right, double up, double forward) {
            this.id = id;
            this.defaultRight = right;
            this.defaultUp = up;
            this.defaultForward = forward;
        }
    }

    public record LocalDeckNode(ShipboardPoiType poi, double localRight, double localUp, double localForward, List<ShipboardPoiType> neighbors) {
        public Vec3 toWorldPos(double shipX, double shipY, double shipZ, float shipYawDeg) {
            double rad = Math.toRadians(shipYawDeg);
            // Minecraft yaw 0 faces +Z (south): forward = (-sin, 0, cos), right = (-cos, 0, -sin)
            double fwdX = -Math.sin(rad);
            double fwdZ = Math.cos(rad);
            double rightX = -Math.cos(rad);
            double rightZ = -Math.sin(rad);
            return new Vec3(
                shipX + fwdX * localForward + rightX * localRight,
                shipY + localUp,
                shipZ + fwdZ * localForward + rightZ * localRight
            );
        }
    }

    private ShipboardPoiManager() {}

    public static NavigationLevel resolveNavigationLevel(String shipTypeId) {
        if (!OptionalNavalIntegration.capabilities().shipboardDeckWalkingActive()) {
            return NavigationLevel.LEVEL_A_SEAT_ONLY;
        }
        String t = shipTypeId == null ? "" : shipTypeId.toLowerCase(Locale.ROOT);
        if (t.contains("galleon") || t.contains("frigate") || t.contains("brigantine")
            || t.contains("schooner") || t.contains("sloop") || t.contains("drakkar")
            || t.contains("longship") || t.contains("knarr") || t.contains("snekkja")
            || t.contains("maya_covered_merchant_canoe") || t.contains("hausa_river_merchant")) {
            return NavigationLevel.LEVEL_C_WALKABLE_DECK;
        }
        if (t.contains("medium") || t.contains("large") || t.contains("collective") || t.contains("abara") || t.contains("travel")) {
            return NavigationLevel.LEVEL_B_STATION_GRAPH;
        }
        return NavigationLevel.LEVEL_A_SEAT_ONLY;
    }

    public static Map<ShipboardPoiType, LocalDeckNode> buildDeckGraph(String shipTypeId) {
        double scale = hullScale(shipTypeId);
        Map<ShipboardPoiType, LocalDeckNode> nodes = new EnumMap<>(ShipboardPoiType.class);
        registerNode(nodes, ShipboardPoiType.MAIN_DECK_CENTER, scale,
            List.of(ShipboardPoiType.HELM, ShipboardPoiType.CARGO_HOLD, ShipboardPoiType.CRAFTING_STATION,
                ShipboardPoiType.FURNACE_STATION, ShipboardPoiType.SMOKER_STATION, ShipboardPoiType.HAMMOCK_BERTH,
                ShipboardPoiType.CANNON_PORT, ShipboardPoiType.CANNON_STARBOARD, ShipboardPoiType.REPAIR_BENCH));
        registerNode(nodes, ShipboardPoiType.HELM, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.CAPTAIN_QUARTERS));
        registerNode(nodes, ShipboardPoiType.CAPTAIN_QUARTERS, scale, List.of(ShipboardPoiType.HELM));
        registerNode(nodes, ShipboardPoiType.CARGO_HOLD, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.REPAIR_BENCH));
        registerNode(nodes, ShipboardPoiType.CRAFTING_STATION, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.HAMMOCK_BERTH));
        registerNode(nodes, ShipboardPoiType.FURNACE_STATION, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.SMOKER_STATION));
        registerNode(nodes, ShipboardPoiType.SMOKER_STATION, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.FURNACE_STATION));
        registerNode(nodes, ShipboardPoiType.HAMMOCK_BERTH, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.CRAFTING_STATION));
        registerNode(nodes, ShipboardPoiType.REPAIR_BENCH, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER, ShipboardPoiType.LOOKOUT_BOW, ShipboardPoiType.CARGO_HOLD));
        registerNode(nodes, ShipboardPoiType.CANNON_PORT, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER));
        registerNode(nodes, ShipboardPoiType.CANNON_STARBOARD, scale, List.of(ShipboardPoiType.MAIN_DECK_CENTER));
        registerNode(nodes, ShipboardPoiType.LOOKOUT_BOW, scale, List.of(ShipboardPoiType.REPAIR_BENCH));
        return nodes;
    }

    public static List<ShipboardPoiType> findLocalPath(
        Map<ShipboardPoiType, LocalDeckNode> graph,
        ShipboardPoiType from,
        ShipboardPoiType to
    ) {
        if (from == to) return List.of(to);
        Queue<ShipboardPoiType> q = new ArrayDeque<>();
        Map<ShipboardPoiType, ShipboardPoiType> parent = new EnumMap<>(ShipboardPoiType.class);
        q.add(from);
        parent.put(from, from);
        while (!q.isEmpty()) {
            ShipboardPoiType cur = q.poll();
            if (cur == to) {
                LinkedList<ShipboardPoiType> path = new LinkedList<>();
                ShipboardPoiType step = to;
                while (step != from) {
                    path.addFirst(step);
                    step = parent.get(step);
                }
                path.addFirst(from);
                return path;
            }
            LocalDeckNode node = graph.get(cur);
            if (node == null) continue;
            for (ShipboardPoiType nb : node.neighbors()) {
                if (!parent.containsKey(nb)) {
                    parent.put(nb, cur);
                    q.add(nb);
                }
            }
        }
        return List.of(from, to);
    }

    /**
     * Advances a loaded NPC smoothly along the Level C walkable deck graph of a real vessel,
     * applying `smallships.stay_on_deck` tag and clamping movement inside valid hull coordinates.
     * Returns the projected world position after this step.
     */
    public static @Nullable Vec3 stepDeckCrewMovement(
        @Nullable ServerLevel level,
        String shipTypeId,
        double shipX,
        double shipY,
        double shipZ,
        float shipYawDeg,
        @Nullable Mob npc,
        ShipboardPoiType targetPoi,
        double maxStepBlocks
    ) {
        NavigationLevel navLvl = resolveNavigationLevel(shipTypeId);
        Map<ShipboardPoiType, LocalDeckNode> graph = buildDeckGraph(shipTypeId);
        LocalDeckNode targetNode = graph.getOrDefault(targetPoi, graph.get(ShipboardPoiType.MAIN_DECK_CENTER));
        Vec3 dest = targetNode.toWorldPos(shipX, shipY, shipZ, shipYawDeg);

        if (npc == null) {
            return dest;
        }
        npc.addTag("smallships.stay_on_deck");
        if (navLvl == NavigationLevel.LEVEL_A_SEAT_ONLY) {
            return dest;
        }

        if (npc.isPassenger()) {
            npc.stopRiding();
        }
        Vec3 current = npc.position();
        Vec3 diff = dest.subtract(current);
        double dist = Math.hypot(diff.x, diff.z);
        Vec3 next;
        if (dist <= maxStepBlocks) {
            next = dest;
        } else {
            double frac = maxStepBlocks / dist;
            next = new Vec3(current.x + diff.x * frac, dest.y, current.z + diff.z * frac);
        }
        npc.moveTo(next.x, next.y, next.z, shipYawDeg, 0.0F);
        npc.setDeltaMovement(Vec3.ZERO);
        npc.setOnGround(true);
        return next;
    }

    public static BlockPos poiWorldBlockPos(String shipTypeId, double shipX, double shipY, double shipZ, float shipYawDeg, ShipboardPoiType poi) {
        LocalDeckNode node = buildDeckGraph(shipTypeId).get(poi);
        Vec3 v = node != null ? node.toWorldPos(shipX, shipY, shipZ, shipYawDeg) : new Vec3(shipX, shipY + 1.0, shipZ);
        return BlockPos.containing(v);
    }

    private static void registerNode(
        Map<ShipboardPoiType, LocalDeckNode> map,
        ShipboardPoiType type,
        double scale,
        List<ShipboardPoiType> neighbors
    ) {
        map.put(type, new LocalDeckNode(type, type.defaultRight * scale, type.defaultUp, type.defaultForward * scale, neighbors));
    }

    private static double hullScale(String shipTypeId) {
        String t = shipTypeId == null ? "" : shipTypeId.toLowerCase(Locale.ROOT);
        if (t.contains("galleon") || t.contains("drakkar")) return 1.85;
        if (t.contains("frigate") || t.contains("brigantine") || t.contains("longship")) return 1.45;
        if (t.contains("schooner") || t.contains("snekkja") || t.contains("maya_covered")) return 1.15;
        if (t.contains("sloop") || t.contains("knarr") || t.contains("hausa_river_merchant")) return 0.90;
        return 0.65;
    }
}
