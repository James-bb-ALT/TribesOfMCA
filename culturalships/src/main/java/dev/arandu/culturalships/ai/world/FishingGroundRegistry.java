package dev.arandu.culturalships.ai.world;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.*;

/**
 * Lightweight regional fishing stock manager: provides realistic biomass depletion,
 * slow natural recovery over time, and tangible harvest yields without entity bloat.
 */
public final class FishingGroundRegistry {
    public static final class FishingPool {
        public final long key;
        public final int centerX;
        public final int centerZ;
        public double stock; // [0.0 .. 1.0]
        public long lastUpdatedTick;

        public FishingPool(long key, int cx, int cz, double stock, long tick) {
            this.key = key;
            this.centerX = cx;
            this.centerZ = cz;
            this.stock = Math.max(0.0, Math.min(1.0, stock));
            this.lastUpdatedTick = tick;
        }

        public void regenerate(long nowTick) {
            if (nowTick > this.lastUpdatedTick) {
                long elapsed = nowTick - this.lastUpdatedTick;
                this.stock = Math.min(1.0, this.stock + elapsed * 0.000045);
                this.lastUpdatedTick = nowTick;
            }
        }
    }

    private final Map<Long, FishingPool> pools = new LinkedHashMap<>();

    public FishingPool poolAt(int blockX, int blockZ, long nowTick) {
        int gx = blockX >> 5; // 32x32 block fishing regions
        int gz = blockZ >> 5;
        long key = (((long) gx) << 32) | (gz & 0xFFFFFFFFL);
        FishingPool pool = this.pools.get(key);
        if (pool == null) {
            pool = new FishingPool(key, (gx << 5) + 16, (gz << 5) + 16, 1.0, nowTick);
            this.pools.put(key, pool);
        } else {
            pool.regenerate(nowTick);
        }
        return pool;
    }

    /**
     * Harvest fish stacks proportionally to crew fishermen, duration, stock health, and cargo limit.
     */
    public List<ItemStack> harvest(int blockX, int blockZ, int fishermenCount, double vesselFactor, boolean warmWater, long nowTick) {
        FishingPool pool = poolAt(blockX, blockZ, nowTick);
        if (pool.stock < 0.08) {
            return List.of();
        }
        int baseYield = (int) Math.max(1, Math.round((1.5 + fishermenCount * 1.4) * vesselFactor * (0.4 + 0.6 * pool.stock)));
        pool.stock = Math.max(0.05, pool.stock - Math.min(0.32, baseYield * 0.032));
        pool.lastUpdatedTick = nowTick;

        List<ItemStack> catchItems = new ArrayList<>();
        int primary = Math.max(1, (int) Math.ceil(baseYield * 0.65));
        int secondary = Math.max(0, baseYield - primary);
        catchItems.add(new ItemStack(warmWater ? Items.TROPICAL_FISH : Items.COD, primary));
        if (secondary > 0) {
            catchItems.add(new ItemStack(Items.SALMON, secondary));
        }
        if (baseYield >= 3) {
            catchItems.add(new ItemStack(Items.KELP, Math.max(1, baseYield / 2)));
        }
        return catchItems;
    }

    public int poolCount() {
        return this.pools.size();
    }

    public void clear() {
        this.pools.clear();
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        ListTag list = new ListTag();
        for (FishingPool p : this.pools.values()) {
            CompoundTag pt = new CompoundTag();
            pt.putLong("K", p.key);
            pt.putInt("X", p.centerX);
            pt.putInt("Z", p.centerZ);
            pt.putDouble("S", p.stock);
            pt.putLong("T", p.lastUpdatedTick);
            list.add(pt);
        }
        tag.put("Pools", list);
        return tag;
    }

    public void load(CompoundTag tag) {
        this.pools.clear();
        ListTag list = tag.getList("Pools", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag pt = list.getCompound(i);
            long k = pt.getLong("K");
            this.pools.put(k, new FishingPool(k, pt.getInt("X"), pt.getInt("Z"), pt.getDouble("S"), pt.getLong("T")));
        }
    }
}
