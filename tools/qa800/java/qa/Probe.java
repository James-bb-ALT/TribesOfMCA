package qa;

import dev.arandu.tribes.CulturalVillageStructure;
import dev.arandu.tribes.politics.McaCrimeBridge;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod("tribesqa800")
@Mod.EventBusSubscriber(modid="tribesqa800")
public final class Probe {
    private static final List<String> CULTURES=List.of("nordic","guarani","maya","hausa","haudenosaunee","pirates");
    private static final List<String> LANDMARKS=List.of("moot_hall","craft_courtyard","terraced_temple","market_court","council_longhouse","harbor_tavern");
    private static int ticks;
    private static boolean failed;
    private static StructureStart start;
    private static String culture;

    private static void check(boolean condition,String detail){
        if(!condition)throw new IllegalStateException(detail);
        System.out.println("[QA800] PASS "+detail);
    }
    private static List<String> names(List<StructurePiece> pieces){
        return pieces.stream().map(p->((PoolElementStructurePiece)p).getElement().toString()).toList();
    }
    private static void verifyPieces(String label,String style,List<StructurePiece> pieces){
        var modules=names(pieces);
        System.out.println("[QA800] MODULES "+label+" "+modules);
        check(modules.size()==13,label+" components "+modules.size()+"/13");
        List<String> expected=style.equals("guarani")
            ?List.of("tekoa_plaza","oga_small","oga_medium","oga_large","tatyi_communal_house",
                     "opy_prayer_house","kitchen_work_shelter","raised_granary","farm_shelter")
            :List.of("plaza","house_small","house_medium","house_large",LANDMARKS.get(CULTURES.indexOf(style)));
        for(String piece:expected)
            check(modules.stream().anyMatch(name->name.contains("/"+style+"/"+piece)),label+" "+piece);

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
                    var key=ResourceKey.create(Registries.TEMPLATE_POOL,new ResourceLocation("tribesofmca","modular/"+style+(style.equals("guarani")?"/tekoa_start":"/start")));
                    var context=new Structure.GenerationContext(level.registryAccess(),generator,generator.getBiomeSource(),
                        source.randomState(),level.getStructureManager(),level.getSeed(),new ChunkPos(0,0),level,b->true);
                    var result=JigsawPlacement.addPieces(context,pools.getHolderOrThrow(key),
                        Optional.of(new ResourceLocation("tribesofmca","village_origin")),3,new BlockPos(0,-2,0),false,
                        Optional.of(Heightmap.Types.WORLD_SURFACE_WG),64).orElseThrow();
                    verifyPieces("jigsaw_"+style,style,result.getPiecesBuilder().build().pieces());
                }
                var tag=TagKey.create(Registries.STRUCTURE,new ResourceLocation("tribesqa800","guarani_qa"));
                BlockPos found=level.findNearestMapStructure(tag,new BlockPos(0,80,0),24,false);
                check(found!=null,"locate "+found);
                start=level.getChunk(found).getAllStarts().values().stream()
                    .filter(StructureStart::isValid).filter(s->s.getStructure() instanceof CulturalVillageStructure).findFirst().orElseThrow();
                var id=level.registryAccess().registryOrThrow(Registries.STRUCTURE).getKey(start.getStructure());
                culture=id.getPath().replace("_village","");
                verifyPieces("natural_"+culture,culture,start.getPieces());
                check(culture.equals("guarani"),"target_guarani");
                var bounds=start.getBoundingBox();
                System.out.printf("[QA800] CAMERA %d %d %d %s%n",
                    (bounds.minX()+bounds.maxX())/2,bounds.maxY(),(bounds.minZ()+bounds.maxZ())/2,culture);
                for(StructurePiece raw:start.getPieces()) {
                    var piece=(PoolElementStructurePiece)raw;
                    String element=piece.getElement().toString();
                    int nameStart=element.indexOf("/guarani/")+9;
                    String name=element.substring(nameStart,element.indexOf(']',nameStart));
                    var b=piece.getBoundingBox();
                    System.out.printf("[QA800] CLOSEUP %s %d %d %d %d %s%n",name,
                        (b.minX()+b.maxX())/2,b.minY(),b.maxY(),(b.minZ()+b.maxZ())/2,piece.getRotation());
                }
                for(int x=(bounds.minX()>>4)-1;x<=(bounds.maxX()>>4)+1;x++)
                    for(int z=(bounds.minZ()>>4)-1;z<=(bounds.maxZ()>>4)+1;z++)
                        level.setChunkForced(x,z,true);
            }
            if(ticks==140&&start!=null){
                var b=start.getBoundingBox();
                var area=new AABB(b.minX()-2,b.minY()-2,b.minZ()-2,b.maxX()+3,b.maxY()+3,b.maxZ()+3);
                var residents=level.getEntitiesOfClass(Mob.class,area,
                    npc->("tribesofmca:"+culture).equals(npc.getPersistentData().getString("tribes_structure_culture")));
                check(residents.size()>=7,"natural_population "+residents.size());
                check(residents.stream().allMatch(npc->("tribesofmca:"+culture).equals(npc.getPersistentData().getString("tribes_birth_culture"))
                    && !npc.getPersistentData().getString("tribes_owned_outfit").isBlank()),"natural_identity_and_clothing");
                var access=McaCrimeBridge.custody(server,UUID.randomUUID());
                var trade=McaCrimeBridge.trade(level,residents.get(0),UUID.randomUUID());
                check(!access.blocked()&&!trade.blocked(),"crime_"+access.availability()+"_"+trade.availability());
                System.out.println("[QA800] ALL_PASS");
            }
        }catch(Throwable error){
            failed=true;
            System.err.println("[QA800] FAILURE "+error);
            error.printStackTrace();
        }
    }
}
