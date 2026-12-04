package dev.arandu.culturalships.ai.world;

import dev.arandu.culturalships.ai.navigation.NavalBerth;
import dev.arandu.culturalships.ai.navigation.NavalDockingController;
import dev.arandu.culturalships.ai.professions.NavalProfessionManager;
import dev.arandu.culturalships.ai.strategy.NavalFleetManager;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import dev.arandu.culturalships.ai.strategy.NavalVesselRecord;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

/**
 * Forge SavedData persisting all autonomous fleets, vessel records (L0/L1/L2),
 * settlements, berths, fishing pools, and partial knowledge maps cleanly per dimension.
 */
public final class NavalSimulationSavedData extends SavedData {
    private static final String DATA_NAME = "culturalships_naval_ai_v1";

    private final Map<UUID, NavalVesselRecord> vessels = new LinkedHashMap<>();
    private final Map<String, NavalSettlementRecord> settlements = new LinkedHashMap<>();
    private final NavalDockingController docking = new NavalDockingController();
    private final FishingGroundRegistry fishing = new FishingGroundRegistry();
    private final NavalFleetManager fleets = new NavalFleetManager();
    private final NavalDiplomacyAdapter diplomacy = new NavalDiplomacyAdapter();
    private final NavalProfessionManager professions = new NavalProfessionManager();

    public static NavalSimulationSavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(NavalSimulationSavedData::load, NavalSimulationSavedData::new, DATA_NAME);
    }

    public NavalProfessionManager professions() {
        return this.professions;
    }

    public Map<UUID, NavalVesselRecord> vessels() {
        return this.vessels;
    }

    public Map<String, NavalSettlementRecord> settlements() {
        return this.settlements;
    }

    public NavalDockingController docking() {
        return this.docking;
    }

    public FishingGroundRegistry fishing() {
        return this.fishing;
    }

    public NavalFleetManager fleets() {
        return this.fleets;
    }

    public NavalDiplomacyAdapter diplomacy() {
        return this.diplomacy;
    }

    public void registerSettlement(NavalSettlementRecord settlement) {
        if (settlement != null) {
            this.settlements.put(settlement.settlementId(), settlement);
            recountSettlementShips();
            setDirty();
        }
    }

    public void registerVessel(NavalVesselRecord vessel) {
        if (vessel != null) {
            this.vessels.put(vessel.shipId(), vessel);
            recountSettlementShips();
            setDirty();
        }
    }

    public void removeVessel(UUID shipId) {
        if (shipId != null) {
            this.vessels.remove(shipId);
            this.docking.releaseShipReservations(shipId);
            this.fleets.removeShipFromFleets(shipId);
            recountSettlementShips();
            setDirty();
        }
    }

    public void recountSettlementShips() {
        for (NavalSettlementRecord s : this.settlements.values()) {
            s.setActiveVesselCount(0);
        }
        for (NavalVesselRecord v : this.vessels.values()) {
            if (!v.operationalStatus().isTerminal()) {
                NavalSettlementRecord home = this.settlements.get(v.homeSettlementId());
                if (home != null) {
                    home.setActiveVesselCount(home.activeVesselCount() + 1);
                }
            }
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag sList = new ListTag();
        for (NavalSettlementRecord s : this.settlements.values()) {
            sList.add(s.save());
        }
        tag.put("Settlements", sList);

        ListTag vList = new ListTag();
        for (NavalVesselRecord v : this.vessels.values()) {
            if (!v.operationalStatus().isTerminal()) {
                vList.add(v.save());
            }
        }
        tag.put("Vessels", vList);

        ListTag bList = new ListTag();
        for (NavalBerth b : this.docking.allBerths()) {
            bList.add(b.save());
        }
        tag.put("Berths", bList);

        tag.put("Fishing", this.fishing.save());
        tag.put("Fleets", this.fleets.save());
        tag.put("Professions", this.professions.save());
        return tag;
    }

    public static NavalSimulationSavedData load(CompoundTag tag) {
        NavalSimulationSavedData data = new NavalSimulationSavedData();
        ListTag sList = tag.getList("Settlements", Tag.TAG_COMPOUND);
        for (int i = 0; i < sList.size(); i++) {
            NavalSettlementRecord s = NavalSettlementRecord.load(sList.getCompound(i));
            data.settlements.put(s.settlementId(), s);
        }

        ListTag vList = tag.getList("Vessels", Tag.TAG_COMPOUND);
        for (int i = 0; i < vList.size(); i++) {
            NavalVesselRecord v = NavalVesselRecord.load(vList.getCompound(i));
            data.vessels.put(v.shipId(), v);
        }

        ListTag bList = tag.getList("Berths", Tag.TAG_COMPOUND);
        for (int i = 0; i < bList.size(); i++) {
            data.docking.registerBerth(NavalBerth.load(bList.getCompound(i)));
        }

        if (tag.contains("Fishing")) {
            data.fishing.load(tag.getCompound("Fishing"));
        }
        if (tag.contains("Fleets")) {
            data.fleets.load(tag.getCompound("Fleets"));
        }
        if (tag.contains("Professions")) {
            data.professions.load(tag.getCompound("Professions"));
        }
        data.recountSettlementShips();
        return data;
    }
}
