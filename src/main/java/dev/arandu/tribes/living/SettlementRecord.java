package dev.arandu.tribes.living;

import dev.arandu.tribes.living.SettlementEnums.*;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Persistent living-settlement state holding identity, zones, structures, walls, watchtowers,
 * defensive posts, real linked warehouse barrels, guards, incidents, hysteresis flags, and LOD 2 journal.
 */
public final class SettlementRecord {
    public record WatchtowerRecord(
        String towerId,
        TowerKind kind,
        BlockPos pos,
        double observationRadius,
        boolean built,
        @Nullable UUID assignedGuardId,
        long lastAlertTick
    ) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("id", towerId);
            t.putString("k", kind.name());
            t.putLong("p", pos.asLong());
            t.putDouble("rad", observationRadius);
            t.putBoolean("b", built);
            if (assignedGuardId != null) t.putUUID("g", assignedGuardId);
            t.putLong("la", lastAlertTick);
            return t;
        }
        public static WatchtowerRecord load(CompoundTag t) {
            return new WatchtowerRecord(
                t.getString("id"),
                TowerKind.valueOf(t.getString("k")),
                BlockPos.of(t.getLong("p")),
                t.getDouble("rad"),
                t.getBoolean("b"),
                t.hasUUID("g") ? t.getUUID("g") : null,
                t.getLong("la")
            );
        }
    }

    public record DefensivePostRecord(
        String postId,
        BlockPos pos,
        String sectorId,
        boolean gatePost,
        double threatPriority,
        @Nullable UUID assignedGuardId
    ) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putString("id", postId);
            t.putLong("p", pos.asLong());
            t.putString("sec", sectorId);
            t.putBoolean("gate", gatePost);
            t.putDouble("tp", threatPriority);
            if (assignedGuardId != null) t.putUUID("g", assignedGuardId);
            return t;
        }
        public static DefensivePostRecord load(CompoundTag t) {
            return new DefensivePostRecord(
                t.getString("id"),
                BlockPos.of(t.getLong("p")),
                t.getString("sec"),
                t.getBoolean("gate"),
                t.getDouble("tp"),
                t.hasUUID("g") ? t.getUUID("g") : null
            );
        }
    }

    public record LodJournalEntry(long tick, String actionId, String summary) {
        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putLong("t", tick);
            t.putString("a", actionId);
            t.putString("s", summary);
            return t;
        }
        public static LodJournalEntry load(CompoundTag t) {
            return new LodJournalEntry(t.getLong("t"), t.getString("a"), t.getString("s"));
        }
    }

    public final String settlementId;
    public final String dimensionId;
    public final String civilizationId;
    public String factionId;
    public String archetype;
    public final long foundingTick;
    public BlockPos centerPos;
    public int administrativeRadius;
    public boolean hasWaterAccess;
    public boolean coastal;
    public @Nullable BlockPos harborPos;

    public int population;
    public int foodDaysEstimate = 5;
    public int cropsCount = 8;
    public double landscapingDensity = 0.30;
    public double roadDefectScore = 0.0;
    public double darkSpotRatio = 0.0;
    public int orphanedShipsCount = 0;

    public int developmentLevel = 1;
    public double securityIndex = 0.72;
    public double decayScore = 0.0;
    public boolean ruinState = false;
    public DefenseDoctrine defenseDoctrine;
    public AlertState alertState = AlertState.PEACEFUL;
    public long alertStateChangedTick;
    public long lastDefenseIncidentTick = -100_000L;
    public long lastGrowthOrderTick = -100_000L;
    public long lastMaintenanceTick = -100_000L;
    public long lastExpeditionTick = -200_000L;
    public long lastSimulatedTick;
    public int knownGuardsCount;
    public int guardCasualtiesRecent;
    public CompatSettlementIntegration.SupernaturalAffiliation supernaturalAffiliation =
        CompatSettlementIntegration.SupernaturalAffiliation.NONE;
    public final Set<String> compatStructuresPlaced = new LinkedHashSet<>();

    public SettlementPersonalityProfile personality;
    public final SettlementStructureRegistry structures = new SettlementStructureRegistry();
    public final SettlementWallRegistry walls = new SettlementWallRegistry();
    public final SettlementIncidentMemory incidents = new SettlementIncidentMemory();

    public final Set<Long> warehouseBarrels = new LinkedHashSet<>();
    public final List<BlockPos> roadNodes = new ArrayList<>();
    public final List<BlockPos> gateNodes = new ArrayList<>();
    public final Map<String, WatchtowerRecord> watchtowers = new LinkedHashMap<>();
    public final Map<String, DefensivePostRecord> defensivePosts = new LinkedHashMap<>();
    public final Set<UUID> activeGuardIds = new LinkedHashSet<>();
    public final Set<UUID> residentNpcIds = new LinkedHashSet<>();
    public final Map<String, Integer> mirroredPhysicalStock = new TreeMap<>();
    public final Map<String, Integer> reservedStock = new TreeMap<>();
    public final Map<String, Integer> pendingPhysicalWithdrawals = new TreeMap<>();
    public final EnumSet<NeedType> activeHysteresisNeeds = EnumSet.noneOf(NeedType.class);
    public final Map<String, Long> diplomaticRelations = new LinkedHashMap<>();
    public final List<String> historyLog = new ArrayList<>();
    public final List<LodJournalEntry> pendingLodJournal = new ArrayList<>();

    public SettlementRecord(
        String settlementId,
        String dimensionId,
        String civilizationId,
        String factionId,
        String archetype,
        long foundingTick,
        BlockPos centerPos,
        int administrativeRadius,
        int initialPopulation,
        long seed
    ) {
        this.settlementId = Objects.requireNonNull(settlementId);
        this.dimensionId = dimensionId != null && !dimensionId.isEmpty() ? dimensionId : "minecraft:overworld";
        this.civilizationId = SettlementPersonalityProfile.normalizeCulture(civilizationId);
        this.factionId = factionId != null && !factionId.isBlank() ? factionId : this.civilizationId;
        this.archetype = archetype != null ? archetype : "agricultural_village";
        this.foundingTick = Math.max(0L, foundingTick);
        this.centerPos = centerPos.immutable();
        this.administrativeRadius = Math.max(24, administrativeRadius);
        this.population = Math.max(1, initialPopulation);
        this.personality = SettlementPersonalityProfile.seededForCulture(this.civilizationId, this.archetype, seed);
        this.defenseDoctrine = SettlementPersonalityProfile.defaultDoctrineFor(this.civilizationId, this.archetype, this.personality);
        this.lastSimulatedTick = foundingTick;
        this.historyLog.add("Fundacao t=" + foundingTick + " arq=" + this.archetype);
    }

    public int residentialCapacity() {
        int cap = structures.totalResidentialCapacity();
        return Math.max(cap, 4);
    }

    public int unreservedStockOf(String itemId) {
        int have = mirroredPhysicalStock.getOrDefault(itemId, 0);
        int res = reservedStock.getOrDefault(itemId, 0);
        return Math.max(0, have - res);
    }

    public void setPhysicalStockSnapshot(Map<String, Integer> observed) {
        mirroredPhysicalStock.clear();
        if (observed != null) {
            for (var e : observed.entrySet()) {
                if (e.getValue() != null && e.getValue() > 0) {
                    mirroredPhysicalStock.put(e.getKey(), e.getValue());
                }
            }
        }
    }

    public void addLocalStock(String itemId, int amount) {
        if (itemId == null || amount <= 0) return;
        mirroredPhysicalStock.merge(itemId, amount, Integer::sum);
    }

    public boolean tryConsumePhysicalStock(String itemId, int amount) {
        if (amount <= 0) return true;
        int have = mirroredPhysicalStock.getOrDefault(itemId, 0);
        if (have < amount) return false;
        int next = have - amount;
        if (next <= 0) mirroredPhysicalStock.remove(itemId);
        else mirroredPhysicalStock.put(itemId, next);
        int res = reservedStock.getOrDefault(itemId, 0);
        if (res > 0) {
            int nres = Math.max(0, res - amount);
            if (nres == 0) reservedStock.remove(itemId);
            else reservedStock.put(itemId, nres);
        }
        if (!warehouseBarrels.isEmpty()) {
            pendingPhysicalWithdrawals.merge(itemId, amount, Integer::sum);
        }
        return true;
    }

    public boolean tryReserveStock(String itemId, int amount) {
        if (amount <= 0) return true;
        if (unreservedStockOf(itemId) < amount) return false;
        reservedStock.merge(itemId, amount, Integer::sum);
        return true;
    }

    public void releaseReservation(String itemId, int amount) {
        if (amount <= 0) return;
        int res = reservedStock.getOrDefault(itemId, 0);
        int next = Math.max(0, res - amount);
        if (next == 0) reservedStock.remove(itemId);
        else reservedStock.put(itemId, next);
    }

    public int totalStoredUnits() {
        int sum = 0;
        for (int v : mirroredPhysicalStock.values()) sum += v;
        return sum;
    }

    public void recordHistory(long tick, String text) {
        historyLog.add("t=" + tick + ": " + text);
        while (historyLog.size() > 64) historyLog.remove(0);
    }

    public void appendLodJournal(long tick, String actionId, String summary) {
        pendingLodJournal.add(new LodJournalEntry(tick, actionId, summary));
        while (pendingLodJournal.size() > 64) pendingLodJournal.remove(0);
    }

    /** Explicit spatial zone classification avoiding turning isolated towers or farms into spawn-safe cores. */
    public ZoneType classifyZone(BlockPos pos) {
        if (walls.isInsideActiveProtectedCore(pos)) {
            return ZoneType.PROTECTED_CORE;
        }
        double dist = Math.hypot(pos.getX() - centerPos.getX(), pos.getZ() - centerPos.getZ());
        if (hasWaterAccess && harborPos != null && harborPos.distSqr(pos) <= 24 * 24) {
            return ZoneType.NAVAL_AREA;
        }
        for (WatchtowerRecord wt : watchtowers.values()) {
            if (wt.pos().distSqr(pos) <= wt.observationRadius() * wt.observationRadius()) {
                return ZoneType.WATCHTOWER_AREA;
            }
        }
        var sr = structures.findContaining(pos);
        if (sr != null) {
            return switch (sr.category) {
                case RESIDENTIAL -> ZoneType.RESIDENTIAL_AREA;
                case PRODUCTION, STORAGE -> ZoneType.ECONOMIC_AREA;
                case AGRICULTURAL -> ZoneType.AGRICULTURAL_OUTSKIRTS;
                case NAVAL -> ZoneType.NAVAL_AREA;
                case DEFENSE -> ZoneType.PATROL_AREA;
                default -> ZoneType.PROTECTED_CORE;
            };
        }
        if (dist <= administrativeRadius) {
            return ZoneType.ADMINISTRATIVE_TERRITORY;
        }
        return ZoneType.EXTERNAL_WORK_AREA;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        t.putString("id", settlementId);
        t.putString("dim", dimensionId);
        t.putString("civ", civilizationId);
        t.putString("fac", factionId);
        t.putString("arch", archetype);
        t.putLong("fnd", foundingTick);
        t.putLong("ctr", centerPos.asLong());
        t.putInt("rad", administrativeRadius);
        t.putBoolean("water", hasWaterAccess);
        t.putBoolean("coast", coastal);
        if (harborPos != null) t.putLong("harb", harborPos.asLong());
        t.putInt("pop", population);
        t.putInt("food", foodDaysEstimate);
        t.putInt("crops", cropsCount);
        t.putDouble("land", landscapingDensity);
        t.putDouble("rdef", roadDefectScore);
        t.putDouble("dark", darkSpotRatio);
        t.putInt("orph", orphanedShipsCount);
        t.putInt("dev", developmentLevel);
        t.putDouble("sec", securityIndex);
        t.putDouble("dec", decayScore);
        t.putBoolean("ruin", ruinState);
        t.putString("doc", defenseDoctrine.name());
        t.putString("al", alertState.name());
        t.putLong("alT", alertStateChangedTick);
        t.putLong("ldi", lastDefenseIncidentTick);
        t.putLong("lgo", lastGrowthOrderTick);
        t.putLong("lmt", lastMaintenanceTick);
        t.putLong("lexp", lastExpeditionTick);
        t.putLong("lst", lastSimulatedTick);
        t.putInt("kg", knownGuardsCount);
        t.putInt("gcas", guardCasualtiesRecent);
        t.putString("supAff", supernaturalAffiliation.name());
        ListTag compatList = new ListTag();
        for (String cs : compatStructuresPlaced) {
            CompoundTag ct = new CompoundTag();
            ct.putString("s", cs);
            compatList.add(ct);
        }
        t.put("compatPlaced", compatList);
        t.put("pers", personality.save());
        t.put("strs", structures.save());
        t.put("walls", walls.save());
        t.put("inc", incidents.save());
        t.putLongArray("barrels", warehouseBarrels.stream().mapToLong(Long::longValue).toArray());
        t.putLongArray("roads", roadNodes.stream().mapToLong(BlockPos::asLong).toArray());
        t.putLongArray("gates", gateNodes.stream().mapToLong(BlockPos::asLong).toArray());

        ListTag wts = new ListTag();
        for (WatchtowerRecord wt : watchtowers.values()) wts.add(wt.save());
        t.put("wts", wts);

        ListTag posts = new ListTag();
        for (DefensivePostRecord dp : defensivePosts.values()) posts.add(dp.save());
        t.put("posts", posts);

        t.put("guards", saveUuidList(activeGuardIds));
        t.put("res", saveUuidList(residentNpcIds));
        t.put("stk", saveIntMap(mirroredPhysicalStock));
        t.put("rsv", saveIntMap(reservedStock));
        t.put("pw", saveIntMap(pendingPhysicalWithdrawals));

        ListTag hyst = new ListTag();
        for (NeedType nt : activeHysteresisNeeds) {
            CompoundTag h = new CompoundTag();
            h.putString("n", nt.name());
            hyst.add(h);
        }
        t.put("hyst", hyst);

        ListTag hist = new ListTag();
        for (String h : historyLog) {
            CompoundTag ht = new CompoundTag();
            ht.putString("s", h);
            hist.add(ht);
        }
        t.put("hist", hist);

        ListTag lod = new ListTag();
        for (LodJournalEntry je : pendingLodJournal) lod.add(je.save());
        t.put("lodJ", lod);
        return t;
    }

    public static SettlementRecord load(CompoundTag t) {
        SettlementRecord r = new SettlementRecord(
            t.getString("id"),
            t.getString("dim"),
            t.getString("civ"),
            t.getString("fac"),
            t.getString("arch"),
            t.getLong("fnd"),
            BlockPos.of(t.getLong("ctr")),
            t.getInt("rad"),
            t.getInt("pop"),
            0L
        );
        r.hasWaterAccess = t.getBoolean("water");
        r.coastal = t.getBoolean("coast");
        if (t.contains("harb")) r.harborPos = BlockPos.of(t.getLong("harb"));
        r.foodDaysEstimate = t.getInt("food");
        r.cropsCount = t.getInt("crops");
        r.landscapingDensity = t.getDouble("land");
        r.roadDefectScore = t.getDouble("rdef");
        r.darkSpotRatio = t.getDouble("dark");
        r.orphanedShipsCount = t.getInt("orph");
        r.developmentLevel = Math.max(1, t.getInt("dev"));
        r.securityIndex = t.getDouble("sec");
        r.decayScore = t.getDouble("dec");
        r.ruinState = t.getBoolean("ruin");
        r.defenseDoctrine = DefenseDoctrine.valueOf(t.getString("doc"));
        r.alertState = AlertState.valueOf(t.getString("al"));
        r.alertStateChangedTick = t.getLong("alT");
        r.lastDefenseIncidentTick = t.getLong("ldi");
        r.lastGrowthOrderTick = t.getLong("lgo");
        r.lastMaintenanceTick = t.getLong("lmt");
        r.lastExpeditionTick = t.contains("lexp") ? t.getLong("lexp") : -200_000L;
        r.lastSimulatedTick = t.getLong("lst");
        r.knownGuardsCount = t.getInt("kg");
        r.guardCasualtiesRecent = t.getInt("gcas");
        if (t.contains("supAff")) {
            try { r.supernaturalAffiliation = CompatSettlementIntegration.SupernaturalAffiliation.valueOf(t.getString("supAff")); }
            catch (IllegalArgumentException ignored) {}
        }
        ListTag compatList = t.getList("compatPlaced", Tag.TAG_COMPOUND);
        for (int i = 0; i < compatList.size(); i++) {
            String s = compatList.getCompound(i).getString("s");
            if (!s.isEmpty()) r.compatStructuresPlaced.add(s);
        }
        r.personality = SettlementPersonalityProfile.load(t.getCompound("pers"));
        r.structures.load(t.getCompound("strs"));
        r.walls.load(t.getCompound("walls"));
        r.incidents.load(t.getCompound("inc"));
        for (long b : t.getLongArray("barrels")) r.warehouseBarrels.add(b);
        for (long p : t.getLongArray("roads")) r.roadNodes.add(BlockPos.of(p));
        for (long g : t.getLongArray("gates")) r.gateNodes.add(BlockPos.of(g));
        ListTag wts = t.getList("wts", Tag.TAG_COMPOUND);
        for (int i = 0; i < wts.size(); i++) {
            WatchtowerRecord wt = WatchtowerRecord.load(wts.getCompound(i));
            r.watchtowers.put(wt.towerId(), wt);
        }
        ListTag posts = t.getList("posts", Tag.TAG_COMPOUND);
        for (int i = 0; i < posts.size(); i++) {
            DefensivePostRecord dp = DefensivePostRecord.load(posts.getCompound(i));
            r.defensivePosts.put(dp.postId(), dp);
        }
        loadUuidList(t.getList("guards", Tag.TAG_COMPOUND), r.activeGuardIds);
        loadUuidList(t.getList("res", Tag.TAG_COMPOUND), r.residentNpcIds);
        loadIntMap(t.getCompound("stk"), r.mirroredPhysicalStock);
        loadIntMap(t.getCompound("rsv"), r.reservedStock);
        loadIntMap(t.getCompound("pw"), r.pendingPhysicalWithdrawals);
        ListTag hyst = t.getList("hyst", Tag.TAG_COMPOUND);
        for (int i = 0; i < hyst.size(); i++) {
            try { r.activeHysteresisNeeds.add(NeedType.valueOf(hyst.getCompound(i).getString("n"))); }
            catch (IllegalArgumentException ignored) {}
        }
        r.historyLog.clear();
        ListTag hist = t.getList("hist", Tag.TAG_COMPOUND);
        for (int i = 0; i < hist.size(); i++) r.historyLog.add(hist.getCompound(i).getString("s"));
        ListTag lod = t.getList("lodJ", Tag.TAG_COMPOUND);
        for (int i = 0; i < lod.size(); i++) r.pendingLodJournal.add(LodJournalEntry.load(lod.getCompound(i)));
        return r;
    }

    private static ListTag saveUuidList(Collection<UUID> ids) {
        ListTag list = new ListTag();
        for (UUID u : ids) {
            CompoundTag t = new CompoundTag();
            t.putUUID("u", u);
            list.add(t);
        }
        return list;
    }

    private static void loadUuidList(ListTag list, Collection<UUID> out) {
        for (int i = 0; i < list.size(); i++) {
            CompoundTag t = list.getCompound(i);
            if (t.hasUUID("u")) out.add(t.getUUID("u"));
        }
    }

    private static CompoundTag saveIntMap(Map<String, Integer> map) {
        CompoundTag t = new CompoundTag();
        for (var e : map.entrySet()) t.putInt(e.getKey(), e.getValue());
        return t;
    }

    private static void loadIntMap(CompoundTag t, Map<String, Integer> out) {
        for (String k : t.getAllKeys()) out.put(k, t.getInt(k));
    }
}
