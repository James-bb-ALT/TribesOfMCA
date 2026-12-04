package dev.arandu.culturalships.ai.model;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Transactional cargo record with idempotent settlement token to prevent duplication across saves or transfers.
 */
public final class CargoManifest {
    public record Entry(String itemId, int count, String originSettlementId) {
        public CompoundTag save() {
            CompoundTag tag = new CompoundTag();
            tag.putString("ItemId", this.itemId);
            tag.putInt("Count", this.count);
            tag.putString("Origin", this.originSettlementId != null ? this.originSettlementId : "");
            return tag;
        }

        public static Entry load(CompoundTag tag) {
            return new Entry(tag.getString("ItemId"), tag.getInt("Count"), tag.getString("Origin"));
        }
    }

    private UUID transactionId;
    private String sourceWarehouseKey = "";
    private String targetSettlementId = "";
    private boolean committed;
    private boolean settled;
    private final List<Entry> entries = new ArrayList<>();

    public CargoManifest() {
        this.transactionId = UUID.randomUUID();
    }

    public UUID transactionId() {
        return this.transactionId;
    }

    public String sourceWarehouseKey() {
        return this.sourceWarehouseKey;
    }

    public void setSourceWarehouseKey(String sourceWarehouseKey) {
        this.sourceWarehouseKey = sourceWarehouseKey != null ? sourceWarehouseKey : "";
    }

    public String targetSettlementId() {
        return this.targetSettlementId;
    }

    public void setTargetSettlementId(String targetSettlementId) {
        this.targetSettlementId = targetSettlementId != null ? targetSettlementId : "";
    }

    public boolean isCommitted() {
        return this.committed;
    }

    public void markCommitted() {
        this.committed = true;
    }

    public boolean isSettled() {
        return this.settled;
    }

    public boolean tryMarkSettled() {
        if (this.settled) {
            return false;
        }
        this.settled = true;
        return true;
    }

    public void addEntry(String itemId, int count, String originSettlementId) {
        if (count <= 0 || itemId == null || itemId.isBlank()) {
            return;
        }
        this.entries.add(new Entry(itemId, count, originSettlementId));
    }

    public List<Entry> entries() {
        return Collections.unmodifiableList(this.entries);
    }

    public int totalUnits() {
        int sum = 0;
        for (Entry entry : this.entries) {
            sum += entry.count();
        }
        return sum;
    }

    public void clear() {
        this.entries.clear();
        this.committed = false;
        this.settled = false;
        this.transactionId = UUID.randomUUID();
        this.sourceWarehouseKey = "";
        this.targetSettlementId = "";
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("TxId", this.transactionId);
        tag.putString("SourceWarehouse", this.sourceWarehouseKey);
        tag.putString("TargetSettlement", this.targetSettlementId);
        tag.putBoolean("Committed", this.committed);
        tag.putBoolean("Settled", this.settled);
        ListTag list = new ListTag();
        for (Entry entry : this.entries) {
            list.add(entry.save());
        }
        tag.put("Entries", list);
        return tag;
    }

    public static CargoManifest load(CompoundTag tag) {
        CargoManifest manifest = new CargoManifest();
        if (tag.hasUUID("TxId")) {
            manifest.transactionId = tag.getUUID("TxId");
        }
        manifest.sourceWarehouseKey = tag.getString("SourceWarehouse");
        manifest.targetSettlementId = tag.getString("TargetSettlement");
        manifest.committed = tag.getBoolean("Committed");
        manifest.settled = tag.getBoolean("Settled");
        ListTag list = tag.getList("Entries", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            manifest.entries.add(Entry.load(list.getCompound(i)));
        }
        return manifest;
    }
}
