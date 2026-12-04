package dev.arandu.tribes;

import java.util.ArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/**
 * Post-decoration whole-tree cleanup across all six civilizations.
 * Removes complete trees whose canopies or trunks intersect structures or path headroom,
 * never slicing canopies or damaging architectural wood.
 */
public final class GuaraniVegetationCleanup {
    private final java.util.concurrent.ConcurrentLinkedQueue<Runnable> pending = new java.util.concurrent.ConcurrentLinkedQueue<>();

    @SubscribeEvent
    public void loaded(ChunkEvent.Load event) {
        if (!event.isNewChunk() || !(event.getLevel() instanceof ServerLevel level)
            || !(event.getChunk() instanceof LevelChunk chunk)) {
            return;
        }
        // Drain at tick end to avoid reentrant chunk loads.
        pending.add(() -> clear(level, chunk));
    }

    @SubscribeEvent
    public void tick(net.minecraftforge.event.TickEvent.ServerTickEvent event) {
        if (event.phase != net.minecraftforge.event.TickEvent.Phase.END) return;
        for (int i = 0; i < 64; i++) {
            var work = pending.poll();
            if (work == null) break;
            work.run();
        }
    }

    @SubscribeEvent
    public void stopped(net.minecraftforge.event.server.ServerStoppedEvent event) {
        pending.clear();
    }

    private static void clear(ServerLevel level, LevelChunk chunk) {
        var area = chunk.getPos();
        var chunkClip = new BoundingBox(
            area.getMinBlockX(), level.getMinBuildHeight(), area.getMinBlockZ(),
            area.getMaxBlockX(), level.getMaxBuildHeight() - 1, area.getMaxBlockZ()
        );
        // Allow whole-tree removal to follow trunks/canopies into immediately adjacent already-loaded chunks.
        var loadedClip = new BoundingBox(
            area.getMinBlockX() - 16, level.getMinBuildHeight(), area.getMinBlockZ() - 16,
            area.getMaxBlockX() + 16, level.getMaxBuildHeight() - 1, area.getMaxBlockZ() + 16
        );

        for (var start : level.structureManager().startsForStructure(area, s -> s instanceof CulturalVillageStructure)) {
            var protectedBoxes = new ArrayList<BoundingBox>();
            for (var piece : start.getPieces()) {
                if (isProtectedStructurePiece(piece)) {
                    protectedBoxes.add(piece.getBoundingBox());
                }
            }
            for (var piece : start.getPieces()) {
                if (piece instanceof CulturalPathPiece path) {
                    path.finishVegetation(level, area);
                    continue;
                }
                if (!isProtectedStructurePiece(piece)) continue;
                var box = piece.getBoundingBox();
                if (!box.inflatedBy(5).intersects(chunkClip)) continue;
                int maxY = Math.min(level.getMaxBuildHeight() - 1, box.maxY() + 6);
                var halo = new BoundingBox(box.minX() - 4, box.minY() + 1, box.minZ() - 4,
                    box.maxX() + 4, maxY, box.maxZ() + 4);
                var scanInChunk = new BoundingBox(
                    Math.max(halo.minX(), chunkClip.minX()), Math.max(halo.minY(), chunkClip.minY()), Math.max(halo.minZ(), chunkClip.minZ()),
                    Math.min(halo.maxX(), chunkClip.maxX()), Math.min(halo.maxY(), chunkClip.maxY()), Math.min(halo.maxZ(), chunkClip.maxZ())
                );
                if (scanInChunk.minX() <= scanInChunk.maxX() && scanInChunk.minZ() <= scanInChunk.maxZ()) {
                    TreeConflictResolver.clearConflictingTrees(level, scanInChunk, loadedClip, protectedBoxes);
                    TreeConflictResolver.clearUndergrowthOnly(level, scanInChunk, chunkClip);
                }
            }
        }
    }

    private static boolean isProtectedStructurePiece(net.minecraft.world.level.levelgen.structure.StructurePiece piece) {
        if (piece instanceof PirateModulePiece pm) return true;
        return piece instanceof GuaraniModulePiece
            || piece instanceof HaudenosauneeModulePiece
            || piece instanceof HaudenosauneePalisadePiece
            || piece instanceof HausaModulePiece
            || piece instanceof HausaWallPiece
            || piece instanceof MayaModulePiece
            || piece instanceof NordicModulePiece
            || piece instanceof NordicPalisadePiece;
    }
}
