package dev.arandu.tribes.naval;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;

import java.util.*;

/**
 * Integrates Pirate Coastal Port defense positions with Small Ships' real `GroundCannonEntity`
 * (`smallships:ground_cannon`) while distinguishing operational batteries from purely decorative props
 * and falling back cleanly when Small Ships is absent or port cannons are disabled.
 */
public final class PortArtilleryManager {
    public static final class PortBattery {
        public final UUID batteryId;
        public final String settlementId;
        public final BlockPos pos;
        public final float yaw;
        public final boolean functionalBattery; // false = explicitly decorative only
        public int ammoRemaining;
        public boolean spawnedEntity;
        public @Nullable UUID gunnerNpcId;
        public long lastFiredTick;

        public PortBattery(
            UUID batteryId,
            String settlementId,
            BlockPos pos,
            float yaw,
            boolean functionalBattery,
            int ammoRemaining
        ) {
            this.batteryId = Objects.requireNonNull(batteryId);
            this.settlementId = Objects.requireNonNull(settlementId);
            this.pos = pos.immutable();
            this.yaw = yaw;
            this.functionalBattery = functionalBattery;
            this.ammoRemaining = Math.max(0, ammoRemaining);
        }

        public CompoundTag save() {
            CompoundTag t = new CompoundTag();
            t.putUUID("Id", batteryId);
            t.putString("Set", settlementId);
            t.putInt("X", pos.getX());
            t.putInt("Y", pos.getY());
            t.putInt("Z", pos.getZ());
            t.putFloat("Yaw", yaw);
            t.putBoolean("Func", functionalBattery);
            t.putInt("Ammo", ammoRemaining);
            t.putBoolean("Spawned", spawnedEntity);
            if (gunnerNpcId != null) t.putUUID("Gunner", gunnerNpcId);
            t.putLong("Fired", lastFiredTick);
            return t;
        }

        public static PortBattery load(CompoundTag t) {
            PortBattery b = new PortBattery(
                t.getUUID("Id"),
                t.getString("Set"),
                new BlockPos(t.getInt("X"), t.getInt("Y"), t.getInt("Z")),
                t.getFloat("Yaw"),
                t.getBoolean("Func"),
                t.getInt("Ammo")
            );
            b.spawnedEntity = t.getBoolean("Spawned");
            if (t.hasUUID("Gunner")) b.gunnerNpcId = t.getUUID("Gunner");
            b.lastFiredTick = t.getLong("Fired");
            return b;
        }
    }

    private final Map<String, List<PortBattery>> batteriesBySettlement = new LinkedHashMap<>();

    public List<PortBattery> getBatteries(String settlementId) {
        List<PortBattery> l = batteriesBySettlement.get(settlementId);
        return l == null ? List.of() : Collections.unmodifiableList(l);
    }

    public int countFunctionalBatteries(String settlementId) {
        int c = 0;
        for (PortBattery b : getBatteries(settlementId)) {
            if (b.functionalBattery) c++;
        }
        return c;
    }

    public void registerPiratePortBatteries(
        String settlementId,
        BlockPos portCenter,
        @Nullable BlockPos fortPos,
        @Nullable BlockPos quayPos
    ) {
        if (settlementId == null || portCenter == null) return;
        List<PortBattery> list = batteriesBySettlement.computeIfAbsent(settlementId, k -> new ArrayList<>());
        if (!list.isEmpty()) return;

        BlockPos p1 = fortPos != null ? fortPos : portCenter.offset(24, 0, 14);
        BlockPos p2 = quayPos != null ? quayPos : portCenter.offset(-20, 0, 20);
        float yaw1 = outwardYaw(portCenter, p1);
        float yaw2 = outwardYaw(portCenter, p2);
        list.add(new PortBattery(UUID.nameUUIDFromBytes(("port_bat1:" + settlementId).getBytes()), settlementId, p1, yaw1, true, 16));
        list.add(new PortBattery(UUID.nameUUIDFromBytes(("port_bat2:" + settlementId).getBytes()), settlementId, p2, yaw2, true, 12));
    }

    private static float outwardYaw(BlockPos center, BlockPos pos) {
        double dx = pos.getX() - center.getX();
        double dz = pos.getZ() - center.getZ();
        if (dx == 0 && dz == 0) return 0.0F;
        return (float) (Math.atan2(-dx, dz) * 180.0 / Math.PI);
    }

    private static boolean isHouseOrRoofBlock(BlockState state) {
        return state.is(BlockTags.PLANKS)
            || state.is(BlockTags.WOODEN_SLABS)
            || state.is(BlockTags.WOODEN_STAIRS)
            || state.is(BlockTags.SLABS)
            || state.is(BlockTags.STAIRS)
            || state.is(BlockTags.LEAVES);
    }

    private static BlockPos resolveSafePerimeterPos(ServerLevel level, BlockPos base, float yaw) {
        double rad = Math.toRadians(yaw);
        double dirX = -Math.sin(rad);
        double dirZ = Math.cos(rad);
        for (int step = 0; step <= 18; step += 3) {
            int tx = base.getX() + (int) Math.round(dirX * step);
            int tz = base.getZ() + (int) Math.round(dirZ * step);
            int ty = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, tx, tz);
            BlockPos cand = new BlockPos(tx, ty, tz);
            BlockState below = level.getBlockState(cand.below());
            if (below.isSolid() && !isHouseOrRoofBlock(below) && level.getBlockState(cand).isAir()) {
                return cand;
            }
        }
        return base;
    }

    private static float aimTowardSeaOrOutward(ServerLevel level, BlockPos pos, float fallbackYaw) {
        for (int deg = 0; deg < 360; deg += 45) {
            double rad = Math.toRadians(deg);
            int wx = pos.getX() + (int) Math.round(-Math.sin(rad) * 20.0);
            int wz = pos.getZ() + (int) Math.round(Math.cos(rad) * 20.0);
            int wy = level.getHeight(Heightmap.Types.WORLD_SURFACE, wx, wz);
            if (level.getFluidState(new BlockPos(wx, Math.max(level.getMinBuildHeight(), wy - 1), wz)).is(FluidTags.WATER)) {
                return (float) deg;
            }
        }
        return fallbackYaw;
    }

    /**
     * Spawns functional `GroundCannonEntity` units at registered battery points ONLY when
     * Small Ships port cannon support is active and chunks are loaded. Never fails without Small Ships.
     */
    public void syncPortArtilleryEntities(ServerLevel level, String settlementId) {
        if (!OptionalNavalIntegration.capabilities().portCannonsActive()) {
            return;
        }
        for (PortBattery b : getBatteries(settlementId)) {
            if (!b.functionalBattery || b.spawnedEntity || !level.isLoaded(b.pos)) {
                continue;
            }
            BlockPos safePos = resolveSafePerimeterPos(level, b.pos, b.yaw);
            float aimYaw = aimTowardSeaOrOutward(level, safePos, b.yaw);
            if (TribesNavalBridge.spawnPortGroundCannon(level, safePos, aimYaw, settlementId, b.ammoRemaining)) {
                b.spawnedEntity = true;
            }
        }
    }

    /**
     * Domain-level adaptive target engagement validation for port batteries:
     * never fires without ammo, never targets peaceful animals or non-hostile neutral entities.
     */
    public boolean tryAuthorizeVolley(
        PortBattery b,
        boolean targetIsHostileIntruder,
        boolean targetIsPeacefulOrFriendly,
        long nowTick
    ) {
        if (b == null || !b.functionalBattery || !OptionalNavalIntegration.capabilities().portCannonsActive()) {
            return false;
        }
        if (targetIsPeacefulOrFriendly || !targetIsHostileIntruder) {
            return false;
        }
        if (b.ammoRemaining <= 0 || (nowTick - b.lastFiredTick) < 80L) {
            return false;
        }
        b.ammoRemaining--;
        b.lastFiredTick = nowTick;
        return true;
    }

    public CompoundTag save() {
        CompoundTag t = new CompoundTag();
        ListTag list = new ListTag();
        for (List<PortBattery> bl : batteriesBySettlement.values()) {
            for (PortBattery b : bl) list.add(b.save());
        }
        t.put("Bats", list);
        return t;
    }

    public void load(CompoundTag t) {
        batteriesBySettlement.clear();
        ListTag list = t.getList("Bats", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            PortBattery b = PortBattery.load(list.getCompound(i));
            batteriesBySettlement.computeIfAbsent(b.settlementId, k -> new ArrayList<>()).add(b);
        }
    }
}
