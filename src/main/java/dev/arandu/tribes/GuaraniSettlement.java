package dev.arandu.tribes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import dev.arandu.tribes.politics.CutFillOptimizer;
import dev.arandu.tribes.politics.SettlementCompositionCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** One rigid module per local terrain height; irregular layout around a grassy court. */
final class GuaraniSettlement {
    static final DeferredRegister<StructurePieceType> PIECES=DeferredRegister.create(Registries.STRUCTURE_PIECE,"tribesofmca");
    static final RegistryObject<StructurePieceType> MODULE=PIECES.register("guarani_module",()->GuaraniModulePiece::new);
    static final RegistryObject<StructurePieceType> PATH=PIECES.register("guarani_path",()->GuaraniPathPiece::new);
    static final RegistryObject<StructurePieceType> LANDSCAPE=PIECES.register("cultural_landscape",()->CulturalLandscapePiece::new);
    private record Lot(String name,int x,int z,Rotation rotation,int[][] bends){}
    private static final List<Lot> LOTS=List.of(
        new Lot("tatyi_communal_house",-17,-30,Rotation.CLOCKWISE_180,new int[][]{{-17,-19},{-12,-12},{0,0}}),
        new Lot("opy_prayer_house",18,-31,Rotation.CLOCKWISE_180,new int[][]{{18,-18},{10,-12},{0,0}}),
        new Lot("oga_small",-35,2,Rotation.CLOCKWISE_90,new int[][]{{-24,2},{-17,-5},{0,0}}),
        new Lot("oga_small",-36,-20,Rotation.CLOCKWISE_90,new int[][]{{-24,-20},{-17,-12},{0,0}}),
        new Lot("oga_small",35,-18,Rotation.COUNTERCLOCKWISE_90,new int[][]{{24,-18},{16,-10},{0,0}}),
        new Lot("oga_small",-2,34,Rotation.NONE,new int[][]{{-2,20},{0,0}}),
        new Lot("oga_medium",-19,28,Rotation.NONE,new int[][]{{-19,16},{-16,12},{-16,0},{0,0}}),
        new Lot("oga_medium",-34,20,Rotation.CLOCKWISE_90,new int[][]{{-22,20},{-16,12},{0,0}}),
        new Lot("oga_medium",26,-24,Rotation.CLOCKWISE_180,new int[][]{{20,-14},{10,-8},{0,0}}),
        new Lot("oga_large",11,30,Rotation.NONE,new int[][]{{11,15},{15,8},{8,0},{0,0}}),
        new Lot("oga_large",-20,-12,Rotation.CLOCKWISE_90,new int[][]{{-10,-12},{0,0}}),
        new Lot("kitchen_work_shelter",-4,9,Rotation.CLOCKWISE_90,new int[][]{{9,9},{9,0},{0,0}}),
        new Lot("kitchen_work_shelter",16,16,Rotation.NONE,new int[][]{{16,8},{8,0},{0,0}}),
        new Lot("raised_granary",35,5,Rotation.COUNTERCLOCKWISE_90,new int[][]{{24,5},{16,5},{8,0},{0,0}}),
        new Lot("raised_granary",-36,-8,Rotation.CLOCKWISE_90,new int[][]{{-24,-8},{-14,-4},{0,0}}),
        new Lot("farm_shelter",34,30,Rotation.NONE,new int[][]{{34,16},{22,14},{16,5},{8,0},{0,0}}),
        new Lot("farm_shelter",-34,34,Rotation.NONE,new int[][]{{-24,22},{-16,12},{0,0}}));
    static Optional<Structure.GenerationStub> generate(Structure.GenerationContext context) {
        int x=context.chunkPos().getMinBlockX()+8,z=context.chunkPos().getMinBlockZ()+8;
        var comp=SettlementCompositionCatalog.planForSettlement("guarani",context.seed(),context.chunkPos().x,context.chunkPos().z);
        var selectedLots=SettlementCompositionCatalog.selectLots("guarani",LOTS,Lot::name,comp.plan().counts(),context.seed()^((long)x*31L+z));
        if (!SettlementCompositionCatalog.hasMinimumHousingLots("guarani", selectedLots, Lot::name)) return Optional.empty();
        var modules=new ArrayList<GuaraniModulePiece>();
        var routes=new ArrayList<int[]>();
        int lowest=Integer.MAX_VALUE,highest=Integer.MIN_VALUE;
        for(var lot:selectedLots){
            var id=new ResourceLocation("tribesofmca","modular/guarani/rev16_"+lot.name());
            var template=context.structureTemplateManager().getOrCreate(id);
            var size=template.getSize(lot.rotation());
            int left=x+lot.x()-size.getX()/2,front=z+lot.z()-size.getZ()/2;
            int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
            int[] xs={1,size.getX()/2,size.getX()-2},zs={1,size.getZ()/2,size.getZ()-2};
            int[][] sampledHeights=new int[3][3];
            for(int ix=0;ix<xs.length;ix++)
                for(int iz=0;iz<zs.length;iz++){
                    int dx=xs[ix],dz=zs[iz];
                    int ground=ground(context,left+dx,front+dz);
                    if(ground==Integer.MIN_VALUE)return Optional.empty();
                    sampledHeights[ix][iz]=ground;
                    min=Math.min(min,ground);max=Math.max(max,ground);
                }
            if(max-min>3)return Optional.empty();
            lowest=Math.min(lowest,min);highest=Math.max(highest,max);
            if(highest-lowest>10)return Optional.empty();
            var terrain=CutFillOptimizer.optimize(sampledHeights,1,1,3,3);
            if(!terrain.withinBudget())return Optional.empty();
            var origin=template.getZeroPositionWithTransform(new BlockPos(left,terrain.targetY()-2,front),Mirror.NONE,lot.rotation());
            var module=new GuaraniModulePiece(id,origin,lot.rotation(),template);
            for(var prior:modules)if(prior.getBoundingBox().intersects(module.getBoundingBox()))return Optional.empty();
            modules.add(module);
            BlockPos entry=origin.offset(StructureTemplate.calculateRelativePosition(new StructurePlaceSettings().setRotation(lot.rotation()),new BlockPos(template.getSize().getX()/2,3,0)));
            int[] route=new int[2+lot.bends().length*2];route[0]=entry.getX();route[1]=entry.getZ();
            for(int i=0;i<lot.bends().length;i++){route[2+i*2]=x+lot.bends()[i][0];route[3+i*2]=z+lot.bends()[i][1];}
            routes.add(route);
        }
        int center=ground(context,x,z);
        if(center==Integer.MIN_VALUE)return Optional.empty();
        var kioskId = new ResourceLocation("tribesofmca", "modular/guarani/rev16_bounty_board_kiosk");
        var kioskTemplate = context.structureTemplateManager().getOrCreate(kioskId);
        var kioskSize = kioskTemplate.getSize(Rotation.NONE);
        for (int[] off : new int[][]{{12,0},{-12,0},{0,12},{0,-12},{14,14},{-14,14},{14,-14},{-14,-14},{18,0},{-18,0}}) {
            int kLeft = x + off[0] - kioskSize.getX() / 2;
            int kFront = z + off[1] - kioskSize.getZ() / 2;
            var kPlan = AdaptiveTerrainHelper.planDryLot(context, kLeft, kFront, kioskSize.getX(), kioskSize.getZ(), 4, 4);
            if (kPlan.isEmpty() || Math.abs(kPlan.get().targetY() - center) > 6) continue;
            var kOrigin = kioskTemplate.getZeroPositionWithTransform(new BlockPos(kLeft, kPlan.get().targetY() - 2, kFront), Mirror.NONE, Rotation.NONE);
            var kMod = new GuaraniModulePiece(kioskId, kOrigin, Rotation.NONE, kioskTemplate);
            boolean overlaps = false;
            for (var prior : modules) if (prior.getBoundingBox().intersects(kMod.getBoundingBox())) { overlaps = true; break; }
            if (!overlaps) {
                modules.add(kMod);
                int[] kAnchor = SettlementRoadHelper.exteriorKioskAnchor(kMod.getBoundingBox(), Rotation.NONE);
                routes.add(new int[]{kAnchor[0], kAnchor[1], x, z});
                break;
            }
        }
        var occupiedCatalogBoxes = new ArrayList<>(modules.stream().map(GuaraniModulePiece::getBoundingBox).toList());
        var existingTemplates = modules.stream().map(GuaraniModulePiece::templateId).toList();
        for (var cp : CatalogSettlementPlacer.selectAndPlaceLand("guarani", context, x, z, center, occupiedCatalogBoxes, routes, false, existingTemplates, 0, 0)) {
            if (cp instanceof GuaraniModulePiece gmp) modules.add(gmp);
        }
        var finalBoxes = modules.stream().map(GuaraniModulePiece::getBoundingBox).toList();
        var plannedRoutes = SettlementRoadHelper.planRoutes(context, x, z, finalBoxes, routes, false);
        return Optional.of(new Structure.GenerationStub(new BlockPos(x,center,z),builder->{
            int[] floorYs=modules.stream().mapToInt(GuaraniModulePiece::floorY).toArray();
            modules.forEach(builder::addPiece);
            builder.addPiece(new GuaraniPathPiece(x,center,z,plannedRoutes,finalBoxes,floorYs));
            builder.addPiece(new CulturalLandscapePiece("guarani",x,center,z,46,finalBoxes,plannedRoutes));
        }));
    }
    private static int ground(Structure.GenerationContext c,int x,int z){
        var generator=c.chunkGenerator();
        int top=generator.getFirstOccupiedHeight(x,z,Heightmap.Types.WORLD_SURFACE_WG,c.heightAccessor(),c.randomState());
        var column=generator.getBaseColumn(x,z,c.heightAccessor(),c.randomState());
        for(int y=top;y>=top-40&&y>c.heightAccessor().getMinBuildHeight();y--){
            var state=column.getBlock(y);
            if(!state.getFluidState().isEmpty())return Integer.MIN_VALUE;
            if(state.is(BlockTags.LOGS)||state.is(BlockTags.LEAVES)||!state.canOcclude())continue;
            return y;
        }
        return Integer.MIN_VALUE;
    }
}
