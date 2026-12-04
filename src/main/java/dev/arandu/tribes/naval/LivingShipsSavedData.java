package dev.arandu.tribes.naval;

import dev.arandu.tribes.adventures.AdventureManager;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

/**
 * Authoritative WorldSavedData persistence for Emergent Adventures, Mobile Shipboard Communities,
 * Shipboard Modules/Inventories, and Pirate Port Artillery.
 * Idempotent across saves with or without Small Ships / Cultural Ships loaded.
 */
public final class LivingShipsSavedData extends SavedData {
    private static final String DATA_NAME = "tribesofmca_living_ships_v1";

    private final AdventureManager adventures = new AdventureManager();
    private final MobileSettlementManager mobileSettlements = new MobileSettlementManager();
    private final ShipboardModuleRegistry modules = new ShipboardModuleRegistry();
    private final PortArtilleryManager portArtillery = new PortArtilleryManager();

    public LivingShipsSavedData() {}

    public static LivingShipsSavedData get(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(
            LivingShipsSavedData::load,
            LivingShipsSavedData::new,
            DATA_NAME
        );
    }

    public AdventureManager adventures() {
        return adventures;
    }

    public MobileSettlementManager mobileSettlements() {
        return mobileSettlements;
    }

    public ShipboardModuleRegistry modules() {
        return modules;
    }

    public PortArtilleryManager portArtillery() {
        return portArtillery;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.put("Adventures", adventures.save());
        tag.put("Mobile", mobileSettlements.save());
        tag.put("Modules", modules.save());
        tag.put("PortArtillery", portArtillery.save());
        return tag;
    }

    public static LivingShipsSavedData load(CompoundTag tag) {
        LivingShipsSavedData data = new LivingShipsSavedData();
        if (tag.contains("Adventures")) data.adventures.load(tag.getCompound("Adventures"));
        if (tag.contains("Mobile")) data.mobileSettlements.load(tag.getCompound("Mobile"));
        if (tag.contains("Modules")) data.modules.load(tag.getCompound("Modules"));
        if (tag.contains("PortArtillery")) data.portArtillery.load(tag.getCompound("PortArtillery"));
        return data;
    }
}
