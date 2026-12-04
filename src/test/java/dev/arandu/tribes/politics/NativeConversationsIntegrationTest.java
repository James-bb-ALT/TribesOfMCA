package dev.arandu.tribes.politics;

import java.nio.file.*;
import java.util.*;

/** ABI simulation & state migration. The actual runtime API is verified by javap. */
public final class NativeConversationsIntegrationTest {
    private static int assertions;
    static void check(boolean yes,String message){assertions++;if(!yes)throw new AssertionError(message);}
    static UUID id(){return UUID.randomUUID();}
    public enum Outcome { APPRECIATED, HURT, ENGAGED, QUALIFIED, REBUFFED }
    public static final class Handle {
        private final UUID value;public Handle(UUID id){this.value=id;}
        public UUID sessionId(){return value;}
    }
    public static final class FakeSession {
        final UUID player,villager,conversation;
        long sequence;int replies;Outcome outcome;
        public FakeSession(UUID p,UUID v,UUID c,long sequence,int replies,Outcome o){
            player=p;villager=v;conversation=c;this.sequence=sequence;this.replies=replies;outcome=o;
        }
        public UUID playerId(){return player;}
        public UUID villagerId(){return villager;}
        public long submissionSeq(){return sequence;}
        public int substantiveReplies(){return replies;}
        public Optional<Handle> handle(){return conversation==null?Optional.empty():Optional.of(new Handle(conversation));}
        public long startedGameTime(){return 128L;}
        public Optional<Outcome> lastOutcome(){return Optional.ofNullable(outcome);}
    }
    public static final class FakeSessions {
        public static FakeSession active;
        public static Optional<FakeSession> raw(UUID p){return active!=null&&active.player.equals(p)?Optional.of(active):Optional.empty();}
    }
    public static final class NoApi{}
    public static void main(String[] args)throws Exception {
        UUID player=id(),npc=id(),session=id();
        check(NativeConversationReader.read(player,FakeSessions.class).isEmpty(),"no active session");
        check(NativeConversationReader.read(player,NoApi.class).isEmpty(),"unknown API fails closed");
        FakeSessions.active=new FakeSession(player,npc,session,1,1,Outcome.APPRECIATED);
        var first=NativeConversationReader.read(player,FakeSessions.class).orElseThrow();
        check(first.sessionId().equals(session),"session id extracted");
        check(first.villagerId().equals(npc),"npc identity extracted");
        check(first.outcome().equals("APPRECIATED"),"outcome extracted");
        check(first.sequence()==1&&first.substantiveReplies()==1,"substantive reply guard");
        check(NativeConversationReader.read(id(),FakeSessions.class).isEmpty(),"cannot steal other player's session");
        var policy=new NativeConversationPolicy();
        check(policy.consume(first,100),"new session credited");
        check(!policy.consume(first,101),"polling twice never gives double credit");
        FakeSessions.active.replies=1;FakeSessions.active.sequence=2;
        var duplicate=NativeConversationReader.read(player,FakeSessions.class).orElseThrow();
        check(!policy.consume(duplicate,102),"new submission without substantive answer is ignored");
        FakeSessions.active.replies=2;FakeSessions.active.sequence=3;FakeSessions.active.outcome=Outcome.HURT;
        var second=NativeConversationReader.read(player,FakeSessions.class).orElseThrow();
        check(policy.consume(second,120),"next substantive answer credited");
        check(!policy.consume(second,130),"same answer cannot be replayed");
        FakeSessions.active.replies=3;FakeSessions.active.sequence=4;FakeSessions.active.outcome=Outcome.QUALIFIED;
        check(!policy.consume(NativeConversationReader.read(player,FakeSessions.class).orElseThrow(),150),"neutral result cannot create trust");
        FakeSessions.active.replies=0;FakeSessions.active.sequence=5;
        check(NativeConversationReader.read(player,FakeSessions.class).isEmpty(),"no substantive reply rejected");
        FakeSessions.active.replies=1;FakeSessions.active.sequence=1;FakeSessions.active.outcome=Outcome.ENGAGED;
        FakeSessions.active=new FakeSession(player,npc,id(),1,1,Outcome.ENGAGED);
        check(policy.consume(NativeConversationReader.read(player,FakeSessions.class).orElseThrow(),300),"next session recognized");
        // The native chat frontend can produce an authentic session without a GUI handle.
        FakeSessions.active=new FakeSession(player,npc,null,1,1,Outcome.APPRECIATED);
        var chat=NativeConversationReader.read(player,FakeSessions.class).orElseThrow();
        check(chat.sessionId()!=null,"native chat session without GUI handle");
        check(policy.consume(chat,420),"native chat outcome credited once");
        check(!policy.consume(chat,421),"native chat outcome cannot be replayed");
        policy.reset();check(policy.tracked()==0,"reset on world stop");
        check(NativeConversationReader.read(null,FakeSessions.class).isEmpty(),"null player fails closed");

        Path temp=Files.createTempDirectory("tribes-native-mca-");
        for(String culture:CultureCatalog.ids()){
            Path file=temp.resolve(culture.replace(':','_')+".properties");
            var store=new CommunityStore(file);var l=store.ledger();
            UUID person=id(),com1=id(),com2=id(),com3=id();
            var community=l.found(person,List.of(com1,com2,com3),culture,1,false);
            check(community!=null,"community exists for "+culture);
            check(l.nativeConversation(person,com1,"APPRECIATED",10),"positive MCA event for "+culture);
            check(l.socialBond(com1,person).trust==2,"positive trust in "+culture);
            check(!l.nativeConversation(person,com1,"APPRECIATED",20),"native anti-farming cooldown");
            check(l.nativeConversation(person,com1,"HURT",210),"negative MCA event for "+culture);
            check(l.socialBond(com1,person).trust==-1,"negative trust from real MCA event");
            check(l.member(com1).resentment==2,"negative event raises resentment slightly");
            check(!l.nativeConversation(person,com1,"QUALIFIED",450),"neutral event no transaction");
            check(!l.nativeConversation(person,id(),"HURT",450),"other NPC not enrolled");
            check(!l.nativeConversation(person,com1,"FORGED",450),"unknown MCA outcome not accepted");
            check(l.nativeConversation(person,com1,"ENGAGED",450),"native contact can count after cooldown");
            check(l.socialBond(com1,person).nativeAvailableAt==650,"native cooldown persisted");
            check(l.socialBond(com1,person).contacts==3,"contact count bounded");
            l.validate();store.save();var reload=new CommunityStore(file).ledger();
            check(reload.socialBond(com1,person).nativeAvailableAt==650,"native cooldown restored after reload");
            check(!reload.nativeConversation(person,com1,"HURT",649),"no replay after restart");
            check(reload.nativeConversation(person,com1,"HURT",650),"exact expiration works");
            reload.validate();
            // Schema v1 migration from 0.8.0, without the new optional field.
            String original=Files.readString(file);
            String migrated=original.replaceAll("(?m)^s\\.[^=]*\\.nativeAvailableAt=.*(?:\\R|$)","");
            Files.writeString(file,migrated);
            var legacy=new CommunityStore(file).ledger();
            check(legacy.socialBond(com1,person).nativeAvailableAt==0,"old v1 saves migrate without a new schema");
            // Corruption must fail closed instead of overwriting a valid world.
            String damaged=original.replaceAll("(?m)(^s\\.[^=]*\\.nativeAvailableAt=)\\d+","$1-99");
            Files.writeString(file,damaged);
            boolean invalid=false;
            try{new CommunityStore(file);}catch(Exception expected){invalid=true;}
            check(invalid,"negative native cooldown rejected");
            check(Files.readString(file).equals(damaged),"corrupt save untouched");
        }
        System.out.println("NativeConversationsIntegrationTest: "+assertions+" assertions OK");
    }
}
