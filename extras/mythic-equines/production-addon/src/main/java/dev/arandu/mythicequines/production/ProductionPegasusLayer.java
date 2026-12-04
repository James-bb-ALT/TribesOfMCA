package dev.arandu.mythicequines.production;

import com.mojang.blaze3d.vertex.PoseStack;
import icy.betterhorses.net.client.render.BhHorseModel;
import icy.betterhorses.net.entity.BhBreedHorse;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/** Static-pose wing fit layer; live Icy body transforms remain authoritative. */
public final class ProductionPegasusLayer<T extends BhBreedHorse> extends RenderLayer<T, BhHorseModel<T>> {
    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger("MythicEquinesProduction");
    private static final Map<UUID, String> LOGGED_POSES = new ConcurrentHashMap<>();
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            MythicEquinesProduction.MOD_ID, "textures/neutral_diagnostic.png");
    private final ModelPart root = ProductionWingGeometry.bake();

    public ProductionPegasusLayer(RenderLayerParent<T, BhHorseModel<T>> parent) { super(parent); }

    @Override
    public void render(PoseStack stack, MultiBufferSource buffers, int light, T entity,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible() || entity.isBaby() || !ProductionVariantClientCache.isPegasus(entity)) return;
        String cue = originalPoseCue(entity, partialTick);
        String pose = validationPose(cue);
        String selection = cue + ":" + pose;
        if (!selection.equals(LOGGED_POSES.put(entity.getUUID(), selection)))
            LOGGER.info("Retargeted Icy Pegasus cue entity={} at {} cue={} -> pose={} eat={} stand={} verticalSpeed={}",
                    entity.getType(), entity.blockPosition(), cue, pose, entity.getEatAnim(partialTick),
                    entity.getStandAnim(partialTick), entity.getDeltaMovement().y);
        applyStaticPose(pose);

        BhHorseModel<T> model = getParentModel();
        stack.pushPose();
        try {
            // These are the same live root/body ModelParts whose setupAnim is driven by Icy.
            model.root().translateAndRotate(stack);
            model.bh_getBody().translateAndRotate(stack);
            root.getChild("wing_l_anchor").render(stack, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), light, OverlayTexture.NO_OVERLAY);
            root.getChild("wing_r_anchor").render(stack, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), light, OverlayTexture.NO_OVERLAY);
        } finally {
            stack.popPose();
        }
    }

    private static void setRotation(ModelPart part, float x, float y, float z) {
        // Reflection across Y maps Geo/Y-up Euler components to Icy ModelPart/Y-down.
        part.xRot = (float) -Math.toRadians(x);
        part.yRot = (float) Math.toRadians(y);
        part.zRot = (float) -Math.toRadians(z);
    }

    /** Maps original Icy state cues to validated static profiles; no new animation clips or interpolation. */
    private String originalPoseCue(T entity, float partialTick) {
        if (entity.getEatAnim(partialTick) > 0.05F) return "graze";
        if (entity.getStandAnim(partialTick) > 0.05F) return "rear";
        if (!entity.onGround()) {
            if (entity.getDeltaMovement().y > 0.05D) return "ascending";
            if (entity.getDeltaMovement().y < -0.05D) return "descending";
        }
        return "grounded";
    }

    private String validationPose(String cue) {
        String pose = System.getProperty("mythicequineproduction.validationPose", "folded")
                .toLowerCase(java.util.Locale.ROOT);
        if (Boolean.parseBoolean(System.getProperty("mythicequineproduction.retargetOriginalPose", "true")) || pose.equals("auto")) {
            // Preserve original graze/rear silhouette and use static wing profiles for native jump arcs.
            return switch (cue) {
                case "ascending" -> "upstroke";
                case "descending" -> "glide";
                default -> "folded";
            };
        }
        return switch (pose) {
            case "fully_open", "half_open", "upstroke", "downstroke", "glide" -> pose;
            default -> "folded";
        };
    }

    private void applyStaticPose(String pose) {
        var leftAnchor = root.getChild("wing_l_anchor");
        var rightAnchor = root.getChild("wing_r_anchor");
        switch (pose) {
            case "fully_open" -> setPair(leftAnchor, rightAnchor,
                    0, 0, 0, 0, 0, 0, 0, 0, 0,
                    0, 0, 0, 0, 0, 0, 0, 0, 0);
            case "half_open" -> setPair(leftAnchor, rightAnchor, -3, 35, 25, 0, -12, 12, 0, 4, -5,
                    -3, -35, -25, 0, 12, -12, 0, -4, 5);
            case "upstroke" -> setPair(leftAnchor, rightAnchor, -8, 35, 58, 0, -5, 20, 5, 5, -12,
                    -8, -35, -58, 0, 5, -20, 5, -5, 12);
            case "downstroke" -> setPair(leftAnchor, rightAnchor, 12, 3, -48, -5, 10, -18, -8, 8, 14,
                    12, -3, 48, -5, -10, 18, -8, -8, -14);
            case "glide" -> setPair(leftAnchor, rightAnchor, -3, 8, 10, 0, -3, 3, 2, 5, 5,
                    -3, -8, -10, 0, 3, -3, 2, -5, -5);
            default -> setPair(leftAnchor, rightAnchor, -8, -35, -50, 0, -20, -12, 5, -12, -8,
                    -8, 35, 50, 0, 20, 12, 5, 12, 8);
        }
    }

    private static void setPair(ModelPart leftAnchor, ModelPart rightAnchor,
                                float lsx, float lsy, float lsz, float lex, float ley, float lez,
                                float lwx, float lwy, float lwz,
                                float rsx, float rsy, float rsz, float rex, float rey, float rez,
                                float rwx, float rwy, float rwz) {
        setSide(leftAnchor, "wing_l_shoulder", "wing_l_elbow", "wing_l_wrist", lsx, lsy, lsz, lex, ley, lez, lwx, lwy, lwz);
        setSide(rightAnchor, "wing_r_shoulder", "wing_r_elbow", "wing_r_wrist", rsx, rsy, rsz, rex, rey, rez, rwx, rwy, rwz);
    }

    private static void setSide(ModelPart anchor, String shoulderName, String elbowName, String wristName,
                                float sx, float sy, float sz, float ex, float ey, float ez,
                                float wx, float wy, float wz) {
        ModelPart shoulder = anchor.getChild(shoulderName);
        setRotation(shoulder, sx, sy, sz);
        ModelPart elbow = shoulder.getChild(elbowName);
        setRotation(elbow, ex, ey, ez);
        setRotation(elbow.getChild(wristName), wx, wy, wz);
    }
}
