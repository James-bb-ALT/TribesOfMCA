package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class PirateSchoonerSailModel extends CulturalSailModelBase {
    public PirateSchoonerSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0_0_gfurl_grp_0 = sailRootPart_0_sail_0.addOrReplaceChild("gfurl_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(9.1733F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(18.3467F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F), PartPose.offsetAndRotation(-17.0000F, -69.8900F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition sailRootPart_0_sail_0_1_gfurl_grp_1 = sailRootPart_0_sail_0.addOrReplaceChild("gfurl_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -1.1000F, 10.2407F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(10.0907F, 0.0000F, -1.1000F, 10.2407F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(20.1813F, 0.0000F, -1.1000F, 10.2407F, 2.2000F, 2.2000F), PartPose.offsetAndRotation(17.0000F, -75.3300F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_gsb_0_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("gsb_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-17.4000F, -64.9788F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_1_gsb_0_1_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("gsb_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(16.6000F, -69.9036F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_1_gs_0_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.9872F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(12.7872F, -0.3500F, -0.4500F, 12.9872F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -70.4900F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_2_gs_1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 13.5248F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(13.3248F, -0.3500F, -0.4500F, 13.5248F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -65.0804F, 0.0000F, 0.0000F, 0.0900F, -0.2200F));
        PartDefinition sailRootPart_1_sail_1_3_gs_0_1_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 9.5773F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(9.3773F, -0.3500F, -0.4500F, 9.5773F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(18.7546F, -0.3500F, -0.4500F, 9.5773F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -75.9300F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_4_gs_1_1_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_1_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 9.9715F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(9.7715F, -0.3500F, -0.4500F, 9.9715F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(19.5430F, -0.3500F, -0.4500F, 9.9715F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -70.0788F, 0.0000F, 0.0000F, 0.0900F, -0.2200F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_gsb_2_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("gsb_2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-17.4000F, -54.1596F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_1_gsb_2_1_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("gsb_2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(16.6000F, -58.2012F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_1_gs_2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 14.0624F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(13.8624F, -0.3500F, -0.4500F, 14.0624F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -59.6708F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_2_gs_3_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 9.8000F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(9.6000F, -0.3500F, -0.4500F, 9.8000F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(19.2000F, -0.3500F, -0.4500F, 9.8000F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -54.2612F, 0.0000F, 0.0000F, 0.1300F, -0.1200F));
        PartDefinition sailRootPart_2_sail_2_3_gs_2_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.3658F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(10.1658F, -0.3500F, -0.4500F, 10.3658F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(20.3315F, -0.3500F, -0.4500F, 10.3658F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -64.2276F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_4_gs_3_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_3_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.7600F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(10.5600F, -0.3500F, -0.4500F, 10.7600F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(21.1200F, -0.3500F, -0.4500F, 10.7600F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -58.3764F, 0.0000F, 0.0000F, 0.1300F, -0.1200F));
        PartDefinition sailRootPart_2_sail_2_5_jib_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -73.6431F, -0.4500F, 2.8438F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -73.6431F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.0878F, 0.7106F));
        PartDefinition sailRootPart_2_sail_2_6_jib_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -65.9362F, -0.4500F, 4.3312F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -65.9362F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1022F, 0.7106F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_gsb_4_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("gsb_4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-17.4000F, -42.8896F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_1_gsb_4_1_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("gsb_4_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(16.6000F, -46.0112F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_1_gs_4_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.1883F, 7.5120F, 0.9000F)
            .texOffs(64, 0).addBox(9.9883F, -0.3500F, -0.4500F, 10.1883F, 7.5120F, 0.9000F)
            .texOffs(64, 0).addBox(19.9765F, -0.3500F, -0.4500F, 10.1883F, 7.5120F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -48.8516F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_2_gs_5_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_5_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.5765F, 7.5120F, 0.9000F)
            .texOffs(64, 0).addBox(10.3765F, -0.3500F, -0.4500F, 10.5765F, 7.5120F, 0.9000F)
            .texOffs(64, 0).addBox(20.7531F, -0.3500F, -0.4500F, 10.5765F, 7.5120F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -42.9912F, 0.0000F, 0.0000F, 0.0800F, -0.0400F));
        PartDefinition sailRootPart_3_sail_3_3_gtop_0_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gtop_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 14.7948F, 10.1200F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -89.4900F, 0.0000F, 0.0000F, 0.0800F, 0.3400F));
        PartDefinition sailRootPart_3_sail_3_4_gs_4_1_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_4_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.1871F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(10.9871F, -0.3500F, -0.4500F, 11.1871F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(21.9742F, -0.3500F, -0.4500F, 11.1871F, 8.0640F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -52.5252F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_5_gs_5_1_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_5_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.6142F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(11.4142F, -0.3500F, -0.4500F, 11.6142F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(22.8284F, -0.3500F, -0.4500F, 11.6142F, 8.0640F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -46.1864F, 0.0000F, 0.0000F, 0.0800F, -0.0400F));
        PartDefinition sailRootPart_3_sail_3_6_gtop_1_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gtop_1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 10.1200F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -96.5300F, 0.0000F, 0.0000F, 0.0800F, 0.3400F));
        PartDefinition sailRootPart_3_sail_3_7_jib_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -58.2294F, -0.4500F, 5.8188F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -58.2294F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1133F, 0.7106F));
        PartDefinition sailRootPart_3_sail_3_8_jib_3_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_3_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -50.5226F, -0.4500F, 7.3062F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -50.5226F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1192F, 0.7106F));
        PartDefinition sailRootPart_3_sail_3_9_jib_4_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_4_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -42.8157F, -0.4500F, 8.7937F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -42.8157F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1192F, 0.7106F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_gs_6_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_6_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.9349F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(10.7349F, -0.3500F, -0.4500F, 10.9349F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(21.4699F, -0.3500F, -0.4500F, 10.9349F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -37.1308F, 0.0000F, 0.0000F, 0.0500F, -0.0100F));
        PartDefinition sailRootPart_4_sail_4_1_gs_7_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_7_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.2933F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(11.0933F, -0.3500F, -0.4500F, 11.2933F, 7.0612F, 0.9000F)
            .texOffs(64, 0).addBox(22.1867F, -0.3500F, -0.4500F, 11.2933F, 7.0612F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -31.7212F, 0.0000F, 0.0000F, 0.0200F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_2_gaff_leech_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gaff_leech_0_grp", CubeListBuilder.create()
            .texOffs(6, 18).addBox(0.0000F, -0.4000F, -0.5500F, 13.2906F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(13.0906F, -0.4000F, -0.5500F, 13.2906F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(26.1812F, -0.4000F, -0.5500F, 13.2906F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(39.2718F, -0.4000F, -0.5500F, 13.2906F, 0.8000F, 1.1000F), PartPose.offsetAndRotation(7.3396F, -77.4713F, 0.0000F, 0.0000F, 0.0000F, 1.4070F));
        PartDefinition sailRootPart_4_sail_4_3_gtop_0_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gtop_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 10.1200F, 0.9000F), PartPose.offsetAndRotation(-17.4000F, -82.0650F, 0.0000F, 0.0000F, 0.0800F, 0.0600F));
        PartDefinition sailRootPart_4_sail_4_4_gs_6_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_6_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.0084F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(11.8084F, -0.3500F, -0.4500F, 12.0084F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(23.6169F, -0.3500F, -0.4500F, 12.0084F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -39.8476F, 0.0000F, 0.0000F, 0.0500F, -0.0100F));
        PartDefinition sailRootPart_4_sail_4_5_gs_7_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_7_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.4027F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(12.2027F, -0.3500F, -0.4500F, 12.4027F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(24.4053F, -0.3500F, -0.4500F, 12.4027F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -33.9964F, 0.0000F, 0.0000F, 0.0200F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_6_gaff_leech_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gaff_leech_1_grp", CubeListBuilder.create()
            .texOffs(6, 18).addBox(0.0000F, -0.4000F, -0.5500F, 14.3955F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(14.1955F, -0.4000F, -0.5500F, 14.3955F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(28.3910F, -0.4000F, -0.5500F, 14.3955F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(42.5864F, -0.4000F, -0.5500F, 14.3955F, 0.8000F, 1.1000F), PartPose.offsetAndRotation(43.8135F, -83.5694F, 0.0000F, 0.0000F, 0.0000F, 1.4046F));
        PartDefinition sailRootPart_4_sail_4_7_gtop_1_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gtop_1_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 10.1200F, 0.9000F), PartPose.offsetAndRotation(16.6000F, -89.1050F, 0.0000F, 0.0000F, 0.0800F, 0.0600F));
        PartDefinition sailRootPart_4_sail_4_8_jib_5_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_5_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -35.1089F, -0.4500F, 10.2812F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -35.1089F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1133F, 0.7106F));
        PartDefinition sailRootPart_4_sail_4_9_jib_6_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_6_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -27.4021F, -0.4500F, 11.7687F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -27.4021F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.1022F, 0.7106F));
        PartDefinition sailRootPart_4_sail_4_10_jib_7_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_7_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -19.6952F, -0.4500F, 13.2562F, 8.3068F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -19.6952F, -0.5500F, 0.6000F, 8.1068F, 1.1000F), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.0878F, 0.7106F));
        PartDefinition sailRootPart_4_sail_4_11_jib_leech_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_leech_grp", CubeListBuilder.create(), PartPose.offsetAndRotation(-73.8576F, -21.6649F, 0.0000F, 0.0000F, 0.0900F, 0.7106F));
        PartDefinition sailRootPart_4_sail_4_11_jib_leech_grp_0_jib_leech_sub = sailRootPart_4_sail_4_11_jib_leech_grp.addOrReplaceChild("jib_leech_sub", CubeListBuilder.create()
            .texOffs(6, 18).addBox(-0.3500F, 0.0000F, -0.5500F, 0.7000F, 15.8981F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 15.6981F, -0.5500F, 0.7000F, 15.8981F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 31.3963F, -0.5500F, 0.7000F, 15.8981F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 47.0944F, -0.5500F, 0.7000F, 15.8981F, 1.1000F), PartPose.offsetAndRotation(2.1000F, -73.6431F, 0.0000F, 0.0000F, 0.0000F, -2.9509F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
