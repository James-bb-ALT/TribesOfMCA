package dev.arandu.culturalships.ai.strategy;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import dev.arandu.culturalships.CulturalShipsMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Reloads datapack cultural naval profiles (`data/<ns>/naval_profiles/*.json`) safely.
 */
@Mod.EventBusSubscriber(modid = CulturalShipsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class NavalProfileRegistry extends SimpleJsonResourceReloadListener {
    private static final Gson GSON = new GsonBuilder().create();
    private static final Map<String, CulturalNavalProfile> PROFILES = new ConcurrentHashMap<>(CulturalNavalProfile.builtInDefaults());

    public NavalProfileRegistry() {
        super(GSON, "naval_profiles");
    }

    @SubscribeEvent
    public static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new NavalProfileRegistry());
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> objects, ResourceManager manager, ProfilerFiller profiler) {
        PROFILES.clear();
        PROFILES.putAll(CulturalNavalProfile.builtInDefaults());
        for (var entry : objects.entrySet()) {
            if (!entry.getValue().isJsonObject()) {
                continue;
            }
            String fallbackKey = CulturalNavalProfile.normalizeCultureKey(entry.getKey().getPath());
            CulturalNavalProfile parsed = CulturalNavalProfile.fromJson(fallbackKey, entry.getValue().getAsJsonObject());
            PROFILES.put(CulturalNavalProfile.normalizeCultureKey(parsed.civilizationId()), parsed);
        }
        CulturalShipsMod.LOGGER.info("Loaded {} cultural naval profiles.", PROFILES.size());
    }

    public static CulturalNavalProfile get(String civilizationId) {
        String key = CulturalNavalProfile.normalizeCultureKey(civilizationId);
        return PROFILES.getOrDefault(key, CulturalNavalProfile.builtInDefaults().get("guarani"));
    }

    public static Map<String, CulturalNavalProfile> all() {
        return Map.copyOf(PROFILES);
    }
}
