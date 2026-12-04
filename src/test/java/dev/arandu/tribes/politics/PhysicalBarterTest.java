package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** No Forge dependencies: test the authorization, crash marker and quote logic. */
public final class PhysicalBarterTest {
    private static int assertions;
    static void ok(boolean condition,String message){assertions++;if(!condition)throw new AssertionError(message);}
    static void fails(Runnable action,String message){
        boolean failed=false;try{action.run();}catch(IllegalArgumentException | IllegalStateException expected){failed=true;}
        ok(failed,message);
    }
    static UUID uid(){return UUID.randomUUID();}
    static void corrupt(Path file,String property,String value)throws Exception {
        Properties p=new Properties();try(var in=Files.newInputStream(file)){p.load(in);}
        p.setProperty(property,value);try(var out=Files.newOutputStream(file)){p.store(out,"test");}
    }
    static boolean failsRead(Path p){try{CommunityStore.read(p);return false;}catch(java.io.IOException expected){return true;}}
    public static void main(String[] args)throws Exception{
        ok(PhysicalBarter.quote(Map.of("minecraft:wheat",20),Map.of("minecraft:cobblestone",20))!=null,"physical quote");
        var quote=PhysicalBarter.quote(Map.of("minecraft:wheat",20),Map.of("minecraft:cobblestone",20));
        ok(quote.firstGood().equals("minecraft:wheat")&&quote.secondGood().equals("minecraft:cobblestone"),"direction preserved");
        ok(quote.quantity()==8,"8 item denomination");
        ok(quote.receipt().length()<128,"bounded receipt");
        ok(PhysicalBarter.quote(Map.of("minecraft:wheat",7),Map.of("minecraft:cobblestone",40))==null,"no inventory minting understock");
        ok(PhysicalBarter.quote(Map.of("minecraft:wheat",20),Map.of("minecraft:wheat",20))==null,"no self commodity");
        ok(PhysicalBarter.quote(Map.of("minecraft:wheat",20),Map.of("minecraft:wheat",15,"minecraft:paper",20))==null,"no surplus");
        ok(PhysicalBarter.quote(Map.of("minecraft:wheat",30,"minecraft:paper",40),Map.of("minecraft:cobblestone",20))!=null,"multiple goods");
        ok(PhysicalBarter.quote(Map.of("minecraft:diamond",200),Map.of("minecraft:cobblestone",100))==null,"no arbitrary valuable goods");
        ok(PhysicalBarter.quote(null,Map.of())==null,"null is no trade");
        fails(()->PhysicalBarter.quote(Map.of("minecraft:wheat",-1),Map.of("minecraft:paper",40)),"invalid inventory size rejected");
        fails(()->new PhysicalBarter.Quote("minecraft:diamond","minecraft:paper",8),"unknown item rejected");
        fails(()->new PhysicalBarter.Quote("minecraft:wheat","minecraft:wheat",8),"same item rejected");
        fails(()->new PhysicalBarter.Quote("minecraft:wheat","minecraft:paper",9),"invalid amount rejected");
        Path folder=Files.createTempDirectory("tribes082-");Path file=folder.resolve("world.properties");
        var store=new CommunityStore(file);var l=store.ledger();
        List<CommunityLedger.Community> cities=new ArrayList<>();List<UUID> leaders=new ArrayList<>();
        for(var culture:CultureCatalog.ids()){
            var leader=uid();leaders.add(leader);
            cities.add(l.found(leader,List.of(uid(),uid()),culture,10,true));
        }
        var first=cities.get(0);var second=cities.get(1);
        var wa=new WorldDynamics.Warehouse("minecraft:overworld",10,64,20);
        var wb=new WorldDynamics.Warehouse("minecraft:overworld",30,64,20);
        fails(()->new WorldDynamics.Warehouse("bad dim",0,64,0),"reject malformed dimension");
        fails(()->new WorldDynamics.Warehouse("minecraft:overworld",0,900,0),"reject impossible height");
        fails(()->new WorldDynamics.Warehouse("minecraft:overworld",30000001,64,0),"reject impossible coordinate");
        l.world().bindWarehouse(l,first.id,wa,101);
        l.world().bindWarehouse(l,second.id,wb,101);
        ok(l.world().settlement(first.id).warehouse.equals(wa),"warehouse is bound");
        fails(()->l.world().bindWarehouse(l,cities.get(2).id,wa,102),"cannot share physical storage");
        ok(!l.world().canPhysicalTrade(l,first.id,second.id,103),"trade requires diplomacy");
        l.offerCulturalExchange(leaders.get(0),second.id,150);
        ok(!l.world().canPhysicalTrade(l,first.id,second.id,151),"single proposal is not consent");
        l.acceptCulturalExchange(leaders.get(1),first.id,152);
        ok(l.world().canPhysicalTrade(l,first.id,second.id,200),"bilateral trust authorizes physical trade");
        l.world().reservePhysicalTrade(l,first.id,second.id,200);
        ok(l.world().pair(first.id,second.id).pendingPhysical,"PENDING in memory before any item mutation");
        ok(!l.world().canPhysicalTrade(l,first.id,second.id,202),"pending blocks duplication");
        fails(()->l.world().reservePhysicalTrade(l,first.id,second.id,202),"no second reservation");
        store.save();
        CommunityLedger l2=new CommunityStore(file).ledger();
        ok(l2.world().pair(first.id,second.id).pendingPhysical,"PENDING survives crash/reload");
        ok(!l2.world().canPhysicalTrade(l2,first.id,second.id,30000),"even long time does not reset pending");
        fails(()->l2.world().bindWarehouse(l2,first.id,new WorldDynamics.Warehouse("minecraft:overworld",11,64,20),30000),
            "pending transaction prevents warehouse rebind");
        final CommunityLedger again=l2;
        fails(()->again.world().confirmPhysicalTrade(again,first.id,cities.get(2).id,30000,"none"),"cannot confirm nonexistent transaction");
        again.world().confirmPhysicalTrade(again,first.id,second.id,30001,"minecraft:wheat / minecraft:paper / 8");
        ok(!again.world().pair(first.id,second.id).pendingPhysical,"confirmed flag cleared");
        ok(!again.world().canPhysicalTrade(again,first.id,second.id,30002),"cooldown after successful trade");
        ok(again.world().canPhysicalTrade(again,first.id,second.id,42001),"cooldown anchored at confirmation tick");
        fails(()->again.world().confirmPhysicalTrade(again,first.id,second.id,30003,"receipt"),"cannot confirm twice");
        Path after=folder.resolve("after.properties");
        // Persist through an owned store, not through a detached deserialized ledger.
        var liveStore=new CommunityStore(file);var live=liveStore.ledger();
        live.world().confirmPhysicalTrade(live,first.id,second.id,303,"minecraft:wheat / minecraft:paper / 8");
        liveStore.save();
        ok(!live.world().pair(first.id,second.id).pendingPhysical,"freshly loaded pending can be settled");
        ok(!CommunityStore.read(file).world().pair(first.id,second.id).pendingPhysical,
           "confirmed transaction persists atomically with political ledger");
        // Verify backward compatibility using an 0.8.1-style save.
        Path legacy=folder.resolve("legacy.properties");Files.copy(file,legacy);
        Properties lp=new Properties();try(var in=Files.newInputStream(legacy)){lp.load(in);}
        lp.stringPropertyNames().stream().filter(k->k.contains("warehouse.")||k.endsWith("lastPhysicalTradeAt")||k.endsWith("pendingPhysical"))
            .toList().forEach(lp::remove);
        try(var out=Files.newOutputStream(legacy)){lp.store(out,"081 simulated");}
        var old=CommunityStore.read(legacy);
        ok(old.world().pair(first.id,second.id).lastPhysicalTradeAt==0,"0.8.1 does not have physical timer");
        ok(!old.world().pair(first.id,second.id).pendingPhysical,"0.8.1 loads no pending");
        ok(old.world().settlement(first.id).warehouse==null,"0.8.1 loads no warehouse");
        Path corrupt=folder.resolve("corrupt.properties");
        Files.copy(file,corrupt);
        corrupt(corrupt,"wp."+l2.world().pair(first.id,second.id).id+".pendingPhysical","almost");
        ok(failsRead(corrupt),"invalid pending boolean refused");
        Files.copy(file,corrupt,StandardCopyOption.REPLACE_EXISTING);
        corrupt(corrupt,"wd."+first.id+".warehouse.x","99999999999");
        ok(failsRead(corrupt),"bad warehouse x refused");
        Files.copy(file,corrupt,StandardCopyOption.REPLACE_EXISTING);
        corrupt(corrupt,"wd."+second.id+".warehouse.x",Integer.toString(wa.x()));
        corrupt(corrupt,"wd."+second.id+".warehouse.y",Integer.toString(wa.y()));
        corrupt(corrupt,"wd."+second.id+".warehouse.z",Integer.toString(wa.z()));
        ok(failsRead(corrupt),"shared warehouse refused on reload");
        Files.copy(file,corrupt,StandardCopyOption.REPLACE_EXISTING);
        Properties orphan=new Properties();try(var in=Files.newInputStream(corrupt)){orphan.load(in);}
        orphan.remove("wd."+first.id+".warehouse.dimension");
        try(var out=Files.newOutputStream(corrupt)){orphan.store(out,"orphan warehouse");}
        ok(failsRead(corrupt),"orphan warehouse coordinates rejected");
        ok(!failsRead(file),"original saved file preserved after faults");
        System.out.println("PhysicalBarterTest: "+assertions+" checks OK; six cultures, real-item quote, warehouses, pending crash marker, consent, legacy migration, corrupted save");
    }
}
