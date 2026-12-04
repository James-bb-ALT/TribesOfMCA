package dev.arandu.tribes;

import dev.arandu.tribes.politics.CultureCatalog;
import dev.arandu.tribes.politics.DwarfIdentityPolicy;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Manages villager "Origem" (origin culture + native vs immigrant status) without adding MCA Traits,
 * structure-anchored birth culture detection, and dwarfism alignment in Dwarf villages.
 */
public final class McaOriginTraits {
    private McaOriginTraits() {}

    public static void markNativeOrigin(Mob npc, String culture) {
        if (npc == null || !CultureCatalog.supports(culture)) return;
        var data = npc.getPersistentData();
        if (!CultureCatalog.supports(data.getString("tribes_origin_culture"))) {
            data.putString("tribes_origin_culture", culture);
        }
        data.putString("tribes_origin_status", "native");
        data.putBoolean("tribes_immigrant", false);
        npc.addTag("tribes_origin_native");
        npc.removeTag("tribes_origin_immigrant");
        OriginSyncChannel.syncToTracking(npc);
    }

    public static void markImmigrant(Mob npc, String destinationCulture) {
        if (npc == null) return;
        var data = npc.getPersistentData();
        if (!CultureCatalog.supports(data.getString("tribes_origin_culture"))) {
            String prev = data.getString("tribes_birth_culture");
            if (CultureCatalog.supports(prev)) {
                data.putString("tribes_origin_culture", prev);
            }
        }
        data.putString("tribes_origin_status", "immigrant");
        data.putBoolean("tribes_immigrant", true);
        npc.addTag("tribes_origin_immigrant");
        npc.removeTag("tribes_origin_native");
        OriginSyncChannel.syncToTracking(npc);
    }

    public static boolean isImmigrant(Mob npc) {
        if (npc == null) return false;
        return npc.getPersistentData().getBoolean("tribes_immigrant")
            || "immigrant".equals(npc.getPersistentData().getString("tribes_origin_status"));
    }

    public static String originCulture(Mob npc) {
        if (npc == null) return "";
        var data = npc.getPersistentData();
        for (String key : new String[]{"tribes_origin_culture", "tribes_birth_culture", "tribes_structure_culture", "tribes_culture"}) {
            String val = data.getString(key);
            if (CultureCatalog.supports(val)) return val;
        }
        return "";
    }

    static String detectStructureCulture(ServerLevel level, BlockPos pos) {
        if (level == null || pos == null) return null;
        for (String culture : CultureCatalog.ids()) {
            String name = culture.substring(culture.indexOf(':') + 1);
            ResourceLocation structId = new ResourceLocation("tribesofmca", name + "_village");
            var key = ResourceKey.create(Registries.STRUCTURE, structId);
            if (level.structureManager().getStructureWithPieceAt(pos, key).isValid()) {
                return culture;
            }
        }
        return null;
    }

    static boolean isInsideDwarfVillage(ServerLevel level, BlockPos pos) {
        if (level == null || pos == null) return false;
        var tyrKey = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("dwarfs_tyranny", "village"));
        if (level.structureManager().getStructureWithPieceAt(pos, tyrKey).isValid()) {
            return true;
        }
        AABB box = new AABB(pos).inflate(48.0);
        for (Mob nearby : level.getEntitiesOfClass(Mob.class, box)) {
            ResourceLocation key = ForgeRegistries.ENTITY_TYPES.getKey(nearby.getType());
            if (key != null && DwarfIdentityPolicy.supports(key.toString())) {
                return true;
            }
        }
        return false;
    }

    static boolean applyDwarfismTrait(Mob npc) {
        if (npc == null || !McaCultureBridge.isMca(npc)) return false;
        try {
            Class<?> traitsCls = Class.forName("forge.net.conczin.mca.entity.ai.Traits");
            Object dwarfism = traitsCls.getField("DWARFISM").get(null);
            Object traits = npc.getClass().getMethod("getTraits").invoke(npc);
            Class<?> traitCls = Class.forName("forge.net.conczin.mca.entity.ai.Traits$Trait");
            traits.getClass().getMethod("addTrait", traitCls).invoke(traits, dwarfism);
            npc.getPersistentData().putBoolean("tribes_dwarf_resident", true);
            return true;
        } catch (ReflectiveOperationException | LinkageError ignored) {
            return false;
        }
    }
}
