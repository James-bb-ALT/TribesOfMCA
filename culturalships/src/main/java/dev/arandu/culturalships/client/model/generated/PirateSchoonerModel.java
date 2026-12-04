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

public final class PirateSchoonerModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "pirate_schooner"), "main");

    public PirateSchoonerModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3487F, -0.3000F, -0.6000F, 6.6974F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-53.7846F, 2.1193F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3447F, -0.3000F, -0.6777F, 6.6893F, 2.0000F, 1.3554F), PartPose.offsetAndRotation(-48.1231F, 2.7194F, 0.0000F, 0.0000F, 0.0000F, 0.0989F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3412F, -0.3000F, -1.0627F, 6.6824F, 2.0000F, 2.1253F), PartPose.offsetAndRotation(-42.4615F, 3.2436F, 0.0000F, 0.0000F, 0.0000F, 0.0857F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3383F, -0.3000F, -1.4000F, 6.6766F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-36.8000F, 3.6933F, 0.0000F, 0.0000F, 0.0000F, 0.0728F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3359F, -0.3000F, -1.4000F, 6.6718F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-31.1385F, 4.0700F, 0.0000F, 0.0000F, 0.0000F, 0.0601F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3340F, -0.3000F, -1.4000F, 6.6680F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-25.4769F, 4.3755F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3326F, -0.3000F, -1.4000F, 6.6652F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-19.8154F, 4.6120F, 0.0000F, 0.0000F, 0.0000F, 0.0358F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3316F, -0.3000F, -1.4000F, 6.6632F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-14.1538F, 4.7822F, 0.0000F, 0.0000F, 0.0000F, 0.0243F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3310F, -0.3000F, -1.4000F, 6.6621F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-8.4923F, 4.8894F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3308F, -0.3000F, -1.4000F, 6.6616F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-2.8308F, 4.9388F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3308F, -0.3000F, -1.4000F, 6.6616F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(2.8308F, 4.9388F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3310F, -0.3000F, -1.4000F, 6.6621F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(8.4923F, 4.8894F, 0.0000F, 0.0000F, 0.0000F, -0.0135F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3316F, -0.3000F, -1.4000F, 6.6632F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(14.1538F, 4.7822F, 0.0000F, 0.0000F, 0.0000F, -0.0243F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3326F, -0.3000F, -1.4000F, 6.6652F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(19.8154F, 4.6120F, 0.0000F, 0.0000F, 0.0000F, -0.0358F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3340F, -0.3000F, -1.4000F, 6.6680F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(25.4769F, 4.3755F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3359F, -0.3000F, -1.4000F, 6.6718F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(31.1385F, 4.0700F, 0.0000F, 0.0000F, 0.0000F, -0.0601F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3383F, -0.3000F, -1.4000F, 6.6766F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(36.8000F, 3.6933F, 0.0000F, 0.0000F, 0.0000F, -0.0728F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3412F, -0.3000F, -1.4000F, 6.6824F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(42.4615F, 3.2436F, 0.0000F, 0.0000F, 0.0000F, -0.0857F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3447F, -0.3000F, -1.4000F, 6.6893F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(48.1231F, 2.7194F, 0.0000F, 0.0000F, 0.0000F, -0.0989F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3487F, -0.3000F, -1.2328F, 6.6974F, 2.0000F, 2.4656F), PartPose.offsetAndRotation(53.7846F, 2.1193F, 0.0000F, 0.0000F, 0.0000F, -0.1123F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3987F, -1.1500F, -0.4000F, 6.7974F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-53.7846F, 2.1193F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, 2.1193F, -1.2861F, 0.0000F, 0.3817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5503F, -1.3500F, 0.0000F, 7.1005F, 1.6000F, 1.2681F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1043F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, 2.1193F, 1.2861F, 0.0000F, -0.3817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5503F, -1.3500F, -1.2681F, 7.1005F, 1.6000F, 1.2681F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1043F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3947F, -1.1500F, -2.1648F, 6.7893F, 1.5500F, 4.4796F), PartPose.offsetAndRotation(-48.1231F, 2.7194F, 0.0000F, 0.0000F, 0.0000F, 0.0989F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, 2.7194F, -3.5150F, 0.0000F, 0.3684F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5344F, -1.3500F, 0.0000F, 7.0687F, 1.6000F, 2.3825F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0923F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, 2.7194F, 3.5150F, 0.0000F, -0.3684F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5344F, -1.3500F, -2.3825F, 7.0687F, 1.6000F, 2.3825F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0923F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3912F, -1.1500F, -4.3503F, 6.7824F, 1.5500F, 8.8505F), PartPose.offsetAndRotation(-42.4615F, 3.2436F, 0.0000F, 0.0000F, 0.0000F, 0.0857F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, 3.2436F, -5.6536F, 0.0000F, 0.3539F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5178F, -1.3500F, 0.0000F, 7.0356F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, 3.2436F, 5.6536F, 0.0000F, -0.3539F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5178F, -1.3500F, -2.5500F, 7.0356F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3883F, -1.1500F, -6.4420F, 6.7766F, 1.5500F, 6.5920F)
            .texOffs(64, 0).addBox(-3.3883F, -1.1500F, 0.0000F, 6.7766F, 1.5500F, 6.5920F), PartPose.offsetAndRotation(-36.8000F, 3.6933F, 0.0000F, 0.0000F, 0.0000F, 0.0728F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, 3.6933F, -7.6942F, 0.0000F, 0.3379F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5005F, -1.3500F, 0.0000F, 7.0009F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0687F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, 3.6933F, 7.6942F, 0.0000F, -0.3379F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5005F, -1.3500F, -2.5500F, 7.0009F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0687F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3859F, -1.1500F, -8.4314F, 6.7718F, 1.5500F, 8.5814F)
            .texOffs(64, 0).addBox(-3.3859F, -1.1500F, 0.0000F, 6.7718F, 1.5500F, 8.5814F), PartPose.offsetAndRotation(-31.1385F, 4.0700F, 0.0000F, 0.0000F, 0.0000F, 0.0601F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, 4.0700F, -9.6270F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4822F, -1.3500F, 0.0000F, 6.9643F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0570F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, 4.0700F, 9.6270F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4822F, -1.3500F, -2.5500F, 6.9643F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0570F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3840F, -1.1500F, -10.3077F, 6.7680F, 1.5500F, 10.4577F)
            .texOffs(64, 0).addBox(-3.3840F, -1.1500F, 0.0000F, 6.7680F, 1.5500F, 10.4577F), PartPose.offsetAndRotation(-25.4769F, 4.3755F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, 4.3755F, -11.4396F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4627F, -1.3500F, 0.0000F, 6.9255F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0456F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, 4.3755F, 11.4396F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4627F, -1.3500F, -2.5500F, 6.9255F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0456F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, -12.0564F, 6.7652F, 1.5500F, 8.1876F)
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, -4.0188F, 6.7652F, 1.5500F, 8.1876F)
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, 4.0188F, 6.7652F, 1.5500F, 8.1876F), PartPose.offsetAndRotation(-19.8154F, 4.6120F, 0.0000F, 0.0000F, 0.0000F, 0.0358F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, 4.6120F, -13.1144F, 0.0000F, 0.2756F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4418F, -1.3500F, 0.0000F, 6.8836F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0344F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, 4.6120F, 13.1144F, 0.0000F, -0.2756F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4418F, -1.3500F, -2.5500F, 6.8836F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0344F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, -13.6574F, 6.7632F, 1.5500F, 9.2549F)
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, -4.5525F, 6.7632F, 1.5500F, 9.2549F)
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, 4.5525F, 6.7632F, 1.5500F, 9.2549F), PartPose.offsetAndRotation(-14.1538F, 4.7822F, 0.0000F, 0.0000F, 0.0000F, 0.0243F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, 4.7822F, -14.6260F, 0.0000F, 0.2461F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4187F, -1.3500F, 0.0000F, 6.8374F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0236F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, 4.7822F, 14.6260F, 0.0000F, -0.2461F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4187F, -1.3500F, -2.5500F, 6.8374F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0236F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, -15.0795F, 6.7621F, 1.5500F, 10.2030F)
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, -5.0265F, 6.7621F, 1.5500F, 10.2030F)
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, 5.0265F, 6.7621F, 1.5500F, 10.2030F), PartPose.offsetAndRotation(-8.4923F, 4.8894F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, 4.8894F, -15.9300F, 0.0000F, 0.2065F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3922F, -1.3500F, 0.0000F, 6.7844F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0133F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, 4.8894F, 15.9300F, 0.0000F, -0.2065F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3922F, -1.3500F, -2.5500F, 6.7844F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0133F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, -16.2654F, 6.7616F, 1.5500F, 10.9936F)
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, -5.4218F, 6.7616F, 1.5500F, 10.9936F)
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, 5.4218F, 6.7616F, 1.5500F, 10.9936F), PartPose.offsetAndRotation(-2.8308F, 4.9388F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, 4.9388F, -16.9057F, 0.0000F, 0.1344F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3565F, -1.3500F, 0.0000F, 6.7131F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, 4.9388F, 16.9057F, 0.0000F, -0.1344F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3565F, -1.3500F, -2.5500F, 6.7131F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, -16.5139F, 6.7616F, 1.5500F, 11.1593F)
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, -5.5046F, 6.7616F, 1.5500F, 11.1593F)
            .texOffs(64, 0).addBox(-3.3808F, -1.1500F, 5.5046F, 6.7616F, 1.5500F, 11.1593F), PartPose.offsetAndRotation(2.8308F, 4.9388F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, 4.9388F, -17.0299F, 0.0000F, -0.0911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3425F, -1.3500F, 0.0000F, 6.6851F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, 4.9388F, 17.0299F, 0.0000F, 0.0911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3425F, -1.3500F, -2.5500F, 6.6851F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0039F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, -15.7129F, 6.7621F, 1.5500F, 10.6253F)
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, -5.2376F, 6.7621F, 1.5500F, 10.6253F)
            .texOffs(64, 0).addBox(-3.3810F, -1.1500F, 5.2376F, 6.7621F, 1.5500F, 10.6253F), PartPose.offsetAndRotation(8.4923F, 4.8894F, 0.0000F, 0.0000F, 0.0000F, -0.0135F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, 4.8894F, -16.3709F, 0.0000F, -0.1405F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3590F, -1.3500F, 0.0000F, 6.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0134F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, 4.8894F, 16.3709F, 0.0000F, 0.1405F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3590F, -1.3500F, -2.5500F, 6.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0134F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, -14.7525F, 6.7632F, 1.5500F, 9.9850F)
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, -4.9175F, 6.7632F, 1.5500F, 9.9850F)
            .texOffs(64, 0).addBox(-3.3816F, -1.1500F, 4.9175F, 6.7632F, 1.5500F, 9.9850F), PartPose.offsetAndRotation(14.1538F, 4.7822F, 0.0000F, 0.0000F, 0.0000F, -0.0243F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, 4.7822F, -15.4902F, 0.0000F, -0.1680F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3712F, -1.3500F, 0.0000F, 6.7424F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0240F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, 4.7822F, 15.4902F, 0.0000F, 0.1680F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3712F, -1.3500F, -2.5500F, 6.7424F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0240F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, -13.6711F, 6.7652F, 1.5500F, 9.2641F)
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, -4.5570F, 6.7652F, 1.5500F, 9.2641F)
            .texOffs(64, 0).addBox(-3.3826F, -1.1500F, 4.5570F, 6.7652F, 1.5500F, 9.2641F), PartPose.offsetAndRotation(19.8154F, 4.6120F, 0.0000F, 0.0000F, 0.0000F, -0.0358F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, 4.6120F, -14.4693F, 0.0000F, -0.1887F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3819F, -1.3500F, 0.0000F, 6.7639F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0351F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, 4.6120F, 14.4693F, 0.0000F, 0.1887F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3819F, -1.3500F, -2.5500F, 6.7639F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0351F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3840F, -1.1500F, -12.4900F, 6.7680F, 1.5500F, 8.4767F)
            .texOffs(64, 0).addBox(-3.3840F, -1.1500F, -4.1633F, 6.7680F, 1.5500F, 8.4767F)
            .texOffs(64, 0).addBox(-3.3840F, -1.1500F, 4.1633F, 6.7680F, 1.5500F, 8.4767F), PartPose.offsetAndRotation(25.4769F, 4.3755F, 0.0000F, 0.0000F, 0.0000F, -0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, 4.3755F, -13.3381F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3917F, -1.3500F, 0.0000F, 6.7834F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, 4.3755F, 13.3381F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3917F, -1.3500F, -2.5500F, 6.7834F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3859F, -1.1500F, -11.2228F, 6.7718F, 1.5500F, 11.3728F)
            .texOffs(64, 0).addBox(-3.3859F, -1.1500F, 0.0000F, 6.7718F, 1.5500F, 11.3728F), PartPose.offsetAndRotation(31.1385F, 4.0700F, 0.0000F, 0.0000F, 0.0000F, -0.0601F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, 4.0700F, -12.1139F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4008F, -1.3500F, 0.0000F, 6.8016F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0586F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, 4.0700F, 12.1139F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4008F, -1.3500F, -2.5500F, 6.8016F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0586F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3883F, -1.1500F, -9.8791F, 6.7766F, 1.5500F, 10.0291F)
            .texOffs(64, 0).addBox(-3.3883F, -1.1500F, 0.0000F, 6.7766F, 1.5500F, 10.0291F), PartPose.offsetAndRotation(36.8000F, 3.6933F, 0.0000F, 0.0000F, 0.0000F, -0.0728F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, 3.6933F, -10.8085F, 0.0000F, -0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4094F, -1.3500F, 0.0000F, 6.8188F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0708F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, 3.6933F, 10.8085F, 0.0000F, 0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4094F, -1.3500F, -2.5500F, 6.8188F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0708F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3912F, -1.1500F, -8.4664F, 6.7824F, 1.5500F, 8.6164F)
            .texOffs(64, 0).addBox(-3.3912F, -1.1500F, 0.0000F, 6.7824F, 1.5500F, 8.6164F), PartPose.offsetAndRotation(42.4615F, 3.2436F, 0.0000F, 0.0000F, 0.0000F, -0.0857F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, 3.2436F, -9.4302F, 0.0000F, -0.2445F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4176F, -1.3500F, 0.0000F, 6.8351F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0832F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, 3.2436F, 9.4302F, 0.0000F, 0.2445F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4176F, -1.3500F, -2.5500F, 6.8351F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0832F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3947F, -1.1500F, -6.9903F, 6.7893F, 1.5500F, 7.1403F)
            .texOffs(64, 0).addBox(-3.3947F, -1.1500F, 0.0000F, 6.7893F, 1.5500F, 7.1403F), PartPose.offsetAndRotation(48.1231F, 2.7194F, 0.0000F, 0.0000F, 0.0000F, -0.0989F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, 2.7194F, -7.9858F, 0.0000F, -0.2550F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4254F, -1.3500F, 0.0000F, 6.8508F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0957F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, 2.7194F, 7.9858F, 0.0000F, 0.2550F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4254F, -1.3500F, -2.5500F, 6.8508F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0957F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3987F, -1.1500F, -5.6925F, 6.7974F, 1.5500F, 11.5350F), PartPose.offsetAndRotation(53.7846F, 2.1193F, 0.0000F, 0.0000F, 0.0000F, -0.1123F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, 2.1193F, -6.5989F, 0.0000F, -0.2253F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4042F, -1.3500F, 0.0000F, 6.8084F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1095F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, 2.1193F, 6.5989F, 0.0000F, 0.2253F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4042F, -1.3500F, -2.5500F, 6.8084F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1095F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-26.5108F, -4.9034F, -12.8320F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(23.3108F, -4.9905F, -14.6684F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -10.7072F, -1.4648F, 0.0000F, 0.3736F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.2905F, -2.6553F, 0.0000F, 6.8311F, 5.3106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2097F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -5.8466F, -1.6194F, 0.0000F, 0.3910F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3119F, -2.8303F, 0.0000F, 6.8737F, 5.6606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1669F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -0.6360F, -1.5361F, 0.0000F, 0.3817F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3003F, -2.8303F, 0.0000F, 6.8505F, 5.6606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1255F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -9.4822F, -3.6442F, 0.0000F, 0.3613F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.5261F, -2.5303F, 0.0000F, 7.0522F, 5.0606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1888F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -4.8715F, -3.9060F, 0.0000F, 0.3767F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5442F, -2.7053F, 0.0000F, 7.0883F, 5.4106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1497F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, 0.0891F, -3.7650F, 0.0000F, 0.3684F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5344F, -2.7053F, 0.0000F, 7.0687F, 5.4106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1117F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -8.3948F, -5.7398F, 0.0000F, 0.3477F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.5110F, -2.4177F, 0.0000F, 7.0219F, 4.8354F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1676F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -4.0094F, -6.0947F, 0.0000F, 0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5259F, -2.5927F, 0.0000F, 7.0518F, 5.1854F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1324F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, 0.7259F, -5.9036F, 0.0000F, 0.3539F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5178F, -2.5927F, 0.0000F, 7.0356F, 5.1854F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0979F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -7.4449F, -7.7438F, 0.0000F, 0.3326F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4949F, -2.3176F, 0.0000F, 6.9899F, 4.6353F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1461F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -3.2596F, -8.1780F, 0.0000F, 0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5070F, -2.4926F, 0.0000F, 7.0140F, 4.9853F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1149F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, 1.2756F, -7.9442F, 0.0000F, 0.3379F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5005F, -2.4926F, 0.0000F, 7.0009F, 4.9853F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0842F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -6.6321F, -9.6462F, 0.0000F, 0.3157F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4779F, -2.2304F, 0.0000F, 6.9558F, 4.4608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1243F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -2.6213F, -10.1463F, 0.0000F, 0.3251F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4872F, -2.4054F, 0.0000F, 6.9745F, 4.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0972F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, 1.7395F, -9.8770F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4822F, -2.4054F, 0.0000F, 6.9643F, 4.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0705F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -5.9562F, -11.4343F, 0.0000F, 0.2961F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4596F, -2.1563F, 0.0000F, 6.9191F, 4.3127F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1023F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -2.0935F, -11.9874F, 0.0000F, 0.3036F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4665F, -2.3313F, 0.0000F, 6.9329F, 4.6627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0795F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, 2.1192F, -11.6896F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4627F, -2.3313F, 0.0000F, 6.9255F, 4.6627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0570F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -5.4167F, -13.0904F, 0.0000F, 0.2730F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4396F, -2.0958F, 0.0000F, 6.8792F, 4.1915F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0800F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -1.6752F, -13.6841F, 0.0000F, 0.2786F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4443F, -2.2708F, 0.0000F, 6.8886F, 4.5415F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0617F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, 2.4163F, -13.3644F, 0.0000F, 0.2756F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4418F, -2.2708F, 0.0000F, 6.8836F, 4.5415F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0435F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -5.0134F, -14.5887F, 0.0000F, 0.2443F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4174F, -2.0491F, 0.0000F, 6.8348F, 4.0982F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0574F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -1.3652F, -15.2111F, 0.0000F, 0.2482F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4202F, -2.2241F, 0.0000F, 6.8404F, 4.4482F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0439F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, 2.6331F, -14.8760F, 0.0000F, 0.2461F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4187F, -2.2241F, 0.0000F, 6.8374F, 4.4482F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0304F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -4.7455F, -15.8845F, 0.0000F, 0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3916F, -2.0170F, 0.0000F, 6.7832F, 4.0340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0346F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -1.1616F, -16.5247F, 0.0000F, 0.2076F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3929F, -2.1920F, 0.0000F, 6.7858F, 4.3840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0261F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, 2.7724F, -16.1800F, 0.0000F, 0.2065F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3922F, -2.1920F, 0.0000F, 6.7844F, 4.3840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0175F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -4.6123F, -16.8565F, 0.0000F, 0.1341F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3564F, -2.0002F, 0.0000F, 6.7128F, 4.0004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0116F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -1.0618F, -17.5047F, 0.0000F, 0.1347F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3567F, -2.1752F, 0.0000F, 6.7133F, 4.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, 2.8386F, -17.1557F, 0.0000F, 0.1344F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3565F, -2.1752F, 0.0000F, 6.7131F, 4.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0054F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -4.6164F, -16.9807F, 0.0000F, -0.0908F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3425F, -2.0011F, 0.0000F, 6.6850F, 4.0021F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -1.0643F, -17.6290F, 0.0000F, -0.0914F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3426F, -2.1761F, 0.0000F, 6.6853F, 4.3521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0094F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, 2.8378F, -17.2799F, 0.0000F, -0.0911F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3425F, -2.1761F, 0.0000F, 6.6851F, 4.3521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0058F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -4.7664F, -16.3254F, 0.0000F, -0.1395F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3586F, -2.0211F, 0.0000F, 6.7171F, 4.0423F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0394F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -1.1741F, -16.9657F, 0.0000F, -0.1417F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3594F, -2.1961F, 0.0000F, 6.7189F, 4.3923F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0290F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, 2.7682F, -16.6209F, 0.0000F, -0.1405F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3590F, -2.1961F, 0.0000F, 6.7179F, 4.3923F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0186F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -5.0676F, -15.4529F, 0.0000F, -0.1662F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3703F, -2.0599F, 0.0000F, 6.7407F, 4.1199F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0656F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -1.3977F, -16.0754F, 0.0000F, -0.1702F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3723F, -2.2349F, 0.0000F, 6.7445F, 4.4699F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0489F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, 2.6222F, -15.7402F, 0.0000F, -0.1680F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3712F, -2.2349F, 0.0000F, 6.7424F, 4.4699F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0323F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -5.5209F, -14.4453F, 0.0000F, -0.1860F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3805F, -2.1166F, 0.0000F, 6.7609F, 4.2332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0917F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -1.7377F, -15.0390F, 0.0000F, -0.1919F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3837F, -2.2916F, 0.0000F, 6.7674F, 4.5832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0690F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, 2.3954F, -14.7193F, 0.0000F, -0.1887F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3819F, -2.2916F, 0.0000F, 6.7639F, 4.5832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0465F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -6.1270F, -13.3328F, 0.0000F, -0.2020F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3895F, -2.1905F, 0.0000F, 6.7791F, 4.3810F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1176F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -2.1960F, -13.8859F, 0.0000F, -0.2099F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3943F, -2.3655F, 0.0000F, 6.7886F, 4.7310F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0892F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, 2.0850F, -13.5881F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3917F, -2.3655F, 0.0000F, 6.7834F, 4.7310F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0609F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -6.8863F, -12.1331F, 0.0000F, -0.2156F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3979F, -2.2812F, 0.0000F, 6.7957F, 4.5625F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1432F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -2.7738F, -12.6332F, 0.0000F, -0.2256F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4043F, -2.4562F, 0.0000F, 6.8087F, 4.9125F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1094F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, 1.6887F, -12.3639F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4008F, -2.4562F, 0.0000F, 6.8016F, 4.9125F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0756F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -7.7990F, -10.8581F, 0.0000F, -0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4056F, -2.3885F, 0.0000F, 6.8112F, 4.7769F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1687F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -3.4721F, -11.2922F, 0.0000F, -0.2395F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4140F, -2.5635F, 0.0000F, 6.8279F, 5.1269F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1295F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, 1.2048F, -11.0585F, 0.0000F, -0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4094F, -2.5635F, 0.0000F, 6.8188F, 5.1269F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0905F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -8.8656F, -9.5165F, 0.0000F, -0.2379F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4128F, -2.5119F, 0.0000F, 6.8257F, 5.0237F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1938F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -4.2919F, -9.8713F, 0.0000F, -0.2522F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4233F, -2.6869F, 0.0000F, 6.8465F, 5.3737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1495F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, 0.6318F, -9.6802F, 0.0000F, -0.2445F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4176F, -2.6869F, 0.0000F, 6.8351F, 5.3737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1055F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -10.0863F, -8.1150F, 0.0000F, -0.2474F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4197F, -2.6512F, 0.0000F, 6.8393F, 5.3023F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2187F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -5.2340F, -8.3768F, 0.0000F, -0.2639F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4323F, -2.8262F, 0.0000F, 6.8646F, 5.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1695F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -0.0317F, -8.2358F, 0.0000F, -0.2550F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4254F, -2.8262F, 0.0000F, 6.8508F, 5.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1206F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -11.4614F, -6.7775F, 0.0000F, -0.2165F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3984F, -2.8061F, 0.0000F, 6.5468F, 5.6123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2455F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -6.2991F, -6.9322F, 0.0000F, -0.2356F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4112F, -2.9811F, 0.0000F, 6.5724F, 5.9623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1912F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -0.7869F, -6.8489F, 0.0000F, -0.2253F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4042F, -2.9811F, 0.0000F, 6.5584F, 5.9623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1371F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-26.5108F, -4.9034F, 12.3320F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(23.3108F, -4.9905F, 14.1684F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -10.7072F, 1.4648F, 0.0000F, -0.3736F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.2905F, -2.6553F, -1.4500F, 6.8311F, 5.3106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2097F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -5.8466F, 1.6194F, 0.0000F, -0.3910F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3119F, -2.8303F, -1.4500F, 6.8737F, 5.6606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1669F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -0.6360F, 1.5361F, 0.0000F, -0.3817F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3003F, -2.8303F, -1.4500F, 6.8505F, 5.6606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1255F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -9.4822F, 3.6442F, 0.0000F, -0.3613F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.5261F, -2.5303F, -1.4500F, 7.0522F, 5.0606F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1888F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -4.8715F, 3.9060F, 0.0000F, -0.3767F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5442F, -2.7053F, -1.4500F, 7.0883F, 5.4106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1497F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, 0.0891F, 3.7650F, 0.0000F, -0.3684F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5344F, -2.7053F, -1.4500F, 7.0687F, 5.4106F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1117F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -8.3948F, 5.7398F, 0.0000F, -0.3477F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.5110F, -2.4177F, -1.4500F, 7.0219F, 4.8354F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1676F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -4.0094F, 6.0947F, 0.0000F, -0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5259F, -2.5927F, -1.4500F, 7.0518F, 5.1854F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1324F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, 0.7259F, 5.9036F, 0.0000F, -0.3539F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5178F, -2.5927F, -1.4500F, 7.0356F, 5.1854F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0979F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -7.4449F, 7.7438F, 0.0000F, -0.3326F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4949F, -2.3176F, -1.4500F, 6.9899F, 4.6353F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1461F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -3.2596F, 8.1780F, 0.0000F, -0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5070F, -2.4926F, -1.4500F, 7.0140F, 4.9853F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1149F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, 1.2756F, 7.9442F, 0.0000F, -0.3379F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5005F, -2.4926F, -1.4500F, 7.0009F, 4.9853F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0842F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -6.6321F, 9.6462F, 0.0000F, -0.3157F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4779F, -2.2304F, -1.4500F, 6.9558F, 4.4608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1243F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -2.6213F, 10.1463F, 0.0000F, -0.3251F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4872F, -2.4054F, -1.4500F, 6.9745F, 4.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0972F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, 1.7395F, 9.8770F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4822F, -2.4054F, -1.4500F, 6.9643F, 4.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0705F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -5.9562F, 11.4343F, 0.0000F, -0.2961F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4596F, -2.1563F, -1.4500F, 6.9191F, 4.3127F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1023F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -2.0935F, 11.9874F, 0.0000F, -0.3036F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4665F, -2.3313F, -1.4500F, 6.9329F, 4.6627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0795F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, 2.1192F, 11.6896F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4627F, -2.3313F, -1.4500F, 6.9255F, 4.6627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0570F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -5.4167F, 13.0904F, 0.0000F, -0.2730F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4396F, -2.0958F, -1.4500F, 6.8792F, 4.1915F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0800F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -1.6752F, 13.6841F, 0.0000F, -0.2786F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4443F, -2.2708F, -1.4500F, 6.8886F, 4.5415F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0617F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, 2.4163F, 13.3644F, 0.0000F, -0.2756F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4418F, -2.2708F, -1.4500F, 6.8836F, 4.5415F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0435F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -5.0134F, 14.5887F, 0.0000F, -0.2443F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4174F, -2.0491F, -1.4500F, 6.8348F, 4.0982F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0574F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -1.3652F, 15.2111F, 0.0000F, -0.2482F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4202F, -2.2241F, -1.4500F, 6.8404F, 4.4482F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0439F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, 2.6331F, 14.8760F, 0.0000F, -0.2461F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4187F, -2.2241F, -1.4500F, 6.8374F, 4.4482F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0304F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -4.7455F, 15.8845F, 0.0000F, -0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3916F, -2.0170F, -1.4500F, 6.7832F, 4.0340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0346F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -1.1616F, 16.5247F, 0.0000F, -0.2076F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3929F, -2.1920F, -1.4500F, 6.7858F, 4.3840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0261F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, 2.7724F, 16.1800F, 0.0000F, -0.2065F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3922F, -2.1920F, -1.4500F, 6.7844F, 4.3840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0175F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -4.6123F, 16.8565F, 0.0000F, -0.1341F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3564F, -2.0002F, -1.4500F, 6.7128F, 4.0004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0116F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -1.0618F, 17.5047F, 0.0000F, -0.1347F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3567F, -2.1752F, -1.4500F, 6.7133F, 4.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, 2.8386F, 17.1557F, 0.0000F, -0.1344F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3565F, -2.1752F, -1.4500F, 6.7131F, 4.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0054F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -4.6164F, 16.9807F, 0.0000F, 0.0908F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3425F, -2.0011F, -1.4500F, 6.6850F, 4.0021F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -1.0643F, 17.6290F, 0.0000F, 0.0914F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3426F, -2.1761F, -1.4500F, 6.6853F, 4.3521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0094F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, 2.8378F, 17.2799F, 0.0000F, 0.0911F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3425F, -2.1761F, -1.4500F, 6.6851F, 4.3521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0058F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -4.7664F, 16.3254F, 0.0000F, 0.1395F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3586F, -2.0211F, -1.4500F, 6.7171F, 4.0423F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0394F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -1.1741F, 16.9657F, 0.0000F, 0.1417F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3594F, -2.1961F, -1.4500F, 6.7189F, 4.3923F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0290F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, 2.7682F, 16.6209F, 0.0000F, 0.1405F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3590F, -2.1961F, -1.4500F, 6.7179F, 4.3923F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0186F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -5.0676F, 15.4529F, 0.0000F, 0.1662F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3703F, -2.0599F, -1.4500F, 6.7407F, 4.1199F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0656F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -1.3977F, 16.0754F, 0.0000F, 0.1702F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3723F, -2.2349F, -1.4500F, 6.7445F, 4.4699F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0489F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, 2.6222F, 15.7402F, 0.0000F, 0.1680F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3712F, -2.2349F, -1.4500F, 6.7424F, 4.4699F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0323F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -5.5209F, 14.4453F, 0.0000F, 0.1860F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3805F, -2.1166F, -1.4500F, 6.7609F, 4.2332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0917F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -1.7377F, 15.0390F, 0.0000F, 0.1919F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3837F, -2.2916F, -1.4500F, 6.7674F, 4.5832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0690F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, 2.3954F, 14.7193F, 0.0000F, 0.1887F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3819F, -2.2916F, -1.4500F, 6.7639F, 4.5832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0465F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -6.1270F, 13.3328F, 0.0000F, 0.2020F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3895F, -2.1905F, -1.4500F, 6.7791F, 4.3810F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1176F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -2.1960F, 13.8859F, 0.0000F, 0.2099F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3943F, -2.3655F, -1.4500F, 6.7886F, 4.7310F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0892F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, 2.0850F, 13.5881F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3917F, -2.3655F, -1.4500F, 6.7834F, 4.7310F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0609F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -6.8863F, 12.1331F, 0.0000F, 0.2156F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3979F, -2.2812F, -1.4500F, 6.7957F, 4.5625F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1432F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -2.7738F, 12.6332F, 0.0000F, 0.2256F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4043F, -2.4562F, -1.4500F, 6.8087F, 4.9125F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1094F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, 1.6887F, 12.3639F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4008F, -2.4562F, -1.4500F, 6.8016F, 4.9125F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0756F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -7.7990F, 10.8581F, 0.0000F, 0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4056F, -2.3885F, -1.4500F, 6.8112F, 4.7769F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1687F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -3.4721F, 11.2922F, 0.0000F, 0.2395F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4140F, -2.5635F, -1.4500F, 6.8279F, 5.1269F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1295F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, 1.2048F, 11.0585F, 0.0000F, 0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4094F, -2.5635F, -1.4500F, 6.8188F, 5.1269F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0905F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -8.8656F, 9.5165F, 0.0000F, 0.2379F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4128F, -2.5119F, -1.4500F, 6.8257F, 5.0237F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1938F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -4.2919F, 9.8713F, 0.0000F, 0.2522F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4233F, -2.6869F, -1.4500F, 6.8465F, 5.3737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1495F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, 0.6318F, 9.6802F, 0.0000F, 0.2445F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4176F, -2.6869F, -1.4500F, 6.8351F, 5.3737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1055F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -10.0863F, 8.1150F, 0.0000F, 0.2474F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.4197F, -2.6512F, -1.4500F, 6.8393F, 5.3023F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2187F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -5.2340F, 8.3768F, 0.0000F, 0.2639F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4323F, -2.8262F, -1.4500F, 6.8646F, 5.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1695F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -0.0317F, 8.2358F, 0.0000F, 0.2550F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4254F, -2.8262F, -1.4500F, 6.8508F, 5.6523F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1206F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -11.4614F, 6.7775F, 0.0000F, 0.2165F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.3984F, -2.8061F, -1.4500F, 6.5468F, 5.6123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2455F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -6.2991F, 6.9322F, 0.0000F, 0.2356F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4112F, -2.9811F, -1.4500F, 6.5724F, 5.9623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1912F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -0.7869F, 6.8489F, 0.0000F, 0.2253F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4042F, -2.9811F, -1.4500F, 6.5584F, 5.9623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1371F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-58.4154F, -14.5750F, -1.3500F, 3.4000F, 17.7750F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_cutwater_grp = rootPart_0_hull_4_bow.addOrReplaceChild("cutwater_grp", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.8000F, -18.7750F, -1.0500F, 3.0000F, 19.1750F, 2.1000F)
            .texOffs(0, 96).addBox(-3.4000F, -19.9750F, -0.9500F, 2.4000F, 2.4000F, 1.9000F), PartPose.offsetAndRotation(-57.6154F, 1.4000F, 0.0000F, 0.0000F, 0.0000F, -0.3400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(55.3154F, -16.1750F, -6.8525F, 2.6000F, 18.5750F, 7.0025F)
            .texOffs(0, 0).addBox(55.3154F, -16.1750F, 0.0000F, 2.6000F, 18.5750F, 7.0025F)
            .texOffs(64, 96).addBox(56.0154F, -17.2750F, -6.6525F, 2.4000F, 4.2000F, 6.8025F)
            .texOffs(64, 96).addBox(56.0154F, -17.2750F, 0.0000F, 2.4000F, 4.2000F, 6.8025F)
            .texOffs(0, 96).addBox(57.6154F, -17.5750F, -4.9338F, 1.2000F, 2.4000F, 10.0176F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-48.6231F, 0.7694F, -1.9473F, 1.0000F, 0.8500F, 4.0446F)
            .texOffs(0, 36).addBox(-37.3000F, 1.7433F, -6.2245F, 1.0000F, 0.8500F, 12.5990F)
            .texOffs(0, 36).addBox(-25.9769F, 2.4255F, -10.0902F, 1.0000F, 0.8500F, 10.2402F)
            .texOffs(0, 36).addBox(-25.9769F, 2.4255F, 0.0000F, 1.0000F, 0.8500F, 10.2402F)
            .texOffs(0, 36).addBox(-14.6538F, 2.8322F, -13.4399F, 1.0000F, 0.8500F, 13.5899F)
            .texOffs(0, 36).addBox(-14.6538F, 2.8322F, 0.0000F, 1.0000F, 0.8500F, 13.5899F)
            .texOffs(0, 36).addBox(-3.3308F, 2.9888F, -16.0479F, 1.0000F, 0.8500F, 10.8486F)
            .texOffs(0, 36).addBox(-3.3308F, 2.9888F, -5.3493F, 1.0000F, 0.8500F, 10.8486F)
            .texOffs(0, 36).addBox(-3.3308F, 2.9888F, 5.3493F, 1.0000F, 0.8500F, 10.8486F)
            .texOffs(0, 36).addBox(7.9923F, 2.9394F, -15.4954F, 1.0000F, 0.8500F, 10.4803F)
            .texOffs(0, 36).addBox(7.9923F, 2.9394F, -5.1651F, 1.0000F, 0.8500F, 10.4803F)
            .texOffs(0, 36).addBox(7.9923F, 2.9394F, 5.1651F, 1.0000F, 0.8500F, 10.4803F)
            .texOffs(0, 36).addBox(19.3154F, 2.6620F, -13.4536F, 1.0000F, 0.8500F, 13.6036F)
            .texOffs(0, 36).addBox(19.3154F, 2.6620F, 0.0000F, 1.0000F, 0.8500F, 13.6036F)
            .texOffs(0, 36).addBox(30.6385F, 2.1200F, -11.0053F, 1.0000F, 0.8500F, 11.1553F)
            .texOffs(0, 36).addBox(30.6385F, 2.1200F, 0.0000F, 1.0000F, 0.8500F, 11.1553F)
            .texOffs(0, 36).addBox(41.9615F, 1.2936F, -8.2489F, 1.0000F, 0.8500F, 8.3989F)
            .texOffs(0, 36).addBox(41.9615F, 1.2936F, 0.0000F, 1.0000F, 0.8500F, 8.3989F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -14.0625F, 1.7648F, 0.0000F, -0.3736F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6905F, -0.7500F, -2.0500F, 7.3811F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2302F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.7846F, -14.0625F, -1.7648F, 0.0000F, 0.3736F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6905F, -0.7500F, 0.0000F, 7.3811F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2302F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -12.7125F, 3.9442F, 0.0000F, -0.3613F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6761F, -0.7500F, -2.0500F, 7.3522F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2076F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1231F, -12.7125F, -3.9442F, 0.0000F, 0.3613F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6761F, -0.7500F, 0.0000F, 7.3522F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2076F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -11.5125F, 6.0398F, 0.0000F, -0.3477F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6610F, -0.7500F, -2.0500F, 7.3219F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.4615F, -11.5125F, -6.0398F, 0.0000F, 0.3477F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6610F, -0.7500F, 0.0000F, 7.3219F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -10.4625F, 8.0438F, 0.0000F, -0.3326F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6449F, -0.7500F, -2.0500F, 7.2899F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1614F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.8000F, -10.4625F, -8.0438F, 0.0000F, 0.3326F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6449F, -0.7500F, 0.0000F, 7.2899F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1614F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -9.5625F, 9.9462F, 0.0000F, -0.3157F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6279F, -0.7500F, -2.0500F, 7.2558F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1376F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.1385F, -9.5625F, -9.9462F, 0.0000F, 0.3157F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6279F, -0.7500F, 0.0000F, 7.2558F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1376F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -8.8125F, 11.7343F, 0.0000F, -0.2961F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6096F, -0.7500F, -2.0500F, 7.2191F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1135F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.4769F, -8.8125F, -11.7343F, 0.0000F, 0.2961F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6096F, -0.7500F, 0.0000F, 7.2191F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1135F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -8.2125F, 13.3904F, 0.0000F, -0.2730F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5896F, -0.7500F, -2.0500F, 7.1792F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0891F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.8154F, -8.2125F, -13.3904F, 0.0000F, 0.2730F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5896F, -0.7500F, 0.0000F, 7.1792F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0891F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -7.7625F, 14.8887F, 0.0000F, -0.2443F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5674F, -0.7500F, -2.0500F, 7.1348F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0642F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.1538F, -7.7625F, -14.8887F, 0.0000F, 0.2443F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5674F, -0.7500F, 0.0000F, 7.1348F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0642F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -7.4625F, 16.1845F, 0.0000F, -0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5416F, -0.7500F, -2.0500F, 7.0832F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0389F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.4923F, -7.4625F, -16.1845F, 0.0000F, 0.2055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5416F, -0.7500F, 0.0000F, 7.0832F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0389F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -7.3125F, 17.1565F, 0.0000F, -0.1341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5064F, -0.7500F, -2.0500F, 7.0128F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8308F, -7.3125F, -17.1565F, 0.0000F, 0.1341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5064F, -0.7500F, 0.0000F, 7.0128F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -7.3175F, 17.2807F, 0.0000F, 0.0908F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4925F, -0.7500F, -2.0500F, 6.9850F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0150F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8308F, -7.3175F, -17.2807F, 0.0000F, -0.0908F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4925F, -0.7500F, 0.0000F, 6.9850F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0150F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -7.4875F, 16.6254F, 0.0000F, 0.1395F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5086F, -0.7500F, -2.0500F, 7.0171F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(8.4923F, -7.4875F, -16.6254F, 0.0000F, -0.1395F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5086F, -0.7500F, 0.0000F, 7.0171F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -7.8275F, 15.7529F, 0.0000F, 0.1662F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5203F, -0.7500F, -2.0500F, 7.0407F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0739F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(14.1538F, -7.8275F, -15.7529F, 0.0000F, -0.1662F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5203F, -0.7500F, 0.0000F, 7.0407F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0739F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -8.3375F, 14.7453F, 0.0000F, 0.1860F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5305F, -0.7500F, -2.0500F, 7.0609F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1029F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(19.8154F, -8.3375F, -14.7453F, 0.0000F, -0.1860F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5305F, -0.7500F, 0.0000F, 7.0609F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1029F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -9.0175F, 13.6328F, 0.0000F, 0.2020F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5395F, -0.7500F, -2.0500F, 7.0791F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1316F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.4769F, -9.0175F, -13.6328F, 0.0000F, -0.2020F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5395F, -0.7500F, 0.0000F, 7.0791F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1316F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -9.8675F, 12.4331F, 0.0000F, 0.2156F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5479F, -0.7500F, -2.0500F, 7.0957F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1599F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(31.1385F, -9.8675F, -12.4331F, 0.0000F, -0.2156F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5479F, -0.7500F, 0.0000F, 7.0957F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1599F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -10.8875F, 11.1581F, 0.0000F, 0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5556F, -0.7500F, -2.0500F, 7.1112F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1879F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(36.8000F, -10.8875F, -11.1581F, 0.0000F, -0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5556F, -0.7500F, 0.0000F, 7.1112F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1879F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -12.0775F, 9.8165F, 0.0000F, 0.2379F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5628F, -0.7500F, -2.0500F, 7.1257F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2155F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(42.4615F, -12.0775F, -9.8165F, 0.0000F, -0.2379F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5628F, -0.7500F, 0.0000F, 7.1257F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2155F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -13.4375F, 8.4150F, 0.0000F, 0.2474F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5697F, -0.7500F, -2.0500F, 7.1393F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2426F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1231F, -13.4375F, -8.4150F, 0.0000F, -0.2474F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5697F, -0.7500F, 0.0000F, 7.1393F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2426F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -14.9675F, 7.0775F, 0.0000F, 0.2165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5484F, -0.7500F, -2.0500F, 7.0968F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2717F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(53.7846F, -14.9675F, -7.0775F, 0.0000F, -0.2165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5484F, -0.7500F, 0.0000F, 7.0968F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2717F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-47.5569F, -4.2500F, -4.7316F, 7.6664F, 1.3500F, 9.6133F)
            .texOffs(64, 0).addBox(-40.2405F, -4.2500F, -7.3840F, 7.6664F, 1.3500F, 7.5340F)
            .texOffs(64, 0).addBox(-40.2405F, -4.2500F, 0.0000F, 7.6664F, 1.3500F, 7.5340F)
            .texOffs(64, 0).addBox(-32.9240F, -4.2500F, -9.8562F, 7.6664F, 1.3500F, 10.0062F)
            .texOffs(64, 0).addBox(-32.9240F, -4.2500F, 0.0000F, 7.6664F, 1.3500F, 10.0062F)
            .texOffs(64, 0).addBox(-25.6076F, -4.2500F, -12.1194F, 7.6664F, 1.3500F, 8.2296F)
            .texOffs(64, 0).addBox(-25.6076F, -4.2500F, -4.0398F, 7.6664F, 1.3500F, 8.2296F)
            .texOffs(64, 0).addBox(-25.6076F, -4.2500F, 4.0398F, 7.6664F, 1.3500F, 8.2296F)
            .texOffs(64, 0).addBox(-18.2911F, -4.2500F, -14.1297F, 7.6664F, 1.3500F, 9.5698F)
            .texOffs(64, 0).addBox(-18.2911F, -4.2500F, -4.7099F, 7.6664F, 1.3500F, 9.5698F)
            .texOffs(64, 0).addBox(-18.2911F, -4.2500F, 4.7099F, 7.6664F, 1.3500F, 9.5698F)
            .texOffs(64, 0).addBox(-10.9747F, -4.2500F, -15.8062F, 7.6664F, 1.3500F, 10.6875F)
            .texOffs(64, 0).addBox(-10.9747F, -4.2500F, -5.2687F, 7.6664F, 1.3500F, 10.6875F)
            .texOffs(64, 0).addBox(-10.9747F, -4.2500F, 5.2687F, 7.6664F, 1.3500F, 10.6875F)
            .texOffs(64, 0).addBox(-3.6582F, -4.2500F, -16.8885F, 7.6664F, 1.3500F, 11.4090F)
            .texOffs(64, 0).addBox(-3.6582F, -4.2500F, -5.6295F, 7.6664F, 1.3500F, 11.4090F)
            .texOffs(64, 0).addBox(-3.6582F, -4.2500F, 5.6295F, 7.6664F, 1.3500F, 11.4090F)
            .texOffs(64, 0).addBox(3.6582F, -4.2500F, -16.1575F, 7.6664F, 1.3500F, 10.9217F)
            .texOffs(64, 0).addBox(3.6582F, -4.2500F, -5.3858F, 7.6664F, 1.3500F, 10.9217F)
            .texOffs(64, 0).addBox(3.6582F, -4.2500F, 5.3858F, 7.6664F, 1.3500F, 10.9217F)
            .texOffs(64, 0).addBox(10.9747F, -4.2500F, -15.0252F, 7.6664F, 1.3500F, 10.1668F)
            .texOffs(64, 0).addBox(10.9747F, -4.2500F, -5.0084F, 7.6664F, 1.3500F, 10.1668F)
            .texOffs(64, 0).addBox(10.9747F, -4.2500F, 5.0084F, 7.6664F, 1.3500F, 10.1668F)
            .texOffs(64, 0).addBox(18.2911F, -4.2500F, -13.6674F, 7.6664F, 1.3500F, 9.2616F)
            .texOffs(64, 0).addBox(18.2911F, -4.2500F, -4.5558F, 7.6664F, 1.3500F, 9.2616F)
            .texOffs(64, 0).addBox(18.2911F, -4.2500F, 4.5558F, 7.6664F, 1.3500F, 9.2616F)
            .texOffs(64, 0).addBox(25.6076F, -4.2500F, -12.1388F, 7.6664F, 1.3500F, 8.2425F)
            .texOffs(64, 0).addBox(25.6076F, -4.2500F, -4.0463F, 7.6664F, 1.3500F, 8.2425F)
            .texOffs(64, 0).addBox(25.6076F, -4.2500F, 4.0463F, 7.6664F, 1.3500F, 8.2425F)
            .texOffs(64, 0).addBox(32.9240F, -4.2500F, -10.4691F, 7.6664F, 1.3500F, 10.6191F)
            .texOffs(64, 0).addBox(32.9240F, -4.2500F, 0.0000F, 7.6664F, 1.3500F, 10.6191F)
            .texOffs(64, 0).addBox(40.2405F, -4.2500F, -8.6777F, 7.6664F, 1.3500F, 8.8277F)
            .texOffs(64, 0).addBox(40.2405F, -4.2500F, 0.0000F, 7.6664F, 1.3500F, 8.8277F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(19.2492F, -8.6250F, -13.2673F, 11.5731F, 1.5000F, 8.9949F)
            .texOffs(64, 0).addBox(19.2492F, -8.6250F, -4.4224F, 11.5731F, 1.5000F, 8.9949F)
            .texOffs(64, 0).addBox(19.2492F, -8.6250F, 4.4224F, 11.5731F, 1.5000F, 8.9949F)
            .texOffs(64, 0).addBox(30.5723F, -8.6250F, -10.7515F, 11.5731F, 1.5000F, 10.9015F)
            .texOffs(64, 0).addBox(30.5723F, -8.6250F, 0.0000F, 11.5731F, 1.5000F, 10.9015F)
            .texOffs(64, 0).addBox(41.8954F, -8.6250F, -7.9407F, 11.5731F, 1.5000F, 8.0907F)
            .texOffs(64, 0).addBox(41.8954F, -8.6250F, 0.0000F, 11.5731F, 1.5000F, 8.0907F)
            .texOffs(0, 0).addBox(19.2492F, -8.0250F, -9.6055F, 1.3000F, 4.3750F, 9.7555F)
            .texOffs(0, 0).addBox(19.2492F, -8.0250F, 0.0000F, 1.3000F, 4.3750F, 9.7555F)
            .texOffs(0, 36).addBox(19.2492F, -10.8250F, -9.3528F, 1.2000F, 2.2000F, 9.5028F)
            .texOffs(0, 36).addBox(19.2492F, -10.8250F, 0.0000F, 1.2000F, 2.2000F, 9.5028F)
            .texOffs(48, 36).addBox(23.2492F, -14.6250F, -0.8000F, 1.4000F, 6.2000F, 1.6000F)
            .texOffs(0, 36).addBox(22.6492F, -16.4250F, -2.5000F, 1.0000F, 5.0000F, 5.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -4.8500F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(55.4154F, -3.1250F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_bowsprit = rootPart_3_propulsion.addOrReplaceChild("bowsprit", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-13.0000F, -1.0000F, -1.0000F, 13.2500F, 2.0000F, 2.0000F)
            .texOffs(48, 36).addBox(-26.0000F, -0.7500F, -0.7500F, 13.2500F, 1.5000F, 1.5000F), PartPose.offsetAndRotation(-56.6154F, -13.8750F, 0.0000F, 0.0000F, 0.0000F, 0.4000F));
        PartDefinition rootPart_3_propulsion_2_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -14.0000F, -1.2500F, 2.5000F, 14.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -28.0000F, -1.2500F, 2.5000F, 14.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -42.0000F, -1.2500F, 2.5000F, 14.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -56.0000F, -0.9500F, 1.9000F, 14.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -70.0000F, -0.9500F, 1.9000F, 14.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -84.0000F, -0.9500F, 1.9000F, 14.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -98.0000F, -0.7000F, 1.4000F, 14.2500F, 1.4000F)
            .texOffs(0, 36).addBox(-3.2000F, -75.5000F, -3.2000F, 6.4000F, 2.2000F, 6.4000F), PartPose.offset(-18.0000F, -4.2500F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_mast_0_0_gaff_0 = rootPart_3_propulsion_2_mast_0.addOrReplaceChild("gaff_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(10.6667F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(21.3333F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F), PartPose.offsetAndRotation(0.0000F, -66.6400F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition rootPart_3_propulsion_2_mast_0_1_boom_0 = rootPart_3_propulsion_2_mast_0.addOrReplaceChild("boom_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(11.4667F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(22.9333F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F), PartPose.offset(0.0000F, -21.5600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1 = rootPart_3_propulsion.addOrReplaceChild("mast_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -15.1429F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -30.2857F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -45.4286F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -60.5714F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -75.7143F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -90.8571F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -106.0000F, -0.7000F, 1.4000F, 15.3929F, 1.4000F), PartPose.offset(16.0000F, -4.2500F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1_0_gaff_1 = rootPart_3_propulsion_3_mast_1.addOrReplaceChild("gaff_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.7000F, -0.7000F, 11.9333F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(11.7333F, -0.7000F, -0.7000F, 11.9333F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(23.4667F, -0.7000F, -0.7000F, 11.9333F, 1.4000F, 1.4000F), PartPose.offsetAndRotation(0.0000F, -72.0800F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition rootPart_3_propulsion_3_mast_1_1_boom_1 = rootPart_3_propulsion_3_mast_1.addOrReplaceChild("boom_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.8000F, -0.8000F, 12.8133F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(12.6133F, -0.8000F, -0.8000F, 12.8133F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(25.2267F, -0.8000F, -0.8000F, 12.8133F, 1.6000F, 1.6000F), PartPose.offset(0.0000F, -23.3200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.9402F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.8805F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.8207F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.7610F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.7012F, -0.4000F, 0.8000F, 16.0902F, 0.8000F), PartPose.offsetAndRotation(-18.0000F, -8.1331F, -14.1398F, -0.1784F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.9402F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.8805F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.8207F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.7610F, -0.4000F, 0.8000F, 16.0902F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.7012F, -0.4000F, 0.8000F, 16.0902F, 0.8000F), PartPose.offsetAndRotation(-18.0000F, -8.1331F, 14.1398F, 0.1784F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -17.1263F, -0.4000F, 0.8000F, 17.2763F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -34.2526F, -0.4000F, 0.8000F, 17.2763F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -51.3789F, -0.4000F, 0.8000F, 17.2763F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -68.5052F, -0.4000F, 0.8000F, 17.2763F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -85.6315F, -0.4000F, 0.8000F, 17.2763F, 0.8000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.0000F, 0.7106F));
        PartDefinition rootPart_4_rigging_3_shroud_L_1 = rootPart_4_rigging.addOrReplaceChild("shroud_L_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -17.3335F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -34.6670F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -52.0005F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -69.3340F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -86.6675F, -0.4000F, 0.8000F, 17.4835F, 0.8000F), PartPose.offsetAndRotation(16.0000F, -8.0539F, -15.6864F, -0.1820F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_4_shroud_R_1 = rootPart_4_rigging.addOrReplaceChild("shroud_R_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -17.3335F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -34.6670F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -52.0005F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -69.3340F, -0.4000F, 0.8000F, 17.4835F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -86.6675F, -0.4000F, 0.8000F, 17.4835F, 0.8000F), PartPose.offsetAndRotation(16.0000F, -8.0539F, 15.6864F, 0.1820F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-10.1908F, -4.2500F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(9.0585F, -4.2500F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-16.9846F, -4.2500F, 1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(57.8154F, -21.6250F, -3.2000F, 2.0000F, 3.0000F, 2.0000F)
            .texOffs(0, 96).addBox(57.8154F, -21.6250F, 1.2000F, 2.0000F, 3.0000F, 2.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
