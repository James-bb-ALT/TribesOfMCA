package dev.arandu.culturalships.client;

import dev.arandu.culturalships.entity.CulturalShipEntity;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

/**
 * Extends vanilla VillagerModel so villagers riding seated canoe/longship benches
 * bend their legs forward and tuck their tunic hem cleanly rather than standing stiffly.
 */
public class CulturalSittingVillagerModel<T extends Entity> extends VillagerModel<T> {
    private static final float SEATED_THIGH_XROT = -1.4137167F;
    private static final float SEATED_THIGH_YROT = 0.20F;

    private final ModelPart rightLegPart;
    private final ModelPart leftLegPart;
    private final ModelPart jacketPart;

    public CulturalSittingVillagerModel(ModelPart rootNode) {
        super(rootNode);
        this.rightLegPart = rootNode.getChild("right_leg");
        this.leftLegPart = rootNode.getChild("left_leg");
        this.jacketPart = rootNode.getChild("body").getChild("jacket");
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);

        boolean sittingOnVessel = entity != null
            && entity.isPassenger()
            && entity.getVehicle() instanceof CulturalShipEntity ship
            && ship.shouldOccupantSit(entity);

        if (sittingOnVessel) {
            this.rightLegPart.xRot = SEATED_THIGH_XROT;
            this.leftLegPart.xRot = SEATED_THIGH_XROT;
            this.rightLegPart.yRot = SEATED_THIGH_YROT;
            this.leftLegPart.yRot = -SEATED_THIGH_YROT;
            this.rightLegPart.zRot = 0.05F;
            this.leftLegPart.zRot = -0.05F;
            this.jacketPart.yScale = 0.62F;
        } else {
            this.rightLegPart.zRot = 0.0F;
            this.leftLegPart.zRot = 0.0F;
            this.jacketPart.yScale = 1.0F;
        }
    }
}
