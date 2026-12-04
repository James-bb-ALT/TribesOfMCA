package dev.arandu.tribes;

import dev.arandu.tribes.living.CompatCompositionPlanner;
import dev.arandu.tribes.living.CompatStructureRegistry.CompatEntry;
import dev.arandu.tribes.politics.ArchitecturalCategory;
import dev.arandu.tribes.politics.SettlementPlacementValidator;
import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.WalledVillageZone;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.fml.ModList;

/**
 * Integrates CompatCompositionPlanner into worldgen for all six civilizations:
 * real capacity deduplication, road-facing orientation, bounded foundation <= 2,
 * walled-perimeter containment, and road-threshold connections.
 */
final class CatalogSettlementPlacer {
    private CatalogSettlementPlacer() {}

    static List<StructurePiece> selectAndPlaceLand(String culture, Structure.GenerationContext context,
                                                   int centerX, int centerZ, int centerY,
                                                   List<BoundingBox> occupiedBoxes, List<int[]> routes,
                                                   boolean sacbePrefix) {
        return selectAndPlaceLand(culture, context, centerX, centerZ, centerY, occupiedBoxes, routes, sacbePrefix, List.of(), 0, 0);
    }

    static List<StructurePiece> selectAndPlaceLand(String culture, Structure.GenerationContext context,
                                                   int centerX, int centerZ, int centerY,
                                                   List<BoundingBox> occupiedBoxes, List<int[]> routes,
                                                   boolean sacbePrefix, List<ResourceLocation> existingTemplates,
                                                   int wallRx, int wallRz) {
        int sampleQuartY = Math.max(16, Math.floorDiv(centerY, 4));
        var biome = context.biomeSource().getNoiseBiome(centerX >> 2, sampleQuartY, centerZ >> 2, context.randomState().sampler());
        boolean hasFlowers = !biome.is(BiomeTags.IS_BADLANDS) && !biome.is(BiomeTags.IS_BEACH);
        boolean arable = !biome.is(BiomeTags.IS_OCEAN) && !biome.is(BiomeTags.IS_DEEP_OCEAN);

        boolean hasBounty = false, hasWaystone = false, hasTotem = false;
        int cookCount = 0, chefCount = 0, apiaryCount = 0, plantationCount = 0, orchardCount = 0;
        for (ResourceLocation id : existingTemplates) {
            if (id == null) continue;
            String p = id.getPath().toLowerCase(Locale.ROOT);
            if (p.contains("bounty")) hasBounty = true;
            if (p.contains("waystone")) hasWaystone = true;
            if (p.contains("totem") || p.contains("territorial_monument")) hasTotem = true;
            if (p.contains("cook_house") || p.contains("kitchen_work")) cookCount++;
            if (p.contains("chef_house")) chefCount++;
            if (p.contains("apiary")) apiaryCount++;
            if (p.contains("plantation") || p.contains("three_sisters") || p.contains("community_garden")) plantationCount++;
            if (p.contains("orchard")) orchardCount++;
        }

        int estimatedPop = Math.max(6, Math.min(24, occupiedBoxes.size() * 2));
        int devLevel = estimatedPop >= 18 ? 3 : (estimatedPop >= 10 ? 2 : 1);

        var ctx = new CompatCompositionPlanner.SettlementContext(
            culture,
            context.seed(),
            centerX,
            centerZ,
            estimatedPop,
            devLevel,
            estimatedPop >= 16 ? "TOWN" : "HAMLET",
            hasFlowers,
            arable,
            false,
            estimatedPop >= 10,
            hasFlowers,
            hasBounty,
            hasWaystone,
            hasTotem,
            cookCount, chefCount, apiaryCount, plantationCount, orchardCount,
            Math.max(1, estimatedPop / 4)
        );

        var modList = ModList.get();
        var plan = CompatCompositionPlanner.plan(ctx, modId -> modList != null && modList.isLoaded(modId));
        if (plan.selected().isEmpty()) return List.of();

        TerritorialAnalyzer.TerrainSnapshot snapshot = AdaptiveTerrainHelper.captureSnapshot(context, centerX, centerZ, 80, 8);
        List<StructurePiece> placed = new ArrayList<>();

        for (CompatEntry entry : plan.selected()) {
            ResourceLocation id = new ResourceLocation(entry.templateId());
            var template = context.structureTemplateManager().getOrCreate(id);
            ArchitecturalCategory cat = ArchitecturalCategory.classify(id);

            BlockPos bestOrigin = null;
            BoundingBox bestBox = null;
            Rotation bestRot = Rotation.NONE;
            double bestCost = Double.MAX_VALUE;
            int bestCx = centerX, bestCz = centerZ;

            for (int[] off : CompatCompositionPlanner.offsetsForZone(entry.preferredZone())) {
                int wx = centerX + off[0];
                int wz = centerZ + off[1];
                Rotation primaryRot = selectRotationFacingRoad(wx, wz, centerX, centerZ);
                for (Rotation rot : new Rotation[]{primaryRot, primaryRot.getRotated(Rotation.CLOCKWISE_90), primaryRot.getRotated(Rotation.COUNTERCLOCKWISE_90)}) {
                    var size = template.getSize(rot);
                    int left = wx - size.getX() / 2;
                    int front = wz - size.getZ() / 2;
                    if (!PirateCoastlineAnalyzer.isFootprintDry(context, left, front, size.getX(), size.getZ())) continue;

                    var eval = TerritorialAnalyzer.evaluateCandidate(snapshot, left, front, size.getX(), size.getZ(), cat, centerY);
                    int maxCenterDelta = entry.structureId().contains("waystone") ? 3 : 2;
                    // Enforce strict threshold proximity and low exposed foundation (<= 2) to eliminate steep pedestals.
                    if (Math.abs(eval.targetFloorY() - centerY) > maxCenterDelta || eval.maxExposedFoundation() > 2 || eval.maxCut() > 4) {
                        continue;
                    }
                    var candidateOrigin = template.getZeroPositionWithTransform(
                        new BlockPos(left, eval.targetFloorY(), front), Mirror.NONE, rot);
                    var box = template.getBoundingBox(new StructurePlaceSettings().setRotation(rot), candidateOrigin);
                    if (wallRx > 0 && wallRz > 0) {
                        boolean fitsWall = fitsWalledPerimeter(box, centerX, centerZ, wallRx - 3, wallRz - 3);
                        if (entry.insideWalledCorePreferred() && !fitsWall) continue;
                        // Avoid wall-ring collision even for exterior agricultural lots.
                        if (!entry.insideWalledCorePreferred() && intersectsWallRing(box, centerX, centerZ, wallRx, wallRz)) continue;
                    }
                    boolean overlaps = occupiedBoxes.stream().anyMatch(b -> horizontalOverlap(b, box));
                    var val = SettlementPlacementValidator.validate(entry.structureId(), eval, cat, overlaps);
                    if (val.valid() && eval.placementCost() < bestCost) {
                        bestCost = eval.placementCost();
                        bestOrigin = candidateOrigin;
                        bestBox = box;
                        bestRot = rot;
                        bestCx = wx;
                        bestCz = wz;
                    }
                }
            }

            if (bestOrigin == null || bestBox == null) continue;
            StructurePiece piece = createPiece(culture, id, bestOrigin, bestRot, template);
            placed.add(piece);
            occupiedBoxes.add(piece.getBoundingBox());

            // Offset strictly 1 block OUTSIDE the rotated template box along the canonical +Z doorway edge.
            BlockPos entryWorld = bestOrigin.offset(StructureTemplate.calculateRelativePosition(
                new StructurePlaceSettings().setRotation(bestRot),
                new BlockPos(template.getSize().getX() / 2, 1, template.getSize().getZ())));
            var anchor = dev.arandu.tribes.politics.VillageRoadPlanner.exteriorAnchor(
                new int[]{bestBox.minX(), bestBox.minZ(), bestBox.maxX(), bestBox.maxZ()},
                entryWorld.getX(), entryWorld.getZ());
            int[] route = sacbePrefix
                ? new int[]{0, anchor.x(), anchor.z(), centerX, centerZ}
                : new int[]{anchor.x(), anchor.z(), centerX, centerZ};
            routes.add(route);
        }
        placed.addAll(RpgVillageCompatPlacer.placeRpgStructures(
            culture, context, centerX, centerZ, centerY, occupiedBoxes, routes, sacbePrefix, wallRx, wallRz));
        return placed;
    }

    private static Rotation selectRotationFacingRoad(int wx, int wz, int roadX, int roadZ) {
        int dx = roadX - wx;
        int dz = roadZ - wz;
        // Templates use +Z (SOUTH) as canonical doorway side before rotation:
        // NONE -> +Z (SOUTH), CLOCKWISE_90 -> -X (WEST), CLOCKWISE_180 -> -Z (NORTH), COUNTERCLOCKWISE_90 -> +X (EAST).
        if (Math.abs(dx) >= Math.abs(dz)) {
            return dx >= 0 ? Rotation.COUNTERCLOCKWISE_90 : Rotation.CLOCKWISE_90;
        }
        return dz >= 0 ? Rotation.NONE : Rotation.CLOCKWISE_180;
    }

    private static boolean fitsWalledPerimeter(BoundingBox b, int cx, int cz, int rx, int rz) {
        return WalledVillageZone.normalizedDistance(cx, cz, rx, rz, b.minX(), b.minZ()) <= 1.0
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, b.minX(), b.maxZ()) <= 1.0
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, b.maxX(), b.minZ()) <= 1.0
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, b.maxX(), b.maxZ()) <= 1.0;
    }

    private static boolean intersectsWallRing(BoundingBox b, int cx, int cz, int rx, int rz) {
        double dMin = Double.MAX_VALUE;
        double dMax = 0.0;
        for (int[] c : new int[][]{{b.minX(), b.minZ()}, {b.minX(), b.maxZ()}, {b.maxX(), b.minZ()}, {b.maxX(), b.maxZ()}, {(b.minX()+b.maxX())/2, (b.minZ()+b.maxZ())/2}}) {
            double d = WalledVillageZone.normalizedDistance(cx, cz, rx, rz, c[0], c[1]);
            dMin = Math.min(dMin, d);
            dMax = Math.max(dMax, d);
        }
        return dMin <= 1.05 && dMax >= 0.90;
    }

    private static boolean horizontalOverlap(BoundingBox a, BoundingBox b) {
        return a.maxX() >= b.minX() && a.minX() <= b.maxX()
            && a.maxZ() >= b.minZ() && a.minZ() <= b.maxZ();
    }

    private static StructurePiece createPiece(String culture, ResourceLocation id, BlockPos origin, Rotation rot,
                                              StructureTemplate template) {
        return switch (culture) {
            case "guarani" -> new GuaraniModulePiece(id, origin, rot, template);
            case "haudenosaunee" -> new HaudenosauneeModulePiece(id, origin, rot, template);
            case "hausa" -> new HausaModulePiece(id, origin, rot, template);
            case "maya" -> new MayaModulePiece(id, origin, rot, template);
            case "pirates" -> new PirateModulePiece(id, origin, rot, template, false);
            default -> new NordicModulePiece(id, origin, rot, template);
        };
    }
}
