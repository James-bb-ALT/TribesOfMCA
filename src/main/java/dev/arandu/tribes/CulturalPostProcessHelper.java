package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Shared post-placement hook for cultural village buildings:
 * - Upgrades dedicated {@code bounty_board_kiosk} structures with Bountiful's board.
 * - Assigns {@code tribesofmca:chests/cultural_supply} to empty structure chests/barrels for Lootr compatibility.
 * - Enriches interiors with Supplementaries and Iron's Spells 'n Spellbooks props when loaded.
 */
final class CulturalPostProcessHelper {
    private static final ResourceLocation CULTURAL_LOOT = new ResourceLocation("tribesofmca", "chests/cultural_supply");

    private CulturalPostProcessHelper() {}

    static void onPiecePlaced(ResourceLocation templateId, WorldGenLevel level, BoundingBox occupied,
                              int floorY, BoundingBox clip, RandomSource random) {
        onPiecePlaced(CatalogIntegrationPostProcessor.cultureOf(templateId), templateId, level, occupied, floorY, clip, random);
    }

    static void onPiecePlaced(String culture, ResourceLocation templateId, WorldGenLevel level, BoundingBox occupied,
                              int floorY, BoundingBox clip, RandomSource random) {
        if (CulturalBlockRemapper.isExternalTemplate(templateId)) {
            CulturalBlockRemapper.remapPlacedBlocks(culture, level, occupied, clip);
        }
        BountifulIntegration.upgradeKioskBoard(templateId, level, occupied, clip);
        CatalogIntegrationPostProcessor.apply(templateId, level, occupied, floorY, clip, random);

        boolean hasLootr = ModList.get().isLoaded("lootr");
        boolean hasSupp = ModList.get().isLoaded("supplementaries");
        boolean hasIrons = ModList.get().isLoaded("irons_spellbooks");
        boolean hasAmendments = ModList.get().isLoaded("amendments");
        boolean isKiosk = BountifulIntegration.isBountyKiosk(templateId);

        int minX = Math.max(occupied.minX(), clip.minX());
        int maxX = Math.min(occupied.maxX(), clip.maxX());
        int minY = Math.max(occupied.minY(), clip.minY());
        int maxY = Math.min(occupied.maxY(), clip.maxY());
        int minZ = Math.max(occupied.minZ(), clip.minZ());
        int maxZ = Math.min(occupied.maxZ(), clip.maxZ());

        int propsPlaced = 0;
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState st = level.getBlockState(pos);

                    if (st.getBlock() instanceof ArchitecturalBlocks.ColonialBalconyBlock) {
                        BlockState updated = st.updateShape(net.minecraft.core.Direction.NORTH,
                            level.getBlockState(pos.north()), level, pos, pos.north());
                        if (updated != st) {
                            level.setBlock(pos, updated, 2);
                            st = updated;
                        }
                    }

                    // 1. Lootr & treasure chest support: ensure chests/barrels carry a loot table
                    // Avoid container.isEmpty() during worldgen: ProtoChunk BlockEntities have level == null
                    // and unpackLootTable(null) throws NPE on this.level.getServer().
                    if ((hasLootr || st.is(Blocks.CHEST) || st.is(Blocks.BARREL))
                        && level.getBlockEntity(pos) instanceof RandomizableContainerBlockEntity container) {
                        var tag = container.saveWithoutMetadata();
                        if (!tag.contains("LootTable") && (!tag.contains("Items") || tag.getList("Items", 10).isEmpty())) {
                            container.setLootTable(CULTURAL_LOOT, random.nextLong());
                        }
                    }

                    // 2. Supplementaries / Iron's Spellbooks interior accents (never floating, max 2 per piece)
                    if (!isKiosk && propsPlaced < 2 && y >= floorY + 1 && y <= floorY + 3 && st.isAir()) {
                        BlockState below = level.getBlockState(pos.below());
                        if (below.is(Blocks.CRAFTING_TABLE) || below.is(Blocks.LECTERN) || below.is(Blocks.OAK_SLAB) || below.is(Blocks.SPRUCE_SLAB)) {
                            if (hasIrons && templateId != null && templateId.getPath().contains("maya") && random.nextInt(5) == 0) {
                                if (tryPlaceBlock(level, pos, "irons_spellbooks", "book_stack")) {
                                    propsPlaced++;
                                    continue;
                                }
                            }
                            if (hasSupp && random.nextInt(4) == 0) {
                                String prop = switch (random.nextInt(3)) {
                                    case 0 -> "book_pile";
                                    case 1 -> "candle_holder";
                                    default -> "goblet";
                                };
                                if (tryPlaceBlock(level, pos, "supplementaries", prop)) {
                                    propsPlaced++;
                                }
                            }
                        } else if (hasAmendments && (below.is(Blocks.CRAFTING_TABLE) || below.is(Blocks.OAK_PLANKS) || below.is(Blocks.SPRUCE_PLANKS)) && random.nextInt(32) == 0) {
                            if (level.getBlockState(pos.above()).isAir() && tryPlaceBlock(level, pos, "amendments", "dye_cauldron")) {
                                propsPlaced++;
                            }
                        } else if (hasSupp && (below.is(Blocks.OAK_PLANKS) || below.is(Blocks.SPRUCE_PLANKS)) && random.nextInt(28) == 0) {
                            if (level.getBlockState(pos.above()).isAir() && tryPlaceBlock(level, pos, "supplementaries", "sack")) {
                                propsPlaced++;
                            }
                        }
                    }
                }
            }
        }
        maybeSpawnUncommonIronGolem(templateId, level, occupied, floorY, clip, random);
    }

    private static void maybeSpawnUncommonIronGolem(ResourceLocation templateId, WorldGenLevel level,
                                                    BoundingBox occupied, int floorY, BoundingBox clip,
                                                    RandomSource random) {
        if (templateId == null) return;
        String path = templateId.getPath();
        if (!(path.contains("start") || path.contains("plaza") || path.contains("gate")
            || path.contains("central") || path.contains("council") || path.contains("tatyi"))) {
            return;
        }
        if (random.nextInt(4) != 0) return;
        int cx = (occupied.minX() + occupied.maxX()) / 2;
        int cz = (occupied.minZ() + occupied.maxZ()) / 2;
        BlockPos spot = new BlockPos(cx, floorY + 1, cz);
        if (!clip.isInside(spot) || !level.isEmptyBlock(spot) || !level.isEmptyBlock(spot.above())) return;
        var box = new net.minecraft.world.phys.AABB(cx - 48, floorY - 12, cz - 48, cx + 48, floorY + 16, cz + 48);
        int existing = level.getEntitiesOfClass(net.minecraft.world.entity.animal.IronGolem.class, box,
            net.minecraft.world.entity.animal.IronGolem::isAlive).size();
        if (!dev.arandu.tribes.politics.WalledVillageZone.shouldAllowGolemSpawn(existing)) return;
        var golem = net.minecraft.world.entity.EntityType.IRON_GOLEM.create(level.getLevel());
        if (golem != null) {
            golem.setPlayerCreated(false);
            golem.moveTo(spot.getX() + 0.5, spot.getY(), spot.getZ() + 0.5, random.nextFloat() * 360f, 0f);
            golem.finalizeSpawn(SafeStructurePlace.wrap(level, spot), level.getCurrentDifficultyAt(spot), net.minecraft.world.entity.MobSpawnType.STRUCTURE, null, null);
            level.addFreshEntity(golem);
        }
    }

    private static boolean tryPlaceBlock(WorldGenLevel level, BlockPos pos, String modid, String path) {
        Block block = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(modid, path));
        if (block == null || block == Blocks.AIR) return false;
        BlockState state = block.defaultBlockState();
        if (!state.canSurvive(level, pos)) return false;
        level.setBlock(pos, state, 2);
        return true;
    }
}
