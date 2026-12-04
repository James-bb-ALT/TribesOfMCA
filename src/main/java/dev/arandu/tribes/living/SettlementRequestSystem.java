package dev.arandu.tribes.living;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Autonomous, transactional settlement Request System inspired conceptually by colony logistics.
 * Resolves work-order materials against real settlement warehouses, local producers, allowed
 * cultural substitutes, or allied land/naval imports without duplicating or inventing free items.
 */
public final class SettlementRequestSystem {
    public enum RequestState {
        OPEN,
        RESERVED,
        WAITING_PRODUCTION,
        WAITING_IMPORT,
        IN_TRANSIT,
        DELIVERED,
        CANCELLED,
        TIMED_OUT
    }

    public static final class MaterialRequest {
        public final UUID requestId;
        public final String settlementId;
        public final UUID workOrderId;
        public final String itemId;
        public final int requestedQuantity;
        public int reservedQuantity;
        public int deliveredQuantity;
        public final int priority;
        public final long createdTick;
        public final long timeoutTicks;
        public @Nullable UUID parentRequestId;
        public @Nullable UUID assignedWorkerId;
        public String resolutionSource = "pending";
        public RequestState state = RequestState.OPEN;

        public MaterialRequest(
            UUID requestId,
            String settlementId,
            UUID workOrderId,
            String itemId,
            int requestedQuantity,
            int priority,
            long createdTick,
            long timeoutTicks
        ) {
            this.requestId = Objects.requireNonNull(requestId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.workOrderId = Objects.requireNonNull(workOrderId);
            this.itemId = Objects.requireNonNull(itemId);
            this.requestedQuantity = Math.max(1, requestedQuantity);
            this.priority = priority;
            this.createdTick = createdTick;
            this.timeoutTicks = Math.max(400L, timeoutTicks);
        }

        public int remainingToReserve() {
            return Math.max(0, requestedQuantity - reservedQuantity - deliveredQuantity);
        }

        public boolean isSatisfied() {
            return deliveredQuantity >= requestedQuantity;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("id", requestId);
            t.putString("set", settlementId);
            t.putUUID("wo", workOrderId);
            t.putString("it", itemId);
            t.putInt("rq", requestedQuantity);
            t.putInt("rv", reservedQuantity);
            t.putInt("dl", deliveredQuantity);
            t.putInt("pri", priority);
            t.putLong("ct", createdTick);
            t.putLong("to", timeoutTicks);
            if (parentRequestId != null) t.putUUID("par", parentRequestId);
            if (assignedWorkerId != null) t.putUUID("wrk", assignedWorkerId);
            t.putString("src", resolutionSource);
            t.putString("st", state.name());
            return t;
        }

        public static MaterialRequest load(CompoundTag t) {
            MaterialRequest r = new MaterialRequest(
                t.getUUID("id"),
                t.getString("set"),
                t.getUUID("wo"),
                t.getString("it"),
                t.getInt("rq"),
                t.getInt("pri"),
                t.getLong("ct"),
                t.getLong("to")
            );
            r.reservedQuantity = t.getInt("rv");
            r.deliveredQuantity = t.getInt("dl");
            if (t.hasUUID("par")) r.parentRequestId = t.getUUID("par");
            if (t.hasUUID("wrk")) r.assignedWorkerId = t.getUUID("wrk");
            r.resolutionSource = t.getString("src");
            r.state = RequestState.valueOf(t.getString("st"));
            return r;
        }
    }

    public record CraftRecipe(String inputItemId, int inputCount, String outputItemId, int outputCount, String producerRole) {}

    private static final Map<String, List<String>> ALLOWED_ALTERNATIVES = Map.of(
        "minecraft:oak_planks", List.of("minecraft:jungle_planks", "minecraft:birch_planks", "minecraft:spruce_planks", "minecraft:acacia_planks", "minecraft:dark_oak_planks"),
        "minecraft:oak_log", List.of("minecraft:jungle_log", "minecraft:birch_log", "minecraft:spruce_log", "minecraft:acacia_log", "minecraft:dark_oak_log"),
        "minecraft:cobblestone", List.of("minecraft:stone", "minecraft:cobbled_deepslate", "tribesofmca:limestone_block")
    );

    private static final List<CraftRecipe> LOCAL_RECIPES = List.of(
        new CraftRecipe("minecraft:oak_log", 1, "minecraft:oak_planks", 4, "carpenter"),
        new CraftRecipe("minecraft:jungle_log", 1, "minecraft:jungle_planks", 4, "carpenter"),
        new CraftRecipe("minecraft:birch_log", 1, "minecraft:birch_planks", 4, "carpenter"),
        new CraftRecipe("minecraft:spruce_log", 1, "minecraft:spruce_planks", 4, "carpenter"),
        new CraftRecipe("minecraft:oak_planks", 2, "minecraft:stick", 4, "carpenter"),
        new CraftRecipe("minecraft:oak_planks", 4, "minecraft:oak_fence", 3, "carpenter"),
        new CraftRecipe("minecraft:oak_planks", 8, "minecraft:chest", 1, "carpenter"),
        new CraftRecipe("minecraft:coal", 1, "minecraft:torch", 4, "craftsman"),
        new CraftRecipe("minecraft:wheat", 3, "minecraft:bread", 1, "baker")
    );

    private final Map<UUID, MaterialRequest> requests = new LinkedHashMap<>();

    public synchronized MaterialRequest ensureForOrder(
        SettlementRecord settlement,
        SettlementWorkOrder order,
        String itemId,
        int neededQty,
        long nowTick
    ) {
        for (MaterialRequest r : requests.values()) {
            if (r.workOrderId.equals(order.orderId)
                && r.itemId.equals(itemId)
                && r.state != RequestState.CANCELLED
                && r.state != RequestState.TIMED_OUT) {
                return r;
            }
        }
        MaterialRequest created = new MaterialRequest(
            UUID.randomUUID(), settlement.settlementId, order.orderId, itemId, neededQty, order.priority, nowTick, 144000L
        );
        requests.put(created.requestId, created);
        return created;
    }

    /**
     * Step transactional resolution for all open requests belonging to a settlement:
     * 1) Reserve from physical stock (exact match first, then allowed substitutes).
     * 2) Dispatch local production from real raw inputs (e.g. logs -> planks).
     * 3) Trigger allied import/trade when local resources lack raw ingredients.
     * 4) Deliver reserved materials to workOrder without creating duplicate counts.
     */
    public synchronized void processSettlementRequests(
        SettlementRecord settlement,
        SettlementWorkOrderManager workOrders,
        Collection<SettlementRecord> knownTradingPartners,
        long nowTick
    ) {
        for (MaterialRequest req : new ArrayList<>(requests.values())) {
            if (!settlement.settlementId.equals(req.settlementId)) continue;
            if (req.state == RequestState.DELIVERED || req.state == RequestState.CANCELLED || req.state == RequestState.TIMED_OUT) {
                continue;
            }
            SettlementWorkOrder wo = workOrders.get(req.workOrderId);
            if (wo == null || wo.state == SettlementEnums.WorkOrderState.CANCELLED || wo.state == SettlementEnums.WorkOrderState.COMPLETED) {
                cancelRequest(settlement, req, nowTick);
                continue;
            }
            if (nowTick - req.createdTick > req.timeoutTicks && req.reservedQuantity == 0) {
                req.state = RequestState.TIMED_OUT;
                req.resolutionSource = "timeout_missing_supply";
                continue;
            }
            if (hasDependencyCycle(req.requestId)) {
                req.state = RequestState.CANCELLED;
                req.resolutionSource = "dependency_cycle_detected";
                continue;
            }

            int need = req.remainingToReserve();
            if (need > 0) {
                // Step 1: exact item stock reservation
                String sourceItem = req.itemId;
                int avail = settlement.unreservedStockOf(sourceItem);
                if (avail <= 0) {
                    for (String alt : ALLOWED_ALTERNATIVES.getOrDefault(req.itemId, List.of())) {
                        int altAvail = settlement.unreservedStockOf(alt);
                        if (altAvail > 0) {
                            sourceItem = alt;
                            avail = altAvail;
                            break;
                        }
                    }
                }
                if (avail > 0) {
                    int take = Math.min(need, avail);
                    if (settlement.tryReserveStock(sourceItem, take)) {
                        // Consume physical stock into delivered work-order ledger
                        if (settlement.tryConsumePhysicalStock(sourceItem, take)) {
                            req.deliveredQuantity += take;
                            wo.availableMaterials.merge(req.itemId, take, Integer::sum);
                            req.resolutionSource = sourceItem.equals(req.itemId) ? "warehouse" : "substitute:" + sourceItem;
                            if (req.isSatisfied()) {
                                req.state = RequestState.DELIVERED;
                                continue;
                            }
                        }
                    }
                }

                // Step 2: attempt authentic local craft from raw warehouse inputs
                need = req.remainingToReserve();
                if (need > 0 && tryProduceLocally(settlement, req.itemId, need)) {
                    int producedTake = Math.min(need, settlement.unreservedStockOf(req.itemId));
                    if (producedTake > 0 && settlement.tryConsumePhysicalStock(req.itemId, producedTake)) {
                        req.deliveredQuantity += producedTake;
                        wo.availableMaterials.merge(req.itemId, producedTake, Integer::sum);
                        req.resolutionSource = "local_production";
                        req.state = req.isSatisfied() ? RequestState.DELIVERED : RequestState.WAITING_PRODUCTION;
                        continue;
                    }
                }

                // Step 3: attempt real import from allied settlement with verified surplus (never invents free stock)
                need = req.remainingToReserve();
                if (need > 0 && settlement.personality.commercialInterest() >= 0.45 && knownTradingPartners != null) {
                    boolean imported = tryImportFromPartner(settlement, knownTradingPartners, req.itemId, Math.min(need, 8));
                    if (imported) {
                        int taken = Math.min(req.remainingToReserve(), settlement.unreservedStockOf(req.itemId));
                        if (taken > 0 && settlement.tryConsumePhysicalStock(req.itemId, taken)) {
                            req.deliveredQuantity += taken;
                            wo.availableMaterials.merge(req.itemId, taken, Integer::sum);
                            req.resolutionSource = "trade_import";
                            req.state = req.isSatisfied() ? RequestState.DELIVERED : RequestState.IN_TRANSIT;
                            continue;
                        }
                    }
                }

                req.state = req.resolutionSource.equals("local_production") ? RequestState.WAITING_PRODUCTION : RequestState.WAITING_IMPORT;
            }
        }
    }

    private boolean tryProduceLocally(SettlementRecord settlement, String targetItemId, int neededQty) {
        CraftRecipe recipe = null;
        for (CraftRecipe r : LOCAL_RECIPES) {
            if (r.outputItemId().equals(targetItemId)) {
                recipe = r;
                break;
            }
        }
        if (recipe == null) return false;
        int batches = Math.max(1, (int) Math.ceil(neededQty / (double) recipe.outputCount()));
        int haveRaw = settlement.unreservedStockOf(recipe.inputItemId());
        int affordableBatches = Math.min(batches, haveRaw / recipe.inputCount());
        if (affordableBatches <= 0) return false;
        if (settlement.tryConsumePhysicalStock(recipe.inputItemId(), affordableBatches * recipe.inputCount())) {
            settlement.addLocalStock(recipe.outputItemId(), affordableBatches * recipe.outputCount());
            return true;
        }
        return false;
    }

    private boolean tryImportFromPartner(
        SettlementRecord importer,
        Collection<SettlementRecord> partners,
        String itemId,
        int desiredQty
    ) {
        for (SettlementRecord partner : partners) {
            if (partner.settlementId.equals(importer.settlementId)) continue;
            if (!partner.dimensionId.equals(importer.dimensionId)) continue;
            int surplus = partner.unreservedStockOf(itemId);
            if (surplus >= desiredQty + 8 && partner.tryConsumePhysicalStock(itemId, desiredQty)) {
                importer.addLocalStock(itemId, desiredQty);
                return true;
            }
        }
        return false;
    }

    public synchronized void cancelRequest(SettlementRecord settlement, MaterialRequest req, long nowTick) {
        if (req.reservedQuantity > 0) {
            settlement.releaseReservation(req.itemId, req.reservedQuantity);
            req.reservedQuantity = 0;
        }
        req.state = RequestState.CANCELLED;
        req.resolutionSource = "cancelled_t=" + nowTick;
    }

    public synchronized boolean hasDependencyCycle(UUID startId) {
        Set<UUID> visited = new HashSet<>();
        UUID cur = startId;
        while (cur != null) {
            if (!visited.add(cur)) return true;
            MaterialRequest r = requests.get(cur);
            cur = r != null ? r.parentRequestId : null;
        }
        return false;
    }

    public synchronized void addManualRequest(MaterialRequest req) {
        requests.put(req.requestId, req);
    }

    public synchronized void pruneTerminalOlderThan(long nowTick, long maxAgeTicks) {
        requests.values().removeIf(r ->
            (r.state == RequestState.DELIVERED || r.state == RequestState.CANCELLED || r.state == RequestState.TIMED_OUT)
                && nowTick - r.createdTick > maxAgeTicks
        );
    }

    public synchronized List<MaterialRequest> openForSettlement(String settlementId) {
        List<MaterialRequest> out = new ArrayList<>();
        for (MaterialRequest r : requests.values()) {
            if (settlementId.equals(r.settlementId)
                && r.state != RequestState.DELIVERED
                && r.state != RequestState.CANCELLED
                && r.state != RequestState.TIMED_OUT) {
                out.add(r);
            }
        }
        return out;
    }

    public synchronized double availabilityEstimate(SettlementRecord settlement, String itemId, int qty) {
        int local = settlement.unreservedStockOf(itemId);
        if (local >= qty) return 1.0;
        return Math.min(1.0, local / (double) Math.max(1, qty));
    }

    public synchronized CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (MaterialRequest r : requests.values()) list.add(r.save());
        t.put("reqs", list);
        return t;
    }

    public synchronized void load(CompoundTag t) {
        requests.clear();
        if (t == null) return;
        ListTag list = t.getList("reqs", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            MaterialRequest r = MaterialRequest.load(list.getCompound(i));
            requests.put(r.requestId, r);
        }
    }
}
