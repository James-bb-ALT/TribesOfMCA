package dev.arandu.tribes.politics;

import java.lang.reflect.*;
import java.util.Map;
import java.util.UUID;

/** Isolated, read-only reflection of MCA 7.7.1-beta.5 signatures.
 * Callers must first verify the entity really is a MCA villager.
 * No memory, relationship, gender or age fields are ever mutated.
 */
public final class McaRelationshipReader {
    private McaRelationshipReader(){}
    public static boolean isAdult(Object villager){
        if(villager==null)return false;
        try{
            Object stage=villager.getClass().getMethod("getAgeState").invoke(villager);
            return stage instanceof Enum<?> e && "ADULT".equals(e.name());
        }catch(ReflectiveOperationException | LinkageError | SecurityException ignored){return false;}
    }
    /** null = integration failure, 0 = confirmed absence of a stored relationship. */
    public static Integer hearts(Object villager, UUID playerId){
        if(villager==null||playerId==null)return null;
        try{
            Object brain=villager.getClass().getMethod("getVillagerBrain").invoke(villager);
            if(brain==null)return null;
            Object raw=brain.getClass().getMethod("getMemories").invoke(brain);
            if(!(raw instanceof Map<?,?> memories))return null;
            Object personal=memories.get(playerId);
            if(personal==null)return 0;
            Object hearts=personal.getClass().getMethod("getHearts").invoke(personal);
            return hearts instanceof Number value ? value.intValue() : null;
        }catch(ReflectiveOperationException | LinkageError | SecurityException ignored){return null;}
    }
}
