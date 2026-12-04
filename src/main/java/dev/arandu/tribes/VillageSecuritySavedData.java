package dev.arandu.tribes;

import dev.arandu.tribes.politics.CultureCatalog;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Tracks per-village bed counts, initial 20% guard quota, and adaptive threat-driven guard scaling.
 * When guards fall to hostile monsters, the village increases its target guard quota from remaining
 * villagers; over long peaceful intervals without threats, excess guards can stand down toward 20%.
 */
public final class VillageSecuritySavedData extends SavedData {
    private static final String DATA_NAME = "tribesofmca_village_security";
    private static final long PEACEFUL_DECAY_TICKS = 72_000L; // 3 in-game days

    public static final class Record {
        public final String villageKey;
        public final String culture;
        public final BlockPos center;
        public final BoundingBox bounds;
        public int bedCount;
        public int baseGuards;
        public int targetGuards;
        public int threatScore;
        public long lastThreatTick;
        public boolean initialized;

        Record(String villageKey, String culture, BlockPos center, BoundingBox bounds, int bedCount, int baseGuards) {
            this.villageKey = villageKey;
            this.culture = culture;
            this.center = center;
            this.bounds = bounds;
            this.bedCount = bedCount;
            this.baseGuards = baseGuards;
            this.targetGuards = baseGuards;
        }
    }

    private final Map<String, Record> records = new HashMap<>();

    public static VillageSecuritySavedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
            VillageSecuritySavedData::load,
            VillageSecuritySavedData::new,
            DATA_NAME
        );
    }

    public static int computeInitialGuards(int bedCount) {
        if (bedCount <= 0) return 0;
        return Math.max(2, (int) Math.ceil(bedCount / 3.0));
    }

    public Record getOrCreate(String key, String culture, BoundingBox bb, int bedCount, long gameTime) {
        Record existing = records.get(key);
        if (existing != null) {
            if (bedCount > 0 && existing.bedCount != bedCount) {
                existing.bedCount = bedCount;
                existing.baseGuards = computeInitialGuards(bedCount);
                if (existing.targetGuards < existing.baseGuards) {
                    existing.targetGuards = existing.baseGuards;
                }
                setDirty();
            }
            return existing;
        }
        int baseGuards = computeInitialGuards(bedCount);
        BlockPos center = new BlockPos((bb.minX() + bb.maxX()) / 2, (bb.minY() + bb.maxY()) / 2, (bb.minZ() + bb.maxZ()) / 2);
        Record rec = new Record(key, culture, center, bb, bedCount, baseGuards);
        rec.lastThreatTick = gameTime;
        records.put(key, rec);
        setDirty();
        return rec;
    }

    public void markInitialized(Record rec) {
        if (!rec.initialized) {
            rec.initialized = true;
            setDirty();
        }
    }

    public void recordGuardDeath(Record rec, long gameTime) {
        int cap = Math.max(rec.bedCount, rec.baseGuards + 4);
        rec.targetGuards = Math.min(cap, Math.max(rec.baseGuards, rec.targetGuards) + 1);
        rec.threatScore += 2;
        rec.lastThreatTick = gameTime;
        setDirty();
    }

    public void recordCivilianDeath(Record rec, long gameTime) {
        rec.threatScore += 1;
        rec.lastThreatTick = gameTime;
        if (rec.threatScore >= 2) {
            int cap = Math.max(rec.bedCount, rec.baseGuards + 4);
            rec.targetGuards = Math.min(cap, Math.max(rec.baseGuards, rec.targetGuards) + 1);
            rec.threatScore = 0;
        }
        setDirty();
    }

    public boolean maybeDecayPeaceful(Record rec, long gameTime) {
        if (rec.targetGuards > rec.baseGuards && gameTime - rec.lastThreatTick >= PEACEFUL_DECAY_TICKS) {
            rec.targetGuards = Math.max(rec.baseGuards, rec.targetGuards - 1);
            rec.lastThreatTick = gameTime;
            rec.threatScore = 0;
            setDirty();
            return true;
        }
        return false;
    }

    @Override
    public CompoundTag save(CompoundTag root) {
        ListTag list = new ListTag();
        for (Record r : records.values()) {
            CompoundTag t = new CompoundTag();
            t.putString("key", r.villageKey);
            t.putString("culture", r.culture);
            t.putInt("cx", r.center.getX());
            t.putInt("cy", r.center.getY());
            t.putInt("cz", r.center.getZ());
            t.putIntArray("bb", new int[]{r.bounds.minX(), r.bounds.minY(), r.bounds.minZ(), r.bounds.maxX(), r.bounds.maxY(), r.bounds.maxZ()});
            t.putInt("beds", r.bedCount);
            t.putInt("baseGuards", r.baseGuards);
            t.putInt("targetGuards", r.targetGuards);
            t.putInt("threat", r.threatScore);
            t.putLong("lastThreat", r.lastThreatTick);
            t.putBoolean("init", r.initialized);
            list.add(t);
        }
        root.put("villages", list);
        return root;
    }

    public static VillageSecuritySavedData load(CompoundTag root) {
        VillageSecuritySavedData data = new VillageSecuritySavedData();
        ListTag list = root.getList("villages", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag t = list.getCompound(i);
            int[] arr = t.getIntArray("bb");
            if (arr.length != 6) continue;
            BoundingBox bb = new BoundingBox(arr[0], arr[1], arr[2], arr[3], arr[4], arr[5]);
            Record r = new Record(
                t.getString("key"),
                t.getString("culture"),
                new BlockPos(t.getInt("cx"), t.getInt("cy"), t.getInt("cz")),
                bb,
                t.getInt("beds"),
                t.getInt("baseGuards")
            );
            r.targetGuards = Math.max(r.baseGuards, t.getInt("targetGuards"));
            r.threatScore = t.getInt("threat");
            r.lastThreatTick = t.getLong("lastThreat");
            r.initialized = t.getBoolean("init");
            data.records.put(r.villageKey, r);
        }
        return data;
    }

    public static boolean isGuard(Mob mob) {
        if (mob instanceof Villager v) {
            ResourceLocation prof = ForgeRegistries.VILLAGER_PROFESSIONS.getKey(v.getVillagerData().getProfession());
            if (prof != null && ("mca:guard".equals(prof.toString()) || "mca:archer".equals(prof.toString()))) {
                return true;
            }
        }
        return mob.getPersistentData().getBoolean("tribes_is_guard");
    }

    public static void promoteToGuard(Mob mob, String culture) {
        if (mob instanceof Villager v) {
            VillagerProfession guardProf = ForgeRegistries.VILLAGER_PROFESSIONS.getValue(new ResourceLocation("mca", "guard"));
            if (guardProf != null) {
                v.setVillagerData(v.getVillagerData().setProfession(guardProf));
            }
        }
        mob.getPersistentData().putBoolean("tribes_is_guard", true);
        CulturalGearIntegration.equipGuardGear(mob, culture);
    }

    public static void demoteFromGuard(Mob mob) {
        if (mob instanceof Villager v) {
            v.setVillagerData(v.getVillagerData().setProfession(VillagerProfession.NONE));
        }
        mob.getPersistentData().remove("tribes_is_guard");
    }

    public static final class ThreatEvents {
        @SubscribeEvent
        public void onVillagerDeath(LivingDeathEvent event) {
            LivingEntity victim = event.getEntity();
            if (!(victim instanceof Mob mob) || !(victim.level() instanceof ServerLevel level)) return;
            if (!McaCultureBridge.isMca(mob)) return;
            var attacker = event.getSource().getEntity();
            if (!(attacker instanceof Enemy)) return;

            BlockPos pos = mob.blockPosition();
            for (String culture : CultureCatalog.ids()) {
                String shortName = culture.substring(culture.indexOf(':') + 1);
                ResourceLocation structId = new ResourceLocation("tribesofmca", shortName + "_village");
                var start = level.structureManager().getStructureWithPieceAt(pos, ResourceKey.create(Registries.STRUCTURE, structId));
                if (!start.isValid()) continue;
                BoundingBox bb = start.getBoundingBox();
                String key = level.dimension().location() + ":" + structId + ":" + bb.minX() + ":" + bb.minZ();
                VillageSecuritySavedData data = VillageSecuritySavedData.get(level);
                Record rec = data.records.get(key);
                if (rec == null) {
                    rec = data.getOrCreate(key, culture, bb, Math.max(4, VillagePopulationEnsurer.findBeds(level, start.getPieces()).size()), level.getGameTime());
                }
                if (isGuard(mob)) {
                    data.recordGuardDeath(rec, level.getGameTime());
                } else {
                    data.recordCivilianDeath(rec, level.getGameTime());
                }
                rebalanceGuards(level, rec, mob);
                return;
            }
        }

        static void rebalanceGuards(ServerLevel level, Record rec, Mob dyingMob) {
            AABB area = new AABB(rec.bounds.minX() - 16, rec.bounds.minY() - 8, rec.bounds.minZ() - 16,
                rec.bounds.maxX() + 16, rec.bounds.maxY() + 16, rec.bounds.maxZ() + 16);
            var npcs = level.getEntitiesOfClass(Mob.class, area, m -> m.isAlive() && m != dyingMob && McaCultureBridge.isMca(m));
            long liveGuards = npcs.stream().filter(VillageSecuritySavedData::isGuard).count();
            if (liveGuards < rec.targetGuards) {
                int needed = (int) (rec.targetGuards - liveGuards);
                // Promote from remaining adult civilians (keep at least 1 civilian if possible)
                long civilians = npcs.size() - liveGuards;
                for (Mob npc : npcs) {
                    if (needed <= 0 || civilians <= 1) break;
                    if (!isGuard(npc) && !npc.isBaby()) {
                        promoteToGuard(npc, rec.culture);
                        needed--;
                        civilians--;
                    }
                }
            } else if (liveGuards > rec.targetGuards) {
                int excess = (int) (liveGuards - rec.targetGuards);
                for (Mob npc : npcs) {
                    if (excess <= 0) break;
                    if (isGuard(npc)) {
                        demoteFromGuard(npc);
                        excess--;
                    }
                }
            }
        }
    }
}
