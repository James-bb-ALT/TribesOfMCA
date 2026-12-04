package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.io.*;
import java.util.*;

/** Six-cultural regression, legacy save compatibility, same-file persistence and abuse cases. */
public final class CivicDevelopmentTest {
    private static int asserts;
    private static void yes(boolean condition,String message){asserts++;if(!condition)throw new AssertionError(message);}
    private static UUID id(){return UUID.randomUUID();}
    private static void fails(Runnable task,String message){boolean bad=false;try{task.run();}catch(IllegalArgumentException|IllegalStateException expected){bad=true;}yes(bad,message);}
    private static void corrupt(Path file,String key,String newValue)throws Exception {
        Properties props=new Properties();try(var in=Files.newInputStream(file)){props.load(in);}
        props.setProperty(key,newValue);try(var out=Files.newOutputStream(file)){props.store(out,"test");}
    }
    private static void rejected(Path file,String message) throws Exception {
        boolean bad=false;try{CommunityStore.read(file);}catch(IOException expected){bad=true;}yes(bad,message);
    }
    public static void main(String[] args) throws Exception {
        yes(CivicDevelopment.cultures().equals(CultureCatalog.ids()),"six exact culture IDs");
        Path root=Files.createTempDirectory("tribes070-civic-");
        Path save=root.resolve("world/data/tribesofmca_politics_v1.properties");
        CommunityStore store=new CommunityStore(save);CommunityLedger ledger=store.ledger();
        for(String culture:CultureCatalog.ids()){
            CivicDevelopment.Design plan=CivicDevelopment.design(culture);
            yes(plan.jobs().size()==3&&plan.projects().size()==3,"three jobs, three projects "+culture);
            yes(plan.jobs().stream().map(CivicDevelopment.Job::id).distinct().count()==3,"unique jobs");
            yes(plan.projects().stream().map(CivicDevelopment.Project::id).distinct().count()==3,"unique projects");
            UUID captain=id(),a=id(),b=id(),c=id(),d=id();
            var crew=ledger.found(captain,List.of(a,b,c,d),culture,100,false);
            yes(ledger.civicAutoAssign(crew.id,List.of(a,b,c),100),"auto jobs");
            var initial=ledger.civic().snapshot(crew.id);
            yes(initial!=null&&initial.jobs().size()==3,"three assigned adults");
            yes(new HashSet<>(initial.jobs().values()).size()==3,"all professions represented");
            yes(initial.food()==0&&initial.materials()==0&&initial.knowledge()==0,"initial stock is zero");
            yes(ledger.civicWork(crew.id,List.of(a,b,c),1100)==null,"no early production");
            yes(ledger.civic().snapshot(crew.id).food()==0,"early tick did not credit food");
            ledger.civicWork(crew.id,List.of(a,b,c),1300);
            var first=ledger.civic().snapshot(crew.id);
            yes(first.food()>0&&first.materials()>0&&first.knowledge()>0,"cultural jobs produce 3 resources");
            ledger.civicWork(crew.id,List.of(a,b,c),1300);
            yes(ledger.civic().snapshot(crew.id).food()==first.food(),"same tick not double credited");
            ledger.civicWork(crew.id,List.of(),45000);
            yes(ledger.civic().snapshot(crew.id).food()==first.food(),"unloaded NPCs do not generate stock");
            fails(()->ledger.civicAssign(captain,d,"not_real",46000),"cannot assign unknown job");
            fails(()->ledger.civicAssign(id(),a,plan.jobs().get(0).id(),46000),"nonleader cannot assign jobs");
            fails(()->ledger.civicAssign(captain,id(),plan.jobs().get(0).id(),46000),"cannot hire foreign NPC");
            String preferred=plan.projects().get(2).id();
            yes(ledger.civicStart(captain,preferred,46000),"leader chooses project");
            yes(preferred.equals(ledger.civic().snapshot(crew.id).current()),"chosen project set");
            fails(()->ledger.civicStart(captain,"not_a_project",46000),"project must belong to culture");
            long tick=47000;int completed=0;
            for(int i=0;i<150;i++,tick+=1300){
                var done=ledger.civicWork(crew.id,List.of(a,b,c),tick);
                if(done!=null)completed++;
            }
            var finalState=ledger.civic().snapshot(crew.id);
            yes(completed==3,"three distinct civic projects finished: "+culture);
            yes(finalState.completed().size()==3,"three completed IDs persisted in state");
            yes(ledger.member(a).morale>55,"project boosts morale once per completion");
            yes(finalState.food()<=500&&finalState.materials()<=500&&finalState.knowledge()<=500,"bounded stock");
            yes(crew.events.stream().filter(e->e.type.equals("CIVIC_PROJECT_COMPLETED")).count()==3,"exactly three political milestones");
            final long endTick=tick;
            fails(()->ledger.civicStart(captain,preferred,endTick+1000),"cannot finish project twice");
            ledger.appoint(captain,d,CommunityLedger.Role.GUARD,tick+2000);
            fails(()->ledger.civicAssign(captain,d,plan.jobs().get(0).id(),endTick+3000),"officer cannot be civic worker");
            yes(!ledger.civicAutoAssign(crew.id,List.of(a,b,c),tick+4000),"no duplicate reassignment");
        }
        yes(ledger.civic().states().size()==6,"six states not merged");
        store.save();
        long before=Files.size(save);
        yes(before>0,"politics and civic data written into same file");
        CommunityLedger restored=new CommunityStore(save).ledger();
        yes(restored.civic().states().size()==6,"all cultures restored");
        for(var state:restored.civic().states()){
            yes(state.completed.size()==3,"completed projects remain completed after reload");
            yes(state.jobs.size()==3,"jobs restored after reload");
            yes(state.current==null,"no dangling project after completion");
            yes(restored.community(state.community)!=null,"state references exact community");
        }
        // Backward-compatible 0.6.5 save with no civic fields.
        Path legacy=root.resolve("legacy.properties");Files.copy(save,legacy);
        Properties props=new Properties();try(var in=Files.newInputStream(legacy)){props.load(in);}
        props.stringPropertyNames().stream().filter(k->k.equals("civicCommunities")||k.startsWith("cv."))
             .toList().forEach(props::remove);
        try(var out=Files.newOutputStream(legacy)){props.store(out,"legacy 065");}
        yes(CommunityStore.read(legacy).civic().states().isEmpty(),"legacy save without civic section accepted");
        // Fault injection must fail closed: cannot overwrite corrupt save.
        UUID target=restored.civic().states().iterator().next().community;
        String prefix="cv."+target+".";
        Path damaged=root.resolve("damaged.properties");Files.copy(save,damaged);
        corrupt(damaged,prefix+"food","999999");rejected(damaged,"reject out-of-range stock");
        yes(Files.exists(damaged),"failed load does not delete damaged save");
        Files.copy(save,damaged,StandardCopyOption.REPLACE_EXISTING);
        corrupt(damaged,prefix+"current","unknown");rejected(damaged,"reject unknown project");
        Files.copy(save,damaged,StandardCopyOption.REPLACE_EXISTING);
        corrupt(damaged,prefix+"completed","market,market");rejected(damaged,"reject duplicate projects");
        Files.copy(save,damaged,StandardCopyOption.REPLACE_EXISTING);
        corrupt(damaged,prefix+"assigned","bad-uuid");rejected(damaged,"reject invalid member UUID");
        Files.copy(save,damaged,StandardCopyOption.REPLACE_EXISTING);
        corrupt(damaged,prefix+"culture","unknown:culture");rejected(damaged,"reject incorrect cultural metadata");
        Files.copy(save,damaged,StandardCopyOption.REPLACE_EXISTING);
        corrupt(damaged,prefix+"lastCycle","-12");rejected(damaged,"reject negative timestamp");
        System.out.println("CivicDevelopmentTest: "+asserts+" assertions OK; 6 cultures, 18 projects, load/reload, corruption checks");
    }
}
