package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class NordicKnarrSailModel extends CulturalSailModelBase {
    public NordicKnarrSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-1.0000F, -66.0500F, -20.7000F, 2.6000F, 2.8000F, 13.9500F)
            .texOffs(64, 0).addBox(-1.0000F, -66.0500F, -6.9000F, 2.6000F, 2.8000F, 13.9500F)
            .texOffs(64, 0).addBox(-1.0000F, -66.0500F, 6.9000F, 2.6000F, 2.8000F, 13.9500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_s1b_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -21.6200F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.2067F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.2067F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -21.8700F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 21.2700F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-2.6283F, -56.3620F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_1_s1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -22.0800F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -22.3300F, 0.6000F, 10.2724F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 21.7300F, 0.6000F, 10.2724F, 0.6000F), PartPose.offsetAndRotation(0.1000F, -65.4500F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_s2b_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -21.6200F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.2067F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.2067F, 1.8000F, 2.4500F, 14.5633F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -21.8700F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 21.2700F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-3.6139F, -46.5389F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_1_s2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -22.0800F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -22.3300F, 0.6000F, 10.2724F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 21.7300F, 0.6000F, 10.2724F, 0.6000F), PartPose.offsetAndRotation(-2.6283F, -55.9620F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_s3b_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -21.1600F, 1.8000F, 2.4500F, 14.2567F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.0533F, 1.8000F, 2.4500F, 14.2567F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.0533F, 1.8000F, 2.4500F, 14.2567F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -21.4100F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 20.8100F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-2.6283F, -36.7158F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_1_s3_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -22.0800F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.3600F, 0.8500F, 10.5224F, 14.8700F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -22.3300F, 0.6000F, 10.2724F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 21.7300F, 0.6000F, 10.2724F, 0.6000F), PartPose.offsetAndRotation(-3.6139F, -46.1389F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_s4_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -21.1600F, 0.8500F, 10.5224F, 14.2567F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.0533F, 0.8500F, 10.5224F, 14.2567F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.0533F, 0.8500F, 10.5224F, 14.2567F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -21.4100F, 0.6000F, 10.2724F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 20.8100F, 0.6000F, 10.2724F, 0.6000F), PartPose.offsetAndRotation(-2.6283F, -36.3158F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
