package dev.arandu.tribes;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Replaces vanilla/marker blocks inside {@code catalog_*} cultural structures with real,
 * version-verified functional blocks and entities from optional integration mods
 * (Waystones, Bountiful, Vampirism, Friends &amp; Foes, Farmer's/Chef's Delight, Croptopia).
 */
final class CatalogIntegrationPostProcessor {
    private CatalogIntegrationPostProcessor() {}

    static boolean isCatalogTemplate(ResourceLocation id) {
        return id != null && (id.getPath().contains("catalog_") || !"tribesofmca".equals(id.getNamespace()));
    }

    static String cultureOf(ResourceLocation id) {
        if (id == null) return "nordic";
        String p = id.getPath();
        for (String c : new String[]{"guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"}) {
            if (p.contains("/" + c + "/")) return c;
        }
        return "nordic";
    }

    static void apply(ResourceLocation templateId, WorldGenLevel level, BoundingBox occupied,
                      int floorY, BoundingBox clip, RandomSource random) {
        if (!isCatalogTemplate(templateId)) return;
        String path = templateId.getPath();
        String culture = cultureOf(templateId);

        int minX = Math.max(occupied.minX(), clip.minX());
        int maxX = Math.min(occupied.maxX(), clip.maxX());
        int minY = Math.max(occupied.minY(), clip.minY());
        int maxY = Math.min(occupied.maxY(), clip.maxY());
        int minZ = Math.max(occupied.minZ(), clip.minZ());
        int maxZ = Math.min(occupied.maxZ(), clip.maxZ());

        if (path.endsWith("catalog_waystone_monument")) {
            applyWaystone(culture, level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_bounty_post")) {
            applyBountyPost(level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_hunter_residence")) {
            applyHunterResidence(level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_territorial_monument")) {
            applyTerritorialMonument(level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_cleansing_sanctuary")) {
            applyCleansingSanctuary(level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_copper_golem_workshop")) {
            applyCopperWorkshop(level, floorY, minX, maxX, minY, maxY, minZ, maxZ, random);
        } else if (path.endsWith("catalog_apiary")) {
            applyApiary(culture, level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_cook_house") || path.endsWith("catalog_chef_house")) {
            applyKitchen(path.endsWith("catalog_chef_house"), level, minX, maxX, minY, maxY, minZ, maxZ);
        } else if (path.endsWith("catalog_plantation")) {
            applyPlantation(culture, level, minX, maxX, minY, maxY, minZ, maxZ, random);
        } else if (path.endsWith("catalog_orchard")) {
            applyOrchard(culture, level, minX, maxX, minY, maxY, minZ, maxZ, random);
        }
    }

    private static void applyWaystone(String culture, WorldGenLevel level,
                                      int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("waystones")) return;
        String blockName = switch (culture) {
            case "hausa" -> "sandy_waystone";
            case "guarani", "maya" -> "mossy_waystone";
            default -> "waystone";
        };
        Block ws = block("waystones", blockName);
        if (ws == null) ws = block("waystones", "waystone");
        if (ws == null) return;

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y < maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    if (level.getBlockState(p).is(Blocks.CHISELED_STONE_BRICKS)
                        && level.getBlockState(p.above()).is(Blocks.CHISELED_STONE_BRICKS)) {
                        BlockState lower = ws.defaultBlockState();
                        BlockState upper = ws.defaultBlockState();
                        if (lower.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
                            lower = lower.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.LOWER);
                            upper = upper.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER);
                        }
                        level.setBlock(p, lower, 2);
                        level.setBlock(p.above(), upper, 2);
                        return;
                    }
                }
            }
        }
    }

    private static void applyBountyPost(WorldGenLevel level, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("bountiful")) return;
        Block board = block("bountiful", "bountyboard");
        if (board == null) return;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.LECTERN)) {
                        Direction f = cur.hasProperty(HorizontalDirectionalBlock.FACING)
                            ? cur.getValue(HorizontalDirectionalBlock.FACING) : Direction.NORTH;
                        level.setBlock(p, withFacing(board.defaultBlockState(), f), 2);
                        return;
                    }
                }
            }
        }
    }

    private static void applyHunterResidence(WorldGenLevel level, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("vampirism")) return;
        Block hunterTable = block("vampirism", "hunter_table");
        Block medChair = block("vampirism", "med_chair");
        Block garlic = block("vampirism", "garlic");

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.SMITHING_TABLE) && hunterTable != null) {
                        level.setBlock(p, hunterTable.defaultBlockState(), 2);
                    } else if (cur.is(Blocks.CAULDRON) && medChair != null) {
                        level.setBlock(p, medChair.defaultBlockState(), 2);
                    } else if (cur.is(Blocks.CARROTS) && garlic != null) {
                        level.setBlock(p, garlic.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void applyTerritorialMonument(WorldGenLevel level, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("vampirism")) return;
        Block totemBase = block("vampirism", "totem_base");
        Block totemTop = block("vampirism", "totem_top_vampirism_hunter_crafted");
        if (totemTop == null) totemTop = block("vampirism", "totem_top_vampirism_hunter");
        if (totemBase == null || totemTop == null) return;

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y < maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    if (level.getBlockState(p).is(Blocks.POLISHED_ANDESITE)
                        && level.getBlockState(p.above()).is(Blocks.CHISELED_STONE_BRICKS)) {
                        level.setBlock(p, totemBase.defaultBlockState(), 2);
                        level.setBlock(p.above(), totemTop.defaultBlockState(), 2);
                        return;
                    }
                }
            }
        }
    }

    private static void applyCleansingSanctuary(WorldGenLevel level, int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("vampirism")) return;
        Block altar = block("vampirism", "altar_cleansing");
        Block candle = block("vampirism", "candle_stick_orange");
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.ENCHANTING_TABLE) && altar != null) {
                        level.setBlock(p, altar.defaultBlockState(), 2);
                    } else if (cur.is(Blocks.CANDLE) && candle != null) {
                        level.setBlock(p, candle.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void applyCopperWorkshop(WorldGenLevel level, int floorY,
                                            int minX, int maxX, int minY, int maxY, int minZ, int maxZ,
                                            RandomSource random) {
        if (!ModList.get().isLoaded("friendsandfoes")) return;
        Block copperBtn = block("friendsandfoes", "oxidized_copper_button");
        if (copperBtn == null) copperBtn = block("friendsandfoes", "copper_button");

        int placedButtons = 0;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    if (level.getBlockState(p).is(Blocks.OXIDIZED_COPPER) && copperBtn != null && placedButtons < 4) {
                        for (Direction d : Direction.Plane.HORIZONTAL) {
                            BlockPos adj = p.relative(d);
                            if (level.isEmptyBlock(adj)) {
                                BlockState btn = copperBtn.defaultBlockState();
                                if (btn.hasProperty(BlockStateProperties.ATTACH_FACE)) {
                                    btn = btn.setValue(BlockStateProperties.ATTACH_FACE, AttachFace.WALL);
                                }
                                btn = withFacing(btn, d);
                                if (btn.canSurvive(level, adj)) {
                                    level.setBlock(adj, btn, 2);
                                    placedButtons++;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }

        // Spawn 1..2 oxidized Copper Golems inside the workshop corridor only if none exist yet
        EntityType<?> golemType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("friendsandfoes", "copper_golem"));
        if (golemType != null) {
            var box = new net.minecraft.world.phys.AABB(minX - 2, minY - 2, minZ - 2, maxX + 3, maxY + 4, maxZ + 3);
            boolean alreadyHasGolem = !level.getEntitiesOfClass(Mob.class, box,
                m -> m.isAlive() && "friendsandfoes:copper_golem".equals(String.valueOf(ForgeRegistries.ENTITY_TYPES.getKey(m.getType())))).isEmpty();
            if (alreadyHasGolem) return;
            int cx = (minX + maxX) / 2;
            int cz = (minZ + maxZ) / 2;
            for (int i = 0; i < 2; i++) {
                BlockPos spot = new BlockPos(cx + (i == 0 ? -1 : 1), floorY + 1, cz);
                if (!level.isEmptyBlock(spot)) continue;
                Entity g = golemType.create(level.getLevel());
                if (g instanceof Mob mob) {
                    mob.moveTo(spot.getX() + 0.5, spot.getY(), spot.getZ() + 0.5, random.nextFloat() * 360f, 0f);
                    mob.finalizeSpawn(SafeStructurePlace.wrap(level, spot), level.getCurrentDifficultyAt(spot), MobSpawnType.STRUCTURE, null, null);
                    mob.getPersistentData().putBoolean("tribes_workshop_golem", true);
                    level.addFreshEntity(mob);
                }
            }
        }
    }

    private static void applyApiary(String culture, WorldGenLevel level,
                                    int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("friendsandfoes")) return;
        String wood = switch (culture) {
            case "guarani" -> "bamboo_beehive";
            case "haudenosaunee" -> "birch_beehive";
            case "hausa" -> "acacia_beehive";
            case "maya" -> "jungle_beehive";
            case "nordic" -> "spruce_beehive";
            default -> "dark_oak_beehive";
        };
        Block hive = block("friendsandfoes", wood);
        if (hive == null) return;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.BEEHIVE)) {
                        Direction f = cur.hasProperty(HorizontalDirectionalBlock.FACING)
                            ? cur.getValue(HorizontalDirectionalBlock.FACING) : Direction.SOUTH;
                        level.setBlock(p, withFacing(hive.defaultBlockState(), f), 2);
                    }
                }
            }
        }
    }

    private static void applyKitchen(boolean isChefHouse, WorldGenLevel level,
                                     int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        if (!ModList.get().isLoaded("farmersdelight")) return;
        Block stove = block("farmersdelight", "stove");
        Block skillet = block("farmersdelight", "skillet");
        Block pot = block("farmersdelight", "cooking_pot");
        Block board = block("farmersdelight", "cutting_board");

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.SMOKER) && stove != null) {
                        Direction f = cur.hasProperty(HorizontalDirectionalBlock.FACING)
                            ? cur.getValue(HorizontalDirectionalBlock.FACING) : Direction.SOUTH;
                        level.setBlock(p, withFacing(stove.defaultBlockState(), f), 2);
                    } else if (cur.is(Blocks.CAULDRON)) {
                        Block target = isChefHouse ? pot : skillet;
                        if (target != null) level.setBlock(p, target.defaultBlockState(), 2);
                    } else if (cur.is(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE) && skillet != null) {
                        level.setBlock(p, skillet.defaultBlockState(), 2);
                    } else if (cur.is(Blocks.OAK_PRESSURE_PLATE) || cur.is(Blocks.SPRUCE_PRESSURE_PLATE)
                        || cur.is(Blocks.JUNGLE_PRESSURE_PLATE) || cur.is(Blocks.DARK_OAK_PRESSURE_PLATE)
                        || cur.is(Blocks.ACACIA_PRESSURE_PLATE)) {
                        if (board != null) level.setBlock(p, board.defaultBlockState(), 2);
                    }
                }
            }
        }
    }

    private static void applyPlantation(String culture, WorldGenLevel level,
                                        int minX, int maxX, int minY, int maxY, int minZ, int maxZ,
                                        RandomSource random) {
        if (!ModList.get().isLoaded("croptopia")) return;
        List<String> cropIds = switch (culture) {
            case "guarani" -> List.of("corn_crop", "blackbean_crop", "sweetpotato_crop", "pineapple_crop");
            case "haudenosaunee" -> List.of("corn_crop", "blackbean_crop", "squash_crop");
            case "hausa" -> List.of("okra_crop", "onion_crop", "tomato_crop");
            case "maya" -> List.of("corn_crop", "chile_pepper_crop", "blackbean_crop");
            case "nordic" -> List.of("barley_crop", "oat_crop", "cabbage_crop", "turnip_crop");
            default -> List.of("chile_pepper_crop", "tomato_crop", "pineapple_crop");
        };
        List<Block> resolved = cropIds.stream()
            .map(id -> block("croptopia", id))
            .filter(b -> b != null && b != Blocks.AIR)
            .toList();
        if (resolved.isEmpty()) return;

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.WHEAT) || cur.is(Blocks.CARROTS) || cur.is(Blocks.POTATOES)
                        || cur.is(Blocks.BEETROOTS) || cur.is(Blocks.MELON_STEM)) {
                        Block crop = resolved.get(Math.abs(x + z) % resolved.size());
                        if (crop.defaultBlockState().canSurvive(level, p)) {
                            level.setBlock(p, crop.defaultBlockState(), 2);
                        }
                    }
                }
            }
        }
    }

    private static void applyOrchard(String culture, WorldGenLevel level,
                                     int minX, int maxX, int minY, int maxY, int minZ, int maxZ,
                                     RandomSource random) {
        if (!ModList.get().isLoaded("croptopia")) return;
        List<String> saplingIds = switch (culture) {
            case "guarani", "maya" -> List.of("mango_sapling", "avocado_sapling", "banana_sapling", "coconut_sapling");
            case "haudenosaunee", "nordic" -> List.of("apple_sapling", "pear_sapling", "plum_sapling", "cherry_sapling");
            case "hausa" -> List.of("fig_sapling", "date_sapling", "orange_sapling", "lemon_sapling");
            default -> List.of("orange_sapling", "lemon_sapling", "lime_sapling", "mango_sapling");
        };
        List<Block> resolved = saplingIds.stream()
            .map(id -> block("croptopia", id))
            .filter(b -> b != null && b != Blocks.AIR)
            .toList();
        if (resolved.isEmpty()) return;

        int idx = 0;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState cur = level.getBlockState(p);
                    if (cur.is(Blocks.OAK_SAPLING) || cur.is(Blocks.BIRCH_SAPLING) || cur.is(Blocks.SPRUCE_SAPLING)
                        || cur.is(Blocks.JUNGLE_SAPLING) || cur.is(Blocks.ACACIA_SAPLING)) {
                        Block sap = resolved.get(idx++ % resolved.size());
                        if (sap.defaultBlockState().canSurvive(level, p)) {
                            level.setBlock(p, sap.defaultBlockState(), 2);
                        }
                    }
                }
            }
        }
    }

    private static Block block(String modid, String path) {
        Block b = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(modid, path));
        return b == null || b == Blocks.AIR ? null : b;
    }

    private static BlockState withFacing(BlockState state, Direction dir) {
        if (state.hasProperty(HorizontalDirectionalBlock.FACING)) {
            return state.setValue(HorizontalDirectionalBlock.FACING, dir);
        }
        return state;
    }
}
