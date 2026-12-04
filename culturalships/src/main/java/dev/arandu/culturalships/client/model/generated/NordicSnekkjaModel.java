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

public final class NordicSnekkjaModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "nordic_snekkja"), "main");

    public NordicSnekkjaModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8195F, -0.3000F, -0.6000F, 5.6391F, 2.0000F, 1.2000F), PartPose.offset(-57.9882F, -1.1000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8238F, -0.3000F, -0.6000F, 5.6476F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-53.3491F, -0.9595F, 0.0000F, 0.0000F, 0.0000F, 0.0605F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8551F, -0.3000F, -0.7824F, 5.7101F, 2.0000F, 1.5649F), PartPose.offsetAndRotation(-48.7101F, -0.4115F, 0.0000F, 0.0000F, 0.0000F, 0.1739F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8478F, -0.3000F, -1.0423F, 5.6956F, 2.0000F, 2.0846F), PartPose.offsetAndRotation(-44.0710F, 0.3593F, 0.0000F, 0.0000F, 0.0000F, 0.1553F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8414F, -0.3000F, -1.2850F, 5.6829F, 2.0000F, 2.5700F), PartPose.offsetAndRotation(-39.4320F, 1.0421F, 0.0000F, 0.0000F, 0.0000F, 0.1369F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8360F, -0.3000F, -1.4000F, 5.6720F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-34.7929F, 1.6386F, 0.0000F, 0.0000F, 0.0000F, 0.1188F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8314F, -0.3000F, -1.4000F, 5.6628F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-30.1538F, 2.1501F, 0.0000F, 0.0000F, 0.0000F, 0.1009F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8276F, -0.3000F, -1.4000F, 5.6552F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-25.5148F, 2.5787F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8246F, -0.3000F, -1.4000F, 5.6492F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-20.8757F, 2.9263F, 0.0000F, 0.0000F, 0.0000F, 0.0662F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8224F, -0.3000F, -1.4000F, 5.6448F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-16.2367F, 3.1955F, 0.0000F, 0.0000F, 0.0000F, 0.0497F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8208F, -0.3000F, -1.4000F, 5.6417F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-11.5976F, 3.3891F, 0.0000F, 0.0000F, 0.0000F, 0.0338F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8199F, -0.3000F, -1.4000F, 5.6399F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-6.9586F, 3.5110F, 0.0000F, 0.0000F, 0.0000F, 0.0188F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8196F, -0.3000F, -1.4000F, 5.6391F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-2.3195F, 3.5673F, 0.0000F, 0.0000F, 0.0000F, 0.0055F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8196F, -0.3000F, -1.4000F, 5.6391F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(2.3195F, 3.5673F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8199F, -0.3000F, -1.4000F, 5.6399F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(6.9586F, 3.5110F, 0.0000F, 0.0000F, 0.0000F, -0.0188F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8208F, -0.3000F, -1.4000F, 5.6417F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(11.5976F, 3.3891F, 0.0000F, 0.0000F, 0.0000F, -0.0338F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8224F, -0.3000F, -1.4000F, 5.6448F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(16.2367F, 3.1955F, 0.0000F, 0.0000F, 0.0000F, -0.0497F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8246F, -0.3000F, -1.4000F, 5.6492F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(20.8757F, 2.9263F, 0.0000F, 0.0000F, 0.0000F, -0.0662F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8276F, -0.3000F, -1.4000F, 5.6552F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(25.5148F, 2.5787F, 0.0000F, 0.0000F, 0.0000F, -0.0833F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8314F, -0.3000F, -1.4000F, 5.6628F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(30.1538F, 2.1501F, 0.0000F, 0.0000F, 0.0000F, -0.1009F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8360F, -0.3000F, -1.4000F, 5.6720F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(34.7929F, 1.6386F, 0.0000F, 0.0000F, 0.0000F, -0.1188F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8414F, -0.3000F, -1.2850F, 5.6829F, 2.0000F, 2.5700F), PartPose.offsetAndRotation(39.4320F, 1.0421F, 0.0000F, 0.0000F, 0.0000F, -0.1369F));
        PartDefinition rootPart_0_hull_0_keel_22_keel_grp_22 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8478F, -0.3000F, -1.0423F, 5.6956F, 2.0000F, 2.0846F), PartPose.offsetAndRotation(44.0710F, 0.3593F, 0.0000F, 0.0000F, 0.0000F, -0.1553F));
        PartDefinition rootPart_0_hull_0_keel_23_keel_grp_23 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8551F, -0.3000F, -0.7824F, 5.7101F, 2.0000F, 1.5649F), PartPose.offsetAndRotation(48.7101F, -0.4115F, 0.0000F, 0.0000F, 0.0000F, -0.1739F));
        PartDefinition rootPart_0_hull_0_keel_24_keel_grp_24 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8238F, -0.3000F, -0.6000F, 5.6476F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(53.3491F, -0.9595F, 0.0000F, 0.0000F, 0.0000F, -0.0605F));
        PartDefinition rootPart_0_hull_0_keel_25_keel_grp_25 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8195F, -0.3000F, -0.6000F, 5.6391F, 2.0000F, 1.2000F), PartPose.offset(57.9882F, -1.1000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8695F, -1.1500F, -0.4000F, 5.7391F, 1.5500F, 0.9500F), PartPose.offset(-57.9882F, -1.1000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -1.1000F, -0.9349F, 0.0000F, 0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9652F, -1.3500F, 0.0000F, 5.9304F, 1.6000F, 1.0924F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -1.1000F, 0.9349F, 0.0000F, -0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9652F, -1.3500F, -1.0924F, 5.9304F, 1.6000F, 1.0924F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8738F, -1.1500F, -1.5123F, 5.7476F, 1.5500F, 3.1745F), PartPose.offsetAndRotation(-53.3491F, -0.9595F, 0.0000F, 0.0000F, 0.0000F, 0.0605F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -0.9595F, -2.5606F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9506F, -1.3500F, 0.0000F, 5.9013F, 1.6000F, 1.9053F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -0.9595F, 2.5606F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9506F, -1.3500F, -1.9053F, 5.9013F, 1.6000F, 1.9053F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9051F, -1.1500F, -3.0939F, 5.8101F, 1.5500F, 6.3378F), PartPose.offsetAndRotation(-48.7101F, -0.4115F, 0.0000F, 0.0000F, 0.0000F, 0.1739F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -0.4115F, -4.0968F, 0.0000F, 0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9364F, -1.3500F, 0.0000F, 5.8727F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1657F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -0.4115F, 4.0968F, 0.0000F, -0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9364F, -1.3500F, -2.5500F, 5.8727F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1657F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8978F, -1.1500F, -4.5847F, 5.7956F, 1.5500F, 9.3194F), PartPose.offsetAndRotation(-44.0710F, 0.3593F, 0.0000F, 0.0000F, 0.0000F, 0.1553F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, 0.3593F, -5.5407F, 0.0000F, 0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9224F, -1.3500F, 0.0000F, 5.8448F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1488F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, 0.3593F, 5.5407F, 0.0000F, -0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9224F, -1.3500F, -2.5500F, 5.8448F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1488F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8914F, -1.1500F, -5.9816F, 5.7829F, 1.5500F, 12.1132F), PartPose.offsetAndRotation(-39.4320F, 1.0421F, 0.0000F, 0.0000F, 0.0000F, 0.1369F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, 1.0421F, -6.8888F, 0.0000F, 0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9088F, -1.3500F, 0.0000F, 5.8176F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1319F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, 1.0421F, 6.8888F, 0.0000F, -0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9088F, -1.3500F, -2.5500F, 5.8176F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1319F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8860F, -1.1500F, -7.2810F, 5.7720F, 1.5500F, 7.4310F)
            .texOffs(64, 0).addBox(-2.8860F, -1.1500F, 0.0000F, 5.7720F, 1.5500F, 7.4310F), PartPose.offsetAndRotation(-34.7929F, 1.6386F, 0.0000F, 0.0000F, 0.0000F, 0.1188F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, 1.6386F, -8.1375F, 0.0000F, 0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8956F, -1.3500F, 0.0000F, 5.7912F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1150F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, 1.6386F, 8.1375F, 0.0000F, -0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8956F, -1.3500F, -2.5500F, 5.7912F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1150F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8814F, -1.1500F, -8.4789F, 5.7628F, 1.5500F, 8.6289F)
            .texOffs(64, 0).addBox(-2.8814F, -1.1500F, 0.0000F, 5.7628F, 1.5500F, 8.6289F), PartPose.offsetAndRotation(-30.1538F, 2.1501F, 0.0000F, 0.0000F, 0.0000F, 0.1009F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, 2.1501F, -9.2821F, 0.0000F, 0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8829F, -1.3500F, 0.0000F, 5.7657F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, 2.1501F, 9.2821F, 0.0000F, -0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8829F, -1.3500F, -2.5500F, 5.7657F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8776F, -1.1500F, -9.5703F, 5.7552F, 1.5500F, 9.7203F)
            .texOffs(64, 0).addBox(-2.8776F, -1.1500F, 0.0000F, 5.7552F, 1.5500F, 9.7203F), PartPose.offsetAndRotation(-25.5148F, 2.5787F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, 2.5787F, -10.3173F, 0.0000F, 0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8706F, -1.3500F, 0.0000F, 5.7412F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0816F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, 2.5787F, 10.3173F, 0.0000F, -0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8706F, -1.3500F, -2.5500F, 5.7412F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0816F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8746F, -1.1500F, -10.5493F, 5.7492F, 1.5500F, 10.6993F)
            .texOffs(64, 0).addBox(-2.8746F, -1.1500F, 0.0000F, 5.7492F, 1.5500F, 10.6993F), PartPose.offsetAndRotation(-20.8757F, 2.9263F, 0.0000F, 0.0000F, 0.0000F, 0.0662F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, 2.9263F, -11.2364F, 0.0000F, 0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8590F, -1.3500F, 0.0000F, 5.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0651F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, 2.9263F, 11.2364F, 0.0000F, -0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8590F, -1.3500F, -2.5500F, 5.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0651F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8724F, -1.1500F, -11.4085F, 5.7448F, 1.5500F, 11.5585F)
            .texOffs(64, 0).addBox(-2.8724F, -1.1500F, 0.0000F, 5.7448F, 1.5500F, 11.5585F), PartPose.offsetAndRotation(-16.2367F, 3.1955F, 0.0000F, 0.0000F, 0.0000F, 0.0497F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, 3.1955F, -12.0307F, 0.0000F, 0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8480F, -1.3500F, 0.0000F, 5.6961F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0491F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, 3.1955F, 12.0307F, 0.0000F, -0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8480F, -1.3500F, -2.5500F, 5.6961F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0491F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, -12.1379F, 5.7417F, 1.5500F, 8.2419F)
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, -4.0460F, 5.7417F, 1.5500F, 8.2419F)
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, 4.0460F, 5.7417F, 1.5500F, 8.2419F), PartPose.offsetAndRotation(-11.5976F, 3.3891F, 0.0000F, 0.0000F, 0.0000F, 0.0338F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, 3.3891F, -12.6883F, 0.0000F, 0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8379F, -1.3500F, 0.0000F, 5.6759F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, 3.3891F, 12.6883F, 0.0000F, -0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8379F, -1.3500F, -2.5500F, 5.6759F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, -12.7236F, 5.7399F, 1.5500F, 8.6324F)
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, -4.2412F, 5.7399F, 1.5500F, 8.6324F)
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, 4.2412F, 5.7399F, 1.5500F, 8.6324F), PartPose.offsetAndRotation(-6.9586F, 3.5110F, 0.0000F, 0.0000F, 0.0000F, 0.0188F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, 3.5110F, -13.1906F, 0.0000F, 0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8290F, -1.3500F, 0.0000F, 5.6579F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0187F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, 3.5110F, 13.1906F, 0.0000F, -0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8290F, -1.3500F, -2.5500F, 5.6579F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0187F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, -13.1427F, 5.7391F, 1.5500F, 8.9118F)
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, -4.3809F, 5.7391F, 1.5500F, 8.9118F)
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, 4.3809F, 5.7391F, 1.5500F, 8.9118F), PartPose.offsetAndRotation(-2.3195F, 3.5673F, 0.0000F, 0.0000F, 0.0000F, 0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, 3.5673F, -13.4982F, 0.0000F, 0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8216F, -1.3500F, 0.0000F, 5.6432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, 3.5673F, 13.4982F, 0.0000F, -0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8216F, -1.3500F, -2.5500F, 5.6432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, -13.1427F, 5.7391F, 1.5500F, 8.9118F)
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, -4.3809F, 5.7391F, 1.5500F, 8.9118F)
            .texOffs(64, 0).addBox(-2.8696F, -1.1500F, 4.3809F, 5.7391F, 1.5500F, 8.9118F), PartPose.offsetAndRotation(2.3195F, 3.5673F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, 3.5673F, -13.4982F, 0.0000F, -0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8216F, -1.3500F, 0.0000F, 5.6432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, 3.5673F, 13.4982F, 0.0000F, 0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8216F, -1.3500F, -2.5500F, 5.6432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, -12.7236F, 5.7399F, 1.5500F, 8.6324F)
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, -4.2412F, 5.7399F, 1.5500F, 8.6324F)
            .texOffs(64, 0).addBox(-2.8699F, -1.1500F, 4.2412F, 5.7399F, 1.5500F, 8.6324F), PartPose.offsetAndRotation(6.9586F, 3.5110F, 0.0000F, 0.0000F, 0.0000F, -0.0188F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, 3.5110F, -13.1906F, 0.0000F, -0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8290F, -1.3500F, 0.0000F, 5.6579F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0187F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, 3.5110F, 13.1906F, 0.0000F, 0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8290F, -1.3500F, -2.5500F, 5.6579F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0187F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, -12.1379F, 5.7417F, 1.5500F, 8.2419F)
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, -4.0460F, 5.7417F, 1.5500F, 8.2419F)
            .texOffs(64, 0).addBox(-2.8708F, -1.1500F, 4.0460F, 5.7417F, 1.5500F, 8.2419F), PartPose.offsetAndRotation(11.5976F, 3.3891F, 0.0000F, 0.0000F, 0.0000F, -0.0338F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, 3.3891F, -12.6883F, 0.0000F, -0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8379F, -1.3500F, 0.0000F, 5.6759F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, 3.3891F, 12.6883F, 0.0000F, 0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8379F, -1.3500F, -2.5500F, 5.6759F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8724F, -1.1500F, -11.4085F, 5.7448F, 1.5500F, 11.5585F)
            .texOffs(64, 0).addBox(-2.8724F, -1.1500F, 0.0000F, 5.7448F, 1.5500F, 11.5585F), PartPose.offsetAndRotation(16.2367F, 3.1955F, 0.0000F, 0.0000F, 0.0000F, -0.0497F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, 3.1955F, -12.0307F, 0.0000F, -0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8480F, -1.3500F, 0.0000F, 5.6961F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0491F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, 3.1955F, 12.0307F, 0.0000F, 0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8480F, -1.3500F, -2.5500F, 5.6961F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0491F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8746F, -1.1500F, -10.5493F, 5.7492F, 1.5500F, 10.6993F)
            .texOffs(64, 0).addBox(-2.8746F, -1.1500F, 0.0000F, 5.7492F, 1.5500F, 10.6993F), PartPose.offsetAndRotation(20.8757F, 2.9263F, 0.0000F, 0.0000F, 0.0000F, -0.0662F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, 2.9263F, -11.2364F, 0.0000F, -0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8590F, -1.3500F, 0.0000F, 5.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0651F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, 2.9263F, 11.2364F, 0.0000F, 0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8590F, -1.3500F, -2.5500F, 5.7179F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0651F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8776F, -1.1500F, -9.5703F, 5.7552F, 1.5500F, 9.7203F)
            .texOffs(64, 0).addBox(-2.8776F, -1.1500F, 0.0000F, 5.7552F, 1.5500F, 9.7203F), PartPose.offsetAndRotation(25.5148F, 2.5787F, 0.0000F, 0.0000F, 0.0000F, -0.0833F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, 2.5787F, -10.3173F, 0.0000F, -0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8706F, -1.3500F, 0.0000F, 5.7412F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0816F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, 2.5787F, 10.3173F, 0.0000F, 0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8706F, -1.3500F, -2.5500F, 5.7412F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0816F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8814F, -1.1500F, -8.4789F, 5.7628F, 1.5500F, 8.6289F)
            .texOffs(64, 0).addBox(-2.8814F, -1.1500F, 0.0000F, 5.7628F, 1.5500F, 8.6289F), PartPose.offsetAndRotation(30.1538F, 2.1501F, 0.0000F, 0.0000F, 0.0000F, -0.1009F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, 2.1501F, -9.2821F, 0.0000F, -0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8829F, -1.3500F, 0.0000F, 5.7657F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, 2.1501F, 9.2821F, 0.0000F, 0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8829F, -1.3500F, -2.5500F, 5.7657F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8860F, -1.1500F, -7.2810F, 5.7720F, 1.5500F, 7.4310F)
            .texOffs(64, 0).addBox(-2.8860F, -1.1500F, 0.0000F, 5.7720F, 1.5500F, 7.4310F), PartPose.offsetAndRotation(34.7929F, 1.6386F, 0.0000F, 0.0000F, 0.0000F, -0.1188F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, 1.6386F, -8.1375F, 0.0000F, -0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8956F, -1.3500F, 0.0000F, 5.7912F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1150F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, 1.6386F, 8.1375F, 0.0000F, 0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8956F, -1.3500F, -2.5500F, 5.7912F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1150F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8914F, -1.1500F, -5.9816F, 5.7829F, 1.5500F, 12.1132F), PartPose.offsetAndRotation(39.4320F, 1.0421F, 0.0000F, 0.0000F, 0.0000F, -0.1369F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, 1.0421F, -6.8888F, 0.0000F, -0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9088F, -1.3500F, 0.0000F, 5.8176F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1319F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, 1.0421F, 6.8888F, 0.0000F, 0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9088F, -1.3500F, -2.5500F, 5.8176F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1319F));
        PartDefinition rootPart_0_hull_1_bottom_66_bottom_grp_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8978F, -1.1500F, -4.5847F, 5.7956F, 1.5500F, 9.3194F), PartPose.offsetAndRotation(44.0710F, 0.3593F, 0.0000F, 0.0000F, 0.0000F, -0.1553F));
        PartDefinition rootPart_0_hull_1_bottom_67_chine_p_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_22", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, 0.3593F, -5.5407F, 0.0000F, -0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_67_chine_p_22_0_chine_pp_22 = rootPart_0_hull_1_bottom_67_chine_p_22.addOrReplaceChild("chine_pp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9224F, -1.3500F, 0.0000F, 5.8448F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1488F));
        PartDefinition rootPart_0_hull_1_bottom_68_chine_s_22 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_22", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, 0.3593F, 5.5407F, 0.0000F, 0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_68_chine_s_22_0_chine_sp_22 = rootPart_0_hull_1_bottom_68_chine_s_22.addOrReplaceChild("chine_sp_22", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9224F, -1.3500F, -2.5500F, 5.8448F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1488F));
        PartDefinition rootPart_0_hull_1_bottom_69_bottom_grp_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9051F, -1.1500F, -3.0939F, 5.8101F, 1.5500F, 6.3378F), PartPose.offsetAndRotation(48.7101F, -0.4115F, 0.0000F, 0.0000F, 0.0000F, -0.1739F));
        PartDefinition rootPart_0_hull_1_bottom_70_chine_p_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_23", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -0.4115F, -4.0968F, 0.0000F, -0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_70_chine_p_23_0_chine_pp_23 = rootPart_0_hull_1_bottom_70_chine_p_23.addOrReplaceChild("chine_pp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9364F, -1.3500F, 0.0000F, 5.8727F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1657F));
        PartDefinition rootPart_0_hull_1_bottom_71_chine_s_23 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_23", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -0.4115F, 4.0968F, 0.0000F, 0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_71_chine_s_23_0_chine_sp_23 = rootPart_0_hull_1_bottom_71_chine_s_23.addOrReplaceChild("chine_sp_23", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9364F, -1.3500F, -2.5500F, 5.8727F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1657F));
        PartDefinition rootPart_0_hull_1_bottom_72_bottom_grp_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8738F, -1.1500F, -1.5123F, 5.7476F, 1.5500F, 3.1745F), PartPose.offsetAndRotation(53.3491F, -0.9595F, 0.0000F, 0.0000F, 0.0000F, -0.0605F));
        PartDefinition rootPart_0_hull_1_bottom_73_chine_p_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_24", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -0.9595F, -2.5606F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_73_chine_p_24_0_chine_pp_24 = rootPart_0_hull_1_bottom_73_chine_p_24.addOrReplaceChild("chine_pp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9506F, -1.3500F, 0.0000F, 5.9013F, 1.6000F, 1.9053F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_74_chine_s_24 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_24", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -0.9595F, 2.5606F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_74_chine_s_24_0_chine_sp_24 = rootPart_0_hull_1_bottom_74_chine_s_24.addOrReplaceChild("chine_sp_24", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9506F, -1.3500F, -1.9053F, 5.9013F, 1.6000F, 1.9053F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0573F));
        PartDefinition rootPart_0_hull_1_bottom_75_bottom_grp_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8695F, -1.1500F, -0.4000F, 5.7391F, 1.5500F, 0.9500F), PartPose.offset(57.9882F, -1.1000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_76_chine_p_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_25", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -1.1000F, -0.9349F, 0.0000F, -0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_76_chine_p_25_0_chine_pp_25 = rootPart_0_hull_1_bottom_76_chine_p_25.addOrReplaceChild("chine_pp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9652F, -1.3500F, 0.0000F, 5.9304F, 1.6000F, 1.0924F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_77_chine_s_25 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_25", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -1.1000F, 0.9349F, 0.0000F, 0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_77_chine_s_25_0_chine_sp_25 = rootPart_0_hull_1_bottom_77_chine_s_25.addOrReplaceChild("chine_sp_25", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9652F, -1.3500F, -1.0924F, 5.9304F, 1.6000F, 1.0924F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-37.1305F, -8.5377F, -10.1618F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-19.4403F, -4.6657F, -14.2313F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-1.7500F, -3.3750F, -16.0862F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(15.9403F, -4.4936F, -14.2313F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(33.6305F, -7.8493F, -10.1618F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -15.7879F, -1.4560F, 0.0000F, 0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7453F, -3.0276F, 0.0000F, 5.8406F, 6.0552F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3548F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -10.1828F, -1.3204F, 0.0000F, 0.3616F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7299F, -3.2026F, 0.0000F, 5.8099F, 6.4052F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2201F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -4.2276F, -1.1849F, 0.0000F, 0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7152F, -3.2026F, 0.0000F, 5.7804F, 6.4052F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0749F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -13.9894F, -3.2437F, 0.0000F, 0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0766F, -2.6960F, 0.0000F, 6.1531F, 5.3919F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3393F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -9.0474F, -3.0272F, 0.0000F, 0.3434F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0633F, -2.8710F, 0.0000F, 6.1267F, 5.7419F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2315F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -3.7555F, -2.8106F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0506F, -2.8710F, 0.0000F, 6.1013F, 5.7419F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1167F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -12.2708F, -4.9260F, 0.0000F, 0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0584F, -2.4619F, 0.0000F, 6.1167F, 4.9237F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3309F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -7.7971F, -4.6364F, 0.0000F, 0.3244F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0471F, -2.6369F, 0.0000F, 6.0943F, 5.2737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2671F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -2.9734F, -4.3468F, 0.0000F, 0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0364F, -2.6369F, 0.0000F, 6.0727F, 5.2737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2004F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -10.6631F, -6.5001F, 0.0000F, 0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0408F, -2.2945F, 0.0000F, 6.0815F, 4.5889F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3031F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -6.5241F, -6.1454F, 0.0000F, 0.3045F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0314F, -2.4695F, 0.0000F, 6.0628F, 4.9389F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2432F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -2.0352F, -5.7907F, 0.0000F, 0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0224F, -2.4695F, 0.0000F, 6.0448F, 4.9389F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1810F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -9.2179F, -7.9630F, 0.0000F, 0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0238F, -2.1420F, 0.0000F, 6.0476F, 4.2840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2743F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -5.3839F, -7.5509F, 0.0000F, 0.2838F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0162F, -2.3170F, 0.0000F, 6.0323F, 4.6340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2187F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -1.1999F, -7.1388F, 0.0000F, 0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0088F, -2.3170F, 0.0000F, 6.0176F, 4.6340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1614F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -7.9351F, -9.3114F, 0.0000F, 0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.0047F, 0.0000F, 6.0151F, 4.0095F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2446F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -4.3756F, -8.8494F, 0.0000F, 0.2620F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0015F, -2.1797F, 0.0000F, 6.0029F, 4.3595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1938F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -0.4662F, -8.3875F, 0.0000F, 0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9956F, -2.1797F, 0.0000F, 5.9912F, 4.3595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1416F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -6.8143F, -10.5409F, 0.0000F, 0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9920F, -1.8829F, 0.0000F, 5.9841F, 3.7658F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2140F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -3.4985F, -10.0365F, 0.0000F, 0.2390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9874F, -2.0579F, 0.0000F, 5.9747F, 4.1158F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, 0.1673F, -9.5321F, 0.0000F, 0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9829F, -2.0579F, 0.0000F, 5.9657F, 4.1158F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1219F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -5.8553F, -11.6467F, 0.0000F, 0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9774F, -1.7768F, 0.0000F, 5.9548F, 3.5536F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1826F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -2.7517F, -11.1070F, 0.0000F, 0.2145F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9739F, -1.9518F, 0.0000F, 5.9479F, 3.9036F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1427F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, 0.7019F, -10.5673F, 0.0000F, 0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9706F, -1.9518F, 0.0000F, 5.9412F, 3.9036F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1021F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -5.0577F, -12.6226F, 0.0000F, 0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9636F, -1.6868F, 0.0000F, 5.9273F, 3.3736F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1505F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -2.1341F, -12.0545F, 0.0000F, 0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9613F, -1.8618F, 0.0000F, 5.9226F, 3.7236F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1166F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, 1.1395F, -11.4864F, 0.0000F, 0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9590F, -1.8618F, 0.0000F, 5.9179F, 3.7236F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0824F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -4.4211F, -13.4603F, 0.0000F, 0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9510F, -1.6133F, 0.0000F, 5.9019F, 3.2266F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1177F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -1.6445F, -12.8705F, 0.0000F, 0.1598F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9495F, -1.7883F, 0.0000F, 5.8990F, 3.5766F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0904F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, 1.4821F, -12.2807F, 0.0000F, 0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9480F, -1.7883F, 0.0000F, 5.8961F, 3.5766F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0629F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -3.9451F, -14.1487F, 0.0000F, 0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9395F, -1.5568F, 0.0000F, 5.8790F, 3.1137F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0844F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -1.2814F, -13.5435F, 0.0000F, 0.1282F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9387F, -1.7318F, 0.0000F, 5.8774F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0641F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, 1.7322F, -12.9383F, 0.0000F, 0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9379F, -1.7318F, 0.0000F, 5.8759F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0437F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -3.6289F, -14.6702F, 0.0000F, 0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9296F, -1.5180F, 0.0000F, 5.8592F, 3.0360F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -1.0429F, -14.0554F, 0.0000F, 0.0915F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9293F, -1.6930F, 0.0000F, 5.8586F, 3.3860F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0379F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, 1.8930F, -13.4406F, 0.0000F, 0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9290F, -1.6930F, 0.0000F, 5.8579F, 3.3860F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0251F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -3.4716F, -14.9863F, 0.0000F, 0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9217F, -1.4978F, 0.0000F, 5.8434F, 2.9956F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0168F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -0.9260F, -14.3672F, 0.0000F, 0.0426F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9216F, -1.6728F, 0.0000F, 5.8433F, 3.3456F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0123F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, 1.9695F, -13.7482F, 0.0000F, 0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9216F, -1.6728F, 0.0000F, 5.8432F, 3.3456F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0077F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -3.4667F, -14.9863F, 0.0000F, -0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9217F, -1.4968F, 0.0000F, 5.8434F, 2.9936F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0147F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -0.9231F, -14.3672F, 0.0000F, -0.0426F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9216F, -1.6718F, 0.0000F, 5.8433F, 3.3436F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0110F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, 1.9705F, -13.7482F, 0.0000F, -0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9216F, -1.6718F, 0.0000F, 5.8432F, 3.3436F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0073F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -3.6043F, -14.6702F, 0.0000F, -0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9296F, -1.5131F, 0.0000F, 5.8592F, 3.0261F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0444F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -1.0281F, -14.0554F, 0.0000F, -0.0915F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9293F, -1.6881F, 0.0000F, 5.8586F, 3.3761F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0341F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, 1.8980F, -13.4406F, 0.0000F, -0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9290F, -1.6881F, 0.0000F, 5.8579F, 3.3761F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -3.8810F, -14.1487F, 0.0000F, -0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9395F, -1.5440F, 0.0000F, 5.8790F, 3.0880F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0739F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -1.2430F, -13.5435F, 0.0000F, -0.1282F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9387F, -1.7190F, 0.0000F, 5.8774F, 3.4380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0578F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, 1.7451F, -12.9383F, 0.0000F, -0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9379F, -1.7190F, 0.0000F, 5.8759F, 3.4380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0416F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -4.2979F, -13.4603F, 0.0000F, -0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9510F, -1.5887F, 0.0000F, 5.9019F, 3.1773F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1032F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -1.5705F, -12.8705F, 0.0000F, -0.1598F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9495F, -1.7637F, 0.0000F, 5.8990F, 3.5273F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0816F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, 1.5068F, -12.2807F, 0.0000F, -0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9480F, -1.7637F, 0.0000F, 5.8961F, 3.5273F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0599F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -4.8555F, -12.6226F, 0.0000F, -0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9636F, -1.6464F, 0.0000F, 5.9273F, 3.2928F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1321F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -2.0128F, -12.0545F, 0.0000F, -0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9613F, -1.8214F, 0.0000F, 5.9226F, 3.6428F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1055F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, 1.1800F, -11.4864F, 0.0000F, -0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9590F, -1.8214F, 0.0000F, 5.9179F, 3.6428F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0786F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -5.5545F, -11.6467F, 0.0000F, -0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9774F, -1.7166F, 0.0000F, 5.9548F, 3.4333F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1605F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -2.5712F, -11.1070F, 0.0000F, -0.2145F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9739F, -1.8916F, 0.0000F, 5.9479F, 3.7833F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1292F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, 0.7621F, -10.5673F, 0.0000F, -0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9706F, -1.8916F, 0.0000F, 5.9412F, 3.7833F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0975F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -6.3952F, -10.5409F, 0.0000F, -0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9920F, -1.7991F, 0.0000F, 5.9841F, 3.5981F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1883F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -3.2470F, -10.0365F, 0.0000F, -0.2390F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9874F, -1.9741F, 0.0000F, 5.9747F, 3.9481F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1527F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, 0.2511F, -9.5321F, 0.0000F, -0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9829F, -1.9741F, 0.0000F, 5.9657F, 3.9481F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1166F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -7.3779F, -9.3114F, 0.0000F, -0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_60_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -1.8933F, 0.0000F, 6.0151F, 3.7866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2155F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -4.0413F, -8.8494F, 0.0000F, -0.2620F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_61_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0015F, -2.0683F, 0.0000F, 6.0029F, 4.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1759F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -0.3547F, -8.3875F, 0.0000F, -0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2_0_port_p_20_2 = rootPart_0_hull_2_port_side_62_port_y_20_2.addOrReplaceChild("port_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9956F, -2.0683F, 0.0000F, 5.9912F, 4.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1356F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -8.5029F, -7.9630F, 0.0000F, -0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_63_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0238F, -1.9990F, 0.0000F, 6.0476F, 3.9980F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2419F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -4.9549F, -7.5509F, 0.0000F, -0.2838F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_64_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0162F, -2.1740F, 0.0000F, 6.0323F, 4.3480F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1988F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -1.0569F, -7.1388F, 0.0000F, -0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2_0_port_p_21_2 = rootPart_0_hull_2_port_side_65_port_y_21_2.addOrReplaceChild("port_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0088F, -2.1740F, 0.0000F, 6.0176F, 4.3480F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1546F));
        PartDefinition rootPart_0_hull_2_port_side_66_port_y_22_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_0", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -9.7706F, -6.5001F, 0.0000F, -0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_66_port_y_22_0_0_port_p_22_0 = rootPart_0_hull_2_port_side_66_port_y_22_0.addOrReplaceChild("port_p_22_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0408F, -2.1160F, 0.0000F, 6.0815F, 4.2319F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2677F));
        PartDefinition rootPart_0_hull_2_port_side_67_port_y_22_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_1", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -5.9886F, -6.1454F, 0.0000F, -0.3045F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_67_port_y_22_1_0_port_p_22_1 = rootPart_0_hull_2_port_side_67_port_y_22_1.addOrReplaceChild("port_p_22_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0314F, -2.2910F, 0.0000F, 6.0628F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2213F));
        PartDefinition rootPart_0_hull_2_port_side_68_port_y_22_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_22_2", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -1.8567F, -5.7907F, 0.0000F, -0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_68_port_y_22_2_0_port_p_22_2 = rootPart_0_hull_2_port_side_68_port_y_22_2.addOrReplaceChild("port_p_22_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0224F, -2.2910F, 0.0000F, 6.0448F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1735F));
        PartDefinition rootPart_0_hull_2_port_side_69_port_y_23_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -11.1811F, -4.9260F, 0.0000F, -0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_69_port_y_23_0_0_port_p_23_0 = rootPart_0_hull_2_port_side_69_port_y_23_0.addOrReplaceChild("port_p_23_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0584F, -2.2439F, 0.0000F, 6.1167F, 4.4878F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2928F));
        PartDefinition rootPart_0_hull_2_port_side_70_port_y_23_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -7.1432F, -4.6364F, 0.0000F, -0.3244F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_70_port_y_23_1_0_port_p_23_1 = rootPart_0_hull_2_port_side_70_port_y_23_1.addOrReplaceChild("port_p_23_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0471F, -2.4189F, 0.0000F, 6.0943F, 4.8378F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2434F));
        PartDefinition rootPart_0_hull_2_port_side_71_port_y_23_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_23_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -2.7554F, -4.3468F, 0.0000F, -0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_71_port_y_23_2_0_port_p_23_2 = rootPart_0_hull_2_port_side_71_port_y_23_2.addOrReplaceChild("port_p_23_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0364F, -2.4189F, 0.0000F, 6.0727F, 4.8378F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1922F));
        PartDefinition rootPart_0_hull_2_port_side_72_port_y_24_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_0", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -12.6827F, -3.2437F, 0.0000F, -0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_72_port_y_24_0_0_port_p_24_0 = rootPart_0_hull_2_port_side_72_port_y_24_0.addOrReplaceChild("port_p_24_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0766F, -2.4346F, 0.0000F, 6.1531F, 4.8693F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2980F));
        PartDefinition rootPart_0_hull_2_port_side_73_port_y_24_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_1", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -8.2634F, -3.0272F, 0.0000F, -0.3434F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_73_port_y_24_1_0_port_p_24_1 = rootPart_0_hull_2_port_side_73_port_y_24_1.addOrReplaceChild("port_p_24_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0633F, -2.6096F, 0.0000F, 6.1267F, 5.2193F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2051F));
        PartDefinition rootPart_0_hull_2_port_side_74_port_y_24_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_24_2", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -3.4941F, -2.8106F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_74_port_y_24_2_0_port_p_24_2 = rootPart_0_hull_2_port_side_74_port_y_24_2.addOrReplaceChild("port_p_24_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0506F, -2.6096F, 0.0000F, 6.1013F, 5.2193F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1075F));
        PartDefinition rootPart_0_hull_2_port_side_75_port_y_25_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_0", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -14.2446F, -1.4560F, 0.0000F, -0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_75_port_y_25_0_0_port_p_25_0 = rootPart_0_hull_2_port_side_75_port_y_25_0.addOrReplaceChild("port_p_25_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0953F, -2.7189F, 0.0000F, 5.8406F, 5.4378F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3107F));
        PartDefinition rootPart_0_hull_2_port_side_76_port_y_25_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_1", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -9.2567F, -1.3204F, 0.0000F, -0.3616F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_76_port_y_25_1_0_port_p_25_1 = rootPart_0_hull_2_port_side_76_port_y_25_1.addOrReplaceChild("port_p_25_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0799F, -2.8939F, 0.0000F, 5.8099F, 5.7878F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1915F));
        PartDefinition rootPart_0_hull_2_port_side_77_port_y_25_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_25_2", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -3.9189F, -1.1849F, 0.0000F, -0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_77_port_y_25_2_0_port_p_25_2 = rootPart_0_hull_2_port_side_77_port_y_25_2.addOrReplaceChild("port_p_25_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0652F, -2.8939F, 0.0000F, 5.7804F, 5.7878F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0649F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-37.1305F, -8.5377F, 9.6118F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-19.4403F, -4.6657F, 13.6813F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(-1.7500F, -3.3750F, 15.5362F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(15.9403F, -4.4936F, 13.6813F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(33.6305F, -7.8493F, 9.6118F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -15.7879F, 1.4560F, 0.0000F, -0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7453F, -3.0276F, -1.3849F, 5.8406F, 6.0552F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3548F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -10.1828F, 1.3204F, 0.0000F, -0.3616F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7299F, -3.2026F, -1.3849F, 5.8099F, 6.4052F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2201F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -4.2276F, 1.1849F, 0.0000F, -0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.7152F, -3.2026F, -1.3849F, 5.7804F, 6.4052F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0749F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -13.9894F, 3.2437F, 0.0000F, -0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0766F, -2.6960F, -1.4500F, 6.1531F, 5.3919F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3393F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -9.0474F, 3.0272F, 0.0000F, -0.3434F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0633F, -2.8710F, -1.4500F, 6.1267F, 5.7419F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2315F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -3.7555F, 2.8106F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0506F, -2.8710F, -1.4500F, 6.1013F, 5.7419F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1167F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -12.2708F, 4.9260F, 0.0000F, -0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0584F, -2.4619F, -1.4500F, 6.1167F, 4.9237F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3309F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -7.7971F, 4.6364F, 0.0000F, -0.3244F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0471F, -2.6369F, -1.4500F, 6.0943F, 5.2737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2671F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -2.9734F, 4.3468F, 0.0000F, -0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0364F, -2.6369F, -1.4500F, 6.0727F, 5.2737F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2004F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -10.6631F, 6.5001F, 0.0000F, -0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0408F, -2.2945F, -1.4500F, 6.0815F, 4.5889F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3031F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -6.5241F, 6.1454F, 0.0000F, -0.3045F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0314F, -2.4695F, -1.4500F, 6.0628F, 4.9389F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2432F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -2.0352F, 5.7907F, 0.0000F, -0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0224F, -2.4695F, -1.4500F, 6.0448F, 4.9389F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1810F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -9.2179F, 7.9630F, 0.0000F, -0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0238F, -2.1420F, -1.4500F, 6.0476F, 4.2840F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2743F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -5.3839F, 7.5509F, 0.0000F, -0.2838F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0162F, -2.3170F, -1.4500F, 6.0323F, 4.6340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2187F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -1.1999F, 7.1388F, 0.0000F, -0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0088F, -2.3170F, -1.4500F, 6.0176F, 4.6340F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1614F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -7.9351F, 9.3114F, 0.0000F, -0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -2.0047F, -1.4500F, 6.0151F, 4.0095F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2446F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -4.3756F, 8.8494F, 0.0000F, -0.2620F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0015F, -2.1797F, -1.4500F, 6.0029F, 4.3595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1938F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -0.4662F, 8.3875F, 0.0000F, -0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9956F, -2.1797F, -1.4500F, 5.9912F, 4.3595F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1416F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -6.8143F, 10.5409F, 0.0000F, -0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9920F, -1.8829F, -1.4500F, 5.9841F, 3.7658F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2140F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -3.4985F, 10.0365F, 0.0000F, -0.2390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9874F, -2.0579F, -1.4500F, 5.9747F, 4.1158F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, 0.1673F, 9.5321F, 0.0000F, -0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9829F, -2.0579F, -1.4500F, 5.9657F, 4.1158F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1219F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -5.8553F, 11.6467F, 0.0000F, -0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9774F, -1.7768F, -1.4500F, 5.9548F, 3.5536F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1826F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -2.7517F, 11.1070F, 0.0000F, -0.2145F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9739F, -1.9518F, -1.4500F, 5.9479F, 3.9036F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1427F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, 0.7019F, 10.5673F, 0.0000F, -0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9706F, -1.9518F, -1.4500F, 5.9412F, 3.9036F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1021F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -5.0577F, 12.6226F, 0.0000F, -0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9636F, -1.6868F, -1.4500F, 5.9273F, 3.3736F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1505F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -2.1341F, 12.0545F, 0.0000F, -0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9613F, -1.8618F, -1.4500F, 5.9226F, 3.7236F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1166F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, 1.1395F, 11.4864F, 0.0000F, -0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9590F, -1.8618F, -1.4500F, 5.9179F, 3.7236F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0824F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -4.4211F, 13.4603F, 0.0000F, -0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9510F, -1.6133F, -1.4500F, 5.9019F, 3.2266F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1177F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -1.6445F, 12.8705F, 0.0000F, -0.1598F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9495F, -1.7883F, -1.4500F, 5.8990F, 3.5766F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0904F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, 1.4821F, 12.2807F, 0.0000F, -0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9480F, -1.7883F, -1.4500F, 5.8961F, 3.5766F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0629F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -3.9451F, 14.1487F, 0.0000F, -0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9395F, -1.5568F, -1.4500F, 5.8790F, 3.1137F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0844F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -1.2814F, 13.5435F, 0.0000F, -0.1282F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9387F, -1.7318F, -1.4500F, 5.8774F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0641F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, 1.7322F, 12.9383F, 0.0000F, -0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9379F, -1.7318F, -1.4500F, 5.8759F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0437F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -3.6289F, 14.6702F, 0.0000F, -0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9296F, -1.5180F, -1.4500F, 5.8592F, 3.0360F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -1.0429F, 14.0554F, 0.0000F, -0.0915F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9293F, -1.6930F, -1.4500F, 5.8586F, 3.3860F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0379F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, 1.8930F, 13.4406F, 0.0000F, -0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9290F, -1.6930F, -1.4500F, 5.8579F, 3.3860F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0251F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -3.4716F, 14.9863F, 0.0000F, -0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9217F, -1.4978F, -1.4500F, 5.8434F, 2.9956F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0168F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -0.9260F, 14.3672F, 0.0000F, -0.0426F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9216F, -1.6728F, -1.4500F, 5.8433F, 3.3456F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0123F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, 1.9695F, 13.7482F, 0.0000F, -0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9216F, -1.6728F, -1.4500F, 5.8432F, 3.3456F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0077F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -3.4667F, 14.9863F, 0.0000F, 0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9217F, -1.4968F, -1.4500F, 5.8434F, 2.9936F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0147F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -0.9231F, 14.3672F, 0.0000F, 0.0426F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9216F, -1.6718F, -1.4500F, 5.8433F, 3.3436F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0110F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, 1.9705F, 13.7482F, 0.0000F, 0.0422F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9216F, -1.6718F, -1.4500F, 5.8432F, 3.3436F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0073F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -3.6043F, 14.6702F, 0.0000F, 0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9296F, -1.5131F, -1.4500F, 5.8592F, 3.0261F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0444F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -1.0281F, 14.0554F, 0.0000F, 0.0915F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9293F, -1.6881F, -1.4500F, 5.8586F, 3.3761F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0341F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, 1.8980F, 13.4406F, 0.0000F, 0.0901F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9290F, -1.6881F, -1.4500F, 5.8579F, 3.3761F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -3.8810F, 14.1487F, 0.0000F, 0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9395F, -1.5440F, -1.4500F, 5.8790F, 3.0880F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0739F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -1.2430F, 13.5435F, 0.0000F, 0.1282F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9387F, -1.7190F, -1.4500F, 5.8774F, 3.4380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0578F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, 1.7451F, 12.9383F, 0.0000F, 0.1256F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9379F, -1.7190F, -1.4500F, 5.8759F, 3.4380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0416F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -4.2979F, 13.4603F, 0.0000F, 0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9510F, -1.5887F, -1.4500F, 5.9019F, 3.1773F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1032F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -1.5705F, 12.8705F, 0.0000F, 0.1598F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9495F, -1.7637F, -1.4500F, 5.8990F, 3.5273F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0816F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, 1.5068F, 12.2807F, 0.0000F, 0.1560F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9480F, -1.7637F, -1.4500F, 5.8961F, 3.5273F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0599F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -4.8555F, 12.6226F, 0.0000F, 0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9636F, -1.6464F, -1.4500F, 5.9273F, 3.2928F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1321F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -2.0128F, 12.0545F, 0.0000F, 0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9613F, -1.8214F, -1.4500F, 5.9226F, 3.6428F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1055F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, 1.1800F, 11.4864F, 0.0000F, 0.1831F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9590F, -1.8214F, -1.4500F, 5.9179F, 3.6428F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0786F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -5.5545F, 11.6467F, 0.0000F, 0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9774F, -1.7166F, -1.4500F, 5.9548F, 3.4333F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1605F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -2.5712F, 11.1070F, 0.0000F, 0.2145F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9739F, -1.8916F, -1.4500F, 5.9479F, 3.7833F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1292F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, 0.7621F, 10.5673F, 0.0000F, 0.2080F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9706F, -1.8916F, -1.4500F, 5.9412F, 3.7833F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0975F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -6.3952F, 10.5409F, 0.0000F, 0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9920F, -1.7991F, -1.4500F, 5.9841F, 3.5981F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1883F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -3.2470F, 10.0365F, 0.0000F, 0.2390F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9874F, -1.9741F, -1.4500F, 5.9747F, 3.9481F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1527F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, 0.2511F, 9.5321F, 0.0000F, 0.2311F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9829F, -1.9741F, -1.4500F, 5.9657F, 3.9481F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1166F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -7.3779F, 9.3114F, 0.0000F, 0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_60_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0075F, -1.8933F, -1.4500F, 6.0151F, 3.7866F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2155F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -4.0413F, 8.8494F, 0.0000F, 0.2620F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_61_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0015F, -2.0683F, -1.4500F, 6.0029F, 4.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1759F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -0.3547F, 8.3875F, 0.0000F, 0.2527F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2_0_stbd_p_20_2 = rootPart_0_hull_3_starboard_side_62_stbd_y_20_2.addOrReplaceChild("stbd_p_20_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.9956F, -2.0683F, -1.4500F, 5.9912F, 4.1366F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1356F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -8.5029F, 7.9630F, 0.0000F, 0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_63_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0238F, -1.9990F, -1.4500F, 6.0476F, 3.9980F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2419F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -4.9549F, 7.5509F, 0.0000F, 0.2838F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_64_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0162F, -2.1740F, -1.4500F, 6.0323F, 4.3480F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1988F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -1.0569F, 7.1388F, 0.0000F, 0.2731F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2_0_stbd_p_21_2 = rootPart_0_hull_3_starboard_side_65_stbd_y_21_2.addOrReplaceChild("stbd_p_21_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0088F, -2.1740F, -1.4500F, 6.0176F, 4.3480F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1546F));
        PartDefinition rootPart_0_hull_3_starboard_side_66_stbd_y_22_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_0", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -9.7706F, 6.5001F, 0.0000F, 0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_66_stbd_y_22_0_0_stbd_p_22_0 = rootPart_0_hull_3_starboard_side_66_stbd_y_22_0.addOrReplaceChild("stbd_p_22_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0408F, -2.1160F, -1.4500F, 6.0815F, 4.2319F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2677F));
        PartDefinition rootPart_0_hull_3_starboard_side_67_stbd_y_22_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_1", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -5.9886F, 6.1454F, 0.0000F, 0.3045F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_67_stbd_y_22_1_0_stbd_p_22_1 = rootPart_0_hull_3_starboard_side_67_stbd_y_22_1.addOrReplaceChild("stbd_p_22_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0314F, -2.2910F, -1.4500F, 6.0628F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2213F));
        PartDefinition rootPart_0_hull_3_starboard_side_68_stbd_y_22_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_22_2", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -1.8567F, 5.7907F, 0.0000F, 0.2925F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_68_stbd_y_22_2_0_stbd_p_22_2 = rootPart_0_hull_3_starboard_side_68_stbd_y_22_2.addOrReplaceChild("stbd_p_22_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0224F, -2.2910F, -1.4500F, 6.0448F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1735F));
        PartDefinition rootPart_0_hull_3_starboard_side_69_stbd_y_23_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -11.1811F, 4.9260F, 0.0000F, 0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_69_stbd_y_23_0_0_stbd_p_23_0 = rootPart_0_hull_3_starboard_side_69_stbd_y_23_0.addOrReplaceChild("stbd_p_23_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0584F, -2.2439F, -1.4500F, 6.1167F, 4.4878F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2928F));
        PartDefinition rootPart_0_hull_3_starboard_side_70_stbd_y_23_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -7.1432F, 4.6364F, 0.0000F, 0.3244F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_70_stbd_y_23_1_0_stbd_p_23_1 = rootPart_0_hull_3_starboard_side_70_stbd_y_23_1.addOrReplaceChild("stbd_p_23_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0471F, -2.4189F, -1.4500F, 6.0943F, 4.8378F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2434F));
        PartDefinition rootPart_0_hull_3_starboard_side_71_stbd_y_23_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_23_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -2.7554F, 4.3468F, 0.0000F, 0.3109F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_71_stbd_y_23_2_0_stbd_p_23_2 = rootPart_0_hull_3_starboard_side_71_stbd_y_23_2.addOrReplaceChild("stbd_p_23_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0364F, -2.4189F, -1.4500F, 6.0727F, 4.8378F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1922F));
        PartDefinition rootPart_0_hull_3_starboard_side_72_stbd_y_24_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_0", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -12.6827F, 3.2437F, 0.0000F, 0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_72_stbd_y_24_0_0_stbd_p_24_0 = rootPart_0_hull_3_starboard_side_72_stbd_y_24_0.addOrReplaceChild("stbd_p_24_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0766F, -2.4346F, -1.4500F, 6.1531F, 4.8693F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2980F));
        PartDefinition rootPart_0_hull_3_starboard_side_73_stbd_y_24_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_1", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -8.2634F, 3.0272F, 0.0000F, 0.3434F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_73_stbd_y_24_1_0_stbd_p_24_1 = rootPart_0_hull_3_starboard_side_73_stbd_y_24_1.addOrReplaceChild("stbd_p_24_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0633F, -2.6096F, -1.4500F, 6.1267F, 5.2193F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2051F));
        PartDefinition rootPart_0_hull_3_starboard_side_74_stbd_y_24_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_24_2", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -3.4941F, 2.8106F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_74_stbd_y_24_2_0_stbd_p_24_2 = rootPart_0_hull_3_starboard_side_74_stbd_y_24_2.addOrReplaceChild("stbd_p_24_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0506F, -2.6096F, -1.4500F, 6.1013F, 5.2193F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1075F));
        PartDefinition rootPart_0_hull_3_starboard_side_75_stbd_y_25_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_0", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -14.2446F, 1.4560F, 0.0000F, 0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_75_stbd_y_25_0_0_stbd_p_25_0 = rootPart_0_hull_3_starboard_side_75_stbd_y_25_0.addOrReplaceChild("stbd_p_25_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0953F, -2.7189F, -1.3849F, 5.8406F, 5.4378F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3107F));
        PartDefinition rootPart_0_hull_3_starboard_side_76_stbd_y_25_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_1", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -9.2567F, 1.3204F, 0.0000F, 0.3616F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_76_stbd_y_25_1_0_stbd_p_25_1 = rootPart_0_hull_3_starboard_side_76_stbd_y_25_1.addOrReplaceChild("stbd_p_25_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0799F, -2.8939F, -1.3849F, 5.8099F, 5.7878F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1915F));
        PartDefinition rootPart_0_hull_3_starboard_side_77_stbd_y_25_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_25_2", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -3.9189F, 1.1849F, 0.0000F, 0.3455F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_77_stbd_y_25_2_0_stbd_p_25_2 = rootPart_0_hull_3_starboard_side_77_stbd_y_25_2.addOrReplaceChild("stbd_p_25_2", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.0652F, -2.8939F, -1.3849F, 5.7804F, 5.7878F, 1.3849F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0649F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-61.7077F, -20.6250F, -1.3500F, 2.8000F, 20.5250F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_post = rootPart_0_hull_4_bow.addOrReplaceChild("bow_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.4000F, -9.8000F, -1.0500F, 2.4000F, 11.2000F, 2.1000F)
            .texOffs(0, 96).addBox(-2.8000F, -13.2000F, -1.2000F, 3.8000F, 3.8000F, 2.4000F), PartPose.offsetAndRotation(-60.9077F, -18.0250F, 0.0000F, 0.0000F, 0.0000F, -0.2400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(58.9077F, -18.6250F, -1.3500F, 2.8000F, 18.5250F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_5_stern_0_stern_post = rootPart_0_hull_5_stern.addOrReplaceChild("stern_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.0000F, -8.5000F, -1.0000F, 2.2000F, 9.8000F, 2.0000F)
            .texOffs(0, 96).addBox(-0.4000F, -11.4000F, -1.1000F, 2.8000F, 3.2000F, 2.2000F), PartPose.offsetAndRotation(60.9077F, -16.0250F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-53.8491F, -2.9095F, -1.2948F, 1.0000F, 0.8500F, 2.7395F)
            .texOffs(0, 36).addBox(-44.5710F, -1.5907F, -4.3672F, 1.0000F, 0.8500F, 8.8844F)
            .texOffs(0, 36).addBox(-35.2929F, -0.3114F, -7.0635F, 1.0000F, 0.8500F, 7.2135F)
            .texOffs(0, 36).addBox(-35.2929F, -0.3114F, 0.0000F, 1.0000F, 0.8500F, 7.2135F)
            .texOffs(0, 36).addBox(-26.0148F, 0.6287F, -9.3528F, 1.0000F, 0.8500F, 9.5028F)
            .texOffs(0, 36).addBox(-26.0148F, 0.6287F, 0.0000F, 1.0000F, 0.8500F, 9.5028F)
            .texOffs(0, 36).addBox(-16.7367F, 1.2455F, -11.1910F, 1.0000F, 0.8500F, 11.3410F)
            .texOffs(0, 36).addBox(-16.7367F, 1.2455F, 0.0000F, 1.0000F, 0.8500F, 11.3410F)
            .texOffs(0, 36).addBox(-7.4586F, 1.5610F, -12.5061F, 1.0000F, 0.8500F, 12.6561F)
            .texOffs(0, 36).addBox(-7.4586F, 1.5610F, 0.0000F, 1.0000F, 0.8500F, 12.6561F)
            .texOffs(0, 36).addBox(1.8195F, 1.6173F, -12.9252F, 1.0000F, 0.8500F, 13.0752F)
            .texOffs(0, 36).addBox(1.8195F, 1.6173F, 0.0000F, 1.0000F, 0.8500F, 13.0752F)
            .texOffs(0, 36).addBox(11.0976F, 1.4391F, -11.9204F, 1.0000F, 0.8500F, 12.0704F)
            .texOffs(0, 36).addBox(11.0976F, 1.4391F, 0.0000F, 1.0000F, 0.8500F, 12.0704F)
            .texOffs(0, 36).addBox(20.3757F, 0.9763F, -10.3318F, 1.0000F, 0.8500F, 10.4818F)
            .texOffs(0, 36).addBox(20.3757F, 0.9763F, 0.0000F, 1.0000F, 0.8500F, 10.4818F)
            .texOffs(0, 36).addBox(29.6538F, 0.2001F, -8.2614F, 1.0000F, 0.8500F, 8.4114F)
            .texOffs(0, 36).addBox(29.6538F, 0.2001F, 0.0000F, 1.0000F, 0.8500F, 8.4114F)
            .texOffs(0, 36).addBox(38.9320F, -0.9079F, -5.7641F, 1.0000F, 0.8500F, 11.6782F)
            .texOffs(0, 36).addBox(48.2101F, -2.3615F, -2.8764F, 1.0000F, 0.8500F, 5.9028F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -19.5155F, 1.7560F, 0.0000F, -0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1453F, -0.7500F, -2.0500F, 6.2906F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4184F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.9882F, -19.5155F, -1.7560F, 0.0000F, 0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1453F, -0.7500F, 0.0000F, 6.2906F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4184F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -17.3854F, 3.5437F, 0.0000F, -0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1266F, -0.7500F, -2.0500F, 6.2531F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3909F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-53.3491F, -17.3854F, -3.5437F, 0.0000F, 0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1266F, -0.7500F, 0.0000F, 6.2531F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3909F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -15.4327F, 5.2260F, 0.0000F, -0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1084F, -0.7500F, -2.0500F, 6.2167F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3624F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.7101F, -15.4327F, -5.2260F, 0.0000F, 0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1084F, -0.7500F, 0.0000F, 6.2167F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3624F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -13.6575F, 6.8001F, 0.0000F, -0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0908F, -0.7500F, -2.0500F, 6.1815F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3326F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-44.0710F, -13.6575F, -6.8001F, 0.0000F, 0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0908F, -0.7500F, 0.0000F, 6.1815F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3326F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -12.0599F, 8.2630F, 0.0000F, -0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0738F, -0.7500F, -2.0500F, 6.1476F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3018F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-39.4320F, -12.0599F, -8.2630F, 0.0000F, 0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0738F, -0.7500F, 0.0000F, 6.1476F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3018F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -10.6398F, 9.6114F, 0.0000F, -0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0575F, -0.7500F, -2.0500F, 6.1151F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2698F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.7929F, -10.6398F, -9.6114F, 0.0000F, 0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0575F, -0.7500F, 0.0000F, 6.1151F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2698F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -9.3972F, 10.8409F, 0.0000F, -0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0420F, -0.7500F, -2.0500F, 6.0841F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2367F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.1538F, -9.3972F, -10.8409F, 0.0000F, 0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0420F, -0.7500F, 0.0000F, 6.0841F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2367F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -8.3321F, 11.9467F, 0.0000F, -0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0274F, -0.7500F, -2.0500F, 6.0548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2025F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.5148F, -8.3321F, -11.9467F, 0.0000F, 0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0274F, -0.7500F, 0.0000F, 6.0548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2025F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -7.4445F, 12.9226F, 0.0000F, -0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0136F, -0.7500F, -2.0500F, 6.0273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1674F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.8757F, -7.4445F, -12.9226F, 0.0000F, 0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0136F, -0.7500F, 0.0000F, 6.0273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1674F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -6.7345F, 13.7603F, 0.0000F, -0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0010F, -0.7500F, -2.0500F, 6.0019F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1314F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.2367F, -6.7345F, -13.7603F, 0.0000F, 0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0010F, -0.7500F, 0.0000F, 6.0019F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1314F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -6.2019F, 14.4487F, 0.0000F, -0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9895F, -0.7500F, -2.0500F, 5.9790F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0946F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.5976F, -6.2019F, -14.4487F, 0.0000F, 0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9895F, -0.7500F, 0.0000F, 5.9790F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0946F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -5.8469F, 14.9702F, 0.0000F, -0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9796F, -0.7500F, -2.0500F, 5.9592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0571F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9586F, -5.8469F, -14.9702F, 0.0000F, 0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9796F, -0.7500F, 0.0000F, 5.9592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0571F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -5.6694F, 15.2863F, 0.0000F, -0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9717F, -0.7500F, -2.0500F, 5.9434F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0191F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3195F, -5.6694F, -15.2863F, 0.0000F, 0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9717F, -0.7500F, 0.0000F, 5.9434F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0191F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -5.6635F, 15.2863F, 0.0000F, 0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9717F, -0.7500F, -2.0500F, 5.9434F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0166F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3195F, -5.6635F, -15.2863F, 0.0000F, -0.0430F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9717F, -0.7500F, 0.0000F, 5.9434F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0166F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -5.8173F, 14.9702F, 0.0000F, 0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9796F, -0.7500F, -2.0500F, 5.9592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0495F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9586F, -5.8173F, -14.9702F, 0.0000F, -0.0930F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9796F, -0.7500F, 0.0000F, 5.9592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0495F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -6.1250F, 14.4487F, 0.0000F, 0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9895F, -0.7500F, -2.0500F, 5.9790F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0820F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(11.5976F, -6.1250F, -14.4487F, 0.0000F, -0.1308F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9895F, -0.7500F, 0.0000F, 5.9790F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0820F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -6.5865F, 13.7603F, 0.0000F, 0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0010F, -0.7500F, -2.0500F, 6.0019F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1140F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(16.2367F, -6.5865F, -13.7603F, 0.0000F, -0.1637F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0010F, -0.7500F, 0.0000F, 6.0019F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1140F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -7.2019F, 12.9226F, 0.0000F, 0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0136F, -0.7500F, -2.0500F, 6.0273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1454F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(20.8757F, -7.2019F, -12.9226F, 0.0000F, -0.1935F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0136F, -0.7500F, 0.0000F, 6.0273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1454F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -7.9712F, 11.9467F, 0.0000F, 0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0274F, -0.7500F, -2.0500F, 6.0548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1761F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(25.5148F, -7.9712F, -11.9467F, 0.0000F, -0.2211F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0274F, -0.7500F, 0.0000F, 6.0548F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1761F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -8.8942F, 10.8409F, 0.0000F, 0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0420F, -0.7500F, -2.0500F, 6.0841F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2061F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.1538F, -8.8942F, -10.8409F, 0.0000F, -0.2469F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0420F, -0.7500F, 0.0000F, 6.0841F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2061F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -9.9712F, 9.6114F, 0.0000F, 0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_40_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0575F, -0.7500F, -2.0500F, 6.1151F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2352F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.7929F, -9.9712F, -9.6114F, 0.0000F, -0.2712F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_41_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0575F, -0.7500F, 0.0000F, 6.1151F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2352F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -11.2019F, 8.2630F, 0.0000F, 0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_42_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0738F, -0.7500F, -2.0500F, 6.1476F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2635F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(39.4320F, -11.2019F, -8.2630F, 0.0000F, -0.2944F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_43_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0738F, -0.7500F, 0.0000F, 6.1476F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2635F));
        PartDefinition rootPart_0_hull_7_gunwale_44_gun_sy_22 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_22", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -12.5865F, 6.8001F, 0.0000F, 0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_gun_sy_22_0_gun_sp_22 = rootPart_0_hull_7_gunwale_44_gun_sy_22.addOrReplaceChild("gun_sp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0908F, -0.7500F, -2.0500F, 6.1815F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2909F));
        PartDefinition rootPart_0_hull_7_gunwale_45_gun_py_22 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_22", CubeListBuilder.create(), PartPose.offsetAndRotation(44.0710F, -12.5865F, -6.8001F, 0.0000F, -0.3165F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_gun_py_22_0_gun_pp_22 = rootPart_0_hull_7_gunwale_45_gun_py_22.addOrReplaceChild("gun_pp_22", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0908F, -0.7500F, 0.0000F, 6.1815F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2909F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_23 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_23", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -14.1250F, 5.2260F, 0.0000F, 0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_23_0_gun_sp_23 = rootPart_0_hull_7_gunwale_46_gun_sy_23.addOrReplaceChild("gun_sp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1084F, -0.7500F, -2.0500F, 6.2167F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3174F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_23 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_23", CubeListBuilder.create(), PartPose.offsetAndRotation(48.7101F, -14.1250F, -5.2260F, 0.0000F, -0.3377F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_23_0_gun_pp_23 = rootPart_0_hull_7_gunwale_47_gun_py_23.addOrReplaceChild("gun_pp_23", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1084F, -0.7500F, 0.0000F, 6.2167F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3174F));
        PartDefinition rootPart_0_hull_7_gunwale_48_gun_sy_24 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_24", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -15.8173F, 3.5437F, 0.0000F, 0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_gun_sy_24_0_gun_sp_24 = rootPart_0_hull_7_gunwale_48_gun_sy_24.addOrReplaceChild("gun_sp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1266F, -0.7500F, -2.0500F, 6.2531F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3431F));
        PartDefinition rootPart_0_hull_7_gunwale_49_gun_py_24 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_24", CubeListBuilder.create(), PartPose.offsetAndRotation(53.3491F, -15.8173F, -3.5437F, 0.0000F, -0.3580F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_gun_py_24_0_gun_pp_24 = rootPart_0_hull_7_gunwale_49_gun_py_24.addOrReplaceChild("gun_pp_24", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1266F, -0.7500F, 0.0000F, 6.2531F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3431F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_25 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_25", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -17.6635F, 1.7560F, 0.0000F, 0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_25_0_gun_sp_25 = rootPart_0_hull_7_gunwale_50_gun_sy_25.addOrReplaceChild("gun_sp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1453F, -0.7500F, -2.0500F, 6.2906F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3678F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_25 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_25", CubeListBuilder.create(), PartPose.offsetAndRotation(57.9882F, -17.6635F, -1.7560F, 0.0000F, -0.3776F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_25_0_gun_pp_25 = rootPart_0_hull_7_gunwale_51_gun_py_25.addOrReplaceChild("gun_pp_25", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1453F, -0.7500F, 0.0000F, 6.2906F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3678F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-50.6585F, -3.2300F, -4.3264F, 8.1436F, 1.3500F, 8.8027F)
            .texOffs(64, 0).addBox(-42.8649F, -3.2300F, -6.6307F, 8.1436F, 1.3500F, 6.7807F)
            .texOffs(64, 0).addBox(-42.8649F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 6.7807F)
            .texOffs(64, 0).addBox(-35.0712F, -3.2300F, -8.6529F, 8.1436F, 1.3500F, 8.8029F)
            .texOffs(64, 0).addBox(-35.0712F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 8.8029F)
            .texOffs(64, 0).addBox(-27.2776F, -3.2300F, -10.3699F, 8.1436F, 1.3500F, 10.5199F)
            .texOffs(64, 0).addBox(-27.2776F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 10.5199F)
            .texOffs(64, 0).addBox(-19.4840F, -3.2300F, -11.7485F, 8.1436F, 1.3500F, 11.8985F)
            .texOffs(64, 0).addBox(-19.4840F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 11.8985F)
            .texOffs(64, 0).addBox(-11.6904F, -3.2300F, -12.7349F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(-11.6904F, -3.2300F, -4.2450F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(-11.6904F, -3.2300F, 4.2450F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(-3.8968F, -3.2300F, -13.1962F, 8.1436F, 1.3500F, 8.9474F)
            .texOffs(64, 0).addBox(-3.8968F, -3.2300F, -4.3987F, 8.1436F, 1.3500F, 8.9474F)
            .texOffs(64, 0).addBox(-3.8968F, -3.2300F, 4.3987F, 8.1436F, 1.3500F, 8.9474F)
            .texOffs(64, 0).addBox(3.8968F, -3.2300F, -12.7349F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(3.8968F, -3.2300F, -4.2450F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(3.8968F, -3.2300F, 4.2450F, 8.1436F, 1.3500F, 8.6399F)
            .texOffs(64, 0).addBox(11.6904F, -3.2300F, -11.7485F, 8.1436F, 1.3500F, 11.8985F)
            .texOffs(64, 0).addBox(11.6904F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 11.8985F)
            .texOffs(64, 0).addBox(19.4840F, -3.2300F, -10.3699F, 8.1436F, 1.3500F, 10.5199F)
            .texOffs(64, 0).addBox(19.4840F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 10.5199F)
            .texOffs(64, 0).addBox(27.2776F, -3.2300F, -8.6529F, 8.1436F, 1.3500F, 8.8029F)
            .texOffs(64, 0).addBox(27.2776F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 8.8029F)
            .texOffs(64, 0).addBox(35.0712F, -3.2300F, -6.6307F, 8.1436F, 1.3500F, 6.7807F)
            .texOffs(64, 0).addBox(35.0712F, -3.2300F, 0.0000F, 8.1436F, 1.3500F, 6.7807F)
            .texOffs(64, 0).addBox(42.8649F, -3.2300F, -4.3264F, 8.1436F, 1.3500F, 8.8027F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -3.8300F, -5.8154F, 12.0000F, 0.7000F, 11.6308F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-34.0662F, -4.8300F, -8.1135F, 3.0000F, 1.0000F, 8.2635F)
            .texOffs(64, 0).addBox(-34.0662F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 8.2635F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-21.0397F, -4.8300F, -10.8943F, 3.0000F, 1.0000F, 11.0443F)
            .texOffs(64, 0).addBox(-21.0397F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 11.0443F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-8.0132F, -4.8300F, -12.6531F, 3.0000F, 1.0000F, 12.8031F)
            .texOffs(64, 0).addBox(-8.0132F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 12.8031F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(5.0132F, -4.8300F, -12.6531F, 3.0000F, 1.0000F, 12.8031F)
            .texOffs(64, 0).addBox(5.0132F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 12.8031F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(18.0397F, -4.8300F, -10.8943F, 3.0000F, 1.0000F, 11.0443F)
            .texOffs(64, 0).addBox(18.0397F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 11.0443F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_5_seat_5 = rootPart_2_seating.addOrReplaceChild("seat_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(31.0662F, -4.8300F, -8.1135F, 3.0000F, 1.0000F, 8.2635F)
            .texOffs(64, 0).addBox(31.0662F, -4.8300F, 0.0000F, 3.0000F, 1.0000F, 8.2635F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-26.5354F, -8.7290F, -11.6135F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-26.5354F, -8.7290F, 11.6135F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-8.8451F, -6.1477F, -14.5278F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-8.8451F, -6.1477F, 14.5278F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(8.8451F, -6.1046F, -14.5278F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(8.8451F, -6.1046F, 14.5278F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_row_L_4 = rootPart_3_propulsion.addOrReplaceChild("row_L_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(26.5354F, -8.3418F, -11.6135F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_7_row_R_4 = rootPart_3_propulsion.addOrReplaceChild("row_R_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(26.5354F, -8.3418F, 11.6135F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_8_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(59.1077F, -2.3750F, 4.3245F));
        PartDefinition rootPart_3_propulsion_9_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -13.6667F, -1.2500F, 2.5000F, 13.9167F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -27.3333F, -1.2500F, 2.5000F, 13.9167F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -41.0000F, -1.2500F, 2.5000F, 13.9167F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -54.6667F, -0.9500F, 1.9000F, 13.9167F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -68.3333F, -0.9500F, 1.9000F, 13.9167F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -82.0000F, -0.7000F, 1.4000F, 13.9167F, 1.4000F), PartPose.offset(-1.5000F, -3.2300F, 0.0000F));
        PartDefinition rootPart_3_propulsion_9_mast_0_0_yard_0 = rootPart_3_propulsion_9_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -21.0000F, 1.7000F, 1.6000F, 14.2000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -7.0000F, 1.7000F, 1.6000F, 14.2000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 7.0000F, 1.7000F, 1.6000F, 14.2000F), PartPose.offset(0.0000F, -59.0400F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.9624F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -33.9248F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -50.8873F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -67.8497F, -0.4000F, 0.8000F, 17.1124F, 0.8000F), PartPose.offsetAndRotation(-1.5000F, -5.7343F, -14.0657F, -0.2088F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.9624F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -33.9248F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -50.8873F, -0.4000F, 0.8000F, 17.1124F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -67.8497F, -0.4000F, 0.8000F, 17.1124F, 0.8000F), PartPose.offsetAndRotation(-1.5000F, -5.7343F, 14.0657F, 0.2088F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.8461F, -0.4000F, 0.8000F, 15.9961F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.6921F, -0.4000F, 0.8000F, 15.9961F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.5382F, -0.4000F, 0.8000F, 15.9961F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.3842F, -0.4000F, 0.8000F, 15.9961F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.2303F, -0.4000F, 0.8000F, 15.9961F, 0.8000F), PartPose.offsetAndRotation(-61.8077F, -20.7250F, 0.0000F, 0.0000F, 0.0000F, 0.8651F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-10.8554F, -3.2300F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(9.6492F, -3.2300F, 1.4000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
