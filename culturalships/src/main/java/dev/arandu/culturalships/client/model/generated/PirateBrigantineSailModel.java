package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class PirateBrigantineSailModel extends CulturalSailModelBase {
    public PirateBrigantineSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-25.0000F, -84.6000F, -21.6000F, 2.6000F, 2.8000F, 14.5500F)
            .texOffs(64, 0).addBox(-25.0000F, -84.6000F, -7.2000F, 2.6000F, 2.8000F, 14.5500F)
            .texOffs(64, 0).addBox(-25.0000F, -84.6000F, 7.2000F, 2.6000F, 2.8000F, 14.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0_0_gfurl_grp_1 = sailRootPart_0_sail_0.addOrReplaceChild("gfurl_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -1.1000F, 10.6993F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(10.5493F, 0.0000F, -1.1000F, 10.6993F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(21.0987F, 0.0000F, -1.1000F, 10.6993F, 2.2000F, 2.2000F), PartPose.offsetAndRotation(19.0000F, -82.6400F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_s1b_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -22.5600F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.5200F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.5200F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -22.8100F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 22.2100F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-27.4531F, -72.0436F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_1_gsb_0_1_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("gsb_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(18.6000F, -76.5696F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_1_s1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -23.0400F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -23.2900F, 0.6000F, 13.2571F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 22.6900F, 0.6000F, 13.2571F, 0.6000F), PartPose.offsetAndRotation(-23.9000F, -84.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_1_sail_1_2_gs_0_1_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.0035F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(9.8035F, -0.3500F, -0.4500F, 10.0035F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(19.6070F, -0.3500F, -0.4500F, 10.0035F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -83.2400F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_3_gs_1_1_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_1_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.4157F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(10.2157F, -0.3500F, -0.4500F, 10.4157F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(20.4314F, -0.3500F, -0.4500F, 10.4157F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -76.8368F, 0.0000F, 0.0000F, 0.0900F, -0.2200F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_s2b_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -22.5600F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.5200F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.5200F, 1.8000F, 2.4500F, 15.1900F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -22.8100F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 22.2100F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-28.7367F, -59.2507F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_1_gsb_2_1_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("gsb_2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(18.6000F, -63.7632F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_1_s2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -23.0400F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -23.2900F, 0.6000F, 13.2571F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 22.6900F, 0.6000F, 13.2571F, 0.6000F), PartPose.offsetAndRotation(-27.4531F, -71.6436F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_2_sail_2_2_gs_2_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_2_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.8278F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(10.6278F, -0.3500F, -0.4500F, 10.8278F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(21.2557F, -0.3500F, -0.4500F, 10.8278F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -70.4336F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_3_gs_3_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_3_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.2400F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(11.0400F, -0.3500F, -0.4500F, 11.2400F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(22.0800F, -0.3500F, -0.4500F, 11.2400F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -64.0304F, 0.0000F, 0.0000F, 0.1300F, -0.1200F));
        PartDefinition sailRootPart_2_sail_2_4_jib_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -84.4887F, -0.4500F, 2.8438F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -84.4887F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.0878F, 0.7143F));
        PartDefinition sailRootPart_2_sail_2_5_jib_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -75.6469F, -0.4500F, 4.3312F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -75.6469F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1022F, 0.7143F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_s3b_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -22.0800F, 1.8000F, 2.4500F, 14.8700F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.3600F, 1.8000F, 2.4500F, 14.8700F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.3600F, 1.8000F, 2.4500F, 14.8700F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -22.3300F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 21.7300F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-27.4531F, -46.4578F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_1_gsb_4_1_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("gsb_4_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(18.6000F, -50.4232F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_1_s3_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -23.0400F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.6800F, 0.8500F, 13.5071F, 15.5100F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -23.2900F, 0.6000F, 13.2571F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 22.6900F, 0.6000F, 13.2571F, 0.6000F), PartPose.offsetAndRotation(-28.7367F, -58.8507F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_3_sail_3_2_top_0_a_grp = sailRootPart_3_sail_3.addOrReplaceChild("top_0_a_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -15.3600F, 0.8000F, 11.8604F, 15.5100F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 0.0000F, 0.8000F, 11.8604F, 15.5100F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -15.6100F, 0.6000F, 11.6104F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 15.0100F, 0.6000F, 11.6104F, 0.6000F), PartPose.offsetAndRotation(-23.6000F, -104.5600F, 0.0000F, 0.0000F, 0.0000F, 0.2200F));
        PartDefinition sailRootPart_3_sail_3_3_gs_4_1_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_4_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.6865F, 8.7540F, 0.9000F)
            .texOffs(64, 0).addBox(11.4865F, -0.3500F, -0.4500F, 11.6865F, 8.7540F, 0.9000F)
            .texOffs(64, 0).addBox(22.9730F, -0.3500F, -0.4500F, 11.6865F, 8.7540F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -57.6272F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_4_gs_5_1_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_5_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.1330F, 8.7540F, 0.9000F)
            .texOffs(64, 0).addBox(11.9330F, -0.3500F, -0.4500F, 12.1330F, 8.7540F, 0.9000F)
            .texOffs(64, 0).addBox(23.8660F, -0.3500F, -0.4500F, 12.1330F, 8.7540F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -50.6904F, 0.0000F, 0.0000F, 0.0800F, -0.0400F));
        PartDefinition sailRootPart_3_sail_3_5_gtop_1_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gtop_1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 11.0400F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -105.8400F, 0.0000F, 0.0000F, 0.0800F, 0.3400F));
        PartDefinition sailRootPart_3_sail_3_6_jib_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -66.8051F, -0.4500F, 5.8188F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -66.8051F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1133F, 0.7143F));
        PartDefinition sailRootPart_3_sail_3_7_jib_3_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_3_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -57.9632F, -0.4500F, 7.3062F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -57.9632F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1192F, 0.7143F));
        PartDefinition sailRootPart_3_sail_3_8_jib_4_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_4_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -49.1214F, -0.4500F, 8.7937F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -49.1214F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1192F, 0.7143F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_s4_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -22.0800F, 0.8500F, 13.5071F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.3600F, 0.8500F, 13.5071F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.3600F, 0.8500F, 13.5071F, 14.8700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -22.3300F, 0.6000F, 13.2571F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 21.7300F, 0.6000F, 13.2571F, 0.6000F), PartPose.offsetAndRotation(-27.4531F, -46.0578F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        PartDefinition sailRootPart_4_sail_4_1_top_0_b_grp = sailRootPart_4_sail_4.addOrReplaceChild("top_0_b_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -16.3200F, 0.8000F, 11.8604F, 11.0300F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, -5.4400F, 0.8000F, 11.8604F, 11.0300F)
            .texOffs(64, 0).addBox(-0.4000F, -0.3000F, 5.4400F, 0.8000F, 11.8604F, 11.0300F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, -16.5700F, 0.6000F, 11.6104F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5500F, -0.2000F, 15.9700F, 0.6000F, 11.6104F, 0.6000F), PartPose.offsetAndRotation(-26.0464F, -93.6198F, 0.0000F, 0.0000F, 0.0000F, -0.1800F));
        PartDefinition sailRootPart_4_sail_4_2_gs_6_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_6_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.5452F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(12.3452F, -0.3500F, -0.4500F, 12.5452F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(24.6903F, -0.3500F, -0.4500F, 12.5452F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -43.7536F, 0.0000F, 0.0000F, 0.0500F, -0.0100F));
        PartDefinition sailRootPart_4_sail_4_3_gs_7_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_7_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 12.9573F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(12.7573F, -0.3500F, -0.4500F, 12.9573F, 8.2204F, 0.9000F)
            .texOffs(64, 0).addBox(25.5147F, -0.3500F, -0.4500F, 12.9573F, 8.2204F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -37.3504F, 0.0000F, 0.0000F, 0.0200F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_4_gaff_leech_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gaff_leech_1_grp", CubeListBuilder.create()
            .texOffs(6, 18).addBox(0.0000F, -0.4000F, -0.5500F, 15.6287F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(15.4287F, -0.4000F, -0.5500F, 15.6287F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(30.8575F, -0.4000F, -0.5500F, 15.6287F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(46.2862F, -0.4000F, -0.5500F, 15.6287F, 0.8000F, 1.1000F), PartPose.offsetAndRotation(47.0505F, -91.2085F, 0.0000F, 0.0000F, 0.0000F, 1.4110F));
        PartDefinition sailRootPart_4_sail_4_5_gtop_1_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gtop_1_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 11.0400F, 0.9000F), PartPose.offsetAndRotation(18.6000F, -97.7400F, 0.0000F, 0.0000F, 0.0800F, 0.0600F));
        PartDefinition sailRootPart_4_sail_4_6_jib_5_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_5_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -40.2795F, -0.4500F, 10.2812F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -40.2795F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1133F, 0.7143F));
        PartDefinition sailRootPart_4_sail_4_7_jib_6_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_6_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -31.4377F, -0.4500F, 11.7687F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -31.4377F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.1022F, 0.7143F));
        PartDefinition sailRootPart_4_sail_4_8_jib_7_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_7_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -22.5958F, -0.4500F, 13.2562F, 9.4418F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -22.5958F, -0.5500F, 0.6000F, 9.2418F, 1.1000F), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.0878F, 0.7143F));
        PartDefinition sailRootPart_4_sail_4_9_jib_leech_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_leech_grp", CubeListBuilder.create(), PartPose.offsetAndRotation(-86.3565F, -24.6114F, 0.0000F, 0.0000F, 0.0900F, 0.7143F));
        PartDefinition sailRootPart_4_sail_4_9_jib_leech_grp_0_jib_leech_sub = sailRootPart_4_sail_4_9_jib_leech_grp.addOrReplaceChild("jib_leech_sub", CubeListBuilder.create()
            .texOffs(6, 18).addBox(-0.3500F, 0.0000F, -0.5500F, 0.7000F, 14.5458F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 14.3458F, -0.5500F, 0.7000F, 14.5458F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 28.6915F, -0.5500F, 0.7000F, 14.5458F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 43.0373F, -0.5500F, 0.7000F, 14.5458F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 57.3830F, -0.5500F, 0.7000F, 14.5458F, 1.1000F), PartPose.offsetAndRotation(2.1000F, -84.4887F, 0.0000F, 0.0000F, 0.0000F, -2.9749F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
