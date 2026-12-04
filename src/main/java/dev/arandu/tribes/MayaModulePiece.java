package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.JigsawReplacementProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.registries.ForgeRegistries;

/** Chunk-clipped Maya placement with bamboo/canopy exclusion and localized limestone foundations. */
final class MayaModulePiece extends StructurePiece {
    private final ResourceLocation templateId;
    private final BlockPos origin;
    private final Rotation rotation;

    MayaModulePiece(ResourceLocation id, BlockPos origin, Rotation rotation, StructureTemplate template) {
        super(MayaSettlement.MODULE.get(), 0, template.getBoundingBox(new StructurePlaceSettings().setRotation(rotation), origin));
        this.templateId = id;
        this.origin = origin;
        this.rotation = rotation;
        boundingBox = new BoundingBox(boundingBox.minX(), origin.getY() - 16, boundingBox.minZ(),
            boundingBox.maxX(), boundingBox.maxY() + 2, boundingBox.maxZ());
    }

    ResourceLocation templateId() { return templateId; }
    int floorY() { return CatalogIntegrationPostProcessor.isCatalogTemplate(templateId) ? origin.getY() : origin.getY() + 2; }

    MayaModulePiece(StructurePieceSerializationContext context, CompoundTag tag) {
        super(MayaSettlement.MODULE.get(), tag);
        templateId = new ResourceLocation(tag.getString("Template"));
        origin = new BlockPos(tag.getInt("X"), tag.getInt("Y"), tag.getInt("Z"));
        rotation = Rotation.valueOf(tag.getString("Rotation"));
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putString("Template", templateId.toString());
        tag.putInt("X", origin.getX());
        tag.putInt("Y", origin.getY());
        tag.putInt("Z", origin.getZ());
        tag.putString("Rotation", rotation.name());
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager manager, ChunkGenerator generator,
                            RandomSource random, BoundingBox clip, ChunkPos chunk, BlockPos pivot) {
        var template = level.getLevel().getStructureManager().getOrCreate(templateId);
        var settings = new StructurePlaceSettings().setRotation(rotation).setBoundingBox(clip)
            .setFinalizeEntities(true).addProcessor(JigsawReplacementProcessor.INSTANCE);
        var occupied = template.getBoundingBox(settings, origin);

        // Remove conflicting trees atomically as whole units, then clear undergrowth.
        var scan = new net.minecraft.world.level.levelgen.structure.BoundingBox(
            occupied.minX() - 4, origin.getY() - 2, occupied.minZ() - 4,
            occupied.maxX() + 4, occupied.maxY() + 14, occupied.maxZ() + 4);
        TreeConflictResolver.clearConflictingTrees(level, scan, clip, java.util.List.of());
        TreeConflictResolver.clearUndergrowthOnly(level, scan, clip);

        Block quarkLimestone = net.minecraftforge.fml.ModList.get().isLoaded("quark")
            ? ForgeRegistries.BLOCKS.getValue(new ResourceLocation("quark", "limestone"))
            : null;
        var weathered = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca", "weathered_limestone"));
        BlockState foundation = (quarkLimestone != null ? quarkLimestone : (weathered != null ? weathered : Blocks.STONE_BRICKS)).defaultBlockState();
        int floorY = CatalogIntegrationPostProcessor.isCatalogTemplate(templateId) ? origin.getY() : origin.getY() + 2;
        var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(templateId);
        AdaptiveTerrainHelper.prepareCutAndFill(level, clip, occupied.minX(), occupied.maxX(),
            occupied.minZ(), occupied.maxZ(), floorY, foundation.getBlock(), cat.maxCut(), cat.maxFill(), cat.waterAllowed());
        SafeStructurePlace.place(template, level, origin, settings, random, 2);
        AdaptiveTerrainHelper.fillLayeredFoundation(level, clip, occupied.minX(), occupied.maxX(),
            occupied.minZ(), occupied.maxZ(), floorY, foundation, cat);
        if (quarkLimestone != null) {
            applyQuarkLimestone(level, occupied, clip);
        }
        CulturalPostProcessHelper.onPiecePlaced("maya", templateId, level, occupied, floorY, clip, random);
    }

    private static void applyQuarkLimestone(WorldGenLevel level, BoundingBox occupied, BoundingBox clip) {
        var map = java.util.Map.of(
            "tribesofmca:limestone_block", "quark:limestone",
            "tribesofmca:limestone_bricks", "quark:limestone_bricks",
            "tribesofmca:limestone_stairs", "quark:limestone_stairs",
            "tribesofmca:limestone_slab", "quark:limestone_slab",
            "tribesofmca:limestone_wall", "quark:limestone_wall",
            "tribesofmca:weathered_limestone", "quark:polished_limestone",
            "tribesofmca:carved_limestone", "quark:chiseled_limestone_bricks"
        );
        int minX = Math.max(occupied.minX(), clip.minX());
        int maxX = Math.min(occupied.maxX(), clip.maxX());
        int minY = Math.max(occupied.minY(), clip.minY());
        int maxY = Math.min(occupied.maxY(), clip.maxY());
        int minZ = Math.max(occupied.minZ(), clip.minZ());
        int maxZ = Math.min(occupied.maxZ(), clip.maxZ());
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                for (int y = minY; y <= maxY; y++) {
                    var pos = new BlockPos(x, y, z);
                    var cur = level.getBlockState(pos);
                    var key = ForgeRegistries.BLOCKS.getKey(cur.getBlock());
                    if (key == null) continue;
                    String targetId = map.get(key.toString());
                    if (targetId == null) continue;
                    Block target = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(targetId));
                    if (target == null) continue;
                    BlockState next = target.defaultBlockState();
                    for (var prop : cur.getProperties()) {
                        if (next.hasProperty(prop)) {
                            @SuppressWarnings({"rawtypes", "unchecked"})
                            net.minecraft.world.level.block.state.properties.Property raw = prop;
                            next = copyProp(next, cur, raw);
                        }
                    }
                    level.setBlock(pos, next, 2);
                }
            }
        }
    }

    private static <T extends Comparable<T>> BlockState copyProp(
            BlockState dst, BlockState src, net.minecraft.world.level.block.state.properties.Property<T> prop) {
        return dst.setValue(prop, src.getValue(prop));
    }
}
