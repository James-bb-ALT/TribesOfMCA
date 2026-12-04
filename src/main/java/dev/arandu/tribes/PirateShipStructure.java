package dev.arandu.tribes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

/** Static crewed vessels placed at the active generator's sea level. */
public final class PirateShipStructure extends Structure {
    public static final Codec<PirateShipStructure> CODEC=RecordCodecBuilder.create(instance->instance.group(
        settingsCodec(instance),
        StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(ship->ship.pool)
    ).apply(instance,PirateShipStructure::new));
    private final Holder<StructureTemplatePool> pool;

    public PirateShipStructure(StructureSettings settings,Holder<StructureTemplatePool> pool) {
        super(settings);
        this.pool=pool;
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        int x=context.chunkPos().getMinBlockX();
        int z=context.chunkPos().getMinBlockZ();
        int sea=context.chunkGenerator().getSeaLevel();
        if(!clearOcean(context,x,z,sea))return Optional.empty();
        if (RealShipSpawner.hasRealShipMod()) {
            return Optional.of(new GenerationStub(new BlockPos(x, sea, z), builder ->
                builder.addPiece(new PirateRealShipPiece(x, sea, z))));
        }
        // SinglePoolElement lowers its origin by its one-block ground delta.
        // Template layers 0..2 are submerged; layer 3 starts at sea level.
        return JigsawPlacement.addPieces(context,pool,Optional.empty(),1,
            new BlockPos(x,sea-2,z),false,Optional.empty(),64);
    }

    private static boolean clearOcean(GenerationContext context,int x,int z,int sea) {
        var generator=context.chunkGenerator();
        for(int dx=-48;dx<=48;dx+=24) {
            for(int dz=-48;dz<=48;dz+=24) {
                int sx=x+dx;
                int sz=z+dz;
                if(!context.biomeSource().getNoiseBiome(sx>>2,sea>>2,sz>>2,
                    context.randomState().sampler()).is(BiomeTags.IS_OCEAN))return false;
                if(generator.getFirstOccupiedHeight(sx,sz,Heightmap.Types.OCEAN_FLOOR_WG,
                    context.heightAccessor(),context.randomState())>sea-7)return false;
                var column=generator.getBaseColumn(sx,sz,context.heightAccessor(),context.randomState());
                if(!column.getBlock(sea-1).getFluidState().is(FluidTags.WATER)
                    ||!column.getBlock(sea).isAir())return false;
            }
        }
        return true;
    }

    @Override
    public StructureType<?> type() {
        return CulturalVillageStructure.SHIP_TYPE.get();
    }
}
