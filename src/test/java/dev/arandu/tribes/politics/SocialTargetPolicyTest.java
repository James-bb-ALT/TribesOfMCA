package dev.arandu.tribes.politics;
import java.util.UUID;
public final class SocialTargetPolicyTest {
    private static int checks;
    private static void yes(boolean x){checks++;if(!x)throw new AssertionError("Social target mismatch at "+checks);}
    public static void main(String[] ignored){
        UUID a=UUID.randomUUID(), b=UUID.randomUUID();String overworld="minecraft:overworld";
        yes(SocialTargetPolicy.eligible(a,a,overworld,overworld,64,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,b,overworld,overworld,4,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,"minecraft:the_nether",overworld,4,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,64.0001,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,-1,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,Double.NaN,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,Double.POSITIVE_INFINITY,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,4,false,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,4,true,false,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,4,true,true,false,false));
        yes(!SocialTargetPolicy.eligible(a,a,overworld,overworld,4,true,true,true,true));
        yes(!SocialTargetPolicy.eligible(null,a,overworld,overworld,4,true,true,true,false));
        yes(!SocialTargetPolicy.eligible(a,a,null,overworld,4,true,true,true,false));
        System.out.println("SocialTargetPolicyTest: "+checks+" checks passed");
    }
}
