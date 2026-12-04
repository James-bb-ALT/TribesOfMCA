package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Spawns real CulturalShips / SmallShips vessels with native Pirate MCA crews
 * at Pirate village docks and ocean pirate_ship encounters.
 */
final class RealShipSpawner {
    private RealShipSpawner() {}

    static boolean hasRealShipMod() {
        return ModList.get().isLoaded("culturalships") || ModList.get().isLoaded("smallships");
    }

    static String smallBoatForCulture(String culture) {
        if (culture == null) return "culturalships:nordic_fishing_boat";
        return switch (culture) {
            case "tribesofmca:guarani" -> "culturalships:guarani_igara_small";
            case "tribesofmca:haudenosaunee" -> "culturalships:haudenosaunee_bark_canoe_small";
            case "tribesofmca:hausa" -> "culturalships:hausa_kwale_kwale";
            case "tribesofmca:maya" -> "culturalships:maya_fishing_canoe";
            case "tribesofmca:nordic" -> "culturalships:nordic_fishing_boat";
            case "tribesofmca:pirates" -> "culturalships:pirate_sloop";
            default -> "culturalships:nordic_fishing_boat";
        };
    }

    static BlockPos findNearbyOpenWater(ServerLevel level, net.minecraft.world.level.levelgen.structure.BoundingBox bb) {
        if (level == null || bb == null) return null;
        int sea = level.getSeaLevel();
        int minX = bb.minX() - 40, maxX = bb.maxX() + 40;
        int minZ = bb.minZ() - 40, maxZ = bb.maxZ() + 40;
        for (int x = minX; x <= maxX; x += 4) {
            for (int z = minZ; z <= maxZ; z += 4) {
                if (x >= bb.minX() && x <= bb.maxX() && z >= bb.minZ() && z <= bb.maxZ()) continue;
                BlockPos p = new BlockPos(x, sea, z);
                if (!level.hasChunkAt(p)) continue;
                if (level.getFluidState(p.below()).is(FluidTags.WATER)
                    && level.isEmptyBlock(p) && level.isEmptyBlock(p.above())
                    && level.getFluidState(p.below().north()).is(FluidTags.WATER)
                    && level.getFluidState(p.below().south()).is(FluidTags.WATER)
                    && level.getFluidState(p.below().east()).is(FluidTags.WATER)
                    && level.getFluidState(p.below().west()).is(FluidTags.WATER)) {
                    return p;
                }
            }
        }
        return null;
    }

    static boolean spawnCulturalBoatWithPilot(ServerLevel level, BlockPos waterPos, String culture) {
        if (level == null || waterPos == null) return false;
        if (!level.getEntitiesOfClass(Boat.class, new AABB(waterPos).inflate(20.0)).isEmpty()) {
            return false;
        }
        String shipId = smallBoatForCulture(culture);
        EntityType<?> shipType = resolveShipType(shipId);
        if (shipType == null) {
            shipType = EntityType.BOAT;
        }
        BlockPos spawnPos = findWaterSurface(level, waterPos);
        if (spawnPos == null) return false;

        Entity ship = shipType.create(level);
        if (ship == null) return false;
        ship.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.05, spawnPos.getZ() + 0.5, 0f, 0f);
        var shipTag = ship.getPersistentData();
        shipTag.putString("tribes_ship_culture", culture);
        // A settlement berth is a static dock, not a patrol route.
        shipTag.putBoolean("tribes_ai_patrol", false);
        shipTag.putInt("tribes_home_x", spawnPos.getX());
        shipTag.putInt("tribes_home_y", spawnPos.getY());
        shipTag.putInt("tribes_home_z", spawnPos.getZ());
        if (!level.addFreshEntity(ship)) return false;

        // Docked settlement boats are scenery/available transport, never pre-crewed.
        return true;
    }

    static boolean spawnPirateShipAndCrew(ServerLevel level, BlockPos waterPos, String preferredShipId,
                                           float yaw, int crewCount) {
        if (level == null || waterPos == null || !hasRealShipMod()) return false;
        if (!level.getEntitiesOfClass(Boat.class, new AABB(waterPos).inflate(14.0)).isEmpty()) {
            return false;
        }

        EntityType<?> shipType = resolveShipType(preferredShipId);
        if (shipType == null) return false;

        BlockPos spawnPos = findWaterSurface(level, waterPos);
        if (spawnPos == null) return false;

        Entity ship = shipType.create(level);
        if (ship == null) return false;
        ship.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.05, spawnPos.getZ() + 0.5, yaw, 0f);
        var shipTag = ship.getPersistentData();
        shipTag.putString("tribes_ship_culture", "tribesofmca:pirates");
        shipTag.putBoolean("tribes_ai_patrol", crewCount > 0);
        shipTag.putInt("tribes_home_x", spawnPos.getX());
        shipTag.putInt("tribes_home_y", spawnPos.getY());
        shipTag.putInt("tribes_home_z", spawnPos.getZ());
        if (!level.addFreshEntity(ship)) return false;

        EntityType<?> male = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
        EntityType<?> female = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "female_villager"));
        if (male == null || female == null) return true;

        for (int i = 0; i < crewCount; i++) {
            EntityType<?> chosen = (i % 3 == 2) ? female : male;
            Entity raw = chosen.create(level);
            if (!(raw instanceof Mob npc)) continue;
            // Only the captain (i == 0) boards the helm; other crew stay free on the dock/shore
            double sx = i == 0 ? spawnPos.getX() + 0.5 : spawnPos.getX() + 0.5 + (i == 1 ? -4.0 : 4.0);
            double sy = i == 0 ? spawnPos.getY() + 1.1 : spawnPos.getY() + 1.5;
            npc.moveTo(sx, sy, spawnPos.getZ() + 0.5, yaw, 0f);
            var data = npc.getPersistentData();
            data.putString("tribes_structure_culture", "tribesofmca:pirates");
            data.putString("tribes_initial_structure", "tribesofmca:pirates_village");
            data.putBoolean("tribes_pirate_ship_crew", true);
            npc.finalizeSpawn(level, level.getCurrentDifficultyAt(spawnPos), MobSpawnType.STRUCTURE, null, null);
            if (i > 0) {
                VillageSecuritySavedData.promoteToGuard(npc, "tribesofmca:pirates");
            }
            level.addFreshEntity(npc);
            if (i == 0) {
                npc.startRiding(ship, true);
            }
        }
        return true;
    }

    static void tickPatrolShips(ServerLevel level) {
        if (level == null || (level.getGameTime() & 1L) != 0L) return;
        for (Entity e : level.getAllEntities()) {
            if (!(e instanceof Boat ship) || !ship.isAlive() || !ship.getPersistentData().getBoolean("tribes_ai_patrol")) continue;
            if (!ship.isInWater()) continue;
            var tag = ship.getPersistentData();
            int hx = tag.getInt("tribes_home_x");
            int hz = tag.getInt("tribes_home_z");
            float yaw = ship.getYRot();
            double rad = Math.toRadians(yaw);
            double fx = -Math.sin(rad);
            double fz = Math.cos(rad);
            BlockPos ahead = BlockPos.containing(ship.getX() + fx * 5.0, ship.getY() - 0.3, ship.getZ() + fz * 5.0);
            boolean clearAhead = level.hasChunkAt(ahead)
                && level.getFluidState(ahead).is(FluidTags.WATER)
                && level.isEmptyBlock(ahead.above())
                && level.isEmptyBlock(ahead.above(2));
            if (!clearAhead) {
                yaw = (yaw + 22.0f) % 360.0f;
                ship.setYRot(yaw);
                continue;
            }
            double distSq = (ship.getX() - hx) * (ship.getX() - hx) + (ship.getZ() - hz) * (ship.getZ() - hz);
            if (distSq > 52.0 * 52.0) {
                double toHomeYaw = Math.toDegrees(Math.atan2(-(hx - ship.getX()), hz - ship.getZ()));
                double diff = net.minecraft.util.Mth.wrapDegrees(toHomeYaw - yaw);
                yaw += (float) net.minecraft.util.Mth.clamp(diff, -4.0, 4.0);
            } else {
                yaw += 0.45f;
            }
            ship.setYRot(yaw);
            double r = Math.toRadians(yaw);
            ship.setDeltaMovement(-Math.sin(r) * 0.14, ship.getDeltaMovement().y, Math.cos(r) * 0.14);
        }
    }

    private static EntityType<?> resolveShipType(String preferredShipId) {
        for (String id : new String[]{
            preferredShipId,
            "culturalships:pirate_sloop",
            "culturalships:pirate_brigantine",
            "smallships:cog",
            "smallships:brigg"
        }) {
            if (id == null) continue;
            EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(id));
            if (type != null) return type;
        }
        return null;
    }

    private static BlockPos findWaterSurface(ServerLevel level, BlockPos center) {
        int sea = level.getSeaLevel();
        for (int dy = 2; dy >= -4; dy--) {
            BlockPos p = new BlockPos(center.getX(), sea + dy, center.getZ());
            if (!level.hasChunkAt(p)) continue;
            if (level.getFluidState(p.below()).is(FluidTags.WATER) && level.isEmptyBlock(p)) {
                return p;
            }
        }
        return level.hasChunkAt(center) && level.getFluidState(center.below()).is(FluidTags.WATER) ? center : null;
    }
}
