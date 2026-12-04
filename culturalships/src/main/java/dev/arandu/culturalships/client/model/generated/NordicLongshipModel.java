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

public final class NordicLongshipModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "nordic_longship"), "main");

    public NordicLongshipModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5814F, -0.3000F, -0.6000F, 5.1629F, 2.0000F, 1.2000F), PartPose.offset(-68.6878F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5814F, -0.3000F, -0.6000F, 5.1629F, 2.0000F, 1.2000F), PartPose.offset(-64.5249F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5817F, -0.3000F, -0.6736F, 5.1633F, 2.0000F, 1.3472F), PartPose.offsetAndRotation(-60.3620F, -1.1600F, 0.0000F, 0.0000F, 0.0000F, 0.0144F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6135F, -0.3000F, -0.9004F, 5.2270F, 2.0000F, 1.8007F), PartPose.offsetAndRotation(-56.1991F, -0.7633F, 0.0000F, 0.0000F, 0.0000F, 0.1744F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6083F, -0.3000F, -1.1164F, 5.2167F, 2.0000F, 2.2329F), PartPose.offsetAndRotation(-52.0362F, -0.0609F, 0.0000F, 0.0000F, 0.0000F, 0.1599F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6037F, -0.3000F, -1.3215F, 5.2073F, 2.0000F, 2.6431F), PartPose.offsetAndRotation(-47.8733F, 0.5798F, 0.0000F, 0.0000F, 0.0000F, 0.1455F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5995F, -0.3000F, -1.4000F, 5.1990F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-43.7104F, 1.1595F, 0.0000F, 0.0000F, 0.0000F, 0.1312F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5958F, -0.3000F, -1.4000F, 5.1916F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-39.5475F, 1.6791F, 0.0000F, 0.0000F, 0.0000F, 0.1171F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5926F, -0.3000F, -1.4000F, 5.1851F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-35.3846F, 2.1394F, 0.0000F, 0.0000F, 0.0000F, 0.1031F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5898F, -0.3000F, -1.4000F, 5.1796F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-31.2217F, 2.5414F, 0.0000F, 0.0000F, 0.0000F, 0.0894F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5875F, -0.3000F, -1.4000F, 5.1749F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-27.0588F, 2.8862F, 0.0000F, 0.0000F, 0.0000F, 0.0759F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5855F, -0.3000F, -1.4000F, 5.1711F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-22.8959F, 3.1751F, 0.0000F, 0.0000F, 0.0000F, 0.0627F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5840F, -0.3000F, -1.4000F, 5.1681F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-18.7330F, 3.4094F, 0.0000F, 0.0000F, 0.0000F, 0.0498F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5829F, -0.3000F, -1.4000F, 5.1658F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-14.5701F, 3.5908F, 0.0000F, 0.0000F, 0.0000F, 0.0373F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5821F, -0.3000F, -1.4000F, 5.1642F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-10.4072F, 3.7213F, 0.0000F, 0.0000F, 0.0000F, 0.0254F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5817F, -0.3000F, -1.4000F, 5.1633F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-6.2443F, 3.8035F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5815F, -0.3000F, -1.4000F, 5.1629F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-2.0814F, 3.8414F, 0.0000F, 0.0000F, 0.0000F, 0.0041F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5815F, -0.3000F, -1.4000F, 5.1629F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(2.0814F, 3.8414F, 0.0000F, 0.0000F, 0.0000F, -0.0041F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5817F, -0.3000F, -1.4000F, 5.1633F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(6.2443F, 3.8035F, 0.0000F, 0.0000F, 0.0000F, -0.0141F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5821F, -0.3000F, -1.4000F, 5.1642F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(10.4072F, 3.7213F, 0.0000F, 0.0000F, 0.0000F, -0.0254F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5829F, -0.3000F, -1.4000F, 5.1658F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(14.5701F, 3.5908F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5840F, -0.3000F, -1.4000F, 5.1681F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(18.7330F, 3.4094F, 0.0000F, 0.0000F, 0.0000F, -0.0498F));
        PartDefinition rootPart_0_hull_0_keel_22_keel_grp_22 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5855F, -0.3000F, -1.4000F, 5.1711F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(22.8959F, 3.1751F, 0.0000F, 0.0000F, 0.0000F, -0.0627F));
        PartDefinition rootPart_0_hull_0_keel_23_keel_grp_23 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5875F, -0.3000F, -1.4000F, 5.1749F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(27.0588F, 2.8862F, 0.0000F, 0.0000F, 0.0000F, -0.0759F));
        PartDefinition rootPart_0_hull_0_keel_24_keel_grp_24 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5898F, -0.3000F, -1.4000F, 5.1796F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(31.2217F, 2.5414F, 0.0000F, 0.0000F, 0.0000F, -0.0894F));
        PartDefinition rootPart_0_hull_0_keel_25_keel_grp_25 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5926F, -0.3000F, -1.4000F, 5.1851F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(35.3846F, 2.1394F, 0.0000F, 0.0000F, 0.0000F, -0.1031F));
        PartDefinition rootPart_0_hull_0_keel_26_keel_grp_26 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_26", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5958F, -0.3000F, -1.4000F, 5.1916F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(39.5475F, 1.6791F, 0.0000F, 0.0000F, 0.0000F, -0.1171F));
        PartDefinition rootPart_0_hull_0_keel_27_keel_grp_27 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_27", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5995F, -0.3000F, -1.4000F, 5.1990F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(43.7104F, 1.1595F, 0.0000F, 0.0000F, 0.0000F, -0.1312F));
        PartDefinition rootPart_0_hull_0_keel_28_keel_grp_28 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_28", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6037F, -0.3000F, -1.3215F, 5.2073F, 2.0000F, 2.6431F), PartPose.offsetAndRotation(47.8733F, 0.5798F, 0.0000F, 0.0000F, 0.0000F, -0.1455F));
        PartDefinition rootPart_0_hull_0_keel_29_keel_grp_29 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_29", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6083F, -0.3000F, -1.1164F, 5.2167F, 2.0000F, 2.2329F), PartPose.offsetAndRotation(52.0362F, -0.0609F, 0.0000F, 0.0000F, 0.0000F, -0.1599F));
        PartDefinition rootPart_0_hull_0_keel_30_keel_grp_30 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_30", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6135F, -0.3000F, -0.9004F, 5.2270F, 2.0000F, 1.8007F), PartPose.offsetAndRotation(56.1991F, -0.7633F, 0.0000F, 0.0000F, 0.0000F, -0.1744F));
        PartDefinition rootPart_0_hull_0_keel_31_keel_grp_31 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_31", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5817F, -0.3000F, -0.6736F, 5.1633F, 2.0000F, 1.3472F), PartPose.offsetAndRotation(60.3620F, -1.1600F, 0.0000F, 0.0000F, 0.0000F, -0.0144F));
        PartDefinition rootPart_0_hull_0_keel_32_keel_grp_32 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_32", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5814F, -0.3000F, -0.6000F, 5.1629F, 2.0000F, 1.2000F), PartPose.offset(64.5249F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_33_keel_grp_33 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_33", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5814F, -0.3000F, -0.6000F, 5.1629F, 2.0000F, 1.2000F), PartPose.offset(68.6878F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6314F, -1.1500F, -0.4000F, 5.2629F, 1.5500F, 0.9500F), PartPose.offset(-68.6878F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -1.1900F, -0.8009F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6963F, -1.3500F, 0.0000F, 5.3926F, 1.6000F, 1.0255F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -1.1900F, 0.8009F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6963F, -1.3500F, -1.0255F, 5.3926F, 1.6000F, 1.0255F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6314F, -1.1500F, -1.2444F, 5.2629F, 1.5500F, 2.6387F), PartPose.offset(-64.5249F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -1.1900F, -2.1749F, 0.0000F, 0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6875F, -1.3500F, 0.0000F, 5.3751F, 1.6000F, 1.7124F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -1.1900F, 2.1749F, 0.0000F, -0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6875F, -1.3500F, -1.7124F, 5.3751F, 1.6000F, 1.7124F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -2.5904F, 5.2633F, 1.5500F, 5.3308F), PartPose.offsetAndRotation(-60.3620F, -1.1600F, 0.0000F, 0.0000F, 0.0000F, 0.0144F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -1.1600F, -3.4923F, 0.0000F, 0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6789F, -1.3500F, 0.0000F, 5.3579F, 1.6000F, 2.3712F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0138F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -1.1600F, 3.4923F, 0.0000F, -0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6789F, -1.3500F, -2.3712F, 5.3579F, 1.6000F, 2.3712F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0138F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6635F, -1.1500F, -3.8793F, 5.3270F, 1.5500F, 7.9086F), PartPose.offsetAndRotation(-56.1991F, -0.7633F, 0.0000F, 0.0000F, 0.0000F, 0.1744F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -0.7633F, -4.7520F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6705F, -1.3500F, 0.0000F, 5.3409F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1674F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -0.7633F, 4.7520F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6705F, -1.3500F, -2.5500F, 5.3409F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1674F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6583F, -1.1500F, -5.1097F, 5.3167F, 1.5500F, 10.3694F), PartPose.offsetAndRotation(-52.0362F, -0.0609F, 0.0000F, 0.0000F, 0.0000F, 0.1599F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -0.0609F, -5.9524F, 0.0000F, 0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6621F, -1.3500F, 0.0000F, 5.3243F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1540F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -0.0609F, 5.9524F, 0.0000F, -0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6621F, -1.3500F, -2.5500F, 5.3243F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1540F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6537F, -1.1500F, -6.2801F, 5.3073F, 1.5500F, 6.4301F)
            .texOffs(64, 0).addBox(-2.6537F, -1.1500F, 0.0000F, 5.3073F, 1.5500F, 6.4301F), PartPose.offsetAndRotation(-47.8733F, 0.5798F, 0.0000F, 0.0000F, 0.0000F, 0.1455F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, 0.5798F, -7.0919F, 0.0000F, 0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6540F, -1.3500F, 0.0000F, 5.3080F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1407F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, 0.5798F, 7.0919F, 0.0000F, -0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6540F, -1.3500F, -2.5500F, 5.3080F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1407F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6495F, -1.1500F, -7.3887F, 5.2990F, 1.5500F, 7.5387F)
            .texOffs(64, 0).addBox(-2.6495F, -1.1500F, 0.0000F, 5.2990F, 1.5500F, 7.5387F), PartPose.offsetAndRotation(-43.7104F, 1.1595F, 0.0000F, 0.0000F, 0.0000F, 0.1312F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, 1.1595F, -8.1687F, 0.0000F, 0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6460F, -1.3500F, 0.0000F, 5.2920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1273F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, 1.1595F, 8.1687F, 0.0000F, -0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6460F, -1.3500F, -2.5500F, 5.2920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1273F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6458F, -1.1500F, -8.4336F, 5.2916F, 1.5500F, 8.5836F)
            .texOffs(64, 0).addBox(-2.6458F, -1.1500F, 0.0000F, 5.2916F, 1.5500F, 8.5836F), PartPose.offsetAndRotation(-39.5475F, 1.6791F, 0.0000F, 0.0000F, 0.0000F, 0.1171F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, 1.6791F, -9.1807F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6382F, -1.3500F, 0.0000F, 5.2765F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1140F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, 1.6791F, 9.1807F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6382F, -1.3500F, -2.5500F, 5.2765F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1140F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6426F, -1.1500F, -9.4127F, 5.2851F, 1.5500F, 9.5627F)
            .texOffs(64, 0).addBox(-2.6426F, -1.1500F, 0.0000F, 5.2851F, 1.5500F, 9.5627F), PartPose.offsetAndRotation(-35.3846F, 2.1394F, 0.0000F, 0.0000F, 0.0000F, 0.1031F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, 2.1394F, -10.1256F, 0.0000F, 0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6307F, -1.3500F, 0.0000F, 5.2614F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1008F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, 2.1394F, 10.1256F, 0.0000F, -0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6307F, -1.3500F, -2.5500F, 5.2614F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1008F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6398F, -1.1500F, -10.3235F, 5.2796F, 1.5500F, 10.4735F)
            .texOffs(64, 0).addBox(-2.6398F, -1.1500F, 0.0000F, 5.2796F, 1.5500F, 10.4735F), PartPose.offsetAndRotation(-31.2217F, 2.5414F, 0.0000F, 0.0000F, 0.0000F, 0.0894F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, 2.5414F, -11.0008F, 0.0000F, 0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6234F, -1.3500F, 0.0000F, 5.2467F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0876F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, 2.5414F, 11.0008F, 0.0000F, -0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6234F, -1.3500F, -2.5500F, 5.2467F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0876F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6375F, -1.1500F, -11.1631F, 5.2749F, 1.5500F, 11.3131F)
            .texOffs(64, 0).addBox(-2.6375F, -1.1500F, 0.0000F, 5.2749F, 1.5500F, 11.3131F), PartPose.offsetAndRotation(-27.0588F, 2.8862F, 0.0000F, 0.0000F, 0.0000F, 0.0759F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, 2.8862F, -11.8031F, 0.0000F, 0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6163F, -1.3500F, 0.0000F, 5.2326F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0746F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, 2.8862F, 11.8031F, 0.0000F, -0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6163F, -1.3500F, -2.5500F, 5.2326F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0746F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6355F, -1.1500F, -11.9281F, 5.2711F, 1.5500F, 12.0781F)
            .texOffs(64, 0).addBox(-2.6355F, -1.1500F, 0.0000F, 5.2711F, 1.5500F, 12.0781F), PartPose.offsetAndRotation(-22.8959F, 3.1751F, 0.0000F, 0.0000F, 0.0000F, 0.0627F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, 3.1751F, -12.5287F, 0.0000F, 0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6095F, -1.3500F, 0.0000F, 5.2191F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0618F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, 3.1751F, 12.5287F, 0.0000F, -0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6095F, -1.3500F, -2.5500F, 5.2191F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0618F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, -12.6143F, 5.2681F, 1.5500F, 8.5595F)
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, -4.2048F, 5.2681F, 1.5500F, 8.5595F)
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, 4.2048F, 5.2681F, 1.5500F, 8.5595F), PartPose.offsetAndRotation(-18.7330F, 3.4094F, 0.0000F, 0.0000F, 0.0000F, 0.0498F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, 3.4094F, -13.1729F, 0.0000F, 0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6031F, -1.3500F, 0.0000F, 5.2062F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0493F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, 3.4094F, 13.1729F, 0.0000F, -0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6031F, -1.3500F, -2.5500F, 5.2062F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0493F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, -13.2165F, 5.2658F, 1.5500F, 8.9610F)
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, -4.4055F, 5.2658F, 1.5500F, 8.9610F)
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, 4.4055F, 5.2658F, 1.5500F, 8.9610F), PartPose.offsetAndRotation(-14.5701F, 3.5908F, 0.0000F, 0.0000F, 0.0000F, 0.0373F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, 3.5908F, -13.7297F, 0.0000F, 0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5971F, -1.3500F, 0.0000F, 5.1942F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0370F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, 3.5908F, 13.7297F, 0.0000F, -0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5971F, -1.3500F, -2.5500F, 5.1942F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0370F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, -13.7278F, 5.2642F, 1.5500F, 9.3019F)
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, -4.5759F, 5.2642F, 1.5500F, 9.3019F)
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, 4.5759F, 5.2642F, 1.5500F, 9.3019F), PartPose.offsetAndRotation(-10.4072F, 3.7213F, 0.0000F, 0.0000F, 0.0000F, 0.0254F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, 3.7213F, -14.1906F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5915F, -1.3500F, 0.0000F, 5.1831F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0252F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, 3.7213F, 14.1906F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5915F, -1.3500F, -2.5500F, 5.1831F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0252F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -14.1383F, 5.2633F, 1.5500F, 9.5756F)
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -4.7128F, 5.2633F, 1.5500F, 9.5756F)
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, 4.7128F, 5.2633F, 1.5500F, 9.5756F), PartPose.offsetAndRotation(-6.2443F, 3.8035F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, 3.8035F, -14.5427F, 0.0000F, 0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5866F, -1.3500F, 0.0000F, 5.1732F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, 3.8035F, 14.5427F, 0.0000F, -0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5866F, -1.3500F, -2.5500F, 5.1732F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, -14.4321F, 5.2629F, 1.5500F, 9.7714F)
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, -4.8107F, 5.2629F, 1.5500F, 9.7714F)
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, 4.8107F, 5.2629F, 1.5500F, 9.7714F), PartPose.offsetAndRotation(-2.0814F, 3.8414F, 0.0000F, 0.0000F, 0.0000F, 0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, 3.8414F, -14.7582F, 0.0000F, 0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5826F, -1.3500F, 0.0000F, 5.1652F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, 3.8414F, 14.7582F, 0.0000F, -0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5826F, -1.3500F, -2.5500F, 5.1652F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, -14.4321F, 5.2629F, 1.5500F, 9.7714F)
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, -4.8107F, 5.2629F, 1.5500F, 9.7714F)
            .texOffs(64, 0).addBox(-2.6315F, -1.1500F, 4.8107F, 5.2629F, 1.5500F, 9.7714F), PartPose.offsetAndRotation(2.0814F, 3.8414F, 0.0000F, 0.0000F, 0.0000F, -0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, 3.8414F, -14.7582F, 0.0000F, -0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5826F, -1.3500F, 0.0000F, 5.1652F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, 3.8414F, 14.7582F, 0.0000F, 0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5826F, -1.3500F, -2.5500F, 5.1652F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0041F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -14.1383F, 5.2633F, 1.5500F, 9.5756F)
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -4.7128F, 5.2633F, 1.5500F, 9.5756F)
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, 4.7128F, 5.2633F, 1.5500F, 9.5756F), PartPose.offsetAndRotation(6.2443F, 3.8035F, 0.0000F, 0.0000F, 0.0000F, -0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, 3.8035F, -14.5427F, 0.0000F, -0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5866F, -1.3500F, 0.0000F, 5.1732F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, 3.8035F, 14.5427F, 0.0000F, 0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5866F, -1.3500F, -2.5500F, 5.1732F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0141F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, -13.7278F, 5.2642F, 1.5500F, 9.3019F)
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, -4.5759F, 5.2642F, 1.5500F, 9.3019F)
            .texOffs(64, 0).addBox(-2.6321F, -1.1500F, 4.5759F, 5.2642F, 1.5500F, 9.3019F), PartPose.offsetAndRotation(10.4072F, 3.7213F, 0.0000F, 0.0000F, 0.0000F, -0.0254F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, 3.7213F, -14.1906F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5915F, -1.3500F, 0.0000F, 5.1831F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0252F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, 3.7213F, 14.1906F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5915F, -1.3500F, -2.5500F, 5.1831F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0252F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, -13.2165F, 5.2658F, 1.5500F, 8.9610F)
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, -4.4055F, 5.2658F, 1.5500F, 8.9610F)
            .texOffs(64, 0).addBox(-2.6329F, -1.1500F, 4.4055F, 5.2658F, 1.5500F, 8.9610F), PartPose.offsetAndRotation(14.5701F, 3.5908F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, 3.5908F, -13.7297F, 0.0000F, -0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5971F, -1.3500F, 0.0000F, 5.1942F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0370F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, 3.5908F, 13.7297F, 0.0000F, 0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.5971F, -1.3500F, -2.5500F, 5.1942F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0370F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, -12.6143F, 5.2681F, 1.5500F, 8.5595F)
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, -4.2048F, 5.2681F, 1.5500F, 8.5595F)
            .texOffs(64, 0).addBox(-2.6340F, -1.1500F, 4.2048F, 5.2681F, 1.5500F, 8.5595F), PartPose.offsetAndRotation(18.7330F, 3.4094F, 0.0000F, 0.0000F, 0.0000F, -0.0498F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, 3.4094F, -13.1729F, 0.0000F, -0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6031F, -1.3500F, 0.0000F, 5.2062F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0493F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, 3.4094F, 13.1729F, 0.0000F, 0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6031F, -1.3500F, -2.5500F, 5.2062F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0493F));
        PartDefinition rootPart_0_hull_1_bottom_66_bottom_grp_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6355F, -1.1500F, -11.9281F, 5.2711F, 1.5500F, 12.0781F)
            .texOffs(64, 0).addBox(-2.6355F, -1.1500F, 0.0000F, 5.2711F, 1.5500F, 12.0781F), PartPose.offsetAndRotation(22.8959F, 3.1751F, 0.0000F, 0.0000F, 0.0000F, -0.0627F));
        PartDefinition rootPart_0_hull_1_bottom_67_chine_p_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_22", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, 3.1751F, -12.5287F, 0.0000F, -0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_67_chine_p_22_0_chine_pp_22 = rootPart_0_hull_1_bottom_67_chine_p_22.addOrReplaceChild("chine_pp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6095F, -1.3500F, 0.0000F, 5.2191F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0618F));
        PartDefinition rootPart_0_hull_1_bottom_68_chine_s_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_22", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, 3.1751F, 12.5287F, 0.0000F, 0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_68_chine_s_22_0_chine_sp_22 = rootPart_0_hull_1_bottom_68_chine_s_22.addOrReplaceChild("chine_sp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6095F, -1.3500F, -2.5500F, 5.2191F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0618F));
        PartDefinition rootPart_0_hull_1_bottom_69_bottom_grp_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6375F, -1.1500F, -11.1631F, 5.2749F, 1.5500F, 11.3131F)
            .texOffs(64, 0).addBox(-2.6375F, -1.1500F, 0.0000F, 5.2749F, 1.5500F, 11.3131F), PartPose.offsetAndRotation(27.0588F, 2.8862F, 0.0000F, 0.0000F, 0.0000F, -0.0759F));
        PartDefinition rootPart_0_hull_1_bottom_70_chine_p_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_23", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, 2.8862F, -11.8031F, 0.0000F, -0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_70_chine_p_23_0_chine_pp_23 = rootPart_0_hull_1_bottom_70_chine_p_23.addOrReplaceChild("chine_pp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6163F, -1.3500F, 0.0000F, 5.2326F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0746F));
        PartDefinition rootPart_0_hull_1_bottom_71_chine_s_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_23", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, 2.8862F, 11.8031F, 0.0000F, 0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_71_chine_s_23_0_chine_sp_23 = rootPart_0_hull_1_bottom_71_chine_s_23.addOrReplaceChild("chine_sp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6163F, -1.3500F, -2.5500F, 5.2326F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0746F));
        PartDefinition rootPart_0_hull_1_bottom_72_bottom_grp_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6398F, -1.1500F, -10.3235F, 5.2796F, 1.5500F, 10.4735F)
            .texOffs(64, 0).addBox(-2.6398F, -1.1500F, 0.0000F, 5.2796F, 1.5500F, 10.4735F), PartPose.offsetAndRotation(31.2217F, 2.5414F, 0.0000F, 0.0000F, 0.0000F, -0.0894F));
        PartDefinition rootPart_0_hull_1_bottom_73_chine_p_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_24", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, 2.5414F, -11.0008F, 0.0000F, -0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_73_chine_p_24_0_chine_pp_24 = rootPart_0_hull_1_bottom_73_chine_p_24.addOrReplaceChild("chine_pp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6234F, -1.3500F, 0.0000F, 5.2467F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0876F));
        PartDefinition rootPart_0_hull_1_bottom_74_chine_s_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_24", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, 2.5414F, 11.0008F, 0.0000F, 0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_74_chine_s_24_0_chine_sp_24 = rootPart_0_hull_1_bottom_74_chine_s_24.addOrReplaceChild("chine_sp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6234F, -1.3500F, -2.5500F, 5.2467F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0876F));
        PartDefinition rootPart_0_hull_1_bottom_75_bottom_grp_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6426F, -1.1500F, -9.4127F, 5.2851F, 1.5500F, 9.5627F)
            .texOffs(64, 0).addBox(-2.6426F, -1.1500F, 0.0000F, 5.2851F, 1.5500F, 9.5627F), PartPose.offsetAndRotation(35.3846F, 2.1394F, 0.0000F, 0.0000F, 0.0000F, -0.1031F));
        PartDefinition rootPart_0_hull_1_bottom_76_chine_p_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_25", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, 2.1394F, -10.1256F, 0.0000F, -0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_76_chine_p_25_0_chine_pp_25 = rootPart_0_hull_1_bottom_76_chine_p_25.addOrReplaceChild("chine_pp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6307F, -1.3500F, 0.0000F, 5.2614F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1008F));
        PartDefinition rootPart_0_hull_1_bottom_77_chine_s_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_25", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, 2.1394F, 10.1256F, 0.0000F, 0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_77_chine_s_25_0_chine_sp_25 = rootPart_0_hull_1_bottom_77_chine_s_25.addOrReplaceChild("chine_sp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6307F, -1.3500F, -2.5500F, 5.2614F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1008F));
        PartDefinition rootPart_0_hull_1_bottom_78_bottom_grp_26 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_26", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6458F, -1.1500F, -8.4336F, 5.2916F, 1.5500F, 8.5836F)
            .texOffs(64, 0).addBox(-2.6458F, -1.1500F, 0.0000F, 5.2916F, 1.5500F, 8.5836F), PartPose.offsetAndRotation(39.5475F, 1.6791F, 0.0000F, 0.0000F, 0.0000F, -0.1171F));
        PartDefinition rootPart_0_hull_1_bottom_79_chine_p_26 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_26", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, 1.6791F, -9.1807F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_79_chine_p_26_0_chine_pp_26 = rootPart_0_hull_1_bottom_79_chine_p_26.addOrReplaceChild("chine_pp_26", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6382F, -1.3500F, 0.0000F, 5.2765F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1140F));
        PartDefinition rootPart_0_hull_1_bottom_80_chine_s_26 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_26", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, 1.6791F, 9.1807F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_80_chine_s_26_0_chine_sp_26 = rootPart_0_hull_1_bottom_80_chine_s_26.addOrReplaceChild("chine_sp_26", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6382F, -1.3500F, -2.5500F, 5.2765F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1140F));
        PartDefinition rootPart_0_hull_1_bottom_81_bottom_grp_27 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_27", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6495F, -1.1500F, -7.3887F, 5.2990F, 1.5500F, 7.5387F)
            .texOffs(64, 0).addBox(-2.6495F, -1.1500F, 0.0000F, 5.2990F, 1.5500F, 7.5387F), PartPose.offsetAndRotation(43.7104F, 1.1595F, 0.0000F, 0.0000F, 0.0000F, -0.1312F));
        PartDefinition rootPart_0_hull_1_bottom_82_chine_p_27 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_27", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, 1.1595F, -8.1687F, 0.0000F, -0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_82_chine_p_27_0_chine_pp_27 = rootPart_0_hull_1_bottom_82_chine_p_27.addOrReplaceChild("chine_pp_27", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6460F, -1.3500F, 0.0000F, 5.2920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1273F));
        PartDefinition rootPart_0_hull_1_bottom_83_chine_s_27 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_27", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, 1.1595F, 8.1687F, 0.0000F, 0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_83_chine_s_27_0_chine_sp_27 = rootPart_0_hull_1_bottom_83_chine_s_27.addOrReplaceChild("chine_sp_27", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6460F, -1.3500F, -2.5500F, 5.2920F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1273F));
        PartDefinition rootPart_0_hull_1_bottom_84_bottom_grp_28 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_28", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6537F, -1.1500F, -6.2801F, 5.3073F, 1.5500F, 6.4301F)
            .texOffs(64, 0).addBox(-2.6537F, -1.1500F, 0.0000F, 5.3073F, 1.5500F, 6.4301F), PartPose.offsetAndRotation(47.8733F, 0.5798F, 0.0000F, 0.0000F, 0.0000F, -0.1455F));
        PartDefinition rootPart_0_hull_1_bottom_85_chine_p_28 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_28", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, 0.5798F, -7.0919F, 0.0000F, -0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_85_chine_p_28_0_chine_pp_28 = rootPart_0_hull_1_bottom_85_chine_p_28.addOrReplaceChild("chine_pp_28", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6540F, -1.3500F, 0.0000F, 5.3080F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1407F));
        PartDefinition rootPart_0_hull_1_bottom_86_chine_s_28 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_28", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, 0.5798F, 7.0919F, 0.0000F, 0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_86_chine_s_28_0_chine_sp_28 = rootPart_0_hull_1_bottom_86_chine_s_28.addOrReplaceChild("chine_sp_28", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6540F, -1.3500F, -2.5500F, 5.3080F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1407F));
        PartDefinition rootPart_0_hull_1_bottom_87_bottom_grp_29 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_29", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6583F, -1.1500F, -5.1097F, 5.3167F, 1.5500F, 10.3694F), PartPose.offsetAndRotation(52.0362F, -0.0609F, 0.0000F, 0.0000F, 0.0000F, -0.1599F));
        PartDefinition rootPart_0_hull_1_bottom_88_chine_p_29 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_29", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -0.0609F, -5.9524F, 0.0000F, -0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_88_chine_p_29_0_chine_pp_29 = rootPart_0_hull_1_bottom_88_chine_p_29.addOrReplaceChild("chine_pp_29", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6621F, -1.3500F, 0.0000F, 5.3243F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1540F));
        PartDefinition rootPart_0_hull_1_bottom_89_chine_s_29 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_29", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -0.0609F, 5.9524F, 0.0000F, 0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_89_chine_s_29_0_chine_sp_29 = rootPart_0_hull_1_bottom_89_chine_s_29.addOrReplaceChild("chine_sp_29", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6621F, -1.3500F, -2.5500F, 5.3243F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1540F));
        PartDefinition rootPart_0_hull_1_bottom_90_bottom_grp_30 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_30", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6635F, -1.1500F, -3.8793F, 5.3270F, 1.5500F, 7.9086F), PartPose.offsetAndRotation(56.1991F, -0.7633F, 0.0000F, 0.0000F, 0.0000F, -0.1744F));
        PartDefinition rootPart_0_hull_1_bottom_91_chine_p_30 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_30", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -0.7633F, -4.7520F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_91_chine_p_30_0_chine_pp_30 = rootPart_0_hull_1_bottom_91_chine_p_30.addOrReplaceChild("chine_pp_30", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6705F, -1.3500F, 0.0000F, 5.3409F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1674F));
        PartDefinition rootPart_0_hull_1_bottom_92_chine_s_30 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_30", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -0.7633F, 4.7520F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_92_chine_s_30_0_chine_sp_30 = rootPart_0_hull_1_bottom_92_chine_s_30.addOrReplaceChild("chine_sp_30", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6705F, -1.3500F, -2.5500F, 5.3409F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1674F));
        PartDefinition rootPart_0_hull_1_bottom_93_bottom_grp_31 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_31", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6317F, -1.1500F, -2.5904F, 5.2633F, 1.5500F, 5.3308F), PartPose.offsetAndRotation(60.3620F, -1.1600F, 0.0000F, 0.0000F, 0.0000F, -0.0144F));
        PartDefinition rootPart_0_hull_1_bottom_94_chine_p_31 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_31", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -1.1600F, -3.4923F, 0.0000F, -0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_94_chine_p_31_0_chine_pp_31 = rootPart_0_hull_1_bottom_94_chine_p_31.addOrReplaceChild("chine_pp_31", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6789F, -1.3500F, 0.0000F, 5.3579F, 1.6000F, 2.3712F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0138F));
        PartDefinition rootPart_0_hull_1_bottom_95_chine_s_31 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_31", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -1.1600F, 3.4923F, 0.0000F, 0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_95_chine_s_31_0_chine_sp_31 = rootPart_0_hull_1_bottom_95_chine_s_31.addOrReplaceChild("chine_sp_31", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6789F, -1.3500F, -2.3712F, 5.3579F, 1.6000F, 2.3712F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0138F));
        PartDefinition rootPart_0_hull_1_bottom_96_bottom_grp_32 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_32", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6314F, -1.1500F, -1.2444F, 5.2629F, 1.5500F, 2.6387F), PartPose.offset(64.5249F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_97_chine_p_32 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_32", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -1.1900F, -2.1749F, 0.0000F, -0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_97_chine_p_32_0_chine_pp_32 = rootPart_0_hull_1_bottom_97_chine_p_32.addOrReplaceChild("chine_pp_32", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6875F, -1.3500F, 0.0000F, 5.3751F, 1.6000F, 1.7124F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_98_chine_s_32 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_32", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -1.1900F, 2.1749F, 0.0000F, 0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_98_chine_s_32_0_chine_sp_32 = rootPart_0_hull_1_bottom_98_chine_s_32.addOrReplaceChild("chine_sp_32", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6875F, -1.3500F, -1.7124F, 5.3751F, 1.6000F, 1.7124F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_99_bottom_grp_33 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_33", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6314F, -1.1500F, -0.4000F, 5.2629F, 1.5500F, 0.9500F), PartPose.offset(68.6878F, -1.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_100_chine_p_33 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_33", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -1.1900F, -0.8009F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_100_chine_p_33_0_chine_pp_33 = rootPart_0_hull_1_bottom_100_chine_p_33.addOrReplaceChild("chine_pp_33", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6963F, -1.3500F, 0.0000F, 5.3926F, 1.6000F, 1.0255F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_101_chine_s_33 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_33", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -1.1900F, 0.8009F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_101_chine_s_33_0_chine_sp_33 = rootPart_0_hull_1_bottom_101_chine_s_33.addOrReplaceChild("chine_sp_33", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.6963F, -1.3500F, -1.0255F, 5.3926F, 1.6000F, 1.0255F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-39.1162F, -8.9431F, -11.9243F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-26.6608F, -6.1553F, -14.5812F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-14.2054F, -4.4826F, -16.4559F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-1.7500F, -3.9250F, -17.3169F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(10.7054F, -4.3896F, -16.4559F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(23.1608F, -5.7836F, -14.5812F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(35.6162F, -8.1068F, -11.9243F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -18.8294F, -1.3027F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4682F, -3.6179F, 0.0000F, 5.2864F, 7.2358F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3685F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -12.0437F, -1.1768F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4570F, -3.7929F, 0.0000F, 5.2640F, 7.5858F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2287F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -4.9079F, -1.0509F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4463F, -3.7929F, 0.0000F, 5.2426F, 7.5858F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0778F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -17.1685F, -2.8035F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8071F, -3.2857F, 0.0000F, 5.6142F, 6.5714F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3495F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -11.0471F, -2.6142F, 0.0000F, 0.3259F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7971F, -3.4607F, 0.0000F, 5.5943F, 6.9214F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2163F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -4.5757F, -2.4249F, 0.0000F, 0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7875F, -3.4607F, 0.0000F, 5.5751F, 6.9214F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0734F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -15.6064F, -4.2384F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7963F, -2.9793F, 0.0000F, 5.5925F, 5.9586F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3322F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -10.0979F, -3.9904F, 0.0000F, 0.3126F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7874F, -3.1543F, 0.0000F, 5.5749F, 6.3086F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2101F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -4.2393F, -3.7423F, 0.0000F, 0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7789F, -3.1543F, 0.0000F, 5.5579F, 6.3086F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -14.0870F, -5.6061F, 0.0000F, 0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7857F, -2.7547F, 0.0000F, 5.5714F, 5.5095F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3354F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -9.0275F, -5.3041F, 0.0000F, 0.2988F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7779F, -2.9297F, 0.0000F, 5.5559F, 5.8595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2704F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -3.6180F, -5.0020F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7705F, -2.9297F, 0.0000F, 5.5409F, 5.8595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2026F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -12.6205F, -6.9054F, 0.0000F, 0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7754F, -2.6019F, 0.0000F, 5.5508F, 5.2039F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3133F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -7.8666F, -6.5539F, 0.0000F, 0.2845F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7686F, -2.7769F, 0.0000F, 5.5373F, 5.5539F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2515F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -2.7628F, -6.2024F, 0.0000F, 0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7621F, -2.7769F, 0.0000F, 5.5243F, 5.5539F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1872F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -11.2680F, -8.1347F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7654F, -2.4596F, 0.0000F, 5.5307F, 4.9191F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2907F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -6.7989F, -7.7383F, 0.0000F, 0.2698F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7596F, -2.6346F, 0.0000F, 5.5192F, 5.2691F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2322F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -1.9797F, -7.3419F, 0.0000F, 0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7540F, -2.6346F, 0.0000F, 5.5080F, 5.2691F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1717F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -10.0295F, -9.2924F, 0.0000F, 0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7557F, -2.3278F, 0.0000F, 5.5113F, 4.6556F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2675F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -5.8239F, -8.8555F, 0.0000F, 0.2546F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7508F, -2.5028F, 0.0000F, 5.5015F, 5.0056F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2126F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -1.2683F, -8.4187F, 0.0000F, 0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7460F, -2.5028F, 0.0000F, 5.4920F, 5.0056F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1562F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -8.9049F, -10.3766F, 0.0000F, 0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7463F, -2.2068F, 0.0000F, 5.4925F, 4.4136F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2438F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -4.9413F, -9.9036F, 0.0000F, 0.2387F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7422F, -2.3818F, 0.0000F, 5.4844F, 4.7636F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1928F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -0.6277F, -9.4307F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7382F, -2.3818F, 0.0000F, 5.4765F, 4.7636F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1406F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -7.8939F, -11.3852F, 0.0000F, 0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7372F, -2.0967F, 0.0000F, 5.4745F, 4.1933F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2196F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -4.1506F, -10.8804F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7339F, -2.2717F, 0.0000F, 5.4678F, 4.5433F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1728F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -0.0573F, -10.3756F, 0.0000F, 0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7307F, -2.2717F, 0.0000F, 5.4614F, 4.5433F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1250F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -6.9965F, -12.3156F, 0.0000F, 0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7286F, -1.9976F, 0.0000F, 5.4571F, 3.9951F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1950F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -3.4513F, -11.7832F, 0.0000F, 0.2049F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7259F, -2.1726F, 0.0000F, 5.4518F, 4.3451F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1526F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, 0.4438F, -11.2508F, 0.0000F, 0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7234F, -2.1726F, 0.0000F, 5.4467F, 4.3451F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1094F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -6.2123F, -13.1650F, 0.0000F, 0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7203F, -1.9097F, 0.0000F, 5.4406F, 3.8194F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1699F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -2.8429F, -12.6090F, 0.0000F, 0.1867F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7183F, -2.0847F, 0.0000F, 5.4365F, 4.1694F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1321F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, 0.8765F, -12.0531F, 0.0000F, 0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7163F, -2.0847F, 0.0000F, 5.4326F, 4.1694F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0939F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -5.5414F, -13.9297F, 0.0000F, 0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7125F, -1.8333F, 0.0000F, 5.4249F, 3.6666F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1444F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -2.3248F, -13.3542F, 0.0000F, 0.1675F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7110F, -2.0083F, 0.0000F, 5.4220F, 4.0166F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1116F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, 1.2418F, -12.7787F, 0.0000F, 0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7095F, -2.0083F, 0.0000F, 5.4191F, 4.0166F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0785F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -4.9833F, -14.6054F, 0.0000F, 0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7051F, -1.7685F, 0.0000F, 5.4103F, 3.5371F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1186F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -1.8962F, -14.0141F, 0.0000F, 0.1469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7041F, -1.9435F, 0.0000F, 5.4082F, 3.8871F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0910F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, 1.5409F, -13.4229F, 0.0000F, 0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7031F, -1.9435F, 0.0000F, 5.4062F, 3.8871F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0632F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -4.5378F, -15.1862F, 0.0000F, 0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6984F, -1.7157F, 0.0000F, 5.3967F, 3.4315F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0925F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -1.5564F, -14.5829F, 0.0000F, 0.1246F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6977F, -1.8907F, 0.0000F, 5.3954F, 3.7815F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0704F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, 1.7751F, -13.9797F, 0.0000F, 0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6971F, -1.8907F, 0.0000F, 5.3942F, 3.7815F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0482F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -4.2047F, -15.6642F, 0.0000F, 0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6922F, -1.6752F, 0.0000F, 5.3845F, 3.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0661F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -1.3043F, -15.0524F, 0.0000F, 0.0999F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6919F, -1.8502F, 0.0000F, 5.3838F, 3.7004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0498F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, 1.9461F, -14.4406F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6915F, -1.8502F, 0.0000F, 5.3831F, 3.7004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0334F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -3.9833F, -16.0269F, 0.0000F, 0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6869F, -1.6474F, 0.0000F, 5.3738F, 3.2947F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0396F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -1.1386F, -15.4098F, 0.0000F, 0.0713F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6868F, -1.8224F, 0.0000F, 5.3735F, 3.6447F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0294F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, 2.0561F, -14.7927F, 0.0000F, 0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6866F, -1.8224F, 0.0000F, 5.3732F, 3.6447F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0192F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -3.8732F, -16.2472F, 0.0000F, 0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.6329F, 0.0000F, 5.3652F, 3.2659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -1.0573F, -15.6277F, 0.0000F, 0.0332F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.8079F, 0.0000F, 5.3652F, 3.6159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0095F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, 2.1085F, -15.0082F, 0.0000F, 0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6826F, -1.8079F, 0.0000F, 5.3652F, 3.6159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0059F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -3.8689F, -16.2472F, 0.0000F, -0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.6321F, 0.0000F, 5.3652F, 3.2641F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0111F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -1.0548F, -15.6277F, 0.0000F, -0.0332F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.8071F, 0.0000F, 5.3652F, 3.6141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0083F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, 2.1094F, -15.0082F, 0.0000F, -0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6826F, -1.8071F, 0.0000F, 5.3652F, 3.6141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -3.9617F, -16.0269F, 0.0000F, -0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6869F, -1.6430F, 0.0000F, 5.3738F, 3.2861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0334F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -1.1256F, -15.4098F, 0.0000F, -0.0713F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6868F, -1.8180F, 0.0000F, 5.3735F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0257F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, 2.0605F, -14.7927F, 0.0000F, -0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6866F, -1.8180F, 0.0000F, 5.3732F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0180F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -4.1484F, -15.6642F, 0.0000F, -0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6922F, -1.6639F, 0.0000F, 5.3845F, 3.3279F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0558F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -1.2705F, -15.0524F, 0.0000F, -0.0999F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6919F, -1.8389F, 0.0000F, 5.3838F, 3.6779F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0436F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, 1.9574F, -14.4406F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6915F, -1.8389F, 0.0000F, 5.3831F, 3.6779F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0314F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -4.4297F, -15.1862F, 0.0000F, -0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_60_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6984F, -1.6941F, 0.0000F, 5.3967F, 3.3882F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0782F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -1.4915F, -14.5829F, 0.0000F, -0.1246F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_61_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6977F, -1.8691F, 0.0000F, 5.3954F, 3.7382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0617F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, 1.7967F, -13.9797F, 0.0000F, -0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2_0_port_p_20_2 = rootPart_0_hull_2_port_side_62_port_y_20_2.addOrReplaceChild("port_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6971F, -1.8691F, 0.0000F, 5.3942F, 3.7382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0453F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -4.8059F, -14.6054F, 0.0000F, -0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_63_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7051F, -1.7331F, 0.0000F, 5.4103F, 3.4661F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1003F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -1.7898F, -14.0141F, 0.0000F, -0.1469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_64_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7041F, -1.9081F, 0.0000F, 5.4082F, 3.8161F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0800F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, 1.5763F, -13.4229F, 0.0000F, -0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2_0_port_p_21_2 = rootPart_0_hull_2_port_side_65_port_y_21_2.addOrReplaceChild("port_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7031F, -1.9081F, 0.0000F, 5.4062F, 3.8161F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0595F));
        PartDefinition rootPart_0_hull_2_port_side_66_port_y_22_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_0", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -5.2775F, -13.9297F, 0.0000F, -0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_66_port_y_22_0_0_port_p_22_0 = rootPart_0_hull_2_port_side_66_port_y_22_0.addOrReplaceChild("port_p_22_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7125F, -1.7805F, 0.0000F, 5.4249F, 3.5610F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1223F));
        PartDefinition rootPart_0_hull_2_port_side_67_port_y_22_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_1", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -2.1665F, -13.3542F, 0.0000F, -0.1675F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_67_port_y_22_1_0_port_p_22_1 = rootPart_0_hull_2_port_side_67_port_y_22_1.addOrReplaceChild("port_p_22_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7110F, -1.9555F, 0.0000F, 5.4220F, 3.9110F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_2_port_side_68_port_y_22_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_2", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, 1.2946F, -12.7787F, 0.0000F, -0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_68_port_y_22_2_0_port_p_22_2 = rootPart_0_hull_2_port_side_68_port_y_22_2.addOrReplaceChild("port_p_22_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7095F, -1.9555F, 0.0000F, 5.4191F, 3.9110F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0740F));
        PartDefinition rootPart_0_hull_2_port_side_69_port_y_23_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_0", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -5.8447F, -13.1650F, 0.0000F, -0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_69_port_y_23_0_0_port_p_23_0 = rootPart_0_hull_2_port_side_69_port_y_23_0.addOrReplaceChild("port_p_23_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7203F, -1.8362F, 0.0000F, 5.4406F, 3.6724F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1440F));
        PartDefinition rootPart_0_hull_2_port_side_70_port_y_23_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_1", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -2.6223F, -12.6090F, 0.0000F, -0.1867F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_70_port_y_23_1_0_port_p_23_1 = rootPart_0_hull_2_port_side_70_port_y_23_1.addOrReplaceChild("port_p_23_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7183F, -2.0112F, 0.0000F, 5.4365F, 4.0224F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_2_port_side_71_port_y_23_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_2", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, 0.9500F, -12.0531F, 0.0000F, -0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_71_port_y_23_2_0_port_p_23_2 = rootPart_0_hull_2_port_side_71_port_y_23_2.addOrReplaceChild("port_p_23_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7163F, -2.0112F, 0.0000F, 5.4326F, 4.0224F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0887F));
        PartDefinition rootPart_0_hull_2_port_side_72_port_y_24_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -6.5077F, -12.3156F, 0.0000F, -0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_72_port_y_24_0_0_port_p_24_0 = rootPart_0_hull_2_port_side_72_port_y_24_0.addOrReplaceChild("port_p_24_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7286F, -1.8998F, 0.0000F, 5.4571F, 3.7996F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1655F));
        PartDefinition rootPart_0_hull_2_port_side_73_port_y_24_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -3.1581F, -11.7832F, 0.0000F, -0.2049F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_73_port_y_24_1_0_port_p_24_1 = rootPart_0_hull_2_port_side_73_port_y_24_1.addOrReplaceChild("port_p_24_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7259F, -2.0748F, 0.0000F, 5.4518F, 4.1496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1346F));
        PartDefinition rootPart_0_hull_2_port_side_74_port_y_24_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, 0.5416F, -11.2508F, 0.0000F, -0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_74_port_y_24_2_0_port_p_24_2 = rootPart_0_hull_2_port_side_74_port_y_24_2.addOrReplaceChild("port_p_24_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7234F, -2.0748F, 0.0000F, 5.4467F, 4.1496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1034F));
        PartDefinition rootPart_0_hull_2_port_side_75_port_y_25_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_0", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -7.2668F, -11.3852F, 0.0000F, -0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_75_port_y_25_0_0_port_p_25_0 = rootPart_0_hull_2_port_side_75_port_y_25_0.addOrReplaceChild("port_p_25_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7372F, -1.9712F, 0.0000F, 5.4745F, 3.9424F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1866F));
        PartDefinition rootPart_0_hull_2_port_side_76_port_y_25_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_1", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -3.7743F, -10.8804F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_76_port_y_25_1_0_port_p_25_1 = rootPart_0_hull_2_port_side_76_port_y_25_1.addOrReplaceChild("port_p_25_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7339F, -2.1462F, 0.0000F, 5.4678F, 4.2924F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1527F));
        PartDefinition rootPart_0_hull_2_port_side_77_port_y_25_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_2", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, 0.0681F, -10.3756F, 0.0000F, -0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_77_port_y_25_2_0_port_p_25_2 = rootPart_0_hull_2_port_side_77_port_y_25_2.addOrReplaceChild("port_p_25_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7307F, -2.1462F, 0.0000F, 5.4614F, 4.2924F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1182F));
        PartDefinition rootPart_0_hull_2_port_side_78_port_y_26_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_26_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -8.1220F, -10.3766F, 0.0000F, -0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_78_port_y_26_0_0_port_p_26_0 = rootPart_0_hull_2_port_side_78_port_y_26_0.addOrReplaceChild("port_p_26_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7463F, -2.0502F, 0.0000F, 5.4925F, 4.1004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2074F));
        PartDefinition rootPart_0_hull_2_port_side_79_port_y_26_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_26_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -4.4716F, -9.9036F, 0.0000F, -0.2387F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_79_port_y_26_1_0_port_p_26_1 = rootPart_0_hull_2_port_side_79_port_y_26_1.addOrReplaceChild("port_p_26_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7422F, -2.2252F, 0.0000F, 5.4844F, 4.4504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1706F));
        PartDefinition rootPart_0_hull_2_port_side_80_port_y_26_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_26_2", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -0.4712F, -9.4307F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_80_port_y_26_2_0_port_p_26_2 = rootPart_0_hull_2_port_side_80_port_y_26_2.addOrReplaceChild("port_p_26_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7382F, -2.2252F, 0.0000F, 5.4765F, 4.4504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1331F));
        PartDefinition rootPart_0_hull_2_port_side_81_port_y_27_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_27_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -9.0737F, -9.2924F, 0.0000F, -0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_81_port_y_27_0_0_port_p_27_0 = rootPart_0_hull_2_port_side_81_port_y_27_0.addOrReplaceChild("port_p_27_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7557F, -2.1366F, 0.0000F, 5.5113F, 4.2733F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2279F));
        PartDefinition rootPart_0_hull_2_port_side_82_port_y_27_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_27_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -5.2504F, -8.8555F, 0.0000F, -0.2546F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_82_port_y_27_1_0_port_p_27_1 = rootPart_0_hull_2_port_side_82_port_y_27_1.addOrReplaceChild("port_p_27_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7508F, -2.3116F, 0.0000F, 5.5015F, 4.6233F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1883F));
        PartDefinition rootPart_0_hull_2_port_side_83_port_y_27_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_27_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -1.0771F, -8.4187F, 0.0000F, -0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_83_port_y_27_2_0_port_p_27_2 = rootPart_0_hull_2_port_side_83_port_y_27_2.addOrReplaceChild("port_p_27_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7460F, -2.3116F, 0.0000F, 5.4920F, 4.6233F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1479F));
        PartDefinition rootPart_0_hull_2_port_side_84_port_y_28_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_28_0", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -10.1218F, -8.1347F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_84_port_y_28_0_0_port_p_28_0 = rootPart_0_hull_2_port_side_84_port_y_28_0.addOrReplaceChild("port_p_28_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7654F, -2.2303F, 0.0000F, 5.5307F, 4.4607F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2480F));
        PartDefinition rootPart_0_hull_2_port_side_85_port_y_28_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_28_1", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -6.1112F, -7.7383F, 0.0000F, -0.2698F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_85_port_y_28_1_0_port_p_28_1 = rootPart_0_hull_2_port_side_85_port_y_28_1.addOrReplaceChild("port_p_28_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7596F, -2.4053F, 0.0000F, 5.5192F, 4.8107F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2059F));
        PartDefinition rootPart_0_hull_2_port_side_86_port_y_28_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_28_2", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -1.7505F, -7.3419F, 0.0000F, -0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_86_port_y_28_2_0_port_p_28_2 = rootPart_0_hull_2_port_side_86_port_y_28_2.addOrReplaceChild("port_p_28_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7540F, -2.4053F, 0.0000F, 5.5080F, 4.8107F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1627F));
        PartDefinition rootPart_0_hull_2_port_side_87_port_y_29_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_29_0", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -11.2667F, -6.9054F, 0.0000F, -0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_87_port_y_29_0_0_port_p_29_0 = rootPart_0_hull_2_port_side_87_port_y_29_0.addOrReplaceChild("port_p_29_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7754F, -2.3312F, 0.0000F, 5.5508F, 4.6623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2677F));
        PartDefinition rootPart_0_hull_2_port_side_88_port_y_29_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_29_1", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -7.0543F, -6.5539F, 0.0000F, -0.2845F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_88_port_y_29_1_0_port_p_29_1 = rootPart_0_hull_2_port_side_88_port_y_29_1.addOrReplaceChild("port_p_29_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7686F, -2.5062F, 0.0000F, 5.5373F, 5.0123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2232F));
        PartDefinition rootPart_0_hull_2_port_side_89_port_y_29_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_29_2", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -2.4920F, -6.2024F, 0.0000F, -0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_89_port_y_29_2_0_port_p_29_2 = rootPart_0_hull_2_port_side_89_port_y_29_2.addOrReplaceChild("port_p_29_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7621F, -2.5062F, 0.0000F, 5.5243F, 5.0123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1775F));
        PartDefinition rootPart_0_hull_2_port_side_90_port_y_30_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_30_0", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -12.5083F, -5.6061F, 0.0000F, -0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_90_port_y_30_0_0_port_p_30_0 = rootPart_0_hull_2_port_side_90_port_y_30_0.addOrReplaceChild("port_p_30_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7857F, -2.4390F, 0.0000F, 5.5714F, 4.8780F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2870F));
        PartDefinition rootPart_0_hull_2_port_side_91_port_y_30_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_30_1", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -8.0803F, -5.3041F, 0.0000F, -0.2988F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_91_port_y_30_1_0_port_p_30_1 = rootPart_0_hull_2_port_side_91_port_y_30_1.addOrReplaceChild("port_p_30_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7779F, -2.6140F, 0.0000F, 5.5559F, 5.2280F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2403F));
        PartDefinition rootPart_0_hull_2_port_side_92_port_y_30_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_30_2", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -3.3023F, -5.0020F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_92_port_y_30_2_0_port_p_30_2 = rootPart_0_hull_2_port_side_92_port_y_30_2.addOrReplaceChild("port_p_30_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7705F, -2.6140F, 0.0000F, 5.5409F, 5.2280F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1922F));
        PartDefinition rootPart_0_hull_2_port_side_93_port_y_31_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_31_0", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -13.7855F, -4.2384F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_93_port_y_31_0_0_port_p_31_0 = rootPart_0_hull_2_port_side_93_port_y_31_0.addOrReplaceChild("port_p_31_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7963F, -2.6151F, 0.0000F, 5.5925F, 5.2302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2803F));
        PartDefinition rootPart_0_hull_2_port_side_94_port_y_31_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_31_1", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -9.0053F, -3.9904F, 0.0000F, -0.3126F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_94_port_y_31_1_0_port_p_31_1 = rootPart_0_hull_2_port_side_94_port_y_31_1.addOrReplaceChild("port_p_31_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7874F, -2.7901F, 0.0000F, 5.5749F, 5.5802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1770F));
        PartDefinition rootPart_0_hull_2_port_side_95_port_y_31_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_31_2", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -3.8751F, -3.7423F, 0.0000F, -0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_95_port_y_31_2_0_port_p_31_2 = rootPart_0_hull_2_port_side_95_port_y_31_2.addOrReplaceChild("port_p_31_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7789F, -2.7901F, 0.0000F, 5.5579F, 5.5802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0689F));
        PartDefinition rootPart_0_hull_2_port_side_96_port_y_32_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_32_0", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -15.0881F, -2.8035F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_96_port_y_32_0_0_port_p_32_0 = rootPart_0_hull_2_port_side_96_port_y_32_0.addOrReplaceChild("port_p_32_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8071F, -2.8696F, 0.0000F, 5.6142F, 5.7392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2949F));
        PartDefinition rootPart_0_hull_2_port_side_97_port_y_32_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_32_1", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -9.7988F, -2.6142F, 0.0000F, -0.3259F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_97_port_y_32_1_0_port_p_32_1 = rootPart_0_hull_2_port_side_97_port_y_32_1.addOrReplaceChild("port_p_32_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7971F, -3.0446F, 0.0000F, 5.5943F, 6.0892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1811F));
        PartDefinition rootPart_0_hull_2_port_side_98_port_y_32_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_32_2", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -4.1596F, -2.4249F, 0.0000F, -0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_98_port_y_32_2_0_port_p_32_2 = rootPart_0_hull_2_port_side_98_port_y_32_2.addOrReplaceChild("port_p_32_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7875F, -3.0446F, 0.0000F, 5.5751F, 6.0892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0612F));
        PartDefinition rootPart_0_hull_2_port_side_99_port_y_33_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_33_0", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -16.4722F, -1.3027F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_99_port_y_33_0_0_port_p_33_0 = rootPart_0_hull_2_port_side_99_port_y_33_0.addOrReplaceChild("port_p_33_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8182F, -3.1464F, 0.0000F, 5.2864F, 6.2929F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3113F));
        PartDefinition rootPart_0_hull_2_port_side_100_port_y_33_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_33_1", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -10.6293F, -1.1768F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_100_port_y_33_1_0_port_p_33_1 = rootPart_0_hull_2_port_side_100_port_y_33_1.addOrReplaceChild("port_p_33_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8070F, -3.3214F, 0.0000F, 5.2640F, 6.6429F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1916F));
        PartDefinition rootPart_0_hull_2_port_side_101_port_y_33_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_33_2", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -4.4364F, -1.0509F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_101_port_y_33_2_0_port_p_33_2 = rootPart_0_hull_2_port_side_101_port_y_33_2.addOrReplaceChild("port_p_33_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7963F, -3.3214F, 0.0000F, 5.2426F, 6.6429F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0649F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-39.1162F, -8.9431F, 11.3743F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-26.6608F, -6.1553F, 14.0312F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-14.2054F, -4.4826F, 15.9059F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-1.7500F, -3.9250F, 16.7669F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(10.7054F, -4.3896F, 15.9059F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(23.1608F, -5.7836F, 14.0312F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(35.6162F, -8.1068F, 11.3743F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -18.8294F, 1.3027F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4682F, -3.6179F, -1.2509F, 5.2864F, 7.2358F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3685F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -12.0437F, 1.1768F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4570F, -3.7929F, -1.2509F, 5.2640F, 7.5858F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2287F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -4.9079F, 1.0509F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4463F, -3.7929F, -1.2509F, 5.2426F, 7.5858F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0778F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -17.1685F, 2.8035F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8071F, -3.2857F, -1.4500F, 5.6142F, 6.5714F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3495F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -11.0471F, 2.6142F, 0.0000F, -0.3259F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7971F, -3.4607F, -1.4500F, 5.5943F, 6.9214F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2163F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -4.5757F, 2.4249F, 0.0000F, -0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7875F, -3.4607F, -1.4500F, 5.5751F, 6.9214F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0734F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -15.6064F, 4.2384F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7963F, -2.9793F, -1.4500F, 5.5925F, 5.9586F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3322F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -10.0979F, 3.9904F, 0.0000F, -0.3126F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7874F, -3.1543F, -1.4500F, 5.5749F, 6.3086F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2101F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -4.2393F, 3.7423F, 0.0000F, -0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7789F, -3.1543F, -1.4500F, 5.5579F, 6.3086F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0804F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -14.0870F, 5.6061F, 0.0000F, -0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7857F, -2.7547F, -1.4500F, 5.5714F, 5.5095F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3354F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -9.0275F, 5.3041F, 0.0000F, -0.2988F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7779F, -2.9297F, -1.4500F, 5.5559F, 5.8595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2704F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -3.6180F, 5.0020F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7705F, -2.9297F, -1.4500F, 5.5409F, 5.8595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2026F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -12.6205F, 6.9054F, 0.0000F, -0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7754F, -2.6019F, -1.4500F, 5.5508F, 5.2039F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3133F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -7.8666F, 6.5539F, 0.0000F, -0.2845F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7686F, -2.7769F, -1.4500F, 5.5373F, 5.5539F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2515F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -2.7628F, 6.2024F, 0.0000F, -0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7621F, -2.7769F, -1.4500F, 5.5243F, 5.5539F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1872F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -11.2680F, 8.1347F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7654F, -2.4596F, -1.4500F, 5.5307F, 4.9191F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2907F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -6.7989F, 7.7383F, 0.0000F, -0.2698F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7596F, -2.6346F, -1.4500F, 5.5192F, 5.2691F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2322F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -1.9797F, 7.3419F, 0.0000F, -0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7540F, -2.6346F, -1.4500F, 5.5080F, 5.2691F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1717F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -10.0295F, 9.2924F, 0.0000F, -0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7557F, -2.3278F, -1.4500F, 5.5113F, 4.6556F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2675F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -5.8239F, 8.8555F, 0.0000F, -0.2546F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7508F, -2.5028F, -1.4500F, 5.5015F, 5.0056F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2126F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -1.2683F, 8.4187F, 0.0000F, -0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7460F, -2.5028F, -1.4500F, 5.4920F, 5.0056F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1562F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -8.9049F, 10.3766F, 0.0000F, -0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7463F, -2.2068F, -1.4500F, 5.4925F, 4.4136F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2438F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -4.9413F, 9.9036F, 0.0000F, -0.2387F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7422F, -2.3818F, -1.4500F, 5.4844F, 4.7636F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1928F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -0.6277F, 9.4307F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7382F, -2.3818F, -1.4500F, 5.4765F, 4.7636F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1406F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -7.8939F, 11.3852F, 0.0000F, -0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7372F, -2.0967F, -1.4500F, 5.4745F, 4.1933F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2196F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -4.1506F, 10.8804F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7339F, -2.2717F, -1.4500F, 5.4678F, 4.5433F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1728F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -0.0573F, 10.3756F, 0.0000F, -0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7307F, -2.2717F, -1.4500F, 5.4614F, 4.5433F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1250F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -6.9965F, 12.3156F, 0.0000F, -0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7286F, -1.9976F, -1.4500F, 5.4571F, 3.9951F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1950F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -3.4513F, 11.7832F, 0.0000F, -0.2049F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7259F, -2.1726F, -1.4500F, 5.4518F, 4.3451F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1526F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, 0.4438F, 11.2508F, 0.0000F, -0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7234F, -2.1726F, -1.4500F, 5.4467F, 4.3451F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1094F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -6.2123F, 13.1650F, 0.0000F, -0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7203F, -1.9097F, -1.4500F, 5.4406F, 3.8194F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1699F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -2.8429F, 12.6090F, 0.0000F, -0.1867F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7183F, -2.0847F, -1.4500F, 5.4365F, 4.1694F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1321F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, 0.8765F, 12.0531F, 0.0000F, -0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7163F, -2.0847F, -1.4500F, 5.4326F, 4.1694F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0939F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -5.5414F, 13.9297F, 0.0000F, -0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7125F, -1.8333F, -1.4500F, 5.4249F, 3.6666F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1444F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -2.3248F, 13.3542F, 0.0000F, -0.1675F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7110F, -2.0083F, -1.4500F, 5.4220F, 4.0166F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1116F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, 1.2418F, 12.7787F, 0.0000F, -0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7095F, -2.0083F, -1.4500F, 5.4191F, 4.0166F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0785F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -4.9833F, 14.6054F, 0.0000F, -0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7051F, -1.7685F, -1.4500F, 5.4103F, 3.5371F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1186F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -1.8962F, 14.0141F, 0.0000F, -0.1469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7041F, -1.9435F, -1.4500F, 5.4082F, 3.8871F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0910F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, 1.5409F, 13.4229F, 0.0000F, -0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7031F, -1.9435F, -1.4500F, 5.4062F, 3.8871F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0632F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -4.5378F, 15.1862F, 0.0000F, -0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6984F, -1.7157F, -1.4500F, 5.3967F, 3.4315F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0925F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -1.5564F, 14.5829F, 0.0000F, -0.1246F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6977F, -1.8907F, -1.4500F, 5.3954F, 3.7815F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0704F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, 1.7751F, 13.9797F, 0.0000F, -0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6971F, -1.8907F, -1.4500F, 5.3942F, 3.7815F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0482F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -4.2047F, 15.6642F, 0.0000F, -0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6922F, -1.6752F, -1.4500F, 5.3845F, 3.3504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0661F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -1.3043F, 15.0524F, 0.0000F, -0.0999F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6919F, -1.8502F, -1.4500F, 5.3838F, 3.7004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0498F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, 1.9461F, 14.4406F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6915F, -1.8502F, -1.4500F, 5.3831F, 3.7004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0334F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -3.9833F, 16.0269F, 0.0000F, -0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6869F, -1.6474F, -1.4500F, 5.3738F, 3.2947F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0396F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -1.1386F, 15.4098F, 0.0000F, -0.0713F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6868F, -1.8224F, -1.4500F, 5.3735F, 3.6447F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0294F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, 2.0561F, 14.7927F, 0.0000F, -0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6866F, -1.8224F, -1.4500F, 5.3732F, 3.6447F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0192F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -3.8732F, 16.2472F, 0.0000F, -0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.6329F, -1.4500F, 5.3652F, 3.2659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -1.0573F, 15.6277F, 0.0000F, -0.0332F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.8079F, -1.4500F, 5.3652F, 3.6159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0095F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, 2.1085F, 15.0082F, 0.0000F, -0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6826F, -1.8079F, -1.4500F, 5.3652F, 3.6159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0059F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -3.8689F, 16.2472F, 0.0000F, 0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.6321F, -1.4500F, 5.3652F, 3.2641F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0111F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -1.0548F, 15.6277F, 0.0000F, 0.0332F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6826F, -1.8071F, -1.4500F, 5.3652F, 3.6141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0083F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, 2.1094F, 15.0082F, 0.0000F, 0.0330F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6826F, -1.8071F, -1.4500F, 5.3652F, 3.6141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -3.9617F, 16.0269F, 0.0000F, 0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6869F, -1.6430F, -1.4500F, 5.3738F, 3.2861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0334F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -1.1256F, 15.4098F, 0.0000F, 0.0713F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6868F, -1.8180F, -1.4500F, 5.3735F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0257F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, 2.0605F, 14.7927F, 0.0000F, 0.0704F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6866F, -1.8180F, -1.4500F, 5.3732F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0180F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -4.1484F, 15.6642F, 0.0000F, 0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6922F, -1.6639F, -1.4500F, 5.3845F, 3.3279F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0558F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -1.2705F, 15.0524F, 0.0000F, 0.0999F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6919F, -1.8389F, -1.4500F, 5.3838F, 3.6779F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0436F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, 1.9574F, 14.4406F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6915F, -1.8389F, -1.4500F, 5.3831F, 3.6779F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0314F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -4.4297F, 15.1862F, 0.0000F, 0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_60_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6984F, -1.6941F, -1.4500F, 5.3967F, 3.3882F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0782F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -1.4915F, 14.5829F, 0.0000F, 0.1246F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_61_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.6977F, -1.8691F, -1.4500F, 5.3954F, 3.7382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0617F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, 1.7967F, 13.9797F, 0.0000F, 0.1222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2_0_stbd_p_20_2 = rootPart_0_hull_3_starboard_side_62_stbd_y_20_2.addOrReplaceChild("stbd_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.6971F, -1.8691F, -1.4500F, 5.3942F, 3.7382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0453F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -4.8059F, 14.6054F, 0.0000F, 0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_63_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7051F, -1.7331F, -1.4500F, 5.4103F, 3.4661F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1003F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -1.7898F, 14.0141F, 0.0000F, 0.1469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_64_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7041F, -1.9081F, -1.4500F, 5.4082F, 3.8161F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0800F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, 1.5763F, 13.4229F, 0.0000F, 0.1437F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2_0_stbd_p_21_2 = rootPart_0_hull_3_starboard_side_65_stbd_y_21_2.addOrReplaceChild("stbd_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7031F, -1.9081F, -1.4500F, 5.4062F, 3.8161F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0595F));
        PartDefinition rootPart_0_hull_3_starboard_side_66_stbd_y_22_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_0", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -5.2775F, 13.9297F, 0.0000F, 0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_66_stbd_y_22_0_0_stbd_p_22_0 = rootPart_0_hull_3_starboard_side_66_stbd_y_22_0.addOrReplaceChild("stbd_p_22_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7125F, -1.7805F, -1.4500F, 5.4249F, 3.5610F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1223F));
        PartDefinition rootPart_0_hull_3_starboard_side_67_stbd_y_22_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_1", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -2.1665F, 13.3542F, 0.0000F, 0.1675F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_67_stbd_y_22_1_0_stbd_p_22_1 = rootPart_0_hull_3_starboard_side_67_stbd_y_22_1.addOrReplaceChild("stbd_p_22_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7110F, -1.9555F, -1.4500F, 5.4220F, 3.9110F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_3_starboard_side_68_stbd_y_22_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_2", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, 1.2946F, 12.7787F, 0.0000F, 0.1634F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_68_stbd_y_22_2_0_stbd_p_22_2 = rootPart_0_hull_3_starboard_side_68_stbd_y_22_2.addOrReplaceChild("stbd_p_22_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7095F, -1.9555F, -1.4500F, 5.4191F, 3.9110F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0740F));
        PartDefinition rootPart_0_hull_3_starboard_side_69_stbd_y_23_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_0", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -5.8447F, 13.1650F, 0.0000F, 0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_69_stbd_y_23_0_0_stbd_p_23_0 = rootPart_0_hull_3_starboard_side_69_stbd_y_23_0.addOrReplaceChild("stbd_p_23_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7203F, -1.8362F, -1.4500F, 5.4406F, 3.6724F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1440F));
        PartDefinition rootPart_0_hull_3_starboard_side_70_stbd_y_23_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_1", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -2.6223F, 12.6090F, 0.0000F, 0.1867F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_70_stbd_y_23_1_0_stbd_p_23_1 = rootPart_0_hull_3_starboard_side_70_stbd_y_23_1.addOrReplaceChild("stbd_p_23_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7183F, -2.0112F, -1.4500F, 5.4365F, 4.0224F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_3_starboard_side_71_stbd_y_23_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_2", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, 0.9500F, 12.0531F, 0.0000F, 0.1817F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_71_stbd_y_23_2_0_stbd_p_23_2 = rootPart_0_hull_3_starboard_side_71_stbd_y_23_2.addOrReplaceChild("stbd_p_23_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7163F, -2.0112F, -1.4500F, 5.4326F, 4.0224F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0887F));
        PartDefinition rootPart_0_hull_3_starboard_side_72_stbd_y_24_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -6.5077F, 12.3156F, 0.0000F, 0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_72_stbd_y_24_0_0_stbd_p_24_0 = rootPart_0_hull_3_starboard_side_72_stbd_y_24_0.addOrReplaceChild("stbd_p_24_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7286F, -1.8998F, -1.4500F, 5.4571F, 3.7996F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1655F));
        PartDefinition rootPart_0_hull_3_starboard_side_73_stbd_y_24_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -3.1581F, 11.7832F, 0.0000F, 0.2049F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_73_stbd_y_24_1_0_stbd_p_24_1 = rootPart_0_hull_3_starboard_side_73_stbd_y_24_1.addOrReplaceChild("stbd_p_24_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7259F, -2.0748F, -1.4500F, 5.4518F, 4.1496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1346F));
        PartDefinition rootPart_0_hull_3_starboard_side_74_stbd_y_24_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, 0.5416F, 11.2508F, 0.0000F, 0.1990F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_74_stbd_y_24_2_0_stbd_p_24_2 = rootPart_0_hull_3_starboard_side_74_stbd_y_24_2.addOrReplaceChild("stbd_p_24_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7234F, -2.0748F, -1.4500F, 5.4467F, 4.1496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1034F));
        PartDefinition rootPart_0_hull_3_starboard_side_75_stbd_y_25_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_0", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -7.2668F, 11.3852F, 0.0000F, 0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_75_stbd_y_25_0_0_stbd_p_25_0 = rootPart_0_hull_3_starboard_side_75_stbd_y_25_0.addOrReplaceChild("stbd_p_25_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7372F, -1.9712F, -1.4500F, 5.4745F, 3.9424F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1866F));
        PartDefinition rootPart_0_hull_3_starboard_side_76_stbd_y_25_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_1", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -3.7743F, 10.8804F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_76_stbd_y_25_1_0_stbd_p_25_1 = rootPart_0_hull_3_starboard_side_76_stbd_y_25_1.addOrReplaceChild("stbd_p_25_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7339F, -2.1462F, -1.4500F, 5.4678F, 4.2924F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1527F));
        PartDefinition rootPart_0_hull_3_starboard_side_77_stbd_y_25_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_2", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, 0.0681F, 10.3756F, 0.0000F, 0.2154F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_77_stbd_y_25_2_0_stbd_p_25_2 = rootPart_0_hull_3_starboard_side_77_stbd_y_25_2.addOrReplaceChild("stbd_p_25_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7307F, -2.1462F, -1.4500F, 5.4614F, 4.2924F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1182F));
        PartDefinition rootPart_0_hull_3_starboard_side_78_stbd_y_26_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_26_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -8.1220F, 10.3766F, 0.0000F, 0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_78_stbd_y_26_0_0_stbd_p_26_0 = rootPart_0_hull_3_starboard_side_78_stbd_y_26_0.addOrReplaceChild("stbd_p_26_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7463F, -2.0502F, -1.4500F, 5.4925F, 4.1004F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2074F));
        PartDefinition rootPart_0_hull_3_starboard_side_79_stbd_y_26_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_26_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -4.4716F, 9.9036F, 0.0000F, 0.2387F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_79_stbd_y_26_1_0_stbd_p_26_1 = rootPart_0_hull_3_starboard_side_79_stbd_y_26_1.addOrReplaceChild("stbd_p_26_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7422F, -2.2252F, -1.4500F, 5.4844F, 4.4504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1706F));
        PartDefinition rootPart_0_hull_3_starboard_side_80_stbd_y_26_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_26_2", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -0.4712F, 9.4307F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_80_stbd_y_26_2_0_stbd_p_26_2 = rootPart_0_hull_3_starboard_side_80_stbd_y_26_2.addOrReplaceChild("stbd_p_26_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7382F, -2.2252F, -1.4500F, 5.4765F, 4.4504F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1331F));
        PartDefinition rootPart_0_hull_3_starboard_side_81_stbd_y_27_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_27_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -9.0737F, 9.2924F, 0.0000F, 0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_81_stbd_y_27_0_0_stbd_p_27_0 = rootPart_0_hull_3_starboard_side_81_stbd_y_27_0.addOrReplaceChild("stbd_p_27_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7557F, -2.1366F, -1.4500F, 5.5113F, 4.2733F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2279F));
        PartDefinition rootPart_0_hull_3_starboard_side_82_stbd_y_27_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_27_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -5.2504F, 8.8555F, 0.0000F, 0.2546F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_82_stbd_y_27_1_0_stbd_p_27_1 = rootPart_0_hull_3_starboard_side_82_stbd_y_27_1.addOrReplaceChild("stbd_p_27_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7508F, -2.3116F, -1.4500F, 5.5015F, 4.6233F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1883F));
        PartDefinition rootPart_0_hull_3_starboard_side_83_stbd_y_27_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_27_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -1.0771F, 8.4187F, 0.0000F, 0.2459F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_83_stbd_y_27_2_0_stbd_p_27_2 = rootPart_0_hull_3_starboard_side_83_stbd_y_27_2.addOrReplaceChild("stbd_p_27_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7460F, -2.3116F, -1.4500F, 5.4920F, 4.6233F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1479F));
        PartDefinition rootPart_0_hull_3_starboard_side_84_stbd_y_28_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_28_0", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -10.1218F, 8.1347F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_84_stbd_y_28_0_0_stbd_p_28_0 = rootPart_0_hull_3_starboard_side_84_stbd_y_28_0.addOrReplaceChild("stbd_p_28_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7654F, -2.2303F, -1.4500F, 5.5307F, 4.4607F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2480F));
        PartDefinition rootPart_0_hull_3_starboard_side_85_stbd_y_28_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_28_1", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -6.1112F, 7.7383F, 0.0000F, 0.2698F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_85_stbd_y_28_1_0_stbd_p_28_1 = rootPart_0_hull_3_starboard_side_85_stbd_y_28_1.addOrReplaceChild("stbd_p_28_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7596F, -2.4053F, -1.4500F, 5.5192F, 4.8107F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2059F));
        PartDefinition rootPart_0_hull_3_starboard_side_86_stbd_y_28_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_28_2", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -1.7505F, 7.3419F, 0.0000F, 0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_86_stbd_y_28_2_0_stbd_p_28_2 = rootPart_0_hull_3_starboard_side_86_stbd_y_28_2.addOrReplaceChild("stbd_p_28_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7540F, -2.4053F, -1.4500F, 5.5080F, 4.8107F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1627F));
        PartDefinition rootPart_0_hull_3_starboard_side_87_stbd_y_29_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_29_0", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -11.2667F, 6.9054F, 0.0000F, 0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_87_stbd_y_29_0_0_stbd_p_29_0 = rootPart_0_hull_3_starboard_side_87_stbd_y_29_0.addOrReplaceChild("stbd_p_29_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7754F, -2.3312F, -1.4500F, 5.5508F, 4.6623F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2677F));
        PartDefinition rootPart_0_hull_3_starboard_side_88_stbd_y_29_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_29_1", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -7.0543F, 6.5539F, 0.0000F, 0.2845F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_88_stbd_y_29_1_0_stbd_p_29_1 = rootPart_0_hull_3_starboard_side_88_stbd_y_29_1.addOrReplaceChild("stbd_p_29_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7686F, -2.5062F, -1.4500F, 5.5373F, 5.0123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2232F));
        PartDefinition rootPart_0_hull_3_starboard_side_89_stbd_y_29_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_29_2", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -2.4920F, 6.2024F, 0.0000F, 0.2741F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_89_stbd_y_29_2_0_stbd_p_29_2 = rootPart_0_hull_3_starboard_side_89_stbd_y_29_2.addOrReplaceChild("stbd_p_29_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7621F, -2.5062F, -1.4500F, 5.5243F, 5.0123F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1775F));
        PartDefinition rootPart_0_hull_3_starboard_side_90_stbd_y_30_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_30_0", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -12.5083F, 5.6061F, 0.0000F, 0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_90_stbd_y_30_0_0_stbd_p_30_0 = rootPart_0_hull_3_starboard_side_90_stbd_y_30_0.addOrReplaceChild("stbd_p_30_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7857F, -2.4390F, -1.4500F, 5.5714F, 4.8780F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2870F));
        PartDefinition rootPart_0_hull_3_starboard_side_91_stbd_y_30_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_30_1", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -8.0803F, 5.3041F, 0.0000F, 0.2988F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_91_stbd_y_30_1_0_stbd_p_30_1 = rootPart_0_hull_3_starboard_side_91_stbd_y_30_1.addOrReplaceChild("stbd_p_30_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7779F, -2.6140F, -1.4500F, 5.5559F, 5.2280F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2403F));
        PartDefinition rootPart_0_hull_3_starboard_side_92_stbd_y_30_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_30_2", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -3.3023F, 5.0020F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_92_stbd_y_30_2_0_stbd_p_30_2 = rootPart_0_hull_3_starboard_side_92_stbd_y_30_2.addOrReplaceChild("stbd_p_30_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7705F, -2.6140F, -1.4500F, 5.5409F, 5.2280F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1922F));
        PartDefinition rootPart_0_hull_3_starboard_side_93_stbd_y_31_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_31_0", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -13.7855F, 4.2384F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_93_stbd_y_31_0_0_stbd_p_31_0 = rootPart_0_hull_3_starboard_side_93_stbd_y_31_0.addOrReplaceChild("stbd_p_31_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7963F, -2.6151F, -1.4500F, 5.5925F, 5.2302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2803F));
        PartDefinition rootPart_0_hull_3_starboard_side_94_stbd_y_31_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_31_1", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -9.0053F, 3.9904F, 0.0000F, 0.3126F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_94_stbd_y_31_1_0_stbd_p_31_1 = rootPart_0_hull_3_starboard_side_94_stbd_y_31_1.addOrReplaceChild("stbd_p_31_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7874F, -2.7901F, -1.4500F, 5.5749F, 5.5802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1770F));
        PartDefinition rootPart_0_hull_3_starboard_side_95_stbd_y_31_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_31_2", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -3.8751F, 3.7423F, 0.0000F, 0.3003F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_95_stbd_y_31_2_0_stbd_p_31_2 = rootPart_0_hull_3_starboard_side_95_stbd_y_31_2.addOrReplaceChild("stbd_p_31_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7789F, -2.7901F, -1.4500F, 5.5579F, 5.5802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0689F));
        PartDefinition rootPart_0_hull_3_starboard_side_96_stbd_y_32_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_32_0", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -15.0881F, 2.8035F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_96_stbd_y_32_0_0_stbd_p_32_0 = rootPart_0_hull_3_starboard_side_96_stbd_y_32_0.addOrReplaceChild("stbd_p_32_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8071F, -2.8696F, -1.4500F, 5.6142F, 5.7392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2949F));
        PartDefinition rootPart_0_hull_3_starboard_side_97_stbd_y_32_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_32_1", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -9.7988F, 2.6142F, 0.0000F, 0.3259F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_97_stbd_y_32_1_0_stbd_p_32_1 = rootPart_0_hull_3_starboard_side_97_stbd_y_32_1.addOrReplaceChild("stbd_p_32_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7971F, -3.0446F, -1.4500F, 5.5943F, 6.0892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1811F));
        PartDefinition rootPart_0_hull_3_starboard_side_98_stbd_y_32_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_32_2", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -4.1596F, 2.4249F, 0.0000F, 0.3127F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_98_stbd_y_32_2_0_stbd_p_32_2 = rootPart_0_hull_3_starboard_side_98_stbd_y_32_2.addOrReplaceChild("stbd_p_32_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7875F, -3.0446F, -1.4500F, 5.5751F, 6.0892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0612F));
        PartDefinition rootPart_0_hull_3_starboard_side_99_stbd_y_33_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_33_0", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -16.4722F, 1.3027F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_99_stbd_y_33_0_0_stbd_p_33_0 = rootPart_0_hull_3_starboard_side_99_stbd_y_33_0.addOrReplaceChild("stbd_p_33_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8182F, -3.1464F, -1.2509F, 5.2864F, 6.2929F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3113F));
        PartDefinition rootPart_0_hull_3_starboard_side_100_stbd_y_33_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_33_1", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -10.6293F, 1.1768F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_100_stbd_y_33_1_0_stbd_p_33_1 = rootPart_0_hull_3_starboard_side_100_stbd_y_33_1.addOrReplaceChild("stbd_p_33_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8070F, -3.3214F, -1.2509F, 5.2640F, 6.6429F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1916F));
        PartDefinition rootPart_0_hull_3_starboard_side_101_stbd_y_33_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_33_2", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -4.4364F, 1.0509F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_101_stbd_y_33_2_0_stbd_p_33_2 = rootPart_0_hull_3_starboard_side_101_stbd_y_33_2.addOrReplaceChild("stbd_p_33_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7963F, -3.3214F, -1.2509F, 5.2426F, 6.6429F, 1.2509F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0649F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-72.1692F, -24.1750F, -1.3500F, 2.8000F, 23.9850F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_post = rootPart_0_hull_4_bow.addOrReplaceChild("bow_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.4000F, -9.8000F, -1.0500F, 2.4000F, 11.2000F, 2.1000F)
            .texOffs(0, 96).addBox(-2.8000F, -13.2000F, -1.2000F, 3.8000F, 3.8000F, 2.4000F), PartPose.offsetAndRotation(-71.3692F, -21.5750F, 0.0000F, 0.0000F, 0.0000F, -0.2400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(69.3692F, -21.1750F, -1.3500F, 2.8000F, 20.9850F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_5_stern_0_stern_post = rootPart_0_hull_5_stern.addOrReplaceChild("stern_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.0000F, -8.5000F, -1.0000F, 2.2000F, 9.8000F, 2.0000F)
            .texOffs(0, 96).addBox(-0.4000F, -11.4000F, -1.1000F, 2.8000F, 3.2000F, 2.2000F), PartPose.offsetAndRotation(71.3692F, -18.5750F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-65.0249F, -3.1400F, -1.0269F, 1.0000F, 0.8500F, 2.2037F)
            .texOffs(0, 36).addBox(-56.6991F, -2.7133F, -3.6618F, 1.0000F, 0.8500F, 7.4736F)
            .texOffs(0, 36).addBox(-48.3733F, -1.3702F, -6.0626F, 1.0000F, 0.8500F, 12.2752F)
            .texOffs(0, 36).addBox(-40.0475F, -0.2709F, -8.2161F, 1.0000F, 0.8500F, 8.3661F)
            .texOffs(0, 36).addBox(-40.0475F, -0.2709F, 0.0000F, 1.0000F, 0.8500F, 8.3661F)
            .texOffs(0, 36).addBox(-31.7217F, 0.5914F, -10.1060F, 1.0000F, 0.8500F, 10.2560F)
            .texOffs(0, 36).addBox(-31.7217F, 0.5914F, 0.0000F, 1.0000F, 0.8500F, 10.2560F)
            .texOffs(0, 36).addBox(-23.3959F, 1.2251F, -11.7106F, 1.0000F, 0.8500F, 11.8606F)
            .texOffs(0, 36).addBox(-23.3959F, 1.2251F, 0.0000F, 1.0000F, 0.8500F, 11.8606F)
            .texOffs(0, 36).addBox(-15.0701F, 1.6408F, -12.9990F, 1.0000F, 0.8500F, 13.1490F)
            .texOffs(0, 36).addBox(-15.0701F, 1.6408F, 0.0000F, 1.0000F, 0.8500F, 13.1490F)
            .texOffs(0, 36).addBox(-6.7443F, 1.8535F, -13.9208F, 1.0000F, 0.8500F, 14.0708F)
            .texOffs(0, 36).addBox(-6.7443F, 1.8535F, 0.0000F, 1.0000F, 0.8500F, 14.0708F)
            .texOffs(0, 36).addBox(1.5814F, 1.8914F, -14.2146F, 1.0000F, 0.8500F, 9.6264F)
            .texOffs(0, 36).addBox(1.5814F, 1.8914F, -4.7382F, 1.0000F, 0.8500F, 9.6264F)
            .texOffs(0, 36).addBox(1.5814F, 1.8914F, 4.7382F, 1.0000F, 0.8500F, 9.6264F)
            .texOffs(0, 36).addBox(9.9072F, 1.7713F, -13.5103F, 1.0000F, 0.8500F, 13.6603F)
            .texOffs(0, 36).addBox(9.9072F, 1.7713F, 0.0000F, 1.0000F, 0.8500F, 13.6603F)
            .texOffs(0, 36).addBox(18.2330F, 1.4594F, -12.3968F, 1.0000F, 0.8500F, 12.5468F)
            .texOffs(0, 36).addBox(18.2330F, 1.4594F, 0.0000F, 1.0000F, 0.8500F, 12.5468F)
            .texOffs(0, 36).addBox(26.5588F, 0.9362F, -10.9456F, 1.0000F, 0.8500F, 11.0956F)
            .texOffs(0, 36).addBox(26.5588F, 0.9362F, 0.0000F, 1.0000F, 0.8500F, 11.0956F)
            .texOffs(0, 36).addBox(34.8846F, 0.1894F, -9.1952F, 1.0000F, 0.8500F, 9.3452F)
            .texOffs(0, 36).addBox(34.8846F, 0.1894F, 0.0000F, 1.0000F, 0.8500F, 9.3452F)
            .texOffs(0, 36).addBox(43.2104F, -0.7905F, -7.1712F, 1.0000F, 0.8500F, 7.3212F)
            .texOffs(0, 36).addBox(43.2104F, -0.7905F, 0.0000F, 1.0000F, 0.8500F, 7.3212F)
            .texOffs(0, 36).addBox(51.5362F, -2.0109F, -4.8922F, 1.0000F, 0.8500F, 9.9344F)
            .texOffs(0, 36).addBox(59.8620F, -3.1100F, -2.3729F, 1.0000F, 0.8500F, 4.8958F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -23.1473F, 1.6027F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8682F, -0.7500F, -2.0500F, 5.7364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4339F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-68.6878F, -23.1473F, -1.6027F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8682F, -0.7500F, 0.0000F, 5.7364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4339F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -21.1542F, 3.1035F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8571F, -0.7500F, -2.0500F, 5.7142F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4123F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-64.5249F, -21.1542F, -3.1035F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8571F, -0.7500F, 0.0000F, 5.7142F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4123F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -19.2857F, 4.5384F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8463F, -0.7500F, -2.0500F, 5.6925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3901F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-60.3620F, -19.2857F, -4.5384F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8463F, -0.7500F, 0.0000F, 5.6925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3901F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -17.5418F, 5.9061F, 0.0000F, -0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8357F, -0.7500F, -2.0500F, 5.6714F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3672F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.1991F, -17.5418F, -5.9061F, 0.0000F, 0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8357F, -0.7500F, 0.0000F, 5.6714F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3672F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -15.9224F, 7.2054F, 0.0000F, -0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8254F, -0.7500F, -2.0500F, 5.6508F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3437F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-52.0362F, -15.9224F, -7.2054F, 0.0000F, 0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8254F, -0.7500F, 0.0000F, 5.6508F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3437F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -14.4276F, 8.4347F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8154F, -0.7500F, -2.0500F, 5.6307F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3195F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-47.8733F, -14.4276F, -8.4347F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8154F, -0.7500F, 0.0000F, 5.6307F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3195F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -13.0574F, 9.5924F, 0.0000F, -0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8057F, -0.7500F, -2.0500F, 5.6113F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2946F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.7104F, -13.0574F, -9.5924F, 0.0000F, 0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8057F, -0.7500F, 0.0000F, 5.6113F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2946F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -11.8117F, 10.6766F, 0.0000F, -0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7963F, -0.7500F, -2.0500F, 5.5925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2690F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.5475F, -11.8117F, -10.6766F, 0.0000F, 0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7963F, -0.7500F, 0.0000F, 5.5925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2690F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -10.6906F, 11.6852F, 0.0000F, -0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7872F, -0.7500F, -2.0500F, 5.5745F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2428F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-35.3846F, -10.6906F, -11.6852F, 0.0000F, 0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7872F, -0.7500F, 0.0000F, 5.5745F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2428F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -9.6940F, 12.6156F, 0.0000F, -0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7786F, -0.7500F, -2.0500F, 5.5571F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2160F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.2217F, -9.6940F, -12.6156F, 0.0000F, 0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7786F, -0.7500F, 0.0000F, 5.5571F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2160F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -8.8221F, 13.4650F, 0.0000F, -0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7703F, -0.7500F, -2.0500F, 5.5406F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1887F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-27.0588F, -8.8221F, -13.4650F, 0.0000F, 0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7703F, -0.7500F, 0.0000F, 5.5406F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1887F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -8.0747F, 14.2297F, 0.0000F, -0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7625F, -0.7500F, -2.0500F, 5.5249F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1608F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-22.8959F, -8.0747F, -14.2297F, 0.0000F, 0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7625F, -0.7500F, 0.0000F, 5.5249F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1608F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -7.4518F, 14.9054F, 0.0000F, -0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7551F, -0.7500F, -2.0500F, 5.5103F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1324F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.7330F, -7.4518F, -14.9054F, 0.0000F, 0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7551F, -0.7500F, 0.0000F, 5.5103F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1324F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -6.9535F, 15.4862F, 0.0000F, -0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7484F, -0.7500F, -2.0500F, 5.4967F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1035F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.5701F, -6.9535F, -15.4862F, 0.0000F, 0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7484F, -0.7500F, 0.0000F, 5.4967F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1035F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -6.5798F, 15.9642F, 0.0000F, -0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7422F, -0.7500F, -2.0500F, 5.4845F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0743F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(-10.4072F, -6.5798F, -15.9642F, 0.0000F, 0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7422F, -0.7500F, 0.0000F, 5.4845F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0743F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -6.3307F, 16.3269F, 0.0000F, -0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7369F, -0.7500F, -2.0500F, 5.4738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0447F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2443F, -6.3307F, -16.3269F, 0.0000F, 0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7369F, -0.7500F, 0.0000F, 5.4738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0447F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -6.2061F, 16.5472F, 0.0000F, -0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7326F, -0.7500F, -2.0500F, 5.4652F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0150F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0814F, -6.2061F, -16.5472F, 0.0000F, 0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7326F, -0.7500F, 0.0000F, 5.4652F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0150F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -6.2010F, 16.5472F, 0.0000F, 0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7326F, -0.7500F, -2.0500F, 5.4652F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0125F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0814F, -6.2010F, -16.5472F, 0.0000F, -0.0335F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7326F, -0.7500F, 0.0000F, 5.4652F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0125F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -6.3048F, 16.3269F, 0.0000F, 0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7369F, -0.7500F, -2.0500F, 5.4738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2443F, -6.3048F, -16.3269F, 0.0000F, -0.0722F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7369F, -0.7500F, 0.0000F, 5.4738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -6.5124F, 15.9642F, 0.0000F, 0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7422F, -0.7500F, -2.0500F, 5.4845F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0619F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(10.4072F, -6.5124F, -15.9642F, 0.0000F, -0.1016F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7422F, -0.7500F, 0.0000F, 5.4845F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0619F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -6.8238F, 15.4862F, 0.0000F, 0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_40_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7484F, -0.7500F, -2.0500F, 5.4967F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0864F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(14.5701F, -6.8238F, -15.4862F, 0.0000F, -0.1271F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_41_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7484F, -0.7500F, 0.0000F, 5.4967F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0864F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -7.2390F, 14.9054F, 0.0000F, 0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_42_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7551F, -0.7500F, -2.0500F, 5.5103F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1105F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(18.7330F, -7.2390F, -14.9054F, 0.0000F, -0.1502F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_43_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7551F, -0.7500F, 0.0000F, 5.5103F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1105F));
        PartDefinition rootPart_0_hull_7_gunwale_44_gun_sy_22 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_22", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -7.7580F, 14.2297F, 0.0000F, 0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_gun_sy_22_0_gun_sp_22 = rootPart_0_hull_7_gunwale_44_gun_sy_22.addOrReplaceChild("gun_sp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7625F, -0.7500F, -2.0500F, 5.5249F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1343F));
        PartDefinition rootPart_0_hull_7_gunwale_45_gun_py_22 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_22", CubeListBuilder.create(), PartPose.offsetAndRotation(22.8959F, -7.7580F, -14.2297F, 0.0000F, -0.1716F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_gun_py_22_0_gun_pp_22 = rootPart_0_hull_7_gunwale_45_gun_py_22.addOrReplaceChild("gun_pp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7625F, -0.7500F, 0.0000F, 5.5249F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1343F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_23 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_23", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -8.3809F, 13.4650F, 0.0000F, 0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_23_0_gun_sp_23 = rootPart_0_hull_7_gunwale_46_gun_sy_23.addOrReplaceChild("gun_sp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7703F, -0.7500F, -2.0500F, 5.5406F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1578F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_23 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_23", CubeListBuilder.create(), PartPose.offsetAndRotation(27.0588F, -8.3809F, -13.4650F, 0.0000F, -0.1917F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_23_0_gun_pp_23 = rootPart_0_hull_7_gunwale_47_gun_py_23.addOrReplaceChild("gun_pp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7703F, -0.7500F, 0.0000F, 5.5406F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1578F));
        PartDefinition rootPart_0_hull_7_gunwale_48_gun_sy_24 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_24", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -9.1075F, 12.6156F, 0.0000F, 0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_gun_sy_24_0_gun_sp_24 = rootPart_0_hull_7_gunwale_48_gun_sy_24.addOrReplaceChild("gun_sp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7786F, -0.7500F, -2.0500F, 5.5571F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1809F));
        PartDefinition rootPart_0_hull_7_gunwale_49_gun_py_24 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_24", CubeListBuilder.create(), PartPose.offsetAndRotation(31.2217F, -9.1075F, -12.6156F, 0.0000F, -0.2108F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_gun_py_24_0_gun_pp_24 = rootPart_0_hull_7_gunwale_49_gun_py_24.addOrReplaceChild("gun_pp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7786F, -0.7500F, 0.0000F, 5.5571F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1809F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_25 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_25", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -9.9380F, 11.6852F, 0.0000F, 0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_25_0_gun_sp_25 = rootPart_0_hull_7_gunwale_50_gun_sy_25.addOrReplaceChild("gun_sp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7872F, -0.7500F, -2.0500F, 5.5745F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2036F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_25 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_25", CubeListBuilder.create(), PartPose.offsetAndRotation(35.3846F, -9.9380F, -11.6852F, 0.0000F, -0.2290F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_25_0_gun_pp_25 = rootPart_0_hull_7_gunwale_51_gun_py_25.addOrReplaceChild("gun_pp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7872F, -0.7500F, 0.0000F, 5.5745F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2036F));
        PartDefinition rootPart_0_hull_7_gunwale_52_gun_sy_26 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_26", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -10.8722F, 10.6766F, 0.0000F, 0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_52_gun_sy_26_0_gun_sp_26 = rootPart_0_hull_7_gunwale_52_gun_sy_26.addOrReplaceChild("gun_sp_26", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7963F, -0.7500F, -2.0500F, 5.5925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2258F));
        PartDefinition rootPart_0_hull_7_gunwale_53_gun_py_26 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_26", CubeListBuilder.create(), PartPose.offsetAndRotation(39.5475F, -10.8722F, -10.6766F, 0.0000F, -0.2464F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_53_gun_py_26_0_gun_pp_26 = rootPart_0_hull_7_gunwale_53_gun_py_26.addOrReplaceChild("gun_pp_26", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.7963F, -0.7500F, 0.0000F, 5.5925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2258F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_27 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_27", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -11.9103F, 9.5924F, 0.0000F, 0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_27_0_gun_sp_27 = rootPart_0_hull_7_gunwale_54_gun_sy_27.addOrReplaceChild("gun_sp_27", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8057F, -0.7500F, -2.0500F, 5.6113F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2476F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_27 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_27", CubeListBuilder.create(), PartPose.offsetAndRotation(43.7104F, -11.9103F, -9.5924F, 0.0000F, -0.2631F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_27_0_gun_pp_27 = rootPart_0_hull_7_gunwale_55_gun_py_27.addOrReplaceChild("gun_pp_27", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8057F, -0.7500F, 0.0000F, 5.6113F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2476F));
        PartDefinition rootPart_0_hull_7_gunwale_56_gun_sy_28 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_28", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -13.0522F, 8.4347F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_56_gun_sy_28_0_gun_sp_28 = rootPart_0_hull_7_gunwale_56_gun_sy_28.addOrReplaceChild("gun_sp_28", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8154F, -0.7500F, -2.0500F, 5.6307F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2690F));
        PartDefinition rootPart_0_hull_7_gunwale_57_gun_py_28 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_28", CubeListBuilder.create(), PartPose.offsetAndRotation(47.8733F, -13.0522F, -8.4347F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_57_gun_py_28_0_gun_pp_28 = rootPart_0_hull_7_gunwale_57_gun_py_28.addOrReplaceChild("gun_pp_28", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8154F, -0.7500F, 0.0000F, 5.6307F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2690F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_29 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_29", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -14.2978F, 7.2054F, 0.0000F, 0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_29_0_gun_sp_29 = rootPart_0_hull_7_gunwale_58_gun_sy_29.addOrReplaceChild("gun_sp_29", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8254F, -0.7500F, -2.0500F, 5.6508F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2898F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_29 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_29", CubeListBuilder.create(), PartPose.offsetAndRotation(52.0362F, -14.2978F, -7.2054F, 0.0000F, -0.2949F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_29_0_gun_pp_29 = rootPart_0_hull_7_gunwale_59_gun_py_29.addOrReplaceChild("gun_pp_29", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8254F, -0.7500F, 0.0000F, 5.6508F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2898F));
        PartDefinition rootPart_0_hull_7_gunwale_60_gun_sy_30 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_30", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -15.6473F, 5.9061F, 0.0000F, 0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_60_gun_sy_30_0_gun_sp_30 = rootPart_0_hull_7_gunwale_60_gun_sy_30.addOrReplaceChild("gun_sp_30", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8357F, -0.7500F, -2.0500F, 5.6714F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3102F));
        PartDefinition rootPart_0_hull_7_gunwale_61_gun_py_30 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_30", CubeListBuilder.create(), PartPose.offsetAndRotation(56.1991F, -15.6473F, -5.9061F, 0.0000F, -0.3101F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_61_gun_py_30_0_gun_pp_30 = rootPart_0_hull_7_gunwale_61_gun_py_30.addOrReplaceChild("gun_pp_30", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8357F, -0.7500F, 0.0000F, 5.6714F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3102F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_31 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_31", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -17.1006F, 4.5384F, 0.0000F, 0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_31_0_gun_sp_31 = rootPart_0_hull_7_gunwale_62_gun_sy_31.addOrReplaceChild("gun_sp_31", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8463F, -0.7500F, -2.0500F, 5.6925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3301F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_31 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_31", CubeListBuilder.create(), PartPose.offsetAndRotation(60.3620F, -17.1006F, -4.5384F, 0.0000F, -0.3248F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_31_0_gun_pp_31 = rootPart_0_hull_7_gunwale_63_gun_py_31.addOrReplaceChild("gun_pp_31", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8463F, -0.7500F, 0.0000F, 5.6925F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3301F));
        PartDefinition rootPart_0_hull_7_gunwale_64_gun_sy_32 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_32", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -18.6577F, 3.1035F, 0.0000F, 0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_64_gun_sy_32_0_gun_sp_32 = rootPart_0_hull_7_gunwale_64_gun_sy_32.addOrReplaceChild("gun_sp_32", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8571F, -0.7500F, -2.0500F, 5.7142F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3495F));
        PartDefinition rootPart_0_hull_7_gunwale_65_gun_py_32 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_32", CubeListBuilder.create(), PartPose.offsetAndRotation(64.5249F, -18.6577F, -3.1035F, 0.0000F, -0.3390F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_65_gun_py_32_0_gun_pp_32 = rootPart_0_hull_7_gunwale_65_gun_py_32.addOrReplaceChild("gun_pp_32", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8571F, -0.7500F, 0.0000F, 5.7142F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3495F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_33 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_33", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -20.3186F, 1.6027F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_33_0_gun_sp_33 = rootPart_0_hull_7_gunwale_66_gun_sy_33.addOrReplaceChild("gun_sp_33", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8682F, -0.7500F, -2.0500F, 5.7364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3685F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_33 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_33", CubeListBuilder.create(), PartPose.offsetAndRotation(68.6878F, -20.3186F, -1.6027F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_33_0_gun_pp_33 = rootPart_0_hull_7_gunwale_67_gun_py_33.addOrReplaceChild("gun_pp_33", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8682F, -0.7500F, 0.0000F, 5.7364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3685F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-59.4462F, -3.5700F, -4.4975F, 7.7808F, 1.3500F, 9.1449F)
            .texOffs(64, 0).addBox(-52.0154F, -3.5700F, -6.5857F, 7.7808F, 1.3500F, 6.7357F)
            .texOffs(64, 0).addBox(-52.0154F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 6.7357F)
            .texOffs(64, 0).addBox(-44.5846F, -3.5700F, -8.4748F, 7.7808F, 1.3500F, 8.6248F)
            .texOffs(64, 0).addBox(-44.5846F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 8.6248F)
            .texOffs(64, 0).addBox(-37.1538F, -3.5700F, -10.1525F, 7.7808F, 1.3500F, 10.3025F)
            .texOffs(64, 0).addBox(-37.1538F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 10.3025F)
            .texOffs(64, 0).addBox(-29.7231F, -3.5700F, -11.6034F, 7.7808F, 1.3500F, 11.7534F)
            .texOffs(64, 0).addBox(-29.7231F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 11.7534F)
            .texOffs(64, 0).addBox(-22.2923F, -3.5700F, -12.8063F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(-22.2923F, -3.5700F, -4.2688F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(-22.2923F, -3.5700F, 4.2688F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(-14.8615F, -3.5700F, -13.7293F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(-14.8615F, -3.5700F, -4.5764F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(-14.8615F, -3.5700F, 4.5764F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(-7.4308F, -3.5700F, -14.3131F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(-7.4308F, -3.5700F, -4.7710F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(-7.4308F, -3.5700F, 4.7710F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(0.0000F, -3.5700F, -14.3131F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(0.0000F, -3.5700F, -4.7710F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(0.0000F, -3.5700F, 4.7710F, 7.7808F, 1.3500F, 9.6920F)
            .texOffs(64, 0).addBox(7.4308F, -3.5700F, -13.7293F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(7.4308F, -3.5700F, -4.5764F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(7.4308F, -3.5700F, 4.5764F, 7.7808F, 1.3500F, 9.3029F)
            .texOffs(64, 0).addBox(14.8615F, -3.5700F, -12.8063F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(14.8615F, -3.5700F, -4.2688F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(14.8615F, -3.5700F, 4.2688F, 7.7808F, 1.3500F, 8.6875F)
            .texOffs(64, 0).addBox(22.2923F, -3.5700F, -11.6034F, 7.7808F, 1.3500F, 11.7534F)
            .texOffs(64, 0).addBox(22.2923F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 11.7534F)
            .texOffs(64, 0).addBox(29.7231F, -3.5700F, -10.1525F, 7.7808F, 1.3500F, 10.3025F)
            .texOffs(64, 0).addBox(29.7231F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 10.3025F)
            .texOffs(64, 0).addBox(37.1538F, -3.5700F, -8.4748F, 7.7808F, 1.3500F, 8.6248F)
            .texOffs(64, 0).addBox(37.1538F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 8.6248F)
            .texOffs(64, 0).addBox(44.5846F, -3.5700F, -6.5857F, 7.7808F, 1.3500F, 6.7357F)
            .texOffs(64, 0).addBox(44.5846F, -3.5700F, 0.0000F, 7.7808F, 1.3500F, 6.7357F)
            .texOffs(64, 0).addBox(52.0154F, -3.5700F, -4.4975F, 7.7808F, 1.3500F, 9.1449F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -4.1700F, -6.3323F, 12.0000F, 0.7000F, 12.6646F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-39.7154F, -5.1700F, -8.8990F, 3.0000F, 1.0000F, 9.0490F)
            .texOffs(64, 0).addBox(-39.7154F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 9.0490F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-28.7967F, -5.1700F, -11.1688F, 3.0000F, 1.0000F, 11.3188F)
            .texOffs(64, 0).addBox(-28.7967F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 11.3188F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-17.8780F, -5.1700F, -12.9105F, 3.0000F, 1.0000F, 13.0605F)
            .texOffs(64, 0).addBox(-17.8780F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 13.0605F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-6.9593F, -5.1700F, -14.0121F, 3.0000F, 1.0000F, 9.4914F)
            .texOffs(64, 0).addBox(-6.9593F, -5.1700F, -4.6707F, 3.0000F, 1.0000F, 9.4914F)
            .texOffs(64, 0).addBox(-6.9593F, -5.1700F, 4.6707F, 3.0000F, 1.0000F, 9.4914F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(3.9593F, -5.1700F, -14.0121F, 3.0000F, 1.0000F, 9.4914F)
            .texOffs(64, 0).addBox(3.9593F, -5.1700F, -4.6707F, 3.0000F, 1.0000F, 9.4914F)
            .texOffs(64, 0).addBox(3.9593F, -5.1700F, 4.6707F, 3.0000F, 1.0000F, 9.4914F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_5_seat_5 = rootPart_2_seating.addOrReplaceChild("seat_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(14.8780F, -5.1700F, -12.9105F, 3.0000F, 1.0000F, 13.0605F)
            .texOffs(64, 0).addBox(14.8780F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 13.0605F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_6_seat_6 = rootPart_2_seating.addOrReplaceChild("seat_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(25.7967F, -5.1700F, -11.1688F, 3.0000F, 1.0000F, 11.3188F)
            .texOffs(64, 0).addBox(25.7967F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 11.3188F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_7_seat_7 = rootPart_2_seating.addOrReplaceChild("seat_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(36.7154F, -5.1700F, -8.8990F, 3.0000F, 1.0000F, 9.0490F)
            .texOffs(64, 0).addBox(36.7154F, -5.1700F, 0.0000F, 3.0000F, 1.0000F, 9.0490F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-31.1385F, -9.8598F, -12.5267F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-31.1385F, -9.8598F, 12.5267F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-18.6831F, -7.6295F, -14.6910F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-18.6831F, -7.6295F, 14.6910F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-6.2277F, -6.5144F, -16.0599F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-6.2277F, -6.5144F, 16.0599F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_row_L_4 = rootPart_3_propulsion.addOrReplaceChild("row_L_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(6.2277F, -6.4912F, -16.0599F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_7_row_R_4 = rootPart_3_propulsion.addOrReplaceChild("row_R_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(6.2277F, -6.4912F, 16.0599F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_8_row_L_5 = rootPart_3_propulsion.addOrReplaceChild("row_L_5", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(18.6831F, -7.4204F, -14.6910F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_9_row_R_5 = rootPart_3_propulsion.addOrReplaceChild("row_R_5", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(18.6831F, -7.4204F, 14.6910F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_10_row_L_6 = rootPart_3_propulsion.addOrReplaceChild("row_L_6", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(31.1385F, -9.2790F, -12.5267F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_11_row_R_6 = rootPart_3_propulsion.addOrReplaceChild("row_R_6", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(31.1385F, -9.2790F, 12.5267F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_12_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(69.5692F, -2.6250F, 4.6139F));
        PartDefinition rootPart_3_propulsion_13_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -16.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -32.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -48.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -64.0000F, -0.9500F, 1.9000F, 16.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -80.0000F, -0.9500F, 1.9000F, 16.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -96.0000F, -0.7000F, 1.4000F, 16.2500F, 1.4000F), PartPose.offset(-1.0000F, -3.5700F, 0.0000F));
        PartDefinition rootPart_3_propulsion_13_mast_0_0_yard_0 = rootPart_3_propulsion_13_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -25.0000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -12.5000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 0.0000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 12.5000F, 1.7000F, 1.6000F, 12.7000F), PartPose.offset(0.0000F, -69.1200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.8844F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.7687F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.6531F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.5374F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.4218F, -0.4000F, 0.8000F, 16.0344F, 0.8000F), PartPose.offsetAndRotation(-1.0000F, -6.2786F, -15.3139F, -0.1940F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.8844F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.7687F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.6531F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.5374F, -0.4000F, 0.8000F, 16.0344F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.4218F, -0.4000F, 0.8000F, 16.0344F, 0.8000F), PartPose.offsetAndRotation(-1.0000F, -6.2786F, 15.3139F, 0.1940F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.5202F, -0.4000F, 0.8000F, 15.6702F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.0403F, -0.4000F, 0.8000F, 15.6702F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -46.5605F, -0.4000F, 0.8000F, 15.6702F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -62.0806F, -0.4000F, 0.8000F, 15.6702F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -77.6008F, -0.4000F, 0.8000F, 15.6702F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -93.1209F, -0.4000F, 0.8000F, 15.6702F, 0.8000F), PartPose.offsetAndRotation(-72.2692F, -24.2750F, 0.0000F, 0.0000F, 0.0000F, 0.8716F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-12.7385F, -3.5700F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(11.3231F, -3.5700F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-21.2308F, -3.5700F, 1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
