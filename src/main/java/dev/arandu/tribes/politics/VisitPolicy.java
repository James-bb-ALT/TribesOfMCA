package dev.arandu.tribes.politics;

/** Pure eligibility/cooldown rules; a visit never authorizes trade or violence. */
public final class VisitPolicy {
    private VisitPolicy() {}
    public static final long COOLDOWN=24000;
    public static boolean eligible(String visitor,String host,String region,long now,long after,double distance,boolean idle) {
        return CultureCatalog.supports(visitor)&&CultureCatalog.supports(host)&&!visitor.equals(host)
            &&host.equals(region)&&idle&&distance<=64&&now>=after;
    }
    public static String reaction(boolean rival,boolean exchange,int priorVisits) {
        return rival?"cautious":exchange?"trade_invitation":priorVisits>0?"stories":"welcome";
    }
}
