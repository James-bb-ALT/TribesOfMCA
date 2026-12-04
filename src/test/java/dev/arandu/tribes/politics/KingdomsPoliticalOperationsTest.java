package dev.arandu.tribes.politics;

import java.util.*;
public final class KingdomsPoliticalOperationsTest {
    static int n;static void ok(boolean t,String note){n++;if(!t)throw new AssertionError(note);}
    public static final class Person {}
    public record Receipt(boolean success,long revision,String message){}
    public interface PoliticalApi {
        long revision();
        Receipt appointRegent(Person player,UUID requestId,long revision,String kingdom,UUID regent);
        Receipt endRegency(Person player,UUID requestId,long revision,String kingdom);
        Receipt openElection(Person player,UUID requestId,long revision,String kingdom,List<UUID> candidates);
        Receipt castBallot(Person player,UUID requestId,long revision,UUID election,UUID candidate);
        Receipt closeElection(Person player,UUID requestId,long revision,UUID election);
    }
    private static final class Service implements PoliticalApi {
        int calls;long version=12;boolean authorized=true;
        public long revision(){return version;}
        private Receipt apply(UUID requestId,long revision){
            if(!authorized||requestId==null||revision!=version)return new Receipt(false,version,"permission denied/stale");
            calls++;return new Receipt(true,++version,"native ok");
        }
        public Receipt appointRegent(Person p,UUID ticket,long version,String kingdom,UUID person){return apply(ticket,version);}
        public Receipt endRegency(Person p,UUID ticket,long version,String kingdom){return apply(ticket,version);}
        public Receipt openElection(Person p,UUID ticket,long version,String kingdom,List<UUID> candidates){return apply(ticket,version);}
        public Receipt castBallot(Person p,UUID ticket,long version,UUID election,UUID candidate){return apply(ticket,version);}
        public Receipt closeElection(Person p,UUID ticket,long version,UUID election){return apply(ticket,version);}
    }
    private static KingdomsPoliticalOperations.Outcome call(Object service,KingdomsPoliticalOperations.Action act,
            UUID first,UUID second,List<UUID> candidates){
        return KingdomsPoliticalOperations.requestOnService(service,new Person(),act,"minecraft:kingdom",first,second,candidates);
    }
    public static void main(String[] args){
        Service service=new Service();UUID a=UUID.randomUUID(),b=UUID.randomUUID();
        ok(call(service,KingdomsPoliticalOperations.Action.APPOINT_REGENT,a,null,List.of()).success(),"native regent appointment");
        ok(call(service,KingdomsPoliticalOperations.Action.END_REGENCY,null,null,List.of()).success(),"native regency end");
        ok(call(service,KingdomsPoliticalOperations.Action.OPEN_ELECTION,null,null,List.of(a,b)).success(),"native election open");
        ok(call(service,KingdomsPoliticalOperations.Action.CAST_BALLOT,a,b,List.of()).success(),"native ballot");
        ok(call(service,KingdomsPoliticalOperations.Action.CLOSE_ELECTION,a,null,List.of()).success(),"native election close");
        ok(service.calls==5,"five actual public API calls");
        service.authorized=false;
        var denied=call(service,KingdomsPoliticalOperations.Action.APPOINT_REGENT,a,null,List.of());
        ok(denied.called()&&!denied.success(),"external authority denial preserved");
        ok(service.calls==5,"denial cannot create additional write");
        ok(!call(service,KingdomsPoliticalOperations.Action.OPEN_ELECTION,null,null,List.of(a)).called(),"candidate bounds enforced");
        ok(!call(service,KingdomsPoliticalOperations.Action.OPEN_ELECTION,null,null,List.of(a,a)).called(),"duplicates refused");
        ok(!call(service,KingdomsPoliticalOperations.Action.APPOINT_REGENT,null,null,List.of()).called(),"null regent refused");
        ok(!KingdomsPoliticalOperations.requestOnService(service,new Person(),KingdomsPoliticalOperations.Action.END_REGENCY,"BAD INPUT",null,null,List.of()).called(),"invalid kingdom refused");
        ok(!KingdomsPoliticalOperations.requestOnService(new Object(),new Person(),KingdomsPoliticalOperations.Action.END_REGENCY,"minecraft:kingdom",null,null,List.of()).called(),"missing API fails closed");
        ok(!KingdomsPoliticalOperations.requestOnService(null,new Person(),KingdomsPoliticalOperations.Action.END_REGENCY,"minecraft:kingdom",null,null,List.of()).called(),"missing service fails closed");
        ok(service.calls==5,"no illicit mutation via fallback");
        System.out.println("KingdomsPoliticalOperationsTest: "+n+" checks OK; native revision and permission semantics");
    }
}
