package qa;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod("tribesqa1600")
@Mod.EventBusSubscriber(modid="tribesqa1600")
public final class Probe {
    private static int ticks,commands;
    private static boolean failed;
    private static StructureStart start;
    private static BoundingBox bounds;
    private static void check(boolean condition,String label){if(!condition)throw new IllegalStateException(label);System.out.println("[QA1600] PASS "+label);}
    @SubscribeEvent public static void tick(TickEvent.ServerTickEvent event){
        if(event.phase!=TickEvent.Phase.END||failed)return;
        var server=ServerLifecycleHooks.getCurrentServer();if(server==null)return;
        var level=server.overworld();
        try{
            ticks++;
            if(Boolean.getBoolean("qa1600.photo")){
                var file=Path.of(System.getProperty("qa1600.commands"));
                if(Files.exists(file)){
                    var lines=Files.readAllLines(file);
                    while(commands<lines.size())server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),lines.get(commands++));
                }
                return;
            }
            if(Boolean.getBoolean("qa1600.flat")){
                if(ticks==40){
                    String[] modules={"oga_small","oga_medium","oga_large","tatyi_communal_house","opy_prayer_house","kitchen_work_shelter","raised_granary","farm_shelter"};
                    for(int i=0;i<modules.length;i++)for(int row=0;row<2;row++){
                        String id=(row==0?"rev16_":"")+modules[i];
                        for(int cx=(i*80>>4)-1;cx<=((i*80+28)>>4)+1;cx++)
                            for(int cz=(row*80>>4)-1;cz<=((row*80+24)>>4)+1;cz++){
                                level.setChunkForced(cx,cz,true);level.getChunk(cx,cz);
                            }
                        int placed=server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"place template tribesofmca:modular/guarani/"+id+" "+(i*80)+" -63 "+(row*80));
                        check(placed>0,"placed "+id);
                    }
                    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"gamerule doMobSpawning false");
                    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"kill @e[type=!minecraft:player]");
                    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"time set noon");
                    server.getCommands().performPrefixedCommand(server.createCommandSourceStack(),"gamerule doDaylightCycle false");
                }
                if(ticks==80)System.out.println("[QA1600] ALL_PASS");
                return;
            }
            if(ticks==40){
                var tag=TagKey.create(Registries.STRUCTURE,new ResourceLocation("tribesqa1600","guarani_qa"));
                var found=level.findNearestMapStructure(tag,new BlockPos(0,80,0),40,false);
                check(found!=null,"natural_guarani "+found);
                start=level.getChunk(found).getAllStarts().values().stream().filter(StructureStart::isValid)
                    .filter(s->new ResourceLocation("tribesofmca","guarani_village").equals(level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(s.getStructure()))).findFirst().orElseThrow();
                check(start.getPieces().size()==9,"eight_modules_and_path");
                bounds=start.getBoundingBox();
                var context=StructurePieceSerializationContext.fromLevel(level);
                int modules=0;
                for(var piece:start.getPieces()){
                    var data=piece.createTag(context);
                    var restored=BuiltInRegistries.STRUCTURE_PIECE.get(new ResourceLocation(data.getString("id"))).load(context,data);
                    check(restored.createTag(context).equals(data),"piece_save_roundtrip "+data.getString("id"));
                    if(data.contains("Template")){
                        modules++;
                        var box=piece.getBoundingBox();
                        System.out.printf("[QA1600] MODULE %s %d %d %d %d %d %d %s%n",data.getString("Template"),box.minX(),box.minY(),box.minZ(),box.maxX(),box.maxY(),box.maxZ(),data.getString("Rotation"));
                    }
                }
                check(modules==8,"eight_architectural_types");
                System.out.printf("[QA1600] CAMERA %d %d %d guarani%n",bounds.getCenter().getX(),bounds.maxY(),bounds.getCenter().getZ());
                for(int x=(bounds.minX()>>4)-1;x<=(bounds.maxX()>>4)+1;x++)for(int z=(bounds.minZ()>>4)-1;z<=(bounds.maxZ()>>4)+1;z++)level.setChunkForced(x,z,true);
            }
            if(ticks==900&&start!=null){
                int intrusions=0;
                for(var piece:start.getPieces()){
                    if(!piece.createTag(StructurePieceSerializationContext.fromLevel(level)).contains("Template"))continue;
                    var lot=piece.getBoundingBox();
                    var saved=piece.createTag(StructurePieceSerializationContext.fromLevel(level));
                    if(saved.getString("Template").endsWith("raised_granary")){
                        int poles=0;
                        for(int x=lot.minX();x<=lot.maxX();x++)for(int z=lot.minZ();z<=lot.maxZ();z++){
                            var foot=new BlockPos(x,lot.minY()+11,z);
                            var id=ForgeRegistries.BLOCKS.getKey(level.getBlockState(foot).getBlock());
                            if(id!=null&&id.toString().equals("tribesofmca:bound_log")){
                                poles++;check(!level.getBlockState(foot.below()).isAir(),"granary_pole_supported "+foot);
                            }
                        }
                        check(poles==4,"four_granary_poles");
                    }
                    for(int x=lot.minX();x<=lot.maxX();x++)for(int z=lot.minZ();z<=lot.maxZ();z++)
                        for(int y=lot.minY()+11;y<=lot.maxY()+2;y++){
                            var state=level.getBlockState(new BlockPos(x,y,z));
                            if(state.is(net.minecraft.tags.BlockTags.LOGS)||state.is(net.minecraft.tags.BlockTags.LEAVES))intrusions++;
                        }
                }
                check(intrusions==0,"no_post_decoration_tree_intrusions "+intrusions);
                var b=bounds;
                var area=new AABB(b.minX()-128,b.minY()-32,b.minZ()-128,b.maxX()+129,b.maxY()+33,b.maxZ()+129);
                var residents=level.getEntitiesOfClass(Villager.class,area,npc->npc.getPersistentData().getString("tribes_structure_culture").equals("tribesofmca:guarani")
                    &&npc.getBrain().getMemory(MemoryModuleType.HOME).map(h->b.isInside(h.pos())).orElse(true));
                check(residents.size()==7,"seven_residents "+residents.size());
                var homes=new HashSet<BlockPos>();var jobs=new HashSet<BlockPos>();var roles=new HashMap<String,Integer>();
                for(var npc:residents){
                    check(npc.isAlive()&&!npc.isNoAi(),"resident_active "+npc.getUUID());
                    var home=npc.getBrain().getMemory(MemoryModuleType.HOME).orElseThrow();
                    var job=npc.getBrain().getMemory(MemoryModuleType.JOB_SITE).orElseThrow();
                    check(homes.add(home.pos())&&jobs.add(job.pos()),"unique_bed_and_worksite");
                    String role=ForgeRegistries.VILLAGER_PROFESSIONS.getKey(npc.getVillagerData().getProfession()).toString();
                    check(role.equals(npc.getPersistentData().getString("tribes_initial_job")),"initial_profession "+role);
                    check(level.getPoiManager().exists(job.pos(),npc.getVillagerData().getProfession().heldJobSite()),"native_job_poi");
                    Object residency=npc.getClass().getMethod("getResidency").invoke(npc);
                    check(((Optional<?>)residency.getClass().getMethod("getHome").invoke(residency)).orElseThrow().equals(home)
                        &&residency.getClass().getMethod("getWorkplace").invoke(residency).equals(job.pos()),"mca_home_and_workplace");
                    Object village=((Optional<?>)residency.getClass().getMethod("getHomeVillage").invoke(residency)).orElseThrow();
                    check(((Optional<?>)village.getClass().getMethod("getBuildingAt",net.minecraft.core.Vec3i.class).invoke(village,home.pos())).isPresent()
                        &&Boolean.TRUE.equals(village.getClass().getMethod("hasResident",UUID.class).invoke(village,npc.getUUID())),"mca_registered_residence "+npc.getUUID());
                    roles.merge(role,1,Integer::sum);
                }
                check(roles.equals(Map.of("minecraft:butcher",2,"minecraft:fisherman",2,"minecraft:farmer",3)),"initial_distribution "+roles);
                System.out.println("[QA1600] ALL_PASS");
            }
        }catch(Throwable error){failed=true;System.err.println("[QA1600] FAILURE "+error);error.printStackTrace();}
    }
}
