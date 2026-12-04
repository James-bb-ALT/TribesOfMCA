package dev.arandu.tribes;

import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Coastline-adaptive Caribbean Pirate port city with land districts, coastal transition, piers and moored fleet. */
final class PirateSettlement {
    static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, "tribesofmca");
    static final RegistryObject<StructurePieceType> MODULE = PIECES.register("pirate_module", () -> PirateModulePiece::new);
    static final RegistryObject<StructurePieceType> DOCK = PIECES.register("pirate_dock", () -> PirateDockPiece::new);
    static final RegistryObject<StructurePieceType> PATH = PIECES.register("pirate_path", () -> PiratePathPiece::new);
    static final RegistryObject<StructurePieceType> VEGETATION = PIECES.register("pirate_vegetation", () -> PirateVegetationPiece::new);
    static final RegistryObject<StructurePieceType> REAL_SHIP = PIECES.register("pirate_real_ship", () -> PirateRealShipPiece::new);

    /** Lot in coastal-local coordinates: +lz = seaward, +lx = starboard (right when facing sea). */
    private record Lot(String name, int lx, int lz, boolean faceSea, int[][] bends) {}

    private static final List<Lot> PORT_LOTS = List.of(
        // Land commercial & civic core
        new Lot("harbor_square", 0, -4, true, new int[][]{}),
        new Lot("captains_tavern", -22, -4, true, new int[][]{{-10, -4}, {0, -4}}),
        new Lot("captains_tavern", 26, -24, true, new int[][]{{14, -18}, {0, -4}}),
        new Lot("captains_residence", 0, -24, true, new int[][]{{0, -14}, {0, -4}}),
        // Land residential district
        new Lot("house_large", -23, -24, true, new int[][]{{-12, -24}, {0, -24}}),
        new Lot("house_large", -38, -22, true, new int[][]{{-24, -22}, {0, -24}}),
        new Lot("house_medium", 20, -4, true, new int[][]{{10, -4}, {0, -4}}),
        new Lot("house_medium", -36, -6, true, new int[][]{{-22, -6}, {0, -4}}),
        new Lot("house_small", 20, -22, true, new int[][]{{10, -22}, {0, -24}}),
        new Lot("house_small", 36, -12, true, new int[][]{{22, -10}, {0, -4}}),
        new Lot("house_small", -14, -38, true, new int[][]{{-8, -26}, {0, -24}}),
        // Defensive flank overlooking the harbor entrance
        new Lot("coastal_fort", 42, 4, true, new int[][]{{28, 4}, {18, 4}, {0, -4}}),
        new Lot("signal_tower", -32, 12, true, new int[][]{{-24, 12}, {-13, 4}, {0, -4}}),
        new Lot("signal_tower", 36, 18, true, new int[][]{{24, 14}, {0, -4}}),
        // Coastal transition zone (directly behind the shoreline quay at lz=22..26)
        new Lot("cargo_warehouse", -13, 14, true, new int[][]{{-13, 21}, {0, 21}, {0, -4}}),
        new Lot("cargo_warehouse", -34, 24, true, new int[][]{{-22, 22}, {0, 21}, {0, -4}}),
        new Lot("sailmakers_loft", 10, 12, true, new int[][]{{10, 21}, {0, 21}, {0, -4}}),
        new Lot("covered_shipyard", 26, 30, false, new int[][]{{16, 22}, {0, 22}})
    );

    static Optional<Structure.GenerationStub> generate(Structure.GenerationContext context) {
        int cx = context.chunkPos().getMinBlockX() + 8, cz = context.chunkPos().getMinBlockZ() + 8;
        var siteOpt = PirateCoastlineAnalyzer.analyze(context, cx, cz);
        if (siteOpt.isEmpty()) return Optional.empty();
        var site = siteOpt.get();

        var comp = SettlementCompositionCatalog.planForSettlement("pirates", context.seed(), context.chunkPos().x, context.chunkPos().z);
        var selectedLots = SettlementCompositionCatalog.selectLots("pirates", PORT_LOTS, Lot::name, comp.plan().counts(), context.seed() ^ ((long) cx * 31L + cz));
        if (!SettlementCompositionCatalog.hasMinimumHousingLots("pirates", selectedLots, Lot::name)) return Optional.empty();

        var modules = new ArrayList<PirateModulePiece>();
        var occupiedBoxes = new ArrayList<BoundingBox>();
        var routes = new ArrayList<int[]>();
        var routeFloors = new ArrayList<int[]>();
        var inspector = new dev.arandu.tribes.politics.SettlementPlacementValidator.InspectorLog();

        for (var lot : selectedLots) {
            var id = new ResourceLocation("tribesofmca", "modular/pirates/rev22_" + lot.name());
            var template = context.structureTemplateManager().getOrCreate(id);
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(id);
            Rotation baseRot = rotationFor(site.seaward(), lot.faceSea());
            int[] worldPos = toWorld(site, lot.lx(), lot.lz());

            PirateModulePiece bestMod = null;
            BlockPos bestOrigin = null;
            Rotation bestRot = baseRot;
            double bestCost = Double.MAX_VALUE;

            for (Rotation rot : new Rotation[]{baseRot, baseRot.getRotated(Rotation.CLOCKWISE_90), baseRot.getRotated(Rotation.COUNTERCLOCKWISE_90)}) {
                var size = template.getSize(rot);
                for (int[] shift : new int[][]{{0,0},{4,0},{-4,0},{0,4},{0,-4},{8,0},{-8,0}}) {
                    int wx = worldPos[0] + shift[0];
                    int wz = worldPos[1] + shift[1];
                    int left = wx - size.getX() / 2;
                    int front = wz - size.getZ() / 2;
                    if (!cat.waterAllowed() && !PirateCoastlineAnalyzer.isFootprintDry(context, left, front, size.getX(), size.getZ())) {
                        continue;
                    }
                    var eval = dev.arandu.tribes.politics.TerritorialAnalyzer.evaluateCandidate(
                        site.snapshot(), left, front, size.getX(), size.getZ(), cat, site.terraces().forLocalZ(lot.lz()));
                    int baseY = Math.max(eval.targetFloorY() - 2, site.seaLevel() - 1);
                    var origin = template.getZeroPositionWithTransform(new BlockPos(left, baseY, front), Mirror.NONE, rot);
                    var candidate = new PirateModulePiece(id, origin, rot, template, false);
                    boolean overlaps = PirateMooringManager.collides(candidate.getBoundingBox(), occupiedBoxes);
                    var res = dev.arandu.tribes.politics.SettlementPlacementValidator.validate(lot.name(), eval, cat, overlaps);
                    inspector.record(res);
                    if (res.valid() && eval.placementCost() < bestCost) {
                        bestCost = eval.placementCost();
                        bestMod = candidate;
                        bestOrigin = origin;
                        bestRot = rot;
                    }
                }
            }

            if (bestMod == null || bestOrigin == null) {
                if ("harbor_square".equals(lot.name())
                    || SettlementCompositionCatalog.isRequiredVillageLot("pirates", lot.name())) return Optional.empty();
                continue;
            }
            modules.add(bestMod);
            occupiedBoxes.add(bestMod.getBoundingBox());

            if (lot.bends().length > 0) {
                BlockPos entry = bestOrigin.offset(StructureTemplate.calculateRelativePosition(
                    new StructurePlaceSettings().setRotation(bestRot),
                    new BlockPos(template.getSize().getX() / 2, 3, template.getSize().getZ() - 1)));
                int[] route = new int[2 + lot.bends().length * 2];
                route[0] = entry.getX();
                route[1] = entry.getZ();
                for (int i = 0; i < lot.bends().length; i++) {
                    int[] wp = toWorld(site, lot.bends()[i][0], lot.bends()[i][1]);
                    route[2 + i * 2] = wp[0];
                    route[3 + i * 2] = wp[1];
                }
                routes.add(route);
                routeFloors.add(new int[]{bestOrigin.getY() + 2,
                    site.snapshot().sampleGround(route[2], route[3])});
            }
        }
        var kioskId = new ResourceLocation("tribesofmca", "modular/pirates/rev21_bounty_board_kiosk");
        var kioskTemplate = context.structureTemplateManager().getOrCreate(kioskId);
        Rotation kRot = rotationFor(site.seaward(), true);
        var kSize = kioskTemplate.getSize(kRot);
        for (int[] off : new int[][]{{12,-4},{-12,-4},{14,-14},{-14,-14},{0,-16},{18,-4},{-18,-4}}) {
            int[] wp = toWorld(site, off[0], off[1]);
            int kLeft = wp[0] - kSize.getX() / 2;
            int kFront = wp[1] - kSize.getZ() / 2;
            if (!PirateCoastlineAnalyzer.isFootprintDry(context, kLeft, kFront, kSize.getX(), kSize.getZ())) continue;
            int kG = PirateCoastlineAnalyzer.groundY(context, wp[0], wp[1]);
            if (kG == Integer.MIN_VALUE) continue;
            if (Math.abs(kG - site.terraces().townY()) > 6) continue;
            int kBaseY = kG - 2;
            var kOrigin = kioskTemplate.getZeroPositionWithTransform(new BlockPos(kLeft, kBaseY, kFront), Mirror.NONE, kRot);
            var kMod = new PirateModulePiece(kioskId, kOrigin, kRot, kioskTemplate, false);
            if (!PirateMooringManager.collides(kMod.getBoundingBox(), occupiedBoxes)) {
                modules.add(kMod);
                occupiedBoxes.add(kMod.getBoundingBox());
                int[] plazaWp = toWorld(site, 0, -4);
                int[] kAnchor = SettlementRoadHelper.exteriorKioskAnchor(kMod.getBoundingBox(), kRot);
                routes.add(new int[]{kAnchor[0], kAnchor[1], plazaWp[0], plazaWp[1]});
                routeFloors.add(new int[]{kOrigin.getY() + 2,
                    site.snapshot().sampleGround(plazaWp[0], plazaWp[1])});
                break;
            }
        }

        int[] plazaWpForCatalog = toWorld(site, 0, -4);
        var existingTemplates = modules.stream().map(PirateModulePiece::templateId).toList();
        var catalogPieces = CatalogSettlementPlacer.selectAndPlaceLand(
            "pirates", context, plazaWpForCatalog[0], plazaWpForCatalog[1], site.landY(),
            occupiedBoxes, routes, false, existingTemplates, 0, 0);
        for (var cp : catalogPieces) {
            if (cp instanceof PirateModulePiece pmp) {
                modules.add(pmp);
                routeFloors.add(new int[]{pmp.floorY(), site.landY()});
            }
        }
        while (routeFloors.size() < routes.size()) {
            routeFloors.add(new int[]{site.landY(), site.landY()});
        }

        // Moored fleet in navigable water scaled by archetype (zero collisions)
        if (NavalIntegrationAdapter.usesStaticFallback()) {
            tryPlaceVessel(context, site, NavalIntegrationAdapter.VesselClass.SLOOP, -8, 38, modules, occupiedBoxes);
            if (comp.archetype() != SettlementCompositionCatalog.Archetype.COASTAL_COVE) {
                tryPlaceVessel(context, site, NavalIntegrationAdapter.VesselClass.BRIGANTINE, 8, 44, modules, occupiedBoxes);
            }
            if (comp.archetype() == SettlementCompositionCatalog.Archetype.PORT_FORTRESS) {
                tryPlaceVessel(context, site, NavalIntegrationAdapter.VesselClass.GALLEON, -26, 52, modules, occupiedBoxes);
            }
        }

        var finalBoxes = modules.stream().map(PirateModulePiece::getBoundingBox).toList();
        var plannedRoutes = SettlementRoadHelper.planRoutesWithSnapshot(site.snapshot(), finalBoxes, routes, false);
        int[] buildingFloorYs = modules.stream().mapToInt(PirateModulePiece::floorY).toArray();
        return Optional.of(new Structure.GenerationStub(new BlockPos(cx, site.landY(), cz), builder -> {
            modules.forEach(builder::addPiece);
            builder.addPiece(new PirateDockPiece(cx, site.seaLevel(), cz, site.seaward(), site.shoreFwd(), occupiedBoxes));
            builder.addPiece(new PiratePathPiece(cx, site.landY(), cz, plannedRoutes, finalBoxes, buildingFloorYs));
            builder.addPiece(new PirateVegetationPiece(cx, site.landY(), cz, occupiedBoxes, plannedRoutes));
        }));
    }

    private static void tryPlaceVessel(Structure.GenerationContext c, PirateCoastlineAnalyzer.CoastalSite site,
                                       NavalIntegrationAdapter.VesselClass vc, int lx, int lz,
                                       List<PirateModulePiece> modules, List<BoundingBox> occupied) {
        var id = new ResourceLocation("tribesofmca", NavalIntegrationAdapter.fallbackTemplate(vc));
        var template = c.structureTemplateManager().getOrCreate(id);
        Rotation rot = rotationFor(site.seaward(), true);
        var size = template.getSize(rot);
        int[] wp = toWorld(site, lx, lz);
        int left = wp[0] - size.getX() / 2;
        int front = wp[1] - size.getZ() / 2;
        var origin = template.getZeroPositionWithTransform(new BlockPos(left, site.seaLevel() - 1, front), Mirror.NONE, rot);
        var piece = new PirateModulePiece(id, origin, rot, template, true);
        if (!PirateMooringManager.collides(piece.getBoundingBox(), occupied)
            && PirateMooringManager.hasNavigableWater(c, piece.getBoundingBox(), vc.minDepth)) {
            modules.add(piece);
            occupied.add(piece.getBoundingBox());
        }
    }

    private static int[] toWorld(PirateCoastlineAnalyzer.CoastalSite site, int lx, int lz) {
        int fx = site.seaward().getStepX(), fz = site.seaward().getStepZ();
        int rx = -fz, rz = fx;
        int shiftedLz = lz + (site.shoreFwd() - 22);
        return new int[]{site.cx() + fx * shiftedLz + rx * lx, site.cz() + fz * shiftedLz + rz * lx};
    }

    private static Rotation rotationFor(Direction seaward, boolean faceSea) {
        Direction target = faceSea ? seaward : seaward.getClockWise();
        return switch (target) {
            case SOUTH -> Rotation.NONE;
            case WEST -> Rotation.CLOCKWISE_90;
            case NORTH -> Rotation.CLOCKWISE_180;
            default -> Rotation.COUNTERCLOCKWISE_90;
        };
    }
}
