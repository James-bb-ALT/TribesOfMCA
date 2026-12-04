package dev.arandu.tribes;

import dev.arandu.tribes.politics.CulturalLandscapeProfile;
import dev.arandu.tribes.politics.LandscapeVolume;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Optional, fail-closed integration with the Branched mod (modId = "branched").
 * Uses reflection so TribesOfMCA has no hard classloading dependency when Branched is absent.
 */
public final class BranchedIntegrationAdapter {
    private static volatile boolean initialized;
    private static volatile boolean available;

    private static Class<?> resourceIdClass;
    private static Method profilesMethod;
    private static Method generatorMethod;
    private static Method registryGetMethod;
    private static Method profileLogMethod;
    private static Method profileLeavesMethod;
    private static Method profileSaplingMethod;
    private static Method branchResolveMethod;
    private static Method generateMethod;
    private static Object rasterizerInstance;
    private static Method rasterizeMethod;
    private static Object balancedPreset;
    private static Method treeBlocksMethod;
    private static Method placementXMethod;
    private static Method placementYMethod;
    private static Method placementZMethod;
    private static Method worldGenWriteMethod;
    private static Method treeFitValidateMethod;
    private static Method placementOutcomeMethod;
    private static Object placedOutcome;
    private static java.lang.reflect.Constructor<?> morphologyReqCtor;
    private static java.lang.reflect.Constructor<?> blockPaletteCtor;
    private static java.lang.reflect.Constructor<?> wgPlacementCtxCtor;
    private static Method wgDimensionMethod;
    private static Method outcomeOk;

    private BranchedIntegrationAdapter() {}

    public static boolean isLoaded() {
        ModList list = ModList.get();
        return list != null && list.isLoaded("branched");
    }

    /** Identifies Branched StaticBranchBlock instances without hard classloading. */
    public static boolean isBranchedBranch(BlockState state) {
        if (state == null) return false;
        ResourceLocation key = ForgeRegistries.BLOCKS.getKey(state.getBlock());
        return key != null && "branched".equals(key.getNamespace()) && key.getPath().endsWith("_branch");
    }

    public static String speciesIdFor(CulturalLandscapeProfile.TreeStyle style) {
        return switch (style) {
            case TROPICAL_SHADE, MAYA_CANOPY -> "minecraft:jungle";
            case TEMPERATE_OAK -> "minecraft:oak";
            case SAVANNA_ACACIA -> "minecraft:acacia";
            case NORDIC_PINE -> "minecraft:spruce";
            case COASTAL_PALM -> isModLoaded("fishofthieves") ? "fishofthieves:coconut" : "minecraft:jungle";
        };
    }

    private static boolean isModLoaded(String modId) {
        ModList list = ModList.get();
        return list != null && list.isLoaded(modId);
    }

    public static boolean tryPlaceBranchedTree(WorldGenLevel level, BoundingBox clip,
                                               CulturalLandscapeProfile.TreeStyle style,
                                               int x, int y, int z,
                                               List<LandscapeVolume.Box> buildingVols) {
        if (!isLoaded() || !ensureInitialized()) return false;
        try {
            String speciesStr = speciesIdFor(style);
            String[] parts = speciesStr.split(":", 2);
            Object speciesId = resourceIdClass.getConstructor(String.class, String.class).newInstance(parts[0], parts[1]);
            Object registry = profilesMethod.invoke(null);
            @SuppressWarnings("unchecked")
            Optional<Object> profileOpt = (Optional<Object>) registryGetMethod.invoke(registry, speciesId);
            if (profileOpt.isEmpty()) return false;
            Object profile = profileOpt.get();

            Object logId = profileLogMethod.invoke(profile);
            Object leavesId = profileLeavesMethod.invoke(profile);
            @SuppressWarnings("unchecked")
            Optional<Object> saplingOpt = (Optional<Object>) profileSaplingMethod.invoke(profile);
            Object branchId = branchResolveMethod.invoke(null, logId);
            Object palette = blockPaletteCtor.newInstance(logId, branchId, leavesId, saplingOpt.orElse(null), null);

            Object wgCtx = wgPlacementCtxCtor.newInstance(level);
            Object dimId = wgDimensionMethod.invoke(wgCtx);
            Object req = morphologyReqCtor.newInstance(level.getSeed(), dimId, x, y, z, 0L, profile);
            Object skeleton = generateMethod.invoke(generatorMethod.invoke(null), req);
            Object tree = rasterizeMethod.invoke(rasterizerInstance, skeleton, profile, palette, x, y, z, balancedPreset);

            @SuppressWarnings("unchecked")
            List<Object> blocks = (List<Object>) treeBlocksMethod.invoke(tree);
            if (blocks.isEmpty()) return false;

            var points = new ArrayList<LandscapeVolume.Point>(blocks.size());
            for (Object b : blocks) {
                int bx = (int) placementXMethod.invoke(b);
                int by = (int) placementYMethod.invoke(b);
                int bz = (int) placementZMethod.invoke(b);
                if (!clip.isInside(new BlockPos(bx, by, bz))) return false;
                points.add(new LandscapeVolume.Point(bx, by, bz));
            }
            if (!LandscapeVolume.clear(points, buildingVols, List.of())) return false;

            Object fit = treeFitValidateMethod.invoke(null, tree, wgCtx);
            if (placementOutcomeMethod.invoke(fit) != placedOutcome) return false;

            int written = (int) worldGenWriteMethod.invoke(null, level, tree, profile, palette);
            return written > 0;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean ensureInitialized() {
        if (initialized) return available;
        synchronized (BranchedIntegrationAdapter.class) {
            if (initialized) return available;
            try {
                Class<?> branchedCls = Class.forName("dev.branched.Branched");
                resourceIdClass = Class.forName("dev.branched.core.ResourceId");
                Class<?> speciesRegistryCls = Class.forName("dev.branched.species.SpeciesRegistry");
                Class<?> speciesProfileCls = Class.forName("dev.branched.species.SpeciesProfile");
                Class<?> branchMaterialsCls = Class.forName("dev.branched.worldgen.BranchMaterials");
                Class<?> blockPaletteCls = Class.forName("dev.branched.morphology.BlockPalette");
                Class<?> morphReqCls = Class.forName("dev.branched.morphology.MorphologyRequest");
                Class<?> morphGenCls = Class.forName("dev.branched.morphology.MorphologyGenerator");
                Class<?> treeSkeletonCls = Class.forName("dev.branched.morphology.TreeSkeleton");
                Class<?> rasterizerCls = Class.forName("dev.branched.morphology.ReferenceBlockRasterizer");
                Class<?> presetCls = Class.forName("dev.branched.morphology.PerformancePreset");
                Class<?> rasterizedTreeCls = Class.forName("dev.branched.morphology.RasterizedTree");
                Class<?> blockPlacementCls = Class.forName("dev.branched.morphology.BlockPlacement");
                Class<?> wgCtxCls = Class.forName("dev.branched.worldgen.WorldGenPlacementContext");
                Class<?> placementCtxCls = Class.forName("dev.branched.worldgen.PlacementContext");
                Class<?> fitValidatorCls = Class.forName("dev.branched.worldgen.TreeFitValidator");
                Class<?> placementResultCls = Class.forName("dev.branched.worldgen.PlacementResult");
                Class<?> outcomeCls = Class.forName("dev.branched.worldgen.PlacementResult$Outcome");
                Class<?> writerCls = Class.forName("dev.branched.worldgen.WorldGenTreeWriter");

                profilesMethod = branchedCls.getMethod("profiles");
                generatorMethod = branchedCls.getMethod("generator");
                registryGetMethod = speciesRegistryCls.getMethod("get", resourceIdClass);
                profileLogMethod = speciesProfileCls.getMethod("log");
                profileLeavesMethod = speciesProfileCls.getMethod("leaves");
                profileSaplingMethod = speciesProfileCls.getMethod("sapling");
                branchResolveMethod = branchMaterialsCls.getMethod("resolve", resourceIdClass);
                blockPaletteCtor = blockPaletteCls.getConstructor(resourceIdClass, resourceIdClass, resourceIdClass, resourceIdClass, resourceIdClass);
                morphologyReqCtor = morphReqCls.getConstructor(long.class, resourceIdClass, int.class, int.class, int.class, long.class, speciesProfileCls);
                generateMethod = morphGenCls.getMethod("generate", morphReqCls);
                rasterizerInstance = rasterizerCls.getConstructor().newInstance();
                rasterizeMethod = rasterizerCls.getMethod("rasterize", treeSkeletonCls, speciesProfileCls, blockPaletteCls, int.class, int.class, int.class, presetCls);
                balancedPreset = Enum.valueOf(presetCls.asSubclass(Enum.class), "BALANCED");
                treeBlocksMethod = rasterizedTreeCls.getMethod("blocks");
                placementXMethod = blockPlacementCls.getMethod("x");
                placementYMethod = blockPlacementCls.getMethod("y");
                placementZMethod = blockPlacementCls.getMethod("z");
                wgPlacementCtxCtor = wgCtxCls.getConstructor(WorldGenLevel.class);
                wgDimensionMethod = wgCtxCls.getMethod("dimension");
                treeFitValidateMethod = fitValidatorCls.getMethod("validate", rasterizedTreeCls, placementCtxCls);
                placementOutcomeMethod = placementResultCls.getMethod("outcome");
                placedOutcome = Enum.valueOf(outcomeCls.asSubclass(Enum.class), "PLACED");
                worldGenWriteMethod = writerCls.getMethod("write", WorldGenLevel.class, rasterizedTreeCls, speciesProfileCls, blockPaletteCls);

                available = true;
            } catch (Throwable ignored) {
                available = false;
            }
            initialized = true;
            return available;
        }
    }
}
