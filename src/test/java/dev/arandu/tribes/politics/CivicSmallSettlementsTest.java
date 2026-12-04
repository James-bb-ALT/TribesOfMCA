package dev.arandu.tribes.politics;
import java.nio.file.*;
import java.util.*;
/** Small autonomous settlements must progress without imaginary offline villagers. */
public final class CivicSmallSettlementsTest {
    private static int checks;
    private static void yes(boolean value,String msg){checks++;if(!value)throw new AssertionError(msg);}
    public static void main(String[] args)throws Exception {
        CommunityLedger l=new CommunityLedger();long tick=1;
        for(String culture:CultureCatalog.ids()){
            UUID person=UUID.randomUUID(),second=UUID.randomUUID(),third=UUID.randomUUID();
            var c=l.villageCrew("minecraft:overworld#tiny"+culture,culture,List.of(person,second,third),tick);
            yes(c!=null,"community forms "+culture);
            // A 3-NPC village normally has captain + guard + exactly one civilian.
            var workers=c.members.stream().map(l::member)
                .filter(m->m.role==CommunityLedger.Role.CREW&&m.alive).map(m->m.id).toList();
            yes(workers.size()==1,"one eligible civilian");
            yes(l.civicAutoAssign(c.id,workers,100),"one job assigned");
            long time=1301;
            for(int i=0;i<200;i++,time+=1300)l.civicWork(c.id,workers,time);
            var state=l.civic().snapshot(c.id);
            yes(state.completed().size()==3,"solo worker can finish all civic projects");
            yes(state.food()<=500&&state.materials()<=500&&state.knowledge()<=500,"resource caps");
            // A rebel, an officer or a deceased civilian cannot work.
            var worker=l.member(workers.get(0));worker.allegiance=CommunityLedger.Allegiance.REBEL;
            int previous=state.food();
            l.civicWork(c.id,workers,time+1300);
            yes(l.civic().snapshot(c.id).food()==previous,"rebel did not produce");
            worker.allegiance=CommunityLedger.Allegiance.NEUTRAL;
        }
        Path save=Files.createTempDirectory("civic-small").resolve("world/save.properties");
        // Smoke with a fresh ledger: old worlds still load, and old worlds don't gain phantom stock.
        var initial=new CommunityStore(save);initial.save();
        yes(!Files.exists(save),"empty ledger does not fabricate a save");
        yes(new CommunityStore(save).ledger().civic().states().isEmpty(),"empty worlds have no civic states");
        System.out.println("CivicSmallSettlementsTest: "+checks+" checks, all six cultures");
    }
}
