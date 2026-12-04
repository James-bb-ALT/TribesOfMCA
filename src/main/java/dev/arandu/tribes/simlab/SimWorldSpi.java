package dev.arandu.tribes.simlab;

import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.living.SettlementRecord;
import dev.arandu.tribes.living.SettlementRequestSystem;
import dev.arandu.tribes.living.SettlementWorkOrderManager;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Pure domain SPI abstractions decoupling Living World simulation logic from Minecraft ServerLevel,
 * BlockPos world mutations, entity instances, and chunk loading during headless tests.
 */
public final class SimWorldSpi {
    private SimWorldSpi() {}

    public interface WorldAccess {
        long seed();
        String dimensionId();
        boolean isChunkLoaded(int chunkX, int chunkZ);
        int surfaceHeight(int x, int z);
        boolean isWaterAt(int x, int z);
        String biomeCategoryAt(int x, int z);
    }

    public interface TerrainSnapshot {
        double slopePenalty(BlockPos from, BlockPos to);
        boolean crossesNavigableWater(BlockPos from, BlockPos to);
        int waterWidthBetween(BlockPos from, BlockPos to);
        int clearanceAboveWater(BlockPos pos);
    }

    public interface ResourceStorage {
        int getStock(String settlementId, String itemId);
        void addStock(String settlementId, String itemId, int delta);
        boolean consumeStock(String settlementId, String itemId, int amount);
        Map<String, Integer> snapshot(String settlementId);
    }

    public interface SettlementRepository {
        Collection<SettlementRecord> all();
        @Nullable SettlementRecord get(String settlementId);
        void put(SettlementRecord record);
        SettlementWorkOrderManager workOrders();
        SettlementRequestSystem requests();
        GlobalEventBus eventBus();
    }

    public interface NavigationProvider {
        double estimateTravelDistance(BlockPos from, BlockPos to, String mode);
        boolean isPassable(BlockPos from, BlockPos to, String vehicleClass);
    }

    public record OptionalModProfile(
        boolean icyBetterHorses,
        boolean astikorCartsRedux,
        boolean smallShips,
        boolean guardVillagers
    ) {
        public static OptionalModProfile none() {
            return new OptionalModProfile(false, false, false, false);
        }

        public static OptionalModProfile full() {
            return new OptionalModProfile(true, true, true, true);
        }
    }

    /**
     * Deterministic headless terrain & world implementation seeded for repeatable multi-century tests.
     */
    public static final class HeadlessWorld implements WorldAccess, TerrainSnapshot, ResourceStorage, SettlementRepository, NavigationProvider {
        private final long seed;
        private final String dimensionId;
        private final boolean maritimeBias;
        private final boolean bridgeRiverScenario;
        private final Map<String, SettlementRecord> settlements = new LinkedHashMap<>();
        private final SettlementWorkOrderManager workOrders = new SettlementWorkOrderManager();
        private final SettlementRequestSystem requests = new SettlementRequestSystem();
        private final GlobalEventBus eventBus = new GlobalEventBus();

        public HeadlessWorld(long seed, String dimensionId, boolean maritimeBias, boolean bridgeRiverScenario) {
            this.seed = seed;
            this.dimensionId = dimensionId != null ? dimensionId : "minecraft:overworld";
            this.maritimeBias = maritimeBias;
            this.bridgeRiverScenario = bridgeRiverScenario;
        }

        @Override public long seed() { return seed; }
        @Override public String dimensionId() { return dimensionId; }
        @Override public boolean isChunkLoaded(int chunkX, int chunkZ) { return false; }

        @Override
        public int surfaceHeight(int x, int z) {
            if (isWaterAt(x, z)) return 62;
            long h = Math.abs((x * 341873128712L + z * 132897987541L + seed) ^ (seed >> 7));
            return 64 + (int) (h % 14);
        }

        @Override
        public boolean isWaterAt(int x, int z) {
            if (bridgeRiverScenario && Math.abs(x) <= 14) {
                return true; // Navigable North-South river separating East & West settlements
            }
            if (maritimeBias) {
                double oceanBand = Math.sin((x + (seed % 97)) * 0.015) + Math.cos((z + (seed % 53)) * 0.015);
                return oceanBand > 1.15;
            }
            return Math.abs((x + (int) (seed % 41)) % 360) < 10;
        }

        @Override
        public String biomeCategoryAt(int x, int z) {
            if (isWaterAt(x, z)) return "river";
            int band = Math.floorMod(x / 200 + z / 200 + (int) (seed % 7), 4);
            return switch (band) {
                case 0 -> "forest";
                case 1 -> "savanna";
                case 2 -> "taiga";
                default -> "plains";
            };
        }

        @Override
        public double slopePenalty(BlockPos from, BlockPos to) {
            int dy = Math.abs(surfaceHeight(from.getX(), from.getZ()) - surfaceHeight(to.getX(), to.getZ()));
            return Math.min(3.0, dy * 0.12);
        }

        @Override
        public boolean crossesNavigableWater(BlockPos from, BlockPos to) {
            int steps = Math.max(4, Math.min(48, (int) (Math.sqrt(from.distSqr(to)) / 8.0)));
            int waterHits = 0;
            for (int i = 1; i < steps; i++) {
                double t = i / (double) steps;
                int x = (int) Math.round(from.getX() + (to.getX() - from.getX()) * t);
                int z = (int) Math.round(from.getZ() + (to.getZ() - from.getZ()) * t);
                if (isWaterAt(x, z)) waterHits++;
            }
            return waterHits > 0;
        }

        @Override
        public int waterWidthBetween(BlockPos from, BlockPos to) {
            int steps = Math.max(8, Math.min(64, (int) (Math.sqrt(from.distSqr(to)) / 4.0)));
            int hits = 0;
            for (int i = 1; i < steps; i++) {
                double t = i / (double) steps;
                int x = (int) Math.round(from.getX() + (to.getX() - from.getX()) * t);
                int z = (int) Math.round(from.getZ() + (to.getZ() - from.getZ()) * t);
                if (isWaterAt(x, z)) hits++;
            }
            return hits * 4;
        }

        @Override
        public int clearanceAboveWater(BlockPos pos) {
            return 5;
        }

        @Override
        public int getStock(String settlementId, String itemId) {
            SettlementRecord s = settlements.get(settlementId);
            if (s == null || itemId == null) return 0;
            return Math.max(0, s.mirroredPhysicalStock.getOrDefault(itemId, 0));
        }

        @Override
        public void addStock(String settlementId, String itemId, int delta) {
            SettlementRecord s = settlements.get(settlementId);
            if (s == null || itemId == null || delta == 0) return;
            int next = Math.max(0, s.mirroredPhysicalStock.getOrDefault(itemId, 0) + delta);
            s.mirroredPhysicalStock.put(itemId, next);
        }

        @Override
        public boolean consumeStock(String settlementId, String itemId, int amount) {
            if (amount <= 0) return true;
            SettlementRecord s = settlements.get(settlementId);
            if (s == null || itemId == null) return false;
            int have = s.mirroredPhysicalStock.getOrDefault(itemId, 0);
            if (have < amount) return false;
            s.mirroredPhysicalStock.put(itemId, have - amount);
            return true;
        }

        @Override
        public Map<String, Integer> snapshot(String settlementId) {
            SettlementRecord s = settlements.get(settlementId);
            return s != null ? Collections.unmodifiableMap(new LinkedHashMap<>(s.mirroredPhysicalStock)) : Map.of();
        }

        @Override public Collection<SettlementRecord> all() { return settlements.values(); }
        @Override public @Nullable SettlementRecord get(String settlementId) { return settlements.get(settlementId); }
        @Override public void put(SettlementRecord record) { if (record != null) settlements.put(record.settlementId, record); }
        @Override public SettlementWorkOrderManager workOrders() { return workOrders; }
        @Override public SettlementRequestSystem requests() { return requests; }
        @Override public GlobalEventBus eventBus() { return eventBus; }

        @Override
        public double estimateTravelDistance(BlockPos from, BlockPos to, String mode) {
            double direct = Math.sqrt(from.distSqr(to));
            return direct * (1.0 + slopePenalty(from, to) * 0.08);
        }

        @Override
        public boolean isPassable(BlockPos from, BlockPos to, String vehicleClass) {
            if ("HEAVY_WAGON".equals(vehicleClass)) {
                return slopePenalty(from, to) <= 2.2;
            }
            return true;
        }
    }
}
