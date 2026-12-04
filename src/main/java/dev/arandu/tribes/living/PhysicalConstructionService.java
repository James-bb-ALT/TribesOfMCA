package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureRecord;
import dev.arandu.tribes.living.SettlementWallRegistry.PerimeterVersion;
import dev.arandu.tribes.living.SettlementWallRegistry.WallSegment;
import dev.arandu.tribes.politics.NaturalTreeSnapshot;
import dev.arandu.tribes.politics.NaturalTreeTransaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Physical ServerLevel construction, template extraction, whole-tree conflict resolution,
 * blueprint repair verification, Regrowth-style maintenance, and progressive wall/perimeter building.
 * Strictly preserves player blocks, chests/block entities, and unloaded chunks.
 */
public final class PhysicalConstructionService {
    public static final TagKey<Block> PROTECTED_FROM_CONSTRUCTION = BlockTags.create(new ResourceLocation("tribes", "protected_from_construction"));
    public static final TagKey<Block> PROTECTED_FROM_MAINTENANCE = BlockTags.create(new ResourceLocation("tribes", "protected_from_maintenance"));
    public static final TagKey<Block> WALL_FOUNDATIONS = BlockTags.create(new ResourceLocation("tribes", "wall_foundations"));
    public static final TagKey<Block> WALL_REPLACEABLE = BlockTags.create(new ResourceLocation("tribes", "wall_replaceable"));
    public static final TagKey<Block> ROAD_REPLACEABLE = BlockTags.create(new ResourceLocation("tribes", "road_replaceable"));
    public static final TagKey<Block> VALID_DEFENSIVE_MATERIALS = BlockTags.create(new ResourceLocation("tribes", "valid_defensive_materials"));
    public static final TagKey<Block> SETTLEMENT_ROADS = BlockTags.create(new ResourceLocation("tribes", "settlement_roads"));

    private static final Map<UUID, List<PlannedBlock>> ACTIVE_PLANS = new HashMap<>();

    public record PlannedBlock(BlockPos pos, BlockState state, boolean needsSupport) {}

    private PhysicalConstructionService() {}

    public static void clearCachedPlans() {
        ACTIVE_PLANS.clear();
    }

    public static boolean isProtectedBlock(ServerLevel level, BlockPos pos, SettlementRecord settlement) {
        if (!level.isLoaded(pos)) return true;
        BlockState state = level.getBlockState(pos);
        if (state.is(PROTECTED_FROM_CONSTRUCTION) || state.is(PROTECTED_FROM_MAINTENANCE)) return true;
        if (level.getBlockEntity(pos) != null || level.getBlockEntity(pos) instanceof Container) return true;
        var sr = settlement.structures.findContaining(pos);
        return sr != null && sr.authorizedPlayerMods.contains(pos.asLong());
    }

    /** Whole-tree atomic clearing before physical preparation so partial tree canopies never remain. */
    public static void clearConflictingTreesSafely(ServerLevel level, BlockPos origin, BlockPos size, SettlementRecord settlement) {
        int minX = origin.getX() - 1;
        int minZ = origin.getZ() - 1;
        int maxX = origin.getX() + Math.max(1, size.getX()) + 1;
        int maxZ = origin.getZ() + Math.max(1, size.getZ()) + 1;
        int baseY = origin.getY();

        NaturalTreeTransaction.Target target = new NaturalTreeTransaction.Target() {
            @Override
            public NaturalTreeSnapshot.Kind get(NaturalTreeSnapshot.Pos point) {
                BlockPos p = new BlockPos(point.x(), point.y(), point.z());
                if (!level.isLoaded(p)) return NaturalTreeSnapshot.Kind.UNAVAILABLE;
                if (isProtectedBlock(level, p, settlement)) return NaturalTreeSnapshot.Kind.PROTECTED;
                BlockState st = level.getBlockState(p);
                if (st.isAir()) return NaturalTreeSnapshot.Kind.AIR;
                if (st.is(BlockTags.LOGS)) return NaturalTreeSnapshot.Kind.LOG;
                if (st.is(BlockTags.LEAVES)) {
                    if (!st.hasProperty(LeavesBlock.PERSISTENT) || st.getValue(LeavesBlock.PERSISTENT)) {
                        return NaturalTreeSnapshot.Kind.PERSISTENT_LEAF;
                    }
                    return NaturalTreeSnapshot.Kind.NATURAL_LEAF;
                }
                if (st.is(BlockTags.DIRT) || st.is(BlockTags.SAND)) return NaturalTreeSnapshot.Kind.GROUND;
                return NaturalTreeSnapshot.Kind.OTHER;
            }

            @Override
            public boolean removeAtomically(List<NaturalTreeTransaction.Change> changes) {
                for (var ch : changes) {
                    BlockPos p = new BlockPos(ch.position().x(), ch.position().y(), ch.position().z());
                    if (level.isLoaded(p)) {
                        level.setBlock(p, Blocks.AIR.defaultBlockState(), 3);
                    }
                }
                return true;
            }
        };

        Set<Long> visitedLogs = new HashSet<>();
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = baseY; y <= baseY + 6; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    if (!level.isLoaded(p) || visitedLogs.contains(p.asLong())) continue;
                    if (level.getBlockState(p).is(BlockTags.LOGS) && !isProtectedBlock(level, p, settlement)) {
                        var res = NaturalTreeSnapshot.identify(target, new NaturalTreeSnapshot.Pos(x, y, z), 8, 24, 1024);
                        for (var log : res.logs()) {
                            visitedLogs.add(new BlockPos(log.x(), log.y(), log.z()).asLong());
                        }
                        if (res.complete()) {
                            NaturalTreeTransaction.remove(target, res);
                        }
                    }
                }
            }
        }
    }

    /**
     * Advance one loaded work order progressively (up to maxBlocksPerStep blocks) on the server thread,
     * walking an available citizen builder if nearby without teleporting.
     */
    public static int stepWorkOrderInWorld(
        ServerLevel level,
        SettlementRecord settlement,
        SettlementWorkOrder wo,
        @Nullable Mob builderNpc,
        int maxBlocksPerStep,
        long nowTick
    ) {
        if (!level.isLoaded(wo.location)) return 0;

        if (wo.state == WorkOrderState.PLANNED || wo.state == WorkOrderState.APPROVED || wo.state == WorkOrderState.WAITING_RESOURCES) {
            if (wo.hasMissingMaterials()) return 0;
            wo.transitionTo(WorkOrderState.PREPARING, nowTick, "Materiais disponíveis; preparando canteiro");
            if (wo.type == WorkOrderType.BUILD_STRUCTURE || wo.type == WorkOrderType.BUILD_WATCHTOWER || wo.type == WorkOrderType.BUILD_DOCK) {
                clearConflictingTreesSafely(level, wo.location, wo.reservedSize, settlement);
            }
            wo.transitionTo(WorkOrderState.IN_PROGRESS, nowTick, "Construcao progressiva iniciada");
        }
        if (wo.state != WorkOrderState.IN_PROGRESS) return 0;

        if (wo.type == WorkOrderType.REPAIR_WALL || wo.type == WorkOrderType.BUILD_WALL || wo.type == WorkOrderType.HEIGHTEN_WALL || wo.type == WorkOrderType.EXPAND_PERIMETER) {
            return stepWallOrder(level, settlement, wo, builderNpc, maxBlocksPerStep, nowTick);
        }

        List<PlannedBlock> plan = ACTIVE_PLANS.computeIfAbsent(wo.orderId, id -> buildPlanForOrder(level, settlement, wo));
        if (plan.isEmpty()) {
            SettlementDevelopmentPlanner.completeOrderInModel(settlement, wo, nowTick);
            return 0;
        }
        wo.totalSteps = plan.size();

        int placed = 0;
        int limit = Math.max(1, Math.min(maxBlocksPerStep, plan.size() - wo.completedSteps));
        while (wo.completedSteps < plan.size() && placed < limit) {
            PlannedBlock step = plan.get(wo.completedSteps);
            if (!level.isLoaded(step.pos())) break;

            if (builderNpc != null && builderNpc.isAlive() && builderNpc.distanceToSqr(step.pos().getX() + 0.5, step.pos().getY(), step.pos().getZ() + 0.5) > 25.0) {
                builderNpc.getNavigation().moveTo(step.pos().getX() + 0.5, step.pos().getY(), step.pos().getZ() + 0.5, 1.0);
            }

            if (!isProtectedBlock(level, step.pos(), settlement)) {
                BlockState cur = level.getBlockState(step.pos());
                if (!cur.equals(step.state()) && (cur.isAir() || cur.canBeReplaced() || wo.type == WorkOrderType.REPAIR_STRUCTURE)) {
                    level.setBlock(step.pos(), step.state(), 3);
                }
            }
            wo.completedSteps++;
            placed++;
            updatePhaseFromProgress(wo);
        }

        if (wo.completedSteps >= plan.size()) {
            // Remove any temporary scaffolding left by construction
            for (BlockPos scaff : wo.temporaryScaffolds) {
                if (level.isLoaded(scaff) && level.getBlockState(scaff).is(Blocks.SCAFFOLDING)) {
                    level.setBlock(scaff, Blocks.AIR.defaultBlockState(), 3);
                }
            }
            wo.temporaryScaffolds.clear();
            ACTIVE_PLANS.remove(wo.orderId);
            SettlementDevelopmentPlanner.completeOrderInModel(settlement, wo, nowTick);
            registerBlueprintSnapshot(settlement, wo, plan);
        }
        return placed;
    }

    private static int stepWallOrder(
        ServerLevel level,
        SettlementRecord settlement,
        SettlementWorkOrder wo,
        @Nullable Mob builderNpc,
        int maxBlocksPerStep,
        long nowTick
    ) {
        List<WallSegment> targets = new ArrayList<>();
        if (wo.type == WorkOrderType.EXPAND_PERIMETER) {
            var pending = settlement.walls.pendingExpansion();
            if (pending != null) {
                for (WallSegment ws : settlement.walls.allSegments()) {
                    if (ws.perimeterVersion == pending.version) targets.add(ws);
                }
            }
        } else {
            String[] parts = wo.dedupeKey.split(":");
            if (parts.length >= 2) {
                WallSegment seg = settlement.walls.segment(parts[1]);
                if (seg != null) targets.add(seg);
            }
        }
        if (targets.isEmpty()) {
            SettlementDevelopmentPlanner.completeOrderInModel(settlement, wo, nowTick);
            return 0;
        }

        Block block = BuiltInRegistries.BLOCK.getOptional(new ResourceLocation(wo.blueprintId))
            .orElseGet(() -> BuiltInRegistries.BLOCK.get(new ResourceLocation(CulturalBlueprintCatalog.fallbackWallBlock(settlement.civilizationId))));
        if (block == Blocks.AIR) block = Blocks.COBBLESTONE;

        int placed = 0;
        for (WallSegment seg : targets) {
            for (BlockPos col : seg.columns) {
                if (!level.isLoaded(col)) continue;
                int ground = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, col.getX(), col.getZ()) - 1;
                if (ground < level.getMinBuildHeight() + 2) ground = col.getY();

                if (seg.gateColumns.contains(col.asLong())) {
                    // Leave physical open gate clearance so villagers & guards can pass unobstructed
                    BlockPos gateBase = new BlockPos(col.getX(), ground + 1, col.getZ());
                    if (!isProtectedBlock(level, gateBase, settlement) && level.getBlockState(gateBase).isAir()) {
                        level.setBlock(gateBase, Blocks.OAK_FENCE_GATE.defaultBlockState().setValue(FenceGateBlock.OPEN, true), 3);
                    }
                    continue;
                }

                // Clear small replaceable shrubs on column before building
                int h = seg.expectedHeight;
                for (int dy = 1; dy <= h; dy++) {
                    BlockPos wp = new BlockPos(col.getX(), ground + dy, col.getZ());
                    if (!isProtectedBlock(level, wp, settlement) && (level.getBlockState(wp).isAir() || level.getBlockState(wp).is(WALL_REPLACEABLE))) {
                        level.setBlock(wp, block.defaultBlockState(), 3);
                        placed++;
                        if (placed >= maxBlocksPerStep) break;
                    }
                }
                if (seg.overhangAdded && placed < maxBlocksPerStep) {
                    // Architectural anti-climb ledge near top of wall
                    BlockPos lip = new BlockPos(col.getX(), ground + h + 1, col.getZ());
                    if (!isProtectedBlock(level, lip, settlement) && level.getBlockState(lip).isAir()) {
                        level.setBlock(lip, Blocks.COBBLESTONE_SLAB.defaultBlockState(), 3);
                    }
                }
                seg.markColumnRepaired(col, nowTick);
                if (placed >= maxBlocksPerStep) break;
            }
            if (placed >= maxBlocksPerStep) break;
        }
        wo.completedSteps = Math.min(wo.totalSteps, wo.completedSteps + Math.max(1, placed));
        if (placed == 0 || wo.completedSteps >= wo.totalSteps) {
            for (WallSegment seg : targets) seg.constructed = true;
            SettlementDevelopmentPlanner.completeOrderInModel(settlement, wo, nowTick);
        }
        return placed;
    }

    private static List<PlannedBlock> buildPlanForOrder(ServerLevel level, SettlementRecord settlement, SettlementWorkOrder wo) {
        List<ConstructionTraversal.BlockStep> raw = new ArrayList<>();
        Map<BlockPos, BlockState> stateByPos = new LinkedHashMap<>();

        if (wo.blueprintId != null && !wo.blueprintId.isEmpty() && wo.blueprintId.contains("/")) {
            ResourceLocation tid = new ResourceLocation(wo.blueprintId);
            StructureTemplate tpl = level.getStructureManager().getOrCreate(tid);
            Rotation rot = switch (Math.floorMod(wo.rotationSteps, 4)) {
                case 1 -> Rotation.CLOCKWISE_90;
                case 2 -> Rotation.CLOCKWISE_180;
                case 3 -> Rotation.COUNTERCLOCKWISE_90;
                default -> Rotation.NONE;
            };
            StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rot).setMirror(Mirror.NONE);
            CompoundTag savedTpl = tpl.save(new CompoundTag());
            ListTag paletteTag = savedTpl.getList("palette", Tag.TAG_COMPOUND);
            ListTag blocksTag = savedTpl.getList("blocks", Tag.TAG_COMPOUND);
            var blockLookup = level.holderLookup(Registries.BLOCK);
            List<BlockState> resolvedPalette = new ArrayList<>(paletteTag.size());
            for (int i = 0; i < paletteTag.size(); i++) {
                resolvedPalette.add(NbtUtils.readBlockState(blockLookup, paletteTag.getCompound(i)));
            }
            for (int i = 0; i < blocksTag.size(); i++) {
                CompoundTag bTag = blocksTag.getCompound(i);
                int stateIdx = bTag.getInt("state");
                if (stateIdx < 0 || stateIdx >= resolvedPalette.size()) continue;
                BlockState rawState = resolvedPalette.get(stateIdx);
                if (rawState.isAir() || rawState.is(Blocks.STRUCTURE_VOID) || rawState.is(Blocks.JIGSAW)) continue;
                ListTag posTag = bTag.getList("pos", Tag.TAG_INT);
                if (posTag.size() < 3) continue;
                BlockPos relPos = new BlockPos(posTag.getInt(0), posTag.getInt(1), posTag.getInt(2));
                BlockPos worldPos = wo.location.offset(StructureTemplate.calculateRelativePosition(settings, relPos));
                BlockState transformed = rawState.rotate(level, worldPos, rot);
                String bid = BuiltInRegistries.BLOCK.getKey(transformed.getBlock()).toString();
                boolean dep = ConstructionTraversal.isSupportDependentBlockId(bid) || !transformed.canOcclude();
                int rank = relPos.getY() <= 0 ? 0 : (dep ? 3 : 1);
                raw.add(new ConstructionTraversal.BlockStep(worldPos, bid, rank, dep, false));
                stateByPos.put(worldPos, transformed);
            }
        }

        // Whole-sapling cultural reforestation for PLANT_TREE / LANDSCAPE_AREA (never partial bare leaves)
        if (wo.type == WorkOrderType.PLANT_TREE || wo.type == WorkOrderType.LANDSCAPE_AREA) {
            Block sapling = switch (settlement.civilizationId) {
                case "guarani", "maya" -> Blocks.JUNGLE_SAPLING;
                case "haudenosaunee" -> Blocks.BIRCH_SAPLING;
                case "hausa" -> Blocks.ACACIA_SAPLING;
                case "nordic" -> Blocks.SPRUCE_SAPLING;
                default -> Blocks.OAK_SAPLING;
            };
            int groundY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, wo.location.getX(), wo.location.getZ()) - 1;
            BlockPos soil = new BlockPos(wo.location.getX(), groundY, wo.location.getZ());
            BlockPos above = soil.above();
            if (level.isLoaded(above) && level.getBlockState(above).isAir()
                && !isProtectedBlock(level, above, settlement)
                && (level.getBlockState(soil).is(Blocks.GRASS_BLOCK) || level.getBlockState(soil).is(Blocks.DIRT))) {
                raw.add(new ConstructionTraversal.BlockStep(above, BuiltInRegistries.BLOCK.getKey(sapling).toString(), 3, true, false));
                stateByPos.put(above, sapling.defaultBlockState());
            }
            return raw.stream().map(s -> new PlannedBlock(s.worldPos(), stateByPos.get(s.worldPos()), s.needsSupport())).toList();
        }

        // Fallback structural blueprint if running synthetic or custom template id without NBT palette
        if (raw.isEmpty()) {
            Block wallBlk = BuiltInRegistries.BLOCK.get(new ResourceLocation(CulturalBlueprintCatalog.fallbackWallBlock(settlement.civilizationId)));
            if (wallBlk == Blocks.AIR) wallBlk = Blocks.OAK_PLANKS;
            if (wo.type == WorkOrderType.BUILD_WATCHTOWER) {
                int w = 5, d = 5, deckY = 4, topY = 7;
                Block postBlk = BuiltInRegistries.BLOCK.getOptional(new ResourceLocation(CulturalBlueprintCatalog.preferredWallBlock(settlement.civilizationId))).orElse(Blocks.OAK_LOG);
                if (postBlk == Blocks.AIR) postBlk = Blocks.OAK_LOG;
                for (int dy = 0; dy <= topY; dy++) {
                    for (int dx = 0; dx < w; dx++) {
                        for (int dz = 0; dz < d; dz++) {
                            boolean corner = (dx == 0 || dx == w - 1) && (dz == 0 || dz == d - 1);
                            boolean edge = dx == 0 || dx == w - 1 || dz == 0 || dz == d - 1;
                            BlockPos wp = wo.location.offset(dx, dy, dz);
                            if (dy == 0 && corner) {
                                addStep(raw, stateByPos, wp, postBlk.defaultBlockState(), 0, false);
                            } else if (dy > 0 && dy < topY && corner) {
                                addStep(raw, stateByPos, wp, postBlk.defaultBlockState(), 1, false);
                            } else if (dy == deckY) {
                                addStep(raw, stateByPos, wp, wallBlk.defaultBlockState(), 1, false);
                            } else if (dy == deckY + 1 && edge && !corner) {
                                addStep(raw, stateByPos, wp, Blocks.OAK_FENCE.defaultBlockState(), 3, true);
                            } else if (dy == deckY + 1 && dx == w / 2 && dz == d / 2) {
                                addStep(raw, stateByPos, wp, Blocks.TORCH.defaultBlockState(), 3, true);
                            } else if (dy == topY) {
                                addStep(raw, stateByPos, wp, Blocks.OAK_SLAB.defaultBlockState(), 2, true);
                            }
                        }
                    }
                }
            } else {
                int w = Math.max(5, wo.reservedSize.getX()), h = Math.max(4, wo.reservedSize.getY()), d = Math.max(5, wo.reservedSize.getZ());
                for (int dy = 0; dy < h; dy++) {
                    for (int dx = 0; dx < w; dx++) {
                        for (int dz = 0; dz < d; dz++) {
                            boolean floor = dy == 0;
                            boolean roof = dy == h - 1;
                            boolean wall = dx == 0 || dx == w - 1 || dz == 0 || dz == d - 1;
                            if (!floor && !roof && !wall) continue;
                            if (wall && dy >= 1 && dy <= 2 && dx == w / 2 && dz == 0) continue; // front entrance
                            BlockPos wp = wo.location.offset(dx, dy, dz);
                            BlockState st = roof ? Blocks.OAK_SLAB.defaultBlockState() : wallBlk.defaultBlockState();
                            String bid = BuiltInRegistries.BLOCK.getKey(st.getBlock()).toString();
                            raw.add(new ConstructionTraversal.BlockStep(wp, bid, dy == 0 ? 0 : (roof ? 2 : 1), roof, false));
                            stateByPos.put(wp, st);
                        }
                    }
                }
            }
        }

        var ordered = ConstructionTraversal.orderSteps(raw, wo.traversalStrategy);
        List<PlannedBlock> result = new ArrayList<>(ordered.size());
        for (var s : ordered) {
            BlockState st = stateByPos.get(s.worldPos());
            if (st != null) result.add(new PlannedBlock(s.worldPos(), st, s.needsSupport()));
        }
        return result;
    }

    private static void addStep(List<ConstructionTraversal.BlockStep> raw, Map<BlockPos, BlockState> stateByPos, BlockPos wp, BlockState st, int rank, boolean dep) {
        String bid = BuiltInRegistries.BLOCK.getKey(st.getBlock()).toString();
        raw.add(new ConstructionTraversal.BlockStep(wp, bid, rank, dep, false));
        stateByPos.put(wp, st);
    }

    private static void registerBlueprintSnapshot(SettlementRecord settlement, SettlementWorkOrder wo, List<PlannedBlock> plan) {
        String id = "st_" + wo.orderId.toString().substring(0, 8);
        StructureRecord existing = settlement.structures.get(id);
        if (existing != null) {
            for (PlannedBlock pb : plan) {
                existing.expectedBlocksSnapshot.put(pb.pos().asLong(), BuiltInRegistries.BLOCK.getKey(pb.state().getBlock()).toString());
            }
        }
    }

    private static void updatePhaseFromProgress(SettlementWorkOrder wo) {
        double p = wo.progressRatio();
        if (p < 0.15) wo.currentPhase = ConstructionPhase.FOUNDATION;
        else if (p < 0.45) wo.currentPhase = ConstructionPhase.WALLS;
        else if (p < 0.75) wo.currentPhase = ConstructionPhase.ROOF;
        else if (p < 0.90) wo.currentPhase = ConstructionPhase.DECORATION;
        else wo.currentPhase = ConstructionPhase.FINAL_VALIDATION;
    }

    /**
     * Regrowth-inspired incremental local maintenance (1-3 operations per sweep):
     * patches small road breaks, fills dangerous holes, and adds culturally authentic lamps in dark spots.
     */
    public static int performIncrementalMaintenance(
        ServerLevel level,
        SettlementRecord settlement,
        int maxEdits
    ) {
        int edits = 0;
        String roadId = CulturalBlueprintCatalog.preferredRoadBlock(settlement.civilizationId);
        Block roadBlock = BuiltInRegistries.BLOCK.getOptional(new ResourceLocation(roadId)).orElse(Blocks.DIRT_PATH);
        if (roadBlock == Blocks.AIR) roadBlock = Blocks.DIRT_PATH;

        // 1. Repair up to 2 road defects/holes around existing road nodes
        for (BlockPos node : settlement.roadNodes) {
            if (edits >= maxEdits) break;
            if (!level.isLoaded(node)) continue;
            BlockPos groundPos = new BlockPos(node.getX(),
                level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, node.getX(), node.getZ()) - 1, node.getZ());
            if (isProtectedBlock(level, groundPos, settlement)) continue;

            BlockState gs = level.getBlockState(groundPos);
            if (!gs.is(SETTLEMENT_ROADS) && !gs.is(roadBlock) && (gs.is(ROAD_REPLACEABLE) || gs.is(Blocks.GRASS_BLOCK) || gs.is(Blocks.DIRT))) {
                level.setBlock(groundPos, roadBlock.defaultBlockState(), 3);
                edits++;
            }

            // 2. Dark spot lighting (only natural blockLight <= 1, respecting cultural palette: torch for Guarani/Haud, lantern/post for Hausa/Maya/Nordic/Pirates)
            if (edits < maxEdits && settlement.darkSpotRatio >= 0.15) {
                BlockPos beside = groundPos.offset(1, 1, 0);
                if (level.isLoaded(beside) && level.getBlockState(beside).isAir()
                    && !isProtectedBlock(level, beside, settlement)
                    && level.getBrightness(LightLayer.BLOCK, beside) <= 1
                    && level.getBlockState(beside.below()).isSolidRender(level, beside.below())) {
                    if ("guarani".equals(settlement.civilizationId) || "haudenosaunee".equals(settlement.civilizationId)) {
                        level.setBlock(beside, Blocks.TORCH.defaultBlockState(), 3);
                    } else {
                        level.setBlock(beside, Blocks.OAK_FENCE.defaultBlockState(), 3);
                        if (level.getBlockState(beside.above()).isAir()) {
                            level.setBlock(beside.above(), Blocks.TORCH.defaultBlockState(), 3);
                        }
                    }
                    edits++;
                    settlement.darkSpotRatio = Math.max(0.0, settlement.darkSpotRatio - 0.15);
                }
            }
        }
        return edits;
    }
}
