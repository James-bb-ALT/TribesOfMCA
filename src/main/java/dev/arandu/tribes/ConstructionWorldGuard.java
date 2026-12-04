package dev.arandu.tribes;

import dev.arandu.tribes.politics.ConstructionProtectionPolicy;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.ModList;
import java.util.*;

/**
 * Shared, read-only preflight for manual and autonomous structure placement.
 * Minecraft structure templates can write blocks without issuing normal
 * player-placed-block events. Therefore the presence of a supported land-claim
 * mod blocks placement until a *verified* claims permission bridge is added.
 * This does not pretend to discover every custom server-side protection plugin.
 */
final class ConstructionWorldGuard {
    private ConstructionWorldGuard(){}
    private static final List<String> POSSIBLE_PROTECTION_MODS=List.of(
        "ftbchunks", "openpartiesandclaims", "flan", "minecolonies",
        "claimit", "landclaiming", "mychunk", "goml", "territorial",
        "flanclaiming", "charmoniumclaims");

    /** A nonempty result means no supported permission bridge is available for
     * either placement or automatic edits to claim-protected barrel inventories. */
    static Set<String> unsupportedClaimMods(){
        var list=ModList.get();
        if(list==null)return ConstructionProtectionPolicy.knownClaims(null);
        Set<String> found=new TreeSet<>();
        for(String id:POSSIBLE_PROTECTION_MODS)if(list.isLoaded(id))found.add(id);
        return Collections.unmodifiableSet(found);
    }
    static ConstructionProtectionPolicy.Evaluation inspect(ServerLevel world,BlockPos origin,
                                                           BlockPos size,boolean approved){
        Set<String> found=unsupportedClaimMods();
        if(!found.isEmpty())return ConstructionProtectionPolicy.assess(found,approved,true,false,
            size.getX(),size.getY(),size.getZ(),true,true,true);
        if(size.getX()<1||size.getX()>ConstructionProtectionPolicy.MAX_XZ ||
           size.getY()<1||size.getY()>ConstructionProtectionPolicy.MAX_HEIGHT||
           size.getZ()<1||size.getZ()>ConstructionProtectionPolicy.MAX_XZ)
            return ConstructionProtectionPolicy.assess(found,approved,true,false,
                size.getX(),size.getY(),size.getZ(),true,true,true);
        var spawn=world.getSharedSpawnPos();
        boolean nearSpawn=false;
        boolean border=true, loaded=true, empty=true, foundation=true;
        // Verify every footprint corner against the 64-block spawn buffer,
        // otherwise a large template could overlap even with an outer anchor.
        for(int x=0;x<size.getX();x++)for(int z=0;z<size.getZ();z++){
            var ground=origin.offset(x,-1,z);
            var column=origin.offset(x,0,z);
            nearSpawn|=ConstructionProtectionPolicy.nearSpawn(
                world.dimension().equals(Level.OVERWORLD),column.getX(),column.getZ(),spawn.getX(),spawn.getZ());
            if(!world.getWorldBorder().isWithinBounds(ground)) border=false;
            if(!world.hasChunkAt(ground)){loaded=false;continue;}
            if(!world.getBlockState(ground).isSolid())foundation=false;
            for(int y=0;y<size.getY();y++){
                var target=origin.offset(x,y,z);
                if(target.getY()<world.getMinBuildHeight() || target.getY()>=world.getMaxBuildHeight()){
                    border=false;break;
                }
                if(!world.getWorldBorder().isWithinBounds(target))border=false;
                if(!world.hasChunkAt(target)){loaded=false;continue;}
                if(!world.getBlockState(target).isAir())empty=false;
            }
        }
        return ConstructionProtectionPolicy.assess(found,approved,border,nearSpawn,
            size.getX(),size.getY(),size.getZ(),loaded,empty,foundation);
    }
}
