package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class PirateFrigateSailModel extends CulturalSailModelBase {
    public PirateFrigateSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-43.0000F, -90.2800F, -22.5000F, 2.6000F, 2.8000F, 15.1500F)
            .texOffs(64, 0).addBox(-43.0000F, -90.2800F, -7.5000F, 2.6000F, 2.8000F, 15.1500F)
            .texOffs(64, 0).addBox(-43.0000F, -90.2800F, 7.5000F, 2.6000F, 2.8000F, 15.1500F)
            .texOffs(64, 0).addBox(-3.0000F, -104.6800F, -26.1000F, 2.6000F, 2.8000F, 13.2000F)
            .texOffs(64, 0).addBox(-3.0000F, -104.6800F, -13.0500F, 2.6000F, 2.8000F, 13.2000F)
            .texOffs(64, 0).addBox(-3.0000F, -104.6800F, 0.0000F, 2.6000F, 2.8000F, 13.2000F)
            .texOffs(64, 0).addBox(-3.0000F, -104.6800F, 13.0500F, 2.6000F, 2.8000F, 13.2000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0_0_gfurl_grp_2 = sailRootPart_0_sail_0.addOrReplaceChild("gfurl_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(9.1733F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(18.3467F, 0.0000F, -1.1000F, 9.3233F, 2.2000F, 2.2000F), PartPose.offsetAndRotation(39.0000F, -77.2000F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_s1b_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.5000F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.7500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 23.1500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-45.6435F, -77.0616F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_1_s1b_1_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -27.2600F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -13.6300F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 0.0000F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 13.6300F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -27.5100F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 26.9100F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-6.2780F, -89.2551F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_2_gsb_0_2_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("gsb_0_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(38.6000F, -71.7736F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_1_s1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 13.9459F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 13.9459F, 0.6000F), PartPose.offsetAndRotation(-41.9000F, -89.6800F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_1_sail_1_2_s1_1_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -27.8400F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 0.0000F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -28.0900F, 0.6000F, 16.2418F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 27.4900F, 0.6000F, 16.2418F, 0.6000F), PartPose.offsetAndRotation(-1.9000F, -104.0800F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_1_sail_1_3_gs_0_2_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_0_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.9872F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(12.7872F, -0.3500F, -0.4500F, 12.9872F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -77.8000F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_4_gs_1_2_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_1_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 13.5248F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(13.3248F, -0.3500F, -0.4500F, 13.5248F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -71.9488F, 0.0000F, 0.0000F, 0.0900F, -0.2200F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_s2b_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.5000F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.7500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 23.1500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-46.9958F, -63.5834F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_1_s2b_1_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -27.2600F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -13.6300F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 0.0000F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 13.6300F, 1.8000F, 2.4500F, 13.7800F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -27.5100F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 26.9100F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-7.8595F, -73.4924F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_2_gsb_2_2_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("gsb_2_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(38.6000F, -60.0712F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_1_s2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 13.9459F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 13.9459F, 0.6000F), PartPose.offsetAndRotation(-45.6435F, -76.6616F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_2_sail_2_2_s2_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -27.8400F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 0.0000F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -28.0900F, 0.6000F, 16.2418F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 27.4900F, 0.6000F, 16.2418F, 0.6000F), PartPose.offsetAndRotation(-6.2780F, -88.8551F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_2_sail_2_3_gs_2_2_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_2_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 14.0624F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(13.8624F, -0.3500F, -0.4500F, 14.0624F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -66.0976F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_4_gs_3_2_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_3_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 9.8000F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(9.6000F, -0.3500F, -0.4500F, 9.8000F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(19.2000F, -0.3500F, -0.4500F, 9.8000F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -60.2464F, 0.0000F, 0.0000F, 0.1300F, -0.1200F));
        PartDefinition sailRootPart_2_sail_2_5_jib_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -85.9613F, -0.4500F, 2.8438F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -85.9613F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.0878F, 0.7270F));
        PartDefinition sailRootPart_2_sail_2_6_jib_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -76.9654F, -0.4500F, 4.3312F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -76.9654F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1022F, 0.7270F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_s3b_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.0000F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.6667F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.6667F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.2500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 22.6500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-45.6435F, -50.1051F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_1_s3b_1_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -26.6800F, 1.8000F, 2.4500F, 13.4900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -13.3400F, 1.8000F, 2.4500F, 13.4900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 0.0000F, 1.8000F, 2.4500F, 13.4900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 13.3400F, 1.8000F, 2.4500F, 13.4900F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -26.9300F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 26.3300F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-6.2780F, -57.7297F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_2_gsb_4_2_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("gsb_4_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(38.6000F, -47.8812F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_1_s3_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 14.1959F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 13.9459F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 13.9459F, 0.6000F), PartPose.offsetAndRotation(-46.9958F, -63.1834F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_3_sail_3_2_top_0_a_grp = sailRootPart_3_sail_3.addOrReplaceChild("top_0_a_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -16.0000F, 0.8000F, 12.4436F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 0.0000F, 0.8000F, 12.4436F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -16.2500F, 0.6000F, 12.1936F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 15.6500F, 0.6000F, 12.1936F, 0.6000F), PartPose.offsetAndRotation(-41.6000F, -111.3200F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition sailRootPart_3_sail_3_3_s3_1_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -27.8400F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 0.0000F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 13.9200F, 0.8500F, 16.4918F, 14.0700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -28.0900F, 0.6000F, 16.2418F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 27.4900F, 0.6000F, 16.2418F, 0.6000F), PartPose.offsetAndRotation(-7.8595F, -73.0924F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_3_sail_3_4_top_1_a_grp = sailRootPart_3_sail_3.addOrReplaceChild("top_1_a_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -18.5600F, 0.8000F, 14.3876F, 12.5233F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -6.1867F, 0.8000F, 14.3876F, 12.5233F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 6.1867F, 0.8000F, 14.3876F, 12.5233F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -18.8100F, 0.6000F, 14.1376F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 18.2100F, 0.6000F, 14.1376F, 0.6000F), PartPose.offsetAndRotation(-1.6000F, -129.3200F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition sailRootPart_3_sail_3_5_gs_4_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_4_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.1883F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(9.9883F, -0.3500F, -0.4500F, 10.1883F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(19.9765F, -0.3500F, -0.4500F, 10.1883F, 8.0640F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -54.3952F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_6_gs_5_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_5_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.5765F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(10.3765F, -0.3500F, -0.4500F, 10.5765F, 8.0640F, 0.9000F)
            .texOffs(64, 0).addBox(20.7531F, -0.3500F, -0.4500F, 10.5765F, 8.0640F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -48.0564F, 0.0000F, 0.0000F, 0.0800F, -0.0400F));
        PartDefinition sailRootPart_3_sail_3_7_gtop_2_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gtop_2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 14.7948F, 9.2000F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -98.4000F, 0.0000F, 0.0000F, 0.0800F, 0.3400F));
        PartDefinition sailRootPart_3_sail_3_8_jib_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -67.9694F, -0.4500F, 5.8188F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -67.9694F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1133F, 0.7270F));
        PartDefinition sailRootPart_3_sail_3_9_jib_3_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_3_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -58.9735F, -0.4500F, 7.3062F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -58.9735F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1192F, 0.7270F));
        PartDefinition sailRootPart_3_sail_3_10_jib_4_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_4_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -49.9775F, -0.4500F, 8.7937F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -49.9775F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1192F, 0.7270F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_s4_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -23.0000F, 0.8500F, 14.1959F, 15.4833F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.6667F, 0.8500F, 14.1959F, 15.4833F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.6667F, 0.8500F, 14.1959F, 15.4833F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -23.2500F, 0.6000F, 13.9459F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 22.6500F, 0.6000F, 13.9459F, 0.6000F), PartPose.offsetAndRotation(-45.6435F, -49.7051F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        PartDefinition sailRootPart_4_sail_4_1_top_0_b_grp = sailRootPart_4_sail_4.addOrReplaceChild("top_0_b_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -17.0000F, 0.8000F, 12.4436F, 11.4833F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -5.6667F, 0.8000F, 12.4436F, 11.4833F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 5.6667F, 0.8000F, 12.4436F, 11.4833F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -17.2500F, 0.6000F, 12.1936F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 16.6500F, 0.6000F, 12.1936F, 0.6000F), PartPose.offsetAndRotation(-44.1737F, -99.8107F, 0.0000F, 0.0000F, 0.0000F, -0.1800F));
        PartDefinition sailRootPart_4_sail_4_2_s4_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -26.6800F, 0.8500F, 16.4918F, 13.4900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -13.3400F, 0.8500F, 16.4918F, 13.4900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 0.0000F, 0.8500F, 16.4918F, 13.4900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 13.3400F, 0.8500F, 16.4918F, 13.4900F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -26.9300F, 0.6000F, 16.2418F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 26.3300F, 0.6000F, 16.2418F, 0.6000F), PartPose.offsetAndRotation(-6.2780F, -57.3297F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        PartDefinition sailRootPart_4_sail_4_3_top_1_b_grp = sailRootPart_4_sail_4.addOrReplaceChild("top_1_b_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -19.7200F, 0.8000F, 14.3876F, 13.2967F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -6.5733F, 0.8000F, 14.3876F, 13.2967F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 6.5733F, 0.8000F, 14.3876F, 13.2967F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -19.9700F, 0.6000F, 14.1376F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 19.3700F, 0.6000F, 14.1376F, 0.6000F), PartPose.offsetAndRotation(-4.5980F, -115.9135F, 0.0000F, 0.0000F, 0.0000F, -0.1800F));
        PartDefinition sailRootPart_4_sail_4_4_gs_6_2_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_6_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.9349F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(10.7349F, -0.3500F, -0.4500F, 10.9349F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(21.4699F, -0.3500F, -0.4500F, 10.9349F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -41.7176F, 0.0000F, 0.0000F, 0.0500F, -0.0100F));
        PartDefinition sailRootPart_4_sail_4_5_gs_7_2_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_7_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.2933F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(11.0933F, -0.3500F, -0.4500F, 11.2933F, 7.5764F, 0.9000F)
            .texOffs(64, 0).addBox(22.1867F, -0.3500F, -0.4500F, 11.2933F, 7.5764F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -35.8664F, 0.0000F, 0.0000F, 0.0200F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_6_gaff_leech_2_grp = sailRootPart_4_sail_4.addOrReplaceChild("gaff_leech_2_grp", CubeListBuilder.create()
            .texOffs(6, 18).addBox(0.0000F, -0.4000F, -0.5500F, 14.1991F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(13.9991F, -0.4000F, -0.5500F, 14.1991F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(27.9982F, -0.4000F, -0.5500F, 14.1991F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(41.9973F, -0.4000F, -0.5500F, 14.1991F, 0.8000F, 1.1000F), PartPose.offsetAndRotation(63.3396F, -84.7813F, 0.0000F, 0.0000F, 0.0000F, 1.4177F));
        PartDefinition sailRootPart_4_sail_4_7_gtop_2_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gtop_2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 9.2000F, 0.9000F), PartPose.offsetAndRotation(38.6000F, -91.6500F, 0.0000F, 0.0000F, 0.0800F, 0.0600F));
        PartDefinition sailRootPart_4_sail_4_8_jib_5_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_5_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -40.9816F, -0.4500F, 10.2812F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -40.9816F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1133F, 0.7270F));
        PartDefinition sailRootPart_4_sail_4_9_jib_6_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_6_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -31.9856F, -0.4500F, 11.7687F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -31.9856F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.1022F, 0.7270F));
        PartDefinition sailRootPart_4_sail_4_10_jib_7_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_7_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -22.9897F, -0.4500F, 13.2562F, 9.5960F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -22.9897F, -0.5500F, 0.6000F, 9.3960F, 1.1000F), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.0878F, 0.7270F));
        PartDefinition sailRootPart_4_sail_4_11_jib_leech_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_leech_grp", CubeListBuilder.create(), PartPose.offsetAndRotation(-106.4310F, -30.5545F, 0.0000F, 0.0000F, 0.0900F, 0.7270F));
        PartDefinition sailRootPart_4_sail_4_11_jib_leech_grp_0_jib_leech_sub = sailRootPart_4_sail_4_11_jib_leech_grp.addOrReplaceChild("jib_leech_sub", CubeListBuilder.create()
            .texOffs(6, 18).addBox(-0.3500F, 0.0000F, -0.5500F, 0.7000F, 14.7890F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 14.5890F, -0.5500F, 0.7000F, 14.7890F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 29.1779F, -0.5500F, 0.7000F, 14.7890F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 43.7669F, -0.5500F, 0.7000F, 14.7890F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 58.3559F, -0.5500F, 0.7000F, 14.7890F, 1.1000F), PartPose.offsetAndRotation(2.1000F, -85.9613F, 0.0000F, 0.0000F, 0.0000F, -2.9777F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
