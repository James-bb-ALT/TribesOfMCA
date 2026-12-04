package dev.arandu.tribes.politics;

import java.util.*;

/** Recovery for two independent world files: political crews and seapost registry.
 * If only the registry commit survived, re-enable the scan. If only the
 * ledger survived, restore the commit without spawning duplicate pirates.
 * When a committed crew's members died, its ledger community still exists:
 * retain registry completion to prevent infinite resurrection loops.
 */
public final class SeapostReconciler {
    private SeapostReconciler(){}
    public record Result(int reopened,int committed) {}
    public static String origin(String key){
        if(key==null)throw new IllegalArgumentException("Seapost key null");
        int hash=key.lastIndexOf('#'),colon=key.lastIndexOf(':');
        if(hash<1||colon<=hash)throw new IllegalArgumentException("Seapost key malformed");
        try {
            int cx=Integer.parseInt(key.substring(hash+1,colon));
            int cz=Integer.parseInt(key.substring(colon+1));
            String ship=ShipOrigin.key(key.substring(0,hash),List.of(SeapostRegistry.tag(cx,cz)));
            if(ship==null)throw new IllegalArgumentException("Seapost ship origin invalid");
            return "SHIP_ORIGIN:"+ship;
        }catch(NumberFormatException err){throw new IllegalArgumentException("Seapost coordinates invalid",err);}
    }
    public static Result reconcile(CommunityLedger ledger,SeapostRegistry registry){
        Objects.requireNonNull(ledger);Objects.requireNonNull(registry);
        Set<String> matched=new HashSet<>();
        for(var community:ledger.communities())if("tribesofmca:pirates".equals(community.culture)
            && community.origin.startsWith("SHIP_ORIGIN:"))matched.add(community.origin);
        int removed=0,added=0;
        // A committed seapost without an existing ledger is an incomplete commit.
        for(String key:registry.completedKeys()){
            if(!matched.contains(origin(key)) && registry.reopen(key))removed++;
        }
        // Only the authentic FOT origin namespace may commit a registry entry.
        for(var community:ledger.communities()){
            if(!"tribesofmca:pirates".equals(community.culture))continue;
            String value=community.origin;
            if(!value.startsWith("SHIP_ORIGIN:"))continue;
            String ship=value.substring("SHIP_ORIGIN:".length());
            int delimiter=ship.lastIndexOf('#');
            if(delimiter<0)continue;
            String tag=ship.substring(delimiter+1);
            if(!tag.startsWith("pmca_origin_fot_"))continue;
            // The dimension and coordinates are decoded only from ledger-managed tags;
            // ordinary manually registered crews cannot impersonate an FOT post.
            String coords=tag.substring("pmca_origin_fot_".length());
            String[] pair=coords.split("_",-1);
            if(pair.length!=2)continue;
            try {
                int cx=decode(pair[0]),cz=decode(pair[1]);
                String key=SeapostRegistry.key(ship.substring(0,delimiter),cx,cz);
                if(!origin(key).equals(value))continue;
                if(registry.complete(key))added++;
            }catch(IllegalArgumentException invalid){ /* unrelated ship origin */ }
        }
        return new Result(removed,added);
    }
    private static int decode(String part){
        if(part.startsWith("n")){
            long n=Long.parseLong(part.substring(1));
            return Math.toIntExact(-n);
        }
        return Integer.parseInt(part);
    }
}
