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

public final class PirateFrigateModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "pirate_frigate"), "main");

    public PirateFrigateModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2128F, -0.3000F, -0.6000F, 8.4255F, 2.0000F, 1.2000F), PartPose.offsetAndRotation(-77.5385F, 3.3391F, 0.0000F, 0.0000F, 0.0000F, 0.1050F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2086F, -0.3000F, -0.8188F, 8.4171F, 2.0000F, 1.6376F), PartPose.offsetAndRotation(-70.1538F, 4.0750F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2049F, -0.3000F, -1.3016F, 8.4098F, 2.0000F, 2.6033F), PartPose.offsetAndRotation(-62.7692F, 4.7270F, 0.0000F, 0.0000F, 0.0000F, 0.0825F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2018F, -0.3000F, -1.4000F, 8.4035F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-55.3846F, 5.2964F, 0.0000F, 0.0000F, 0.0000F, 0.0714F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1991F, -0.3000F, -1.4000F, 8.3982F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-48.0000F, 5.7848F, 0.0000F, 0.0000F, 0.0000F, 0.0606F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1969F, -0.3000F, -1.4000F, 8.3939F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-40.6154F, 6.1940F, 0.0000F, 0.0000F, 0.0000F, 0.0501F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1952F, -0.3000F, -1.4000F, 8.3905F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-33.2308F, 6.5259F, 0.0000F, 0.0000F, 0.0000F, 0.0398F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1939F, -0.3000F, -1.4000F, 8.3879F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-25.8462F, 6.7829F, 0.0000F, 0.0000F, 0.0000F, 0.0298F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1931F, -0.3000F, -1.4000F, 8.3861F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-18.4615F, 6.9677F, 0.0000F, 0.0000F, 0.0000F, 0.0203F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1925F, -0.3000F, -1.4000F, 8.3851F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-11.0769F, 7.0841F, 0.0000F, 0.0000F, 0.0000F, 0.0113F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1923F, -0.3000F, -1.4000F, 8.3847F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(-3.6923F, 7.1379F, 0.0000F, 0.0000F, 0.0000F, 0.0033F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1923F, -0.3000F, -1.4000F, 8.3847F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(3.6923F, 7.1379F, 0.0000F, 0.0000F, 0.0000F, -0.0033F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1925F, -0.3000F, -1.4000F, 8.3851F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(11.0769F, 7.0841F, 0.0000F, 0.0000F, 0.0000F, -0.0113F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1931F, -0.3000F, -1.4000F, 8.3861F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(18.4615F, 6.9677F, 0.0000F, 0.0000F, 0.0000F, -0.0203F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1939F, -0.3000F, -1.4000F, 8.3879F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(25.8462F, 6.7829F, 0.0000F, 0.0000F, 0.0000F, -0.0298F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1952F, -0.3000F, -1.4000F, 8.3905F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(33.2308F, 6.5259F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1969F, -0.3000F, -1.4000F, 8.3939F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(40.6154F, 6.1940F, 0.0000F, 0.0000F, 0.0000F, -0.0501F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.1991F, -0.3000F, -1.4000F, 8.3982F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(48.0000F, 5.7848F, 0.0000F, 0.0000F, 0.0000F, -0.0606F));
        PartDefinition rootPart_0_hull_0_keel_18_keel_grp_18 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2018F, -0.3000F, -1.4000F, 8.4035F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(55.3846F, 5.2964F, 0.0000F, 0.0000F, 0.0000F, -0.0714F));
        PartDefinition rootPart_0_hull_0_keel_19_keel_grp_19 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2049F, -0.3000F, -1.4000F, 8.4098F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(62.7692F, 4.7270F, 0.0000F, 0.0000F, 0.0000F, -0.0825F));
        PartDefinition rootPart_0_hull_0_keel_20_keel_grp_20 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2086F, -0.3000F, -1.4000F, 8.4171F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(70.1538F, 4.0750F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_0_keel_21_keel_grp_21 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.2128F, -0.3000F, -1.4000F, 8.4255F, 2.0000F, 2.8000F), PartPose.offsetAndRotation(77.5385F, 3.3391F, 0.0000F, 0.0000F, 0.0000F, -0.1050F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2628F, -1.1500F, -0.4000F, 8.5255F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-77.5385F, 3.3391F, 0.0000F, 0.0000F, 0.0000F, 0.1050F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, 3.3391F, -1.5444F, 0.0000F, 0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4468F, -1.3500F, 0.0000F, 8.8937F, 1.6000F, 1.3972F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0983F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, 3.3391F, 1.5444F, 0.0000F, -0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4468F, -1.3500F, -1.3972F, 8.8937F, 1.6000F, 1.3972F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0983F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2586F, -1.1500F, -2.6814F, 8.5171F, 1.5500F, 5.5127F), PartPose.offsetAndRotation(-70.1538F, 4.0750F, 0.0000F, 0.0000F, 0.0000F, 0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, 4.0750F, -4.2988F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4348F, -1.3500F, 0.0000F, 8.8696F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0879F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, 4.0750F, 4.2988F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4348F, -1.3500F, -2.5500F, 8.8696F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0879F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2549F, -1.1500F, -5.4013F, 8.5098F, 1.5500F, 10.9525F), PartPose.offsetAndRotation(-62.7692F, 4.7270F, 0.0000F, 0.0000F, 0.0000F, 0.0825F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, 4.7270F, -6.9814F, 0.0000F, 0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4220F, -1.3500F, 0.0000F, 8.8441F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, 4.7270F, 6.9814F, 0.0000F, -0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4220F, -1.3500F, -2.5500F, 8.8441F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0777F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2518F, -1.1500F, -8.0465F, 8.5035F, 1.5500F, 8.1965F)
            .texOffs(64, 0).addBox(-4.2518F, -1.1500F, 0.0000F, 8.5035F, 1.5500F, 8.1965F), PartPose.offsetAndRotation(-55.3846F, 5.2964F, 0.0000F, 0.0000F, 0.0000F, 0.0714F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, 5.2964F, -9.5858F, 0.0000F, 0.3341F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4085F, -1.3500F, 0.0000F, 8.8170F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0675F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, 5.2964F, 9.5858F, 0.0000F, -0.3341F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.4085F, -1.3500F, -2.5500F, 8.8170F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0675F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2491F, -1.1500F, -10.6102F, 8.4982F, 1.5500F, 10.7602F)
            .texOffs(64, 0).addBox(-4.2491F, -1.1500F, 0.0000F, 8.4982F, 1.5500F, 10.7602F), PartPose.offsetAndRotation(-48.0000F, 5.7848F, 0.0000F, 0.0000F, 0.0000F, 0.0606F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, 5.7848F, -12.1044F, 0.0000F, 0.3232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3939F, -1.3500F, 0.0000F, 8.7879F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0575F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, 5.7848F, 12.1044F, 0.0000F, -0.3232F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3939F, -1.3500F, -2.5500F, 8.7879F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0575F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, -13.0837F, 8.4939F, 1.5500F, 8.8724F)
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, -4.3612F, 8.4939F, 1.5500F, 8.8724F)
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, 4.3612F, 8.4939F, 1.5500F, 8.8724F), PartPose.offsetAndRotation(-40.6154F, 6.1940F, 0.0000F, 0.0000F, 0.0000F, 0.0501F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, 6.1940F, -14.5272F, 0.0000F, 0.3108F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3781F, -1.3500F, 0.0000F, 8.7563F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, 6.1940F, 14.5272F, 0.0000F, -0.3108F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3781F, -1.3500F, -2.5500F, 8.7563F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, -15.4558F, 8.4905F, 1.5500F, 10.4539F)
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, -5.1519F, 8.4905F, 1.5500F, 10.4539F)
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, 5.1519F, 8.4905F, 1.5500F, 10.4539F), PartPose.offsetAndRotation(-33.2308F, 6.5259F, 0.0000F, 0.0000F, 0.0000F, 0.0398F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, 6.5259F, -16.8412F, 0.0000F, 0.2965F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3607F, -1.3500F, 0.0000F, 8.7215F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0380F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, 6.5259F, 16.8412F, 0.0000F, -0.2965F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3607F, -1.3500F, -2.5500F, 8.7215F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0380F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, -17.7116F, 8.4879F, 1.5500F, 11.9577F)
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, -5.9039F, 8.4879F, 1.5500F, 11.9577F)
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, 5.9039F, 8.4879F, 1.5500F, 11.9577F), PartPose.offsetAndRotation(-25.8462F, 6.7829F, 0.0000F, 0.0000F, 0.0000F, 0.0298F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, 6.7829F, -19.0280F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3412F, -1.3500F, 0.0000F, 8.6823F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0286F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, 6.7829F, 19.0280F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3412F, -1.3500F, -2.5500F, 8.6823F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0286F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, -19.8294F, 8.4861F, 1.5500F, 10.0647F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, -9.9147F, 8.4861F, 1.5500F, 10.0647F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, 0.0000F, 8.4861F, 1.5500F, 10.0647F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, 9.9147F, 8.4861F, 1.5500F, 10.0647F), PartPose.offsetAndRotation(-18.4615F, 6.9677F, 0.0000F, 0.0000F, 0.0000F, 0.0203F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, 6.9677F, -21.0598F, 0.0000F, 0.2576F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3183F, -1.3500F, 0.0000F, 8.6367F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0196F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, 6.9677F, 21.0598F, 0.0000F, -0.2576F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3183F, -1.3500F, -2.5500F, 8.6367F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0196F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, -21.7752F, 8.4851F, 1.5500F, 11.0376F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, -10.8876F, 8.4851F, 1.5500F, 11.0376F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, 0.0000F, 8.4851F, 1.5500F, 11.0376F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, 10.8876F, 8.4851F, 1.5500F, 11.0376F), PartPose.offsetAndRotation(-11.0769F, 7.0841F, 0.0000F, 0.0000F, 0.0000F, 0.0113F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, 7.0841F, -22.8870F, 0.0000F, 0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2898F, -1.3500F, 0.0000F, 8.5797F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0110F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, 7.0841F, 22.8870F, 0.0000F, -0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2898F, -1.3500F, -2.5500F, 8.5797F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0110F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, -23.4838F, 8.4847F, 1.5500F, 11.8919F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, -11.7419F, 8.4847F, 1.5500F, 11.8919F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, 0.0000F, 8.4847F, 1.5500F, 11.8919F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, 11.7419F, 8.4847F, 1.5500F, 11.8919F), PartPose.offsetAndRotation(-3.6923F, 7.1379F, 0.0000F, 0.0000F, 0.0000F, 0.0033F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, 7.1379F, -24.3610F, 0.0000F, 0.1663F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2440F, -1.3500F, 0.0000F, 8.4879F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0032F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, 7.1379F, 24.3610F, 0.0000F, -0.1663F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2440F, -1.3500F, -2.5500F, 8.4879F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0032F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, -23.8920F, 8.4847F, 1.5500F, 12.0960F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, -11.9460F, 8.4847F, 1.5500F, 12.0960F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, 0.0000F, 8.4847F, 1.5500F, 12.0960F)
            .texOffs(64, 0).addBox(-4.2423F, -1.1500F, 11.9460F, 8.4847F, 1.5500F, 12.0960F), PartPose.offsetAndRotation(3.6923F, 7.1379F, 0.0000F, 0.0000F, 0.0000F, -0.0033F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, 7.1379F, -24.5651F, 0.0000F, -0.1121F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2156F, -1.3500F, 0.0000F, 8.4313F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0033F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, 7.1379F, 24.5651F, 0.0000F, 0.1121F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2156F, -1.3500F, -2.5500F, 8.4313F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0033F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, -22.7462F, 8.4851F, 1.5500F, 11.5231F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, -11.3731F, 8.4851F, 1.5500F, 11.5231F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, 0.0000F, 8.4851F, 1.5500F, 11.5231F)
            .texOffs(64, 0).addBox(-4.2425F, -1.1500F, 11.3731F, 8.4851F, 1.5500F, 11.5231F), PartPose.offsetAndRotation(11.0769F, 7.0841F, 0.0000F, 0.0000F, 0.0000F, -0.0113F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, 7.0841F, -23.5766F, 0.0000F, -0.1539F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2365F, -1.3500F, 0.0000F, 8.4730F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0111F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, 7.0841F, 23.5766F, 0.0000F, 0.1539F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2365F, -1.3500F, -2.5500F, 8.4730F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0111F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, -21.4413F, 8.4861F, 1.5500F, 10.8706F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, -10.7206F, 8.4861F, 1.5500F, 10.8706F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, 0.0000F, 8.4861F, 1.5500F, 10.8706F)
            .texOffs(64, 0).addBox(-4.2431F, -1.1500F, 10.7206F, 8.4861F, 1.5500F, 10.8706F), PartPose.offsetAndRotation(18.4615F, 6.9677F, 0.0000F, 0.0000F, 0.0000F, -0.0203F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, 6.9677F, -22.3512F, 0.0000F, -0.1749F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2495F, -1.3500F, 0.0000F, 8.4990F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0199F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, 6.9677F, 22.3512F, 0.0000F, 0.1749F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2495F, -1.3500F, -2.5500F, 8.4990F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0199F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, -20.0210F, 8.4879F, 1.5500F, 10.1605F)
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, -10.0105F, 8.4879F, 1.5500F, 10.1605F)
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, 0.0000F, 8.4879F, 1.5500F, 10.1605F)
            .texOffs(64, 0).addBox(-4.2439F, -1.1500F, 10.0105F, 8.4879F, 1.5500F, 10.1605F), PartPose.offsetAndRotation(25.8462F, 6.7829F, 0.0000F, 0.0000F, 0.0000F, -0.0298F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, 6.7829F, -20.9886F, 0.0000F, -0.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2600F, -1.3500F, 0.0000F, 8.5200F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0293F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, 6.7829F, 20.9886F, 0.0000F, 0.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2600F, -1.3500F, -2.5500F, 8.5200F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0293F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, -18.5082F, 8.4905F, 1.5500F, 9.4041F)
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, -9.2541F, 8.4905F, 1.5500F, 9.4041F)
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, 0.0000F, 8.4905F, 1.5500F, 9.4041F)
            .texOffs(64, 0).addBox(-4.2452F, -1.1500F, 9.2541F, 8.4905F, 1.5500F, 9.4041F), PartPose.offsetAndRotation(33.2308F, 6.5259F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, 6.5259F, -19.5221F, 0.0000F, -0.2021F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2690F, -1.3500F, 0.0000F, 8.5380F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0390F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, 6.5259F, 19.5221F, 0.0000F, 0.2021F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2690F, -1.3500F, -2.5500F, 8.5380F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0390F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, -16.9174F, 8.4939F, 1.5500F, 11.4283F)
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, -5.6391F, 8.4939F, 1.5500F, 11.4283F)
            .texOffs(64, 0).addBox(-4.2469F, -1.1500F, 5.6391F, 8.4939F, 1.5500F, 11.4283F), PartPose.offsetAndRotation(40.6154F, 6.1940F, 0.0000F, 0.0000F, 0.0000F, -0.0501F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, 6.1940F, -17.9703F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2770F, -1.3500F, 0.0000F, 8.5540F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0489F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, 6.1940F, 17.9703F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2770F, -1.3500F, -2.5500F, 8.5540F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0489F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2491F, -1.1500F, -15.2586F, 8.4982F, 1.5500F, 10.3224F)
            .texOffs(64, 0).addBox(-4.2491F, -1.1500F, -5.0862F, 8.4982F, 1.5500F, 10.3224F)
            .texOffs(64, 0).addBox(-4.2491F, -1.1500F, 5.0862F, 8.4982F, 1.5500F, 10.3224F), PartPose.offsetAndRotation(48.0000F, 5.7848F, 0.0000F, 0.0000F, 0.0000F, -0.0606F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, 5.7848F, -16.3455F, 0.0000F, -0.2210F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2843F, -1.3500F, 0.0000F, 8.5686F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0592F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, 5.7848F, 16.3455F, 0.0000F, 0.2210F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2843F, -1.3500F, -2.5500F, 8.5686F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0592F));
        PartDefinition rootPart_0_hull_1_bottom_54_bottom_grp_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2518F, -1.1500F, -13.5393F, 8.5035F, 1.5500F, 9.1762F)
            .texOffs(64, 0).addBox(-4.2518F, -1.1500F, -4.5131F, 8.5035F, 1.5500F, 9.1762F)
            .texOffs(64, 0).addBox(-4.2518F, -1.1500F, 4.5131F, 8.5035F, 1.5500F, 9.1762F), PartPose.offsetAndRotation(55.3846F, 5.2964F, 0.0000F, 0.0000F, 0.0000F, -0.0714F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_18", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, 5.2964F, -14.6564F, 0.0000F, -0.2287F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_55_chine_p_18_0_chine_pp_18 = rootPart_0_hull_1_bottom_55_chine_p_18.addOrReplaceChild("chine_pp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2911F, -1.3500F, 0.0000F, 8.5821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0696F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_18", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, 5.2964F, 14.6564F, 0.0000F, 0.2287F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_56_chine_s_18_0_chine_sp_18 = rootPart_0_hull_1_bottom_56_chine_s_18.addOrReplaceChild("chine_sp_18", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2911F, -1.3500F, -2.5500F, 8.5821F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0696F));
        PartDefinition rootPart_0_hull_1_bottom_57_bottom_grp_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2549F, -1.1500F, -11.7653F, 8.5098F, 1.5500F, 11.9153F)
            .texOffs(64, 0).addBox(-4.2549F, -1.1500F, 0.0000F, 8.5098F, 1.5500F, 11.9153F), PartPose.offsetAndRotation(62.7692F, 4.7270F, 0.0000F, 0.0000F, 0.0000F, -0.0825F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_19", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, 4.7270F, -12.9098F, 0.0000F, -0.2358F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_58_chine_p_19_0_chine_pp_19 = rootPart_0_hull_1_bottom_58_chine_p_19.addOrReplaceChild("chine_pp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2974F, -1.3500F, 0.0000F, 8.5947F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0802F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_19", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, 4.7270F, 12.9098F, 0.0000F, 0.2358F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_59_chine_s_19_0_chine_sp_19 = rootPart_0_hull_1_bottom_59_chine_s_19.addOrReplaceChild("chine_sp_19", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2974F, -1.3500F, -2.5500F, 8.5947F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0802F));
        PartDefinition rootPart_0_hull_1_bottom_60_bottom_grp_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2586F, -1.1500F, -9.9413F, 8.5171F, 1.5500F, 10.0913F)
            .texOffs(64, 0).addBox(-4.2586F, -1.1500F, 0.0000F, 8.5171F, 1.5500F, 10.0913F), PartPose.offsetAndRotation(70.1538F, 4.0750F, 0.0000F, 0.0000F, 0.0000F, -0.0937F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_20", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, 4.0750F, -11.1108F, 0.0000F, -0.2422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_61_chine_p_20_0_chine_pp_20 = rootPart_0_hull_1_bottom_61_chine_p_20.addOrReplaceChild("chine_pp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3033F, -1.3500F, 0.0000F, 8.6066F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0909F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_20", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, 4.0750F, 11.1108F, 0.0000F, 0.2422F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_62_chine_s_20_0_chine_sp_20 = rootPart_0_hull_1_bottom_62_chine_s_20.addOrReplaceChild("chine_sp_20", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3033F, -1.3500F, -2.5500F, 8.6066F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0909F));
        PartDefinition rootPart_0_hull_1_bottom_63_bottom_grp_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.2628F, -1.1500F, -8.0710F, 8.5255F, 1.5500F, 8.2210F)
            .texOffs(64, 0).addBox(-4.2628F, -1.1500F, 0.0000F, 8.5255F, 1.5500F, 8.2210F), PartPose.offsetAndRotation(77.5385F, 3.3391F, 0.0000F, 0.0000F, 0.0000F, -0.1050F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_21", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, 3.3391F, -9.2636F, 0.0000F, -0.2481F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_64_chine_p_21_0_chine_pp_21 = rootPart_0_hull_1_bottom_64_chine_p_21.addOrReplaceChild("chine_pp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3089F, -1.3500F, 0.0000F, 8.6178F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1018F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_21", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, 3.3391F, 9.2636F, 0.0000F, 0.2481F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_65_chine_s_21_0_chine_sp_21 = rootPart_0_hull_1_bottom_65_chine_s_21.addOrReplaceChild("chine_sp_21", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.3089F, -1.3500F, -2.5500F, 8.6178F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1018F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-37.3415F, -6.9912F, -17.2836F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(-13.5138F, -6.2168F, -23.9727F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(10.3138F, -6.2362F, -24.7150F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(34.1415F, -7.1654F, -20.2144F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -14.9787F, -1.7253F, 0.0000F, 0.3554F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.1884F, -3.7536F, 0.0000F, 8.6268F, 7.5071F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1975F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -7.9216F, -1.8751F, 0.0000F, 0.3678F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2069F, -3.9286F, 0.0000F, 8.6637F, 7.8571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1575F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -0.5145F, -1.7944F, 0.0000F, 0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_0_2_0_port_p_0_2 = rootPart_0_hull_2_port_side_2_port_y_0_2.addOrReplaceChild("port_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.1968F, -3.9286F, 0.0000F, 8.6437F, 7.8571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1182F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -13.4786F, -4.4342F, 0.0000F, 0.3478F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_3_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4275F, -3.6007F, 0.0000F, 8.8549F, 7.2014F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1794F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -6.7272F, -4.6825F, 0.0000F, 0.3588F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_4_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4435F, -3.7757F, 0.0000F, 8.8870F, 7.5514F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1425F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, 0.3743F, -4.5488F, 0.0000F, 0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_1_2_0_port_p_1_2 = rootPart_0_hull_2_port_side_5_port_y_1_2.addOrReplaceChild("port_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4348F, -3.7757F, 0.0000F, 8.8696F, 7.5514F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1063F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -12.1303F, -7.0766F, 0.0000F, 0.3395F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_6_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4158F, -3.4615F, 0.0000F, 8.8316F, 6.9229F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -5.6574F, -7.4119F, 0.0000F, 0.3492F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_7_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4295F, -3.6365F, 0.0000F, 8.8589F, 7.2729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1275F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, 1.1655F, -7.2314F, 0.0000F, 0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_2_2_0_port_p_2_2 = rootPart_0_hull_2_port_side_8_port_y_2_2.addOrReplaceChild("port_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4220F, -3.6365F, 0.0000F, 8.8441F, 7.2729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0944F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -10.9335F, -9.6463F, 0.0000F, 0.3302F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_9_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4032F, -3.3360F, 0.0000F, 8.8065F, 6.6719F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1426F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -4.7115F, -10.0570F, 0.0000F, 0.3387F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_10_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4147F, -3.5110F, 0.0000F, 8.8294F, 7.0219F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1124F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, 1.8604F, -9.8358F, 0.0000F, 0.3341F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_3_2_0_port_p_3_2 = rootPart_0_hull_2_port_side_11_port_y_3_2.addOrReplaceChild("port_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4085F, -3.5110F, 0.0000F, 8.8170F, 7.0219F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0826F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -9.8879F, -12.1352F, 0.0000F, 0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_12_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3896F, -3.2245F, 0.0000F, 8.7793F, 6.4491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1241F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -3.8888F, -12.6102F, 0.0000F, 0.3271F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_13_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3990F, -3.3995F, 0.0000F, 8.7980F, 6.7991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0973F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, 2.4603F, -12.3544F, 0.0000F, 0.3232F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_4_2_0_port_p_4_2 = rootPart_0_hull_2_port_side_14_port_y_4_2.addOrReplaceChild("port_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3939F, -3.3995F, 0.0000F, 8.7879F, 6.7991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0708F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -8.9932F, -14.5333F, 0.0000F, 0.3081F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_15_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3747F, -3.1274F, 0.0000F, 8.7495F, 6.2549F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1053F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -3.1883F, -15.0618F, 0.0000F, 0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_16_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3821F, -3.3024F, 0.0000F, 8.7642F, 6.6049F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0822F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, 2.9666F, -14.7772F, 0.0000F, 0.3108F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_5_2_0_port_p_5_2 = rootPart_0_hull_2_port_side_17_port_y_5_2.addOrReplaceChild("port_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3781F, -3.3024F, 0.0000F, 8.7563F, 6.6049F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0592F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -8.2492F, -16.8274F, 0.0000F, 0.2943F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_18_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3582F, -3.0450F, 0.0000F, 8.7164F, 6.0900F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0865F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -2.6091F, -17.3989F, 0.0000F, 0.2990F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_19_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3637F, -3.2200F, 0.0000F, 8.7274F, 6.4400F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0670F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, 3.3809F, -17.0912F, 0.0000F, 0.2965F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_6_2_0_port_p_6_2 = rootPart_0_hull_2_port_side_20_port_y_6_2.addOrReplaceChild("port_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3607F, -3.2200F, 0.0000F, 8.7215F, 6.4400F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -7.6554F, -18.9991F, 0.0000F, 0.2777F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_21_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3394F, -2.9777F, 0.0000F, 8.6788F, 5.9553F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0675F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -2.1501F, -19.6034F, 0.0000F, 0.2812F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_22_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3432F, -3.1527F, 0.0000F, 8.6865F, 6.3053F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0519F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, 3.7052F, -19.2780F, 0.0000F, 0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_7_2_0_port_p_7_2 = rootPart_0_hull_2_port_side_23_port_y_7_2.addOrReplaceChild("port_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3412F, -3.1527F, 0.0000F, 8.6823F, 6.3053F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0364F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -7.2114F, -21.0201F, 0.0000F, 0.2565F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_24_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3172F, -2.9258F, 0.0000F, 8.6345F, 5.8516F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0483F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -1.8097F, -21.6478F, 0.0000F, 0.2589F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_25_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3196F, -3.1008F, 0.0000F, 8.6392F, 6.2016F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0368F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, 3.9419F, -21.3098F, 0.0000F, 0.2576F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_8_2_0_port_p_8_2 = rootPart_0_hull_2_port_side_26_port_y_8_2.addOrReplaceChild("port_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3183F, -3.1008F, 0.0000F, 8.6367F, 6.2016F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0253F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -6.9165F, -22.8406F, 0.0000F, 0.2268F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_27_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2893F, -2.8901F, 0.0000F, 8.5786F, 5.7802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0291F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -1.5862F, -23.4827F, 0.0000F, 0.2281F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_28_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2905F, -3.0651F, 0.0000F, 8.5809F, 6.1302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0218F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, 4.0940F, -23.1370F, 0.0000F, 0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_9_2_0_port_p_9_2 = rootPart_0_hull_2_port_side_29_port_y_9_2.addOrReplaceChild("port_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2898F, -3.0651F, 0.0000F, 8.5797F, 6.1302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0146F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -6.7698F, -24.3117F, 0.0000F, 0.1661F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_30_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2439F, -2.8715F, 0.0000F, 8.4877F, 5.7431F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0097F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -1.4767F, -24.9603F, 0.0000F, 0.1665F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_31_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2441F, -3.0465F, 0.0000F, 8.4882F, 6.0931F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0071F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, 4.1664F, -24.6110F, 0.0000F, 0.1663F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_10_2_0_port_p_10_2 = rootPart_0_hull_2_port_side_32_port_y_10_2.addOrReplaceChild("port_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2440F, -3.0465F, 0.0000F, 8.4879F, 6.0931F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0045F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -6.7767F, -24.5158F, 0.0000F, -0.1119F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_33_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2156F, -2.8729F, 0.0000F, 8.4311F, 5.7458F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0117F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -1.4808F, -25.1644F, 0.0000F, -0.1123F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_34_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2157F, -3.0479F, 0.0000F, 8.4314F, 6.0958F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0083F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, 4.1650F, -24.8151F, 0.0000F, -0.1121F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_11_2_0_port_p_11_2 = rootPart_0_hull_2_port_side_35_port_y_11_2.addOrReplaceChild("port_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2156F, -3.0479F, 0.0000F, 8.4313F, 6.0958F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0049F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -6.9509F, -23.5303F, 0.0000F, -0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_36_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_36_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2361F, -2.8970F, 0.0000F, 8.4723F, 5.7940F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0350F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -1.6069F, -24.1724F, 0.0000F, -0.1547F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_37_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_37_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2369F, -3.0720F, 0.0000F, 8.4738F, 6.1440F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0255F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, 4.0871F, -23.8266F, 0.0000F, -0.1539F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_38_port_y_12_2_0_port_p_12_2 = rootPart_0_hull_2_port_side_38_port_y_12_2.addOrReplaceChild("port_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2365F, -3.0720F, 0.0000F, 8.4730F, 6.1440F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0159F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -7.3009F, -22.3116F, 0.0000F, -0.1738F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_39_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_39_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2488F, -2.9437F, 0.0000F, 8.4975F, 5.8874F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0584F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -1.8635F, -22.9392F, 0.0000F, -0.1762F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_40_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_40_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2504F, -3.1187F, 0.0000F, 8.5008F, 6.2374F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0430F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, 3.9240F, -22.6012F, 0.0000F, -0.1749F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_41_port_y_13_2_0_port_p_13_2 = rootPart_0_hull_2_port_side_41_port_y_13_2.addOrReplaceChild("port_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2495F, -3.1187F, 0.0000F, 8.4990F, 6.2374F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0276F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -7.8276F, -20.9597F, 0.0000F, -0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_42_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_42_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2588F, -3.0121F, 0.0000F, 8.5175F, 6.0242F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0817F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -2.2534F, -21.5640F, 0.0000F, -0.1920F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_43_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_43_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2614F, -3.1871F, 0.0000F, 8.5228F, 6.3742F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0607F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, 3.6708F, -21.2386F, 0.0000F, -0.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_44_port_y_14_2_0_port_p_14_2 = rootPart_0_hull_2_port_side_44_port_y_14_2.addOrReplaceChild("port_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2600F, -3.1871F, 0.0000F, 8.5200F, 6.3742F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -8.5316F, -19.5084F, 0.0000F, -0.1998F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_45_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_45_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2672F, -3.1015F, 0.0000F, 8.5345F, 6.2030F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1048F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -2.7786F, -20.0798F, 0.0000F, -0.2047F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_46_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_46_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2710F, -3.2765F, 0.0000F, 8.5421F, 6.5530F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0785F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, 3.3244F, -19.7721F, 0.0000F, -0.2021F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_47_port_y_15_2_0_port_p_15_2 = rootPart_0_hull_2_port_side_47_port_y_15_2.addOrReplaceChild("port_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2690F, -3.2765F, 0.0000F, 8.5380F, 6.5530F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0522F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -9.4133F, -17.9764F, 0.0000F, -0.2093F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_48_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_48_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2747F, -3.2115F, 0.0000F, 8.5494F, 6.4229F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1279F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -3.4404F, -18.5048F, 0.0000F, -0.2155F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_49_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_49_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2798F, -3.3865F, 0.0000F, 8.5595F, 6.7729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0963F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, 2.8826F, -18.2203F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_50_port_y_16_2_0_port_p_16_2 = rootPart_0_hull_2_port_side_50_port_y_16_2.addOrReplaceChild("port_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2770F, -3.3865F, 0.0000F, 8.5540F, 6.7729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0648F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -10.4733F, -16.3763F, 0.0000F, -0.2175F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_51_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_51_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2814F, -3.3416F, 0.0000F, 8.5627F, 6.6832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1508F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -4.2400F, -16.8512F, 0.0000F, -0.2250F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_52_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_52_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2878F, -3.5166F, 0.0000F, 8.5756F, 7.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1142F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, 2.3432F, -16.5955F, 0.0000F, -0.2210F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_53_port_y_17_2_0_port_p_17_2 = rootPart_0_hull_2_port_side_53_port_y_17_2.addOrReplaceChild("port_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2843F, -3.5166F, 0.0000F, 8.5686F, 7.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0776F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -11.7117F, -14.7169F, 0.0000F, -0.2246F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_54_port_y_18_0_0_port_p_18_0 = rootPart_0_hull_2_port_side_54_port_y_18_0.addOrReplaceChild("port_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2874F, -3.4916F, 0.0000F, 8.5749F, 6.9832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1735F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -5.1785F, -15.1276F, 0.0000F, -0.2336F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_55_port_y_18_1_0_port_p_18_1 = rootPart_0_hull_2_port_side_55_port_y_18_1.addOrReplaceChild("port_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2954F, -3.6666F, 0.0000F, 8.5907F, 7.3332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1320F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, 1.7048F, -14.9064F, 0.0000F, -0.2287F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_56_port_y_18_2_0_port_p_18_2 = rootPart_0_hull_2_port_side_56_port_y_18_2.addOrReplaceChild("port_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2911F, -3.6666F, 0.0000F, 8.5821F, 7.3332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0905F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -13.1289F, -13.0051F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_57_port_y_19_0_0_port_p_19_0 = rootPart_0_hull_2_port_side_57_port_y_19_0.addOrReplaceChild("port_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2930F, -3.6612F, 0.0000F, 8.5861F, 7.3223F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1961F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -6.2566F, -13.3403F, 0.0000F, -0.2413F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_58_port_y_19_1_0_port_p_19_1 = rootPart_0_hull_2_port_side_58_port_y_19_1.addOrReplaceChild("port_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3025F, -3.8362F, 0.0000F, 8.6050F, 7.6723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1498F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, 0.9658F, -13.1598F, 0.0000F, -0.2358F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_59_port_y_19_2_0_port_p_19_2 = rootPart_0_hull_2_port_side_59_port_y_19_2.addOrReplaceChild("port_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2974F, -3.8362F, 0.0000F, 8.5947F, 7.6723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -14.7252F, -11.2462F, 0.0000F, -0.2367F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_60_port_y_20_0_0_port_p_20_0 = rootPart_0_hull_2_port_side_60_port_y_20_0.addOrReplaceChild("port_p_20_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2982F, -3.8500F, 0.0000F, 8.5964F, 7.7001F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2184F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -7.4751F, -11.4945F, 0.0000F, -0.2485F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_61_port_y_20_1_0_port_p_20_1 = rootPart_0_hull_2_port_side_61_port_y_20_1.addOrReplaceChild("port_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3093F, -4.0250F, 0.0000F, 8.6187F, 8.0501F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1676F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, 0.1250F, -11.3608F, 0.0000F, -0.2422F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_62_port_y_20_2_0_port_p_20_2 = rootPart_0_hull_2_port_side_62_port_y_20_2.addOrReplaceChild("port_p_20_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3033F, -4.0250F, 0.0000F, 8.6066F, 8.0501F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1167F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -16.5007F, -9.4445F, 0.0000F, -0.2419F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_63_port_y_21_0_0_port_p_21_0 = rootPart_0_hull_2_port_side_63_port_y_21_0.addOrReplaceChild("port_p_21_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3030F, -4.0580F, 0.0000F, 8.3561F, 8.1159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2405F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -8.8348F, -9.5942F, 0.0000F, -0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_64_port_y_21_1_0_port_p_21_1 = rootPart_0_hull_2_port_side_64_port_y_21_1.addOrReplaceChild("port_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3159F, -4.2330F, 0.0000F, 8.3818F, 8.4659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1853F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -0.8189F, -9.5136F, 0.0000F, -0.2481F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_65_port_y_21_2_0_port_p_21_2 = rootPart_0_hull_2_port_side_65_port_y_21_2.addOrReplaceChild("port_p_21_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3089F, -4.2330F, 0.0000F, 8.3678F, 8.4659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1300F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create()
            .texOffs(110, 50).addBox(-37.3415F, -6.9912F, 16.7836F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(-13.5138F, -6.2168F, 23.4727F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(10.3138F, -6.2362F, 24.2150F, 3.2000F, 2.6000F, 0.5000F)
            .texOffs(110, 50).addBox(34.1415F, -7.1654F, 19.7144F, 3.2000F, 2.6000F, 0.5000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -14.9787F, 1.7253F, 0.0000F, -0.3554F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.1884F, -3.7536F, -1.4500F, 8.6268F, 7.5071F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1975F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -7.9216F, 1.8751F, 0.0000F, -0.3678F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2069F, -3.9286F, -1.4500F, 8.6637F, 7.8571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1575F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -0.5145F, 1.7944F, 0.0000F, -0.3611F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_0_2_0_stbd_p_0_2 = rootPart_0_hull_3_starboard_side_2_stbd_y_0_2.addOrReplaceChild("stbd_p_0_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.1968F, -3.9286F, -1.4500F, 8.6437F, 7.8571F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1182F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -13.4786F, 4.4342F, 0.0000F, -0.3478F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4275F, -3.6007F, -1.4500F, 8.8549F, 7.2014F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1794F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -6.7272F, 4.6825F, 0.0000F, -0.3588F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_4_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4435F, -3.7757F, -1.4500F, 8.8870F, 7.5514F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1425F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, 0.3743F, 4.5488F, 0.0000F, -0.3529F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_1_2_0_stbd_p_1_2 = rootPart_0_hull_3_starboard_side_5_stbd_y_1_2.addOrReplaceChild("stbd_p_1_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4348F, -3.7757F, -1.4500F, 8.8696F, 7.5514F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1063F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -12.1303F, 7.0766F, 0.0000F, -0.3395F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4158F, -3.4615F, -1.4500F, 8.8316F, 6.9229F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -5.6574F, 7.4119F, 0.0000F, -0.3492F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4295F, -3.6365F, -1.4500F, 8.8589F, 7.2729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1275F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, 1.1655F, 7.2314F, 0.0000F, -0.3440F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_2_2_0_stbd_p_2_2 = rootPart_0_hull_3_starboard_side_8_stbd_y_2_2.addOrReplaceChild("stbd_p_2_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4220F, -3.6365F, -1.4500F, 8.8441F, 7.2729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0944F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -10.9335F, 9.6463F, 0.0000F, -0.3302F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_9_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.4032F, -3.3360F, -1.4500F, 8.8065F, 6.6719F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1426F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -4.7115F, 10.0570F, 0.0000F, -0.3387F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_10_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4147F, -3.5110F, -1.4500F, 8.8294F, 7.0219F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1124F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, 1.8604F, 9.8358F, 0.0000F, -0.3341F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_3_2_0_stbd_p_3_2 = rootPart_0_hull_3_starboard_side_11_stbd_y_3_2.addOrReplaceChild("stbd_p_3_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.4085F, -3.5110F, -1.4500F, 8.8170F, 7.0219F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0826F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -9.8879F, 12.1352F, 0.0000F, -0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3896F, -3.2245F, -1.4500F, 8.7793F, 6.4491F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1241F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -3.8888F, 12.6102F, 0.0000F, -0.3271F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3990F, -3.3995F, -1.4500F, 8.7980F, 6.7991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0973F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, 2.4603F, 12.3544F, 0.0000F, -0.3232F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_4_2_0_stbd_p_4_2 = rootPart_0_hull_3_starboard_side_14_stbd_y_4_2.addOrReplaceChild("stbd_p_4_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3939F, -3.3995F, -1.4500F, 8.7879F, 6.7991F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0708F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -8.9932F, 14.5333F, 0.0000F, -0.3081F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_15_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3747F, -3.1274F, -1.4500F, 8.7495F, 6.2549F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1053F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -3.1883F, 15.0618F, 0.0000F, -0.3140F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_16_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3821F, -3.3024F, -1.4500F, 8.7642F, 6.6049F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0822F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, 2.9666F, 14.7772F, 0.0000F, -0.3108F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_5_2_0_stbd_p_5_2 = rootPart_0_hull_3_starboard_side_17_stbd_y_5_2.addOrReplaceChild("stbd_p_5_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3781F, -3.3024F, -1.4500F, 8.7563F, 6.6049F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0592F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -8.2492F, 16.8274F, 0.0000F, -0.2943F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3582F, -3.0450F, -1.4500F, 8.7164F, 6.0900F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0865F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -2.6091F, 17.3989F, 0.0000F, -0.2990F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3637F, -3.2200F, -1.4500F, 8.7274F, 6.4400F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0670F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, 3.3809F, 17.0912F, 0.0000F, -0.2965F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_6_2_0_stbd_p_6_2 = rootPart_0_hull_3_starboard_side_20_stbd_y_6_2.addOrReplaceChild("stbd_p_6_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3607F, -3.2200F, -1.4500F, 8.7215F, 6.4400F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0477F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -7.6554F, 18.9991F, 0.0000F, -0.2777F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_21_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3394F, -2.9777F, -1.4500F, 8.6788F, 5.9553F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0675F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -2.1501F, 19.6034F, 0.0000F, -0.2812F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_22_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3432F, -3.1527F, -1.4500F, 8.6865F, 6.3053F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0519F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, 3.7052F, 19.2780F, 0.0000F, -0.2793F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_7_2_0_stbd_p_7_2 = rootPart_0_hull_3_starboard_side_23_stbd_y_7_2.addOrReplaceChild("stbd_p_7_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3412F, -3.1527F, -1.4500F, 8.6823F, 6.3053F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0364F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -7.2114F, 21.0201F, 0.0000F, -0.2565F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3172F, -2.9258F, -1.4500F, 8.6345F, 5.8516F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0483F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -1.8097F, 21.6478F, 0.0000F, -0.2589F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3196F, -3.1008F, -1.4500F, 8.6392F, 6.2016F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0368F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, 3.9419F, 21.3098F, 0.0000F, -0.2576F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_8_2_0_stbd_p_8_2 = rootPart_0_hull_3_starboard_side_26_stbd_y_8_2.addOrReplaceChild("stbd_p_8_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3183F, -3.1008F, -1.4500F, 8.6367F, 6.2016F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0253F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -6.9165F, 22.8406F, 0.0000F, -0.2268F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_27_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2893F, -2.8901F, -1.4500F, 8.5786F, 5.7802F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0291F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -1.5862F, 23.4827F, 0.0000F, -0.2281F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_28_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2905F, -3.0651F, -1.4500F, 8.5809F, 6.1302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0218F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, 4.0940F, 23.1370F, 0.0000F, -0.2274F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_9_2_0_stbd_p_9_2 = rootPart_0_hull_3_starboard_side_29_stbd_y_9_2.addOrReplaceChild("stbd_p_9_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2898F, -3.0651F, -1.4500F, 8.5797F, 6.1302F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0146F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -6.7698F, 24.3117F, 0.0000F, -0.1661F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2439F, -2.8715F, -1.4500F, 8.4877F, 5.7431F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0097F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -1.4767F, 24.9603F, 0.0000F, -0.1665F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2441F, -3.0465F, -1.4500F, 8.4882F, 6.0931F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0071F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, 4.1664F, 24.6110F, 0.0000F, -0.1663F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_10_2_0_stbd_p_10_2 = rootPart_0_hull_3_starboard_side_32_stbd_y_10_2.addOrReplaceChild("stbd_p_10_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2440F, -3.0465F, -1.4500F, 8.4879F, 6.0931F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0045F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -6.7767F, 24.5158F, 0.0000F, 0.1119F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_33_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2156F, -2.8729F, -1.4500F, 8.4311F, 5.7458F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0117F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -1.4808F, 25.1644F, 0.0000F, 0.1123F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_34_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2157F, -3.0479F, -1.4500F, 8.4314F, 6.0958F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0083F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, 4.1650F, 24.8151F, 0.0000F, 0.1121F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_11_2_0_stbd_p_11_2 = rootPart_0_hull_3_starboard_side_35_stbd_y_11_2.addOrReplaceChild("stbd_p_11_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2156F, -3.0479F, -1.4500F, 8.4313F, 6.0958F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0049F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -6.9509F, 23.5303F, 0.0000F, 0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_36_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_36_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2361F, -2.8970F, -1.4500F, 8.4723F, 5.7940F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0350F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -1.6069F, 24.1724F, 0.0000F, 0.1547F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_37_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_37_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2369F, -3.0720F, -1.4500F, 8.4738F, 6.1440F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0255F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_2", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, 4.0871F, 23.8266F, 0.0000F, 0.1539F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_38_stbd_y_12_2_0_stbd_p_12_2 = rootPart_0_hull_3_starboard_side_38_stbd_y_12_2.addOrReplaceChild("stbd_p_12_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2365F, -3.0720F, -1.4500F, 8.4730F, 6.1440F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0159F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -7.3009F, 22.3116F, 0.0000F, 0.1738F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_39_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_39_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2488F, -2.9437F, -1.4500F, 8.4975F, 5.8874F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0584F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -1.8635F, 22.9392F, 0.0000F, 0.1762F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_40_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_40_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2504F, -3.1187F, -1.4500F, 8.5008F, 6.2374F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0430F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_2", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, 3.9240F, 22.6012F, 0.0000F, 0.1749F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_41_stbd_y_13_2_0_stbd_p_13_2 = rootPart_0_hull_3_starboard_side_41_stbd_y_13_2.addOrReplaceChild("stbd_p_13_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2495F, -3.1187F, -1.4500F, 8.4990F, 6.2374F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0276F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -7.8276F, 20.9597F, 0.0000F, 0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_42_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_42_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2588F, -3.0121F, -1.4500F, 8.5175F, 6.0242F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0817F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -2.2534F, 21.5640F, 0.0000F, 0.1920F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_43_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_43_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2614F, -3.1871F, -1.4500F, 8.5228F, 6.3742F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0607F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_2", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, 3.6708F, 21.2386F, 0.0000F, 0.1900F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_44_stbd_y_14_2_0_stbd_p_14_2 = rootPart_0_hull_3_starboard_side_44_stbd_y_14_2.addOrReplaceChild("stbd_p_14_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2600F, -3.1871F, -1.4500F, 8.5200F, 6.3742F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -8.5316F, 19.5084F, 0.0000F, 0.1998F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_45_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_45_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2672F, -3.1015F, -1.4500F, 8.5345F, 6.2030F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1048F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -2.7786F, 20.0798F, 0.0000F, 0.2047F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_46_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_46_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2710F, -3.2765F, -1.4500F, 8.5421F, 6.5530F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0785F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_2", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, 3.3244F, 19.7721F, 0.0000F, 0.2021F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_47_stbd_y_15_2_0_stbd_p_15_2 = rootPart_0_hull_3_starboard_side_47_stbd_y_15_2.addOrReplaceChild("stbd_p_15_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2690F, -3.2765F, -1.4500F, 8.5380F, 6.5530F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0522F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -9.4133F, 17.9764F, 0.0000F, 0.2093F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_48_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_48_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2747F, -3.2115F, -1.4500F, 8.5494F, 6.4229F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1279F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -3.4404F, 18.5048F, 0.0000F, 0.2155F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_49_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_49_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2798F, -3.3865F, -1.4500F, 8.5595F, 6.7729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0963F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_2", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, 2.8826F, 18.2203F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_50_stbd_y_16_2_0_stbd_p_16_2 = rootPart_0_hull_3_starboard_side_50_stbd_y_16_2.addOrReplaceChild("stbd_p_16_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2770F, -3.3865F, -1.4500F, 8.5540F, 6.7729F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0648F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -10.4733F, 16.3763F, 0.0000F, 0.2175F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_51_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_51_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2814F, -3.3416F, -1.4500F, 8.5627F, 6.6832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1508F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -4.2400F, 16.8512F, 0.0000F, 0.2250F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_52_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_52_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2878F, -3.5166F, -1.4500F, 8.5756F, 7.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1142F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_2", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, 2.3432F, 16.5955F, 0.0000F, 0.2210F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_53_stbd_y_17_2_0_stbd_p_17_2 = rootPart_0_hull_3_starboard_side_53_stbd_y_17_2.addOrReplaceChild("stbd_p_17_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2843F, -3.5166F, -1.4500F, 8.5686F, 7.0332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0776F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_0", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -11.7117F, 14.7169F, 0.0000F, 0.2246F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_54_stbd_y_18_0_0_stbd_p_18_0 = rootPart_0_hull_3_starboard_side_54_stbd_y_18_0.addOrReplaceChild("stbd_p_18_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2874F, -3.4916F, -1.4500F, 8.5749F, 6.9832F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1735F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_1", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -5.1785F, 15.1276F, 0.0000F, 0.2336F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_55_stbd_y_18_1_0_stbd_p_18_1 = rootPart_0_hull_3_starboard_side_55_stbd_y_18_1.addOrReplaceChild("stbd_p_18_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2954F, -3.6666F, -1.4500F, 8.5907F, 7.3332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1320F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_18_2", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, 1.7048F, 14.9064F, 0.0000F, 0.2287F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_56_stbd_y_18_2_0_stbd_p_18_2 = rootPart_0_hull_3_starboard_side_56_stbd_y_18_2.addOrReplaceChild("stbd_p_18_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2911F, -3.6666F, -1.4500F, 8.5821F, 7.3332F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0905F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_0", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -13.1289F, 13.0051F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_57_stbd_y_19_0_0_stbd_p_19_0 = rootPart_0_hull_3_starboard_side_57_stbd_y_19_0.addOrReplaceChild("stbd_p_19_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2930F, -3.6612F, -1.4500F, 8.5861F, 7.3223F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1961F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_1", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -6.2566F, 13.3403F, 0.0000F, 0.2413F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_58_stbd_y_19_1_0_stbd_p_19_1 = rootPart_0_hull_3_starboard_side_58_stbd_y_19_1.addOrReplaceChild("stbd_p_19_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3025F, -3.8362F, -1.4500F, 8.6050F, 7.6723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1498F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_19_2", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, 0.9658F, 13.1598F, 0.0000F, 0.2358F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_59_stbd_y_19_2_0_stbd_p_19_2 = rootPart_0_hull_3_starboard_side_59_stbd_y_19_2.addOrReplaceChild("stbd_p_19_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.2974F, -3.8362F, -1.4500F, 8.5947F, 7.6723F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1036F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_0", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -14.7252F, 11.2462F, 0.0000F, 0.2367F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_60_stbd_y_20_0_0_stbd_p_20_0 = rootPart_0_hull_3_starboard_side_60_stbd_y_20_0.addOrReplaceChild("stbd_p_20_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.2982F, -3.8500F, -1.4500F, 8.5964F, 7.7001F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2184F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_1", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -7.4751F, 11.4945F, 0.0000F, 0.2485F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_61_stbd_y_20_1_0_stbd_p_20_1 = rootPart_0_hull_3_starboard_side_61_stbd_y_20_1.addOrReplaceChild("stbd_p_20_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3093F, -4.0250F, -1.4500F, 8.6187F, 8.0501F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1676F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_20_2", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, 0.1250F, 11.3608F, 0.0000F, 0.2422F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_62_stbd_y_20_2_0_stbd_p_20_2 = rootPart_0_hull_3_starboard_side_62_stbd_y_20_2.addOrReplaceChild("stbd_p_20_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3033F, -4.0250F, -1.4500F, 8.6066F, 8.0501F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1167F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_0", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -16.5007F, 9.4445F, 0.0000F, 0.2419F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_63_stbd_y_21_0_0_stbd_p_21_0 = rootPart_0_hull_3_starboard_side_63_stbd_y_21_0.addOrReplaceChild("stbd_p_21_0", CubeListBuilder.create()
            .texOffs(64, 96).addBox(-4.3030F, -4.0580F, -1.4500F, 8.3561F, 8.1159F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2405F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_1", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -8.8348F, 9.5942F, 0.0000F, 0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_64_stbd_y_21_1_0_stbd_p_21_1 = rootPart_0_hull_3_starboard_side_64_stbd_y_21_1.addOrReplaceChild("stbd_p_21_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3159F, -4.2330F, -1.4500F, 8.3818F, 8.4659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1853F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_21_2", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -0.8189F, 9.5136F, 0.0000F, 0.2481F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_65_stbd_y_21_2_0_stbd_p_21_2 = rootPart_0_hull_3_starboard_side_65_stbd_y_21_2.addOrReplaceChild("stbd_p_21_2", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-4.3089F, -4.2330F, -1.4500F, 8.3678F, 8.4659F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1300F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-83.0308F, -20.1000F, -1.3500F, 3.4000F, 24.4500F, 2.7000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_cutwater_grp = rootPart_0_hull_4_bow.addOrReplaceChild("cutwater_grp", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-1.8000F, -25.4500F, -1.0500F, 3.0000F, 25.8500F, 2.1000F)
            .texOffs(0, 96).addBox(-3.4000F, -26.6500F, -0.9500F, 2.4000F, 2.4000F, 1.9000F), PartPose.offsetAndRotation(-82.2308F, 2.5500F, 0.0000F, 0.0000F, 0.0000F, -0.3400F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(79.9308F, -22.7000F, -7.5000F, 2.6000F, 26.2500F, 7.6500F)
            .texOffs(0, 0).addBox(79.9308F, -22.7000F, 0.0000F, 2.6000F, 26.2500F, 7.6500F)
            .texOffs(64, 96).addBox(80.6308F, -25.3200F, -7.3000F, 2.4000F, 6.1200F, 7.4500F)
            .texOffs(64, 96).addBox(80.6308F, -25.3200F, 0.0000F, 2.4000F, 6.1200F, 7.4500F)
            .texOffs(0, 96).addBox(82.2308F, -24.1000F, -5.4000F, 1.2000F, 2.4000F, 10.9500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-70.6538F, 2.1250F, -2.4639F, 1.0000F, 0.8500F, 5.0777F)
            .texOffs(0, 36).addBox(-55.8846F, 3.3464F, -7.8290F, 1.0000F, 0.8500F, 7.9790F)
            .texOffs(0, 36).addBox(-55.8846F, 3.3464F, 0.0000F, 1.0000F, 0.8500F, 7.9790F)
            .texOffs(0, 36).addBox(-41.1154F, 4.2440F, -12.8662F, 1.0000F, 0.8500F, 13.0162F)
            .texOffs(0, 36).addBox(-41.1154F, 4.2440F, 0.0000F, 1.0000F, 0.8500F, 13.0162F)
            .texOffs(0, 36).addBox(-26.3462F, 4.8329F, -17.4941F, 1.0000F, 0.8500F, 11.8127F)
            .texOffs(0, 36).addBox(-26.3462F, 4.8329F, -5.8314F, 1.0000F, 0.8500F, 11.8127F)
            .texOffs(0, 36).addBox(-26.3462F, 4.8329F, 5.8314F, 1.0000F, 0.8500F, 11.8127F)
            .texOffs(0, 36).addBox(-11.5769F, 5.1341F, -21.5577F, 1.0000F, 0.8500F, 10.9289F)
            .texOffs(0, 36).addBox(-11.5769F, 5.1341F, -10.7789F, 1.0000F, 0.8500F, 10.9289F)
            .texOffs(0, 36).addBox(-11.5769F, 5.1341F, 0.0000F, 1.0000F, 0.8500F, 10.9289F)
            .texOffs(0, 36).addBox(-11.5769F, 5.1341F, 10.7789F, 1.0000F, 0.8500F, 10.9289F)
            .texOffs(0, 36).addBox(3.1923F, 5.1879F, -23.6745F, 1.0000F, 0.8500F, 11.9873F)
            .texOffs(0, 36).addBox(3.1923F, 5.1879F, -11.8373F, 1.0000F, 0.8500F, 11.9873F)
            .texOffs(0, 36).addBox(3.1923F, 5.1879F, 0.0000F, 1.0000F, 0.8500F, 11.9873F)
            .texOffs(0, 36).addBox(3.1923F, 5.1879F, 11.8373F, 1.0000F, 0.8500F, 11.9873F)
            .texOffs(0, 36).addBox(17.9615F, 5.0177F, -21.2238F, 1.0000F, 0.8500F, 10.7619F)
            .texOffs(0, 36).addBox(17.9615F, 5.0177F, -10.6119F, 1.0000F, 0.8500F, 10.7619F)
            .texOffs(0, 36).addBox(17.9615F, 5.0177F, 0.0000F, 1.0000F, 0.8500F, 10.7619F)
            .texOffs(0, 36).addBox(17.9615F, 5.0177F, 10.6119F, 1.0000F, 0.8500F, 10.7619F)
            .texOffs(0, 36).addBox(32.7308F, 4.5759F, -18.2907F, 1.0000F, 0.8500F, 12.3438F)
            .texOffs(0, 36).addBox(32.7308F, 4.5759F, -6.0969F, 1.0000F, 0.8500F, 12.3438F)
            .texOffs(0, 36).addBox(32.7308F, 4.5759F, 6.0969F, 1.0000F, 0.8500F, 12.3438F)
            .texOffs(0, 36).addBox(47.5000F, 3.8348F, -15.0411F, 1.0000F, 0.8500F, 10.1774F)
            .texOffs(0, 36).addBox(47.5000F, 3.8348F, -5.0137F, 1.0000F, 0.8500F, 10.1774F)
            .texOffs(0, 36).addBox(47.5000F, 3.8348F, 5.0137F, 1.0000F, 0.8500F, 10.1774F)
            .texOffs(0, 36).addBox(62.2692F, 2.7770F, -11.5478F, 1.0000F, 0.8500F, 11.6978F)
            .texOffs(0, 36).addBox(62.2692F, 2.7770F, 0.0000F, 1.0000F, 0.8500F, 11.6978F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -19.4322F, 2.0253F, 0.0000F, -0.3554F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5884F, -0.7500F, -2.0500F, 9.1768F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2169F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-77.5385F, -19.4322F, -2.0253F, 0.0000F, 0.3554F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5884F, -0.7500F, 0.0000F, 9.1768F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2169F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -17.7793F, 4.7342F, 0.0000F, -0.3478F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5775F, -0.7500F, -2.0500F, 9.1549F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1973F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-70.1538F, -17.7793F, -4.7342F, 0.0000F, 0.3478F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5775F, -0.7500F, 0.0000F, 9.1549F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1973F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -16.2917F, 7.3766F, 0.0000F, -0.3395F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_4_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5658F, -0.7500F, -2.0500F, 9.1316F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1775F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-62.7692F, -16.2917F, -7.3766F, 0.0000F, 0.3395F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_5_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5658F, -0.7500F, 0.0000F, 9.1316F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1775F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -14.9694F, 9.9463F, 0.0000F, -0.3302F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_6_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5532F, -0.7500F, -2.0500F, 9.1065F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1575F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-55.3846F, -14.9694F, -9.9463F, 0.0000F, 0.3302F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_7_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5532F, -0.7500F, 0.0000F, 9.1065F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1575F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -13.8124F, 12.4352F, 0.0000F, -0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_8_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5396F, -0.7500F, -2.0500F, 9.0793F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1372F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-48.0000F, -13.8124F, -12.4352F, 0.0000F, 0.3199F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_9_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5396F, -0.7500F, 0.0000F, 9.0793F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1372F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -12.8207F, 14.8333F, 0.0000F, -0.3081F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_10_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5247F, -0.7500F, -2.0500F, 9.0495F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1168F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.6154F, -12.8207F, -14.8333F, 0.0000F, 0.3081F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_11_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5247F, -0.7500F, 0.0000F, 9.0495F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1168F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -11.9942F, 17.1274F, 0.0000F, -0.2943F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_12_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5082F, -0.7500F, -2.0500F, 9.0164F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0961F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-33.2308F, -11.9942F, -17.1274F, 0.0000F, 0.2943F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_13_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.5082F, -0.7500F, 0.0000F, 9.0164F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0961F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -11.3331F, 19.2991F, 0.0000F, -0.2777F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_14_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4894F, -0.7500F, -2.0500F, 8.9788F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0752F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.8462F, -11.3331F, -19.2991F, 0.0000F, 0.2777F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_15_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4894F, -0.7500F, 0.0000F, 8.9788F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0752F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -10.8372F, 21.3201F, 0.0000F, -0.2565F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_16_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4672F, -0.7500F, -2.0500F, 8.9345F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0541F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.4615F, -10.8372F, -21.3201F, 0.0000F, 0.2565F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_17_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4672F, -0.7500F, 0.0000F, 8.9345F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0541F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -10.5066F, 23.1406F, 0.0000F, -0.2268F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_18_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4393F, -0.7500F, -2.0500F, 8.8786F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0327F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.0769F, -10.5066F, -23.1406F, 0.0000F, 0.2268F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_19_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4393F, -0.7500F, 0.0000F, 8.8786F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0327F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -10.3413F, 24.6117F, 0.0000F, -0.1661F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_20_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3939F, -0.7500F, -2.0500F, 8.7877F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0110F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.6923F, -10.3413F, -24.6117F, 0.0000F, 0.1661F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_21_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3939F, -0.7500F, 0.0000F, 8.7877F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0110F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -10.3496F, 24.8158F, 0.0000F, 0.1119F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_22_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3656F, -0.7500F, -2.0500F, 8.7311F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0133F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(3.6923F, -10.3496F, -24.8158F, 0.0000F, -0.1119F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_23_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3656F, -0.7500F, 0.0000F, 8.7311F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0133F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -10.5479F, 23.8303F, 0.0000F, 0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_24_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3861F, -0.7500F, -2.0500F, 8.7723F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(11.0769F, -10.5479F, -23.8303F, 0.0000F, -0.1533F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_25_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3861F, -0.7500F, 0.0000F, 8.7723F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0398F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -10.9446F, 22.6116F, 0.0000F, 0.1738F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_26_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3988F, -0.7500F, -2.0500F, 8.7975F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0660F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(18.4615F, -10.9446F, -22.6116F, 0.0000F, -0.1738F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_27_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.3988F, -0.7500F, 0.0000F, 8.7975F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0660F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -11.5397F, 21.2597F, 0.0000F, 0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_28_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4088F, -0.7500F, -2.0500F, 8.8175F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0921F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(25.8462F, -11.5397F, -21.2597F, 0.0000F, -0.1883F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_29_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4088F, -0.7500F, 0.0000F, 8.8175F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0921F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -12.3331F, 19.8084F, 0.0000F, 0.1998F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_30_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4172F, -0.7500F, -2.0500F, 8.8345F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1179F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(33.2308F, -12.3331F, -19.8084F, 0.0000F, -0.1998F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_31_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4172F, -0.7500F, 0.0000F, 8.8345F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1179F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -13.3248F, 18.2764F, 0.0000F, 0.2093F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_32_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4247F, -0.7500F, -2.0500F, 8.8494F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1435F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.6154F, -13.3248F, -18.2764F, 0.0000F, -0.2093F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_33_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4247F, -0.7500F, 0.0000F, 8.8494F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1435F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -14.5149F, 16.6763F, 0.0000F, 0.2175F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_34_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4314F, -0.7500F, -2.0500F, 8.8627F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1689F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(48.0000F, -14.5149F, -16.6763F, 0.0000F, -0.2175F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_35_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4314F, -0.7500F, 0.0000F, 8.8627F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1689F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_18", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -15.9033F, 15.0169F, 0.0000F, 0.2246F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_gun_sy_18_0_gun_sp_18 = rootPart_0_hull_7_gunwale_36_gun_sy_18.addOrReplaceChild("gun_sp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4374F, -0.7500F, -2.0500F, 8.8749F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1939F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_18", CubeListBuilder.create(), PartPose.offsetAndRotation(55.3846F, -15.9033F, -15.0169F, 0.0000F, -0.2246F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_gun_py_18_0_gun_pp_18 = rootPart_0_hull_7_gunwale_37_gun_py_18.addOrReplaceChild("gun_pp_18", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4374F, -0.7500F, 0.0000F, 8.8749F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1939F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_19", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -17.4901F, 13.3051F, 0.0000F, 0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_19_0_gun_sp_19 = rootPart_0_hull_7_gunwale_38_gun_sy_19.addOrReplaceChild("gun_sp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4430F, -0.7500F, -2.0500F, 8.8861F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2187F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_19", CubeListBuilder.create(), PartPose.offsetAndRotation(62.7692F, -17.4901F, -13.3051F, 0.0000F, -0.2310F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_19_0_gun_pp_19 = rootPart_0_hull_7_gunwale_39_gun_py_19.addOrReplaceChild("gun_pp_19", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4430F, -0.7500F, 0.0000F, 8.8861F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2187F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_20", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -19.2752F, 11.5462F, 0.0000F, 0.2367F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_gun_sy_20_0_gun_sp_20 = rootPart_0_hull_7_gunwale_40_gun_sy_20.addOrReplaceChild("gun_sp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4482F, -0.7500F, -2.0500F, 8.8964F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2431F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_20", CubeListBuilder.create(), PartPose.offsetAndRotation(70.1538F, -19.2752F, -11.5462F, 0.0000F, -0.2367F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_gun_py_20_0_gun_pp_20 = rootPart_0_hull_7_gunwale_41_gun_py_20.addOrReplaceChild("gun_pp_20", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4482F, -0.7500F, 0.0000F, 8.8964F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2431F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_21", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -21.2587F, 9.7445F, 0.0000F, 0.2419F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_21_0_gun_sp_21 = rootPart_0_hull_7_gunwale_42_gun_sy_21.addOrReplaceChild("gun_sp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4530F, -0.7500F, -2.0500F, 8.9061F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2673F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_21", CubeListBuilder.create(), PartPose.offsetAndRotation(77.5385F, -21.2587F, -9.7445F, 0.0000F, -0.2419F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_21_0_gun_pp_21 = rootPart_0_hull_7_gunwale_43_gun_py_21.addOrReplaceChild("gun_pp_21", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-4.4530F, -0.7500F, 0.0000F, 8.9061F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2673F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-68.2338F, -6.1200F, -5.9895F, 7.9315F, 1.3500F, 12.1289F)
            .texOffs(64, 0).addBox(-60.6523F, -6.1200F, -8.6820F, 7.9315F, 1.3500F, 8.8320F)
            .texOffs(64, 0).addBox(-60.6523F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 8.8320F)
            .texOffs(64, 0).addBox(-53.0708F, -6.1200F, -11.2861F, 7.9315F, 1.3500F, 11.4361F)
            .texOffs(64, 0).addBox(-53.0708F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 11.4361F)
            .texOffs(64, 0).addBox(-45.4892F, -6.1200F, -13.7916F, 7.9315F, 1.3500F, 9.3444F)
            .texOffs(64, 0).addBox(-45.4892F, -6.1200F, -4.5972F, 7.9315F, 1.3500F, 9.3444F)
            .texOffs(64, 0).addBox(-45.4892F, -6.1200F, 4.5972F, 7.9315F, 1.3500F, 9.3444F)
            .texOffs(64, 0).addBox(-37.9077F, -6.1200F, -16.1852F, 7.9315F, 1.3500F, 10.9401F)
            .texOffs(64, 0).addBox(-37.9077F, -6.1200F, -5.3951F, 7.9315F, 1.3500F, 10.9401F)
            .texOffs(64, 0).addBox(-37.9077F, -6.1200F, 5.3951F, 7.9315F, 1.3500F, 10.9401F)
            .texOffs(64, 0).addBox(-30.3262F, -6.1200F, -18.4485F, 7.9315F, 1.3500F, 9.3743F)
            .texOffs(64, 0).addBox(-30.3262F, -6.1200F, -9.2243F, 7.9315F, 1.3500F, 9.3743F)
            .texOffs(64, 0).addBox(-30.3262F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 9.3743F)
            .texOffs(64, 0).addBox(-30.3262F, -6.1200F, 9.2243F, 7.9315F, 1.3500F, 9.3743F)
            .texOffs(64, 0).addBox(-22.7446F, -6.1200F, -20.5540F, 7.9315F, 1.3500F, 10.4270F)
            .texOffs(64, 0).addBox(-22.7446F, -6.1200F, -10.2770F, 7.9315F, 1.3500F, 10.4270F)
            .texOffs(64, 0).addBox(-22.7446F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 10.4270F)
            .texOffs(64, 0).addBox(-22.7446F, -6.1200F, 10.2770F, 7.9315F, 1.3500F, 10.4270F)
            .texOffs(64, 0).addBox(-15.1631F, -6.1200F, -22.4543F, 7.9315F, 1.3500F, 11.3772F)
            .texOffs(64, 0).addBox(-15.1631F, -6.1200F, -11.2272F, 7.9315F, 1.3500F, 11.3772F)
            .texOffs(64, 0).addBox(-15.1631F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 11.3772F)
            .texOffs(64, 0).addBox(-15.1631F, -6.1200F, 11.2272F, 7.9315F, 1.3500F, 11.3772F)
            .texOffs(64, 0).addBox(-7.5815F, -6.1200F, -24.0422F, 7.9315F, 1.3500F, 9.7669F)
            .texOffs(64, 0).addBox(-7.5815F, -6.1200F, -14.4253F, 7.9315F, 1.3500F, 9.7669F)
            .texOffs(64, 0).addBox(-7.5815F, -6.1200F, -4.8084F, 7.9315F, 1.3500F, 9.7669F)
            .texOffs(64, 0).addBox(-7.5815F, -6.1200F, 4.8084F, 7.9315F, 1.3500F, 9.7669F)
            .texOffs(64, 0).addBox(-7.5815F, -6.1200F, 14.4253F, 7.9315F, 1.3500F, 9.7669F)
            .texOffs(64, 0).addBox(0.0000F, -6.1200F, -24.2196F, 7.9315F, 1.3500F, 9.8378F)
            .texOffs(64, 0).addBox(0.0000F, -6.1200F, -14.5317F, 7.9315F, 1.3500F, 9.8378F)
            .texOffs(64, 0).addBox(0.0000F, -6.1200F, -4.8439F, 7.9315F, 1.3500F, 9.8378F)
            .texOffs(64, 0).addBox(0.0000F, -6.1200F, 4.8439F, 7.9315F, 1.3500F, 9.8378F)
            .texOffs(64, 0).addBox(0.0000F, -6.1200F, 14.5317F, 7.9315F, 1.3500F, 9.8378F)
            .texOffs(64, 0).addBox(7.5815F, -6.1200F, -23.1547F, 7.9315F, 1.3500F, 11.7274F)
            .texOffs(64, 0).addBox(7.5815F, -6.1200F, -11.5774F, 7.9315F, 1.3500F, 11.7274F)
            .texOffs(64, 0).addBox(7.5815F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 11.7274F)
            .texOffs(64, 0).addBox(7.5815F, -6.1200F, 11.5774F, 7.9315F, 1.3500F, 11.7274F)
            .texOffs(64, 0).addBox(15.1631F, -6.1200F, -21.8803F, 7.9315F, 1.3500F, 11.0901F)
            .texOffs(64, 0).addBox(15.1631F, -6.1200F, -10.9401F, 7.9315F, 1.3500F, 11.0901F)
            .texOffs(64, 0).addBox(15.1631F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 11.0901F)
            .texOffs(64, 0).addBox(15.1631F, -6.1200F, 10.9401F, 7.9315F, 1.3500F, 11.0901F)
            .texOffs(64, 0).addBox(22.7446F, -6.1200F, -20.4683F, 7.9315F, 1.3500F, 10.3841F)
            .texOffs(64, 0).addBox(22.7446F, -6.1200F, -10.2341F, 7.9315F, 1.3500F, 10.3841F)
            .texOffs(64, 0).addBox(22.7446F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 10.3841F)
            .texOffs(64, 0).addBox(22.7446F, -6.1200F, 10.2341F, 7.9315F, 1.3500F, 10.3841F)
            .texOffs(64, 0).addBox(30.3262F, -6.1200F, -18.9504F, 7.9315F, 1.3500F, 9.6252F)
            .texOffs(64, 0).addBox(30.3262F, -6.1200F, -9.4752F, 7.9315F, 1.3500F, 9.6252F)
            .texOffs(64, 0).addBox(30.3262F, -6.1200F, 0.0000F, 7.9315F, 1.3500F, 9.6252F)
            .texOffs(64, 0).addBox(30.3262F, -6.1200F, 9.4752F, 7.9315F, 1.3500F, 9.6252F)
            .texOffs(64, 0).addBox(37.9077F, -6.1200F, -17.3452F, 7.9315F, 1.3500F, 11.7135F)
            .texOffs(64, 0).addBox(37.9077F, -6.1200F, -5.7817F, 7.9315F, 1.3500F, 11.7135F)
            .texOffs(64, 0).addBox(37.9077F, -6.1200F, 5.7817F, 7.9315F, 1.3500F, 11.7135F)
            .texOffs(64, 0).addBox(45.4892F, -6.1200F, -15.6649F, 7.9315F, 1.3500F, 10.5933F)
            .texOffs(64, 0).addBox(45.4892F, -6.1200F, -5.2216F, 7.9315F, 1.3500F, 10.5933F)
            .texOffs(64, 0).addBox(45.4892F, -6.1200F, 5.2216F, 7.9315F, 1.3500F, 10.5933F)
            .texOffs(64, 0).addBox(53.0708F, -6.1200F, -13.9186F, 7.9315F, 1.3500F, 9.4290F)
            .texOffs(64, 0).addBox(53.0708F, -6.1200F, -4.6395F, 7.9315F, 1.3500F, 9.4290F)
            .texOffs(64, 0).addBox(53.0708F, -6.1200F, 4.6395F, 7.9315F, 1.3500F, 9.4290F)
            .texOffs(64, 0).addBox(60.6523F, -6.1200F, -12.1128F, 7.9315F, 1.3500F, 8.2252F)
            .texOffs(64, 0).addBox(60.6523F, -6.1200F, -4.0376F, 7.9315F, 1.3500F, 8.2252F)
            .texOffs(64, 0).addBox(60.6523F, -6.1200F, 4.0376F, 7.9315F, 1.3500F, 8.2252F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(27.6185F, -13.0500F, -19.2341F, 12.4346F, 1.5000F, 9.7670F)
            .texOffs(64, 0).addBox(27.6185F, -13.0500F, -9.6170F, 12.4346F, 1.5000F, 9.7670F)
            .texOffs(64, 0).addBox(27.6185F, -13.0500F, 0.0000F, 12.4346F, 1.5000F, 9.7670F)
            .texOffs(64, 0).addBox(27.6185F, -13.0500F, 9.6170F, 12.4346F, 1.5000F, 9.7670F)
            .texOffs(64, 0).addBox(39.8031F, -13.0500F, -16.6237F, 12.4346F, 1.5000F, 11.2325F)
            .texOffs(64, 0).addBox(39.8031F, -13.0500F, -5.5412F, 12.4346F, 1.5000F, 11.2325F)
            .texOffs(64, 0).addBox(39.8031F, -13.0500F, 5.5412F, 12.4346F, 1.5000F, 11.2325F)
            .texOffs(64, 0).addBox(51.9877F, -13.0500F, -13.8322F, 12.4346F, 1.5000F, 9.3715F)
            .texOffs(64, 0).addBox(51.9877F, -13.0500F, -4.6107F, 12.4346F, 1.5000F, 9.3715F)
            .texOffs(64, 0).addBox(51.9877F, -13.0500F, 4.6107F, 12.4346F, 1.5000F, 9.3715F)
            .texOffs(64, 0).addBox(64.1723F, -13.0500F, -10.8894F, 12.4346F, 1.5000F, 11.0394F)
            .texOffs(64, 0).addBox(64.1723F, -13.0500F, 0.0000F, 12.4346F, 1.5000F, 11.0394F)
            .texOffs(0, 0).addBox(27.6185F, -12.4500F, -13.6781F, 1.3000F, 6.9300F, 9.2687F)
            .texOffs(0, 0).addBox(27.6185F, -12.4500F, -4.5594F, 1.3000F, 6.9300F, 9.2687F)
            .texOffs(0, 0).addBox(27.6185F, -12.4500F, 4.5594F, 1.3000F, 6.9300F, 9.2687F)
            .texOffs(0, 36).addBox(27.6185F, -15.2500F, -13.3181F, 1.2000F, 2.2000F, 9.0288F)
            .texOffs(0, 36).addBox(27.6185F, -15.2500F, -4.4394F, 1.2000F, 2.2000F, 9.0288F)
            .texOffs(0, 36).addBox(27.6185F, -15.2500F, 4.4394F, 1.2000F, 2.2000F, 9.0288F)
            .texOffs(48, 36).addBox(44.5000F, -19.0500F, -0.8000F, 1.4000F, 6.2000F, 1.6000F)
            .texOffs(0, 36).addBox(43.9000F, -20.8500F, -2.5000F, 1.0000F, 5.0000F, 5.0000F)
            .texOffs(64, 0).addBox(-68.2338F, -11.4000F, -10.0094F, 14.0000F, 1.4000F, 10.1594F)
            .texOffs(64, 0).addBox(-68.2338F, -11.4000F, 0.0000F, 14.0000F, 1.4000F, 10.1594F)
            .texOffs(0, 0).addBox(-55.3338F, -10.8000F, -9.5090F, 1.2000F, 5.2800F, 9.6590F)
            .texOffs(0, 0).addBox(-55.3338F, -10.8000F, 0.0000F, 1.2000F, 5.2800F, 9.6590F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -6.7200F, -7.0000F, 12.0000F, 0.7000F, 14.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(80.0308F, -4.5000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_bowsprit = rootPart_3_propulsion.addOrReplaceChild("bowsprit", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-12.6667F, -1.0000F, -1.0000F, 12.9167F, 2.0000F, 2.0000F)
            .texOffs(48, 36).addBox(-25.3333F, -0.7500F, -0.7500F, 12.9167F, 1.5000F, 1.5000F)
            .texOffs(48, 36).addBox(-38.0000F, -0.7500F, -0.7500F, 12.9167F, 1.5000F, 1.5000F), PartPose.offsetAndRotation(-81.2308F, -19.4000F, 0.0000F, 0.0000F, 0.0000F, 0.4000F));
        PartDefinition rootPart_3_propulsion_2_mast_0 = rootPart_3_propulsion.addOrReplaceChild("mast_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -14.7500F, -1.2500F, 2.5000F, 15.0000F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -29.5000F, -1.2500F, 2.5000F, 15.0000F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -44.2500F, -1.2500F, 2.5000F, 15.0000F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -59.0000F, -1.2500F, 2.5000F, 15.0000F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -73.7500F, -0.9500F, 1.9000F, 15.0000F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -88.5000F, -0.9500F, 1.9000F, 15.0000F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -103.2500F, -0.9500F, 1.9000F, 15.0000F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -118.0000F, -0.7000F, 1.4000F, 15.0000F, 1.4000F)
            .texOffs(48, 36).addBox(-1.3000F, -106.2000F, -17.0000F, 1.3500F, 1.3500F, 11.4833F)
            .texOffs(48, 36).addBox(-1.3000F, -106.2000F, -5.6667F, 1.3500F, 1.3500F, 11.4833F)
            .texOffs(48, 36).addBox(-1.3000F, -106.2000F, 5.6667F, 1.3500F, 1.3500F, 11.4833F)
            .texOffs(0, 36).addBox(-3.2000F, -90.5000F, -3.2000F, 6.4000F, 2.2000F, 6.4000F), PartPose.offset(-40.0000F, -6.1200F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_mast_0_0_yard_0 = rootPart_3_propulsion_2_mast_0.addOrReplaceChild("yard_0", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -25.0000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -12.5000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 0.0000F, 1.7000F, 1.6000F, 12.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 12.5000F, 1.7000F, 1.6000F, 12.7000F), PartPose.offset(0.0000F, -84.9600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1 = rootPart_3_propulsion.addOrReplaceChild("mast_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -15.3333F, -1.2500F, 2.5000F, 15.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -30.6667F, -1.2500F, 2.5000F, 15.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -46.0000F, -1.2500F, 2.5000F, 15.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -61.3333F, -1.2500F, 2.5000F, 15.5833F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -76.6667F, -0.9500F, 1.9000F, 15.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -92.0000F, -0.9500F, 1.9000F, 15.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -107.3333F, -0.9500F, 1.9000F, 15.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -122.6667F, -0.9500F, 1.9000F, 15.5833F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -138.0000F, -0.7000F, 1.4000F, 15.5833F, 1.4000F)
            .texOffs(48, 36).addBox(-1.3000F, -124.2000F, -19.7200F, 1.3500F, 1.3500F, 13.2967F)
            .texOffs(48, 36).addBox(-1.3000F, -124.2000F, -6.5733F, 1.3500F, 1.3500F, 13.2967F)
            .texOffs(48, 36).addBox(-1.3000F, -124.2000F, 6.5733F, 1.3500F, 1.3500F, 13.2967F)
            .texOffs(0, 36).addBox(-3.2000F, -105.5000F, -3.2000F, 6.4000F, 2.2000F, 6.4000F), PartPose.offset(0.0000F, -6.1200F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_mast_1_0_yard_1 = rootPart_3_propulsion_3_mast_1.addOrReplaceChild("yard_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -29.0000F, 1.7000F, 1.6000F, 14.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, -14.5000F, 1.7000F, 1.6000F, 14.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 0.0000F, 1.7000F, 1.6000F, 14.7000F)
            .texOffs(48, 36).addBox(-1.7000F, -0.8000F, 14.5000F, 1.7000F, 1.6000F, 14.7000F), PartPose.offset(0.0000F, -99.3600F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_mast_2 = rootPart_3_propulsion.addOrReplaceChild("mast_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-1.2500F, -15.1429F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -30.2857F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-1.2500F, -45.4286F, -1.2500F, 2.5000F, 15.3929F, 2.5000F)
            .texOffs(48, 36).addBox(-0.9500F, -60.5714F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -75.7143F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.9500F, -90.8571F, -0.9500F, 1.9000F, 15.3929F, 1.9000F)
            .texOffs(48, 36).addBox(-0.7000F, -106.0000F, -0.7000F, 1.4000F, 15.3929F, 1.4000F), PartPose.offset(38.0000F, -6.1200F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_mast_2_0_gaff_2 = rootPart_3_propulsion_4_mast_2.addOrReplaceChild("gaff_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(10.6667F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F)
            .texOffs(48, 36).addBox(21.3333F, -0.7000F, -0.7000F, 10.8667F, 1.4000F, 1.4000F), PartPose.offsetAndRotation(0.0000F, -72.0800F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition rootPart_3_propulsion_4_mast_2_1_boom_2 = rootPart_3_propulsion_4_mast_2.addOrReplaceChild("boom_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(0.0000F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(11.4667F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F)
            .texOffs(48, 36).addBox(22.9333F, -0.8000F, -0.8000F, 11.6667F, 1.6000F, 1.6000F), PartPose.offset(0.0000F, -23.3200F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_0_shroud_L_0 = rootPart_4_rigging.addOrReplaceChild("shroud_L_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.6105F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.2210F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -46.8315F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -62.4420F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -78.0525F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -93.6630F, -0.4000F, 0.8000F, 15.7605F, 0.8000F), PartPose.offsetAndRotation(-40.0000F, -12.8248F, -15.2381F, -0.1634F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_1_shroud_R_0 = rootPart_4_rigging.addOrReplaceChild("shroud_R_0", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -15.6105F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -31.2210F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -46.8315F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -62.4420F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -78.0525F, -0.4000F, 0.8000F, 15.7605F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -93.6630F, -0.4000F, 0.8000F, 15.7605F, 0.8000F), PartPose.offsetAndRotation(-40.0000F, -12.8248F, 15.2381F, 0.1634F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_2_forestay = rootPart_4_rigging.addOrReplaceChild("forestay", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.6592F, -0.4000F, 0.8000F, 16.8092F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -33.3183F, -0.4000F, 0.8000F, 16.8092F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -49.9775F, -0.4000F, 0.8000F, 16.8092F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -66.6367F, -0.4000F, 0.8000F, 16.8092F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -83.2958F, -0.4000F, 0.8000F, 16.8092F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -99.9550F, -0.4000F, 0.8000F, 16.8092F, 0.8000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.0000F, 0.7270F));
        PartDefinition rootPart_4_rigging_3_shroud_L_1 = rootPart_4_rigging.addOrReplaceChild("shroud_L_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.3587F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -32.7174F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -49.0761F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -65.4348F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -81.7935F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -98.1522F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -114.5110F, -0.4000F, 0.8000F, 16.5087F, 0.8000F), PartPose.offsetAndRotation(0.0000F, -10.4000F, -25.4808F, -0.2244F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_4_shroud_R_1 = rootPart_4_rigging.addOrReplaceChild("shroud_R_1", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.3587F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -32.7174F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -49.0761F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -65.4348F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -81.7935F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -98.1522F, -0.4000F, 0.8000F, 16.5087F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -114.5110F, -0.4000F, 0.8000F, 16.5087F, 0.8000F), PartPose.offsetAndRotation(0.0000F, -10.4000F, 25.4808F, 0.2244F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_5_shroud_L_2 = rootPart_4_rigging.addOrReplaceChild("shroud_L_2", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.8623F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -33.7246F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -50.5869F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -67.4492F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -84.3116F, -0.4000F, 0.8000F, 17.0123F, 0.8000F), PartPose.offsetAndRotation(38.0000F, -13.0261F, -19.0383F, -0.2278F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging_6_shroud_R_2 = rootPart_4_rigging.addOrReplaceChild("shroud_R_2", CubeListBuilder.create()
            .texOffs(96, 36).addBox(-0.4000F, -16.8623F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -33.7246F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -50.5869F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -67.4492F, -0.4000F, 0.8000F, 17.0123F, 0.8000F)
            .texOffs(96, 36).addBox(-0.4000F, -84.3116F, -0.4000F, 0.8000F, 17.0123F, 0.8000F), PartPose.offsetAndRotation(38.0000F, -13.0261F, 19.0383F, 0.2278F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-14.6215F, -6.1200F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(12.9969F, -6.1200F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(-24.3692F, -6.1200F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(64, 64).addBox(-2.8000F, -4.8000F, -2.4000F, 4.8000F, 4.8000F, 4.8000F)
            .texOffs(80, 68).addBox(2.2000F, -4.4000F, -2.0000F, 4.0000F, 4.4000F, 4.0000F), PartPose.offset(22.7446F, -6.1200F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(82.4308F, -29.5500F, -3.2000F, 2.0000F, 3.0000F, 2.0000F)
            .texOffs(0, 96).addBox(82.4308F, -29.5500F, 1.2000F, 2.0000F, 3.0000F, 2.0000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
