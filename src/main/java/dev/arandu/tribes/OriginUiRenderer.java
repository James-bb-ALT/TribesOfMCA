package dev.arandu.tribes;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Mob;

/**
 * Client-side renderer helper for displaying the dedicated "Origem" field on MCA's InteractScreen.
 */
public final class OriginUiRenderer {
    private static volatile Field villagerField;
    private static volatile Method asEntityMethod;

    private OriginUiRenderer() {}

    public static void drawOriginFromScreen(Object screen, GuiGraphics graphics) {
        if (screen == null) return;
        try {
            Field f = villagerField;
            if (f == null) {
                f = screen.getClass().getDeclaredField("villager");
                f.setAccessible(true);
                villagerField = f;
            }
            Object villager = f.get(screen);
            if (villager == null) return;
            Method m = asEntityMethod;
            if (m == null) {
                m = villager.getClass().getMethod("asEntity");
                asEntityMethod = m;
            }
            Object mob = m.invoke(villager);
            if (mob instanceof Mob entity) {
                drawOriginField(graphics, entity.getId());
            }
        } catch (ReflectiveOperationException | LinkageError ignored) {}
    }

    public static void drawOriginField(GuiGraphics graphics, int entityId) {
        OriginSyncChannel.OriginInfo info = OriginSyncChannel.getClientOrigin(entityId);
        if (info == null || info.originCulture() == null || info.originCulture().isEmpty()) return;
        Font font = Minecraft.getInstance().font;
        String cultureLabel = formatCulture(info.originCulture());
        String status = info.immigrant() ? "Imigrante" : "Originario";
        Component line = Component.literal("Origem: " + cultureLabel + " (" + status + ")");
        graphics.drawString(font, line, 10, 16, 0xFFE8C97A, true);
    }

    private static String formatCulture(String id) {
        String raw = id.contains(":") ? id.substring(id.indexOf(':') + 1) : id;
        return switch (raw) {
            case "guarani" -> "Guarani";
            case "haudenosaunee" -> "Haudenosaunee";
            case "hausa" -> "Hausa";
            case "maya" -> "Maia";
            case "nordic" -> "Nordico";
            case "pirates" -> "Pirata";
            default -> raw;
        };
    }
}
