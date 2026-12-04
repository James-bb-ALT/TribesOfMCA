package dev.arandu.tribes;

import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.VillageRoadPlanner;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

/**
 * Bridges worldgen module BoundingBoxes and TerrainSnapshot with {@link VillageRoadPlanner}
 * so all cultural villages share exterior-only doorway anchors and obstacle-free, contour-following roads.
 */
final class SettlementRoadHelper {
    private SettlementRoadHelper() {}

    /** Computes a coordinate strictly 1 block OUTSIDE {@code box} along the rotated template local doorway edge. */
    static int[] exteriorDoorAnchor(StructureTemplate template, BlockPos origin, Rotation rotation, BoundingBox box,
                                    int localDoorX, int localDoorZ) {
        var transformed = origin.offset(StructureTemplate.calculateRelativePosition(
            new StructurePlaceSettings().setRotation(rotation),
            new BlockPos(localDoorX, 2, localDoorZ)));
        var anchor = VillageRoadPlanner.exteriorAnchor(
            new int[]{box.minX(), box.minZ(), box.maxX(), box.maxZ()},
            transformed.getX(), transformed.getZ());
        return new int[]{anchor.x(), anchor.z()};
    }

    /** Computes a kiosk doorway coordinate strictly 1 block OUTSIDE its bounding box on its rotated +Z front face. */
    static int[] exteriorKioskAnchor(BoundingBox box, Rotation rotation) {
        int cx = (box.minX() + box.maxX()) / 2;
        int cz = (box.minZ() + box.maxZ()) / 2;
        Direction front = rotation.rotate(Direction.SOUTH);
        return switch (front) {
            case SOUTH -> new int[]{cx, box.maxZ() + 1};
            case NORTH -> new int[]{cx, box.minZ() - 1};
            case EAST -> new int[]{box.maxX() + 1, cz};
            case WEST -> new int[]{box.minX() - 1, cz};
            default -> new int[]{cx, box.maxZ() + 1};
        };
    }

    /** Re-plans raw village routes using live terrain snapshot and building obstacles. */
    static List<int[]> planRoutes(Structure.GenerationContext context, int centerX, int centerZ,
                                  List<BoundingBox> boxes, List<int[]> rawRoutes, boolean hasPrefix) {
        var snap = AdaptiveTerrainHelper.captureSnapshot(context, centerX, centerZ, 84, 2);
        return planRoutesWithSnapshot(snap, boxes, rawRoutes, hasPrefix);
    }

    static List<int[]> planRoutesWithSnapshot(TerritorialAnalyzer.TerrainSnapshot snap,
                                              List<BoundingBox> boxes, List<int[]> rawRoutes, boolean hasPrefix) {
        List<int[]> boxInts = toBoxList(boxes);
        return VillageRoadPlanner.planSettlementRoutes(snap, boxInts, rawRoutes, 0, hasPrefix);
    }

    static List<int[]> toBoxList(List<BoundingBox> boxes) {
        List<int[]> out = new ArrayList<>(boxes.size());
        for (var b : boxes) {
            out.add(new int[]{b.minX(), b.minZ(), b.maxX(), b.maxZ()});
        }
        return out;
    }
}
