package dev.arandu.tribes.livingworld;

import dev.arandu.tribes.config.LivingWorldConfig;
import dev.arandu.tribes.events.GlobalEventBus;
import dev.arandu.tribes.landtravel.transport.TransportCapabilityRegistry;
import dev.arandu.tribes.living.*;
import dev.arandu.tribes.simlab.SimWorldSpi;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Collection;

/**
 * Live Forge runtime coordinator binding LivingWorldSavedData, SettlementWorldSavedData,
 * GlobalEventBus, WorldChronicle, SimulationInspector, Optional Transport Adapters, and LivingWorldCoordinator.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class LivingWorldEngine {
    private LivingWorldEngine() {}

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        System.out.println("[TribesLivingWorld] Startup capabilities: " + TransportCapabilityRegistry.summaryLine());
    }

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("tribes.livingWorldLiveCheck")) {
            return;
        }
        try {
            MinecraftServer server = event.getServer();
            ServerLevel overworld = server.overworld();
            SettlementWorldSavedData sData = SettlementWorldSavedData.get(overworld);
            LivingWorldSavedData lwData = LivingWorldSavedData.get(overworld);
            long now = overworld.getGameTime();

            // Seed two live test settlements separated by water if empty, run live step & verify SavedData
            if (sData.settlements().isEmpty()) {
                SettlementRecord a = new SettlementRecord(
                    "live_west", overworld.dimension().location().toString(), "nordic", "nordic",
                    "river_hold", now, new BlockPos(-80, 66, 0), 56, 12, 101L
                );
                a.mirroredPhysicalStock.put("minecraft:bread", 24);
                SettlementRecord b = new SettlementRecord(
                    "live_east", overworld.dimension().location().toString(), "hausa", "hausa",
                    "river_market", now, new BlockPos(80, 66, 0), 56, 12, 202L
                );
                sData.registerSettlement(a);
                sData.registerSettlement(b);
            }
            stepLive(overworld, sData, lwData, 6000L, now + 6000L);
            sData.eventBus().drainTick();
            sData.setDirty();
            lwData.setDirty();

            System.out.println("PASS tribes.livingWorldLiveCheck: "
                + TransportCapabilityRegistry.summaryLine()
                + " | settlements=" + sData.settlements().size()
                + " | chronicle=" + sData.chronicle().allEntries().size()
                + " | bridges=" + lwData.bridges().allBridges().size()
                + " | reserves=" + lwData.reserves().allReserves().size());
        } finally {
            event.getServer().halt(false);
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !LivingWorldConfig.isLivingWorldEnabled()) return;
        MinecraftServer server = event.getServer();
        ServerLevel overworld = server.overworld();
        if (overworld == null) return;
        long nowTick = overworld.getGameTime();
        if (nowTick % 40L != 0L) return;

        SettlementWorldSavedData sData = SettlementWorldSavedData.get(overworld);
        LivingWorldSavedData lwData = LivingWorldSavedData.get(overworld);
        stepLive(overworld, sData, lwData, 40L, nowTick);
        sData.eventBus().drainTick();
        sData.setDirty();
        lwData.setDirty();
    }

    private static void stepLive(
        ServerLevel level,
        SettlementWorldSavedData sData,
        LivingWorldSavedData lwData,
        long tickDelta,
        long nowTick
    ) {
        SimWorldSpi.SettlementRepository repo = new SimWorldSpi.SettlementRepository() {
            @Override public Collection<SettlementRecord> all() { return sData.settlements().values(); }
            @Override public SettlementRecord get(String id) { return sData.getSettlement(id); }
            @Override public void put(SettlementRecord r) { sData.registerSettlement(r); }
            @Override public SettlementWorkOrderManager workOrders() { return sData.workOrders(); }
            @Override public SettlementRequestSystem requests() { return sData.requests(); }
            @Override public GlobalEventBus eventBus() { return sData.eventBus(); }
        };
        LiveLevelAdapter adapter = new LiveLevelAdapter(level);
        LivingWorldCoordinator.stepWorldSystems(
            repo, adapter, adapter, sData.chronicle(),
            lwData.caravans(), lwData.travelers(), lwData.cartographers(),
            lwData.roads(), lwData.bridges(), lwData.reserves(),
            lwData.migrations(), lwData.ruins(),
            tickDelta, nowTick, false
        );
    }

    private record LiveLevelAdapter(ServerLevel level) implements SimWorldSpi.WorldAccess, SimWorldSpi.TerrainSnapshot {
        @Override public long seed() { return level.getSeed(); }
        @Override public String dimensionId() { return level.dimension().location().toString(); }
        @Override public boolean isChunkLoaded(int chunkX, int chunkZ) { return level.hasChunk(chunkX, chunkZ); }

        @Override
        public int surfaceHeight(int x, int z) {
            BlockPos p = new BlockPos(x, 64, z);
            if (!level.isLoaded(p)) return 64;
            return level.getHeight(net.minecraft.world.level.levelgen.Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
        }

        @Override
        public boolean isWaterAt(int x, int z) {
            BlockPos p = new BlockPos(x, 62, z);
            if (!level.isLoaded(p)) return false;
            return level.getFluidState(p).is(FluidTags.WATER);
        }

        @Override
        public String biomeCategoryAt(int x, int z) {
            return "overworld";
        }

        @Override
        public double slopePenalty(BlockPos from, BlockPos to) {
            return Math.min(3.0, Math.abs(surfaceHeight(from.getX(), from.getZ()) - surfaceHeight(to.getX(), to.getZ())) * 0.12);
        }

        @Override
        public boolean crossesNavigableWater(BlockPos from, BlockPos to) {
            for (int i = 1; i <= 8; i++) {
                double t = i / 9.0;
                int x = (int) Math.round(from.getX() + (to.getX() - from.getX()) * t);
                int z = (int) Math.round(from.getZ() + (to.getZ() - from.getZ()) * t);
                if (isWaterAt(x, z)) return true;
            }
            return false;
        }

        @Override public int waterWidthBetween(BlockPos from, BlockPos to) { return crossesNavigableWater(from, to) ? 20 : 0; }
        @Override public int clearanceAboveWater(BlockPos pos) { return 5; }
    }
}
