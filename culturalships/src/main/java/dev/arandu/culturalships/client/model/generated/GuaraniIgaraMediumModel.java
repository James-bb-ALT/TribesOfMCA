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

public final class GuaraniIgaraMediumModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "guarani_igara_medium"), "main");

    public GuaraniIgaraMediumModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8788F, -0.3000F, -0.6000F, 5.7576F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-25.9487F, 1.1665F, 0.0000F, 0.0000F, 0.0000F, 0.1292F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8715F, -0.3000F, -0.6000F, 5.7430F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-21.2308F, 1.7162F, 0.0000F, 0.0000F, 0.0000F, 0.1028F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8660F, -0.3000F, -0.8688F, 5.7320F, 1.3500F, 1.7376F), PartPose.offsetAndRotation(-16.5128F, 2.1419F, 0.0000F, 0.0000F, 0.0000F, 0.0771F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8622F, -0.3000F, -1.1203F, 5.7244F, 1.3500F, 2.2407F), PartPose.offsetAndRotation(-11.7949F, 2.4480F, 0.0000F, 0.0000F, 0.0000F, 0.0525F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8600F, -0.3000F, -1.3204F, 5.7200F, 1.3500F, 2.6407F), PartPose.offsetAndRotation(-7.0769F, 2.6409F, 0.0000F, 0.0000F, 0.0000F, 0.0292F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8591F, -0.3000F, -1.4000F, 5.7181F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.3590F, 2.7299F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8591F, -0.3000F, -1.4000F, 5.7181F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.3590F, 2.7299F, 0.0000F, 0.0000F, 0.0000F, -0.0085F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8600F, -0.3000F, -1.3204F, 5.7200F, 1.3500F, 2.6407F), PartPose.offsetAndRotation(7.0769F, 2.6409F, 0.0000F, 0.0000F, 0.0000F, -0.0292F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8622F, -0.3000F, -1.1203F, 5.7244F, 1.3500F, 2.2407F), PartPose.offsetAndRotation(11.7949F, 2.4480F, 0.0000F, 0.0000F, 0.0000F, -0.0525F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8660F, -0.3000F, -0.8688F, 5.7320F, 1.3500F, 1.7376F), PartPose.offsetAndRotation(16.5128F, 2.1419F, 0.0000F, 0.0000F, 0.0000F, -0.0771F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8715F, -0.3000F, -0.6000F, 5.7430F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(21.2308F, 1.7162F, 0.0000F, 0.0000F, 0.0000F, -0.1028F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8788F, -0.3000F, -0.6000F, 5.7576F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(25.9487F, 1.1665F, 0.0000F, 0.0000F, 0.0000F, -0.1292F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9288F, -1.4000F, -0.4000F, 5.8576F, 1.8000F, 0.9500F), PartPose.offsetAndRotation(-25.9487F, 1.1665F, 0.0000F, 0.0000F, 0.0000F, 0.1292F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, 1.1665F, -1.0795F, 0.0000F, 0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0542F, -1.6000F, 0.0000F, 6.1085F, 1.8500F, 1.1648F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1194F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, 1.1665F, 1.0795F, 0.0000F, -0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0542F, -1.6000F, -1.1648F, 6.1085F, 1.8500F, 1.1648F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1194F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9215F, -1.4000F, -1.7315F, 5.8430F, 1.8000F, 3.6130F), PartPose.offsetAndRotation(-21.2308F, 1.7162F, 0.0000F, 0.0000F, 0.0000F, 0.1028F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, 1.7162F, -2.9360F, 0.0000F, 0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0167F, -1.6000F, 0.0000F, 6.0334F, 1.8500F, 2.0930F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, 1.7162F, 2.9360F, 0.0000F, -0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0167F, -1.6000F, -2.0930F, 6.0334F, 1.8500F, 2.0930F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9160F, -1.4000F, -3.4855F, 5.8320F, 1.8000F, 7.1210F), PartPose.offsetAndRotation(-16.5128F, 2.1419F, 0.0000F, 0.0000F, 0.0000F, 0.0771F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, 2.1419F, -4.5765F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9795F, -1.6000F, 0.0000F, 5.9589F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0734F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, 2.1419F, 4.5765F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9795F, -1.6000F, -2.7500F, 5.9589F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0734F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9122F, -1.4000F, -5.0126F, 5.8244F, 1.8000F, 10.1751F), PartPose.offsetAndRotation(-11.7949F, 2.4480F, 0.0000F, 0.0000F, 0.0000F, 0.0525F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, 2.4480F, -5.9741F, 0.0000F, 0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9427F, -1.6000F, 0.0000F, 5.8854F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, 2.4480F, 5.9741F, 0.0000F, -0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9427F, -1.6000F, -2.7500F, 5.8854F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9100F, -1.4000F, -6.2806F, 5.8200F, 1.8000F, 6.4306F)
            .texOffs(64, 0).addBox(-2.9100F, -1.4000F, 0.0000F, 5.8200F, 1.8000F, 6.4306F), PartPose.offsetAndRotation(-7.0769F, 2.6409F, 0.0000F, 0.0000F, 0.0000F, 0.0292F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, 2.6409F, -7.0854F, 0.0000F, 0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9068F, -1.6000F, 0.0000F, 5.8135F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0287F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, 2.6409F, 7.0854F, 0.0000F, -0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9068F, -1.6000F, -2.7500F, 5.8135F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0287F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9091F, -1.4000F, -7.2351F, 5.8181F, 1.8000F, 7.3851F)
            .texOffs(64, 0).addBox(-2.9091F, -1.4000F, 0.0000F, 5.8181F, 1.8000F, 7.3851F), PartPose.offsetAndRotation(-2.3590F, 2.7299F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, 2.7299F, -7.8102F, 0.0000F, 0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8719F, -1.6000F, 0.0000F, 5.7439F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, 2.7299F, 7.8102F, 0.0000F, -0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8719F, -1.6000F, -2.7500F, 5.7439F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9091F, -1.4000F, -7.2351F, 5.8181F, 1.8000F, 7.3851F)
            .texOffs(64, 0).addBox(-2.9091F, -1.4000F, 0.0000F, 5.8181F, 1.8000F, 7.3851F), PartPose.offsetAndRotation(2.3590F, 2.7299F, 0.0000F, 0.0000F, 0.0000F, -0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, 2.7299F, -7.8102F, 0.0000F, -0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8719F, -1.6000F, 0.0000F, 5.7439F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, 2.7299F, 7.8102F, 0.0000F, 0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8719F, -1.6000F, -2.7500F, 5.7439F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0085F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9100F, -1.4000F, -6.2806F, 5.8200F, 1.8000F, 6.4306F)
            .texOffs(64, 0).addBox(-2.9100F, -1.4000F, 0.0000F, 5.8200F, 1.8000F, 6.4306F), PartPose.offsetAndRotation(7.0769F, 2.6409F, 0.0000F, 0.0000F, 0.0000F, -0.0292F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, 2.6409F, -7.0854F, 0.0000F, -0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9068F, -1.6000F, 0.0000F, 5.8135F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0287F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, 2.6409F, 7.0854F, 0.0000F, 0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9068F, -1.6000F, -2.7500F, 5.8135F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0287F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9122F, -1.4000F, -5.0126F, 5.8244F, 1.8000F, 10.1751F), PartPose.offsetAndRotation(11.7949F, 2.4480F, 0.0000F, 0.0000F, 0.0000F, -0.0525F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, 2.4480F, -5.9741F, 0.0000F, -0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9427F, -1.6000F, 0.0000F, 5.8854F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0507F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, 2.4480F, 5.9741F, 0.0000F, 0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9427F, -1.6000F, -2.7500F, 5.8854F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0507F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9160F, -1.4000F, -3.4855F, 5.8320F, 1.8000F, 7.1210F), PartPose.offsetAndRotation(16.5128F, 2.1419F, 0.0000F, 0.0000F, 0.0000F, -0.0771F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, 2.1419F, -4.5765F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9795F, -1.6000F, 0.0000F, 5.9589F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0734F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, 2.1419F, 4.5765F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9795F, -1.6000F, -2.7500F, 5.9589F, 1.8500F, 2.7500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0734F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9215F, -1.4000F, -1.7315F, 5.8430F, 1.8000F, 3.6130F), PartPose.offsetAndRotation(21.2308F, 1.7162F, 0.0000F, 0.0000F, 0.0000F, -0.1028F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, 1.7162F, -2.9360F, 0.0000F, -0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0167F, -1.6000F, 0.0000F, 6.0334F, 1.8500F, 2.0930F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, 1.7162F, 2.9360F, 0.0000F, 0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0167F, -1.6000F, -2.0930F, 6.0334F, 1.8500F, 2.0930F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0964F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9288F, -1.4000F, -0.4000F, 5.8576F, 1.8000F, 0.9500F), PartPose.offsetAndRotation(25.9487F, 1.1665F, 0.0000F, 0.0000F, 0.0000F, -0.1292F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, 1.1665F, -1.0795F, 0.0000F, -0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0542F, -1.6000F, 0.0000F, 6.1085F, 1.8500F, 1.1648F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1194F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, 1.1665F, 1.0795F, 0.0000F, 0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.0542F, -1.6000F, -1.1648F, 6.1085F, 1.8500F, 1.1648F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1194F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -4.9365F, -1.4747F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8320F, -2.1510F, 0.0000F, 5.9140F, 4.3020F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2255F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -1.0845F, -1.3295F, 0.0000F, 0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8042F, -2.3260F, 0.0000F, 5.8585F, 4.6520F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1560F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -3.8616F, -3.4566F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0365F, -1.9759F, 0.0000F, 6.0730F, 3.9519F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1881F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -0.3597F, -3.1860F, 0.0000F, 0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0167F, -2.1509F, 0.0000F, 6.0334F, 4.3019F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1277F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -3.0052F, -5.1932F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -1.8323F, 0.0000F, 5.9847F, 3.6647F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1488F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, 0.2095F, -4.8265F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9795F, -2.0073F, 0.0000F, 5.9589F, 4.0147F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0989F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -2.3661F, -6.6589F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9499F, -1.7214F, 0.0000F, 5.8998F, 3.4428F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, 0.6266F, -6.2241F, 0.0000F, 0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9427F, -1.8964F, 0.0000F, 5.8854F, 3.7928F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0699F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -1.9429F, -7.8123F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9098F, -1.6446F, 0.0000F, 5.8195F, 3.2892F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0654F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, 0.8963F, -7.3354F, 0.0000F, 0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9068F, -1.8196F, 0.0000F, 5.8135F, 3.6392F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0410F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -1.7331F, -8.5560F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8724F, -1.6044F, 0.0000F, 5.7447F, 3.2087F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0219F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, 1.0256F, -8.0602F, 0.0000F, 0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8719F, -1.7794F, 0.0000F, 5.7439F, 3.5587F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -1.7175F, -8.5560F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8724F, -1.5992F, 0.0000F, 5.7447F, 3.1983F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0153F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, 1.0308F, -8.0602F, 0.0000F, -0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8719F, -1.7742F, 0.0000F, 5.7439F, 3.5483F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0107F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -1.8648F, -7.8123F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9098F, -1.6186F, 0.0000F, 5.8195F, 3.2371F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0460F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, 0.9223F, -7.3354F, 0.0000F, -0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9068F, -1.7936F, 0.0000F, 5.8135F, 3.5871F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0345F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -2.1630F, -6.6589F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9499F, -1.6537F, 0.0000F, 5.8998F, 3.3073F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0763F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, 0.6944F, -6.2241F, 0.0000F, -0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9427F, -1.8287F, 0.0000F, 5.8854F, 3.6573F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0593F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -2.6145F, -5.1932F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -1.7021F, 0.0000F, 5.9847F, 3.4043F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1057F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, 0.3397F, -4.8265F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9795F, -1.8771F, 0.0000F, 5.9589F, 3.7543F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0843F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -3.2209F, -3.4566F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0365F, -1.7624F, 0.0000F, 6.0730F, 3.5248F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1341F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -0.1462F, -3.1860F, 0.0000F, -0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0167F, -1.9374F, 0.0000F, 6.0334F, 3.8748F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1093F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -3.9834F, -1.4747F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0820F, -1.8333F, 0.0000F, 5.9140F, 3.6666F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1614F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -0.7668F, -1.3295F, 0.0000F, -0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0542F, -2.0083F, 0.0000F, 5.8585F, 4.0166F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1340F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -4.9365F, 1.4747F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8320F, -2.1510F, -1.5295F, 5.9140F, 4.3020F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2255F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -1.0845F, 1.3295F, 0.0000F, -0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8042F, -2.3260F, -1.5295F, 5.8585F, 4.6520F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1560F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -3.8616F, 3.4566F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0365F, -1.9759F, -1.6500F, 6.0730F, 3.9519F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1881F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -0.3597F, 3.1860F, 0.0000F, -0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0167F, -2.1509F, -1.6500F, 6.0334F, 4.3019F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1277F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -3.0052F, 5.1932F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -1.8323F, -1.6500F, 5.9847F, 3.6647F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1488F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, 0.2095F, 4.8265F, 0.0000F, -0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9795F, -2.0073F, -1.6500F, 5.9589F, 4.0147F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0989F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -2.3661F, 6.6589F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9499F, -1.7214F, -1.6500F, 5.8998F, 3.4428F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, 0.6266F, 6.2241F, 0.0000F, -0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9427F, -1.8964F, -1.6500F, 5.8854F, 3.7928F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0699F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -1.9429F, 7.8123F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9098F, -1.6446F, -1.6500F, 5.8195F, 3.2892F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0654F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, 0.8963F, 7.3354F, 0.0000F, -0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9068F, -1.8196F, -1.6500F, 5.8135F, 3.6392F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0410F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -1.7331F, 8.5560F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8724F, -1.6044F, -1.6500F, 5.7447F, 3.2087F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0219F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, 1.0256F, 8.0602F, 0.0000F, -0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8719F, -1.7794F, -1.6500F, 5.7439F, 3.5587F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0129F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -1.7175F, 8.5560F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8724F, -1.5992F, -1.6500F, 5.7447F, 3.1983F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0153F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, 1.0308F, 8.0602F, 0.0000F, 0.1045F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8719F, -1.7742F, -1.6500F, 5.7439F, 3.5483F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0107F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -1.8648F, 7.8123F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9098F, -1.6186F, -1.6500F, 5.8195F, 3.2371F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0460F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, 0.9223F, 7.3354F, 0.0000F, 0.1996F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9068F, -1.7936F, -1.6500F, 5.8135F, 3.5871F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0345F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -2.1630F, 6.6589F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9499F, -1.6537F, -1.6500F, 5.8998F, 3.3073F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0763F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, 0.6944F, 6.2241F, 0.0000F, 0.2626F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9427F, -1.8287F, -1.6500F, 5.8854F, 3.6573F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0593F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -2.6145F, 5.1932F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9923F, -1.7021F, -1.6500F, 5.9847F, 3.4043F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1057F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, 0.3397F, 4.8265F, 0.0000F, 0.3130F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9795F, -1.8771F, -1.6500F, 5.9589F, 3.7543F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0843F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -3.2209F, 3.4566F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0365F, -1.7624F, -1.6500F, 6.0730F, 3.5248F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1341F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -0.1462F, 3.1860F, 0.0000F, 0.3559F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0167F, -1.9374F, -1.6500F, 6.0334F, 3.8748F, 1.6500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1093F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -3.9834F, 1.4747F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0820F, -1.8333F, -1.5295F, 5.9140F, 3.6666F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1614F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -0.7668F, 1.3295F, 0.0000F, 0.3936F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0542F, -2.0083F, -1.5295F, 5.8585F, 4.0166F, 1.5295F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1340F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-30.1077F, -8.2750F, -1.6000F, 3.0000F, 9.5350F, 3.2000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_rake = rootPart_0_hull_4_bow.addOrReplaceChild("bow_rake", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.2000F, -2.0000F, -1.1000F, 2.8000F, 2.4000F, 2.2000F), PartPose.offsetAndRotation(-29.6077F, -7.4750F, 0.0000F, 0.0000F, 0.0000F, -0.3000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 36).addBox(27.2077F, -6.7750F, -1.6500F, 2.8000F, 8.0350F, 3.3000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-21.7308F, -0.4838F, -1.4840F, 1.0000F, 0.8500F, 3.1180F)
            .texOffs(0, 36).addBox(-12.2949F, 0.2480F, -4.7651F, 1.0000F, 0.8500F, 9.6801F)
            .texOffs(0, 36).addBox(-2.8590F, 0.5299F, -6.9876F, 1.0000F, 0.8500F, 14.1253F)
            .texOffs(0, 36).addBox(6.5769F, 0.4409F, -6.0331F, 1.0000F, 0.8500F, 12.2162F)
            .texOffs(0, 36).addBox(16.0128F, -0.0581F, -3.2380F, 1.0000F, 0.8500F, 6.6260F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -7.7875F, 1.7747F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2320F, -0.7500F, -2.2500F, 6.4640F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2602F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.9487F, -7.7875F, -1.7747F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2320F, -0.7500F, 0.0000F, 6.4640F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2602F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -6.5375F, 3.7566F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1865F, -0.7500F, -2.2500F, 6.3730F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2182F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -6.5375F, -3.7566F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1865F, -0.7500F, 0.0000F, 6.3730F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2182F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -5.4375F, 3.8766F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2828F, -0.4500F, -0.5000F, 4.5657F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2182F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-21.2308F, -5.4375F, -3.8766F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2828F, -0.4500F, 0.0000F, 4.5657F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2182F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -5.5375F, 5.4932F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1423F, -0.7500F, -2.2500F, 6.2847F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1738F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -5.5375F, -5.4932F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1423F, -0.7500F, 0.0000F, 6.2847F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1738F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -4.4375F, 5.6132F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2431F, -0.4500F, -0.5000F, 4.4862F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1738F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.5128F, -4.4375F, -5.6132F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2431F, -0.4500F, 0.0000F, 4.4862F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1738F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -4.7875F, 6.9589F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0999F, -0.7500F, -2.2500F, 6.1998F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1269F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -4.7875F, -6.9589F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0999F, -0.7500F, 0.0000F, 6.1998F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1269F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -3.6875F, 7.0789F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2049F, -0.4500F, -0.5000F, 4.4098F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1269F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.7949F, -3.6875F, -7.0789F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2049F, -0.4500F, 0.0000F, 4.4098F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1269F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -4.2875F, 8.1123F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0598F, -0.7500F, -2.2500F, 6.1195F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -4.2875F, -8.1123F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0598F, -0.7500F, 0.0000F, 6.1195F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -3.1875F, 8.2323F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1688F, -0.4500F, -0.5000F, 4.3376F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.0769F, -3.1875F, -8.2323F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1688F, -0.4500F, 0.0000F, 4.3376F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -4.0375F, 8.8560F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0224F, -0.7500F, -2.2500F, 6.0447F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0263F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -4.0375F, -8.8560F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0224F, -0.7500F, 0.0000F, 6.0447F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0263F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -2.9375F, 8.9760F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1351F, -0.4500F, -0.5000F, 4.2702F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0263F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3590F, -2.9375F, -8.9760F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1351F, -0.4500F, 0.0000F, 4.2702F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0263F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -4.0167F, 8.8560F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0224F, -0.7500F, -2.2500F, 6.0447F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -4.0167F, -8.8560F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0224F, -0.7500F, 0.0000F, 6.0447F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -2.9167F, 8.9760F, 0.0000F, 0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1351F, -0.4500F, -0.5000F, 4.2702F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3590F, -2.9167F, -8.9760F, 0.0000F, -0.1063F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1351F, -0.4500F, 0.0000F, 4.2702F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -4.1833F, 8.1123F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0598F, -0.7500F, -2.2500F, 6.1195F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0518F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -4.1833F, -8.1123F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0598F, -0.7500F, 0.0000F, 6.1195F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0518F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -3.0833F, 8.2323F, 0.0000F, 0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1688F, -0.4500F, -0.5000F, 4.3376F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0518F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(7.0769F, -3.0833F, -8.2323F, 0.0000F, -0.2057F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1688F, -0.4500F, 0.0000F, 4.3376F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0518F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -4.5167F, 6.9589F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0999F, -0.7500F, -2.2500F, 6.1998F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0848F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -4.5167F, -6.9589F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0999F, -0.7500F, 0.0000F, 6.1998F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0848F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -3.4167F, 7.0789F, 0.0000F, 0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2049F, -0.4500F, -0.5000F, 4.4098F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0848F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(11.7949F, -3.4167F, -7.0789F, 0.0000F, -0.2733F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2049F, -0.4500F, 0.0000F, 4.4098F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0848F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -5.0167F, 5.4932F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1423F, -0.7500F, -2.2500F, 6.2847F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -5.0167F, -5.4932F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1423F, -0.7500F, 0.0000F, 6.2847F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -3.9167F, 5.6132F, 0.0000F, 0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2431F, -0.4500F, -0.5000F, 4.4862F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(16.5128F, -3.9167F, -5.6132F, 0.0000F, -0.3286F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2431F, -0.4500F, 0.0000F, 4.4862F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1165F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -5.6833F, 3.7566F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1865F, -0.7500F, -2.2500F, 6.3730F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -5.6833F, -3.7566F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1865F, -0.7500F, 0.0000F, 6.3730F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -4.5833F, 3.8766F, 0.0000F, 0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2828F, -0.4500F, -0.5000F, 4.5657F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(21.2308F, -4.5833F, -3.8766F, 0.0000F, -0.3763F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2828F, -0.4500F, 0.0000F, 4.5657F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1468F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -6.5167F, 1.7747F, 0.0000F, 0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2320F, -0.7500F, -2.2500F, 6.4640F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1757F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(25.9487F, -6.5167F, -1.7747F, 0.0000F, -0.4187F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.2320F, -0.7500F, 0.0000F, 6.4640F, 1.6500F, 2.2500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1757F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-22.0800F, -0.7000F, -3.5764F, 7.7100F, 1.3500F, 7.3027F)
            .texOffs(64, 0).addBox(-14.7200F, -0.7000F, -5.8087F, 7.7100F, 1.3500F, 11.7674F)
            .texOffs(64, 0).addBox(-7.3600F, -0.7000F, -7.3209F, 7.7100F, 1.3500F, 7.4709F)
            .texOffs(64, 0).addBox(-7.3600F, -0.7000F, 0.0000F, 7.7100F, 1.3500F, 7.4709F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, -7.3209F, 7.7100F, 1.3500F, 7.4709F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, 0.0000F, 7.7100F, 1.3500F, 7.4709F)
            .texOffs(64, 0).addBox(7.3600F, -0.7000F, -5.8087F, 7.7100F, 1.3500F, 11.7674F)
            .texOffs(64, 0).addBox(14.7200F, -0.7000F, -3.5764F, 7.7100F, 1.3500F, 7.3027F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -3.4892F, 12.0000F, 0.7000F, 6.9785F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-16.7862F, -2.3000F, -4.3957F, 3.0000F, 1.0000F, 8.9415F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-6.5954F, -2.3000F, -6.8999F, 3.0000F, 1.0000F, 13.9498F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(3.5954F, -2.3000F, -6.8999F, 3.0000F, 1.0000F, 13.9498F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(13.7862F, -2.3000F, -4.3957F, 3.0000F, 1.0000F, 8.9415F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-12.4554F, -5.0462F, -7.3285F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-12.4554F, -5.0462F, 7.3285F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(12.4554F, -4.7558F, -7.3285F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(12.4554F, -4.7558F, 7.3285F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(-5.0954F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(4.5292F, -0.7000F, 1.4000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
