package dev.arandu.tribes.politics;

import java.util.Objects;
import java.util.UUID;

/** Pure-logic verification for click-to-talk targets. The server must supply all facts. */
public final class SocialTargetPolicy {
    private SocialTargetPolicy() {}
    public static boolean eligible(UUID requested,UUID actual,String targetDimension,String playerDimension,
                                   double distanceSquared,boolean alive,boolean adult,boolean inCommunity,
                                   boolean fighting) {
        return requested!=null && requested.equals(actual) && targetDimension!=null
            && targetDimension.equals(playerDimension) && Double.isFinite(distanceSquared)
            && distanceSquared >= 0 && distanceSquared <= 64.0
            && alive && adult && inCommunity && !fighting;
    }
}
