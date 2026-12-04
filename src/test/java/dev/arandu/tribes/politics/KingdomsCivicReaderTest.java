package dev.arandu.tribes.politics;

import java.util.Optional;
import java.util.UUID;

/** ABI and non-mutation checks for the read-only MCA Kingdoms civic identity bridge. */
public final class KingdomsCivicReaderTest {
    private static int checks;
    static void ok(boolean condition,String message){checks++;if(!condition)throw new AssertionError(message);}
    public static final class Citizen { }
    public static final class IdentityView {
        public Optional<UUID> originSettlement(){return Optional.of(UUID.fromString("11111111-1111-1111-1111-111111111111"));}
        public Optional<String> originKingdom(){return Optional.of("mcakingdoms:realm_north");}
        public Optional<UUID> residenceSettlement(){return Optional.empty();}
        public Optional<String> residenceKingdom(){return Optional.of("mcakingdoms:realm_east");}
        public String source(){return "MCA";}
    }
    public static final class Service {
        int readCalls;
        int writeCalls;
        public Optional<IdentityView> getCivicIdentity(Citizen citizen){readCalls++;return Optional.of(new IdentityView());}
        public void setKingdom(Object ignored){writeCalls++;}
    }
    public static final class EmptyService {
        public Optional<IdentityView> getCivicIdentity(Citizen citizen){return Optional.empty();}
    }
    public interface PublicIdentityApi {
        Optional<UUID> originSettlement();
        Optional<String> originKingdom();
        Optional<UUID> residenceSettlement();
        Optional<String> residenceKingdom();
        String source();
    }
    private static final class PackagePrivateIdentity implements PublicIdentityApi {
        public Optional<UUID> originSettlement(){return Optional.empty();}
        public Optional<String> originKingdom(){return Optional.of("mcakingdoms:coast");}
        public Optional<UUID> residenceSettlement(){return Optional.empty();}
        public Optional<String> residenceKingdom(){return Optional.empty();}
        public String source(){return "INHERITED";}
    }
    public interface PublicServiceApi {
        Optional<PublicIdentityApi> getCivicIdentity(Citizen citizen);
    }
    private static final class PackagePrivateService implements PublicServiceApi {
        public Optional<PublicIdentityApi> getCivicIdentity(Citizen citizen){
            return Optional.of(new PackagePrivateIdentity());
        }
    }
    public static final class BrokenIdentity {
        public String originSettlement(){return "not optional";}
        public Optional<String> originKingdom(){return Optional.empty();}
        public Optional<UUID> residenceSettlement(){return Optional.empty();}
        public Optional<String> residenceKingdom(){return Optional.empty();}
        public String source(){return "MCA";}
    }
    public static final class BrokenService {
        public Optional<BrokenIdentity> getCivicIdentity(Citizen citizen){return Optional.of(new BrokenIdentity());}
    }
    public static void main(String[] args){
        Service service=new Service();Citizen citizen=new Citizen();
        var r=KingdomsCivicReader.read(service,citizen).orElseThrow();
        ok(r.originSettlement().equals("11111111-1111-1111-1111-111111111111"),"origin ID");
        ok(r.originKingdom().equals("mcakingdoms:realm_north"),"origin realm");
        ok(r.residenceSettlement().isEmpty(),"unknown residence settlement preserved");
        ok(r.residenceKingdom().equals("mcakingdoms:realm_east"),"residence realm");
        ok(r.source().equals("MCA"),"source");
        ok(service.readCalls==1,"one passive read");
        ok(service.writeCalls==0,"no Kingdoms write");
        ok(KingdomsCivicReader.read(null,citizen).isEmpty(),"missing service");
        ok(KingdomsCivicReader.read(service,null).isEmpty(),"missing citizen");
        ok(KingdomsCivicReader.read(new EmptyService(),citizen).isEmpty(),"no external identity");
        ok(KingdomsCivicReader.read(new BrokenService(),citizen).isEmpty(),"schema mismatch fails closed");
        ok(KingdomsCivicReader.read(new Object(),citizen).isEmpty(),"missing public API");
        var inaccessibleImplementation=KingdomsCivicReader.read(new PackagePrivateService(),citizen).orElseThrow();
        ok(inaccessibleImplementation.originKingdom().equals("mcakingdoms:coast"),
            "package-private Kingdoms implementation accessed via public API interface");
        ok(inaccessibleImplementation.source().equals("INHERITED"),"public interface source");
        System.out.println("KingdomsCivicReaderTest: "+checks+" checks OK");
    }
}
