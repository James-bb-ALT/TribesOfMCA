package dev.arandu.tribes.mixin;

import dev.arandu.tribes.CulturalGhostVillageStructure;
import dev.arandu.tribes.CulturalVillageStructure;
import dev.arandu.tribes.PirateShipStructure;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Prevents foreign structures (pillager outposts, ruined portals, modded structures)
 * from placing pieces inside or immediately adjacent to TribesOfMCA villages.
 */
@Mixin(StructureStart.class)
public abstract class StructureProtectionMixin {

    @Shadow(remap = false)
    public abstract Structure m_226861_();

    @Shadow(remap = false)
    public abstract BoundingBox m_73601_();

    @Shadow(remap = false)
    public abstract List<StructurePiece> m_73602_();

    @Inject(method = "m_226850_", at = @At("HEAD"), cancellable = true, remap = false)
    private void tribesofmca$protectVillageFromForeignStructures(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox chunkBox,
            ChunkPos chunkPos,
            CallbackInfo ci) {
        Structure self = this.m_226861_();
        if (self instanceof CulturalVillageStructure
                || self instanceof CulturalGhostVillageStructure
                || self instanceof PirateShipStructure) {
            return;
        }
        BoundingBox foreignBox = this.m_73601_();
        if (foreignBox == null) {
            return;
        }
        for (StructureStart villageStart : structureManager.startsForStructure(
                chunkPos,
                s -> s instanceof CulturalVillageStructure || s instanceof CulturalGhostVillageStructure)) {
            BoundingBox vb = villageStart.getBoundingBox();
            if (vb != null && vb.inflatedBy(8).intersects(foreignBox)) {
                ci.cancel();
                return;
            }
        }
    }

    @Inject(method = "m_226850_", at = @At("TAIL"), remap = false)
    private void tribesofmca$placeVillageIntegrationsAfterPieces(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox chunkBox,
            ChunkPos chunkPos,
            CallbackInfo ci) {
        Structure self = this.m_226861_();
        if (self instanceof CulturalVillageStructure village) {
            dev.arandu.tribes.compat.VillageModCompatHelper.placeCompatBlocks(
            level, village.culture(), this.m_73601_(), chunkBox, this.m_73602_());
        }
    }
}
