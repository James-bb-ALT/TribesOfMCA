package dev.arandu.tribes;

import java.lang.reflect.Method;
import dev.arandu.tribes.politics.McaRelationshipReader;
import dev.arandu.tribes.politics.McaPersonalityReader;
import dev.arandu.tribes.politics.ShipOrigin;
import dev.arandu.tribes.politics.CultureCatalog;
import dev.arandu.tribes.politics.CultureIdentityPolicy;
import java.util.Arrays;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

/** Reflective coupling: intentionally avoids hard links to MCA/Kingdoms/Capitals classes. */
final class McaCultureBridge {
    private static final String CULTURE="tribesofmca:pirates";
    private static final String API="com.aetherianartificer.townstead.culture.CultureAssignment";
    private static volatile Class<?> assignment;
    private static volatile boolean checked;
    private McaCultureBridge(){}

    static boolean isMca(Entity entity){
        if(entity==null)return false;
        for(Class<?> c=entity.getClass();c!=null;c=c.getSuperclass()){
            String n=c.getName();
            if(n.equals("forge.net.conczin.mca.entity.VillagerEntityMCA") || n.equals("net.conczin.mca.entity.VillagerEntityMCA"))return true;
        }
        return false;
    }
    private static Object invoke(String name,Object... args){
        if(!checked){synchronized(McaCultureBridge.class){
            if(!checked){try{assignment=Class.forName(API);}catch(ClassNotFoundException ignored){assignment=null;}checked=true;}
        }}
        if(assignment==null)return null;
        try{
            for(Method m:assignment.getMethods()){
                if(!m.getName().equals(name)||m.getParameterCount()!=args.length)continue;
                boolean valid=true;
                for(int i=0;i<args.length;i++)if(args[i]==null||!m.getParameterTypes()[i].isAssignableFrom(args[i].getClass())){valid=false;break;}
                if(valid)return m.invoke(null,args);
            }
        }catch(ReflectiveOperationException | LinkageError ignored) { /* Never crash other addons. */ }
        return null;
    }
    static String culture(ServerLevel level,Entity entity){
        if(!isMca(entity))return null;
        Object assigned=invoke("recorded",entity);
        if(assigned!=null){
            try{return String.valueOf(assigned.getClass().getMethod("id").invoke(assigned));}
            catch(ReflectiveOperationException ignored){}
        }
        Object home=invoke("ofVillage",level,entity);
        if(home!=null && !home.toString().isBlank())return home.toString();
        // Do not invoke ensure(): Townstead may assign a new culture as a side effect.
        // Reading an NPC must not mutate the town's cultural identity.
        String own=entity.getPersistentData().getString("tribes_birth_culture");
        return CultureCatalog.supports(own)?own:null;
    }
    static String villageCulture(ServerLevel level,Entity entity) {
        Object result=invoke("ofVillage",level,entity);
        return result instanceof String value ? value : null;
    }
    /** Explicit fresh-entity write using Townstead 0.8.0 public state API. No name/root/age reset. */
    static boolean assignNewCulture(Entity npc,String culture) {
        if(!isMca(npc) || !CultureCatalog.supports(culture))return false;
        if(!net.minecraftforge.fml.ModList.get().isLoaded("townstead")) {
            npc.getPersistentData().putString("tribes_birth_culture",culture);
            return true;
        }
        try {
            Class<?> cultures=Class.forName("com.aetherianartificer.townstead.culture.Cultures");
            if(!Boolean.TRUE.equals(cultures.getMethod("exists",String.class).invoke(null,culture)))return false;
            Class<?> villagers=Class.forName("com.aetherianartificer.townstead.villager.TownsteadVillagers");
            Method getter=Arrays.stream(villagers.getMethods()).filter(m->m.getName().equals("get") && m.getParameterCount()==1
                && m.getParameterTypes()[0].isInstance(npc)).findFirst().orElseThrow();
            Object state=getter.invoke(null,npc);
            Object life=state.getClass().getMethod("life").invoke(state);
            life.getClass().getMethod("setCulture",String.class).invoke(life,culture);
            Method flush=villagers.getMethod("flush",getter.getParameterTypes()[0]);
            flush.invoke(null,npc);
            return culture.equals(life.getClass().getMethod("culture").invoke(life));
        }catch(ReflectiveOperationException | LinkageError failure){return false;}
    }
    /** Stable MCA village identity, not a rough 512-block cell and not a Townstead culture ID.
     * MCA 7.7.1-beta.5: getResidency().getHomeVillage() -> Optional<Village>, getId().
     * Unhoused/summoned pirates stay FREE for manual captain commands.
     */
    static String villageKey(ServerLevel level, Entity entity) {
        if (!isMca(entity)) return null;
        try {
            Object residency=entity.getClass().getMethod("getResidency").invoke(entity);
            if(residency!=null){
                Object optional=residency.getClass().getMethod("getHomeVillage").invoke(residency);
                if(optional instanceof java.util.Optional<?> home && home.isPresent()){
                    Object id=home.get().getClass().getMethod("getId").invoke(home.get());
                    if(id instanceof Integer number && number>=0)
                        return level.dimension().location()+"#"+number;
                }
            }
            // MCA Townstead 0.8.0 falls back to the nearest MCA village at 64
            // blocks in CultureAssignment.ofVillage; matching its village ID
            // prevents culture-without-community for unassigned local residents.
            // This does not claim the NPC owns a home in that village.
            Class<?> manager=Class.forName("forge.net.conczin.mca.server.world.data.VillageManager");
            Object villages=manager.getMethod("get",ServerLevel.class).invoke(null,level);
            Object nearest=manager.getMethod("findNearestVillage",net.minecraft.core.BlockPos.class,int.class)
                .invoke(villages,entity.blockPosition(),64);
            if(nearest instanceof java.util.Optional<?> result && result.isPresent()){
                Object id=result.get().getClass().getMethod("getId").invoke(result.get());
                if(id instanceof Integer number && number>=0)
                    return level.dimension().location()+"#"+number;
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
            // MCA/Townstead API unavailable: never invent a village ID.
        }
        return null;
    }

    /** Only explicitly tagged pirates have a stable ship identity. This does not
     * claim that Fish of Thieves ships are detected without tags or API adapters.
     */
    static String shipKey(ServerLevel level, Entity entity){
        if(!isPirate(level,entity))return null;
        return ShipOrigin.key(level.dimension().location().toString(),entity.getTags());
    }

    static boolean isAdultMca(Entity entity){
        return isMca(entity) && McaRelationshipReader.isAdult(entity);
    }
    static Integer knownHearts(Entity entity,net.minecraft.server.level.ServerPlayer player){
        return isMca(entity) && player!=null ? McaRelationshipReader.hearts(entity,player.getUUID()):null;
    }

    /** MCA 7.7.1: entity.getVillagerBrain().getPersonalityId(),
     * verified in supplied universal JAR. Fail closed if unavailable.
     */
    static String personality(Entity entity){
        return isMca(entity)?McaPersonalityReader.read(entity):null;
    }
    /** Single culture resolution shared by the AI, commands and automatic villages.
     * A real Townstead culture always wins over a pirate tag to prevent assimilating
     * unrelated villagers. Tags are only a fallback for unassigned MCA pirates. */
    static String supportedCulture(ServerLevel level,Entity entity){
        if(!isMca(entity))return null;
        // Only our FOT-spawned NPCs carry trusted provenance to override an
        // incidental Townstead assignment. Ordinary villagers keep their culture.
        return CultureIdentityPolicy.resolve(culture(level,entity),entity.getTags());
    }
    static boolean isSupported(ServerLevel level,Entity entity){return supportedCulture(level,entity)!=null;}
    static boolean isPirate(ServerLevel level,Entity entity){return CULTURE.equals(supportedCulture(level,entity));}
}
