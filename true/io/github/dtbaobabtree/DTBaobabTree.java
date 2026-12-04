package io.github.dtbaobabtree;

import com.ferreusveritas.dynamictrees.api.registry.RegistryHandler;
import net.minecraftforge.fml.common.Mod;

@Mod("dtbaobabtree")
public final class DTBaobabTree {
   public static final String MOD_ID = "dtbaobabtree";

   public DTBaobabTree() {
      RegistryHandler.setup("dtbaobabtree");
   }
}
