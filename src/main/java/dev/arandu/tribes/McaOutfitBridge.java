package dev.arandu.tribes;

import dev.arandu.tribes.politics.CommunityLedger;
import dev.arandu.tribes.politics.WardrobeCatalog;
import dev.arandu.tribes.politics.OutfitOwnershipPolicy;
import java.lang.reflect.*;
import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.registries.ForgeRegistries;

/** Non-invasive MCA clothing adapter. Never overwrites clothing locked by MCA or a player.
 * Existing villagers require explicit /tribes wardrobe apply. Fresh MCA births
 * can receive a preset through NewVillagerCultures; FOT role changes remain
 * restricted to the project's own proven pirate spawns.
 */
final class McaOutfitBridge {
    private McaOutfitBridge() {}
    static boolean apply(Mob npc,CommunityLedger.Role role){
        if(npc==null || !npc.getTags().contains("tribes_fot_autospawn") || !McaCultureBridge.isMca(npc))return false;
        var entityId=ForgeRegistries.ENTITY_TYPES.getKey(npc.getType());
        if(entityId==null)return false;
        WardrobeCatalog.Gender gender=switch(entityId.getPath()){
            case "male_villager" -> WardrobeCatalog.Gender.MALE;
            case "female_villager" -> WardrobeCatalog.Gender.FEMALE;
            default -> null;
        };
        if(gender==null)return false;
        String texture=WardrobeCatalog.pirateOutfit(gender,role);
        if(!applyPirate(npc,texture))return false;
        npc.removeTag("tribes_fot_outfit_pending");
        npc.addTag("tribes_fot_outfit_applied");
        return true;
    }
    /** Registered land-culture preset; callers authorize a fresh birth or an explicit wardrobe command. */
    static boolean applyCultural(Mob npc,String culture,WardrobeCatalog.Variant variant){
        if(npc==null || !McaCultureBridge.isMca(npc))return false;
        return applyExact(npc,WardrobeCatalog.culturalOutfit(culture,variant));
    }
    /** Updates only outfits this mod actually owns; supports promotions without
     * overriding a player's custom appearance or another mod's clothing lock.
     * 0.6.2 saves are recognized by their existing `tribes_fot_outfit_applied` tag.
     */
    private static boolean applyPirate(Mob npc,String texture) {
        if(!npc.getTags().contains("tribes_fot_outfit_pending")
            && !npc.getTags().contains("tribes_fot_outfit_applied"))return false;
        try {
            Object catalog=clothingList();
            if(catalog==null)return false;
            Object options=catalog.getClass().getField("clothing").get(catalog);
            if(!(options instanceof Map<?,?> registered) || !registered.containsKey(texture))return false;
            var type=npc.getClass();
            Method read=type.getMethod("getClothes");
            Method lockedGetter=type.getMethod("isClothingLocked");
            Method lock=type.getMethod("setClothingLocked",boolean.class);
            Method write=type.getMethod("setClothes",String.class);
            String current=(String)read.invoke(npc);
            boolean wasLocked=Boolean.TRUE.equals(lockedGetter.invoke(npc));
            boolean owned=npc.getTags().contains("tribes_fot_outfit_applied");
            boolean pending=npc.getTags().contains("tribes_fot_outfit_pending");
            var choice=OutfitOwnershipPolicy.decide(current,texture,wasLocked,owned,pending,
                WardrobeCatalog.pirateRolePresets());
            if(choice==OutfitOwnershipPolicy.Decision.REJECT)return false;
            if(choice==OutfitOwnershipPolicy.Decision.ALREADY_SET){
                // Legacy locked clothes with no ownership proof must not be claimed.
                if(!owned && wasLocked)return false;
                if(!owned)lock.invoke(npc,true);
                npc.addTag("tribes_fot_outfit_applied");
                return true;
            }
            if(wasLocked && owned)lock.invoke(npc,false);
            boolean applied=false;
            try {
                write.invoke(npc,texture);
                if(!texture.equals(read.invoke(npc))){
                    if(current!=null)write.invoke(npc,current);
                    return false;
                }
                npc.addTag("tribes_fot_outfit_applied");
                applied=true;
                return true;
            } finally {
                // Failed replacement must not lock an outfit we did not change.
                // Successful first application locks the new uniform; later
                // promotions preserve a deliberate unlocked state.
                lock.invoke(npc,applied ? (wasLocked || !owned) : wasLocked);
            }
        }catch(ReflectiveOperationException | LinkageError | SecurityException failed){return false;}
    }

    /** Remember ownership only after a successful application to a new NPC. */
    static boolean applyBirth(Mob npc,String texture) {
        return applyBirth(npc, texture, false);
    }

    static boolean applyBirth(Mob npc,String texture,boolean overrideMcaInitialLock) {
        try {
            boolean locked=Boolean.TRUE.equals(npc.getClass().getMethod("isClothingLocked").invoke(npc));
            if(locked && !overrideMcaInitialLock)return false;
            if(locked) {
                npc.getClass().getMethod("setClothingLocked",boolean.class).invoke(npc,false);
            }
            if(!applyExact(npc,texture)) {
                if(locked)npc.getClass().getMethod("setClothingLocked",boolean.class).invoke(npc,true);
                return false;
            }
            npc.getClass().getMethod("setClothingLocked",boolean.class).invoke(npc,true);
            if(!Boolean.TRUE.equals(npc.getClass().getMethod("isClothingLocked").invoke(npc)))return false;
            npc.getPersistentData().putString("tribes_owned_outfit",texture);
            npc.getPersistentData().putString("tribes_birth_outfit",texture);
            return true;
        } catch(ReflectiveOperationException | LinkageError | SecurityException failure){return false;}
    }
    /** Only rotate outfits we applied and still own; player/mod changes always win. */
    static boolean syncLeader(Mob npc,String culture,boolean leader) {
        return syncWardrobe(npc,culture,leader,"");
    }
    /** Null profession means Townstead could not be read: do not guess a demotion. */
    static boolean syncWardrobe(Mob npc,String culture,boolean leader,String profession) {
        if(npc==null || !McaCultureBridge.isMca(npc) || !dev.arandu.tribes.politics.CultureCatalog.supports(culture))return false;
        var data=npc.getPersistentData();
        String expected=data.getString("tribes_owned_outfit"),birth=data.getString("tribes_birth_outfit");
        if(expected.isEmpty()||birth.isEmpty())return false;
        var key=ForgeRegistries.ENTITY_TYPES.getKey(npc.getType());
        if(key==null)return false;
        WardrobeCatalog.Gender gender=switch(key.getPath()) {
            case "male_villager" -> WardrobeCatalog.Gender.MALE;
            case "female_villager" -> WardrobeCatalog.Gender.FEMALE;
            default -> null;
        };
        if(gender==null)return false;
        if(!leader && profession==null)return false;
        String professionOutfit=leader?null:WardrobeCatalog.professionOutfit(culture,gender,profession);
        String desired=leader?WardrobeCatalog.leaderOutfit(culture,gender,npc.getUUID()):
            (professionOutfit==null?birth:professionOutfit);
        try {
            var type=npc.getClass();
            String current=(String)type.getMethod("getClothes").invoke(npc);
            boolean locked=Boolean.TRUE.equals(type.getMethod("isClothingLocked").invoke(npc));
            if(!dev.arandu.tribes.politics.LeaderOutfitPolicy.mayUpdate(current,expected,birth,locked))return false;
            if(desired.equals(current))return true;
            Object list=clothingList();
            if(list==null || !(list.getClass().getField("clothing").get(list) instanceof Map<?,?> registered) || !registered.containsKey(desired))return false;
            Method lock=type.getMethod("setClothingLocked",boolean.class),write=type.getMethod("setClothes",String.class);
            lock.invoke(npc,false);
            try {
                write.invoke(npc,desired);
                if(!desired.equals(type.getMethod("getClothes").invoke(npc))){write.invoke(npc,current);return false;}
                data.putString("tribes_owned_outfit",desired);
                return true;
            } finally {lock.invoke(npc,true);}
        } catch(ReflectiveOperationException | LinkageError | SecurityException failure){return false;}
    }

    /** Number of our registered MCA clothing textures. */
    static int registeredCount(){
        try {
            Object list=clothingList();
            if(list==null)return -1;
            Object catalog=list.getClass().getField("clothing").get(list);
            if(!(catalog instanceof Map<?,?> entries))return -1;
            return (int)entries.keySet().stream().filter(key -> key instanceof String name &&
                name.startsWith("tribesofmca:skins/clothing/normal/")).count();
        }catch(ReflectiveOperationException | LinkageError | SecurityException failure){return -1;}
    }
    private static Object clothingList()throws ReflectiveOperationException {
        for(String className:new String[]{"forge.net.conczin.mca.resources.ClothingList","net.conczin.mca.resources.ClothingList"}){
            try{return Class.forName(className).getMethod("getInstance").invoke(null);}
            catch(ClassNotFoundException ignored){}
        }
        return null;
    }
    static boolean applyExact(Mob npc,String texture){
        try {
            Object clothingList=clothingList();
            if(clothingList==null)return false;
            Object options=clothingList.getClass().getField("clothing").get(clothingList);
            if(!(options instanceof Map<?,?> registered)||!registered.containsKey(texture))return false;
            Object current=npc.getClass().getMethod("getClothes").invoke(npc);
            // Idempotent even when an outfit is already locked by a prior successful application.
            if(texture.equals(current))return true;
            if(Boolean.TRUE.equals(npc.getClass().getMethod("isClothingLocked").invoke(npc)))return false;
            npc.getClass().getMethod("setClothes",String.class).invoke(npc,texture);
            if(!texture.equals(npc.getClass().getMethod("getClothes").invoke(npc)))return false;
            npc.getClass().getMethod("setClothingLocked",boolean.class).invoke(npc,true);
            return true;
        }catch(ReflectiveOperationException | LinkageError | SecurityException failed){return false;}
    }
}
