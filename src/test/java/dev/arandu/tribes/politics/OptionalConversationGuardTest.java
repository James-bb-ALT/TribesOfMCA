package dev.arandu.tribes.politics;

import java.util.UUID;
import dev.arandu.tribes.politics.OptionalConversationGuard.Status;

/** Regression: simulate exact public API of MCA Conversations 1.8.0. */
public final class OptionalConversationGuardTest {
    private static int checks=0;
    private static void yes(boolean ok){checks++;if(!ok)throw new AssertionError("Conversation guard check "+checks);}
    public static final class FakeSessions {
        private static UUID active;
        public static boolean hasSessionWith(UUID target){return target.equals(active);}
    }
    public static final class MissingMethod {public static boolean notTheMethod(UUID id){return false;}}
    public static final class WrongReturn {public static Boolean hasSessionWith(UUID id){return true;}}
    public static final class CrashingApi {public static boolean hasSessionWith(UUID id){throw new IllegalStateException("broken addon");}}
    public static final class PrivateApi {private static boolean hasSessionWith(UUID id){return true;}}
    public static final class WrongArg {public static boolean hasSessionWith(String id){return true;}}
    public static void main(String[] args) {
        UUID alice=UUID.randomUUID(), bob=UUID.randomUUID();FakeSessions.active=alice;
        yes(OptionalConversationGuard.inspect(false,alice,FakeSessions.class)==Status.NOT_INSTALLED);
        yes(OptionalConversationGuard.inspect(false,null,null)==Status.NOT_INSTALLED);
        yes(OptionalConversationGuard.inspect(true,alice,FakeSessions.class)==Status.ACTIVE);
        yes(!OptionalConversationGuard.inspect(true,alice,FakeSessions.class).canInteract());
        yes(OptionalConversationGuard.inspect(true,bob,FakeSessions.class)==Status.FREE);
        yes(OptionalConversationGuard.inspect(true,bob,FakeSessions.class).canInteract());
        yes(OptionalConversationGuard.inspect(true,null,FakeSessions.class)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,null)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,MissingMethod.class)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,WrongReturn.class)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,CrashingApi.class)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,PrivateApi.class)==Status.UNKNOWN);
        yes(OptionalConversationGuard.inspect(true,alice,WrongArg.class)==Status.UNKNOWN);
        yes(!Status.UNKNOWN.canInteract());
        yes(!Status.ACTIVE.canInteract());
        yes(Status.FREE.canInteract());
        yes(Status.NOT_INSTALLED.canInteract());
        yes(OptionalConversationGuard.inspect(true,alice)==Status.UNKNOWN); // no real MCA jar in standalone tests
        System.out.println("OptionalConversationGuardTest: "+checks+" checks passed");
    }
}
