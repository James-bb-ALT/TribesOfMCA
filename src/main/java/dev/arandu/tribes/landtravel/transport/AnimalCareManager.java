package dev.arandu.tribes.landtravel.transport;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent registry of settlement/NPC-owned draft & riding animals, tracking ownership,
 * stamina, nutrition, injuries, mutual-exclusion hitch locks, and recovery states.
 */
public final class AnimalCareManager {
    public static final class AnimalRecord {
        public final UUID animalId;
        public final String settlementId;
        public String providerId;
        public double stamina = 100.0;
        public double nutrition = 100.0;
        public double healthFraction = 1.0;
        public boolean injured = false;
        public @Nullable UUID hitchedCartId;
        public @Nullable String hitchSystem; // "ICY" | "ASTIKOR"
        public @Nullable UUID assignedCaravanId;
        public long lastFedTick = 0L;

        public AnimalRecord(UUID animalId, String settlementId, String providerId) {
            this.animalId = Objects.requireNonNull(animalId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.providerId = providerId != null ? providerId : "vanilla_horse";
        }

        public boolean canTravelSafely() {
            return !injured && stamina >= 25.0 && nutrition >= 20.0 && healthFraction >= 0.40;
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Id", animalId);
            t.putString("Set", settlementId);
            t.putString("Prov", providerId);
            t.putDouble("Stam", stamina);
            t.putDouble("Nutr", nutrition);
            t.putDouble("Hp", healthFraction);
            t.putBoolean("Inj", injured);
            if (hitchedCartId != null) t.putUUID("Cart", hitchedCartId);
            if (hitchSystem != null) t.putString("HSys", hitchSystem);
            if (assignedCaravanId != null) t.putUUID("Caravan", assignedCaravanId);
            t.putLong("Fed", lastFedTick);
            return t;
        }

        public static AnimalRecord load(CompoundTag t) {
            AnimalRecord r = new AnimalRecord(t.getUUID("Id"), t.getString("Set"), t.getString("Prov"));
            r.stamina = t.getDouble("Stam");
            r.nutrition = t.getDouble("Nutr");
            r.healthFraction = t.getDouble("Hp");
            r.injured = t.getBoolean("Inj");
            if (t.hasUUID("Cart")) r.hitchedCartId = t.getUUID("Cart");
            if (t.contains("HSys")) r.hitchSystem = t.getString("HSys");
            if (t.hasUUID("Caravan")) r.assignedCaravanId = t.getUUID("Caravan");
            r.lastFedTick = t.getLong("Fed");
            return r;
        }
    }

    private final Map<UUID, AnimalRecord> animals = new LinkedHashMap<>();

    public synchronized AnimalRecord register(UUID animalId, String settlementId, String providerId) {
        return animals.computeIfAbsent(animalId, id -> new AnimalRecord(id, settlementId, providerId));
    }

    public synchronized @Nullable AnimalRecord get(UUID animalId) {
        return animals.get(animalId);
    }

    /**
     * Strict hitch mutex: an animal may never be bound simultaneously to two carts or mixed cart systems.
     */
    public synchronized boolean acquireHitchLock(UUID animalId, UUID cartId, String systemName) {
        AnimalRecord rec = animals.get(animalId);
        if (rec == null || cartId == null || systemName == null) return false;
        if (rec.hitchedCartId != null) {
            return rec.hitchedCartId.equals(cartId) && systemName.equals(rec.hitchSystem);
        }
        rec.hitchedCartId = cartId;
        rec.hitchSystem = systemName;
        return true;
    }

    public synchronized void releaseHitchLock(UUID animalId, @Nullable UUID cartId) {
        AnimalRecord rec = animals.get(animalId);
        if (rec == null) return;
        if (cartId == null || cartId.equals(rec.hitchedCartId)) {
            rec.hitchedCartId = null;
            rec.hitchSystem = null;
        }
    }

    public synchronized void stepTravelExertion(UUID animalId, double effortUnits, boolean pullingHeavyCart) {
        AnimalRecord rec = animals.get(animalId);
        if (rec == null) return;
        double drain = effortUnits * (pullingHeavyCart ? 1.45 : 1.0);
        rec.stamina = Math.max(0.0, rec.stamina - drain);
        rec.nutrition = Math.max(0.0, rec.nutrition - drain * 0.4);
        if (rec.stamina <= 5.0 || rec.nutrition <= 5.0) {
            rec.injured = true;
        }
    }

    public synchronized void restAndFeed(UUID animalId, long nowTick, boolean hasHayOrGrain) {
        AnimalRecord rec = animals.get(animalId);
        if (rec == null) return;
        rec.stamina = Math.min(100.0, rec.stamina + (hasHayOrGrain ? 35.0 : 18.0));
        if (hasHayOrGrain) {
            rec.nutrition = Math.min(100.0, rec.nutrition + 40.0);
            rec.healthFraction = Math.min(1.0, rec.healthFraction + 0.15);
            rec.lastFedTick = nowTick;
        }
        if (rec.stamina >= 45.0 && rec.nutrition >= 35.0 && rec.healthFraction >= 0.60) {
            rec.injured = false;
        }
    }

    public synchronized CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag list = new ListTag();
        for (AnimalRecord r : animals.values()) list.add(r.save());
        tag.put("Animals", list);
        return tag;
    }

    public synchronized void load(CompoundTag tag) {
        animals.clear();
        if (tag == null) return;
        ListTag list = tag.getList("Animals", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            AnimalRecord r = AnimalRecord.load(list.getCompound(i));
            animals.put(r.animalId, r);
        }
    }
}
