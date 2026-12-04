package dev.arandu.tribes;

import dev.arandu.tribes.politics.*;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

/** Opt-out pack policy. No entity replacement, global scan, chunk load or existing-save migration. */
final class NewVillagerCultures {
    static final ForgeConfigSpec SPEC;
    static final ForgeConfigSpec.BooleanValue ENABLED;
    static final ForgeConfigSpec.BooleanValue REGIONAL;
    static {
        var builder = new ForgeConfigSpec.Builder();
        ENABLED = builder.comment("Assign only the six Tribes cultures to newly added MCA villagers. Existing saved NPCs and native dwarves are preserved.")
            .define("onlyTribesCulturesForNewMcaVillagers", true);
        REGIONAL = builder.comment("Use coherent 1024-block cultural regions. Disable to restore founding_profile weights for new NPCs.").define("regionalCultures",true);
        SPEC = builder.build();
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onJoin(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)
            || !(event.getEntity() instanceof Mob npc)) return;
        var entityKey = net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(npc.getType());
        if (!event.loadedFromDisk() && entityKey != null && "guardvillagers:guard".equals(entityKey.toString())
            && !npc.getPersistentData().getBoolean("tribes_guard_checked")) {
            npc.getPersistentData().putBoolean("tribes_guard_checked", true);
            if (McaOriginTraits.isInsideDwarfVillage(level, npc.blockPosition())) {
                // Dwarf's Tyranny has its own native dwarf_guard; prevent redundant human guards.
                npc.discard();
                return;
            }
        }
        if (!McaCultureBridge.isMca(npc) || npc.getPersistentData().getBoolean("tribes_dwarf_proxy")) return;
        boolean templateBirth=CultureCatalog.supports(npc.getPersistentData().getString("tribes_structure_culture"));
        if((event.loadedFromDisk() && !templateBirth) || !ENABLED.get()) {
            // Carry preservation across later dimension transfers, which Forge reports as fresh joins.
            if(!npc.getPersistentData().getBoolean("tribes_culture_assigned"))
                npc.getPersistentData().putBoolean("tribes_culture_preserved",true);
            return;
        }
        // A converted/teleported entity already managed by this policy keeps its identity.
        if (npc.getPersistentData().getBoolean("tribes_culture_assigned")
            || npc.getPersistentData().getBoolean("tribes_culture_preserved")) return;
        if(assign(level,npc,false)&&templateBirth)VillageStarterAssignments.prepare(level,npc);
    }

    /** Explicit migration changes culture only; player clothing and social state survive. */
    static boolean assign(ServerLevel level,Mob npc,boolean migration) {
        if(!McaCultureBridge.isMca(npc))return false;
        try {
            String inherited=CultureIdentityPolicy.resolve(McaCultureBridge.culture(level,npc),npc.getTags());
            String origin=npc.getPersistentData().getString("tribes_structure_culture");
            String structureCulture=CultureCatalog.supports(origin)?origin:McaOriginTraits.detectStructureCulture(level,npc.blockPosition());
            if(!migration && !CultureCatalog.supports(structureCulture) && McaOriginTraits.isInsideDwarfVillage(level,npc.blockPosition())) {
                McaOriginTraits.applyDwarfismTrait(npc);
            }
            String culture=CultureCatalog.supports(structureCulture)?structureCulture:
                CultureCatalog.supports(inherited)?inherited:REGIONAL.get()?RegionalCultures.at(level,npc.getBlockX(),npc.getBlockZ()):legacyCulture(level,npc);
            if(!McaCultureBridge.assignNewCulture(npc,culture))return false;
            var data=npc.getPersistentData();
            data.putBoolean("tribes_culture_assigned",true);
            data.putString("tribes_birth_culture",culture);
            data.remove("tribes_culture_preserved");
            if(migration) {
                data.putBoolean("tribes_explicit_migration",true);
                McaOriginTraits.markImmigrant(npc,culture);
                return true;
            }
            McaOriginTraits.markNativeOrigin(npc,culture);
            if(CultureIdentityPolicy.isOwnFot(npc.getTags()))return true;
            var id=net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.getKey(npc.getType());
            var gender=id!=null&&id.getPath().equals("female_villager")?WardrobeCatalog.Gender.FEMALE:WardrobeCatalog.Gender.MALE;
            McaOutfitBridge.applyBirth(npc,WardrobeCatalog.culturalCivilian(culture,gender,WardrobeCatalog.birthIndex(npc.getUUID())),true);
            System.out.println("[TribesOfMCA] New villager culture="+culture+" npc="+npc.getUUID());
            return true;
        } catch(Exception|LinkageError failure) {
            System.err.println("[TribesOfMCA] Cultural assignment unavailable: "+failure);return false;
        }
    }


    private static String legacyCulture(ServerLevel level,Mob npc) throws java.io.IOException {
        var weights=new java.util.LinkedHashMap<String,Double>();
        var biome=level.getBiome(npc.blockPosition());
        String biomeId=biome.unwrapKey().map(k->k.location().toString()).orElse("");
        for(String id:CultureCatalog.ids()) {
            var location=new net.minecraft.resources.ResourceLocation("tribesofmca","founding_profile/"+id.substring(id.indexOf(':')+1)+"_village.json");
            var resource=level.getServer().getResourceManager().getResource(location);
            if(resource.isEmpty())continue;
            try(var reader=resource.get().openAsReader()) {
                var bias=com.google.gson.JsonParser.parseReader(reader).getAsJsonObject().getAsJsonObject("spawn_bias");
                double weight=bias.has("default")?bias.get("default").getAsDouble():1;
                if(bias.has("biomes")&&bias.getAsJsonObject("biomes").has(biomeId))weight=bias.getAsJsonObject("biomes").get(biomeId).getAsDouble();
                if(bias.has("biome_tags"))for(var e:bias.getAsJsonObject("biome_tags").entrySet()) {
                    var tag=net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.BIOME,new net.minecraft.resources.ResourceLocation(e.getKey().replaceFirst("^#","")));
                    if(biome.is(tag))weight=Math.max(weight,e.getValue().getAsDouble());
                }
                String dimension=level.dimension().location().toString();
                if(bias.has("dimensions")&&bias.getAsJsonObject("dimensions").has(dimension))weight*=bias.getAsJsonObject("dimensions").get(dimension).getAsDouble();
                weights.put(id,weight);
            }
        }
        if(weights.values().stream().noneMatch(v->Double.isFinite(v)&&v>0))CultureCatalog.ids().forEach(id->weights.put(id,1.0));
        long seed=level.getSeed()^level.dimension().location().toString().hashCode()
            ^((long)Math.floorDiv(npc.getBlockX(),128)*341873128712L)^((long)Math.floorDiv(npc.getBlockZ(),128)*132897987541L);
        return NewVillagerCulturePolicy.select(null,McaCultureBridge.villageCulture(level,npc),weights,seed);
    }
}
