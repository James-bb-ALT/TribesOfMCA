package dev.arandu.tribes.politics;

import java.nio.charset.StandardCharsets;
import java.util.*;

/** Pure Java 17 domain model, independent of Forge/MCA/Townstead.
 * Deliberately does not issue physical attacks or mutate Minecraft villages.
 */
public final class CommunityLedger {
    public enum Role { CAPTAIN, FIRST_MATE, QUARTERMASTER, GUARD, CREW }
    public enum Phase { CALM, DISCONTENT, CONSPIRACY, ULTIMATUM, REBELLION, AFTERMATH }
    public enum Order { NONE, FOLLOW, HOLD, GUARD, RETREAT }
    public enum Allegiance { NEUTRAL, LOYALIST, REBEL }
    public enum Stance { ALLIED, NEUTRAL, RIVAL }
    public enum OfferKind { NONE, ALLIANCE, CULTURAL_EXCHANGE }
    public enum SocialAction { GREET, LISTEN, APOLOGIZE, THREATEN, PARLEY }
    public static final long TALK_COOLDOWN_TICKS = 600L;
    public static final long PARLEY_COOLDOWN_TICKS = 2400L;

    /** Real player-to-MCA-member rapport, not MCA hearts. Does not write MCA memories. */
    public static final class SocialBond {
        public final UUID id, npc, player;
        public int trust;
        public long availableAt, nativeAvailableAt, lastAttackBucket = -1;
        public int contacts;
        SocialBond(UUID npc, UUID player) {
            if(npc==null||player==null||npc.equals(player))throw new IllegalArgumentException("Vinculo social invalido");
            this.npc=npc;this.player=player;
            id=UUID.nameUUIDFromBytes(("tribes/social/"+npc+"/"+player).getBytes(StandardCharsets.UTF_8));
        }
    }
    public record SocialOutcome(String reaction, int trust, int resentment, int loyalty, Phase phase) { }

    public static final int BRAWL_DURATION_TICKS = 240;
    public static final long SOCIAL_COOLDOWN_TICKS = 2400L;
    public static final long ALLIANCE_OFFER_TTL = 24000L;
    public static final double PROVOCATION_CHANCE = 0.15;

    /** Temporary session combat; intentionally not resumed after world restart. */
    public static final class Brawl {
        public final UUID first, second;
        public final long begun, expires;
        Brawl(UUID a, UUID b, long tick) {first=a;second=b;begun=tick;expires=tick+BRAWL_DURATION_TICKS;}
        public UUID other(UUID id) {return first.equals(id)?second:second.equals(id)?first:null;}
    }

    /** Persistent diplomatic score: [-100,+100]. Only bilateral offers create alliances. */
    public static final class Relation {
        public final UUID id, first, second;
        public int trust;
        public UUID offeredBy, peaceOfferedBy;
        /** Distinguish an exchange proposal from a treaty; old untyped offers are rejected. */
        public OfferKind offerKind = OfferKind.NONE;
        public long offeredUntil, peaceOfferedUntil, lastIncidentBucket = -1;
        public Relation(UUID a, UUID b) {
            if(a==null||b==null||a.equals(b))throw new IllegalArgumentException("Comunidades distintas sao necessarias");
            if(a.toString().compareTo(b.toString())<=0){first=a;second=b;}
            else {first=b;second=a;}
            id=UUID.nameUUIDFromBytes(("tribes/diplomacy/"+first+"/"+second).getBytes(StandardCharsets.UTF_8));
        }
        public Stance stance(){return trust>=50?Stance.ALLIED:trust<=-50?Stance.RIVAL:Stance.NEUTRAL;}
        public boolean includes(UUID community){return first.equals(community)||second.equals(community);}
    }

    public static final class Member {
        public final UUID id;
        public UUID community;
        public Role role = Role.CREW;
        public Order order = Order.NONE;
        public Allegiance allegiance = Allegiance.NEUTRAL;
        public int loyalty = 50, resentment = 0, respect = 50, ambition = 50, fear = 10, morale = 55;
        public boolean alive = true;
        /** Last identified murderer of an ally; moral grudge, not a forced AI attack. */
        public UUID grudgeAgainst;
        public long socialCooldownUntil, nextPlayerTalkAt;
        public final Set<UUID> knowledge = new LinkedHashSet<>();
        Member(UUID id, UUID community) { this.id = Objects.requireNonNull(id); this.community = community; }
    }

    public static final class Event {
        public final UUID id, actor, target;
        public final String type, cause;
        public final long tick;
        public final int severity;
        Event(UUID id, String type, String cause, UUID actor, UUID target, long tick, int severity) {
            this.id=id; this.type=type; this.cause=cause; this.actor=actor; this.target=target;
            this.tick=tick; this.severity=clamp(severity);
        }
    }

    public static final class Community {
        public final UUID id;
        public final String culture;
        public String origin;
        public UUID captain;
        public boolean playerCaptain;
        public UUID firstMate, quartermaster, rebelLeader, lastDeposedCaptain;
        public Phase phase = Phase.CALM;
        public long phaseSince, cooldownUntil, safeDepartureUntil;
        public final Set<UUID> members = new LinkedHashSet<>();
        public final Deque<Event> events = new ArrayDeque<>();
        Community(UUID id, String culture, String origin) {
            this.id=Objects.requireNonNull(id); this.culture=Objects.requireNonNull(culture); this.origin=Objects.requireNonNull(origin);
        }
    }

    private final Map<UUID,Community> communities = new LinkedHashMap<>();
    private final Map<UUID,Member> members = new LinkedHashMap<>();
    private final Map<UUID,Brawl> brawlsByMember = new HashMap<>();
    private final Map<UUID,Relation> relations = new LinkedHashMap<>();
    private final Map<UUID,SocialBond> socialBonds = new LinkedHashMap<>();
    private final CivicDevelopment civic = new CivicDevelopment();
    public CivicDevelopment civic(){return civic;}
    private final WorldDynamics world = new WorldDynamics();
    public WorldDynamics world(){return world;}
    void worldChanged(){dirty=true;}
    private boolean dirty;
    public boolean isDirty() { return dirty; }
    public void clearDirty() { dirty=false; }
    public Collection<Community> communities() { return Collections.unmodifiableCollection(communities.values()); }
    public Collection<Member> members() { return Collections.unmodifiableCollection(members.values()); }
    public Community community(UUID id) { return communities.get(id); }
    public Member member(UUID id) { return members.get(id); }
    public Community membership(UUID member) { Member m=members.get(member); return m==null?null:communities.get(m.community); }
    public boolean free(UUID npc) { return !members.containsKey(npc); }
    public Collection<Relation> relations() {return Collections.unmodifiableCollection(relations.values());}
    public Collection<SocialBond> socialBonds(){return Collections.unmodifiableCollection(socialBonds.values());}
    public SocialBond socialBond(UUID npc, UUID player){
        if(npc==null||player==null||npc.equals(player))return null;
        return socialBonds.get(new SocialBond(npc,player).id);
    }
    /** 0.7.0 civic professions and community development use the SAME atomic
     * politics save as leadership/relations; never consume real Minecraft items. */
    public boolean civicAssign(UUID captain, UUID npc, String job, long tick){
        Community c=ledBy(captain);
        if(c==null)throw new IllegalStateException("Voce nao lidera uma comunidade");
        Member m=members.get(npc);
        if(m==null||!m.alive||!c.id.equals(m.community)||m.role!=Role.CREW)
            throw new IllegalArgumentException("Apenas moradores vivos, sem cargo de oficial, da sua comunidade");
        if(civic.assign(c.id,c.culture,npc,job,tick)){dirty=true;return true;}
        return false;
    }
    public boolean civicStart(UUID captain,String project,long tick){
        Community c=ledBy(captain);
        if(c==null)throw new IllegalStateException("Voce nao lidera uma comunidade");
        if(c.phase!=Phase.CALM)throw new IllegalStateException("Projeto bloqueado durante conflito politico");
        if(civic.chooseProject(c.id,c.culture,project,tick)){dirty=true;return true;}
        return false;
    }
    private Set<UUID> civicEligible(Community c,Collection<UUID> loaded){
        LinkedHashSet<UUID> eligible=new LinkedHashSet<>();
        for(UUID id:loaded){
            Member m=members.get(id);
            if(m!=null && m.alive && c.id.equals(m.community) && m.role==Role.CREW && m.allegiance!=Allegiance.REBEL)
                eligible.add(id);
        }
        return eligible;
    }
    public boolean civicAutoAssign(UUID community,Collection<UUID> loaded,long tick){
        return civicAutoAssign(community,loaded,Map.of(),tick);
    }
    public boolean civicAutoAssign(UUID community,Collection<UUID> loaded,
                                   Map<UUID,CivicDevelopment.Resource> specialties,long tick){
        Community c=communities.get(community);
        if(c==null||c.phase!=Phase.CALM||loaded.isEmpty())return false;
        if(civic.autoAssign(c.id,c.culture,civicEligible(c,loaded),specialties,tick)){dirty=true;return true;}
        return false;
    }
    /** Virtual resources accumulate only when live, eligible workers are observed
     * in loaded chunks. At most one cycle is credited per invocation. */
    public CivicDevelopment.Project civicWork(UUID community,Collection<UUID> loaded,long tick){
        Community c=communities.get(community);
        if(c==null||c.phase!=Phase.CALM||loaded.isEmpty())return null;
        Set<UUID> eligible=civicEligible(c,loaded);
        var state=civic.state(community);
        if(state==null||eligible.isEmpty()||state.completed.size()>=CivicDevelopment.design(c.culture).projects().size()
            ||tick<state.lastCycle+CivicDevelopment.CYCLE_TICKS)return null;
        CivicDevelopment.Project complete=civic.work(c.id,c.culture,eligible,tick);
        dirty=true;
        if(complete!=null){
            for(UUID id:c.members){
                Member m=members.get(id);
                if(m!=null&&m.alive){m.morale=clamp(m.morale+4);m.resentment=clamp(m.resentment-2);}
            }
            record(c,"CIVIC_PROJECT_COMPLETED",complete.id(),null,null,tick,5);
        }
        return complete;
    }
    private SocialBond getOrCreateBond(UUID npc,UUID player){
        SocialBond pair=socialBond(npc,player);
        if(pair!=null)return pair;
        if(socialBonds.size()>=30000)throw new IllegalArgumentException("Limite de relacoes sociais atingido");
        pair=new SocialBond(npc,player);socialBonds.put(pair.id,pair);dirty=true;return pair;
    }
    /** Only existing, independently witnessed facts may be presented as rumors. */
    public List<Event> knownRumors(UUID npc,int limit){
        Member m=members.get(npc);Community c=membership(npc);
        if(m==null||c==null||!m.alive||limit<1)return List.of();
        var result=new ArrayList<Event>();
        for(var it=c.events.descendingIterator();it.hasNext() && result.size()<Math.min(20,limit);){
            Event e=it.next();if(m.knowledge.contains(e.id))result.add(e);
        }
        return List.copyOf(result);
    }
    /** Interactive conversations are invoked by a real player, on a loaded, nearby adult MCA resident.
     * The Forge adapter authenticates identity/proximity and reads MCA hearts; the domain is deterministic.
     * No fake hearts, no direct writes into MCA/Conversations memories, no client-authoritative packets.
     */
    public SocialOutcome talk(UUID player,UUID npc,SocialAction action,long tick,Integer mcaHearts,String personality){
        if(player==null||npc==null||action==null||player.equals(npc)||tick<0)
            throw new IllegalArgumentException("Conversa invalida");
        Member m=members.get(npc);Community c=membership(npc);
        if(m==null||!m.alive||c==null||!CultureCatalog.supports(c.culture))
            throw new IllegalArgumentException("O interlocutor nao pertence a uma das seis comunidades MCA");
        boolean captain=c.playerCaptain&&player.equals(c.captain);
        if((action==SocialAction.APOLOGIZE||action==SocialAction.THREATEN||action==SocialAction.PARLEY)&&!captain)
            throw new IllegalArgumentException("Somente o capitao pode negociar, pedir desculpas ou intimidar a tripulacao");
        if(action==SocialAction.PARLEY && c.phase!=Phase.DISCONTENT && c.phase!=Phase.CONSPIRACY && c.phase!=Phase.ULTIMATUM)
            throw new IllegalArgumentException("Nao ha descontentamento ou ultimato ativo");
        if(action==SocialAction.APOLOGIZE && m.resentment<=0)
            throw new IllegalArgumentException("Este tripulante nao possui ressentimento a reparar");
        SocialBond bond=socialBond(npc,player);
        if(tick<m.nextPlayerTalkAt || bond!=null && tick<bond.availableAt)
            throw new IllegalArgumentException("Conversa em intervalo de recuperacao");
        if(action==SocialAction.PARLEY && mcaHearts==null)
            throw new IllegalArgumentException("MCA hearts indisponiveis: negociacao recusada sem fabricar dados");
        bond=getOrCreateBond(npc,player);
        String result;
        switch(action){
            case GREET -> {
                bond.trust=Math.min(100,bond.trust+(player.equals(m.grudgeAgainst)?0:(mcaHearts!=null&&mcaHearts>=20?3:1)));
                m.morale=clamp(m.morale+1);
                result=player.equals(m.grudgeAgainst)||m.resentment>=65?"greet_hostile":"greet";
            }
            case LISTEN -> {
                bond.trust=Math.min(100,bond.trust+(player.equals(m.grudgeAgainst)?0:2));
                if(captain && m.resentment>0)m.resentment=clamp(m.resentment-2);
                result=m.resentment>=65?"listen_resentment":c.phase==Phase.ULTIMATUM?"listen_ultimatum":"listen";
            }
            case APOLOGIZE -> {
                // An apology is useful but cannot erase serious captain abuse instantly.
                int healing=(mcaHearts!=null && mcaHearts<0)?5:12;
                m.resentment=clamp(m.resentment-healing);
                m.loyalty=clamp(m.loyalty+2);
                m.fear=clamp(m.fear-4);
                bond.trust=Math.min(100,bond.trust+6);
                record(c,"CAPTAIN_APOLOGIZED","REPARATION",player,npc,tick,20);
                result="apology";
            }
            case THREATEN -> {
                m.resentment=clamp(m.resentment+12);
                m.loyalty=clamp(m.loyalty-6);
                m.fear=clamp(m.fear+10);
                m.morale=clamp(m.morale-4);
                bond.trust=Math.max(-100,bond.trust-15);
                record(c,"CAPTAIN_THREATENED","INTIMIDATION",player,npc,tick,65);
                result="threat";
            }
            case PARLEY -> {
                int threshold=personality!=null && (personality.endsWith("grumpy")||personality.endsWith("crabby"))?50:40;
                boolean accepted=mcaHearts>=threshold && bond.trust>=-10 && m.fear<80 && m.resentment>=15;
                if(accepted){
                    m.resentment=clamp(m.resentment-26);
                    m.loyalty=clamp(m.loyalty+8);
                    m.morale=clamp(m.morale+6);
                    bond.trust=Math.min(100,bond.trust+12);
                    record(c,"PARLEY_ACCEPTED","CAPTAIN_NEGOTIATION",player,npc,tick,40);
                    result="parley_accepted";
                    if(agitators(c).size()<2 && c.phase==Phase.ULTIMATUM){
                        c.phase=Phase.AFTERMATH;c.phaseSince=tick;c.cooldownUntil=tick+1200;
                        resetAllegiance(c);
                        record(c,"MUTINY_AVERTED","PEACEFUL_NEGOTIATION",player,null,tick,55);
                    }
                }else{
                    m.resentment=clamp(m.resentment+3);
                    bond.trust=Math.max(-100,bond.trust-2);
                    record(c,"PARLEY_REJECTED","INSUFFICIENT_TRUST",player,npc,tick,30);
                    result="parley_rejected";
                }
            }
            default -> throw new IllegalArgumentException("Acao social indisponivel");
        }
        bond.contacts=Math.min(10000,bond.contacts+1);
        bond.availableAt=tick+(action==SocialAction.PARLEY?PARLEY_COOLDOWN_TICKS:TALK_COOLDOWN_TICKS);
        m.nextPlayerTalkAt=tick+200;
        dirty=true;
        return new SocialOutcome(result,bond.trust,m.resentment,m.loyalty,c.phase);
    }
    /** Server-observed MCA Conversations 1.8.0 result. This is NOT an MCA hearts
     * write and never substitutes our own dialogue actions. The native addon
     * authenticates its conversation; Forge verifies the nearby, loaded MCA NPC.
     * Rate-limiting is persisted, so reloads cannot replay completed outcomes.
     */
    public boolean nativeConversation(UUID player, UUID npc, String outcome, long tick){
        if(player==null||npc==null||player.equals(npc)||outcome==null||tick<0)return false;
        Member member=members.get(npc);
        Community community=membership(npc);
        if(member==null||!member.alive||community==null||!CultureCatalog.supports(community.culture))return false;
        int trustChange=0,resentmentChange=0;
        switch(outcome){
            case "APPRECIATED" -> { trustChange=2;resentmentChange=-1; }
            case "ACCEPTED", "ENGAGED" -> trustChange=1;
            case "MISUNDERSTOOD", "RESISTED" -> trustChange=-1;
            case "REBUFFED", "BOUNDARY_CLOSED" -> trustChange=-2;
            case "HURT" -> {trustChange=-3;resentmentChange=2;}
            default -> {return false;} // QUALIFIED / session close / unknown: no reward
        }
        SocialBond bond=socialBond(npc,player);
        if(bond!=null && tick<bond.nativeAvailableAt)return false;
        bond=getOrCreateBond(npc,player);
        bond.trust=Math.max(-100,Math.min(100,bond.trust+trustChange));
        member.resentment=clamp(member.resentment+resentmentChange);
        bond.nativeAvailableAt=tick+200L;
        bond.contacts=Math.min(10000,bond.contacts+1);
        dirty=true;
        return true;
    }
    /** Witnessed assault is reflected in our own rapport, without touching MCA hearts.
     * Repeated damage callbacks within a 1-second window count as one episode.
     */
    public boolean playerAttackedMember(UUID player,UUID npc,long tick){
        if(player==null||npc==null||player.equals(npc)||tick<0)return false;
        Member m=members.get(npc);if(m==null||!m.alive)return false;
        SocialBond bond=getOrCreateBond(npc,player);long bucket=tick/20;
        if(bucket<=bond.lastAttackBucket)return false;
        bond.lastAttackBucket=bucket;bond.trust=Math.max(-100,bond.trust-20);
        bond.availableAt=Math.max(bond.availableAt,tick+TALK_COOLDOWN_TICKS);
        m.nextPlayerTalkAt=Math.max(m.nextPlayerTalkAt,tick+200);dirty=true;
        return true;
    }
    void restoreSocialBond(SocialBond bond){
        if(socialBonds.putIfAbsent(bond.id,bond)!=null)throw new IllegalStateException("Vinculo social duplicado");
    }

    public List<Relation> relationsFor(UUID community) {return relations.values().stream().filter(r->r.includes(community)).toList();}
    public Relation existingRelation(UUID a,UUID b){
        if(a==null||b==null||a.equals(b))return null;
        return relations.get(new Relation(a,b).id);
    }
    public Brawl brawl(UUID member) {return brawlsByMember.get(member);}
    public int activeBrawlCount() {return brawlsByMember.size()/2;}
    public Community ledBy(UUID player) { return communities.values().stream().filter(c->c.playerCaptain&&player.equals(c.captain)).findFirst().orElse(null); }

    public Community found(UUID captain, Collection<UUID> npcs, String culture, long tick, boolean administrator) {
        Objects.requireNonNull(captain); Objects.requireNonNull(npcs); CultureCatalog.require(culture);
        LinkedHashSet<UUID> ids = new LinkedHashSet<>(npcs);
        if (ids.size() < (administrator?1:2)) throw new IllegalArgumentException("Necessarios "+(administrator?1:2)+" membros livres distintos");
        if (ids.size() > 1024) throw new IllegalArgumentException("Tripulacao maior que 1024 membros");
        if (ids.contains(captain)) throw new IllegalArgumentException("Capitao nao pode ser NPC de sua propria lista");
        if(ledBy(captain)!=null) throw new IllegalArgumentException("Jogador ja lidera uma tripulacao");
        for(UUID id:ids) if(!free(id)) throw new IllegalArgumentException("NPC ja esta em outra tripulacao: "+id);
        UUID id=UUID.nameUUIDFromBytes(("tribes/crew/"+captain+"/"+ids.iterator().next()+"/"+tick).getBytes(StandardCharsets.UTF_8));
        if(communities.containsKey(id)) throw new IllegalStateException("Colisao de UUID de tripulacao");
        Community c=new Community(id,culture,"PLAYER_FOUNDED");c.captain=captain;c.playerCaptain=true;c.phaseSince=tick;
        communities.put(id,c);
        for(UUID npc:ids){ Member member=new Member(npc,id);members.put(npc,member);c.members.add(npc); }
        record(c,"CREW_FOUNDED","PLAYER_FOUNDATION",captain,null,tick,0);
        dirty=true;return c;
    }
    /** Backward-compatible village crew entrypoint used by pre-0.6 pirate callers. */
    /** Legacy 0.3-0.5 pirate API retained for existing callers and saves. */
    public Community villageCrew(String villageKey, Collection<UUID> discovered, long tick) {
        return villageCrew(villageKey,"tribesofmca:pirates",discovered,tick);
    }
    /** 0.5 parity: independent, persistent, adult MCA communities for all cultures.
     * Different cultures inside a village never merge; pirate origin IDs are unchanged. */
    public Community villageCrew(String villageKey,String culture,Collection<UUID> discovered,long tick){
        CultureCatalog.require(culture);
        if(villageKey==null||villageKey.isBlank()||villageKey.length()>160)return null;
        String extra="tribesofmca:pirates".equals(culture)?"":"|"+culture;
        String idPrefix="tribesofmca:pirates".equals(culture)?"tribesofmca/village/":"tribesofmca/village/"+culture+"/";
        return discoveredCrew("MCA_VILLAGE:",idPrefix,villageKey+extra,discovered,tick,
            "MCA_VILLAGE","AUTO_VILLAGE_GUARD",culture);
    }
    /** Natural / manually annotated ship group. Only explicit `pmca_origin_*` tags can
     * qualify an NPC; never assume that all nearby sailors share the same ship.
     * Ship ids are per dimension and do not collide with MCA village crews.
     */
    public Community shipCrew(String shipKey, Collection<UUID> discovered, long tick) {
        if(shipKey==null||shipKey.length()>160)return null;
        int sep=shipKey.indexOf('#');
        if(sep<=0||sep!=shipKey.lastIndexOf('#'))return null;
        String validated=ShipOrigin.key(shipKey.substring(0,sep),List.of(shipKey.substring(sep+1)));
        if(!shipKey.equals(validated))return null;
        return discoveredCrew("SHIP_ORIGIN:","tribesofmca/ship/",shipKey,discovered,tick,
            "SHIP_ORIGIN_TAG","AUTO_SHIP_GUARD","tribesofmca:pirates");
    }
    private Community discoveredCrew(String prefix,String idPrefix,String key,Collection<UUID> discovered,
                                     long tick,String foundingCause,String guardCause,String culture) {
        CultureCatalog.require(culture);
        if(key==null||key.isBlank()||discovered==null)return null;
        String origin=prefix+key;
        Community existing=communities.values().stream()
            .filter(c->origin.equals(c.origin)&&culture.equals(c.culture))
            .findFirst().orElse(null);
        List<UUID> eligible=discovered.stream().filter(Objects::nonNull).distinct()
            .filter(this::free).sorted(Comparator.comparing(UUID::toString)).limit(1024).toList();
        if(existing==null){
            if(eligible.size()<2)return null;
            UUID id=UUID.nameUUIDFromBytes((idPrefix+key).getBytes(StandardCharsets.UTF_8));
            if(communities.containsKey(id))throw new IllegalStateException("Colisao de UUID de tripulacao autonoma");
            existing=new Community(id,culture,origin);
            existing.captain=eligible.get(0);existing.playerCaptain=false;existing.phaseSince=tick;
            communities.put(id,existing);
            record(existing,"CREW_FOUNDED",foundingCause,existing.captain,null,tick,0);
        }
        int capacity=1024-existing.members.size();
        for(UUID npc:eligible){
            if(capacity--<=0)break;
            Member m=new Member(npc,existing.id);
            if(npc.equals(existing.captain))m.role=Role.CAPTAIN;
            members.put(npc,m);existing.members.add(npc);dirty=true;
        }
        if(existing.captain==null)electSuccessor(existing,tick);
        if(existing.members.size()>=3 && existing.members.stream().map(members::get)
                 .noneMatch(m->m!=null&&m.alive&&m.role==Role.GUARD)){
            for(UUID id:existing.members){
                Member m=members.get(id);
                if(m!=null&&m.alive&&m.role==Role.CREW){
                    m.role=Role.GUARD;
                    record(existing,"ROLE_ASSIGNED",guardCause,existing.captain,id,tick,0);
                    dirty=true;break;
                }
            }
        }
        return existing;
    }

    /** Assign the remaining NPC officers at an authentic Fish of Thieves seapost.
     * Only affects an NPC-led pirate ship crew; existing officers and guards are left intact.
     * Assignments use UUID order and do not commandeer player crews.
     */
    public void assignNpcOutpostOfficers(UUID crewId,long tick){
        Community c=communities.get(crewId);
        if(c==null||c.playerCaptain||!"tribesofmca:pirates".equals(c.culture)
           ||!c.origin.startsWith("SHIP_ORIGIN:"))return;
        for(Role role:List.of(Role.FIRST_MATE,Role.QUARTERMASTER)){
            if(role==Role.FIRST_MATE&&c.firstMate!=null)continue;
            if(role==Role.QUARTERMASTER&&c.quartermaster!=null)continue;
            UUID available=c.members.stream().sorted(Comparator.comparing(UUID::toString))
                .filter(id->{Member m=members.get(id);return m!=null && m.alive && m.role==Role.CREW;})
                .findFirst().orElse(null);
            if(available==null)break;
            if(role==Role.FIRST_MATE)c.firstMate=available;else c.quartermaster=available;
            members.get(available).role=role;
            record(c,"ROLE_ASSIGNED","AUTO_FOT_OUTPOST_"+role.name(),c.captain,available,tick,0);
            dirty=true;
        }
    }

    /** Operator-only in-game rescue to take an existing NPC crew from a Townstead village.
     * This is NOT the social/40-hearts claim and MUST be gated to OP permission 2.
     */
    public void forceClaimNpcCrew(UUID player, UUID memberId, long tick) {
        if(player==null||memberId==null)throw new IllegalArgumentException("Jogador/membro invalido");
        if(ledBy(player)!=null)throw new IllegalArgumentException("Voce ja e capitao");
        Community c=membership(memberId);
        if(c==null||c.playerCaptain||!CultureCatalog.supports(c.culture))
            throw new IllegalArgumentException("Morador nao pertence a comunidade NPC de uma das seis culturas");
        UUID previous=c.captain;
        Member old=previous==null?null:members.get(previous);
        if(old!=null && old.role==Role.CAPTAIN)old.role=Role.CREW;
        c.captain=player;c.playerCaptain=true;c.lastDeposedCaptain=previous;
        c.phase=Phase.CALM;c.phaseSince=tick;c.cooldownUntil=tick+1200;
        resetAllegiance(c);
        record(c,"CAPTAIN_FORCE_CLAIMED","OP_OVERRIDE",player,previous,tick,0);
        dirty=true;
    }

    /** Rule from the original Pirate captain-claim design: majority of current adult crew
     * with >=40 MCA hearts for the claimant. This core cannot manufacture the hearts;
     * caller must provide a complete, authoritative per-villager MCA reading.
     * Not exposed to players until the Forge MCA relationship adapter is tested.
     */
    /** Safe partial election: unloaded villagers ABSTAIN instead of inventing hearts.
     * At least two thirds must actually vote; approving voters must exceed half of
     * ALL registered living adults. Forge must authenticate each vote as an actual
     * loaded, adult MCA NPC with a readable hearts record for claimant.
     */
    public void claimWithQuorum(UUID claimant,UUID communityId,Map<UUID,Integer> heartsByMember,long tick){
        if(claimant==null||communityId==null||heartsByMember==null)throw new IllegalArgumentException("Votacao invalida");
        if(ledBy(claimant)!=null)throw new IllegalArgumentException("Jogador ja e capitao");
        Community c=communities.get(communityId);
        if(c==null||c.playerCaptain||c.captain==null||c.phase==Phase.REBELLION||c.phase==Phase.ULTIMATUM)
            throw new IllegalArgumentException("Comunidade NPC indisponivel para votacao");
        List<UUID> eligible=c.members.stream().filter(id->{Member m=members.get(id);return m!=null&&m.alive;}).toList();
        int quorum=Math.max(2,(eligible.size()*2+2)/3);
        if(eligible.size()<2||heartsByMember.size()<quorum)throw new IllegalArgumentException("Quorum insuficiente: pelo menos dois tercos dos adultos precisam estar carregados");
        if(!eligible.containsAll(heartsByMember.keySet())||heartsByMember.values().stream().anyMatch(Objects::isNull))
            throw new IllegalArgumentException("Voto MCA ausente ou eleitor nao pertence a comunidade");
        long approved=heartsByMember.entrySet().stream().filter(e->{Member m=members.get(e.getKey());return e.getValue()>=40 && m.loyalty>=30 && m.resentment<65;}).count();
        if(approved<=eligible.size()/2)throw new IllegalArgumentException("Sem maioria absoluta dos membros registrados (40 hearts)");
        installPlayerCaptain(c,claimant,tick);
    }

    private void installPlayerCaptain(Community c,UUID claimant,long tick){
        UUID old=c.captain;Member previous=members.get(old);
        if(previous!=null&&previous.role==Role.CAPTAIN)previous.role=Role.CREW;
        c.captain=claimant;c.playerCaptain=true;c.lastDeposedCaptain=old;
        c.phase=Phase.CALM;c.phaseSince=tick;c.cooldownUntil=tick+1200;
        resetAllegiance(c);record(c,"CAPTAIN_CLAIMED","MCA_MAJORITY",claimant,old,tick,0);dirty=true;
    }
    public void claim(UUID claimant, UUID communityId, Map<UUID,Integer> heartsByMember, long tick) {
        if(claimant==null || communityId==null || heartsByMember==null)throw new IllegalArgumentException("Argumentos de claim invalidos");
        if(ledBy(claimant)!=null)throw new IllegalArgumentException("Jogador ja e capitao");
        Community c=communities.get(communityId);
        if(c==null||c.playerCaptain||c.captain==null)throw new IllegalArgumentException("Crew NPC nao encontrada ou indisponivel");
        if(c.phase==Phase.REBELLION || c.phase==Phase.ULTIMATUM)throw new IllegalArgumentException("Nao assumir crew durante motim ativo");
        List<UUID> eligible=c.members.stream().filter(id->{Member m=members.get(id);return m!=null && m.alive;}).toList();
        if(eligible.size()<2)throw new IllegalArgumentException("Claim exige dois tripulantes vivos");
        if(!heartsByMember.keySet().containsAll(eligible))throw new IllegalArgumentException("Leitura MCA hearts incompleta: recusado");
        int approved=0;
        for(UUID id:eligible){int hearts=heartsByMember.get(id)==null?Integer.MIN_VALUE:heartsByMember.get(id);
            Member m=members.get(id);
            if(hearts>=40 && m.loyalty>=30 && m.resentment<65) approved++;
        }
        if(approved*2<eligible.size())throw new IllegalArgumentException("Claim rejeitado por falta de maioria com 40 hearts");
        UUID old=c.captain;Member previous=members.get(old);if(previous!=null && previous.role==Role.CAPTAIN)previous.role=Role.CREW;
        c.captain=claimant;c.playerCaptain=true;c.lastDeposedCaptain=old;
        c.phase=Phase.CALM;c.phaseSince=tick;c.cooldownUntil=tick+1200;
        resetAllegiance(c);
        record(c,"CAPTAIN_CLAIMED","MCA_HEARTS_VOTE",claimant,old,tick,50);
        dirty=true;
    }

    /** Rumors carry a real event ID, never a free-floating generated accusation.
     * A member must know the event, both must belong to the same crew, and listeners
     * only process it once. Member knowledge is bounded to 512 IDs.
     */
    public boolean shareRumor(UUID speaker, UUID listener, UUID eventId, long tick){
        if(speaker==null||listener==null||eventId==null||speaker.equals(listener))return false;
        Member from=members.get(speaker),to=members.get(listener);
        if(from==null||to==null||!from.alive||!to.alive||!from.community.equals(to.community)||!from.knowledge.contains(eventId))return false;
        Community c=membership(speaker);if(c==null)return false;
        Event original=c.events.stream().filter(e->e.id.equals(eventId)).findFirst().orElse(null);
        if(original==null||!learn(to,eventId))return false;
        if("ASSAULT".equals(original.type) && "CAPTAIN_ATTACK".equals(original.cause)){
            to.resentment=clamp(to.resentment+6);to.loyalty=clamp(to.loyalty-3);
        }
        dirty=true;
        return true;
    }

    /** Cross-cultural recruitment requires explicit policy; ordinary recruiting is same-culture. */
    public void recruit(UUID captain,UUID npc,String npcCulture,long tick){
        Community c=ledBy(captain);
        if(c==null)throw new IllegalArgumentException("Jogador nao lidera uma comunidade");
        if(!c.culture.equals(CultureCatalog.require(npcCulture).id()))
            throw new IllegalArgumentException("Recrutamento automatico nao mistura culturas: use diplomacia");
        recruit(captain,npc,tick);
    }
    public void recruit(UUID captain, UUID npc, long tick) {
        Community c=ledBy(captain);
        if(c==null)throw new IllegalArgumentException("Jogador nao comanda tripulacao");
        if(!free(npc))throw new IllegalArgumentException("NPC ja pertence a uma tripulacao");
        if(c.members.size()>=1024)throw new IllegalArgumentException("Tripulacao atingiu limite de 1024 membros");
        Member m=new Member(npc,c.id);members.put(npc,m);c.members.add(npc);
        record(c,"MEMBER_RECRUITED","RECRUITED",captain,npc,tick,0);dirty=true;
    }
    public void order(UUID captain, Order order, long tick) {
        Community c=ledBy(captain);if(c==null)throw new IllegalArgumentException("Jogador nao comanda tripulacao");
        for(UUID id:c.members){Member m=members.get(id);if(m!=null&&m.alive)m.order=order;}
        record(c,"ORDER_GIVEN",order.name(),captain,null,tick,0);dirty=true;
    }
    public void appoint(UUID captain, UUID npc, Role role, long tick) {
        Community c=ledBy(captain);if(c==null)throw new IllegalArgumentException("Jogador nao comanda tripulacao");
        Member m=members.get(npc);if(m==null||!c.id.equals(m.community)||!m.alive)throw new IllegalArgumentException("Membro nao pertence a tripulacao");
        if(role!=Role.FIRST_MATE&&role!=Role.QUARTERMASTER&&role!=Role.GUARD&&role!=Role.CREW)throw new IllegalArgumentException("Cargo invalido");
        // Remove prior occupancy first: a single NPC cannot be first mate and quartermaster.
        if(npc.equals(c.firstMate))c.firstMate=null;
        if(npc.equals(c.quartermaster))c.quartermaster=null;
        if(role==Role.FIRST_MATE){
            if(c.firstMate!=null&&members.containsKey(c.firstMate))members.get(c.firstMate).role=Role.CREW;
            c.firstMate=npc;
        } else if(role==Role.QUARTERMASTER){
            if(c.quartermaster!=null&&members.containsKey(c.quartermaster))members.get(c.quartermaster).role=Role.CREW;
            c.quartermaster=npc;
        }
        m.role=role;record(c,"ROLE_APPOINTED",role.name(),captain,npc,tick,0);dirty=true;
    }

    /** One causal event is counted only once per witness. Repeated hit callbacks do not duplicate knowledge. */
    public void assault(UUID victim, UUID attacker, Collection<UUID> witnesses, long tick) {
        if(victim==null||attacker==null||victim.equals(attacker))return;
        Member m=members.get(victim);if(m==null||!m.alive)return;
        Community c=membership(victim);if(c==null)return;
        long window=tick/20;
        UUID eid=UUID.nameUUIDFromBytes(("tribes/assault/"+c.id+"/"+victim+"/"+attacker+"/"+window).getBytes(StandardCharsets.UTF_8));
        if(!learn(m,eid))return;
        boolean captain=attacker.equals(c.captain);
        m.resentment=clamp(m.resentment+(captain?22:8));m.loyalty=clamp(m.loyalty-(captain?14:3));
        for(UUID w:witnesses){
            Member observer=members.get(w);
            if(observer==null||!observer.alive||!c.id.equals(observer.community)||w.equals(victim)||w.equals(attacker)||!learn(observer,eid))continue;
            if(captain){observer.resentment=clamp(observer.resentment+8);observer.loyalty=clamp(observer.loyalty-4);}
        }
        recordUnique(c,eid,"ASSAULT",captain?"CAPTAIN_ATTACK":"OUTSIDER_ATTACK",attacker,victim,tick,captain?70:30);
        dirty=true;
    }
    /** Bounded social encounter: one 15% roll per eligible two-person meeting, with a
     * 120-second cooldown for BOTH sides regardless of whether the roll succeeds.
     * The caller verifies actual proximity, adulthood and line-of-sight in Forge.
     */
    public boolean tryProvocation(UUID actor,UUID target,long tick,double draw) {
        if(!Double.isFinite(draw)||draw<0||draw>=1)throw new IllegalArgumentException("Roll precisa estar em [0,1)");
        if(actor==null||target==null||actor.equals(target)||tick<0)return false;
        Member a=members.get(actor),b=members.get(target);
        if(a==null||b==null||!a.alive||!b.alive||!a.community.equals(b.community))return false;
        Community c=membership(actor);
        if(c==null||c.phase==Phase.REBELLION||c.phase==Phase.ULTIMATUM||c.phase==Phase.AFTERMATH)return false;
        if(actor.equals(c.captain)||target.equals(c.captain)||brawl(actor)!=null||brawl(target)!=null)return false;
        if(tick<a.socialCooldownUntil||tick<b.socialCooldownUntil)return false;
        a.socialCooldownUntil=tick+SOCIAL_COOLDOWN_TICKS;
        b.socialCooldownUntil=tick+SOCIAL_COOLDOWN_TICKS;
        dirty=true;
        if(draw>=PROVOCATION_CHANCE)return false;
        a.resentment=clamp(a.resentment+4);
        b.resentment=clamp(b.resentment+9);
        a.morale=clamp(a.morale-2);b.morale=clamp(b.morale-3);
        Brawl fight=new Brawl(actor,target,tick);
        brawlsByMember.put(actor,fight);brawlsByMember.put(target,fight);
        record(c,"PROVOCATION","CREW_DISPUTE",actor,target,tick,15);
        return true;
    }
    public void endBrawl(UUID member,long tick,String reason){
        Brawl fight=brawlsByMember.remove(member);
        if(fight==null)return;
        brawlsByMember.remove(fight.first);brawlsByMember.remove(fight.second);
        Community c=membership(fight.first);
        if(c!=null)record(c,"BRAWL_ENDED",reason==null?"STOPPED":reason,fight.first,fight.second,tick,10);
        dirty=true;
    }
    private Relation relationOf(UUID a,UUID b) {
        if(!communities.containsKey(a)||!communities.containsKey(b)||a.equals(b))
            throw new IllegalArgumentException("Duas comunidades existentes e distintas sao necessarias");
        Relation r=new Relation(a,b);return relations.computeIfAbsent(r.id,ignored->r);
    }
    private Community playerCommunity(UUID captain){
        Community c=ledBy(captain);
        if(c==null)throw new IllegalArgumentException("Jogador nao e capitao de uma comunidade");
        return c;
    }
    public void offerAlliance(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain);
        Community foreign=communities.get(otherCommunity);
        if(foreign==null||foreign.captain==null||mine.id.equals(foreign.id))
            throw new IllegalArgumentException("Alvo precisa ser outra comunidade com lider registrado");
        Relation r=relationOf(mine.id,foreign.id);
        if(r.trust<=-50)throw new IllegalArgumentException("Resolva primeiro a rivalidade diplomatica");
        if(r.stance()==Stance.ALLIED)throw new IllegalArgumentException("Comunidades ja sao aliadas");
        r.offeredBy=mine.id;r.offerKind=OfferKind.ALLIANCE;
        r.offeredUntil=tick+ALLIANCE_OFFER_TTL;dirty=true;
    }
    public void acceptAlliance(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain);
        Relation r=existingRelation(mine.id,otherCommunity);
        if(r==null||r.offeredBy==null||r.offerKind!=OfferKind.ALLIANCE
           ||r.offeredBy.equals(mine.id)||!r.offeredBy.equals(otherCommunity)
           ||tick>=r.offeredUntil||!communities.containsKey(otherCommunity))
            throw new IllegalArgumentException("Nenhuma proposta valida desta comunidade");
        Community source=communities.get(otherCommunity);
        if(source.captain==null)throw new IllegalArgumentException("Proponente perdeu a lideranca");
        r.trust=65;r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;dirty=true;
        record(mine,"ALLIANCE_ACCEPTED","BILATERAL_TREATY",captain,source.captain,tick,0);
        record(source,"ALLIANCE_ACCEPTED","BILATERAL_TREATY",captain,source.captain,tick,0);
    }
    /** Player captain seeks a cultural exchange. Both settlements must be represented
     * by different supported cultures; invitation is bilateral and expires in 1 day.
     * Never writes MCA Kingdoms/Capitals ownership, territory or diplomacy. */
    public void offerCulturalExchange(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain),other=communities.get(otherCommunity);
        if(other==null||mine.id.equals(other.id)||!CultureCatalog.supports(other.culture)
                ||mine.culture.equals(other.culture))throw new IllegalArgumentException("Intercambio exige duas comunidades de culturas diferentes");
        if(other.captain==null)throw new IllegalArgumentException("Intercambio exige lider ativo em ambas as comunidades");
        Relation relation=relationOf(mine.id,other.id);
        if(relation.trust<=-50)throw new IllegalArgumentException("Primeiro resolva a rivalidade");
        relation.offeredBy=mine.id;relation.offerKind=OfferKind.CULTURAL_EXCHANGE;
        relation.offeredUntil=tick+ALLIANCE_OFFER_TTL;dirty=true;
        record(mine,"CULTURAL_EXCHANGE_PROPOSED","INTERCULTURAL_DIPLOMACY",captain,otherCommunity,tick,0);
    }
    public void acceptCulturalExchange(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain),other=communities.get(otherCommunity);
        if(other==null||mine.culture.equals(other.culture))throw new IllegalArgumentException("Intercambio intercultural exige culturas diferentes");
        Relation relation=existingRelation(mine.id,otherCommunity);
        if(relation==null||relation.offerKind!=OfferKind.CULTURAL_EXCHANGE
           ||!otherCommunity.equals(relation.offeredBy)||tick>=relation.offeredUntil)
            throw new IllegalArgumentException("Proposta de intercambio inexistente ou expirada");
        if(other.captain==null)throw new IllegalArgumentException("A outra comunidade perdeu a lideranca");
        relation.trust=Math.min(100,Math.max(relation.trust,35));
        relation.offeredBy=null;relation.offerKind=OfferKind.NONE;relation.offeredUntil=0;dirty=true;
        record(mine,"CULTURAL_EXCHANGE_ACCEPTED","INTERCULTURAL_DIPLOMACY",captain,other.captain,tick,0);
        record(other,"CULTURAL_EXCHANGE_ACCEPTED","INTERCULTURAL_DIPLOMACY",captain,other.captain,tick,0);
    }
    /** Trust and events in own ledger only. Foreign government mods remain authoritative. */
    public boolean hasInterculturalContact(UUID a,UUID b){
        Community first=communities.get(a),second=communities.get(b);
        if(first==null||second==null||first.culture.equals(second.culture))return false;
        Relation relation=existingRelation(a,b);
        return relation!=null&&relation.trust>=35;
    }
    /** Physical NPC-to-NPC encounter, independently verified by Forge adapter.
     * Raises local community familiarity only; never grants a foreign Kingdoms treaty. */
    boolean recordNpcContact(UUID a,UUID b,long tick){
        Community first=communities.get(a),second=communities.get(b);
        if(first==null||second==null||first.playerCaptain||second.playerCaptain||
           first.captain==null||second.captain==null||first.culture.equals(second.culture))return false;
        Relation r=relationOf(a,b);
        if(r.trust<0||r.trust>=35)return false;
        r.trust=Math.min(35,r.trust+5);
        record(first,"CULTURAL_CONTACT","NPC_NEIGHBORS",first.captain,second.captain,tick,0);
        record(second,"CULTURAL_CONTACT","NPC_NEIGHBORS",second.captain,first.captain,tick,0);
        return true;
    }

    /** Records an emissary cultural gift between two distinct communities.
     * Goodwill never bypasses bilateral alliance consent (trust capped at 45). */
    public int recordEmissaryGift(UUID sourceCommunityId, UUID targetCommunityId, UUID actor, String propId, long tick) {
        Community source = communities.get(sourceCommunityId);
        Community target = communities.get(targetCommunityId);
        if (source == null || target == null || source.id.equals(target.id) || tick < 0) {
            throw new IllegalArgumentException("Comunidades emissarias invalidas");
        }
        Relation r = relationOf(source.id, target.id);
        int gain = r.trust < 0 ? 20 : 15;
        r.trust = Math.min(45, r.trust + gain);
        dirty = true;
        String cause = propId == null ? "EMISSARY_GIFT" : propId;
        record(source, "EMISSARY_GIFT", cause, actor, target.id, tick, 0);
        record(target, "EMISSARY_GIFT", cause, actor, source.id, tick, 0);
        return r.trust;
    }

    /** Logs a real intercultural traveler arrival in both community chronicles. */
    public boolean recordTravelerVisit(UUID visitorCommunityId, UUID hostCommunityId, UUID visitorNpc, UUID hostNpc, long tick) {
        Community visitor = communities.get(visitorCommunityId);
        Community host = communities.get(hostCommunityId);
        if (visitor == null || host == null || visitor.id.equals(host.id) || visitor.culture.equals(host.culture)) {
            return false;
        }
        recordNpcContact(visitor.id, host.id, tick);
        record(host, "TRAVELER_VISIT", visitor.culture, visitorNpc, hostNpc, tick, 0);
        dirty = true;
        return true;
    }

    /** Records player defense of a settlement: boosts local villager trust and logs event. */
    public boolean recordDefenseAction(UUID npc, UUID player, int trustGain, long tick) {
        if (npc == null || player == null || npc.equals(player) || tick < 0) return false;
        Community c = membership(npc);
        if (c == null) return false;
        Member m = members.get(npc);
        if (m == null || !m.alive) return false;
        SocialBond bond = getOrCreateBond(npc, player);
        bond.trust = Math.min(100, bond.trust + Math.max(1, Math.min(10, trustGain)));
        m.morale = clamp(m.morale + 1);
        record(c, "VILLAGE_DEFENDED", "PLAYER_PROTECTION", player, npc, tick, 0);
        dirty = true;
        return true;
    }
    public void denounce(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain);
        if(otherCommunity==null||mine.id.equals(otherCommunity)||!communities.containsKey(otherCommunity))
            throw new IllegalArgumentException("Comunidade diplomatica de destino inexistente");
        Relation r=relationOf(mine.id,otherCommunity);
        r.trust=-60;r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;r.peaceOfferedBy=null;r.peaceOfferedUntil=0;dirty=true;
        record(mine,"RIVALRY_DECLARED","CAPTAIN_ORDER",captain,otherCommunity,tick,35);
    }
    /** Legacy /peace now sends an expiring offer; NEVER changes shared trust alone. */
    public void signPeace(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain);
        Relation r=existingRelation(mine.id,otherCommunity);
        if(r==null||r.stance()!=Stance.RIVAL||!communities.containsKey(otherCommunity))
            throw new IllegalArgumentException("Rivalidade nao encontrada");
        r.peaceOfferedBy=mine.id;r.peaceOfferedUntil=tick+ALLIANCE_OFFER_TTL;dirty=true;
        record(mine,"PEACE_OFFERED","AWAITING_OTHER_LEADER",captain,otherCommunity,tick,0);
    }
    public void acceptPeace(UUID captain,UUID otherCommunity,long tick){
        Community mine=playerCommunity(captain);
        Relation r=existingRelation(mine.id,otherCommunity);
        if(r==null||r.stance()!=Stance.RIVAL||!otherCommunity.equals(r.peaceOfferedBy)
           ||tick>=r.peaceOfferedUntil||!communities.containsKey(otherCommunity))
            throw new IllegalArgumentException("Nenhuma proposta bilateral de paz valida");
        Community other=communities.get(otherCommunity);
        if(!other.playerCaptain||other.captain==null)throw new IllegalArgumentException("Lider estrangeiro indisponivel");
        finalizePeace(r,mine,other,captain,other.captain,tick,"BILATERAL_PEACE");
    }
    private void finalizePeace(Relation r,Community a,Community b,UUID actor,UUID otherLeader,long tick,String cause){
        r.trust=0;r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;
        r.peaceOfferedBy=null;r.peaceOfferedUntil=0;dirty=true;
        record(a,"PEACE_SIGNED",cause,actor,otherLeader,tick,0);
        record(b,"PEACE_SIGNED",cause,actor,otherLeader,tick,0);
    }
    /** NPC autonomous response is deliberately conservative: an actual previously
     * recorded rival NPC crew can consider a real offer after >=1 in-game day
     * without a known foreign assault; never fabricates a new relationship.
     */
    public int evaluateNpcPeace(long tick){
        if(tick<0)return 0;
        int accepted=0,seen=0;
        for(Relation r:relations.values()){
            if(++seen>1000)break;
            if(r.peaceOfferedBy==null||tick>=r.peaceOfferedUntil||r.stance()!=Stance.RIVAL)continue;
            Community proposer=communities.get(r.peaceOfferedBy);
            UUID receiverId=r.first.equals(r.peaceOfferedBy)?r.second:r.first;
            Community receiver=communities.get(receiverId);
            if(proposer==null||receiver==null||receiver.playerCaptain||receiver.captain==null||!receiver.members.contains(receiver.captain))continue;
            // No peace in the same game day as a documented hostile hit.
            if(r.lastIncidentBucket>=0 && tick-r.lastIncidentBucket*200<24000)continue;
            finalizePeace(r,receiver,proposer,receiver.captain,proposer.captain,tick,"NPC_ACCEPTED_PEACE");
            accepted++;
        }
        return accepted;
    }
    /** NPC governance: respond to typed player/NPC invitations, and propose
     * future treaties only when preexisting relation trust supports it. No
     * fictitious relations are created, and no foreign Kingdoms data is written.
     * Run on the server every 1200 ticks; all transitions are idempotent.
     */
    public int evaluateNpcAgreements(long tick){
        if(tick<0)return 0;
        int transitions=0,inspected=0;
        for(Relation r:relations.values()){
            if(++inspected>1000)break;
            if(!communities.containsKey(r.first)||!communities.containsKey(r.second))continue;
            Community source=r.offeredBy==null?null:communities.get(r.offeredBy);
            Community target=r.offeredBy==null?null:
                communities.get(r.first.equals(r.offeredBy)?r.second:r.first);
            if(source!=null && target!=null && r.offerKind!=OfferKind.NONE
                && r.offeredUntil>tick && tick>=r.offeredUntil-ALLIANCE_OFFER_TTL+1200
                && !target.playerCaptain && target.captain!=null
                && target.phase!=Phase.REBELLION && target.phase!=Phase.ULTIMATUM
                && target.phase!=Phase.AFTERMATH && source.phase!=Phase.AFTERMATH
                && tick>=target.cooldownUntil && tick>=source.cooldownUntil
                && (r.lastIncidentBucket<0 || tick-r.lastIncidentBucket*200>=24000)){
                if(r.offerKind==OfferKind.CULTURAL_EXCHANGE && r.trust>=0 && !source.culture.equals(target.culture)){
                    r.trust=Math.max(r.trust,35);
                    r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;
                    record(source,"CULTURAL_EXCHANGE_ACCEPTED","NPC_CONSENT",target.captain,source.captain,tick,0);
                    record(target,"CULTURAL_EXCHANGE_ACCEPTED","NPC_CONSENT",target.captain,source.captain,tick,0);
                    dirty=true;transitions++;
                }else if(r.offerKind==OfferKind.ALLIANCE && r.trust>=35 && r.stance()!=Stance.RIVAL){
                    r.trust=65;r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;
                    record(source,"ALLIANCE_ACCEPTED","NPC_CONSENT",target.captain,source.captain,tick,0);
                    record(target,"ALLIANCE_ACCEPTED","NPC_CONSENT",target.captain,source.captain,tick,0);
                    dirty=true;transitions++;
                }
                continue;
            }
            // Propose after positive *existing* relations, never from zero trust.
            if(r.offeredBy==null && r.trust>=35 && r.trust<50 && r.peaceOfferedBy==null
                && (r.lastIncidentBucket<0 || tick-r.lastIncidentBucket*200>=24000)){
                Community a=communities.get(r.first),b=communities.get(r.second);
                if(a==null||b==null)continue;
                Community proposer=!a.playerCaptain && a.captain!=null?a:!b.playerCaptain && b.captain!=null?b:null;
                if(proposer==null || a.captain==null || b.captain==null
                   || a.phase==Phase.REBELLION||b.phase==Phase.REBELLION
                   || a.phase==Phase.ULTIMATUM||b.phase==Phase.ULTIMATUM
                   || a.phase==Phase.AFTERMATH||b.phase==Phase.AFTERMATH
                   || tick<a.cooldownUntil||tick<b.cooldownUntil)continue;
                r.offeredBy=proposer.id;r.offerKind=OfferKind.ALLIANCE;
                r.offeredUntil=tick+ALLIANCE_OFFER_TTL;
                record(proposer,"ALLIANCE_PROPOSED","NPC_INITIATIVE",proposer.captain,
                       proposer==a?b.captain:a.captain,tick,0);
                dirty=true;transitions++;
            }
        }
        return transitions;
    }

    /** Every ten seconds per pair, a witnessed hostile strike damages diplomatic trust.
     * Does not by itself trigger combat or hijack a third party's AI targets.
     */
    public boolean foreignAssault(UUID aggressor,UUID victim,long tick){
        Community a=membership(aggressor),b=membership(victim);
        if(a==null||b==null||a.id.equals(b.id)||tick<0)return false;
        Relation r=relationOf(a.id,b.id);
        long bucket=tick/200;
        if(bucket<=r.lastIncidentBucket)return false;
        r.lastIncidentBucket=bucket;r.trust=Math.max(-100,r.trust-20);
        if(r.trust<50){r.offeredBy=null;r.offerKind=OfferKind.NONE;r.offeredUntil=0;}
        r.peaceOfferedBy=null;r.peaceOfferedUntil=0;
        record(b,"INTERCREW_ASSAULT","FOREIGN_AGGRESSION",aggressor,victim,tick,60);
        dirty=true;
        return true;
    }
    void restoreRelation(Relation r) {
        if(relations.putIfAbsent(r.id,r)!=null)throw new IllegalStateException("Relacao diplomatica duplicada");
    }

    public void death(UUID victim, UUID killer, long tick) {
        Member m=members.get(victim);if(m==null||!m.alive)return;
        Community c=membership(victim);if(c==null)return;
        UUID captainAtDeath=c.captain;
        endBrawl(victim,tick,"DEATH");
        m.alive=false;m.order=Order.NONE;
        if(victim.equals(c.firstMate))c.firstMate=null;
        if(victim.equals(c.quartermaster))c.quartermaster=null;
        if(victim.equals(c.captain) && !c.playerCaptain) {
            if(c.phase==Phase.REBELLION || c.phase==Phase.ULTIMATUM) depose(c,tick,"CAPTAIN_DIED");
            else { c.captain=null; electSuccessor(c,tick); }
        }
        for(UUID uid:c.members){Member observer=members.get(uid);if(observer==null||!observer.alive||uid.equals(victim))continue;
            if(killer!=null && !killer.equals(victim) && !killer.equals(uid)){
                observer.grudgeAgainst=killer;
                observer.resentment=clamp(observer.resentment+(killer.equals(captainAtDeath)?35:12));
                observer.loyalty=clamp(observer.loyalty-(killer.equals(captainAtDeath)?12:0));
            }
            observer.morale=clamp(observer.morale-12);
        }
        record(c,"MEMBER_DIED","DEATH",killer,victim,tick,90);dirty=true;
    }
    public UUID electSuccessor(Community c,long tick) {
        if(c==null)throw new IllegalArgumentException("Tripulacao nao encontrada");
        Member successor=c.members.stream().map(members::get).filter(m->m!=null&&m.alive)
          .max(Comparator.comparingInt((Member m)->m.respect+m.loyalty+m.morale+(m.role==Role.FIRST_MATE?80:0)).thenComparing(m->m.id.toString())).orElse(null);
        if(successor==null){c.captain=null;c.playerCaptain=false;dirty=true;return null;}
        c.captain=successor.id;c.playerCaptain=false;successor.role=Role.CAPTAIN;
        for(UUID uid:c.members){Member member=members.get(uid);if(member!=null && member!=successor && member.role==Role.CAPTAIN)member.role=Role.CREW;}
        if(successor.id.equals(c.firstMate))c.firstMate=null;
        if(successor.id.equals(c.quartermaster))c.quartermaster=null;
        record(c,"SUCCESSION","NPC_ELECTION",successor.id,null,tick,0);dirty=true;
        return successor.id;
    }
    public void resign(UUID captain,long tick) {
        Community c=ledBy(captain);if(c==null)throw new IllegalArgumentException("Jogador nao comanda tripulacao");
        c.lastDeposedCaptain=captain;c.captain=null;c.playerCaptain=false;
        c.safeDepartureUntil=tick+1200;c.cooldownUntil=tick+24000;c.phase=Phase.AFTERMATH;c.phaseSince=tick;
        electSuccessor(c,tick);resetAllegiance(c);record(c,"CAPTAIN_RESIGNED","VOLUNTARY_EXIT",captain,null,tick,0);dirty=true;
    }
    /** A social event is only learned once. Bounded memory prevents eventual save corruption. */
    private boolean learn(Member member,UUID eventId){
        if(!member.knowledge.add(eventId))return false;
        while(member.knowledge.size()>512)member.knowledge.remove(member.knowledge.iterator().next());
        return true;
    }
    private boolean canRebel(Member m){return m!=null && m.alive && m.resentment>=65 && m.ambition>=60 && m.fear<=65;}
    private List<Member> agitators(Community c){
        return c.members.stream().map(members::get).filter(this::canRebel).toList();
    }
    private void resetAllegiance(Community c){
        for(UUID id:c.members){Member m=members.get(id);if(m!=null)m.allegiance=Allegiance.NEUTRAL;}
        c.rebelLeader=null;
    }
    private void startRebellion(Community c,long tick){
        List<Member> rebels=agitators(c);
        if(rebels.size()<2){
            resetAllegiance(c);c.phase=Phase.CALM;c.phaseSince=tick;
            record(c,"MUTINY_AVERTED","INSUFFICIENT_SUPPORT",null,c.captain,tick,25);dirty=true;return;
        }
        UUID leader=c.rebelLeader;
        if(leader==null||!rebels.stream().map(m->m.id).toList().contains(leader))
            leader=rebels.stream().max(Comparator.comparingInt(m->m.resentment+m.ambition)).orElseThrow().id;
        c.rebelLeader=leader;
        for(UUID id:c.members){Member m=members.get(id);if(m!=null&&m.alive){
            m.allegiance=canRebel(m)?Allegiance.REBEL:Allegiance.LOYALIST;
            if(m.allegiance==Allegiance.REBEL)m.order=Order.NONE;
        }}
        c.phase=Phase.REBELLION;c.phaseSince=tick;
        record(c,"MUTINY_BEGAN","ULTIMATUM_EXPIRED",leader,c.captain,tick,85);dirty=true;
    }
    public void evaluate(long tick) {
        for(Brawl b:new HashSet<>(brawlsByMember.values())){
            Member first=members.get(b.first),second=members.get(b.second);
            if(tick>=b.expires||first==null||second==null||!first.alive||!second.alive
               ||!first.community.equals(second.community)||membership(b.first).phase==Phase.REBELLION)
                endBrawl(b.first,tick,"TIMEOUT_OR_INTERRUPTED");
        }
        for(Community c:communities.values()){
            if(c.phase==Phase.AFTERMATH && tick>=c.cooldownUntil) {c.phase=Phase.CALM;c.phaseSince=tick;dirty=true;}
            if(c.captain==null||tick<c.cooldownUntil||c.phase==Phase.REBELLION||c.phase==Phase.AFTERMATH)continue;
            if(c.phase==Phase.ULTIMATUM){if(tick-c.phaseSince>=1200)startRebellion(c,tick);continue;}
            long dissent=c.members.stream().map(members::get).filter(m->m!=null&&m.alive&&m.resentment>=45).count();
            List<Member> rebels=agitators(c);
            if(c.phase==Phase.CALM&&dissent>0){c.phase=Phase.DISCONTENT;c.phaseSince=tick;record(c,"DISCONTENT_STARTED","GRIEVANCE",null,null,tick,30);dirty=true;}
            if(c.phase==Phase.DISCONTENT&&rebels.size()>=2){c.phase=Phase.CONSPIRACY;c.phaseSince=tick;c.rebelLeader=rebels.stream().max(Comparator.comparingInt(m->m.ambition+m.resentment)).orElseThrow().id;record(c,"CONSPIRACY_STARTED","RESENTMENT",c.rebelLeader,c.captain,tick,65);dirty=true;}
            if(c.phase==Phase.CONSPIRACY&&tick-c.phaseSince>=1200){
                if(rebels.size()<2){resetAllegiance(c);c.phase=Phase.CALM;c.phaseSince=tick;record(c,"CONSPIRACY_DISSOLVED","INSUFFICIENT_SUPPORT",null,null,tick,25);dirty=true;}
                else {c.phase=Phase.ULTIMATUM;c.phaseSince=tick;record(c,"MUTINY_ULTIMATUM","NEGOTIATION",c.rebelLeader,c.captain,tick,75);dirty=true;}
            }
        }
    }
    public boolean isRebel(UUID npc){
        Member m=members.get(npc);Community c=membership(npc);
        return m!=null&&m.alive&&m.allegiance==Allegiance.REBEL&&c!=null&&c.phase==Phase.REBELLION;
    }
    /** 60-second ceasefire after deposition or voluntary exit. Protects the
     * departing former captain from their OLD community, not from monsters,
     * external enemies or unrelated players. Does not rewrite other mods' AI.
     */
    public boolean protectedDeparture(UUID attacker,UUID victim,long tick){
        if(attacker==null||victim==null||tick<0)return false;
        Community attackerCrew=membership(attacker);
        return attackerCrew!=null && victim.equals(attackerCrew.lastDeposedCaptain)
            && tick<attackerCrew.safeDepartureUntil;
    }
    public boolean hasMurderGrudge(UUID observer,UUID offender){
        Member member=members.get(observer);
        return member!=null&&member.alive&&offender!=null&&offender.equals(member.grudgeAgainst);
    }
    /** A captain and their crew are protected from lethal damage during internal mutiny/brawl only. */
    public boolean internalConflict(UUID attacker,UUID victim){
        if(attacker==null||victim==null||attacker.equals(victim))return false;
        Community a=membership(attacker);
        if(a!=null && (a.members.contains(victim)||victim.equals(a.captain)))return true;
        Community b=membership(victim);
        return b!=null && attacker.equals(b.captain);
    }
    public boolean isRebelAttackingCaptain(UUID attacker,UUID victim){
        Community c=membership(attacker);
        return c!=null&&victim!=null&&victim.equals(c.captain)&&isRebel(attacker);
    }
    /** A captain can die normally to outsiders. Captain death triggers NPC succession. */
    public void playerCaptainDied(UUID player,long tick){playerCaptainDied(player,null,tick);}
    public void playerCaptainDied(UUID player,UUID killer,long tick){
        Community c=ledBy(player);if(c==null)return;
        if(killer!=null && !killer.equals(player)){
            for(UUID id:c.members){Member m=members.get(id);
                if(m!=null&&m.alive&&!id.equals(killer)){
                    m.grudgeAgainst=killer;
                    m.resentment=clamp(m.resentment+15);
                    m.morale=clamp(m.morale-12);
                }
            }
        }
        if(c.phase==Phase.REBELLION||c.phase==Phase.ULTIMATUM)depose(c,tick,"PLAYER_CAPTAIN_DIED");
        else {
            c.lastDeposedCaptain=player;c.captain=null;c.playerCaptain=false;
            electSuccessor(c,tick);
            record(c,"CAPTAIN_DIED",killer==null?"PLAYER_DEATH":"PLAYER_MURDER",killer,player,tick,90);dirty=true;
        }
    }
    public void yield(UUID captain,long tick){
        Community c=ledBy(captain);if(c==null)throw new IllegalArgumentException("Voce nao lidera tripulacao");
        if(c.phase!=Phase.ULTIMATUM&&c.phase!=Phase.REBELLION)throw new IllegalArgumentException("Nao existe ultimato ou rebeliao ativa");
        depose(c,tick,"CAPTAIN_YIELDED");
    }
    public void captainDefeated(UUID captain,long tick){
        Community c=ledBy(captain);
        if(c!=null && c.phase==Phase.REBELLION)depose(c,tick,"CAPTAIN_DEFEATED");
        else for(Community other:communities.values())if(captain!=null && captain.equals(other.captain)&&other.phase==Phase.REBELLION){depose(other,tick,"CAPTAIN_DEFEATED");break;}
    }
    private void depose(Community c,long tick,String cause){
        UUID previous=c.captain;
        c.lastDeposedCaptain=previous;c.captain=null;c.playerCaptain=false;
        UUID leader=c.rebelLeader;
        Member preferred=leader==null?null:members.get(leader);
        if(preferred!=null&&preferred.alive&&c.id.equals(preferred.community)){
            c.captain=preferred.id;preferred.role=Role.CAPTAIN;
            for(UUID id:c.members){Member m=members.get(id);if(m!=null&&m!=preferred&&m.role==Role.CAPTAIN)m.role=Role.CREW;}
            if(preferred.id.equals(c.firstMate))c.firstMate=null;
            if(preferred.id.equals(c.quartermaster))c.quartermaster=null;
        }else electSuccessor(c,tick);
        c.phase=Phase.AFTERMATH;c.phaseSince=tick;c.cooldownUntil=tick+24000;c.safeDepartureUntil=tick+1200;
        resetAllegiance(c);
        record(c,"CAPTAIN_DEPOSED",cause,previous,c.captain,tick,90);dirty=true;
    }
    public void settle(UUID captain,boolean mutineersWon,long tick) {
        Community c=ledBy(captain);if(c==null)throw new IllegalArgumentException("Jogador nao comanda tripulacao");
        if(c.phase==Phase.CALM)throw new IllegalArgumentException("Nao existe conflito ativo");
        c.phase=Phase.AFTERMATH;c.phaseSince=tick;c.cooldownUntil=tick+24000;resetAllegiance(c);
        for(UUID uid:c.members){Member m=members.get(uid);if(m==null)continue;m.resentment=clamp(m.resentment-(mutineersWon?15:25));m.morale=clamp(m.morale+10);}
        record(c,"MUTINY_RESOLUTION",mutineersWon?"MUTINEERS":"CAPTAIN",captain,null,tick,80);dirty=true;
    }

    public void record(Community c,String type,String cause,UUID actor,UUID target,long tick,int severity) {
        UUID id=UUID.nameUUIDFromBytes(("tribes/event/"+c.id+"/"+type+"/"+tick+"/"+String.valueOf(actor)+"/"+String.valueOf(target)).getBytes(StandardCharsets.UTF_8));
        recordUnique(c,id,type,cause,actor,target,tick,severity);
    }
    private void recordUnique(Community c,UUID id,String type,String cause,UUID actor,UUID target,long tick,int severity){
        if(c.events.stream().anyMatch(e->e.id.equals(id)))return;
        c.events.addLast(new Event(id,type,cause,actor,target,tick,severity));
        while(c.events.size()>64)c.events.removeFirst();dirty=true;
    }
    /** Nonlethal damage floor for internal conflicts: the victim keeps >=25% max health. */
    public static float nonlethalDamage(float health,float maxHealth,float requested){
        if(!Float.isFinite(health)||!Float.isFinite(maxHealth)||!Float.isFinite(requested)||maxHealth<=0)return 0;
        return Math.max(0,Math.min(Math.max(0,requested),health-Math.max(1,maxHealth*0.25f)));
    }
    public static int clamp(int v){return Math.max(0,Math.min(100,v));}
    // Only persistence parser may invoke these methods. Caller must validate referential integrity.
    void putCommunity(Community c){communities.put(c.id,c);}
    void putMember(Member m){members.put(m.id,m);}
    void validate(){
        civic.validate(communities,members);
        world.validate(this);
        for(Relation r:relations.values()){
            if(!communities.containsKey(r.first)||!communities.containsKey(r.second))throw new IllegalStateException("Relacao diplomatica orfa");
            if(r.trust<-100||r.trust>100)throw new IllegalStateException("Diplomacia fora dos limites");
            if(r.offeredBy!=null&&!r.includes(r.offeredBy))throw new IllegalStateException("Oferta diplomatica sem autoria");
            if(r.offerKind==null)throw new IllegalStateException("Tipo de proposta desconhecido");
            if(r.offeredBy==null && r.offerKind!=OfferKind.NONE)throw new IllegalStateException("Proposta sem autor");
            if(r.peaceOfferedBy!=null&&!r.includes(r.peaceOfferedBy))throw new IllegalStateException("Oferta de paz sem autoria");
            if(r.peaceOfferedUntil<0||r.offeredUntil<0)throw new IllegalStateException("Prazo de diplomacia negativo");
        }
        if(socialBonds.size()>30000)throw new IllegalStateException("Relacoes sociais excessivas");
        for(SocialBond bond:socialBonds.values()){
            if(!members.containsKey(bond.npc)||bond.npc.equals(bond.player))throw new IllegalStateException("Vinculo social orfao");
            if(!bond.id.equals(new SocialBond(bond.npc,bond.player).id))throw new IllegalStateException("ID social adulterado");
            if(bond.trust < -100||bond.trust > 100||bond.contacts<0||bond.contacts>10000||bond.availableAt<0||bond.nativeAvailableAt<0||bond.lastAttackBucket < -1)
                throw new IllegalStateException("Vinculo social fora dos limites");
        }
        HashSet<UUID> captains=new HashSet<>();
        for(Community c:communities.values()){
            if(!CultureCatalog.supports(c.culture))throw new IllegalStateException("Cultura desconhecida em dados persistentes: "+c.culture);
            if(c.captain!=null && c.playerCaptain && !captains.add(c.captain))throw new IllegalStateException("Capitao jogador duplicado");
            for(UUID id:c.members){Member m=members.get(id);if(m==null||!c.id.equals(m.community))throw new IllegalStateException("Vinculo de tripulacao invalido");}
        }
        for(Member m:members.values())if(!communities.containsKey(m.community)||!communities.get(m.community).members.contains(m.id))throw new IllegalStateException("Membro orfao");
        for(Community c:communities.values()){
            if(c.firstMate!=null&&c.firstMate.equals(c.quartermaster))throw new IllegalStateException("Oficiais duplicados");
            if(c.members.size()>1024)throw new IllegalStateException("Tripulacao excessiva");
            for(UUID officer:Arrays.asList(c.firstMate,c.quartermaster))if(officer!=null&&!c.members.contains(officer))throw new IllegalStateException("Oficial nao pertence a tripulacao");
            if(c.captain!=null&&!c.playerCaptain&&!c.members.contains(c.captain))throw new IllegalStateException("Capitao NPC nao pertence a tripulacao");
        }
    }
}
