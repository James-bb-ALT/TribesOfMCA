package dev.arandu.tribes;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.JigsawReplacementProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

/** Chunk-clipped placement and localized supports, serialized with the vanilla save. */
final class GuaraniModulePiece extends StructurePiece {
    private final ResourceLocation templateId;
    private final BlockPos origin;
    private final Rotation rotation;
    GuaraniModulePiece(ResourceLocation id,BlockPos origin,Rotation rotation,StructureTemplate template){
        super(GuaraniSettlement.MODULE.get(),0,template.getBoundingBox(new StructurePlaceSettings().setRotation(rotation),origin));
        this.templateId=id;this.origin=origin;this.rotation=rotation;
        boundingBox=new BoundingBox(boundingBox.minX(),origin.getY()-8,boundingBox.minZ(),boundingBox.maxX(),boundingBox.maxY()+1,boundingBox.maxZ());
    }
    ResourceLocation templateId(){return templateId;}
    int floorY(){return CatalogIntegrationPostProcessor.isCatalogTemplate(templateId)?origin.getY():origin.getY()+2;}
    GuaraniModulePiece(StructurePieceSerializationContext context,CompoundTag tag){
        super(GuaraniSettlement.MODULE.get(),tag);
        templateId=new ResourceLocation(tag.getString("Template"));
        origin=new BlockPos(tag.getInt("X"),tag.getInt("Y"),tag.getInt("Z"));rotation=Rotation.valueOf(tag.getString("Rotation"));
    }
    @Override protected void addAdditionalSaveData(StructurePieceSerializationContext context,CompoundTag tag){
        tag.putString("Template",templateId.toString());tag.putInt("X",origin.getX());tag.putInt("Y",origin.getY());tag.putInt("Z",origin.getZ());tag.putString("Rotation",rotation.name());
    }
    @Override public void postProcess(WorldGenLevel level,StructureManager manager,ChunkGenerator generator,RandomSource random,BoundingBox clip,ChunkPos chunk,BlockPos pivot){
        var template=level.getLevel().getStructureManager().getOrCreate(templateId);
        var settings=new StructurePlaceSettings().setRotation(rotation).setBoundingBox(clip).setFinalizeEntities(true).addProcessor(JigsawReplacementProcessor.INSTANCE);
        var occupied=template.getBoundingBox(settings,origin);
        var scan=new net.minecraft.world.level.levelgen.structure.BoundingBox(
            occupied.minX()-4,origin.getY()-2,occupied.minZ()-4,
            occupied.maxX()+4,occupied.maxY()+14,occupied.maxZ()+4);
        TreeConflictResolver.clearConflictingTrees(level,scan,clip,java.util.List.of());
        TreeConflictResolver.clearUndergrowthOnly(level,scan,clip);
        int floorY = CatalogIntegrationPostProcessor.isCatalogTemplate(templateId) ? origin.getY() : origin.getY() + 2;
        boolean isGranary = templateId.getPath().endsWith("raised_granary");
        if (!isGranary) {
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(templateId);
            AdaptiveTerrainHelper.prepareCutAndFill(level, clip, occupied.minX(), occupied.maxX(),
                occupied.minZ(), occupied.maxZ(), floorY, Blocks.PACKED_MUD, cat.maxCut(), cat.maxFill(), cat.waterAllowed());
        } else {
            // The architecture generator converts the original jungle logs to baked beams.
            for(String beam:new String[]{"bound_log","round_log"}){
                var block=net.minecraftforge.registries.ForgeRegistries.BLOCKS.getValue(new ResourceLocation("tribesofmca",beam));
                for(var info:template.filterBlocks(origin,settings,block))
                    if(info.pos().getY()==origin.getY()+3)support(level,info.pos().below(),block.defaultBlockState(),clip);
            }
        }
        SafeStructurePlace.place(template,level,origin,settings,random,2);
        if (!isGranary) {
            var cat = dev.arandu.tribes.politics.ArchitecturalCategory.classify(templateId);
            AdaptiveTerrainHelper.fillLayeredFoundation(level, clip, occupied.minX(), occupied.maxX(),
                occupied.minZ(), occupied.maxZ(), floorY, Blocks.PACKED_MUD.defaultBlockState(), cat);
        }
        CulturalPostProcessHelper.onPiecePlaced("guarani", templateId, level, occupied, floorY, clip, random);
    }
    private static void support(WorldGenLevel level,BlockPos start,net.minecraft.world.level.block.state.BlockState material,BoundingBox clip){
        for(int i=0;i<24;i++){
            var p=start.below(i);if(!clip.isInside(p))break;
            var current=level.getBlockState(p);
            if(!current.isAir()&&!current.is(BlockTags.LEAVES)&&!current.is(BlockTags.REPLACEABLE))break;
            level.setBlock(p,material,2);
        }
    }
}
