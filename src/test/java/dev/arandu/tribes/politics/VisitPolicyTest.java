package dev.arandu.tribes.politics;
public final class VisitPolicyTest {
    public static void main(String[] args) {
        String a="tribesofmca:nordic",b="tribesofmca:maya";
        if(!VisitPolicy.eligible(a,b,b,24000,24000,64,true))throw new AssertionError("valid arrival");
        if(VisitPolicy.eligible(a,b,b,23999,24000,64,true)||VisitPolicy.eligible(a,a,a,1,0,1,true)||VisitPolicy.eligible(a,b,a,1,0,1,true)||VisitPolicy.eligible(a,b,b,1,0,65,true)||VisitPolicy.eligible(a,b,b,1,0,1,false)||VisitPolicy.eligible("other",b,b,1,0,1,true))throw new AssertionError("invalid visit");
        if(!VisitPolicy.reaction(true,true,10).equals("cautious")||!VisitPolicy.reaction(false,true,0).equals("trade_invitation")||!VisitPolicy.reaction(false,false,2).equals("stories")||!VisitPolicy.reaction(false,false,0).equals("welcome"))throw new AssertionError("reaction precedence");
        System.out.println("VisitPolicyTest PASS: locality, cooldown boundary, inactivity, unknown cultures and four reactions");
    }
}
