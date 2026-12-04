package dev.arandu.tribes.politics;

import java.util.*;

/**
 * 0.7.0 civic gameplay, entirely server-owned and deterministic. Food, materials and
 * knowledge are NON-ITEM simulation points: no Minecraft inventories, recipes, blocks,
 * villager professions or third-party government state are modified.
 *
 * The profiles are fictional, configurable gameplay design, not historical claims.
 * A structure/project completion is a SOCIAL milestone, not physical world generation.
 */
public final class CivicDevelopment {
    public enum Resource { FOOD, MATERIALS, KNOWLEDGE }
    public record Job(String id, String label, Resource resource, int yield) {
        public Job { Objects.requireNonNull(id);Objects.requireNonNull(label);Objects.requireNonNull(resource);
            if (yield < 1 || yield > 12) throw new IllegalArgumentException("Civic yield out of bounds"); }
    }
    public record Project(String id, String label, int food, int materials, int knowledge) {
        public Project { Objects.requireNonNull(id);Objects.requireNonNull(label);
            if(food<0||materials<0||knowledge<0||food+materials+knowledge<1||food>500||materials>500||knowledge>500)
                throw new IllegalArgumentException("Invalid project cost"); }
    }
    public record Design(String culture, List<Job> jobs, List<Project> projects) {
        public Design { jobs=List.copyOf(jobs);projects=List.copyOf(projects);
            if(jobs.size()!=3||projects.size()!=3)throw new IllegalArgumentException("Expected three jobs and projects");
            if(jobs.stream().map(Job::id).distinct().count()!=3 || projects.stream().map(Project::id).distinct().count()!=3)
                throw new IllegalArgumentException("Duplicate civic identifiers"); }
        public Job job(String id) {return jobs.stream().filter(j->j.id().equals(id)).findFirst().orElse(null);}
        public Project project(String id) {return projects.stream().filter(p->p.id().equals(id)).findFirst().orElse(null);}
    }
    private static final Map<String, Design> DESIGNS;
    static {
        Map<String,Design> map=new LinkedHashMap<>();
        register(map,"nordic",List.of(job("shipwright","Construtor naval",Resource.MATERIALS,5),job("provisioner","Provedor",Resource.FOOD,4),job("chronicler","Cronista",Resource.KNOWLEDGE,3)),List.of(project("community_hall","Salao comunitario",24,45,12),project("workshop","Oficina",18,55,20),project("landing","Atracadouro",26,60,24)));
        register(map,"guarani",List.of(job("grower","Cultivador",Resource.FOOD,5),job("craftsperson","Artesao",Resource.MATERIALS,4),job("mediator","Mediador",Resource.KNOWLEDGE,4)),List.of(project("community_garden","Jardim comunitario",35,18,14),project("craft_space","Espaco de artesanato",20,38,18),project("gathering_space","Espaco de encontro",25,30,30)));
        register(map,"maya",List.of(job("builder","Construtor",Resource.MATERIALS,5),job("grower","Cultivador",Resource.FOOD,4),job("observer","Observador",Resource.KNOWLEDGE,5)),List.of(project("market","Mercado",30,35,20),project("plaza","Praca comunitaria",25,55,25),project("study_space","Espaco de estudos",20,42,42)));
        register(map,"hausa",List.of(job("merchant","Comerciante",Resource.KNOWLEDGE,5),job("weaver","Tecelao",Resource.MATERIALS,5),job("grower","Cultivador",Resource.FOOD,4)),List.of(project("market","Mercado",28,40,22),project("textile_workshop","Oficina textil",20,55,26),project("courtyard","Patio comunitario",32,38,30)));
        register(map,"haudenosaunee",List.of(job("grower","Cultivador",Resource.FOOD,5),job("diplomat","Mediador",Resource.KNOWLEDGE,5),job("carpenter","Carpinteiro",Resource.MATERIALS,4)),List.of(project("community_house","Casa comunitaria",32,48,18),project("meeting_space","Espaco de conselho",24,35,38),project("garden","Horta comunitaria",42,25,18)));
        register(map,"pirates",List.of(job("navigator","Navegador",Resource.KNOWLEDGE,5),job("shipwright","Carpinteiro naval",Resource.MATERIALS,5),job("cook","Cozinheiro",Resource.FOOD,4)),List.of(project("dock","Doca",30,55,15),project("supply_store","Deposito de provisoes",40,48,18),project("watch_post","Posto de vigia",25,42,42)));
        DESIGNS=Collections.unmodifiableMap(map);
        if(!DESIGNS.keySet().equals(CultureCatalog.ids()))throw new IllegalStateException("Civic cultures differ from Townstead cultures");
    }
    private static Job job(String id,String label,Resource resource,int amount){return new Job(id,label,resource,amount);}
    private static Project project(String id,String label,int food,int materials,int knowledge){return new Project(id,label,food,materials,knowledge);}
    private static void register(Map<String,Design> map,String key,List<Job> jobs,List<Project> projects){
        String culture="tribesofmca:"+key;
        if(map.put(culture,new Design(culture,jobs,projects))!=null)throw new IllegalStateException("Duplicate culture");
    }
    public static Set<String> cultures(){return DESIGNS.keySet();}
    public static Design design(String culture){
        Design d=DESIGNS.get(culture);if(d==null)throw new IllegalArgumentException("Cultura nao suportada: "+culture);return d;
    }
    public static final int STOCK_CAP=500, MAX_JOBS_PER_COMMUNITY=256, MAX_COMMUNITIES=5000;
    public static final long CYCLE_TICKS=1200;
    public static final class State {
        public final UUID community;
        public final String culture;
        public final Map<UUID,String> jobs=new LinkedHashMap<>();
        public final Set<String> completed=new LinkedHashSet<>();
        public String current;
        public int food, materials, knowledge;
        public long lastCycle;
        State(UUID community,String culture,long now){this.community=Objects.requireNonNull(community);this.culture=design(culture).culture();lastCycle=Math.max(0,now);}
    }
    public record Snapshot(UUID community,String culture,int food,int materials,int knowledge,String current,Set<String> completed,Map<UUID,String> jobs){
        public Snapshot {completed=Set.copyOf(completed);jobs=Map.copyOf(jobs);}
    }
    private final Map<UUID,State> states=new LinkedHashMap<>();
    public Collection<State> states(){return Collections.unmodifiableCollection(states.values());}
    public State state(UUID id){return states.get(id);}
    public Snapshot snapshot(UUID id){State s=states.get(id);return s==null?null:new Snapshot(s.community,s.culture,s.food,s.materials,s.knowledge,s.current,s.completed,s.jobs);}
    private State ensure(UUID id,String culture,long now){
        State s=states.get(id);
        if(s!=null){if(!s.culture.equals(culture))throw new IllegalStateException("Civic culture mismatch");return s;}
        if(states.size()>=MAX_COMMUNITIES)throw new IllegalStateException("Civic capacity reached");
        s=new State(id,culture,now);states.put(id,s);return s;
    }
    /** Called by the ledger after authorizing leader/member/role. Returns true on change. */
    boolean assign(UUID community,String culture,UUID npc,String job,long tick){
        if(design(culture).job(job)==null)throw new IllegalArgumentException("Profissao nao pertence a cultura: "+job);
        State s=ensure(community,culture,tick);
        if(!s.jobs.containsKey(npc) && s.jobs.size()>=MAX_JOBS_PER_COMMUNITY)throw new IllegalStateException("Civic jobs full");
        return !Objects.equals(s.jobs.put(npc,job),job);
    }
    /** Idempotent distribution over eligible, loaded adults, with at most three workers
     * auto-assigned on a single pass; existing professional choices are never overwritten. */
    boolean autoAssign(UUID community,String culture,Collection<UUID> active,long tick){
        return autoAssign(community,culture,active,Map.of(),tick);
    }
    boolean autoAssign(UUID community,String culture,Collection<UUID> active,
                       Map<UUID,Resource> preferences,long tick){
        if(active.isEmpty())return false;
        State s=ensure(community,culture,tick);boolean changed=false;
        List<UUID> sorted=active.stream().filter(Objects::nonNull).distinct().sorted(Comparator.comparing(UUID::toString)).toList();
        Design d=design(culture);
        for(UUID id:sorted){
            if(s.jobs.containsKey(id))continue;
            if(s.jobs.size()>=MAX_JOBS_PER_COMMUNITY)break;
            int slot=s.jobs.size()%d.jobs().size();
            Job chosen=d.jobs().get(slot);
            Resource desired=preferences.get(id);
            if(desired!=null)for(Job candidate:d.jobs())if(candidate.resource()==desired){chosen=candidate;break;}
            s.jobs.put(id,chosen.id());changed=true;
        }
        return changed;
    }
    /** One production step per CYCLE_TICKS, NEVER backfill time while unloaded.
     * The active set comes from live, nearby, non-fighting MCA adults only.
     * Returned project is complete once; caller applies the political effect. */
    Project work(UUID community,String culture,Collection<UUID> active,long tick){
        State s=states.get(community);if(s==null || active.isEmpty() || tick<s.lastCycle+CYCLE_TICKS)return null;
        if(!s.culture.equals(culture))throw new IllegalStateException("Civic culture mismatch");
        s.lastCycle=tick;
        Set<UUID> unique=new HashSet<>(active);int workers=0;
        for(var e:s.jobs.entrySet()){
            if(workers>=32)break; // hard upper bound per community to limit tick load and rewards
            if(!unique.contains(e.getKey()))continue;
            Job job=design(culture).job(e.getValue());if(job==null)continue;
            switch(job.resource()) {
                case FOOD -> s.food=Math.min(STOCK_CAP,s.food+job.yield());
                case MATERIALS -> s.materials=Math.min(STOCK_CAP,s.materials+job.yield());
                case KNOWLEDGE -> s.knowledge=Math.min(STOCK_CAP,s.knowledge+job.yield());
            }
            workers++;
        }
        // A one- or two-person civilian workforce must still progress every kind
        // of project. Every active team carries out minimal shared chores, while
        // culturally assigned jobs yield a meaningful specialization bonus.
        if(workers>0){
            s.food=Math.min(STOCK_CAP,s.food+1);
            s.materials=Math.min(STOCK_CAP,s.materials+1);
            s.knowledge=Math.min(STOCK_CAP,s.knowledge+1);
        }
        if(s.current==null){
            for(Project p:design(culture).projects())if(!s.completed.contains(p.id())){s.current=p.id();break;}
        }
        if(s.current==null)return null;
        Project project=design(culture).project(s.current);
        if(project==null)throw new IllegalStateException("Unknown civic project");
        if(s.food<project.food() || s.materials<project.materials() || s.knowledge<project.knowledge())return null;
        s.food-=project.food();s.materials-=project.materials();s.knowledge-=project.knowledge();
        s.completed.add(project.id());s.current=null;
        return project;
    }
    /** After this operation no further work may happen until next cycle. */
    boolean chooseProject(UUID community,String culture,String project,long tick){
        Project p=design(culture).project(project);
        if(p==null)throw new IllegalArgumentException("Projeto desconhecido para "+culture+": "+project);
        State s=ensure(community,culture,tick);
        if(s.completed.contains(project))throw new IllegalStateException("Projeto ja concluido");
        if(project.equals(s.current))return false;
        s.current=project;return true;
    }
    static int stock(State s,Resource resource){
        return switch(resource){case FOOD->s.food;case MATERIALS->s.materials;case KNOWLEDGE->s.knowledge;};
    }
    private static void stock(State s,Resource resource,int amount){
        if(amount<0||amount>STOCK_CAP)throw new IllegalArgumentException("Stock outside bounds");
        switch(resource){case FOOD->s.food=amount;case MATERIALS->s.materials=amount;case KNOWLEDGE->s.knowledge=amount;}
    }
    static int credit(State s,Resource resource,int quantity){
        if(quantity<0||quantity>32)throw new IllegalArgumentException("Invalid credit");
        int old=stock(s,resource),credited=Math.min(quantity,STOCK_CAP-old);
        stock(s,resource,old+credited);return credited;
    }
    static void move(State from,State to,Resource resource,int quantity){
        if(from==to||quantity<1||quantity>32||stock(from,resource)<quantity||stock(to,resource)>STOCK_CAP-quantity)
            throw new IllegalArgumentException("Unsafe resource transfer");
        stock(from,resource,stock(from,resource)-quantity);
        stock(to,resource,stock(to,resource)+quantity);
    }
    void restore(State s){
        if(states.containsKey(s.community))throw new IllegalStateException("Duplicate civic community");
        if(states.size()>=MAX_COMMUNITIES)throw new IllegalStateException("Civic state capacity");
        states.put(s.community,s);
    }
    void validate(Map<UUID,CommunityLedger.Community> communities,Map<UUID,CommunityLedger.Member> members){
        if(states.size()>MAX_COMMUNITIES)throw new IllegalStateException("Too many civic communities");
        for(State s:states.values()){
            var c=communities.get(s.community);
            if(c==null || !c.culture.equals(s.culture))throw new IllegalStateException("Orphan or mismatched civic community");
            if(s.food<0||s.food>STOCK_CAP||s.materials<0||s.materials>STOCK_CAP||s.knowledge<0||s.knowledge>STOCK_CAP||s.lastCycle<0)
                throw new IllegalStateException("Invalid civic stock/timestamp");
            Design d=design(s.culture);
            if(s.jobs.size()>MAX_JOBS_PER_COMMUNITY||s.completed.size()>d.projects().size())throw new IllegalStateException("Civic size limit");
            if(s.current!=null && (d.project(s.current)==null || s.completed.contains(s.current)))throw new IllegalStateException("Invalid current civic project");
            for(String p:s.completed)if(d.project(p)==null)throw new IllegalStateException("Unknown completed project");
            for(var entry:s.jobs.entrySet()) {
                if(d.job(entry.getValue())==null)throw new IllegalStateException("Unknown civic job");
                // Historical assignments can survive promotions/deaths/transfer; they never
                // generate rewards unless active in the correct community and CREW role.
                if(!members.containsKey(entry.getKey()))throw new IllegalStateException("Civic member missing");
            }
        }
    }
}
