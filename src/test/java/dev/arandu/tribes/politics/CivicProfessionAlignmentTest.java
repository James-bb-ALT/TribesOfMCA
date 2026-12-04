package dev.arandu.tribes.politics;

import java.util.*;
/** Six-culture native profession alignment without modifying Townstead. */
public final class CivicProfessionAlignmentTest {
    static int checks;
    static void ok(boolean b,String what){checks++;if(!b)throw new AssertionError(what);}
    static UUID uid(){return UUID.randomUUID();}
    static TownsteadWorkerBridge.Snapshot snap(String profession,String activity,boolean gated){
        return new TownsteadWorkerBridge.Snapshot(!gated,true,false,profession,"",activity,true,gated);
    }
    public static void main(String[] args){
        var professions=Map.of("minecraft:farmer",CivicDevelopment.Resource.FOOD,
            "townstead:woodworker",CivicDevelopment.Resource.MATERIALS,
            "minecraft:cartographer",CivicDevelopment.Resource.KNOWLEDGE,
            "townstead:weaver",CivicDevelopment.Resource.MATERIALS,
            "minecraft:butcher",CivicDevelopment.Resource.FOOD,
            "minecraft:librarian",CivicDevelopment.Resource.KNOWLEDGE);
        for(var entry:professions.entrySet())ok(CivicProfessionAlignment.specialty(entry.getKey()).orElseThrow()==entry.getValue(),"exact native profession mapping");
        ok(CivicProfessionAlignment.specialty("townstead:unknown").isEmpty(),"unknown profession remains unassigned");
        ok(CivicProfessionAlignment.specialty("carpenter_malicious/foo").isEmpty(),"malformed input cannot match");
        ok(CivicProfessionAlignment.specialty(null).isEmpty(),"null source fails closed");
        for(String activity:List.of("sleep","minecraft:sleep","REST","eating","leisure","socialize")){
            ok(TownsteadWorkerBridge.explicitlyOffDuty(activity),"off duty: "+activity);
            ok(!snap("minecraft:farmer",activity,false).civicWorkAllowed(),"no civic work off duty");
            ok(!snap("minecraft:farmer",activity,false).visitWorksiteAllowed(),"no navigation off duty");
        }
        for(String activity:List.of("work","working","","minecraft:work","trade"))
            ok(snap("minecraft:farmer",activity,false).civicWorkAllowed(),"native duty allowed: "+activity);
        ok(!snap("minecraft:farmer","work",true).visitWorksiteAllowed(),"gated needs blocks navigation");
        for(String culture:CultureCatalog.ids()){
            CommunityLedger ledger=new CommunityLedger();
            UUID captain=uid(),farmer=uid(),maker=uid(),scholar=uid(),unknown=uid();
            var community=ledger.found(captain,List.of(farmer,maker,scholar,unknown),culture,100,false);
            var states=Map.of(farmer,snap("minecraft:farmer","work",false),
                maker,snap("townstead:woodworker","work",false),
                scholar,snap("minecraft:librarian","work",false),
                unknown,snap("townstead:unknown","work",false));
            var preferences=CivicProfessionAlignment.preferences(states);
            ok(preferences.size()==3,"known professions read only");
            ok(ledger.civicAutoAssign(community.id,List.of(farmer,maker,scholar,unknown),preferences,110),"autohiring initial");
            var jobs=ledger.civic().snapshot(community.id).jobs();
            ok(jobs.size()==4,"all four adults assigned");
            for(var e:preferences.entrySet()){
                var job=CivicDevelopment.design(culture).job(jobs.get(e.getKey()));
                ok(job.resource()==e.getValue(),"mapped specialized role without overwriting Townstead");
            }
            ok(CivicDevelopment.design(culture).job(jobs.get(unknown))!=null,"unknown profession uses round robin");
            ok(!ledger.civicAutoAssign(community.id,List.of(farmer,maker,scholar,unknown),Map.of(farmer,CivicDevelopment.Resource.KNOWLEDGE),120),"reassignment never overwrites existing civic job");
            ok(jobs.equals(ledger.civic().snapshot(community.id).jobs()),"civic job persisted in unchanged state");
            ok(CivicDevelopment.design(culture).jobs().size()==3,"three unique civic specializations per culture");
        }
        var idle=TownsteadWorkerBridge.Snapshot.unknown();
        ok(idle.civicWorkAllowed(),"missing optional mod preserves vanilla behavior");
        ok(CivicProfessionAlignment.preferences(Map.of(uid(),idle)).isEmpty(),"missing native data cannot invent profession");
        System.out.println("CivicProfessionAlignmentTest: "+checks+" assertions OK; 6 cultures, native jobs, rest/needs gate, non-destructive fallback");
    }
}
