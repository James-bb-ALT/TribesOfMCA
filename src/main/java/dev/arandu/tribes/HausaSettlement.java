package dev.arandu.tribes;

import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import dev.arandu.tribes.politics.WalledVillageZone;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** District-planned Hausa walled town with central civic/religious core, residential compounds and outer granaries. */
final class HausaSettlement {
    static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, "tribesofmca");
    static final RegistryObject<StructurePieceType> MODULE = PIECES.register("hausa_module", () -> HausaModulePiece::new);
    static final RegistryObject<StructurePieceType> PATH = PIECES.register("hausa_path", () -> HausaPathPiece::new);
    static final RegistryObject<StructurePieceType> WALL = PIECES.register("hausa_wall", () -> HausaWallPiece::new);

    private record Lot(String name, int x, int z, Rotation rotation, int[][] bends) {}
    private record LotPlacement(BlockPos origin, BoundingBox bounds, int offsetX, int offsetZ) {}

    private static final List<Lot> LOTS = List.of(
        new Lot("adobe_plaza", 0, 0, Rotation.NONE, new int[][]{}),
        new Lot("royal_palace", 0, -18, Rotation.NONE, new int[][]{{0, -8}, {0, 0}}),
        new Lot("mosque", -18, -2, Rotation.CLOCKWISE_90, new int[][]{{-9, -2}, {0, 0}}),
        new Lot("suq_market", 18, -2, Rotation.COUNTERCLOCKWISE_90, new int[][]{{9, -2}, {0, 0}}),
        new Lot("suq_market", 20, 26, Rotation.COUNTERCLOCKWISE_90, new int[][]{{10, 14}, {0, 0}}),
        new Lot("gida_large", -19, 17, Rotation.CLOCKWISE_180, new int[][]{{-10, 6}, {0, 0}}),
        new Lot("gida_large", -22, 32, Rotation.CLOCKWISE_180, new int[][]{{-12, 18}, {0, 0}}),
        new Lot("gida_medium", 18, 15, Rotation.CLOCKWISE_180, new int[][]{{10, 6}, {0, 0}}),
        new Lot("gida_medium", -34, 14, Rotation.CLOCKWISE_90, new int[][]{{-18, 6}, {0, 0}}),
        new Lot("gida_small", 21, -20, Rotation.NONE, new int[][]{{14, -12}, {8, -6}, {0, 0}}),
        new Lot("gida_small", -32, -16, Rotation.CLOCKWISE_90, new int[][]{{-18, -10}, {0, 0}}),
        new Lot("gida_small", 32, -12, Rotation.COUNTERCLOCKWISE_90, new int[][]{{18, -8}, {0, 0}}),
        new Lot("granary_court", -21, -21, Rotation.NONE, new int[][]{{-14, -13}, {-8, -7}, {0, 0}}),
        new Lot("granary_court", 24, -32, Rotation.NONE, new int[][]{{14, -20}, {0, 0}}),
            new Lot("city_gate", 0, 36, Rotation.NONE, new int[][]{{0, 18}, {0, 0}})
    );

    static Optional<Structure.GenerationStub> generate(Structure.GenerationContext context) {
        int x = context.chunkPos().getMinBlockX() + 8, z = context.chunkPos().getMinBlockZ() + 8;
        var heightCache = new java.util.HashMap<Long, Integer>(256);
        if (!AdaptiveTerrainHelper.passFastDrySlopeGate(context, x, z, 12, 8, heightCache)) return Optional.empty();
        if (!AdaptiveTerrainHelper.isCoreSiteDryAndCoherent(context, x, z, 34, heightCache)) return Optional.empty();
        int center = ground(context, x, z);
        if (center == Integer.MIN_VALUE) return Optional.empty();
        var comp = SettlementCompositionCatalog.planForSettlement("hausa", context.seed(), context.chunkPos().x, context.chunkPos().z);
        var selectedLots = SettlementCompositionCatalog.selectLots("hausa", LOTS, Lot::name, comp.plan().counts(), context.seed() ^ ((long) x * 31L + z));
        if (!SettlementCompositionCatalog.hasMinimumHousingLots("hausa", selectedLots, Lot::name)) return Optional.empty();
        var modules = new ArrayList<HausaModulePiece>();
        var routes = new ArrayList<int[]>();
        int[] evalBudget = {40};
        for (var lot : selectedLots) {
            if ("city_gate".equals(lot.name())) continue;
            var id = new ResourceLocation("tribesofmca", "modular/hausa/rev18_" + lot.name());
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(id);
            var template = context.structureTemplateManager().getOrCreate(id);
            var size = template.getSize(lot.rotation());
            LotPlacement placement = findLotPlacement(context, lot, template, size, x, z, center, cat, modules, heightCache, evalBudget);
            if (placement == null) {
                if ("adobe_plaza".equals(lot.name())
                    || SettlementCompositionCatalog.isRequiredVillageLot("hausa", lot.name())) return Optional.empty();
                continue;
            }
            var origin = placement.origin();
            var module = new HausaModulePiece(id, origin, lot.rotation(), template);
            modules.add(module);
            if (lot.bends().length > 0) {
                BlockPos entry = origin.offset(StructureTemplate.calculateRelativePosition(
                    new StructurePlaceSettings().setRotation(lot.rotation()),
                    new BlockPos(template.getSize().getX() / 2, 3, 0)));
                int[] route = new int[2 + lot.bends().length * 2];
                route[0] = entry.getX();
                route[1] = entry.getZ();
                for (int i = 0; i < lot.bends().length; i++) {
                    route[2 + i * 2] = x + lot.bends()[i][0] + placement.offsetX();
                    route[3 + i * 2] = z + lot.bends()[i][1] + placement.offsetZ();
                }
                routes.add(route);
            }
        }
        var kioskId = new ResourceLocation("tribesofmca", "modular/hausa/rev18_bounty_board_kiosk");
        var kioskTemplate = context.structureTemplateManager().getOrCreate(kioskId);
        var kioskSize = kioskTemplate.getSize(Rotation.NONE);
        for (int[] off : new int[][]{{12,0},{-12,0},{0,12},{0,-12},{14,14},{-14,14},{14,-14},{-14,-14},{18,0},{-18,0}}) {
            int kLeft = x + off[0] - kioskSize.getX() / 2;
            int kFront = z + off[1] - kioskSize.getZ() / 2;
            var kPlan = AdaptiveTerrainHelper.planDryLot(context, kLeft, kFront, kioskSize.getX(), kioskSize.getZ(), 4, 4, heightCache);
            if (kPlan.isEmpty() || Math.abs(kPlan.get().targetY() - center) > 4) continue;
            var kOrigin = kioskTemplate.getZeroPositionWithTransform(new BlockPos(kLeft, kPlan.get().targetY() - 2, kFront), Mirror.NONE, Rotation.NONE);
            var kMod = new HausaModulePiece(kioskId, kOrigin, Rotation.NONE, kioskTemplate);
            if (insidePerimeter(kMod.getBoundingBox(), x, z, 48, 46, 0.98)
                    && modules.stream().noneMatch(prior -> horizontalOverlap(prior.getBoundingBox(), kMod.getBoundingBox()))) {
                modules.add(kMod);
                int[] kAnchor = SettlementRoadHelper.exteriorKioskAnchor(kMod.getBoundingBox(), Rotation.NONE);
                routes.add(new int[]{kAnchor[0], kAnchor[1], x, z});
                break;
            }
        }
        List<int[]> coreBoxes = new ArrayList<>();
        for (var m : modules) {
            var mb = m.getBoundingBox();
            coreBoxes.add(new int[]{mb.minX(), mb.minZ(), mb.maxX(), mb.maxZ()});
        }
        int[] expandedAxes = WalledVillageZone.expandEllipseAxes(x, z, 39, 37, 68, coreBoxes);
        int finalRx = expandedAxes[0], finalRz = expandedAxes[1];

        var gateId = new ResourceLocation("tribesofmca", "modular/hausa/rev18_city_gate");
        var gateTemplate = context.structureTemplateManager().getOrCreate(gateId);
        var gateSize = gateTemplate.getSize(Rotation.NONE);
        HausaModulePiece gateModule = null;
        BoundingBox finalGateBox = new BoundingBox(x - 3, 0, z + finalRz - 2, x + 3, 255, z + finalRz + 2);
        int baseGateLeft = x - gateSize.getX() / 2;
        int baseGateFront = z + finalRz - gateSize.getZ() / 2;
        outerGate:
        for (int gzOff : new int[]{0, -3, 3}) {
            for (int gxOff : new int[]{0, 4, -4, 8, -8}) {
                int gateLeft = baseGateLeft + gxOff;
                int gateFront = baseGateFront + gzOff;
                var gatePlan = AdaptiveTerrainHelper.planDryLot(context, gateLeft, gateFront, gateSize.getX(), gateSize.getZ(), 4, 4, heightCache);
                if (gatePlan.isEmpty() || Math.abs(gatePlan.get().targetY() - center) > 8) continue;
                var gateOrigin = gateTemplate.getZeroPositionWithTransform(
                    new BlockPos(gateLeft, gatePlan.get().targetY() - 2, gateFront), Mirror.NONE, Rotation.NONE);
                var candidateGate = new HausaModulePiece(gateId, gateOrigin, Rotation.NONE, gateTemplate);
                if (modules.stream().noneMatch(prior -> horizontalOverlap(prior.getBoundingBox(), candidateGate.getBoundingBox()))) {
                    modules.add(candidateGate);
                    gateModule = candidateGate;
                    finalGateBox = candidateGate.getBoundingBox();
                    BlockPos gateEntry = gateOrigin.offset(StructureTemplate.calculateRelativePosition(
                        new StructurePlaceSettings().setRotation(Rotation.NONE), new BlockPos(gateSize.getX() / 2, 3, 0)));
                    routes.add(new int[]{gateEntry.getX(), gateEntry.getZ(), x + gxOff, z + finalRz / 2, x, z});
                    break outerGate;
                }
            }
        }
        var occupiedCatalogBoxes = new ArrayList<>(modules.stream().map(HausaModulePiece::getBoundingBox).toList());
        var existingTemplates = modules.stream().map(HausaModulePiece::templateId).toList();
        for (var cp : CatalogSettlementPlacer.selectAndPlaceLand("hausa", context, x, z, center, occupiedCatalogBoxes, routes, false, existingTemplates, finalRx, finalRz)) {
            if (cp instanceof HausaModulePiece hmp) modules.add(hmp);
        }
        HausaModulePiece finalGateMod = gateModule;
        BoundingBox gateBoxCopy = finalGateBox;
        var finalBoxes = modules.stream().map(HausaModulePiece::getBoundingBox).toList();
        var plannedRoutes = SettlementRoadHelper.planRoutes(context, x, z, finalBoxes, routes, false);
        return Optional.of(new Structure.GenerationStub(new BlockPos(x, center, z), builder -> {
            var wallProtectedBoxes = modules.stream()
                .filter(m -> m != finalGateMod)
                .map(HausaModulePiece::getBoundingBox).toList();
            int[] floorYs = modules.stream().mapToInt(HausaModulePiece::floorY).toArray();
            modules.forEach(builder::addPiece);
            builder.addPiece(new HausaWallPiece(x, center, z, finalRx, finalRz, gateBoxCopy, wallProtectedBoxes));
            builder.addPiece(new HausaPathPiece(x, center, z, plannedRoutes, finalBoxes, floorYs));
            builder.addPiece(new CulturalLandscapePiece("hausa", x, center, z, Math.max(finalRx, finalRz) + 6, finalBoxes, plannedRoutes));
        }));
    }

    private static final int[][] PROGRESSIVE_OFFSETS = {
        {0, 0},
        {4, 0}, {-4, 0}, {0, 4}, {0, -4},
        {4, 4}, {-4, 4}, {4, -4}, {-4, -4},
        {8, 0}, {-8, 0}, {0, 8}, {0, -8},
        {8, 4}, {-8, 4}, {8, -4}, {-8, -4},
        {12, 0}, {-12, 0}, {0, 12}, {0, -12},
        {16, 0}, {-16, 0}, {0, 16}
    };

    private static LotPlacement findLotPlacement(Structure.GenerationContext context, Lot lot, StructureTemplate template,
                                                   net.minecraft.core.Vec3i size, int x, int z, int center,
                                                   dev.arandu.tribes.politics.ArchitecturalCategory cat,
                                                   List<HausaModulePiece> placed,
                                                   java.util.Map<Long, Integer> heightCache, int[] evalBudget) {
        int evaluatedForLot = 0;
        for (int[] offset : PROGRESSIVE_OFFSETS) {
            if (evalBudget[0] <= 0 || evaluatedForLot >= 8) break;
            int lotX = lot.x() + offset[0];
            int lotZ = lot.z() + offset[1];
            int left = x + lotX - size.getX() / 2;
            int front = z + lotZ - size.getZ() / 2;
            var horizontalOrigin = template.getZeroPositionWithTransform(
                new BlockPos(left, center - 2, front), Mirror.NONE, lot.rotation());
            var horizontalBounds = template.getBoundingBox(
                new StructurePlaceSettings().setRotation(lot.rotation()), horizontalOrigin);
            if (!insidePerimeter(horizontalBounds, x, z, 48, 46, 0.98)) continue;
            if (placed.stream().anyMatch(prior -> horizontalOverlap(prior.getBoundingBox(), horizontalBounds))) continue;
            // Fast 3-point relief gate before full grid planDryLot
            if (!AdaptiveTerrainHelper.passFastDrySlopeGate(context, x + lotX, z + lotZ, Math.max(2, Math.min(size.getX(), size.getZ()) / 2 - 1), cat.maxCut() + cat.maxFill() + 1, heightCache)) {
                evaluatedForLot++;
                evalBudget[0]--;
                continue;
            }
            evaluatedForLot++;
            evalBudget[0]--;
            var plan = AdaptiveTerrainHelper.planDryLot(context, left, front, size.getX(), size.getZ(), cat.maxCut(), cat.maxFill(), heightCache);
            if (plan.isEmpty() || Math.abs(plan.get().targetY() - center) > 6) continue;
            var origin = template.getZeroPositionWithTransform(
                new BlockPos(left, plan.get().targetY() - 2, front), Mirror.NONE, lot.rotation());
            var candidate = new HausaModulePiece(new ResourceLocation("tribesofmca", "modular/hausa/rev18_" + lot.name()),
                origin, lot.rotation(), template);
            BoundingBox bounds = candidate.getBoundingBox();
            if (!insidePerimeter(bounds, x, z, 48, 46, 0.98)) continue;
            if (placed.stream().anyMatch(prior -> horizontalOverlap(prior.getBoundingBox(), bounds))) continue;
            return new LotPlacement(origin, bounds, offset[0], offset[1]);
        }
        return null;
    }

    private static boolean insidePerimeter(BoundingBox bounds, int cx, int cz, int rx, int rz, double limit) {
        return WalledVillageZone.normalizedDistance(cx, cz, rx, rz, bounds.minX(), bounds.minZ()) <= limit
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, bounds.minX(), bounds.maxZ()) <= limit
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, bounds.maxX(), bounds.minZ()) <= limit
            && WalledVillageZone.normalizedDistance(cx, cz, rx, rz, bounds.maxX(), bounds.maxZ()) <= limit;
    }

    private static boolean horizontalOverlap(BoundingBox a, BoundingBox b) {
        return a.maxX() >= b.minX() && a.minX() <= b.maxX()
            && a.maxZ() >= b.minZ() && a.minZ() <= b.maxZ();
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
