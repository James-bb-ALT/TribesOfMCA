package dev.arandu.tribes.politics;

import java.util.*;

public final class CultureIdentityPolicyTest {
    private static int count;
    private static void eq(String expected,String actual){count++;if(!Objects.equals(expected,actual))throw new AssertionError(expected+" != "+actual);}
    public static void main(String[] args){
        eq("false",String.valueOf(CultureIdentityPolicy.isOwnFot(null)));
        eq("false",String.valueOf(CultureIdentityPolicy.isOwnFot(Set.of("tribes_fot_autospawn","pmca_seapost"))));
        eq("true",String.valueOf(CultureIdentityPolicy.isOwnFot(Set.of("tribes_fot_autospawn","pmca_seapost","pmca_origin_fot_10_n5"))));
        for(String culture:CultureCatalog.ids()){
            eq(culture,CultureIdentityPolicy.resolve(culture,Set.of()));
            eq(culture,CultureIdentityPolicy.resolve(culture,Set.of("tribes_fot_autospawn")));
            eq(culture,CultureIdentityPolicy.resolve(culture,Set.of("pmca_seapost")));
        }
        for(String culture:CultureCatalog.ids()){
            eq("tribesofmca:pirates",CultureIdentityPolicy.resolve(culture,
                Set.of("tribes_fot_autospawn","pmca_seapost","pmca_origin_fot_10_n5")));
        }
        eq(null,CultureIdentityPolicy.resolve(null,Set.of()));
        eq("tribesofmca:pirates",CultureIdentityPolicy.resolve(null,Set.of("pmca_seapost")));
        eq(null,CultureIdentityPolicy.resolve("unknown",Set.of()));
        eq("tribesofmca:nordic",CultureIdentityPolicy.resolve("tribesofmca:nordic",
                Set.of("tribes_fot_autospawn","pmca_seapost","pmca_origin_another_ship")));
        eq("tribesofmca:pirates",CultureIdentityPolicy.resolve(null,Set.of("pmca_origin_fot_n2147483648_2147483647")));
        eq(null,CultureIdentityPolicy.resolve("tribesofmca:unknown",Set.of("tribes_fot_autospawn")));
        System.out.println("CultureIdentityPolicyTest: "+count+" checks passed");
    }
}
