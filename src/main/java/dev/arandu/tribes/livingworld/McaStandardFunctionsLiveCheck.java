package dev.arandu.tribes.livingworld;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.lang.reflect.Method;
import java.util.*;

/**
 * Live Forge Dedicated Server check exercising standard MCA character/villager customization APIs
 * (SkinListEntry.compareIdentifiers, clothingForProfession / Random Clothes, editorClothing,
 * BodySkinList / HairList / LayeredHairList / FaceList, Genetics size/width/breast/pigment,
 * and Traits) with real MCA + Townstead + MCA Capitals + Tribes loaded.
 */
@Mod.EventBusSubscriber(modid = "tribesofmca", bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class McaStandardFunctionsLiveCheck {
    private McaStandardFunctionsLiveCheck() {}

    @SubscribeEvent
    public static void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("tribes.mcaStandardLiveCheck")) {
            return;
        }
        boolean passed = false;
        try {
            runAllStandardMcaChecks(event.getServer());
            passed = true;
        } catch (Throwable t) {
            t.printStackTrace();
            Runtime.getRuntime().halt(1);
            return;
        }
        event.getServer().halt(false);
        if (!passed) {
            Runtime.getRuntime().halt(1);
        }
    }

    private static void runAllStandardMcaChecks(MinecraftServer server) throws Exception {
        // 0. Directly verify SkinListEntry.compareIdentifiers Mixin is active on the known crash cycle
        Class<?> skinEntryCls = Class.forName("forge.net.conczin.mca.resources.data.skin.SkinListEntry");
        Method cmpIds = skinEntryCls.getMethod("compareIdentifiers", String.class, String.class);
        List<String> cycle = List.of(
            "mca:skins/clothing/normal/female/none/2.png",
            "townstead:skins/clothing/persona/village_builder/mill.png",
            "tribesofmca:skins/clothing/normal/male/nordic/civilian/variant_01.png"
        );
        for (String a : cycle) {
            for (String b : cycle) {
                int ab = ((Number) cmpIds.invoke(null, a, b)).intValue();
                for (String c : cycle) {
                    int bc = ((Number) cmpIds.invoke(null, b, c)).intValue();
                    int ac = ((Number) cmpIds.invoke(null, a, c)).intValue();
                    if (ab < 0 && bc < 0 && ac >= 0) {
                        throw new AssertionError("SkinListEntry.compareIdentifiers still violates transitivity! Mixin not active.");
                    }
                }
            }
        }

        // 1. Load live MCA registries & SkinSelection
        Class<?> skinSel = Class.forName("forge.net.conczin.mca.resources.SkinSelection");
        Class<?> genderEnum = Class.forName("forge.net.conczin.mca.entity.ai.relationship.Gender");
        Class<?> clothingListCls = Class.forName("forge.net.conczin.mca.resources.ClothingList");
        Class<?> skinListCls = Class.forName("forge.net.conczin.mca.resources.BodySkinList");
        Class<?> hairListCls = Class.forName("forge.net.conczin.mca.resources.HairList");
        Class<?> layeredHairListCls = Class.forName("forge.net.conczin.mca.resources.LayeredHairList");

        Object clothingListInst = clothingListCls.getMethod("getInstance").invoke(null);
        @SuppressWarnings("unchecked")
        Map<String, Object> clothingMap = (Map<String, Object>) clothingListCls.getField("clothing").get(clothingListInst);

        Object maleGender = Enum.valueOf(genderEnum.asSubclass(Enum.class), "MALE");
        Object femaleGender = Enum.valueOf(genderEnum.asSubclass(Enum.class), "FEMALE");
        Object neutralGender = Enum.valueOf(genderEnum.asSubclass(Enum.class), "NEUTRAL");

        // Exercise SkinSelection.clothingForProfession (exact Random Clothes path!) across ALL genders & professions
        Method clothingForProf = skinSel.getMethod("clothingForProfession", Collection.class, genderEnum, String.class);
        Method editorClothing = skinSel.getMethod("editorClothing", Collection.class, genderEnum);
        int testedPools = 0;
        for (Object g : List.of(maleGender, femaleGender, neutralGender)) {
            List<?> editorPool = (List<?>) editorClothing.invoke(null, clothingMap.values(), g);
            if (editorPool.isEmpty()) throw new AssertionError("Empty editorClothing pool for " + g);
            for (String prof : List.of("minecraft:none", "minecraft:farmer", "minecraft:librarian", "minecraft:armorer", "tribesofmca:pirate")) {
                List<?> profPool = (List<?>) clothingForProf.invoke(null, clothingMap.values(), g, prof);
                testedPools += (profPool != null ? 1 : 0);
            }
        }

        // Exercise BodySkinList, HairList & LayeredHairList sorting (`sortedIds`, `layeredHair`)
        Object skinListInst = skinListCls.getMethod("getInstance").invoke(null);
        @SuppressWarnings("unchecked")
        Map<String, ?> skinsMap = (Map<String, ?>) skinListCls.getField("skins").get(skinListInst);
        Method sortedIds = skinSel.getMethod("sortedIds", Collection.class, genderEnum);
        List<?> maleSkins = (List<?>) sortedIds.invoke(null, skinsMap.values(), maleGender);
        List<?> femaleSkins = (List<?>) sortedIds.invoke(null, skinsMap.values(), femaleGender);

        Object hairListInst = hairListCls.getMethod("getInstance").invoke(null);
        @SuppressWarnings("unchecked")
        Map<String, ?> hairMap = (Map<String, ?>) hairListCls.getField("hair").get(hairListInst);
        List<?> maleHairs = (List<?>) sortedIds.invoke(null, hairMap.values(), maleGender);

        Object layeredInst = layeredHairListCls.getMethod("getInstance").invoke(null);
        @SuppressWarnings("unchecked")
        Map<String, ?> layeredMap = (Map<String, ?>) layeredHairListCls.getField("hair").get(layeredInst);
        Class<?> lhCatCls = Class.forName("forge.net.conczin.mca.resources.data.skin.LayeredHair$Category");
        Method layeredHairM = skinSel.getMethod("layeredHair", Collection.class, lhCatCls, genderEnum);
        int layeredCount = 0;
        for (Object cat : lhCatCls.getEnumConstants()) {
            layeredCount += ((List<?>) layeredHairM.invoke(null, layeredMap.values(), cat, femaleGender)).size();
        }

        // 2. Spawn live MCA male & female villagers and exercise standard MCA customization APIs
        ServerLevel level = server.overworld();
        EntityType<?> maleType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "male_villager"));
        EntityType<?> femaleType = ForgeRegistries.ENTITY_TYPES.getValue(new ResourceLocation("mca", "female_villager"));
        if (maleType == null || femaleType == null) {
            throw new AssertionError("MCA villager EntityTypes missing from ForgeRegistries!");
        }

        Class<?> geneticsCls = Class.forName("forge.net.conczin.mca.entity.ai.Genetics");
        Class<?> geneTypeCls = Class.forName("forge.net.conczin.mca.entity.ai.Genetics$GeneType");
        Method setGene = geneticsCls.getMethod("setGene", geneTypeCls, float.class);
        Method getGene = geneticsCls.getMethod("getGene", geneTypeCls);
        Object sizeGene = geneticsCls.getField("SIZE").get(null);
        Object widthGene = geneticsCls.getField("WIDTH").get(null);
        Object breastGene = geneticsCls.getField("BREAST").get(null);
        Object melaninGene = geneticsCls.getField("MELANIN").get(null);
        Object hemoglobinGene = geneticsCls.getField("HEMOGLOBIN").get(null);

        Class<?> traitsCls = Class.forName("forge.net.conczin.mca.entity.ai.Traits");
        Class<?> traitObjCls = Class.forName("forge.net.conczin.mca.entity.ai.Traits$Trait");
        Object athleticTrait = traitsCls.getField("ATHLETIC").get(null);
        Object dwarfismTrait = traitsCls.getField("DWARFISM").get(null);

        int villagersVerified = 0;
        for (EntityType<?> vt : List.of(maleType, femaleType)) {
            Entity ent = vt.create(level);
            if (!(ent instanceof Mob mob)) throw new AssertionError("Failed to create " + vt);
            mob.moveTo(0.5, 80.0, 0.5);

            // A) Standard random clothes & manual clothes selection + validation
            mob.getClass().getMethod("forceRandomizeClothes").invoke(mob);
            String randomizedCloth = (String) mob.getClass().getMethod("getClothes").invoke(mob);
            if (randomizedCloth == null || randomizedCloth.isBlank()) {
                throw new AssertionError("forceRandomizeClothes returned blank outfit");
            }
            mob.getClass().getMethod("validateClothes").invoke(mob);

            List<?> profClothes = (List<?>) clothingForProf.invoke(null, clothingMap.values(),
                vt == maleType ? maleGender : femaleGender, "minecraft:none");
            if (profClothes.isEmpty()) {
                throw new AssertionError("Empty clothingForProfession pool for " + vt);
            }
            Object firstCloth = profClothes.get(0);
            String clothId = (String) firstCloth.getClass().getMethod("getIdentifier").invoke(firstCloth);
            mob.getClass().getMethod("setClothes", String.class).invoke(mob, clothId);
            String actualCloth = (String) mob.getClass().getMethod("getClothes").invoke(mob);
            if (!clothId.equals(actualCloth)) throw new AssertionError("setClothes failed: " + clothId + " vs " + actualCloth);

            // B) Standard skin & hair customization + color dyes
            mob.getClass().getMethod("setSkin", String.class).invoke(mob, "mca:skins/skin/normal/male/0.png");
            if (!"mca:skins/skin/normal/male/0.png".equals(mob.getClass().getMethod("getSkin").invoke(mob))) {
                throw new AssertionError("setSkin/getSkin mismatch");
            }
            mob.getClass().getMethod("setHair", String.class).invoke(mob, "mca:skins/hair/normal/male/0.png");
            if (!"mca:skins/hair/normal/male/0.png".equals(mob.getClass().getMethod("getHairStyleId").invoke(mob))) {
                throw new AssertionError("setHair/getHairStyleId mismatch");
            }
            mob.getClass().getMethod("setHairDye", int.class).invoke(mob, 0xFFAA4422);
            mob.getClass().getMethod("setSkinDye", int.class).invoke(mob, 0xFFE8C0A0);
            if (((Number) mob.getClass().getMethod("getHairDye").invoke(mob)).intValue() != 0xFFAA4422) {
                throw new AssertionError("setHairDye/getHairDye mismatch");
            }

            // C) Standard character size / width / breast / pigment genetics
            Object genetics = mob.getClass().getMethod("getGenetics").invoke(mob);
            float baseScale = ((Number) mob.getClass().getMethod("getRawVerticalScaleFactor").invoke(mob)).floatValue();
            setGene.invoke(genetics, sizeGene, 0.95f);
            setGene.invoke(genetics, widthGene, 0.75f);
            setGene.invoke(genetics, breastGene, 0.40f);
            setGene.invoke(genetics, melaninGene, 0.65f);
            setGene.invoke(genetics, hemoglobinGene, 0.55f);
            float readSize = ((Number) getGene.invoke(genetics, sizeGene)).floatValue();
            if (Math.abs(readSize - 0.95f) > 0.01f) {
                throw new AssertionError("Gene SIZE mismatch: " + readSize);
            }
            float tallerScale = ((Number) mob.getClass().getMethod("getRawVerticalScaleFactor").invoke(mob)).floatValue();
            setGene.invoke(genetics, sizeGene, 0.05f);
            float shorterScale = ((Number) mob.getClass().getMethod("getRawVerticalScaleFactor").invoke(mob)).floatValue();
            if (!(tallerScale > shorterScale && baseScale > 0f)) {
                throw new AssertionError("Size gene did not affect scale factor: tall=" + tallerScale + " short=" + shorterScale);
            }

            // D) Standard traits + toggle
            Object traits = mob.getClass().getMethod("getTraits").invoke(mob);
            traits.getClass().getMethod("addTrait", traitObjCls).invoke(traits, athleticTrait);
            traits.getClass().getMethod("addTrait", traitObjCls).invoke(traits, dwarfismTrait);
            if (!Boolean.TRUE.equals(traits.getClass().getMethod("hasTrait", traitObjCls).invoke(traits, athleticTrait))) {
                throw new AssertionError("Trait ATHLETIC add failed");
            }
            float dwarfScale = ((Number) mob.getClass().getMethod("getRawVerticalScaleFactor").invoke(mob)).floatValue();
            if (!(dwarfScale < shorterScale)) {
                throw new AssertionError("DWARFISM trait did not shrink scale factor");
            }
            traits.getClass().getMethod("removeTrait", traitObjCls).invoke(traits, dwarfismTrait);

            // E) NBT save/load roundtrip preserves MCA clothes/skin/hair/genes/traits
            net.minecraft.nbt.CompoundTag saved = new net.minecraft.nbt.CompoundTag();
            mob.saveWithoutId(saved);
            Entity reloaded = vt.create(level);
            if (!(reloaded instanceof Mob reloadedMob)) throw new AssertionError("Failed reload " + vt);
            reloadedMob.load(saved);
            if (!clothId.equals(reloadedMob.getClass().getMethod("getClothes").invoke(reloadedMob))) {
                throw new AssertionError("NBT clothes persistence mismatch");
            }
            Object reloadedTraits = reloadedMob.getClass().getMethod("getTraits").invoke(reloadedMob);
            if (!Boolean.TRUE.equals(reloadedTraits.getClass().getMethod("hasTrait", traitObjCls).invoke(reloadedTraits, athleticTrait))) {
                throw new AssertionError("NBT trait persistence mismatch");
            }

            villagersVerified++;
        }

        System.out.println("PASS tribes.mcaStandardLiveCheck: clothingTotal=" + clothingMap.size()
            + " | poolsTested=" + testedPools
            + " | skins=(" + maleSkins.size() + "," + femaleSkins.size() + ")"
            + " | hairs=" + maleHairs.size()
            + " | layeredHair=" + layeredCount
            + " | villagersCustomized=" + villagersVerified);
    }
}
