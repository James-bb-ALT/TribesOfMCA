package dev.arandu.tribes.politics;

import java.util.*;

/** Deterministic budgeted selection; terrain placement is verified by the caller. */
public final class SettlementCompositionPlanner {
    public record Rule(String id,int min,int max,int minPopulation,int capacity,int area,
                       double probability,int weight,boolean housing,Set<String> archetypes,
                       Set<String> dependencies) {
        public Rule {
            Objects.requireNonNull(id);archetypes=Set.copyOf(archetypes);dependencies=Set.copyOf(dependencies);
            if(id.isBlank()||min<0||max<min||minPopulation<0||capacity<0||area<1||
                !Double.isFinite(probability)||probability<0||probability>1||weight<1)throw new IllegalArgumentException("Invalid rule: "+id);
            if(housing&&capacity==0)throw new IllegalArgumentException("Housing requires capacity: "+id);
        }
    }
    public record Plan(Map<String,Integer> counts,int population,int capacity,int area,boolean feasible) {
        public Plan { counts=Collections.unmodifiableMap(new TreeMap<>(counts)); }
    }
    private SettlementCompositionPlanner() {}
    public static Plan plan(long seed,int population,int reserve,int areaBudget,String archetype,List<Rule> input) {
        if(population<0||reserve<0||areaBudget<0||archetype==null)throw new IllegalArgumentException();
        var rules=new ArrayList<>(input);rules.sort(Comparator.comparing(Rule::id));
        if(rules.stream().map(Rule::id).distinct().count()!=rules.size())throw new IllegalArgumentException("Duplicate rule id");
        var ids=new HashSet<String>();for(var rule:rules)ids.add(rule.id());
        for(var rule:rules)if(!ids.containsAll(rule.dependencies())||rule.dependencies().contains(rule.id()))
            throw new IllegalArgumentException("Unknown or self dependency: "+rule.id());
        var random=new SplittableRandom(seed);var selected=new TreeMap<String,Integer>();int area=0,capacity=0;
        List<Rule> eligible=rules.stream().filter(r->population>=r.minPopulation()&&(r.archetypes().isEmpty()||r.archetypes().contains(archetype))).toList();
        for(Rule r:eligible)if(r.min()>0){
            if(area+(long)r.min()*r.area()>areaBudget)return new Plan(selected,population,capacity,area,false);
            selected.put(r.id(),r.min());area+=r.min()*r.area();capacity+=r.min()*r.capacity();
        }
        // A settlement must have homes before optional civic lots consume its footprint budget.
        int housingLots=eligible.stream().filter(Rule::housing).mapToInt(r->selected.getOrDefault(r.id(),0)).sum();
        while(housingLots<2){
            int left=areaBudget-area;
            Rule home=eligible.stream().filter(Rule::housing)
                .filter(r->selected.getOrDefault(r.id(),0)<r.max())
                .filter(r->r.area()<=left&&r.dependencies().stream().allMatch(d->selected.getOrDefault(d,0)>0))
                .min(Comparator.comparingInt(Rule::area).thenComparing(Rule::id)).orElse(null);
            if(home==null)return new Plan(selected,population,capacity,area,false);
            selected.merge(home.id(),1,Integer::sum);area+=home.area();capacity+=home.capacity();housingLots++;
        }
        int required=Math.addExact(population,reserve);
        while(capacity<required){
            final int left=areaBudget-area;
            var options=eligible.stream().filter(Rule::housing).filter(r->selected.getOrDefault(r.id(),0)<r.max())
                .filter(r->r.area()<=left&&r.dependencies().stream().allMatch(d->selected.getOrDefault(d,0)>0)).toList();
            if(options.isEmpty())return new Plan(selected,population,capacity,area,false);
            int total=options.stream().mapToInt(Rule::weight).sum(),pick=random.nextInt(total);Rule chosen=options.get(0);
            for(Rule r:options){pick-=r.weight();if(pick<0){chosen=r;break;}}
            selected.merge(chosen.id(),1,Integer::sum);area+=chosen.area();capacity+=chosen.capacity();
        }
        // Multiple Bernoulli trials per optional rule give a bounded count, not a boolean.
        var pending=new ArrayList<>(eligible.stream().filter(r->!r.housing()).toList());
        boolean progressed;
        do {
            progressed=false;
            for(var it=pending.iterator();it.hasNext();){
                Rule r=it.next();
                if(!r.dependencies().stream().allMatch(d->selected.getOrDefault(d,0)>0))continue;
                for(int i=selected.getOrDefault(r.id(),0);i<r.max();i++)
                    if(random.nextDouble()<r.probability()&&(long)area+r.area()<=areaBudget){selected.merge(r.id(),1,Integer::sum);area+=r.area();capacity+=r.capacity();}
                it.remove();progressed=true;
            }
        }while(progressed&&!pending.isEmpty());
        for(Rule r:eligible)if(selected.getOrDefault(r.id(),0)>0&&!r.dependencies().stream().allMatch(d->selected.getOrDefault(d,0)>0))
            return new Plan(selected,population,capacity,area,false);
        return new Plan(selected,population,capacity,area,true);
    }
}
