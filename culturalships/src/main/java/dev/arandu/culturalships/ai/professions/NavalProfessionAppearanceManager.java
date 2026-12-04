package dev.arandu.culturalships.ai.professions;

import dev.arandu.culturalships.ai.model.CrewRole;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;

/**
 * Non-invasive visual identity sync for naval professionals:
 * equips cultural occupational props on free main-hand slots (without stripping player items)
 * and forwards adult pirate/MCA role outfits through TribesOfMCA's existing wardrobe ownership guard.
 */
public final class NavalProfessionAppearanceManager {
    private static final String APPLIED_PROP_TAG = "culturalships_nav_prop_owned";
    private static volatile boolean tribesBridgeChecked;
    private static volatile Method syncNavalAppearanceMethod;

    private NavalProfessionAppearanceManager() {
    }

    public static void syncAppearance(Mob npc, @Nullable NavalCareerProfile profile) {
        if (npc == null || profile == null || !npc.isAlive() || npc.level().isClientSide()) {
            return;
        }
        if (!profile.isShoreArtisan() && profile.permanentProfession() == NavalProfession.NONE) {
            return;
        }

        // Only equip a temporary occupational prop when hand is empty OR previously placed by us
        Item desiredProp = propForRoleOrProfession(profile);
        ItemStack currentMain = npc.getItemBySlot(EquipmentSlot.MAINHAND);
        boolean weOwnSlot = npc.getTags().contains(APPLIED_PROP_TAG);

        if (desiredProp != null && (currentMain.isEmpty() || (weOwnSlot && !currentMain.is(desiredProp)))) {
            npc.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(desiredProp));
            npc.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
            npc.addTag(APPLIED_PROP_TAG);
        }

        // Optional soft MCA wardrobe synchronization for registered TribesOfMCA communities
        trySyncTribesWardrobe(npc, profile);
    }

    public static void clearOwnedProp(Mob npc) {
        if (npc != null && npc.getTags().contains(APPLIED_PROP_TAG)) {
            npc.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            npc.removeTag(APPLIED_PROP_TAG);
        }
    }

    public static @Nullable Item propForRoleOrProfession(NavalCareerProfile profile) {
        CrewRole activeRole = profile.currentTemporaryRole();
        if (activeRole == CrewRole.ROWER) {
            return Items.WOODEN_SHOVEL;
        }
        if (activeRole == CrewRole.FISHERMAN) {
            return Items.FISHING_ROD;
        }
        if (activeRole == CrewRole.NAVIGATOR || activeRole == CrewRole.EXPLORER || activeRole == CrewRole.LOOKOUT) {
            return Items.SPYGLASS;
        }
        if (activeRole == CrewRole.WARRIOR || activeRole == CrewRole.GUARD) {
            return profile.isAdult() ? Items.IRON_SWORD : null;
        }

        return switch (profile.permanentProfession()) {
            case FISHERMAN -> Items.FISHING_ROD;
            case CANOEIST -> Items.WOODEN_SHOVEL;
            case RIVER_MERCHANT, MARITIME_MERCHANT -> Items.EMERALD;
            case NAVIGATOR, NAVAL_EXPLORER -> Items.COMPASS;
            case CANOE_BUILDER -> Items.WOODEN_AXE;
            case SHIPWRIGHT -> Items.IRON_AXE;
            case SAILMAKER -> Items.SHEARS;
            case DOCKWORKER -> Items.BARREL;
            case MERCHANT_CAPTAIN -> Items.MAP;
            case WARSHIP_CAPTAIN -> profile.isAdult() ? Items.IRON_SWORD : null;
            case PIRATE, PIRATE_CAPTAIN -> profile.isAdult() ? Items.IRON_SWORD : null;
            case SAILOR, BOATSWAIN -> Items.SPYGLASS;
            default -> null;
        };
    }

    private static void trySyncTribesWardrobe(Mob npc, NavalCareerProfile profile) {
        try {
            if (!tribesBridgeChecked) {
                tribesBridgeChecked = true;
                Class<?> bridge = Class.forName("dev.arandu.tribes.naval.TribesNavalBridge");
                syncNavalAppearanceMethod = bridge.getMethod("syncNavalNpcAppearance",
                    Mob.class, String.class, String.class, boolean.class, int.class);
            }
            if (syncNavalAppearanceMethod != null) {
                NavalSkillComponent.Skill primary = NavalSkillComponent.primarySkillFor(profile.permanentProfession());
                syncNavalAppearanceMethod.invoke(
                    null,
                    npc,
                    profile.civilizationId(),
                    profile.permanentProfession().id(),
                    profile.permanentProfession().isCaptainProfession() || profile.currentTemporaryRole() == CrewRole.CAPTAIN,
                    profile.skills().level(primary)
                );
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {
        }
    }
}
