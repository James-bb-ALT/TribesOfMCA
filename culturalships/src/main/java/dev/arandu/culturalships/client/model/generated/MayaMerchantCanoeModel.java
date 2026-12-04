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

public final class MayaMerchantCanoeModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "maya_merchant_canoe"), "main");

    public MayaMerchantCanoeModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1898F, -0.3000F, -0.6000F, 6.3797F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-45.3333F, 0.5023F, 0.0000F, 0.0000F, 0.0000F, 0.1314F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1841F, -0.3000F, -0.6000F, 6.3681F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-40.0000F, 1.1598F, 0.0000F, 0.0000F, 0.0000F, 0.1139F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1792F, -0.3000F, -0.9103F, 6.3584F, 1.3500F, 1.8207F), PartPose.offsetAndRotation(-34.6667F, 1.7238F, 0.0000F, 0.0000F, 0.0000F, 0.0968F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1752F, -0.3000F, -1.2289F, 6.3504F, 1.3500F, 2.4577F), PartPose.offsetAndRotation(-29.3333F, 2.1962F, 0.0000F, 0.0000F, 0.0000F, 0.0799F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1721F, -0.3000F, -1.4000F, 6.3441F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-24.0000F, 2.5794F, 0.0000F, 0.0000F, 0.0000F, 0.0635F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1697F, -0.3000F, -1.4000F, 6.3394F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-18.6667F, 2.8761F, 0.0000F, 0.0000F, 0.0000F, 0.0476F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1681F, -0.3000F, -1.4000F, 6.3361F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-13.3333F, 3.0895F, 0.0000F, 0.0000F, 0.0000F, 0.0324F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1671F, -0.3000F, -1.4000F, 6.3342F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-8.0000F, 3.2239F, 0.0000F, 0.0000F, 0.0000F, 0.0180F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1667F, -0.3000F, -1.4000F, 6.3334F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.6667F, 3.2860F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1667F, -0.3000F, -1.4000F, 6.3334F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.6667F, 3.2860F, 0.0000F, 0.0000F, 0.0000F, -0.0052F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1671F, -0.3000F, -1.4000F, 6.3342F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(8.0000F, 3.2239F, 0.0000F, 0.0000F, 0.0000F, -0.0180F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1681F, -0.3000F, -1.4000F, 6.3361F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(13.3333F, 3.0895F, 0.0000F, 0.0000F, 0.0000F, -0.0324F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1697F, -0.3000F, -1.4000F, 6.3394F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(18.6667F, 2.8761F, 0.0000F, 0.0000F, 0.0000F, -0.0476F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1721F, -0.3000F, -1.4000F, 6.3441F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(24.0000F, 2.5794F, 0.0000F, 0.0000F, 0.0000F, -0.0635F));
        PartDefinition rootPart_0_hull_0_keel_14_keel_grp_14 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1752F, -0.3000F, -1.2289F, 6.3504F, 1.3500F, 2.4577F), PartPose.offsetAndRotation(29.3333F, 2.1962F, 0.0000F, 0.0000F, 0.0000F, -0.0799F));
        PartDefinition rootPart_0_hull_0_keel_15_keel_grp_15 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1792F, -0.3000F, -0.9103F, 6.3584F, 1.3500F, 1.8207F), PartPose.offsetAndRotation(34.6667F, 1.7238F, 0.0000F, 0.0000F, 0.0000F, -0.0968F));
        PartDefinition rootPart_0_hull_0_keel_16_keel_grp_16 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1841F, -0.3000F, -0.6000F, 6.3681F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(40.0000F, 1.1598F, 0.0000F, 0.0000F, 0.0000F, -0.1139F));
        PartDefinition rootPart_0_hull_0_keel_17_keel_grp_17 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1898F, -0.3000F, -0.6000F, 6.3797F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(45.3333F, 0.5023F, 0.0000F, 0.0000F, 0.0000F, -0.1314F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2398F, -1.1500F, -0.4000F, 6.4797F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-45.3333F, 0.5023F, 0.0000F, 0.0000F, 0.0000F, 0.1314F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, 0.5023F, -1.0660F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3362F, -1.3500F, 0.0000F, 6.6725F, 1.6000F, 1.1580F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1236F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, 0.5023F, 1.0660F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3362F, -1.3500F, -1.1580F, 6.6725F, 1.6000F, 1.1580F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1236F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2341F, -1.1500F, -1.7744F, 6.4681F, 1.5500F, 3.6988F), PartPose.offsetAndRotation(-40.0000F, 1.1598F, 0.0000F, 0.0000F, 0.0000F, 0.1139F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, 1.1598F, -2.9681F, 0.0000F, 0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3262F, -1.3500F, 0.0000F, 6.6524F, 1.6000F, 2.1090F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1075F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, 1.1598F, 2.9681F, 0.0000F, -0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3262F, -1.3500F, -2.1090F, 6.6524F, 1.6000F, 2.1090F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1075F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2292F, -1.1500F, -3.6468F, 6.4584F, 1.5500F, 7.4435F), PartPose.offsetAndRotation(-34.6667F, 1.7238F, 0.0000F, 0.0000F, 0.0000F, 0.0968F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, 1.7238F, -4.8075F, 0.0000F, 0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3155F, -1.3500F, 0.0000F, 6.6310F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0917F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, 1.7238F, 4.8075F, 0.0000F, -0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3155F, -1.3500F, -2.5500F, 6.6310F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0917F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2252F, -1.1500F, -5.4532F, 6.4504F, 1.5500F, 11.0565F), PartPose.offsetAndRotation(-29.3333F, 2.1962F, 0.0000F, 0.0000F, 0.0000F, 0.0799F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, 2.1962F, -6.5770F, 0.0000F, 0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3038F, -1.3500F, 0.0000F, 6.6077F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0760F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, 2.1962F, 6.5770F, 0.0000F, -0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3038F, -1.3500F, -2.5500F, 6.6077F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0760F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2221F, -1.1500F, -7.1857F, 6.4441F, 1.5500F, 7.3357F)
            .texOffs(64, 0).addBox(-3.2221F, -1.1500F, 0.0000F, 6.4441F, 1.5500F, 7.3357F), PartPose.offsetAndRotation(-24.0000F, 2.5794F, 0.0000F, 0.0000F, 0.0000F, 0.0635F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, 2.5794F, -8.2669F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2910F, -1.3500F, 0.0000F, 6.5820F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0607F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, 2.5794F, 8.2669F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2910F, -1.3500F, -2.5500F, 6.5820F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0607F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2197F, -1.1500F, -8.8331F, 6.4394F, 1.5500F, 8.9831F)
            .texOffs(64, 0).addBox(-3.2197F, -1.1500F, 0.0000F, 6.4394F, 1.5500F, 8.9831F), PartPose.offsetAndRotation(-18.6667F, 2.8761F, 0.0000F, 0.0000F, 0.0000F, 0.0476F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, 2.8761F, -9.8640F, 0.0000F, 0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2765F, -1.3500F, 0.0000F, 6.5531F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0457F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, 2.8761F, 9.8640F, 0.0000F, -0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2765F, -1.3500F, -2.5500F, 6.5531F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0457F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2181F, -1.1500F, -10.3799F, 6.4361F, 1.5500F, 10.5299F)
            .texOffs(64, 0).addBox(-3.2181F, -1.1500F, 0.0000F, 6.4361F, 1.5500F, 10.5299F), PartPose.offsetAndRotation(-13.3333F, 3.0895F, 0.0000F, 0.0000F, 0.0000F, 0.0324F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, 3.0895F, -11.3479F, 0.0000F, 0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2597F, -1.3500F, 0.0000F, 6.5194F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0313F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, 3.0895F, 11.3479F, 0.0000F, -0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2597F, -1.3500F, -2.5500F, 6.5194F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0313F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2171F, -1.1500F, -11.8010F, 6.4342F, 1.5500F, 11.9510F)
            .texOffs(64, 0).addBox(-3.2171F, -1.1500F, 0.0000F, 6.4342F, 1.5500F, 11.9510F), PartPose.offsetAndRotation(-8.0000F, 3.2239F, 0.0000F, 0.0000F, 0.0000F, 0.0180F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, 3.2239F, -12.6824F, 0.0000F, 0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2387F, -1.3500F, 0.0000F, 6.4774F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0176F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, 3.2239F, 12.6824F, 0.0000F, -0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2387F, -1.3500F, -2.5500F, 6.4774F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0176F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, -13.0488F, 6.4334F, 1.5500F, 8.8492F)
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, -4.3496F, 6.4334F, 1.5500F, 8.8492F)
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, 4.3496F, 6.4334F, 1.5500F, 8.8492F), PartPose.offsetAndRotation(-2.6667F, 3.2860F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, 3.2860F, -13.7589F, 0.0000F, 0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2048F, -1.3500F, 0.0000F, 6.4096F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, 3.2860F, 13.7589F, 0.0000F, -0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2048F, -1.3500F, -2.5500F, 6.4096F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, -13.0488F, 6.4334F, 1.5500F, 8.8492F)
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, -4.3496F, 6.4334F, 1.5500F, 8.8492F)
            .texOffs(64, 0).addBox(-3.2167F, -1.1500F, 4.3496F, 6.4334F, 1.5500F, 8.8492F), PartPose.offsetAndRotation(2.6667F, 3.2860F, 0.0000F, 0.0000F, 0.0000F, -0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, 3.2860F, -13.7589F, 0.0000F, -0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2048F, -1.3500F, 0.0000F, 6.4096F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, 3.2860F, 13.7589F, 0.0000F, 0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2048F, -1.3500F, -2.5500F, 6.4096F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0052F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2171F, -1.1500F, -11.8010F, 6.4342F, 1.5500F, 11.9510F)
            .texOffs(64, 0).addBox(-3.2171F, -1.1500F, 0.0000F, 6.4342F, 1.5500F, 11.9510F), PartPose.offsetAndRotation(8.0000F, 3.2239F, 0.0000F, 0.0000F, 0.0000F, -0.0180F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, 3.2239F, -12.6824F, 0.0000F, -0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2387F, -1.3500F, 0.0000F, 6.4774F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, 3.2239F, 12.6824F, 0.0000F, 0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2387F, -1.3500F, -2.5500F, 6.4774F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0176F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2181F, -1.1500F, -10.3799F, 6.4361F, 1.5500F, 10.5299F)
            .texOffs(64, 0).addBox(-3.2181F, -1.1500F, 0.0000F, 6.4361F, 1.5500F, 10.5299F), PartPose.offsetAndRotation(13.3333F, 3.0895F, 0.0000F, 0.0000F, 0.0000F, -0.0324F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, 3.0895F, -11.3479F, 0.0000F, -0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2597F, -1.3500F, 0.0000F, 6.5194F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0313F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, 3.0895F, 11.3479F, 0.0000F, 0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2597F, -1.3500F, -2.5500F, 6.5194F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0313F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2197F, -1.1500F, -8.8331F, 6.4394F, 1.5500F, 8.9831F)
            .texOffs(64, 0).addBox(-3.2197F, -1.1500F, 0.0000F, 6.4394F, 1.5500F, 8.9831F), PartPose.offsetAndRotation(18.6667F, 2.8761F, 0.0000F, 0.0000F, 0.0000F, -0.0476F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, 2.8761F, -9.8640F, 0.0000F, -0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2765F, -1.3500F, 0.0000F, 6.5531F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0457F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, 2.8761F, 9.8640F, 0.0000F, 0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2765F, -1.3500F, -2.5500F, 6.5531F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0457F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2221F, -1.1500F, -7.1857F, 6.4441F, 1.5500F, 7.3357F)
            .texOffs(64, 0).addBox(-3.2221F, -1.1500F, 0.0000F, 6.4441F, 1.5500F, 7.3357F), PartPose.offsetAndRotation(24.0000F, 2.5794F, 0.0000F, 0.0000F, 0.0000F, -0.0635F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, 2.5794F, -8.2669F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2910F, -1.3500F, 0.0000F, 6.5820F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0607F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, 2.5794F, 8.2669F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2910F, -1.3500F, -2.5500F, 6.5820F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0607F));
        PartDefinition rootPart_0_hull_1_bottom_42_bottom_grp_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2252F, -1.1500F, -5.4532F, 6.4504F, 1.5500F, 11.0565F), PartPose.offsetAndRotation(29.3333F, 2.1962F, 0.0000F, 0.0000F, 0.0000F, -0.0799F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, 2.1962F, -6.5770F, 0.0000F, -0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_43_chine_p_14_0_chine_pp_14 = rootPart_0_hull_1_bottom_43_chine_p_14.addOrReplaceChild("chine_pp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3038F, -1.3500F, 0.0000F, 6.6077F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0760F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, 2.1962F, 6.5770F, 0.0000F, 0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_44_chine_s_14_0_chine_sp_14 = rootPart_0_hull_1_bottom_44_chine_s_14.addOrReplaceChild("chine_sp_14", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3038F, -1.3500F, -2.5500F, 6.6077F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0760F));
        PartDefinition rootPart_0_hull_1_bottom_45_bottom_grp_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2292F, -1.1500F, -3.6468F, 6.4584F, 1.5500F, 7.4435F), PartPose.offsetAndRotation(34.6667F, 1.7238F, 0.0000F, 0.0000F, 0.0000F, -0.0968F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, 1.7238F, -4.8075F, 0.0000F, -0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_46_chine_p_15_0_chine_pp_15 = rootPart_0_hull_1_bottom_46_chine_p_15.addOrReplaceChild("chine_pp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3155F, -1.3500F, 0.0000F, 6.6310F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0917F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, 1.7238F, 4.8075F, 0.0000F, 0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_47_chine_s_15_0_chine_sp_15 = rootPart_0_hull_1_bottom_47_chine_s_15.addOrReplaceChild("chine_sp_15", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3155F, -1.3500F, -2.5500F, 6.6310F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0917F));
        PartDefinition rootPart_0_hull_1_bottom_48_bottom_grp_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2341F, -1.1500F, -1.7744F, 6.4681F, 1.5500F, 3.6988F), PartPose.offsetAndRotation(40.0000F, 1.1598F, 0.0000F, 0.0000F, 0.0000F, -0.1139F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, 1.1598F, -2.9681F, 0.0000F, -0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_49_chine_p_16_0_chine_pp_16 = rootPart_0_hull_1_bottom_49_chine_p_16.addOrReplaceChild("chine_pp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3262F, -1.3500F, 0.0000F, 6.6524F, 1.6000F, 2.1090F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1075F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, 1.1598F, 2.9681F, 0.0000F, 0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_50_chine_s_16_0_chine_sp_16 = rootPart_0_hull_1_bottom_50_chine_s_16.addOrReplaceChild("chine_sp_16", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3262F, -1.3500F, -2.1090F, 6.6524F, 1.6000F, 2.1090F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1075F));
        PartDefinition rootPart_0_hull_1_bottom_51_bottom_grp_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.2398F, -1.1500F, -0.4000F, 6.4797F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(45.3333F, 0.5023F, 0.0000F, 0.0000F, 0.0000F, -0.1314F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_17", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, 0.5023F, -1.0660F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_52_chine_p_17_0_chine_pp_17 = rootPart_0_hull_1_bottom_52_chine_p_17.addOrReplaceChild("chine_pp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3362F, -1.3500F, 0.0000F, 6.6725F, 1.6000F, 1.1580F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1236F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_17", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, 0.5023F, 1.0660F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_53_chine_s_17_0_chine_sp_17 = rootPart_0_hull_1_bottom_53_chine_s_17.addOrReplaceChild("chine_sp_17", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-3.3362F, -1.3500F, -1.1580F, 6.6725F, 1.6000F, 1.1580F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1236F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -8.1029F, -1.4098F, 0.0000F, 0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0990F, -2.9851F, 0.0000F, 6.4480F, 5.9702F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2338F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -2.5827F, -1.3160F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0862F, -3.1601F, 0.0000F, 6.4225F, 6.3202F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -6.8274F, -3.3805F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3369F, -2.7791F, 0.0000F, 6.6738F, 5.5582F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2075F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -1.7193F, -3.2181F, 0.0000F, 0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3262F, -2.9541F, 0.0000F, 6.6524F, 5.9082F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1414F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -5.7142F, -5.2784F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3242F, -2.5960F, 0.0000F, 6.6483F, 5.1920F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1807F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -0.9722F, -5.0575F, 0.0000F, 0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3155F, -2.7710F, 0.0000F, 6.6310F, 5.5420F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1218F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -4.7628F, -7.0964F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3107F, -2.4363F, 0.0000F, 6.6213F, 4.8726F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1537F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -0.3401F, -6.8270F, 0.0000F, 0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3038F, -2.6113F, 0.0000F, 6.6077F, 5.2226F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1022F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -3.9725F, -8.8255F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2961F, -2.3006F, 0.0000F, 6.5922F, 4.6013F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1263F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, 0.1788F, -8.5169F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2910F, -2.4756F, 0.0000F, 6.5820F, 4.9513F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0827F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -3.3428F, -10.4525F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2801F, -2.1896F, 0.0000F, 6.5602F, 4.3793F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0985F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, 0.5865F, -10.1140F, 0.0000F, 0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2765F, -2.3646F, 0.0000F, 6.5531F, 4.7293F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0634F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -2.8728F, -11.9576F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2619F, -2.1041F, 0.0000F, 6.5238F, 4.2082F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0706F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, 0.8854F, -11.5979F, 0.0000F, 0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2597F, -2.2791F, 0.0000F, 6.5194F, 4.5582F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0444F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -2.5614F, -13.3052F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2397F, -2.0451F, 0.0000F, 6.4795F, 4.0902F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0424F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, 1.0788F, -12.9324F, 0.0000F, 0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2387F, -2.2201F, 0.0000F, 6.4774F, 4.4402F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0258F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -2.4070F, -14.3876F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2050F, -2.0143F, 0.0000F, 6.4100F, 4.0287F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, 1.1717F, -14.0089F, 0.0000F, 0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2048F, -2.1893F, 0.0000F, 6.4096F, 4.3787F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0082F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -2.4023F, -14.3876F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2050F, -2.0128F, 0.0000F, 6.4100F, 4.0256F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0124F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, 1.1732F, -14.0089F, 0.0000F, -0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2048F, -2.1878F, 0.0000F, 6.4096F, 4.3756F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0076F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -2.5382F, -13.3052F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2397F, -2.0374F, 0.0000F, 6.4795F, 4.0748F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, 1.0866F, -12.9324F, 0.0000F, -0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2387F, -2.2124F, 0.0000F, 6.4774F, 4.4248F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0242F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -2.8126F, -11.9576F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2619F, -2.0840F, 0.0000F, 6.5238F, 4.1681F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0622F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, 0.9055F, -11.5979F, 0.0000F, -0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2597F, -2.2590F, 0.0000F, 6.5194F, 4.5181F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0416F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -3.2270F, -10.4525F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_24_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2801F, -2.1510F, 0.0000F, 6.5602F, 4.3021F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0870F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, 0.6251F, -10.1140F, 0.0000F, -0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_25_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2765F, -2.3260F, 0.0000F, 6.5531F, 4.6521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0595F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -3.7827F, -8.8255F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_26_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2961F, -2.2374F, 0.0000F, 6.5922F, 4.4747F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1116F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, 0.2421F, -8.5169F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_27_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2910F, -2.4124F, 0.0000F, 6.5820F, 4.8247F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0778F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -4.4803F, -7.0964F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_28_port_y_14_0_0_port_p_14_0 = rootPart_0_hull_2_port_side_28_port_y_14_0.addOrReplaceChild("port_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3107F, -2.3422F, 0.0000F, 6.6213F, 4.6844F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1359F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -0.2460F, -6.8270F, 0.0000F, -0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_29_port_y_14_1_0_port_p_14_1 = rootPart_0_hull_2_port_side_29_port_y_14_1.addOrReplaceChild("port_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3038F, -2.5172F, 0.0000F, 6.6077F, 5.0344F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0962F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -5.3207F, -5.2784F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_30_port_y_15_0_0_port_p_15_0 = rootPart_0_hull_2_port_side_30_port_y_15_0.addOrReplaceChild("port_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3242F, -2.4648F, 0.0000F, 6.6483F, 4.9296F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1601F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -0.8410F, -5.0575F, 0.0000F, -0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_31_port_y_15_1_0_port_p_15_1 = rootPart_0_hull_2_port_side_31_port_y_15_1.addOrReplaceChild("port_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3155F, -2.6398F, 0.0000F, 6.6310F, 5.2796F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1148F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -6.3043F, -3.3805F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_32_port_y_16_0_0_port_p_16_0 = rootPart_0_hull_2_port_side_32_port_y_16_0.addOrReplaceChild("port_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3369F, -2.6047F, 0.0000F, 6.6738F, 5.2094F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1839F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -1.5449F, -3.2181F, 0.0000F, -0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_33_port_y_16_1_0_port_p_16_1 = rootPart_0_hull_2_port_side_33_port_y_16_1.addOrReplaceChild("port_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3262F, -2.7797F, 0.0000F, 6.6524F, 5.5594F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1334F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -7.4316F, -1.4098F, 0.0000F, -0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_34_port_y_17_0_0_port_p_17_0 = rootPart_0_hull_2_port_side_34_port_y_17_0.addOrReplaceChild("port_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3490F, -2.7613F, 0.0000F, 6.4480F, 5.5226F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2075F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -2.3590F, -1.3160F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_35_port_y_17_1_0_port_p_17_1 = rootPart_0_hull_2_port_side_35_port_y_17_1.addOrReplaceChild("port_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3362F, -2.9363F, 0.0000F, 6.4225F, 5.8726F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1521F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -8.1029F, 1.4098F, 0.0000F, -0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0990F, -2.9851F, -1.4500F, 6.4480F, 5.9702F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2338F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -2.5827F, 1.3160F, 0.0000F, -0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0862F, -3.1601F, -1.4500F, 6.4225F, 6.3202F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1611F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -6.8274F, 3.3805F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3369F, -2.7791F, -1.4500F, 6.6738F, 5.5582F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2075F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -1.7193F, 3.2181F, 0.0000F, -0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3262F, -2.9541F, -1.4500F, 6.6524F, 5.9082F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1414F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -5.7142F, 5.2784F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3242F, -2.5960F, -1.4500F, 6.6483F, 5.1920F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1807F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -0.9722F, 5.0575F, 0.0000F, -0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3155F, -2.7710F, -1.4500F, 6.6310F, 5.5420F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1218F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -4.7628F, 7.0964F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3107F, -2.4363F, -1.4500F, 6.6213F, 4.8726F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1537F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -0.3401F, 6.8270F, 0.0000F, -0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3038F, -2.6113F, -1.4500F, 6.6077F, 5.2226F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1022F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -3.9725F, 8.8255F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2961F, -2.3006F, -1.4500F, 6.5922F, 4.6013F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1263F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, 0.1788F, 8.5169F, 0.0000F, -0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2910F, -2.4756F, -1.4500F, 6.5820F, 4.9513F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0827F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -3.3428F, 10.4525F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2801F, -2.1896F, -1.4500F, 6.5602F, 4.3793F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0985F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, 0.5865F, 10.1140F, 0.0000F, -0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2765F, -2.3646F, -1.4500F, 6.5531F, 4.7293F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0634F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -2.8728F, 11.9576F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2619F, -2.1041F, -1.4500F, 6.5238F, 4.2082F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0706F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, 0.8854F, 11.5979F, 0.0000F, -0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2597F, -2.2791F, -1.4500F, 6.5194F, 4.5582F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0444F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -2.5614F, 13.3052F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2397F, -2.0451F, -1.4500F, 6.4795F, 4.0902F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0424F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, 1.0788F, 12.9324F, 0.0000F, -0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2387F, -2.2201F, -1.4500F, 6.4774F, 4.4402F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0258F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -2.4070F, 14.3876F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2050F, -2.0143F, -1.4500F, 6.4100F, 4.0287F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0141F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, 1.1717F, 14.0089F, 0.0000F, -0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2048F, -2.1893F, -1.4500F, 6.4096F, 4.3787F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0082F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -2.4023F, 14.3876F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2050F, -2.0128F, -1.4500F, 6.4100F, 4.0256F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0124F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, 1.1732F, 14.0089F, 0.0000F, 0.1681F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2048F, -2.1878F, -1.4500F, 6.4096F, 4.3756F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0076F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -2.5382F, 13.3052F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2397F, -2.0374F, -1.4500F, 6.4795F, 4.0748F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0373F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, 1.0866F, 12.9324F, 0.0000F, 0.2298F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2387F, -2.2124F, -1.4500F, 6.4774F, 4.4248F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0242F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -2.8126F, 11.9576F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2619F, -2.0840F, -1.4500F, 6.5238F, 4.1681F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0622F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, 0.9055F, 11.5979F, 0.0000F, 0.2604F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2597F, -2.2590F, -1.4500F, 6.5194F, 4.5181F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0416F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -3.2270F, 10.4525F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2801F, -2.1510F, -1.4500F, 6.5602F, 4.3021F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0870F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, 0.6251F, 10.1140F, 0.0000F, 0.2823F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2765F, -2.3260F, -1.4500F, 6.5531F, 4.6521F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0595F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -3.7827F, 8.8255F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_26_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2961F, -2.2374F, -1.4500F, 6.5922F, 4.4747F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1116F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, 0.2421F, 8.5169F, 0.0000F, 0.2996F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_27_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.2910F, -2.4124F, -1.4500F, 6.5820F, 4.8247F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0778F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_0", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -4.4803F, 7.0964F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_28_stbd_y_14_0_0_stbd_p_14_0 = rootPart_0_hull_3_starboard_side_28_stbd_y_14_0.addOrReplaceChild("stbd_p_14_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3107F, -2.3422F, -1.4500F, 6.6213F, 4.6844F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1359F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_14_1", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -0.2460F, 6.8270F, 0.0000F, 0.3141F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_29_stbd_y_14_1_0_stbd_p_14_1 = rootPart_0_hull_3_starboard_side_29_stbd_y_14_1.addOrReplaceChild("stbd_p_14_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3038F, -2.5172F, -1.4500F, 6.6077F, 5.0344F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0962F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_0", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -5.3207F, 5.2784F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_30_stbd_y_15_0_0_stbd_p_15_0 = rootPart_0_hull_3_starboard_side_30_stbd_y_15_0.addOrReplaceChild("stbd_p_15_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3242F, -2.4648F, -1.4500F, 6.6483F, 4.9296F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1601F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_15_1", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -0.8410F, 5.0575F, 0.0000F, 0.3266F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_31_stbd_y_15_1_0_stbd_p_15_1 = rootPart_0_hull_3_starboard_side_31_stbd_y_15_1.addOrReplaceChild("stbd_p_15_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3155F, -2.6398F, -1.4500F, 6.6310F, 5.2796F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1148F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_0", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -6.3043F, 3.3805F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_32_stbd_y_16_0_0_stbd_p_16_0 = rootPart_0_hull_3_starboard_side_32_stbd_y_16_0.addOrReplaceChild("stbd_p_16_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3369F, -2.6047F, -1.4500F, 6.6738F, 5.2094F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1839F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_16_1", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -1.5449F, 3.2181F, 0.0000F, 0.3376F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_33_stbd_y_16_1_0_stbd_p_16_1 = rootPart_0_hull_3_starboard_side_33_stbd_y_16_1.addOrReplaceChild("stbd_p_16_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3262F, -2.7797F, -1.4500F, 6.6524F, 5.5594F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1334F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_0", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -7.4316F, 1.4098F, 0.0000F, 0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_34_stbd_y_17_0_0_stbd_p_17_0 = rootPart_0_hull_3_starboard_side_34_stbd_y_17_0.addOrReplaceChild("stbd_p_17_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3490F, -2.7613F, -1.4500F, 6.4480F, 5.5226F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2075F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_17_1", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -2.3590F, 1.3160F, 0.0000F, 0.3475F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_35_stbd_y_17_1_0_stbd_p_17_1 = rootPart_0_hull_3_starboard_side_35_stbd_y_17_1.addOrReplaceChild("stbd_p_17_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.3362F, -2.9363F, -1.4500F, 6.4225F, 5.8726F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1521F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-49.3000F, -12.4750F, -2.2000F, 2.8000F, 13.1250F, 4.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_nose_grp = rootPart_0_hull_4_bow.addOrReplaceChild("bow_nose_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8000F, -1.0000F, -1.2960F, 3.4000F, 2.0000F, 2.5920F)
            .texOffs(0, 36).addBox(-3.4000F, -2.2000F, -1.1000F, 1.6000F, 9.4500F, 2.2000F), PartPose.offsetAndRotation(-49.2000F, -11.5750F, 0.0000F, 0.0000F, 0.0000F, -0.2000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(46.8000F, -11.3750F, -2.1000F, 2.4000F, 12.1250F, 4.3500F)
            .texOffs(64, 0).addBox(48.2000F, -11.3750F, -1.4280F, 2.4000F, 2.0000F, 2.8560F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-40.5000F, -0.7902F, -1.5569F, 1.0000F, 0.8500F, 3.2638F)
            .texOffs(0, 36).addBox(-29.8333F, 0.2462F, -5.2357F, 1.0000F, 0.8500F, 10.6215F)
            .texOffs(0, 36).addBox(-19.1667F, 0.9261F, -8.6156F, 1.0000F, 0.8500F, 8.7656F)
            .texOffs(0, 36).addBox(-19.1667F, 0.9261F, 0.0000F, 1.0000F, 0.8500F, 8.7656F)
            .texOffs(0, 36).addBox(-8.5000F, 1.2739F, -11.5835F, 1.0000F, 0.8500F, 11.7335F)
            .texOffs(0, 36).addBox(-8.5000F, 1.2739F, 0.0000F, 1.0000F, 0.8500F, 11.7335F)
            .texOffs(0, 36).addBox(2.1667F, 1.3360F, -12.8313F, 1.0000F, 0.8500F, 12.9813F)
            .texOffs(0, 36).addBox(2.1667F, 1.3360F, 0.0000F, 1.0000F, 0.8500F, 12.9813F)
            .texOffs(0, 36).addBox(12.8333F, 1.1395F, -10.1624F, 1.0000F, 0.8500F, 10.3124F)
            .texOffs(0, 36).addBox(12.8333F, 1.1395F, 0.0000F, 1.0000F, 0.8500F, 10.3124F)
            .texOffs(0, 36).addBox(23.5000F, 0.6294F, -6.9682F, 1.0000F, 0.8500F, 14.0863F)
            .texOffs(0, 36).addBox(34.1667F, -0.2262F, -3.4293F, 1.0000F, 0.8500F, 7.0085F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -11.7880F, 1.7098F, 0.0000F, -0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4990F, -0.7500F, -2.0500F, 6.9980F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2695F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-45.3333F, -11.7880F, -1.7098F, 0.0000F, 0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4990F, -0.7500F, 0.0000F, 6.9980F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2695F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -10.3065F, 3.6805F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4869F, -0.7500F, -2.0500F, 6.9738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2401F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -10.3065F, -3.6805F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4869F, -0.7500F, 0.0000F, 6.9738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2401F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -9.2065F, 3.8005F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5532F, -0.4500F, -0.5000F, 5.1064F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2401F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-40.0000F, -9.2065F, -3.8005F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5532F, -0.4500F, 0.0000F, 5.1064F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2401F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -9.0102F, 5.5784F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4742F, -0.7500F, -2.0500F, 6.9483F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2100F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -9.0102F, -5.5784F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4742F, -0.7500F, 0.0000F, 6.9483F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2100F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -7.9102F, 5.6984F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5418F, -0.4500F, -0.5000F, 5.0835F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2100F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-34.6667F, -7.9102F, -5.6984F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5418F, -0.4500F, 0.0000F, 5.0835F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2100F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -7.8991F, 7.3964F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4607F, -0.7500F, -2.0500F, 6.9213F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1792F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -7.8991F, -7.3964F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4607F, -0.7500F, 0.0000F, 6.9213F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1792F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -6.7991F, 7.5164F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5296F, -0.4500F, -0.5000F, 5.0592F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1792F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-29.3333F, -6.7991F, -7.5164F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5296F, -0.4500F, 0.0000F, 5.0592F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1792F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -6.9731F, 9.1255F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4461F, -0.7500F, -2.0500F, 6.8922F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1479F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -6.9731F, -9.1255F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4461F, -0.7500F, 0.0000F, 6.8922F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1479F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -5.8731F, 9.2455F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5165F, -0.4500F, -0.5000F, 5.0330F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1479F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-24.0000F, -5.8731F, -9.2455F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5165F, -0.4500F, 0.0000F, 5.0330F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1479F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -6.2324F, 10.7525F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4301F, -0.7500F, -2.0500F, 6.8602F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -6.2324F, -10.7525F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4301F, -0.7500F, 0.0000F, 6.8602F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -5.1324F, 10.8725F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5021F, -0.4500F, -0.5000F, 5.0042F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-18.6667F, -5.1324F, -10.8725F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5021F, -0.4500F, 0.0000F, 5.0042F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1160F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -5.6769F, 12.2576F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4119F, -0.7500F, -2.0500F, 6.8238F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0836F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -5.6769F, -12.2576F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4119F, -0.7500F, 0.0000F, 6.8238F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0836F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -4.5769F, 12.3776F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4857F, -0.4500F, -0.5000F, 4.9714F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0836F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-13.3333F, -4.5769F, -12.3776F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4857F, -0.4500F, 0.0000F, 4.9714F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0836F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -5.3065F, 13.6052F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3897F, -0.7500F, -2.0500F, 6.7795F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -5.3065F, -13.6052F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3897F, -0.7500F, 0.0000F, 6.7795F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -4.2065F, 13.7252F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4658F, -0.4500F, -0.5000F, 4.9315F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(-8.0000F, -4.2065F, -13.7252F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4658F, -0.4500F, 0.0000F, 4.9315F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0507F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -5.1213F, 14.6876F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3550F, -0.7500F, -2.0500F, 6.7100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0171F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -5.1213F, -14.6876F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3550F, -0.7500F, 0.0000F, 6.7100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0171F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -4.0213F, 14.8076F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4345F, -0.4500F, -0.5000F, 4.8690F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0171F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6667F, -4.0213F, -14.8076F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4345F, -0.4500F, 0.0000F, 4.8690F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0171F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -5.1151F, 14.6876F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3550F, -0.7500F, -2.0500F, 6.7100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0148F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -5.1151F, -14.6876F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3550F, -0.7500F, 0.0000F, 6.7100F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0148F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -4.0151F, 14.8076F, 0.0000F, 0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4345F, -0.4500F, -0.5000F, 4.8690F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0148F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6667F, -4.0151F, -14.8076F, 0.0000F, -0.1686F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4345F, -0.4500F, 0.0000F, 4.8690F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0148F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -5.2756F, 13.6052F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3897F, -0.7500F, -2.0500F, 6.7795F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0439F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -5.2756F, -13.6052F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.3897F, -0.7500F, 0.0000F, 6.7795F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0439F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -4.1756F, 13.7252F, 0.0000F, 0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4658F, -0.4500F, -0.5000F, 4.9315F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0439F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(8.0000F, -4.1756F, -13.7252F, 0.0000F, -0.2315F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4658F, -0.4500F, 0.0000F, 4.9315F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0439F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -5.5966F, 12.2576F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4119F, -0.7500F, -2.0500F, 6.8238F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0725F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -5.5966F, -12.2576F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4119F, -0.7500F, 0.0000F, 6.8238F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0725F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -4.4966F, 12.3776F, 0.0000F, 0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11_0_trim_sp_11 = rootPart_0_hull_7_gunwale_44_trim_sy_11.addOrReplaceChild("trim_sp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4857F, -0.4500F, -0.5000F, 4.9714F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0725F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(13.3333F, -4.4966F, -12.3776F, 0.0000F, -0.2634F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11_0_trim_pp_11 = rootPart_0_hull_7_gunwale_45_trim_py_11.addOrReplaceChild("trim_pp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.4857F, -0.4500F, 0.0000F, 4.9714F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0725F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -6.0781F, 10.7525F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_46_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4301F, -0.7500F, -2.0500F, 6.8602F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1007F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -6.0781F, -10.7525F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_47_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4301F, -0.7500F, 0.0000F, 6.8602F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1007F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -4.9781F, 10.8725F, 0.0000F, 0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12_0_trim_sp_12 = rootPart_0_hull_7_gunwale_48_trim_sy_12.addOrReplaceChild("trim_sp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5021F, -0.4500F, -0.5000F, 5.0042F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1007F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(18.6667F, -4.9781F, -10.8725F, 0.0000F, -0.2867F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12_0_trim_pp_12 = rootPart_0_hull_7_gunwale_49_trim_py_12.addOrReplaceChild("trim_pp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5021F, -0.4500F, 0.0000F, 5.0042F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1007F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -6.7201F, 9.1255F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_50_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4461F, -0.7500F, -2.0500F, 6.8922F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1284F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -6.7201F, -9.1255F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_51_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4461F, -0.7500F, 0.0000F, 6.8922F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1284F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -5.6201F, 9.2455F, 0.0000F, 0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_52_trim_sy_13_0_trim_sp_13 = rootPart_0_hull_7_gunwale_52_trim_sy_13.addOrReplaceChild("trim_sp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5165F, -0.4500F, -0.5000F, 5.0330F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1284F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(24.0000F, -5.6201F, -9.2455F, 0.0000F, -0.3055F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_53_trim_py_13_0_trim_pp_13 = rootPart_0_hull_7_gunwale_53_trim_py_13.addOrReplaceChild("trim_pp_13", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5165F, -0.4500F, 0.0000F, 5.0330F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1284F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -7.5225F, 7.3964F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_54_gun_sy_14_0_gun_sp_14 = rootPart_0_hull_7_gunwale_54_gun_sy_14.addOrReplaceChild("gun_sp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4607F, -0.7500F, -2.0500F, 6.9213F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -7.5225F, -7.3964F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_55_gun_py_14_0_gun_pp_14 = rootPart_0_hull_7_gunwale_55_gun_py_14.addOrReplaceChild("gun_pp_14", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4607F, -0.7500F, 0.0000F, 6.9213F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -6.4225F, 7.5164F, 0.0000F, 0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_56_trim_sy_14_0_trim_sp_14 = rootPart_0_hull_7_gunwale_56_trim_sy_14.addOrReplaceChild("trim_sp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5296F, -0.4500F, -0.5000F, 5.0592F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_14", CubeListBuilder.create(), PartPose.offsetAndRotation(29.3333F, -6.4225F, -7.5164F, 0.0000F, -0.3215F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_57_trim_py_14_0_trim_pp_14 = rootPart_0_hull_7_gunwale_57_trim_py_14.addOrReplaceChild("trim_pp_14", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5296F, -0.4500F, 0.0000F, 5.0592F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1558F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -8.4855F, 5.5784F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_58_gun_sy_15_0_gun_sp_15 = rootPart_0_hull_7_gunwale_58_gun_sy_15.addOrReplaceChild("gun_sp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4742F, -0.7500F, -2.0500F, 6.9483F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1826F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -8.4855F, -5.5784F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_59_gun_py_15_0_gun_pp_15 = rootPart_0_hull_7_gunwale_59_gun_py_15.addOrReplaceChild("gun_pp_15", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4742F, -0.7500F, 0.0000F, 6.9483F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1826F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -7.3855F, 5.6984F, 0.0000F, 0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_60_trim_sy_15_0_trim_sp_15 = rootPart_0_hull_7_gunwale_60_trim_sy_15.addOrReplaceChild("trim_sp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5418F, -0.4500F, -0.5000F, 5.0835F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1826F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_15", CubeListBuilder.create(), PartPose.offsetAndRotation(34.6667F, -7.3855F, -5.6984F, 0.0000F, -0.3355F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_61_trim_py_15_0_trim_pp_15 = rootPart_0_hull_7_gunwale_61_trim_py_15.addOrReplaceChild("trim_pp_15", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5418F, -0.4500F, 0.0000F, 5.0835F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1826F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -9.6090F, 3.6805F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_62_gun_sy_16_0_gun_sp_16 = rootPart_0_hull_7_gunwale_62_gun_sy_16.addOrReplaceChild("gun_sp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4869F, -0.7500F, -2.0500F, 6.9738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -9.6090F, -3.6805F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_63_gun_py_16_0_gun_pp_16 = rootPart_0_hull_7_gunwale_63_gun_py_16.addOrReplaceChild("gun_pp_16", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4869F, -0.7500F, 0.0000F, 6.9738F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -8.5090F, 3.8005F, 0.0000F, 0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_64_trim_sy_16_0_trim_sp_16 = rootPart_0_hull_7_gunwale_64_trim_sy_16.addOrReplaceChild("trim_sp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5532F, -0.4500F, -0.5000F, 5.1064F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_16", CubeListBuilder.create(), PartPose.offsetAndRotation(40.0000F, -8.5090F, -3.8005F, 0.0000F, -0.3482F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_65_trim_py_16_0_trim_pp_16 = rootPart_0_hull_7_gunwale_65_trim_py_16.addOrReplaceChild("trim_pp_16", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.5532F, -0.4500F, 0.0000F, 5.1064F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2091F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_17", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -10.8929F, 1.7098F, 0.0000F, 0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_66_gun_sy_17_0_gun_sp_17 = rootPart_0_hull_7_gunwale_66_gun_sy_17.addOrReplaceChild("gun_sp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4990F, -0.7500F, -2.0500F, 6.9980F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2350F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_17", CubeListBuilder.create(), PartPose.offsetAndRotation(45.3333F, -10.8929F, -1.7098F, 0.0000F, -0.3597F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_67_gun_py_17_0_gun_pp_17 = rootPart_0_hull_7_gunwale_67_gun_py_17.addOrReplaceChild("gun_pp_17", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.4990F, -0.7500F, 0.0000F, 6.9980F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2350F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-37.4400F, -0.7000F, -4.6292F, 7.1573F, 1.3500F, 9.4085F)
            .texOffs(64, 0).addBox(-30.6327F, -0.7000F, -6.8643F, 7.1573F, 1.3500F, 7.0143F)
            .texOffs(64, 0).addBox(-30.6327F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 7.0143F)
            .texOffs(64, 0).addBox(-23.8255F, -0.7000F, -8.9627F, 7.1573F, 1.3500F, 9.1127F)
            .texOffs(64, 0).addBox(-23.8255F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 9.1127F)
            .texOffs(64, 0).addBox(-17.0182F, -0.7000F, -10.8906F, 7.1573F, 1.3500F, 11.0406F)
            .texOffs(64, 0).addBox(-17.0182F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 11.0406F)
            .texOffs(64, 0).addBox(-10.2109F, -0.7000F, -12.5834F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(-10.2109F, -0.7000F, -4.1945F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(-10.2109F, -0.7000F, 4.1945F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(-3.4036F, -0.7000F, -13.8115F, 7.1573F, 1.3500F, 9.3577F)
            .texOffs(64, 0).addBox(-3.4036F, -0.7000F, -4.6038F, 7.1573F, 1.3500F, 9.3577F)
            .texOffs(64, 0).addBox(-3.4036F, -0.7000F, 4.6038F, 7.1573F, 1.3500F, 9.3577F)
            .texOffs(64, 0).addBox(3.4036F, -0.7000F, -12.5834F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(3.4036F, -0.7000F, -4.1945F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(3.4036F, -0.7000F, 4.1945F, 7.1573F, 1.3500F, 8.5389F)
            .texOffs(64, 0).addBox(10.2109F, -0.7000F, -10.8906F, 7.1573F, 1.3500F, 11.0406F)
            .texOffs(64, 0).addBox(10.2109F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 11.0406F)
            .texOffs(64, 0).addBox(17.0182F, -0.7000F, -8.9627F, 7.1573F, 1.3500F, 9.1127F)
            .texOffs(64, 0).addBox(17.0182F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 9.1127F)
            .texOffs(64, 0).addBox(23.8255F, -0.7000F, -6.8643F, 7.1573F, 1.3500F, 7.0143F)
            .texOffs(64, 0).addBox(23.8255F, -0.7000F, 0.0000F, 7.1573F, 1.3500F, 7.0143F)
            .texOffs(64, 0).addBox(30.6327F, -0.7000F, -4.6292F, 7.1573F, 1.3500F, 9.4085F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -6.0738F, 12.0000F, 0.7000F, 12.1477F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-27.4200F, -2.8900F, -7.0792F, 3.0000F, 1.0000F, 7.2292F)
            .texOffs(64, 0).addBox(-27.4200F, -2.8900F, 0.0000F, 3.0000F, 1.0000F, 7.2292F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-14.4600F, -2.8900F, -10.8650F, 3.0000F, 1.0000F, 11.0150F)
            .texOffs(64, 0).addBox(-14.4600F, -2.8900F, 0.0000F, 3.0000F, 1.0000F, 11.0150F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-1.5000F, -2.8900F, -13.6115F, 3.0000F, 1.0000F, 13.7615F)
            .texOffs(64, 0).addBox(-1.5000F, -2.8900F, 0.0000F, 3.0000F, 1.0000F, 13.7615F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(11.4600F, -2.8900F, -10.8650F, 3.0000F, 1.0000F, 11.0150F)
            .texOffs(64, 0).addBox(11.4600F, -2.8900F, 0.0000F, 3.0000F, 1.0000F, 11.0150F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_4_seat_4 = rootPart_2_seating.addOrReplaceChild("seat_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(24.4200F, -2.8900F, -7.0792F, 3.0000F, 1.0000F, 7.2292F)
            .texOffs(64, 0).addBox(24.4200F, -2.8900F, 0.0000F, 3.0000F, 1.0000F, 7.2292F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-21.1200F, -6.7270F, -10.6546F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-21.1200F, -6.7270F, 10.6546F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(0.0000F, -5.2750F, -15.7115F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(0.0000F, -5.2750F, 15.7115F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_4_row_L_3 = rootPart_3_propulsion.addOrReplaceChild("row_L_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(21.1200F, -6.5334F, -10.6546F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_5_row_R_3 = rootPart_3_propulsion.addOrReplaceChild("row_R_3", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(21.1200F, -6.5334F, 10.6546F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_6_rudder = rootPart_3_propulsion.addOrReplaceChild("rudder", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-3.2000F, -4.2000F, -0.6000F, 5.0000F, 1.2000F, 1.2000F)
            .texOffs(48, 36).addBox(0.5000F, -3.0000F, -0.8000F, 3.4000F, 11.2000F, 1.6000F), PartPose.offset(46.8000F, -2.1250F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-8.6400F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(7.6800F, -0.7000F, 1.4000F));
        PartDefinition rootPart_6_cargo_2_chest_3 = rootPart_6_cargo.addOrReplaceChild("chest_3", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(-14.4000F, -0.7000F, 1.8000F));
        PartDefinition rootPart_6_cargo_3_chest_4 = rootPart_6_cargo.addOrReplaceChild("chest_4", CubeListBuilder.create()
            .texOffs(96, 66).addBox(-2.4000F, -4.4000F, -1.8000F, 3.4000F, 4.4000F, 3.4000F)
            .texOffs(98, 68).addBox(1.2000F, -3.5000F, -1.0000F, 3.0000F, 3.5000F, 3.0000F)
            .texOffs(64, 66).addBox(-2.4000F, -3.4000F, 1.8000F, 4.6000F, 3.4000F, 3.4000F), PartPose.offset(13.4400F, -0.7000F, -1.8000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-52.4000F, -14.7750F, -1.3000F, 2.2000F, 2.2000F, 2.6000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
