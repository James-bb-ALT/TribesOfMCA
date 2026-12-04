package io.github.dtbaobabtree;

import com.ferreusveritas.dynamictrees.block.DynamicSaplingBlock;
import com.ferreusveritas.dynamictrees.tree.species.Species;
import com.ferreusveritas.dynamictrees.util.LevelContext;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.GenerationContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event.Result;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;

@EventBusSubscriber(modid = "dtbaobabtree", bus = Bus.FORGE)
public final class JoCodeBonemealHandler {
   private JoCodeBonemealHandler() {
   }

   @SubscribeEvent
   public static void onBoneMeal(BonemealEvent var0) {
      if (var0.getLevel() instanceof ServerLevel var1) {
         if (var0.getResult() == Result.DEFAULT) {
            BlockState var14 = var0.getBlock();
            if (var14.m_60734_() instanceof DynamicSaplingBlock var3) {
               ResourceLocation var15 = var3.getSpecies().getRegistryName();
               String var5;
               if (var15.toString().equals("dtbaobabtree:ancient_baobab")) {
                  var5 = "natural_ancient_baobab";
               } else {
                  if (!var15.toString().equals("dtbaobabtree:baobab")) {
                     return;
                  }

                  var5 = "natural_baobab";
               }

               Species var6 = (Species)Species.REGISTRY.get(new ResourceLocation("dtbaobabtree", var5));
               if (var6 != null && !var6.getJoCodes().isEmpty()) {
                  BlockPos var7 = var0.getPos();
                  MutableBlockPos var8 = var7.m_7495_().m_122032_();
                  GenerationContext var9 = new GenerationContext(
                     LevelContext.create(var1), var6, var7, var8, var1.m_204166_(var7), Direction.NORTH, 8, SafeChunkBounds.ANY
                  );
                  if (var1.m_7731_(var7, Blocks.f_50016_.m_49966_(), 3)) {
                     boolean var10 = false;

                     try {
                        var10 = var6.generate(var9);
                     } finally {
                        if (!var10) {
                           var1.m_7731_(var7, var14, 3);
                        }
                     }

                     if (var10) {
                        var0.setResult(Result.ALLOW);
                     }
                  }
               }
            }
         }
      }
   }
}
