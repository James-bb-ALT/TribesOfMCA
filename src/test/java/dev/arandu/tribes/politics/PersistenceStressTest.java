package dev.arandu.tribes.politics;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Deterministic standalone integration stress: 120 villages, 1200 NPCs and 1000+ social bonds.
 * Tests index/serialization limits. Not a Minecraft TPS, chunk-loading or multiplayer benchmark. */
public final class PersistenceStressTest {
    private static int checks;
    private static void yes(boolean v,String msg){checks++;if(!v)throw new AssertionError(msg);}
    private static UUID uid(String key){return UUID.nameUUIDFromBytes(key.getBytes(StandardCharsets.UTF_8));}
    public static void main(String[] args)throws Exception {
        Path root=Files.createTempDirectory("tribes-062-stress-");
        Path path=root.resolve("world/data/tribesofmca_politics_v1.properties");
        try{
            var store=new CommunityStore(path);
            var ledger=store.ledger();
            List<String> culture=new ArrayList<>(CultureCatalog.ids());
            List<UUID> allMembers=new ArrayList<>();
            List<CommunityLedger.Community> village=new ArrayList<>();
            for(int i=0;i<120;i++){
                var npcs=new ArrayList<UUID>();
                for(int n=0;n<10;n++){
                    UUID id=uid("villager:"+i+":"+n);
                    npcs.add(id);allMembers.add(id);
                }
                var community=ledger.villageCrew("minecraft:overworld#"+i,culture.get(i%culture.size()),npcs,1000);
                yes(community!=null,"village absent "+i);
                village.add(community);
            }
            yes(ledger.communities().size()==120,"120 communities");
            yes(ledger.members().size()==1200,"1200 unique villagers");
            for(int i=0;i<1100;i++){
                var npc=allMembers.get(i);UUID player=uid("player:"+i);
                ledger.talk(player,npc,CommunityLedger.SocialAction.GREET,2000,null,null);
            }
            yes(ledger.socialBonds().size()==1100,"1100 independent bonds");
            // 1100 distinct cross-community violent incidents generate durable diplomatic edges.
            for(int i=0;i<1100;i++){
                UUID attacker=allMembers.get(i),victim=allMembers.get((i+123)%allMembers.size());
                if(ledger.membership(attacker)==ledger.membership(victim))throw new AssertionError("same community");
                ledger.foreignAssault(attacker,victim,2200+i*22);
            }
            yes(ledger.relations().size()>=100,"relations present");
            ledger.validate();store.save();
            yes(Files.exists(path),"save created");
            yes(Files.size(path)<8*1024*1024,"save fits 8MiB storage bound");
            var restored=new CommunityStore(path).ledger();
            yes(restored.members().size()==1200,"members restored");
            yes(restored.communities().size()==120,"villages restored");
            yes(restored.socialBonds().size()==1100,"bonds restored");
            yes(restored.relations().size()==ledger.relations().size(),"relations restored");
            yes(restored.activeBrawlCount()==0,"no persistent combat sessions");
            for(int i=0;i<120;i++)yes(restored.community(village.get(i).id)!=null,"retained village "+i);
            System.out.println("PersistenceStressTest: "+checks+" checks passed; "+Files.size(path)+" bytes / 120 villages / 1200 NPCs / 1100 bonds / "+restored.relations().size()+" relations");
        }finally{try(var walk=Files.walk(root)){for(Path p:walk.sorted(Comparator.reverseOrder()).toList())Files.deleteIfExists(p);}}
    }
}
