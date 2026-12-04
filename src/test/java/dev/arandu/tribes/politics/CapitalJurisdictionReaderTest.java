package dev.arandu.tribes.politics;

import java.util.Optional;
import java.util.UUID;

/** MCA Capitals 1.3.7 public getter ABI, optionality and no mutation. */
public final class CapitalJurisdictionReaderTest {
    static int checks;
    static void yes(boolean result,String label){checks++;if(!result)throw new AssertionError(label);}
    private static final UUID CAPITAL=UUID.fromString("11111111-1111-1111-1111-111111111111");
    private static final UUID RULER=UUID.fromString("22222222-2222-2222-2222-222222222222");
    public static final class CapitalRecordDouble {
        public UUID getCapitalId(){return CAPITAL;}
        public Integer getVillageId(){return 45;}
        public String getVillageDimensionId(){return "minecraft:overworld";}
        public UUID getSovereign(){return RULER;}
        public UUID getHeir(){return null;}
        public UUID getPlayerSovereignId(){return RULER;}
        public boolean isPlayerSovereign(){return true;}
        public boolean isMonarchyRejected(){return false;}
        public boolean isRoyalCharterIssued(){return true;}
        public String getState(){return "RECOGNIZED";}
        public void setSovereign(UUID value){throw new AssertionError("Never write MCA Capitals");}
    }
    public static final class ManagerDouble {
        public static int reads;
        public static CapitalRecordDouble getCapitalForResident(UUID id){reads++;return new CapitalRecordDouble();}
        public static CapitalRecordDouble getCapitalBySovereign(UUID id){reads++;return new CapitalRecordDouble();}
    }
    public static final class MissingManager {
        public static Object getCapitalForResident(UUID id){return null;}
    }
    public static final class InvalidManager {
        public static Object getCapitalForResident(UUID id){return new Object();}
    }
    public static final class MutableManager {
        public Object getCapitalForResident(UUID id){return new CapitalRecordDouble();}
    }
    public static void main(String[] args){
        var citizen=UUID.randomUUID();
        var item=CapitalJurisdictionReader.read(ManagerDouble.class,"getCapitalForResident",citizen).orElseThrow();
        yes(item.capitalId().equals(CAPITAL),"id from public API");
        yes(item.villageId()==45,"village id");
        yes(item.dimension().equals("minecraft:overworld"),"dimension");
        yes(item.sovereign().equals(RULER),"sovereign");
        yes(item.heir()==null,"unknown heir remains unknown");
        yes(item.playerSovereign().equals(RULER),"player sovereign");
        yes(item.playerRuled(),"player-led");
        yes(!item.monarchyRejected(),"monarchy not rejected");
        yes(item.charterIssued(),"charter");
        yes(item.state().equals("RECOGNIZED"),"capital state");
        yes(ManagerDouble.reads==1,"one read and zero writes");
        yes(CapitalJurisdictionReader.read(ManagerDouble.class,"getCapitalBySovereign",citizen).isPresent(),"sovereign reader");
        yes(CapitalJurisdictionReader.read(ManagerDouble.class,"setSovereign",citizen).isEmpty(),"writes disallowed");
        yes(CapitalJurisdictionReader.read(MissingManager.class,"getCapitalForResident",citizen).isEmpty(),"missing residency");
        yes(CapitalJurisdictionReader.read(InvalidManager.class,"getCapitalForResident",citizen).isEmpty(),"ABI mismatch");
        yes(CapitalJurisdictionReader.read(MutableManager.class,"getCapitalForResident",citizen).isEmpty(),"non-static API rejected");
        yes(CapitalJurisdictionReader.read(null,"getCapitalForResident",citizen).isEmpty(),"null manager rejected");
        yes(CapitalJurisdictionReader.read(ManagerDouble.class,"getCapitalForResident",null).isEmpty(),"null citizen rejected");
        yes(CapitalJurisdictionReader.read(ManagerDouble.class,null,citizen).isEmpty(),"null operation rejected");
        System.out.println("CapitalJurisdictionReaderTest: "+checks+" checks OK; MCA Capitals public read-only contract");
    }
}
