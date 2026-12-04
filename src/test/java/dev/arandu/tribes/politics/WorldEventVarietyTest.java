package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** 0.8.2 three unique daily outcomes per culture; persistence and no offline accrual. */
public final class WorldEventVarietyTest {
    static int checks;
    static void ok(boolean valid,String note){checks++;if(!valid)throw new AssertionError(note);}
    static UUID uid(){return UUID.randomUUID();}
    public static void main(String[] args)throws Exception{
        Path dir=Files.createTempDirectory("tribes082-events");Path file=dir.resolve("data.properties");
        var store=new CommunityStore(file);var ledger=store.ledger();
        Map<UUID,String> cultures=new LinkedHashMap<>();
        for(String culture:CultureCatalog.ids()){
            var captain=uid();var city=ledger.found(captain,List.of(uid(),uid()),culture,100,true);
            cultures.put(city.id,culture);
            ledger.civicAutoAssign(city.id,city.members,101);
            // First observation schedules, never grants an immediate event.
            ok(ledger.world().event(ledger,city.id,1000,true)==null,"event does not start immediately");
            Set<String> outcomes=new HashSet<>();
            for(int n=0;n<3;n++){
                long tick=26000+n*24000L;
                var event=ledger.world().event(ledger,city.id,tick,true);
                ok(event!=null && event.culture().equals(culture),"event fires in its own culture");
                ok(outcomes.add(event.event()),"three distinct outcomes");
                ok(event.quantity()<=6,"bounded virtual resource reward");
                ok(ledger.world().event(ledger,city.id,tick,true)==null,"no duplicate rewards");
            }
            ok(ledger.world().settlement(city.id).eventCount==3,"event count persistent in memory");
            ok(!ledger.world().settlement(city.id).lastEventKind.isBlank(),"last event kind recorded");
            ok(ledger.world().event(ledger,city.id,999999,false)==null,"unloaded community never backfills events");
        }
        store.save();
        var loaded=CommunityStore.read(file);
        for(var e:cultures.entrySet()){
            var state=loaded.world().settlement(e.getKey());
            ok(state!=null&&state.eventCount==3,"event history count survives restart");
            ok(state.lastEventKind.matches("[A-Z_]+"),"validated cultural event identifier");
            ok(loaded.world().event(loaded,e.getKey(),76000,true)==null,"cooldown persisted after reload");
        }
        Path older=dir.resolve("old.properties");Files.copy(file,older);
        Properties props=new Properties();try(var in=Files.newInputStream(older)){props.load(in);}
        props.stringPropertyNames().stream().filter(s->s.endsWith("eventCount")||s.endsWith("lastEventKind"))
            .toList().forEach(props::remove);
        try(var out=Files.newOutputStream(older)){props.store(out,"0.8.1 simulated");}
        var migrated=CommunityStore.read(older);
        ok(migrated.world().settlements().stream().allMatch(s->s.eventCount==0),"legacy 0.8.1 events default cleanly");
        var first=cultures.keySet().iterator().next();
        Path bad=dir.resolve("invalid.properties");Files.copy(file,bad);
        props.clear();try(var in=Files.newInputStream(bad)){props.load(in);}
        props.setProperty("wd."+first+".lastEventKind","INVALID;MODIFIED");
        try(var out=Files.newOutputStream(bad)){props.store(out,"bad world state");}
        boolean rejected=false;try{CommunityStore.read(bad);}catch(java.io.IOException expected){rejected=true;}
        ok(rejected,"reject corrupt event metadata without mutating original");
        ok(CommunityStore.read(file).world().settlements().size()==6,"original world remains readable");
        System.out.println("WorldEventVarietyTest: "+checks+" checks OK; 18 outcomes, six cultures, reload, corruption and offline caps");
    }
}
