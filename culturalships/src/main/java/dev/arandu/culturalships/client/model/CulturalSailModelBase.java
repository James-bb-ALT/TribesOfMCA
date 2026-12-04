package dev.arandu.culturalships.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.talhanation.smallships.client.model.sail.SailModel;
import com.talhanation.smallships.world.entity.ship.Ship;
import net.minecraft.client.model.geom.ModelPart;
import org.jetbrains.annotations.NotNull;

/**
 * Shared SailModel base delegating 4-stage sail reefing/furling cleanly to Small Ships' showSail().
 */
public abstract class CulturalSailModelBase extends SailModel {
    private final ModelPart root;
    private final ModelPart sail0;
    private final ModelPart sail1;
    private final ModelPart sail2;
    private final ModelPart sail3;
    private final ModelPart sail4;
    private final ModelPart sail1Bottom;
    private final ModelPart sail2Bottom;
    private final ModelPart sail3Bottom;

    protected CulturalSailModelBase(ModelPart rootLayer, String rootName) {
        this.root = rootLayer.getChild(rootName);
        this.sail0 = this.root.getChild("sail_0");
        this.sail1 = this.root.getChild("sail_1");
        this.sail2 = this.root.getChild("sail_2");
        this.sail3 = this.root.getChild("sail_3");
        this.sail4 = this.root.getChild("sail_4");
        this.sail1Bottom = this.sail1.getChild("sail_1_bottom");
        this.sail2Bottom = this.sail2.getChild("sail_2_bottom");
        this.sail3Bottom = this.sail3.getChild("sail_3_bottom");
    }

    @Override
    public void setupAnim(@NotNull Ship ship, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        int state = ship.<Byte>getData(Ship.SAIL_STATE);
        showSail(state, this.sail0, this.sail1, this.sail2, this.sail3, this.sail4, this.sail1Bottom, this.sail2Bottom, this.sail3Bottom);
    }

    @Override
    public void renderToBuffer(@NotNull PoseStack poseStack, @NotNull VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
