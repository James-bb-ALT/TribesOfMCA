package dev.arandu.tribes;

import dev.arandu.tribes.politics.CultureCatalog;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Ensures newly discovered cultural settlements maintain a minimum native MCA population
 * commensurate with their beds/houses (preventing empty or underpopulated towns).
 */
final class VillagePopulationEnsurer {
    private static final Set<String> CHECKED_VILLAGES = new HashSet<>();

    private VillagePopulationEnsurer() {}

    static void reset() {
        CHECKED_VILLAGES.clear();
    }

    static void ensureNearPlayer(ServerPlayer observer) {
        ServerLevel level = observer.serverLevel();
        BlockPos pos = observer.blockPosition();
        for (String culture : CultureCatalog.ids()) {
            String shortName = culture.substring(culture.indexOf(':') + 1);
            ResourceLocation structId = new ResourceLocation("tribesofmca", shortName + "_village");
            var start = level.structureManager().getStructureWithPieceAt(pos, ResourceKey.create(Registries.STRUCTURE, structId));
            if (!start.isValid()) continue;
            BoundingBox bb = start.getBoundingBox();
            String key = level.dimension().location() + ":" + structId + ":" + bb.minX() + ":" + bb.minZ();
            boolean firstCheckThisSession = CHECKED_VILLAGES.add(key);

            List<BlockPos> beds = findBeds(level, start.getPieces());
            if (beds.isEmpty()) continue;

            VillageSecuritySavedData security = VillageSecuritySavedData.get(level);
            VillageSecuritySavedData.Record rec = security.getOrCreate(key, culture, bb, beds.size(), level.getGameTime());

            if (rec.initialized) {
                if (security.maybeDecayPeaceful(rec, level.getGameTime())) {
                    VillageSecuritySavedData.ThreatEvents.rebalanceGuards(level, rec, null);
                }
                if (!firstCheckThisSession) continue;
                VillageSecuritySavedData.ThreatEvents.rebalanceGuards(level, rec, null);
                continue;
            }
            if (!firstCheckThisSession) continue;

            AABB area = new AABB(bb.minX() - 16, bb.minY() - 8, bb.minZ() - 16,
                bb.maxX() + 16, bb.maxY() + 16, bb.maxZ() + 16);
            var existingMobs = level.getEntitiesOfClass(Mob.class, area,
                m -> m.isAlive() && McaCultureBridge.isMca(m));
            long existingCivilians = existingMobs.stream().filter(m -> !VillageSecuritySavedData.isGuard(m)).count();
            long existingGuards = existingMobs.size() - existingCivilians;

            int targetGuards = rec.targetGuards;
            int targetCivilians = Math.max(2, beds.size() - targetGuards);

            EntityType<?> male = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
            EntityType<?> female = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "female_villager"));
            if (male == null || female == null) continue;

            int missingCivilians = (int) Math.max(0, targetCivilians - existingCivilians);
            for (int i = 0; i < missingCivilians; i++) {
                BlockPos bed = beds.get(i % beds.size());
                EntityType<?> chosen = (i % 2 == 0) ? male : female;
                Entity spawned = chosen.create(level);
                if (!(spawned instanceof Mob mob)) continue;
                mob.moveTo(bed.getX() + 0.5, bed.getY() + 0.2, bed.getZ() + 0.5, (i * 73) % 360, 0f);
                var data = mob.getPersistentData();
                data.putString("tribes_structure_culture", culture);
                data.putString("tribes_initial_structure", structId.toString());
                mob.finalizeSpawn(level, level.getCurrentDifficultyAt(bed), MobSpawnType.STRUCTURE, null, null);
                level.addFreshEntity(mob);
            }

            int missingGuards = (int) Math.max(0, targetGuards - existingGuards);
            for (int i = 0; i < missingGuards; i++) {
                BlockPos bed = beds.get((i + missingCivilians) % beds.size());
                EntityType<?> chosen = (i % 2 == 0) ? male : female;
                Entity spawned = chosen.create(level);
                if (!(spawned instanceof Mob mob)) continue;
                mob.moveTo(bed.getX() + 0.5, bed.getY() + 0.2, bed.getZ() + 0.5, (i * 97) % 360, 0f);
                var data = mob.getPersistentData();
                data.putString("tribes_structure_culture", culture);
                data.putString("tribes_initial_structure", structId.toString());
                mob.finalizeSpawn(level, level.getCurrentDifficultyAt(bed), MobSpawnType.STRUCTURE, null, null);
                VillageSecuritySavedData.promoteToGuard(mob, culture);
                level.addFreshEntity(mob);
            }
            security.markInitialized(rec);

            if ("tribesofmca:pirates".equals(culture) && RealShipSpawner.hasRealShipMod()) {
                for (StructurePiece piece : start.getPieces()) {
                    if (piece instanceof PirateDockPiece dock) {
                        BlockPos berth = dock.mooredShipSpot();
                        float seaYaw = dock.seaward().toYRot();
                        // The village berth stores an uncrewed ship; crews belong to active encounters.
                        RealShipSpawner.spawnPirateShipAndCrew(level, berth, "culturalships:pirate_schooner", seaYaw, 0);
                        break;
                    }
                }
            } else {
                BlockPos water = RealShipSpawner.findNearbyOpenWater(level, bb);
                if (water != null) {
                    RealShipSpawner.spawnCulturalBoatWithPilot(level, water, culture);
                }
            }
        }

        if (RealShipSpawner.hasRealShipMod()) {
            var shipKey = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", "pirate_ship"));
            var shipStart = level.structureManager().getStructureWithPieceAt(pos, shipKey);
            if (shipStart.isValid()) {
                BoundingBox sbb = shipStart.getBoundingBox();
                String skey = level.dimension().location() + ":pirate_ship:" + sbb.minX() + ":" + sbb.minZ();
                if (CHECKED_VILLAGES.add(skey)) {
                    for (StructurePiece piece : shipStart.getPieces()) {
                        if (piece instanceof PirateRealShipPiece marker) {
                            RealShipSpawner.spawnPirateShipAndCrew(level, marker.anchor(), "culturalships:pirate_brigantine", 0f, 4);
                            break;
                        }
                    }
                }
            }
        }
        if (net.minecraftforge.fml.ModList.get().isLoaded("biomemakeover")) {
            var ghostKey = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", "cultural_ghost_village"));
            var ghostStart = level.structureManager().getStructureWithPieceAt(pos, ghostKey);
            if (ghostStart.isValid()) {
                BoundingBox gbb = ghostStart.getBoundingBox();
                String gkey = level.dimension().location() + ":ghost_village:" + gbb.minX() + ":" + gbb.minZ();
                if (CHECKED_VILLAGES.add(gkey)) {
                    AABB gArea = new AABB(gbb.minX() - 8, gbb.minY() - 8, gbb.minZ() - 8,
                        gbb.maxX() + 8, gbb.maxY() + 16, gbb.maxZ() + 8);
                    for (Mob existingNpc : level.getEntitiesOfClass(Mob.class, gArea, McaCultureBridge::isMca)) {
                        existingNpc.discard();
                    }
                    EntityType<?> ghostType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("biomemakeover", "ghost"));
                    if (ghostType != null) {
                        List<BlockPos> gBeds = findBeds(level, ghostStart.getPieces());
                        for (int i = 0; i < 6; i++) {
                            BlockPos spot = gBeds.isEmpty()
                                ? new BlockPos((gbb.minX() + gbb.maxX()) / 2 + (i - 3) * 4, gbb.minY() + 4, (gbb.minZ() + gbb.maxZ()) / 2)
                                : gBeds.get(i % gBeds.size()).above();
                            Entity g = ghostType.create(level);
                            if (g != null) {
                                g.moveTo(spot.getX() + 0.5, spot.getY() + 0.5, spot.getZ() + 0.5, i * 60f, 0f);
                                level.addFreshEntity(g);
                            }
                        }
                    }
                }
            }
        }
    }

    static List<BlockPos> findBeds(ServerLevel level, List<StructurePiece> pieces) {
        List<BlockPos> beds = new java.util.ArrayList<>();
        for (StructurePiece piece : pieces) {
            BoundingBox b = piece.getBoundingBox();
            if (!level.hasChunk(b.minX() >> 4, b.minZ() >> 4)) continue;
            for (int x = b.minX(); x <= b.maxX(); x++) {
                for (int z = b.minZ(); z <= b.maxZ(); z++) {
                    if (!level.hasChunk(x >> 4, z >> 4)) continue;
                    for (int y = b.minY(); y <= b.maxY(); y++) {
                        BlockPos p = new BlockPos(x, y, z);
                        var st = level.getBlockState(p);
                        if (st.getBlock() instanceof BedBlock && st.getValue(BedBlock.PART) == BedPart.HEAD) {
                            beds.add(p);
                        }
                    }
                }
            }
        }
        return beds;
    }
}
