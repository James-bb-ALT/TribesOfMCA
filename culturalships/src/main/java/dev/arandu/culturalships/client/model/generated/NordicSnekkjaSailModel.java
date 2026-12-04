package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class NordicSnekkjaSailModel extends CulturalSailModelBase {
    public NordicSnekkjaSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.5000F, -61.4700F, -18.9000F, 2.6000F, 2.8000F, 12.7500F)
            .texOffs(64, 0).addBox(-4.5000F, -61.4700F, -6.3000F, 2.6000F, 2.8000F, 12.7500F)
            .texOffs(64, 0).addBox(-4.5000F, -61.4700F, 6.3000F, 2.6000F, 2.8000F, 12.7500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_s1b_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -19.7400F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -6.5800F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 6.5800F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -19.9900F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 19.3900F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-6.0014F, -52.2233F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_1_s1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -20.1600F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -20.4100F, 0.6000F, 9.8133F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 19.8100F, 0.6000F, 9.8133F, 0.6000F), PartPose.offsetAndRotation(-3.4000F, -60.8700F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_s2b_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -19.7400F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -6.5800F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 6.5800F, 1.8000F, 2.4500F, 13.3100F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -19.9900F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 19.3900F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-6.9412F, -42.8571F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_1_s2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -20.1600F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -20.4100F, 0.6000F, 9.8133F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 19.8100F, 0.6000F, 9.8133F, 0.6000F), PartPose.offsetAndRotation(-6.0014F, -51.8233F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_s3b_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -19.3200F, 1.8000F, 2.4500F, 13.0300F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -6.4400F, 1.8000F, 2.4500F, 13.0300F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 6.4400F, 1.8000F, 2.4500F, 13.0300F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -19.5700F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 18.9700F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-6.0014F, -33.4909F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_1_s3_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -20.1600F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 6.7200F, 0.8500F, 10.0633F, 13.5900F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -20.4100F, 0.6000F, 9.8133F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 19.8100F, 0.6000F, 9.8133F, 0.6000F), PartPose.offsetAndRotation(-6.9412F, -42.4571F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_s4_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -19.3200F, 0.8500F, 10.0633F, 13.0300F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -6.4400F, 0.8500F, 10.0633F, 13.0300F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 6.4400F, 0.8500F, 10.0633F, 13.0300F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -19.5700F, 0.6000F, 9.8133F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 18.9700F, 0.6000F, 9.8133F, 0.6000F), PartPose.offsetAndRotation(-6.0014F, -33.0909F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
