package dev.arandu.tribes.politics;
import java.util.*;
/** Adversarial conditions: unsupported cultures and cross-culture merges must fail closed. */
public final class CultureSecurityTest {
    private static int checks;
    private static void ok(boolean b,String name){checks++;if(!b)throw new AssertionError(name);}
    private static void reject(Runnable r,String name){boolean fail=false;try{r.run();}catch(IllegalArgumentException good){fail=true;}ok(fail,name);}
    private static UUID u(){return UUID.randomUUID();}
    public static void main(String[] args){
        var l=new CommunityLedger();
        String village="minecraft:overworld#77";
        UUID shared=u(),a=u(),b=u(),c=u(),d=u();
        var first=l.villageCrew(village,"tribesofmca:nordic",List.of(shared,a,b),100);
        var second=l.villageCrew(village,"tribesofmca:maya",List.of(shared,c,d),100);
        ok(first.members.contains(shared),"first claims shared NPC");
        ok(!second.members.contains(shared),"NPC cannot be double-registered");
        ok(second.members.size()==2,"other culture still founded independently");
        ok(!first.id.equals(second.id),"separate governance");
        reject(()->l.villageCrew(village,"tribesofmca:fake",List.of(u(),u()),100),"forged culture rejected");
        reject(()->l.found(u(),List.of(u(),u()),"tribesofmca:FAKE",200,false),"case mismatch rejected");
        reject(()->CultureCatalog.require("tribesofmca:pirates "),"trailing space rejected");
        var third=l.villageCrew("minecraft:the_nether#77","tribesofmca:nordic",List.of(u(),u()),300);
        ok(!first.id.equals(third.id),"different dimension not merged");
        l.validate();
        ok(l.communities().size()==3,"three valid communities");
        System.out.println("PASS: "+checks+" cultural isolation and security checks");
    }
}
