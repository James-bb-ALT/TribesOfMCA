package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;
import java.io.*;

/** Pure Java 17 test: opt-in physical trade, crash safety and preapproved build locations. */
public final class AutonomousWorldTest {
    private static int tests;
    static void check(boolean value,String label){tests++;if(!value)throw new AssertionError(label);}
    static void fail(Runnable r,String label){boolean did=false;try{r.run();}catch(IllegalArgumentException|IllegalStateException expected){did=true;}check(did,label);}
    static UUID uid(){return UUID.randomUUID();}
    static boolean rejects(Path file){try{CommunityStore.read(file);return false;}catch(IOException e){return true;}}
    static void corrupt(Path original,Path copy,String key,String value)throws Exception{
        Files.copy(original,copy,StandardCopyOption.REPLACE_EXISTING);
        Properties p=new Properties();try(var in=Files.newInputStream(copy)){p.load(in);}
        if(value==null)p.remove(key);else p.setProperty(key,value);
        try(var out=Files.newOutputStream(copy)){p.store(out,"corrupted copy");}
    }
    public static void main(String[] args)throws Exception{
        Path folder=Files.createTempDirectory("tribes090-"),file=folder.resolve("ledger.properties");
        CommunityStore store=new CommunityStore(file);CommunityLedger ledger=store.ledger();
        var world=ledger.world();List<CommunityLedger.Community> cities=new ArrayList<>();
        int position=0;
        for(String culture:CultureCatalog.ids()){
            var city=ledger.villageCrew("minecraft:overworld;"+(position*160)+",70,0",culture,
                List.of(uid(),uid(),uid(),uid()),1000);
            cities.add(city);
            check(!city.playerCaptain&&city.captain!=null,"NPC captain is required");
            check(!world.canAutoBuild(ledger,city.id,CivicDevelopment.design(culture).projects().get(0).id()),"no automatic world placement by default");
            fail(()->world.setAutonomousTrade(ledger,city.id,true,1001),"cannot authorize physical trade before binding warehouse");
            var wh=new WorldDynamics.Warehouse("minecraft:overworld",position*160,70,10);
            world.bindWarehouse(ledger,city.id,wh,1002);
            check(!world.setAutonomousTrade(ledger,city.id,false,1003),"disabled by default");
            check(world.setAutonomousTrade(ledger,city.id,true,1004),"explicit per-culture enable");
            check(!world.setAutonomousTrade(ledger,city.id,true,1005),"idempotent repeated enable");
            check(world.setAutonomousTrade(ledger,city.id,false,1006),"explicit disable");
            position++;
        }
        check(cities.size()==6,"all cultures supported");
        var a=cities.get(0);var b=cities.get(1);
        check(!world.canAutonomousPhysicalTrade(ledger,a.id,b.id,20000),"both sides must opt in");
        world.setAutonomousTrade(ledger,a.id,true,10000);
        check(!world.canAutonomousPhysicalTrade(ledger,a.id,b.id,20000),"unilateral opt-in insufficient");
        world.setAutonomousTrade(ledger,b.id,true,10001);
        check(!world.canAutonomousPhysicalTrade(ledger,a.id,b.id,20000),"no trade before diplomatic trust");
        for(int i=0;i<7;i++)check(world.contact(ledger,a.id,b.id,22000+6000L*i),"verified contact increases NPC trust");
        check(ledger.existingRelation(a.id,b.id).trust>=35,"non-coerced NPC diplomacy threshold");
        check(world.canAutonomousPhysicalTrade(ledger,a.id,b.id,66000),"two parties consenting and NPC-led");
        check(world.canAutonomousPhysicalTrade(ledger,b.id,a.id,66000),"order-independent permission");
        world.reservePhysicalTrade(ledger,a.id,b.id,66000);
        check(!world.canAutonomousPhysicalTrade(ledger,a.id,b.id,66600),"PENDING blocks automatic retries");
        fail(()->world.setAutonomousTrade(ledger,a.id,true,67000),"pending inspected before changing authorization");
        check(world.setAutonomousTrade(ledger,a.id,false,67000),"emergency OFF always works during PENDING");
        check(!world.canAutonomousPhysicalTrade(ledger,a.id,b.id,67001),"emergency OFF blocks automatic barter");
        store.save();
        var loaded=CommunityStore.read(file);
        check(!loaded.world().settlement(a.id).autonomousTradeEnabled,"emergency OFF survives reload");
        check(loaded.world().settlement(b.id).autonomousTradeEnabled,"other consent survives reload");
        check(loaded.world().pair(a.id,b.id).pendingPhysical,"crash marker survives reload");
        check(!loaded.world().canAutonomousPhysicalTrade(loaded,a.id,b.id,700000),"PENDING persists even long after a crash");
        loaded.world().confirmPhysicalTrade(loaded,a.id,b.id,66601,"minecraft:wheat / minecraft:paper / 8");
        check(!loaded.world().canAutonomousPhysicalTrade(loaded,a.id,b.id,66602),"cooldown blocks post-confirmation replay");
        check(!loaded.world().canAutonomousPhysicalTrade(loaded,a.id,b.id,78601),"no implicit re-enable after confirmation");
        check(loaded.world().setAutonomousTrade(loaded,a.id,true,78602),"explicit re-enable after confirmation");
        check(loaded.world().canAutonomousPhysicalTrade(loaded,a.id,b.id,78602),"cooldown eventually expires");
        check(loaded.world().setAutonomousTrade(loaded,b.id,false,80000),"revocation after manual confirmation");
        check(!loaded.world().canAutonomousPhysicalTrade(loaded,a.id,b.id,90000),"revocation stops automated trade");
        // Approved buildings are not inferred from completed projects. 3 possible per culture.
        for(int i=0;i<6;i++){
            var city=cities.get(i);var projects=CivicDevelopment.design(city.culture).projects();
            for(int p=0;p<3;p++){
                var project=projects.get(p).id();
                var site=new WorldDynamics.BuildSite(project,"minecraft:overworld",2000+i*240+p*60,70,600);
                world.bindBuildSite(ledger,city.id,site,81000);
                check(world.settlement(city.id).buildSites.get(project).equals(site),"approved site persisted in domain");
                check(!world.canAutoBuild(ledger,city.id,project),"unfinished project cannot build itself");
                fail(()->world.bindBuildSite(ledger,city.id,site,81001),"same site cannot silently change");
            }
            check(world.settlement(city.id).buildSites.size()==3,"three culturally distinct sites available");
        }
        var lastCity=cities.get(5);
        var lastProject=CivicDevelopment.design(lastCity.culture).projects().get(2).id();
        var oldSite=world.settlement(lastCity.id).buildSites.get(lastProject);
        check(world.revokeBuildSite(ledger,lastCity.id,lastProject),"operator may revoke unused site");
        check(!world.settlement(lastCity.id).buildSites.containsKey(lastProject),"revocation removes approval");
        check(!world.revokeBuildSite(ledger,lastCity.id,lastProject),"repeat revocation is idempotent");
        world.bindBuildSite(ledger,lastCity.id,oldSite,82000);
        check(world.settlement(lastCity.id).buildSites.containsKey(lastProject),"site can be explicitly approved again");
        fail(()->new WorldDynamics.BuildSite("bad/project","minecraft:overworld",0,65,0),"reject invalid project id");
        fail(()->new WorldDynamics.BuildSite("hall","bad dimension",0,65,0),"reject invalid dimension");
        fail(()->new WorldDynamics.BuildSite("hall","minecraft:overworld",30000001,65,0),"reject world border overflow");
        fail(()->world.bindBuildSite(ledger,a.id,new WorldDynamics.BuildSite("invalid","minecraft:overworld",5000,70,0),82000),"culture-local project must exist");
        var project=CivicDevelopment.design(a.culture).projects().get(0).id();
        fail(()->world.bindBuildSite(ledger,b.id,new WorldDynamics.BuildSite(CivicDevelopment.design(b.culture).projects().get(0).id(),
            "minecraft:overworld",2001,70,600),82000),"nearby authorized build sites may not overlap");
        fail(()->world.reserveAutomaticBuild(ledger,a.id,project,82000),"requires a completed civic project");
        check(ledger.civicAutoAssign(a.id,a.members,82001),"automatic work assignment runs");
        long t=84000; boolean done=false;
        for(int n=0;n<240 && !done;n++,t+=1201){
            ledger.civicWork(a.id,a.members,t);
            done=ledger.civic().state(a.id).completed.contains(project);
        }
        check(done,"project completed by actual civic production");
        check(world.canAutoBuild(ledger,a.id,project),"completed project at registered site may build");
        var reservation=world.reserveAutomaticBuild(ledger,a.id,project,t);
        check(reservation.placement==WorldDynamics.Placement.PENDING,"auto building starts as crash-safe PENDING");
        check(!world.canAutoBuild(ledger,a.id,project),"no second reservation");
        fail(()->world.revokeBuildSite(ledger,a.id,project),"PENDING site cannot be revoked to erase crash evidence");
        final long retryTick=t+1;
        fail(()->world.reserveAutomaticBuild(ledger,a.id,project,retryTick),"no replay after reservation");
        store.save();
        var twice=CommunityStore.read(file);
        check(twice.world().settlement(a.id).builds.get(project).placement==WorldDynamics.Placement.PENDING,"auto building survives crash");
        check(!twice.world().canAutoBuild(twice,a.id,project),"still blocked after restart");
        twice.world().confirmBuild(twice,a.id,project,t+3);
        check(!twice.world().canAutoBuild(twice,a.id,project),"completed site never rescheduled");
        // Legacy 0.8.2 file has none of the 0.9 keys.
        var legacy=folder.resolve("legacy.properties");Files.copy(file,legacy);
        Properties old=new Properties();try(var in=Files.newInputStream(legacy)){old.load(in);}
        old.stringPropertyNames().stream().filter(k->k.endsWith("autonomousTradeEnabled")||k.endsWith("buildSites")||k.contains(".site."))
            .toList().forEach(old::remove);
        try(var out=Files.newOutputStream(legacy)){old.store(out,"legacy 082");}
        var v082=CommunityStore.read(legacy);
        check(v082.world().settlement(a.id).buildSites.isEmpty(),"legacy has no implicit sites");
        check(!v082.world().settlement(a.id).autonomousTradeEnabled,"legacy defaults to no auto-trade");
        // Malformed consent/site records cannot silently alter a live original.
        var bad=folder.resolve("corrupt.properties");
        corrupt(file,bad,"wd."+a.id+".autonomousTradeEnabled","yes");
        check(rejects(bad),"reject invalid autonomous consent");
        corrupt(file,bad,"wd."+a.id+".site."+project+".dimension","wrong dimension");
        check(rejects(bad),"reject malformed construction-site dimension");
        corrupt(file,bad,"wd."+a.id+".site."+project+".x","30000001");
        check(rejects(bad),"reject out-of-border site");
        corrupt(file,bad,"wd."+a.id+".buildSites",project+","+project);
        check(rejects(bad),"reject duplicate construction authorization");
        check(!rejects(file),"original ledger remains valid");
        System.out.println("AutonomousWorldTest: "+tests+" checks OK; all 6 cultures, bilateral opt-in, NPC consent, persistent crash markers, 18 approved sites, legacy save and fail-closed corruption");
    }
}
