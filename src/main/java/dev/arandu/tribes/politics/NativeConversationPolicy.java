package dev.arandu.tribes.politics;

import java.util.*;

/** Runtime-only per-session cursor.  Native chat may update faster than our
 * 20-tick polling; we credit at most one newest completed response per poll.
 * World persistence and rate limiting live separately in CommunityLedger.
 */
public final class NativeConversationPolicy {
    private record Cursor(UUID sessionId,long sequence,int substantiveReplies,long seenAt){}
    private final Map<UUID,Cursor> cursors=new HashMap<>();
    private static final Set<String> OUTCOMES=Set.of(
        "ACCEPTED","APPRECIATED","ENGAGED","MISUNDERSTOOD","RESISTED",
        "REBUFFED","HURT","BOUNDARY_CLOSED");

    public boolean consume(NativeConversationReader.Snapshot snapshot,long tick){
        if(snapshot==null||tick<0)return false;
        Cursor previous=cursors.get(snapshot.playerId());
        boolean fresh=previous==null||!previous.sessionId.equals(snapshot.sessionId())
            ||(snapshot.sequence()>previous.sequence&&snapshot.substantiveReplies()>previous.substantiveReplies);
        // Advance cursor even for neutral outcomes. Re-reading a session must be idempotent.
        if(previous==null||!previous.sessionId.equals(snapshot.sessionId())
                ||snapshot.sequence()>previous.sequence||snapshot.substantiveReplies()>previous.substantiveReplies)
            cursors.put(snapshot.playerId(),new Cursor(snapshot.sessionId(),snapshot.sequence(),snapshot.substantiveReplies(),tick));
        if(cursors.size()>4096)prune(tick);
        return fresh&&OUTCOMES.contains(snapshot.outcome());
    }
    public void prune(long tick){
        cursors.entrySet().removeIf(e->tick-e.getValue().seenAt>24000L && tick>=e.getValue().seenAt);
    }
    public int tracked(){return cursors.size();}
    public void reset(){cursors.clear();}
}
