package dev.arandu.tribes.politics;

import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Tribes of MCA 0.8.0: server-side world economy, NPC cultural contact,
 * emergent civic events and crash-aware physical construction reservations.
 *
 * Stocks are CIVIC POINTS, not Minecraft item stacks. World placement is done by
 * the Forge adapter only after a durable reservation; no chunks are force-loaded.
 * No foreign government, vanilla villager inventory, or player inventory is edited.
 */
public final class WorldDynamics {
    public static final long TRADE_COOLDOWN = 12000L, CONTACT_COOLDOWN = 6000L, EVENT_COOLDOWN = 24000L, PHYSICAL_TRADE_COOLDOWN = 12000L;
    public static final int TRADE_AMOUNT = 8, MAX_PAIRS = 10000, MAX_COMMUNITIES = 5000;
    public enum Placement { PENDING, PLACED }
    /** Opt-in warehouse. A Forge barrel in a loaded chunk; never force-loads the world. */
    public record Warehouse(String dimension,int x,int y,int z){
        public Warehouse{
            Objects.requireNonNull(dimension);
            if(!dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+") || dimension.length()>128 ||
               Math.abs((long)x)>30000000L || Math.abs((long)z)>30000000L || y< -64 || y>319)
                throw new IllegalArgumentException("Invalid warehouse location");
        }
    }

    /** Explicitly approved, inactive-until-completion construction location.
     * A site is never inferred from a village, a player or a generated structure.
     * Only an operator may register it through the Forge command adapter. */
    public record BuildSite(String project,String dimension,int x,int y,int z) {
        public BuildSite {
            Objects.requireNonNull(project); Objects.requireNonNull(dimension);
            if(!project.matches("[a-z0-9_]{1,48}") ||
               !dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+") || dimension.length()>128 ||
               Math.abs((long)x)>30000000 || Math.abs((long)z)>30000000 || y< -64 || y>319)
                throw new IllegalArgumentException("Invalid approved build site");
        }
    }
    public static final class Build {
        public final String project, dimension;
        public final int x,y,z;
        public Placement placement;
        public final long requestedAt;
        public Build(String project,String dimension,int x,int y,int z,Placement placement,long requestedAt){
            this.project=Objects.requireNonNull(project);this.dimension=Objects.requireNonNull(dimension);
            if(dimension.isBlank() || dimension.length()>128 || !dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+"))
                throw new IllegalArgumentException("Invalid build dimension");
            if(Math.abs((long)x)>30000000 || Math.abs((long)z)>30000000 || y < -256 || y>1024 || requestedAt<0)
                throw new IllegalArgumentException("Invalid build coordinates/tick");
            this.x=x;this.y=y;this.z=z;this.placement=Objects.requireNonNull(placement);this.requestedAt=requestedAt;
        }
    }
    public static final class Settlement {
        public final UUID community;
        public long lastEventAt;
        public final Map<String,Build> builds=new LinkedHashMap<>();
        public Warehouse warehouse;
        /** Explicit opt-in. Virtual civic points never fund physical item crafting. */
        public boolean physicalProductionEnabled;
        public boolean pendingProduction;
        public String pendingRecipe="";
        public long lastProductionAt;
        /** Default false in legacy saves; separately authorized by an operator. */
        public boolean autonomousTradeEnabled;
        /** No auto-placement unless an operator binds the exact project/location. */
        public final Map<String,BuildSite> buildSites=new LinkedHashMap<>();
        public int eventCount;
        public String lastEventKind="";
        /** Event attendance is opt-in and persisted with the same political state.
         * Missing fields in a 0.9.4 save always mean DISABLED. */
        public boolean festivalEnabled;
        public long festivalStartedAt,festivalUntil;
        public final Set<UUID> festivalAttendees=new LinkedHashSet<>();
        public Settlement(UUID community,long lastEventAt){
            this.community=Objects.requireNonNull(community);
            if(lastEventAt<0)throw new IllegalArgumentException("Negative event tick");
            this.lastEventAt=lastEventAt;
        }
    }
    public static final class Pair {
        public final UUID id,first,second;
        public long lastTradeAt,lastContactAt,lastPhysicalTradeAt;
        public boolean pendingPhysical;
        public TradeCorridor.Route corridor;
        public Pair(UUID a,UUID b,long lastTradeAt,long lastContactAt){
            if(a==null||b==null||a.equals(b)||lastTradeAt<0||lastContactAt<0)
                throw new IllegalArgumentException("Invalid pair");
            if(a.toString().compareTo(b.toString())<0){first=a;second=b;}else{first=b;second=a;}
            id=UUID.nameUUIDFromBytes(("tribes/world-pair/"+first+"/"+second).getBytes(StandardCharsets.UTF_8));
            this.lastTradeAt=lastTradeAt;this.lastContactAt=lastContactAt;
        }
    }
    public record Trade(UUID first, UUID second, CivicDevelopment.Resource firstExport,
                        CivicDevelopment.Resource secondExport,int quantity,long tick) {}
    public record Festival(UUID community,String culture,String event,CivicDevelopment.Resource resource,int quantity,long tick){}

    private final Map<UUID,Settlement> settlements=new LinkedHashMap<>();
    private final Map<UUID,Pair> pairs=new LinkedHashMap<>();
    public Collection<Settlement> settlements(){return Collections.unmodifiableCollection(settlements.values());}
    public Collection<Pair> pairs(){return Collections.unmodifiableCollection(pairs.values());}
    public Settlement settlement(UUID id){return settlements.get(id);}
    public Pair pair(UUID a,UUID b){if(a==null||b==null||a.equals(b))return null;return pairs.get(new Pair(a,b,0,0).id);}
    private Settlement ensureSettlement(UUID id,long tick){
        Settlement s=settlements.get(id);if(s!=null)return s;
        if(settlements.size()>=MAX_COMMUNITIES)throw new IllegalStateException("World settlement limit");
        s=new Settlement(id,tick);settlements.put(id,s);return s;
    }
    private Pair ensurePair(UUID a,UUID b){
        Pair key=new Pair(a,b,0,0),s=pairs.get(key.id);if(s!=null)return s;
        if(pairs.size()>=MAX_PAIRS)throw new IllegalStateException("World pair limit");
        pairs.put(key.id,key);return key;
    }
    /** Bind an existing barrel by explicit operator action; refuse shared or reused locations. */
    public void bindWarehouse(CommunityLedger ledger,UUID community,Warehouse location,long tick){
        if(ledger.community(community)==null || tick<0)throw new IllegalArgumentException("Unknown warehouse community");
        for(Settlement other:settlements.values())if(!other.community.equals(community) && location.equals(other.warehouse))
            throw new IllegalArgumentException("Warehouse already belongs to another community");
        var s=ensureSettlement(community,tick);
        if(!location.equals(s.warehouse)){
            if(s.pendingProduction)throw new IllegalStateException("Cannot rebind warehouse during pending crafting");
            for(var pair:pairs.values())if(pair.corridor!=null &&
                (pair.first.equals(community)||pair.second.equals(community)))
                throw new IllegalStateException("Cancel trade corridor before re-binding a warehouse");
            for(var pair:pairs.values())if(pair.pendingPhysical &&
                (pair.first.equals(community)||pair.second.equals(community)))
                throw new IllegalStateException("Cannot rebind warehouse during a pending trade");
            s.warehouse=location;ledger.worldChanged();
        }
    }
    public boolean setPhysicalProduction(CommunityLedger ledger,UUID community,boolean enabled,long tick){
        if(community==null||ledger.community(community)==null||tick<0)
            throw new IllegalArgumentException("Unknown physical production community");
        var state=settlement(community);
        if(enabled && (state==null||state.warehouse==null||state.pendingProduction))
            throw new IllegalStateException("A bound warehouse and no pending craft are required");
        if(state==null)state=ensureSettlement(community,tick);
        if(state.physicalProductionEnabled==enabled)return false;
        state.physicalProductionEnabled=enabled;ledger.worldChanged();return true;
    }
    public boolean canProduce(CommunityLedger ledger,UUID community,long tick){
        var state=settlement(community);var c=ledger.community(community);
        return tick>0&&state!=null&&state.warehouse!=null&&state.physicalProductionEnabled&&
            !state.pendingProduction&&(state.lastProductionAt==0||tick>=state.lastProductionAt+PhysicalProduction.COOLDOWN)&&
            c!=null&&c.phase==CommunityLedger.Phase.CALM&&c.captain!=null;
    }
    /** Durable reservation MUST be saved before touching any barrel slots. */
    public void reserveProduction(CommunityLedger ledger,UUID community,long tick,PhysicalProduction.Recipe recipe){
        if(!canProduce(ledger,community,tick)||recipe==null||!PhysicalProduction.RECIPES.contains(recipe))
            throw new IllegalStateException("Production is not authorized or recipe is unknown");
        var state=settlement(community);state.pendingProduction=true;
        state.pendingRecipe=recipe.receipt();state.lastProductionAt=tick;
        ledger.worldChanged();
    }
    public void confirmProduction(CommunityLedger ledger,UUID community,long tick,String receipt){
        var state=settlement(community);
        if(state==null||!state.pendingProduction||tick<state.lastProductionAt||receipt==null||
            !receipt.equals(state.pendingRecipe)||receipt.length()>128||!receipt.matches("[a-z0-9_: /=>-]+"))
            throw new IllegalStateException("Missing pending craft or invalid receipt");
        state.pendingProduction=false;state.pendingRecipe="";state.lastProductionAt=tick;
        var c=ledger.community(community);
        ledger.record(c,"PHYSICAL_PRODUCTION",receipt,c.captain,null,tick,0);
    }
    /** Opt-in per community, never enabled implicitly by loading a pre-0.9 save.
     * The Forge command adapter must enforce OP and confirm a real barrel first. */
    public boolean setAutonomousTrade(CommunityLedger ledger,UUID community,boolean enabled,long tick){
        if(community==null||ledger.community(community)==null||tick<0)
            throw new IllegalArgumentException("Unknown auto-trade community");
        var existing=settlement(community);
        if(enabled && (existing==null||existing.warehouse==null))
            throw new IllegalStateException("Register a dedicated warehouse before enabling auto-trade");
        // Disabling is an emergency kill switch, even during a PENDING transaction.
        // Enabling/re-enabling cannot bypass a crash marker.
        if(enabled)for(var pair:pairs.values())if(pair.pendingPhysical &&
                (community.equals(pair.first)||community.equals(pair.second)))
            throw new IllegalStateException("Pending physical trade requires manual inspection");
        var state=ensureSettlement(community,tick);
        if(state.autonomousTradeEnabled==enabled)return false;
        state.autonomousTradeEnabled=enabled;ledger.worldChanged();return true;
    }
    /** Optional NPC-to-NPC trade; every mutable condition is also checked at execution. */
    public boolean canAutonomousPhysicalTrade(CommunityLedger ledger,UUID a,UUID b,long tick){
        var left=settlement(a);var right=settlement(b);
        if(left==null||right==null||!left.autonomousTradeEnabled||!right.autonomousTradeEnabled)return false;
        var ca=ledger.community(a);var cb=ledger.community(b);
        return ca!=null&&cb!=null&&!ca.playerCaptain&&!cb.playerCaptain&&
               canPhysicalTrade(ledger,a,b,tick);
    }
    /** The exact two barrels, a bilateral opt-in and diplomatic trust are mandatory.
     * The operator approves a precomputed straight-line corridor; no claims are edited. */
    public boolean bindCorridor(CommunityLedger ledger,UUID a,UUID b,long tick){
        if(!canAutonomousPhysicalTrade(ledger,a,b,tick))
            throw new IllegalStateException("Bilateral NPC authorization required");
        var pair=ensurePair(a,b);
        if(pair.corridor!=null)return false;
        var from=settlement(pair.first).warehouse;
        var to=settlement(pair.second).warehouse;
        pair.corridor=new TradeCorridor.Route(from,to);
        ledger.worldChanged();return true;
    }
    public boolean cancelCorridor(CommunityLedger ledger,UUID a,UUID b){
        var pair=pair(a,b);
        if(pair==null||pair.corridor==null)return false;
        if(pair.pendingPhysical)throw new IllegalStateException("Pending physical trade requires inspection");
        pair.corridor=null;ledger.worldChanged();return true;
    }
    public boolean advanceCorridor(CommunityLedger ledger,UUID a,UUID b,UUID courier,
                                   String dimension,int x,int y,int z,long tick){
        var pair=pair(a,b);
        if(pair==null||pair.corridor==null||pair.pendingPhysical||
           !canAutonomousPhysicalTrade(ledger,a,b,tick))return false;
        var c=ledger.community(pair.first);
        if(c==null||!c.members.contains(courier))return false;
        boolean moved=pair.corridor.advance(courier,dimension,x,y,z,tick);
        if(moved)ledger.worldChanged();return moved;
    }
    /** Register an explicit, non-overlapping build site. No automatic world edits yet. */
    public void bindBuildSite(CommunityLedger ledger,UUID community,BuildSite site,long tick){
        var c=ledger.community(community);
        if(c==null||tick<0||CivicDevelopment.design(c.culture).project(site.project())==null)
            throw new IllegalArgumentException("Unknown cultural project or community");
        var current=settlement(community);
        if(current!=null&&current.builds.containsKey(site.project()))
            throw new IllegalStateException("Project already reserved or placed");
        if(current!=null&&current.buildSites.containsKey(site.project()))
            throw new IllegalStateException("Existing build site must be reviewed before replacement");
        if(current!=null&&current.buildSites.size()>=3)throw new IllegalStateException("Site capacity exceeded");
        for(var s:settlements.values()){
            for(var other:s.buildSites.values())if(site.dimension().equals(other.dimension())&&
                Math.abs((long)site.x()-other.x())<36 && Math.abs((long)site.z()-other.z())<36 &&
                Math.abs((long)site.y()-other.y())<24)
                throw new IllegalStateException("Two approved sites may overlap");
            for(var placed:s.builds.values())if(site.dimension().equals(placed.dimension)&&
                Math.abs((long)site.x()-placed.x)<36 && Math.abs((long)site.z()-placed.z)<36 &&
                Math.abs((long)site.y()-placed.y)<24)
                throw new IllegalStateException("New site is too close to an existing build");
        }
        ensureSettlement(community,tick).buildSites.put(site.project(),site);ledger.worldChanged();
    }
    /** Emergency revocation before reservation. PENDING/PLACED records cannot be erased. */
    public boolean revokeBuildSite(CommunityLedger ledger,UUID community,String project){
        var c=ledger.community(community);if(c==null||project==null)
            throw new IllegalArgumentException("Unknown community or project");
        var s=settlement(community);if(s==null||!s.buildSites.containsKey(project))return false;
        if(s.builds.containsKey(project))
            throw new IllegalStateException("Cannot erase a PENDING or PLACED construction record");
        s.buildSites.remove(project);ledger.worldChanged();return true;
    }
    /** Only sites explicitly approved by an operator can progress to a reservation. */
    public boolean canAutoBuild(CommunityLedger ledger,UUID community,String project){
        var c=ledger.community(community);var s=settlement(community);
        if(c==null||s==null||c.captain==null||c.phase!=CommunityLedger.Phase.CALM||
           s.builds.containsKey(project)||!s.buildSites.containsKey(project))return false;
        var civic=ledger.civic().state(community);
        return civic!=null&&civic.completed.contains(project)&&
               CivicDevelopment.design(c.culture).project(project)!=null;
    }
    public Build reserveAutomaticBuild(CommunityLedger ledger,UUID community,String project,long tick){
        if(tick<0||!canAutoBuild(ledger,community,project))
            throw new IllegalStateException("No authorized, completed build site");
        var c=ledger.community(community);var site=settlement(community).buildSites.get(project);
        var build=new Build(project,site.dimension(),site.x(),site.y(),site.z(),Placement.PENDING,tick);
        settlement(community).builds.put(project,build);
        ledger.record(c,"BUILD_RESERVED_AUTO",project,c.captain,null,tick,0);
        return build;
    }
    /** Physical trade has its OWN cooldown; virtual points remain untouched. */
    public boolean canPhysicalTrade(CommunityLedger ledger,UUID a,UUID b,long tick){
        if(a==null||b==null||a.equals(b)||tick<=0)return false;
        var ca=ledger.community(a);var cb=ledger.community(b);
        if(ca==null||cb==null||ca.captain==null||cb.captain==null||
           ca.phase!=CommunityLedger.Phase.CALM||cb.phase!=CommunityLedger.Phase.CALM)return false;
        var sa=settlement(a);var sb=settlement(b);
        if(sa==null||sb==null||sa.warehouse==null||sb.warehouse==null||sa.warehouse.equals(sb.warehouse)||
           !sa.warehouse.dimension().equals(sb.warehouse.dimension()))return false;
        var relation=ledger.existingRelation(a,b);
        if(relation==null||relation.trust<35||relation.stance()==CommunityLedger.Stance.RIVAL)return false;
        var pair=pair(a,b);
        return pair==null||(!pair.pendingPhysical && (pair.lastPhysicalTradeAt==0 || tick>=pair.lastPhysicalTradeAt+PHYSICAL_TRADE_COOLDOWN));
    }
    /** Crash-aware reservation: write PENDING to disk BEFORE touching barrel slots. */
    public void reservePhysicalTrade(CommunityLedger ledger,UUID a,UUID b,long tick){
        if(!canPhysicalTrade(ledger,a,b,tick))throw new IllegalStateException("Physical trade denied or pending");
        var pair=ensurePair(a,b);
        pair.pendingPhysical=true;
        pair.lastPhysicalTradeAt=tick;
        ledger.worldChanged();
    }
    /** Only call after BOTH barrels were updated. On crash PENDING remains blocked. */
    public void confirmPhysicalTrade(CommunityLedger ledger,UUID a,UUID b,long tick,String summary){
        var pair=pair(a,b);
        if(pair==null||!pair.pendingPhysical||tick<0)
            throw new IllegalStateException("No pending physical trade");
        if(summary==null||summary.length()>128||!summary.matches("[a-z0-9_: /-]+"))
            throw new IllegalArgumentException("Invalid receipt");
        pair.pendingPhysical=false;
        pair.lastPhysicalTradeAt=tick;
        if(pair.corridor!=null)pair.corridor.reset();
        var ca=ledger.community(a);var cb=ledger.community(b);
        ledger.record(ca,"PHYSICAL_TRADE",summary,ca.captain,cb.captain,tick,0);
        ledger.record(cb,"PHYSICAL_TRADE",summary,cb.captain,ca.captain,tick,0);
    }
    public void restoreSettlement(Settlement s){if(settlements.putIfAbsent(s.community,s)!=null)throw new IllegalStateException("Duplicate settlement state");}
    public void restorePair(Pair s){if(pairs.putIfAbsent(s.id,s)!=null)throw new IllegalStateException("Duplicate trade pair");}

    /** NPC-only contact: both NPC-led communities must have verified, loaded,
     * nearby members in the SAME world (checked by the server adapter).
     * Contact creates local trust, not a Kingdoms treaty or an instant alliance.
     */
    public boolean contact(CommunityLedger ledger,UUID a,UUID b,long tick){
        var ca=ledger.community(a);var cb=ledger.community(b);
        if(ca==null||cb==null||a.equals(b)||tick<0||ca.playerCaptain||cb.playerCaptain||
           ca.captain==null||cb.captain==null||ca.culture.equals(cb.culture)||
           ca.phase!=CommunityLedger.Phase.CALM||cb.phase!=CommunityLedger.Phase.CALM)return false;
        Pair prior=pair(a,b);
        if(prior!=null && tick<prior.lastContactAt+CONTACT_COOLDOWN)return false;
        var r=ledger.existingRelation(a,b);
        if(r!=null&&(r.stance()==CommunityLedger.Stance.RIVAL ||
            (r.lastIncidentBucket>=0 && tick<r.lastIncidentBucket*200+24000)))return false;
        if(!ledger.recordNpcContact(a,b,tick))return false;
        ensurePair(a,b).lastContactAt=tick;
        return true;
    }

    /** Bilateral resource exchange. Both directions must be possible; otherwise
     * no stock is moved and the cooldown is NOT consumed. Consent is an existing
     * trust >= 35 established through diplomacy, never proximity alone.
     */
    public Trade trade(CommunityLedger ledger,UUID a,UUID b,long tick){
        if(tick<0||a==null||b==null||a.equals(b))return null;
        var ca=ledger.community(a);var cb=ledger.community(b);
        if(ca==null||cb==null||ca.captain==null||cb.captain==null||
           ca.phase!=CommunityLedger.Phase.CALM||cb.phase!=CommunityLedger.Phase.CALM)return null;
        var relation=ledger.existingRelation(a,b);
        if(relation==null||relation.trust<35||relation.stance()==CommunityLedger.Stance.RIVAL)return null;
        Pair prior=pair(a,b);
        if(prior!=null&&tick<prior.lastTradeAt+TRADE_COOLDOWN)return null;
        var left=ledger.civic().state(a);var right=ledger.civic().state(b);
        if(left==null||right==null)return null;
        CivicDevelopment.Resource exportA=null, exportB=null;
        for(var r:CivicDevelopment.Resource.values())if(CivicDevelopment.stock(left,r)>=20 &&
            CivicDevelopment.stock(left,r)>=CivicDevelopment.stock(right,r)+16 &&
            CivicDevelopment.stock(right,r)<=CivicDevelopment.STOCK_CAP-TRADE_AMOUNT){exportA=r;break;}
        for(var r:CivicDevelopment.Resource.values())if(r!=exportA && CivicDevelopment.stock(right,r)>=20 &&
            CivicDevelopment.stock(right,r)>=CivicDevelopment.stock(left,r)+16 &&
            CivicDevelopment.stock(left,r)<=CivicDevelopment.STOCK_CAP-TRADE_AMOUNT){exportB=r;break;}
        if(exportA==null||exportB==null)return null;
        CivicDevelopment.move(left,right,exportA,TRADE_AMOUNT);
        CivicDevelopment.move(right,left,exportB,TRADE_AMOUNT);
        ensurePair(a,b).lastTradeAt=tick;
        ledger.record(ca,"TRADE_COMPLETED",exportA.name()+"_FOR_"+exportB.name(),ca.captain,cb.captain,tick,0);
        ledger.record(cb,"TRADE_COMPLETED",exportB.name()+"_FOR_"+exportA.name(),cb.captain,ca.captain,tick,0);
        return new Trade(a,b,exportA,exportB,TRADE_AMOUNT,tick);
    }

    /** Explicit authorization: binding a warehouse alone does NOT invite villagers
     * to gather. Emergency disable never edits an NPC's native MCA/other-mod state. */
    public boolean setFestivalEnabled(CommunityLedger ledger,UUID community,boolean enabled,long tick){
        if(ledger.community(community)==null||tick<0)
            throw new IllegalArgumentException("Unknown festival community");
        var state=settlement(community);
        if(enabled && (state==null||state.warehouse==null))
            throw new IllegalStateException("Bind a community warehouse before enabling a gathering");
        if(state==null)state=ensureSettlement(community,tick);
        if(state.festivalEnabled==enabled)return false;
        state.festivalEnabled=enabled;
        if(!enabled)state.festivalUntil=0; // kill switch, retains history
        ledger.worldChanged();return true;
    }
    /** Trust the Forge caller ONLY after checking the participant's real MCA entity
     * is loaded, alive, adult, idle, in the venue's dimension and <=12 blocks away.
     * The domain independently checks ownership, phase, attendance and timeframe. */
    public boolean attendFestival(CommunityLedger ledger,UUID community,UUID npc,long tick){
        var state=settlement(community);var c=ledger.community(community);var member=ledger.member(npc);
        if(state==null||c==null||member==null||!member.alive||!community.equals(member.community)||
           !state.festivalEnabled||state.warehouse==null||c.phase!=CommunityLedger.Phase.CALM||
           tick<state.festivalStartedAt||tick>=state.festivalUntil||state.festivalStartedAt==0||
           state.festivalAttendees.contains(npc)||state.festivalAttendees.size()>=24)return false;
        state.festivalAttendees.add(npc);
        member.morale=CommunityLedger.clamp(member.morale+2);
        member.resentment=CommunityLedger.clamp(member.resentment-1);
        ledger.record(c,"FESTIVAL_ATTENDANCE",state.lastEventKind,npc,c.captain,tick,0);
        return true;
    }
    /** One bounded, deterministic event per loaded settlement per in-game day.
     * The first sighting only schedules an event; the world never catches up
     * events for unloaded / inactive settlements. All six cultures participate.
     */
    public Festival event(CommunityLedger ledger,UUID id,long tick,boolean active){
        var community=ledger.community(id);var civ=ledger.civic().state(id);
        if(!active||tick<0||community==null||civ==null||community.phase!=CommunityLedger.Phase.CALM)return null;
        Settlement previous=settlement(id);
        if(previous==null){ensureSettlement(id,tick);ledger.worldChanged();return null;}
        if(tick<previous.lastEventAt+EVENT_COOLDOWN)return null;
        String key=community.culture.substring(community.culture.indexOf(':')+1);
        // Three bounded outcomes per culture; cycle only for ACTIVE communities.
        // A low-stock emergency reduces resentment but preserves the culture's
        // resource allocation to avoid unintended economic feedback loops.
        String[] outcomes=switch(key){
            case "nordic"->new String[]{"ASSEMBLY","PROVISION_REVIEW","WORKSHOP_DAY"};
            case "guarani"->new String[]{"COLLECTIVE_WORK","COMMUNITY_GARDEN","SHARED_STORIES"};
            case "maya"->new String[]{"OBSERVATION","CRAFT_EXCHANGE","PLAZA_DAY"};
            case "hausa"->new String[]{"MARKET_DAY","WEAVING_DAY","COMMUNITY_MEETING"};
            case "haudenosaunee"->new String[]{"COUNCIL","GARDEN_DAY","COMMUNITY_CRAFT"};
            case "pirates"->new String[]{"PROVISION_CHECK","CREW_ASSEMBLY","DOCK_REPAIR"};
            default->throw new IllegalStateException("Unknown culture");
        };
        String kind=outcomes[previous.eventCount%3];
        var resource=switch(key){
            case "nordic","hausa"->CivicDevelopment.Resource.MATERIALS;
            case "guarani","pirates"->CivicDevelopment.Resource.FOOD;
            default->CivicDevelopment.Resource.KNOWLEDGE;
        };
        int food=civ.food,materials=civ.materials,knowledge=civ.knowledge;
        if(Math.min(food,Math.min(materials,knowledge))<20){
            kind=kind+"_RELIEF";
        }
        int credited=CivicDevelopment.credit(civ,resource,6);
        previous.lastEventAt=tick;
        previous.lastEventKind=kind;
        previous.eventCount=Math.min(1000000,previous.eventCount+1);
        if(previous.festivalEnabled && previous.warehouse!=null){
            previous.festivalStartedAt=tick;
            previous.festivalUntil=tick+2400;
            previous.festivalAttendees.clear();
        }
        if(credited>0)for(UUID npc:community.members){
            var member=ledger.member(npc);if(member!=null&&member.alive){
                member.morale=CommunityLedger.clamp(member.morale+1);
                if(kind.endsWith("_RELIEF"))member.resentment=CommunityLedger.clamp(member.resentment-1);
            }
        }
        ledger.record(community,"WORLD_EVENT",kind,community.captain,null,tick,0);
        return new Festival(id,community.culture,kind,resource,credited,tick);
    }

    /** Two-phase placement reservation. Caller MUST save PENDING to disk before
     * modifying blocks. On crash, PENDING deliberately requires manual inspection
     * rather than placing a duplicate structure on the next login.
     */
    public Build reserveBuild(CommunityLedger ledger,UUID captain,String project,String dimension,
                              int x,int y,int z,long tick){
        var c=ledger.ledBy(captain);
        if(c==null||c.phase!=CommunityLedger.Phase.CALM)throw new IllegalArgumentException("Active player captain required");
        var state=ledger.civic().state(c.id);
        if(state==null||!state.completed.contains(project)||CivicDevelopment.design(c.culture).project(project)==null)
            throw new IllegalArgumentException("Project not completed for this culture");
        Build requested=new Build(project,dimension,x,y,z,Placement.PENDING,tick);
        Settlement settlement=ensureSettlement(c.id,tick);
        if(settlement.builds.containsKey(project))throw new IllegalStateException("Build already placed or pending review");
        settlement.builds.put(project,requested);
        ledger.record(c,"BUILD_RESERVED",project,captain,null,tick,0);
        return requested;
    }
    public void confirmBuild(CommunityLedger ledger,UUID community,String project,long tick){
        Settlement settlement=settlement(community);
        Build b=settlement==null?null:settlement.builds.get(project);
        if(b==null||b.placement!=Placement.PENDING)throw new IllegalStateException("Missing pending reservation");
        b.placement=Placement.PLACED;
        var c=ledger.community(community);
        ledger.record(c,"BUILD_PLACED",project,c.captain,null,tick,0);
    }
    public void validate(CommunityLedger ledger){
        if(settlements.size()>MAX_COMMUNITIES||pairs.size()>MAX_PAIRS)throw new IllegalStateException("World economy capacity");
        for(var s:settlements.values()){
            var c=ledger.community(s.community);
            if(c==null||s.lastEventAt<0||s.builds.size()>3||s.eventCount<0||s.eventCount>1000000||
               !s.lastEventKind.matches("[A-Z0-9_]{0,64}"))throw new IllegalStateException("Invalid world settlement");
            if(s.lastProductionAt<0 || (s.physicalProductionEnabled && s.warehouse==null)||
               (s.pendingProduction && (s.lastProductionAt==0||s.warehouse==null||
                   PhysicalProduction.RECIPES.stream().noneMatch(r->r.receipt().equals(s.pendingRecipe))))||
               (!s.pendingProduction&&!s.pendingRecipe.isEmpty()))
                throw new IllegalStateException("Invalid physical production authorization");
            if((s.festivalEnabled&&s.warehouse==null)||s.festivalStartedAt<0||s.festivalUntil<0||
               (s.festivalUntil!=0 && (s.festivalStartedAt==0 ||
                    s.festivalUntil!=s.festivalStartedAt+2400))||
               s.festivalAttendees.size()>24 ||
               (!s.festivalAttendees.isEmpty() && s.festivalStartedAt==0))
                throw new IllegalStateException("Invalid festival session");
            for(UUID attendee:s.festivalAttendees){
                var member=ledger.member(attendee);
                if(member==null||!s.community.equals(member.community))
                    throw new IllegalStateException("Festival attendee outside community");
            }
            if(s.autonomousTradeEnabled && s.warehouse==null)
                throw new IllegalStateException("Auto-trade enabled without a warehouse");
            if(s.buildSites.size()>3)throw new IllegalStateException("Too many approved build sites");
            for(var site:s.buildSites.entrySet()){
                if(!site.getKey().equals(site.getValue().project()) ||
                   CivicDevelopment.design(c.culture).project(site.getKey())==null)
                    throw new IllegalStateException("Invalid approved construction site");
            }
            for(var entry:s.builds.entrySet()){
                Build b=entry.getValue();
                if(!entry.getKey().equals(b.project)||CivicDevelopment.design(c.culture).project(b.project)==null||
                   ledger.civic().state(c.id)==null||!ledger.civic().state(c.id).completed.contains(b.project))
                    throw new IllegalStateException("Invalid build project ownership");
            }
        }
        Set<Warehouse> warehouseUniq=new HashSet<>();
        for(var s:settlements.values())if(s.warehouse!=null && !warehouseUniq.add(s.warehouse))
            throw new IllegalStateException("Warehouse bound to more than one community");
        for(var p:pairs.values()){
            if(p.corridor!=null){
                var from=settlement(p.first);var to=settlement(p.second);
                if(from==null||to==null||from.warehouse==null||to.warehouse==null||
                   !p.corridor.origin.equals(from.warehouse)||!p.corridor.destination.equals(to.warehouse))
                    throw new IllegalStateException("Orphan/changed physical corridor endpoint");
                p.corridor.validate();
            }
            if(ledger.community(p.first)==null||ledger.community(p.second)==null||p.lastTradeAt<0||p.lastContactAt<0||p.lastPhysicalTradeAt<0)
                throw new IllegalStateException("Orphan world trade pair");
        }
    }
}
