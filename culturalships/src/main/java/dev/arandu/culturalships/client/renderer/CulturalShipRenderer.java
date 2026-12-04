package dev.arandu.culturalships.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.talhanation.smallships.client.model.ShipModel;
import com.talhanation.smallships.client.renderer.entity.ShipRenderer;
import com.talhanation.smallships.world.entity.ship.ModBoatTypes;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import dev.arandu.culturalships.registry.CulturalShipCatalog;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat.Type;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

/**
 * ShipRenderer subclass binding original Cultural Ships textures and models per wood variant.
 */
public class CulturalShipRenderer extends ShipRenderer<CulturalShipEntity> {
    private static final ThreadLocal<String> PENDING_SHIP_ID = new ThreadLocal<>();
    private static final ThreadLocal<ModelLayerLocation> PENDING_LAYER = new ThreadLocal<>();
    private static final ThreadLocal<Function<ModelPart, ShipModel<CulturalShipEntity>>> PENDING_FACTORY = new ThreadLocal<>();

    public CulturalShipRenderer(
        Context context,
        String shipId,
        ModelLayerLocation layerLocation,
        Function<ModelPart, ShipModel<CulturalShipEntity>> modelFactory
    ) {
        super(captureInitState(context, shipId, layerLocation, modelFactory));
        PENDING_SHIP_ID.remove();
        PENDING_LAYER.remove();
        PENDING_FACTORY.remove();
    }

    private static Context captureInitState(
        Context context,
        String shipId,
        ModelLayerLocation layerLocation,
        Function<ModelPart, ShipModel<CulturalShipEntity>> modelFactory
    ) {
        // ShipRenderer calls createBoatModel & getTextureLocation during super() construction.
        PENDING_SHIP_ID.set(shipId);
        PENDING_LAYER.set(layerLocation);
        PENDING_FACTORY.set(modelFactory);
        return context;
    }

    @Override
    protected ResourceLocation getTextureLocation(Type type) {
        String shipId = PENDING_SHIP_ID.get();
        String wood = ModBoatTypes.getWoodName(type).replaceAll("[^a-z0-9_.-]", "_");
        return new ResourceLocation(CulturalShipCatalog.MOD_ID, "textures/entity/ship/" + shipId + "/" + wood + ".png");
    }

    @Override
    protected ShipModel<CulturalShipEntity> createBoatModel(Context context, Type type) {
        ModelLayerLocation layer = PENDING_LAYER.get();
        Function<ModelPart, ShipModel<CulturalShipEntity>> factory = PENDING_FACTORY.get();
        return factory.apply(context.bakeLayer(layer));
    }

    @Override
    public void render(
        @NotNull CulturalShipEntity shipEntity,
        float entityYaw,
        float partialTicks,
        @NotNull PoseStack poseStack,
        @NotNull MultiBufferSource multiBufferSource,
        int packedLight
    ) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        poseStack.translate(0.0, shipEntity.getRenderPoseHeight(), 0.0);
        super.render(shipEntity, entityYaw, partialTicks, poseStack, multiBufferSource, packedLight);
    }
}
