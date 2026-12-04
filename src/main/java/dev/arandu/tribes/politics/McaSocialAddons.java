package dev.arandu.tribes.politics;

import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;

/** Optional entity-aware social adapters verified on Quests 1.7.1 and Reputation 0.6.2. */
public final class McaSocialAddons {
    private McaSocialAddons() {}
    public static OptionalInt opinion(Object server,UUID player,Object npc) {
        try {
            Class<?> api=Class.forName("dev.otectus.mcareputation.api.McaReputationApi",false,McaSocialAddons.class.getClassLoader());
            Object raw=McaCrimeBridge.call(api,"getVillagerOpinion",server,player,npc);
            if(raw instanceof Optional<?> value&&value.isPresent()) {
                Object view=value.get();
                if(((Number)view.getClass().getMethod("knownIncidents").invoke(view)).intValue()<=0)return OptionalInt.empty();
                return OptionalInt.of(((Number)view.getClass().getMethod("opinion").invoke(view)).intValue());
            }
        }catch(ReflectiveOperationException|LinkageError|RuntimeException ignored){}
        return OptionalInt.empty();
    }
    public static boolean conversation(Object player,Object npc) {
        try {
            Class<?> api=Class.forName("dev.otectus.mcaquests.api.McaQuestsApi",false,McaSocialAddons.class.getClassLoader());
            McaCrimeBridge.call(api,"notifyVillagerConversation",player,npc);return true;
        }catch(ReflectiveOperationException|LinkageError|RuntimeException ignored){return false;}
    }
}
