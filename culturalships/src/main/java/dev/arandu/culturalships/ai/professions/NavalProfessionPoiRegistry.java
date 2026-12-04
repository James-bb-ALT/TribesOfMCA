package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.strategy.CulturalNavalProfile;
import dev.arandu.culturalships.ai.strategy.NavalSettlementRecord;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Integrates permanent naval professions with existing cultural settlement structures & harbor POIs
 * (`SettlementCompositionCatalog` IDs + docks/depots/dockyards), allowing multiple workers when capacity permits.
 */
public final class NavalProfessionPoiRegistry {
    public record PoiBinding(
        String poiId,
        String settlementId,
        String structureTypeId,
        BlockPos pos,
        int capacity,
        Set<NavalProfession> supportedProfessions
    ) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("PoiId", this.poiId);
            t.putString("Settlement", this.settlementId);
            t.putString("Type", this.structureTypeId);
            t.putLong("Pos", this.pos.asLong());
            t.putInt("Cap", this.capacity);
            ListTag pList = new ListTag();
            for (NavalProfession p : this.supportedProfessions) {
                pList.add(net.minecraft.nbt.StringTag.valueOf(p.id()));
            }
            t.put("Profs", pList);
            return t;
        }

        public static PoiBinding load(CompoundTag t) {
            EnumSet<NavalProfession> profs = EnumSet.noneOf(NavalProfession.class);
            ListTag pList = t.getList("Profs", Tag.TAG_STRING);
            for (int i = 0; i < pList.size(); i++) {
                NavalProfession p = NavalProfession.fromId(pList.getString(i));
                if (p != NavalProfession.NONE) {
                    profs.add(p);
                }
            }
            return new PoiBinding(
                t.getString("PoiId"),
                t.getString("Settlement"),
                t.getString("Type"),
                BlockPos.of(t.getLong("Pos")),
                Math.max(1, t.getInt("Cap")),
                Set.copyOf(profs)
            );
        }
    }

    private final Map<String, PoiBinding> pois = new LinkedHashMap<>();

    public void clear() {
        this.pois.clear();
    }

    public Collection<PoiBinding> all() {
        return Collections.unmodifiableCollection(this.pois.values());
    }

    public void registerPoi(PoiBinding binding) {
        if (binding != null && !binding.poiId().isBlank()) {
            this.pois.put(binding.poiId(), binding);
        }
    }

    public List<PoiBinding> forSettlement(String settlementId) {
        List<PoiBinding> out = new ArrayList<>();
        for (PoiBinding p : this.pois.values()) {
            if (p.settlementId().equals(settlementId)) {
                out.add(p);
            }
        }
        return out;
    }

    /**
     * Auto-seed default settlement POIs anchored around existing harbor/warehouse/workshop coords
     * when no external structure POIs have been explicitly registered yet.
     */
    public void ensureDefaultSettlementPois(NavalSettlementRecord settlement) {
        if (settlement == null || !settlement.hasWaterAccess()) {
            return;
        }
        String sid = settlement.settlementId();
        boolean hasAny = false;
        for (PoiBinding p : this.pois.values()) {
            if (p.settlementId().equals(sid)) {
                hasAny = true;
                break;
            }
        }
        if (hasAny) {
            return;
        }
        String civ = CulturalNavalProfile.normalizeCultureKey(settlement.civilizationId());
        BlockPos dock = settlement.harborWaterPos();
        BlockPos center = settlement.centerPos();
        BlockPos depot = settlement.warehouseBarrelPos() != null ? settlement.warehouseBarrelPos() : center;

        switch (civ) {
            case "guarani" -> {
                registerPoi(new PoiBinding(sid + "_fishing_bank", sid, "small_pier", dock, 4,
                    EnumSet.of(NavalProfession.FISHERMAN, NavalProfession.CANOEIST, NavalProfession.NAVAL_EXPLORER)));
                registerPoi(new PoiBinding(sid + "_work_shelter", sid, "kitchen_work_shelter", center, 2,
                    EnumSet.of(NavalProfession.CANOE_BUILDER, NavalProfession.FISHERMAN)));
                registerPoi(new PoiBinding(sid + "_granary", sid, "raised_granary", depot, 2,
                    EnumSet.of(NavalProfession.RIVER_MERCHANT, NavalProfession.FISHERMAN)));
            }
            case "haudenosaunee" -> {
                registerPoi(new PoiBinding(sid + "_embark_pier", sid, "embarkation_pier", dock, 4,
                    EnumSet.of(NavalProfession.CANOEIST, NavalProfession.FISHERMAN, NavalProfession.NAVAL_EXPLORER)));
                registerPoi(new PoiBinding(sid + "_open_workshop", sid, "open_workshop", center, 2,
                    EnumSet.of(NavalProfession.CANOE_BUILDER)));
                registerPoi(new PoiBinding(sid + "_council_granary", sid, "stilt_granary", depot, 3,
                    EnumSet.of(NavalProfession.RIVER_MERCHANT, NavalProfession.CANOEIST)));
            }
            case "hausa" -> {
                registerPoi(new PoiBinding(sid + "_river_quay", sid, "river_quay", dock, 4,
                    EnumSet.of(NavalProfession.RIVER_MERCHANT, NavalProfession.CANOEIST, NavalProfession.DOCKWORKER, NavalProfession.FISHERMAN)));
                registerPoi(new PoiBinding(sid + "_suq", sid, "suq_market", depot, 3,
                    EnumSet.of(NavalProfession.RIVER_MERCHANT, NavalProfession.DOCKWORKER)));
                registerPoi(new PoiBinding(sid + "_wood_yard", sid, "granary_court", center, 2,
                    EnumSet.of(NavalProfession.CANOE_BUILDER)));
            }
            case "maya" -> {
                registerPoi(new PoiBinding(sid + "_coastal_port", sid, "coastal_port", dock, 5,
                    EnumSet.of(NavalProfession.FISHERMAN, NavalProfession.CANOEIST, NavalProfession.MARITIME_MERCHANT, NavalProfession.MERCHANT_CAPTAIN, NavalProfession.DOCKWORKER)));
                registerPoi(new PoiBinding(sid + "_workyard", sid, "terrace_workyard", depot, 3,
                    EnumSet.of(NavalProfession.CANOE_BUILDER, NavalProfession.RIVER_MERCHANT, NavalProfession.MARITIME_MERCHANT)));
                registerPoi(new PoiBinding(sid + "_observatory", sid, "round_observatory", center, 2,
                    EnumSet.of(NavalProfession.NAVIGATOR, NavalProfession.NAVAL_EXPLORER)));
            }
            case "nordic" -> {
                registerPoi(new PoiBinding(sid + "_norse_harbor", sid, "norse_harbor", dock, 6,
                    EnumSet.of(NavalProfession.SAILOR, NavalProfession.MARITIME_MERCHANT, NavalProfession.MERCHANT_CAPTAIN, NavalProfession.WARSHIP_CAPTAIN, NavalProfession.NAVIGATOR, NavalProfession.NAVAL_EXPLORER)));
                registerPoi(new PoiBinding(sid + "_fishing_hut", sid, "fishing_hut", dock.offset(-3, 1, 0), 3,
                    EnumSet.of(NavalProfession.FISHERMAN)));
                registerPoi(new PoiBinding(sid + "_norse_shipyard", sid, "norse_shipyard", center, 3,
                    EnumSet.of(NavalProfession.SHIPWRIGHT, NavalProfession.SAILMAKER, NavalProfession.BOATSWAIN)));
                registerPoi(new PoiBinding(sid + "_carpentry_workshop", sid, "carpentry_workshop", depot, 2,
                    EnumSet.of(NavalProfession.SHIPWRIGHT, NavalProfession.SAILMAKER)));
                registerPoi(new PoiBinding(sid + "_chieftain_hall", sid, "chieftain_hall", center, 4,
                    EnumSet.of(NavalProfession.LAND_WARRIOR, NavalProfession.WARSHIP_CAPTAIN)));
            }
            default -> {
                registerPoi(new PoiBinding(sid + "_harbor_square", sid, "harbor_square", dock, 6,
                    EnumSet.of(NavalProfession.PIRATE, NavalProfession.SAILOR, NavalProfession.PIRATE_CAPTAIN, NavalProfession.BOATSWAIN)));
                registerPoi(new PoiBinding(sid + "_covered_shipyard", sid, "covered_shipyard", center, 3,
                    EnumSet.of(NavalProfession.SHIPWRIGHT)));
                registerPoi(new PoiBinding(sid + "_sailmakers_loft", sid, "sailmakers_loft", center.offset(2, 0, 0), 2,
                    EnumSet.of(NavalProfession.SAILMAKER)));
                registerPoi(new PoiBinding(sid + "_cargo_warehouse", sid, "cargo_warehouse", depot, 3,
                    EnumSet.of(NavalProfession.DOCKWORKER, NavalProfession.MARITIME_MERCHANT)));
                registerPoi(new PoiBinding(sid + "_captains_tavern", sid, "captains_tavern", center.offset(-2, 0, 0), 4,
                    EnumSet.of(NavalProfession.PIRATE, NavalProfession.PIRATE_CAPTAIN)));
                registerPoi(new PoiBinding(sid + "_signal_tower", sid, "signal_tower", dock.offset(0, 2, -2), 2,
                    EnumSet.of(NavalProfession.NAVIGATOR, NavalProfession.NAVAL_EXPLORER)));
            }
        }
    }

    public @Nullable PoiBinding pickBestPoi(String settlementId, NavalProfession profession, Collection<NavalCareerProfile> assignedProfiles) {
        PoiBinding best = null;
        int bestSlack = Integer.MIN_VALUE;
        for (PoiBinding poi : forSettlement(settlementId)) {
            if (!poi.supportedProfessions().contains(profession)) {
                continue;
            }
            int occ = 0;
            for (NavalCareerProfile p : assignedProfiles) {
                if (poi.poiId().equals(p.associatedPoiId())) {
                    occ++;
                }
            }
            int slack = poi.capacity() - occ;
            if (slack > bestSlack) {
                bestSlack = slack;
                best = poi;
            }
        }
        return best;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (PoiBinding p : this.pois.values()) {
            list.add(p.save());
        }
        t.put("Pois", list);
        return t;
    }

    public void load(CompoundTag t) {
        this.pois.clear();
        if (t == null) {
            return;
        }
        ListTag list = t.getList("Pois", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            registerPoi(PoiBinding.load(list.getCompound(i)));
        }
    }
}
