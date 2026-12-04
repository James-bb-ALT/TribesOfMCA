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

public final class NordicKarviModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "nordic_karvi"), "main");

    public NordicKarviModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3131F, -0.3000F, -0.6000F, 4.6261F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-37.5944F, -0.8131F, 0.0000F, 0.0000F, 0.0000F, 0.1589F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3379F, -0.3000F, -0.6000F, 4.6759F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-34.0140F, -0.1100F, 0.0000F, 0.0000F, 0.0000F, 0.2284F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3273F, -0.3000F, -0.8046F, 4.6546F, 2.0000F, 1.6092F), PartPose.offsetAndRotation(-30.4336F, 0.6724F, 0.0000F, 0.0000F, 0.0000F, 0.2018F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3181F, -0.3000F, -1.0740F, 4.6362F, 2.0000F, 2.1481F), PartPose.offsetAndRotation(-26.8531F, 1.3557F, 0.0000F, 0.0000F, 0.0000F, 0.1753F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3103F, -0.3000F, -1.3260F, 4.6206F, 2.0000F, 2.6521F), PartPose.offsetAndRotation(-23.2727F, 1.9418F, 0.0000F, 0.0000F, 0.0000F, 0.1492F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3039F, -0.3000F, -1.4000F, 4.6078F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-19.6923F, 2.4328F, 0.0000F, 0.0000F, 0.0000F, 0.1234F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2989F, -0.3000F, -1.4000F, 4.5977F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-16.1119F, 2.8311F, 0.0000F, 0.0000F, 0.0000F, 0.0982F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2951F, -0.3000F, -1.4000F, 4.5901F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-12.5315F, 3.1394F, 0.0000F, 0.0000F, 0.0000F, 0.0736F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2925F, -0.3000F, -1.4000F, 4.5849F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-8.9510F, 3.3612F, 0.0000F, 0.0000F, 0.0000F, 0.0501F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2909F, -0.3000F, -1.4000F, 4.5818F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-5.3706F, 3.5010F, 0.0000F, 0.0000F, 0.0000F, 0.0279F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2903F, -0.3000F, -1.4000F, 4.5805F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-1.7902F, 3.5655F, 0.0000F, 0.0000F, 0.0000F, 0.0081F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2903F, -0.3000F, -1.4000F, 4.5805F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(1.7902F, 3.5655F, 0.0000F, 0.0000F, 0.0000F, -0.0081F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2909F, -0.3000F, -1.4000F, 4.5818F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(5.3706F, 3.5010F, 0.0000F, 0.0000F, 0.0000F, -0.0279F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2925F, -0.3000F, -1.4000F, 4.5849F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(8.9510F, 3.3612F, 0.0000F, 0.0000F, 0.0000F, -0.0501F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2951F, -0.3000F, -1.4000F, 4.5901F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(12.5315F, 3.1394F, 0.0000F, 0.0000F, 0.0000F, -0.0736F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2989F, -0.3000F, -1.4000F, 4.5977F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(16.1119F, 2.8311F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3039F, -0.3000F, -1.4000F, 4.6078F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(19.6923F, 2.4328F, 0.0000F, 0.0000F, 0.0000F, -0.1234F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3103F, -0.3000F, -1.3260F, 4.6206F, 2.0000F, 2.6521F), PartPose.offsetAndRotation(23.2727F, 1.9418F, 0.0000F, 0.0000F, 0.0000F, -0.1492F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3181F, -0.3000F, -1.0740F, 4.6362F, 2.0000F, 2.1481F), PartPose.offsetAndRotation(26.8531F, 1.3557F, 0.0000F, 0.0000F, 0.0000F, -0.1753F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3273F, -0.3000F, -0.8046F, 4.6546F, 2.0000F, 1.6092F), PartPose.offsetAndRotation(30.4336F, 0.6724F, 0.0000F, 0.0000F, 0.0000F, -0.2018F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3379F, -0.3000F, -0.6000F, 4.6759F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(34.0140F, -0.1100F, 0.0000F, 0.0000F, 0.0000F, -0.2284F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.3131F, -0.3000F, -0.6000F, 4.6261F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(37.5944F, -0.8131F, 0.0000F, 0.0000F, 0.0000F, -0.1589F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3631F, -1.1500F, -0.4000F, 4.7261F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-37.5944F, -0.8131F, 0.0000F, 0.0000F, 0.0000F, 0.1589F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -0.8131F, -0.9580F, 0.0000F, 0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4852F, -1.3500F, 0.0000F, 4.9704F, 1.6000F, 1.1040F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1435F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -0.8131F, 0.9580F, 0.0000F, -0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4852F, -1.3500F, -1.1040F, 4.9704F, 1.6000F, 1.1040F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1435F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3879F, -1.1500F, -1.5584F, 4.7759F, 1.5500F, 3.2668F), PartPose.offsetAndRotation(-34.0140F, -0.1100F, 0.0000F, 0.0000F, 0.0000F, 0.2284F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -0.1100F, -2.6320F, 0.0000F, 0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4674F, -1.3500F, 0.0000F, 4.9349F, 1.6000F, 1.9410F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2085F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -0.1100F, 2.6320F, 0.0000F, -0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4674F, -1.3500F, -1.9410F, 4.9349F, 1.6000F, 1.9410F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2085F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3773F, -1.1500F, -3.1906F, 4.7546F, 1.5500F, 6.5311F), PartPose.offsetAndRotation(-30.4336F, 0.6724F, 0.0000F, 0.0000F, 0.0000F, 0.2018F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, 0.6724F, -4.2200F, 0.0000F, 0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4495F, -1.3500F, 0.0000F, 4.8991F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1857F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, 0.6724F, 4.2200F, 0.0000F, -0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4495F, -1.3500F, -2.5500F, 4.8991F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1857F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3681F, -1.1500F, -4.7344F, 4.7362F, 1.5500F, 9.6187F), PartPose.offsetAndRotation(-26.8531F, 1.3557F, 0.0000F, 0.0000F, 0.0000F, 0.1753F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, 1.3557F, -5.7169F, 0.0000F, 0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4315F, -1.3500F, 0.0000F, 4.8629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1627F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, 1.3557F, 5.7169F, 0.0000F, -0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4315F, -1.3500F, -2.5500F, 4.8629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1627F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3603F, -1.1500F, -6.1844F, 4.7206F, 1.5500F, 6.3344F)
            .texOffs(64, 0).addBox(-2.3603F, -1.1500F, 0.0000F, 4.7206F, 1.5500F, 6.3344F), PartPose.offsetAndRotation(-23.2727F, 1.9418F, 0.0000F, 0.0000F, 0.0000F, 0.1492F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, 1.9418F, -7.1169F, 0.0000F, 0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4132F, -1.3500F, 0.0000F, 4.8264F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1397F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, 1.9418F, 7.1169F, 0.0000F, -0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4132F, -1.3500F, -2.5500F, 4.8264F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1397F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3539F, -1.1500F, -7.5343F, 4.7078F, 1.5500F, 7.6843F)
            .texOffs(64, 0).addBox(-2.3539F, -1.1500F, 0.0000F, 4.7078F, 1.5500F, 7.6843F), PartPose.offsetAndRotation(-19.6923F, 2.4328F, 0.0000F, 0.0000F, 0.0000F, 0.1234F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, 2.4328F, -8.4126F, 0.0000F, 0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3948F, -1.3500F, 0.0000F, 4.7896F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1166F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, 2.4328F, 8.4126F, 0.0000F, -0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3948F, -1.3500F, -2.5500F, 4.7896F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1166F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3489F, -1.1500F, -8.7759F, 4.6977F, 1.5500F, 8.9259F)
            .texOffs(64, 0).addBox(-2.3489F, -1.1500F, 0.0000F, 4.6977F, 1.5500F, 8.9259F), PartPose.offsetAndRotation(-16.1119F, 2.8311F, 0.0000F, 0.0000F, 0.0000F, 0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, 2.8311F, -9.5948F, 0.0000F, 0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3762F, -1.3500F, 0.0000F, 4.7524F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, 2.8311F, 9.5948F, 0.0000F, -0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3762F, -1.3500F, -2.5500F, 4.7524F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3451F, -1.1500F, -9.8988F, 4.6901F, 1.5500F, 10.0488F)
            .texOffs(64, 0).addBox(-2.3451F, -1.1500F, 0.0000F, 4.6901F, 1.5500F, 10.0488F), PartPose.offsetAndRotation(-12.5315F, 3.1394F, 0.0000F, 0.0000F, 0.0000F, 0.0736F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, 3.1394F, -10.6512F, 0.0000F, 0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3574F, -1.3500F, 0.0000F, 4.7148F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0710F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, 3.1394F, 10.6512F, 0.0000F, -0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3574F, -1.3500F, -2.5500F, 4.7148F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0710F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3425F, -1.1500F, -10.8887F, 4.6849F, 1.5500F, 11.0387F)
            .texOffs(64, 0).addBox(-2.3425F, -1.1500F, 0.0000F, 4.6849F, 1.5500F, 11.0387F), PartPose.offsetAndRotation(-8.9510F, 3.3612F, 0.0000F, 0.0000F, 0.0000F, 0.0501F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, 3.3612F, -11.5642F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3384F, -1.3500F, 0.0000F, 4.6767F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0488F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, 3.3612F, 11.5642F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3384F, -1.3500F, -2.5500F, 4.6767F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0488F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3409F, -1.1500F, -11.7247F, 4.6818F, 1.5500F, 11.8747F)
            .texOffs(64, 0).addBox(-2.3409F, -1.1500F, 0.0000F, 4.6818F, 1.5500F, 11.8747F), PartPose.offsetAndRotation(-5.3706F, 3.5010F, 0.0000F, 0.0000F, 0.0000F, 0.0279F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, 3.5010F, -12.3049F, 0.0000F, 0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3191F, -1.3500F, 0.0000F, 4.6382F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0275F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, 3.5010F, 12.3049F, 0.0000F, -0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3191F, -1.3500F, -2.5500F, 4.6382F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0275F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, -12.3702F, 4.6805F, 1.5500F, 8.3968F)
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, -4.1234F, 4.6805F, 1.5500F, 8.3968F)
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, 4.1234F, 4.6805F, 1.5500F, 8.3968F), PartPose.offsetAndRotation(-1.7902F, 3.5655F, 0.0000F, 0.0000F, 0.0000F, 0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, 3.5655F, -12.8042F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.2989F, -1.3500F, 0.0000F, 4.5978F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, 3.5655F, 12.8042F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.2989F, -1.3500F, -2.5500F, 4.5978F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, -12.3702F, 4.6805F, 1.5500F, 8.3968F)
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, -4.1234F, 4.6805F, 1.5500F, 8.3968F)
            .texOffs(64, 0).addBox(-2.3403F, -1.1500F, 4.1234F, 4.6805F, 1.5500F, 8.3968F), PartPose.offsetAndRotation(1.7902F, 3.5655F, 0.0000F, 0.0000F, 0.0000F, -0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, 3.5655F, -12.8042F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.2989F, -1.3500F, 0.0000F, 4.5978F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, 3.5655F, 12.8042F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.2989F, -1.3500F, -2.5500F, 4.5978F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0081F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3409F, -1.1500F, -11.7247F, 4.6818F, 1.5500F, 11.8747F)
            .texOffs(64, 0).addBox(-2.3409F, -1.1500F, 0.0000F, 4.6818F, 1.5500F, 11.8747F), PartPose.offsetAndRotation(5.3706F, 3.5010F, 0.0000F, 0.0000F, 0.0000F, -0.0279F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, 3.5010F, -12.3049F, 0.0000F, -0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3191F, -1.3500F, 0.0000F, 4.6382F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0275F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, 3.5010F, 12.3049F, 0.0000F, 0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3191F, -1.3500F, -2.5500F, 4.6382F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0275F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3425F, -1.1500F, -10.8887F, 4.6849F, 1.5500F, 11.0387F)
            .texOffs(64, 0).addBox(-2.3425F, -1.1500F, 0.0000F, 4.6849F, 1.5500F, 11.0387F), PartPose.offsetAndRotation(8.9510F, 3.3612F, 0.0000F, 0.0000F, 0.0000F, -0.0501F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, 3.3612F, -11.5642F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3384F, -1.3500F, 0.0000F, 4.6767F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0488F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, 3.3612F, 11.5642F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3384F, -1.3500F, -2.5500F, 4.6767F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0488F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3451F, -1.1500F, -9.8988F, 4.6901F, 1.5500F, 10.0488F)
            .texOffs(64, 0).addBox(-2.3451F, -1.1500F, 0.0000F, 4.6901F, 1.5500F, 10.0488F), PartPose.offsetAndRotation(12.5315F, 3.1394F, 0.0000F, 0.0000F, 0.0000F, -0.0736F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, 3.1394F, -10.6512F, 0.0000F, -0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3574F, -1.3500F, 0.0000F, 4.7148F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0710F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, 3.1394F, 10.6512F, 0.0000F, 0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3574F, -1.3500F, -2.5500F, 4.7148F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0710F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3489F, -1.1500F, -8.7759F, 4.6977F, 1.5500F, 8.9259F)
            .texOffs(64, 0).addBox(-2.3489F, -1.1500F, 0.0000F, 4.6977F, 1.5500F, 8.9259F), PartPose.offsetAndRotation(16.1119F, 2.8311F, 0.0000F, 0.0000F, 0.0000F, -0.0982F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, 2.8311F, -9.5948F, 0.0000F, -0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3762F, -1.3500F, 0.0000F, 4.7524F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, 2.8311F, 9.5948F, 0.0000F, 0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3762F, -1.3500F, -2.5500F, 4.7524F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3539F, -1.1500F, -7.5343F, 4.7078F, 1.5500F, 7.6843F)
            .texOffs(64, 0).addBox(-2.3539F, -1.1500F, 0.0000F, 4.7078F, 1.5500F, 7.6843F), PartPose.offsetAndRotation(19.6923F, 2.4328F, 0.0000F, 0.0000F, 0.0000F, -0.1234F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, 2.4328F, -8.4126F, 0.0000F, -0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3948F, -1.3500F, 0.0000F, 4.7896F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1166F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, 2.4328F, 8.4126F, 0.0000F, 0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3948F, -1.3500F, -2.5500F, 4.7896F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1166F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3603F, -1.1500F, -6.1844F, 4.7206F, 1.5500F, 6.3344F)
            .texOffs(64, 0).addBox(-2.3603F, -1.1500F, 0.0000F, 4.7206F, 1.5500F, 6.3344F), PartPose.offsetAndRotation(23.2727F, 1.9418F, 0.0000F, 0.0000F, 0.0000F, -0.1492F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, 1.9418F, -7.1169F, 0.0000F, -0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4132F, -1.3500F, 0.0000F, 4.8264F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1397F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, 1.9418F, 7.1169F, 0.0000F, 0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4132F, -1.3500F, -2.5500F, 4.8264F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1397F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3681F, -1.1500F, -4.7344F, 4.7362F, 1.5500F, 9.6187F), PartPose.offsetAndRotation(26.8531F, 1.3557F, 0.0000F, 0.0000F, 0.0000F, -0.1753F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, 1.3557F, -5.7169F, 0.0000F, -0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4315F, -1.3500F, 0.0000F, 4.8629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1627F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, 1.3557F, 5.7169F, 0.0000F, 0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4315F, -1.3500F, -2.5500F, 4.8629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1627F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3773F, -1.1500F, -3.1906F, 4.7546F, 1.5500F, 6.5311F), PartPose.offsetAndRotation(30.4336F, 0.6724F, 0.0000F, 0.0000F, 0.0000F, -0.2018F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, 0.6724F, -4.2200F, 0.0000F, -0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4495F, -1.3500F, 0.0000F, 4.8991F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1857F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, 0.6724F, 4.2200F, 0.0000F, 0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4495F, -1.3500F, -2.5500F, 4.8991F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1857F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3879F, -1.1500F, -1.5584F, 4.7759F, 1.5500F, 3.2668F), PartPose.offsetAndRotation(34.0140F, -0.1100F, 0.0000F, 0.0000F, 0.0000F, -0.2284F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -0.1100F, -2.6320F, 0.0000F, -0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4674F, -1.3500F, 0.0000F, 4.9349F, 1.6000F, 1.9410F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2085F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -0.1100F, 2.6320F, 0.0000F, 0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4674F, -1.3500F, -1.9410F, 4.9349F, 1.6000F, 1.9410F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2085F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.3631F, -1.1500F, -0.4000F, 4.7261F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(37.5944F, -0.8131F, 0.0000F, 0.0000F, 0.0000F, -0.1589F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -0.8131F, -0.9580F, 0.0000F, -0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4852F, -1.3500F, 0.0000F, 4.9704F, 1.6000F, 1.1040F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1435F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -0.8131F, 0.9580F, 0.0000F, 0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.4852F, -1.3500F, -1.1040F, 4.9704F, 1.6000F, 1.1040F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1435F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-27.7438F, -8.3272F, -7.7330F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(6.9146F, -3.5840F, -13.5028F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(24.2438F, -7.4560F, -7.7330F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -11.8223F, -1.3508F, 0.0000F, 0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2572F, -3.7864F, 0.0000F, 4.7645F, 7.5728F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4017F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -4.6995F, -1.2080F, 0.0000F, 0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2352F, -3.9614F, 0.0000F, 4.7204F, 7.9228F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2351F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -10.1589F, -3.1189F, 0.0000F, 0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4862F, -3.4663F, 0.0000F, 4.9724F, 6.9326F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3875F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -3.6763F, -2.8820F, 0.0000F, 0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4674F, -3.6413F, 0.0000F, 4.9349F, 7.2826F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2715F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -8.6245F, -4.7897F, 0.0000F, 0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4652F, -3.2156F, 0.0000F, 4.9303F, 6.4312F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3529F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -2.6433F, -4.4700F, 0.0000F, 0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4495F, -3.3906F, 0.0000F, 4.8991F, 6.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2440F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -7.2636F, -6.3586F, 0.0000F, 0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4442F, -2.9897F, 0.0000F, 4.8884F, 5.9795F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3167F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -1.7341F, -5.9669F, 0.0000F, 0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4315F, -3.1647F, 0.0000F, 4.8629F, 6.3295F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2160F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -6.0757F, -7.8199F, 0.0000F, 0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4233F, -2.7892F, 0.0000F, 4.8466F, 5.5783F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2789F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -0.9474F, -7.3669F, 0.0000F, 0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4132F, -2.9642F, 0.0000F, 4.8264F, 5.9283F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1875F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -5.0604F, -9.1667F, 0.0000F, 0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4024F, -2.6144F, 0.0000F, 4.8049F, 5.2288F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2395F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -0.2816F, -8.6626F, 0.0000F, 0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3948F, -2.7894F, 0.0000F, 4.7896F, 5.5788F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1585F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, -4.2170F, -10.3899F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3817F, -2.4660F, 0.0000F, 4.7633F, 4.9321F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1986F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, 0.2651F, -9.8448F, 0.0000F, 0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3762F, -2.6410F, 0.0000F, 4.7524F, 5.2821F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1292F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, -3.5449F, -11.4777F, 0.0000F, 0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3610F, -2.3448F, 0.0000F, 4.7220F, 4.6896F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1563F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, 0.6947F, -10.9012F, 0.0000F, 0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3574F, -2.5198F, 0.0000F, 4.7148F, 5.0396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0997F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, -3.0432F, -12.4129F, 0.0000F, 0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3404F, -2.2515F, 0.0000F, 4.6808F, 4.5029F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1127F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, 1.0098F, -11.8142F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3384F, -2.4265F, 0.0000F, 4.6767F, 4.8529F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0702F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, -2.7107F, -13.1674F, 0.0000F, 0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3199F, -2.1872F, 0.0000F, 4.6399F, 4.3744F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0681F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, 1.2137F, -12.5549F, 0.0000F, 0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3191F, -2.3622F, 0.0000F, 4.6382F, 4.7244F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0410F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, -2.5458F, -13.6729F, 0.0000F, 0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2990F, -2.1538F, 0.0000F, 4.5981F, 4.3075F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0227F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, 1.3117F, -13.0542F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2989F, -2.3288F, 0.0000F, 4.5978F, 4.6575F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0130F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, -2.5396F, -13.6729F, 0.0000F, -0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2990F, -2.1517F, 0.0000F, 4.5981F, 4.3034F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0192F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, 1.3138F, -13.0542F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2989F, -2.3267F, 0.0000F, 4.5978F, 4.6534F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0118F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, -2.6797F, -13.1674F, 0.0000F, -0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_24_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3199F, -2.1769F, 0.0000F, 4.6399F, 4.3538F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0579F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, 1.2241F, -12.5549F, 0.0000F, -0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_25_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3191F, -2.3519F, 0.0000F, 4.6382F, 4.7038F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0376F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, -2.9626F, -12.4129F, 0.0000F, -0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_26_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3404F, -2.2246F, 0.0000F, 4.6808F, 4.4492F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0961F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, 1.0366F, -11.8142F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_27_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3384F, -2.3996F, 0.0000F, 4.6767F, 4.7992F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0646F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, -3.3899F, -11.4777F, 0.0000F, -0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_28_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3610F, -2.2931F, 0.0000F, 4.7220F, 4.5863F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1335F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, 0.7463F, -10.9012F, 0.0000F, -0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_29_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3574F, -2.4681F, 0.0000F, 4.7148F, 4.9363F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0920F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, -3.9629F, -10.3899F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_30_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3817F, -2.3813F, 0.0000F, 4.7633F, 4.7627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1700F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, 0.3498F, -9.8448F, 0.0000F, -0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_31_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3762F, -2.5563F, 0.0000F, 4.7524F, 5.1127F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1195F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -4.6823F, -9.1667F, 0.0000F, -0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_32_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4024F, -2.4884F, 0.0000F, 4.8049F, 4.9767F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2054F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -0.1555F, -8.6626F, 0.0000F, -0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_33_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3948F, -2.6634F, 0.0000F, 4.7896F, 5.3267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -5.5488F, -7.8199F, 0.0000F, -0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_34_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4233F, -2.6136F, 0.0000F, 4.8466F, 5.2271F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2397F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -0.7717F, -7.3669F, 0.0000F, -0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_35_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4132F, -2.7886F, 0.0000F, 4.8264F, 5.5771F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1739F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -6.5631F, -6.3586F, 0.0000F, -0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_36_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4442F, -2.7563F, 0.0000F, 4.8884F, 5.5126F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2729F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -1.5006F, -5.9669F, 0.0000F, -0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_37_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4315F, -2.9313F, 0.0000F, 4.8629F, 5.8626F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2006F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -7.7257F, -4.7897F, 0.0000F, -0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_38_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4652F, -2.9160F, 0.0000F, 4.9303F, 5.8320F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3049F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -2.3437F, -4.4700F, 0.0000F, -0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_39_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4495F, -3.0910F, 0.0000F, 4.8991F, 6.1820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2270F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -9.0370F, -3.1189F, 0.0000F, -0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_40_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4862F, -3.0923F, 0.0000F, 4.9724F, 6.1847F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3357F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -3.3023F, -2.8820F, 0.0000F, -0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_41_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4674F, -3.2673F, 0.0000F, 4.9349F, 6.5347F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2529F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -10.4524F, -1.3508F, 0.0000F, -0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_42_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5072F, -3.3298F, 0.0000F, 4.7645F, 6.6596F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3455F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -4.2429F, -1.2080F, 0.0000F, -0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_43_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4852F, -3.5048F, 0.0000F, 4.7204F, 7.0096F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2143F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-27.7438F, -8.3272F, 7.1830F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(6.9146F, -3.5840F, 12.9528F, 3.5000F, 3.5000F, 0.5500F)
            .texOffs(0, 96).addBox(24.2438F, -7.4560F, 7.1830F, 3.5000F, 3.5000F, 0.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -11.8223F, 1.3508F, 0.0000F, -0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2572F, -3.7864F, -1.4080F, 4.7645F, 7.5728F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4017F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -4.6995F, 1.2080F, 0.0000F, -0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2352F, -3.9614F, -1.4080F, 4.7204F, 7.9228F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2351F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -10.1589F, 3.1189F, 0.0000F, -0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4862F, -3.4663F, -1.4500F, 4.9724F, 6.9326F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3875F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -3.6763F, 2.8820F, 0.0000F, -0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4674F, -3.6413F, -1.4500F, 4.9349F, 7.2826F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2715F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -8.6245F, 4.7897F, 0.0000F, -0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4652F, -3.2156F, -1.4500F, 4.9303F, 6.4312F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3529F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -2.6433F, 4.4700F, 0.0000F, -0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4495F, -3.3906F, -1.4500F, 4.8991F, 6.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2440F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -7.2636F, 6.3586F, 0.0000F, -0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4442F, -2.9897F, -1.4500F, 4.8884F, 5.9795F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3167F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -1.7341F, 5.9669F, 0.0000F, -0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4315F, -3.1647F, -1.4500F, 4.8629F, 6.3295F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2160F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -6.0757F, 7.8199F, 0.0000F, -0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4233F, -2.7892F, -1.4500F, 4.8466F, 5.5783F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2789F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -0.9474F, 7.3669F, 0.0000F, -0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4132F, -2.9642F, -1.4500F, 4.8264F, 5.9283F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1875F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -5.0604F, 9.1667F, 0.0000F, -0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4024F, -2.6144F, -1.4500F, 4.8049F, 5.2288F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2395F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -0.2816F, 8.6626F, 0.0000F, -0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3948F, -2.7894F, -1.4500F, 4.7896F, 5.5788F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1585F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, -4.2170F, 10.3899F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3817F, -2.4660F, -1.4500F, 4.7633F, 4.9321F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1986F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, 0.2651F, 9.8448F, 0.0000F, -0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3762F, -2.6410F, -1.4500F, 4.7524F, 5.2821F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1292F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, -3.5449F, 11.4777F, 0.0000F, -0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3610F, -2.3448F, -1.4500F, 4.7220F, 4.6896F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1563F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, 0.6947F, 10.9012F, 0.0000F, -0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3574F, -2.5198F, -1.4500F, 4.7148F, 5.0396F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0997F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, -3.0432F, 12.4129F, 0.0000F, -0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3404F, -2.2515F, -1.4500F, 4.6808F, 4.5029F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1127F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, 1.0098F, 11.8142F, 0.0000F, -0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3384F, -2.4265F, -1.4500F, 4.6767F, 4.8529F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0702F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, -2.7107F, 13.1674F, 0.0000F, -0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3199F, -2.1872F, -1.4500F, 4.6399F, 4.3744F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0681F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, 1.2137F, 12.5549F, 0.0000F, -0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3191F, -2.3622F, -1.4500F, 4.6382F, 4.7244F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0410F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, -2.5458F, 13.6729F, 0.0000F, -0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2990F, -2.1538F, -1.4500F, 4.5981F, 4.3075F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0227F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, 1.3117F, 13.0542F, 0.0000F, -0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2989F, -2.3288F, -1.4500F, 4.5978F, 4.6575F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0130F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, -2.5396F, 13.6729F, 0.0000F, 0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.2990F, -2.1517F, -1.4500F, 4.5981F, 4.3034F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0192F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, 1.3138F, 13.0542F, 0.0000F, 0.0983F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.2989F, -2.3267F, -1.4500F, 4.5978F, 4.6534F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0118F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, -2.6797F, 13.1674F, 0.0000F, 0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3199F, -2.1769F, -1.4500F, 4.6399F, 4.3538F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0579F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, 1.2241F, 12.5549F, 0.0000F, 0.1784F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3191F, -2.3519F, -1.4500F, 4.6382F, 4.7038F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0376F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, -2.9626F, 12.4129F, 0.0000F, 0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_26_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3404F, -2.2246F, -1.4500F, 4.6808F, 4.4492F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0961F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, 1.0366F, 11.8142F, 0.0000F, 0.2294F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_27_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3384F, -2.3996F, -1.4500F, 4.6767F, 4.7992F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0646F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, -3.3899F, 11.4777F, 0.0000F, 0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_28_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3610F, -2.2931F, -1.4500F, 4.7220F, 4.5863F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1335F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, 0.7463F, 10.9012F, 0.0000F, 0.2697F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_29_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3574F, -2.4681F, -1.4500F, 4.7148F, 4.9363F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0920F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, -3.9629F, 10.3899F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.3817F, -2.3813F, -1.4500F, 4.7633F, 4.7627F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1700F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, 0.3498F, 9.8448F, 0.0000F, 0.3039F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3762F, -2.5563F, -1.4500F, 4.7524F, 5.1127F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1195F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -4.6823F, 9.1667F, 0.0000F, 0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_32_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4024F, -2.4884F, -1.4500F, 4.8049F, 4.9767F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2054F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -0.1555F, 8.6626F, 0.0000F, 0.3338F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_33_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.3948F, -2.6634F, -1.4500F, 4.7896F, 5.3267F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -5.5488F, 7.8199F, 0.0000F, 0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_34_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4233F, -2.6136F, -1.4500F, 4.8466F, 5.2271F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2397F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -0.7717F, 7.3669F, 0.0000F, 0.3605F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_35_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4132F, -2.7886F, -1.4500F, 4.8264F, 5.5771F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1739F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -6.5631F, 6.3586F, 0.0000F, 0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4442F, -2.7563F, -1.4500F, 4.8884F, 5.5126F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2729F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -1.5006F, 5.9669F, 0.0000F, 0.3848F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4315F, -2.9313F, -1.4500F, 4.8629F, 5.8626F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2006F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -7.7257F, 4.7897F, 0.0000F, 0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_38_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4652F, -2.9160F, -1.4500F, 4.9303F, 5.8320F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3049F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -2.3437F, 4.4700F, 0.0000F, 0.4071F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_39_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4495F, -3.0910F, -1.4500F, 4.8991F, 6.1820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2270F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -9.0370F, 3.1189F, 0.0000F, 0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_40_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.4862F, -3.0923F, -1.4500F, 4.9724F, 6.1847F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3357F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -3.3023F, 2.8820F, 0.0000F, 0.4277F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_41_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4674F, -3.2673F, -1.4500F, 4.9349F, 6.5347F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2529F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -10.4524F, 1.3508F, 0.0000F, 0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.5072F, -3.3298F, -1.4080F, 4.7645F, 6.6596F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3455F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -4.2429F, 1.2080F, 0.0000F, 0.4469F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-2.4852F, -3.5048F, -1.4080F, 4.7204F, 7.0096F, 1.4080F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2143F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-40.7846F, -17.3500F, -1.3500F, 2.8000F, 17.2500F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_post = rootPart_0_hull_4_bow.addOrReplaceChild("bow_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.4000F, -9.8000F, -1.0500F, 2.4000F, 11.2000F, 2.1000F)
            .texOffs(0, 96).addBox(-2.8000F, -13.2000F, -1.2000F, 3.8000F, 3.8000F, 2.4000F), PartPose.offsetAndRotation(-39.9846F, -14.7500F, 0.0000F, 0.0000F, 0.0000F, -0.2400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(37.9846F, -15.3500F, -1.3500F, 2.8000F, 15.2500F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_5_stern_0_stern_post = rootPart_0_hull_5_stern.addOrReplaceChild("stern_post", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.0000F, -8.5000F, -1.0000F, 2.2000F, 9.8000F, 2.0000F)
            .texOffs(0, 96).addBox(-0.4000F, -11.4000F, -1.1000F, 2.8000F, 3.2000F, 2.2000F), PartPose.offsetAndRotation(39.9846F, -12.7500F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-34.5140F, -2.0600F, -1.3409F, 1.0000F, 0.8500F, 2.8318F)
            .texOffs(0, 36).addBox(-27.3531F, -0.5943F, -4.5169F, 1.0000F, 0.8500F, 9.1837F)
            .texOffs(0, 36).addBox(-20.1923F, 0.4828F, -7.3168F, 1.0000F, 0.8500F, 7.4668F)
            .texOffs(0, 36).addBox(-20.1923F, 0.4828F, 0.0000F, 1.0000F, 0.8500F, 7.4668F)
            .texOffs(0, 36).addBox(-13.0315F, 1.1894F, -9.6813F, 1.0000F, 0.8500F, 9.8313F)
            .texOffs(0, 36).addBox(-13.0315F, 1.1894F, 0.0000F, 1.0000F, 0.8500F, 9.8313F)
            .texOffs(0, 36).addBox(-5.8706F, 1.5510F, -11.5072F, 1.0000F, 0.8500F, 11.6572F)
            .texOffs(0, 36).addBox(-5.8706F, 1.5510F, 0.0000F, 1.0000F, 0.8500F, 11.6572F)
            .texOffs(0, 36).addBox(1.2902F, 1.6155F, -12.1527F, 1.0000F, 0.8500F, 12.3027F)
            .texOffs(0, 36).addBox(1.2902F, 1.6155F, 0.0000F, 1.0000F, 0.8500F, 12.3027F)
            .texOffs(0, 36).addBox(8.4510F, 1.4112F, -10.6712F, 1.0000F, 0.8500F, 10.8212F)
            .texOffs(0, 36).addBox(8.4510F, 1.4112F, 0.0000F, 1.0000F, 0.8500F, 10.8212F)
            .texOffs(0, 36).addBox(15.6119F, 0.8811F, -8.5584F, 1.0000F, 0.8500F, 8.7084F)
            .texOffs(0, 36).addBox(15.6119F, 0.8811F, 0.0000F, 1.0000F, 0.8500F, 8.7084F)
            .texOffs(0, 36).addBox(22.7727F, -0.0082F, -5.9669F, 1.0000F, 0.8500F, 12.0839F)
            .texOffs(0, 36).addBox(29.9336F, -1.2776F, -2.9731F, 1.0000F, 0.8500F, 6.0961F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -16.3087F, 1.6508F, 0.0000F, -0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6572F, -0.7500F, -2.0500F, 5.3145F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4786F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.5944F, -16.3087F, -1.6508F, 0.0000F, 0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6572F, -0.7500F, 0.0000F, 5.3145F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4786F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -14.3252F, 3.4189F, 0.0000F, -0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6362F, -0.7500F, -2.0500F, 5.2724F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4429F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.0140F, -14.3252F, -3.4189F, 0.0000F, 0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6362F, -0.7500F, 0.0000F, 5.2724F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4429F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -12.5401F, 5.0897F, 0.0000F, -0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6152F, -0.7500F, -2.0500F, 5.2303F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4052F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.4336F, -12.5401F, -5.0897F, 0.0000F, 0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6152F, -0.7500F, 0.0000F, 5.2303F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.4052F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -10.9533F, 6.6586F, 0.0000F, -0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5942F, -0.7500F, -2.0500F, 5.1884F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3654F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-26.8531F, -10.9533F, -6.6586F, 0.0000F, 0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5942F, -0.7500F, 0.0000F, 5.1884F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3654F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -9.5649F, 8.1199F, 0.0000F, -0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5733F, -0.7500F, -2.0500F, 5.1466F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3234F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-23.2727F, -9.5649F, -8.1199F, 0.0000F, 0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5733F, -0.7500F, 0.0000F, 5.1466F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3234F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -8.3748F, 9.4667F, 0.0000F, -0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5524F, -0.7500F, -2.0500F, 5.1049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2792F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.6923F, -8.3748F, -9.4667F, 0.0000F, 0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5524F, -0.7500F, 0.0000F, 5.1049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2792F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, -7.3831F, 10.6899F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5317F, -0.7500F, -2.0500F, 5.0633F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2329F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.1119F, -7.3831F, -10.6899F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5317F, -0.7500F, 0.0000F, 5.0633F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2329F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, -6.5897F, 11.7777F, 0.0000F, -0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5110F, -0.7500F, -2.0500F, 5.0220F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1844F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-12.5315F, -6.5897F, -11.7777F, 0.0000F, 0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5110F, -0.7500F, 0.0000F, 5.0220F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1844F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, -5.9946F, 12.7129F, 0.0000F, -0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4904F, -0.7500F, -2.0500F, 4.9808F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1339F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.9510F, -5.9946F, -12.7129F, 0.0000F, 0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4904F, -0.7500F, 0.0000F, 4.9808F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1339F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, -5.5979F, 13.4674F, 0.0000F, -0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4699F, -0.7500F, -2.0500F, 4.9399F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0816F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.3706F, -5.5979F, -13.4674F, 0.0000F, 0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4699F, -0.7500F, 0.0000F, 4.9399F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0816F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, -5.3996F, 13.9729F, 0.0000F, -0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4490F, -0.7500F, -2.0500F, 4.8981F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0276F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7902F, -5.3996F, -13.9729F, 0.0000F, 0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4490F, -0.7500F, 0.0000F, 4.8981F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0276F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, -5.3913F, 13.9729F, 0.0000F, 0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4490F, -0.7500F, -2.0500F, 4.8981F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0230F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7902F, -5.3913F, -13.9729F, 0.0000F, -0.0990F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4490F, -0.7500F, 0.0000F, 4.8981F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0230F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, -5.5566F, 13.4674F, 0.0000F, 0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4699F, -0.7500F, -2.0500F, 4.9399F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0680F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3706F, -5.5566F, -13.4674F, 0.0000F, -0.1810F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4699F, -0.7500F, 0.0000F, 4.9399F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0680F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, -5.8872F, 12.7129F, 0.0000F, 0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4904F, -0.7500F, -2.0500F, 4.9808F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1118F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(8.9510F, -5.8872F, -12.7129F, 0.0000F, -0.2341F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.4904F, -0.7500F, 0.0000F, 4.9808F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1118F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, -6.3831F, 11.7777F, 0.0000F, 0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5110F, -0.7500F, -2.0500F, 5.0220F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1542F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(12.5315F, -6.3831F, -11.7777F, 0.0000F, -0.2767F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5110F, -0.7500F, 0.0000F, 5.0220F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1542F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, -7.0442F, 10.6899F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5317F, -0.7500F, -2.0500F, 5.0633F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1951F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(16.1119F, -7.0442F, -10.6899F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5317F, -0.7500F, 0.0000F, 5.0633F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1951F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -7.8707F, 9.4667F, 0.0000F, 0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5524F, -0.7500F, -2.0500F, 5.1049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2345F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(19.6923F, -7.8707F, -9.4667F, 0.0000F, -0.3452F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5524F, -0.7500F, 0.0000F, 5.1049F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2345F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -8.8624F, 8.1199F, 0.0000F, 0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5733F, -0.7500F, -2.0500F, 5.1466F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2724F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(23.2727F, -8.8624F, -8.1199F, 0.0000F, -0.3742F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5733F, -0.7500F, 0.0000F, 5.1466F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2724F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -10.0194F, 6.6586F, 0.0000F, 0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5942F, -0.7500F, -2.0500F, 5.1884F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3086F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(26.8531F, -10.0194F, -6.6586F, 0.0000F, -0.4007F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.5942F, -0.7500F, 0.0000F, 5.1884F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3086F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -11.3417F, 5.0897F, 0.0000F, 0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6152F, -0.7500F, -2.0500F, 5.2303F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3433F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(30.4336F, -11.3417F, -5.0897F, 0.0000F, -0.4252F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6152F, -0.7500F, 0.0000F, 5.2303F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3433F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -12.8293F, 3.4189F, 0.0000F, 0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_40_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6362F, -0.7500F, -2.0500F, 5.2724F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3764F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(34.0140F, -12.8293F, -3.4189F, 0.0000F, -0.4480F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_41_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6362F, -0.7500F, 0.0000F, 5.2724F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.3764F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -14.4822F, 1.6508F, 0.0000F, 0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_42_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6572F, -0.7500F, -2.0500F, 5.3145F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.4081F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(37.5944F, -14.4822F, -1.6508F, 0.0000F, -0.4693F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_43_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.6572F, -0.7500F, 0.0000F, 5.3145F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.4081F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-33.0831F, -3.0600F, -4.2702F, 7.7018F, 1.3500F, 8.6904F)
            .texOffs(64, 0).addBox(-25.7313F, -3.0600F, -7.1829F, 7.7018F, 1.3500F, 7.3329F)
            .texOffs(64, 0).addBox(-25.7313F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 7.3329F)
            .texOffs(64, 0).addBox(-18.3795F, -3.0600F, -9.6425F, 7.7018F, 1.3500F, 9.7925F)
            .texOffs(64, 0).addBox(-18.3795F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 9.7925F)
            .texOffs(64, 0).addBox(-11.0277F, -3.0600F, -11.5419F, 7.7018F, 1.3500F, 11.6919F)
            .texOffs(64, 0).addBox(-11.0277F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 11.6919F)
            .texOffs(64, 0).addBox(-3.6759F, -3.0600F, -12.5808F, 7.7018F, 1.3500F, 8.5372F)
            .texOffs(64, 0).addBox(-3.6759F, -3.0600F, -4.1936F, 7.7018F, 1.3500F, 8.5372F)
            .texOffs(64, 0).addBox(-3.6759F, -3.0600F, 4.1936F, 7.7018F, 1.3500F, 8.5372F)
            .texOffs(64, 0).addBox(3.6759F, -3.0600F, -11.5419F, 7.7018F, 1.3500F, 11.6919F)
            .texOffs(64, 0).addBox(3.6759F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 11.6919F)
            .texOffs(64, 0).addBox(11.0277F, -3.0600F, -9.6425F, 7.7018F, 1.3500F, 9.7925F)
            .texOffs(64, 0).addBox(11.0277F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 9.7925F)
            .texOffs(64, 0).addBox(18.3795F, -3.0600F, -7.1829F, 7.7018F, 1.3500F, 7.3329F)
            .texOffs(64, 0).addBox(18.3795F, -3.0600F, 0.0000F, 7.7018F, 1.3500F, 7.3329F)
            .texOffs(64, 0).addBox(25.7313F, -3.0600F, -4.2702F, 7.7018F, 1.3500F, 8.6904F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -3.6600F, -5.5569F, 12.0000F, 0.7000F, 11.1138F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-22.7677F, -4.6600F, -7.2695F, 3.0000F, 1.0000F, 7.4195F)
            .texOffs(64, 0).addBox(-22.7677F, -4.6600F, 0.0000F, 3.0000F, 1.0000F, 7.4195F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-8.5892F, -4.6600F, -11.3971F, 3.0000F, 1.0000F, 11.5471F)
            .texOffs(64, 0).addBox(-8.5892F, -4.6600F, 0.0000F, 3.0000F, 1.0000F, 11.5471F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(5.5892F, -4.6600F, -11.3971F, 3.0000F, 1.0000F, 11.5471F)
            .texOffs(64, 0).addBox(5.5892F, -4.6600F, 0.0000F, 3.0000F, 1.0000F, 11.5471F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(19.7677F, -4.6600F, -7.2695F, 3.0000F, 1.0000F, 7.4195F)
            .texOffs(64, 0).addBox(19.7677F, -4.6600F, 0.0000F, 3.0000F, 1.0000F, 7.4195F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-17.3292F, -7.8732F, -10.7213F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(-17.3292F, -7.8732F, 10.7213F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(0.0000F, -5.5500F, -14.4808F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(0.0000F, -5.5500F, 14.4808F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -13.5000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -21.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(17.3292F, -7.4860F, -10.7213F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 13.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 13.5000F, 2.8000F, 1.2000F, 8.0000F), PartPose.offsetAndRotation(17.3292F, -7.4860F, 10.7213F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(38.1846F, -2.2500F, 3.9366F));
        PartDefinition rootPart_3_propulsion_7_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -13.2000F, -1.2500F, 2.5000F, 13.4500F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -26.4000F, -1.2500F, 2.5000F, 13.4500F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -39.6000F, -0.9500F, 1.9000F, 13.4500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -52.8000F, -0.9500F, 1.9000F, 13.4500F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -66.0000F, -0.7000F, 1.4000F, 13.4500F, 1.4000F), PartPose.offset(-2.0000F, -3.0600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_7_mast_0_0_yard_0 = rootPart_3_propulsion_7_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -17.0000F, 1.7000F, 1.6000F, 11.5333F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -5.6667F, 1.7000F, 1.6000F, 11.5333F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 5.6667F, 1.7000F, 1.6000F, 11.5333F), PartPose.offset(0.0000F, -47.5200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -13.6675F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -27.3350F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -41.0024F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -54.6699F, -0.4000F, 0.8000F, 13.8175F, 0.8000F), PartPose.offsetAndRotation(-2.0000F, -5.4809F, -13.3334F, -0.2464F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -13.6675F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -27.3350F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -41.0024F, -0.4000F, 0.8000F, 13.8175F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -54.6699F, -0.4000F, 0.8000F, 13.8175F, 0.8000F), PartPose.offsetAndRotation(-2.0000F, -5.4809F, 13.3334F, 0.2464F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -14.1358F, -0.4000F, 0.8000F, 14.2858F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -28.2715F, -0.4000F, 0.8000F, 14.2858F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -42.4073F, -0.4000F, 0.8000F, 14.2858F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -56.5430F, -0.4000F, 0.8000F, 14.2858F, 0.8000F), PartPose.offsetAndRotation(-40.8846F, -17.4500F, 0.0000F, 0.0000F, 0.0000F, 0.7583F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-7.0892F, -3.0600F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(6.3015F, -3.0600F, 1.4000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
