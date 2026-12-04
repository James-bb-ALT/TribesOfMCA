package dev.arandu.culturalships.client.model;

import com.talhanation.smallships.client.model.ShipModel;
import com.talhanation.smallships.world.entity.ship.abilities.Paddleable;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import net.minecraft.client.model.geom.ModelPart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared hierarchical runtime ShipModel driving rudder deflection, progressive cargo visibility,
 * and Paddleable oar strokes across all Cultural Ships hulls.
 */
public abstract class CulturalShipModelBase extends ShipModel<CulturalShipEntity> {
    private final ModelPart root;
    @Nullable
    private final ModelPart rudder;
    private final List<ModelPart> leftPaddles = new ArrayList<>();
    private final List<ModelPart> rightPaddles = new ArrayList<>();
    private final List<ModelPart> cargoStages = new ArrayList<>();

    protected CulturalShipModelBase(ModelPart rootNode, String rootName) {
        this.root = rootNode.getChild(rootName);
        ModelPart propulsion = optionalChild(this.root, "propulsion");
        this.rudder = propulsion != null ? optionalChild(propulsion, "rudder") : optionalChild(this.root, "steer");

        if (propulsion != null) {
            for (int i = 1; i <= 12; i++) {
                ModelPart left = optionalChild(propulsion, "row_L_" + i);
                if (left != null) {
                    this.leftPaddles.add(left);
                }
                ModelPart right = optionalChild(propulsion, "row_R_" + i);
                if (right != null) {
                    this.rightPaddles.add(right);
                }
            }
        }

        ModelPart cargo = optionalChild(this.root, "cargo");
        if (cargo != null) {
            for (int i = 1; i <= 4; i++) {
                ModelPart stage = optionalChild(cargo, "chest_" + i);
                if (stage != null) {
                    this.cargoStages.add(stage);
                }
            }
        }
    }

    @Nullable
    protected static ModelPart optionalChild(ModelPart parent, String name) {
        try {
            return parent.getChild(name);
        } catch (RuntimeException missing) {
            return null;
        }
    }

    @Override
    public void setupAnim(@NotNull CulturalShipEntity ship, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        int fill = ship.getInvFillState();
        int[] thresholds = { 1, 25, 55, 85 };
        for (int i = 0; i < this.cargoStages.size(); i++) {
            this.cargoStages.get(i).visible = fill >= thresholds[Math.min(i, thresholds.length - 1)];
        }

        if (this.rudder != null) {
            this.rudder.yRot = -ship.getRotSpeed() * 0.25F;
        }

        if (ship instanceof Paddleable paddleable) {
            for (ModelPart left : this.leftPaddles) {
                paddleable.animatePaddle(Paddleable.PaddleSide.LEFT, left, limbSwing);
            }
            for (ModelPart right : this.rightPaddles) {
                paddleable.animatePaddle(Paddleable.PaddleSide.RIGHT, right, limbSwing);
            }
        }
    }

    @Override
    @NotNull
    public ModelPart root() {
        return this.root;
    }
}
