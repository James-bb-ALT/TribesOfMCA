package audit;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.arandu.tribes.RegionalCultures;
import dev.arandu.tribes.politics.RegionalCulturePolicy;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod("tribesworldgenaudit")
@Mod.EventBusSubscriber(modid = "tribesworldgenaudit")
public final class WorldgenAuditProbe {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String[] CULTURES = {"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"};
    private static boolean started = false;
    private static boolean finished = false;
    private static long pendingNavTick = -1L;
    private static final List<PendingNav> PENDING_NAVS = new ArrayList<>();
    private static final List<BlockPos> TEMP_CONTROL_BLOCKS = new ArrayList<>();
    private static JsonObject reportRoot = new JsonObject();
    private static Path outputFile;

    private record PendingNav(
        String settlementId, String routeType, String entityKind,
        PathfinderMob actor, BlockPos from, BlockPos to, long startNs
    ) {}

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        String mode = System.getProperty("tribes.audit.mode", "");
        if (mode.isEmpty()) return;

        MinecraftServer server = event.getServer();
        ServerLevel level = server.overworld();

        if (!started) {
            if (level.getGameTime() < 40) return;
            started = true;
            try {
                runMode(server, level, mode);
            } catch (Exception ex) {
                ex.printStackTrace();
                System.out.println("[AUDIT_PROBE] ERROR " + ex.getMessage());
                finished = true;
            }
            if (PENDING_NAVS.isEmpty() && !finished) {
                writeAndFinish();
            } else if (!PENDING_NAVS.isEmpty()) {
                pendingNavTick = level.getGameTime() + 20;
            }
            return;
        }

        if (!finished && pendingNavTick > 0 && level.getGameTime() >= pendingNavTick) {
            evaluatePendingNavs(level);
            writeAndFinish();
        }
    }

    private static void runMode(MinecraftServer server, ServerLevel level, String mode) throws Exception {
        String outPathStr = System.getProperty("tribes.audit.out", "audit_probe_report.json");
        outputFile = Path.of(outPathStr);
        String cfgStr = System.getProperty("tribes.audit.config", "");
        JsonObject cfg = (cfgStr != null && !cfgStr.isEmpty() && Files.isRegularFile(Path.of(cfgStr)))
            ? JsonParser.parseString(Files.readString(Path.of(cfgStr))).getAsJsonObject()
            : new JsonObject();

        reportRoot = new JsonObject();
        reportRoot.addProperty("mode", mode);
        reportRoot.addProperty("seed", level.getSeed());
        reportRoot.addProperty("worldgenLabel", cfg.has("label") ? cfg.get("label").getAsString() : "unknown");

        JsonArray loadedMods = new JsonArray();
        ModList.get().getMods().forEach(m -> loadedMods.add(m.getModId() + ":" + m.getVersion()));
        reportRoot.add("loadedMods", loadedMods);

        if ("natural_scan".equals(mode)) {
            runNaturalScan(server, level, cfg);
        } else if ("forced_templates".equals(mode)) {
            runForcedTemplates(server, level, cfg);
        } else if ("load_order".equals(mode)) {
            runLoadOrderCheck(server, level, cfg);
        } else if ("persistence".equals(mode)) {
            runPersistenceSnapshot(server, level, cfg);
        }
    }

    private static void runNaturalScan(MinecraftServer server, ServerLevel level, JsonObject cfg) {
        List<int[]> anchors = new ArrayList<>();
        if (cfg.has("anchors")) {
            for (var el : cfg.getAsJsonArray("anchors")) {
                var arr = el.getAsJsonArray();
                anchors.add(new int[]{arr.get(0).getAsInt(), arr.get(1).getAsInt()});
            }
        } else {
            anchors.add(new int[]{0, 0});
            anchors.add(new int[]{5000, 5000});
            anchors.add(new int[]{-5000, 5000});
            anchors.add(new int[]{5000, -5000});
            anchors.add(new int[]{-5000, -5000});
            anchors.add(new int[]{10000, 0});
            anchors.add(new int[]{0, 10000});
        }
        int searchChunkRadius = cfg.has("locateRadius") ? cfg.get("locateRadius").getAsInt() : 3;
        int maxPerCiv = cfg.has("maxPerCulture") ? cfg.get("maxPerCulture").getAsInt() : 2;
        boolean testNav = !cfg.has("skipNav") || !cfg.get("skipNav").getAsBoolean();

        // Macro-region census across 21x21 = 441 regions (1024x1024 each) using surface-aware 5x5 policy
        var chunkGenerator = level.getChunkSource().getGenerator();
        var biomeSource = chunkGenerator.getBiomeSource();
        var randomState = level.getChunkSource().randomState();
        long worldSeed = level.getSeed();
        Map<String, List<int[]>> matchedRegionsByCiv = new LinkedHashMap<>();
        Map<String, Integer> regionCounts = new LinkedHashMap<>();
        Map<String, Integer> climateCounts = new LinkedHashMap<>();
        Map<String, Set<String>> sampleBiomesByCiv = new LinkedHashMap<>();
        for (String c : CULTURES) {
            matchedRegionsByCiv.put(c, new ArrayList<>());
            regionCounts.put(c, 0);
            sampleBiomesByCiv.put(c, new LinkedHashSet<>());
        }
        int totalRegions = 0;
        int caveSurfaceBiomesCount = 0;
        for (int rx = -10; rx <= 10; rx++) {
            for (int rz = -10; rz <= 10; rz++) {
                int cx = rx * RegionalCulturePolicy.REGION_SIZE + RegionalCulturePolicy.REGION_SIZE / 2;
                int cz = rz * RegionalCulturePolicy.REGION_SIZE + RegionalCulturePolicy.REGION_SIZE / 2;
                int surfCenterY = Math.max(level.getMinBuildHeight(),
                    chunkGenerator.getBaseHeight(cx, cz, Heightmap.Types.WORLD_SURFACE_WG, level, randomState));
                Holder<Biome> surfaceBiome = biomeSource.getNoiseBiome(
                    Math.floorDiv(cx, 4), Math.floorDiv(surfCenterY, 4), Math.floorDiv(cz, 4), randomState.sampler());
                if (RegionalCultures.isSubterranean(surfaceBiome)) {
                    caveSurfaceBiomesCount++;
                }
                RegionalCulturePolicy.Climate climate = RegionalCultures.regionClimate(
                    worldSeed, cx, cz, biomeSource, randomState, 16, chunkGenerator, level);
                climateCounts.merge(climate.name(), 1, Integer::sum);
                String selectedFull = RegionalCultures.at(
                    worldSeed, cx, cz, biomeSource, randomState, 16, chunkGenerator, level);
                String shortCiv = selectedFull.contains(":") ? selectedFull.substring(selectedFull.indexOf(':') + 1) : selectedFull;
                regionCounts.merge(shortCiv, 1, Integer::sum);
                if (matchedRegionsByCiv.containsKey(shortCiv)) {
                    matchedRegionsByCiv.get(shortCiv).add(new int[]{cx, cz});
                    if (sampleBiomesByCiv.get(shortCiv).size() < 8) {
                        surfaceBiome.unwrapKey().ifPresent(k -> sampleBiomesByCiv.get(shortCiv).add(k.location().toString()));
                    }
                }
                totalRegions++;
            }
        }
        JsonObject census = new JsonObject();
        census.addProperty("totalRegions", totalRegions);
        census.addProperty("caveSurfaceBiomesCount", caveSurfaceBiomesCount);
        census.add("countsByCulture", GSON.toJsonTree(regionCounts));
        census.add("countsByClimate", GSON.toJsonTree(climateCounts));
        census.add("sampleCenterBiomesByCulture", GSON.toJsonTree(sampleBiomesByCiv));
        reportRoot.add("regionalCultureCensus", census);
        System.out.println("[AUDIT_PROBE] CENSUS=" + GSON.toJson(regionCounts) + " caves=" + caveSurfaceBiomesCount);

        // Explicit Hausa /locate cold + warm benchmark (r=3 and r=16)
        ResourceKey<Structure> hausaKey = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", "hausa_village"));
        Holder<Structure> hausaHolder = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(hausaKey);
        List<int[]> hausaMatched = new ArrayList<>(matchedRegionsByCiv.get("hausa"));
        hausaMatched.sort(Comparator.comparingLong(a -> (long) a[0] * a[0] + (long) a[1] * a[1]));
        int[] hausaProbeAnchor = hausaMatched.isEmpty() ? new int[]{0, 0} : hausaMatched.get(0);
        int[] hausaSecondAnchor = hausaMatched.size() > 1 ? hausaMatched.get(1) : new int[]{hausaProbeAnchor[0] + 1024, hausaProbeAnchor[1] + 1024};
        BlockPos hAnchorPos = new BlockPos(hausaProbeAnchor[0], 80, hausaProbeAnchor[1]);
        BlockPos hR16Pos = new BlockPos(hausaSecondAnchor[0], 80, hausaSecondAnchor[1]);
        long tR3C = System.nanoTime();
        var resR3Cold = chunkGenerator.findNearestMapStructure(level, HolderSet.direct(hausaHolder), hAnchorPos, 3, false);
        double r3ColdMs = (System.nanoTime() - tR3C) / 1_000_000.0;
        long tR3W = System.nanoTime();
        var resR3Warm = chunkGenerator.findNearestMapStructure(level, HolderSet.direct(hausaHolder), hAnchorPos, 3, false);
        double r3WarmMs = (System.nanoTime() - tR3W) / 1_000_000.0;
        long tR16C = System.nanoTime();
        var resR16Cold = chunkGenerator.findNearestMapStructure(level, HolderSet.direct(hausaHolder), hR16Pos, 16, false);
        double r16ColdMs = (System.nanoTime() - tR16C) / 1_000_000.0;
        long tR16W = System.nanoTime();
        var resR16Warm = chunkGenerator.findNearestMapStructure(level, HolderSet.direct(hausaHolder), hR16Pos, 16, false);
        double r16WarmMs = (System.nanoTime() - tR16W) / 1_000_000.0;
        JsonObject hausaBench = new JsonObject();
        hausaBench.addProperty("anchorX", hAnchorPos.getX());
        hausaBench.addProperty("anchorZ", hAnchorPos.getZ());
        hausaBench.addProperty("r3ColdMs", r3ColdMs);
        hausaBench.addProperty("r3WarmMs", r3WarmMs);
        hausaBench.addProperty("r3Found", resR3Cold != null);
        hausaBench.addProperty("r16ColdMs", r16ColdMs);
        hausaBench.addProperty("r16WarmMs", r16WarmMs);
        hausaBench.addProperty("r16Found", resR16Cold != null);
        if (resR16Cold != null) {
            hausaBench.addProperty("r16PosX", resR16Cold.getFirst().getX());
            hausaBench.addProperty("r16PosZ", resR16Cold.getFirst().getZ());
        }
        reportRoot.add("hausaLocateBenchmark", hausaBench);
        System.out.printf("[AUDIT_PROBE] HAUSA_LOCATE r3=%.1f/%.1fms(found=%b) r16=%.1f/%.1fms(found=%b)%n",
            r3ColdMs, r3WarmMs, resR3Cold != null, r16ColdMs, r16WarmMs, resR16Cold != null);
        if (testNav) {
            queueNavControls(level);
        }

        JsonArray settlementsArr = new JsonArray();
        JsonArray searchAttempts = new JsonArray();
        Set<String> seenKeys = new HashSet<>();
        Map<String, Integer> foundPerCiv = new LinkedHashMap<>();

        for (String culture : CULTURES) {
            foundPerCiv.put(culture, 0);
            ResourceKey<Structure> key = ResourceKey.create(Registries.STRUCTURE, new ResourceLocation("tribesofmca", culture + "_village"));
            Holder<Structure> holder = level.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(key);

            List<int[]> matching = new ArrayList<>(matchedRegionsByCiv.get(culture));
            matching.sort(Comparator.comparingLong(a -> (long) a[0] * a[0] + (long) a[1] * a[1]));
            List<int[]> searchAnchors = new ArrayList<>(matching.isEmpty() ? anchors : matching.subList(0, Math.min(8, matching.size())));
            if ("hausa".equals(culture) && resR16Cold != null) {
                searchAnchors.add(0, new int[]{resR16Cold.getFirst().getX(), resR16Cold.getFirst().getZ()});
            }
            double cumulativeLocateMs = 0.0;

            for (int[] anchor : searchAnchors) {
                if (foundPerCiv.get(culture) >= maxPerCiv || cumulativeLocateMs >= 15_000.0) break;
                long t0 = System.nanoTime();
                var nearest = level.getChunkSource().getGenerator().findNearestMapStructure(
                    level, HolderSet.direct(holder), new BlockPos(anchor[0], 80, anchor[1]), searchChunkRadius, false);
                double locateMs = (System.nanoTime() - t0) / 1_000_000.0;
                cumulativeLocateMs += locateMs;
                System.out.printf("[AUDIT_PROBE] LOCATE %s anchor=(%d,%d) matchedRegions=%d found=%b ms=%.1f%n",
                    culture, anchor[0], anchor[1], matching.size(), nearest != null, locateMs);

                JsonObject attempt = new JsonObject();
                attempt.addProperty("culture", culture);
                attempt.addProperty("anchorX", anchor[0]);
                attempt.addProperty("anchorZ", anchor[1]);
                attempt.addProperty("matchedRegionsInCensus", matching.size());
                attempt.addProperty("locateMs", locateMs);
                attempt.addProperty("budgetCapped", cumulativeLocateMs >= 15_000.0);

                if (nearest == null) {
                    attempt.addProperty("found", false);
                    searchAttempts.add(attempt);
                    continue;
                }
                BlockPos found = nearest.getFirst();
                ChunkPos cp = new ChunkPos(found);
                String dedupKey = culture + ":" + cp.x + ":" + cp.z;
                attempt.addProperty("found", true);
                attempt.addProperty("posX", found.getX());
                attempt.addProperty("posZ", found.getZ());
                attempt.addProperty("duplicate", seenKeys.contains(dedupKey));
                searchAttempts.add(attempt);

                if (!seenKeys.add(dedupKey)) continue;

                long genT0 = System.nanoTime();
                StructureStart start = level.getChunk(cp.x, cp.z).getAllStarts().get(holder.value());
                if (start == null || !start.isValid()) continue;

                BoundingBox box = start.getBoundingBox();
                int minCx = (box.minX() >> 4) - 1;
                int maxCx = (box.maxX() >> 4) + 1;
                int minCz = (box.minZ() >> 4) - 1;
                int maxCz = (box.maxZ() >> 4) + 1;
                for (int x = minCx; x <= maxCx; x++) {
                    for (int z = minCz; z <= maxCz; z++) {
                        level.getChunk(x, z);
                    }
                }
                double chunkGenMs = (System.nanoTime() - genT0) / 1_000_000.0;

                String sid = culture + "_seed" + level.getSeed() + "_" + cp.x + "_" + cp.z;
                JsonObject sObj = inspectSettlement(level, server, culture, sid, found, start, chunkGenMs, testNav);
                settlementsArr.add(sObj);
                foundPerCiv.put(culture, foundPerCiv.get(culture) + 1);
                System.out.printf("[AUDIT_PROBE] NATURAL %s sid=%s pos=%d,%d pieces=%d genMs=%.1f%n",
                    culture, sid, found.getX(), found.getZ(), start.getPieces().size(), chunkGenMs);
            }
        }
        reportRoot.add("settlements", settlementsArr);
        reportRoot.add("searchAttempts", searchAttempts);
        reportRoot.add("countsByCulture", GSON.toJsonTree(foundPerCiv));
    }

    private static JsonObject inspectSettlement(
        ServerLevel level, MinecraftServer server, String culture, String sid,
        BlockPos startPos, StructureStart start, double chunkGenMs, boolean testNav
    ) {
        JsonObject sObj = new JsonObject();
        sObj.addProperty("settlementId", sid);
        sObj.addProperty("culture", culture);
        sObj.addProperty("startX", startPos.getX());
        sObj.addProperty("startZ", startPos.getZ());
        sObj.addProperty("chunkGenMs", chunkGenMs);

        BoundingBox box = start.getBoundingBox();
        JsonArray bArr = new JsonArray();
        bArr.add(box.minX()); bArr.add(box.minY()); bArr.add(box.minZ());
        bArr.add(box.maxX()); bArr.add(box.maxY()); bArr.add(box.maxZ());
        sObj.add("boundingBox", bArr);

        int cx = (box.minX() + box.maxX()) / 2;
        int cz = (box.minZ() + box.maxZ()) / 2;
        int surfY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, cx, cz);
        var biomeKey = level.getBiome(new BlockPos(cx, surfY, cz)).unwrapKey()
            .map(k -> k.location().toString()).orElse("unknown");
        sObj.addProperty("centerBiome", biomeKey);
        sObj.addProperty("centerSurfaceY", surfY);

        // Piece inspection via StructurePieceSerializationContext
        StructurePieceSerializationContext serCtx = StructurePieceSerializationContext.fromLevel(level);
        JsonArray piecesArr = new JsonArray();
        List<BlockPos> structureCenters = new ArrayList<>();
        BlockPos plazaPos = null;
        BlockPos gatePos = null;
        BlockPos portPos = null;
        BlockPos workshopPos = null;

        for (StructurePiece piece : start.getPieces()) {
            JsonObject pObj = new JsonObject();
            String cls = piece.getClass().getSimpleName();
            pObj.addProperty("pieceClass", cls);
            CompoundTag tag = piece.createTag(serCtx);
            if (tag.contains("Template")) pObj.addProperty("templateId", tag.getString("Template"));
            if (tag.contains("Rotation")) pObj.addProperty("rotation", tag.getString("Rotation"));
            if (tag.contains("X")) {
                pObj.addProperty("originX", tag.getInt("X"));
                pObj.addProperty("originY", tag.getInt("Y"));
                pObj.addProperty("originZ", tag.getInt("Z"));
            }
            var pbb = piece.getBoundingBox();
            JsonArray pbbArr = new JsonArray();
            pbbArr.add(pbb.minX()); pbbArr.add(pbb.minY()); pbbArr.add(pbb.minZ());
            pbbArr.add(pbb.maxX()); pbbArr.add(pbb.maxY()); pbbArr.add(pbb.maxZ());
            pObj.add("boundingBox", pbbArr);

            if (cls.endsWith("ModulePiece")) {
                int pcx = (pbb.minX() + pbb.maxX()) / 2;
                int pcz = (pbb.minZ() + pbb.maxZ()) / 2;
                int py = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pcx, pcz);
                int floorY = tag.contains("Y") ? tag.getInt("Y") + 2 : py - 1;
                BlockPos centerSurf = new BlockPos(pcx, py, pcz);
                structureCenters.add(centerSurf);
                String tid = tag.getString("Template").toLowerCase(Locale.ROOT);
                if (tid.contains("plaza") || tid.contains("square") || tid.contains("moot")) plazaPos = new BlockPos(pcx + 3, floorY + 1, pcz + 3);
                if (tid.contains("gate")) gatePos = new BlockPos(pcx, floorY + 1, pbb.maxZ() + 1);
                if (tid.contains("shipyard") || tid.contains("harbor") || tid.contains("warehouse")) portPos = new BlockPos(pcx, floorY + 1, pbb.minZ() - 1);
                if (tid.contains("smithy") || tid.contains("workshop") || tid.contains("kitchen") || tid.contains("cook") || tid.contains("workyard")) workshopPos = new BlockPos(pcx, floorY + 1, pbb.maxZ() + 1);
            }
            piecesArr.add(pObj);
        }
        sObj.add("pieces", piecesArr);

        // Scan beds, POIs, compat functional blocks
        List<BlockPos> beds = new ArrayList<>();
        JsonArray compatChecks = new JsonArray();
        int chests = 0, barrels = 0;
        for (int x = box.minX(); x <= box.maxX(); x++) {
            for (int z = box.minZ(); z <= box.maxZ(); z++) {
                for (int y = Math.max(level.getMinBuildHeight(), box.minY() - 2); y <= Math.min(level.getMaxBuildHeight() - 1, box.maxY() + 2); y++) {
                    BlockPos bp = new BlockPos(x, y, z);
                    BlockState st = level.getBlockState(bp);
                    ResourceLocation bk = ForgeRegistries.BLOCKS.getKey(st.getBlock());
                    String bid = bk == null ? "" : bk.toString();
                    if (st.getBlock() instanceof BedBlock && st.getValue(BedBlock.PART) == BedPart.HEAD) {
                        beds.add(bp);
                    } else if (st.is(Blocks.CHEST)) chests++;
                    else if (st.is(Blocks.BARREL)) barrels++;
                    else if (bid.startsWith("waystones:") || bid.startsWith("bountiful:") || bid.startsWith("farmersdelight:") || bid.startsWith("friendsandfoes:")) {
                        JsonObject cc = new JsonObject();
                        cc.addProperty("blockId", bid);
                        cc.addProperty("x", x); cc.addProperty("y", y); cc.addProperty("z", z);
                        BlockEntity be = level.getBlockEntity(bp);
                        cc.addProperty("hasBlockEntity", be != null);
                        if (bid.contains("cooking_pot") || bid.contains("skillet")) {
                            ResourceLocation belowKey = ForgeRegistries.BLOCKS.getKey(level.getBlockState(bp.below()).getBlock());
                            cc.addProperty("blockBelow", belowKey == null ? "" : belowKey.toString());
                        }
                        compatChecks.add(cc);
                    }
                }
            }
        }
        sObj.addProperty("bedCount", beds.size());
        sObj.addProperty("chestCount", chests);
        sObj.addProperty("barrelCount", barrels);
        sObj.add("compatFunctionalBlocks", compatChecks);

        // PoiManager query
        PoiManager poiMgr = level.getPoiManager();
        long poiCount = poiMgr.getCountInRange(t -> true, new BlockPos(cx, surfY, cz), 72, PoiManager.Occupancy.ANY);
        sObj.addProperty("registeredPoiCount", poiCount);

        // Entities scan
        AABB area = new AABB(box.minX() - 8, box.minY() - 4, box.minZ() - 8, box.maxX() + 8, box.maxY() + 12, box.maxZ() + 8);
        List<Entity> ents = level.getEntities((Entity) null, area, e -> true);
        Map<String, Integer> entityCounts = new TreeMap<>();
        int stuckInBlock = 0, inWater = 0;
        Set<UUID> seenUuid = new HashSet<>();
        int dupUuids = 0;
        for (Entity e : ents) {
            ResourceLocation ek = ForgeRegistries.ENTITY_TYPES.getKey(e.getType());
            String ename = ek == null ? "unknown" : ek.toString();
            entityCounts.merge(ename, 1, Integer::sum);
            if (!seenUuid.add(e.getUUID())) dupUuids++;
            if (e.isInWater()) inWater++;
            if (level.getBlockState(e.blockPosition()).isSuffocating(level, e.blockPosition())) stuckInBlock++;
        }
        sObj.add("entityCounts", GSON.toJsonTree(entityCounts));
        sObj.addProperty("entitiesStuckInBlock", stuckInBlock);
        sObj.addProperty("entitiesInWater", inWater);
        sObj.addProperty("duplicateEntityUuids", dupUuids);

        // Spawn/mob protection check (interior, exterior, cave)
        JsonObject protObj = new JsonObject();
        BlockPos insideSurf = new BlockPos(cx, surfY, cz);
        BlockPos outsideSurf = new BlockPos(box.maxX() + 24, level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, box.maxX() + 24, cz), cz);
        BlockPos insideCave = new BlockPos(cx, Math.max(level.getMinBuildHeight() + 8, surfY - 22), cz);
        protObj.addProperty("insideSurfaceBlocked", dev.arandu.tribes.WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.NATURAL, insideSurf));
        protObj.addProperty("outsideSurfaceBlocked", dev.arandu.tribes.WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.NATURAL, outsideSurf));
        protObj.addProperty("insideDeepCaveBlocked", dev.arandu.tribes.WalledVillageProtection.shouldBlockSpawnForLiving(level, MobSpawnType.NATURAL, insideCave));
        sObj.add("spawnProtectionChecks", protObj);

        // Living Settlements registration check (if discovered)
        var livingData = dev.arandu.tribes.living.SettlementWorldSavedData.get(level);
        var livingRec = livingData.findByPosition(level.dimension().location().toString(), new BlockPos(cx, surfY, cz));
        sObj.addProperty("livingSettlementRegistered", livingRec != null);
        if (livingRec != null) {
            sObj.addProperty("livingRegisteredStructures", livingRec.structures.all().size());
            sObj.addProperty("livingResidentialCap", livingRec.residentialCapacity());
        }

        // Real entity pathfinding checks (MCA villager + Horse)
        if (testNav) {
            BlockPos hubTarget = plazaPos != null ? plazaPos : new BlockPos(cx, surfY, cz);
            BlockPos hub = findNearestWalkableNearY(level, hubTarget, 5);
            if (hub == null) hub = hubTarget;
            if (!beds.isEmpty()) {
                BlockPos bedWalk = findNearestWalkableNearY(level, beds.get(0), 4);
                if (bedWalk != null) queueNav(level, sid, "bed_to_plaza", "mca:male_villager", bedWalk, hub);
            }
            if (workshopPos != null) {
                BlockPos wsWalk = findNearestWalkableNearY(level, workshopPos, 5);
                if (wsWalk != null) queueNav(level, sid, "plaza_to_workshop", "mca:male_villager", hub, wsWalk);
            }
            if (gatePos != null) {
                BlockPos gWalk = findNearestWalkableNearY(level, gatePos, 5);
                if (gWalk != null) {
                    queueNav(level, sid, "plaza_to_gate", "mca:male_villager", hub, gWalk);
                    queueNav(level, sid, "horse_plaza_to_gate", "minecraft:horse", hub, gWalk);
                }
            }
            if (portPos != null) {
                BlockPos pWalk = findNearestWalkableNearY(level, portPos, 5);
                if (pWalk != null) queueNav(level, sid, "plaza_to_port", "mca:male_villager", hub, pWalk);
            }
        }
        return sObj;
    }

    private static BlockPos findNearestWalkableNearY(ServerLevel level, BlockPos target, int horizRadius) {
        int[] dyOrder = {0, 1, -1, 2, -2, 3, -3};
        for (int r = 0; r <= horizRadius; r++) {
            for (int dx = -r; dx <= r; dx++) {
                for (int dz = -r; dz <= r; dz++) {
                    if (Math.abs(dx) != r && Math.abs(dz) != r) continue;
                    int x = target.getX() + dx;
                    int z = target.getZ() + dz;
                    for (int dy : dyOrder) {
                        int y = target.getY() + dy;
                        if (y < level.getMinBuildHeight() + 2 || y >= level.getMaxBuildHeight() - 2) continue;
                        BlockPos p = new BlockPos(x, y, z);
                        if (level.getFluidState(p).isEmpty()
                            && level.getBlockState(p).getCollisionShape(level, p).isEmpty()
                            && level.getBlockState(p.above()).getCollisionShape(level, p.above()).isEmpty()
                            && level.getBlockState(p.below()).isFaceSturdy(level, p.below(), Direction.UP)) {
                            return p;
                        }
                    }
                }
            }
        }
        return null;
    }

    private static void queueNavControls(ServerLevel level) {
        int baseX = 128;
        int baseY = Math.min(level.getMaxBuildHeight() - 12, 220);
        int baseZ = 128;
        for (int cx = (baseX >> 4) - 1; cx <= ((baseX + 28) >> 4) + 1; cx++) {
            for (int cz = (baseZ >> 4) - 1; cz <= ((baseZ + 6) >> 4) + 1; cz++) {
                level.setChunkForced(cx, cz, true);
                level.getChunk(cx, cz);
            }
        }
        // Positive control: clear 12x1x3 stone walkway with air headspace
        for (int dx = 0; dx < 12; dx++) {
            for (int dz = 0; dz < 3; dz++) {
                BlockPos floor = new BlockPos(baseX + dx, baseY, baseZ + dz);
                level.setBlock(floor, Blocks.STONE.defaultBlockState(), 3);
                TEMP_CONTROL_BLOCKS.add(floor);
                for (int dy = 1; dy <= 3; dy++) {
                    BlockPos airPos = new BlockPos(baseX + dx, baseY + dy, baseZ + dz);
                    level.setBlock(airPos, Blocks.AIR.defaultBlockState(), 3);
                    TEMP_CONTROL_BLOCKS.add(airPos);
                }
            }
        }
        // Negative control: completely sealed 3x4x3 stone box around (baseX+20, baseY+1, baseZ+1)
        for (int dx = 18; dx <= 22; dx++) {
            for (int dz = 0; dz <= 2; dz++) {
                for (int dy = 0; dy <= 4; dy++) {
                    BlockPos p = new BlockPos(baseX + dx, baseY + dy, baseZ + dz);
                    boolean isCenterCell = (dx == 20 && dz == 1 && (dy == 1 || dy == 2));
                    level.setBlock(p, isCenterCell ? Blocks.AIR.defaultBlockState() : Blocks.STONE.defaultBlockState(), 3);
                    TEMP_CONTROL_BLOCKS.add(p);
                }
            }
        }
        queueNav(level, "__CONTROL__", "CONTROL_POS_FLAT_VILLAGER", "mca:male_villager",
            new BlockPos(baseX + 1, baseY + 1, baseZ + 1), new BlockPos(baseX + 10, baseY + 1, baseZ + 1));
        queueNav(level, "__CONTROL__", "CONTROL_POS_FLAT_HORSE", "minecraft:horse",
            new BlockPos(baseX + 1, baseY + 1, baseZ + 1), new BlockPos(baseX + 10, baseY + 1, baseZ + 1));
        queueNav(level, "__CONTROL__", "CONTROL_NEG_SEALED_VILLAGER", "mca:male_villager",
            new BlockPos(baseX + 20, baseY + 1, baseZ + 1), new BlockPos(baseX + 26, baseY + 1, baseZ + 1));
    }

    private static void queueNav(ServerLevel level, String sid, String routeType, String entityTypeId, BlockPos from, BlockPos to) {
        EntityType<?> et = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation(entityTypeId));
        if (et == null) return;
        int minCx = (Math.min(from.getX(), to.getX()) >> 4) - 1;
        int maxCx = (Math.max(from.getX(), to.getX()) >> 4) + 1;
        int minCz = (Math.min(from.getZ(), to.getZ()) >> 4) - 1;
        int maxCz = (Math.max(from.getZ(), to.getZ()) >> 4) + 1;
        for (int cx = minCx; cx <= maxCx; cx++) {
            for (int cz = minCz; cz <= maxCz; cz++) {
                level.setChunkForced(cx, cz, true);
                level.getChunk(cx, cz);
            }
        }
        Entity e = et.create(level);
        if (!(e instanceof PathfinderMob mob)) return;
        mob.moveTo(from.getX() + 0.5, from.getY(), from.getZ() + 0.5, 0f, 0f);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(from), MobSpawnType.COMMAND, null, null);
        var followAttr = mob.getAttribute(Attributes.FOLLOW_RANGE);
        if (followAttr != null) {
            followAttr.setBaseValue(96.0);
        }
        if (mob.getNavigation() instanceof GroundPathNavigation gpn) {
            gpn.setCanOpenDoors(true);
            gpn.setCanPassDoors(true);
        }
        mob.getNavigation().setCanFloat(true);
        if (level.addFreshEntity(mob)) {
            mob.getNavigation().moveTo(to.getX() + 0.5, to.getY(), to.getZ() + 0.5, 1.0);
            PENDING_NAVS.add(new PendingNav(sid, routeType, entityTypeId, mob, from, to, System.nanoTime()));
        } else {
            mob.discard();
        }
    }

    private static void evaluatePendingNavs(ServerLevel level) {
        JsonArray navResults = new JsonArray();
        JsonArray controlResults = new JsonArray();
        for (PendingNav nav : PENDING_NAVS) {
            PathNavigation pathNav = nav.actor().getNavigation();
            long t0 = System.nanoTime();
            var path = pathNav.createPath(nav.to(), 0);
            double navMs = (System.nanoTime() - t0) / 1_000_000.0;
            boolean reachable = path != null && path.canReach();
            int nodes = path == null ? -1 : path.getNodeCount();
            double movedBlocks = Math.sqrt(nav.from().distSqr(nav.actor().blockPosition()));
            String endNodeStr = (path != null && path.getEndNode() != null)
                ? (path.getEndNode().x + "," + path.getEndNode().y + "," + path.getEndNode().z)
                : "none";
            float distToTarget = path != null ? path.getDistToTarget() : -1.0f;

            JsonObject row = new JsonObject();
            row.addProperty("settlementId", nav.settlementId());
            row.addProperty("routeType", nav.routeType());
            row.addProperty("entityKind", nav.entityKind());
            row.addProperty("from", nav.from().toShortString());
            row.addProperty("to", nav.to().toShortString());
            row.addProperty("reachable", reachable);
            row.addProperty("pathNodes", nodes);
            row.addProperty("endNode", endNodeStr);
            row.addProperty("distToTarget", distToTarget);
            row.addProperty("movedBlocks", movedBlocks);
            row.addProperty("navComputeMs", navMs);
            if ("__CONTROL__".equals(nav.settlementId())) {
                controlResults.add(row);
            } else {
                navResults.add(row);
            }

            nav.actor().discard();
            int minCx = (Math.min(nav.from().getX(), nav.to().getX()) >> 4) - 1;
            int maxCx = (Math.max(nav.from().getX(), nav.to().getX()) >> 4) + 1;
            int minCz = (Math.min(nav.from().getZ(), nav.to().getZ()) >> 4) - 1;
            int maxCz = (Math.max(nav.from().getZ(), nav.to().getZ()) >> 4) + 1;
            for (int cx = minCx; cx <= maxCx; cx++) {
                for (int cz = minCz; cz <= maxCz; cz++) {
                    level.setChunkForced(cx, cz, false);
                }
            }
        }
        for (BlockPos bp : TEMP_CONTROL_BLOCKS) {
            level.setBlock(bp, Blocks.AIR.defaultBlockState(), 3);
        }
        TEMP_CONTROL_BLOCKS.clear();
        reportRoot.add("navigationControls", controlResults);
        reportRoot.add("navigationResults", navResults);
    }

    private static void runForcedTemplates(MinecraftServer server, ServerLevel level, JsonObject cfg) {
        JsonArray placed = new JsonArray();
        if (cfg.has("templates")) {
            for (var el : cfg.getAsJsonArray("templates")) {
                var obj = el.getAsJsonObject();
                String tid = obj.get("templateId").getAsString();
                int x = obj.get("x").getAsInt();
                int y = obj.get("y").getAsInt();
                int z = obj.get("z").getAsInt();
                for (int dx = -1; dx <= 2; dx++) {
                    for (int dz = -1; dz <= 2; dz++) {
                        level.getChunk((x >> 4) + dx, (z >> 4) + dz);
                    }
                }
                String cmd = String.format("place template %s %d %d %d", tid, x, y, z);
                int rc = server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), cmd);
                JsonObject res = new JsonObject();
                res.addProperty("templateId", tid);
                res.addProperty("x", x); res.addProperty("y", y); res.addProperty("z", z);
                res.addProperty("commandResult", rc);
                placed.add(res);
            }
        }
        reportRoot.add("forcedPlacements", placed);
    }

    private static void runLoadOrderCheck(MinecraftServer server, ServerLevel level, JsonObject cfg) throws Exception {
        if (cfg.has("regions")) {
            int loaded = 0;
            for (var el : cfg.getAsJsonArray("regions")) {
                var arr = el.getAsJsonArray();
                int rMinCx = arr.get(0).getAsInt();
                int rMaxCx = arr.get(1).getAsInt();
                int rMinCz = arr.get(2).getAsInt();
                int rMaxCz = arr.get(3).getAsInt();
                for (int cx = rMinCx; cx <= rMaxCx; cx++) {
                    for (int cz = rMinCz; cz <= rMaxCz; cz++) {
                        level.getChunk(cx, cz);
                        loaded++;
                    }
                }
            }
            reportRoot.addProperty("controlChunksLoaded", loaded);
            if (cfg.has("skipDigest") && cfg.get("skipDigest").getAsBoolean()) {
                return;
            }
        }
        int minCx = cfg.has("minCx") ? cfg.get("minCx").getAsInt() : -4;
        int maxCx = cfg.has("maxCx") ? cfg.get("maxCx").getAsInt() : 4;
        int minCz = cfg.has("minCz") ? cfg.get("minCz").getAsInt() : -4;
        int maxCz = cfg.has("maxCz") ? cfg.get("maxCz").getAsInt() : 4;
        boolean eastWestFirst = cfg.has("eastWestFirst") && cfg.get("eastWestFirst").getAsBoolean();
        if (eastWestFirst) {
            for (int cx = maxCx; cx >= minCx; cx--) for (int cz = maxCz; cz >= minCz; cz--) level.getChunk(cx, cz);
        } else {
            for (int cz = minCz; cz <= maxCz; cz++) for (int cx = minCx; cx <= maxCx; cx++) level.getChunk(cx, cz);
        }
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        MessageDigest structMd = MessageDigest.getInstance("SHA-256");
        StringBuilder dump = cfg.has("dumpBlocksFile") ? new StringBuilder() : null;
        for (int cx = minCx; cx <= maxCx; cx++) {
            for (int cz = minCz; cz <= maxCz; cz++) {
                for (int lx = 0; lx < 16; lx += 2) {
                    for (int lz = 0; lz < 16; lz += 2) {
                        int wx = (cx << 4) + lx, wz = (cz << 4) + lz;
                        for (int y = 50; y <= 110; y += 2) {
                            BlockState st = level.getBlockState(new BlockPos(wx, y, wz));
                            ResourceLocation k = ForgeRegistries.BLOCKS.getKey(st.getBlock());
                            String entry = wx + "," + y + "," + wz + "=" + k + ";";
                            md.update(entry.getBytes(StandardCharsets.UTF_8));
                            if (dump != null) dump.append(entry).append('\n');
                            if (!st.isAir() && st.getFluidState().isEmpty()
                                && !st.is(BlockTags.LEAVES) && !st.is(BlockTags.REPLACEABLE)
                                && !st.is(Blocks.SAND) && !st.is(Blocks.GRAVEL)) {
                                structMd.update(entry.getBytes(StandardCharsets.UTF_8));
                            }
                        }
                    }
                }
            }
        }
        if (dump != null) {
            Files.writeString(Path.of(cfg.get("dumpBlocksFile").getAsString()), dump.toString(), StandardCharsets.UTF_8);
        }
        StringBuilder hex = new StringBuilder();
        for (byte b : md.digest()) hex.append(String.format("%02x", b));
        StringBuilder structHex = new StringBuilder();
        for (byte b : structMd.digest()) structHex.append(String.format("%02x", b));
        reportRoot.addProperty("chunkRegionDigestSha256", hex.toString());
        reportRoot.addProperty("structureBlocksDigestSha256", structHex.toString());
        reportRoot.addProperty("eastWestFirst", eastWestFirst);
    }

    private static void runPersistenceSnapshot(MinecraftServer server, ServerLevel level, JsonObject cfg) {
        int cx = cfg.has("x") ? cfg.get("x").getAsInt() : 0;
        int cz = cfg.has("z") ? cfg.get("z").getAsInt() : 0;
        for (int dx = -4; dx <= 4; dx++) for (int dz = -4; dz <= 4; dz++) level.getChunk((cx >> 4) + dx, (cz >> 4) + dz);
        AABB box = new AABB(cx - 64, 30, cz - 64, cx + 64, 160, cz + 64);
        long entities = level.getEntities((Entity) null, box, e -> true).size();
        long pois = level.getPoiManager().getCountInRange(t -> true, new BlockPos(cx, 70, cz), 72, PoiManager.Occupancy.ANY);
        reportRoot.addProperty("entitiesCount", entities);
        reportRoot.addProperty("poisCount", pois);
    }

    private static void writeAndFinish() {
        finished = true;
        try {
            if (outputFile.getParent() != null) Files.createDirectories(outputFile.getParent());
            Files.writeString(outputFile, GSON.toJson(reportRoot), StandardCharsets.UTF_8);
            System.out.println("[AUDIT_PROBE] REPORT_WRITTEN=" + outputFile.toAbsolutePath());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        System.out.println("[AUDIT_PROBE] DONE");
    }

    private static RegionalCulturePolicy.Climate classifyClimate(Holder<Biome> b) {
        if (b.is(BiomeTags.IS_OCEAN) || b.is(BiomeTags.IS_BEACH) || hasBiomeTag(b, "tribesofmca:climate_pirates") || hasBiomeTag(b, "forge:is_water")) {
            return RegionalCulturePolicy.Climate.COAST;
        }
        if (hasBiomeTag(b, "tribesofmca:climate_nordic") || b.value().getBaseTemperature() < .3F || b.is(BiomeTags.IS_TAIGA)
            || hasBiomeTag(b, "forge:is_cold/overworld") || hasBiomeTag(b, "forge:is_snowy") || hasBiomeTag(b, "forge:is_coniferous")) {
            return RegionalCulturePolicy.Climate.COLD;
        }
        if (hasBiomeTag(b, "tribesofmca:climate_maya") || hasBiomeTag(b, "tribesofmca:climate_guarani") || b.is(BiomeTags.IS_JUNGLE)
            || hasBiomeTag(b, "forge:is_swamp") || (hasBiomeTag(b, "forge:is_hot/overworld") && hasBiomeTag(b, "forge:is_wet/overworld"))) {
            return RegionalCulturePolicy.Climate.TROPICAL;
        }
        if (hasBiomeTag(b, "tribesofmca:climate_hausa") || b.value().getBaseTemperature() > 1.0F || b.is(BiomeTags.IS_SAVANNA)
            || hasBiomeTag(b, "forge:is_dry/overworld") || hasBiomeTag(b, "forge:is_desert") || hasBiomeTag(b, "forge:is_savanna")) {
            return RegionalCulturePolicy.Climate.DRY;
        }
        if (hasBiomeTag(b, "tribesofmca:climate_haudenosaunee") || b.is(BiomeTags.IS_FOREST) || hasBiomeTag(b, "forge:is_lush")) {
            return RegionalCulturePolicy.Climate.FOREST;
        }
        return RegionalCulturePolicy.Climate.TEMPERATE;
    }

    private static boolean hasBiomeTag(Holder<Biome> b, String id) {
        return b.is(TagKey.create(Registries.BIOME, new ResourceLocation(id)));
    }
}
