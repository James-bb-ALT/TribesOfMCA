package dev.arandu.tribes.politics;

/** Opt-in, local social gathering; never override MCA navigation/combat/orders. */
public final class FestivalPolicy {
    private FestivalPolicy(){}
    public static boolean mayAttend(boolean aliveAdult,boolean idle,boolean attacked,
                                    boolean explicitOrder,boolean sameDimension,
                                    boolean venueLoaded,double distanceSquared){
        return aliveAdult&&idle&&!attacked&&!explicitOrder&&sameDimension&&venueLoaded&&
               Double.isFinite(distanceSquared)&&distanceSquared<=4*4;
    }
    public static boolean mayApproach(boolean aliveAdult,boolean idle,boolean attacked,
                                      boolean explicitOrder,boolean sameDimension,
                                      boolean venueLoaded,double distanceSquared){
        return aliveAdult&&idle&&!attacked&&!explicitOrder&&sameDimension&&venueLoaded&&
               Double.isFinite(distanceSquared)&&distanceSquared>4*4&&distanceSquared<=12*12;
    }
}
