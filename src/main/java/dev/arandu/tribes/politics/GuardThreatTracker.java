package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Server-owned, non-persistent reaction memory for defensive pirate guards.
 *
 * Does not write to MCA/Townstead SavedData or change target AI directly.
 * Only the Forge adapter may report real monster hits; never records a player
 * or an unknown attacker. The AI adapter must revalidate the candidate entity
 * as a live Monster in the same dimension before targeting or striking.
 */
public final class GuardThreatTracker {
    public static final long DURATION_TICKS = 200L; // 10 seconds
    public static final int MAX_RECORDED_THREATS = 512;
    private static final class Threat {
        UUID crew, attacker, victim;
        String dimension;
        long lastSeenTick, expiresTick;
        Threat(UUID crew, UUID attacker, UUID victim, String dimension, long now) {
            this.crew = crew; this.attacker = attacker; this.victim = victim;
            this.dimension = dimension; this.lastSeenTick = now;
            this.expiresTick = safeAdd(now, DURATION_TICKS);
        }
    }
    private final LinkedHashMap<String,Threat> entries = new LinkedHashMap<>();
    private static String key(UUID crew, String dimension, UUID attacker) {
        return crew + "/" + dimension + "/" + attacker;
    }
    private static long safeAdd(long now, long delta) {
        return now >= Long.MAX_VALUE - delta ? Long.MAX_VALUE : now + delta;
    }
    public int size() { return entries.size(); }

    /** The caller confirms the attacker is Monster and target is a crew member. */
    public void report(UUID crew, UUID attacker, UUID victim, String dimension, long tick) {
        if(crew == null || attacker == null || victim == null || dimension == null
             || dimension.isBlank() || attacker.equals(victim) || tick < 0) return;
        cleanup(tick);
        String k = key(crew, dimension, attacker);
        entries.remove(k); // refresh insertion order when repeated attacks are observed
        entries.put(k, new Threat(crew, attacker, victim, dimension, tick));
        while(entries.size() > MAX_RECORDED_THREATS) entries.remove(entries.keySet().iterator().next());
    }

    /** Guards choose the most recent fresh monster that attacked their own crew. */
    public UUID recentAttacker(UUID crew, String dimension, long tick, java.util.function.Predicate<UUID> loadedMonster) {
        if(crew == null || dimension == null || loadedMonster == null || tick < 0) return null;
        cleanup(tick);
        List<Threat> values = new ArrayList<>(entries.values());
        for(int i = values.size()-1; i>=0; i--) {
            Threat entry = values.get(i);
            if(entry.crew.equals(crew) && entry.dimension.equals(dimension)
                 && loadedMonster.test(entry.attacker)) return entry.attacker;
        }
        return null;
    }
    public void cleanup(long tick) {
        if(tick < 0) return;
        entries.values().removeIf(e -> tick >= e.expiresTick || tick < e.lastSeenTick);
    }
    public void reset(){ entries.clear(); }
}
