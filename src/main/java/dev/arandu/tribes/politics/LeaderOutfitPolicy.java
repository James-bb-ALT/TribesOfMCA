package dev.arandu.tribes.politics;

/** Only replace a still-locked outfit whose exact last value this mod recorded. */
public final class LeaderOutfitPolicy {
    private LeaderOutfitPolicy() {}
    public static boolean mayUpdate(String current,String expected,String birth,boolean locked) {
        return locked && current!=null && expected!=null && !expected.isEmpty()
            && birth!=null && !birth.isEmpty() && current.equals(expected);
    }
}
