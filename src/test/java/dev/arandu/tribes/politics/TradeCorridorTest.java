package dev.arandu.tribes.politics;

import java.util.*;
import java.nio.file.*;
import java.io.*;

public final class TradeCorridorTest {
    private static int checks;
    static void ok(boolean value,String label){checks++;if(!value)throw new AssertionError(label);}
    static void reject(Runnable r,String label){boolean failed=false;try{r.run();}catch(IllegalArgumentException|IllegalStateException expected){failed=true;}ok(failed,label);}
    static UUID uid(){return UUID.randomUUID();}
    static boolean invalid(Path f){try{CommunityStore.read(f);return false;}catch(IOException e){return true;}}
    static void corrupt(Path f,Path dest,String key,String value)throws Exception{
        Files.copy(f,dest,StandardCopyOption.REPLACE_EXISTING);
        Properties p=new Properties();try(var in=Files.newInputStream(dest)){p.load(in);}
        p.setProperty(key,value);try(var out=Files.newOutputStream(dest)){p.store(out,"broken");}
    }
    public static void main(String[] args)throws Exception{
        var w1=new WorldDynamics.Warehouse("minecraft:overworld",0,70,0);
        var w2=new WorldDynamics.Warehouse("minecraft:overworld",96,70,0);
        var corridor=new TradeCorridor.Route(w1,w2);
        ok(corridor.stops.size()>2,"route has actual intermediate checkpoints");
        ok(corridor.stops.get(0).x()==0&&corridor.stops.get(corridor.stops.size()-1).x()==96,"endpoints exact");
        for(int i=1;i<corridor.stops.size();i++)ok(corridor.stops.get(i).x()-corridor.stops.get(i-1).x()<=16,"bounded segments");
        reject(()->new TradeCorridor.Route(w1,new WorldDynamics.Warehouse("minecraft:overworld",160,70,0)),"distance hard cap");
        reject(()->new TradeCorridor.Route(w1,new WorldDynamics.Warehouse("minecraft:the_nether",96,70,0)),"no cross dimension");
        reject(()->new TradeCorridor.Route(w1,new WorldDynamics.Warehouse("minecraft:overworld",80,100,0)),"no big elevation jump");
        UUID npc=uid(),other=uid();
        ok(!corridor.advance(npc,"minecraft:overworld",70,70,0,200),"cannot teleport starting NPC");
        ok(corridor.advance(npc,"minecraft:overworld",0,70,0,200),"start near real source barrel");
        ok(!corridor.advance(other,"minecraft:overworld",16,70,0,210),"different courier cannot progress route");
        ok(!corridor.advance(npc,"minecraft:the_nether",16,70,0,220),"cannot advance across dimensions");
        for(int i=1;i<corridor.stops.size();i++){
            var stop=corridor.stops.get(i);
            ok(corridor.advance(npc,"minecraft:overworld",stop.x(),stop.y(),stop.z(),250+i),"physical visit progress");
        }
        ok(corridor.ready(),"route completed only after final checkpoint");
        ok(corridor.courierAtDestination(npc,"minecraft:overworld",96,70,0),"same courier must finish");
        ok(!corridor.courierAtDestination(other,"minecraft:overworld",96,70,0),"cannot substitute courier");
        corridor.reset();ok(!corridor.ready()&&corridor.nextStop==0&&corridor.courier==null,"route resets after trade");
        Path dir=Files.createTempDirectory("tribes094-corridor"),file=dir.resolve("store.properties");
        var store=new CommunityStore(file);var l=store.ledger();var w=l.world();
        var first=l.villageCrew("minecraft:overworld;0,70,0","tribesofmca:nordic",List.of(npc,uid(),uid()),1000);
        UUID secondCourier=uid();
        var second=l.villageCrew("minecraft:overworld;96,70,0","tribesofmca:hausa",List.of(secondCourier,uid(),uid()),1000);
        w.bindWarehouse(l,first.id,w1,1100);w.bindWarehouse(l,second.id,w2,1100);
        reject(()->w.bindCorridor(l,first.id,second.id,1200),"no corridor without independent consent");
        w.setAutonomousTrade(l,first.id,true,1201);w.setAutonomousTrade(l,second.id,true,1202);
        reject(()->w.bindCorridor(l,first.id,second.id,1203),"diplomatic trust required");
        for(int i=0;i<7;i++)ok(w.contact(l,first.id,second.id,2000+i*6000L),"authenticated contact");
        ok(w.bindCorridor(l,first.id,second.id,50000),"approved two-sided physical route");
        ok(!w.bindCorridor(l,first.id,second.id,50001),"duplicate corridor is idempotent");
        var pair=w.pair(first.id,second.id);var route=pair.corridor;
        UUID trueCourier=l.community(pair.first).members.iterator().next();
        ok(!w.advanceCorridor(l,first.id,second.id,other,"minecraft:overworld",0,70,0,50002),"only actual member can travel");
        var start=route.origin;
        ok(w.advanceCorridor(l,first.id,second.id,trueCourier,start.dimension(),start.x(),start.y(),start.z(),50002),"actual member starts");
        store.save();var restarted=CommunityStore.read(file);var restoredRoute=restarted.world().pair(first.id,second.id).corridor;
        ok(restoredRoute!=null&&restoredRoute.courier.equals(trueCourier)&&restoredRoute.nextStop==1,"save remembers exact courier and step");
        for(int step=1;step<restoredRoute.stops.size();step++){
            var next=restoredRoute.next();
            ok(restarted.world().advanceCorridor(restarted,first.id,second.id,trueCourier,
                restoredRoute.origin.dimension(),next.x(),next.y(),next.z(),51000+step),"resumed loaded corridor advances");
        }
        ok(restoredRoute.ready(),"restarted route finishes");
        restarted.world().reservePhysicalTrade(restarted,first.id,second.id,60000);
        ok(!restarted.world().canAutonomousPhysicalTrade(restarted,first.id,second.id,200000),"existing PENDING still blocks items");
        reject(()->restarted.world().cancelCorridor(restarted,first.id,second.id),"cannot delete pending route evidence");
        restarted.world().confirmPhysicalTrade(restarted,first.id,second.id,60001,"minecraft:wheat / minecraft:paper / 8");
        ok(!restoredRoute.ready()&&restoredRoute.courier==null,"route cleared after confirmed barter");
        ok(restarted.world().cancelCorridor(restarted,first.id,second.id),"operator may revoke safe route");
        // Legacy 0.9.3 data did not contain corridor keys.
        Path old=dir.resolve("old.properties");Files.copy(file,old);
        var oldData=new Properties();try(var in=Files.newInputStream(old)){oldData.load(in);}
        oldData.stringPropertyNames().stream().filter(k->k.endsWith("corridor")||k.endsWith("corridorCourier")||
            k.endsWith("corridorStep")||k.endsWith("corridorStartedAt")).toList().forEach(oldData::remove);
        try(var out=Files.newOutputStream(old)){oldData.store(out,"old 093");}
        ok(CommunityStore.read(old).world().pair(first.id,second.id).corridor==null,"legacy save defaults OFF");
        Path bad=dir.resolve("bad.properties");
        corrupt(file,bad,"wp."+pair.id+".corridor","no");ok(invalid(bad),"invalid route flag rejected");
        corrupt(file,bad,"wp."+pair.id+".corridorStep","88");ok(invalid(bad),"orphan progress rejected");
        corrupt(file,bad,"wp."+pair.id+".corridorCourier","bad-uuid");ok(invalid(bad),"malformed courier rejected");
        ok(!invalid(file),"unaltered original save remains valid");
        System.out.println("TradeCorridorTest: "+checks+" checks OK; true physical checkpoints, NPC identity, six-community compatibility, reload and anti-duplication");
    }
}
