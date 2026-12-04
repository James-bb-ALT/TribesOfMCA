package dev.arandu.tribes.politics;

/** Contracts against fake signatures; static binary verification checks the actual MCA JAR. */
public final class McaPersonalityReaderTest {
    private static int n;
    static void check(boolean value,String message){n++;if(!value)throw new AssertionError(message);}
    public static final class Brain {
        private final Object id;
        public Brain(Object id){this.id=id;}
        public Object getPersonalityId(){return id;}
    }
    public static class Villager {
        private final Object brain;
        public Villager(Object brain){this.brain=brain;}
        public Object getVillagerBrain(){return brain;}
    }
    public static final class Broken {public Object getVillagerBrain(){throw new IllegalStateException("no brain");}}
    public static final class MalformedBrain {public Object unrelated(){return "mca:grumpy";}}
    public static final class NoBrain {public Object missing(){return null;}}
    public static void main(String[] args){
        check(McaPersonalityReader.read(null)==null,"null fails closed");
        check(McaPersonalityReader.read(new NoBrain())==null,"missing method fails closed");
        check(McaPersonalityReader.read(new Villager(null))==null,"null brain fails closed");
        check(McaPersonalityReader.read(new Villager(new MalformedBrain()))==null,"absent brain personality fails closed");
        check(McaPersonalityReader.read(new Villager(new Brain(null)))==null,"null personality fails closed");
        check("mca:grumpy".equals(McaPersonalityReader.read(new Villager(new Brain("MCA:GRUMPY")))),"lowercase stable ID");
        check("mca:peaceful".equals(McaPersonalityReader.read(new Villager(new Brain("mca:peaceful")))),"peaceful preserved");
        check("mca:witty".equals(McaPersonalityReader.read(new Villager(new Brain("mca:witty")))),"witty preserved");
        check("mca:greedy".equals(McaPersonalityReader.read(new Villager(new Brain("mca:greedy")))),"greedy preserved");
        check("grumpy".equals(McaPersonalityReader.read(new Villager(new Brain("GRUMPY")))),"unqualified ID supported");
        check(McaPersonalityReader.read(new Villager(new Brain("\"bad\"")))==null,"unsafe quote rejected");
        check(McaPersonalityReader.read(new Villager(new Brain("not a registry id")))==null,"whitespace ID rejected");
        check(McaPersonalityReader.read(new Villager(new Brain("@command")))==null,"punctuation ID rejected");
        check(McaPersonalityReader.read(new Villager(new Brain("a".repeat(129))))==null,"unbounded ID rejected");
        check(McaPersonalityReader.read(new Broken())==null,"reflection exception contained");
        check(McaPersonalityReader.read(new Villager(new Brain("   MCA:CRABBY  "))).equals("mca:crabby"),"whitespace trimmed");
        check(McaPersonalityReader.read(new Villager(new Brain("")))==null,"empty personality not invented");
        check(McaPersonalityReader.read(new Villager(new Brain("_")))!=null,"valid symbolic registry token");
        System.out.println("McaPersonalityReaderTest: "+n+" assertions OK");
    }
}
