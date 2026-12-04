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

public final class MayaTransportCanoeModel extends CulturalShipModelBase {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(CulturalShipCatalog.MOD_ID, "maya_transport_canoe"), "main");

    public MayaTransportCanoeModel(ModelPart rootNode) {
        super(rootNode, "root");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition rootDef = mesh.getRoot();
        PartDefinition rootPart = rootDef.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0000F, 24.0000F, 0.0000F));
        PartDefinition rootPart_0_hull = rootPart.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel = rootPart_0_hull.addOrReplaceChild("keel", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_0_keel_0_keel_grp_0 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8613F, -0.3000F, -0.6000F, 5.7226F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-30.2857F, 0.4051F, 0.0000F, 0.0000F, 0.0000F, 0.1638F));
        PartDefinition rootPart_0_hull_0_keel_1_keel_grp_1 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8512F, -0.3000F, -0.6000F, 5.7025F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(-25.6264F, 1.1079F, 0.0000F, 0.0000F, 0.0000F, 0.1356F));
        PartDefinition rootPart_0_hull_0_keel_2_keel_grp_2 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8433F, -0.3000F, -0.8228F, 5.6866F, 1.3500F, 1.6457F), PartPose.offsetAndRotation(-20.9670F, 1.6780F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_0_keel_3_keel_grp_3 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8373F, -0.3000F, -1.0866F, 5.6747F, 1.3500F, 2.1732F), PartPose.offsetAndRotation(-16.3077F, 2.1194F, 0.0000F, 0.0000F, 0.0000F, 0.0810F));
        PartDefinition rootPart_0_hull_0_keel_4_keel_grp_4 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8332F, -0.3000F, -1.3212F, 5.6664F, 1.3500F, 2.6425F), PartPose.offsetAndRotation(-11.6484F, 2.4369F, 0.0000F, 0.0000F, 0.0000F, 0.0551F));
        PartDefinition rootPart_0_hull_0_keel_5_keel_grp_5 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8308F, -0.3000F, -1.4000F, 5.6615F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-6.9890F, 2.6369F, 0.0000F, 0.0000F, 0.0000F, 0.0307F));
        PartDefinition rootPart_0_hull_0_keel_6_keel_grp_6 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8298F, -0.3000F, -1.4000F, 5.6595F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(-2.3297F, 2.7292F, 0.0000F, 0.0000F, 0.0000F, 0.0089F));
        PartDefinition rootPart_0_hull_0_keel_7_keel_grp_7 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8298F, -0.3000F, -1.4000F, 5.6595F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(2.3297F, 2.7292F, 0.0000F, 0.0000F, 0.0000F, -0.0089F));
        PartDefinition rootPart_0_hull_0_keel_8_keel_grp_8 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8308F, -0.3000F, -1.4000F, 5.6615F, 1.3500F, 2.8000F), PartPose.offsetAndRotation(6.9890F, 2.6369F, 0.0000F, 0.0000F, 0.0000F, -0.0307F));
        PartDefinition rootPart_0_hull_0_keel_9_keel_grp_9 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8332F, -0.3000F, -1.3212F, 5.6664F, 1.3500F, 2.6425F), PartPose.offsetAndRotation(11.6484F, 2.4369F, 0.0000F, 0.0000F, 0.0000F, -0.0551F));
        PartDefinition rootPart_0_hull_0_keel_10_keel_grp_10 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8373F, -0.3000F, -1.0866F, 5.6747F, 1.3500F, 2.1732F), PartPose.offsetAndRotation(16.3077F, 2.1194F, 0.0000F, 0.0000F, 0.0000F, -0.0810F));
        PartDefinition rootPart_0_hull_0_keel_11_keel_grp_11 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8433F, -0.3000F, -0.8228F, 5.6866F, 1.3500F, 1.6457F), PartPose.offsetAndRotation(20.9670F, 1.6780F, 0.0000F, 0.0000F, 0.0000F, -0.1079F));
        PartDefinition rootPart_0_hull_0_keel_12_keel_grp_12 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8512F, -0.3000F, -0.6000F, 5.7025F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(25.6264F, 1.1079F, 0.0000F, 0.0000F, 0.0000F, -0.1356F));
        PartDefinition rootPart_0_hull_0_keel_13_keel_grp_13 = rootPart_0_hull_0_keel.addOrReplaceChild("keel_grp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.8613F, -0.3000F, -0.6000F, 5.7226F, 1.3500F, 1.2000F), PartPose.offsetAndRotation(30.2857F, 0.4051F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_1_bottom = rootPart_0_hull.addOrReplaceChild("bottom", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_0_bottom_grp_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9113F, -1.1500F, -0.4000F, 5.8226F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(-30.2857F, 0.4051F, 0.0000F, 0.0000F, 0.0000F, 0.1638F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, 0.4051F, -0.9918F, 0.0000F, 0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_1_chine_p_0_0_chine_pp_0 = rootPart_0_hull_1_bottom_1_chine_p_0.addOrReplaceChild("chine_pp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9945F, -1.3500F, 0.0000F, 5.9891F, 1.6000F, 1.1209F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1532F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, 0.4051F, 0.9918F, 0.0000F, -0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_2_chine_s_0_0_chine_sp_0 = rootPart_0_hull_1_bottom_2_chine_s_0.addOrReplaceChild("chine_sp_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9945F, -1.3500F, -1.1209F, 5.9891F, 1.6000F, 1.1209F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1532F));
        PartDefinition rootPart_0_hull_1_bottom_3_bottom_grp_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9012F, -1.1500F, -1.6261F, 5.8025F, 1.5500F, 3.4022F), PartPose.offsetAndRotation(-25.6264F, 1.1079F, 0.0000F, 0.0000F, 0.0000F, 0.1356F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, 1.1079F, -2.7177F, 0.0000F, 0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_4_chine_p_1_0_chine_pp_1 = rootPart_0_hull_1_bottom_4_chine_p_1.addOrReplaceChild("chine_pp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9745F, -1.3500F, 0.0000F, 5.9490F, 1.6000F, 1.9838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1277F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, 1.1079F, 2.7177F, 0.0000F, -0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_5_chine_s_1_0_chine_sp_1 = rootPart_0_hull_1_bottom_5_chine_s_1.addOrReplaceChild("chine_sp_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9745F, -1.3500F, -1.9838F, 5.9490F, 1.6000F, 1.9838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1277F));
        PartDefinition rootPart_0_hull_1_bottom_6_bottom_grp_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8933F, -1.1500F, -3.2942F, 5.7866F, 1.5500F, 6.7385F), PartPose.offsetAndRotation(-20.9670F, 1.6780F, 0.0000F, 0.0000F, 0.0000F, 0.1079F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, 1.6780F, -4.3214F, 0.0000F, 0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_7_chine_p_2_0_chine_pp_2 = rootPart_0_hull_1_bottom_7_chine_p_2.addOrReplaceChild("chine_pp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9535F, -1.3500F, 0.0000F, 5.9070F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1025F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, 1.6780F, 4.3214F, 0.0000F, -0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_8_chine_s_2_0_chine_sp_2 = rootPart_0_hull_1_bottom_8_chine_s_2.addOrReplaceChild("chine_sp_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9535F, -1.3500F, -2.5500F, 5.9070F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1025F));
        PartDefinition rootPart_0_hull_1_bottom_9_bottom_grp_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8873F, -1.1500F, -4.8335F, 5.7747F, 1.5500F, 9.8169F), PartPose.offsetAndRotation(-16.3077F, 2.1194F, 0.0000F, 0.0000F, 0.0000F, 0.0810F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, 2.1194F, -5.7868F, 0.0000F, 0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_10_chine_p_3_0_chine_pp_3 = rootPart_0_hull_1_bottom_10_chine_p_3.addOrReplaceChild("chine_pp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9314F, -1.3500F, 0.0000F, 5.8627F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0776F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, 2.1194F, 5.7868F, 0.0000F, -0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_11_chine_s_3_0_chine_sp_3 = rootPart_0_hull_1_bottom_11_chine_s_3.addOrReplaceChild("chine_sp_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9314F, -1.3500F, -2.5500F, 5.8627F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0776F));
        PartDefinition rootPart_0_hull_1_bottom_12_bottom_grp_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8832F, -1.1500F, -6.2250F, 5.7664F, 1.5500F, 6.3750F)
            .texOffs(64, 0).addBox(-2.8832F, -1.1500F, 0.0000F, 5.7664F, 1.5500F, 6.3750F), PartPose.offsetAndRotation(-11.6484F, 2.4369F, 0.0000F, 0.0000F, 0.0000F, 0.0551F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, 2.4369F, -7.0902F, 0.0000F, 0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_13_chine_p_4_0_chine_pp_4 = rootPart_0_hull_1_bottom_13_chine_p_4.addOrReplaceChild("chine_pp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9076F, -1.3500F, 0.0000F, 5.8152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0533F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, 2.4369F, 7.0902F, 0.0000F, -0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_14_chine_s_4_0_chine_sp_4 = rootPart_0_hull_1_bottom_14_chine_s_4.addOrReplaceChild("chine_sp_4", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9076F, -1.3500F, -2.5500F, 5.8152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0533F));
        PartDefinition rootPart_0_hull_1_bottom_15_bottom_grp_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8808F, -1.1500F, -7.4404F, 5.7615F, 1.5500F, 7.5904F)
            .texOffs(64, 0).addBox(-2.8808F, -1.1500F, 0.0000F, 5.7615F, 1.5500F, 7.5904F), PartPose.offsetAndRotation(-6.9890F, 2.6369F, 0.0000F, 0.0000F, 0.0000F, 0.0307F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, 2.6369F, -8.1918F, 0.0000F, 0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_16_chine_p_5_0_chine_pp_5 = rootPart_0_hull_1_bottom_16_chine_p_5.addOrReplaceChild("chine_pp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8815F, -1.3500F, 0.0000F, 5.7629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0300F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, 2.6369F, 8.1918F, 0.0000F, -0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_17_chine_s_5_0_chine_sp_5 = rootPart_0_hull_1_bottom_17_chine_s_5.addOrReplaceChild("chine_sp_5", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8815F, -1.3500F, -2.5500F, 5.7629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0300F));
        PartDefinition rootPart_0_hull_1_bottom_18_bottom_grp_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8798F, -1.1500F, -8.4283F, 5.7595F, 1.5500F, 8.5783F)
            .texOffs(64, 0).addBox(-2.8798F, -1.1500F, 0.0000F, 5.7595F, 1.5500F, 8.5783F), PartPose.offsetAndRotation(-2.3297F, 2.7292F, 0.0000F, 0.0000F, 0.0000F, 0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, 2.7292F, -8.9871F, 0.0000F, 0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_19_chine_p_6_0_chine_pp_6 = rootPart_0_hull_1_bottom_19_chine_p_6.addOrReplaceChild("chine_pp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8491F, -1.3500F, 0.0000F, 5.6982F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, 2.7292F, 8.9871F, 0.0000F, -0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_20_chine_s_6_0_chine_sp_6 = rootPart_0_hull_1_bottom_20_chine_s_6.addOrReplaceChild("chine_sp_6", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8491F, -1.3500F, -2.5500F, 5.6982F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_21_bottom_grp_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8798F, -1.1500F, -8.4283F, 5.7595F, 1.5500F, 8.5783F)
            .texOffs(64, 0).addBox(-2.8798F, -1.1500F, 0.0000F, 5.7595F, 1.5500F, 8.5783F), PartPose.offsetAndRotation(2.3297F, 2.7292F, 0.0000F, 0.0000F, 0.0000F, -0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, 2.7292F, -8.9871F, 0.0000F, -0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_22_chine_p_7_0_chine_pp_7 = rootPart_0_hull_1_bottom_22_chine_p_7.addOrReplaceChild("chine_pp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8491F, -1.3500F, 0.0000F, 5.6982F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, 2.7292F, 8.9871F, 0.0000F, 0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_23_chine_s_7_0_chine_sp_7 = rootPart_0_hull_1_bottom_23_chine_s_7.addOrReplaceChild("chine_sp_7", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8491F, -1.3500F, -2.5500F, 5.6982F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0089F));
        PartDefinition rootPart_0_hull_1_bottom_24_bottom_grp_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8808F, -1.1500F, -7.4404F, 5.7615F, 1.5500F, 7.5904F)
            .texOffs(64, 0).addBox(-2.8808F, -1.1500F, 0.0000F, 5.7615F, 1.5500F, 7.5904F), PartPose.offsetAndRotation(6.9890F, 2.6369F, 0.0000F, 0.0000F, 0.0000F, -0.0307F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, 2.6369F, -8.1918F, 0.0000F, -0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_25_chine_p_8_0_chine_pp_8 = rootPart_0_hull_1_bottom_25_chine_p_8.addOrReplaceChild("chine_pp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8815F, -1.3500F, 0.0000F, 5.7629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0300F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, 2.6369F, 8.1918F, 0.0000F, 0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_26_chine_s_8_0_chine_sp_8 = rootPart_0_hull_1_bottom_26_chine_s_8.addOrReplaceChild("chine_sp_8", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8815F, -1.3500F, -2.5500F, 5.7629F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0300F));
        PartDefinition rootPart_0_hull_1_bottom_27_bottom_grp_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8832F, -1.1500F, -6.2250F, 5.7664F, 1.5500F, 6.3750F)
            .texOffs(64, 0).addBox(-2.8832F, -1.1500F, 0.0000F, 5.7664F, 1.5500F, 6.3750F), PartPose.offsetAndRotation(11.6484F, 2.4369F, 0.0000F, 0.0000F, 0.0000F, -0.0551F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, 2.4369F, -7.0902F, 0.0000F, -0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_28_chine_p_9_0_chine_pp_9 = rootPart_0_hull_1_bottom_28_chine_p_9.addOrReplaceChild("chine_pp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9076F, -1.3500F, 0.0000F, 5.8152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0533F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, 2.4369F, 7.0902F, 0.0000F, 0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_29_chine_s_9_0_chine_sp_9 = rootPart_0_hull_1_bottom_29_chine_s_9.addOrReplaceChild("chine_sp_9", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9076F, -1.3500F, -2.5500F, 5.8152F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0533F));
        PartDefinition rootPart_0_hull_1_bottom_30_bottom_grp_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8873F, -1.1500F, -4.8335F, 5.7747F, 1.5500F, 9.8169F), PartPose.offsetAndRotation(16.3077F, 2.1194F, 0.0000F, 0.0000F, 0.0000F, -0.0810F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, 2.1194F, -5.7868F, 0.0000F, -0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_31_chine_p_10_0_chine_pp_10 = rootPart_0_hull_1_bottom_31_chine_p_10.addOrReplaceChild("chine_pp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9314F, -1.3500F, 0.0000F, 5.8627F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0776F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, 2.1194F, 5.7868F, 0.0000F, 0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_32_chine_s_10_0_chine_sp_10 = rootPart_0_hull_1_bottom_32_chine_s_10.addOrReplaceChild("chine_sp_10", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9314F, -1.3500F, -2.5500F, 5.8627F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0776F));
        PartDefinition rootPart_0_hull_1_bottom_33_bottom_grp_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8933F, -1.1500F, -3.2942F, 5.7866F, 1.5500F, 6.7385F), PartPose.offsetAndRotation(20.9670F, 1.6780F, 0.0000F, 0.0000F, 0.0000F, -0.1079F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, 1.6780F, -4.3214F, 0.0000F, -0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_34_chine_p_11_0_chine_pp_11 = rootPart_0_hull_1_bottom_34_chine_p_11.addOrReplaceChild("chine_pp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9535F, -1.3500F, 0.0000F, 5.9070F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1025F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, 1.6780F, 4.3214F, 0.0000F, 0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_35_chine_s_11_0_chine_sp_11 = rootPart_0_hull_1_bottom_35_chine_s_11.addOrReplaceChild("chine_sp_11", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9535F, -1.3500F, -2.5500F, 5.9070F, 1.6000F, 2.5500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1025F));
        PartDefinition rootPart_0_hull_1_bottom_36_bottom_grp_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9012F, -1.1500F, -1.6261F, 5.8025F, 1.5500F, 3.4022F), PartPose.offsetAndRotation(25.6264F, 1.1079F, 0.0000F, 0.0000F, 0.0000F, -0.1356F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, 1.1079F, -2.7177F, 0.0000F, -0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_37_chine_p_12_0_chine_pp_12 = rootPart_0_hull_1_bottom_37_chine_p_12.addOrReplaceChild("chine_pp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9745F, -1.3500F, 0.0000F, 5.9490F, 1.6000F, 1.9838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1277F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, 1.1079F, 2.7177F, 0.0000F, 0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_38_chine_s_12_0_chine_sp_12 = rootPart_0_hull_1_bottom_38_chine_s_12.addOrReplaceChild("chine_sp_12", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9745F, -1.3500F, -1.9838F, 5.9490F, 1.6000F, 1.9838F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1277F));
        PartDefinition rootPart_0_hull_1_bottom_39_bottom_grp_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("bottom_grp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9113F, -1.1500F, -0.4000F, 5.8226F, 1.5500F, 0.9500F), PartPose.offsetAndRotation(30.2857F, 0.4051F, 0.0000F, 0.0000F, 0.0000F, -0.1638F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_p_13", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, 0.4051F, -0.9918F, 0.0000F, -0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_40_chine_p_13_0_chine_pp_13 = rootPart_0_hull_1_bottom_40_chine_p_13.addOrReplaceChild("chine_pp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9945F, -1.3500F, 0.0000F, 5.9891F, 1.6000F, 1.1209F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1532F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13 = rootPart_0_hull_1_bottom.addOrReplaceChild("chine_s_13", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, 0.4051F, 0.9918F, 0.0000F, 0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_1_bottom_41_chine_s_13_0_chine_sp_13 = rootPart_0_hull_1_bottom_41_chine_s_13.addOrReplaceChild("chine_sp_13", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.9945F, -1.3500F, -1.1209F, 5.9891F, 1.6000F, 1.1209F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1532F));
        PartDefinition rootPart_0_hull_2_port_side = rootPart_0_hull.addOrReplaceChild("port_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -6.7845F, -1.3452F, 0.0000F, 0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_0_port_y_0_0_0_port_p_0_0 = rootPart_0_hull_2_port_side_0_port_y_0_0.addOrReplaceChild("port_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7615F, -2.5132F, 0.0000F, 5.7730F, 5.0264F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2876F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -2.2081F, -1.2418F, 0.0000F, 0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_1_port_y_0_1_0_port_p_0_1 = rootPart_0_hull_2_port_side_1_port_y_0_1.addOrReplaceChild("port_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7445F, -2.6882F, 0.0000F, 5.7391F, 5.3764F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1995F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -5.4150F, -3.1556F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_2_port_y_1_0_0_port_p_1_0 = rootPart_0_hull_2_port_side_2_port_y_1_0.addOrReplaceChild("port_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9875F, -2.2910F, 0.0000F, 5.9751F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2468F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -1.2830F, -2.9677F, 0.0000F, 0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_3_port_y_1_1_0_port_p_1_1 = rootPart_0_hull_2_port_side_3_port_y_1_1.addOrReplaceChild("port_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9745F, -2.4660F, 0.0000F, 5.9490F, 4.9319F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -4.2775F, -4.8272F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_4_port_y_2_0_0_port_p_2_0 = rootPart_0_hull_2_port_side_4_port_y_2_0.addOrReplaceChild("port_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9630F, -2.1019F, 0.0000F, 5.9261F, 4.2037F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2045F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -0.5238F, -4.5714F, 0.0000F, 0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_5_port_y_2_1_0_port_p_2_1 = rootPart_0_hull_2_port_side_5_port_y_2_1.addOrReplaceChild("port_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9535F, -2.2769F, 0.0000F, 5.9070F, 4.5537F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1371F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -3.3713F, -6.3446F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_6_port_y_3_0_0_port_p_3_0 = rootPart_0_hull_2_port_side_6_port_y_3_0.addOrReplaceChild("port_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9378F, -1.9469F, 0.0000F, 5.8755F, 3.8938F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1608F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, 0.0725F, -6.0368F, 0.0000F, 0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_7_port_y_3_1_0_port_p_3_1 = rootPart_0_hull_2_port_side_7_port_y_3_1.addOrReplaceChild("port_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9314F, -2.1219F, 0.0000F, 5.8627F, 4.2438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1057F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -2.6950F, -7.6849F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_8_port_y_4_0_0_port_p_4_0 = rootPart_0_hull_2_port_side_8_port_y_4_0.addOrReplaceChild("port_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9114F, -1.8273F, 0.0000F, 5.8228F, 3.6546F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1159F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, 0.5096F, -7.3402F, 0.0000F, 0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_9_port_y_4_1_0_port_p_4_1 = rootPart_0_hull_2_port_side_9_port_y_4_1.addOrReplaceChild("port_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9076F, -2.0023F, 0.0000F, 5.8152F, 4.0046F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0743F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -2.2470F, -8.8093F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_10_port_y_5_0_0_port_p_5_0 = rootPart_0_hull_2_port_side_10_port_y_5_0.addOrReplaceChild("port_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8831F, -1.7446F, 0.0000F, 5.7663F, 3.4892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0700F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, 0.7922F, -8.4418F, 0.0000F, 0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_11_port_y_5_1_0_port_p_5_1 = rootPart_0_hull_2_port_side_11_port_y_5_1.addOrReplaceChild("port_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8815F, -1.9196F, 0.0000F, 5.7629F, 3.8392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0434F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -2.0249F, -9.6149F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_12_port_y_6_0_0_port_p_6_0 = rootPart_0_hull_2_port_side_12_port_y_6_0.addOrReplaceChild("port_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8494F, -1.7014F, 0.0000F, 5.6987F, 3.4028F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0234F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, 0.9278F, -9.2371F, 0.0000F, 0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_13_port_y_6_1_0_port_p_6_1 = rootPart_0_hull_2_port_side_13_port_y_6_1.addOrReplaceChild("port_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8491F, -1.8764F, 0.0000F, 5.6982F, 3.7528F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0137F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -2.0173F, -9.6149F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_14_port_y_7_0_0_port_p_7_0 = rootPart_0_hull_2_port_side_14_port_y_7_0.addOrReplaceChild("port_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8494F, -1.6988F, 0.0000F, 5.6987F, 3.3977F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0201F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, 0.9304F, -9.2371F, 0.0000F, -0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_15_port_y_7_1_0_port_p_7_1 = rootPart_0_hull_2_port_side_15_port_y_7_1.addOrReplaceChild("port_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8491F, -1.8738F, 0.0000F, 5.6982F, 3.7477F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0126F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -2.2087F, -8.8093F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_16_port_y_8_0_0_port_p_8_0 = rootPart_0_hull_2_port_side_16_port_y_8_0.addOrReplaceChild("port_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8831F, -1.7319F, 0.0000F, 5.7663F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0604F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, 0.8050F, -8.4418F, 0.0000F, -0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_17_port_y_8_1_0_port_p_8_1 = rootPart_0_hull_2_port_side_17_port_y_8_1.addOrReplaceChild("port_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8815F, -1.9069F, 0.0000F, 5.7629F, 3.8137F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0402F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -2.5955F, -7.6849F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_18_port_y_9_0_0_port_p_9_0 = rootPart_0_hull_2_port_side_18_port_y_9_0.addOrReplaceChild("port_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9114F, -1.7941F, 0.0000F, 5.8228F, 3.5882F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1003F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, 0.5428F, -7.3402F, 0.0000F, -0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_19_port_y_9_1_0_port_p_9_1 = rootPart_0_hull_2_port_side_19_port_y_9_1.addOrReplaceChild("port_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9076F, -1.9691F, 0.0000F, 5.8152F, 3.9382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0690F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -3.1800F, -6.3446F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_20_port_y_10_0_0_port_p_10_0 = rootPart_0_hull_2_port_side_20_port_y_10_0.addOrReplaceChild("port_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9378F, -1.8831F, 0.0000F, 5.8755F, 3.7662F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1393F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, 0.1363F, -6.0368F, 0.0000F, -0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_21_port_y_10_1_0_port_p_10_1 = rootPart_0_hull_2_port_side_21_port_y_10_1.addOrReplaceChild("port_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9314F, -2.0581F, 0.0000F, 5.8627F, 4.1162F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0984F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -3.9638F, -4.8272F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_22_port_y_11_0_0_port_p_11_0 = rootPart_0_hull_2_port_side_22_port_y_11_0.addOrReplaceChild("port_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9630F, -1.9973F, 0.0000F, 5.9261F, 3.9945F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1775F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -0.4192F, -4.5714F, 0.0000F, -0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_23_port_y_11_1_0_port_p_11_1 = rootPart_0_hull_2_port_side_23_port_y_11_1.addOrReplaceChild("port_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9535F, -2.1723F, 0.0000F, 5.9070F, 4.3445F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1279F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -4.9481F, -3.1556F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_24_port_y_12_0_0_port_p_12_0 = rootPart_0_hull_2_port_side_24_port_y_12_0.addOrReplaceChild("port_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9875F, -2.1353F, 0.0000F, 5.9751F, 4.2707F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2147F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -1.1274F, -2.9677F, 0.0000F, -0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_25_port_y_12_1_0_port_p_12_1 = rootPart_0_hull_2_port_side_25_port_y_12_1.addOrReplaceChild("port_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9745F, -2.3103F, 0.0000F, 5.9490F, 4.6207F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1574F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -6.1340F, -1.3452F, 0.0000F, -0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_26_port_y_13_0_0_port_p_13_0 = rootPart_0_hull_2_port_side_26_port_y_13_0.addOrReplaceChild("port_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0115F, -2.2964F, 0.0000F, 5.7730F, 4.5927F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2508F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1 = rootPart_0_hull_2_port_side.addOrReplaceChild("port_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -1.9913F, -1.2418F, 0.0000F, -0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_2_port_side_27_port_y_13_1_0_port_p_13_1 = rootPart_0_hull_2_port_side_27_port_y_13_1.addOrReplaceChild("port_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9945F, -2.4714F, 0.0000F, 5.7391F, 4.9427F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1867F));
        PartDefinition rootPart_0_hull_3_starboard_side = rootPart_0_hull.addOrReplaceChild("starboard_side", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -6.7845F, 1.3452F, 0.0000F, -0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_0_stbd_y_0_0_0_stbd_p_0_0 = rootPart_0_hull_3_starboard_side_0_stbd_y_0_0.addOrReplaceChild("stbd_p_0_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7615F, -2.5132F, -1.4418F, 5.7730F, 5.0264F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2876F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_0_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -2.2081F, 1.2418F, 0.0000F, -0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_1_stbd_y_0_1_0_stbd_p_0_1 = rootPart_0_hull_3_starboard_side_1_stbd_y_0_1.addOrReplaceChild("stbd_p_0_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.7445F, -2.6882F, -1.4418F, 5.7391F, 5.3764F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1995F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -5.4150F, 3.1556F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_2_stbd_y_1_0_0_stbd_p_1_0 = rootPart_0_hull_3_starboard_side_2_stbd_y_1_0.addOrReplaceChild("stbd_p_1_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9875F, -2.2910F, -1.4500F, 5.9751F, 4.5819F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2468F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_1_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -1.2830F, 2.9677F, 0.0000F, -0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_3_stbd_y_1_1_0_stbd_p_1_1 = rootPart_0_hull_3_starboard_side_3_stbd_y_1_1.addOrReplaceChild("stbd_p_1_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9745F, -2.4660F, -1.4500F, 5.9490F, 4.9319F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1684F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -4.2775F, 4.8272F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_4_stbd_y_2_0_0_stbd_p_2_0 = rootPart_0_hull_3_starboard_side_4_stbd_y_2_0.addOrReplaceChild("stbd_p_2_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9630F, -2.1019F, -1.4500F, 5.9261F, 4.2037F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2045F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_2_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -0.5238F, 4.5714F, 0.0000F, -0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_5_stbd_y_2_1_0_stbd_p_2_1 = rootPart_0_hull_3_starboard_side_5_stbd_y_2_1.addOrReplaceChild("stbd_p_2_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9535F, -2.2769F, -1.4500F, 5.9070F, 4.5537F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1371F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -3.3713F, 6.3446F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_6_stbd_y_3_0_0_stbd_p_3_0 = rootPart_0_hull_3_starboard_side_6_stbd_y_3_0.addOrReplaceChild("stbd_p_3_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9378F, -1.9469F, -1.4500F, 5.8755F, 3.8938F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1608F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_3_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, 0.0725F, 6.0368F, 0.0000F, -0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_7_stbd_y_3_1_0_stbd_p_3_1 = rootPart_0_hull_3_starboard_side_7_stbd_y_3_1.addOrReplaceChild("stbd_p_3_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9314F, -2.1219F, -1.4500F, 5.8627F, 4.2438F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1057F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -2.6950F, 7.6849F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_8_stbd_y_4_0_0_stbd_p_4_0 = rootPart_0_hull_3_starboard_side_8_stbd_y_4_0.addOrReplaceChild("stbd_p_4_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9114F, -1.8273F, -1.4500F, 5.8228F, 3.6546F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1159F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_4_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, 0.5096F, 7.3402F, 0.0000F, -0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_9_stbd_y_4_1_0_stbd_p_4_1 = rootPart_0_hull_3_starboard_side_9_stbd_y_4_1.addOrReplaceChild("stbd_p_4_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9076F, -2.0023F, -1.4500F, 5.8152F, 4.0046F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0743F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -2.2470F, 8.8093F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_10_stbd_y_5_0_0_stbd_p_5_0 = rootPart_0_hull_3_starboard_side_10_stbd_y_5_0.addOrReplaceChild("stbd_p_5_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8831F, -1.7446F, -1.4500F, 5.7663F, 3.4892F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0700F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_5_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, 0.7922F, 8.4418F, 0.0000F, -0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_11_stbd_y_5_1_0_stbd_p_5_1 = rootPart_0_hull_3_starboard_side_11_stbd_y_5_1.addOrReplaceChild("stbd_p_5_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8815F, -1.9196F, -1.4500F, 5.7629F, 3.8392F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0434F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -2.0249F, 9.6149F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_12_stbd_y_6_0_0_stbd_p_6_0 = rootPart_0_hull_3_starboard_side_12_stbd_y_6_0.addOrReplaceChild("stbd_p_6_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8494F, -1.7014F, -1.4500F, 5.6987F, 3.4028F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0234F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_6_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, 0.9278F, 9.2371F, 0.0000F, -0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_13_stbd_y_6_1_0_stbd_p_6_1 = rootPart_0_hull_3_starboard_side_13_stbd_y_6_1.addOrReplaceChild("stbd_p_6_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8491F, -1.8764F, -1.4500F, 5.6982F, 3.7528F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0137F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_0", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -2.0173F, 9.6149F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_14_stbd_y_7_0_0_stbd_p_7_0 = rootPart_0_hull_3_starboard_side_14_stbd_y_7_0.addOrReplaceChild("stbd_p_7_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8494F, -1.6988F, -1.4500F, 5.6987F, 3.3977F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0201F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_7_1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, 0.9304F, 9.2371F, 0.0000F, 0.1286F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_15_stbd_y_7_1_0_stbd_p_7_1 = rootPart_0_hull_3_starboard_side_15_stbd_y_7_1.addOrReplaceChild("stbd_p_7_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8491F, -1.8738F, -1.4500F, 5.6982F, 3.7477F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0126F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_0", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -2.2087F, 8.8093F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_16_stbd_y_8_0_0_stbd_p_8_0 = rootPart_0_hull_3_starboard_side_16_stbd_y_8_0.addOrReplaceChild("stbd_p_8_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8831F, -1.7319F, -1.4500F, 5.7663F, 3.4637F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0604F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_8_1", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, 0.8050F, 8.4418F, 0.0000F, 0.2089F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_17_stbd_y_8_1_0_stbd_p_8_1 = rootPart_0_hull_3_starboard_side_17_stbd_y_8_1.addOrReplaceChild("stbd_p_8_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.8815F, -1.9069F, -1.4500F, 5.7629F, 3.8137F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0402F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_0", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -2.5955F, 7.6849F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_18_stbd_y_9_0_0_stbd_p_9_0 = rootPart_0_hull_3_starboard_side_18_stbd_y_9_0.addOrReplaceChild("stbd_p_9_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9114F, -1.7941F, -1.4500F, 5.8228F, 3.5882F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1003F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_9_1", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, 0.5428F, 7.3402F, 0.0000F, 0.2552F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_19_stbd_y_9_1_0_stbd_p_9_1 = rootPart_0_hull_3_starboard_side_19_stbd_y_9_1.addOrReplaceChild("stbd_p_9_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9076F, -1.9691F, -1.4500F, 5.8152F, 3.9382F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0690F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_0", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -3.1800F, 6.3446F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_20_stbd_y_10_0_0_stbd_p_10_0 = rootPart_0_hull_3_starboard_side_20_stbd_y_10_0.addOrReplaceChild("stbd_p_10_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9378F, -1.8831F, -1.4500F, 5.8755F, 3.7662F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1393F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_10_1", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, 0.1363F, 6.0368F, 0.0000F, 0.2902F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_21_stbd_y_10_1_0_stbd_p_10_1 = rootPart_0_hull_3_starboard_side_21_stbd_y_10_1.addOrReplaceChild("stbd_p_10_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9314F, -2.0581F, -1.4500F, 5.8627F, 4.1162F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0984F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_0", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -3.9638F, 4.8272F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_22_stbd_y_11_0_0_stbd_p_11_0 = rootPart_0_hull_3_starboard_side_22_stbd_y_11_0.addOrReplaceChild("stbd_p_11_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9630F, -1.9973F, -1.4500F, 5.9261F, 3.9945F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1775F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_11_1", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -0.4192F, 4.5714F, 0.0000F, 0.3191F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_23_stbd_y_11_1_0_stbd_p_11_1 = rootPart_0_hull_3_starboard_side_23_stbd_y_11_1.addOrReplaceChild("stbd_p_11_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9535F, -2.1723F, -1.4500F, 5.9070F, 4.3445F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1279F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_0", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -4.9481F, 3.1556F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_24_stbd_y_12_0_0_stbd_p_12_0 = rootPart_0_hull_3_starboard_side_24_stbd_y_12_0.addOrReplaceChild("stbd_p_12_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9875F, -2.1353F, -1.4500F, 5.9751F, 4.2707F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2147F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_12_1", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -1.1274F, 2.9677F, 0.0000F, 0.3438F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_25_stbd_y_12_1_0_stbd_p_12_1 = rootPart_0_hull_3_starboard_side_25_stbd_y_12_1.addOrReplaceChild("stbd_p_12_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9745F, -2.3103F, -1.4500F, 5.9490F, 4.6207F, 1.4500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1574F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_0", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -6.1340F, 1.3452F, 0.0000F, 0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_26_stbd_y_13_0_0_stbd_p_13_0 = rootPart_0_hull_3_starboard_side_26_stbd_y_13_0.addOrReplaceChild("stbd_p_13_0", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0115F, -2.2964F, -1.4418F, 5.7730F, 4.5927F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2508F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1 = rootPart_0_hull_3_starboard_side.addOrReplaceChild("stbd_y_13_1", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -1.9913F, 1.2418F, 0.0000F, 0.3656F, 0.0000F));
        PartDefinition rootPart_0_hull_3_starboard_side_27_stbd_y_13_1_0_stbd_p_13_1 = rootPart_0_hull_3_starboard_side_27_stbd_y_13_1.addOrReplaceChild("stbd_p_13_1", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-2.9945F, -2.4714F, -1.4418F, 5.7391F, 4.9427F, 1.4418F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1867F));
        PartDefinition rootPart_0_hull_4_bow = rootPart_0_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-33.9154F, -10.7600F, -2.2000F, 2.8000F, 11.2800F, 4.5500F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_4_bow_0_bow_nose_grp = rootPart_0_hull_4_bow.addOrReplaceChild("bow_nose_grp", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-2.8000F, -1.0000F, -1.2960F, 3.4000F, 2.0000F, 2.5920F)
            .texOffs(0, 36).addBox(-3.4000F, -2.2000F, -1.1000F, 1.6000F, 8.1216F, 2.2000F), PartPose.offsetAndRotation(-33.8154F, -9.8600F, 0.0000F, 0.0000F, 0.0000F, -0.2000F));
        PartDefinition rootPart_0_hull_5_stern = rootPart_0_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(0, 0).addBox(31.4154F, -9.6600F, -2.1000F, 2.4000F, 10.2800F, 4.3500F)
            .texOffs(64, 0).addBox(32.8154F, -9.6600F, -1.4280F, 2.4000F, 2.0000F, 2.8560F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_6_ribs = rootPart_0_hull.addOrReplaceChild("ribs", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-26.1264F, -0.8421F, -1.4086F, 1.0000F, 0.8500F, 2.9672F)
            .texOffs(0, 36).addBox(-16.8077F, 0.1694F, -4.6160F, 1.0000F, 0.8500F, 9.3819F)
            .texOffs(0, 36).addBox(-7.4890F, 0.6869F, -7.2229F, 1.0000F, 0.8500F, 7.3729F)
            .texOffs(0, 36).addBox(-7.4890F, 0.6869F, 0.0000F, 1.0000F, 0.8500F, 7.3729F)
            .texOffs(0, 36).addBox(1.8297F, 0.7792F, -8.2108F, 1.0000F, 0.8500F, 8.3608F)
            .texOffs(0, 36).addBox(1.8297F, 0.7792F, 0.0000F, 1.0000F, 0.8500F, 8.3608F)
            .texOffs(0, 36).addBox(11.1484F, 0.4869F, -6.0075F, 1.0000F, 0.8500F, 12.1651F)
            .texOffs(0, 36).addBox(20.4670F, -0.2720F, -3.0767F, 1.0000F, 0.8500F, 6.3035F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale = rootPart_0_hull.addOrReplaceChild("gunwale", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -9.9978F, 1.6452F, 0.0000F, -0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_0_gun_sy_0_0_gun_sp_0 = rootPart_0_hull_7_gunwale_0_gun_sy_0.addOrReplaceChild("gun_sp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1615F, -0.7500F, -2.0500F, 6.3230F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3307F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_0", CubeListBuilder.create(), PartPose.offsetAndRotation(-30.2857F, -9.9978F, -1.6452F, 0.0000F, 0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_1_gun_py_0_0_gun_pp_0 = rootPart_0_hull_7_gunwale_1_gun_py_0.addOrReplaceChild("gun_pp_0", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1615F, -0.7500F, 0.0000F, 6.3230F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.3307F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -8.4059F, 3.4556F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_2_gun_sy_1_0_gun_sp_1 = rootPart_0_hull_7_gunwale_2_gun_sy_1.addOrReplaceChild("gun_sp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1375F, -0.7500F, -2.0500F, 6.2751F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2853F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -8.4059F, -3.4556F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_3_gun_py_1_0_gun_pp_1 = rootPart_0_hull_7_gunwale_3_gun_py_1.addOrReplaceChild("gun_pp_1", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1375F, -0.7500F, 0.0000F, 6.2751F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2853F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -7.3059F, 3.5756F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_4_trim_sy_1_0_trim_sp_1 = rootPart_0_hull_7_gunwale_4_trim_sy_1.addOrReplaceChild("trim_sp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2388F, -0.4500F, -0.5000F, 4.4776F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2853F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_1", CubeListBuilder.create(), PartPose.offsetAndRotation(-25.6264F, -7.3059F, -3.5756F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_5_trim_py_1_0_trim_pp_1 = rootPart_0_hull_7_gunwale_5_trim_py_1.addOrReplaceChild("trim_pp_1", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2388F, -0.4500F, 0.0000F, 4.4776F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2853F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -7.0794F, 5.1272F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_6_gun_sy_2_0_gun_sp_2 = rootPart_0_hull_7_gunwale_6_gun_sy_2.addOrReplaceChild("gun_sp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1130F, -0.7500F, -2.0500F, 6.2261F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2378F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -7.0794F, -5.1272F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_7_gun_py_2_0_gun_pp_2 = rootPart_0_hull_7_gunwale_7_gun_py_2.addOrReplaceChild("gun_pp_2", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1130F, -0.7500F, 0.0000F, 6.2261F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2378F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -5.9794F, 5.2472F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_8_trim_sy_2_0_trim_sp_2 = rootPart_0_hull_7_gunwale_8_trim_sy_2.addOrReplaceChild("trim_sp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2167F, -0.4500F, -0.5000F, 4.4335F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2378F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_2", CubeListBuilder.create(), PartPose.offsetAndRotation(-20.9670F, -5.9794F, -5.2472F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_9_trim_py_2_0_trim_pp_2 = rootPart_0_hull_7_gunwale_9_trim_py_2.addOrReplaceChild("trim_pp_2", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2167F, -0.4500F, 0.0000F, 4.4335F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.2378F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -6.0182F, 6.6446F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_10_gun_sy_3_0_gun_sp_3 = rootPart_0_hull_7_gunwale_10_gun_sy_3.addOrReplaceChild("gun_sp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0878F, -0.7500F, -2.0500F, 6.1755F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1882F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -6.0182F, -6.6446F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_11_gun_py_3_0_gun_pp_3 = rootPart_0_hull_7_gunwale_11_gun_py_3.addOrReplaceChild("gun_pp_3", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0878F, -0.7500F, 0.0000F, 6.1755F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1882F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -4.9182F, 6.7646F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_12_trim_sy_3_0_trim_sp_3 = rootPart_0_hull_7_gunwale_12_trim_sy_3.addOrReplaceChild("trim_sp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1940F, -0.4500F, -0.5000F, 4.3880F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1882F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_3", CubeListBuilder.create(), PartPose.offsetAndRotation(-16.3077F, -4.9182F, -6.7646F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_13_trim_py_3_0_trim_pp_3 = rootPart_0_hull_7_gunwale_13_trim_py_3.addOrReplaceChild("trim_pp_3", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1940F, -0.4500F, 0.0000F, 4.3880F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1882F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -5.2222F, 7.9849F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_14_gun_sy_4_0_gun_sp_4 = rootPart_0_hull_7_gunwale_14_gun_sy_4.addOrReplaceChild("gun_sp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0614F, -0.7500F, -2.0500F, 6.1228F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1367F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -5.2222F, -7.9849F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_15_gun_py_4_0_gun_pp_4 = rootPart_0_hull_7_gunwale_15_gun_py_4.addOrReplaceChild("gun_pp_4", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0614F, -0.7500F, 0.0000F, 6.1228F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1367F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -4.1222F, 8.1049F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_16_trim_sy_4_0_trim_sp_4 = rootPart_0_hull_7_gunwale_16_trim_sy_4.addOrReplaceChild("trim_sp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1703F, -0.4500F, -0.5000F, 4.3405F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1367F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_4", CubeListBuilder.create(), PartPose.offsetAndRotation(-11.6484F, -4.1222F, -8.1049F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_17_trim_py_4_0_trim_pp_4 = rootPart_0_hull_7_gunwale_17_trim_py_4.addOrReplaceChild("trim_pp_4", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1703F, -0.4500F, 0.0000F, 4.3405F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.1367F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -4.6916F, 9.1093F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_18_gun_sy_5_0_gun_sp_5 = rootPart_0_hull_7_gunwale_18_gun_sy_5.addOrReplaceChild("gun_sp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0331F, -0.7500F, -2.0500F, 6.0663F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -4.6916F, -9.1093F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_19_gun_py_5_0_gun_pp_5 = rootPart_0_hull_7_gunwale_19_gun_py_5.addOrReplaceChild("gun_pp_5", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0331F, -0.7500F, 0.0000F, 6.0663F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -3.5916F, 9.2293F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_20_trim_sy_5_0_trim_sp_5 = rootPart_0_hull_7_gunwale_20_trim_sy_5.addOrReplaceChild("trim_sp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1448F, -0.4500F, -0.5000F, 4.2896F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_5", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.9890F, -3.5916F, -9.2293F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_21_trim_py_5_0_trim_pp_5 = rootPart_0_hull_7_gunwale_21_trim_py_5.addOrReplaceChild("trim_pp_5", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1448F, -0.4500F, 0.0000F, 4.2896F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0833F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -4.4263F, 9.9149F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_22_gun_sy_6_0_gun_sp_6 = rootPart_0_hull_7_gunwale_22_gun_sy_6.addOrReplaceChild("gun_sp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9994F, -0.7500F, -2.0500F, 5.9987F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0282F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -4.4263F, -9.9149F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_23_gun_py_6_0_gun_pp_6 = rootPart_0_hull_7_gunwale_23_gun_py_6.addOrReplaceChild("gun_pp_6", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9994F, -0.7500F, 0.0000F, 5.9987F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0282F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -3.3263F, 10.0349F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_24_trim_sy_6_0_trim_sp_6 = rootPart_0_hull_7_gunwale_24_trim_sy_6.addOrReplaceChild("trim_sp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1144F, -0.4500F, -0.5000F, 4.2289F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0282F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_6", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3297F, -3.3263F, -10.0349F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_25_trim_py_6_0_trim_pp_6 = rootPart_0_hull_7_gunwale_25_trim_py_6.addOrReplaceChild("trim_pp_6", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1144F, -0.4500F, 0.0000F, 4.2289F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0282F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -4.4161F, 9.9149F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_26_gun_sy_7_0_gun_sp_7 = rootPart_0_hull_7_gunwale_26_gun_sy_7.addOrReplaceChild("gun_sp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9994F, -0.7500F, -2.0500F, 5.9987F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -4.4161F, -9.9149F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_27_gun_py_7_0_gun_pp_7 = rootPart_0_hull_7_gunwale_27_gun_py_7.addOrReplaceChild("gun_pp_7", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-2.9994F, -0.7500F, 0.0000F, 5.9987F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -3.3161F, 10.0349F, 0.0000F, 0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_28_trim_sy_7_0_trim_sp_7 = rootPart_0_hull_7_gunwale_28_trim_sy_7.addOrReplaceChild("trim_sp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1144F, -0.4500F, -0.5000F, 4.2289F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_7", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3297F, -3.3161F, -10.0349F, 0.0000F, -0.1296F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_29_trim_py_7_0_trim_pp_7 = rootPart_0_hull_7_gunwale_29_trim_py_7.addOrReplaceChild("trim_pp_7", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1144F, -0.4500F, 0.0000F, 4.2289F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0239F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -4.6406F, 9.1093F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_30_gun_sy_8_0_gun_sp_8 = rootPart_0_hull_7_gunwale_30_gun_sy_8.addOrReplaceChild("gun_sp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0331F, -0.7500F, -2.0500F, 6.0663F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -4.6406F, -9.1093F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_31_gun_py_8_0_gun_pp_8 = rootPart_0_hull_7_gunwale_31_gun_py_8.addOrReplaceChild("gun_pp_8", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0331F, -0.7500F, 0.0000F, 6.0663F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -3.5406F, 9.2293F, 0.0000F, 0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_32_trim_sy_8_0_trim_sp_8 = rootPart_0_hull_7_gunwale_32_trim_sy_8.addOrReplaceChild("trim_sp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1448F, -0.4500F, -0.5000F, 4.2896F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_8", CubeListBuilder.create(), PartPose.offsetAndRotation(6.9890F, -3.5406F, -9.2293F, 0.0000F, -0.2122F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_33_trim_py_8_0_trim_pp_8 = rootPart_0_hull_7_gunwale_33_trim_py_8.addOrReplaceChild("trim_pp_8", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1448F, -0.4500F, 0.0000F, 4.2896F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.0705F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -5.0896F, 7.9849F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_34_gun_sy_9_0_gun_sp_9 = rootPart_0_hull_7_gunwale_34_gun_sy_9.addOrReplaceChild("gun_sp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0614F, -0.7500F, -2.0500F, 6.1228F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1158F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -5.0896F, -7.9849F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_35_gun_py_9_0_gun_pp_9 = rootPart_0_hull_7_gunwale_35_gun_py_9.addOrReplaceChild("gun_pp_9", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0614F, -0.7500F, 0.0000F, 6.1228F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1158F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -3.9896F, 8.1049F, 0.0000F, 0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_36_trim_sy_9_0_trim_sp_9 = rootPart_0_hull_7_gunwale_36_trim_sy_9.addOrReplaceChild("trim_sp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1703F, -0.4500F, -0.5000F, 4.3405F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1158F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_9", CubeListBuilder.create(), PartPose.offsetAndRotation(11.6484F, -3.9896F, -8.1049F, 0.0000F, -0.2611F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_37_trim_py_9_0_trim_pp_9 = rootPart_0_hull_7_gunwale_37_trim_py_9.addOrReplaceChild("trim_pp_9", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1703F, -0.4500F, 0.0000F, 4.3405F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1158F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -5.7631F, 6.6446F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_38_gun_sy_10_0_gun_sp_10 = rootPart_0_hull_7_gunwale_38_gun_sy_10.addOrReplaceChild("gun_sp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0878F, -0.7500F, -2.0500F, 6.1755F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1598F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -5.7631F, -6.6446F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_39_gun_py_10_0_gun_pp_10 = rootPart_0_hull_7_gunwale_39_gun_py_10.addOrReplaceChild("gun_pp_10", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.0878F, -0.7500F, 0.0000F, 6.1755F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1598F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -4.6631F, 6.7646F, 0.0000F, 0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_40_trim_sy_10_0_trim_sp_10 = rootPart_0_hull_7_gunwale_40_trim_sy_10.addOrReplaceChild("trim_sp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1940F, -0.4500F, -0.5000F, 4.3880F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1598F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_10", CubeListBuilder.create(), PartPose.offsetAndRotation(16.3077F, -4.6631F, -6.7646F, 0.0000F, -0.2989F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_41_trim_py_10_0_trim_pp_10 = rootPart_0_hull_7_gunwale_41_trim_py_10.addOrReplaceChild("trim_pp_10", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.1940F, -0.4500F, 0.0000F, 4.3880F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.1598F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -6.6610F, 5.1272F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_42_gun_sy_11_0_gun_sp_11 = rootPart_0_hull_7_gunwale_42_gun_sy_11.addOrReplaceChild("gun_sp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1130F, -0.7500F, -2.0500F, 6.2261F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2023F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -6.6610F, -5.1272F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_43_gun_py_11_0_gun_pp_11 = rootPart_0_hull_7_gunwale_43_gun_py_11.addOrReplaceChild("gun_pp_11", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1130F, -0.7500F, 0.0000F, 6.2261F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2023F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -5.5610F, 5.2472F, 0.0000F, 0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_44_trim_sy_11_0_trim_sp_11 = rootPart_0_hull_7_gunwale_44_trim_sy_11.addOrReplaceChild("trim_sp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2167F, -0.4500F, -0.5000F, 4.4335F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2023F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_11", CubeListBuilder.create(), PartPose.offsetAndRotation(20.9670F, -5.5610F, -5.2472F, 0.0000F, -0.3306F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_45_trim_py_11_0_trim_pp_11 = rootPart_0_hull_7_gunwale_45_trim_py_11.addOrReplaceChild("trim_pp_11", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2167F, -0.4500F, 0.0000F, 4.4335F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2023F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -7.7835F, 3.4556F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_46_gun_sy_12_0_gun_sp_12 = rootPart_0_hull_7_gunwale_46_gun_sy_12.addOrReplaceChild("gun_sp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1375F, -0.7500F, -2.0500F, 6.2751F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2433F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -7.7835F, -3.4556F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_47_gun_py_12_0_gun_pp_12 = rootPart_0_hull_7_gunwale_47_gun_py_12.addOrReplaceChild("gun_pp_12", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1375F, -0.7500F, 0.0000F, 6.2751F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2433F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_sy_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -6.6835F, 3.5756F, 0.0000F, 0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_48_trim_sy_12_0_trim_sp_12 = rootPart_0_hull_7_gunwale_48_trim_sy_12.addOrReplaceChild("trim_sp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2388F, -0.4500F, -0.5000F, 4.4776F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2433F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12 = rootPart_0_hull_7_gunwale.addOrReplaceChild("trim_py_12", CubeListBuilder.create(), PartPose.offsetAndRotation(25.6264F, -6.6835F, -3.5756F, 0.0000F, -0.3582F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_49_trim_py_12_0_trim_pp_12 = rootPart_0_hull_7_gunwale_49_trim_py_12.addOrReplaceChild("trim_pp_12", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-2.2388F, -0.4500F, 0.0000F, 4.4776F, 0.9500F, 0.5000F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2433F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_sy_13", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -9.1304F, 1.6452F, 0.0000F, 0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_50_gun_sy_13_0_gun_sp_13 = rootPart_0_hull_7_gunwale_50_gun_sy_13.addOrReplaceChild("gun_sp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1615F, -0.7500F, -2.0500F, 6.3230F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2827F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13 = rootPart_0_hull_7_gunwale.addOrReplaceChild("gun_py_13", CubeListBuilder.create(), PartPose.offsetAndRotation(30.2857F, -9.1304F, -1.6452F, 0.0000F, -0.3829F, 0.0000F));
        PartDefinition rootPart_0_hull_7_gunwale_51_gun_py_13_0_gun_pp_13 = rootPart_0_hull_7_gunwale_51_gun_py_13.addOrReplaceChild("gun_pp_13", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-3.1615F, -0.7500F, 0.0000F, 6.3230F, 1.6500F, 2.0500F), PartPose.offsetAndRotation(0.0000F, 0.0000F, 0.0000F, 0.0000F, 0.0000F, -0.2827F));
        PartDefinition rootPart_1_deck = rootPart.addOrReplaceChild("deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_0_main_deck = rootPart_1_deck.addOrReplaceChild("main_deck", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-25.4400F, -0.7000F, -3.6591F, 7.6186F, 1.3500F, 7.4682F)
            .texOffs(64, 0).addBox(-18.1714F, -0.7000F, -5.9242F, 7.6186F, 1.3500F, 11.9983F)
            .texOffs(64, 0).addBox(-10.9029F, -0.7000F, -7.7652F, 7.6186F, 1.3500F, 7.9152F)
            .texOffs(64, 0).addBox(-10.9029F, -0.7000F, 0.0000F, 7.6186F, 1.3500F, 7.9152F)
            .texOffs(64, 0).addBox(-3.6343F, -0.7000F, -8.8885F, 7.6186F, 1.3500F, 9.0385F)
            .texOffs(64, 0).addBox(-3.6343F, -0.7000F, 0.0000F, 7.6186F, 1.3500F, 9.0385F)
            .texOffs(64, 0).addBox(3.6343F, -0.7000F, -7.7652F, 7.6186F, 1.3500F, 7.9152F)
            .texOffs(64, 0).addBox(3.6343F, -0.7000F, 0.0000F, 7.6186F, 1.3500F, 7.9152F)
            .texOffs(64, 0).addBox(10.9029F, -0.7000F, -5.9242F, 7.6186F, 1.3500F, 11.9983F)
            .texOffs(64, 0).addBox(18.1714F, -0.7000F, -3.6591F, 7.6186F, 1.3500F, 7.4682F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_1_raised_deck = rootPart_1_deck.addOrReplaceChild("raised_deck", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_1_deck_2_cargo_area = rootPart_1_deck.addOrReplaceChild("cargo_area", CubeListBuilder.create()
            .texOffs(0, 36).addBox(-6.0000F, -1.3000F, -4.0062F, 12.0000F, 0.7000F, 8.0123F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating = rootPart.addOrReplaceChild("seating", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_0_seat_0 = rootPart_2_seating.addOrReplaceChild("seat_0", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-19.1123F, -2.4480F, -4.8106F, 3.0000F, 1.0000F, 9.7712F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_1_seat_1 = rootPart_2_seating.addOrReplaceChild("seat_1", CubeListBuilder.create()
            .texOffs(64, 0).addBox(-7.3708F, -2.4480F, -7.8555F, 3.0000F, 1.0000F, 8.0055F)
            .texOffs(64, 0).addBox(-7.3708F, -2.4480F, 0.0000F, 3.0000F, 1.0000F, 8.0055F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_2_seat_2 = rootPart_2_seating.addOrReplaceChild("seat_2", CubeListBuilder.create()
            .texOffs(64, 0).addBox(4.3708F, -2.4480F, -7.8555F, 3.0000F, 1.0000F, 8.0055F)
            .texOffs(64, 0).addBox(4.3708F, -2.4480F, 0.0000F, 3.0000F, 1.0000F, 8.0055F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_2_seating_3_seat_3 = rootPart_2_seating.addOrReplaceChild("seat_3", CubeListBuilder.create()
            .texOffs(64, 0).addBox(16.1123F, -2.4480F, -4.8106F, 3.0000F, 1.0000F, 9.7712F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion = rootPart.addOrReplaceChild("propulsion", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_0_row_L_1 = rootPart_3_propulsion.addOrReplaceChild("row_L_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-14.3508F, -5.8184F, -7.8772F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_1_row_R_1 = rootPart_3_propulsion.addOrReplaceChild("row_R_1", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(-14.3508F, -5.8184F, 7.8772F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_2_row_L_2 = rootPart_3_propulsion.addOrReplaceChild("row_L_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, -9.5000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, -16.0000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(14.3508F, -5.6248F, -7.8772F, 0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_3_propulsion_3_row_R_2 = rootPart_3_propulsion.addOrReplaceChild("row_R_2", CubeListBuilder.create()
            .texOffs(48, 36).addBox(-0.5000F, -0.5000F, 0.0000F, 1.0000F, 1.0000F, 9.5000F)
            .texOffs(48, 36).addBox(-1.4000F, -0.6000F, 9.5000F, 2.8000F, 1.2000F, 6.5000F), PartPose.offsetAndRotation(14.3508F, -5.6248F, 7.8772F, -0.2618F, 0.0000F, 0.0000F));
        PartDefinition rootPart_4_rigging = rootPart.addOrReplaceChild("rigging", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_5_canopy = rootPart.addOrReplaceChild("canopy", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo = rootPart.addOrReplaceChild("cargo", CubeListBuilder.create(), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        PartDefinition rootPart_6_cargo_0_chest_1 = rootPart_6_cargo.addOrReplaceChild("chest_1", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(-5.8708F, -0.7000F, -1.4000F));
        PartDefinition rootPart_6_cargo_1_chest_2 = rootPart_6_cargo.addOrReplaceChild("chest_2", CubeListBuilder.create()
            .texOffs(96, 80).addBox(-2.4000F, -3.6000F, -1.8000F, 4.2000F, 3.6000F, 3.8000F)
            .texOffs(98, 82).addBox(1.8000F, -2.5000F, -1.4000F, 3.4000F, 2.5000F, 3.0000F), PartPose.offset(5.2185F, -0.7000F, 1.4000F));
        PartDefinition rootPart_7_decoration = rootPart.addOrReplaceChild("decoration", CubeListBuilder.create()
            .texOffs(0, 96).addBox(-37.0154F, -13.0600F, -1.3000F, 2.2000F, 2.2000F, 2.6000F), PartPose.offset(0.0000F, 0.0000F, 0.0000F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
