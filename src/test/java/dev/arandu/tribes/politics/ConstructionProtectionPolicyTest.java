package dev.arandu.tribes.politics;
import java.util.*;

public final class ConstructionProtectionPolicyTest {
    static int checks;
    static void ok(boolean value,String reason){checks++;if(!value)throw new AssertionError(reason);}
    static ConstructionProtectionPolicy.Evaluation evaluate(Collection<String> mods,boolean op,boolean border,
        boolean spawn,int w,int h,int d,boolean loaded,boolean clear,boolean floor){
        return ConstructionProtectionPolicy.assess(mods,op,border,spawn,w,h,d,loaded,clear,floor);
    }
    static void deny(ConstructionProtectionPolicy.Denial kind,Collection<String> mods,boolean op,
        boolean border,boolean spawn,int w,int h,int d,boolean loaded,boolean clear,boolean floor){
        var result=evaluate(mods,op,border,spawn,w,h,d,loaded,clear,floor);
        ok(!result.allowed() && result.denial()==kind,kind.name());
    }
    public static void main(String[] args){
        for(String culture:CultureCatalog.ids()){
            ok(CivicDevelopment.design(culture).projects().size()==3,"all culture projects");
            ok(evaluate(List.of("forge","minecraft","mcakingdoms"),true,true,false,13,7,11,true,true,true).allowed(),"permission and clear land");
            deny(ConstructionProtectionPolicy.Denial.UNKNOWN_PERMISSION,List.of(),false,true,false,13,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.OUTSIDE_WORLD_BORDER,List.of(),true,false,false,13,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.SPAWN_BUFFER,List.of(),true,true,true,13,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.INVALID_TEMPLATE,List.of(),true,true,false,33,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.CHUNKS_UNLOADED,List.of(),true,true,false,13,7,11,false,true,true);
            deny(ConstructionProtectionPolicy.Denial.OCCUPIED_VOLUME,List.of(),true,true,false,13,7,11,true,false,true);
            deny(ConstructionProtectionPolicy.Denial.UNSUPPORTED_FOUNDATION,List.of(),true,true,false,13,7,11,true,true,false);
            deny(ConstructionProtectionPolicy.Denial.CLAIMS_MOD_PRESENT,List.of("FTBCHUNKS"),true,true,false,13,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.CLAIMS_MOD_PRESENT,List.of("openpartiesandclaims"),true,true,false,13,7,11,true,true,true);
            deny(ConstructionProtectionPolicy.Denial.CLAIMS_MOD_PRESENT,List.of("minecolonies"),true,true,false,13,7,11,true,true,true);
            ok(!ConstructionProtectionPolicy.nearSpawn(false,0,0,0,0),"nonoverworld not spawn limited");
            ok(ConstructionProtectionPolicy.nearSpawn(true,63,0,0,0),"inside spawn radius");
            ok(!ConstructionProtectionPolicy.nearSpawn(true,64,0,0,0),"outside spawn radius");
            ok(!ConstructionProtectionPolicy.nearSpawn(true,Integer.MAX_VALUE,0,Integer.MIN_VALUE,0),"long arithmetic avoids overflow");
        }
        ok(ConstructionProtectionPolicy.knownClaims(List.of("forge","minecraft","NoClaims")).isEmpty(),"no false positive");
        ok(ConstructionProtectionPolicy.knownClaims(List.of("fTbChUnKs","FlAn")).size()==2,"case insensitive");
        ok(!ConstructionProtectionPolicy.knownClaims(null).isEmpty(),"unknown mod state fails closed");
        System.out.println("ConstructionProtectionPolicyTest: "+checks+" assertions OK, six cultures and claims/terrain gates");
    }
}
