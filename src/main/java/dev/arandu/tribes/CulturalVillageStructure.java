package dev.arandu.tribes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.arandu.tribes.politics.CultureCatalog;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** Additive villages: one deterministic culture per region; no foreign pool edits. */
public final class CulturalVillageStructure extends Structure {
    public static final Codec<CulturalVillageStructure> CODEC=RecordCodecBuilder.create(i->i.group(
        settingsCodec(i),Codec.STRING.fieldOf("culture").forGetter(s->s.culture),
        StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(s->s.pool),
        ResourceLocation.CODEC.optionalFieldOf("start_jigsaw").forGetter(s->s.startJigsaw),
        Codec.intRange(1,7).optionalFieldOf("depth",1).forGetter(s->s.depth)
    ).apply(i,CulturalVillageStructure::new));
    static final DeferredRegister<StructureType<?>> TYPES=DeferredRegister.create(Registries.STRUCTURE_TYPE,"tribesofmca");
    static final RegistryObject<StructureType<CulturalVillageStructure>> TYPE=TYPES.register("cultural_village",()->()->CODEC);
    static final RegistryObject<StructureType<PirateShipStructure>> SHIP_TYPE=
        TYPES.register("pirate_ship",()->()->PirateShipStructure.CODEC);
    static final RegistryObject<StructureType<CulturalGhostVillageStructure>> GHOST_TYPE=
        TYPES.register("cultural_ghost_village",()->()->CulturalGhostVillageStructure.CODEC);
    private final String culture;
    public String culture() { return culture; }
    private final Holder<StructureTemplatePool> pool;
    private final Optional<ResourceLocation> startJigsaw;
    private final int depth;
    public CulturalVillageStructure(StructureSettings settings,String culture,Holder<StructureTemplatePool> pool,
                                    Optional<ResourceLocation> startJigsaw,int depth) {
        super(settings);
        CultureCatalog.require(culture);
        this.culture=culture;
        this.pool=pool;
        this.startJigsaw=startJigsaw;
        this.depth=depth;
    }
    @Override public Optional<GenerationStub> findGenerationPoint(GenerationContext c) {
        // Structure placements identify a chunk, not a precise build location. Anchor the
        // settlement at the chunk center so its footprints and terrain samples are symmetric.
        int x=c.chunkPos().getMinBlockX()+8,z=c.chunkPos().getMinBlockZ()+8;
        if(!culture.equals(RegionalCultures.at(c.seed(),x,z,c.biomeSource(),c.randomState(),20,null,null)))return Optional.empty();
        int centerY=surfaceY(c,x,z);
        int centerQuartY=Math.floorDiv(centerY,4);
        var biome=c.biomeSource().getNoiseBiome(x>>2,centerQuartY,z>>2,c.randomState().sampler());
        if(biome.is(BiomeTags.IS_OCEAN)||biome.is(BiomeTags.IS_RIVER))return Optional.empty();
        if(!RegionalCultures.isBiomeValidForCulture(culture, biome))return Optional.empty();
        for(int[] off:new int[][]{{-24,-24},{24,-24},{-24,24},{24,24}}) {
            int cornerY=surfaceY(c,x+off[0],z+off[1]);
            var corner=c.biomeSource().getNoiseBiome((x+off[0])>>2,Math.floorDiv(cornerY,4),
                (z+off[1])>>2,c.randomState().sampler());
            if(!RegionalCultures.isBiomeValidForCulture(culture, corner))return Optional.empty();
        }
        if(culture.equals("tribesofmca:guarani"))return GuaraniSettlement.generate(c);
        if(culture.equals("tribesofmca:haudenosaunee"))return HaudenosauneeSettlement.generate(c);
        if(culture.equals("tribesofmca:hausa"))return HausaSettlement.generate(c);
        if(culture.equals("tribesofmca:maya"))return MayaSettlement.generate(c);
        if(culture.equals("tribesofmca:nordic"))return NordicSettlement.generate(c);
        if(culture.equals("tribesofmca:pirates"))return PirateSettlement.generate(c);
        if (!supportsTerrain(c,x,z)) return Optional.empty();
        int heightOffset=startJigsaw.isPresent()?-2:-4;
        return JigsawPlacement.addPieces(c,pool,startJigsaw,depth,new BlockPos(x,heightOffset,z),false,
            Optional.of(Heightmap.Types.WORLD_SURFACE_WG),64);
    }
    private boolean supportsTerrain(GenerationContext context,int x,int z) {
        var generator=context.chunkGenerator();
        boolean dry=startJigsaw.isPresent() && !culture.equals("tribesofmca:pirates");
        int[][] samples=dry
            ? new int[][]{{0,0},{-24,-24},{-24,0},{-24,24},{0,-24},{0,24},{24,-24},{24,0},{24,24},
                          {-40,0},{40,0},{0,-40},{0,40}}
            : new int[][]{{0,0},{-24,-24},{-24,0},{-24,24},{0,-24},{0,24},{24,-24},{24,0},{24,24}};
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for (int[] offset:samples) {
            int sampleX=x+offset[0],sampleZ=z+offset[1];
            int y=generator.getFirstOccupiedHeight(sampleX,sampleZ,Heightmap.Types.WORLD_SURFACE_WG,
                context.heightAccessor(),context.randomState());
            min=Math.min(min,y);
            max=Math.max(max,y);
            if (max-min>7 || min<generator.getSeaLevel()-1) return false;
            // Inspect the actual fluid in the active generator, including modded rivers.
            if (dry && !generator.getBaseColumn(sampleX,sampleZ,context.heightAccessor(),context.randomState())
                .getBlock(y).getFluidState().isEmpty()) return false;
        }
        return true;
    }

    private static int surfaceY(GenerationContext context,int x,int z) {
        return context.chunkGenerator().getBaseHeight(x,z,Heightmap.Types.WORLD_SURFACE_WG,
            context.heightAccessor(),context.randomState());
    }

    @Override public StructureType<?> type(){return TYPE.get();}
}

