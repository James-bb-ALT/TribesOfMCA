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

public final class MayaCoveredMerchantCanoeModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "maya_covered_merchant_canoe"), "main");

    public MayaCoveredMerchantCanoeModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3746F, -0.3000F, -0.6000F, 6.7491F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-59.9161F, 0.4202F, 0.0000F, 0.0000F, 0.0000F, 0.1221F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3702F, -0.3000F, -0.6000F, 6.7403F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-54.2098F, 1.0825F, 0.0000F, 0.0000F, 0.0000F, 0.1090F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3663F, -0.3000F, -0.9001F, 6.7327F, 1.3500F, 1.8002F), PartPose.offsetAndRotation(-48.5035F, 1.6693F, 0.0000F, 0.0000F, 0.0000F, 0.0960F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3630F, -0.3000F, -1.2223F, 6.7261F, 1.3500F, 2.4447F), PartPose.offsetAndRotation(-42.7972F, 2.1818F, 0.0000F, 0.0000F, 0.0000F, 0.0832F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3603F, -0.3000F, -1.4000F, 6.7205F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-37.0909F, 2.6214F, 0.0000F, 0.0000F, 0.0000F, 0.0706F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3580F, -0.3000F, -1.4000F, 6.7160F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-31.3846F, 2.9896F, 0.0000F, 0.0000F, 0.0000F, 0.0583F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3562F, -0.3000F, -1.4000F, 6.7124F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-25.6783F, 3.2883F, 0.0000F, 0.0000F, 0.0000F, 0.0463F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3549F, -0.3000F, -1.4000F, 6.7097F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-19.9720F, 3.5196F, 0.0000F, 0.0000F, 0.0000F, 0.0347F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3539F, -0.3000F, -1.4000F, 6.7079F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-14.2657F, 3.6859F, 0.0000F, 0.0000F, 0.0000F, 0.0236F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3534F, -0.3000F, -1.4000F, 6.7068F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-8.5594F, 3.7907F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3532F, -0.3000F, -1.4000F, 6.7063F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.8531F, 3.8391F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3532F, -0.3000F, -1.4000F, 6.7063F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.8531F, 3.8391F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3534F, -0.3000F, -1.4000F, 6.7068F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(8.5594F, 3.7907F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3539F, -0.3000F, -1.4000F, 6.7079F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(14.2657F, 3.6859F, 0.0000F, 0.0000F, 0.0000F, -0.0236F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3549F, -0.3000F, -1.4000F, 6.7097F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(19.9720F, 3.5196F, 0.0000F, 0.0000F, 0.0000F, -0.0347F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3562F, -0.3000F, -1.4000F, 6.7124F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(25.6783F, 3.2883F, 0.0000F, 0.0000F, 0.0000F, -0.0463F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3580F, -0.3000F, -1.4000F, 6.7160F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(31.3846F, 2.9896F, 0.0000F, 0.0000F, 0.0000F, -0.0583F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3603F, -0.3000F, -1.4000F, 6.7205F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(37.0909F, 2.6214F, 0.0000F, 0.0000F, 0.0000F, -0.0706F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3630F, -0.3000F, -1.2223F, 6.7261F, 1.3500F, 2.4447F), PartPose.offsetAndRotation(42.7972F, 2.1818F, 0.0000F, 0.0000F, 0.0000F, -0.0832F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3663F, -0.3000F, -0.9001F, 6.7327F, 1.3500F, 1.8002F), PartPose.offsetAndRotation(48.5035F, 1.6693F, 0.0000F, 0.0000F, 0.0000F, -0.0960F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3702F, -0.3000F, -0.6000F, 6.7403F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(54.2098F, 1.0825F, 0.0000F, 0.0000F, 0.0000F, -0.1090F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3746F, -0.3000F, -0.6000F, 6.7491F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(59.9161F, 0.4202F, 0.0000F, 0.0000F, 0.0000F, -0.1221F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4246F, -1.1500F, -0.4000F, 6.8491F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-59.9161F, 0.4202F, 0.0000F, 0.0000F, 0.0000F, 0.1221F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, 0.4202F, -1.0454F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5057F, -1.3500F, 0.0000F, 7.0114F, 1.6000F, 1.1477F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, 0.4202F, 1.0454F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5057F, -1.3500F, -1.1477F, 7.0114F, 1.6000F, 1.1477F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4202F, -1.1500F, -1.7334F, 6.8403F, 1.5500F, 3.6168F), PartPose.offsetAndRotation(-54.2098F, 1.0825F, 0.0000F, 0.0000F, 0.0000F, 0.1090F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, 1.0825F, -2.9176F, 0.0000F, 0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4999F, -1.3500F, 0.0000F, 6.9997F, 1.6000F, 2.0838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1037F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, 1.0825F, 2.9176F, 0.0000F, -0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4999F, -1.3500F, -2.0838F, 6.9997F, 1.6000F, 2.0838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1037F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4163F, -1.1500F, -3.5868F, 6.8327F, 1.5500F, 7.3235F), PartPose.offsetAndRotation(-48.5035F, 1.6693F, 0.0000F, 0.0000F, 0.0000F, 0.0960F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, 1.6693F, -4.7506F, 0.0000F, 0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4936F, -1.3500F, 0.0000F, 6.9873F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0915F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, 1.6693F, 4.7506F, 0.0000F, -0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4936F, -1.3500F, -2.5500F, 6.9873F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0915F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4130F, -1.1500F, -5.3993F, 6.8261F, 1.5500F, 10.9487F), PartPose.offsetAndRotation(-42.7972F, 2.1818F, 0.0000F, 0.0000F, 0.0000F, 0.0832F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, 2.1818F, -6.5407F, 0.0000F, 0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4869F, -1.3500F, 0.0000F, 6.9738F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0795F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, 2.1818F, 6.5407F, 0.0000F, -0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4869F, -1.3500F, -2.5500F, 6.9738F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0795F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4103F, -1.1500F, -7.1671F, 6.8205F, 1.5500F, 7.3171F)
            .texOffs(64, 0).addBox(-3.4103F, -1.1500F, 0.0000F, 6.8205F, 1.5500F, 7.3171F), PartPose.offsetAndRotation(-37.0909F, 2.6214F, 0.0000F, 0.0000F, 0.0000F, 0.0706F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, 2.6214F, -8.2834F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4796F, -1.3500F, 0.0000F, 6.9592F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0676F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, 2.6214F, 8.2834F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4796F, -1.3500F, -2.5500F, 6.9592F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0676F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4080F, -1.1500F, -8.8848F, 6.8160F, 1.5500F, 9.0348F)
            .texOffs(64, 0).addBox(-3.4080F, -1.1500F, 0.0000F, 6.8160F, 1.5500F, 9.0348F), PartPose.offsetAndRotation(-31.3846F, 2.9896F, 0.0000F, 0.0000F, 0.0000F, 0.0583F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, 2.9896F, -9.9730F, 0.0000F, 0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4716F, -1.3500F, 0.0000F, 6.9432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0560F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, 2.9896F, 9.9730F, 0.0000F, -0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4716F, -1.3500F, -2.5500F, 6.9432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0560F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4062F, -1.1500F, -10.5461F, 6.8124F, 1.5500F, 10.6961F)
            .texOffs(64, 0).addBox(-3.4062F, -1.1500F, 0.0000F, 6.8124F, 1.5500F, 10.6961F), PartPose.offsetAndRotation(-25.6783F, 3.2883F, 0.0000F, 0.0000F, 0.0000F, 0.0463F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, 3.2883F, -11.6014F, 0.0000F, 0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4626F, -1.3500F, 0.0000F, 6.9252F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0446F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, 3.2883F, 11.6014F, 0.0000F, -0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4626F, -1.3500F, -2.5500F, 6.9252F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0446F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, -12.1418F, 6.8097F, 1.5500F, 8.2445F)
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, -4.0473F, 6.8097F, 1.5500F, 8.2445F)
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, 4.0473F, 6.8097F, 1.5500F, 8.2445F), PartPose.offsetAndRotation(-19.9720F, 3.5196F, 0.0000F, 0.0000F, 0.0000F, 0.0347F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, 3.5196F, -13.1578F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4523F, -1.3500F, 0.0000F, 6.9045F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, 3.5196F, 13.1578F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4523F, -1.3500F, -2.5500F, 6.9045F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, -13.6589F, 6.8079F, 1.5500F, 9.2559F)
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, -4.5530F, 6.8079F, 1.5500F, 9.2559F)
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, 4.5530F, 6.8079F, 1.5500F, 9.2559F), PartPose.offsetAndRotation(-14.2657F, 3.6859F, 0.0000F, 0.0000F, 0.0000F, 0.0236F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, 3.6859F, -14.6252F, 0.0000F, 0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4399F, -1.3500F, 0.0000F, 6.8798F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0229F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, 3.6859F, 14.6252F, 0.0000F, -0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4399F, -1.3500F, -2.5500F, 6.8798F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0229F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, -15.0766F, 6.8068F, 1.5500F, 10.2011F)
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, -5.0255F, 6.8068F, 1.5500F, 10.2011F)
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, 5.0255F, 6.8068F, 1.5500F, 10.2011F), PartPose.offsetAndRotation(-8.5594F, 3.7907F, 0.0000F, 0.0000F, 0.0000F, 0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, 3.7907F, -15.9728F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4238F, -1.3500F, 0.0000F, 6.8475F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, 3.7907F, 15.9728F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4238F, -1.3500F, -2.5500F, 6.8475F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, -16.3540F, 6.8063F, 1.5500F, 11.0527F)
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, -5.4513F, 6.8063F, 1.5500F, 11.0527F)
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, 5.4513F, 6.8063F, 1.5500F, 11.0527F), PartPose.offsetAndRotation(-2.8531F, 3.8391F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, 3.8391F, -17.1038F, 0.0000F, 0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3953F, -1.3500F, 0.0000F, 6.7906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, 3.8391F, 17.1038F, 0.0000F, -0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3953F, -1.3500F, -2.5500F, 6.7906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, -16.3540F, 6.8063F, 1.5500F, 11.0527F)
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, -5.4513F, 6.8063F, 1.5500F, 11.0527F)
            .texOffs(64, 0).addBox(-3.4032F, -1.1500F, 5.4513F, 6.8063F, 1.5500F, 11.0527F), PartPose.offsetAndRotation(2.8531F, 3.8391F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, 3.8391F, -17.1038F, 0.0000F, -0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3953F, -1.3500F, 0.0000F, 6.7906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, 3.8391F, 17.1038F, 0.0000F, 0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3953F, -1.3500F, -2.5500F, 6.7906F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0038F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, -15.0766F, 6.8068F, 1.5500F, 10.2011F)
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, -5.0255F, 6.8068F, 1.5500F, 10.2011F)
            .texOffs(64, 0).addBox(-3.4034F, -1.1500F, 5.0255F, 6.8068F, 1.5500F, 10.2011F), PartPose.offsetAndRotation(8.5594F, 3.7907F, 0.0000F, 0.0000F, 0.0000F, -0.0131F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, 3.7907F, -15.9728F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4238F, -1.3500F, 0.0000F, 6.8475F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, 3.7907F, 15.9728F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4238F, -1.3500F, -2.5500F, 6.8475F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0128F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, -13.6589F, 6.8079F, 1.5500F, 9.2559F)
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, -4.5530F, 6.8079F, 1.5500F, 9.2559F)
            .texOffs(64, 0).addBox(-3.4039F, -1.1500F, 4.5530F, 6.8079F, 1.5500F, 9.2559F), PartPose.offsetAndRotation(14.2657F, 3.6859F, 0.0000F, 0.0000F, 0.0000F, -0.0236F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, 3.6859F, -14.6252F, 0.0000F, -0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4399F, -1.3500F, 0.0000F, 6.8798F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0229F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, 3.6859F, 14.6252F, 0.0000F, 0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4399F, -1.3500F, -2.5500F, 6.8798F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0229F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, -12.1418F, 6.8097F, 1.5500F, 8.2445F)
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, -4.0473F, 6.8097F, 1.5500F, 8.2445F)
            .texOffs(64, 0).addBox(-3.4049F, -1.1500F, 4.0473F, 6.8097F, 1.5500F, 8.2445F), PartPose.offsetAndRotation(19.9720F, 3.5196F, 0.0000F, 0.0000F, 0.0000F, -0.0347F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, 3.5196F, -13.1578F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4523F, -1.3500F, 0.0000F, 6.9045F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, 3.5196F, 13.1578F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4523F, -1.3500F, -2.5500F, 6.9045F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0335F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4062F, -1.1500F, -10.5461F, 6.8124F, 1.5500F, 10.6961F)
            .texOffs(64, 0).addBox(-3.4062F, -1.1500F, 0.0000F, 6.8124F, 1.5500F, 10.6961F), PartPose.offsetAndRotation(25.6783F, 3.2883F, 0.0000F, 0.0000F, 0.0000F, -0.0463F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, 3.2883F, -11.6014F, 0.0000F, -0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4626F, -1.3500F, 0.0000F, 6.9252F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, 3.2883F, 11.6014F, 0.0000F, 0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4626F, -1.3500F, -2.5500F, 6.9252F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0446F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4080F, -1.1500F, -8.8848F, 6.8160F, 1.5500F, 9.0348F)
            .texOffs(64, 0).addBox(-3.4080F, -1.1500F, 0.0000F, 6.8160F, 1.5500F, 9.0348F), PartPose.offsetAndRotation(31.3846F, 2.9896F, 0.0000F, 0.0000F, 0.0000F, -0.0583F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, 2.9896F, -9.9730F, 0.0000F, -0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4716F, -1.3500F, 0.0000F, 6.9432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0560F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, 2.9896F, 9.9730F, 0.0000F, 0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4716F, -1.3500F, -2.5500F, 6.9432F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0560F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4103F, -1.1500F, -7.1671F, 6.8205F, 1.5500F, 7.3171F)
            .texOffs(64, 0).addBox(-3.4103F, -1.1500F, 0.0000F, 6.8205F, 1.5500F, 7.3171F), PartPose.offsetAndRotation(37.0909F, 2.6214F, 0.0000F, 0.0000F, 0.0000F, -0.0706F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, 2.6214F, -8.2834F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4796F, -1.3500F, 0.0000F, 6.9592F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0676F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, 2.6214F, 8.2834F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4796F, -1.3500F, -2.5500F, 6.9592F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0676F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4130F, -1.1500F, -5.3993F, 6.8261F, 1.5500F, 10.9487F), PartPose.offsetAndRotation(42.7972F, 2.1818F, 0.0000F, 0.0000F, 0.0000F, -0.0832F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, 2.1818F, -6.5407F, 0.0000F, -0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4869F, -1.3500F, 0.0000F, 6.9738F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0795F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, 2.1818F, 6.5407F, 0.0000F, 0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4869F, -1.3500F, -2.5500F, 6.9738F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0795F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4163F, -1.1500F, -3.5868F, 6.8327F, 1.5500F, 7.3235F), PartPose.offsetAndRotation(48.5035F, 1.6693F, 0.0000F, 0.0000F, 0.0000F, -0.0960F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, 1.6693F, -4.7506F, 0.0000F, -0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4936F, -1.3500F, 0.0000F, 6.9873F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0915F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, 1.6693F, 4.7506F, 0.0000F, 0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4936F, -1.3500F, -2.5500F, 6.9873F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0915F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4202F, -1.1500F, -1.7334F, 6.8403F, 1.5500F, 3.6168F), PartPose.offsetAndRotation(54.2098F, 1.0825F, 0.0000F, 0.0000F, 0.0000F, -0.1090F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, 1.0825F, -2.9176F, 0.0000F, -0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4999F, -1.3500F, 0.0000F, 6.9997F, 1.6000F, 2.0838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1037F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, 1.0825F, 2.9176F, 0.0000F, 0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4999F, -1.3500F, -2.0838F, 6.9997F, 1.6000F, 2.0838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1037F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.4246F, -1.1500F, -0.4000F, 6.8491F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(59.9161F, 0.4202F, 0.0000F, 0.0000F, 0.0000F, -0.1221F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, 0.4202F, -1.0454F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5057F, -1.3500F, 0.0000F, 7.0114F, 1.6000F, 1.1477F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1160F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, 0.4202F, 1.0454F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.5057F, -1.3500F, -1.1477F, 7.0114F, 1.6000F, 1.1477F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1160F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -11.0375F, -1.4705F, 0.0000F, 0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2755F, -2.3815F, 0.0000F, 6.8010F, 4.7631F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2302F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -6.7244F, -1.3830F, 0.0000F, 0.3296F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2655F, -2.5565F, 0.0000F, 6.7809F, 5.1131F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1854F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -2.0613F, -1.2954F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2557F, -2.5565F, 0.0000F, 6.7614F, 5.1131F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1395F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -9.6874F, -3.4580F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5170F, -2.2440F, 0.0000F, 7.0341F, 4.4880F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2093F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -5.6495F, -3.3128F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.4190F, 0.0000F, 7.0167F, 4.8380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1677F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -1.2615F, -3.1676F, 0.0000F, 0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4999F, -2.4190F, 0.0000F, 6.9997F, 4.8380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1253F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -8.4739F, -5.3925F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.1186F, 0.0000F, 7.0166F, 4.2373F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1881F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -4.6866F, -5.1965F, 0.0000F, 0.3151F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5009F, -2.2936F, 0.0000F, 7.0018F, 4.5873F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -0.5494F, -5.0006F, 0.0000F, 0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4936F, -2.2936F, 0.0000F, 6.9873F, 4.5873F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1112F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -7.3968F, -7.2709F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4992F, -2.0057F, 0.0000F, 6.9985F, 4.0114F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1667F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -3.8354F, -7.0308F, 0.0000F, 0.3069F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4930F, -2.1807F, 0.0000F, 6.9860F, 4.3614F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1321F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, 0.0761F, -6.7907F, 0.0000F, 0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4869F, -2.1807F, 0.0000F, 6.9738F, 4.3614F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0972F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -6.4557F, -9.0888F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4897F, -1.9054F, 0.0000F, 6.9794F, 3.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1450F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -3.0949F, -8.8111F, 0.0000F, 0.2979F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4846F, -2.0804F, 0.0000F, 6.9692F, 4.1608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1143F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, 0.6159F, -8.5334F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -2.0804F, 0.0000F, 6.9592F, 4.1608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -5.6506F, -10.8408F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -1.8180F, 0.0000F, 6.9592F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1231F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -2.4645F, -10.5319F, 0.0000F, 0.2878F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4756F, -1.9930F, 0.0000F, 6.9511F, 3.9861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, 1.0716F, -10.2230F, 0.0000F, 0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4716F, -1.9930F, 0.0000F, 6.9432F, 3.9861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0695F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -4.9809F, -12.5195F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4686F, -1.7439F, 0.0000F, 6.9373F, 3.4877F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1010F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -1.9432F, -12.1855F, 0.0000F, 0.2763F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4656F, -1.9189F, 0.0000F, 6.9312F, 3.8377F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0786F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, 1.4445F, -11.8514F, 0.0000F, 0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4626F, -1.9189F, 0.0000F, 6.9252F, 3.8377F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0560F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -4.4465F, -14.1144F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4565F, -1.6832F, 0.0000F, 6.9130F, 3.3664F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0788F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -1.5301F, -13.7611F, 0.0000F, 0.2625F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4544F, -1.8582F, 0.0000F, 6.9088F, 3.7164F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0607F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, 1.7364F, -13.4078F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4523F, -1.8582F, 0.0000F, 6.9045F, 3.7164F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0426F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -4.0469F, -15.6091F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4425F, -1.6366F, 0.0000F, 6.8851F, 3.2731F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0564F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -1.2238F, -15.2422F, 0.0000F, 0.2453F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4412F, -1.8116F, 0.0000F, 6.8824F, 3.6231F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0430F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, 1.9494F, -14.8752F, 0.0000F, 0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4399F, -1.8116F, 0.0000F, 6.8798F, 3.6231F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0296F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -3.7815F, -16.9736F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4251F, -1.6044F, 0.0000F, 6.8501F, 3.2089F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0339F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -1.0226F, -16.5982F, 0.0000F, 0.2212F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4244F, -1.7794F, 0.0000F, 6.8488F, 3.5589F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0255F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, 2.0863F, -16.2228F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4238F, -1.7794F, 0.0000F, 6.8475F, 3.5589F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0170F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -3.6495F, -18.1122F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3956F, -1.5877F, 0.0000F, 6.7912F, 3.1754F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0113F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -0.9240F, -17.7330F, 0.0000F, 0.1711F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3955F, -1.7627F, 0.0000F, 6.7909F, 3.5254F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0083F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, 2.1514F, -17.3538F, 0.0000F, 0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3953F, -1.7627F, 0.0000F, 6.7906F, 3.5254F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0053F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -3.6460F, -18.1122F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3956F, -1.5870F, 0.0000F, 6.7912F, 3.1741F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0101F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -0.9220F, -17.7330F, 0.0000F, -0.1711F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3955F, -1.7620F, 0.0000F, 6.7909F, 3.5241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0076F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, 2.1521F, -17.3538F, 0.0000F, -0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3953F, -1.7620F, 0.0000F, 6.7906F, 3.5241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0050F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -3.7643F, -16.9736F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4251F, -1.6010F, 0.0000F, 6.8501F, 3.2020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0304F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -1.0123F, -16.5982F, 0.0000F, -0.2212F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4244F, -1.7760F, 0.0000F, 6.8488F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0234F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, 2.0897F, -16.2228F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4238F, -1.7760F, 0.0000F, 6.8475F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0163F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -4.0021F, -15.6091F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4425F, -1.6276F, 0.0000F, 6.8851F, 3.2552F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0506F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -1.1969F, -15.2422F, 0.0000F, -0.2453F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4412F, -1.8026F, 0.0000F, 6.8824F, 3.6052F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0395F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, 1.9583F, -14.8752F, 0.0000F, -0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4399F, -1.8026F, 0.0000F, 6.8798F, 3.6052F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0284F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -4.3604F, -14.1144F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4565F, -1.6660F, 0.0000F, 6.9130F, 3.3320F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0707F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -1.4784F, -13.7611F, 0.0000F, -0.2625F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4544F, -1.8410F, 0.0000F, 6.9088F, 3.6820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0559F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, 1.7536F, -13.4078F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4523F, -1.8410F, 0.0000F, 6.9045F, 3.6820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0410F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -4.8398F, -12.5195F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4686F, -1.7156F, 0.0000F, 6.9373F, 3.4312F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0907F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -1.8585F, -12.1855F, 0.0000F, -0.2763F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4656F, -1.8906F, 0.0000F, 6.9312F, 3.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0723F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, 1.4727F, -11.8514F, 0.0000F, -0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4626F, -1.8906F, 0.0000F, 6.9252F, 3.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0539F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -5.4405F, -10.8408F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -1.7760F, 0.0000F, 6.9592F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1106F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -2.3385F, -10.5319F, 0.0000F, -0.2878F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4756F, -1.9510F, 0.0000F, 6.9511F, 3.9020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0888F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, 1.1136F, -10.2230F, 0.0000F, -0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4716F, -1.9510F, 0.0000F, 6.9432F, 3.9020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0670F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -6.1630F, -9.0888F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4897F, -1.8469F, 0.0000F, 6.9794F, 3.6938F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1303F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -2.9193F, -8.8111F, 0.0000F, -0.2979F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4846F, -2.0219F, 0.0000F, 6.9692F, 4.0438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1054F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, 0.6745F, -8.5334F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -2.0219F, 0.0000F, 6.9592F, 4.0438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0803F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -7.0077F, -7.2709F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4992F, -1.9279F, 0.0000F, 6.9985F, 3.8558F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1499F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -3.6019F, -7.0308F, 0.0000F, -0.3069F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4930F, -2.1029F, 0.0000F, 6.9860F, 4.2058F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1220F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, 0.1539F, -6.7907F, 0.0000F, -0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4869F, -2.1029F, 0.0000F, 6.9738F, 4.2058F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -7.9746F, -5.3925F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.0188F, 0.0000F, 7.0166F, 4.0376F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1693F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -4.3871F, -5.1965F, 0.0000F, -0.3151F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5009F, -2.1938F, 0.0000F, 7.0018F, 4.3876F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1385F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -0.4495F, -5.0006F, 0.0000F, -0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4936F, -2.1938F, 0.0000F, 6.9873F, 4.3876F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1073F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -9.0641F, -3.4580F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_60_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5170F, -2.1193F, 0.0000F, 7.0341F, 4.2387F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1885F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -5.2755F, -3.3128F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_61_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.2943F, 0.0000F, 7.0167F, 4.5887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1550F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -1.1368F, -3.1676F, 0.0000F, -0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2_0_port_p_20_2 = rootPart_0_hull_2_port_side_62_port_y_20_2.addOrReplaceChild("port_p_20_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4999F, -2.2943F, 0.0000F, 6.9997F, 4.5887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1210F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -10.2765F, -1.4705F, 0.0000F, -0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_63_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5255F, -2.2293F, 0.0000F, 6.8010F, 4.4587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2075F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -6.2678F, -1.3830F, 0.0000F, -0.3296F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_64_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5155F, -2.4043F, 0.0000F, 6.7809F, 4.8087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1715F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -1.9091F, -1.2954F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2_0_port_p_21_2 = rootPart_0_hull_2_port_side_65_port_y_21_2.addOrReplaceChild("port_p_21_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5057F, -2.4043F, 0.0000F, 6.7614F, 4.8087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1348F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -11.0375F, 1.4705F, 0.0000F, -0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2755F, -2.3815F, -1.4500F, 6.8010F, 4.7631F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2302F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -6.7244F, 1.3830F, 0.0000F, -0.3296F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2655F, -2.5565F, -1.4500F, 6.7809F, 5.1131F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1854F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -2.0613F, 1.2954F, 0.0000F, -0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2557F, -2.5565F, -1.4500F, 6.7614F, 5.1131F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1395F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -9.6874F, 3.4580F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5170F, -2.2440F, -1.4500F, 7.0341F, 4.4880F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2093F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -5.6495F, 3.3128F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.4190F, -1.4500F, 7.0167F, 4.8380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1677F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -1.2615F, 3.1676F, 0.0000F, -0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4999F, -2.4190F, -1.4500F, 6.9997F, 4.8380F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1253F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -8.4739F, 5.3925F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.1186F, -1.4500F, 7.0166F, 4.2373F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1881F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -4.6866F, 5.1965F, 0.0000F, -0.3151F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5009F, -2.2936F, -1.4500F, 7.0018F, 4.5873F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -0.5494F, 5.0006F, 0.0000F, -0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4936F, -2.2936F, -1.4500F, 6.9873F, 4.5873F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1112F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -7.3968F, 7.2709F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4992F, -2.0057F, -1.4500F, 6.9985F, 4.0114F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1667F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -3.8354F, 7.0308F, 0.0000F, -0.3069F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4930F, -2.1807F, -1.4500F, 6.9860F, 4.3614F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1321F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, 0.0761F, 6.7907F, 0.0000F, -0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4869F, -2.1807F, -1.4500F, 6.9738F, 4.3614F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0972F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -6.4557F, 9.0888F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4897F, -1.9054F, -1.4500F, 6.9794F, 3.8108F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1450F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -3.0949F, 8.8111F, 0.0000F, -0.2979F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4846F, -2.0804F, -1.4500F, 6.9692F, 4.1608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1143F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, 0.6159F, 8.5334F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -2.0804F, -1.4500F, 6.9592F, 4.1608F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -5.6506F, 10.8408F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -1.8180F, -1.4500F, 6.9592F, 3.6361F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1231F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -2.4645F, 10.5319F, 0.0000F, -0.2878F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4756F, -1.9930F, -1.4500F, 6.9511F, 3.9861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0964F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, 1.0716F, 10.2230F, 0.0000F, -0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4716F, -1.9930F, -1.4500F, 6.9432F, 3.9861F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0695F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -4.9809F, 12.5195F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4686F, -1.7439F, -1.4500F, 6.9373F, 3.4877F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1010F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -1.9432F, 12.1855F, 0.0000F, -0.2763F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4656F, -1.9189F, -1.4500F, 6.9312F, 3.8377F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0786F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, 1.4445F, 11.8514F, 0.0000F, -0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4626F, -1.9189F, -1.4500F, 6.9252F, 3.8377F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0560F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -4.4465F, 14.1144F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4565F, -1.6832F, -1.4500F, 6.9130F, 3.3664F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0788F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -1.5301F, 13.7611F, 0.0000F, -0.2625F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4544F, -1.8582F, -1.4500F, 6.9088F, 3.7164F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0607F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, 1.7364F, 13.4078F, 0.0000F, -0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4523F, -1.8582F, -1.4500F, 6.9045F, 3.7164F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0426F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -4.0469F, 15.6091F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4425F, -1.6366F, -1.4500F, 6.8851F, 3.2731F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0564F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -1.2238F, 15.2422F, 0.0000F, -0.2453F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4412F, -1.8116F, -1.4500F, 6.8824F, 3.6231F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0430F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, 1.9494F, 14.8752F, 0.0000F, -0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4399F, -1.8116F, -1.4500F, 6.8798F, 3.6231F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0296F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -3.7815F, 16.9736F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4251F, -1.6044F, -1.4500F, 6.8501F, 3.2089F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0339F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -1.0226F, 16.5982F, 0.0000F, -0.2212F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4244F, -1.7794F, -1.4500F, 6.8488F, 3.5589F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0255F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, 2.0863F, 16.2228F, 0.0000F, -0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4238F, -1.7794F, -1.4500F, 6.8475F, 3.5589F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0170F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -3.6495F, 18.1122F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3956F, -1.5877F, -1.4500F, 6.7912F, 3.1754F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0113F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -0.9240F, 17.7330F, 0.0000F, -0.1711F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3955F, -1.7627F, -1.4500F, 6.7909F, 3.5254F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0083F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, 2.1514F, 17.3538F, 0.0000F, -0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3953F, -1.7627F, -1.4500F, 6.7906F, 3.5254F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0053F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -3.6460F, 18.1122F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3956F, -1.5870F, -1.4500F, 6.7912F, 3.1741F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0101F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -0.9220F, 17.7330F, 0.0000F, 0.1711F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3955F, -1.7620F, -1.4500F, 6.7909F, 3.5241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0076F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, 2.1521F, 17.3538F, 0.0000F, 0.1709F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3953F, -1.7620F, -1.4500F, 6.7906F, 3.5241F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0050F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -3.7643F, 16.9736F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4251F, -1.6010F, -1.4500F, 6.8501F, 3.2020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0304F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -1.0123F, 16.5982F, 0.0000F, 0.2212F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4244F, -1.7760F, -1.4500F, 6.8488F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0234F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, 2.0897F, 16.2228F, 0.0000F, 0.2202F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4238F, -1.7760F, -1.4500F, 6.8475F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0163F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -4.0021F, 15.6091F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4425F, -1.6276F, -1.4500F, 6.8851F, 3.2552F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0506F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -1.1969F, 15.2422F, 0.0000F, 0.2453F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4412F, -1.8026F, -1.4500F, 6.8824F, 3.6052F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0395F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, 1.9583F, 14.8752F, 0.0000F, 0.2435F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4399F, -1.8026F, -1.4500F, 6.8798F, 3.6052F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0284F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -4.3604F, 14.1144F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4565F, -1.6660F, -1.4500F, 6.9130F, 3.3320F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0707F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -1.4784F, 13.7611F, 0.0000F, 0.2625F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4544F, -1.8410F, -1.4500F, 6.9088F, 3.6820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0559F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, 1.7536F, 13.4078F, 0.0000F, 0.2599F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4523F, -1.8410F, -1.4500F, 6.9045F, 3.6820F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0410F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -4.8398F, 12.5195F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4686F, -1.7156F, -1.4500F, 6.9373F, 3.4312F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0907F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -1.8585F, 12.1855F, 0.0000F, 0.2763F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4656F, -1.8906F, -1.4500F, 6.9312F, 3.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0723F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, 1.4727F, 11.8514F, 0.0000F, 0.2727F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4626F, -1.8906F, -1.4500F, 6.9252F, 3.7812F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0539F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -5.4405F, 10.8408F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -1.7760F, -1.4500F, 6.9592F, 3.5520F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1106F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -2.3385F, 10.5319F, 0.0000F, 0.2878F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4756F, -1.9510F, -1.4500F, 6.9511F, 3.9020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0888F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, 1.1136F, 10.2230F, 0.0000F, 0.2833F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4716F, -1.9510F, -1.4500F, 6.9432F, 3.9020F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0670F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -6.1630F, 9.0888F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4897F, -1.8469F, -1.4500F, 6.9794F, 3.6938F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1303F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -2.9193F, 8.8111F, 0.0000F, 0.2979F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4846F, -2.0219F, -1.4500F, 6.9692F, 4.0438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1054F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, 0.6745F, 8.5334F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4796F, -2.0219F, -1.4500F, 6.9592F, 4.0438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0803F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -7.0077F, 7.2709F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4992F, -1.9279F, -1.4500F, 6.9985F, 3.8558F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1499F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -3.6019F, 7.0308F, 0.0000F, 0.3069F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4930F, -2.1029F, -1.4500F, 6.9860F, 4.2058F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1220F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, 0.1539F, 6.7907F, 0.0000F, 0.3004F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4869F, -2.1029F, -1.4500F, 6.9738F, 4.2058F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -7.9746F, 5.3925F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.0188F, -1.4500F, 7.0166F, 4.0376F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1693F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -4.3871F, 5.1965F, 0.0000F, 0.3151F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5009F, -2.1938F, -1.4500F, 7.0018F, 4.3876F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1385F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -0.4495F, 5.0006F, 0.0000F, 0.3076F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4936F, -2.1938F, -1.4500F, 6.9873F, 4.3876F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1073F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -9.0641F, 3.4580F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_60_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5170F, -2.1193F, -1.4500F, 7.0341F, 4.2387F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1885F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -5.2755F, 3.3128F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_61_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5083F, -2.2943F, -1.4500F, 7.0167F, 4.5887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1550F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -1.1368F, 3.1676F, 0.0000F, 0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2_0_stbd_p_20_2 = rootPart_0_hull_3_starboard_side_62_stbd_y_20_2.addOrReplaceChild("stbd_p_20_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.4999F, -2.2943F, -1.4500F, 6.9997F, 4.5887F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1210F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -10.2765F, 1.4705F, 0.0000F, 0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_63_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5255F, -2.2293F, -1.4500F, 6.8010F, 4.4587F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2075F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -6.2678F, 1.3830F, 0.0000F, 0.3296F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_64_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5155F, -2.4043F, -1.4500F, 6.7809F, 4.8087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1715F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -1.9091F, 1.2954F, 0.0000F, 0.3200F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2_0_stbd_p_21_2 = rootPart_0_hull_3_starboard_side_65_stbd_y_21_2.addOrReplaceChild("stbd_p_21_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.5057F, -2.4043F, -1.4500F, 6.7614F, 4.8087F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1348F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-64.0692F, -14.8000F, -2.2000F, 2.8000F, 15.3700F, 4.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_nose_grp = rootPart_0_hull_4_bow.addOrReplaceChild("bow_nose_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8000F, -1.0000F, -1.2960F, 3.4000F, 2.0000F, 2.5920F)
            .texOffs(0, 36).addBox(-3.4000F, -2.2000F, -1.1000F, 1.6000F, 11.0664F, 2.2000F), PartPose.offsetAndRotation(-63.9692F, -13.9000F, 0.0000F, 0.0000F, 0.0000F, -0.2000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(61.5692F, -13.7000F, -2.1000F, 2.4000F, 14.3700F, 4.3500F)
            .texOffs(64, 0).addBox(62.9692F, -13.7000F, -1.4280F, 2.4000F, 2.0000F, 2.8560F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-54.7098F, -0.8675F, -1.5159F, 1.0000F, 0.8500F, 3.1818F)
            .texOffs(0, 36).addBox(-43.2972F, 0.2318F, -5.1818F, 1.0000F, 0.8500F, 10.5137F)
            .texOffs(0, 36).addBox(-31.8846F, 1.0396F, -8.6673F, 1.0000F, 0.8500F, 8.8173F)
            .texOffs(0, 36).addBox(-31.8846F, 1.0396F, 0.0000F, 1.0000F, 0.8500F, 8.8173F)
            .texOffs(0, 36).addBox(-20.4720F, 1.5696F, -11.9243F, 1.0000F, 0.8500F, 12.0743F)
            .texOffs(0, 36).addBox(-20.4720F, 1.5696F, 0.0000F, 1.0000F, 0.8500F, 12.0743F)
            .texOffs(0, 36).addBox(-9.0594F, 1.8407F, -14.8591F, 1.0000F, 0.8500F, 10.0561F)
            .texOffs(0, 36).addBox(-9.0594F, 1.8407F, -4.9530F, 1.0000F, 0.8500F, 10.0561F)
            .texOffs(0, 36).addBox(-9.0594F, 1.8407F, 4.9530F, 1.0000F, 0.8500F, 10.0561F)
            .texOffs(0, 36).addBox(2.3531F, 1.8891F, -16.1365F, 1.0000F, 0.8500F, 10.9077F)
            .texOffs(0, 36).addBox(2.3531F, 1.8891F, -5.3788F, 1.0000F, 0.8500F, 10.9077F)
            .texOffs(0, 36).addBox(2.3531F, 1.8891F, 5.3788F, 1.0000F, 0.8500F, 10.9077F)
            .texOffs(0, 36).addBox(13.7657F, 1.7359F, -13.4414F, 1.0000F, 0.8500F, 13.5914F)
            .texOffs(0, 36).addBox(13.7657F, 1.7359F, 0.0000F, 1.0000F, 0.8500F, 13.5914F)
            .texOffs(0, 36).addBox(25.1783F, 1.3383F, -10.3286F, 1.0000F, 0.8500F, 10.4786F)
            .texOffs(0, 36).addBox(25.1783F, 1.3383F, 0.0000F, 1.0000F, 0.8500F, 10.4786F)
            .texOffs(0, 36).addBox(36.5909F, 0.6714F, -6.9496F, 1.0000F, 0.8500F, 14.0491F)
            .texOffs(0, 36).addBox(48.0035F, -0.2807F, -3.3693F, 1.0000F, 0.8500F, 6.8885F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -14.1190F, 1.7705F, 0.0000F, -0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6755F, -0.7500F, -2.0500F, 7.3510F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2526F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-59.9161F, -14.1190F, -1.7705F, 0.0000F, 0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6755F, -0.7500F, 0.0000F, 7.3510F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2526F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -12.6314F, 3.7580F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6670F, -0.7500F, -2.0500F, 7.3341F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2301F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -12.6314F, -3.7580F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6670F, -0.7500F, 0.0000F, 7.3341F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2301F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -11.5314F, 3.8780F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7153F, -0.4500F, -0.5000F, 5.4307F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2301F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-54.2098F, -11.5314F, -3.8780F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7153F, -0.4500F, 0.0000F, 5.4307F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2301F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -11.2926F, 5.6925F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6583F, -0.7500F, -2.0500F, 7.3166F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2071F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -11.2926F, -5.6925F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6583F, -0.7500F, 0.0000F, 7.3166F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2071F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -10.1926F, 5.8125F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7075F, -0.4500F, -0.5000F, 5.4150F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2071F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.5035F, -10.1926F, -5.8125F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7075F, -0.4500F, 0.0000F, 5.4150F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2071F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -10.1025F, 7.5709F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6492F, -0.7500F, -2.0500F, 7.2985F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1839F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -10.1025F, -7.5709F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6492F, -0.7500F, 0.0000F, 7.2985F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1839F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -9.0025F, 7.6909F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6993F, -0.4500F, -0.5000F, 5.3986F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1839F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-42.7972F, -9.0025F, -7.6909F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6993F, -0.4500F, 0.0000F, 5.3986F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1839F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -9.0612F, 9.3888F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6397F, -0.7500F, -2.0500F, 7.2794F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1603F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -9.0612F, -9.3888F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6397F, -0.7500F, 0.0000F, 7.2794F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1603F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -7.9612F, 9.5088F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6907F, -0.4500F, -0.5000F, 5.3815F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1603F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-37.0909F, -7.9612F, -9.5088F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6907F, -0.4500F, 0.0000F, 5.3815F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1603F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -8.1686F, 11.1408F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6296F, -0.7500F, -2.0500F, 7.2592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1364F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -8.1686F, -11.1408F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6296F, -0.7500F, 0.0000F, 7.2592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1364F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -7.0686F, 11.2608F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6816F, -0.4500F, -0.5000F, 5.3632F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1364F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-31.3846F, -7.0686F, -11.2608F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6816F, -0.4500F, 0.0000F, 5.3632F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1364F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -7.4248F, 12.8195F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6186F, -0.7500F, -2.0500F, 7.2373F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -7.4248F, -12.8195F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6186F, -0.7500F, 0.0000F, 7.2373F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -6.3248F, 12.9395F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6718F, -0.4500F, -0.5000F, 5.3435F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6783F, -6.3248F, -12.9395F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6718F, -0.4500F, 0.0000F, 5.3435F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1123F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -6.8298F, 14.4144F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6065F, -0.7500F, -2.0500F, 7.2130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0878F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -6.8298F, -14.4144F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6065F, -0.7500F, 0.0000F, 7.2130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0878F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -5.7298F, 14.5344F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6609F, -0.4500F, -0.5000F, 5.3217F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0878F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-19.9720F, -5.7298F, -14.5344F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6609F, -0.4500F, 0.0000F, 5.3217F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0878F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -6.3835F, 15.9091F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5925F, -0.7500F, -2.0500F, 7.1851F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0631F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -6.3835F, -15.9091F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5925F, -0.7500F, 0.0000F, 7.1851F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0631F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -5.2835F, 16.0291F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6483F, -0.4500F, -0.5000F, 5.2966F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0631F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-14.2657F, -5.2835F, -16.0291F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6483F, -0.4500F, 0.0000F, 5.2966F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0631F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -6.0860F, 17.2736F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5751F, -0.7500F, -2.0500F, 7.1501F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0381F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -6.0860F, -17.2736F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5751F, -0.7500F, 0.0000F, 7.1501F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0381F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -4.9860F, 17.3936F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6326F, -0.4500F, -0.5000F, 5.2651F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0381F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.5594F, -4.9860F, -17.3936F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6326F, -0.4500F, 0.0000F, 5.2651F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0381F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -5.9372F, 18.4122F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5456F, -0.7500F, -2.0500F, 7.0912F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -5.9372F, -18.4122F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5456F, -0.7500F, 0.0000F, 7.0912F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -4.8372F, 18.5322F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6060F, -0.4500F, -0.5000F, 5.2121F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8531F, -4.8372F, -18.5322F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6060F, -0.4500F, 0.0000F, 5.2121F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0128F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -5.9331F, 18.4122F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5456F, -0.7500F, -2.0500F, 7.0912F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0114F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -5.9331F, -18.4122F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5456F, -0.7500F, 0.0000F, 7.0912F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0114F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -4.8331F, 18.5322F, 0.0000F, 0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11_0_trim_sp_11 = rootPart_0_hull_7_gunwale_44_trim_sy_11.addOrReplaceChild("trim_sp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6060F, -0.4500F, -0.5000F, 5.2121F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0114F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(2.8531F, -4.8331F, -18.5322F, 0.0000F, -0.1714F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11_0_trim_pp_11 = rootPart_0_hull_7_gunwale_45_trim_py_11.addOrReplaceChild("trim_pp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6060F, -0.4500F, 0.0000F, 5.2121F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0114F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -6.0653F, 17.2736F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_46_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5751F, -0.7500F, -2.0500F, 7.1501F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -6.0653F, -17.2736F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_47_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5751F, -0.7500F, 0.0000F, 7.1501F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -4.9653F, 17.3936F, 0.0000F, 0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12_0_trim_sp_12 = rootPart_0_hull_7_gunwale_48_trim_sy_12.addOrReplaceChild("trim_sp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6326F, -0.4500F, -0.5000F, 5.2651F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(8.5594F, -4.9653F, -17.3936F, 0.0000F, -0.2222F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12_0_trim_pp_12 = rootPart_0_hull_7_gunwale_49_trim_py_12.addOrReplaceChild("trim_pp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6326F, -0.4500F, 0.0000F, 5.2651F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0339F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -6.3298F, 15.9091F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_50_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5925F, -0.7500F, -2.0500F, 7.1851F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0561F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -6.3298F, -15.9091F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_51_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.5925F, -0.7500F, 0.0000F, 7.1851F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0561F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -5.2298F, 16.0291F, 0.0000F, 0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13_0_trim_sp_13 = rootPart_0_hull_7_gunwale_52_trim_sy_13.addOrReplaceChild("trim_sp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6483F, -0.4500F, -0.5000F, 5.2966F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0561F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(14.2657F, -5.2298F, -16.0291F, 0.0000F, -0.2471F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13_0_trim_pp_13 = rootPart_0_hull_7_gunwale_53_trim_py_13.addOrReplaceChild("trim_pp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6483F, -0.4500F, 0.0000F, 5.2966F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0561F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -6.7264F, 14.4144F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_54_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6065F, -0.7500F, -2.0500F, 7.2130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0781F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -6.7264F, -14.4144F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_55_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6065F, -0.7500F, 0.0000F, 7.2130F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0781F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -5.6264F, 14.5344F, 0.0000F, 0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14_0_trim_sp_14 = rootPart_0_hull_7_gunwale_56_trim_sy_14.addOrReplaceChild("trim_sp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6609F, -0.4500F, -0.5000F, 5.3217F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0781F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(19.9720F, -5.6264F, -14.5344F, 0.0000F, -0.2652F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14_0_trim_pp_14 = rootPart_0_hull_7_gunwale_57_trim_py_14.addOrReplaceChild("trim_pp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6609F, -0.4500F, 0.0000F, 5.3217F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0781F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -7.2554F, 12.8195F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_58_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6186F, -0.7500F, -2.0500F, 7.2373F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0999F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -7.2554F, -12.8195F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_59_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6186F, -0.7500F, 0.0000F, 7.2373F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0999F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -6.1554F, 12.9395F, 0.0000F, 0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15_0_trim_sp_15 = rootPart_0_hull_7_gunwale_60_trim_sy_15.addOrReplaceChild("trim_sp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6718F, -0.4500F, -0.5000F, 5.3435F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0999F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6783F, -6.1554F, -12.9395F, 0.0000F, -0.2798F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15_0_trim_pp_15 = rootPart_0_hull_7_gunwale_61_trim_py_15.addOrReplaceChild("trim_pp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6718F, -0.4500F, 0.0000F, 5.3435F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0999F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -7.9165F, 11.1408F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_62_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6296F, -0.7500F, -2.0500F, 7.2592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1214F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -7.9165F, -11.1408F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_63_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6296F, -0.7500F, 0.0000F, 7.2592F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1214F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -6.8165F, 11.2608F, 0.0000F, 0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16_0_trim_sp_16 = rootPart_0_hull_7_gunwale_64_trim_sy_16.addOrReplaceChild("trim_sp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6816F, -0.4500F, -0.5000F, 5.3632F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1214F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(31.3846F, -6.8165F, -11.2608F, 0.0000F, -0.2924F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16_0_trim_pp_16 = rootPart_0_hull_7_gunwale_65_trim_py_16.addOrReplaceChild("trim_pp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6816F, -0.4500F, 0.0000F, 5.3632F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1214F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -8.7099F, 9.3888F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_66_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6397F, -0.7500F, -2.0500F, 7.2794F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1428F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -8.7099F, -9.3888F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_67_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6397F, -0.7500F, 0.0000F, 7.2794F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1428F));
        PartDefinition rootPart_0_hull_7_gunwale_68_trim_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -7.6099F, 9.5088F, 0.0000F, 0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_68_trim_sy_17_0_trim_sp_17 = rootPart_0_hull_7_gunwale_68_trim_sy_17.addOrReplaceChild("trim_sp_17", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6907F, -0.4500F, -0.5000F, 5.3815F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1428F));
        PartDefinition rootPart_0_hull_7_gunwale_69_trim_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(37.0909F, -7.6099F, -9.5088F, 0.0000F, -0.3034F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_69_trim_py_17_0_trim_pp_17 = rootPart_0_hull_7_gunwale_69_trim_py_17.addOrReplaceChild("trim_pp_17", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6907F, -0.4500F, 0.0000F, 5.3815F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1428F));
        PartDefinition rootPart_0_hull_7_gunwale_70_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -9.6355F, 7.5709F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_70_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_70_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6492F, -0.7500F, -2.0500F, 7.2985F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_7_gunwale_71_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -9.6355F, -7.5709F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_71_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_71_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6492F, -0.7500F, 0.0000F, 7.2985F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_7_gunwale_72_trim_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -8.5355F, 7.6909F, 0.0000F, 0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_72_trim_sy_18_0_trim_sp_18 = rootPart_0_hull_7_gunwale_72_trim_sy_18.addOrReplaceChild("trim_sp_18", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6993F, -0.4500F, -0.5000F, 5.3986F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_7_gunwale_73_trim_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(42.7972F, -8.5355F, -7.6909F, 0.0000F, -0.3134F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_73_trim_py_18_0_trim_pp_18 = rootPart_0_hull_7_gunwale_73_trim_py_18.addOrReplaceChild("trim_pp_18", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.6993F, -0.4500F, 0.0000F, 5.3986F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_7_gunwale_74_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -10.6934F, 5.6925F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_74_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_74_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6583F, -0.7500F, -2.0500F, 7.3166F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_75_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -10.6934F, -5.6925F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_75_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_75_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6583F, -0.7500F, 0.0000F, 7.3166F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_76_trim_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -9.5934F, 5.8125F, 0.0000F, 0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_76_trim_sy_19_0_trim_sp_19 = rootPart_0_hull_7_gunwale_76_trim_sy_19.addOrReplaceChild("trim_sp_19", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7075F, -0.4500F, -0.5000F, 5.4150F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_77_trim_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(48.5035F, -9.5934F, -5.8125F, 0.0000F, -0.3226F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_77_trim_py_19_0_trim_pp_19 = rootPart_0_hull_7_gunwale_77_trim_py_19.addOrReplaceChild("trim_pp_19", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7075F, -0.4500F, 0.0000F, 5.4150F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1847F));
        PartDefinition rootPart_0_hull_7_gunwale_78_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -11.8835F, 3.7580F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_78_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_78_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6670F, -0.7500F, -2.0500F, 7.3341F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2053F));
        PartDefinition rootPart_0_hull_7_gunwale_79_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -11.8835F, -3.7580F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_79_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_79_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6670F, -0.7500F, 0.0000F, 7.3341F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2053F));
        PartDefinition rootPart_0_hull_7_gunwale_80_trim_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -10.7835F, 3.8780F, 0.0000F, 0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_80_trim_sy_20_0_trim_sp_20 = rootPart_0_hull_7_gunwale_80_trim_sy_20.addOrReplaceChild("trim_sp_20", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7153F, -0.4500F, -0.5000F, 5.4307F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2053F));
        PartDefinition rootPart_0_hull_7_gunwale_81_trim_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(54.2098F, -10.7835F, -3.8780F, 0.0000F, -0.3311F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_81_trim_py_20_0_trim_pp_20 = rootPart_0_hull_7_gunwale_81_trim_py_20.addOrReplaceChild("trim_pp_20", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.7153F, -0.4500F, 0.0000F, 5.4307F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2053F));
        PartDefinition rootPart_0_hull_7_gunwale_82_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -13.2058F, 1.7705F, 0.0000F, 0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_82_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_82_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6755F, -0.7500F, -2.0500F, 7.3510F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2256F));
        PartDefinition rootPart_0_hull_7_gunwale_83_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(59.9161F, -13.2058F, -1.7705F, 0.0000F, -0.3392F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_83_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_83_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.6755F, -0.7500F, 0.0000F, 7.3510F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2256F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-48.9600F, -0.7000F, -5.3157F, 7.3443F, 1.3500F, 10.7813F)
            .texOffs(64, 0).addBox(-41.9657F, -0.7000F, -7.4737F, 7.3443F, 1.3500F, 7.6237F)
            .texOffs(64, 0).addBox(-41.9657F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 7.6237F)
            .texOffs(64, 0).addBox(-34.9714F, -0.7000F, -9.5544F, 7.3443F, 1.3500F, 9.7044F)
            .texOffs(64, 0).addBox(-34.9714F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 9.7044F)
            .texOffs(64, 0).addBox(-27.9771F, -0.7000F, -11.5439F, 7.3443F, 1.3500F, 11.6939F)
            .texOffs(64, 0).addBox(-27.9771F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 11.6939F)
            .texOffs(64, 0).addBox(-20.9829F, -0.7000F, -13.4216F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(-20.9829F, -0.7000F, -4.4739F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(-20.9829F, -0.7000F, 4.4739F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(-13.9886F, -0.7000F, -15.1514F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(-13.9886F, -0.7000F, -5.0505F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(-13.9886F, -0.7000F, 5.0505F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(-6.9943F, -0.7000F, -16.6490F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(-6.9943F, -0.7000F, -5.5497F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(-6.9943F, -0.7000F, 5.5497F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, -16.6490F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, -5.5497F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(0.0000F, -0.7000F, 5.5497F, 7.3443F, 1.3500F, 11.2493F)
            .texOffs(64, 0).addBox(6.9943F, -0.7000F, -15.1514F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(6.9943F, -0.7000F, -5.0505F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(6.9943F, -0.7000F, 5.0505F, 7.3443F, 1.3500F, 10.2509F)
            .texOffs(64, 0).addBox(13.9886F, -0.7000F, -13.4216F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(13.9886F, -0.7000F, -4.4739F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(13.9886F, -0.7000F, 4.4739F, 7.3443F, 1.3500F, 9.0977F)
            .texOffs(64, 0).addBox(20.9829F, -0.7000F, -11.5439F, 7.3443F, 1.3500F, 11.6939F)
            .texOffs(64, 0).addBox(20.9829F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 11.6939F)
            .texOffs(64, 0).addBox(27.9771F, -0.7000F, -9.5544F, 7.3443F, 1.3500F, 9.7044F)
            .texOffs(64, 0).addBox(27.9771F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 9.7044F)
            .texOffs(64, 0).addBox(34.9714F, -0.7000F, -7.4737F, 7.3443F, 1.3500F, 7.6237F)
            .texOffs(64, 0).addBox(34.9714F, -0.7000F, 0.0000F, 7.3443F, 1.3500F, 7.6237F)
            .texOffs(64, 0).addBox(41.9657F, -0.7000F, -5.3157F, 7.3443F, 1.3500F, 10.7813F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-35.3954F, -3.4000F, -8.6437F, 3.0000F, 1.0000F, 8.7937F)
            .texOffs(64, 0).addBox(-35.3954F, -3.4000F, 0.0000F, 3.0000F, 1.0000F, 8.7937F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-21.8372F, -3.4000F, -12.4714F, 3.0000F, 1.0000F, 12.6214F)
            .texOffs(64, 0).addBox(-21.8372F, -3.4000F, 0.0000F, 3.0000F, 1.0000F, 12.6214F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-8.2791F, -3.4000F, -15.7854F, 3.0000F, 1.0000F, 10.6736F)
            .texOffs(64, 0).addBox(-8.2791F, -3.4000F, -5.2618F, 3.0000F, 1.0000F, 10.6736F)
            .texOffs(64, 0).addBox(-8.2791F, -3.4000F, 5.2618F, 3.0000F, 1.0000F, 10.6736F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(5.2791F, -3.4000F, -15.7854F, 3.0000F, 1.0000F, 10.6736F)
            .texOffs(64, 0).addBox(5.2791F, -3.4000F, -5.2618F, 3.0000F, 1.0000F, 10.6736F)
            .texOffs(64, 0).addBox(5.2791F, -3.4000F, 5.2618F, 3.0000F, 1.0000F, 10.6736F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(18.8372F, -3.4000F, -12.4714F, 3.0000F, 1.0000F, 12.6214F)
            .texOffs(64, 0).addBox(18.8372F, -3.4000F, 0.0000F, 3.0000F, 1.0000F, 12.6214F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_5_seat_5 = rootPart_2_seating.addOrReplaceChild("seat_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(32.3954F, -3.4000F, -8.6437F, 3.0000F, 1.0000F, 8.7937F)
            .texOffs(64, 0).addBox(32.3954F, -3.4000F, 0.0000F, 3.0000F, 1.0000F, 8.7937F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-27.6185F, -7.8424F, -12.5636F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-27.6185F, -7.8424F, 12.5636F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-9.2062F, -6.2936F, -17.3482F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-9.2062F, -6.2936F, 17.3482F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(9.2062F, -6.2721F, -17.3482F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(9.2062F, -6.2721F, 17.3482F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_row_L_4 = rootPart_3_propulsion.addOrReplaceChild("row_L_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(27.6185F, -7.6488F, -12.5636F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_7_row_R_4 = rootPart_3_propulsion.addOrReplaceChild("row_R_4", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(27.6185F, -7.6488F, 12.5636F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_8_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(61.5692F, -2.5000F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-29.4732F, -26.5000F, -11.0988F, 1.5000F, 20.3154F, 1.5000F)
            .texOffs(48, 36).addBox(-29.4732F, -26.5000F, 9.5988F, 1.5000F, 20.3154F, 1.5000F)
            .texOffs(0, 36).addBox(-29.4232F, -27.1000F, -11.0488F, 1.4000F, 1.2000F, 11.1988F)
            .texOffs(0, 36).addBox(-29.4232F, -27.1000F, 0.0000F, 1.4000F, 1.2000F, 11.1988F)
            .texOffs(0, 36).addBox(-29.3232F, -30.1000F, -6.7917F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(-29.3232F, -30.1000F, 5.5917F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(48, 36).addBox(-7.7132F, -26.5000F, -16.6958F, 1.5000F, 22.0892F, 1.5000F)
            .texOffs(48, 36).addBox(-7.7132F, -26.5000F, 15.1958F, 1.5000F, 22.0892F, 1.5000F)
            .texOffs(0, 36).addBox(-7.6632F, -27.1000F, -16.6458F, 1.4000F, 1.2000F, 11.2472F)
            .texOffs(0, 36).addBox(-7.6632F, -27.1000F, -5.5486F, 1.4000F, 1.2000F, 11.2472F)
            .texOffs(0, 36).addBox(-7.6632F, -27.1000F, 5.5486F, 1.4000F, 1.2000F, 11.2472F)
            .texOffs(0, 36).addBox(-7.5632F, -30.1000F, -10.4298F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(-7.5632F, -30.1000F, 9.2298F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(48, 36).addBox(14.0468F, -26.5000F, -14.8569F, 1.5000F, 21.7554F, 1.5000F)
            .texOffs(48, 36).addBox(14.0468F, -26.5000F, 13.3569F, 1.5000F, 21.7554F, 1.5000F)
            .texOffs(0, 36).addBox(14.0968F, -27.1000F, -14.8069F, 1.4000F, 1.2000F, 10.0213F)
            .texOffs(0, 36).addBox(14.0968F, -27.1000F, -4.9356F, 1.4000F, 1.2000F, 10.0213F)
            .texOffs(0, 36).addBox(14.0968F, -27.1000F, 4.9356F, 1.4000F, 1.2000F, 10.0213F)
            .texOffs(0, 36).addBox(14.1968F, -30.1000F, -9.2345F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(14.1968F, -30.1000F, 8.0345F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(48, 36).addBox(35.8068F, -26.5000F, -8.8006F, 1.5000F, 20.2000F, 1.5000F)
            .texOffs(48, 36).addBox(35.8068F, -26.5000F, 7.3006F, 1.5000F, 20.2000F, 1.5000F)
            .texOffs(0, 36).addBox(35.8568F, -27.1000F, -8.7506F, 1.4000F, 1.2000F, 8.9006F)
            .texOffs(0, 36).addBox(35.8568F, -27.1000F, 0.0000F, 1.4000F, 1.2000F, 8.9006F)
            .texOffs(0, 36).addBox(35.9568F, -30.1000F, -5.2979F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(35.9568F, -30.1000F, 4.0979F, 1.2000F, 3.2000F, 1.2000F)
            .texOffs(0, 36).addBox(-28.7232F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(-17.8432F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(-6.9632F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(3.9168F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(14.7968F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F)
            .texOffs(0, 36).addBox(25.6768F, -32.3000F, -1.2000F, 11.2800F, 1.4000F, 2.4000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_0_roof_p_0 = rootPart_5_canopy.addOrReplaceChild("roof_p_0", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-28.7232F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_1_roof_s_0 = rootPart_5_canopy.addOrReplaceChild("roof_s_0", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-28.7232F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_2_roof_p_1 = rootPart_5_canopy.addOrReplaceChild("roof_p_1", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-17.8432F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_3_roof_s_1 = rootPart_5_canopy.addOrReplaceChild("roof_s_1", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-17.8432F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_4_roof_p_2 = rootPart_5_canopy.addOrReplaceChild("roof_p_2", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-6.9632F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_5_roof_s_2 = rootPart_5_canopy.addOrReplaceChild("roof_s_2", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(-6.9632F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_6_roof_p_3 = rootPart_5_canopy.addOrReplaceChild("roof_p_3", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(3.9168F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_7_roof_s_3 = rootPart_5_canopy.addOrReplaceChild("roof_s_3", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(3.9168F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_8_roof_p_4 = rootPart_5_canopy.addOrReplaceChild("roof_p_4", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(14.7968F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_9_roof_s_4 = rootPart_5_canopy.addOrReplaceChild("roof_s_4", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(14.7968F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_10_roof_p_5 = rootPart_5_canopy.addOrReplaceChild("roof_p_5", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -14.0000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(25.6768F, -30.9000F, 0.0000F, -0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy_11_roof_s_5 = rootPart_5_canopy.addOrReplaceChild("roof_s_5", CubeListBuilder.create()
            .texOffs(0, 64).addBox(-0.2500F, 0.0000F, -0.6000F, 11.4300F, 1.8000F, 14.6000F), PartPose.offsetAndRotation(25.6768F, -30.9000F, 0.0000F, 0.2700F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-11.2985F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(10.0431F, -0.7000F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-18.8308F, -0.7000F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(17.5754F, -0.7000F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-67.1692F, -17.1000F, -1.3000F, 2.2000F, 2.2000F, 2.6000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
