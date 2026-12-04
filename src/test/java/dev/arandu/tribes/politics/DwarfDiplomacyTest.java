package dev.arandu.tribes.politics;

public final class DwarfDiplomacyTest {
    private static void denied(Runnable action) {try {action.run();throw new AssertionError();}catch(IllegalArgumentException|IllegalStateException expected){}}
    public static void main(String[] args) {
        var r=new DwarfDiplomacy.Relation();
        denied(()->DwarfDiplomacy.reserve(r,0,true));
        DwarfDiplomacy.greet(r,0);denied(()->DwarfDiplomacy.greet(r,1));
        denied(()->DwarfDiplomacy.sign(r,true));
        DwarfDiplomacy.greet(r,1200);denied(()->DwarfDiplomacy.sign(r,false));
        DwarfDiplomacy.sign(r,true);
        denied(()->DwarfDiplomacy.reserve(r,1200,false));
        DwarfDiplomacy.reserve(r,1200,true);
        denied(()->DwarfDiplomacy.reserve(r,1200,true));
        DwarfDiplomacy.confirm(r,1200,"8 wheat <> 8 iron_ingot");
        assert !r.pending && r.tradeAt==13200 && r.receipt.contains("iron");
        denied(()->DwarfDiplomacy.reserve(r,1201,true));
        DwarfDiplomacy.reserve(r,13200,true);
        DwarfDiplomacy.assault(r);assert !r.pact && r.trust==-20 && r.pending;
        denied(()->DwarfDiplomacy.reserve(r,24000,true));
        System.out.println("DwarfDiplomacyTest PASS");
    }
}
