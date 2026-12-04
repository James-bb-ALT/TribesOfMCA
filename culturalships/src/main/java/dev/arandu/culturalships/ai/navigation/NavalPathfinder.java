package dev.arandu.culturalships.ai.navigation;

import dev.arandu.culturalships.ai.model.NavigabilityProfile;
import net.minecraft.world.phys.Vec3;

import java.util.*;

/**
 * 3-tier Hierarchical Naval Pathfinder:
 * Level 1: Coarse sector graph (HPA*) over 16x16 water sectors.
 * Level 2: Tactical A* over 2-block / 3-block water grid respecting full hull width, draft, mast clearance, and risks.
 * Level 3: Swept corridor line-of-sight smoothing for open water & natural turning arcs.
 */
public final class NavalPathfinder {
    public record ThreatZone(double x, double z, double radius, double penalty) {
    }

    public record RouteCostContext(
        double riskMultiplier,
        List<ThreatZone> hazardZones,
        int maxStrategicNodes,
        int maxTacticalNodes
    ) {
        public static RouteCostContext standard() {
            return new RouteCostContext(1.0, List.of(), 900, 1400);
        }

        public double dangerPenaltyAt(double x, double z) {
            if (this.hazardZones.isEmpty()) {
                return 0.0;
            }
            double sum = 0.0;
            for (ThreatZone zone : this.hazardZones) {
                double dx = x - zone.x();
                double dz = z - zone.z();
                double r2 = zone.radius() * zone.radius();
                double d2 = dx * dx + dz * dz;
                if (d2 <= r2) {
                    double factor = 1.0 - Math.sqrt(d2) / Math.max(1.0, zone.radius());
                    sum += zone.penalty() * factor * this.riskMultiplier;
                }
            }
            return sum;
        }
    }

    public record PathResult(
        boolean success,
        List<Vec3> waypoints,
        int nodesExpanded,
        String failureReason
    ) {
        public static PathResult failed(String reason, int nodes) {
            return new PathResult(false, List.of(), nodes, reason);
        }
    }

    private NavalPathfinder() {
    }

    /**
     * Find a navigable, volume-validated water route from start to goal.
     */
    public static PathResult findRoute(
        WaterNavigationGraph graph,
        double startX,
        double startZ,
        double goalX,
        double goalZ,
        double waterSurfaceY,
        NavigabilityProfile profile,
        RouteCostContext costContext
    ) {
        WaterGridView grid = graph.grid();
        RouteCostContext ctx = costContext != null ? costContext : RouteCostContext.standard();

        // Fast open-ocean / clear corridor shortcut before allocating any A* open sets
        if (ctx.hazardZones().isEmpty() && NavigabilityValidator.hasClearSweptCorridor(grid, startX, startZ, goalX, goalZ, profile)) {
            return new PathResult(
                true,
                List.of(new Vec3(goalX, waterSurfaceY, goalZ)),
                1,
                ""
            );
        }

        int gridStep = profile.hullWidth() >= 3.2 ? 3 : 2;
        int sx = snap(startX, gridStep);
        int sz = snap(startZ, gridStep);
        int gx = snap(goalX, gridStep);
        int gz = snap(goalZ, gridStep);

        // Ensure endpoints sit in navigable clearance or find nearest valid approach cell within 10 blocks
        int[] validStart = nearestValidCell(grid, sx, sz, gridStep, profile, 12);
        int[] validGoal = nearestValidCell(grid, gx, gz, gridStep, profile, 12);
        if (validStart == null) {
            return PathResult.failed("START_BLOCKED_OR_SHALLOW", 0);
        }
        if (validGoal == null) {
            return PathResult.failed("GOAL_BLOCKED_OR_SHALLOW", 0);
        }

        int totalExpanded = 0;
        double directDist = Math.hypot(validGoal[0] - validStart[0], validGoal[1] - validStart[1]);

        // For long routes (>96b), run Level 1 HPA* over 16x16 sectors to guide tactical window
        List<Vec3> sectorAnchors = null;
        if (directDist > 96.0) {
            List<int[]> sectors = findStrategicSectorChain(
                graph,
                validStart[0] >> 4,
                validStart[1] >> 4,
                validGoal[0] >> 4,
                validGoal[1] >> 4,
                profile,
                ctx
            );
            totalExpanded += Math.min(ctx.maxStrategicNodes(), sectors != null ? sectors.size() * 4 : ctx.maxStrategicNodes());
            if (sectors == null || sectors.isEmpty()) {
                return PathResult.failed("DISCONNECTED_WATER_BASINS", totalExpanded);
            }
            sectorAnchors = new ArrayList<>();
            for (int i = 1; i < sectors.size() - 1; i++) {
                int[] sec = sectors.get(i);
                var sum = graph.sector(sec[0], sec[1]);
                sectorAnchors.add(new Vec3(sum.anchorX(), waterSurfaceY, sum.anchorZ()));
            }
            sectorAnchors.add(new Vec3(validGoal[0], waterSurfaceY, validGoal[1]));
        }

        List<Vec3> rawWaypoints = new ArrayList<>();
        if (sectorAnchors == null || sectorAnchors.size() <= 1) {
            AStarOutcome out = runTacticalAStar(
                grid, validStart[0], validStart[1], validGoal[0], validGoal[1],
                waterSurfaceY, gridStep, profile, ctx, ctx.maxTacticalNodes()
            );
            totalExpanded += out.expanded;
            if (!out.found) {
                return PathResult.failed("NO_NAVIGABLE_CHANNEL", totalExpanded);
            }
            rawWaypoints.addAll(out.points);
        } else {
            double curX = validStart[0];
            double curZ = validStart[1];
            int perLegBudget = Math.max(650, ctx.maxTacticalNodes() / Math.max(1, sectorAnchors.size()));
            for (int idx = 0; idx < sectorAnchors.size(); idx++) {
                Vec3 anchor = sectorAnchors.get(idx);
                boolean isFinalGoal = (idx == sectorAnchors.size() - 1);
                if (NavigabilityValidator.hasClearSweptCorridor(grid, curX, curZ, anchor.x, anchor.z, profile)) {
                    rawWaypoints.add(anchor);
                    curX = anchor.x;
                    curZ = anchor.z;
                    continue;
                }
                int[] legTarget = nearestValidCell(grid, snap(anchor.x, gridStep), snap(anchor.z, gridStep), gridStep, profile, 12);
                if (legTarget == null) {
                    if (isFinalGoal) {
                        rawWaypoints.clear();
                        break;
                    }
                    continue;
                }
                AStarOutcome out = runTacticalAStar(
                    grid, snap(curX, gridStep), snap(curZ, gridStep), legTarget[0], legTarget[1],
                    waterSurfaceY, gridStep, profile, ctx, isFinalGoal ? Math.max(perLegBudget, ctx.maxTacticalNodes()) : perLegBudget
                );
                totalExpanded += out.expanded;
                if (!out.found) {
                    if (isFinalGoal) {
                        rawWaypoints.clear();
                        break;
                    }
                    // Skip tight intermediate headland anchor and route toward next sector anchor
                    continue;
                }
                rawWaypoints.addAll(out.points);
                curX = legTarget[0];
                curZ = legTarget[1];
            }
            if (rawWaypoints.isEmpty()) {
                // Bounded coarse-step tactical rescue across coastline corners without abandoning open water channels
                AStarOutcome rescue = runTacticalAStar(
                    grid, validStart[0], validStart[1], validGoal[0], validGoal[1],
                    waterSurfaceY, Math.max(gridStep + 1, 3), profile, ctx, ctx.maxTacticalNodes() * 2
                );
                totalExpanded += rescue.expanded;
                if (!rescue.found) {
                    return PathResult.failed("BLOCKED_STRATEGIC_LEG", totalExpanded);
                }
                rawWaypoints.addAll(rescue.points);
            }
        }

        if (rawWaypoints.isEmpty()) {
            return PathResult.failed("EMPTY_ROUTE", totalExpanded);
        }

        // Replace last cell center with exact requested goal coordinate when swept clean
        int lastIdx = rawWaypoints.size() - 1;
        Vec3 lastPt = rawWaypoints.get(lastIdx);
        if (NavigabilityValidator.hasClearSweptCorridor(grid, lastPt.x, lastPt.z, goalX, goalZ, profile)) {
            rawWaypoints.set(lastIdx, new Vec3(goalX, waterSurfaceY, goalZ));
        }

        List<Vec3> smoothed = smoothWithSweptValidation(grid, new Vec3(startX, waterSurfaceY, startZ), rawWaypoints, profile);
        return new PathResult(true, smoothed, totalExpanded, "");
    }

    private static List<int[]> findStrategicSectorChain(
        WaterNavigationGraph graph,
        int startSx,
        int startSz,
        int goalSx,
        int goalSz,
        NavigabilityProfile profile,
        RouteCostContext ctx
    ) {
        final class SNode {
            final int sx, sz;
            final double g, f;
            final SNode parent;

            SNode(int sx, int sz, double g, double h, SNode parent) {
                this.sx = sx;
                this.sz = sz;
                this.g = g;
                this.f = g + h;
                this.parent = parent;
            }
        }

        PriorityQueue<SNode> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.f));
        Map<Long, Double> bestG = new HashMap<>();
        open.add(new SNode(startSx, startSz, 0.0, Math.hypot(goalSx - startSx, goalSz - startSz), null));
        bestG.put(pack(startSx, startSz), 0.0);

        int expanded = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};
        while (!open.isEmpty() && expanded < ctx.maxStrategicNodes()) {
            SNode cur = open.poll();
            if (cur.sx == goalSx && cur.sz == goalSz) {
                List<int[]> chain = new ArrayList<>();
                for (SNode n = cur; n != null; n = n.parent) {
                    chain.add(new int[]{n.sx, n.sz});
                }
                Collections.reverse(chain);
                return chain;
            }
            expanded++;
            for (int[] d : dirs) {
                int nx = cur.sx + d[0];
                int nz = cur.sz + d[1];
                if (!(nx == goalSx && nz == goalSz) && !graph.supportsSector(nx, nz, profile)) {
                    continue;
                }
                if (d[0] != 0 && d[1] != 0) {
                    if (!graph.supportsSector(cur.sx + d[0], cur.sz, profile)
                        || !graph.supportsSector(cur.sx, cur.sz + d[1], profile)) {
                        continue;
                    }
                }
                double stepCost = (d[0] == 0 || d[1] == 0) ? 1.0 : 1.414;
                double ng = cur.g + stepCost + ctx.dangerPenaltyAt((nx << 4) + 8, (nz << 4) + 8) * 0.1;
                long key = pack(nx, nz);
                if (ng < bestG.getOrDefault(key, Double.MAX_VALUE)) {
                    bestG.put(key, ng);
                    open.add(new SNode(nx, nz, ng, Math.hypot(goalSx - nx, goalSz - nz), cur));
                }
            }
        }
        return null;
    }

    private record AStarOutcome(boolean found, List<Vec3> points, int expanded) {
    }

    private static AStarOutcome runTacticalAStar(
        WaterGridView grid,
        int startX,
        int startZ,
        int goalX,
        int goalZ,
        double surfaceY,
        int step,
        NavigabilityProfile profile,
        RouteCostContext ctx,
        int maxNodes
    ) {
        final class Node {
            final int x, z;
            final double g, f;
            final Node parent;

            Node(int x, int z, double g, double h, Node parent) {
                this.x = x;
                this.z = z;
                this.g = g;
                this.f = g + h;
                this.parent = parent;
            }
        }

        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.f));
        Map<Long, Double> bestG = new HashMap<>();
        open.add(new Node(startX, startZ, 0.0, Math.hypot(goalX - startX, goalZ - startZ), null));
        bestG.put(pack(startX, startZ), 0.0);

        int expanded = 0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};

        while (!open.isEmpty() && expanded < maxNodes) {
            Node cur = open.poll();
            if (Math.hypot(goalX - cur.x, goalZ - cur.z) <= step * 1.45) {
                List<Vec3> path = new ArrayList<>();
                path.add(new Vec3(goalX, surfaceY, goalZ));
                for (Node n = cur; n.parent != null; n = n.parent) {
                    path.add(new Vec3(n.x, surfaceY, n.z));
                }
                Collections.reverse(path);
                return new AStarOutcome(true, path, expanded);
            }
            expanded++;

            for (int[] d : dirs) {
                int nx = cur.x + d[0] * step;
                int nz = cur.z + d[1] * step;
                if (!NavigabilityValidator.fitsTurnCircleCenter(grid, nx, nz, profile)) {
                    continue;
                }
                // Validate full swept corridor including hull length along direction
                if (!NavigabilityValidator.hasClearSweptCorridor(grid, cur.x, cur.z, nx, nz, profile)) {
                    continue;
                }

                double distStep = Math.hypot(d[0] * step, d[1] * step);
                WaterCellInfo info = grid.sample(nx, nz);
                double depthBonusPenalty = info.waterDepth() == profile.minimumWaterDepth() ? 0.45 : 0.0;
                double danger = ctx.dangerPenaltyAt(nx, nz);
                double ng = cur.g + distStep + depthBonusPenalty + danger;

                long key = pack(nx, nz);
                if (ng < bestG.getOrDefault(key, Double.MAX_VALUE)) {
                    bestG.put(key, ng);
                    double h = Math.hypot(goalX - nx, goalZ - nz);
                    open.add(new Node(nx, nz, ng, h, cur));
                }
            }
        }
        return new AStarOutcome(false, List.of(), expanded);
    }

    private static List<Vec3> smoothWithSweptValidation(
        WaterGridView grid,
        Vec3 start,
        List<Vec3> points,
        NavigabilityProfile profile
    ) {
        if (points.size() <= 2) {
            return List.copyOf(points);
        }
        List<Vec3> out = new ArrayList<>();
        Vec3 anchor = start;
        int idx = 0;
        while (idx < points.size()) {
            int furthest = idx;
            for (int probe = points.size() - 1; probe > idx; probe--) {
                Vec3 cand = points.get(probe);
                if (NavigabilityValidator.hasClearSweptCorridor(grid, anchor.x, anchor.z, cand.x, cand.z, profile)) {
                    furthest = probe;
                    break;
                }
            }
            Vec3 chosen = points.get(furthest);
            out.add(chosen);
            anchor = chosen;
            idx = furthest + 1;
        }
        return out;
    }

    private static int[] nearestValidCell(WaterGridView grid, int cx, int cz, int step, NavigabilityProfile profile, int maxRadius) {
        int[] circleFallback = null;
        if (NavigabilityValidator.fitsTurnCircleCenter(grid, cx, cz, profile)) {
            if (NavigabilityValidator.fitsAtPose(grid, cx, cz, 0.0F, profile)
                || NavigabilityValidator.fitsAtPose(grid, cx, cz, 90.0F, profile)) {
                return new int[]{cx, cz};
            }
            circleFallback = new int[]{cx, cz};
        }
        for (int r = step; r <= maxRadius; r += step) {
            for (int dx = -r; dx <= r; dx += step) {
                for (int dz = -r; dz <= r; dz += step) {
                    if (Math.abs(dx) != r && Math.abs(dz) != r) {
                        continue;
                    }
                    int nx = cx + dx;
                    int nz = cz + dz;
                    if (NavigabilityValidator.fitsTurnCircleCenter(grid, nx, nz, profile)) {
                        if (NavigabilityValidator.fitsAtPose(grid, nx, nz, 0.0F, profile)
                            || NavigabilityValidator.fitsAtPose(grid, nx, nz, 90.0F, profile)) {
                            return new int[]{nx, nz};
                        }
                        if (circleFallback == null) {
                            circleFallback = new int[]{nx, nz};
                        }
                    }
                }
            }
        }
        return circleFallback;
    }

    private static int snap(double v, int step) {
        return (int) (Math.round(v / step) * step);
    }

    private static long pack(int x, int z) {
        return (((long) x) << 32) | (z & 0xFFFFFFFFL);
    }
}
