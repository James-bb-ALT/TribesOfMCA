package dev.arandu.tribes.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

/**
 * Guards Tribes compatibility mixins so they only apply when target optional/mod classes are present.
 */
public final class TribesMixinPlugin implements IMixinConfigPlugin {
    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return null; }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if ("forge.net.conczin.mca.resources.data.skin.SkinListEntry".equals(targetClassName)) {
            return TribesMixinPlugin.class.getClassLoader()
                .getResource("forge/net/conczin/mca/resources/data/skin/SkinListEntry.class") != null;
        }
        if ("forge.net.conczin.mca.client.gui.InteractScreen".equals(targetClassName)) {
            return TribesMixinPlugin.class.getClassLoader()
                .getResource("forge/net/conczin/mca/client/gui/InteractScreen.class") != null;
        }
        return true;
    }

    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
