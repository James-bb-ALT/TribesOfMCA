package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Optional Bountiful integration: replaces the lectern placeholder inside each culture's
 * dedicated {@code bounty_board_kiosk} structure with a real {@code bountiful:bountyboard}.
 */
final class BountifulIntegration {
    private BountifulIntegration() {}

    static boolean isBountyKiosk(ResourceLocation templateId) {
        return templateId != null && templateId.getPath().endsWith("bounty_board_kiosk");
    }

    static void upgradeKioskBoard(ResourceLocation templateId, WorldGenLevel level, BoundingBox occupied, BoundingBox clip) {
        if (!isBountyKiosk(templateId) || !ModList.get().isLoaded("bountiful")) return;
        Block board = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("bountiful", "bountyboard"));
        if (board == null) return;

        int minX = Math.max(occupied.minX(), clip.minX());
        int maxX = Math.min(occupied.maxX(), clip.maxX());
        int minY = Math.max(occupied.minY(), clip.minY());
        int maxY = Math.min(occupied.maxY(), clip.maxY());
        int minZ = Math.max(occupied.minZ(), clip.minZ());
        int maxZ = Math.min(occupied.maxZ(), clip.maxZ());

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    BlockState existing = level.getBlockState(pos);
                    if (!existing.is(Blocks.LECTERN)) continue;
                    Direction facing = existing.hasProperty(LecternBlock.FACING)
                        ? existing.getValue(LecternBlock.FACING) : Direction.SOUTH;
                    BlockState placed = board.defaultBlockState();
                    if (placed.hasProperty(HorizontalDirectionalBlock.FACING)) {
                        placed = placed.setValue(HorizontalDirectionalBlock.FACING, facing);
                    }
                    level.setBlock(pos, placed, 2);
                    return;
                }
            }
        }
    }
}
