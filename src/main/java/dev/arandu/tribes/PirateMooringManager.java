package dev.arandu.tribes;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;

/** Validates water depth and non-overlapping berth clearances for moored Pirate vessels. */
final class PirateMooringManager {
    record MooringBerth(BlockPos origin, Rotation rotation, NavalIntegrationAdapter.VesselClass vesselClass,
                        BoundingBox clearance, boolean occupied) {}

    private PirateMooringManager() {}

    static boolean hasNavigableWater(Structure.GenerationContext c, BoundingBox box, int minDepth) {
        int sea = c.chunkGenerator().getSeaLevel();
        for (int x = box.minX(); x <= box.maxX(); x += 4) {
            for (int z = box.minZ(); z <= box.maxZ(); z += 4) {
                var cell = PirateCoastlineAnalyzer.classify(c, x, z);
                if (cell != PirateCoastlineAnalyzer.CellType.DEEP_WATER && cell != PirateCoastlineAnalyzer.CellType.NAVIGABLE_WATER) {
                    if (minDepth >= 4 || cell != PirateCoastlineAnalyzer.CellType.SHALLOW_WATER) {
                        return false;
                    }
                }
                int solid = c.chunkGenerator().getBaseHeight(x, z, net.minecraft.world.level.levelgen.Heightmap.Types.OCEAN_FLOOR_WG,
                    c.heightAccessor(), c.randomState());
                if (sea - solid < minDepth) return false;
            }
        }
        return true;
    }

    static boolean collides(BoundingBox candidate, List<BoundingBox> occupied) {
        for (var box : occupied) {
            if (box.intersects(candidate)) return true;
        }
        return false;
    }
}
