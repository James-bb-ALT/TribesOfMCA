package dev.arandu.tribes.politics;

/**
 * 0.8.2 opt-in worksite navigation gate. No movement orders are issued for
 * fighting, following, guarding, non-adult or already navigated MCA villagers.
 * Called only in a bounded 200-tick window by the Forge adapter.
 */
public final class WorksitePolicy {
    private WorksitePolicy(){}
    public static boolean shouldVisit(boolean activeAdult,boolean assignedJob,
                                      boolean idleNavigation,boolean combatTarget,
                                      boolean explicitOrder,boolean sameDimension,
                                      boolean loadedWorksite,double distanceSquared){
        return activeAdult && assignedJob && idleNavigation && !combatTarget && !explicitOrder &&
               sameDimension && loadedWorksite && Double.isFinite(distanceSquared) &&
               distanceSquared>4*4 && distanceSquared<16*16;
    }
}
