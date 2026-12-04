package dev.arandu.tribes;

import dev.arandu.tribes.politics.CommunityLedger;
import dev.arandu.tribes.politics.SeapostRegistry;
import dev.arandu.tribes.politics.ShipOrigin;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import java.lang.reflect.Method;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Integration verified against SteveKunG/FishOfThieves branch 1.20.1:
 * SeapostPieces.handleDataMarker spawns vanilla FISHERMAN + LEATHERWORKER.
 * Its actual worldgen structure ID is fishofthieves:seapost. This bridge never
 * replaces or rewrites their merchants, NBT, villages or trading professions.
 *
 * On player-proximate, loaded authentic seaposts it spawns four MCA pirates
 * once per dimension-qualified structure start. A separate registry remembers
 * completion after a server restart and after all crew members have died.
 */
final class FishOfThievesSeapostBridge {
    static final int CREW_SIZE=4;
    private static final ResourceKey<Structure> SEAPOST=ResourceKey.create(
        Registries.STRUCTURE,new ResourceLocation("fishofthieves","seapost"));
    private static final ResourceLocation MALE=new ResourceLocation("mca","male_villager");
    private static final ResourceLocation FEMALE=new ResourceLocation("mca","female_villager");
    private static final int[][] OFFSETS={{0,0},{1,0},{-1,0},{0,1},{0,-1},{2,0},{-2,0},{0,2},{0,-2},{1,1},{-1,1},{1,-1},{-1,-1}};

    private FishOfThievesSeapostBridge() {}
    static boolean dependencyLoaded(){return ModList.get().isLoaded("fishofthieves") && ModList.get().isLoaded("mca");}

    private static StructureStart seapostAt(ServerLevel world,BlockPos pos){
        for(int dy=-3;dy<=3;dy++){
            StructureStart start=world.structureManager().getStructureWithPieceAt(pos.offset(0,dy,0),SEAPOST);
            if(start!=null && start.isValid())return start;
        }
        return null;
    }
    /** Scans only loaded traders close to the actual observing player. Bounded at 64 candidates. */
    static int scan(ServerPlayer observer,CommunityLedger ledger,SeapostRegistry registry,long tick){
        if(!dependencyLoaded()||!registry.enabled())return 0;
        ServerLevel world=observer.serverLevel();
        List<Villager> merchants=world.getEntitiesOfClass(Villager.class,observer.getBoundingBox().inflate(48),
            merchant->merchant.isAlive() && (merchant.getVillagerData().getProfession()==VillagerProfession.FISHERMAN
                       || merchant.getVillagerData().getProfession()==VillagerProfession.LEATHERWORKER));
        int done=0, examined=0;
        for(Villager merchant:merchants){
            if(++examined>64||done>=2)break;
            StructureStart start=seapostAt(world,merchant.blockPosition());
            if(start==null)continue;
            int cx=start.getChunkPos().x,cz=start.getChunkPos().z;
            String dim=world.dimension().location().toString();
            String key=SeapostRegistry.key(dim,cx,cz);
            if(registry.isComplete(key))continue;
            if(populate(world,merchant,ledger,registry,key,cx,cz,tick))done++;
        }
        return done;
    }
    /** OP-requested retry while physically inside the authentic structure, even if traders died. */
    static int scanHere(ServerPlayer player,CommunityLedger ledger,SeapostRegistry registry,long tick){
        if(!dependencyLoaded()||!registry.enabled())return 0;
        ServerLevel world=player.serverLevel();
        StructureStart start=seapostAt(world,player.blockPosition());
        if(start==null)return 0;
        int cx=start.getChunkPos().x,cz=start.getChunkPos().z;
        String key=SeapostRegistry.key(world.dimension().location().toString(),cx,cz);
        return !registry.isComplete(key) && populate(world,player,ledger,registry,key,cx,cz,tick)?1:0;
    }
    private static boolean populate(ServerLevel world,Entity merchant,CommunityLedger ledger,
                                    SeapostRegistry registry,String key,int cx,int cz,long tick){
        String originTag=SeapostRegistry.tag(cx,cz);
        String crewKey=ShipOrigin.key(world.dimension().location().toString(),List.of(originTag));
        if(crewKey==null)return false;
        // Crash recovery: reuse matching living MCA pirates already spawned on this outpost.
        // Never steal NPCs belonging to a different crew or foreign origin.
        List<Mob> members=new ArrayList<>();
        for(Mob npc:world.getEntitiesOfClass(Mob.class,merchant.getBoundingBox().inflate(24),e->
                e.isAlive() && e.getTags().contains(originTag) && McaCultureBridge.isMca(e)
                && McaCultureBridge.isAdultMca(e) && (ledger.free(e.getUUID()) ||
                    isSameCrew(ledger,e.getUUID(),crewKey)))){
            if(members.stream().noneMatch(m->m.getUUID().equals(npc.getUUID())))members.add(npc);
        }
        // Do not arbitrarily resurrect all pirates after legitimate crew casualties.
        // Only an incomplete, uncommitted outpost is eligible to fill missing slots.
        for(int slot=members.size();slot<CREW_SIZE;slot++){
            Mob created=createPirate(world,merchant,originTag,slot);
            if(created==null)break;
            members.add(created);
        }
        if(members.size()<CREW_SIZE)return false;
        var crew=ledger.shipCrew(crewKey,members.stream().map(Entity::getUUID).toList(),tick);
        if(crew==null)return false;
        ledger.assignNpcOutpostOfficers(crew.id,tick);
        for(Mob pirate:members){
            var member=ledger.member(pirate.getUUID());
            if(member!=null)McaOutfitBridge.apply(pirate,member.role);
        }
        registry.complete(key);
        return true;
    }
    private static boolean isSameCrew(CommunityLedger ledger,UUID npc,String shipKey){
        var c=ledger.membership(npc);
        return c!=null && ("SHIP_ORIGIN:"+shipKey).equals(c.origin);
    }
    private static Mob createPirate(ServerLevel world,Entity merchant,String originTag,int slot){
        EntityType<?> type=ForgeRegistries.ENTITY_TYPES.getValue(slot%2==0?MALE:FEMALE);
        if(type==null)return null;
        Entity entity=type.create(world);
        if(!(entity instanceof Mob npc) || !McaCultureBridge.isMca(npc))return null;
        if(!npc.addTag("pmca_seapost")||!npc.addTag(originTag))return null;
        npc.addTag("tribes_fot_autospawn");
        npc.addTag("tribes_fot_outfit_pending");
        var anchor=merchant.blockPosition();
        int shift=slot%OFFSETS.length;
        boolean located=false;
        for(int attempt=0;attempt<OFFSETS.length;attempt++){
            int[] offset=OFFSETS[(shift+attempt)%OFFSETS.length];
            npc.moveTo(anchor.getX()+offset[0]+0.5,merchant.getY(),anchor.getZ()+offset[1]+0.5,
                       merchant.getYRot(),0.0F);
            if(world.noCollision(npc)){located=true;break;}
        }
        if(!located)return null;
        npc.finalizeSpawn(world,world.getCurrentDifficultyAt(npc.blockPosition()),MobSpawnType.STRUCTURE,null,null);
        if(!enforceAdult(npc))return null;
        npc.setPersistenceRequired();
        return world.addFreshEntity(npc)?npc:null;
    }
    /** MCA generated villagers can be assigned random age states; adult-only crews
     * must never spawn infinite unregistered children on a failed scan. */
    @SuppressWarnings({"unchecked","rawtypes"})
    private static boolean enforceAdult(Mob npc){
        if(McaCultureBridge.isAdultMca(npc))return true;
        try{
            Object current=npc.getClass().getMethod("getAgeState").invoke(npc);
            if(!(current instanceof Enum<?>))return false;
            Object adult=Enum.valueOf((Class)((Enum<?>)current).getDeclaringClass(),"ADULT");
            Method set=npc.getClass().getMethod("setAgeState",((Enum<?>)current).getDeclaringClass());
            set.invoke(npc,adult);
            return McaCultureBridge.isAdultMca(npc);
        }catch(ReflectiveOperationException | IllegalArgumentException | LinkageError failed){return false;}
    }
}
