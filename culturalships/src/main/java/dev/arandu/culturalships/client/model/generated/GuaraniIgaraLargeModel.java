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

public final class GuaraniIgaraLargeModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "guarani_igara_large"), "main");

    public GuaraniIgaraLargeModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1312F, -0.3000F, -0.6000F, 6.2624F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-39.2308F, 1.0082F, 0.0000F, 0.0000F, 0.0000F, 0.1098F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1268F, -0.3000F, -0.6000F, 6.2536F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-34.0000F, 1.5410F, 0.0000F, 0.0000F, 0.0000F, 0.0932F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1232F, -0.3000F, -0.7768F, 6.2463F, 1.3500F, 1.5536F), PartPose.offsetAndRotation(-28.7692F, 1.9873F, 0.0000F, 0.0000F, 0.0000F, 0.0770F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1203F, -0.3000F, -1.0272F, 6.2406F, 1.3500F, 2.0543F), PartPose.offsetAndRotation(-23.5385F, 2.3493F, 0.0000F, 0.0000F, 0.0000F, 0.0612F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1181F, -0.3000F, -1.2534F, 6.2363F, 1.3500F, 2.5067F), PartPose.offsetAndRotation(-18.3077F, 2.6296F, 0.0000F, 0.0000F, 0.0000F, 0.0459F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1167F, -0.3000F, -1.4000F, 6.2333F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-13.0769F, 2.8312F, 0.0000F, 0.0000F, 0.0000F, 0.0312F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1158F, -0.3000F, -1.4000F, 6.2316F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-7.8462F, 2.9582F, 0.0000F, 0.0000F, 0.0000F, 0.0174F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1154F, -0.3000F, -1.4000F, 6.2308F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.6154F, 3.0168F, 0.0000F, 0.0000F, 0.0000F, 0.0051F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1154F, -0.3000F, -1.4000F, 6.2308F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.6154F, 3.0168F, 0.0000F, 0.0000F, 0.0000F, -0.0051F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1158F, -0.3000F, -1.4000F, 6.2316F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(7.8462F, 2.9582F, 0.0000F, 0.0000F, 0.0000F, -0.0174F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1167F, -0.3000F, -1.4000F, 6.2333F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(13.0769F, 2.8312F, 0.0000F, 0.0000F, 0.0000F, -0.0312F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1181F, -0.3000F, -1.2534F, 6.2363F, 1.3500F, 2.5067F), PartPose.offsetAndRotation(18.3077F, 2.6296F, 0.0000F, 0.0000F, 0.0000F, -0.0459F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1203F, -0.3000F, -1.0272F, 6.2406F, 1.3500F, 2.0543F), PartPose.offsetAndRotation(23.5385F, 2.3493F, 0.0000F, 0.0000F, 0.0000F, -0.0612F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1232F, -0.3000F, -0.7768F, 6.2463F, 1.3500F, 1.5536F), PartPose.offsetAndRotation(28.7692F, 1.9873F, 0.0000F, 0.0000F, 0.0000F, -0.0770F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1268F, -0.3000F, -0.6000F, 6.2536F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(34.0000F, 1.5410F, 0.0000F, 0.0000F, 0.0000F, -0.0932F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1312F, -0.3000F, -0.6000F, 6.2624F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(39.2308F, 1.0082F, 0.0000F, 0.0000F, 0.0000F, -0.1098F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1812F, -1.4000F, -0.4000F, 6.3624F, 1.8000F, 0.9500F), PartPose.offsetAndRotation(-39.2308F, 1.0082F, 0.0000F, 0.0000F, 0.0000F, 0.1098F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, 1.0082F, -0.9358F, 0.0000F, 0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2457F, -1.6000F, 0.0000F, 6.4914F, 1.8500F, 1.0929F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1046F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, 1.0082F, 0.9358F, 0.0000F, -0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2457F, -1.6000F, -1.0929F, 6.4914F, 1.8500F, 1.0929F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1046F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1768F, -1.4000F, -1.4441F, 6.3536F, 1.8000F, 3.0382F), PartPose.offsetAndRotation(-34.0000F, 1.5410F, 0.0000F, 0.0000F, 0.0000F, 0.0932F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, 1.5410F, -2.5552F, 0.0000F, 0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2303F, -1.6000F, 0.0000F, 6.4605F, 1.8500F, 1.9026F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, 1.5410F, 2.5552F, 0.0000F, -0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2303F, -1.6000F, -1.9026F, 6.4605F, 1.8500F, 1.9026F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1732F, -1.4000F, -3.0114F, 6.3463F, 1.8000F, 6.1727F), PartPose.offsetAndRotation(-28.7692F, 1.9873F, 0.0000F, 0.0000F, 0.0000F, 0.0770F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, 1.9873F, -4.0657F, 0.0000F, 0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2145F, -1.6000F, 0.0000F, 6.4290F, 1.8500F, 2.6578F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0742F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, 1.9873F, 4.0657F, 0.0000F, -0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2145F, -1.6000F, -2.6578F, 6.4290F, 1.8500F, 2.6578F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0742F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1703F, -1.4000F, -4.4650F, 6.3406F, 1.8000F, 9.0800F), PartPose.offsetAndRotation(-23.5385F, 2.3493F, 0.0000F, 0.0000F, 0.0000F, 0.0612F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, 2.3493F, -5.4564F, 0.0000F, 0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1983F, -1.6000F, 0.0000F, 6.3967F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0593F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, 2.3493F, 5.4564F, 0.0000F, -0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1983F, -1.6000F, -2.7500F, 6.3967F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0593F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1681F, -1.4000F, -5.7929F, 6.3363F, 1.8000F, 11.7357F), PartPose.offsetAndRotation(-18.3077F, 2.6296F, 0.0000F, 0.0000F, 0.0000F, 0.0459F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, 2.6296F, -6.7131F, 0.0000F, 0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1817F, -1.6000F, 0.0000F, 6.3634F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0447F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, 2.6296F, 6.7131F, 0.0000F, -0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1817F, -1.6000F, -2.7500F, 6.3634F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0447F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1667F, -1.4000F, -6.9784F, 6.3333F, 1.8000F, 7.1284F)
            .texOffs(64, 0).addBox(-3.1667F, -1.4000F, 0.0000F, 6.3333F, 1.8000F, 7.1284F), PartPose.offsetAndRotation(-13.0769F, 2.8312F, 0.0000F, 0.0000F, 0.0000F, 0.0312F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, 2.8312F, -7.8149F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1645F, -1.6000F, 0.0000F, 6.3289F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0306F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, 2.8312F, 7.8149F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1645F, -1.6000F, -2.7500F, 6.3289F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0306F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1658F, -1.4000F, -7.9964F, 6.3316F, 1.8000F, 8.1464F)
            .texOffs(64, 0).addBox(-3.1658F, -1.4000F, 0.0000F, 6.3316F, 1.8000F, 8.1464F), PartPose.offsetAndRotation(-7.8462F, 2.9582F, 0.0000F, 0.0000F, 0.0000F, 0.0174F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, 2.9582F, -8.7272F, 0.0000F, 0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1463F, -1.6000F, 0.0000F, 6.2926F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0172F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, 2.9582F, 8.7272F, 0.0000F, -0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1463F, -1.6000F, -2.7500F, 6.2926F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0172F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1654F, -1.4000F, -8.8030F, 6.3308F, 1.8000F, 8.9530F)
            .texOffs(64, 0).addBox(-3.1654F, -1.4000F, 0.0000F, 6.3308F, 1.8000F, 8.9530F), PartPose.offsetAndRotation(-2.6154F, 3.0168F, 0.0000F, 0.0000F, 0.0000F, 0.0051F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, 3.0168F, -9.3633F, 0.0000F, 0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1257F, -1.6000F, 0.0000F, 6.2515F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0050F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, 3.0168F, 9.3633F, 0.0000F, -0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1257F, -1.6000F, -2.7500F, 6.2515F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0050F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1654F, -1.4000F, -8.8030F, 6.3308F, 1.8000F, 8.9530F)
            .texOffs(64, 0).addBox(-3.1654F, -1.4000F, 0.0000F, 6.3308F, 1.8000F, 8.9530F), PartPose.offsetAndRotation(2.6154F, 3.0168F, 0.0000F, 0.0000F, 0.0000F, -0.0051F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, 3.0168F, -9.3633F, 0.0000F, -0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1257F, -1.6000F, 0.0000F, 6.2515F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0050F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, 3.0168F, 9.3633F, 0.0000F, 0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1257F, -1.6000F, -2.7500F, 6.2515F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0050F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1658F, -1.4000F, -7.9964F, 6.3316F, 1.8000F, 8.1464F)
            .texOffs(64, 0).addBox(-3.1658F, -1.4000F, 0.0000F, 6.3316F, 1.8000F, 8.1464F), PartPose.offsetAndRotation(7.8462F, 2.9582F, 0.0000F, 0.0000F, 0.0000F, -0.0174F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, 2.9582F, -8.7272F, 0.0000F, -0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1463F, -1.6000F, 0.0000F, 6.2926F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0172F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, 2.9582F, 8.7272F, 0.0000F, 0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1463F, -1.6000F, -2.7500F, 6.2926F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0172F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1667F, -1.4000F, -6.9784F, 6.3333F, 1.8000F, 7.1284F)
            .texOffs(64, 0).addBox(-3.1667F, -1.4000F, 0.0000F, 6.3333F, 1.8000F, 7.1284F), PartPose.offsetAndRotation(13.0769F, 2.8312F, 0.0000F, 0.0000F, 0.0000F, -0.0312F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, 2.8312F, -7.8149F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1645F, -1.6000F, 0.0000F, 6.3289F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0306F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, 2.8312F, 7.8149F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1645F, -1.6000F, -2.7500F, 6.3289F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0306F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1681F, -1.4000F, -5.7929F, 6.3363F, 1.8000F, 11.7357F), PartPose.offsetAndRotation(18.3077F, 2.6296F, 0.0000F, 0.0000F, 0.0000F, -0.0459F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, 2.6296F, -6.7131F, 0.0000F, -0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1817F, -1.6000F, 0.0000F, 6.3634F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0447F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, 2.6296F, 6.7131F, 0.0000F, 0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1817F, -1.6000F, -2.7500F, 6.3634F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0447F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1703F, -1.4000F, -4.4650F, 6.3406F, 1.8000F, 9.0800F), PartPose.offsetAndRotation(23.5385F, 2.3493F, 0.0000F, 0.0000F, 0.0000F, -0.0612F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, 2.3493F, -5.4564F, 0.0000F, -0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1983F, -1.6000F, 0.0000F, 6.3967F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0593F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, 2.3493F, 5.4564F, 0.0000F, 0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1983F, -1.6000F, -2.7500F, 6.3967F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0593F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1732F, -1.4000F, -3.0114F, 6.3463F, 1.8000F, 6.1727F), PartPose.offsetAndRotation(28.7692F, 1.9873F, 0.0000F, 0.0000F, 0.0000F, -0.0770F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, 1.9873F, -4.0657F, 0.0000F, -0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2145F, -1.6000F, 0.0000F, 6.4290F, 1.8500F, 2.6578F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0742F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, 1.9873F, 4.0657F, 0.0000F, 0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2145F, -1.6000F, -2.6578F, 6.4290F, 1.8500F, 2.6578F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0742F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1768F, -1.4000F, -1.4441F, 6.3536F, 1.8000F, 3.0382F), PartPose.offsetAndRotation(34.0000F, 1.5410F, 0.0000F, 0.0000F, 0.0000F, -0.0932F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, 1.5410F, -2.5552F, 0.0000F, -0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2303F, -1.6000F, 0.0000F, 6.4605F, 1.8500F, 1.9026F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, 1.5410F, 2.5552F, 0.0000F, 0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2303F, -1.6000F, -1.9026F, 6.4605F, 1.8500F, 1.9026F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.1812F, -1.4000F, -0.4000F, 6.3624F, 1.8000F, 0.9500F), PartPose.offsetAndRotation(39.2308F, 1.0082F, 0.0000F, 0.0000F, 0.0000F, -0.1098F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, 1.0082F, -0.9358F, 0.0000F, -0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2457F, -1.6000F, 0.0000F, 6.4914F, 1.8500F, 1.0929F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1046F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, 1.0082F, 0.9358F, 0.0000F, 0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2457F, -1.6000F, -1.0929F, 6.4914F, 1.8500F, 1.0929F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1046F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -6.1708F, -1.3149F, 0.0000F, 0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0126F, -2.5097F, 0.0000F, 6.2753F, 5.0194F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1984F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -1.6014F, -1.1858F, 0.0000F, 0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9957F, -2.6847F, 0.0000F, 6.2414F, 5.3694F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1366F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -5.1353F, -3.0340F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2437F, -2.3421F, 0.0000F, 6.4874F, 4.6842F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1732F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -0.9011F, -2.8052F, 0.0000F, 0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2303F, -2.5171F, 0.0000F, 6.4605F, 5.0342F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1178F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -4.2502F, -4.6273F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2247F, -2.1958F, 0.0000F, 6.4494F, 4.3917F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1475F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -0.3086F, -4.3157F, 0.0000F, 0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2145F, -2.3708F, 0.0000F, 6.4290F, 4.7417F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0990F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -3.5152F, -6.0846F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2057F, -2.0715F, 0.0000F, 6.4114F, 4.1430F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1214F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, 0.1778F, -5.7064F, 0.0000F, 0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1983F, -2.2465F, 0.0000F, 6.3967F, 4.4930F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0802F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -2.9295F, -7.3923F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1866F, -1.9697F, 0.0000F, 6.3732F, 3.9394F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0949F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, 0.5599F, -6.9631F, 0.0000F, 0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1817F, -2.1447F, 0.0000F, 6.3634F, 4.2894F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0615F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -2.4924F, -8.5303F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1673F, -1.8912F, 0.0000F, 6.3345F, 3.7824F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0680F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, 0.8400F, -8.0649F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1645F, -2.0662F, 0.0000F, 6.3289F, 4.1324F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0431F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -2.2028F, -9.4650F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1475F, -1.8370F, 0.0000F, 6.2950F, 3.6740F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0408F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, 1.0212F, -8.9772F, 0.0000F, 0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1463F, -2.0120F, 0.0000F, 6.2926F, 4.0240F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0250F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -2.0593F, -10.1111F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1259F, -1.8087F, 0.0000F, 6.2518F, 3.6174F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, 1.1081F, -9.6133F, 0.0000F, 0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1257F, -1.9837F, 0.0000F, 6.2515F, 3.9674F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0079F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -2.0505F, -10.1111F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1259F, -1.8058F, 0.0000F, 6.2518F, 3.6115F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0102F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, 1.1110F, -9.6133F, 0.0000F, -0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1257F, -1.9808F, 0.0000F, 6.2515F, 3.9615F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0067F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -2.1589F, -9.4650F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1475F, -1.8224F, 0.0000F, 6.2950F, 3.6447F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0308F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, 1.0358F, -8.9772F, 0.0000F, -0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1463F, -1.9974F, 0.0000F, 6.2926F, 3.9947F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0217F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -2.3781F, -8.5303F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1673F, -1.8531F, 0.0000F, 6.3345F, 3.7062F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0515F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, 0.8781F, -8.0649F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1645F, -2.0281F, 0.0000F, 6.3289F, 4.0562F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0376F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -2.7098F, -7.3923F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1866F, -1.8965F, 0.0000F, 6.3732F, 3.7929F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0721F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, 0.6331F, -6.9631F, 0.0000F, -0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1817F, -2.0715F, 0.0000F, 6.3634F, 4.1429F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0539F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -3.1549F, -6.0846F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_24_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2057F, -1.9514F, 0.0000F, 6.4114F, 3.9028F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0925F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, 0.2979F, -5.7064F, 0.0000F, -0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_25_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1983F, -2.1264F, 0.0000F, 6.3967F, 4.2528F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -3.7141F, -4.6273F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_26_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2247F, -2.0171F, 0.0000F, 6.4494F, 4.0343F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1127F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -0.1298F, -4.3157F, 0.0000F, -0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_27_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2145F, -2.1921F, 0.0000F, 6.4290F, 4.3843F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0872F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -4.3882F, -3.0340F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_28_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2437F, -2.0931F, 0.0000F, 6.4874F, 4.1861F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1325F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -0.6521F, -2.8052F, 0.0000F, -0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_29_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2303F, -2.2681F, 0.0000F, 6.4605F, 4.5361F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1040F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -5.1776F, -1.3149F, 0.0000F, -0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_30_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2626F, -2.1786F, 0.0000F, 6.2753F, 4.3572F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1522F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -1.2704F, -1.1858F, 0.0000F, -0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_31_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2457F, -2.3536F, 0.0000F, 6.2414F, 4.7072F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1208F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -6.1708F, 1.3149F, 0.0000F, -0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0126F, -2.5097F, -1.3858F, 6.2753F, 5.0194F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1984F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -1.6014F, 1.1858F, 0.0000F, -0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9957F, -2.6847F, -1.3858F, 6.2414F, 5.3694F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1366F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -5.1353F, 3.0340F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2437F, -2.3421F, -1.6500F, 6.4874F, 4.6842F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1732F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -0.9011F, 2.8052F, 0.0000F, -0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2303F, -2.5171F, -1.6500F, 6.4605F, 5.0342F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1178F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -4.2502F, 4.6273F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2247F, -2.1958F, -1.6500F, 6.4494F, 4.3917F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1475F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -0.3086F, 4.3157F, 0.0000F, -0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2145F, -2.3708F, -1.6500F, 6.4290F, 4.7417F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0990F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -3.5152F, 6.0846F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2057F, -2.0715F, -1.6500F, 6.4114F, 4.1430F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1214F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, 0.1778F, 5.7064F, 0.0000F, -0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1983F, -2.2465F, -1.6500F, 6.3967F, 4.4930F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0802F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -2.9295F, 7.3923F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1866F, -1.9697F, -1.6500F, 6.3732F, 3.9394F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0949F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, 0.5599F, 6.9631F, 0.0000F, -0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1817F, -2.1447F, -1.6500F, 6.3634F, 4.2894F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0615F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -2.4924F, 8.5303F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1673F, -1.8912F, -1.6500F, 6.3345F, 3.7824F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0680F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, 0.8400F, 8.0649F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1645F, -2.0662F, -1.6500F, 6.3289F, 4.1324F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0431F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -2.2028F, 9.4650F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1475F, -1.8370F, -1.6500F, 6.2950F, 3.6740F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0408F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, 1.0212F, 8.9772F, 0.0000F, -0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1463F, -2.0120F, -1.6500F, 6.2926F, 4.0240F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0250F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -2.0593F, 10.1111F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1259F, -1.8087F, -1.6500F, 6.2518F, 3.6174F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0135F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, 1.1081F, 9.6133F, 0.0000F, -0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1257F, -1.9837F, -1.6500F, 6.2515F, 3.9674F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0079F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -2.0505F, 10.1111F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1259F, -1.8058F, -1.6500F, 6.2518F, 3.6115F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0102F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, 1.1110F, 9.6133F, 0.0000F, 0.0888F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1257F, -1.9808F, -1.6500F, 6.2515F, 3.9615F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0067F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -2.1589F, 9.4650F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1475F, -1.8224F, -1.6500F, 6.2950F, 3.6447F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0308F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, 1.0358F, 8.9772F, 0.0000F, 0.1530F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1463F, -1.9974F, -1.6500F, 6.2926F, 3.9947F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0217F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -2.3781F, 8.5303F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1673F, -1.8531F, -1.6500F, 6.3345F, 3.7062F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0515F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, 0.8781F, 8.0649F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1645F, -2.0281F, -1.6500F, 6.3289F, 4.0562F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0376F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -2.7098F, 7.3923F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1866F, -1.8965F, -1.6500F, 6.3732F, 3.7929F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0721F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, 0.6331F, 6.9631F, 0.0000F, 0.2229F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1817F, -2.0715F, -1.6500F, 6.3634F, 4.1429F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0539F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -3.1549F, 6.0846F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2057F, -1.9514F, -1.6500F, 6.4114F, 3.9028F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0925F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, 0.2979F, 5.7064F, 0.0000F, 0.2486F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.1983F, -2.1264F, -1.6500F, 6.3967F, 4.2528F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -3.7141F, 4.6273F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_26_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2247F, -2.0171F, -1.6500F, 6.4494F, 4.0343F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1127F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -0.1298F, 4.3157F, 0.0000F, 0.2711F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_27_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2145F, -2.1921F, -1.6500F, 6.4290F, 4.3843F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0872F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -4.3882F, 3.0340F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_28_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2437F, -2.0931F, -1.6500F, 6.4874F, 4.1861F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1325F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -0.6521F, 2.8052F, 0.0000F, 0.2911F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_29_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2303F, -2.2681F, -1.6500F, 6.4605F, 4.5361F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1040F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -5.1776F, 1.3149F, 0.0000F, 0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2626F, -2.1786F, -1.3858F, 6.2753F, 4.3572F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1522F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -1.2704F, 1.1858F, 0.0000F, 0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2457F, -2.3536F, -1.3858F, 6.2414F, 4.7072F, 1.3858F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1208F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-43.6462F, -9.8250F, -1.6000F, 3.0000F, 10.9450F, 3.2000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_rake = rootPart_0_hull_4_bow.addOrReplaceChild("bow_rake", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2000F, -2.0000F, -1.1000F, 2.8000F, 2.4000F, 2.2000F), PartPose.offsetAndRotation(-43.1462F, -9.0250F, 0.0000F, 0.0000F, 0.0000F, -0.3000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(40.7462F, -8.3250F, -1.6500F, 2.8000F, 9.4450F, 3.3000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-34.5000F, -0.6590F, -1.1966F, 1.0000F, 0.8500F, 2.5432F)
            .texOffs(0, 36).addBox(-24.0385F, 0.1493F, -4.2175F, 1.0000F, 0.8500F, 8.5850F)
            .texOffs(0, 36).addBox(-13.5769F, 0.6312F, -6.7309F, 1.0000F, 0.8500F, 13.6117F)
            .texOffs(0, 36).addBox(-3.1154F, 0.8168F, -8.5555F, 1.0000F, 0.8500F, 8.7055F)
            .texOffs(0, 36).addBox(-3.1154F, 0.8168F, 0.0000F, 1.0000F, 0.8500F, 8.7055F)
            .texOffs(0, 36).addBox(7.3462F, 0.7582F, -7.7489F, 1.0000F, 0.8500F, 7.8989F)
            .texOffs(0, 36).addBox(7.3462F, 0.7582F, 0.0000F, 1.0000F, 0.8500F, 7.8989F)
            .texOffs(0, 36).addBox(17.8077F, 0.4296F, -5.5454F, 1.0000F, 0.8500F, 11.2407F)
            .texOffs(0, 36).addBox(28.2692F, -0.2127F, -2.7639F, 1.0000F, 0.8500F, 5.6777F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -9.3805F, 1.6149F, 0.0000F, -0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4126F, -0.7500F, -2.2500F, 6.8253F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2292F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.2308F, -9.3805F, -1.6149F, 0.0000F, 0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4126F, -0.7500F, 0.0000F, 6.8253F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2292F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -8.1773F, 3.3340F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3937F, -0.7500F, -2.2500F, 6.7874F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -8.1773F, -3.3340F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3937F, -0.7500F, 0.0000F, 6.7874F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -7.0773F, 3.4540F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4693F, -0.4500F, -0.5000F, 4.9386F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0000F, -7.0773F, -3.4540F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4693F, -0.4500F, 0.0000F, 4.9386F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -7.1461F, 4.9273F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3747F, -0.7500F, -2.2500F, 6.7494F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1718F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -7.1461F, -4.9273F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3747F, -0.7500F, 0.0000F, 6.7494F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1718F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -6.0461F, 5.0473F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4522F, -0.4500F, -0.5000F, 4.9045F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1718F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-28.7692F, -6.0461F, -5.0473F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4522F, -0.4500F, 0.0000F, 4.9045F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1718F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -6.2867F, 6.3846F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3557F, -0.7500F, -2.2500F, 6.7114F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1420F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -6.2867F, -6.3846F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3557F, -0.7500F, 0.0000F, 6.7114F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1420F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -5.1867F, 6.5046F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4351F, -0.4500F, -0.5000F, 4.8703F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1420F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.5385F, -5.1867F, -6.5046F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4351F, -0.4500F, 0.0000F, 4.8703F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1420F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -5.5992F, 7.6923F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3366F, -0.7500F, -2.2500F, 6.6732F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1115F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -5.5992F, -7.6923F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3366F, -0.7500F, 0.0000F, 6.6732F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1115F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -4.4992F, 7.8123F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4179F, -0.4500F, -0.5000F, 4.8359F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1115F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.3077F, -4.4992F, -7.8123F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4179F, -0.4500F, 0.0000F, 4.8359F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1115F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -5.0836F, 8.8303F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3173F, -0.7500F, -2.2500F, 6.6345F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -5.0836F, -8.8303F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3173F, -0.7500F, 0.0000F, 6.6345F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -3.9836F, 8.9503F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4005F, -0.4500F, -0.5000F, 4.8011F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.0769F, -3.9836F, -8.9503F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4005F, -0.4500F, 0.0000F, 4.8011F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -4.7398F, 9.7650F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2975F, -0.7500F, -2.2500F, 6.5950F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0487F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -4.7398F, -9.7650F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2975F, -0.7500F, 0.0000F, 6.5950F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0487F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -3.6398F, 9.8850F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3828F, -0.4500F, -0.5000F, 4.7655F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0487F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.8462F, -3.6398F, -9.8850F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3828F, -0.4500F, 0.0000F, 4.7655F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0487F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -4.5680F, 10.4111F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2759F, -0.7500F, -2.2500F, 6.5518F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0164F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -4.5680F, -10.4111F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2759F, -0.7500F, 0.0000F, 6.5518F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0164F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -3.4680F, 10.5311F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3633F, -0.4500F, -0.5000F, 4.7267F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0164F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6154F, -3.4680F, -10.5311F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3633F, -0.4500F, 0.0000F, 4.7267F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0164F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -4.5563F, 10.4111F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2759F, -0.7500F, -2.2500F, 6.5518F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0119F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -4.5563F, -10.4111F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2759F, -0.7500F, 0.0000F, 6.5518F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0119F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -3.4563F, 10.5311F, 0.0000F, 0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3633F, -0.4500F, -0.5000F, 4.7267F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0119F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6154F, -3.4563F, -10.5311F, 0.0000F, -0.0896F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3633F, -0.4500F, 0.0000F, 4.7267F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0119F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -4.6813F, 9.7650F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2975F, -0.7500F, -2.2500F, 6.5950F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -4.6813F, -9.7650F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2975F, -0.7500F, 0.0000F, 6.5950F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -3.5813F, 9.8850F, 0.0000F, 0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3828F, -0.4500F, -0.5000F, 4.7655F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(7.8462F, -3.5813F, -9.8850F, 0.0000F, -0.1559F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.3828F, -0.4500F, 0.0000F, 4.7655F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -4.9313F, 8.8303F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3173F, -0.7500F, -2.2500F, 6.6345F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -4.9313F, -8.8303F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3173F, -0.7500F, 0.0000F, 6.6345F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -3.8313F, 8.9503F, 0.0000F, 0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4005F, -0.4500F, -0.5000F, 4.8011F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(13.0769F, -3.8313F, -8.9503F, 0.0000F, -0.1976F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4005F, -0.4500F, 0.0000F, 4.8011F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -5.3063F, 7.6923F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3366F, -0.7500F, -2.2500F, 6.6732F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0812F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -5.3063F, -7.6923F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3366F, -0.7500F, 0.0000F, 6.6732F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0812F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -4.2063F, 7.8123F, 0.0000F, 0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11_0_trim_sp_11 = rootPart_0_hull_7_gunwale_44_trim_sy_11.addOrReplaceChild("trim_sp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4179F, -0.4500F, -0.5000F, 4.8359F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0812F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(18.3077F, -4.2063F, -7.8123F, 0.0000F, -0.2307F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11_0_trim_pp_11 = rootPart_0_hull_7_gunwale_45_trim_py_11.addOrReplaceChild("trim_pp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4179F, -0.4500F, 0.0000F, 4.8359F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0812F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -5.8063F, 6.3846F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_46_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3557F, -0.7500F, -2.2500F, 6.7114F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -5.8063F, -6.3846F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_47_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3557F, -0.7500F, 0.0000F, 6.7114F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -4.7063F, 6.5046F, 0.0000F, 0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12_0_trim_sp_12 = rootPart_0_hull_7_gunwale_48_trim_sy_12.addOrReplaceChild("trim_sp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4351F, -0.4500F, -0.5000F, 4.8703F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(23.5385F, -4.7063F, -6.5046F, 0.0000F, -0.2591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12_0_trim_pp_12 = rootPart_0_hull_7_gunwale_49_trim_py_12.addOrReplaceChild("trim_pp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4351F, -0.4500F, 0.0000F, 4.8703F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -6.4313F, 4.9273F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_50_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3747F, -0.7500F, -2.2500F, 6.7494F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1255F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -6.4313F, -4.9273F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_51_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3747F, -0.7500F, 0.0000F, 6.7494F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1255F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -5.3313F, 5.0473F, 0.0000F, 0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13_0_trim_sp_13 = rootPart_0_hull_7_gunwale_52_trim_sy_13.addOrReplaceChild("trim_sp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4522F, -0.4500F, -0.5000F, 4.9045F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1255F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(28.7692F, -5.3313F, -5.0473F, 0.0000F, -0.2842F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13_0_trim_pp_13 = rootPart_0_hull_7_gunwale_53_trim_py_13.addOrReplaceChild("trim_pp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4522F, -0.4500F, 0.0000F, 4.9045F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1255F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -7.1813F, 3.3340F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_54_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3937F, -0.7500F, -2.2500F, 6.7874F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1470F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -7.1813F, -3.3340F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_55_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3937F, -0.7500F, 0.0000F, 6.7874F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1470F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -6.0813F, 3.4540F, 0.0000F, 0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14_0_trim_sp_14 = rootPart_0_hull_7_gunwale_56_trim_sy_14.addOrReplaceChild("trim_sp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4693F, -0.4500F, -0.5000F, 4.9386F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1470F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0000F, -6.0813F, -3.4540F, 0.0000F, -0.3070F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14_0_trim_pp_14 = rootPart_0_hull_7_gunwale_57_trim_py_14.addOrReplaceChild("trim_pp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4693F, -0.4500F, 0.0000F, 4.9386F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1470F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -8.0563F, 1.6149F, 0.0000F, 0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_58_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4126F, -0.7500F, -2.2500F, 6.8253F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1681F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(39.2308F, -8.0563F, -1.6149F, 0.0000F, -0.3280F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_59_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4126F, -0.7500F, 0.0000F, 6.8253F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1681F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-32.6400F, -0.7000F, -3.6126F, 7.6033F, 1.3500F, 7.3751F)
            .texOffs(64, 0).addBox(-25.3867F, -0.7000F, -5.5170F, 7.6033F, 1.3500F, 11.1839F)
            .texOffs(64, 0).addBox(-18.1333F, -0.7000F, -7.1524F, 7.6033F, 1.3500F, 7.3024F)
            .texOffs(64, 0).addBox(-18.1333F, -0.7000F, 0.0000F, 7.6033F, 1.3500F, 7.3024F)
            .texOffs(64, 0).addBox(-10.8800F, -0.7000F, -8.4481F, 7.6033F, 1.3500F, 8.5981F)
            .texOffs(64, 0).addBox(-10.8800F, -0.7000F, 0.0000F, 7.6033F, 1.3500F, 8.5981F)
            .texOffs(64, 0).addBox(-3.6267F, -0.7000F, -9.1962F, 7.6033F, 1.3500F, 9.3462F)
            .texOffs(64, 0).addBox(-3.6267F, -0.7000F, 0.0000F, 7.6033F, 1.3500F, 9.3462F)
            .texOffs(64, 0).addBox(3.6267F, -0.7000F, -8.4481F, 7.6033F, 1.3500F, 8.5981F)
            .texOffs(64, 0).addBox(3.6267F, -0.7000F, 0.0000F, 7.6033F, 1.3500F, 8.5981F)
            .texOffs(64, 0).addBox(10.8800F, -0.7000F, -7.1524F, 7.6033F, 1.3500F, 7.3024F)
            .texOffs(64, 0).addBox(10.8800F, -0.7000F, 0.0000F, 7.6033F, 1.3500F, 7.3024F)
            .texOffs(64, 0).addBox(18.1333F, -0.7000F, -5.5170F, 7.6033F, 1.3500F, 11.1839F)
            .texOffs(64, 0).addBox(25.3867F, -0.7000F, -3.6126F, 7.6033F, 1.3500F, 7.3751F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -4.1354F, 12.0000F, 0.7000F, 8.2708F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-24.0969F, -2.5500F, -5.1100F, 3.0000F, 1.0000F, 10.3700F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-15.0582F, -2.5500F, -7.1433F, 3.0000F, 1.0000F, 7.2933F)
            .texOffs(64, 0).addBox(-15.0582F, -2.5500F, 0.0000F, 3.0000F, 1.0000F, 7.2933F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-6.0194F, -2.5500F, -8.6194F, 3.0000F, 1.0000F, 8.7694F)
            .texOffs(64, 0).addBox(-6.0194F, -2.5500F, 0.0000F, 3.0000F, 1.0000F, 8.7694F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(3.0194F, -2.5500F, -8.6194F, 3.0000F, 1.0000F, 8.7694F)
            .texOffs(64, 0).addBox(3.0194F, -2.5500F, 0.0000F, 3.0000F, 1.0000F, 8.7694F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(12.0582F, -2.5500F, -7.1433F, 3.0000F, 1.0000F, 7.2933F)
            .texOffs(64, 0).addBox(12.0582F, -2.5500F, 0.0000F, 3.0000F, 1.0000F, 7.2933F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_5_seat_5 = rootPart_2_seating.addOrReplaceChild("seat_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(21.0969F, -2.5500F, -5.1100F, 3.0000F, 1.0000F, 10.3700F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-18.4123F, -5.7898F, -8.2084F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-18.4123F, -5.7898F, 8.2084F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(0.0000F, -4.7250F, -11.0962F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(0.0000F, -4.7250F, 11.0962F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(18.4123F, -5.4994F, -8.2084F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(18.4123F, -5.4994F, 8.2084F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(-7.5323F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(6.6954F, -0.7000F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(-12.5538F, -0.7000F, 1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
