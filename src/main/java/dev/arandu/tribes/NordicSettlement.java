package dev.arandu.tribes;

import dev.arandu.tribes.politics.RegionalCulturePolicy;
import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import dev.arandu.tribes.politics.WalledVillageZone;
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
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Adaptive Nordic Viking settlement with moot square, chieftain hall, palisade, regional variants and harbor/shipyard. */
final class NordicSettlement {
    static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, "tribesofmca");
    static final RegistryObject<StructurePieceType> MODULE = PIECES.register("nordic_module", () -> NordicModulePiece::new);
    static final RegistryObject<StructurePieceType> PATH = PIECES.register("nordic_path", () -> NordicPathPiece::new);
    static final RegistryObject<StructurePieceType> PALISADE = PIECES.register("nordic_palisade", () -> NordicPalisadePiece::new);

    private record Lot(String name, int x, int z, Rotation rotation, int[][] bends) {}

    private static List<Lot> lotsFor(RegionalCulturePolicy.Climate climate) {
        String regionalHouse = switch (climate) {
            case COLD -> "turf_house";
            case COAST -> "fishing_hut";
            default -> "carpentry_workshop";
        };
        String outerCraft = climate == RegionalCulturePolicy.Climate.COAST ? "norse_harbor" : "norse_shipyard";
        return List.of(
            new Lot("moot_square", 0, 0, Rotation.NONE, new int[][]{}),
            new Lot("chieftain_hall", 0, -25, Rotation.NONE, new int[][]{{0, -9}, {0, 0}}),
            new Lot("timber_gate", 0, 48, Rotation.NONE, new int[][]{{0, 22}, {0, 0}}),
            new Lot("smithy", -24, -14, Rotation.COUNTERCLOCKWISE_90, new int[][]{{-12, -14}, {-8, 0}, {0, 0}}),
            new Lot("smithy", 34, -26, Rotation.CLOCKWISE_90, new int[][]{{20, -20}, {0, 0}}),
            new Lot("barn_stable", 24, -14, Rotation.CLOCKWISE_90, new int[][]{{12, -14}, {8, 0}, {0, 0}}),
            new Lot("barn_stable", -36, -28, Rotation.COUNTERCLOCKWISE_90, new int[][]{{-20, -20}, {0, 0}}),
            new Lot("timber_longhouse_large", -26, 12, Rotation.COUNTERCLOCKWISE_90, new int[][]{{-12, 12}, {-8, 0}, {0, 0}}),
            new Lot("timber_longhouse_large", 36, 26, Rotation.CLOCKWISE_90, new int[][]{{20, 20}, {0, 0}}),
            new Lot("timber_longhouse_medium", 24, 12, Rotation.CLOCKWISE_90, new int[][]{{12, 12}, {8, 0}, {0, 0}}),
            new Lot("timber_longhouse_medium", -34, 28, Rotation.COUNTERCLOCKWISE_90, new int[][]{{-20, 22}, {0, 0}}),
            new Lot("timber_longhouse_small", -16, 30, Rotation.CLOCKWISE_180, new int[][]{{-16, 20}, {0, 20}, {0, 0}}),
            new Lot("timber_longhouse_small", 20, -34, Rotation.NONE, new int[][]{{12, -22}, {0, 0}}),
            new Lot("timber_longhouse_small", -20, -34, Rotation.NONE, new int[][]{{-12, -22}, {0, 0}}),
            new Lot(regionalHouse, 16, 30, Rotation.CLOCKWISE_180, new int[][]{{16, 20}, {0, 20}, {0, 0}}),
            new Lot("watchtower", -34, 44, Rotation.NONE, new int[][]{{-24, 48}, {0, 48}}),
            new Lot("watchtower", 34, 44, Rotation.NONE, new int[][]{{24, 48}, {0, 48}}),
            new Lot(outerCraft, 26, 58, Rotation.NONE, new int[][]{{14, 54}, {0, 54}, {0, 48}})
        );
    }

    static Optional<Structure.GenerationStub> generate(Structure.GenerationContext context) {
        int x = context.chunkPos().getMinBlockX() + 8, z = context.chunkPos().getMinBlockZ() + 8;
        int center = ground(context, x, z);
        if (center == Integer.MIN_VALUE) return Optional.empty();
        if (!AdaptiveTerrainHelper.isCoreSiteDryAndCoherent(context, x, z, 44)) return Optional.empty();
        var biome = context.biomeSource().getNoiseBiome(x >> 2, Math.max(16, Math.floorDiv(center, 4)), z >> 2, context.randomState().sampler());
        var climate = RegionalCultures.climate(biome);
        var comp = SettlementCompositionCatalog.planForSettlement("nordic", context.seed(), context.chunkPos().x, context.chunkPos().z);
        var selectedLots = SettlementCompositionCatalog.selectLots("nordic", lotsFor(climate), Lot::name, comp.plan().counts(), context.seed() ^ ((long) x * 31L + z));
        if (!SettlementCompositionCatalog.hasMinimumHousingLots("nordic", selectedLots, Lot::name)) return Optional.empty();
        var modules = new ArrayList<NordicModulePiece>();
        var routes = new ArrayList<int[]>();
        Lot deferredGate = null;
        var deferredOuter = new ArrayList<Lot>();
        int maxCoreDx = 38;
        int maxCoreDz = 38;

        for (var lot : selectedLots) {
            if ("timber_gate".equals(lot.name())) { deferredGate = lot; continue; }
            if ("norse_harbor".equals(lot.name()) || "norse_shipyard".equals(lot.name())) { deferredOuter.add(lot); continue; }
            var id = new ResourceLocation("tribesofmca", "modular/nordic/rev21_" + lot.name());
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(id);
            var template = context.structureTemplateManager().getOrCreate(id);
            var size = template.getSize(lot.rotation());
            int left = x + lot.x() - size.getX() / 2;
            int front = z + lot.z() - size.getZ() / 2;
            var planOpt = AdaptiveTerrainHelper.planDryLot(context, left, front, size.getX(), size.getZ(), cat.maxCut(), cat.maxFill());
            if (planOpt.isEmpty() || Math.abs(planOpt.get().targetY() - center) > 6) {
                if ("moot_square".equals(lot.name())
                    || dev.arandu.tribes.politics.SettlementCompositionCatalog.isRequiredVillageLot("nordic", lot.name())) return Optional.empty();
                continue;
            }
            var origin = template.getZeroPositionWithTransform(new BlockPos(left, planOpt.get().targetY() - 2, front), Mirror.NONE, lot.rotation());
            var module = new NordicModulePiece(id, origin, lot.rotation(), template);
            for (var prior : modules) {
                if (prior.getBoundingBox().intersects(module.getBoundingBox())) return Optional.empty();
            }
            modules.add(module);
            var mb = module.getBoundingBox();
            maxCoreDx = Math.max(maxCoreDx, Math.max(Math.abs(mb.minX() - x), Math.abs(mb.maxX() - x)));
            maxCoreDz = Math.max(maxCoreDz, Math.max(Math.abs(mb.minZ() - z), Math.abs(mb.maxZ() - z)));
            if (lot.bends().length > 0) {
                BlockPos entry = origin.offset(StructureTemplate.calculateRelativePosition(
                    new StructurePlaceSettings().setRotation(lot.rotation()),
                    new BlockPos(template.getSize().getX() / 2, 3, template.getSize().getZ() - 1)));
                int[] route = new int[2 + lot.bends().length * 2];
                route[0] = entry.getX();
                route[1] = entry.getZ();
                for (int i = 0; i < lot.bends().length; i++) {
                    route[2 + i * 2] = x + lot.bends()[i][0];
                    route[3 + i * 2] = z + lot.bends()[i][1];
                }
                routes.add(route);
            }
        }
        List<int[]> coreBoxes = new ArrayList<>();
        for (var m : modules) {
            var mb = m.getBoundingBox();
            coreBoxes.add(new int[]{mb.minX(), mb.minZ(), mb.maxX(), mb.maxZ()});
        }
        int[] expandedAxes = WalledVillageZone.expandEllipseAxes(x, z, Math.max(48, maxCoreDx + 8), Math.max(48, maxCoreDz + 8), 76, coreBoxes);
        int rx = expandedAxes[0];
        int rz = expandedAxes[1];

        var kioskId = new ResourceLocation("tribesofmca", "modular/nordic/rev20_bounty_board_kiosk");
        var kioskTemplate = context.structureTemplateManager().getOrCreate(kioskId);
        var kioskSize = kioskTemplate.getSize(Rotation.NONE);
        for (int[] off : new int[][]{{12,0},{-12,0},{0,12},{0,-12},{14,14},{-14,14},{14,-14},{-14,-14},{18,0},{-18,0}}) {
            int kLeft = x + off[0] - kioskSize.getX() / 2;
            int kFront = z + off[1] - kioskSize.getZ() / 2;
            var kPlan = AdaptiveTerrainHelper.planDryLot(context, kLeft, kFront, kioskSize.getX(), kioskSize.getZ(), 4, 4);
            if (kPlan.isEmpty() || Math.abs(kPlan.get().targetY() - center) > 4) continue;
            var kOrigin = kioskTemplate.getZeroPositionWithTransform(new BlockPos(kLeft, kPlan.get().targetY() - 2, kFront), Mirror.NONE, Rotation.NONE);
            var kMod = new NordicModulePiece(kioskId, kOrigin, Rotation.NONE, kioskTemplate);
            boolean overlaps = false;
            for (var prior : modules) if (prior.getBoundingBox().intersects(kMod.getBoundingBox())) { overlaps = true; break; }
            if (!overlaps) {
                modules.add(kMod);
                int[] kAnchor = SettlementRoadHelper.exteriorKioskAnchor(kMod.getBoundingBox(), Rotation.NONE);
                routes.add(new int[]{kAnchor[0], kAnchor[1], x, z});
                break;
            }
        }

        NordicModulePiece gateModule = null;
        BoundingBox finalGateBox = new BoundingBox(x - 4, 0, z + rz - 4, x + 4, 255, z + rz + 4);
        if (deferredGate != null) {
            var gId = new ResourceLocation("tribesofmca", "modular/nordic/rev21_timber_gate");
            var gTemplate = context.structureTemplateManager().getOrCreate(gId);
            var gSize = gTemplate.getSize(deferredGate.rotation());
            int gLeft = x - gSize.getX() / 2;
            int gFront = z + rz - gSize.getZ() / 2;
            var gPlan = AdaptiveTerrainHelper.planDryLot(context, gLeft, gFront, gSize.getX(), gSize.getZ(), 4, 3);
            if (gPlan.isEmpty() || Math.abs(gPlan.get().targetY() - center) > 4) return Optional.empty();
            var gOrigin = gTemplate.getZeroPositionWithTransform(new BlockPos(gLeft, gPlan.get().targetY() - 2, gFront), Mirror.NONE, deferredGate.rotation());
            var gMod = new NordicModulePiece(gId, gOrigin, deferredGate.rotation(), gTemplate);
            for (var prior : modules) if (prior.getBoundingBox().intersects(gMod.getBoundingBox())) return Optional.empty();
            modules.add(gMod);
            gateModule = gMod;
            finalGateBox = gMod.getBoundingBox();
            BlockPos entry = gOrigin.offset(StructureTemplate.calculateRelativePosition(
                new StructurePlaceSettings().setRotation(deferredGate.rotation()), new BlockPos(gTemplate.getSize().getX() / 2, 3, gTemplate.getSize().getZ() - 1)));
            routes.add(new int[]{entry.getX(), entry.getZ(), x, z + rz / 2, x, z});
        }

        for (var ext : deferredOuter) {
            var extId = new ResourceLocation("tribesofmca", "modular/nordic/rev21_" + ext.name());
            var extTmpl = context.structureTemplateManager().getOrCreate(extId);
            var extSize = extTmpl.getSize(ext.rotation());
            int extZ = z + Math.max(ext.z(), rz + 8 + extSize.getZ() / 2);
            int extLeft = x + ext.x() - extSize.getX() / 2;
            int extFront = extZ - extSize.getZ() / 2;
            var extPlan = AdaptiveTerrainHelper.planDryLot(context, extLeft, extFront, extSize.getX(), extSize.getZ(), 4, 3);
            if (extPlan.isEmpty() || Math.abs(extPlan.get().targetY() - center) > 6) continue;
            var extOrigin = extTmpl.getZeroPositionWithTransform(new BlockPos(extLeft, extPlan.get().targetY() - 2, extFront), Mirror.NONE, ext.rotation());
            var extMod = new NordicModulePiece(extId, extOrigin, ext.rotation(), extTmpl);
            boolean overlaps = false;
            for (var prior : modules) if (prior.getBoundingBox().intersects(extMod.getBoundingBox())) { overlaps = true; break; }
            if (!overlaps) {
                modules.add(extMod);
                routes.add(new int[]{x + ext.x(), extFront, x, z + rz + 4, x, z + rz});
            }
        }

        var occupiedCatalogBoxes = new ArrayList<>(modules.stream().map(NordicModulePiece::getBoundingBox).toList());
        var existingTemplates = modules.stream().map(NordicModulePiece::templateId).toList();
        for (var cp : CatalogSettlementPlacer.selectAndPlaceLand("nordic", context, x, z, center, occupiedCatalogBoxes, routes, false, existingTemplates, rx, rz)) {
            if (cp instanceof NordicModulePiece nmp) modules.add(nmp);
        }
        BoundingBox gateBoxCopy = finalGateBox;
        NordicModulePiece finalGateMod = gateModule;
        var finalBoxes = modules.stream().map(NordicModulePiece::getBoundingBox).toList();
        var plannedRoutes = SettlementRoadHelper.planRoutes(context, x, z, finalBoxes, routes, false);
        return Optional.of(new Structure.GenerationStub(new BlockPos(x, center, z), builder -> {
            var wallProtectedBoxes = modules.stream()
                .filter(m -> m != finalGateMod)
                .map(NordicModulePiece::getBoundingBox).toList();
            int[] floorYs = modules.stream().mapToInt(NordicModulePiece::floorY).toArray();
            modules.forEach(builder::addPiece);
            builder.addPiece(new NordicPalisadePiece(x, center, z, rx, rz, gateBoxCopy, wallProtectedBoxes));
            builder.addPiece(new NordicPathPiece(x, center, z, plannedRoutes, finalBoxes, floorYs));
            builder.addPiece(new CulturalLandscapePiece("nordic", x, center, z, Math.max(rx, rz) + 6, finalBoxes, plannedRoutes));
        }));
    }

    private static int ground(Structure.GenerationContext c, int x, int z) {
        int top = c.chunkGenerator().getFirstOccupiedHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, c.heightAccessor(), c.randomState());
        var col = c.chunkGenerator().getBaseColumn(x, z, c.heightAccessor(), c.randomState());
        for (int y = top; y >= c.heightAccessor().getMinBuildHeight(); y--) {
            var s = col.getBlock(y);
            if (!s.getFluidState().isEmpty()) return Integer.MIN_VALUE;
            if (!s.isAir() && !s.is(BlockTags.LOGS) && !s.is(BlockTags.LEAVES)) return y;
        }
        return Integer.MIN_VALUE;
    }
}
