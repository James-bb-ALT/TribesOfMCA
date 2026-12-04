package dev.arandu.tribes.politics;

import java.util.Locale;

/** MCA 7.7.1 universal JAR contract: VillagerEntityMCA.getVillagerBrain().getPersonalityId().
 * A side-effect-free read: no writes to MCA tracking, no dependency on Forge at compile time.
 */
public final class McaPersonalityReader {
    private McaPersonalityReader() { }
    public static String read(Object mcaVillager){
        if(mcaVillager==null)return null;
        try {
            Object brain=mcaVillager.getClass().getMethod("getVillagerBrain").invoke(mcaVillager);
            if(brain==null)return null;
            Object value=brain.getClass().getMethod("getPersonalityId").invoke(brain);
            if(value==null)return null;
            String id=value.toString().trim().toLowerCase(Locale.ROOT);
            if(id.isEmpty()||id.length()>128||!id.matches("[a-z0-9_./:-]+"))return null;
            return id;
        } catch(ReflectiveOperationException | LinkageError | SecurityException missing){return null;}
    }
}
