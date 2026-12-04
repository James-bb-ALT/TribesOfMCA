package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;
import java.io.*;

/** Opt-in live participation and no double rewards across save/restart. */
public final class FestivalAttendanceTest {
    private static int n;
    static void ok(boolean v,String reason){n++;if(!v)throw new AssertionError(reason);}
    static UUID uid(){return UUID.randomUUID();}
    static void fails(Runnable r,String reason){boolean failed=false;try{r.run();}catch(IllegalArgumentException|IllegalStateException e){failed=true;}ok(failed,reason);}
    static boolean rejects(Path file){try{CommunityStore.read(file);return false;}catch(IOException e){return true;}}
    static void change(Path original,Path output,String property,String value)throws Exception{
        Files.copy(original,output,StandardCopyOption.REPLACE_EXISTING);
        Properties props=new Properties();try(var in=Files.newInputStream(output)){props.load(in);}
        props.setProperty(property,value);try(var out=Files.newOutputStream(output)){props.store(out,"corrupt");}
    }
    public static void main(String[] args)throws Exception{
        Path dir=Files.createTempDirectory("tribes095-festivals"),save=dir.resolve("state.properties");
        CommunityStore store=new CommunityStore(save);CommunityLedger ledger=store.ledger();
        var all=CultureCatalog.ids();int index=0;
        List<UUID> communities=new ArrayList<>();
        for(String culture:all){
            UUID captain=uid();var workers=new ArrayList<UUID>();for(int i=0;i<28;i++)workers.add(uid());
            var c=ledger.found(captain,workers,culture,100,true);communities.add(c.id);
            var s=ledger.world();
            fails(()->s.setFestivalEnabled(ledger,c.id,true,150),"no invisible gathering without opt-in venue");
            s.bindWarehouse(ledger,c.id,new WorldDynamics.Warehouse("minecraft:overworld",index*128,64,0),110);
            ok(!s.setFestivalEnabled(ledger,c.id,false,140),"festival disabled by default");
            ok(s.setFestivalEnabled(ledger,c.id,true,151),"operator opt-in enabled");
            ok(!s.setFestivalEnabled(ledger,c.id,true,152),"idempotent opt in");
            ok(ledger.civicAutoAssign(c.id,c.members,1000),"civic workforce must be active");
            ok(s.event(ledger,c.id,25000,true)!=null,"event triggers when active");
            ok(s.settlement(c.id).festivalStartedAt==25000 && s.settlement(c.id).festivalUntil==27400,"time bounded 2400 ticks");
            ok(!s.attendFestival(ledger,c.id,uid(),25001),"reject unknown visitor");
            ok(!s.attendFestival(ledger,c.id,workers.get(0),27400),"expired gathering gives no credit");
            int joined=0;
            for(UUID worker:workers){
                var m=ledger.member(worker);int before=m.morale;
                boolean did=s.attendFestival(ledger,c.id,worker,25020);
                if(did){joined++;ok(m.morale==Math.min(100,before+2),"credit only attended NPCs");}
                ok(!s.attendFestival(ledger,c.id,worker,25021),"each NPC credited at most once");
            }
            ok(joined==24,"per-event hard cap 24 participants");
            ok(s.settlement(c.id).festivalAttendees.size()==24,"exact attendance size");
            ok(s.setFestivalEnabled(ledger,c.id,false,25500),"OP emergency disable");
            ok(s.settlement(c.id).festivalUntil==0,"OFF ends active gathering");
            ok(!s.attendFestival(ledger,c.id,workers.get(26),25501),"OFF never awards");
            ok(s.setFestivalEnabled(ledger,c.id,true,25502),"OP re-enable");
            ok(!s.attendFestival(ledger,c.id,workers.get(26),25503),"no old session resurrected");
            ok(s.event(ledger,c.id,49001,true)!=null,"next active day opens new gathering");
            ok(s.settlement(c.id).festivalAttendees.isEmpty(),"next session clears old guest markers");
            ok(s.attendFestival(ledger,c.id,workers.get(26),49002),"next session admits eligible newcomer");
            index++;
        }
        for(var uuid:communities){
            var s=ledger.world().settlement(uuid);
            ok(s.festivalEnabled && s.festivalAttendees.size()==1,"one new attendee per community after reset");
        }
        store.save();var loaded=CommunityStore.read(save);
        for(var uuid:communities){
            var s=loaded.world().settlement(uuid);
            ok(s.festivalAttendees.size()==1 && s.festivalUntil==51401,"attendance/expiry persist");
            var guest=s.festivalAttendees.iterator().next();
            ok(!loaded.world().attendFestival(loaded,uuid,guest,49003),"no repeat after restart");
            var another=loaded.community(uuid).members.stream()
                .filter(x->!x.equals(guest) && loaded.member(x).role==CommunityLedger.Role.CREW)
                .findFirst().orElseThrow();
            ok(loaded.world().attendFestival(loaded,uuid,another,49003),
                "another participant may attend after reload");
        }
        Path legacy=dir.resolve("legacy.properties");Files.copy(save,legacy);
        Properties prop=new Properties();try(var in=Files.newInputStream(legacy)){prop.load(in);}
        prop.stringPropertyNames().stream().filter(x->x.endsWith("festivalEnabled")||x.endsWith("festivalStartedAt")||x.endsWith("festivalUntil")||x.endsWith("festivalAttendees"))
            .toList().forEach(prop::remove);
        try(var out=Files.newOutputStream(legacy)){prop.store(out,"094 legacy");}
        var old=CommunityStore.read(legacy);
        ok(old.world().settlements().stream().allMatch(s->!s.festivalEnabled&&s.festivalAttendees.isEmpty()),"0.9.4 loads with all events disabled");
        UUID first=communities.get(0),other=communities.get(1);var bad=dir.resolve("corrupt.properties");
        change(save,bad,"wd."+first+".festivalEnabled","perhaps");ok(rejects(bad),"invalid consent fails closed");
        change(save,bad,"wd."+first+".festivalAttendees",uid().toString());ok(rejects(bad),"nonmember attendee fails closed");
        change(save,bad,"wd."+first+".festivalAttendees",loaded.world().settlement(other).festivalAttendees.iterator().next().toString());
        ok(rejects(bad),"cross-community attendance rejected");
        change(save,bad,"wd."+first+".festivalUntil","-100");ok(rejects(bad),"negative expiry refused");
        ok(!rejects(save),"original save unharmed");
        for(int i=0;i<6;i++){
            ok(FestivalPolicy.mayAttend(true,true,false,false,true,true,9),"adult idle can join near venue");
            ok(!FestivalPolicy.mayAttend(true,true,false,false,true,true,100),"can't claim attendance from distance");
            ok(FestivalPolicy.mayApproach(true,true,false,false,true,true,100),"may approach within 12 blocks");
            ok(!FestivalPolicy.mayApproach(true,true,true,false,true,true,100),"combat AI overrides festival");
            ok(!FestivalPolicy.mayApproach(true,false,false,false,true,true,100),"native navigation overrides festival");
            ok(!FestivalPolicy.mayApproach(true,true,false,true,true,true,100),"player orders override festival");
            ok(!FestivalPolicy.mayAttend(true,true,false,false,true,false,9),"no venue chunkload");
            ok(!FestivalPolicy.mayApproach(true,true,false,false,false,true,100),"no dimension transfer");
        }
        System.out.println("FestivalAttendanceTest: "+n+" checks OK; 6 cultures, 24-person cap, OP kill switch, save/reload, legacy migration, AI coexistence");
    }
}
