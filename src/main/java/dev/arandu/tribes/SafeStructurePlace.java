package dev.arandu.tribes;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.ChunkStatus;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.LevelTickAccess;

/**
 * Thread-safe wrapper for StructureTemplate.placeInWorld so parallel chunk generators
 * (such as C2ME worker threads) never trigger ConcurrentModificationException on
 * Server thread's LegacyRandomSource/ThreadLocalRandom.
 */
final class SafeStructurePlace {
    private static final ThreadLocal<RandomSource> WORKER_RANDOM =
        ThreadLocal.withInitial(RandomSource::createThreadSafe);

    private SafeStructurePlace() {}

    static WorldGenLevel wrap(WorldGenLevel level, BlockPos origin) {
        MinecraftServer server = level.getLevel().getServer();
        boolean onWorkerThread = server != null && Thread.currentThread() != server.getRunningThread();
        if (!onWorkerThread) {
            return level;
        }
        RandomSource safeRandom = WORKER_RANDOM.get();
        safeRandom.setSeed(origin.asLong() ^ level.getSeed());
        return new ThreadSafeWorldGenLevel(level, safeRandom);
    }

    static boolean place(StructureTemplate template, WorldGenLevel level, BlockPos origin,
                         StructurePlaceSettings settings, RandomSource fallbackRandom, int flags) {
        WorldGenLevel target = wrap(level, origin);
        if (target == level) {
            return template.placeInWorld(level, origin, origin, settings, fallbackRandom, flags);
        }
        RandomSource safeRandom = target.getRandom();
        settings.setRandom(safeRandom);
        return template.placeInWorld(target, origin, origin, settings, safeRandom, flags);
    }

    private static final class ThreadSafeWorldGenLevel implements WorldGenLevel {
        private final WorldGenLevel delegate;
        private final RandomSource random;

        ThreadSafeWorldGenLevel(WorldGenLevel delegate, RandomSource random) {
            this.delegate = delegate;
            this.random = random;
        }

        @Override public RandomSource getRandom() { return random; }
        @Override public long getSeed() { return delegate.getSeed(); }
        @Override public boolean ensureCanWrite(BlockPos pos) { return delegate.ensureCanWrite(pos); }
        @Override public void setCurrentlyGenerating(@Nullable Supplier<String> name) { delegate.setCurrentlyGenerating(name); }
        @Override public ServerLevel getLevel() { return delegate.getLevel(); }
        @Override public void addFreshEntityWithPassengers(Entity entity) { delegate.addFreshEntityWithPassengers(entity); }
        @Override public boolean addFreshEntity(Entity entity) { return delegate.addFreshEntity(entity); }
        @Override public long nextSubTickCount() { return delegate.nextSubTickCount(); }
        @Override public LevelTickAccess<Block> getBlockTicks() { return delegate.getBlockTicks(); }
        @Override public LevelTickAccess<Fluid> getFluidTicks() { return delegate.getFluidTicks(); }
        @Override public LevelData getLevelData() { return delegate.getLevelData(); }
        @Override public DifficultyInstance getCurrentDifficultyAt(BlockPos pos) { return delegate.getCurrentDifficultyAt(pos); }
        @Override @Nullable public MinecraftServer getServer() { return delegate.getServer(); }
        @Override public ChunkSource getChunkSource() { return delegate.getChunkSource(); }
        @Override public void playSound(@Nullable Player player, BlockPos pos, SoundEvent sound, SoundSource source, float volume, float pitch) { delegate.playSound(player, pos, sound, source, volume, pitch); }
        @Override public void addParticle(ParticleOptions particle, double x, double y, double z, double dx, double dy, double dz) { delegate.addParticle(particle, x, y, z, dx, dy, dz); }
        @Override public void levelEvent(@Nullable Player player, int type, BlockPos pos, int data) { delegate.levelEvent(player, type, pos, data); }
        @Override public void gameEvent(GameEvent event, Vec3 pos, GameEvent.Context context) { delegate.gameEvent(event, pos, context); }
        @Override public RegistryAccess registryAccess() { return delegate.registryAccess(); }
        @Override public FeatureFlagSet enabledFeatures() { return delegate.enabledFeatures(); }
        @Override public float getShade(Direction direction, boolean shade) { return delegate.getShade(direction, shade); }
        @Override public LevelLightEngine getLightEngine() { return delegate.getLightEngine(); }
        @Override public WorldBorder getWorldBorder() { return delegate.getWorldBorder(); }
        @Override @Nullable public BlockEntity getBlockEntity(BlockPos pos) { return delegate.getBlockEntity(pos); }
        @Override public BlockState getBlockState(BlockPos pos) { return delegate.getBlockState(pos); }
        @Override public FluidState getFluidState(BlockPos pos) { return delegate.getFluidState(pos); }
        @Override public List<Entity> getEntities(@Nullable Entity except, AABB box, Predicate<? super Entity> predicate) { return delegate.getEntities(except, box, predicate); }
        @Override public <T extends Entity> List<T> getEntities(EntityTypeTest<Entity, T> test, AABB box, Predicate<? super T> predicate) { return delegate.getEntities(test, box, predicate); }
        @Override public List<? extends Player> players() { return delegate.players(); }
        @Override @Nullable public ChunkAccess getChunk(int x, int z, ChunkStatus status, boolean required) { return delegate.getChunk(x, z, status, required); }
        @Override public int getHeight(Heightmap.Types type, int x, int z) { return delegate.getHeight(type, x, z); }
        @Override public int getSkyDarken() { return delegate.getSkyDarken(); }
        @Override public BiomeManager getBiomeManager() { return delegate.getBiomeManager(); }
        @Override public Holder<Biome> getUncachedNoiseBiome(int x, int y, int z) { return delegate.getUncachedNoiseBiome(x, y, z); }
        @Override public boolean isClientSide() { return delegate.isClientSide(); }
        @Override public int getSeaLevel() { return delegate.getSeaLevel(); }
        @Override public DimensionType dimensionType() { return delegate.dimensionType(); }
        @Override public boolean isStateAtPosition(BlockPos pos, Predicate<BlockState> predicate) { return delegate.isStateAtPosition(pos, predicate); }
        @Override public boolean isFluidAtPosition(BlockPos pos, Predicate<FluidState> predicate) { return delegate.isFluidAtPosition(pos, predicate); }
        @Override public boolean setBlock(BlockPos pos, BlockState state, int flags, int recursionLeft) { return delegate.setBlock(pos, state, flags, recursionLeft); }
        @Override public boolean removeBlock(BlockPos pos, boolean isMoving) { return delegate.removeBlock(pos, isMoving); }
        @Override public boolean destroyBlock(BlockPos pos, boolean dropBlock, @Nullable Entity entity, int recursionLeft) { return delegate.destroyBlock(pos, dropBlock, entity, recursionLeft); }
        @Override public int getMinBuildHeight() { return delegate.getMinBuildHeight(); }
        @Override public int getHeight() { return delegate.getHeight(); }
    }
}
