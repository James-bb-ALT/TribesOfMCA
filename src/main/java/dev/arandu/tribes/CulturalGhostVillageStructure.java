package dev.arandu.tribes;

import com.mojang.serialization.Codec;
import java.util.Optional;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraftforge.fml.ModList;

/**
 * Replaces Biome Makeover's Ghost Towns with abandoned cultural settlements haunted by Biome Makeover Ghosts.
 */
public final class CulturalGhostVillageStructure extends Structure {
    public static final Codec<CulturalGhostVillageStructure> CODEC = simpleCodec(CulturalGhostVillageStructure::new);

    public CulturalGhostVillageStructure(StructureSettings settings) {
        super(settings);
    }

    @Override
    public Optional<GenerationStub> findGenerationPoint(GenerationContext c) {
        if (!ModList.get().isLoaded("biomemakeover")) return Optional.empty();
        int x = c.chunkPos().getMinBlockX() + 8;
        int z = c.chunkPos().getMinBlockZ() + 8;
        int surfaceY=c.chunkGenerator().getBaseHeight(x,z,Heightmap.Types.WORLD_SURFACE_WG,c.heightAccessor(),c.randomState());
        int quartY=Math.floorDiv(surfaceY,4);
        var biome = c.biomeSource().getNoiseBiome(x >> 2, quartY, z >> 2, c.randomState().sampler());
        if (biome.is(BiomeTags.IS_OCEAN) || biome.is(BiomeTags.IS_RIVER)) return Optional.empty();
        String culture = RegionalCultures.at(c.seed() ^ 0x47484F5354L, x, z, c.biomeSource(), c.randomState(),quartY);
        if (!RegionalCultures.isBiomeValidForCulture(culture, biome)) return Optional.empty();
        return switch (culture) {
            case "tribesofmca:guarani" -> GuaraniSettlement.generate(c);
            case "tribesofmca:haudenosaunee" -> HaudenosauneeSettlement.generate(c);
            case "tribesofmca:hausa" -> HausaSettlement.generate(c);
            case "tribesofmca:maya" -> MayaSettlement.generate(c);
            case "tribesofmca:nordic" -> NordicSettlement.generate(c);
            case "tribesofmca:pirates" -> PirateSettlement.generate(c);
            default -> Optional.empty();
        };
    }

    @Override
    public StructureType<?> type() {
        return CulturalVillageStructure.GHOST_TYPE.get();
    }
}
