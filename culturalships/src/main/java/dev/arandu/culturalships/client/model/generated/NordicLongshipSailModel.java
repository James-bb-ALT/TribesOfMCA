package dev.arandu.culturalships.client.model.generated;

import dev.arandu.culturalships.client.model.CulturalSailModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class NordicLongshipSailModel extends CulturalSailModelBase {
    public NordicLongshipSailModel() {
        super(createBodyLayer().bakeRoot(), "sail_root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition sailRootPart = rootDef.addOrReplaceChild("sail_root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition sailRootPart_0_sail_0 = sailRootPart.addOrReplaceChild("sail_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-4.0000F, -71.8900F, -22.5000F, 2.6000F, 2.8000F, 15.1500F)
            .texOffs(64, 0).addBox(-4.0000F, -71.8900F, -7.5000F, 2.6000F, 2.8000F, 15.1500F)
            .texOffs(64, 0).addBox(-4.0000F, -71.8900F, 7.5000F, 2.6000F, 2.8000F, 15.1500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1 = sailRootPart.addOrReplaceChild("sail_1", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom = sailRootPart_1_sail_1.addOrReplaceChild("sail_1_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_1_sail_1_0_sail_1_bottom_0_s1b_0_grp = sailRootPart_1_sail_1_0_sail_1_bottom.addOrReplaceChild("s1b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.5000F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.7500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 23.1500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-5.9456F, -61.0988F, 0.0000F, 0.0000F, 0.0000F, 0.1500F));
        PartDefinition sailRootPart_1_sail_1_1_s1_0_grp = sailRootPart_1_sail_1.addOrReplaceChild("s1_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 11.4204F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 11.4204F, 0.6000F), PartPose.offsetAndRotation(-2.9000F, -71.2900F, 0.0000F, 0.0000F, 0.0000F, 0.2800F));
        PartDefinition sailRootPart_2_sail_2 = sailRootPart.addOrReplaceChild("sail_2", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom = sailRootPart_2_sail_2.addOrReplaceChild("sail_2_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_0_sail_2_bottom_0_s2b_0_grp = sailRootPart_2_sail_2_0_sail_2_bottom.addOrReplaceChild("s2b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.5000F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.8333F, 1.8000F, 2.4500F, 15.8167F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.7500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 23.1500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offset(-7.0458F, -50.1334F, 0.0000F));
        PartDefinition sailRootPart_2_sail_2_1_s2_0_grp = sailRootPart_2_sail_2.addOrReplaceChild("s2_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 11.4204F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 11.4204F, 0.6000F), PartPose.offsetAndRotation(-5.9456F, -60.6988F, 0.0000F, 0.0000F, 0.0000F, 0.1000F));
        PartDefinition sailRootPart_3_sail_3 = sailRootPart.addOrReplaceChild("sail_3", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom = sailRootPart_3_sail_3.addOrReplaceChild("sail_3_bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_3_sail_3_0_sail_3_bottom_0_s3b_0_grp = sailRootPart_3_sail_3_0_sail_3_bottom.addOrReplaceChild("s3b_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -23.0000F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, -7.6667F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(64, 0).addBox(-0.9000F, -0.3000F, 7.6667F, 1.8000F, 2.4500F, 15.4833F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, -23.2500F, 0.6000F, 2.2000F, 0.6000F)
            .texOffs(6, 18).addBox(-1.0500F, -0.2000F, 22.6500F, 0.6000F, 2.2000F, 0.6000F), PartPose.offsetAndRotation(-5.9456F, -39.1681F, 0.0000F, 0.0000F, 0.0000F, -0.1500F));
        PartDefinition sailRootPart_3_sail_3_1_s3_0_grp = sailRootPart_3_sail_3.addOrReplaceChild("s3_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -24.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 8.0000F, 0.8500F, 11.6704F, 16.1500F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -24.2500F, 0.6000F, 11.4204F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 23.6500F, 0.6000F, 11.4204F, 0.6000F), PartPose.offsetAndRotation(-7.0458F, -49.7334F, 0.0000F, 0.0000F, 0.0000F, -0.1000F));
        PartDefinition sailRootPart_4_sail_4 = sailRootPart.addOrReplaceChild("sail_4", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition sailRootPart_4_sail_4_0_s4_0_grp = sailRootPart_4_sail_4.addOrReplaceChild("s4_0_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -23.0000F, 0.8500F, 11.6704F, 15.4833F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, -7.6667F, 0.8500F, 11.6704F, 15.4833F)
            .texOffs(64, 0).addBox(-0.4250F, -0.3000F, 7.6667F, 0.8500F, 11.6704F, 15.4833F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, -23.2500F, 0.6000F, 11.4204F, 0.6000F)
            .texOffs(6, 18).addBox(-0.5750F, -0.2000F, 22.6500F, 0.6000F, 11.4204F, 0.6000F), PartPose.offsetAndRotation(-5.9456F, -38.7681F, 0.0000F, 0.0000F, 0.0000F, -0.2500F));
        return LayerDefinition.create(mesh, 128, 64);
    }
}
