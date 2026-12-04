package dev.arandu.tribes.livingworld;

import dev.arandu.tribes.cartography.CartographerManager;
import dev.arandu.tribes.infrastructure.CulturalBridgePlanner;
import dev.arandu.tribes.infrastructure.ResourceReserveManager;
import dev.arandu.tribes.infrastructure.RoadDevelopmentPlanner;
import dev.arandu.tribes.landtravel.CaravanManager;
import dev.arandu.tribes.landtravel.TravelingMerchantRegistry;
import dev.arandu.tribes.landtravel.transport.AnimalCareManager;
import dev.arandu.tribes.migration.MigrationManager;
import dev.arandu.tribes.ruins.RuinLifecycleManager;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

/**
 * Authoritative WorldSavedData persistence for all Living World subsystems:
 * caravans, traveling merchants, cartographers, dynamic roads, cultural bridges,
 * physical resource reserves, migrations, historical ruins, and animal care.
 */
public final class LivingWorldSavedData extends SavedData {
    private static final String DATA_NAME = "tribesofmca_living_world_v1";

    private final CaravanManager caravans = new CaravanManager();
    private final TravelingMerchantRegistry travelers = new TravelingMerchantRegistry();
    private final CartographerManager cartographers = new CartographerManager();
    private final RoadDevelopmentPlanner roads = new RoadDevelopmentPlanner();
    private final CulturalBridgePlanner bridges = new CulturalBridgePlanner();
    private final ResourceReserveManager reserves = new ResourceReserveManager();
    private final MigrationManager migrations = new MigrationManager();
    private final RuinLifecycleManager ruins = new RuinLifecycleManager();
    private final AnimalCareManager animals = new AnimalCareManager();

    public LivingWorldSavedData() {}

    public static LivingWorldSavedData get(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(
            LivingWorldSavedData::load,
            LivingWorldSavedData::new,
            DATA_NAME
        );
    }

    public CaravanManager caravans() { return caravans; }
    public TravelingMerchantRegistry travelers() { return travelers; }
    public CartographerManager cartographers() { return cartographers; }
    public RoadDevelopmentPlanner roads() { return roads; }
    public CulturalBridgePlanner bridges() { return bridges; }
    public ResourceReserveManager reserves() { return reserves; }
    public MigrationManager migrations() { return migrations; }
    public RuinLifecycleManager ruins() { return ruins; }
    public AnimalCareManager animals() { return animals; }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.put("Caravans", caravans.save());
        tag.put("Travelers", travelers.save());
        tag.put("Cartographers", cartographers.save());
        tag.put("Roads", roads.save());
        tag.put("Bridges", bridges.save());
        tag.put("Reserves", reserves.save());
        tag.put("Migrations", migrations.save());
        tag.put("Ruins", ruins.save());
        tag.put("Animals", animals.save());
        return tag;
    }

    public static LivingWorldSavedData load(CompoundTag tag) {
        LivingWorldSavedData d = new LivingWorldSavedData();
        if (tag == null) return d;
        if (tag.contains("Caravans")) d.caravans.load(tag.getCompound("Caravans"));
        if (tag.contains("Travelers")) d.travelers.load(tag.getCompound("Travelers"));
        if (tag.contains("Cartographers")) d.cartographers.load(tag.getCompound("Cartographers"));
        if (tag.contains("Roads")) d.roads.load(tag.getCompound("Roads"));
        if (tag.contains("Bridges")) d.bridges.load(tag.getCompound("Bridges"));
        if (tag.contains("Reserves")) d.reserves.load(tag.getCompound("Reserves"));
        if (tag.contains("Migrations")) d.migrations.load(tag.getCompound("Migrations"));
        if (tag.contains("Ruins")) d.ruins.load(tag.getCompound("Ruins"));
        if (tag.contains("Animals")) d.animals.load(tag.getCompound("Animals"));
        return d;
    }
}
