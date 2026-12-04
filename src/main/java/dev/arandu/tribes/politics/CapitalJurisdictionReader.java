package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.util.Optional;
import java.util.UUID;

/**
 * Reads MCA Capitals 1.3.7 through the public CapitalManager / CapitalRecord
 * getters. Never changes succession, rulers, charters, or residence.
 * A missing/incompatible optional mod fails closed with Optional.empty().
 */
public final class CapitalJurisdictionReader {
    private CapitalJurisdictionReader() {}
    private static final String MANAGER="com.majesttyx.mcacapitals.capital.CapitalManager";
    public record Snapshot(UUID capitalId,Integer villageId,String dimension,
                           UUID sovereign,UUID heir,UUID playerSovereign,
                           boolean playerRuled,boolean monarchyRejected,boolean charterIssued,
                           String state) {
        public Snapshot {
            if(capitalId==null||state==null||state.isBlank())
                throw new IllegalArgumentException("Incomplete capital record");
            dimension=dimension==null?"":dimension;
        }
    }
    public static Optional<Snapshot> resident(UUID citizen){
        if(citizen==null)return Optional.empty();
        try {
            Class<?> manager=Class.forName(MANAGER,false,CapitalJurisdictionReader.class.getClassLoader());
            return read(manager,"getCapitalForResident",citizen);
        } catch(ClassNotFoundException|LinkageError|SecurityException failure){return Optional.empty();}
    }
    public static Optional<Snapshot> sovereign(UUID individual){
        if(individual==null)return Optional.empty();
        try {
            Class<?> manager=Class.forName(MANAGER,false,CapitalJurisdictionReader.class.getClassLoader());
            return read(manager,"getCapitalBySovereign",individual);
        } catch(ClassNotFoundException|LinkageError|SecurityException failure){return Optional.empty();}
    }
    /** Test injection: the manager must expose the same public static signatures
     * found in the actual MCA Capitals 1.3.7 JAR. */
    public static Optional<Snapshot> read(Class<?> manager,String operation,UUID citizen){
        if(manager==null||citizen==null||!("getCapitalForResident".equals(operation)||
                "getCapitalBySovereign".equals(operation)))return Optional.empty();
        try {
            Method get=manager.getMethod(operation,UUID.class);
            if(!java.lang.reflect.Modifier.isStatic(get.getModifiers()))return Optional.empty();
            Object record=get.invoke(null,citizen);
            if(record==null)return Optional.empty();
            Class<?> type=record.getClass();
            UUID capitalId=(UUID)type.getMethod("getCapitalId").invoke(record);
            Integer villageId=(Integer)type.getMethod("getVillageId").invoke(record);
            String dimension=(String)type.getMethod("getVillageDimensionId").invoke(record);
            UUID sovereign=(UUID)type.getMethod("getSovereign").invoke(record);
            UUID heir=(UUID)type.getMethod("getHeir").invoke(record);
            UUID playerId=(UUID)type.getMethod("getPlayerSovereignId").invoke(record);
            boolean playerRuled=(Boolean)type.getMethod("isPlayerSovereign").invoke(record);
            boolean rejected=(Boolean)type.getMethod("isMonarchyRejected").invoke(record);
            boolean charter=(Boolean)type.getMethod("isRoyalCharterIssued").invoke(record);
            Object state=type.getMethod("getState").invoke(record);
            if(state==null)return Optional.empty();
            return Optional.of(new Snapshot(capitalId,villageId,dimension,sovereign,heir,
                    playerId,playerRuled,rejected,charter,state.toString()));
        }catch(ReflectiveOperationException|SecurityException|LinkageError|
                ClassCastException|IllegalArgumentException invalid){return Optional.empty();}
    }
}
