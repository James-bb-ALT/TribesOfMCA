package dev.arandu.mythicequineharness;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Generated from the Pegasus GeckoLib geometry; offsets are converted to Minecraft's Y-down model space. */
public final class IcyWingOverlayGeometry {
    private IcyWingOverlayGeometry() {}

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition p_wing_l_anchor = root.addOrReplaceChild(
                "wing_l_anchor",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(5.25000F, -3.0F, -6.60000F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_shoulder = p_wing_l_anchor.addOrReplaceChild(
                "wing_l_shoulder",
                CubeListBuilder.create()
                        .texOffs(187, 97).addBox(-0.75000F, -1.75000F, -1.50000F, 4.25000F, 3.50000F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(180, 112).addBox(3.37500F, -1.75000F, -0.50000F, 6.12500F, 2.50000F, 3.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_01 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_covert_01",
                CubeListBuilder.create()
                        .texOffs(183, 179).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(169, 217).addBox(-0.96250F, -0.25000F, 2.80000F, 1.92500F, 0.50000F, 1.20000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.50000F, -0.62500F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), 5.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_02 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_covert_02",
                CubeListBuilder.create()
                        .texOffs(213, 149).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.27500F, new CubeDeformation(0.0F))
                        .texOffs(189, 205).addBox(-1.05000F, -0.25000F, 3.15000F, 2.10000F, 0.50000F, 1.35000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, -0.75000F, 1.25000F, -8.0F * ((float)Math.PI / 180.0F), 7.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_03 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_covert_03",
                CubeListBuilder.create()
                        .texOffs(181, 149).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(235, 197).addBox(-1.05000F, -0.25000F, 3.50000F, 2.10000F, 0.50000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.50000F, -0.87500F, 1.75000F, -8.0F * ((float)Math.PI / 180.0F), 10.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_04 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_covert_04",
                CubeListBuilder.create()
                        .texOffs(228, 149).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(198, 205).addBox(-0.96250F, -0.25000F, 3.50000F, 1.92500F, 0.50000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(8.25000F, -1.0F, 2.0F, -8.0F * ((float)Math.PI / 180.0F), 13.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_elbow = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_elbow",
                CubeListBuilder.create()
                        .texOffs(221, 138).addBox(-0.75000F, -1.25000F, -1.0F, 2.50000F, 2.50000F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(129, 149).addBox(0.75000F, -0.75000F, -0.25000F, 8.75000F, 1.75000F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(9.0F, -1.0F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_05 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_covert_05",
                CubeListBuilder.create()
                        .texOffs(193, 126).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.97500F, new CubeDeformation(0.0F))
                        .texOffs(245, 197).addBox(-1.05000F, -0.25000F, 3.85000F, 2.10000F, 0.50000F, 1.65000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.50000F, -0.12500F, 0.25000F, -8.0F * ((float)Math.PI / 180.0F), 16.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_06 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_covert_06",
                CubeListBuilder.create()
                        .texOffs(209, 126).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.97500F, new CubeDeformation(0.0F))
                        .texOffs(129, 205).addBox(-1.05000F, -0.25000F, 3.85000F, 2.10000F, 0.50000F, 1.65000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, 0.0F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), 20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_07 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_covert_07",
                CubeListBuilder.create()
                        .texOffs(225, 126).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 3.80000F, new CubeDeformation(0.0F))
                        .texOffs(139, 205).addBox(-1.00625F, -0.25000F, 3.67500F, 2.01250F, 0.50000F, 1.57500F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.50000F, 0.12500F, 1.25000F, -8.0F * ((float)Math.PI / 180.0F), 24.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_01 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_secondary_01",
                CubeListBuilder.create()
                        .texOffs(206, 97).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 5.34500F, new CubeDeformation(0.0F))
                        .texOffs(219, 188).addBox(-1.15500F, -0.28125F, 5.22000F, 2.31000F, 0.56250F, 2.64500F, new CubeDeformation(0.0F))
                        .texOffs(195, 217).addBox(-0.71500F, -0.21875F, 7.74000F, 1.43000F, 0.43750F, 1.26000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(2.0F, 0.50000F, 2.25000F, -3.0F * ((float)Math.PI / 180.0F), 3.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_02 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_secondary_02",
                CubeListBuilder.create()
                        .texOffs(237, 80).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 5.92500F, new CubeDeformation(0.0F))
                        .texOffs(156, 188).addBox(-1.20750F, -0.28125F, 5.80000F, 2.41500F, 0.56250F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(244, 211).addBox(-0.74750F, -0.21875F, 8.60000F, 1.49500F, 0.43750F, 1.40000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, 0.62500F, 2.50000F, -3.0F * ((float)Math.PI / 180.0F), 5.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_03 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_secondary_03",
                CubeListBuilder.create()
                        .texOffs(151, 80).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 6.50500F, new CubeDeformation(0.0F))
                        .texOffs(197, 179).addBox(-1.26000F, -0.28125F, 6.38000F, 2.52000F, 0.56250F, 3.20500F, new CubeDeformation(0.0F))
                        .texOffs(225, 205).addBox(-0.78000F, -0.21875F, 9.46000F, 1.56000F, 0.43750F, 1.54000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.0F, 0.50000F, 2.75000F, -3.0F * ((float)Math.PI / 180.0F), 7.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_04 = p_wing_l_shoulder.addOrReplaceChild(
                "wing_l_secondary_04",
                CubeListBuilder.create()
                        .texOffs(151, 63).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 6.79500F, new CubeDeformation(0.0F))
                        .texOffs(157, 169).addBox(-1.26000F, -0.28125F, 6.67000F, 2.52000F, 0.56250F, 3.34500F, new CubeDeformation(0.0F))
                        .texOffs(234, 205).addBox(-0.78000F, -0.21875F, 9.89000F, 1.56000F, 0.43750F, 1.61000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(8.0F, 0.62500F, 3.25000F, -3.0F * ((float)Math.PI / 180.0F), 9.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_05 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_secondary_05",
                CubeListBuilder.create()
                        .texOffs(153, 43).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(144, 159).addBox(-1.26000F, -0.28125F, 6.96000F, 2.52000F, 0.56250F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(243, 205).addBox(-0.78000F, -0.21875F, 10.32000F, 1.56000F, 0.43750F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.0F, 1.50000F, 1.50000F, -3.0F * ((float)Math.PI / 180.0F), 11.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_06 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_secondary_06",
                CubeListBuilder.create()
                        .texOffs(176, 43).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(159, 159).addBox(-1.26000F, -0.28125F, 6.96000F, 2.52000F, 0.56250F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(129, 211).addBox(-0.78000F, -0.21875F, 10.32000F, 1.56000F, 0.43750F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.0F, 1.62500F, 1.75000F, -3.0F * ((float)Math.PI / 180.0F), 13.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_07 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_secondary_07",
                CubeListBuilder.create()
                        .texOffs(173, 63).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 6.79500F, new CubeDeformation(0.0F))
                        .texOffs(171, 169).addBox(-1.20750F, -0.28125F, 6.67000F, 2.41500F, 0.56250F, 3.34500F, new CubeDeformation(0.0F))
                        .texOffs(138, 211).addBox(-0.74750F, -0.21875F, 9.89000F, 1.49500F, 0.43750F, 1.61000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(5.0F, 1.50000F, 2.0F, -3.0F * ((float)Math.PI / 180.0F), 16.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_secondary_08 = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_secondary_08",
                CubeListBuilder.create()
                        .texOffs(195, 80).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 6.50500F, new CubeDeformation(0.0F))
                        .texOffs(211, 179).addBox(-1.15500F, -0.28125F, 6.38000F, 2.31000F, 0.56250F, 3.20500F, new CubeDeformation(0.0F))
                        .texOffs(129, 217).addBox(-0.71500F, -0.21875F, 9.46000F, 1.43000F, 0.43750F, 1.54000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(7.25000F, 1.62500F, 2.50000F, -3.0F * ((float)Math.PI / 180.0F), 20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_wrist = p_wing_l_elbow.addOrReplaceChild(
                "wing_l_wrist",
                CubeListBuilder.create()
                        .texOffs(129, 179).addBox(-0.50000F, -0.37500F, -0.75000F, 9.50000F, 1.25000F, 2.75000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(9.0F, 0.0F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_08 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_covert_08",
                CubeListBuilder.create()
                        .texOffs(129, 159).addBox(-1.37500F, -0.28125F, 0.0F, 2.75000F, 0.56250F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(207, 205).addBox(-0.96250F, -0.22500F, 3.50000F, 1.92500F, 0.45000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.25000F, -0.25000F, -8.0F * ((float)Math.PI / 180.0F), 30.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_09 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_covert_09",
                CubeListBuilder.create()
                        .texOffs(129, 169).addBox(-1.25000F, -0.28125F, 0.0F, 2.50000F, 0.56250F, 3.27500F, new CubeDeformation(0.0F))
                        .texOffs(216, 205).addBox(-0.87500F, -0.22500F, 3.15000F, 1.75000F, 0.45000F, 1.35000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(3.0F, 0.37500F, 0.25000F, -8.0F * ((float)Math.PI / 180.0F), 39.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_covert_10 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_covert_10",
                CubeListBuilder.create()
                        .texOffs(143, 188).addBox(-1.12500F, -0.25000F, 0.0F, 2.25000F, 0.50000F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(187, 217).addBox(-0.78750F, -0.20000F, 2.80000F, 1.57500F, 0.40000F, 1.20000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.0F, 0.50000F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), 48.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_01 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_01",
                CubeListBuilder.create()
                        .texOffs(181, 22).addBox(-1.37500F, -0.37500F, 0.0F, 2.75000F, 0.75000F, 8.24500F, new CubeDeformation(0.0F))
                        .texOffs(161, 138).addBox(-1.15500F, -0.33750F, 8.12000F, 2.31000F, 0.67500F, 4.04500F, new CubeDeformation(0.0F))
                        .texOffs(199, 197).addBox(-0.71500F, -0.26250F, 12.04000F, 1.43000F, 0.52500F, 1.96000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.25000F, 1.62500F, 1.0F, -2.0F * ((float)Math.PI / 180.0F), 14.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_02 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_02",
                CubeListBuilder.create()
                        .texOffs(183, 1).addBox(-1.43750F, -0.37500F, 0.0F, 2.87500F, 0.75000F, 8.82500F, new CubeDeformation(0.0F))
                        .texOffs(224, 112).addBox(-1.20750F, -0.33750F, 8.70000F, 2.41500F, 0.67500F, 4.32500F, new CubeDeformation(0.0F))
                        .texOffs(139, 197).addBox(-0.74750F, -0.26250F, 12.90000F, 1.49500F, 0.52500F, 2.10000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.50000F, 1.50000F, 1.0F, -2.0F * ((float)Math.PI / 180.0F), 20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_03 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_03",
                CubeListBuilder.create()
                        .texOffs(129, 1).addBox(-1.50000F, -0.37500F, 0.0F, 3.0F, 0.75000F, 9.11500F, new CubeDeformation(0.0F))
                        .texOffs(240, 112).addBox(-1.26000F, -0.33750F, 8.99000F, 2.52000F, 0.67500F, 4.46500F, new CubeDeformation(0.0F))
                        .texOffs(149, 197).addBox(-0.78000F, -0.26250F, 13.33000F, 1.56000F, 0.52500F, 2.17000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(2.75000F, 1.62500F, 1.12500F, -2.0F * ((float)Math.PI / 180.0F), 27.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_04 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_04",
                CubeListBuilder.create()
                        .texOffs(209, 1).addBox(-1.50000F, -0.37500F, 0.0F, 3.0F, 0.75000F, 8.82500F, new CubeDeformation(0.0F))
                        .texOffs(129, 126).addBox(-1.26000F, -0.33750F, 8.70000F, 2.52000F, 0.67500F, 4.32500F, new CubeDeformation(0.0F))
                        .texOffs(159, 197).addBox(-0.78000F, -0.26250F, 12.90000F, 1.56000F, 0.52500F, 2.10000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(4.0F, 1.50000F, 1.25000F, -2.0F * ((float)Math.PI / 180.0F), 34.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_05 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_05",
                CubeListBuilder.create()
                        .texOffs(205, 22).addBox(-1.37500F, -0.34375F, 0.0F, 2.75000F, 0.68750F, 8.24500F, new CubeDeformation(0.0F))
                        .texOffs(176, 138).addBox(-1.15500F, -0.30938F, 8.12000F, 2.31000F, 0.61875F, 4.04500F, new CubeDeformation(0.0F))
                        .texOffs(208, 197).addBox(-0.71500F, -0.24062F, 12.04000F, 1.43000F, 0.48125F, 1.96000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(5.25000F, 1.62500F, 1.37500F, -2.0F * ((float)Math.PI / 180.0F), 42.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_06 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_06",
                CubeListBuilder.create()
                        .texOffs(129, 63).addBox(-1.25000F, -0.34375F, 0.0F, 2.50000F, 0.68750F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(143, 169).addBox(-1.05000F, -0.30938F, 6.96000F, 2.10000F, 0.61875F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(228, 211).addBox(-0.65000F, -0.24062F, 10.32000F, 1.30000F, 0.48125F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(6.50000F, 1.50000F, 1.50000F, -2.0F * ((float)Math.PI / 180.0F), 50.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_07 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_07",
                CubeListBuilder.create()
                        .texOffs(149, 97).addBox(-1.12500F, -0.31250F, 0.0F, 2.25000F, 0.62500F, 5.92500F, new CubeDeformation(0.0F))
                        .texOffs(195, 188).addBox(-0.94500F, -0.28125F, 5.80000F, 1.89000F, 0.56250F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(236, 211).addBox(-0.58500F, -0.21875F, 8.60000F, 1.17000F, 0.43750F, 1.40000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(7.50000F, 1.62500F, 1.62500F, -2.0F * ((float)Math.PI / 180.0F), 58.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_primary_08 = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_primary_08",
                CubeListBuilder.create()
                        .texOffs(148, 112).addBox(-0.93750F, -0.28125F, 0.0F, 1.87500F, 0.56250F, 4.76500F, new CubeDeformation(0.0F))
                        .texOffs(243, 188).addBox(-0.78750F, -0.25312F, 4.64000F, 1.57500F, 0.50625F, 2.36500F, new CubeDeformation(0.0F))
                        .texOffs(219, 217).addBox(-0.48750F, -0.19688F, 6.88000F, 0.97500F, 0.39375F, 1.12000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(8.50000F, 1.50000F, 1.75000F, -2.0F * ((float)Math.PI / 180.0F), 66.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_l_tip_locator = p_wing_l_wrist.addOrReplaceChild(
                "wing_l_tip_locator",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(9.0F, 0.50000F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_anchor = root.addOrReplaceChild(
                "wing_r_anchor",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5.25000F, -3.0F, -6.60000F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_shoulder = p_wing_r_anchor.addOrReplaceChild(
                "wing_r_shoulder",
                CubeListBuilder.create()
                        .texOffs(225, 97).addBox(-3.50000F, -1.75000F, -1.50000F, 4.25000F, 3.50000F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(202, 112).addBox(-9.50000F, -1.75000F, -0.50000F, 6.12500F, 2.50000F, 3.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_01 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_covert_01",
                CubeListBuilder.create()
                        .texOffs(225, 179).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(178, 217).addBox(-0.96250F, -0.25000F, 2.80000F, 1.92500F, 0.50000F, 1.20000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.50000F, -0.62500F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), -5.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_02 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_covert_02",
                CubeListBuilder.create()
                        .texOffs(174, 159).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.27500F, new CubeDeformation(0.0F))
                        .texOffs(147, 211).addBox(-1.05000F, -0.25000F, 3.15000F, 2.10000F, 0.50000F, 1.35000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-4.0F, -0.75000F, 1.25000F, -8.0F * ((float)Math.PI / 180.0F), -7.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_03 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_covert_03",
                CubeListBuilder.create()
                        .texOffs(197, 149).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(149, 205).addBox(-1.05000F, -0.25000F, 3.50000F, 2.10000F, 0.50000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.50000F, -0.87500F, 1.75000F, -8.0F * ((float)Math.PI / 180.0F), -10.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_04 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_covert_04",
                CubeListBuilder.create()
                        .texOffs(189, 159).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(156, 211).addBox(-0.96250F, -0.25000F, 3.50000F, 1.92500F, 0.50000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-8.25000F, -1.0F, 2.0F, -8.0F * ((float)Math.PI / 180.0F), -13.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_elbow = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_elbow",
                CubeListBuilder.create()
                        .texOffs(234, 138).addBox(-1.75000F, -1.25000F, -1.0F, 2.50000F, 2.50000F, 3.0F, new CubeDeformation(0.0F))
                        .texOffs(155, 149).addBox(-9.50000F, -0.75000F, -0.25000F, 8.75000F, 1.75000F, 3.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-9.0F, -1.0F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_05 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_covert_05",
                CubeListBuilder.create()
                        .texOffs(241, 126).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.97500F, new CubeDeformation(0.0F))
                        .texOffs(159, 205).addBox(-1.05000F, -0.25000F, 3.85000F, 2.10000F, 0.50000F, 1.65000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.50000F, -0.12500F, 0.25000F, -8.0F * ((float)Math.PI / 180.0F), -16.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_06 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_covert_06",
                CubeListBuilder.create()
                        .texOffs(129, 138).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 3.97500F, new CubeDeformation(0.0F))
                        .texOffs(169, 205).addBox(-1.05000F, -0.25000F, 3.85000F, 2.10000F, 0.50000F, 1.65000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-4.0F, 0.0F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), -20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_07 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_covert_07",
                CubeListBuilder.create()
                        .texOffs(145, 138).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 3.80000F, new CubeDeformation(0.0F))
                        .texOffs(179, 205).addBox(-1.00625F, -0.25000F, 3.67500F, 2.01250F, 0.50000F, 1.57500F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.50000F, 0.12500F, 1.25000F, -8.0F * ((float)Math.PI / 180.0F), -24.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_01 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_secondary_01",
                CubeListBuilder.create()
                        .texOffs(129, 112).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 5.34500F, new CubeDeformation(0.0F))
                        .texOffs(231, 188).addBox(-1.15500F, -0.28125F, 5.22000F, 2.31000F, 0.56250F, 2.64500F, new CubeDeformation(0.0F))
                        .texOffs(211, 217).addBox(-0.71500F, -0.21875F, 7.74000F, 1.43000F, 0.43750F, 1.26000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-2.0F, 0.50000F, 2.25000F, -3.0F * ((float)Math.PI / 180.0F), -3.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_02 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_secondary_02",
                CubeListBuilder.create()
                        .texOffs(129, 97).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 5.92500F, new CubeDeformation(0.0F))
                        .texOffs(182, 188).addBox(-1.20750F, -0.28125F, 5.80000F, 2.41500F, 0.56250F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(153, 217).addBox(-0.74750F, -0.21875F, 8.60000F, 1.49500F, 0.43750F, 1.40000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-4.0F, 0.62500F, 2.50000F, -3.0F * ((float)Math.PI / 180.0F), -5.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_03 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_secondary_03",
                CubeListBuilder.create()
                        .texOffs(173, 80).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 6.50500F, new CubeDeformation(0.0F))
                        .texOffs(239, 179).addBox(-1.26000F, -0.28125F, 6.38000F, 2.52000F, 0.56250F, 3.20500F, new CubeDeformation(0.0F))
                        .texOffs(183, 211).addBox(-0.78000F, -0.21875F, 9.46000F, 1.56000F, 0.43750F, 1.54000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.0F, 0.50000F, 2.75000F, -3.0F * ((float)Math.PI / 180.0F), -7.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_04 = p_wing_r_shoulder.addOrReplaceChild(
                "wing_r_secondary_04",
                CubeListBuilder.create()
                        .texOffs(217, 63).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 6.79500F, new CubeDeformation(0.0F))
                        .texOffs(213, 169).addBox(-1.26000F, -0.28125F, 6.67000F, 2.52000F, 0.56250F, 3.34500F, new CubeDeformation(0.0F))
                        .texOffs(192, 211).addBox(-0.78000F, -0.21875F, 9.89000F, 1.56000F, 0.43750F, 1.61000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-8.0F, 0.62500F, 3.25000F, -3.0F * ((float)Math.PI / 180.0F), -9.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_05 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_secondary_05",
                CubeListBuilder.create()
                        .texOffs(199, 43).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(219, 159).addBox(-1.26000F, -0.28125F, 6.96000F, 2.52000F, 0.56250F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(201, 211).addBox(-0.78000F, -0.21875F, 10.32000F, 1.56000F, 0.43750F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.0F, 1.50000F, 1.50000F, -3.0F * ((float)Math.PI / 180.0F), -11.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_06 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_secondary_06",
                CubeListBuilder.create()
                        .texOffs(222, 43).addBox(-1.50000F, -0.31250F, 0.0F, 3.0F, 0.62500F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(234, 159).addBox(-1.26000F, -0.28125F, 6.96000F, 2.52000F, 0.56250F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(210, 211).addBox(-0.78000F, -0.21875F, 10.32000F, 1.56000F, 0.43750F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-3.0F, 1.62500F, 1.75000F, -3.0F * ((float)Math.PI / 180.0F), -13.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_07 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_secondary_07",
                CubeListBuilder.create()
                        .texOffs(129, 80).addBox(-1.43750F, -0.31250F, 0.0F, 2.87500F, 0.62500F, 6.79500F, new CubeDeformation(0.0F))
                        .texOffs(227, 169).addBox(-1.20750F, -0.28125F, 6.67000F, 2.41500F, 0.56250F, 3.34500F, new CubeDeformation(0.0F))
                        .texOffs(219, 211).addBox(-0.74750F, -0.21875F, 9.89000F, 1.49500F, 0.43750F, 1.61000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-5.0F, 1.50000F, 2.0F, -3.0F * ((float)Math.PI / 180.0F), -16.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_secondary_08 = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_secondary_08",
                CubeListBuilder.create()
                        .texOffs(216, 80).addBox(-1.37500F, -0.31250F, 0.0F, 2.75000F, 0.62500F, 6.50500F, new CubeDeformation(0.0F))
                        .texOffs(129, 188).addBox(-1.15500F, -0.28125F, 6.38000F, 2.31000F, 0.56250F, 3.20500F, new CubeDeformation(0.0F))
                        .texOffs(161, 217).addBox(-0.71500F, -0.21875F, 9.46000F, 1.43000F, 0.43750F, 1.54000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-7.25000F, 1.62500F, 2.50000F, -3.0F * ((float)Math.PI / 180.0F), -20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_wrist = p_wing_r_elbow.addOrReplaceChild(
                "wing_r_wrist",
                CubeListBuilder.create()
                        .texOffs(156, 179).addBox(-9.0F, -0.37500F, -0.75000F, 9.50000F, 1.25000F, 2.75000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-9.0F, 0.0F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_08 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_covert_08",
                CubeListBuilder.create()
                        .texOffs(204, 159).addBox(-1.37500F, -0.28125F, 0.0F, 2.75000F, 0.56250F, 3.62500F, new CubeDeformation(0.0F))
                        .texOffs(165, 211).addBox(-0.96250F, -0.22500F, 3.50000F, 1.92500F, 0.45000F, 1.50000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(0.0F, 0.25000F, -0.25000F, -8.0F * ((float)Math.PI / 180.0F), -30.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_09 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_covert_09",
                CubeListBuilder.create()
                        .texOffs(185, 169).addBox(-1.25000F, -0.28125F, 0.0F, 2.50000F, 0.56250F, 3.27500F, new CubeDeformation(0.0F))
                        .texOffs(174, 211).addBox(-0.87500F, -0.22500F, 3.15000F, 1.75000F, 0.45000F, 1.35000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-3.0F, 0.37500F, 0.25000F, -8.0F * ((float)Math.PI / 180.0F), -39.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_covert_10 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_covert_10",
                CubeListBuilder.create()
                        .texOffs(169, 188).addBox(-1.12500F, -0.25000F, 0.0F, 2.25000F, 0.50000F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(203, 217).addBox(-0.78750F, -0.20000F, 2.80000F, 1.57500F, 0.40000F, 1.20000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.0F, 0.50000F, 0.75000F, -8.0F * ((float)Math.PI / 180.0F), -48.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_01 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_01",
                CubeListBuilder.create()
                        .texOffs(229, 22).addBox(-1.37500F, -0.37500F, 0.0F, 2.75000F, 0.75000F, 8.24500F, new CubeDeformation(0.0F))
                        .texOffs(191, 138).addBox(-1.15500F, -0.33750F, 8.12000F, 2.31000F, 0.67500F, 4.04500F, new CubeDeformation(0.0F))
                        .texOffs(217, 197).addBox(-0.71500F, -0.26250F, 12.04000F, 1.43000F, 0.52500F, 1.96000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-0.25000F, 1.62500F, 1.0F, -2.0F * ((float)Math.PI / 180.0F), -14.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_02 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_02",
                CubeListBuilder.create()
                        .texOffs(129, 22).addBox(-1.43750F, -0.37500F, 0.0F, 2.87500F, 0.75000F, 8.82500F, new CubeDeformation(0.0F))
                        .texOffs(145, 126).addBox(-1.20750F, -0.33750F, 8.70000F, 2.41500F, 0.67500F, 4.32500F, new CubeDeformation(0.0F))
                        .texOffs(169, 197).addBox(-0.74750F, -0.26250F, 12.90000F, 1.49500F, 0.52500F, 2.10000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-1.50000F, 1.50000F, 1.0F, -2.0F * ((float)Math.PI / 180.0F), -20.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_03 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_03",
                CubeListBuilder.create()
                        .texOffs(156, 1).addBox(-1.50000F, -0.37500F, 0.0F, 3.0F, 0.75000F, 9.11500F, new CubeDeformation(0.0F))
                        .texOffs(161, 126).addBox(-1.26000F, -0.33750F, 8.99000F, 2.52000F, 0.67500F, 4.46500F, new CubeDeformation(0.0F))
                        .texOffs(179, 197).addBox(-0.78000F, -0.26250F, 13.33000F, 1.56000F, 0.52500F, 2.17000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-2.75000F, 1.62500F, 1.12500F, -2.0F * ((float)Math.PI / 180.0F), -27.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_04 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_04",
                CubeListBuilder.create()
                        .texOffs(155, 22).addBox(-1.50000F, -0.37500F, 0.0F, 3.0F, 0.75000F, 8.82500F, new CubeDeformation(0.0F))
                        .texOffs(177, 126).addBox(-1.26000F, -0.33750F, 8.70000F, 2.52000F, 0.67500F, 4.32500F, new CubeDeformation(0.0F))
                        .texOffs(189, 197).addBox(-0.78000F, -0.26250F, 12.90000F, 1.56000F, 0.52500F, 2.10000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-4.0F, 1.50000F, 1.25000F, -2.0F * ((float)Math.PI / 180.0F), -34.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_05 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_05",
                CubeListBuilder.create()
                        .texOffs(129, 43).addBox(-1.37500F, -0.34375F, 0.0F, 2.75000F, 0.68750F, 8.24500F, new CubeDeformation(0.0F))
                        .texOffs(206, 138).addBox(-1.15500F, -0.30938F, 8.12000F, 2.31000F, 0.61875F, 4.04500F, new CubeDeformation(0.0F))
                        .texOffs(226, 197).addBox(-0.71500F, -0.24062F, 12.04000F, 1.43000F, 0.48125F, 1.96000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-5.25000F, 1.62500F, 1.37500F, -2.0F * ((float)Math.PI / 180.0F), -42.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_06 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_06",
                CubeListBuilder.create()
                        .texOffs(195, 63).addBox(-1.25000F, -0.34375F, 0.0F, 2.50000F, 0.68750F, 7.08500F, new CubeDeformation(0.0F))
                        .texOffs(199, 169).addBox(-1.05000F, -0.30938F, 6.96000F, 2.10000F, 0.61875F, 3.48500F, new CubeDeformation(0.0F))
                        .texOffs(137, 217).addBox(-0.65000F, -0.24062F, 10.32000F, 1.30000F, 0.48125F, 1.68000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-6.50000F, 1.50000F, 1.50000F, -2.0F * ((float)Math.PI / 180.0F), -50.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_07 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_07",
                CubeListBuilder.create()
                        .texOffs(168, 97).addBox(-1.12500F, -0.31250F, 0.0F, 2.25000F, 0.62500F, 5.92500F, new CubeDeformation(0.0F))
                        .texOffs(207, 188).addBox(-0.94500F, -0.28125F, 5.80000F, 1.89000F, 0.56250F, 2.92500F, new CubeDeformation(0.0F))
                        .texOffs(145, 217).addBox(-0.58500F, -0.21875F, 8.60000F, 1.17000F, 0.43750F, 1.40000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-7.50000F, 1.62500F, 1.62500F, -2.0F * ((float)Math.PI / 180.0F), -58.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_primary_08 = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_primary_08",
                CubeListBuilder.create()
                        .texOffs(164, 112).addBox(-0.93750F, -0.28125F, 0.0F, 1.87500F, 0.56250F, 4.76500F, new CubeDeformation(0.0F))
                        .texOffs(129, 197).addBox(-0.78750F, -0.25312F, 4.64000F, 1.57500F, 0.50625F, 2.36500F, new CubeDeformation(0.0F))
                        .texOffs(226, 217).addBox(-0.48750F, -0.19688F, 6.88000F, 0.97500F, 0.39375F, 1.12000F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(-8.50000F, 1.50000F, 1.75000F, -2.0F * ((float)Math.PI / 180.0F), -66.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        PartDefinition p_wing_r_tip_locator = p_wing_r_wrist.addOrReplaceChild(
                "wing_r_tip_locator",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(-9.0F, 0.50000F, 2.0F, 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F), 0.0F * ((float)Math.PI / 180.0F)));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static ModelPart bake() {
        return createLayer().bakeRoot();
    }
}
