package qa;
import dev.arandu.tribes.politics.*;
import java.util.*;
import java.lang.reflect.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.server.ServerLifecycleHooks;
@Mod("tribesqa600")
@Mod.EventBusSubscriber(modid="tribesqa600")
public final class Probe {
 static int ticks;static boolean failed;static BlockPos natural;
 static final String[] cultures={"nordic","guarani","maya","hausa","haudenosaunee","pirates"};
 static BlockPos at(int i){return new BlockPos(80*i,100,80);}
 static void check(boolean ok,String what){if(!ok)throw new IllegalStateException(what);System.out.println("[QA600] PASS "+what);}
 @SubscribeEvent public static void tick(TickEvent.ServerTickEvent e) {
  if(e.phase!=TickEvent.Phase.END||failed)return;
  var server=ServerLifecycleHooks.getCurrentServer();if(server==null)return;var level=server.overworld();ticks++;
  try {
   if(ticks==40){
    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"time set noon");
    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"gamerule doDaylightCycle false");
    for(int i=0;i<6;i++) {
     var pos=at(i);for(int x=pos.getX()>>4;x<=(pos.getX()+48)>>4;x++)for(int z=pos.getZ()>>4;z<=(pos.getZ()+48)>>4;z++)level.setChunkForced(x,z,true);
     var t=level.getStructureManager().getOrCreate(new ResourceLocation("tribesofmca","villages/"+cultures[i]));
     check(t.getSize().equals(new BlockPos(49,24,49)),"template_size "+cultures[i]);
     check(t.placeInWorld(level,pos,pos,new StructurePlaceSettings().setIgnoreEntities(false).setFinalizeEntities(true),level.random,3),"template_placed "+cultures[i]);
    }
   }
   if(ticks==80){
    for(int i=0;i<6;i++) {
     var pos=at(i);String expected="tribesofmca:"+cultures[i];
     var mobs=level.getEntitiesOfClass(Mob.class,new AABB(pos.offset(-2,-2,-2),pos.offset(51,26,51)),n->expected.equals(n.getPersistentData().getString("tribes_structure_culture")));
     check(mobs.size()==8,"residents_8 "+cultures[i]+" actual="+mobs.size());
     Set<UUID> ids=new HashSet<>();
     for(Mob npc:mobs){
      npc.setNoAi(true);npc.setInvulnerable(true);
      check(ids.add(npc.getUUID())&&expected.equals(npc.getPersistentData().getString("tribes_birth_culture"))&&!npc.getPersistentData().getString("tribes_owned_outfit").isBlank(),"resident_identity "+cultures[i]+" "+npc.getUUID());
     }
    }
    Class<?> bridge=Class.forName("dev.arandu.tribes.McaOutfitBridge");Method count=bridge.getDeclaredMethod("registeredCount");count.setAccessible(true);check(((Integer)count.invoke(null))==1393,"wardrobe_registry_1393");
    var access=McaCrimeBridge.custody(server,UUID.randomUUID());check(!access.blocked(),"crime_custody_"+access.availability());
    var target=level.getEntitiesOfClass(Mob.class,new AABB(at(0),at(0).offset(49,24,49))).get(0);
    var trade=McaCrimeBridge.trade(level,target,UUID.randomUUID());check(!trade.blocked(),"crime_trade_"+trade.availability());
    // Simulate loaded historical NPC: a new object is not added to the world.
    var old=(Mob)target.getType().create(level);old.setCustomName(net.minecraft.network.chat.Component.literal("Preserved QA"));
    Class<?> policy=Class.forName("dev.arandu.tribes.NewVillagerCultures");var ctor=policy.getDeclaredConstructor();ctor.setAccessible(true);Object instance=ctor.newInstance();
    Method onJoin=policy.getDeclaredMethod("onJoin",net.minecraftforge.event.entity.EntityJoinLevelEvent.class);onJoin.setAccessible(true);onJoin.invoke(instance,new net.minecraftforge.event.entity.EntityJoinLevelEvent(old,level,true));
    check(old.getPersistentData().getBoolean("tribes_culture_preserved")&&!old.getPersistentData().getBoolean("tribes_culture_assigned"),"old_npc_preserved");
    Method assign=policy.getDeclaredMethod("assign",net.minecraft.server.level.ServerLevel.class,Mob.class,boolean.class);assign.setAccessible(true);
    check(Boolean.TRUE.equals(assign.invoke(null,level,old,true))&&old.getName().getString().equals("Preserved QA")&&old.getPersistentData().getString("tribes_owned_outfit").isEmpty(),"explicit_migration_preserves_name_and_clothes");
    System.out.println("[QA600] TEMPLATES_COMPLETE");
   }
   if(ticks==120&&!Boolean.getBoolean("qa600.skipNatural")) {
    var tag=TagKey.create(Registries.STRUCTURE,new ResourceLocation("tribesofmca","cultural_villages"));
    natural=level.findNearestMapStructure(tag,new BlockPos(0,80,0),32,false);
    check(natural!=null,"natural_locate "+natural);
    for(int x=(natural.getX()>>4)-4;x<=(natural.getX()>>4)+4;x++)for(int z=(natural.getZ()>>4)-4;z<=(natural.getZ()>>4)+4;z++)level.setChunkForced(x,z,true);
    System.out.println("[QA600] NATURAL_POSITION "+natural.getX()+" "+natural.getY()+" "+natural.getZ());
   }
   if(ticks==160){
    if(natural!=null) {
     var residents=level.getEntitiesOfClass(Mob.class,new AABB(natural).inflate(80),n->!n.getPersistentData().getString("tribes_structure_culture").isBlank());
     check(residents.size()>=8,"natural_residents "+residents.size());
     for(var npc:residents)check(npc.getPersistentData().getString("tribes_structure_culture").equals(npc.getPersistentData().getString("tribes_birth_culture")),"natural_culture "+npc.getUUID());
    }
    System.out.println("[QA600] ALL_PASS");
   }
  }catch(Throwable failure){failed=true;System.err.println("[QA600] FAILURE tick="+ticks+" "+failure);failure.printStackTrace();}
 }
}


