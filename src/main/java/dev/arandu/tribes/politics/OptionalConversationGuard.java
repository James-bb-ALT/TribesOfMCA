package dev.arandu.tribes.politics;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.UUID;

/**
 * Optional MCA Conversations 1.8.x coexistence boundary. The original
 * conversation owns its NPC while ConversationSessions.hasSessionWith(UUID)
 * is true. The chat command must not write competing relationship state.
 *
 * Neither the domain nor its tests link against MCA, Forge or Conversations.
 * When the optional mod is installed but its API is missing or changed, the
 * result is UNKNOWN and interactions are blocked, not silently permitted.
 */
public final class OptionalConversationGuard {
    private OptionalConversationGuard() {}
    private static final String API =
        "dev.otectus.mcaconversations.conversation.ConversationSessions";
    public enum Status { NOT_INSTALLED, FREE, ACTIVE, UNKNOWN;
        public boolean canInteract(){return this==NOT_INSTALLED || this==FREE;}
    }

    public static Status inspect(boolean installed, UUID villagerId) {
        if(!installed)return Status.NOT_INSTALLED;
        if(villagerId==null)return Status.UNKNOWN;
        try {
            // Defer resolution until needed; no class loads in a pack without Conversations.
            Class<?> sessions=Class.forName(API,false,OptionalConversationGuard.class.getClassLoader());
            return inspect(installed,villagerId,sessions);
        } catch (ClassNotFoundException | LinkageError | SecurityException error){return Status.UNKNOWN;}
    }

    /** Injected class overload: exercises the real method contract in plain Java tests. */
    public static Status inspect(boolean installed, UUID villagerId,Class<?> sessionsApi){
        if(!installed)return Status.NOT_INSTALLED;
        if(villagerId==null || sessionsApi==null)return Status.UNKNOWN;
        try {
            Method method=sessionsApi.getMethod("hasSessionWith",UUID.class);
            if(method.getReturnType()!=boolean.class)return Status.UNKNOWN;
            Object result=method.invoke(null,villagerId);
            if(!(result instanceof Boolean active))return Status.UNKNOWN;
            return active?Status.ACTIVE:Status.FREE;
        } catch (ReflectiveOperationException | LinkageError | SecurityException | IllegalArgumentException exception){
            return Status.UNKNOWN;
        }
    }
}
