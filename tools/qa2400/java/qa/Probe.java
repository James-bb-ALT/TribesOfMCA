package qa;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("tribesqa2400")
@Mod.EventBusSubscriber(modid = "tribesqa2400")
public final class Probe {
    private static boolean checked;
    private static boolean navigationChecked;
    private static long navigationCheckTick;
    private static final List<NavigationCheck> NAVIGATION_CHECKS = new ArrayList<>();
    private static final String[] CULTURES = {"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"};

    private record NavigationCheck(String culture, String mobType, PathfinderMob from, PathfinderMob to,
                                   BlockPos start, BlockPos end, int walkable, int component, int routeNodes) {}

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !Boolean.getBoolean("tribesqa2400.run")) return;
        ServerLevel level = event.getServer().overworld();
        if (!checked) {
            if (level.getGameTime() < 40) return;
            checked = true;
            navigationCheckTick = level.getGameTime() + 3;
            for (String culture : CULTURES) inspect(level, culture);
        } else if (!navigationChecked && level.getGameTime() >= navigationCheckTick) {
            navigationChecked = true;
            for (NavigationCheck check : NAVIGATION_CHECKS) {
                PathNavigation navigation = check.from().getNavigation();
                var path = navigation.createPath(check.end(), 0);
                boolean reachable = path != null && path.canReach();
                int pathNodes = path == null ? -1 : path.getNodeCount();
                System.out.printf("[QA2400] NAVIGATION %s mob=%s walkable=%d component=%d routeNodes=%d spawned=true pathNodes=%d reachable=%s from=%s to=%s%n",
                    check.culture(), check.mobType(), check.walkable(), check.component(), check.routeNodes(), pathNodes, reachable,
                    check.start(), check.end());
                check.from().discard();
                check.to().discard();
                level.setChunkForced(check.start().getX() >> 4, check.start().getZ() >> 4, false);
                level.setChunkForced(check.end().getX() >> 4, check.end().getZ() >> 4, false);
            }
            System.out.println("[QA2400] ALL_CULTURES_SCANNED");
        }
    }

    private static void inspect(ServerLevel level, String culture) {
        int locateRadius = "hausa".equals(culture) ? 32 : 4;
        System.out.println("[QA2400] SEARCH " + culture + " locateRadius=" + locateRadius);
        ResourceKey<net.minecraft.world.level.levelgen.structure.Structure> key = ResourceKey.create(
            Registries.STRUCTURE, new ResourceLocation("tribesofmca", culture + "_village"));
        Holder<net.minecraft.world.level.levelgen.structure.Structure> holder =
            level.registryAccess().registryOrThrow(Registries.STRUCTURE).getHolderOrThrow(key);
        if ("hausa".equals(culture)) {
            int placed = level.getServer().getCommands().performPrefixedCommand(
                level.getServer().createCommandSourceStack(), "place structure tribesofmca:hausa_village 0 80 0");
            StructureStart forced = level.getChunk(0, 0).getAllStarts().get(holder.value());
            System.out.printf("[QA2400] HAUSA_DIRECT_PLACE command=%d start=%s%n", placed,
                forced != null && forced.isValid());
            if (forced != null && forced.isValid()) {
                var forcedBounds = forced.getBoundingBox();
                validateHausaPerimeter(forced, forcedBounds);
                return;
            }
        }
        var nearest=level.getChunkSource().getGenerator().findNearestMapStructure(
            level, HolderSet.direct(holder), new BlockPos(0, 80, 0), locateRadius, false);
        BlockPos found=nearest==null?null:nearest.getFirst();
        if (found == null) {
            System.out.println("[QA2400] NO_START " + culture);
            return;
        }

        ChunkPos startChunk = new ChunkPos(found);
        StructureStart start = level.getChunk(startChunk.x, startChunk.z).getAllStarts().get(holder.value());
        if (start == null || !start.isValid()) {
            System.out.println("[QA2400] INVALID_START " + culture + " at " + found);
            return;
        }

        var box = start.getBoundingBox();
        for (int x = box.minX() >> 4; x <= box.maxX() >> 4; x++) {
            for (int z = box.minZ() >> 4; z <= box.maxZ() >> 4; z++) level.getChunk(x, z);
        }
        AABB searchBox=new AABB(box.minX(),box.minY(),box.minZ(),box.maxX()+1,box.maxY()+1,box.maxZ()+1).inflate(4);
        List<PathfinderMob> residents = new ArrayList<>(level.getEntitiesOfClass(PathfinderMob.class, searchBox,
            entity -> entity.getClass().getSimpleName().toLowerCase(java.util.Locale.ROOT).contains("villager")));
        int pairs = 0, reachable = 0;
        for (int i = 0; i < residents.size(); i++) {
            for (int j = i + 1; j < residents.size(); j++) {
                PathfinderMob from = residents.get(i), to = residents.get(j);
                PathNavigation navigation = from.getNavigation();
                var path = navigation.createPath(to.blockPosition(), 0);
                pairs++;
                if (path != null && path.canReach()) reachable++;
            }
        }

        System.out.printf("[QA2400] START %s pos=%d,%d,%d pieces=%d bounds=%d,%d,%d..%d,%d,%d villagers=%d routes=%d/%d%n",
            culture, found.getX(), found.getY(), found.getZ(), start.getPieces().size(),
            box.minX(), box.minY(), box.minZ(), box.maxX(), box.maxY(), box.maxZ(), residents.size(), reachable, pairs);
        if ("hausa".equals(culture)) validateHausaPerimeter(start, box);
        if (residents.size() < 2) validateVillagePath(level, culture, box);
        for (var piece : start.getPieces()) {
            String type = piece.getClass().getSimpleName();
            if (!type.contains("Pirate")) continue;
            var pieceBox = piece.getBoundingBox();
            int water = 0, samples = 0;
            for (int x = pieceBox.minX(); x <= pieceBox.maxX(); x += 3) {
                for (int z = pieceBox.minZ(); z <= pieceBox.maxZ(); z += 3) {
                    if (level.getFluidState(new BlockPos(x, level.getSeaLevel() - 1, z)).isSource()) water++;
                    samples++;
                }
            }
            if (type.toLowerCase(java.util.Locale.ROOT).contains("ship")
                || (pieceBox.minY() >= level.getSeaLevel() - 4 && pieceBox.minY() <= level.getSeaLevel() + 2)) {
                System.out.printf("[QA2400] PIRATE_PIECE type=%s box=%d,%d,%d..%d,%d,%d water=%d/%d%n",
                    type, pieceBox.minX(), pieceBox.minY(), pieceBox.minZ(), pieceBox.maxX(), pieceBox.maxY(), pieceBox.maxZ(), water, samples);
                if (samples > 0 && water * 2 >= samples) validateVillagePath(level, "pirates_ship", pieceBox);
            }
        }
    }

    private static void validateHausaPerimeter(StructureStart start,
            net.minecraft.world.level.levelgen.structure.BoundingBox villageBounds) {
        int cx = (villageBounds.minX() + villageBounds.maxX()) / 2;
        int cz = (villageBounds.minZ() + villageBounds.maxZ()) / 2;
        int modules = 0;
        int outside = 0;
        for (var piece : start.getPieces()) {
            if (!piece.getClass().getSimpleName().equals("HausaModulePiece")) continue;
            modules++;
            var b = piece.getBoundingBox();
            double max = 0;
            for (int px : new int[]{b.minX(), b.maxX()}) for (int pz : new int[]{b.minZ(), b.maxZ()})
                max = Math.max(max, Math.hypot((px - cx) / 39.0, (pz - cz) / 37.0));
            if (max > 1.0) outside++;
            System.out.printf("[QA2400] HAUSA_MODULE box=%d,%d..%d,%d wallDistance=%.3f inside=%s%n",
                b.minX(), b.minZ(), b.maxX(), b.maxZ(), max, max <= 1.0);
        }
        System.out.printf("[QA2400] HAUSA_PERIMETER modules=%d outside=%d result=%s%n",
            modules, outside, modules > 0 && outside == 0 ? "PASS" : "FAIL");
    }

    private static void validateVillagePath(ServerLevel level, String culture, net.minecraft.world.level.levelgen.structure.BoundingBox box) {
        Map<Long, BlockPos> walkable = new HashMap<>();
        Map<Integer, Integer> heightCounts = new HashMap<>();
        int centerX = (box.minX() + box.maxX()) / 2;
        int centerZ = (box.minZ() + box.maxZ()) / 2;
        int minX = Math.max(box.minX(), centerX - 32);
        int maxX = Math.min(box.maxX(), centerX + 32);
        int minZ = Math.max(box.minZ(), centerZ - 32);
        int maxZ = Math.min(box.maxZ(), centerZ + 32);
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                BlockPos feet = new BlockPos(x, y, z);
                if (y <= box.minY() || y >= box.maxY() || !level.getFluidState(feet).isEmpty()
                    || !level.getBlockState(feet).getCollisionShape(level, feet).isEmpty()
                    || !level.getBlockState(feet.above()).getCollisionShape(level, feet.above()).isEmpty()
                    || !level.getBlockState(feet.below()).isFaceSturdy(level, feet.below(), Direction.UP)) continue;
                walkable.put(gridKey(x, z), feet);
                heightCounts.merge(y, 1, Integer::sum);
            }
        }
        if (walkable.isEmpty()) {
            System.out.printf("[QA2400] NAVIGATION %s walkable=0 reachable=false%n", culture);
            return;
        }

        int preferredY = heightCounts.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow().getKey();
        BlockPos origin = walkable.values().stream().filter(pos -> pos.getY() == preferredY)
            .max((a, b) -> Integer.compare(neighborCount(walkable, a), neighborCount(walkable, b))).orElseThrow();
        Map<Long, Long> parent = new HashMap<>();
        Map<Long, Integer> distance = new HashMap<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        long originKey = gridKey(origin.getX(), origin.getZ());
        parent.put(originKey, originKey);
        distance.put(originKey, 0);
        queue.add(origin);
        while (!queue.isEmpty()) {
            BlockPos current = queue.removeFirst();
            for (Direction direction : List.of(Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST)) {
                int x = current.getX() + direction.getStepX();
                int z = current.getZ() + direction.getStepZ();
                long key = gridKey(x, z);
                BlockPos next = walkable.get(key);
                if (next != null && Math.abs(next.getY() - current.getY()) <= 1 && !parent.containsKey(key)) {
                    parent.put(key, gridKey(current.getX(), current.getZ()));
                    distance.put(key, distance.get(gridKey(current.getX(), current.getZ())) + 1);
                    queue.addLast(next);
                }
            }
        }

        int routeNodes = 0;
        BlockPos destination = origin;
        for (var entry : distance.entrySet()) {
            int candidateDistance = entry.getValue();
            if (candidateDistance > routeNodes && candidateDistance <= 16) {
                destination = walkable.get(entry.getKey());
                routeNodes = candidateDistance;
            }
        }
        boolean spawned = false;
        boolean entitiesCreated = false;
        if (routeNodes >= 8) {
            EntityType<?> mcaVillager = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
            Entity fromEntity = mcaVillager == null ? null : mcaVillager.create(level);
            Entity toEntity = mcaVillager == null ? null : mcaVillager.create(level);
            entitiesCreated = fromEntity instanceof PathfinderMob && toEntity instanceof PathfinderMob;
            if (fromEntity instanceof PathfinderMob from && toEntity instanceof PathfinderMob to) {
                from.moveTo(origin.getX() + .5, origin.getY(), origin.getZ() + .5, 0, 0);
                to.moveTo(destination.getX() + .5, destination.getY(), destination.getZ() + .5, 0, 0);
                level.setChunkForced(origin.getX() >> 4, origin.getZ() >> 4, true);
                level.setChunkForced(destination.getX() >> 4, destination.getZ() >> 4, true);
                boolean fromSpawned = level.addFreshEntity(from);
                boolean toSpawned = level.addFreshEntity(to);
                spawned = fromSpawned && toSpawned;
                if (spawned) {
                    NAVIGATION_CHECKS.add(new NavigationCheck(culture, "mca", from, to, origin, destination,
                        walkable.size(), parent.size(), routeNodes));
                }
            }
            PathfinderMob wolfFrom = EntityType.WOLF.create(level);
            PathfinderMob wolfTo = EntityType.WOLF.create(level);
            if (wolfFrom != null && wolfTo != null) {
                wolfFrom.moveTo(origin.getX() + .5, origin.getY(), origin.getZ() + .5, 0, 0);
                wolfTo.moveTo(destination.getX() + .5, destination.getY(), destination.getZ() + .5, 0, 0);
                boolean wolfFromSpawned = level.addFreshEntity(wolfFrom);
                boolean wolfToSpawned = level.addFreshEntity(wolfTo);
                if (wolfFromSpawned && wolfToSpawned) {
                    NAVIGATION_CHECKS.add(new NavigationCheck(culture, "wolf", wolfFrom, wolfTo, origin, destination,
                        walkable.size(), parent.size(), routeNodes));
                } else {
                    wolfFrom.discard();
                    wolfTo.discard();
                }
            }
        }
        if (!spawned) {
            System.out.printf("[QA2400] NAVIGATION %s walkable=%d component=%d routeNodes=%d groundY=%d entitiesCreated=%s spawned=false%n",
                culture, walkable.size(), parent.size(), routeNodes, preferredY, entitiesCreated);
        }
    }

    private static long gridKey(int x, int z) {
        return ((long) x << 32) | (z & 0xffffffffL);
    }

    private static int neighborCount(Map<Long, BlockPos> walkable, BlockPos pos) {
        int neighbors = 0;
        for (Direction direction : List.of(Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST)) {
            if (walkable.containsKey(gridKey(pos.getX() + direction.getStepX(), pos.getZ() + direction.getStepZ()))) neighbors++;
        }
        return neighbors;
    }
}
