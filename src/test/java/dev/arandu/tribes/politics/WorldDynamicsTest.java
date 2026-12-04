package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;
import java.io.*;

/** 0.8.0 economy, consent, six-culture events, save, rollback and build phases. */
public final class WorldDynamicsTest {
    static int checks;
    static void ok(boolean check,String msg){checks++;if(!check)throw new AssertionError(msg);}
    static void reject(Runnable action,String msg){
        boolean failed=false;try{action.run();}catch(IllegalArgumentException|IllegalStateException expected){failed=true;}
        ok(failed,msg);
    }
    static UUID uid(){return UUID.randomUUID();}
    static void corrupt(Path file,String key,String value)throws IOException {
        Properties p=new Properties();try(var in=Files.newInputStream(file)){p.load(in);}
        p.setProperty(key,value);try(var out=Files.newOutputStream(file)){p.store(out,"corrupt test");}
    }
    public static void main(String[] args)throws Exception {
        Path folder=Files.createTempDirectory("tribes080-");
        Path file=folder.resolve("data/tribesofmca_politics_v1.properties");
        CommunityStore store=new CommunityStore(file);
        CommunityLedger ledger=store.ledger();
        List<CommunityLedger.Community> cities=new ArrayList<>();
        List<UUID> leaders=new ArrayList<>();
        int i=0;
        for(String culture:CultureCatalog.ids()){
            UUID leader=uid();leaders.add(leader);
            CommunityLedger.Community c=ledger.found(leader,List.of(uid(),uid(),uid()),culture,100+i*5,false);
            cities.add(c);
            ok(CivicDevelopment.design(culture).projects().size()==3,"0.8 keeps three projects");
            ok(ledger.civicAutoAssign(c.id,c.members,300),"0.7 auto assigns preserved");
            ok(ledger.world().event(ledger,c.id,500,true)==null,"first loaded observation schedules event");
            ok(ledger.world().event(ledger,c.id,510,true)==null,"no early event");
            var festival=ledger.world().event(ledger,c.id,24500,true);
            ok(festival!=null&&festival.quantity()>0&&festival.culture().equals(culture),"culture event credited");
            ok(ledger.world().event(ledger,c.id,24500,true)==null,"no double event same tick");
            ok(ledger.world().event(ledger,c.id,55000,false)==null,"offline event gives nothing");
            ok(ledger.world().settlement(c.id).lastEventAt==24500,"no offline catch-up");
            i++;
        }
        ok(ledger.world().settlements().size()==6,"all six cultures have distinct event state");
        UUID a=cities.get(0).id,b=cities.get(1).id;
        var stockA=ledger.civic().state(a);var stockB=ledger.civic().state(b);
        CivicDevelopment.credit(stockA,CivicDevelopment.Resource.FOOD,32);
        CivicDevelopment.credit(stockB,CivicDevelopment.Resource.MATERIALS,32);
        ok(ledger.world().trade(ledger,a,b,56000)==null,"no trade without diplomatic consent");
        ledger.offerCulturalExchange(leaders.get(0),b,56001);
        ok(ledger.world().trade(ledger,a,b,56001)==null,"offer is not yet consent");
        ledger.acceptCulturalExchange(leaders.get(1),a,56002);
        int foodA=stockA.food,foodB=stockB.food,matA=stockA.materials,matB=stockB.materials;
        var receipt=ledger.world().trade(ledger,a,b,56003);
        ok(receipt!=null&&receipt.quantity()==8,"real bilateral trade happened");
        ok(stockA.food+stockB.food==foodA+foodB,"trade does not create food");
        ok(stockA.materials+stockB.materials==matA+matB,"trade does not create material");
        ok(stockA.food==foodA-8&&stockB.food==foodB+8,"export received by target");
        ok(stockB.materials==matB-8&&stockA.materials==matA+8,"return export received");
        ok(ledger.world().trade(ledger,a,b,56003)==null,"same-tick replay blocked");
        ok(ledger.world().trade(ledger,a,b,57000)==null,"12k cooldown works");
        ok(ledger.world().trade(ledger,a,b,68003)==null,"no artificial trade without meaningful surplus");
        reject(()->CivicDevelopment.move(stockA,stockA,CivicDevelopment.Resource.FOOD,2),"no self transfer");
        // NPC-only proximity contact. Forge adapter verifies same dimension/radius/adult.
        var npc1=ledger.villageCrew("minecraft:overworld;0,80,0","tribesofmca:maya",List.of(uid(),uid(),uid()),70000);
        var npc2=ledger.villageCrew("minecraft:overworld;40,80,0","tribesofmca:hausa",List.of(uid(),uid(),uid()),70000);
        ok(ledger.world().contact(ledger,npc1.id,npc2.id,70000),"NPC council initiated cultural contact");
        ok(!ledger.world().contact(ledger,npc1.id,npc2.id,70001),"contact not duplicated");
        ok(!ledger.world().contact(ledger,a,npc1.id,70000),"player captain cannot be autonomously represented");
        for(int iteration=1;iteration<7;iteration++)
            ok(ledger.world().contact(ledger,npc1.id,npc2.id,70000+iteration*6000L),"new encounter increases trust");
        ok(ledger.existingRelation(npc1.id,npc2.id).trust==35,"bounded neutral contact trust");
        ok(!ledger.world().contact(ledger,npc1.id,npc2.id,113000),"contact cap prevents spam");
        // Completed project needed to reserve a blueprint; no free structures.
        var city=cities.get(2);
        var project=CivicDevelopment.design(city.culture).projects().get(0).id();
        reject(()->ledger.world().reserveBuild(ledger,leaders.get(2),project,"minecraft:overworld",0,64,0,120000),"uncompleted project cannot build");
        long t=121000;boolean done=false;
        for(int iteration=0;iteration<200;iteration++,t+=1201){
            if(ledger.civicWork(city.id,city.members,t)!=null && ledger.civic().state(city.id).completed.contains(project)){done=true;break;}
        }
        ok(done,"civic project becomes eligible for physical realization");
        final long buildTick=t;
        var build=ledger.world().reserveBuild(ledger,leaders.get(2),project,"minecraft:overworld",12,65,32,t+1);
        ok(build.placement==WorldDynamics.Placement.PENDING,"crash-safe pending reservation");
        reject(()->ledger.world().reserveBuild(ledger,leaders.get(2),project,"minecraft:overworld",12,65,32,buildTick+2),"no double placement");
        store.save();
        CommunityLedger reloaded=new CommunityStore(file).ledger();
        ok(reloaded.world().settlement(city.id).builds.get(project).placement==WorldDynamics.Placement.PENDING,"pending persists across reboot");
        ok(reloaded.world().settlement(city.id).builds.get(project).x==12,"placement coordinates persist");
        reject(()->reloaded.world().reserveBuild(reloaded,leaders.get(2),project,"minecraft:overworld",12,65,32,buildTick+3),"reboot cannot duplicate build");
        reloaded.world().confirmBuild(reloaded,city.id,project,t+3);
        store=new CommunityStore(file); // Separate store still unchanged until reloaded ledger is saved externally.
        ok(reloaded.world().settlement(city.id).builds.get(project).placement==WorldDynamics.Placement.PLACED,"completion changes state in memory");
        reject(()->reloaded.world().confirmBuild(reloaded,city.id,project,buildTick+4),"build cannot be confirmed twice");
        ok(reloaded.world().pairs().size()>=2,"contact and trade persisted");
        ok(reloaded.world().pair(a,b).lastTradeAt==56003,"trade cooldown persists");
        ok(reloaded.world().pair(npc1.id,npc2.id).lastContactAt==106000,"contact cooldown persists");
        // Fault injection on copied save must fail closed; original stays readable.
        Path corrupted=folder.resolve("corrupt.properties");Files.copy(file,corrupted);
        var firstPair=reloaded.world().pairs().iterator().next();
        corrupt(corrupted,"wp."+firstPair.id+".lastTradeAt","-20");
        boolean rejected=false;try{CommunityStore.read(corrupted);}catch(IOException expected){rejected=true;}
        ok(rejected,"negative world tick rejected");
        ok(CommunityStore.read(file).world().pairs().size()>=2,"original remains readable after fault");
        // Legacy 0.7.0 political+civic file: no wd* keys; should not change culture
        // assignments, projects or relationships on load.
        Path old=folder.resolve("old070.properties");Files.copy(file,old);
        Properties oldProps=new Properties();
        try(var in=Files.newInputStream(old)){oldProps.load(in);}
        oldProps.stringPropertyNames().stream().filter(key->key.startsWith("wd.")||
            key.startsWith("wp.")||key.equals("wdSettlements")||key.equals("wdPairs"))
            .toList().forEach(oldProps::remove);
        try(var out=Files.newOutputStream(old)){oldProps.store(out,"070 simulated");}
        var migrated=CommunityStore.read(old);
        ok(migrated.world().settlements().isEmpty()&&migrated.world().pairs().isEmpty(),
            "0.7 save without world section is backward compatible");
        ok(migrated.civic().states().size()==ledger.civic().states().size(),
            "0.7 civic professions survive migration");
        // Fail-closed corruption of optional 0.8 fields.
        var firstSettlement=reloaded.world().settlements().stream()
            .filter(entry->!entry.builds.isEmpty()).findFirst().orElseThrow();
        Files.copy(file,corrupted,StandardCopyOption.REPLACE_EXISTING);
        corrupt(corrupted,"wd."+firstSettlement.community+".build."+project+".dimension","evil;dimension");
        rejected=false;try{CommunityStore.read(corrupted);}catch(IOException expected){rejected=true;}
        ok(rejected,"reject malformed dimension on old build");
        Files.copy(file,corrupted,StandardCopyOption.REPLACE_EXISTING);
        var corruptProps=new Properties();try(var in=Files.newInputStream(corrupted)){corruptProps.load(in);}
        String wp=corruptProps.getProperty("wdPairs");
        corruptProps.setProperty("wdPairs",wp+","+wp.split(",")[0]);
        try(var out=Files.newOutputStream(corrupted)){corruptProps.store(out,"duplicated pair");}
        rejected=false;try{CommunityStore.read(corrupted);}catch(IOException expected){rejected=true;}
        ok(rejected,"duplicate trade pairs rejected");
        ok(CommunityStore.read(file).world().settlements().size()==6,
            "original remains intact after corruption checks");
        System.out.println("WorldDynamicsTest: "+checks+" checks OK; 6 cultures, trade conservation, NPC contact, event scheduling, build reservation/reload, malformed save");
    }
}
