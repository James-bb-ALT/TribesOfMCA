package dev.arandu.tribes;

import dev.arandu.tribes.living.CompatCompositionPlanner;
import dev.arandu.tribes.living.CompatStructureRegistry.PreferredZone;
import dev.arandu.tribes.politics.ArchitecturalCategory;
import dev.arandu.tribes.politics.SettlementPlacementValidator;
import dev.arandu.tribes.politics.TerritorialAnalyzer;
import dev.arandu.tribes.politics.WalledVillageZone;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.fml.ModList;

/**
 * Integrates external RPG and village-house NBT structures (Wizards, Paladins,
 * Archers, Rogues, Bards, Jewelry, Gazebo, Iron's Spells, Farmer's Delight,
 * Book of Dragons, Paraglider) directly into TribesOfMCA cultural settlements
 * using their natural spawn probabilities and cultural block remapping.
 */
final class RpgVillageCompatPlacer {
    private record RpgSpec(
        String modId,
        String templateId,
        double chance,
        PreferredZone zone,
        boolean insideWalledCore
    ) {}

    private static final List<RpgSpec> SPECS = List.of(
        new RpgSpec("wizards", "wizards:village/plains/wizard_tower", 0.35, PreferredZone.COMMUNITY_SPECIALIZED, true),
        new RpgSpec("paladins", "paladins:village/plains/sanctuary", 0.35, PreferredZone.ADMIN_PROTECTED, true),
        new RpgSpec("archers", "archers:village/plains/archery_range_small", 0.35, PreferredZone.RESIDENTIAL_DEFENSE, true),
        new RpgSpec("rogues", "rogues:village/plains/barracks", 0.30, PreferredZone.RESIDENTIAL_DEFENSE, true),
        new RpgSpec("bards_rpg", "bards_rpg:village/plains/pub", 0.30, PreferredZone.COMMERCIAL_CORE, true),
        new RpgSpec("jewelry", "jewelry:village/plains/jewelry_shop", 0.25, PreferredZone.COMMERCIAL_CORE, true),
        new RpgSpec("gazebo", "gazebo:village/plains/gazebo", 0.35, PreferredZone.PLAZA_CORE, true),
        new RpgSpec("irons_spellbooks", "irons_spellbooks:villages/oak/priest_house", 0.30, PreferredZone.COMMUNITY_SPECIALIZED, true),
        new RpgSpec("farmersdelight", "farmersdelight:village/houses/plains_compost_pile", 0.40, PreferredZone.AGRICULTURAL_VEGETATED, false),
        new RpgSpec("bookofdragons", "bookofdragons:viking_smithy", 0.20, PreferredZone.CRAFT_WORKSHOP, true),
        new RpgSpec("paraglider", "paraglider:rito_village_goddess_statue", 0.25, PreferredZone.PLAZA_CORE, true)
    );

    private RpgVillageCompatPlacer() {}

    static List<StructurePiece> placeRpgStructures(String culture, Structure.GenerationContext context,
                                                   int centerX, int centerZ, int centerY,
                                                   List<BoundingBox> occupiedBoxes, List<int[]> routes,
                                                   boolean sacbePrefix, int wallRx, int wallRz) {
        ModList modList = ModList.get();
        if (modList == null) return List.of();

        RandomSource rng = RandomSource.create(context.seed() ^ ((long) centerX * 73856093L) ^ ((long) centerZ * 19349663L));
        TerritorialAnalyzer.TerrainSnapshot snapshot = AdaptiveTerrainHelper.captureSnapshot(context, centerX, centerZ, 80, 8);
        List<StructurePiece> placed = new ArrayList<>();
        int maxExtra = 3;

        for (RpgSpec spec : SPECS) {
            if (placed.size() >= maxExtra) break;
            if (!modList.isLoaded(spec.modId())) continue;
            if (rng.nextDouble() > spec.chance()) continue;

            ResourceLocation id = new ResourceLocation(spec.templateId());
            StructureTemplate template = context.structureTemplateManager().getOrCreate(id);
            var rawSize = template.getSize();
            if (rawSize.getX() <= 0 || rawSize.getZ() <= 0) continue;

            ArchitecturalCategory cat = ArchitecturalCategory.classify(id);
            BlockPos bestOrigin = null;
            BoundingBox bestBox = null;
            Rotation bestRot = Rotation.NONE;
            double bestCost = Double.MAX_VALUE;

            for (int[] off : CompatCompositionPlanner.offsetsForZone(spec.zone())) {
                int wx = centerX + off[0];
                int wz = centerZ + off[1];
                Rotation primaryRot = selectRotationFacingRoad(wx, wz, centerX, centerZ);
                for (Rotation rot : new Rotation[]{primaryRot, primaryRot.getRotated(Rotation.CLOCKWISE_90), primaryRot.getRotated(Rotation.COUNTERCLOCKWISE_90)}) {
                    var size = template.getSize(rot);
                    int left = wx - size.getX() / 2;
                    int front = wz - size.getZ() / 2;
                    if (!PirateCoastlineAnalyzer.isFootprintDry(context, left, front, size.getX(), size.getZ())) continue;

                    var eval = TerritorialAnalyzer.evaluateCandidate(snapshot, left, front, size.getX(), size.getZ(), cat, centerY);
                    if (Math.abs(eval.targetFloorY() - centerY) > 2 || eval.maxExposedFoundation() > 2 || eval.maxCut() > 4) {
                        continue;
                    }
                    BlockPos candidateOrigin = template.getZeroPositionWithTransform(
                        new BlockPos(left, eval.targetFloorY(), front), Mirror.NONE, rot);
                    BoundingBox box = template.getBoundingBox(new StructurePlaceSettings().setRotation(rot), candidateOrigin);
                    if (wallRx > 0 && wallRz > 0) {
                        boolean fitsWall = fitsWalledPerimeter(box, centerX, centerZ, wallRx - 3, wallRz - 3);
                        if (spec.insideWalledCore() && !fitsWall) continue;
                        if (!spec.insideWalledCore() && intersectsWallRing(box, centerX, centerZ, wallRx, wallRz)) continue;
                    }
                    boolean overlaps = occupiedBoxes.stream().anyMatch(b -> horizontalOverlap(b, box));
                    var val = SettlementPlacementValidator.validate(id.toString(), eval, cat, overlaps);
                    if (val.valid() && eval.placementCost() < bestCost) {
                        bestCost = eval.placementCost();
                        bestOrigin = candidateOrigin;
                        bestBox = box;
                        bestRot = rot;
                    }
                }
            }

            if (bestOrigin == null || bestBox == null) continue;
            StructurePiece piece = createPiece(culture, id, bestOrigin, bestRot, template);
            placed.add(piece);
            occupiedBoxes.add(piece.getBoundingBox());

            BlockPos entryWorld = bestOrigin.offset(StructureTemplate.calculateRelativePosition(
                new StructurePlaceSettings().setRotation(bestRot),
                new BlockPos(template.getSize().getX() / 2, 1, template.getSize().getZ())));
            var anchor = dev.arandu.tribes.politics.VillageRoadPlanner.exteriorAnchor(
                new int[]{bestBox.minX(), bestBox.minZ(), bestBox.maxX(), bestBox.maxZ()},
                entryWorld.getX(), entryWorld.getZ());
            routes.add(sacbePrefix
                ? new int[]{0, anchor.x(), anchor.z(), centerX, centerZ}
                : new int[]{anchor.x(), anchor.z(), centerX, centerZ});
        }
        return placed;
    }

    private static Rotation selectRotationFacingRoad(int wx, int wz, int roadX, int roadZ) {
        int dx = roadX - wx;
        int dz = roadZ - wz;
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
        for (int[] c : new int[][]{{b.minX(), b.minZ()}, {b.minX(), b.maxZ()}, {b.maxX(), b.minZ()}, {b.maxX(), b.maxZ()}, {(b.minX() + b.maxX()) / 2, (b.minZ() + b.maxZ()) / 2}}) {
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
