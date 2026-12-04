package dev.arandu.tribes.politics;
import java.util.Optional;
import java.util.UUID;
public final class JurisdictionPolicyTest {
    private static int count;
    private static void yes(boolean cond,String label){count++;if(!cond)throw new AssertionError(label);}
    public static void main(String[] args){
        var player=UUID.randomUUID();
        var kingdom=new KingdomsCivicReader.Identity("settlement1","realm1","settlement2","realm2","MCA");
        var capital=new CapitalJurisdictionReader.Snapshot(UUID.randomUUID(),22,"minecraft:overworld",UUID.randomUUID(),
            UUID.randomUUID(),player,true,false,true,"MONARCHY");
        var none=JurisdictionPolicy.evaluate(Optional.empty(),Optional.empty(),player);
        yes(none.scope()==JurisdictionPolicy.Scope.LOCAL_TRIBES,"no external control");
        yes(!none.externalSovereignty(),"no external sovereignty by default");
        var kg=JurisdictionPolicy.evaluate(Optional.of(kingdom),Optional.empty(),player);
        yes(kg.scope()==JurisdictionPolicy.Scope.KINGDOMS_RECOGNIZED,"Kingdoms recognized");
        yes(kg.externalSovereignty(),"Kingdoms counts as external authority");
        var cp=JurisdictionPolicy.evaluate(Optional.empty(),Optional.of(capital),player);
        yes(cp.scope()==JurisdictionPolicy.Scope.CAPITALS_RECOGNIZED,"Capitals recognized");
        yes(cp.playerIsExternalSovereign(),"player already sovereign in Capitals");
        var dual=JurisdictionPolicy.evaluate(Optional.of(kingdom),Optional.of(capital),player);
        yes(dual.scope()==JurisdictionPolicy.Scope.DUAL_EXTERNAL,"dual external authority");
        yes(dual.explanation().contains("nenhuma sucessao"),"no external succession claims");
        yes(!JurisdictionPolicy.evaluate(Optional.empty(),Optional.of(capital),UUID.randomUUID()).playerIsExternalSovereign(),"not any player is king");
        var unknown=new KingdomsCivicReader.Identity("","","","","none");
        yes(JurisdictionPolicy.evaluate(Optional.of(unknown),Optional.empty(),player).scope()==JurisdictionPolicy.Scope.LOCAL_TRIBES,"empty Kingdoms identity not sovereignty");
        yes(JurisdictionPolicy.evaluate(null,null,null).scope()==JurisdictionPolicy.Scope.LOCAL_TRIBES,"null optional inputs safe");
        System.out.println("JurisdictionPolicyTest: "+count+" checks OK, external authority classification");
    }
}
