package dev.arandu.tribes;

import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Remaps vanilla structural blocks inside external RPG/village NBT templates
 * into the host TribesOfMCA settlement's cultural block palette while preserving
 * all modded RPG blocks, containers, workstations, and blockstate properties.
 */
final class CulturalBlockRemapper {
    private record Palette(
        String log,
        String planks,
        String stone,
        String bricks,
        String roofStairs,
        String roofSlab,
        String wall
    ) {}

    private static final Map<String, Palette> PALETTES = Map.of(
        "guarani", new Palette("bound_log", "woven_panel", "painted_clay", "woven_wooden_wall", "thatch_stairs", "thatch_slab", "rough_stone_wall"),
        "haudenosaunee", new Palette("palisade_log", "bark_wall", "bark_panel", "woven_bark_panel", "thatch_stairs", "thatch_slab", "rough_stone_wall"),
        "hausa", new Palette("adobe_pillar", "adobe_plaster", "adobe_block", "adobe_bricks", "adobe_stairs", "adobe_slab", "adobe_wall"),
        "maya", new Palette("limestone_column", "white_stucco", "limestone_block", "limestone_bricks", "limestone_stairs", "limestone_slab", "limestone_wall"),
        "nordic", new Palette("norse_timber", "norse_vertical_planks", "norse_stone_foundation", "wooden_shingle_block", "wooden_shingle_stairs", "wooden_shingle_slab", "rough_stone_wall"),
        "pirates", new Palette("dock_support_pillar", "pirate_white_plaster", "colonial_stone_base", "colonial_brick_wall", "clay_roof_tile_stairs", "clay_roof_tile_slab", "rough_stone_wall")
    );

    private CulturalBlockRemapper() {}

    static boolean isExternalTemplate(ResourceLocation id) {
        return id != null && !"tribesofmca".equals(id.getNamespace());
    }

    static void remapPlacedBlocks(String culture, WorldGenLevel level, BoundingBox occupied, BoundingBox clip) {
        Palette pal = PALETTES.getOrDefault(culture, PALETTES.get("nordic"));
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
                    BlockState oldState = level.getBlockState(pos);
                    if (oldState.isAir()) continue;
                    ResourceLocation key = ForgeRegistries.BLOCKS.getKey(oldState.getBlock());
                    if (key == null || !"minecraft".equals(key.getNamespace())) continue;

                    String targetId = mapVanillaBlock(key.getPath(), pal);
                    if (targetId == null) continue;
                    Block targetBlock = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", targetId));
                    if (targetBlock == null || targetBlock == Blocks.AIR) continue;

                    BlockState newState = copySharedProperties(oldState, targetBlock.defaultBlockState());
                    if (!newState.equals(oldState)) {
                        level.setBlock(pos, newState, 2);
                    }
                }
            }
        }
    }

    static String mapVanillaBlock(String path, Palette pal) {
        if (path.endsWith("_log") || path.endsWith("_wood") || path.endsWith("_stem") || path.endsWith("_hyphae")) {
            return pal.log();
        }
        if (path.endsWith("_planks")) {
            return pal.planks();
        }
        if (path.endsWith("_stairs")) {
            return pal.roofStairs();
        }
        if (path.endsWith("_slab")) {
            return pal.roofSlab();
        }
        if (path.endsWith("_wall")) {
            return pal.wall();
        }
        if (path.equals("cobblestone") || path.equals("mossy_cobblestone") || path.equals("stone")
            || path.equals("andesite") || path.equals("polished_andesite")
            || path.equals("diorite") || path.equals("polished_diorite")
            || path.equals("granite") || path.equals("polished_granite")
            || path.equals("deepslate") || path.equals("cobbled_deepslate")) {
            return pal.stone();
        }
        if (path.equals("stone_bricks") || path.equals("mossy_stone_bricks") || path.equals("cracked_stone_bricks")
            || path.equals("chiseled_stone_bricks") || path.equals("bricks")
            || path.equals("sandstone") || path.equals("smooth_sandstone") || path.equals("cut_sandstone")
            || path.equals("terracotta") || path.endsWith("_terracotta")
            || path.equals("deepslate_bricks") || path.equals("deepslate_tiles")
            || path.equals("mud_bricks") || path.equals("packed_mud")) {
            return pal.bricks();
        }
        return null;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static BlockState copySharedProperties(BlockState from, BlockState to) {
        for (Property prop : from.getProperties()) {
            if (to.hasProperty(prop)) {
                to = to.setValue(prop, from.getValue(prop));
            }
        }
        return to;
    }
}
