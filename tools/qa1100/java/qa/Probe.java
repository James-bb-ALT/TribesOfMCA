package qa;

import dev.arandu.tribes.CulturalVillageStructure;
import dev.arandu.tribes.politics.McaCrimeBridge;
import java.util.List;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraftforge.registries.ForgeRegistries;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod("tribesqa1100")
@Mod.EventBusSubscriber(modid="tribesqa1100")
public final class Probe {
    private static final List<String> CULTURES=List.of("nordic","guarani","maya","hausa","haudenosaunee","pirates");
    private static final List<String> LANDMARKS=List.of("moot_hall","craft_courtyard","terraced_temple","market_court","council_longhouse","harbor_tavern");
    private static int ticks;
    private static boolean failed;
    private static StructureStart start;
    private static BoundingBox villageBounds;
    private static String culture;

    private static void check(boolean condition,String detail){
        if(!condition)throw new IllegalStateException(detail);
        System.out.println("[QA1100] PASS "+detail);
    }
    private static List<String> names(List<StructurePiece> pieces){
        return pieces.stream().map(p->((PoolElementStructurePiece)p).getElement().toString()).toList();
    }
    private static void verifyPieces(String label,String style,List<StructurePiece> pieces){
        var modules=names(pieces);
        System.out.println("[QA1100] MODULES "+label+" "+modules);
        check(modules.size()==13,label+" components "+modules.size()+"/13");
        List<String> expected=switch(style) {
            case "guarani" -> List.of("tekoa_plaza","oga_small","oga_medium","oga_large","tatyi_communal_house",
                "opy_prayer_house","kitchen_work_shelter","raised_granary","farm_shelter");
            case "hausa" -> List.of("adobe_plaza","gida_small","gida_medium","gida_large","mosque","royal_palace","suq_market","granary_court","city_gate","wall_corner");
            case "haudenosaunee" -> List.of("ceremonial_plaza","bark_longhouse_small","bark_longhouse_medium",
                "bark_longhouse_large","arched_council_house","stilt_granary","open_workshop",
                "three_sisters_field","palisade_gate","palisade_corner");
            default -> List.of("plaza","house_small","house_medium","house_large",LANDMARKS.get(CULTURES.indexOf(style)));
        };
        for(String piece:expected)
            check(modules.stream().anyMatch(name->name.contains("/"+style+"/"+piece)),label+" "+piece);
        if(style.equals("haudenosaunee")||style.equals("hausa")) {
            check(modules.stream().filter(name->(name.contains("/palisade_corner")||name.contains("/wall_corner"))).count()==4,label+" four_corners");
            for(int i=0;i<pieces.size();i++)
                for(int j=i+1;j<pieces.size();j++)
                    if(pieces.get(i).getBoundingBox().intersects(pieces.get(j).getBoundingBox()))
                        throw new IllegalStateException(label+" overlapping lots "+modules.get(i)+" "+modules.get(j));
        }
    }

    @SubscribeEvent public static void tick(TickEvent.ServerTickEvent event){
        if(event.phase!=TickEvent.Phase.END||failed)return;
        var server=ServerLifecycleHooks.getCurrentServer();
        if(server==null)return;
        var level=server.overworld();
        try {
            if(++ticks==40){
                var source=level.getChunkSource();
                var generator=source.getGenerator();
                var pools=level.registryAccess().registryOrThrow(Registries.TEMPLATE_POOL);
                for(String style:CULTURES){
                    String entry=switch(style) {
                        case "guarani" -> "tekoa_start";
                        case "hausa" -> "adobe_start";
                        case "haudenosaunee" -> "palisaded_start";
                        default -> "start";
                    };
                    var key=ResourceKey.create(Registries.TEMPLATE_POOL,new ResourceLocation("tribesofmca","modular/"+style+"/"+entry));
                    var context=new Structure.GenerationContext(level.registryAccess(),generator,generator.getBiomeSource(),
                        source.randomState(),level.getStructureManager(),level.getSeed(),new ChunkPos(0,0),level,b->true);
                    var result=JigsawPlacement.addPieces(context,pools.getHolderOrThrow(key),
                        Optional.of(new ResourceLocation("tribesofmca","village_origin")),(style.equals("hausa")||style.equals("haudenosaunee"))?2:3,
                        new BlockPos(0,-2,0),false,
                        Optional.of(Heightmap.Types.WORLD_SURFACE_WG),64).orElseThrow();
                    verifyPieces("jigsaw_"+style,style,result.getPiecesBuilder().build().pieces());
                }
                var tag=TagKey.create(Registries.STRUCTURE,new ResourceLocation("tribesqa1100","hausa_qa"));
                BlockPos found=level.findNearestMapStructure(tag,new BlockPos(0,80,0),24,false);
                check(found!=null,"locate "+found);
                start=level.getChunk(found).getAllStarts().values().stream()
                    .filter(StructureStart::isValid).filter(s->s.getStructure() instanceof CulturalVillageStructure).findFirst().orElseThrow();
                var id=level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(start.getStructure());
                culture=id.getPath().replace("_village","");
                verifyPieces("natural_"+culture,culture,start.getPieces());
                check(culture.equals("hausa"),"target_hausa");
                villageBounds=BoundingBox.encapsulatingBoxes(start.getPieces().stream()
                    .map(StructurePiece::getBoundingBox).toList()).orElseThrow();
                var bounds=villageBounds;
                System.out.printf("[QA1100] CAMERA %d %d %d %s%n",
                    (bounds.minX()+bounds.maxX())/2,bounds.maxY(),(bounds.minZ()+bounds.maxZ())/2,culture);
                for(StructurePiece raw:start.getPieces()) {
                    var piece=(PoolElementStructurePiece)raw;
                    String element=piece.getElement().toString();
                    int nameStart=element.indexOf("/"+culture+"/")+culture.length()+2;
                    String name=element.substring(nameStart,element.indexOf(']',nameStart));
                    var b=piece.getBoundingBox();
                    System.out.printf("[QA1100] CLOSEUP %s %d %d %d %d %s%n",name,
                        (b.minX()+b.maxX())/2,b.minY(),b.maxY(),(b.minZ()+b.maxZ())/2,piece.getRotation());
                }
                for(int x=(bounds.minX()>>4)-1;x<=(bounds.maxX()>>4)+1;x++)
                    for(int z=(bounds.minZ()>>4)-1;z<=(bounds.maxZ()>>4)+1;z++)
                        level.setChunkForced(x,z,true);
            }
            if(ticks==640&&start!=null){
                var b=villageBounds;
                var gate=start.getPieces().stream()
                    .filter(p->((PoolElementStructurePiece)p).getElement().toString().contains("/city_gate"))
                    .findFirst().orElseThrow().getBoundingBox();
                int gateBlocks=0;
                int clearGateBlocks=0;
                int y=b.minY()+3;
                for(int x=b.minX();x<=b.maxX();x++) {
                    for(int z=b.minZ();z<=b.maxZ();z++) {
                        if(x!=b.minX()&&x!=b.maxX()&&z!=b.minZ()&&z!=b.maxZ())continue;
                        var pos=new BlockPos(x,y,z);
                        var state=level.getBlockState(pos);
                        if(state.is(Blocks.ORANGE_TERRACOTTA)||state.is(Blocks.CUT_SANDSTONE))continue;
                        if (!gate.isInside(pos)||!level.getBlockState(pos.below()).is(Blocks.SANDSTONE)
                            ||(!state.isAir()&&!state.is(BlockTags.LEAVES)))
                            throw new IllegalStateException("Open or blocked palisade at "+pos+" "+state);
                        gateBlocks++;
                        if(state.isAir()&&level.getBlockState(pos.above()).isAir())clearGateBlocks++;
                    }
                }
                check(gateBlocks==5&&clearGateBlocks>=3,"palisade_and_gate "+gateBlocks+" "+clearGateBlocks);
                var area=new AABB(b.minX()-2,b.minY()-2,b.minZ()-2,b.maxX()+3,b.maxY()+3,b.maxZ()+3);
                var residents=level.getEntitiesOfClass(Mob.class,area,
                    npc->("tribesofmca:"+culture).equals(npc.getPersistentData().getString("tribes_structure_culture")));
                check(residents.size()==7,"natural_population "+residents.size());
                check(residents.stream().allMatch(npc->("tribesofmca:"+culture).equals(npc.getPersistentData().getString("tribes_birth_culture"))
                    && !npc.getPersistentData().getString("tribes_owned_outfit").isBlank()),"natural_identity_and_clothing");
                var beds=new HashSet<BlockPos>();
                var jobs=new HashSet<BlockPos>();
                var distribution=new HashMap<String,Integer>();
                for(Mob mob:residents) {
                    var npc=(Villager)mob;
                    var home=npc.getBrain().getMemory(MemoryModuleType.HOME).orElseThrow(
                        ()->new IllegalStateException("No HOME for "+npc.getUUID()));
                    var job=npc.getBrain().getMemory(MemoryModuleType.JOB_SITE).orElseThrow(
                        ()->new IllegalStateException("No JOB_SITE for "+npc.getUUID()+" requested="
                            +npc.getPersistentData().getString("tribes_initial_job")+" pos="+npc.blockPosition()));
                    var role=ForgeRegistries.VILLAGER_PROFESSIONS.getKey(npc.getVillagerData().getProfession()).toString();
                    check(role.equals(npc.getPersistentData().getString("tribes_initial_job")),"assigned_profession "+role+" "+npc.getUUID());
                    check(beds.add(home.pos())&&jobs.add(job.pos()),"unique_home_and_job "+home.pos()+" "+job.pos());
                    check(level.getPoiManager().exists(home.pos(),t->t.is(net.minecraft.world.entity.ai.village.poi.PoiTypes.HOME))
                        &&level.getPoiManager().exists(job.pos(),npc.getVillagerData().getProfession().heldJobSite()),"matching_native_pois");
                    Object residency=npc.getClass().getMethod("getResidency").invoke(npc);
                    check(((Optional<?>)residency.getClass().getMethod("getHome").invoke(residency)).orElseThrow().equals(home)
                        &&residency.getClass().getMethod("getWorkplace").invoke(residency).equals(job.pos()),"mca_home_and_workplace");
                    var village=((Optional<?>)residency.getClass().getMethod("getHomeVillage").invoke(residency)).orElseThrow(
                        ()->new IllegalStateException("No MCA village for "+npc.getUUID()+" home="+home+" "+npc.getPersistentData()));
                    check(((Optional<?>)village.getClass().getMethod("getBuildingAt",net.minecraft.core.Vec3i.class).invoke(village,home.pos())).isPresent()
                        &&Boolean.TRUE.equals(village.getClass().getMethod("hasResident",UUID.class).invoke(village,npc.getUUID())),
                        "mca_registered_residence "+npc.getUUID());
                    distribution.merge(role,1,Integer::sum);
                }
                check(distribution.equals(Map.of("minecraft:butcher",1,"minecraft:shepherd",2,"minecraft:farmer",4)),
                    "initial_distribution "+distribution);
                var access=McaCrimeBridge.custody(server,UUID.randomUUID());
                var trade=McaCrimeBridge.trade(level,residents.get(0),UUID.randomUUID());
                check(!access.blocked()&&!trade.blocked(),"crime_"+access.availability()+"_"+trade.availability());
                System.out.println("[QA1100] ALL_PASS");
            }
        }catch(Throwable error){
            failed=true;
            System.err.println("[QA1100] FAILURE "+error);
            error.printStackTrace();
        }
    }
}
