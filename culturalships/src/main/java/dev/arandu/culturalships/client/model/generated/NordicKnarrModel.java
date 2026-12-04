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

public final class NordicKnarrModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "nordic_knarr"), "main");

    public NordicKnarrModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8333F, -0.3000F, -0.6000F, 5.6666F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-48.1678F, 1.5880F, 0.0000F, 0.0000F, 0.0000F, 0.1845F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8252F, -0.3000F, -0.6227F, 5.6504F, 2.0000F, 1.2454F), PartPose.offsetAndRotation(-43.5804F, 2.3975F, 0.0000F, 0.0000F, 0.0000F, 0.1648F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8181F, -0.3000F, -0.9935F, 5.6363F, 2.0000F, 1.9871F), PartPose.offsetAndRotation(-38.9930F, 3.1147F, 0.0000F, 0.0000F, 0.0000F, 0.1453F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8121F, -0.3000F, -1.3622F, 5.6241F, 2.0000F, 2.7244F), PartPose.offsetAndRotation(-34.4056F, 3.7410F, 0.0000F, 0.0000F, 0.0000F, 0.1261F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8069F, -0.3000F, -1.4000F, 5.6138F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-29.8182F, 4.2783F, 0.0000F, 0.0000F, 0.0000F, 0.1071F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8027F, -0.3000F, -1.4000F, 5.6054F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-25.2308F, 4.7284F, 0.0000F, 0.0000F, 0.0000F, 0.0885F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7994F, -0.3000F, -1.4000F, 5.5988F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-20.6434F, 5.0935F, 0.0000F, 0.0000F, 0.0000F, 0.0703F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7969F, -0.3000F, -1.4000F, 5.5938F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-16.0559F, 5.3762F, 0.0000F, 0.0000F, 0.0000F, 0.0527F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7952F, -0.3000F, -1.4000F, 5.5904F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-11.4685F, 5.5795F, 0.0000F, 0.0000F, 0.0000F, 0.0358F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7942F, -0.3000F, -1.4000F, 5.5883F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-6.8811F, 5.7075F, 0.0000F, 0.0000F, 0.0000F, 0.0200F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7937F, -0.3000F, -1.4000F, 5.5875F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-2.2937F, 5.7667F, 0.0000F, 0.0000F, 0.0000F, 0.0058F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7937F, -0.3000F, -1.4000F, 5.5875F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(2.2937F, 5.7667F, 0.0000F, 0.0000F, 0.0000F, -0.0058F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7942F, -0.3000F, -1.4000F, 5.5883F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(6.8811F, 5.7075F, 0.0000F, 0.0000F, 0.0000F, -0.0200F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7952F, -0.3000F, -1.4000F, 5.5904F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(11.4685F, 5.5795F, 0.0000F, 0.0000F, 0.0000F, -0.0358F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7969F, -0.3000F, -1.4000F, 5.5938F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(16.0559F, 5.3762F, 0.0000F, 0.0000F, 0.0000F, -0.0527F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7994F, -0.3000F, -1.4000F, 5.5988F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(20.6434F, 5.0935F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8027F, -0.3000F, -1.4000F, 5.6054F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(25.2308F, 4.7284F, 0.0000F, 0.0000F, 0.0000F, -0.0885F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8069F, -0.3000F, -1.4000F, 5.6138F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(29.8182F, 4.2783F, 0.0000F, 0.0000F, 0.0000F, -0.1071F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8121F, -0.3000F, -1.3622F, 5.6241F, 2.0000F, 2.7244F), PartPose.offsetAndRotation(34.4056F, 3.7410F, 0.0000F, 0.0000F, 0.0000F, -0.1261F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8181F, -0.3000F, -0.9935F, 5.6363F, 2.0000F, 1.9871F), PartPose.offsetAndRotation(38.9930F, 3.1147F, 0.0000F, 0.0000F, 0.0000F, -0.1453F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8252F, -0.3000F, -0.6227F, 5.6504F, 2.0000F, 1.2454F), PartPose.offsetAndRotation(43.5804F, 2.3975F, 0.0000F, 0.0000F, 0.0000F, -0.1648F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8333F, -0.3000F, -0.6000F, 5.6666F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(48.1678F, 1.5880F, 0.0000F, 0.0000F, 0.0000F, -0.1845F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8833F, -1.1500F, -0.4000F, 5.7666F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-48.1678F, 1.5880F, 0.0000F, 0.0000F, 0.0000F, 0.1845F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, 1.5880F, -1.1382F, 0.0000F, 0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0177F, -1.3500F, 0.0000F, 6.0355F, 1.6000F, 1.1941F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, 1.5880F, 1.1382F, 0.0000F, -0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0177F, -1.3500F, -1.1941F, 6.0355F, 1.6000F, 1.1941F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8752F, -1.1500F, -1.9189F, 5.7504F, 1.5500F, 3.9878F), PartPose.offsetAndRotation(-43.5804F, 2.3975F, 0.0000F, 0.0000F, 0.0000F, 0.1648F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, 2.3975F, -3.2094F, 0.0000F, 0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0156F, -1.3500F, 0.0000F, 6.0312F, 1.6000F, 2.2297F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1505F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, 2.3975F, 3.2094F, 0.0000F, -0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0156F, -1.3500F, -2.2297F, 6.0312F, 1.6000F, 2.2297F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1505F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8681F, -1.1500F, -3.9849F, 5.7363F, 1.5500F, 8.1199F), PartPose.offsetAndRotation(-38.9930F, 3.1147F, 0.0000F, 0.0000F, 0.0000F, 0.1453F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, 3.1147F, -5.2697F, 0.0000F, 0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0132F, -1.3500F, 0.0000F, 6.0265F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1328F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, 3.1147F, 5.2697F, 0.0000F, -0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0132F, -1.3500F, -2.5500F, 6.0265F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1328F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8621F, -1.1500F, -6.0395F, 5.7241F, 1.5500F, 6.1895F)
            .texOffs(64, 0).addBox(-2.8621F, -1.1500F, 0.0000F, 5.7241F, 1.5500F, 6.1895F), PartPose.offsetAndRotation(-34.4056F, 3.7410F, 0.0000F, 0.0000F, 0.0000F, 0.1261F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, 3.7410F, -7.3179F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0106F, -1.3500F, 0.0000F, 6.0213F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1153F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, 3.7410F, 7.3179F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0106F, -1.3500F, -2.5500F, 6.0213F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1153F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8569F, -1.1500F, -8.0812F, 5.7138F, 1.5500F, 8.2312F)
            .texOffs(64, 0).addBox(-2.8569F, -1.1500F, 0.0000F, 5.7138F, 1.5500F, 8.2312F), PartPose.offsetAndRotation(-29.8182F, 4.2783F, 0.0000F, 0.0000F, 0.0000F, 0.1071F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, 4.2783F, -9.3523F, 0.0000F, 0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0077F, -1.3500F, 0.0000F, 6.0153F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0980F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, 4.2783F, 9.3523F, 0.0000F, -0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0077F, -1.3500F, -2.5500F, 6.0153F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0980F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8527F, -1.1500F, -10.1084F, 5.7054F, 1.5500F, 10.2584F)
            .texOffs(64, 0).addBox(-2.8527F, -1.1500F, 0.0000F, 5.7054F, 1.5500F, 10.2584F), PartPose.offsetAndRotation(-25.2308F, 4.7284F, 0.0000F, 0.0000F, 0.0000F, 0.0885F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, 4.7284F, -11.3710F, 0.0000F, 0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0043F, -1.3500F, 0.0000F, 6.0085F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0811F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, 4.7284F, 11.3710F, 0.0000F, -0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0043F, -1.3500F, -2.5500F, 6.0085F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0811F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, -12.1186F, 5.6988F, 1.5500F, 8.2291F)
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, -4.0395F, 5.6988F, 1.5500F, 8.2291F)
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, 4.0395F, 5.6988F, 1.5500F, 8.2291F), PartPose.offsetAndRotation(-20.6434F, 5.0935F, 0.0000F, 0.0000F, 0.0000F, 0.0703F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, 5.0935F, -13.3712F, 0.0000F, 0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0002F, -1.3500F, 0.0000F, 6.0005F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0645F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, 5.0935F, 13.3712F, 0.0000F, -0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0002F, -1.3500F, -2.5500F, 6.0005F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0645F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, -14.1087F, 5.6938F, 1.5500F, 9.5558F)
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, -4.7029F, 5.6938F, 1.5500F, 9.5558F)
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, 4.7029F, 5.6938F, 1.5500F, 9.5558F), PartPose.offsetAndRotation(-16.0559F, 5.3762F, 0.0000F, 0.0000F, 0.0000F, 0.0527F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, 5.3762F, -15.3488F, 0.0000F, 0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9953F, -1.3500F, 0.0000F, 5.9906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0485F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, 5.3762F, 15.3488F, 0.0000F, -0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9953F, -1.3500F, -2.5500F, 5.9906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0485F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, -16.0739F, 5.6904F, 1.5500F, 10.8659F)
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, -5.3580F, 5.6904F, 1.5500F, 10.8659F)
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, 5.3580F, 5.6904F, 1.5500F, 10.8659F), PartPose.offsetAndRotation(-11.4685F, 5.5795F, 0.0000F, 0.0000F, 0.0000F, 0.0358F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, 5.5795F, -17.2974F, 0.0000F, 0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9888F, -1.3500F, 0.0000F, 5.9777F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0330F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, 5.5795F, 17.2974F, 0.0000F, -0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9888F, -1.3500F, -2.5500F, 5.9777F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0330F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, -18.0059F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, -9.0030F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, 0.0000F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, 9.0030F, 5.6883F, 1.5500F, 9.1530F), PartPose.offsetAndRotation(-6.8811F, 5.7075F, 0.0000F, 0.0000F, 0.0000F, 0.0200F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, 5.7075F, -19.2045F, 0.0000F, 0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9793F, -1.3500F, 0.0000F, 5.9585F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0185F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, 5.7075F, 19.2045F, 0.0000F, -0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9793F, -1.3500F, -2.5500F, 5.9585F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0185F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, -19.8881F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, -9.9441F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, 0.0000F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, 9.9441F, 5.6875F, 1.5500F, 10.0941F), PartPose.offsetAndRotation(-2.2937F, 5.7667F, 0.0000F, 0.0000F, 0.0000F, 0.0058F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, 5.7667F, -21.0247F, 0.0000F, 0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9564F, -1.3500F, 0.0000F, 5.9128F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0054F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, 5.7667F, 21.0247F, 0.0000F, -0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9564F, -1.3500F, -2.5500F, 5.9128F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0054F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, -19.8881F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, -9.9441F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, 0.0000F, 5.6875F, 1.5500F, 10.0941F)
            .texOffs(64, 0).addBox(-2.8437F, -1.1500F, 9.9441F, 5.6875F, 1.5500F, 10.0941F), PartPose.offsetAndRotation(2.2937F, 5.7667F, 0.0000F, 0.0000F, 0.0000F, -0.0058F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, 5.7667F, -21.0247F, 0.0000F, -0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9564F, -1.3500F, 0.0000F, 5.9128F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0054F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, 5.7667F, 21.0247F, 0.0000F, 0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9564F, -1.3500F, -2.5500F, 5.9128F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0054F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, -18.0059F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, -9.0030F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, 0.0000F, 5.6883F, 1.5500F, 9.1530F)
            .texOffs(64, 0).addBox(-2.8442F, -1.1500F, 9.0030F, 5.6883F, 1.5500F, 9.1530F), PartPose.offsetAndRotation(6.8811F, 5.7075F, 0.0000F, 0.0000F, 0.0000F, -0.0200F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, 5.7075F, -19.2045F, 0.0000F, -0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9793F, -1.3500F, 0.0000F, 5.9585F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0185F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, 5.7075F, 19.2045F, 0.0000F, 0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9793F, -1.3500F, -2.5500F, 5.9585F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0185F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, -16.0739F, 5.6904F, 1.5500F, 10.8659F)
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, -5.3580F, 5.6904F, 1.5500F, 10.8659F)
            .texOffs(64, 0).addBox(-2.8452F, -1.1500F, 5.3580F, 5.6904F, 1.5500F, 10.8659F), PartPose.offsetAndRotation(11.4685F, 5.5795F, 0.0000F, 0.0000F, 0.0000F, -0.0358F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, 5.5795F, -17.2974F, 0.0000F, -0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9888F, -1.3500F, 0.0000F, 5.9777F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0330F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, 5.5795F, 17.2974F, 0.0000F, 0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9888F, -1.3500F, -2.5500F, 5.9777F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0330F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, -14.1087F, 5.6938F, 1.5500F, 9.5558F)
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, -4.7029F, 5.6938F, 1.5500F, 9.5558F)
            .texOffs(64, 0).addBox(-2.8469F, -1.1500F, 4.7029F, 5.6938F, 1.5500F, 9.5558F), PartPose.offsetAndRotation(16.0559F, 5.3762F, 0.0000F, 0.0000F, 0.0000F, -0.0527F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, 5.3762F, -15.3488F, 0.0000F, -0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9953F, -1.3500F, 0.0000F, 5.9906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0485F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, 5.3762F, 15.3488F, 0.0000F, 0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9953F, -1.3500F, -2.5500F, 5.9906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0485F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, -12.1186F, 5.6988F, 1.5500F, 8.2291F)
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, -4.0395F, 5.6988F, 1.5500F, 8.2291F)
            .texOffs(64, 0).addBox(-2.8494F, -1.1500F, 4.0395F, 5.6988F, 1.5500F, 8.2291F), PartPose.offsetAndRotation(20.6434F, 5.0935F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, 5.0935F, -13.3712F, 0.0000F, -0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0002F, -1.3500F, 0.0000F, 6.0005F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0645F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, 5.0935F, 13.3712F, 0.0000F, 0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0002F, -1.3500F, -2.5500F, 6.0005F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0645F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8527F, -1.1500F, -10.1084F, 5.7054F, 1.5500F, 10.2584F)
            .texOffs(64, 0).addBox(-2.8527F, -1.1500F, 0.0000F, 5.7054F, 1.5500F, 10.2584F), PartPose.offsetAndRotation(25.2308F, 4.7284F, 0.0000F, 0.0000F, 0.0000F, -0.0885F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, 4.7284F, -11.3710F, 0.0000F, -0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0043F, -1.3500F, 0.0000F, 6.0085F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0811F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, 4.7284F, 11.3710F, 0.0000F, 0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0043F, -1.3500F, -2.5500F, 6.0085F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0811F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8569F, -1.1500F, -8.0812F, 5.7138F, 1.5500F, 8.2312F)
            .texOffs(64, 0).addBox(-2.8569F, -1.1500F, 0.0000F, 5.7138F, 1.5500F, 8.2312F), PartPose.offsetAndRotation(29.8182F, 4.2783F, 0.0000F, 0.0000F, 0.0000F, -0.1071F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, 4.2783F, -9.3523F, 0.0000F, -0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0077F, -1.3500F, 0.0000F, 6.0153F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0980F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, 4.2783F, 9.3523F, 0.0000F, 0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0077F, -1.3500F, -2.5500F, 6.0153F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0980F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8621F, -1.1500F, -6.0395F, 5.7241F, 1.5500F, 6.1895F)
            .texOffs(64, 0).addBox(-2.8621F, -1.1500F, 0.0000F, 5.7241F, 1.5500F, 6.1895F), PartPose.offsetAndRotation(34.4056F, 3.7410F, 0.0000F, 0.0000F, 0.0000F, -0.1261F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, 3.7410F, -7.3179F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0106F, -1.3500F, 0.0000F, 6.0213F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1153F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, 3.7410F, 7.3179F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0106F, -1.3500F, -2.5500F, 6.0213F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1153F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8681F, -1.1500F, -3.9849F, 5.7363F, 1.5500F, 8.1199F), PartPose.offsetAndRotation(38.9930F, 3.1147F, 0.0000F, 0.0000F, 0.0000F, -0.1453F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, 3.1147F, -5.2697F, 0.0000F, -0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0132F, -1.3500F, 0.0000F, 6.0265F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1328F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, 3.1147F, 5.2697F, 0.0000F, 0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0132F, -1.3500F, -2.5500F, 6.0265F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1328F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8752F, -1.1500F, -1.9189F, 5.7504F, 1.5500F, 3.9878F), PartPose.offsetAndRotation(43.5804F, 2.3975F, 0.0000F, 0.0000F, 0.0000F, -0.1648F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, 2.3975F, -3.2094F, 0.0000F, -0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0156F, -1.3500F, 0.0000F, 6.0312F, 1.6000F, 2.2297F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1505F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, 2.3975F, 3.2094F, 0.0000F, 0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0156F, -1.3500F, -2.2297F, 6.0312F, 1.6000F, 2.2297F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1505F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8833F, -1.1500F, -0.4000F, 5.7666F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(48.1678F, 1.5880F, 0.0000F, 0.0000F, 0.0000F, -0.1845F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, 1.5880F, -1.1382F, 0.0000F, -0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0177F, -1.3500F, 0.0000F, 6.0355F, 1.6000F, 1.1941F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1684F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, 1.5880F, 1.1382F, 0.0000F, 0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0177F, -1.3500F, -1.1941F, 6.0355F, 1.6000F, 1.1941F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1684F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -14.4274F, -1.6739F, 0.0000F, 0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8104F, -3.2931F, 0.0000F, 5.8709F, 6.5862F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3264F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -8.2912F, -1.5310F, 0.0000F, 0.4429F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7887F, -3.4681F, 0.0000F, 5.8274F, 6.9362F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2659F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -1.8051F, -1.3882F, 0.0000F, 0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7677F, -3.4681F, 0.0000F, 5.7855F, 6.9362F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2021F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -12.7773F, -3.9332F, 0.0000F, 0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0532F, -3.1250F, 0.0000F, 6.1063F, 6.2499F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2977F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -6.9774F, -3.6963F, 0.0000F, 0.4391F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0341F, -3.3000F, 0.0000F, 6.0681F, 6.5999F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2409F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -0.8275F, -3.4594F, 0.0000F, 0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0156F, -3.3000F, 0.0000F, 6.0312F, 6.5999F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1816F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -11.2941F, -6.1593F, 0.0000F, 0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0458F, -2.9718F, 0.0000F, 6.0917F, 5.9435F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2683F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -5.8006F, -5.8395F, 0.0000F, 0.4350F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0293F, -3.1468F, 0.0000F, 6.0586F, 6.2935F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2157F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, 0.0429F, -5.5197F, 0.0000F, 0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0132F, -3.1468F, 0.0000F, 6.0265F, 6.2935F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -9.9776F, -8.3513F, 0.0000F, 0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0384F, -2.8337F, 0.0000F, 6.0769F, 5.6675F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2383F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -4.7602F, -7.9596F, 0.0000F, 0.4308F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0243F, -3.0087F, 0.0000F, 6.0487F, 6.0175F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1903F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, 0.8073F, -7.5679F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0106F, -3.0087F, 0.0000F, 6.0213F, 6.0175F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1408F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -8.8275F, -10.5084F, 0.0000F, 0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0309F, -2.7112F, 0.0000F, 6.0617F, 5.4223F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2078F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -3.8552F, -10.0554F, 0.0000F, 0.4263F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0191F, -2.8862F, 0.0000F, 6.0383F, 5.7723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1647F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, 1.4672F, -9.6023F, 0.0000F, 0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0077F, -2.8862F, 0.0000F, 6.0153F, 5.7723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1206F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -7.8434F, -12.6291F, 0.0000F, 0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0230F, -2.6044F, 0.0000F, 6.0461F, 5.2087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1767F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -3.0847F, -12.1250F, 0.0000F, 0.4214F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0136F, -2.7794F, 0.0000F, 6.0271F, 5.5587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1390F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, 2.0241F, -11.6210F, 0.0000F, 0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0043F, -2.7794F, 0.0000F, 6.0085F, 5.5587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1007F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -7.0249F, -14.7113F, 0.0000F, 0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0148F, -2.5137F, 0.0000F, 6.0296F, 5.0274F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1452F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -2.4476F, -14.1662F, 0.0000F, 0.4159F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.6887F, 0.0000F, 6.0150F, 5.3774F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, 2.4798F, -13.6212F, 0.0000F, 0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0002F, -2.6887F, 0.0000F, 6.0005F, 5.3774F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0809F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -6.3718F, -16.7517F, 0.0000F, 0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0059F, -2.4396F, 0.0000F, 6.0119F, 4.8792F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1134F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -1.9426F, -16.1752F, 0.0000F, 0.4096F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0006F, -2.6146F, 0.0000F, 6.0012F, 5.2292F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0876F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, 2.8366F, -15.5988F, 0.0000F, 0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9953F, -2.6146F, 0.0000F, 5.9906F, 5.2292F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0616F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -5.8833F, -18.7448F, 0.0000F, 0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9958F, -2.3826F, 0.0000F, 5.9916F, 4.7651F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0812F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -1.5682F, -18.1461F, 0.0000F, 0.4019F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -2.5576F, 0.0000F, 5.9846F, 5.1151F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0620F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, 3.0969F, -17.5474F, 0.0000F, 0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9888F, -2.5576F, 0.0000F, 5.9777F, 5.1151F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0427F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -5.5590F, -20.6794F, 0.0000F, 0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9830F, -2.3433F, 0.0000F, 5.9659F, 4.6866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0488F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -1.3224F, -20.0670F, 0.0000F, 0.3912F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9811F, -2.5183F, 0.0000F, 5.9622F, 5.0366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0367F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, 3.2642F, -19.4545F, 0.0000F, 0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9793F, -2.5183F, 0.0000F, 5.9585F, 5.0366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0246F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -5.3976F, -22.5120F, 0.0000F, 0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9574F, -2.3229F, 0.0000F, 5.9147F, 4.6457F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0163F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -1.2019F, -21.8934F, 0.0000F, 0.3665F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9569F, -2.4979F, 0.0000F, 5.9138F, 4.9957F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0120F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, 3.3438F, -21.2747F, 0.0000F, 0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9564F, -2.4979F, 0.0000F, 5.9128F, 4.9957F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0076F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -5.3959F, -22.5120F, 0.0000F, -0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9574F, -2.3225F, 0.0000F, 5.9147F, 4.6450F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0156F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -1.2009F, -21.8934F, 0.0000F, -0.3665F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9569F, -2.4975F, 0.0000F, 5.9138F, 4.9950F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0115F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, 3.3442F, -21.2747F, 0.0000F, -0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9564F, -2.4975F, 0.0000F, 5.9128F, 4.9950F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0075F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -5.5504F, -20.6794F, 0.0000F, -0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9830F, -2.3416F, 0.0000F, 5.9659F, 4.6832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -1.3172F, -20.0670F, 0.0000F, -0.3912F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9811F, -2.5166F, 0.0000F, 5.9622F, 5.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, 3.2660F, -19.4545F, 0.0000F, -0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9793F, -2.5166F, 0.0000F, 5.9585F, 5.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0241F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -5.8610F, -18.7448F, 0.0000F, -0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9958F, -2.3781F, 0.0000F, 5.9916F, 4.7562F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0778F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -1.5548F, -18.1461F, 0.0000F, -0.4019F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -2.5531F, 0.0000F, 5.9846F, 5.1062F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, 3.1014F, -17.5474F, 0.0000F, -0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9888F, -2.5531F, 0.0000F, 5.9777F, 5.1062F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0420F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -6.3287F, -16.7517F, 0.0000F, -0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0059F, -2.4310F, 0.0000F, 6.0119F, 4.8620F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1086F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -1.9168F, -16.1752F, 0.0000F, -0.4096F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0006F, -2.6060F, 0.0000F, 6.0012F, 5.2120F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0847F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, 2.8452F, -15.5988F, 0.0000F, -0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9953F, -2.6060F, 0.0000F, 5.9906F, 5.2120F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0606F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -6.9544F, -14.7113F, 0.0000F, -0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0148F, -2.4996F, 0.0000F, 6.0296F, 4.9991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1392F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -2.4052F, -14.1662F, 0.0000F, -0.4159F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.6746F, 0.0000F, 6.0150F, 5.3491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1096F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, 2.4939F, -13.6212F, 0.0000F, -0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0002F, -2.6746F, 0.0000F, 6.0005F, 5.3491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0797F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -7.7383F, -12.6291F, 0.0000F, -0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0230F, -2.5834F, 0.0000F, 6.0461F, 5.1667F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1694F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -3.0216F, -12.1250F, 0.0000F, -0.4214F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0136F, -2.7584F, 0.0000F, 6.0271F, 5.5167F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1346F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, 2.0451F, -11.6210F, 0.0000F, -0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0043F, -2.7584F, 0.0000F, 6.0085F, 5.5167F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0992F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -8.6811F, -10.5084F, 0.0000F, -0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0309F, -2.6819F, 0.0000F, 6.0617F, 5.3638F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1993F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -3.7673F, -10.0554F, 0.0000F, -0.4263F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0191F, -2.8569F, 0.0000F, 6.0383F, 5.7138F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1595F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, 1.4964F, -9.6023F, 0.0000F, -0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0077F, -2.8569F, 0.0000F, 6.0153F, 5.7138F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1189F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -9.7831F, -8.3513F, 0.0000F, -0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0384F, -2.7948F, 0.0000F, 6.0769F, 5.5896F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2287F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -4.6434F, -7.9596F, 0.0000F, -0.4308F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0243F, -2.9698F, 0.0000F, 6.0487F, 5.9396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1844F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, 0.8462F, -7.5679F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0106F, -2.9698F, 0.0000F, 6.0213F, 5.9396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1388F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -11.0445F, -6.1593F, 0.0000F, -0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0458F, -2.9218F, 0.0000F, 6.0917F, 5.8437F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2576F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -5.6508F, -5.8395F, 0.0000F, -0.4350F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0293F, -3.0968F, 0.0000F, 6.0586F, 6.1937F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, 0.0928F, -5.5197F, 0.0000F, -0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0132F, -3.0968F, 0.0000F, 6.0265F, 6.1937F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1589F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -12.4657F, -3.9332F, 0.0000F, -0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_60_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0532F, -3.0626F, 0.0000F, 6.1063F, 6.1253F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2859F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -6.7904F, -3.6963F, 0.0000F, -0.4391F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_61_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0341F, -3.2376F, 0.0000F, 6.0681F, 6.4753F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2336F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -0.7651F, -3.4594F, 0.0000F, -0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2_0_port_p_20_2 = rootPart_0_hull_2_port_side_62_port_y_20_2.addOrReplaceChild("port_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0156F, -3.2376F, 0.0000F, 6.0312F, 6.4753F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1791F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -14.0469F, -1.6739F, 0.0000F, -0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_63_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0604F, -3.2170F, 0.0000F, 5.8709F, 6.4340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3137F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -8.0629F, -1.5310F, 0.0000F, -0.4429F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_64_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0387F, -3.3920F, 0.0000F, 5.8274F, 6.7840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2579F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -1.7290F, -1.3882F, 0.0000F, -0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2_0_port_p_21_2 = rootPart_0_hull_2_port_side_65_port_y_21_2.addOrReplaceChild("port_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0177F, -3.3920F, 0.0000F, 5.7855F, 6.7840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1993F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -14.4274F, 1.6739F, 0.0000F, -0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8104F, -3.2931F, -1.4500F, 5.8709F, 6.5862F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3264F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -8.2912F, 1.5310F, 0.0000F, -0.4429F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7887F, -3.4681F, -1.4500F, 5.8274F, 6.9362F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2659F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -1.8051F, 1.3882F, 0.0000F, -0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7677F, -3.4681F, -1.4500F, 5.7855F, 6.9362F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2021F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -12.7773F, 3.9332F, 0.0000F, -0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0532F, -3.1250F, -1.4500F, 6.1063F, 6.2499F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2977F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -6.9774F, 3.6963F, 0.0000F, -0.4391F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0341F, -3.3000F, -1.4500F, 6.0681F, 6.5999F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2409F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -0.8275F, 3.4594F, 0.0000F, -0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0156F, -3.3000F, -1.4500F, 6.0312F, 6.5999F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1816F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -11.2941F, 6.1593F, 0.0000F, -0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0458F, -2.9718F, -1.4500F, 6.0917F, 5.9435F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2683F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -5.8006F, 5.8395F, 0.0000F, -0.4350F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0293F, -3.1468F, -1.4500F, 6.0586F, 6.2935F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2157F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, 0.0429F, 5.5197F, 0.0000F, -0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0132F, -3.1468F, -1.4500F, 6.0265F, 6.2935F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -9.9776F, 8.3513F, 0.0000F, -0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0384F, -2.8337F, -1.4500F, 6.0769F, 5.6675F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2383F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -4.7602F, 7.9596F, 0.0000F, -0.4308F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0243F, -3.0087F, -1.4500F, 6.0487F, 6.0175F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1903F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, 0.8073F, 7.5679F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0106F, -3.0087F, -1.4500F, 6.0213F, 6.0175F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1408F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -8.8275F, 10.5084F, 0.0000F, -0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0309F, -2.7112F, -1.4500F, 6.0617F, 5.4223F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2078F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -3.8552F, 10.0554F, 0.0000F, -0.4263F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0191F, -2.8862F, -1.4500F, 6.0383F, 5.7723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1647F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, 1.4672F, 9.6023F, 0.0000F, -0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0077F, -2.8862F, -1.4500F, 6.0153F, 5.7723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1206F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -7.8434F, 12.6291F, 0.0000F, -0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0230F, -2.6044F, -1.4500F, 6.0461F, 5.2087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1767F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -3.0847F, 12.1250F, 0.0000F, -0.4214F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0136F, -2.7794F, -1.4500F, 6.0271F, 5.5587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1390F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, 2.0241F, 11.6210F, 0.0000F, -0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0043F, -2.7794F, -1.4500F, 6.0085F, 5.5587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1007F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -7.0249F, 14.7113F, 0.0000F, -0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0148F, -2.5137F, -1.4500F, 6.0296F, 5.0274F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1452F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -2.4476F, 14.1662F, 0.0000F, -0.4159F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.6887F, -1.4500F, 6.0150F, 5.3774F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1133F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, 2.4798F, 13.6212F, 0.0000F, -0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0002F, -2.6887F, -1.4500F, 6.0005F, 5.3774F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0809F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -6.3718F, 16.7517F, 0.0000F, -0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0059F, -2.4396F, -1.4500F, 6.0119F, 4.8792F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1134F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -1.9426F, 16.1752F, 0.0000F, -0.4096F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0006F, -2.6146F, -1.4500F, 6.0012F, 5.2292F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0876F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, 2.8366F, 15.5988F, 0.0000F, -0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9953F, -2.6146F, -1.4500F, 5.9906F, 5.2292F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0616F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -5.8833F, 18.7448F, 0.0000F, -0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9958F, -2.3826F, -1.4500F, 5.9916F, 4.7651F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0812F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -1.5682F, 18.1461F, 0.0000F, -0.4019F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -2.5576F, -1.4500F, 5.9846F, 5.1151F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0620F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, 3.0969F, 17.5474F, 0.0000F, -0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9888F, -2.5576F, -1.4500F, 5.9777F, 5.1151F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0427F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -5.5590F, 20.6794F, 0.0000F, -0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9830F, -2.3433F, -1.4500F, 5.9659F, 4.6866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0488F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -1.3224F, 20.0670F, 0.0000F, -0.3912F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9811F, -2.5183F, -1.4500F, 5.9622F, 5.0366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0367F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, 3.2642F, 19.4545F, 0.0000F, -0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9793F, -2.5183F, -1.4500F, 5.9585F, 5.0366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0246F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -5.3976F, 22.5120F, 0.0000F, -0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9574F, -2.3229F, -1.4500F, 5.9147F, 4.6457F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0163F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -1.2019F, 21.8934F, 0.0000F, -0.3665F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9569F, -2.4979F, -1.4500F, 5.9138F, 4.9957F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0120F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, 3.3438F, 21.2747F, 0.0000F, -0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9564F, -2.4979F, -1.4500F, 5.9128F, 4.9957F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0076F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -5.3959F, 22.5120F, 0.0000F, 0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9574F, -2.3225F, -1.4500F, 5.9147F, 4.6450F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0156F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -1.2009F, 21.8934F, 0.0000F, 0.3665F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9569F, -2.4975F, -1.4500F, 5.9138F, 4.9950F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0115F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, 3.3442F, 21.2747F, 0.0000F, 0.3660F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9564F, -2.4975F, -1.4500F, 5.9128F, 4.9950F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0075F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -5.5504F, 20.6794F, 0.0000F, 0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9830F, -2.3416F, -1.4500F, 5.9659F, 4.6832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -1.3172F, 20.0670F, 0.0000F, 0.3912F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9811F, -2.5166F, -1.4500F, 5.9622F, 5.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0354F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, 3.2660F, 19.4545F, 0.0000F, 0.3894F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9793F, -2.5166F, -1.4500F, 5.9585F, 5.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0241F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -5.8610F, 18.7448F, 0.0000F, 0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9958F, -2.3781F, -1.4500F, 5.9916F, 4.7562F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0778F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -1.5548F, 18.1461F, 0.0000F, 0.4019F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -2.5531F, -1.4500F, 5.9846F, 5.1062F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0600F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, 3.1014F, 17.5474F, 0.0000F, 0.3986F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9888F, -2.5531F, -1.4500F, 5.9777F, 5.1062F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0420F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -6.3287F, 16.7517F, 0.0000F, 0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0059F, -2.4310F, -1.4500F, 6.0119F, 4.8620F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1086F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -1.9168F, 16.1752F, 0.0000F, 0.4096F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0006F, -2.6060F, -1.4500F, 6.0012F, 5.2120F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0847F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, 2.8452F, 15.5988F, 0.0000F, 0.4047F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9953F, -2.6060F, -1.4500F, 5.9906F, 5.2120F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0606F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -6.9544F, 14.7113F, 0.0000F, 0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0148F, -2.4996F, -1.4500F, 6.0296F, 4.9991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1392F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -2.4052F, 14.1662F, 0.0000F, 0.4159F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.6746F, -1.4500F, 6.0150F, 5.3491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1096F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, 2.4939F, 13.6212F, 0.0000F, 0.4093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0002F, -2.6746F, -1.4500F, 6.0005F, 5.3491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0797F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -7.7383F, 12.6291F, 0.0000F, 0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0230F, -2.5834F, -1.4500F, 6.0461F, 5.1667F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1694F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -3.0216F, 12.1250F, 0.0000F, 0.4214F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0136F, -2.7584F, -1.4500F, 6.0271F, 5.5167F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1346F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, 2.0451F, 11.6210F, 0.0000F, 0.4130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0043F, -2.7584F, -1.4500F, 6.0085F, 5.5167F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0992F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -8.6811F, 10.5084F, 0.0000F, 0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0309F, -2.6819F, -1.4500F, 6.0617F, 5.3638F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1993F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -3.7673F, 10.0554F, 0.0000F, 0.4263F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0191F, -2.8569F, -1.4500F, 6.0383F, 5.7138F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1595F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, 1.4964F, 9.6023F, 0.0000F, 0.4161F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0077F, -2.8569F, -1.4500F, 6.0153F, 5.7138F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1189F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -9.7831F, 8.3513F, 0.0000F, 0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0384F, -2.7948F, -1.4500F, 6.0769F, 5.5896F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2287F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -4.6434F, 7.9596F, 0.0000F, 0.4308F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0243F, -2.9698F, -1.4500F, 6.0487F, 5.9396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1844F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, 0.8462F, 7.5679F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0106F, -2.9698F, -1.4500F, 6.0213F, 5.9396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1388F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -11.0445F, 6.1593F, 0.0000F, 0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0458F, -2.9218F, -1.4500F, 6.0917F, 5.8437F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2576F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -5.6508F, 5.8395F, 0.0000F, 0.4350F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0293F, -3.0968F, -1.4500F, 6.0586F, 6.1937F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, 0.0928F, 5.5197F, 0.0000F, 0.4211F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0132F, -3.0968F, -1.4500F, 6.0265F, 6.1937F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1589F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -12.4657F, 3.9332F, 0.0000F, 0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_60_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0532F, -3.0626F, -1.4500F, 6.1063F, 6.1253F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2859F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -6.7904F, 3.6963F, 0.0000F, 0.4391F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_61_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0341F, -3.2376F, -1.4500F, 6.0681F, 6.4753F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2336F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -0.7651F, 3.4594F, 0.0000F, 0.4232F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2_0_stbd_p_20_2 = rootPart_0_hull_3_starboard_side_62_stbd_y_20_2.addOrReplaceChild("stbd_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0156F, -3.2376F, -1.4500F, 6.0312F, 6.4753F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1791F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -14.0469F, 1.6739F, 0.0000F, 0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_63_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0604F, -3.2170F, -1.4500F, 5.8709F, 6.4340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3137F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -8.0629F, 1.5310F, 0.0000F, 0.4429F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_64_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0387F, -3.3920F, -1.4500F, 5.8274F, 6.7840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2579F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -1.7290F, 1.3882F, 0.0000F, 0.4250F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2_0_stbd_p_21_2 = rootPart_0_hull_3_starboard_side_65_stbd_y_21_2.addOrReplaceChild("stbd_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0177F, -3.3920F, -1.4500F, 5.7855F, 6.7840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1993F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-51.8615F, -19.3750F, -1.3500F, 2.8000F, 21.5350F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_post = rootPart_0_hull_4_bow.addOrReplaceChild("bow_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.4000F, -9.8000F, -1.0500F, 2.4000F, 11.2000F, 2.1000F), PartPose.offsetAndRotation(-51.0615F, -16.7750F, 0.0000F, 0.0000F, 0.0000F, -0.2400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(49.0615F, -18.8750F, -1.3500F, 2.8000F, 21.0350F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_5_stern_0_stern_post = rootPart_0_hull_5_stern.addOrReplaceChild("stern_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.0000F, -8.5000F, -1.0000F, 2.2000F, 9.8000F, 2.0000F), PartPose.offsetAndRotation(51.0615F, -16.2750F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-44.0804F, 0.4475F, -1.7014F, 1.0000F, 0.8500F, 3.5528F)
            .texOffs(0, 36).addBox(-34.9056F, 1.7910F, -5.8220F, 1.0000F, 0.8500F, 11.7940F)
            .texOffs(0, 36).addBox(-25.7308F, 2.7784F, -9.8909F, 1.0000F, 0.8500F, 10.0409F)
            .texOffs(0, 36).addBox(-25.7308F, 2.7784F, 0.0000F, 1.0000F, 0.8500F, 10.0409F)
            .texOffs(0, 36).addBox(-16.5559F, 3.4262F, -13.8912F, 1.0000F, 0.8500F, 14.0412F)
            .texOffs(0, 36).addBox(-16.5559F, 3.4262F, 0.0000F, 1.0000F, 0.8500F, 14.0412F)
            .texOffs(0, 36).addBox(-7.3811F, 3.7575F, -17.7884F, 1.0000F, 0.8500F, 12.0089F)
            .texOffs(0, 36).addBox(-7.3811F, 3.7575F, -5.9295F, 1.0000F, 0.8500F, 12.0089F)
            .texOffs(0, 36).addBox(-7.3811F, 3.7575F, 5.9295F, 1.0000F, 0.8500F, 12.0089F)
            .texOffs(0, 36).addBox(1.7937F, 3.8167F, -19.6706F, 1.0000F, 0.8500F, 13.2638F)
            .texOffs(0, 36).addBox(1.7937F, 3.8167F, -6.5569F, 1.0000F, 0.8500F, 13.2638F)
            .texOffs(0, 36).addBox(1.7937F, 3.8167F, 6.5569F, 1.0000F, 0.8500F, 13.2638F)
            .texOffs(0, 36).addBox(10.9685F, 3.6295F, -15.8564F, 1.0000F, 0.8500F, 10.7209F)
            .texOffs(0, 36).addBox(10.9685F, 3.6295F, -5.2855F, 1.0000F, 0.8500F, 10.7209F)
            .texOffs(0, 36).addBox(10.9685F, 3.6295F, 5.2855F, 1.0000F, 0.8500F, 10.7209F)
            .texOffs(0, 36).addBox(20.1434F, 3.1435F, -11.9011F, 1.0000F, 0.8500F, 12.0511F)
            .texOffs(0, 36).addBox(20.1434F, 3.1435F, 0.0000F, 1.0000F, 0.8500F, 12.0511F)
            .texOffs(0, 36).addBox(29.3182F, 2.3283F, -7.8637F, 1.0000F, 0.8500F, 8.0137F)
            .texOffs(0, 36).addBox(29.3182F, 2.3283F, 0.0000F, 1.0000F, 0.8500F, 8.0137F)
            .texOffs(0, 36).addBox(38.4930F, 1.1647F, -3.7674F, 1.0000F, 0.8500F, 7.6849F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -18.4205F, 1.9739F, 0.0000F, -0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2104F, -0.7500F, -2.0500F, 6.4209F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3568F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.1678F, -18.4205F, -1.9739F, 0.0000F, 0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2104F, -0.7500F, 0.0000F, 6.4209F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3568F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -16.6023F, 4.2332F, 0.0000F, -0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2032F, -0.7500F, -2.0500F, 6.4063F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3262F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.5804F, -16.6023F, -4.2332F, 0.0000F, 0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2032F, -0.7500F, 0.0000F, 6.4063F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3262F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -14.9659F, 6.4593F, 0.0000F, -0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1958F, -0.7500F, -2.0500F, 6.3917F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2947F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-38.9930F, -14.9659F, -6.4593F, 0.0000F, 0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1958F, -0.7500F, 0.0000F, 6.3917F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2947F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -13.5114F, 8.6513F, 0.0000F, -0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1884F, -0.7500F, -2.0500F, 6.3769F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2624F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.4056F, -13.5114F, -8.6513F, 0.0000F, 0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1884F, -0.7500F, 0.0000F, 6.3769F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2624F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -12.2386F, 10.8084F, 0.0000F, -0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1809F, -0.7500F, -2.0500F, 6.3617F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2294F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.8182F, -12.2386F, -10.8084F, 0.0000F, 0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1809F, -0.7500F, 0.0000F, 6.3617F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2294F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -11.1477F, 12.9291F, 0.0000F, -0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1730F, -0.7500F, -2.0500F, 6.3461F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1956F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.2308F, -11.1477F, -12.9291F, 0.0000F, 0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1730F, -0.7500F, 0.0000F, 6.3461F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1956F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -10.2386F, 15.0113F, 0.0000F, -0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1648F, -0.7500F, -2.0500F, 6.3296F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1613F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.6434F, -10.2386F, -15.0113F, 0.0000F, 0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1648F, -0.7500F, 0.0000F, 6.3296F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1613F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -9.5114F, 17.0517F, 0.0000F, -0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.7500F, -2.0500F, 6.3119F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1263F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.0559F, -9.5114F, -17.0517F, 0.0000F, 0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.7500F, 0.0000F, 6.3119F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1263F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -8.9659F, 19.0448F, 0.0000F, -0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1458F, -0.7500F, -2.0500F, 6.2916F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0908F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.4685F, -8.9659F, -19.0448F, 0.0000F, 0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1458F, -0.7500F, 0.0000F, 6.2916F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0908F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -8.6023F, 20.9794F, 0.0000F, -0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1330F, -0.7500F, -2.0500F, 6.2659F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0549F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8811F, -8.6023F, -20.9794F, 0.0000F, 0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1330F, -0.7500F, 0.0000F, 6.2659F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0549F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -8.4205F, 22.8120F, 0.0000F, -0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1074F, -0.7500F, -2.0500F, 6.2147F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0185F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.2937F, -8.4205F, -22.8120F, 0.0000F, 0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1074F, -0.7500F, 0.0000F, 6.2147F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0185F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -8.4184F, 22.8120F, 0.0000F, 0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1074F, -0.7500F, -2.0500F, 6.2147F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0177F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2937F, -8.4184F, -22.8120F, 0.0000F, -0.3670F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1074F, -0.7500F, 0.0000F, 6.2147F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0177F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -8.5919F, 20.9794F, 0.0000F, 0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1330F, -0.7500F, -2.0500F, 6.2659F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0524F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8811F, -8.5919F, -20.9794F, 0.0000F, -0.3930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1330F, -0.7500F, 0.0000F, 6.2659F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0524F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -8.9390F, 19.0448F, 0.0000F, 0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1458F, -0.7500F, -2.0500F, 6.2916F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0867F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(11.4685F, -8.9390F, -19.0448F, 0.0000F, -0.4052F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1458F, -0.7500F, 0.0000F, 6.2916F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0867F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -9.4597F, 17.0517F, 0.0000F, 0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.7500F, -2.0500F, 6.3119F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1206F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(16.0559F, -9.4597F, -17.0517F, 0.0000F, -0.4145F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1559F, -0.7500F, 0.0000F, 6.3119F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1206F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -10.1539F, 15.0113F, 0.0000F, 0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1648F, -0.7500F, -2.0500F, 6.3296F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1540F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(20.6434F, -10.1539F, -15.0113F, 0.0000F, -0.4225F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1648F, -0.7500F, 0.0000F, 6.3296F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1540F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -11.0217F, 12.9291F, 0.0000F, 0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1730F, -0.7500F, -2.0500F, 6.3461F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1870F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(25.2308F, -11.0217F, -12.9291F, 0.0000F, -0.4297F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1730F, -0.7500F, 0.0000F, 6.3461F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1870F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -12.0630F, 10.8084F, 0.0000F, 0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1809F, -0.7500F, -2.0500F, 6.3617F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2193F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(29.8182F, -12.0630F, -10.8084F, 0.0000F, -0.4364F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1809F, -0.7500F, 0.0000F, 6.3617F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2193F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -13.2779F, 8.6513F, 0.0000F, 0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1884F, -0.7500F, -2.0500F, 6.3769F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2510F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(34.4056F, -13.2779F, -8.6513F, 0.0000F, -0.4427F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1884F, -0.7500F, 0.0000F, 6.3769F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2510F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -14.6663F, 6.4593F, 0.0000F, 0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1958F, -0.7500F, -2.0500F, 6.3917F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2820F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(38.9930F, -14.6663F, -6.4593F, 0.0000F, -0.4488F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1958F, -0.7500F, 0.0000F, 6.3917F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2820F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -16.2283F, 4.2332F, 0.0000F, 0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_40_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2032F, -0.7500F, -2.0500F, 6.4063F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3123F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(43.5804F, -16.2283F, -4.2332F, 0.0000F, -0.4547F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_41_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2032F, -0.7500F, 0.0000F, 6.4063F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3123F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -17.9638F, 1.9739F, 0.0000F, 0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_42_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2104F, -0.7500F, -2.0500F, 6.4209F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3419F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(48.1678F, -17.9638F, -1.9739F, 0.0000F, -0.4605F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_43_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2104F, -0.7500F, 0.0000F, 6.4209F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3419F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-42.3877F, -4.9300F, -5.0766F, 8.0569F, 1.3500F, 10.3033F)
            .texOffs(64, 0).addBox(-34.6808F, -4.9300F, -8.5079F, 8.0569F, 1.3500F, 8.6579F)
            .texOffs(64, 0).addBox(-34.6808F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 8.6579F)
            .texOffs(64, 0).addBox(-26.9740F, -4.9300F, -11.8961F, 8.0569F, 1.3500F, 12.0461F)
            .texOffs(64, 0).addBox(-26.9740F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 12.0461F)
            .texOffs(64, 0).addBox(-19.2671F, -4.9300F, -15.2272F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(-19.2671F, -4.9300F, -5.0757F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(-19.2671F, -4.9300F, 5.0757F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(-11.5603F, -4.9300F, -18.4724F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(-11.5603F, -4.9300F, -9.2362F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(-11.5603F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(-11.5603F, -4.9300F, 9.2362F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(-3.8534F, -4.9300F, -21.5038F, 8.0569F, 1.3500F, 10.9019F)
            .texOffs(64, 0).addBox(-3.8534F, -4.9300F, -10.7519F, 8.0569F, 1.3500F, 10.9019F)
            .texOffs(64, 0).addBox(-3.8534F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 10.9019F)
            .texOffs(64, 0).addBox(-3.8534F, -4.9300F, 10.7519F, 8.0569F, 1.3500F, 10.9019F)
            .texOffs(64, 0).addBox(3.8534F, -4.9300F, -18.4724F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(3.8534F, -4.9300F, -9.2362F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(3.8534F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(3.8534F, -4.9300F, 9.2362F, 8.0569F, 1.3500F, 9.3862F)
            .texOffs(64, 0).addBox(11.5603F, -4.9300F, -15.2272F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(11.5603F, -4.9300F, -5.0757F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(11.5603F, -4.9300F, 5.0757F, 8.0569F, 1.3500F, 10.3015F)
            .texOffs(64, 0).addBox(19.2671F, -4.9300F, -11.8961F, 8.0569F, 1.3500F, 12.0461F)
            .texOffs(64, 0).addBox(19.2671F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 12.0461F)
            .texOffs(64, 0).addBox(26.9740F, -4.9300F, -8.5079F, 8.0569F, 1.3500F, 8.6579F)
            .texOffs(64, 0).addBox(26.9740F, -4.9300F, 0.0000F, 8.0569F, 1.3500F, 8.6579F)
            .texOffs(64, 0).addBox(34.6808F, -4.9300F, -5.0766F, 8.0569F, 1.3500F, 10.3033F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -5.5300F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-28.7492F, -6.5300F, -9.8870F, 3.0000F, 1.0000F, 10.0370F)
            .texOffs(64, 0).addBox(-28.7492F, -6.5300F, 0.0000F, 3.0000F, 1.0000F, 10.0370F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-10.5831F, -6.5300F, -17.7016F, 3.0000F, 1.0000F, 11.9511F)
            .texOffs(64, 0).addBox(-10.5831F, -6.5300F, -5.9005F, 3.0000F, 1.0000F, 11.9511F)
            .texOffs(64, 0).addBox(-10.5831F, -6.5300F, 5.9005F, 3.0000F, 1.0000F, 11.9511F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(7.5831F, -6.5300F, -17.7016F, 3.0000F, 1.0000F, 11.9511F)
            .texOffs(64, 0).addBox(7.5831F, -6.5300F, -5.9005F, 3.0000F, 1.0000F, 11.9511F)
            .texOffs(64, 0).addBox(7.5831F, -6.5300F, 5.9005F, 3.0000F, 1.0000F, 11.9511F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(25.7492F, -6.5300F, -9.8870F, 3.0000F, 1.0000F, 10.0370F)
            .texOffs(64, 0).addBox(25.7492F, -6.5300F, 0.0000F, 3.0000F, 1.0000F, 10.0370F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(49.2615F, -3.6250F, 4.5706F));
        PartDefinition rootPart_3_propulsion_1_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -14.3333F, -1.2500F, 2.5000F, 14.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -28.6667F, -1.2500F, 2.5000F, 14.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -43.0000F, -1.2500F, 2.5000F, 14.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -57.3333F, -0.9500F, 1.9000F, 14.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -71.6667F, -0.9500F, 1.9000F, 14.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -86.0000F, -0.7000F, 1.4000F, 14.5833F, 1.4000F), PartPose.offset(2.0000F, -4.9300F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_mast_0_0_yard_0 = rootPart_3_propulsion_1_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -23.0000F, 1.7000F, 1.6000F, 15.5333F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -7.6667F, 1.7000F, 1.6000F, 15.5333F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 7.6667F, 1.7000F, 1.6000F, 15.5333F), PartPose.offset(0.0000F, -61.9200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -14.4031F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -28.8063F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -43.2094F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -57.6126F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -72.0157F, -0.4000F, 0.8000F, 14.5531F, 0.8000F), PartPose.offsetAndRotation(2.0000F, -8.4915F, -21.6685F, -0.3056F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -14.4031F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -28.8063F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -43.2094F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -57.6126F, -0.4000F, 0.8000F, 14.5531F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -72.0157F, -0.4000F, 0.8000F, 14.5531F, 0.8000F), PartPose.offsetAndRotation(2.0000F, -8.4915F, 21.6685F, 0.3056F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.7994F, -0.4000F, 0.8000F, 15.9494F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.5989F, -0.4000F, 0.8000F, 15.9494F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.3983F, -0.4000F, 0.8000F, 15.9494F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.1978F, -0.4000F, 0.8000F, 15.9494F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -78.9972F, -0.4000F, 0.8000F, 15.9494F, 0.8000F), PartPose.offsetAndRotation(-51.9615F, -19.4750F, 0.0000F, 0.0000F, 0.0000F, 0.7520F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-9.0831F, -4.9300F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(8.0738F, -4.9300F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-15.1385F, -4.9300F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(14.1292F, -4.9300F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
