package dev.arandu.tribes;

import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Ceremonial Maya center with sacbeob causeways, secondary complexes and apsidal domestic compounds. */
final class MayaSettlement {
    static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, "tribesofmca");
    static final RegistryObject<StructurePieceType> MODULE = PIECES.register("maya_module", () -> MayaModulePiece::new);
    static final RegistryObject<StructurePieceType> PATH = PIECES.register("maya_path", () -> MayaPathPiece::new);

    private record Lot(String name, int x, int z, Rotation rotation, boolean sacbe, int[][] bends) {}

    private static List<Lot> lotsForScale(int scale) {
        String temple = switch (scale) {
            case 0 -> "pyramid_temple_small";
            case 1 -> "pyramid_temple_medium";
            default -> "pyramid_temple";
        };
        return List.of(
            new Lot("ceremonial_square", 0, 0, Rotation.NONE, true, new int[][]{}),
            new Lot(temple, 0, -24, Rotation.NONE, true, new int[][]{{0, -9}, {0, 0}}),
            new Lot("courtyard_palace", -24, 0, Rotation.CLOCKWISE_90, true, new int[][]{{-10, 0}, {0, 0}}),
            new Lot("ball_court", 23, -8, Rotation.COUNTERCLOCKWISE_90, true, new int[][]{{12, -8}, {12, 0}, {0, 0}}),
            new Lot("round_observatory", 24, 15, Rotation.NONE, true, new int[][]{{12, 15}, {12, 0}, {0, 0}}),
            new Lot("thatched_home_large", -18, 22, Rotation.CLOCKWISE_180, false, new int[][]{{-10, 12}, {0, 12}, {0, 0}}),
            new Lot("thatched_home_large", -26, -24, Rotation.NONE, false, new int[][]{{-14, -14}, {0, 0}}),
            new Lot("thatched_home_medium", 0, 22, Rotation.CLOCKWISE_180, false, new int[][]{{0, 10}, {0, 0}}),
            new Lot("thatched_home_medium", 26, -24, Rotation.NONE, false, new int[][]{{14, -14}, {0, 0}}),
            new Lot("thatched_home_small", 14, 24, Rotation.CLOCKWISE_180, false, new int[][]{{10, 15}, {0, 12}, {0, 0}}),
            new Lot("thatched_home_small", -28, 12, Rotation.CLOCKWISE_90, false, new int[][]{{-16, 12}, {0, 0}}),
            new Lot("thatched_home_small", 28, 28, Rotation.CLOCKWISE_180, false, new int[][]{{16, 18}, {0, 0}}),
            new Lot("terrace_workyard", -2, 36, Rotation.CLOCKWISE_180, false, new int[][]{{0, 28}, {0, 12}}),
            new Lot("terrace_workyard", -24, 36, Rotation.CLOCKWISE_180, false, new int[][]{{-12, 26}, {0, 12}})
        );
    }

    static Optional<Structure.GenerationStub> generate(Structure.GenerationContext context) {
        int x = context.chunkPos().getMinBlockX() + 8, z = context.chunkPos().getMinBlockZ() + 8;
        int center = ground(context, x, z);
        if (center == Integer.MIN_VALUE) return Optional.empty();
        int scale = Math.floorMod(context.seed() ^ (x * 31L + z * 17L), 3);
        var comp = SettlementCompositionCatalog.planForSettlement("maya", context.seed(), context.chunkPos().x, context.chunkPos().z);
        var counts = new java.util.HashMap<>(comp.plan().counts());
        int templeCount = counts.getOrDefault("pyramid_temple", 0);
        if (scale == 0) { counts.put("pyramid_temple_small", templeCount); counts.remove("pyramid_temple"); }
        else if (scale == 1) { counts.put("pyramid_temple_medium", templeCount); counts.remove("pyramid_temple"); }
        var selectedLots = SettlementCompositionCatalog.selectLots("maya", lotsForScale(scale), Lot::name, counts, context.seed() ^ ((long) x * 31L + z));
        if (!SettlementCompositionCatalog.hasMinimumHousingLots("maya", selectedLots, Lot::name)) return Optional.empty();
        var modules = new ArrayList<MayaModulePiece>();
        var routes = new ArrayList<int[]>();

        for (var lot : selectedLots) {
            var id = new ResourceLocation("tribesofmca", "modular/maya/rev19_" + lot.name());
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(id);
            var template = context.structureTemplateManager().getOrCreate(id);
            var size = template.getSize(lot.rotation());
            int left = x + lot.x() - size.getX() / 2;
            int front = z + lot.z() - size.getZ() / 2;
            var planOpt = AdaptiveTerrainHelper.planDryLot(context, left, front, size.getX(), size.getZ(), cat.maxCut(), cat.maxFill());
            if (planOpt.isEmpty() || Math.abs(planOpt.get().targetY() - center) > 6) {
                if ("ceremonial_square".equals(lot.name())
                    || SettlementCompositionCatalog.isRequiredVillageLot("maya", lot.name())) return Optional.empty();
                continue;
            }
            var origin = template.getZeroPositionWithTransform(new BlockPos(left, planOpt.get().targetY() - 2, front), Mirror.NONE, lot.rotation());
            var module = new MayaModulePiece(id, origin, lot.rotation(), template);
            for (var prior : modules) {
                if (prior.getBoundingBox().intersects(module.getBoundingBox())) return Optional.empty();
            }
            modules.add(module);
            if (lot.bends().length > 0) {
                BlockPos entry = origin.offset(StructureTemplate.calculateRelativePosition(
                    new StructurePlaceSettings().setRotation(lot.rotation()),
                    new BlockPos(template.getSize().getX() / 2, 3, 0)));
                int[] route = new int[3 + lot.bends().length * 2];
                route[0] = lot.sacbe() ? 1 : 0;
                route[1] = entry.getX();
                route[2] = entry.getZ();
                for (int i = 0; i < lot.bends().length; i++) {
                    route[3 + i * 2] = x + lot.bends()[i][0];
                    route[4 + i * 2] = z + lot.bends()[i][1];
                }
                routes.add(route);
            }
        }
        var kioskId = new ResourceLocation("tribesofmca", "modular/maya/rev19_bounty_board_kiosk");
        var kioskTemplate = context.structureTemplateManager().getOrCreate(kioskId);
        var kioskSize = kioskTemplate.getSize(Rotation.NONE);
        for (int[] off : new int[][]{{12,0},{-12,0},{0,12},{0,-12},{14,14},{-14,14},{14,-14},{-14,-14},{18,0},{-18,0}}) {
            int kLeft = x + off[0] - kioskSize.getX() / 2;
            int kFront = z + off[1] - kioskSize.getZ() / 2;
            var kPlan = AdaptiveTerrainHelper.planDryLot(context, kLeft, kFront, kioskSize.getX(), kioskSize.getZ(), 4, 4);
            if (kPlan.isEmpty() || Math.abs(kPlan.get().targetY() - center) > 6) continue;
            var kOrigin = kioskTemplate.getZeroPositionWithTransform(new BlockPos(kLeft, kPlan.get().targetY() - 2, kFront), Mirror.NONE, Rotation.NONE);
            var kMod = new MayaModulePiece(kioskId, kOrigin, Rotation.NONE, kioskTemplate);
            boolean overlaps = false;
            for (var prior : modules) if (prior.getBoundingBox().intersects(kMod.getBoundingBox())) { overlaps = true; break; }
            if (!overlaps) {
                modules.add(kMod);
                int[] kAnchor = SettlementRoadHelper.exteriorKioskAnchor(kMod.getBoundingBox(), Rotation.NONE);
                routes.add(new int[]{0, kAnchor[0], kAnchor[1], x, z});
                break;
            }
        }
        var occupiedCatalogBoxes = new ArrayList<>(modules.stream().map(MayaModulePiece::getBoundingBox).toList());
        var existingTemplates = modules.stream().map(MayaModulePiece::templateId).toList();
        for (var cp : CatalogSettlementPlacer.selectAndPlaceLand("maya", context, x, z, center, occupiedCatalogBoxes, routes, true, existingTemplates, 0, 0)) {
            if (cp instanceof MayaModulePiece mmp) modules.add(mmp);
        }
        var finalBoxes = modules.stream().map(MayaModulePiece::getBoundingBox).toList();
        var plannedRoutes = SettlementRoadHelper.planRoutes(context, x, z, finalBoxes, routes, true);
        return Optional.of(new Structure.GenerationStub(new BlockPos(x, center, z), builder -> {
            int[] floorYs = modules.stream().mapToInt(MayaModulePiece::floorY).toArray();
            modules.forEach(builder::addPiece);
            builder.addPiece(new MayaPathPiece(x, center, z, plannedRoutes, finalBoxes, floorYs));
            builder.addPiece(new CulturalLandscapePiece("maya", x, center, z, 48, finalBoxes, plannedRoutes));
        }));
    }

    private static int ground(Structure.GenerationContext c, int x, int z) {
        var generator = c.chunkGenerator();
        int top = generator.getFirstOccupiedHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, c.heightAccessor(), c.randomState());
        var column = generator.getBaseColumn(x, z, c.heightAccessor(), c.randomState());
        for (int y = top; y >= top - 40 && y > c.heightAccessor().getMinBuildHeight(); y--) {
            var state = column.getBlock(y);
            if (!state.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (state.is(BlockTags.LOGS) || state.is(BlockTags.LEAVES) || !state.canOcclude()) continue;
            return y;
        }
        return Integer.MIN_VALUE;
    }
}
