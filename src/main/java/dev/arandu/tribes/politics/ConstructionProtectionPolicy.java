package dev.arandu.tribes.politics;

import java.util.*;

/**
 * Fail-closed policy for structure placement from an addon that does not own the
 * world/claims. Physical block editing does not necessarily fire block-place
 * events, therefore an OP or empty air volume is NOT sufficient claim consent.
 *
 * If a supported third-party claims authority is present but no verified
 * authorization bridge exists, both manual and automated structure placement
 * must be BLOCKED. This is intentionally conservative, never a claim-bypass.
 */
public final class ConstructionProtectionPolicy {
    private ConstructionProtectionPolicy(){}
    public static final int SPAWN_BUFFER_BLOCKS=64;
    public static final int MAX_XZ=32, MAX_HEIGHT=24;
    private static final Set<String> CLAIM_IDS=Set.of(
        "ftbchunks", "openpartiesandclaims", "flan", "minecolonies",
        "claimit", "landclaiming", "mychunk", "goml", "territorial",
        "flanclaiming", "charmoniumclaims");
    public enum Denial {
        NONE, UNKNOWN_PERMISSION, CLAIMS_MOD_PRESENT, SPAWN_BUFFER,
        OUTSIDE_WORLD_BORDER, INVALID_TEMPLATE, CHUNKS_UNLOADED,
        OCCUPIED_VOLUME, UNSUPPORTED_FOUNDATION
    }
    public record Evaluation(Denial denial, String reason) {
        public Evaluation {Objects.requireNonNull(denial);Objects.requireNonNull(reason);}
        public boolean allowed(){return denial==Denial.NONE;}
    }
    public static Set<String> knownClaims(Collection<String> loadedModIds) {
        if(loadedModIds==null)return CLAIM_IDS;
        Set<String> found=new TreeSet<>();
        for(String mod:loadedModIds)if(mod!=null && CLAIM_IDS.contains(mod.toLowerCase(Locale.ROOT)))
            found.add(mod.toLowerCase(Locale.ROOT));
        return Collections.unmodifiableSet(found);
    }
    /** Keep common 'is_claim_protected' modpack false positives out of a scanner. */
    public static Evaluation assess(Collection<String> loadedMods,boolean operatorOrApproved,
                                    boolean withinBorder,boolean nearSpawn,
                                    int width,int height,int depth,
                                    boolean chunksLoaded,boolean empty,boolean solidFloor){
        if(!operatorOrApproved)return new Evaluation(Denial.UNKNOWN_PERMISSION,"Sem permissao de construcao aprovada");
        if(!knownClaims(loadedMods).isEmpty())return new Evaluation(Denial.CLAIMS_MOD_PRESENT,
            "Claims instalados sem adaptador de permissao verificado: "+knownClaims(loadedMods));
        if(width<1||width>MAX_XZ||height<1||height>MAX_HEIGHT||depth<1||depth>MAX_XZ)
            return new Evaluation(Denial.INVALID_TEMPLATE,"Dimensoes NBT fora dos limites");
        if(!withinBorder)return new Evaluation(Denial.OUTSIDE_WORLD_BORDER,"Volume fora da fronteira mundial");
        if(nearSpawn)return new Evaluation(Denial.SPAWN_BUFFER,"Area reservada perto do spawn do mundo");
        if(!chunksLoaded)return new Evaluation(Denial.CHUNKS_UNLOADED,"Chunks da obra nao carregados");
        if(!solidFloor)return new Evaluation(Denial.UNSUPPORTED_FOUNDATION,"Piso sem suporte solido");
        if(!empty)return new Evaluation(Denial.OCCUPIED_VOLUME,"Volume ocupado por blocos existentes");
        return new Evaluation(Denial.NONE,"Terreno sem bloqueios verificados; confira outros plugins de protecao");
    }
    public static boolean nearSpawn(boolean overworld,int originX,int originZ,int spawnX,int spawnZ){
        if(!overworld)return false;
        long x=(long)originX-spawnX,z=(long)originZ-spawnZ;
        if(Math.abs(x)>=SPAWN_BUFFER_BLOCKS||Math.abs(z)>=SPAWN_BUFFER_BLOCKS)return false;
        return x*x+z*z<(long)SPAWN_BUFFER_BLOCKS*SPAWN_BUFFER_BLOCKS;
    }
}
