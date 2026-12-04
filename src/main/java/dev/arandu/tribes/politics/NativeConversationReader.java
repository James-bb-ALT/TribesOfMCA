package dev.arandu.tribes.politics;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

/** Read-only reflection adapter for MCA Conversations 1.8.0.
 * Never owns, consumes or modifies a native dialogue session.  Unknown ABI
 * produces no event, rather than faking a successful conversation.
 */
public final class NativeConversationReader {
    private NativeConversationReader() {}
    private static final String API = "dev.otectus.mcaconversations.conversation.ConversationSessions";
    public record Snapshot(UUID sessionId,UUID playerId,UUID villagerId,
                           long sequence,int substantiveReplies,String outcome) {
        public Snapshot {
            if(sessionId==null||playerId==null||villagerId==null||playerId.equals(villagerId)
                    ||sequence<1||substantiveReplies<1||outcome==null||outcome.isBlank())
                throw new IllegalArgumentException("Invalid native conversation snapshot");
        }
    }
    public static Optional<Snapshot> read(UUID playerId){
        if(playerId==null)return Optional.empty();
        try {
            Class<?> sessions=Class.forName(API,false,NativeConversationReader.class.getClassLoader());
            return read(playerId,sessions);
        } catch(ClassNotFoundException|LinkageError|SecurityException failure){return Optional.empty();}
    }
    /** Overload enables contract/regression testing with an ABI test double. */
    public static Optional<Snapshot> read(UUID playerId,Class<?> sessionsApi){
        if(playerId==null||sessionsApi==null)return Optional.empty();
        try {
            Method raw=sessionsApi.getMethod("raw",UUID.class);
            Object rawSession=raw.invoke(null,playerId);
            if(!(rawSession instanceof Optional<?> sessionOpt)||sessionOpt.isEmpty())return Optional.empty();
            Object session=sessionOpt.get();Class<?> cls=session.getClass();
            if(!playerId.equals(cls.getMethod("playerId").invoke(session)))return Optional.empty();
            UUID villager=(UUID)cls.getMethod("villagerId").invoke(session);
            long sequence=((Number)cls.getMethod("submissionSeq").invoke(session)).longValue();
            int replies=((Number)cls.getMethod("substantiveReplies").invoke(session)).intValue();
            Object handleOpt=cls.getMethod("handle").invoke(session);
            Object outcomeOpt=cls.getMethod("lastOutcome").invoke(session);
            if(!(handleOpt instanceof Optional<?> h)||
                    !(outcomeOpt instanceof Optional<?> o)||o.isEmpty())return Optional.empty();
            UUID sessionId;
            if(h.isPresent()) {
                Object handle=h.get();
                sessionId=(UUID)handle.getClass().getMethod("sessionId").invoke(handle);
                // Real MCA Conversations handles include player and villager UUIDs.
                // Simpler test-double handles need only expose a stable sessionId.
                try {
                    UUID hp=(UUID)handle.getClass().getMethod("playerId").invoke(handle);
                    UUID hv=(UUID)handle.getClass().getMethod("villagerId").invoke(handle);
                    if(!playerId.equals(hp)||!villager.equals(hv))return Optional.empty();
                }catch(NoSuchMethodException ignored) { /* old supported handle contract */ }
            } else {
                // The native chat frontend may not attach a GUI ConversationHandle.
                // Use the *native* start timestamp and real participants to identify
                // that session. No synthetic outcome or social action is generated.
                long started=((Number)cls.getMethod("startedGameTime").invoke(session)).longValue();
                if(started<0)return Optional.empty();
                sessionId=UUID.nameUUIDFromBytes(("mcaconversations/chat/"+playerId+"/"+
                        villager+"/"+started).getBytes(StandardCharsets.UTF_8));
            }
            if(sessionId==null)return Optional.empty();
            Object outcome=o.get();
            if(!(outcome instanceof Enum<?> e))return Optional.empty();
            return Optional.of(new Snapshot(sessionId,playerId,villager,sequence,replies,e.name()));
        } catch(ReflectiveOperationException|LinkageError|SecurityException|
                IllegalArgumentException|ClassCastException failure){return Optional.empty();}
    }
}
