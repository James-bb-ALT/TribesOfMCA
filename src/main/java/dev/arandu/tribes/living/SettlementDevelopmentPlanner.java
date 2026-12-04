package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;
import dev.arandu.tribes.living.SettlementStructureRegistry.StructureCategory;
import dev.arandu.tribes.living.SettlementWallRegistry.PerimeterVersion;
import dev.arandu.tribes.living.SettlementWallRegistry.WallSegment;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Predicate;

/**
 * Coordinates incremental autonomous growth, organic lot selection, safe versioned perimeter
 * expansion, decay/ruin recovery, daughter-settlement expeditions, and LOD 2 strategic ticks.
 */
public final class SettlementDevelopmentPlanner {
    private SettlementDevelopmentPlanner() {}

    /**
     * Find a valid non-overlapping site for a new structure, placing essential buildings inside
     * the protected core when fortified or scheduling perimeter expansion first if space runs out.
     */
    public static @Nullable BlockPos findOrganicBuildSite(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        BlockPos requestedSize,
        StructureCategory category,
        Predicate<BlockPos> isProtectedOrBlocked
    ) {
        boolean requiresCoreProtection = category != StructureCategory.AGRICULTURAL && category != StructureCategory.NAVAL;
        PerimeterVersion activeWall = s.walls.activePerimeter();
        int maxR = Math.max(24, s.administrativeRadius);
        int baseY = s.centerPos.getY();

        for (int radius = 10; radius <= maxR; radius += 4) {
            for (int angleDeg = 0; angleDeg < 360; angleDeg += 24) {
                double rad = Math.toRadians(angleDeg + ((s.structures.all().size() * 37) % 24));
                int x = s.centerPos.getX() + (int) Math.round(Math.cos(rad) * radius) - requestedSize.getX() / 2;
                int z = s.centerPos.getZ() + (int) Math.round(Math.sin(rad) * radius) - requestedSize.getZ() / 2;
                BlockPos cand = new BlockPos(x, baseY, z);

                if (requiresCoreProtection && activeWall != null) {
                    BlockPos mid = cand.offset(requestedSize.getX() / 2, 1, requestedSize.getZ() / 2);
                    if (!activeWall.contains(mid.getX(), mid.getY(), mid.getZ())) {
                        continue;
                    }
                }
                if (s.structures.overlapsAny(cand, requestedSize, 3)) continue;
                if (workOrders.hasAreaConflict(s.settlementId, cand, requestedSize)) continue;

                boolean protectedHit = false;
                if (isProtectedOrBlocked != null) {
                    for (int dx = 0; dx < requestedSize.getX() && !protectedHit; dx += 2) {
                        for (int dz = 0; dz < requestedSize.getZ(); dz += 2) {
                            if (isProtectedOrBlocked.test(cand.offset(dx, 0, dz))) {
                                protectedHit = true;
                                break;
                            }
                        }
                    }
                }
                if (!protectedHit) {
                    return cand;
                }
            }
        }
        return null;
    }

    /**
     * Propose a safe outer expansion ring when internal capacity is exhausted, never dropping the
     * active spawn-protection core until the new perimeter version reaches READY_TO_ACTIVATE.
     */
    public static @Nullable SettlementWorkOrder planSafePerimeterExpansion(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        BlockPos intendedNewLotCenter,
        long nowTick
    ) {
        if (s.walls.pendingExpansion() != null) {
            return null;
        }
        PerimeterVersion cur = s.walls.activePerimeter();
        int nextVersion = cur != null ? cur.version + 1 : 1;
        SettlementDoctrineCatalog.DoctrineSettings doc = SettlementDoctrineCatalog.forDoctrine(s.defenseDoctrine);

        Set<BlockPos> roadSet = new HashSet<>(s.roadNodes);
        AdaptivePerimeterPlanner.PerimeterCandidate candidate = AdaptivePerimeterPlanner.planPerimeter(
            s, nextVersion, 8, doc.initialWallHeight(),
            intendedNewLotCenter != null ? List.of(intendedNewLotCenter) : List.of(),
            roadSet::contains,
            s.centerPos.getY()
        );
        candidate.perimeter().state = PerimeterVersionState.UNDER_CONSTRUCTION;
        s.walls.putPerimeter(candidate.perimeter());
        for (WallSegment ws : candidate.segments()) {
            s.walls.putSegment(ws);
        }

        SettlementWorkOrder wo = new SettlementWorkOrder(
            UUID.randomUUID(), s.settlementId, WorkOrderType.EXPAND_PERIMETER,
            "expand_perimeter:v" + nextVersion, 75,
            "Expansao segura do perimetro defensivo v" + nextVersion,
            s.centerPos, new BlockPos(4, doc.initialWallHeight(), 4),
            CulturalBlueprintCatalog.preferredWallBlock(s.civilizationId), 0, TraversalStrategy.LINEAR, nowTick
        );
        int cols = Math.max(8, candidate.perimeter().orderedBoundaryNodes.size());
        wo.requiredMaterials.put(CulturalBlueprintCatalog.preferredWallBlock(s.civilizationId), cols * doc.initialWallHeight());
        wo.totalSteps = cols;
        SettlementWorkOrder queued = workOrders.enqueueIfAbsent(wo);
        if (queued != null) {
            s.recordHistory(nowTick, "Proposta expansao de muralha v" + nextVersion + " (nos=" + cols + ")");
        }
        return queued;
    }

    /**
     * Advance strategic decisions and enqueue deduped development orders within cooldown/concurrency limits.
     */
    public static void evaluateStrategicStep(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        SettlementRequestSystem requests,
        Predicate<BlockPos> isProtectedOrBlocked,
        long nowTick
    ) {
        s.securityIndex = SettlementSecurityIndex.compute(s, nowTick);
        SettlementDoctrineCatalog.CultureConfig cfg = SettlementDoctrineCatalog.forCulture(s.civilizationId);
        var needs = SettlementNeedsEvaluator.evaluateAll(s);
        var decisions = SettlementStrategicAI.rankActions(s, needs);

        SettlementDefensePlanner.evaluateAdaptiveDefenseLearning(s, workOrders, nowTick);

        if (nowTick - s.lastGrowthOrderTick < cfg.thresholds().growthCooldownTicks() / 2) {
            return;
        }
        int activeCount = workOrders.countActiveBuildingOrders(s.settlementId);
        if (activeCount >= cfg.thresholds().maxConcurrentWorkOrders()) {
            return;
        }

        for (SettlementStrategicAI.DecisionCandidate cand : decisions) {
            if (!cand.allowedByPrerequisites() || cand.utilityScore() <= 12.0) continue;
            if (cand.orderType() == WorkOrderType.REPAIR_WALL || cand.orderType() == WorkOrderType.BUILD_WATCHTOWER
                || cand.orderType() == WorkOrderType.HEIGHTEN_WALL) {
                continue; // Handled directly with exact segment targets in evaluateAdaptiveDefenseLearning
            }
            if (cand.orderType() == WorkOrderType.REPAIR_STRUCTURE) {
                for (SettlementStructureRegistry.StructureRecord sr : s.structures.all()) {
                    if (sr.damagedBlocks.isEmpty()) continue;
                    SettlementWorkOrder wo = new SettlementWorkOrder(
                        UUID.randomUUID(), s.settlementId, WorkOrderType.REPAIR_STRUCTURE,
                        "repair_struct:" + sr.structureId, 86,
                        "Reparar estrutura " + sr.structureId,
                        sr.origin, sr.size, sr.templateId, sr.rotationSteps,
                        TraversalStrategy.DEPENDENCY_BASED, nowTick
                    );
                    wo.requiredMaterials.put(CulturalBlueprintCatalog.fallbackWallBlock(s.civilizationId), Math.max(2, sr.damagedBlocks.size()));
                    wo.totalSteps = Math.max(1, sr.damagedBlocks.size());
                    if (workOrders.enqueueIfAbsent(wo) != null) {
                        s.lastGrowthOrderTick = nowTick;
                        return;
                    }
                }
                continue;
            }
            if (cand.orderType() == WorkOrderType.BUILD_STRUCTURE || cand.orderType() == WorkOrderType.BUILD_DOCK) {
                StructureCategory cat = switch (cand.sourceNeed()) {
                    case HOUSING, HOUSING_URGENT -> StructureCategory.RESIDENTIAL;
                    case FOOD -> StructureCategory.AGRICULTURAL;
                    case STORAGE -> StructureCategory.STORAGE;
                    case PRODUCTION -> StructureCategory.PRODUCTION;
                    case NAVAL_INFRASTRUCTURE -> StructureCategory.NAVAL;
                    default -> StructureCategory.CIVIC;
                };
                int tier = s.developmentLevel >= 3 ? 2 : 1;
                var spec = CulturalBlueprintCatalog.selectForNeed(s.civilizationId, cat, tier);
                var modList = (s.structures.all().size() % 2 == 0) ? net.minecraftforge.fml.ModList.get() : null;
                var compatSpec = modList == null ? null : CompatSettlementIntegration.selectAutonomousExpansionForNeed(
                    s, cat, modList::isLoaded,
                    s.alertState != AlertState.PEACEFUL, s.population >= 6 && s.foodDaysEstimate < 6
                );
                if (compatSpec != null && !s.compatStructuresPlaced.contains(compatSpec.structureId())) {
                    spec = compatSpec.toBlueprintSpec();
                    s.compatStructuresPlaced.add(compatSpec.structureId());
                    s.recordHistory(nowTick, "compat_planned:" + compatSpec.structureId());
                }
                BlockPos size = new BlockPos(spec.estimatedWidth(), spec.estimatedHeight(), spec.estimatedDepth());
                BlockPos site = findOrganicBuildSite(s, workOrders, size, cat, isProtectedOrBlocked);
                if (site == null && cat != StructureCategory.AGRICULTURAL && s.walls.activePerimeter() != null && cfg.thresholds().expandPerimeterBeforeOccupation()) {
                    // Protected core is full -> safely expand perimeter first before occupying outer ground
                    BlockPos desiredLot = s.centerPos.offset(s.administrativeRadius - 4, 0, 0);
                    planSafePerimeterExpansion(s, workOrders, desiredLot, nowTick);
                    s.lastGrowthOrderTick = nowTick;
                    return;
                }
                if (site == null) continue;

                String dedupe = "build:" + cat.name() + ":" + cand.sourceNeed().name();
                SettlementWorkOrder wo = new SettlementWorkOrder(
                    UUID.randomUUID(), s.settlementId, cand.orderType(), dedupe,
                    (int) Math.min(90, Math.max(25, Math.round(cand.utilityScore()))),
                    cand.reason(), site, size, spec.templateId(),
                    Math.floorMod(s.structures.all().size(), 4), spec.defaultTraversal(), nowTick
                );
                wo.requiredMaterials.putAll(spec.materialCost());
                wo.totalSteps = Math.max(16, spec.estimatedWidth() * spec.estimatedDepth());
                if (workOrders.enqueueIfAbsent(wo) != null) {
                    for (var e : wo.requiredMaterials.entrySet()) {
                        requests.ensureForOrder(s, wo, e.getKey(), e.getValue(), nowTick);
                    }
                    s.lastGrowthOrderTick = nowTick;
                    return;
                }
            }
            if (cand.orderType() == WorkOrderType.RECRUIT_GUARD) {
                SettlementWorkOrder wo = new SettlementWorkOrder(
                    UUID.randomUUID(), s.settlementId, WorkOrderType.RECRUIT_GUARD,
                    "recruit_guard:" + (s.activeGuardIds.size() + 1), 80,
                    "Recrutar e equipar novo guarda territorial",
                    s.centerPos, new BlockPos(1, 2, 1), "", 0, TraversalStrategy.LINEAR, nowTick
                );
                wo.requiredMaterials.put("minecraft:iron_sword", 1);
                wo.requiredMaterials.put("minecraft:bread", 2);
                wo.totalSteps = 4;
                if (workOrders.enqueueIfAbsent(wo) != null) {
                    for (var e : wo.requiredMaterials.entrySet()) {
                        requests.ensureForOrder(s, wo, e.getKey(), e.getValue(), nowTick);
                    }
                    s.lastGrowthOrderTick = nowTick;
                    // Guard recruitment is personnel staffing; allow one construction candidate to still be evaluated if needed.
                }
            }
        }
    }

    /**
     * Unloaded chunk strategic simulation (LOD 2): computes economic output, food consumption,
     * request resolution, logical project progression, decay or recovery without touching chunks.
     */
    public static void simulateStrategicLod2Step(
        SettlementRecord s,
        SettlementWorkOrderManager workOrders,
        SettlementRequestSystem requests,
        Collection<SettlementRecord> knownPartners,
        long nowTick
    ) {
        long elapsed = Math.max(0L, nowTick - s.lastSimulatedTick);
        if (elapsed < 1200L) return;
        s.lastSimulatedTick = nowTick;

        double prodMult = Math.max(0.25, 1.0 - s.decayScore * 0.65);
        int farmWorkers = Math.max(1, (int) Math.floor(s.population * 0.25));
        int woodWorkers = Math.max(1, (int) Math.floor(s.population * 0.15));

        if (!s.ruinState) {
            s.addLocalStock("minecraft:wheat", (int) Math.max(1, Math.round(farmWorkers * prodMult)));
            s.addLocalStock("minecraft:oak_log", (int) Math.max(1, Math.round(woodWorkers * prodMult)));
            int wheatNow = s.unreservedStockOf("minecraft:wheat") + s.unreservedStockOf("minecraft:bread") * 3;
            s.foodDaysEstimate = Math.max(0, Math.min(14, wheatNow / Math.max(1, s.population)));
        }

        // Handle economic decline / abandonment pressure vs recovery
        if (s.population <= 1 || (s.foodDaysEstimate == 0 && s.guardCasualtiesRecent >= 3)) {
            s.decayScore = Math.min(1.0, s.decayScore + 0.12);
            if (s.decayScore >= 0.75 && !s.ruinState) {
                s.ruinState = true;
                s.recordHistory(nowTick, "Decadencia severa: assentamento entrou em declinio/ruina parcial");
                s.appendLodJournal(nowTick, "decay_ruin", "Economia ou populacao entrou em declinio");
            }
        } else if (s.foodDaysEstimate >= 4 && (s.securityIndex >= 0.55 || (s.alertState == AlertState.PEACEFUL && s.guardCasualtiesRecent == 0 && s.securityIndex >= 0.42))) {
            s.decayScore = Math.max(0.0, s.decayScore - 0.10);
            if (s.ruinState && s.decayScore <= 0.25) {
                s.ruinState = false;
                s.recordHistory(nowTick, "Recuperacao gradual iniciada");
                s.appendLodJournal(nowTick, "recovery", "Reconstrucao retomada");
            }
            // Gradual authentic population growth strictly gated by surplus housing & food
            if (s.population < s.residentialCapacity() && s.foodDaysEstimate >= 4 && (nowTick % 24000L == 0 || elapsed >= 12000L)) {
                s.population++;
                s.appendLodJournal(nowTick, "pop_growth", "Nova familia integrada (+1 morador -> " + s.population + ")");
            }
        }

        requests.processSettlementRequests(s, workOrders, knownPartners, nowTick);

        for (SettlementWorkOrder wo : workOrders.activeForSettlement(s.settlementId)) {
            if (!workOrders.areDependenciesCompleted(wo)) {
                wo.transitionTo(WorkOrderState.WAITING_DEPENDENCIES, nowTick, "Aguardando dependencias");
                continue;
            }
            if (wo.hasMissingMaterials()) {
                for (var e : wo.missingMaterials().entrySet()) {
                    requests.ensureForOrder(s, wo, e.getKey(), e.getValue(), nowTick);
                }
                wo.transitionTo(WorkOrderState.WAITING_RESOURCES, nowTick, "Aguardando insumos reais");
                continue;
            }
            wo.transitionTo(WorkOrderState.IN_PROGRESS, nowTick, "Simulacao estrategica LOD2");
            int advance = Math.max(2, wo.totalSteps / 4);
            wo.completedSteps = Math.min(wo.totalSteps, wo.completedSteps + advance);
            if (wo.completedSteps >= wo.totalSteps) {
                completeOrderInModel(s, wo, nowTick);
            }
        }
        evaluateStrategicStep(s, workOrders, requests, null, nowTick);
    }

    public static void completeOrderInModel(SettlementRecord s, SettlementWorkOrder wo, long nowTick) {
        wo.completedSteps = wo.totalSteps;
        wo.currentPhase = ConstructionPhase.POI_REGISTRATION;
        wo.transitionTo(WorkOrderState.COMPLETED, nowTick, "Concluido");

        if (wo.type == WorkOrderType.REPAIR_WALL) {
            String segId = wo.dedupeKey.startsWith("repair_wall:") ? wo.dedupeKey.substring("repair_wall:".length()) : "";
            WallSegment seg = s.walls.segment(segId);
            if (seg != null) {
                seg.breachedColumns.clear();
                seg.lastRepairTick = nowTick;
                seg.recalcCondition();
            }
        } else if (wo.type == WorkOrderType.HEIGHTEN_WALL) {
            String[] parts = wo.dedupeKey.split(":");
            if (parts.length >= 2) {
                WallSegment seg = s.walls.segment(parts[1]);
                if (seg != null) {
                    seg.expectedHeight += 2;
                    seg.heightUpgradesApplied++;
                    seg.overhangAdded = true;
                }
            }
        } else if (wo.type == WorkOrderType.EXPAND_PERIMETER) {
            var pending = s.walls.pendingExpansion();
            if (pending != null) {
                pending.state = PerimeterVersionState.READY_TO_ACTIVATE;
                s.walls.activateReadyPerimeter();
            }
        } else if (wo.type == WorkOrderType.BUILD_WATCHTOWER) {
            String tid = "wt_" + wo.orderId.toString().substring(0, 8);
            s.watchtowers.put(tid, new SettlementRecord.WatchtowerRecord(tid, TowerKind.EXTERNAL_WATCHTOWER, wo.location, 40.0, true, null, nowTick));
        } else if (wo.type == WorkOrderType.BUILD_STRUCTURE || wo.type == WorkOrderType.BUILD_DOCK) {
            var spec = CulturalBlueprintCatalog.selectForNeed(s.civilizationId,
                wo.type == WorkOrderType.BUILD_DOCK ? StructureCategory.NAVAL : StructureCategory.RESIDENTIAL, 1);
            int resCap = wo.blueprintId.contains("oga") || wo.blueprintId.contains("longhouse") || wo.blueprintId.contains("house") || wo.blueprintId.contains("gida") || wo.blueprintId.contains("home") ? Math.max(4, spec.residentialCapacity()) : 0;
            int storCap = wo.blueprintId.contains("granary") || wo.blueprintId.contains("warehouse") || wo.blueprintId.contains("market") || wo.blueprintId.contains("barn") ? 64 : 16;
            StructureCategory cat = resCap > 0 ? StructureCategory.RESIDENTIAL : (wo.type == WorkOrderType.BUILD_DOCK ? StructureCategory.NAVAL : StructureCategory.PRODUCTION);
            SettlementStructureRegistry.StructureRecord sr = new SettlementStructureRegistry.StructureRecord(
                "st_" + wo.orderId.toString().substring(0, 8),
                wo.blueprintId, wo.location, wo.reservedSize, wo.rotationSteps, 0,
                "living", "cultural_default", 1, cat, resCap, storCap, true
            );
            s.structures.put(sr);
            s.developmentLevel = Math.min(10, 1 + (int) (s.structures.all().size() / 3));
        } else if (wo.type == WorkOrderType.PLANT_TREE || wo.type == WorkOrderType.LANDSCAPE_AREA) {
            s.landscapingDensity = Math.min(1.0, s.landscapingDensity + 0.08);
        }
        s.appendLodJournal(nowTick, wo.type.name(), wo.reason);
        s.recordHistory(nowTick, "Concluiu " + wo.type.name() + ": " + wo.reason);
    }

    /**
     * Spawn an autonomous daughter settlement only when the mother colony has real surplus
     * population (>= 18), food security (>= 5 days), and surplus materials. Strictly transfers
     * 4 colonists and founding rations/timber without duplicating villagers or items.
     */
    public static @Nullable SettlementRecord tryPlanDaughterSettlementExpedition(
        SettlementRecord parent,
        Collection<SettlementRecord> existingSettlements,
        BlockPos targetCenter,
        long nowTick
    ) {
        if (parent == null || targetCenter == null || parent.ruinState) return null;
        if (parent.developmentLevel < 3 || parent.population < 18 || parent.foodDaysEstimate < 5) return null;
        if (nowTick - parent.lastExpeditionTick < 72000L) return null;
        if (parent.unreservedStockOf("minecraft:wheat") < 24) return null;
        int timber = parent.unreservedStockOf("minecraft:oak_log") + parent.unreservedStockOf("minecraft:oak_planks");
        if (timber < 16) return null;

        if (existingSettlements != null) {
            for (SettlementRecord other : existingSettlements) {
                if (other.dimensionId.equals(parent.dimensionId)
                    && other.centerPos.distSqr(targetCenter) < 128.0 * 128.0) {
                    return null;
                }
            }
        }

        if (!parent.tryConsumePhysicalStock("minecraft:wheat", 24)) return null;
        int takeLogs = Math.min(16, parent.unreservedStockOf("minecraft:oak_log"));
        int takePlanks = 16 - takeLogs;
        if (takeLogs > 0 && !parent.tryConsumePhysicalStock("minecraft:oak_log", takeLogs)) {
            parent.addLocalStock("minecraft:wheat", 24);
            return null;
        }
        if (takePlanks > 0 && !parent.tryConsumePhysicalStock("minecraft:oak_planks", takePlanks)) {
            parent.addLocalStock("minecraft:wheat", 24);
            if (takeLogs > 0) parent.addLocalStock("minecraft:oak_log", takeLogs);
            return null;
        }

        int colonists = 4;
        parent.population -= colonists;
        parent.lastExpeditionTick = nowTick;

        String childId = parent.dimensionId + "@" + (targetCenter.getX() >> 4) + "," + (targetCenter.getZ() >> 4);
        SettlementRecord daughter = new SettlementRecord(
            childId, parent.dimensionId, parent.civilizationId, parent.factionId,
            "daughter_colony", nowTick, targetCenter, 44, colonists, parent.foundingTick ^ nowTick
        );
        daughter.addLocalStock("minecraft:wheat", 24);
        if (takeLogs > 0) daughter.addLocalStock("minecraft:oak_log", takeLogs);
        if (takePlanks > 0) daughter.addLocalStock("minecraft:oak_planks", takePlanks);
        daughter.diplomaticRelations.put(parent.settlementId, 80L);
        parent.diplomaticRelations.put(daughter.settlementId, 80L);
        parent.recordHistory(nowTick, "Expedicao fundadora enviada (" + colonists + " colonos) -> " + childId);
        daughter.recordHistory(nowTick, "Colonia filha fundada a partir de " + parent.settlementId);
        return daughter;
    }
}
