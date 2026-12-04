package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalShipModelBase;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public final class HausaRiverMerchantModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "hausa_river_merchant"), "main");

    public HausaRiverMerchantModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1629F, -0.3000F, -0.6000F, 6.3258F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-50.2769F, 0.9380F, 0.0000F, 0.0000F, 0.0000F, 0.1121F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1591F, -0.3000F, -0.6978F, 6.3182F, 1.3500F, 1.3955F), PartPose.offsetAndRotation(-44.9846F, 1.4981F, 0.0000F, 0.0000F, 0.0000F, 0.0988F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.3000F, -1.0124F, 6.3118F, 1.3500F, 2.0248F), PartPose.offsetAndRotation(-39.6923F, 1.9874F, 0.0000F, 0.0000F, 0.0000F, 0.0856F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1532F, -0.3000F, -1.3208F, 6.3063F, 1.3500F, 2.6416F), PartPose.offsetAndRotation(-34.4000F, 2.4071F, 0.0000F, 0.0000F, 0.0000F, 0.0727F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1509F, -0.3000F, -1.4000F, 6.3018F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-29.1077F, 2.7586F, 0.0000F, 0.0000F, 0.0000F, 0.0600F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1492F, -0.3000F, -1.4000F, 6.2983F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-23.8154F, 3.0438F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1478F, -0.3000F, -1.4000F, 6.2957F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-18.5231F, 3.2646F, 0.0000F, 0.0000F, 0.0000F, 0.0357F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1469F, -0.3000F, -1.4000F, 6.2939F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-13.2308F, 3.4234F, 0.0000F, 0.0000F, 0.0000F, 0.0243F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1464F, -0.3000F, -1.4000F, 6.2928F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-7.9385F, 3.5234F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1462F, -0.3000F, -1.4000F, 6.2923F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.6462F, 3.5696F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1462F, -0.3000F, -1.4000F, 6.2923F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.6462F, 3.5696F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1464F, -0.3000F, -1.4000F, 6.2928F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(7.9385F, 3.5234F, 0.0000F, 0.0000F, 0.0000F, -0.0135F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1469F, -0.3000F, -1.4000F, 6.2939F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(13.2308F, 3.4234F, 0.0000F, 0.0000F, 0.0000F, -0.0243F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1478F, -0.3000F, -1.4000F, 6.2957F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(18.5231F, 3.2646F, 0.0000F, 0.0000F, 0.0000F, -0.0357F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1492F, -0.3000F, -1.4000F, 6.2983F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(23.8154F, 3.0438F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1509F, -0.3000F, -1.4000F, 6.3018F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(29.1077F, 2.7586F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1532F, -0.3000F, -1.4000F, 6.3063F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(34.4000F, 2.4071F, 0.0000F, 0.0000F, 0.0000F, -0.0727F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.3000F, -1.4000F, 6.3118F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(39.6923F, 1.9874F, 0.0000F, 0.0000F, 0.0000F, -0.0856F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1591F, -0.3000F, -1.4000F, 6.3182F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(44.9846F, 1.4981F, 0.0000F, 0.0000F, 0.0000F, -0.0988F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1629F, -0.3000F, -1.2653F, 6.3258F, 1.3500F, 2.5306F), PartPose.offsetAndRotation(50.2769F, 0.9380F, 0.0000F, 0.0000F, 0.0000F, -0.1121F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2129F, -1.1500F, -0.6925F, 6.4258F, 1.5500F, 1.5350F), PartPose.offsetAndRotation(-50.2769F, 0.9380F, 0.0000F, 0.0000F, 0.0000F, 0.1121F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, 0.9380F, -1.8471F, 0.0000F, 0.3269F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2941F, -1.3500F, 0.0000F, 6.5882F, 1.6000F, 1.5485F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1062F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, 0.9380F, 1.8471F, 0.0000F, -0.3269F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2941F, -1.3500F, -1.5485F, 6.5882F, 1.6000F, 1.5485F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1062F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2091F, -1.1500F, -2.4867F, 6.4182F, 1.5500F, 5.1234F), PartPose.offsetAndRotation(-44.9846F, 1.4981F, 0.0000F, 0.0000F, 0.0000F, 0.0988F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, 1.4981F, -3.6264F, 0.0000F, 0.3218F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2894F, -1.3500F, 0.0000F, 6.5787F, 1.6000F, 2.4382F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, 1.4981F, 3.6264F, 0.0000F, -0.3218F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2894F, -1.3500F, -2.4382F, 6.5787F, 1.6000F, 2.4382F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2059F, -1.1500F, -4.2512F, 6.4118F, 1.5500F, 8.6523F), PartPose.offsetAndRotation(-39.6923F, 1.9874F, 0.0000F, 0.0000F, 0.0000F, 0.0856F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, 1.9874F, -5.3745F, 0.0000F, 0.3162F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2842F, -1.3500F, 0.0000F, 6.5684F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0814F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, 1.9874F, 5.3745F, 0.0000F, -0.3162F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2842F, -1.3500F, -2.5500F, 6.5684F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0814F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2032F, -1.1500F, -5.9828F, 6.4063F, 1.5500F, 12.1156F), PartPose.offsetAndRotation(-34.4000F, 2.4071F, 0.0000F, 0.0000F, 0.0000F, 0.0727F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, 2.4071F, -7.0877F, 0.0000F, 0.3099F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2785F, -1.3500F, 0.0000F, 6.5571F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0692F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, 2.4071F, 7.0877F, 0.0000F, -0.3099F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2785F, -1.3500F, -2.5500F, 6.5571F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0692F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2009F, -1.1500F, -7.6776F, 6.4018F, 1.5500F, 7.8276F)
            .texOffs(64, 0).addBox(-3.2009F, -1.1500F, 0.0000F, 6.4018F, 1.5500F, 7.8276F), PartPose.offsetAndRotation(-29.1077F, 2.7586F, 0.0000F, 0.0000F, 0.0000F, 0.0600F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, 2.7586F, -8.7615F, 0.0000F, 0.3027F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2722F, -1.3500F, 0.0000F, 6.5444F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, 2.7586F, 8.7615F, 0.0000F, -0.3027F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2722F, -1.3500F, -2.5500F, 6.5444F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1992F, -1.1500F, -9.3304F, 6.3983F, 1.5500F, 9.4804F)
            .texOffs(64, 0).addBox(-3.1992F, -1.1500F, 0.0000F, 6.3983F, 1.5500F, 9.4804F), PartPose.offsetAndRotation(-23.8154F, 3.0438F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, 3.0438F, -10.3897F, 0.0000F, 0.2942F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2650F, -1.3500F, 0.0000F, 6.5299F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0456F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, 3.0438F, 10.3897F, 0.0000F, -0.2942F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2650F, -1.3500F, -2.5500F, 6.5299F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0456F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1978F, -1.1500F, -10.9340F, 6.3957F, 1.5500F, 11.0840F)
            .texOffs(64, 0).addBox(-3.1978F, -1.1500F, 0.0000F, 6.3957F, 1.5500F, 11.0840F), PartPose.offsetAndRotation(-18.5231F, 3.2646F, 0.0000F, 0.0000F, 0.0000F, 0.0357F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, 3.2646F, -11.9635F, 0.0000F, 0.2839F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2565F, -1.3500F, 0.0000F, 6.5129F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0343F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, 3.2646F, 11.9635F, 0.0000F, -0.2839F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2565F, -1.3500F, -2.5500F, 6.5129F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0343F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, -12.4780F, 6.3939F, 1.5500F, 8.4687F)
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, -4.1593F, 6.3939F, 1.5500F, 8.4687F)
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, 4.1593F, 6.3939F, 1.5500F, 8.4687F), PartPose.offsetAndRotation(-13.2308F, 3.4234F, 0.0000F, 0.0000F, 0.0000F, 0.0243F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, 3.4234F, -13.4692F, 0.0000F, 0.2705F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2460F, -1.3500F, 0.0000F, 6.4920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0234F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, 3.4234F, 13.4692F, 0.0000F, -0.2705F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2460F, -1.3500F, -2.5500F, 6.4920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0234F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, -13.9454F, 6.3928F, 1.5500F, 9.4470F)
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, -4.6485F, 6.3928F, 1.5500F, 9.4470F)
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, 4.6485F, 6.3928F, 1.5500F, 9.4470F), PartPose.offsetAndRotation(-7.9385F, 3.5234F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, 3.5234F, -14.8815F, 0.0000F, 0.2510F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2318F, -1.3500F, 0.0000F, 6.4635F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, 3.5234F, 14.8815F, 0.0000F, -0.2510F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2318F, -1.3500F, -2.5500F, 6.4635F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, -15.3025F, 6.3923F, 1.5500F, 10.3516F)
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, -5.1008F, 6.3923F, 1.5500F, 10.3516F)
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, 5.1008F, 6.3923F, 1.5500F, 10.3516F), PartPose.offsetAndRotation(-2.6462F, 3.5696F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, 3.5696F, -16.1165F, 0.0000F, 0.2073F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2040F, -1.3500F, 0.0000F, 6.4081F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, 3.5696F, 16.1165F, 0.0000F, -0.2073F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2040F, -1.3500F, -2.5500F, 6.4081F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, -15.6728F, 6.3923F, 1.5500F, 10.5985F)
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, -5.2243F, 6.3923F, 1.5500F, 10.5985F)
            .texOffs(64, 0).addBox(-3.1962F, -1.1500F, 5.2243F, 6.3923F, 1.5500F, 10.5985F), PartPose.offsetAndRotation(2.6462F, 3.5696F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, 3.5696F, -16.3017F, 0.0000F, -0.1394F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1721F, -1.3500F, 0.0000F, 6.3442F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, 3.5696F, 16.3017F, 0.0000F, 0.1394F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1721F, -1.3500F, -2.5500F, 6.3442F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, -14.7672F, 6.3928F, 1.5500F, 9.9948F)
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, -4.9224F, 6.3928F, 1.5500F, 9.9948F)
            .texOffs(64, 0).addBox(-3.1964F, -1.1500F, 4.9224F, 6.3928F, 1.5500F, 9.9948F), PartPose.offsetAndRotation(7.9385F, 3.5234F, 0.0000F, 0.0000F, 0.0000F, -0.0135F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, 3.5234F, -15.4775F, 0.0000F, -0.1695F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1846F, -1.3500F, 0.0000F, 6.3692F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0133F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, 3.5234F, 15.4775F, 0.0000F, 0.1695F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1846F, -1.3500F, -2.5500F, 6.3692F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0133F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, -13.7880F, 6.3939F, 1.5500F, 9.3420F)
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, -4.5960F, 6.3939F, 1.5500F, 9.3420F)
            .texOffs(64, 0).addBox(-3.1969F, -1.1500F, 4.5960F, 6.3939F, 1.5500F, 9.3420F), PartPose.offsetAndRotation(13.2308F, 3.4234F, 0.0000F, 0.0000F, 0.0000F, -0.0243F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, 3.4234F, -14.5351F, 0.0000F, -0.1830F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1911F, -1.3500F, 0.0000F, 6.3821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, 3.4234F, 14.5351F, 0.0000F, 0.1830F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1911F, -1.3500F, -2.5500F, 6.3821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1978F, -1.1500F, -12.7576F, 6.3957F, 1.5500F, 8.6551F)
            .texOffs(64, 0).addBox(-3.1978F, -1.1500F, -4.2525F, 6.3957F, 1.5500F, 8.6551F)
            .texOffs(64, 0).addBox(-3.1978F, -1.1500F, 4.2525F, 6.3957F, 1.5500F, 8.6551F), PartPose.offsetAndRotation(18.5231F, 3.2646F, 0.0000F, 0.0000F, 0.0000F, -0.0357F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, 3.2646F, -13.5303F, 0.0000F, -0.1923F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1958F, -1.3500F, 0.0000F, 6.3917F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0351F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, 3.2646F, 13.5303F, 0.0000F, 0.1923F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1958F, -1.3500F, -2.5500F, 6.3917F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0351F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1992F, -1.1500F, -11.6875F, 6.3983F, 1.5500F, 11.8375F)
            .texOffs(64, 0).addBox(-3.1992F, -1.1500F, 0.0000F, 6.3983F, 1.5500F, 11.8375F), PartPose.offsetAndRotation(23.8154F, 3.0438F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, 3.0438F, -12.4800F, 0.0000F, -0.1995F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1997F, -1.3500F, 0.0000F, 6.3994F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, 3.0438F, 12.4800F, 0.0000F, 0.1995F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1997F, -1.3500F, -2.5500F, 6.3994F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2009F, -1.1500F, -10.5846F, 6.4018F, 1.5500F, 10.7346F)
            .texOffs(64, 0).addBox(-3.2009F, -1.1500F, 0.0000F, 6.4018F, 1.5500F, 10.7346F), PartPose.offsetAndRotation(29.1077F, 2.7586F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, 2.7586F, -11.3935F, 0.0000F, -0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2030F, -1.3500F, 0.0000F, 6.4060F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0587F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, 2.7586F, 11.3935F, 0.0000F, 0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2030F, -1.3500F, -2.5500F, 6.4060F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0587F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2032F, -1.1500F, -9.4536F, 6.4063F, 1.5500F, 9.6036F)
            .texOffs(64, 0).addBox(-3.2032F, -1.1500F, 0.0000F, 6.4063F, 1.5500F, 9.6036F), PartPose.offsetAndRotation(34.4000F, 2.4071F, 0.0000F, 0.0000F, 0.0000F, -0.0727F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, 2.4071F, -10.2766F, 0.0000F, -0.2105F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2059F, -1.3500F, 0.0000F, 6.4118F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0711F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, 2.4071F, 10.2766F, 0.0000F, 0.2105F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2059F, -1.3500F, -2.5500F, 6.4118F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0711F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2059F, -1.1500F, -8.2980F, 6.4118F, 1.5500F, 8.4480F)
            .texOffs(64, 0).addBox(-3.2059F, -1.1500F, 0.0000F, 6.4118F, 1.5500F, 8.4480F), PartPose.offsetAndRotation(39.6923F, 1.9874F, 0.0000F, 0.0000F, 0.0000F, -0.0856F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, 1.9874F, -9.1333F, 0.0000F, -0.2150F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2085F, -1.3500F, 0.0000F, 6.4170F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0836F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, 1.9874F, 9.1333F, 0.0000F, 0.2150F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2085F, -1.3500F, -2.5500F, 6.4170F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0836F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2091F, -1.1500F, -7.1206F, 6.4182F, 1.5500F, 7.2706F)
            .texOffs(64, 0).addBox(-3.2091F, -1.1500F, 0.0000F, 6.4182F, 1.5500F, 7.2706F), PartPose.offsetAndRotation(44.9846F, 1.4981F, 0.0000F, 0.0000F, 0.0000F, -0.0988F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, 1.4981F, -7.9668F, 0.0000F, -0.2189F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2109F, -1.3500F, 0.0000F, 6.4217F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, 1.4981F, 7.9668F, 0.0000F, 0.2189F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2109F, -1.3500F, -2.5500F, 6.4217F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2129F, -1.1500F, -5.9233F, 6.4258F, 1.5500F, 11.9965F), PartPose.offsetAndRotation(50.2769F, 0.9380F, 0.0000F, 0.0000F, 0.0000F, -0.1121F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, 0.9380F, -6.7794F, 0.0000F, -0.2225F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2130F, -1.3500F, 0.0000F, 6.4261F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1094F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, 0.9380F, 6.7794F, 0.0000F, 0.2225F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2130F, -1.3500F, -2.5500F, 6.4261F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1094F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -7.9168F, -2.1875F, 0.0000F, 0.3381F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0550F, -3.0682F, 0.0000F, 6.3600F, 6.1365F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2016F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -2.2303F, -2.0971F, 0.0000F, 0.3269F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0441F, -3.2432F, 0.0000F, 6.3382F, 6.4865F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1386F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -6.8317F, -4.0295F, 0.0000F, 0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2987F, -2.8933F, 0.0000F, 6.5975F, 5.7866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1809F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -1.4951F, -3.8764F, 0.0000F, 0.3218F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2894F, -3.0683F, 0.0000F, 6.5787F, 6.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1232F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -5.8694F, -5.8319F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2921F, -2.7356F, 0.0000F, 6.5843F, 5.4712F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1600F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -0.8482F, -5.6245F, 0.0000F, 0.3162F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2842F, -2.9106F, 0.0000F, 6.5684F, 5.8212F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -5.0295F, -7.5915F, 0.0000F, 0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2851F, -2.5955F, 0.0000F, 6.5701F, 5.1910F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1389F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -0.2885F, -7.3377F, 0.0000F, 0.3099F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2785F, -2.7705F, 0.0000F, 6.5571F, 5.5410F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0927F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -4.3116F, -9.3038F, 0.0000F, 0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2774F, -2.4734F, 0.0000F, 6.5548F, 4.9468F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1177F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, 0.1852F, -9.0115F, 0.0000F, 0.3027F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2722F, -2.6484F, 0.0000F, 6.5444F, 5.2968F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0776F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -3.7153F, -10.9630F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2690F, -2.3697F, 0.0000F, 6.5379F, 4.7394F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, 0.5741F, -10.6397F, 0.0000F, 0.2942F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2650F, -2.5447F, 0.0000F, 6.5299F, 5.0894F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0626F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -3.2401F, -12.5606F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2593F, -2.2849F, 0.0000F, 6.5186F, 4.5698F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0750F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, 0.8797F, -12.2135F, 0.0000F, 0.2839F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2565F, -2.4599F, 0.0000F, 6.5129F, 4.9198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0479F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -2.8854F, -14.0831F, 0.0000F, 0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2478F, -2.2196F, 0.0000F, 6.4956F, 4.4392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0536F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, 1.1038F, -13.7192F, 0.0000F, 0.2705F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2460F, -2.3946F, 0.0000F, 6.4920F, 4.7892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -2.6504F, -15.5058F, 0.0000F, 0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2327F, -2.1746F, 0.0000F, 6.4653F, 4.3492F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0321F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, 1.2488F, -15.1315F, 0.0000F, 0.2510F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2318F, -2.3496F, 0.0000F, 6.4635F, 4.6992F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0194F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -2.5339F, -16.7455F, 0.0000F, 0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2043F, -2.1511F, 0.0000F, 6.4085F, 4.3023F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0107F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, 1.3184F, -16.3665F, 0.0000F, 0.2073F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2040F, -2.3261F, 0.0000F, 6.4081F, 4.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0061F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -2.5301F, -16.9307F, 0.0000F, -0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1722F, -2.1499F, 0.0000F, 6.3445F, 4.2998F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0094F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, 1.3197F, -16.5517F, 0.0000F, -0.1394F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1721F, -2.3249F, 0.0000F, 6.3442F, 4.6498F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0057F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -2.6316F, -16.1018F, 0.0000F, -0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1852F, -2.1684F, 0.0000F, 6.3705F, 4.3367F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0285F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, 1.2551F, -15.7275F, 0.0000F, -0.1695F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1846F, -2.3434F, 0.0000F, 6.3692F, 4.6867F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0184F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -2.8367F, -15.1490F, 0.0000F, -0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_24_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1923F, -2.2033F, 0.0000F, 6.3846F, 4.4067F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, 1.1200F, -14.7851F, 0.0000F, -0.1830F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_25_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1911F, -2.3783F, 0.0000F, 6.3821F, 4.7567F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0318F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -3.1464F, -14.1274F, 0.0000F, -0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_26_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1978F, -2.2536F, 0.0000F, 6.3956F, 4.5073F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0670F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, 0.9109F, -13.7803F, 0.0000F, -0.1923F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_27_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1958F, -2.4286F, 0.0000F, 6.3917F, 4.8573F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0457F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -3.5616F, -13.0534F, 0.0000F, -0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_28_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2024F, -2.3184F, 0.0000F, 6.4049F, 4.6369F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0864F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, 0.6253F, -12.7300F, 0.0000F, -0.1995F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_29_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1997F, -2.4934F, 0.0000F, 6.3994F, 4.9869F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -4.0828F, -11.9359F, 0.0000F, -0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_30_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2066F, -2.3972F, 0.0000F, 6.4132F, 4.7943F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1057F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, 0.2615F, -11.6435F, 0.0000F, -0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_31_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2030F, -2.5722F, 0.0000F, 6.4060F, 5.1443F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0745F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -4.7107F, -10.7804F, 0.0000F, -0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_32_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2104F, -2.4893F, 0.0000F, 6.4208F, 4.9785F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1250F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -0.1822F, -10.5266F, 0.0000F, -0.2105F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_33_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2059F, -2.6643F, 0.0000F, 6.4118F, 5.3285F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0892F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -5.4457F, -9.5908F, 0.0000F, -0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_34_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2140F, -2.5943F, 0.0000F, 6.4280F, 5.1887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1443F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -0.7070F, -9.3833F, 0.0000F, -0.2150F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_35_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2085F, -2.7693F, 0.0000F, 6.4170F, 5.5387F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1040F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -6.2880F, -8.3699F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_36_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2174F, -2.7120F, 0.0000F, 6.4347F, 5.4241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1634F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -1.3139F, -8.2168F, 0.0000F, -0.2189F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_37_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2109F, -2.8870F, 0.0000F, 6.4217F, 5.7741F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1190F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -7.2380F, -7.1198F, 0.0000F, -0.2345F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_38_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2206F, -2.8420F, 0.0000F, 6.1912F, 5.6840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1825F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -2.0040F, -7.0294F, 0.0000F, -0.2225F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_39_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2130F, -3.0170F, 0.0000F, 6.1761F, 6.0340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1341F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -7.9168F, 2.1875F, 0.0000F, -0.3381F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0550F, -3.0682F, -1.4500F, 6.3600F, 6.1365F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2016F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -2.2303F, 2.0971F, 0.0000F, -0.3269F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0441F, -3.2432F, -1.4500F, 6.3382F, 6.4865F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1386F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -6.8317F, 4.0295F, 0.0000F, -0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2987F, -2.8933F, -1.4500F, 6.5975F, 5.7866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1809F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -1.4951F, 3.8764F, 0.0000F, -0.3218F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2894F, -3.0683F, -1.4500F, 6.5787F, 6.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1232F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -5.8694F, 5.8319F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2921F, -2.7356F, -1.4500F, 6.5843F, 5.4712F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1600F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -0.8482F, 5.6245F, 0.0000F, -0.3162F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2842F, -2.9106F, -1.4500F, 6.5684F, 5.8212F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -5.0295F, 7.5915F, 0.0000F, -0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2851F, -2.5955F, -1.4500F, 6.5701F, 5.1910F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1389F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -0.2885F, 7.3377F, 0.0000F, -0.3099F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2785F, -2.7705F, -1.4500F, 6.5571F, 5.5410F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0927F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -4.3116F, 9.3038F, 0.0000F, -0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2774F, -2.4734F, -1.4500F, 6.5548F, 4.9468F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1177F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, 0.1852F, 9.0115F, 0.0000F, -0.3027F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2722F, -2.6484F, -1.4500F, 6.5444F, 5.2968F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0776F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -3.7153F, 10.9630F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2690F, -2.3697F, -1.4500F, 6.5379F, 4.7394F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, 0.5741F, 10.6397F, 0.0000F, -0.2942F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2650F, -2.5447F, -1.4500F, 6.5299F, 5.0894F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0626F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -3.2401F, 12.5606F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2593F, -2.2849F, -1.4500F, 6.5186F, 4.5698F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0750F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, 0.8797F, 12.2135F, 0.0000F, -0.2839F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2565F, -2.4599F, -1.4500F, 6.5129F, 4.9198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0479F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -2.8854F, 14.0831F, 0.0000F, -0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2478F, -2.2196F, -1.4500F, 6.4956F, 4.4392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0536F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, 1.1038F, 13.7192F, 0.0000F, -0.2705F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2460F, -2.3946F, -1.4500F, 6.4920F, 4.7892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -2.6504F, 15.5058F, 0.0000F, -0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2327F, -2.1746F, -1.4500F, 6.4653F, 4.3492F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0321F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, 1.2488F, 15.1315F, 0.0000F, -0.2510F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2318F, -2.3496F, -1.4500F, 6.4635F, 4.6992F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0194F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -2.5339F, 16.7455F, 0.0000F, -0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2043F, -2.1511F, -1.4500F, 6.4085F, 4.3023F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0107F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, 1.3184F, 16.3665F, 0.0000F, -0.2073F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2040F, -2.3261F, -1.4500F, 6.4081F, 4.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0061F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -2.5301F, 16.9307F, 0.0000F, 0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1722F, -2.1499F, -1.4500F, 6.3445F, 4.2998F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0094F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, 1.3197F, 16.5517F, 0.0000F, 0.1394F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1721F, -2.3249F, -1.4500F, 6.3442F, 4.6498F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0057F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -2.6316F, 16.1018F, 0.0000F, 0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1852F, -2.1684F, -1.4500F, 6.3705F, 4.3367F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0285F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, 1.2551F, 15.7275F, 0.0000F, 0.1695F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1846F, -2.3434F, -1.4500F, 6.3692F, 4.6867F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0184F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -2.8367F, 15.1490F, 0.0000F, 0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1923F, -2.2033F, -1.4500F, 6.3846F, 4.4067F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, 1.1200F, 14.7851F, 0.0000F, 0.1830F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1911F, -2.3783F, -1.4500F, 6.3821F, 4.7567F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0318F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -3.1464F, 14.1274F, 0.0000F, 0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_26_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1978F, -2.2536F, -1.4500F, 6.3956F, 4.5073F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0670F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, 0.9109F, 13.7803F, 0.0000F, 0.1923F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_27_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1958F, -2.4286F, -1.4500F, 6.3917F, 4.8573F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0457F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -3.5616F, 13.0534F, 0.0000F, 0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_28_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2024F, -2.3184F, -1.4500F, 6.4049F, 4.6369F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0864F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, 0.6253F, 12.7300F, 0.0000F, 0.1995F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_29_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1997F, -2.4934F, -1.4500F, 6.3994F, 4.9869F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -4.0828F, 11.9359F, 0.0000F, 0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2066F, -2.3972F, -1.4500F, 6.4132F, 4.7943F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1057F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, 0.2615F, 11.6435F, 0.0000F, 0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2030F, -2.5722F, -1.4500F, 6.4060F, 5.1443F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0745F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -4.7107F, 10.7804F, 0.0000F, 0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_32_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2104F, -2.4893F, -1.4500F, 6.4208F, 4.9785F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1250F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -0.1822F, 10.5266F, 0.0000F, 0.2105F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_33_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2059F, -2.6643F, -1.4500F, 6.4118F, 5.3285F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0892F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -5.4457F, 9.5908F, 0.0000F, 0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_34_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2140F, -2.5943F, -1.4500F, 6.4280F, 5.1887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1443F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -0.7070F, 9.3833F, 0.0000F, 0.2150F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_35_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2085F, -2.7693F, -1.4500F, 6.4170F, 5.5387F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1040F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -6.2880F, 8.3699F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2174F, -2.7120F, -1.4500F, 6.4347F, 5.4241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1634F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -1.3139F, 8.2168F, 0.0000F, 0.2189F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2109F, -2.8870F, -1.4500F, 6.4217F, 5.7741F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1190F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -7.2380F, 7.1198F, 0.0000F, 0.2345F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_38_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2206F, -2.8420F, -1.4500F, 6.1912F, 5.6840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1825F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -2.0040F, 7.0294F, 0.0000F, 0.2225F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_39_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2130F, -3.0170F, -1.4500F, 6.1761F, 6.0340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1341F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-54.2231F, -12.2500F, -2.2000F, 2.8000F, 13.3900F, 4.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_nose_grp = rootPart_0_hull_4_bow.addOrReplaceChild("bow_nose_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8000F, -1.0000F, -1.2960F, 3.4000F, 2.0000F, 2.5920F)
            .texOffs(0, 36).addBox(-3.4000F, -2.2000F, -1.1000F, 1.6000F, 9.6408F, 2.2000F), PartPose.offsetAndRotation(-54.1231F, -11.3500F, 0.0000F, 0.0000F, 0.0000F, -0.2000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(51.7231F, -11.1500F, -7.1558F, 2.4000F, 12.3900F, 7.3058F)
            .texOffs(0, 0).addBox(51.7231F, -11.1500F, 0.0000F, 2.4000F, 12.3900F, 7.3058F)
            .texOffs(64, 0).addBox(53.1231F, -11.1500F, -4.5000F, 2.4000F, 2.0000F, 9.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-45.4846F, -0.4519F, -2.2692F, 1.0000F, 0.8500F, 4.6884F)
            .texOffs(0, 36).addBox(-34.9000F, 0.4571F, -5.7653F, 1.0000F, 0.8500F, 11.6806F)
            .texOffs(0, 36).addBox(-24.3154F, 1.0938F, -9.1129F, 1.0000F, 0.8500F, 9.2629F)
            .texOffs(0, 36).addBox(-24.3154F, 1.0938F, 0.0000F, 1.0000F, 0.8500F, 9.2629F)
            .texOffs(0, 36).addBox(-13.7308F, 1.4734F, -12.2605F, 1.0000F, 0.8500F, 12.4105F)
            .texOffs(0, 36).addBox(-13.7308F, 1.4734F, 0.0000F, 1.0000F, 0.8500F, 12.4105F)
            .texOffs(0, 36).addBox(-3.1462F, 1.6196F, -15.0850F, 1.0000F, 0.8500F, 10.2066F)
            .texOffs(0, 36).addBox(-3.1462F, 1.6196F, -5.0283F, 1.0000F, 0.8500F, 10.2066F)
            .texOffs(0, 36).addBox(-3.1462F, 1.6196F, 5.0283F, 1.0000F, 0.8500F, 10.2066F)
            .texOffs(0, 36).addBox(7.4385F, 1.5734F, -14.5497F, 1.0000F, 0.8500F, 9.8498F)
            .texOffs(0, 36).addBox(7.4385F, 1.5734F, -4.8499F, 1.0000F, 0.8500F, 9.8498F)
            .texOffs(0, 36).addBox(7.4385F, 1.5734F, 4.8499F, 1.0000F, 0.8500F, 9.8498F)
            .texOffs(0, 36).addBox(18.0231F, 1.3146F, -12.5401F, 1.0000F, 0.8500F, 12.6901F)
            .texOffs(0, 36).addBox(18.0231F, 1.3146F, 0.0000F, 1.0000F, 0.8500F, 12.6901F)
            .texOffs(0, 36).addBox(28.6077F, 0.8086F, -10.3671F, 1.0000F, 0.8500F, 10.5171F)
            .texOffs(0, 36).addBox(28.6077F, 0.8086F, 0.0000F, 1.0000F, 0.8500F, 10.5171F)
            .texOffs(0, 36).addBox(39.1923F, 0.0374F, -8.0805F, 1.0000F, 0.8500F, 8.2305F)
            .texOffs(0, 36).addBox(39.1923F, 0.0374F, 0.0000F, 1.0000F, 0.8500F, 8.2305F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -11.6850F, 2.4875F, 0.0000F, -0.3381F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4550F, -0.7500F, -2.0500F, 6.9100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2328F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-50.2769F, -11.6850F, -2.4875F, 0.0000F, 0.3381F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4550F, -0.7500F, 0.0000F, 6.9100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2328F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -10.4250F, 4.3295F, 0.0000F, -0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4487F, -0.7500F, -2.0500F, 6.8975F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2095F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -10.4250F, -4.3295F, 0.0000F, 0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4487F, -0.7500F, 0.0000F, 6.8975F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2095F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -9.3250F, 4.4495F, 0.0000F, -0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5189F, -0.4500F, -0.5000F, 5.0377F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2095F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.9846F, -9.3250F, -4.4495F, 0.0000F, 0.3317F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5189F, -0.4500F, 0.0000F, 5.0377F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2095F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -9.3050F, 6.1319F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4421F, -0.7500F, -2.0500F, 6.8843F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1859F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -9.3050F, -6.1319F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4421F, -0.7500F, 0.0000F, 6.8843F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1859F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -8.2050F, 6.2519F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5129F, -0.4500F, -0.5000F, 5.0258F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1859F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.6923F, -8.2050F, -6.2519F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5129F, -0.4500F, 0.0000F, 5.0258F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1859F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -8.3250F, 7.8915F, 0.0000F, -0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4351F, -0.7500F, -2.0500F, 6.8701F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -8.3250F, -7.8915F, 0.0000F, 0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4351F, -0.7500F, 0.0000F, 6.8701F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -7.2250F, 8.0115F, 0.0000F, -0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5066F, -0.4500F, -0.5000F, 5.0131F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4000F, -7.2250F, -8.0115F, 0.0000F, 0.3172F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5066F, -0.4500F, 0.0000F, 5.0131F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -7.4850F, 9.6038F, 0.0000F, -0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4274F, -0.7500F, -2.0500F, 6.8548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1377F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -7.4850F, -9.6038F, 0.0000F, 0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4274F, -0.7500F, 0.0000F, 6.8548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1377F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -6.3850F, 9.7238F, 0.0000F, -0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4997F, -0.4500F, -0.5000F, 4.9993F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1377F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.1077F, -6.3850F, -9.7238F, 0.0000F, 0.3087F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4997F, -0.4500F, 0.0000F, 4.9993F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1377F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -6.7850F, 11.2630F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4190F, -0.7500F, -2.0500F, 6.8379F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -6.7850F, -11.2630F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4190F, -0.7500F, 0.0000F, 6.8379F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -5.6850F, 11.3830F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4921F, -0.4500F, -0.5000F, 4.9841F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.8154F, -5.6850F, -11.3830F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4921F, -0.4500F, 0.0000F, 4.9841F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -6.2250F, 12.8606F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4093F, -0.7500F, -2.0500F, 6.8186F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0886F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -6.2250F, -12.8606F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4093F, -0.7500F, 0.0000F, 6.8186F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0886F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -5.1250F, 12.9806F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4834F, -0.4500F, -0.5000F, 4.9668F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0886F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.5231F, -5.1250F, -12.9806F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4834F, -0.4500F, 0.0000F, 4.9668F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0886F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -5.8050F, 14.3831F, 0.0000F, -0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3978F, -0.7500F, -2.0500F, 6.7956F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0636F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -5.8050F, -14.3831F, 0.0000F, 0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3978F, -0.7500F, 0.0000F, 6.7956F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0636F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -4.7050F, 14.5031F, 0.0000F, -0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4730F, -0.4500F, -0.5000F, 4.9460F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0636F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.2308F, -4.7050F, -14.5031F, 0.0000F, 0.2728F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4730F, -0.4500F, 0.0000F, 4.9460F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0636F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -5.5250F, 15.8058F, 0.0000F, -0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3827F, -0.7500F, -2.0500F, 6.7653F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0384F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -5.5250F, -15.8058F, 0.0000F, 0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3827F, -0.7500F, 0.0000F, 6.7653F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0384F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -4.4250F, 15.9258F, 0.0000F, -0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4594F, -0.4500F, -0.5000F, 4.9188F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0384F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.9385F, -4.4250F, -15.9258F, 0.0000F, 0.2523F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4594F, -0.4500F, 0.0000F, 4.9188F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0384F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -5.3850F, 17.0455F, 0.0000F, -0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3543F, -0.7500F, -2.0500F, 6.7085F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -5.3850F, -17.0455F, 0.0000F, 0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3543F, -0.7500F, 0.0000F, 6.7085F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -4.2850F, 17.1655F, 0.0000F, -0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4338F, -0.4500F, -0.5000F, 4.8677F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6462F, -4.2850F, -17.1655F, 0.0000F, 0.2077F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4338F, -0.4500F, 0.0000F, 4.8677F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -5.3800F, 17.2307F, 0.0000F, 0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3222F, -0.7500F, -2.0500F, 6.6445F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0112F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -5.3800F, -17.2307F, 0.0000F, -0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3222F, -0.7500F, 0.0000F, 6.6445F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0112F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -4.2800F, 17.3507F, 0.0000F, 0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4050F, -0.4500F, -0.5000F, 4.8100F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0112F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6462F, -4.2800F, -17.3507F, 0.0000F, -0.1398F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4050F, -0.4500F, 0.0000F, 4.8100F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0112F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -5.5000F, 16.4018F, 0.0000F, 0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3352F, -0.7500F, -2.0500F, 6.6705F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -5.5000F, -16.4018F, 0.0000F, -0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3352F, -0.7500F, 0.0000F, 6.6705F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -4.4000F, 16.5218F, 0.0000F, 0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11_0_trim_sp_11 = rootPart_0_hull_7_gunwale_44_trim_sy_11.addOrReplaceChild("trim_sp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4167F, -0.4500F, -0.5000F, 4.8334F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(7.9385F, -4.4000F, -16.5218F, 0.0000F, -0.1708F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11_0_trim_pp_11 = rootPart_0_hull_7_gunwale_45_trim_py_11.addOrReplaceChild("trim_pp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4167F, -0.4500F, 0.0000F, 4.8334F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -5.7400F, 15.4490F, 0.0000F, 0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_46_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3423F, -0.7500F, -2.0500F, 6.6846F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0557F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -5.7400F, -15.4490F, 0.0000F, -0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_47_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3423F, -0.7500F, 0.0000F, 6.6846F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0557F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -4.6400F, 15.5690F, 0.0000F, 0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12_0_trim_sp_12 = rootPart_0_hull_7_gunwale_48_trim_sy_12.addOrReplaceChild("trim_sp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4231F, -0.4500F, -0.5000F, 4.8461F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0557F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(13.2308F, -4.6400F, -15.5690F, 0.0000F, -0.1854F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12_0_trim_pp_12 = rootPart_0_hull_7_gunwale_49_trim_py_12.addOrReplaceChild("trim_pp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4231F, -0.4500F, 0.0000F, 4.8461F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0557F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -6.1000F, 14.4274F, 0.0000F, 0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_50_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3478F, -0.7500F, -2.0500F, 6.6956F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -6.1000F, -14.4274F, 0.0000F, -0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_51_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3478F, -0.7500F, 0.0000F, 6.6956F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -5.0000F, 14.5474F, 0.0000F, 0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13_0_trim_sp_13 = rootPart_0_hull_7_gunwale_52_trim_sy_13.addOrReplaceChild("trim_sp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4280F, -0.4500F, -0.5000F, 4.8560F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.5231F, -5.0000F, -14.5474F, 0.0000F, -0.1960F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13_0_trim_pp_13 = rootPart_0_hull_7_gunwale_53_trim_py_13.addOrReplaceChild("trim_pp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4280F, -0.4500F, 0.0000F, 4.8560F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -6.5800F, 13.3534F, 0.0000F, 0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_54_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3524F, -0.7500F, -2.0500F, 6.7049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0996F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -6.5800F, -13.3534F, 0.0000F, -0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_55_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3524F, -0.7500F, 0.0000F, 6.7049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0996F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -5.4800F, 13.4734F, 0.0000F, 0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14_0_trim_sp_14 = rootPart_0_hull_7_gunwale_56_trim_sy_14.addOrReplaceChild("trim_sp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4322F, -0.4500F, -0.5000F, 4.8644F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0996F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(23.8154F, -5.4800F, -13.4734F, 0.0000F, -0.2045F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14_0_trim_pp_14 = rootPart_0_hull_7_gunwale_57_trim_py_14.addOrReplaceChild("trim_pp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4322F, -0.4500F, 0.0000F, 4.8644F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0996F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -7.1800F, 12.2359F, 0.0000F, 0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_58_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3566F, -0.7500F, -2.0500F, 6.7132F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1213F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -7.1800F, -12.2359F, 0.0000F, -0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_59_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3566F, -0.7500F, 0.0000F, 6.7132F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1213F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -6.0800F, 12.3559F, 0.0000F, 0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15_0_trim_sp_15 = rootPart_0_hull_7_gunwale_60_trim_sy_15.addOrReplaceChild("trim_sp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4359F, -0.4500F, -0.5000F, 4.8719F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1213F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(29.1077F, -6.0800F, -12.3559F, 0.0000F, -0.2117F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15_0_trim_pp_15 = rootPart_0_hull_7_gunwale_61_trim_py_15.addOrReplaceChild("trim_pp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4359F, -0.4500F, 0.0000F, 4.8719F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1213F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -7.9000F, 11.0804F, 0.0000F, 0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_62_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3604F, -0.7500F, -2.0500F, 6.7208F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1429F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -7.9000F, -11.0804F, 0.0000F, -0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_63_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3604F, -0.7500F, 0.0000F, 6.7208F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1429F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -6.8000F, 11.2004F, 0.0000F, 0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16_0_trim_sp_16 = rootPart_0_hull_7_gunwale_64_trim_sy_16.addOrReplaceChild("trim_sp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4394F, -0.4500F, -0.5000F, 4.8787F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1429F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4000F, -6.8000F, -11.2004F, 0.0000F, -0.2182F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16_0_trim_pp_16 = rootPart_0_hull_7_gunwale_65_trim_py_16.addOrReplaceChild("trim_pp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4394F, -0.4500F, 0.0000F, 4.8787F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1429F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -8.7400F, 9.8908F, 0.0000F, 0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_66_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3640F, -0.7500F, -2.0500F, 6.7280F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1643F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -8.7400F, -9.8908F, 0.0000F, -0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_67_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3640F, -0.7500F, 0.0000F, 6.7280F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1643F));
        PartDefinition rootPart_0_hull_7_gunwale_68_trim_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -7.6400F, 10.0108F, 0.0000F, 0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_68_trim_sy_17_0_trim_sp_17 = rootPart_0_hull_7_gunwale_68_trim_sy_17.addOrReplaceChild("trim_sp_17", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4426F, -0.4500F, -0.5000F, 4.8852F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1643F));
        PartDefinition rootPart_0_hull_7_gunwale_69_trim_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(39.6923F, -7.6400F, -10.0108F, 0.0000F, -0.2240F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_69_trim_py_17_0_trim_pp_17 = rootPart_0_hull_7_gunwale_69_trim_py_17.addOrReplaceChild("trim_pp_17", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4426F, -0.4500F, 0.0000F, 4.8852F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1643F));
        PartDefinition rootPart_0_hull_7_gunwale_70_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -9.7000F, 8.6699F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_70_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_70_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3674F, -0.7500F, -2.0500F, 6.7347F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1855F));
        PartDefinition rootPart_0_hull_7_gunwale_71_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -9.7000F, -8.6699F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_71_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_71_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3674F, -0.7500F, 0.0000F, 6.7347F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1855F));
        PartDefinition rootPart_0_hull_7_gunwale_72_trim_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -8.6000F, 8.7899F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_72_trim_sy_18_0_trim_sp_18 = rootPart_0_hull_7_gunwale_72_trim_sy_18.addOrReplaceChild("trim_sp_18", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4456F, -0.4500F, -0.5000F, 4.8912F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1855F));
        PartDefinition rootPart_0_hull_7_gunwale_73_trim_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(44.9846F, -8.6000F, -8.7899F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_73_trim_py_18_0_trim_pp_18 = rootPart_0_hull_7_gunwale_73_trim_py_18.addOrReplaceChild("trim_pp_18", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4456F, -0.4500F, 0.0000F, 4.8912F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1855F));
        PartDefinition rootPart_0_hull_7_gunwale_74_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -10.7800F, 7.4198F, 0.0000F, 0.2345F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_74_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_74_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3706F, -0.7500F, -2.0500F, 6.7412F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2065F));
        PartDefinition rootPart_0_hull_7_gunwale_75_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(50.2769F, -10.7800F, -7.4198F, 0.0000F, -0.2345F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_75_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_75_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3706F, -0.7500F, 0.0000F, 6.7412F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2065F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-41.2800F, -0.7000F, -5.5828F, 7.2300F, 1.3500F, 11.3156F)
            .texOffs(64, 0).addBox(-34.4000F, -0.7000F, -7.7858F, 7.2300F, 1.3500F, 7.9358F)
            .texOffs(64, 0).addBox(-34.4000F, -0.7000F, 0.0000F, 7.2300F, 1.3500F, 7.9358F)
            .texOffs(64, 0).addBox(-27.5200F, -0.7000F, -9.9161F, 7.2300F, 1.3500F, 10.0661F)
            .texOffs(64, 0).addBox(-27.5200F, -0.7000F, 0.0000F, 7.2300F, 1.3500F, 10.0661F)
            .texOffs(64, 0).addBox(-20.6400F, -0.7000F, -11.9559F, 7.2300F, 1.3500F, 12.1059F)
            .texOffs(64, 0).addBox(-20.6400F, -0.7000F, 0.0000F, 7.2300F, 1.3500F, 12.1059F)
            .texOffs(64, 0).addBox(-13.7600F, -0.7000F, -13.8738F, 7.2300F, 1.3500F, 9.3992F)
            .texOffs(64, 0).addBox(-13.7600F, -0.7000F, -4.6246F, 7.2300F, 1.3500F, 9.3992F)
            .texOffs(64, 0).addBox(-13.7600F, -0.7000F, 4.6246F, 7.2300F, 1.3500F, 9.3992F)
            .texOffs(64, 0).addBox(-6.8800F, -0.7000F, -15.5948F, 7.2300F, 1.3500F, 10.5466F)
            .texOffs(64, 0).addBox(-6.8800F, -0.7000F, -5.1983F, 7.2300F, 1.3500F, 10.5466F)
            .texOffs(64, 0).addBox(-6.8800F, -0.7000F, 5.1983F, 7.2300F, 1.3500F, 10.5466F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, -15.8205F, 7.2300F, 1.3500F, 10.6970F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, -5.2735F, 7.2300F, 1.3500F, 10.6970F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, 5.2735F, 7.2300F, 1.3500F, 10.6970F)
            .texOffs(64, 0).addBox(6.8800F, -0.7000F, -14.6720F, 7.2300F, 1.3500F, 9.9313F)
            .texOffs(64, 0).addBox(6.8800F, -0.7000F, -4.8907F, 7.2300F, 1.3500F, 9.9313F)
            .texOffs(64, 0).addBox(6.8800F, -0.7000F, 4.8907F, 7.2300F, 1.3500F, 9.9313F)
            .texOffs(64, 0).addBox(13.7600F, -0.7000F, -13.3921F, 7.2300F, 1.3500F, 9.0781F)
            .texOffs(64, 0).addBox(13.7600F, -0.7000F, -4.4640F, 7.2300F, 1.3500F, 9.0781F)
            .texOffs(64, 0).addBox(13.7600F, -0.7000F, 4.4640F, 7.2300F, 1.3500F, 9.0781F)
            .texOffs(64, 0).addBox(20.6400F, -0.7000F, -12.0309F, 7.2300F, 1.3500F, 8.1706F)
            .texOffs(64, 0).addBox(20.6400F, -0.7000F, -4.0103F, 7.2300F, 1.3500F, 8.1706F)
            .texOffs(64, 0).addBox(20.6400F, -0.7000F, 4.0103F, 7.2300F, 1.3500F, 8.1706F)
            .texOffs(64, 0).addBox(27.5200F, -0.7000F, -10.6094F, 7.2300F, 1.3500F, 10.7594F)
            .texOffs(64, 0).addBox(27.5200F, -0.7000F, 0.0000F, 7.2300F, 1.3500F, 10.7594F)
            .texOffs(64, 0).addBox(34.4000F, -0.7000F, -9.1392F, 7.2300F, 1.3500F, 9.2892F)
            .texOffs(64, 0).addBox(34.4000F, -0.7000F, 0.0000F, 7.2300F, 1.3500F, 9.2892F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-30.0785F, -3.0600F, -8.3322F, 3.0000F, 1.0000F, 8.4822F)
            .texOffs(64, 0).addBox(-30.0785F, -3.0600F, 0.0000F, 3.0000F, 1.0000F, 8.4822F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-15.7892F, -3.0600F, -12.5848F, 3.0000F, 1.0000F, 12.7348F)
            .texOffs(64, 0).addBox(-15.7892F, -3.0600F, 0.0000F, 3.0000F, 1.0000F, 12.7348F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-1.5000F, -3.0600F, -16.0731F, 3.0000F, 1.0000F, 10.8654F)
            .texOffs(64, 0).addBox(-1.5000F, -3.0600F, -5.3577F, 3.0000F, 1.0000F, 10.8654F)
            .texOffs(64, 0).addBox(-1.5000F, -3.0600F, 5.3577F, 3.0000F, 1.0000F, 10.8654F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(12.7892F, -3.0600F, -13.7453F, 3.0000F, 1.0000F, 13.8953F)
            .texOffs(64, 0).addBox(12.7892F, -3.0600F, 0.0000F, 3.0000F, 1.0000F, 13.8953F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(27.0785F, -3.0600F, -10.9074F, 3.0000F, 1.0000F, 11.0574F)
            .texOffs(64, 0).addBox(27.0785F, -3.0600F, 0.0000F, 3.0000F, 1.0000F, 11.0574F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -17.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-23.2862F, -6.9052F, -12.0565F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-23.2862F, -6.9052F, 12.0565F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -17.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(0.0000F, -5.5500F, -18.1731F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(0.0000F, -5.5500F, 18.1731F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -17.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(23.2862F, -6.7116F, -14.0914F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(23.2862F, -6.7116F, 14.0914F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(51.7231F, -2.2500F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create()
            .texOffs(48, 36).addBox(2.4254F, -23.9500F, -16.6103F, 1.5000F, 20.1784F, 1.5000F)
            .texOffs(48, 36).addBox(2.4254F, -23.9500F, 15.1103F, 1.5000F, 20.1784F, 1.5000F)
            .texOffs(0, 36).addBox(2.4754F, -24.5500F, -16.5603F, 1.4000F, 1.2000F, 11.1902F)
            .texOffs(0, 36).addBox(2.4754F, -24.5500F, -5.5201F, 1.4000F, 1.2000F, 11.1902F)
            .texOffs(0, 36).addBox(2.4754F, -24.5500F, 5.5201F, 1.4000F, 1.2000F, 11.1902F)
            .texOffs(0, 36).addBox(2.5754F, -27.5500F, -10.3742F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(2.5754F, -27.5500F, 9.1742F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(48, 36).addBox(20.4192F, -23.9500F, -13.3651F, 1.5000F, 19.2400F, 1.5000F)
            .texOffs(48, 36).addBox(20.4192F, -23.9500F, 11.8651F, 1.5000F, 19.2400F, 1.5000F)
            .texOffs(0, 36).addBox(20.4692F, -24.5500F, -13.3151F, 1.4000F, 1.2000F, 13.4651F)
            .texOffs(0, 36).addBox(20.4692F, -24.5500F, 0.0000F, 1.4000F, 1.2000F, 13.4651F)
            .texOffs(0, 36).addBox(20.5692F, -27.5500F, -8.2648F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(20.5692F, -27.5500F, 7.0648F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(48, 36).addBox(38.4131F, -23.9500F, -9.6016F, 1.5000F, 18.2000F, 1.5000F)
            .texOffs(48, 36).addBox(38.4131F, -23.9500F, 8.1016F, 1.5000F, 18.2000F, 1.5000F)
            .texOffs(0, 36).addBox(38.4631F, -24.5500F, -9.5516F, 1.4000F, 1.2000F, 9.7016F)
            .texOffs(0, 36).addBox(38.4631F, -24.5500F, 0.0000F, 1.4000F, 1.2000F, 9.7016F)
            .texOffs(0, 36).addBox(38.5631F, -27.5500F, -5.8186F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(38.5631F, -27.5500F, 4.6186F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(3.1754F, -29.7500F, -1.2000F, 9.3969F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(12.1723F, -29.7500F, -1.2000F, 9.3969F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(21.1692F, -29.7500F, -1.2000F, 9.3969F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(30.1662F, -29.7500F, -1.2000F, 9.3969F, 1.4000F, 2.4000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_0_roof_p_0 = rootPart_5_canopy.addOrReplaceChild("roof_p_0", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(3.1754F, -28.3500F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_1_roof_s_0 = rootPart_5_canopy.addOrReplaceChild("roof_s_0", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(3.1754F, -28.3500F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_2_roof_p_1 = rootPart_5_canopy.addOrReplaceChild("roof_p_1", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(12.1723F, -28.3500F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_3_roof_s_1 = rootPart_5_canopy.addOrReplaceChild("roof_s_1", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(12.1723F, -28.3500F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_4_roof_p_2 = rootPart_5_canopy.addOrReplaceChild("roof_p_2", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(21.1692F, -28.3500F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_5_roof_s_2 = rootPart_5_canopy.addOrReplaceChild("roof_s_2", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(21.1692F, -28.3500F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_6_roof_p_3 = rootPart_5_canopy.addOrReplaceChild("roof_p_3", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(30.1662F, -28.3500F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_7_roof_s_3 = rootPart_5_canopy.addOrReplaceChild("roof_s_3", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 9.5469F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(30.1662F, -28.3500F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-9.5262F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(8.4677F, -0.7000F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-15.8769F, -0.7000F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(14.8185F, -0.7000F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
