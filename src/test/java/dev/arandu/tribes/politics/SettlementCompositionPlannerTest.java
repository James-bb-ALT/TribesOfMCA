package dev.arandu.tribes.politics;
import java.util.*;
import static dev.arandu.tribes.politics.SettlementCompositionPlanner.*;
public final class SettlementCompositionPlannerTest {
 static void check(boolean ok,String error){if(!ok)throw new AssertionError(error);}
 static Rule rule(String id,int min,int max,int capacity,int area,double chance,int weight,boolean housing,Set<String> dependencies){return new Rule(id,min,max,0,capacity,area,chance,weight,housing,Set.of(),dependencies);}
 record Candidate(String id,int slot) {}
 public static void main(String[] args){
  var rules=List.of(rule("small",0,12,1,5,1,3,true,Set.of()),rule("medium",0,10,2,8,1,3,true,Set.of()),rule("large",0,6,4,15,1,2,true,Set.of()),rule("kitchen",0,3,0,4,.5,1,false,Set.of()),rule("mill",0,2,0,5,.7,1,false,Set.of("kitchen")));
  Set<Map<String,Integer>> diversity=new HashSet<>();boolean zero=false,multiple=false;
  for(int seed=0;seed<1000;seed++){
   var p=plan(seed,12,1,200,"agricultural",rules);check(p.feasible()&&p.capacity()>=13&&p.area()<=200,"capacity and budget");
   check(p.counts().getOrDefault("small",0)+p.counts().getOrDefault("medium",0)+p.counts().getOrDefault("large",0)>=2,"minimum two homes");
   check(p.equals(plan(seed,12,1,200,"agricultural",rules)),"determinism");
   if(p.counts().getOrDefault("mill",0)>0)check(p.counts().getOrDefault("kitchen",0)>0,"dependency");
   int kitchens=p.counts().getOrDefault("kitchen",0);zero|=kitchens==0;multiple|=kitchens>1;diversity.add(p.counts());
  }
  check(zero&&multiple&&diversity.size()>20,"bounded optional count and diversity");
  check(!plan(1,100,0,2,"small",rules).feasible(),"impossible capacity reported");
  for(String culture:List.of("guarani","haudenosaunee","hausa","maya","nordic","pirates")){
   for(int seed=0;seed<100;seed++){
    var result=SettlementCompositionCatalog.planForSettlement(culture,seed,seed*13,-seed*7);
    check(result.plan().feasible(),"catalog plan feasible: "+culture+" seed="+seed);
    var counts=result.plan().counts();
    int homes=SettlementCompositionCatalog.rulesFor(culture).stream().filter(Rule::housing)
        .mapToInt(r->counts.getOrDefault(r.id(),0)).sum();
    check(homes>=2,"catalog minimum homes: "+culture+" seed="+seed+" count="+homes);
   }
   var homes=SettlementCompositionCatalog.rulesFor(culture).stream().filter(Rule::housing)
       .sorted(Comparator.comparingInt(Rule::area)).limit(2).toList();
   var layout=List.of(new Candidate(homes.get(0).id(),0),new Candidate(homes.get(1).id(),1));
   var selected=SettlementCompositionCatalog.selectLots(culture,layout,Candidate::id,
       Map.of(homes.get(0).id(),2),71);
   check(SettlementCompositionCatalog.hasMinimumHousingLots(culture,selected,Candidate::id),
       "layout fallback minimum homes: "+culture);
  }
  var ordered=List.of(rule("home",1,1,1,1,1,1,true,Set.of()),rule("home2",0,1,1,1,1,1,true,Set.of()),rule("a_dependent",0,1,0,1,1,1,false,Set.of("z_parent")),rule("z_parent",0,1,0,1,1,1,false,Set.of()));
  check(plan(1,1,0,10,"any",ordered).counts().getOrDefault("a_dependent",0)==1,"dependency independent of lexical order");
  System.out.println("SettlementCompositionPlannerTest: deterministic, bounded capacity, budget, dependencies and diversity OK");
 }
}
