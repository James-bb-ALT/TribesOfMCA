package dev.arandu.tribes.politics;

import java.util.*;

/** Local Tribes trade agreements, independent of either dwarf mod's reputation/government. */
public final class DwarfDiplomacy {
    public static final long CONTACT_COOLDOWN=1200, TRADE_COOLDOWN=12000;
    public static final class Relation {
        public int trust;
        public long contactAt,tradeAt;
        public boolean pact,pending;
        public String receipt="";
    }
    private DwarfDiplomacy() {}
    public static void greet(Relation r,long tick) {
        if(tick<r.contactAt)throw new IllegalArgumentException("Aguarde novo encontro diplomatico");
        r.trust=Math.min(100,r.trust+10);r.contactAt=tick+CONTACT_COOLDOWN;
    }
    public static void sign(Relation r,boolean nativeFriendly) {
        if(!nativeFriendly || r.trust<20)throw new IllegalArgumentException("Exige reputacao nativa nao negativa e confianca local 20");
        r.pact=true;
    }
    public static void assault(Relation r) {r.trust=Math.max(-100,r.trust-40);r.pact=false;}
    public static void reserve(Relation r,long tick,boolean nativeFriendly) {
        if(!nativeFriendly || !r.pact || r.trust<20 || r.pending || tick<r.tradeAt)
            throw new IllegalArgumentException("Troca bloqueada: pacto, reputacao, cooldown ou reserva PENDING");
        r.pending=true;
    }
    public static void confirm(Relation r,long tick,String receipt) {
        if(!r.pending)throw new IllegalStateException("Troca sem reserva");
        if(receipt==null || receipt.isBlank() || receipt.length()>512)throw new IllegalArgumentException("Recibo invalido");
        r.receipt=receipt;r.tradeAt=tick+TRADE_COOLDOWN;r.pending=false;
    }
}
