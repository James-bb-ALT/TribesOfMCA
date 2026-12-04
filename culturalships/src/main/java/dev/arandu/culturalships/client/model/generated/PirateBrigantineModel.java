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

public final class PirateBrigantineModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "pirate_brigantine"), "main");

    public PirateBrigantineModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8427F, -0.3000F, -0.6000F, 7.6854F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-63.1385F, 2.5718F, 0.0000F, 0.0000F, 0.0000F, 0.1085F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8383F, -0.3000F, -0.7735F, 7.6766F, 2.0000F, 1.5471F), PartPose.offsetAndRotation(-56.4923F, 3.2520F, 0.0000F, 0.0000F, 0.0000F, 0.0955F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8345F, -0.3000F, -1.2224F, 7.6690F, 2.0000F, 2.4448F), PartPose.offsetAndRotation(-49.8462F, 3.8461F, 0.0000F, 0.0000F, 0.0000F, 0.0828F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8313F, -0.3000F, -1.4000F, 7.6626F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-43.2000F, 4.3557F, 0.0000F, 0.0000F, 0.0000F, 0.0703F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8287F, -0.3000F, -1.4000F, 7.6574F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-36.5538F, 4.7826F, 0.0000F, 0.0000F, 0.0000F, 0.0580F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8266F, -0.3000F, -1.4000F, 7.6532F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-29.9077F, 5.1289F, 0.0000F, 0.0000F, 0.0000F, 0.0461F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8251F, -0.3000F, -1.4000F, 7.6501F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-23.2615F, 5.3970F, 0.0000F, 0.0000F, 0.0000F, 0.0345F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8240F, -0.3000F, -1.4000F, 7.6480F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-16.6154F, 5.5898F, 0.0000F, 0.0000F, 0.0000F, 0.0235F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8234F, -0.3000F, -1.4000F, 7.6467F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-9.9692F, 5.7113F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8231F, -0.3000F, -1.4000F, 7.6462F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-3.3231F, 5.7674F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8231F, -0.3000F, -1.4000F, 7.6462F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(3.3231F, 5.7674F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8234F, -0.3000F, -1.4000F, 7.6467F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(9.9692F, 5.7113F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8240F, -0.3000F, -1.4000F, 7.6480F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(16.6154F, 5.5898F, 0.0000F, 0.0000F, 0.0000F, -0.0235F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8251F, -0.3000F, -1.4000F, 7.6501F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(23.2615F, 5.3970F, 0.0000F, 0.0000F, 0.0000F, -0.0345F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8266F, -0.3000F, -1.4000F, 7.6532F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(29.9077F, 5.1289F, 0.0000F, 0.0000F, 0.0000F, -0.0461F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8287F, -0.3000F, -1.4000F, 7.6574F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(36.5538F, 4.7826F, 0.0000F, 0.0000F, 0.0000F, -0.0580F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8313F, -0.3000F, -1.4000F, 7.6626F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(43.2000F, 4.3557F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8345F, -0.3000F, -1.4000F, 7.6690F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(49.8462F, 3.8461F, 0.0000F, 0.0000F, 0.0000F, -0.0828F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8383F, -0.3000F, -1.4000F, 7.6766F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(56.4923F, 3.2520F, 0.0000F, 0.0000F, 0.0000F, -0.0955F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.8427F, -0.3000F, -1.4000F, 7.6854F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(63.1385F, 2.5718F, 0.0000F, 0.0000F, 0.0000F, -0.1085F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8927F, -1.1500F, -0.4000F, 7.7854F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-63.1385F, 2.5718F, 0.0000F, 0.0000F, 0.0000F, 0.1085F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, 2.5718F, -1.4635F, 0.0000F, 0.3764F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0733F, -1.3500F, 0.0000F, 8.1465F, 1.6000F, 1.3568F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1009F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, 2.5718F, 1.4635F, 0.0000F, -0.3764F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0733F, -1.3500F, -1.3568F, 8.1465F, 1.6000F, 1.3568F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1009F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8883F, -1.1500F, -2.5195F, 7.7766F, 1.5500F, 5.1890F), PartPose.offsetAndRotation(-56.4923F, 3.2520F, 0.0000F, 0.0000F, 0.0000F, 0.0955F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, 3.2520F, -4.0474F, 0.0000F, 0.3651F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0576F, -1.3500F, 0.0000F, 8.1152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, 3.2520F, 4.0474F, 0.0000F, -0.3651F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0576F, -1.3500F, -2.5500F, 8.1152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0893F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8845F, -1.1500F, -5.0602F, 7.7690F, 1.5500F, 10.2705F), PartPose.offsetAndRotation(-49.8462F, 3.8461F, 0.0000F, 0.0000F, 0.0000F, 0.0828F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, 3.8461F, -6.5412F, 0.0000F, 0.3528F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0412F, -1.3500F, 0.0000F, 8.0823F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, 3.8461F, 6.5412F, 0.0000F, -0.3528F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0412F, -1.3500F, -2.5500F, 8.0823F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8813F, -1.1500F, -7.5073F, 7.7626F, 1.5500F, 7.6573F)
            .texOffs(64, 0).addBox(-3.8813F, -1.1500F, 0.0000F, 7.7626F, 1.5500F, 7.6573F), PartPose.offsetAndRotation(-43.2000F, 4.3557F, 0.0000F, 0.0000F, 0.0000F, 0.0703F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, 4.3557F, -8.9368F, 0.0000F, 0.3391F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0237F, -1.3500F, 0.0000F, 8.0474F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0663F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, 4.3557F, 8.9368F, 0.0000F, -0.3391F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0237F, -1.3500F, -2.5500F, 8.0474F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0663F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8787F, -1.1500F, -9.8513F, 7.7574F, 1.5500F, 10.0013F)
            .texOffs(64, 0).addBox(-3.8787F, -1.1500F, 0.0000F, 7.7574F, 1.5500F, 10.0013F), PartPose.offsetAndRotation(-36.5538F, 4.7826F, 0.0000F, 0.0000F, 0.0000F, 0.0580F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, 4.7826F, -11.2235F, 0.0000F, 0.3236F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0050F, -1.3500F, 0.0000F, 8.0101F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0550F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, 4.7826F, 11.2235F, 0.0000F, -0.3236F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0050F, -1.3500F, -2.5500F, 8.0101F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0550F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, -12.0806F, 7.7532F, 1.5500F, 8.2037F)
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, -4.0269F, 7.7532F, 1.5500F, 8.2037F)
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, 4.0269F, 7.7532F, 1.5500F, 8.2037F), PartPose.offsetAndRotation(-29.9077F, 5.1289F, 0.0000F, 0.0000F, 0.0000F, 0.0461F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, 5.1289F, -13.3875F, 0.0000F, 0.3059F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9848F, -1.3500F, 0.0000F, 7.9697F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0440F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, 5.1289F, 13.3875F, 0.0000F, -0.3059F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9848F, -1.3500F, -2.5500F, 7.9697F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0440F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, -14.1794F, 7.7501F, 1.5500F, 9.6029F)
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, -4.7265F, 7.7501F, 1.5500F, 9.6029F)
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, 4.7265F, 7.7501F, 1.5500F, 9.6029F), PartPose.offsetAndRotation(-23.2615F, 5.3970F, 0.0000F, 0.0000F, 0.0000F, 0.0345F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, 5.3970F, -15.4098F, 0.0000F, 0.2848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9626F, -1.3500F, 0.0000F, 7.9251F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0331F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, 5.3970F, 15.4098F, 0.0000F, -0.2848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9626F, -1.3500F, -2.5500F, 7.9251F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0331F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, -16.1252F, 7.7480F, 1.5500F, 10.9001F)
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, -5.3751F, 7.7480F, 1.5500F, 10.9001F)
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, 5.3751F, 7.7480F, 1.5500F, 10.9001F), PartPose.offsetAndRotation(-16.6154F, 5.5898F, 0.0000F, 0.0000F, 0.0000F, 0.0235F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, 5.5898F, -17.2615F, 0.0000F, 0.2586F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9373F, -1.3500F, 0.0000F, 7.8747F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0227F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, 5.5898F, 17.2615F, 0.0000F, -0.2586F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9373F, -1.3500F, -2.5500F, 7.8747F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0227F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, -17.8829F, 7.7467F, 1.5500F, 12.0719F)
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, -5.9610F, 7.7467F, 1.5500F, 12.0719F)
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, 5.9610F, 7.7467F, 1.5500F, 12.0719F), PartPose.offsetAndRotation(-9.9692F, 5.7113F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, 5.7113F, -18.8924F, 0.0000F, 0.2226F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9071F, -1.3500F, 0.0000F, 7.8142F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, 5.7113F, 18.8924F, 0.0000F, -0.2226F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9071F, -1.3500F, -2.5500F, 7.8142F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, -19.3870F, 7.7462F, 1.5500F, 9.8435F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, -9.6935F, 7.7462F, 1.5500F, 9.8435F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, 0.0000F, 7.7462F, 1.5500F, 9.8435F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, 9.6935F, 7.7462F, 1.5500F, 9.8435F), PartPose.offsetAndRotation(-3.3231F, 5.7674F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, 5.7674F, -20.1588F, 0.0000F, 0.1535F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8626F, -1.3500F, 0.0000F, 7.7253F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, 5.7674F, 20.1588F, 0.0000F, -0.1535F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8626F, -1.3500F, -2.5500F, 7.7253F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, -19.7235F, 7.7462F, 1.5500F, 10.0117F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, -9.8617F, 7.7462F, 1.5500F, 10.0117F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, 0.0000F, 7.7462F, 1.5500F, 10.0117F)
            .texOffs(64, 0).addBox(-3.8731F, -1.1500F, 9.8617F, 7.7462F, 1.5500F, 10.0117F), PartPose.offsetAndRotation(3.3231F, 5.7674F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, 5.7674F, -20.3270F, 0.0000F, -0.1038F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8410F, -1.3500F, 0.0000F, 7.6821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, 5.7674F, 20.3270F, 0.0000F, 0.1038F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8410F, -1.3500F, -2.5500F, 7.6821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, -18.7114F, 7.7467F, 1.5500F, 9.5057F)
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, -9.3557F, 7.7467F, 1.5500F, 9.5057F)
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, 0.0000F, 7.7467F, 1.5500F, 9.5057F)
            .texOffs(64, 0).addBox(-3.8734F, -1.1500F, 9.3557F, 7.7467F, 1.5500F, 9.5057F), PartPose.offsetAndRotation(9.9692F, 5.7113F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, 5.7113F, -19.4750F, 0.0000F, -0.1511F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8614F, -1.3500F, 0.0000F, 7.7228F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0129F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, 5.7113F, 19.4750F, 0.0000F, 0.1511F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8614F, -1.3500F, -2.5500F, 7.7228F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0129F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, -17.5287F, 7.7480F, 1.5500F, 11.8358F)
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, -5.8429F, 7.7480F, 1.5500F, 11.8358F)
            .texOffs(64, 0).addBox(-3.8740F, -1.1500F, 5.8429F, 7.7480F, 1.5500F, 11.8358F), PartPose.offsetAndRotation(16.6154F, 5.5898F, 0.0000F, 0.0000F, 0.0000F, -0.0235F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, 5.5898F, -18.3776F, 0.0000F, -0.1761F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8753F, -1.3500F, 0.0000F, 7.7506F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0231F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, 5.5898F, 18.3776F, 0.0000F, 0.1761F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8753F, -1.3500F, -2.5500F, 7.7506F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0231F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, -16.2195F, 7.7501F, 1.5500F, 10.9630F)
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, -5.4065F, 7.7501F, 1.5500F, 10.9630F)
            .texOffs(64, 0).addBox(-3.8751F, -1.1500F, 5.4065F, 7.7501F, 1.5500F, 10.9630F), PartPose.offsetAndRotation(23.2615F, 5.3970F, 0.0000F, 0.0000F, 0.0000F, -0.0345F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, 5.3970F, -17.1316F, 0.0000F, -0.1945F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8869F, -1.3500F, 0.0000F, 7.7739F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, 5.3970F, 17.1316F, 0.0000F, 0.1945F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8869F, -1.3500F, -2.5500F, 7.7739F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, -14.8073F, 7.7532F, 1.5500F, 10.0215F)
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, -4.9358F, 7.7532F, 1.5500F, 10.0215F)
            .texOffs(64, 0).addBox(-3.8766F, -1.1500F, 4.9358F, 7.7532F, 1.5500F, 10.0215F), PartPose.offsetAndRotation(29.9077F, 5.1289F, 0.0000F, 0.0000F, 0.0000F, -0.0461F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, 5.1289F, -15.7709F, 0.0000F, -0.2094F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8973F, -1.3500F, 0.0000F, 7.7945F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0451F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, 5.1289F, 15.7709F, 0.0000F, 0.2094F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8973F, -1.3500F, -2.5500F, 7.7945F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0451F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8787F, -1.1500F, -13.3073F, 7.7574F, 1.5500F, 9.0215F)
            .texOffs(64, 0).addBox(-3.8787F, -1.1500F, -4.4358F, 7.7574F, 1.5500F, 9.0215F)
            .texOffs(64, 0).addBox(-3.8787F, -1.1500F, 4.4358F, 7.7574F, 1.5500F, 9.0215F), PartPose.offsetAndRotation(36.5538F, 4.7826F, 0.0000F, 0.0000F, 0.0000F, -0.0580F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, 4.7826F, -14.3148F, 0.0000F, -0.2220F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9067F, -1.3500F, 0.0000F, 7.8133F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0566F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, 4.7826F, 14.3148F, 0.0000F, 0.2220F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9067F, -1.3500F, -2.5500F, 7.8133F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0566F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8813F, -1.1500F, -11.7300F, 7.7626F, 1.5500F, 11.8800F)
            .texOffs(64, 0).addBox(-3.8813F, -1.1500F, 0.0000F, 7.7626F, 1.5500F, 11.8800F), PartPose.offsetAndRotation(43.2000F, 4.3557F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, 4.3557F, -12.7762F, 0.0000F, -0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9154F, -1.3500F, 0.0000F, 7.8307F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0684F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, 4.3557F, 12.7762F, 0.0000F, 0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9154F, -1.3500F, -2.5500F, 7.8307F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0684F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8845F, -1.1500F, -10.0835F, 7.7690F, 1.5500F, 10.2335F)
            .texOffs(64, 0).addBox(-3.8845F, -1.1500F, 0.0000F, 7.7690F, 1.5500F, 10.2335F), PartPose.offsetAndRotation(49.8462F, 3.8461F, 0.0000F, 0.0000F, 0.0000F, -0.0828F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, 3.8461F, -11.1643F, 0.0000F, -0.2428F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9235F, -1.3500F, 0.0000F, 7.8471F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0804F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, 3.8461F, 11.1643F, 0.0000F, 0.2428F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9235F, -1.3500F, -2.5500F, 7.8471F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0804F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8883F, -1.1500F, -8.3740F, 7.7766F, 1.5500F, 8.5240F)
            .texOffs(64, 0).addBox(-3.8883F, -1.1500F, 0.0000F, 7.7766F, 1.5500F, 8.5240F), PartPose.offsetAndRotation(56.4923F, 3.2520F, 0.0000F, 0.0000F, 0.0000F, -0.0955F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, 3.2520F, -9.4862F, 0.0000F, -0.2518F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9313F, -1.3500F, 0.0000F, 7.8625F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0925F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, 3.2520F, 9.4862F, 0.0000F, 0.2518F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9313F, -1.3500F, -2.5500F, 7.8625F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0925F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.8927F, -1.1500F, -6.6063F, 7.7854F, 1.5500F, 6.7563F)
            .texOffs(64, 0).addBox(-3.8927F, -1.1500F, 0.0000F, 7.7854F, 1.5500F, 6.7563F), PartPose.offsetAndRotation(63.1385F, 2.5718F, 0.0000F, 0.0000F, 0.0000F, -0.1085F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, 2.5718F, -7.7477F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9386F, -1.3500F, 0.0000F, 7.8772F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1048F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, 2.5718F, 7.7477F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.9386F, -1.3500F, -2.5500F, 7.8772F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1048F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-30.8431F, -5.5005F, -14.8154F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(27.6431F, -5.5876F, -17.1246F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -12.0734F, -1.6421F, 0.0000F, 0.3695F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8136F, -3.0191F, 0.0000F, 7.8773F, 6.0381F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2029F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -6.4853F, -1.7968F, 0.0000F, 0.3844F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8347F, -3.1941F, 0.0000F, 7.9194F, 6.3881F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1617F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -0.5472F, -1.7135F, 0.0000F, 0.3764F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8233F, -3.1941F, 0.0000F, 7.8965F, 6.3881F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1214F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -10.6851F, -4.1765F, 0.0000F, 0.3591F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0494F, -2.8774F, 0.0000F, 8.0989F, 5.7548F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1825F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -5.3802F, -4.4384F, 0.0000F, 0.3722F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0673F, -3.0524F, 0.0000F, 8.1347F, 6.1048F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1449F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, 0.2746F, -4.2974F, 0.0000F, 0.3651F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0576F, -3.0524F, 0.0000F, 8.1152F, 6.1048F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1080F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -9.4527F, -6.6275F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0343F, -2.7498F, 0.0000F, 8.0687F, 5.4995F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -4.4032F, -6.9823F, 0.0000F, 0.3589F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0492F, -2.9248F, 0.0000F, 8.0985F, 5.8495F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1279F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, 0.9964F, -6.7912F, 0.0000F, 0.3528F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0412F, -2.9248F, 0.0000F, 8.0823F, 5.8495F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0946F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -8.3761F, -8.9864F, 0.0000F, 0.3346F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0182F, -2.6364F, 0.0000F, 8.0364F, 5.2727F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1410F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -3.5534F, -9.4206F, 0.0000F, 0.3443F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0302F, -2.8114F, 0.0000F, 8.0605F, 5.6227F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1109F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, 1.6193F, -9.1868F, 0.0000F, 0.3391F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0237F, -2.8114F, 0.0000F, 8.0474F, 5.6227F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0813F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -7.4550F, -11.2427F, 0.0000F, 0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0007F, -2.5375F, 0.0000F, 8.0014F, 5.0750F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1199F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -2.8299F, -11.7427F, 0.0000F, 0.3279F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0102F, -2.7125F, 0.0000F, 8.0203F, 5.4250F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0938F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, 2.1451F, -11.4735F, 0.0000F, 0.3236F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0050F, -2.7125F, 0.0000F, 8.0101F, 5.4250F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0680F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -6.6889F, -13.3822F, 0.0000F, 0.3029F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9816F, -2.4536F, 0.0000F, 7.9632F, 4.9071F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0986F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -2.2318F, -13.9353F, 0.0000F, 0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9886F, -2.6286F, 0.0000F, 7.9773F, 5.2571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0766F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, 2.5753F, -13.6375F, 0.0000F, 0.3059F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9848F, -2.6286F, 0.0000F, 7.9697F, 5.2571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0549F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -6.0776F, -15.3858F, 0.0000F, 0.2826F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9603F, -2.3849F, 0.0000F, 7.9207F, 4.7698F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0770F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -1.7578F, -15.9794F, 0.0000F, 0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9652F, -2.5599F, 0.0000F, 7.9304F, 5.1198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0594F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, 2.9121F, -15.6598F, 0.0000F, 0.2848F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9626F, -2.5599F, 0.0000F, 7.9251F, 5.1198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0419F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -5.6204F, -17.2242F, 0.0000F, 0.2571F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9360F, -2.3321F, 0.0000F, 7.8719F, 4.6641F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0553F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -1.4063F, -17.8467F, 0.0000F, 0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9389F, -2.5071F, 0.0000F, 7.8778F, 5.0141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0422F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, 3.1578F, -17.5115F, 0.0000F, 0.2586F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9373F, -2.5071F, 0.0000F, 7.8747F, 5.0141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0292F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -5.3169F, -18.8469F, 0.0000F, 0.2217F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9065F, -2.2956F, 0.0000F, 7.8130F, 4.5913F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0333F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -1.1756F, -19.4872F, 0.0000F, 0.2235F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9079F, -2.4706F, 0.0000F, 7.8157F, 4.9413F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0251F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, 3.3156F, -19.1424F, 0.0000F, 0.2226F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9071F, -2.4706F, 0.0000F, 7.8142F, 4.9413F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0169F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -5.1659F, -20.1096F, 0.0000F, 0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8625F, -2.2766F, 0.0000F, 7.7250F, 4.5533F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0112F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -1.0626F, -20.7578F, 0.0000F, 0.1538F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8628F, -2.4516F, 0.0000F, 7.7256F, 4.9033F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0082F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, 3.3907F, -20.4088F, 0.0000F, 0.1535F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8626F, -2.4516F, 0.0000F, 7.7253F, 4.9033F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -5.1700F, -20.2778F, 0.0000F, -0.1035F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8410F, -2.2775F, 0.0000F, 7.6819F, 4.5550F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0125F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -1.0651F, -20.9261F, 0.0000F, -0.1040F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8411F, -2.4525F, 0.0000F, 7.6823F, 4.9050F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0090F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, 3.3899F, -20.5770F, 0.0000F, -0.1038F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8410F, -2.4525F, 0.0000F, 7.6821F, 4.9050F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -5.3377F, -19.4295F, 0.0000F, -0.1503F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8609F, -2.2998F, 0.0000F, 7.7219F, 4.5996F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0375F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -1.1881F, -20.0697F, 0.0000F, -0.1521F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8619F, -2.4748F, 0.0000F, 7.7238F, 4.9496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0276F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, 3.3115F, -19.7250F, 0.0000F, -0.1511F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8614F, -2.4748F, 0.0000F, 7.7228F, 4.9496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0178F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -5.6746F, -18.3403F, 0.0000F, -0.1746F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8744F, -2.3429F, 0.0000F, 7.7487F, 4.6858F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0624F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -1.4388F, -18.9627F, 0.0000F, -0.1779F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8764F, -2.5179F, 0.0000F, 7.7528F, 5.0358F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, 3.1469F, -18.6276F, 0.0000F, -0.1761F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8753F, -2.5179F, 0.0000F, 7.7506F, 5.0358F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0310F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -6.1818F, -17.1076F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8854F, -2.4057F, 0.0000F, 7.7708F, 4.8115F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0873F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -1.8203F, -17.7012F, 0.0000F, -0.1972F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8887F, -2.5807F, 0.0000F, 7.7775F, 5.1615F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0659F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, 2.8912F, -17.3816F, 0.0000F, -0.1945F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8869F, -2.5807F, 0.0000F, 7.7739F, 5.1615F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -6.8598F, -15.7656F, 0.0000F, -0.2063F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8950F, -2.4877F, 0.0000F, 7.7901F, 4.9755F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1120F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -2.3343F, -16.3187F, 0.0000F, -0.2130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8999F, -2.6627F, 0.0000F, 7.7998F, 5.3255F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0852F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, 2.5412F, -16.0209F, 0.0000F, -0.2094F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8973F, -2.6627F, 0.0000F, 7.7945F, 5.3255F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -7.7091F, -14.3340F, 0.0000F, -0.2181F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9037F, -2.5884F, 0.0000F, 7.8073F, 5.1767F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1365F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -2.9824F, -14.8341F, 0.0000F, -0.2265F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9102F, -2.7634F, 0.0000F, 7.8204F, 5.5267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1045F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, 2.0943F, -14.5648F, 0.0000F, -0.2220F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9067F, -2.7634F, 0.0000F, 7.8133F, 5.5267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0727F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -8.7303F, -12.8258F, 0.0000F, -0.2282F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9115F, -2.7072F, 0.0000F, 7.8231F, 5.4144F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1609F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -3.7659F, -13.2599F, 0.0000F, -0.2386F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9199F, -2.8822F, 0.0000F, 7.8399F, 5.7644F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1238F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, 1.5485F, -13.0262F, 0.0000F, -0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9154F, -2.8822F, 0.0000F, 7.8307F, 5.7644F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0870F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -9.9236F, -11.2505F, 0.0000F, -0.2372F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9188F, -2.8439F, 0.0000F, 7.8376F, 5.6879F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1850F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -4.6857F, -11.6054F, 0.0000F, -0.2494F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9292F, -3.0189F, 0.0000F, 7.8584F, 6.0379F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1431F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, 0.9022F, -11.4143F, 0.0000F, -0.2428F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9235F, -3.0189F, 0.0000F, 7.8471F, 6.0379F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1014F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -11.2892F, -9.6154F, 0.0000F, -0.2452F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9256F, -2.9983F, 0.0000F, 7.8512F, 5.9965F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2088F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -5.7427F, -9.8772F, 0.0000F, -0.2594F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9381F, -3.1733F, 0.0000F, 7.8761F, 6.3465F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1623F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, 0.1538F, -9.7362F, 0.0000F, -0.2518F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9313F, -3.1733F, 0.0000F, 7.8625F, 6.3465F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1160F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -12.8276F, -7.9263F, 0.0000F, -0.2525F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9319F, -3.1699F, 0.0000F, 7.6138F, 6.3398F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2324F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -6.9378F, -8.0809F, 0.0000F, -0.2686F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9466F, -3.3449F, 0.0000F, 7.6433F, 6.6898F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1814F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -0.6981F, -7.9977F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9386F, -3.3449F, 0.0000F, 7.6272F, 6.6898F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1307F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-30.8431F, -5.5005F, 14.3154F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(27.6431F, -5.5876F, 16.6246F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -12.0734F, 1.6421F, 0.0000F, -0.3695F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8136F, -3.0191F, -1.4500F, 7.8773F, 6.0381F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2029F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -6.4853F, 1.7968F, 0.0000F, -0.3844F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8347F, -3.1941F, -1.4500F, 7.9194F, 6.3881F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1617F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -0.5472F, 1.7135F, 0.0000F, -0.3764F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8233F, -3.1941F, -1.4500F, 7.8965F, 6.3881F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1214F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -10.6851F, 4.1765F, 0.0000F, -0.3591F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0494F, -2.8774F, -1.4500F, 8.0989F, 5.7548F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1825F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -5.3802F, 4.4384F, 0.0000F, -0.3722F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0673F, -3.0524F, -1.4500F, 8.1347F, 6.1048F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1449F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, 0.2746F, 4.2974F, 0.0000F, -0.3651F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0576F, -3.0524F, -1.4500F, 8.1152F, 6.1048F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1080F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -9.4527F, 6.6275F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0343F, -2.7498F, -1.4500F, 8.0687F, 5.4995F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1619F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -4.4032F, 6.9823F, 0.0000F, -0.3589F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0492F, -2.9248F, -1.4500F, 8.0985F, 5.8495F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1279F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, 0.9964F, 6.7912F, 0.0000F, -0.3528F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0412F, -2.9248F, -1.4500F, 8.0823F, 5.8495F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0946F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -8.3761F, 8.9864F, 0.0000F, -0.3346F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0182F, -2.6364F, -1.4500F, 8.0364F, 5.2727F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1410F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -3.5534F, 9.4206F, 0.0000F, -0.3443F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0302F, -2.8114F, -1.4500F, 8.0605F, 5.6227F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1109F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, 1.6193F, 9.1868F, 0.0000F, -0.3391F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0237F, -2.8114F, -1.4500F, 8.0474F, 5.6227F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0813F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -7.4550F, 11.2427F, 0.0000F, -0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.0007F, -2.5375F, -1.4500F, 8.0014F, 5.0750F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1199F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -2.8299F, 11.7427F, 0.0000F, -0.3279F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0102F, -2.7125F, -1.4500F, 8.0203F, 5.4250F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0938F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, 2.1451F, 11.4735F, 0.0000F, -0.3236F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.0050F, -2.7125F, -1.4500F, 8.0101F, 5.4250F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0680F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -6.6889F, 13.3822F, 0.0000F, -0.3029F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9816F, -2.4536F, -1.4500F, 7.9632F, 4.9071F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0986F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -2.2318F, 13.9353F, 0.0000F, -0.3093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9886F, -2.6286F, -1.4500F, 7.9773F, 5.2571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0766F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, 2.5753F, 13.6375F, 0.0000F, -0.3059F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9848F, -2.6286F, -1.4500F, 7.9697F, 5.2571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0549F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -6.0776F, 15.3858F, 0.0000F, -0.2826F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9603F, -2.3849F, -1.4500F, 7.9207F, 4.7698F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0770F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -1.7578F, 15.9794F, 0.0000F, -0.2874F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9652F, -2.5599F, -1.4500F, 7.9304F, 5.1198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0594F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, 2.9121F, 15.6598F, 0.0000F, -0.2848F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9626F, -2.5599F, -1.4500F, 7.9251F, 5.1198F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0419F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -5.6204F, 17.2242F, 0.0000F, -0.2571F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9360F, -2.3321F, -1.4500F, 7.8719F, 4.6641F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0553F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -1.4063F, 17.8467F, 0.0000F, -0.2603F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9389F, -2.5071F, -1.4500F, 7.8778F, 5.0141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0422F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, 3.1578F, 17.5115F, 0.0000F, -0.2586F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9373F, -2.5071F, -1.4500F, 7.8747F, 5.0141F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0292F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -5.3169F, 18.8469F, 0.0000F, -0.2217F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9065F, -2.2956F, -1.4500F, 7.8130F, 4.5913F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0333F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -1.1756F, 19.4872F, 0.0000F, -0.2235F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9079F, -2.4706F, -1.4500F, 7.8157F, 4.9413F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0251F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, 3.3156F, 19.1424F, 0.0000F, -0.2226F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9071F, -2.4706F, -1.4500F, 7.8142F, 4.9413F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0169F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -5.1659F, 20.1096F, 0.0000F, -0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8625F, -2.2766F, -1.4500F, 7.7250F, 4.5533F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0112F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -1.0626F, 20.7578F, 0.0000F, -0.1538F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8628F, -2.4516F, -1.4500F, 7.7256F, 4.9033F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0082F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, 3.3907F, 20.4088F, 0.0000F, -0.1535F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8626F, -2.4516F, -1.4500F, 7.7253F, 4.9033F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -5.1700F, 20.2778F, 0.0000F, 0.1035F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8410F, -2.2775F, -1.4500F, 7.6819F, 4.5550F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0125F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -1.0651F, 20.9261F, 0.0000F, 0.1040F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8411F, -2.4525F, -1.4500F, 7.6823F, 4.9050F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0090F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, 3.3899F, 20.5770F, 0.0000F, 0.1038F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8410F, -2.4525F, -1.4500F, 7.6821F, 4.9050F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0055F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -5.3377F, 19.4295F, 0.0000F, 0.1503F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8609F, -2.2998F, -1.4500F, 7.7219F, 4.5996F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0375F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -1.1881F, 20.0697F, 0.0000F, 0.1521F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8619F, -2.4748F, -1.4500F, 7.7238F, 4.9496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0276F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, 3.3115F, 19.7250F, 0.0000F, 0.1511F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8614F, -2.4748F, -1.4500F, 7.7228F, 4.9496F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0178F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -5.6746F, 18.3403F, 0.0000F, 0.1746F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8744F, -2.3429F, -1.4500F, 7.7487F, 4.6858F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0624F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -1.4388F, 18.9627F, 0.0000F, 0.1779F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8764F, -2.5179F, -1.4500F, 7.7528F, 5.0358F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0467F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, 3.1469F, 18.6276F, 0.0000F, 0.1761F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8753F, -2.5179F, -1.4500F, 7.7506F, 5.0358F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0310F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -6.1818F, 17.1076F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8854F, -2.4057F, -1.4500F, 7.7708F, 4.8115F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0873F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -1.8203F, 17.7012F, 0.0000F, 0.1972F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8887F, -2.5807F, -1.4500F, 7.7775F, 5.1615F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0659F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, 2.8912F, 17.3816F, 0.0000F, 0.1945F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8869F, -2.5807F, -1.4500F, 7.7739F, 5.1615F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -6.8598F, 15.7656F, 0.0000F, 0.2063F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.8950F, -2.4877F, -1.4500F, 7.7901F, 4.9755F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1120F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -2.3343F, 16.3187F, 0.0000F, 0.2130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8999F, -2.6627F, -1.4500F, 7.7998F, 5.3255F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0852F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, 2.5412F, 16.0209F, 0.0000F, 0.2094F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.8973F, -2.6627F, -1.4500F, 7.7945F, 5.3255F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0585F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -7.7091F, 14.3340F, 0.0000F, 0.2181F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9037F, -2.5884F, -1.4500F, 7.8073F, 5.1767F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1365F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -2.9824F, 14.8341F, 0.0000F, 0.2265F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9102F, -2.7634F, -1.4500F, 7.8204F, 5.5267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1045F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, 2.0943F, 14.5648F, 0.0000F, 0.2220F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9067F, -2.7634F, -1.4500F, 7.8133F, 5.5267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0727F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -8.7303F, 12.8258F, 0.0000F, 0.2282F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9115F, -2.7072F, -1.4500F, 7.8231F, 5.4144F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1609F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -3.7659F, 13.2599F, 0.0000F, 0.2386F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9199F, -2.8822F, -1.4500F, 7.8399F, 5.7644F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1238F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, 1.5485F, 13.0262F, 0.0000F, 0.2330F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9154F, -2.8822F, -1.4500F, 7.8307F, 5.7644F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0870F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -9.9236F, 11.2505F, 0.0000F, 0.2372F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9188F, -2.8439F, -1.4500F, 7.8376F, 5.6879F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1850F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -4.6857F, 11.6054F, 0.0000F, 0.2494F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9292F, -3.0189F, -1.4500F, 7.8584F, 6.0379F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1431F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, 0.9022F, 11.4143F, 0.0000F, 0.2428F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9235F, -3.0189F, -1.4500F, 7.8471F, 6.0379F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1014F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -11.2892F, 9.6154F, 0.0000F, 0.2452F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9256F, -2.9983F, -1.4500F, 7.8512F, 5.9965F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2088F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -5.7427F, 9.8772F, 0.0000F, 0.2594F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9381F, -3.1733F, -1.4500F, 7.8761F, 6.3465F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1623F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, 0.1538F, 9.7362F, 0.0000F, 0.2518F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9313F, -3.1733F, -1.4500F, 7.8625F, 6.3465F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1160F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -12.8276F, 7.9263F, 0.0000F, 0.2525F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-3.9319F, -3.1699F, -1.4500F, 7.6138F, 6.3398F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2324F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -6.9378F, 8.0809F, 0.0000F, 0.2686F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9466F, -3.3449F, -1.4500F, 7.6433F, 6.6898F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1814F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -0.6981F, 7.9977F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.9386F, -3.3449F, -1.4500F, 7.6272F, 6.6898F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1307F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-68.2615F, -16.4000F, -1.3500F, 3.4000F, 20.0100F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_cutwater_grp = rootPart_0_hull_4_bow.addOrReplaceChild("cutwater_grp", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.8000F, -21.0100F, -1.0500F, 3.0000F, 21.4100F, 2.1000F)
            .texOffs(0, 96).addBox(-3.4000F, -22.2100F, -0.9500F, 2.4000F, 2.4000F, 1.9000F), PartPose.offsetAndRotation(-67.4615F, 1.8100F, 0.0000F, 0.0000F, 0.0000F, -0.3400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(65.1615F, -18.0000F, -7.5000F, 2.6000F, 20.8100F, 7.6500F)
            .texOffs(0, 0).addBox(65.1615F, -18.0000F, 0.0000F, 2.6000F, 20.8100F, 7.6500F)
            .texOffs(64, 96).addBox(65.8615F, -19.6700F, -7.3000F, 2.4000F, 4.9200F, 7.4500F)
            .texOffs(64, 96).addBox(65.8615F, -19.6700F, 0.0000F, 2.4000F, 4.9200F, 7.4500F)
            .texOffs(0, 96).addBox(67.4615F, -19.4000F, -5.4000F, 1.2000F, 2.4000F, 10.9500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-56.9923F, 1.3020F, -2.3020F, 1.0000F, 0.8500F, 4.7540F)
            .texOffs(0, 36).addBox(-43.7000F, 2.4057F, -7.2898F, 1.0000F, 0.8500F, 7.4398F)
            .texOffs(0, 36).addBox(-43.7000F, 2.4057F, 0.0000F, 1.0000F, 0.8500F, 7.4398F)
            .texOffs(0, 36).addBox(-30.4077F, 3.1789F, -11.8631F, 1.0000F, 0.8500F, 12.0131F)
            .texOffs(0, 36).addBox(-30.4077F, 3.1789F, 0.0000F, 1.0000F, 0.8500F, 12.0131F)
            .texOffs(0, 36).addBox(-17.1154F, 3.6398F, -15.9077F, 1.0000F, 0.8500F, 10.7551F)
            .texOffs(0, 36).addBox(-17.1154F, 3.6398F, -5.3026F, 1.0000F, 0.8500F, 10.7551F)
            .texOffs(0, 36).addBox(-17.1154F, 3.6398F, 5.3026F, 1.0000F, 0.8500F, 10.7551F)
            .texOffs(0, 36).addBox(-3.8231F, 3.8174F, -19.1695F, 1.0000F, 0.8500F, 12.9297F)
            .texOffs(0, 36).addBox(-3.8231F, 3.8174F, -6.3898F, 1.0000F, 0.8500F, 12.9297F)
            .texOffs(0, 36).addBox(-3.8231F, 3.8174F, 6.3898F, 1.0000F, 0.8500F, 12.9297F)
            .texOffs(0, 36).addBox(9.4692F, 3.7613F, -18.4939F, 1.0000F, 0.8500F, 12.4793F)
            .texOffs(0, 36).addBox(9.4692F, 3.7613F, -6.1646F, 1.0000F, 0.8500F, 12.4793F)
            .texOffs(0, 36).addBox(9.4692F, 3.7613F, 6.1646F, 1.0000F, 0.8500F, 12.4793F)
            .texOffs(0, 36).addBox(22.7615F, 3.4470F, -16.0020F, 1.0000F, 0.8500F, 10.8180F)
            .texOffs(0, 36).addBox(22.7615F, 3.4470F, -5.3340F, 1.0000F, 0.8500F, 10.8180F)
            .texOffs(0, 36).addBox(22.7615F, 3.4470F, 5.3340F, 1.0000F, 0.8500F, 10.8180F)
            .texOffs(0, 36).addBox(36.0538F, 2.8326F, -13.0898F, 1.0000F, 0.8500F, 13.2398F)
            .texOffs(0, 36).addBox(36.0538F, 2.8326F, 0.0000F, 1.0000F, 0.8500F, 13.2398F)
            .texOffs(0, 36).addBox(49.3462F, 1.8961F, -9.8660F, 1.0000F, 0.8500F, 10.0160F)
            .texOffs(0, 36).addBox(49.3462F, 1.8961F, 0.0000F, 1.0000F, 0.8500F, 10.0160F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -15.7925F, 1.9421F, 0.0000F, -0.3695F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2136F, -0.7500F, -2.0500F, 8.4273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2228F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-63.1385F, -15.7925F, -1.9421F, 0.0000F, 0.3695F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2136F, -0.7500F, 0.0000F, 8.4273F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2228F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -14.2625F, 4.4765F, 0.0000F, -0.3591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1994F, -0.7500F, -2.0500F, 8.3989F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-56.4923F, -14.2625F, -4.4765F, 0.0000F, 0.3591F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1994F, -0.7500F, 0.0000F, 8.3989F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2008F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -12.9025F, 6.9275F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1843F, -0.7500F, -2.0500F, 8.3687F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1785F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-49.8462F, -12.9025F, -6.9275F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1843F, -0.7500F, 0.0000F, 8.3687F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1785F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -11.7125F, 9.2864F, 0.0000F, -0.3346F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1682F, -0.7500F, -2.0500F, 8.3364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-43.2000F, -11.7125F, -9.2864F, 0.0000F, 0.3346F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1682F, -0.7500F, 0.0000F, 8.3364F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -10.6925F, 11.5427F, 0.0000F, -0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1507F, -0.7500F, -2.0500F, 8.3014F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1328F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-36.5538F, -10.6925F, -11.5427F, 0.0000F, 0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1507F, -0.7500F, 0.0000F, 8.3014F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1328F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -9.8425F, 13.6822F, 0.0000F, -0.3029F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1316F, -0.7500F, -2.0500F, 8.2632F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1094F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.9077F, -9.8425F, -13.6822F, 0.0000F, 0.3029F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1316F, -0.7500F, 0.0000F, 8.2632F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1094F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -9.1625F, 15.6858F, 0.0000F, -0.2826F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1103F, -0.7500F, -2.0500F, 8.2207F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0858F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2615F, -9.1625F, -15.6858F, 0.0000F, 0.2826F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1103F, -0.7500F, 0.0000F, 8.2207F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0858F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -8.6525F, 17.5242F, 0.0000F, -0.2571F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0860F, -0.7500F, -2.0500F, 8.1719F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0618F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.6154F, -8.6525F, -17.5242F, 0.0000F, 0.2571F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0860F, -0.7500F, 0.0000F, 8.1719F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0618F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -8.3125F, 19.1469F, 0.0000F, -0.2217F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0565F, -0.7500F, -2.0500F, 8.1130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0374F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-9.9692F, -8.3125F, -19.1469F, 0.0000F, 0.2217F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0565F, -0.7500F, 0.0000F, 8.1130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0374F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -8.1425F, 20.4096F, 0.0000F, -0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0125F, -0.7500F, -2.0500F, 8.0250F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0126F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3231F, -8.1425F, -20.4096F, 0.0000F, 0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0125F, -0.7500F, 0.0000F, 8.0250F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0126F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -8.1475F, 20.5778F, 0.0000F, 0.1035F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.9910F, -0.7500F, -2.0500F, 7.9819F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0142F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3231F, -8.1475F, -20.5778F, 0.0000F, -0.1035F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.9910F, -0.7500F, 0.0000F, 7.9819F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0142F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -8.3375F, 19.7295F, 0.0000F, 0.1503F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0109F, -0.7500F, -2.0500F, 8.0219F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0424F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(9.9692F, -8.3375F, -19.7295F, 0.0000F, -0.1503F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0109F, -0.7500F, 0.0000F, 8.0219F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0424F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -8.7175F, 18.6403F, 0.0000F, 0.1746F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0244F, -0.7500F, -2.0500F, 8.0487F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(16.6154F, -8.7175F, -18.6403F, 0.0000F, -0.1746F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0244F, -0.7500F, 0.0000F, 8.0487F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0703F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -9.2875F, 17.4076F, 0.0000F, 0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0354F, -0.7500F, -2.0500F, 8.0708F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0979F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2615F, -9.2875F, -17.4076F, 0.0000F, -0.1922F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0354F, -0.7500F, 0.0000F, 8.0708F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0979F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -10.0475F, 16.0656F, 0.0000F, 0.2063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0450F, -0.7500F, -2.0500F, 8.0901F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1253F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.9077F, -10.0475F, -16.0656F, 0.0000F, -0.2063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0450F, -0.7500F, 0.0000F, 8.0901F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1253F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -10.9975F, 14.6340F, 0.0000F, 0.2181F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0537F, -0.7500F, -2.0500F, 8.1073F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1523F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(36.5538F, -10.9975F, -14.6340F, 0.0000F, -0.2181F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0537F, -0.7500F, 0.0000F, 8.1073F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1523F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -12.1375F, 13.1258F, 0.0000F, 0.2282F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0615F, -0.7500F, -2.0500F, 8.1231F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1791F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(43.2000F, -12.1375F, -13.1258F, 0.0000F, -0.2282F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0615F, -0.7500F, 0.0000F, 8.1231F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1791F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -13.4675F, 11.5505F, 0.0000F, 0.2372F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0688F, -0.7500F, -2.0500F, 8.1376F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2055F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(49.8462F, -13.4675F, -11.5505F, 0.0000F, -0.2372F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0688F, -0.7500F, 0.0000F, 8.1376F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2055F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -14.9875F, 9.9154F, 0.0000F, 0.2452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0756F, -0.7500F, -2.0500F, 8.1512F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2315F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(56.4923F, -14.9875F, -9.9154F, 0.0000F, -0.2452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0756F, -0.7500F, 0.0000F, 8.1512F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2315F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -16.6975F, 8.2263F, 0.0000F, 0.2525F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0819F, -0.7500F, -2.0500F, 8.1638F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2572F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(63.1385F, -16.6975F, -8.2263F, 0.0000F, -0.2525F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.0819F, -0.7500F, 0.0000F, 8.1638F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2572F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-55.8277F, -4.7600F, -5.3158F, 7.7937F, 1.3500F, 10.7815F)
            .texOffs(64, 0).addBox(-48.3840F, -4.7600F, -8.0319F, 7.7937F, 1.3500F, 8.1819F)
            .texOffs(64, 0).addBox(-48.3840F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 8.1819F)
            .texOffs(64, 0).addBox(-40.9403F, -4.7600F, -10.6151F, 7.7937F, 1.3500F, 10.7651F)
            .texOffs(64, 0).addBox(-40.9403F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 10.7651F)
            .texOffs(64, 0).addBox(-33.4966F, -4.7600F, -13.0470F, 7.7937F, 1.3500F, 8.8480F)
            .texOffs(64, 0).addBox(-33.4966F, -4.7600F, -4.3490F, 7.7937F, 1.3500F, 8.8480F)
            .texOffs(64, 0).addBox(-33.4966F, -4.7600F, 4.3490F, 7.7937F, 1.3500F, 8.8480F)
            .texOffs(64, 0).addBox(-26.0529F, -4.7600F, -15.3016F, 7.7937F, 1.3500F, 10.3511F)
            .texOffs(64, 0).addBox(-26.0529F, -4.7600F, -5.1005F, 7.7937F, 1.3500F, 10.3511F)
            .texOffs(64, 0).addBox(-26.0529F, -4.7600F, 5.1005F, 7.7937F, 1.3500F, 10.3511F)
            .texOffs(64, 0).addBox(-18.6092F, -4.7600F, -17.3384F, 7.7937F, 1.3500F, 11.7089F)
            .texOffs(64, 0).addBox(-18.6092F, -4.7600F, -5.7795F, 7.7937F, 1.3500F, 11.7089F)
            .texOffs(64, 0).addBox(-18.6092F, -4.7600F, 5.7795F, 7.7937F, 1.3500F, 11.7089F)
            .texOffs(64, 0).addBox(-11.1655F, -4.7600F, -19.0812F, 7.7937F, 1.3500F, 9.6906F)
            .texOffs(64, 0).addBox(-11.1655F, -4.7600F, -9.5406F, 7.7937F, 1.3500F, 9.6906F)
            .texOffs(64, 0).addBox(-11.1655F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 9.6906F)
            .texOffs(64, 0).addBox(-11.1655F, -4.7600F, 9.5406F, 7.7937F, 1.3500F, 9.6906F)
            .texOffs(64, 0).addBox(-3.7218F, -4.7600F, -20.2731F, 7.7937F, 1.3500F, 10.2865F)
            .texOffs(64, 0).addBox(-3.7218F, -4.7600F, -10.1365F, 7.7937F, 1.3500F, 10.2865F)
            .texOffs(64, 0).addBox(-3.7218F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 10.2865F)
            .texOffs(64, 0).addBox(-3.7218F, -4.7600F, 10.1365F, 7.7937F, 1.3500F, 10.2865F)
            .texOffs(64, 0).addBox(3.7218F, -4.7600F, -19.4711F, 7.7937F, 1.3500F, 9.8856F)
            .texOffs(64, 0).addBox(3.7218F, -4.7600F, -9.7356F, 7.7937F, 1.3500F, 9.8856F)
            .texOffs(64, 0).addBox(3.7218F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 9.8856F)
            .texOffs(64, 0).addBox(3.7218F, -4.7600F, 9.7356F, 7.7937F, 1.3500F, 9.8856F)
            .texOffs(64, 0).addBox(11.1655F, -4.7600F, -18.2984F, 7.7937F, 1.3500F, 9.2992F)
            .texOffs(64, 0).addBox(11.1655F, -4.7600F, -9.1492F, 7.7937F, 1.3500F, 9.2992F)
            .texOffs(64, 0).addBox(11.1655F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 9.2992F)
            .texOffs(64, 0).addBox(11.1655F, -4.7600F, 9.1492F, 7.7937F, 1.3500F, 9.2992F)
            .texOffs(64, 0).addBox(18.6092F, -4.7600F, -16.9280F, 7.7937F, 1.3500F, 11.4353F)
            .texOffs(64, 0).addBox(18.6092F, -4.7600F, -5.6427F, 7.7937F, 1.3500F, 11.4353F)
            .texOffs(64, 0).addBox(18.6092F, -4.7600F, 5.6427F, 7.7937F, 1.3500F, 11.4353F)
            .texOffs(64, 0).addBox(26.0529F, -4.7600F, -15.4109F, 7.7937F, 1.3500F, 10.4239F)
            .texOffs(64, 0).addBox(26.0529F, -4.7600F, -5.1370F, 7.7937F, 1.3500F, 10.4239F)
            .texOffs(64, 0).addBox(26.0529F, -4.7600F, 5.1370F, 7.7937F, 1.3500F, 10.4239F)
            .texOffs(64, 0).addBox(33.4966F, -4.7600F, -13.7746F, 7.7937F, 1.3500F, 9.3330F)
            .texOffs(64, 0).addBox(33.4966F, -4.7600F, -4.5915F, 7.7937F, 1.3500F, 9.3330F)
            .texOffs(64, 0).addBox(33.4966F, -4.7600F, 4.5915F, 7.7937F, 1.3500F, 9.3330F)
            .texOffs(64, 0).addBox(40.9403F, -4.7600F, -12.0364F, 7.7937F, 1.3500F, 8.1743F)
            .texOffs(64, 0).addBox(40.9403F, -4.7600F, -4.0121F, 7.7937F, 1.3500F, 8.1743F)
            .texOffs(64, 0).addBox(40.9403F, -4.7600F, 4.0121F, 7.7937F, 1.3500F, 8.1743F)
            .texOffs(64, 0).addBox(48.3840F, -4.7600F, -10.2089F, 7.7937F, 1.3500F, 10.3589F)
            .texOffs(64, 0).addBox(48.3840F, -4.7600F, 0.0000F, 7.7937F, 1.3500F, 10.3589F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(22.5969F, -9.9750F, -15.7235F, 13.5423F, 1.5000F, 10.6323F)
            .texOffs(64, 0).addBox(22.5969F, -9.9750F, -5.2412F, 13.5423F, 1.5000F, 10.6323F)
            .texOffs(64, 0).addBox(22.5969F, -9.9750F, 5.2412F, 13.5423F, 1.5000F, 10.6323F)
            .texOffs(64, 0).addBox(35.8892F, -9.9750F, -12.7427F, 13.5423F, 1.5000F, 8.6451F)
            .texOffs(64, 0).addBox(35.8892F, -9.9750F, -4.2476F, 13.5423F, 1.5000F, 8.6451F)
            .texOffs(64, 0).addBox(35.8892F, -9.9750F, 4.2476F, 13.5423F, 1.5000F, 8.6451F)
            .texOffs(64, 0).addBox(49.1815F, -9.9750F, -9.4645F, 13.5423F, 1.5000F, 9.6145F)
            .texOffs(64, 0).addBox(49.1815F, -9.9750F, 0.0000F, 13.5423F, 1.5000F, 9.6145F)
            .texOffs(0, 0).addBox(22.5969F, -9.3750F, -11.4083F, 1.3000F, 5.2150F, 11.5583F)
            .texOffs(0, 0).addBox(22.5969F, -9.3750F, 0.0000F, 1.3000F, 5.2150F, 11.5583F)
            .texOffs(0, 36).addBox(22.5969F, -12.1750F, -11.1081F, 1.2000F, 2.2000F, 11.2581F)
            .texOffs(0, 36).addBox(22.5969F, -12.1750F, 0.0000F, 1.2000F, 2.2000F, 11.2581F)
            .texOffs(48, 36).addBox(26.5969F, -15.9750F, -0.8000F, 1.4000F, 6.2000F, 1.6000F)
            .texOffs(0, 36).addBox(25.9969F, -17.7750F, -2.5000F, 1.0000F, 5.0000F, 5.0000F)
            .texOffs(64, 0).addBox(-55.8277F, -8.6000F, -8.5153F, 14.0000F, 1.4000F, 8.6653F)
            .texOffs(64, 0).addBox(-55.8277F, -8.6000F, 0.0000F, 14.0000F, 1.4000F, 8.6653F)
            .texOffs(0, 0).addBox(-42.9277F, -8.0000F, -8.0896F, 1.2000F, 3.8400F, 8.2396F)
            .texOffs(0, 0).addBox(-42.9277F, -8.0000F, 0.0000F, 1.2000F, 3.8400F, 8.2396F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -5.3600F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(65.2615F, -3.5000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_bowsprit = rootPart_3_propulsion.addOrReplaceChild("bowsprit", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-10.0000F, -1.0000F, -1.0000F, 10.2500F, 2.0000F, 2.0000F)
            .texOffs(48, 36).addBox(-20.0000F, -0.7500F, -0.7500F, 10.2500F, 1.5000F, 1.5000F)
            .texOffs(48, 36).addBox(-30.0000F, -0.7500F, -0.7500F, 10.2500F, 1.5000F, 1.5000F), PartPose.offsetAndRotation(-66.4615F, -15.7000F, 0.0000F, 0.0000F, 0.0000F, 0.4000F));
        PartDefinition rootPart_3_propulsion_2_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -16.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -32.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -48.0000F, -1.2500F, 2.5000F, 16.2500F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -64.0000F, -0.9500F, 1.9000F, 16.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -80.0000F, -0.9500F, 1.9000F, 16.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -96.0000F, -0.9500F, 1.9000F, 16.2500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -112.0000F, -0.7000F, 1.4000F, 16.2500F, 1.4000F)
            .texOffs(48, 36).addBox(-1.3000F, -100.8000F, -16.3200F, 1.3500F, 1.3500F, 11.0300F)
            .texOffs(48, 36).addBox(-1.3000F, -100.8000F, -5.4400F, 1.3500F, 1.3500F, 11.0300F)
            .texOffs(48, 36).addBox(-1.3000F, -100.8000F, 5.4400F, 1.3500F, 1.3500F, 11.0300F)
            .texOffs(0, 36).addBox(-3.2000F, -86.0000F, -3.2000F, 6.4000F, 2.2000F, 6.4000F), PartPose.offset(-22.0000F, -4.7600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_mast_0_0_yard_0 = rootPart_3_propulsion_2_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -24.0000F, 1.7000F, 1.6000F, 16.2000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -8.0000F, 1.7000F, 1.6000F, 16.2000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 8.0000F, 1.7000F, 1.6000F, 16.2000F), PartPose.offset(0.0000F, -80.6400F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1 = rootPart_3_propulsion.addOrReplaceChild("mast_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -14.5000F, -1.2500F, 2.5000F, 14.7500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -29.0000F, -1.2500F, 2.5000F, 14.7500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -43.5000F, -1.2500F, 2.5000F, 14.7500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -58.0000F, -1.2500F, 2.5000F, 14.7500F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -72.5000F, -0.9500F, 1.9000F, 14.7500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -87.0000F, -0.9500F, 1.9000F, 14.7500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -101.5000F, -0.9500F, 1.9000F, 14.7500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -116.0000F, -0.7000F, 1.4000F, 14.7500F, 1.4000F)
            .texOffs(0, 36).addBox(-3.2000F, -89.0000F, -3.2000F, 6.4000F, 2.2000F, 6.4000F), PartPose.offset(18.0000F, -4.7600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1_0_gaff_1 = rootPart_3_propulsion_3_mast_1.addOrReplaceChild("gaff_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.7000F, -0.7000F, 12.4667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(12.2667F, -0.7000F, -0.7000F, 12.4667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(24.5333F, -0.7000F, -0.7000F, 12.4667F, 1.4000F, 1.4000F), PartPose.offsetAndRotation(0.0000F, -78.8800F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition rootPart_3_propulsion_3_mast_1_1_boom_1 = rootPart_3_propulsion_3_mast_1.addOrReplaceChild("boom_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.8000F, -0.8000F, 13.3867F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(13.1867F, -0.8000F, -0.8000F, 13.3867F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(26.3733F, -0.8000F, -0.8000F, 13.3867F, 1.6000F, 1.6000F), PartPose.offset(0.0000F, -25.5200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.1962F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -30.3923F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -45.5885F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -60.7846F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -75.9808F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -91.1770F, -0.4000F, 0.8000F, 15.3462F, 0.8000F), PartPose.offsetAndRotation(-22.0000F, -9.1314F, -16.2972F, -0.1797F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.1962F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -30.3923F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -45.5885F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -60.7846F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -75.9808F, -0.4000F, 0.8000F, 15.3462F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -91.1770F, -0.4000F, 0.8000F, 15.3462F, 0.8000F), PartPose.offsetAndRotation(-22.0000F, -9.1314F, 16.2972F, 0.1797F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.3738F, -0.4000F, 0.8000F, 16.5238F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -32.7476F, -0.4000F, 0.8000F, 16.5238F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -49.1214F, -0.4000F, 0.8000F, 16.5238F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -65.4952F, -0.4000F, 0.8000F, 16.5238F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -81.8689F, -0.4000F, 0.8000F, 16.5238F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -98.2427F, -0.4000F, 0.8000F, 16.5238F, 0.8000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.0000F, 0.7143F));
        PartDefinition rootPart_4_rigging_3_shroud_L_1 = rootPart_4_rigging.addOrReplaceChild("shroud_L_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.8580F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.7160F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.5740F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.4320F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.2900F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -95.1480F, -0.4000F, 0.8000F, 16.0080F, 0.8000F), PartPose.offsetAndRotation(18.0000F, -8.8968F, -18.6456F, -0.1972F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_4_shroud_R_1 = rootPart_4_rigging.addOrReplaceChild("shroud_R_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.8580F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.7160F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -47.5740F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -63.4320F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -79.2900F, -0.4000F, 0.8000F, 16.0080F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -95.1480F, -0.4000F, 0.8000F, 16.0080F, 0.8000F), PartPose.offsetAndRotation(18.0000F, -8.8968F, 18.6456F, 0.1972F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-11.9631F, -4.7600F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(10.6338F, -4.7600F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-19.9385F, -4.7600F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(18.6092F, -4.7600F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(67.6615F, -23.9750F, -3.2000F, 2.0000F, 3.0000F, 2.0000F)
            .texOffs(0, 96).addBox(67.6615F, -23.9750F, 1.2000F, 2.0000F, 3.0000F, 2.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
