package dev.arandu.culturalships.ai.strategy;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.phys.Vec3;

import java.util.*;

/**
 * Coordinates multi-ship fleets, escorts, and adaptive formations that collapse from
 * line/convoy/escort spacing down to single-file column inside narrow river channels.
 */
public final class NavalFleetManager {
    public enum FleetFormation {
        INDEPENDENT,
        COLUMN,
        CONVOY,
        GROUP,
        ESCORT
    }

    public static final class FleetMission {
        public final UUID fleetId;
        public final String civilizationId;
        public final String homeSettlementId;
        public final UUID flagshipId;
        public FleetFormation formation;
        public final List<UUID> memberShipIds = new ArrayList<>();
        public final Map<UUID, UUID> escortBindings = new LinkedHashMap<>(); // escortShipId -> guardedMerchantId

        public FleetMission(UUID fleetId, String civ, String home, UUID flagshipId, FleetFormation formation) {
            this.fleetId = Objects.requireNonNull(fleetId);
            this.civilizationId = civ;
            this.homeSettlementId = home;
            this.flagshipId = flagshipId;
            this.formation = formation;
            if (flagshipId != null) {
                this.memberShipIds.add(flagshipId);
            }
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("FleetId", this.fleetId);
            t.putString("Civ", this.civilizationId);
            t.putString("Home", this.homeSettlementId);
            if (this.flagshipId != null) {
                t.putUUID("Flagship", this.flagshipId);
            }
            t.putString("Formation", this.formation.name());
            ListTag members = new ListTag();
            for (UUID m : this.memberShipIds) {
                CompoundTag mt = new CompoundTag();
                mt.putUUID("Id", m);
                members.add(mt);
            }
            t.put("Members", members);
            ListTag esc = new ListTag();
            for (var e : this.escortBindings.entrySet()) {
                CompoundTag et = new CompoundTag();
                et.putUUID("Escort", e.getKey());
                et.putUUID("Guarded", e.getValue());
                esc.add(et);
            }
            t.put("Escorts", esc);
            return t;
        }

        public static FleetMission load(CompoundTag t) {
            FleetMission fm = new FleetMission(
                t.getUUID("FleetId"),
                t.getString("Civ"),
                t.getString("Home"),
                t.hasUUID("Flagship") ? t.getUUID("Flagship") : null,
                FleetFormation.valueOf(t.getString("Formation"))
            );
            fm.memberShipIds.clear();
            ListTag members = t.getList("Members", Tag.TAG_COMPOUND);
            for (int i = 0; i < members.size(); i++) {
                fm.memberShipIds.add(members.getCompound(i).getUUID("Id"));
            }
            ListTag esc = t.getList("Escorts", Tag.TAG_COMPOUND);
            for (int i = 0; i < esc.size(); i++) {
                CompoundTag et = esc.getCompound(i);
                fm.escortBindings.put(et.getUUID("Escort"), et.getUUID("Guarded"));
            }
            return fm;
        }
    }

    private final Map<UUID, FleetMission> fleets = new LinkedHashMap<>();

    public Collection<FleetMission> allFleets() {
        return Collections.unmodifiableCollection(this.fleets.values());
    }

    public void clear() {
        this.fleets.clear();
    }

    public FleetMission get(UUID fleetId) {
        return this.fleets.get(fleetId);
    }

    public FleetMission createEscortPair(NavalVesselRecord merchant, NavalVesselRecord escort) {
        UUID fid = UUID.randomUUID();
        FleetMission fm = new FleetMission(fid, merchant.civilizationId(), merchant.homeSettlementId(), merchant.shipId(), FleetFormation.ESCORT);
        fm.memberShipIds.add(escort.shipId());
        fm.escortBindings.put(escort.shipId(), merchant.shipId());
        merchant.setFleetId(fid);
        escort.setFleetId(fid);
        escort.setEscortedShipId(merchant.shipId());
        this.fleets.put(fid, fm);
        return fm;
    }

    public FleetMission createExpeditionFleet(String civ, String home, List<NavalVesselRecord> vessels, FleetFormation formation) {
        UUID fid = UUID.randomUUID();
        UUID flagship = vessels.isEmpty() ? null : vessels.get(0).shipId();
        FleetMission fm = new FleetMission(fid, civ, home, flagship, formation);
        for (NavalVesselRecord v : vessels) {
            if (!fm.memberShipIds.contains(v.shipId())) {
                fm.memberShipIds.add(v.shipId());
            }
            v.setFleetId(fid);
        }
        this.fleets.put(fid, fm);
        return fm;
    }

    public void removeShipFromFleets(UUID shipId) {
        Iterator<Map.Entry<UUID, FleetMission>> it = this.fleets.entrySet().iterator();
        while (it.hasNext()) {
            FleetMission fm = it.next().getValue();
            fm.memberShipIds.remove(shipId);
            fm.escortBindings.remove(shipId);
            fm.escortBindings.values().removeIf(v -> v.equals(shipId));
            if (fm.memberShipIds.isEmpty()) {
                it.remove();
            }
        }
    }

    /**
     * Compute desired station-keeping point for a wingman/escort ship relative to flagship/merchant,
     * collapsing laterally into column trail whenever local channel width < 22 blocks.
     */
    public static Vec3 computeFormationTarget(
        double leadX,
        double leadY,
        double leadZ,
        float leadYawDeg,
        FleetFormation formation,
        int slotIndex,
        int channelWidthBlocks
    ) {
        boolean narrow = channelWidthBlocks < 22;
        double fwdX = -Math.sin(Math.toRadians(leadYawDeg));
        double fwdZ = Math.cos(Math.toRadians(leadYawDeg));
        double stbdX = -Math.cos(Math.toRadians(leadYawDeg));
        double stbdZ = -Math.sin(Math.toRadians(leadYawDeg));

        if (narrow || formation == FleetFormation.COLUMN) {
            double trail = Math.max(12.0, slotIndex * 14.0);
            return new Vec3(leadX - fwdX * trail, leadY, leadZ - fwdZ * trail);
        }

        double lateral = (slotIndex % 2 == 1 ? 1.0 : -1.0) * (12.0 + (slotIndex / 2) * 8.0);
        double trail = formation == FleetFormation.ESCORT ? 10.0 : 14.0 + (slotIndex / 2) * 10.0;
        return new Vec3(leadX - fwdX * trail + stbdX * lateral, leadY, leadZ - fwdZ * trail + stbdZ * lateral);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag list = new ListTag();
        for (FleetMission fm : this.fleets.values()) {
            list.add(fm.save());
        }
        tag.put("Fleets", list);
        return tag;
    }

    public void load(CompoundTag tag) {
        this.fleets.clear();
        ListTag list = tag.getList("Fleets", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            FleetMission fm = FleetMission.load(list.getCompound(i));
            this.fleets.put(fm.fleetId, fm);
        }
    }
}
