package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class PirateSloopSailModel extends CulturalSailModelBase {
    public PirateSloopSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0_0_gfurl_grp_0 = sailRootPart_0_sail_0.addOrReplaceChild("gfurl_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -1.1000F, 9.7820F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(9.6320F, 0.0000F, -1.1000F, 9.7820F, 2.2000F, 2.2000F)
            .texOffs(64, 0).addBox(19.2640F, 0.0000F, -1.1000F, 9.7820F, 2.2000F, 2.2000F), PartPose.offsetAndRotation(-1.0000F, -68.0200F, 0.0000F, 0.0000F, 0.0000F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_gsb_0_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("gsb_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-1.4000F, -63.2376F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_1_gs_0_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 13.6266F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(13.4266F, -0.3500F, -0.4500F, 13.6266F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -68.6200F, 0.0000F, 0.0000F, 0.0600F, -0.2600F));
        PartDefinition sailRootPart_1_sail_1_2_gs_1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("gs_1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 14.1910F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(13.9910F, -0.3500F, -0.4500F, 14.1910F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -63.3208F, 0.0000F, 0.0000F, 0.0900F, -0.2200F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_gsb_2_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("gsb_2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-1.4000F, -52.6392F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_1_gs_2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 9.9037F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(9.7037F, -0.3500F, -0.4500F, 9.9037F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(19.4074F, -0.3500F, -0.4500F, 9.9037F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -58.0216F, 0.0000F, 0.0000F, 0.1200F, -0.1700F));
        PartDefinition sailRootPart_2_sail_2_2_gs_3_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("gs_3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.2800F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(10.0800F, -0.3500F, -0.4500F, 10.2800F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(20.1600F, -0.3500F, -0.4500F, 10.2800F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -52.7224F, 0.0000F, 0.0000F, 0.1300F, -0.1200F));
        PartDefinition sailRootPart_2_sail_2_3_jib_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -74.3467F, -0.4500F, 2.8438F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -74.3467F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.0878F, 0.6982F));
        PartDefinition sailRootPart_2_sail_2_4_jib_1_grp = sailRootPart_2_sail_2.addOrReplaceChild("jib_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -66.5662F, -0.4500F, 4.3312F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -66.5662F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1022F, 0.6982F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_gsb_4_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("gsb_4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3000F, -0.6000F, 14.0000F, 1.4000F, 1.2000F), PartPose.offsetAndRotation(-1.4000F, -41.5992F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_1_gs_4_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 10.6877F, 7.3740F, 0.9000F)
            .texOffs(64, 0).addBox(10.4877F, -0.3500F, -0.4500F, 10.6877F, 7.3740F, 0.9000F)
            .texOffs(64, 0).addBox(20.9754F, -0.3500F, -0.4500F, 10.6877F, 7.3740F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -47.4232F, 0.0000F, 0.0000F, 0.1100F, -0.0800F));
        PartDefinition sailRootPart_3_sail_3_2_gs_5_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gs_5_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.0954F, 7.3740F, 0.9000F)
            .texOffs(64, 0).addBox(10.8954F, -0.3500F, -0.4500F, 11.0954F, 7.3740F, 0.9000F)
            .texOffs(64, 0).addBox(21.7907F, -0.3500F, -0.4500F, 11.0954F, 7.3740F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -41.6824F, 0.0000F, 0.0000F, 0.0800F, -0.0400F));
        PartDefinition sailRootPart_3_sail_3_3_gtop_0_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("gtop_0_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 15.5345F, 9.2000F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -87.2200F, 0.0000F, 0.0000F, 0.0800F, 0.3400F));
        PartDefinition sailRootPart_3_sail_3_4_jib_2_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_2_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -58.7857F, -0.4500F, 5.8188F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -58.7857F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1133F, 0.6982F));
        PartDefinition sailRootPart_3_sail_3_5_jib_3_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_3_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -51.0053F, -0.4500F, 7.3062F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -51.0053F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1192F, 0.6982F));
        PartDefinition sailRootPart_3_sail_3_6_jib_4_grp = sailRootPart_3_sail_3.addOrReplaceChild("jib_4_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -43.2248F, -0.4500F, 8.7937F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -43.2248F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1192F, 0.6982F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_gs_6_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_6_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.4717F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(11.2717F, -0.3500F, -0.4500F, 11.4717F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(22.5434F, -0.3500F, -0.4500F, 11.4717F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -35.9416F, 0.0000F, 0.0000F, 0.0500F, -0.0100F));
        PartDefinition sailRootPart_4_sail_4_1_gs_7_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gs_7_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, -0.3500F, -0.4500F, 11.8480F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(11.6480F, -0.3500F, -0.4500F, 11.8480F, 6.9324F, 0.9000F)
            .texOffs(64, 0).addBox(23.2960F, -0.3500F, -0.4500F, 11.8480F, 6.9324F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -30.6424F, 0.0000F, 0.0000F, 0.0200F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_2_gaff_leech_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("gaff_leech_0_grp", CubeListBuilder.create()
            .texOffs(6, 18).addBox(0.0000F, -0.4000F, -0.5500F, 13.1629F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(12.9629F, -0.4000F, -0.5500F, 13.1629F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(25.9258F, -0.4000F, -0.5500F, 13.1629F, 0.8000F, 1.1000F)
            .texOffs(6, 18).addBox(38.8887F, -0.4000F, -0.5500F, 13.1629F, 0.8000F, 1.1000F), PartPose.offsetAndRotation(24.5766F, -75.9303F, 0.0000F, 0.0000F, 0.0000F, 1.3970F));
        PartDefinition sailRootPart_4_sail_4_3_gtop_0_1_grp = sailRootPart_4_sail_4.addOrReplaceChild("gtop_0_1_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(0.0000F, 0.0000F, -0.4500F, 16.0000F, 9.2000F, 0.9000F), PartPose.offsetAndRotation(-1.4000F, -80.4700F, 0.0000F, 0.0000F, 0.0800F, 0.0600F));
        PartDefinition sailRootPart_4_sail_4_4_jib_5_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_5_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -35.4443F, -0.4500F, 10.2812F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -35.4443F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1133F, 0.6982F));
        PartDefinition sailRootPart_4_sail_4_5_jib_6_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_6_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -27.6639F, -0.4500F, 11.7687F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -27.6639F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.1022F, 0.6982F));
        PartDefinition sailRootPart_4_sail_4_6_jib_7_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_7_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4000F, -19.8834F, -0.4500F, 13.2562F, 8.3805F, 0.9000F)
            .texOffs(6, 18).addBox(-0.5500F, -19.8834F, -0.5500F, 0.6000F, 8.1805F, 1.1000F), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.0878F, 0.6982F));
        PartDefinition sailRootPart_4_sail_4_7_jib_leech_grp = sailRootPart_4_sail_4.addOrReplaceChild("jib_leech_grp", CubeListBuilder.create(), PartPose.offsetAndRotation(-57.5710F, -18.1576F, 0.0000F, 0.0000F, 0.0900F, 0.6982F));
        PartDefinition sailRootPart_4_sail_4_7_jib_leech_grp_0_jib_leech_sub = sailRootPart_4_sail_4_7_jib_leech_grp.addOrReplaceChild("jib_leech_sub", CubeListBuilder.create()
            .texOffs(6, 18).addBox(-0.3500F, 0.0000F, -0.5500F, 0.7000F, 16.0428F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 15.8428F, -0.5500F, 0.7000F, 16.0428F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 31.6855F, -0.5500F, 0.7000F, 16.0428F, 1.1000F)
            .texOffs(6, 18).addBox(-0.3500F, 47.5283F, -0.5500F, 0.7000F, 16.0428F, 1.1000F), PartPose.offsetAndRotation(2.1000F, -74.3467F, 0.0000F, 0.0000F, 0.0000F, -2.9527F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
