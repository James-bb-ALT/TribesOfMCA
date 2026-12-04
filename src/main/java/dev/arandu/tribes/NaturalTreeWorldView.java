package dev.arandu.tribes;

import dev.arandu.tribes.politics.NaturalTreeSnapshot;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

/** Read-only, non-loading tree snapshot adapter; caller supplies protected structure volumes. */
final class NaturalTreeWorldView implements NaturalTreeSnapshot.View {
    private final ServerLevel level;
    private final List<BoundingBox> protectedVolumes;
    NaturalTreeWorldView(ServerLevel level,List<BoundingBox> protectedVolumes) {
        this.level=level;this.protectedVolumes=List.copyOf(protectedVolumes);
    }
    @Override public NaturalTreeSnapshot.Kind get(NaturalTreeSnapshot.Pos point) {
        int x=point.x(),y=point.y(),z=point.z();
        if(y<level.getMinBuildHeight()||y>=level.getMaxBuildHeight())return NaturalTreeSnapshot.Kind.OTHER;
        var pos=new BlockPos(x,y,z);
        for(var box:protectedVolumes)if(box.isInside(pos))return NaturalTreeSnapshot.Kind.PROTECTED;
        var chunk=level.getChunkSource().getChunkNow(x>>4,z>>4);
        if(chunk==null)return NaturalTreeSnapshot.Kind.UNAVAILABLE;
        var state=chunk.getBlockState(pos);
        if(state.isAir())return NaturalTreeSnapshot.Kind.AIR;
        if(state.is(BlockTags.LOGS)||BranchedIntegrationAdapter.isBranchedBranch(state))return NaturalTreeSnapshot.Kind.LOG;
        if(state.is(BlockTags.LEAVES)) {
            if(!state.hasProperty(LeavesBlock.PERSISTENT)||state.getValue(LeavesBlock.PERSISTENT))
                return NaturalTreeSnapshot.Kind.PERSISTENT_LEAF;
            return NaturalTreeSnapshot.Kind.NATURAL_LEAF;
        }
        if(state.is(BlockTags.DIRT)||state.is(BlockTags.SAND))return NaturalTreeSnapshot.Kind.GROUND;
        return NaturalTreeSnapshot.Kind.OTHER;
    }
}
