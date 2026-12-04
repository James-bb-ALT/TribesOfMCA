package dev.arandu.tribes;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.entity.ai.village.poi.PoiRecord;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

/** Initial native POI assignments for opted-in structure residents of any culture. */
final class VillageStarterAssignments {
    private static final String PENDING="tribes_initial_assignment";
    private static final String REQUESTED_JOB="tribes_initial_job";
    private static final int MAX_ATTEMPTS=30;
    private static final Predicate<Holder<PoiType>> BED=type->type.is(PoiTypes.HOME);

    static void prepare(ServerLevel level,Mob npc) {
        if(!(npc instanceof Villager villager)||villager.isBaby())return;
        var data=npc.getPersistentData();
        var job=ResourceLocation.tryParse(data.getString(REQUESTED_JOB));
        if(job==null||!ForgeRegistries.VILLAGER_PROFESSIONS.containsKey(job))return;
        CompoundTag pending=new CompoundTag();
        pending.putLong("birth",npc.blockPosition().asLong());
        pending.putString("dimension",level.dimension().location().toString());
        data.put(PENDING,pending);
    }

    @SubscribeEvent
    public void onTick(LivingEvent.LivingTickEvent event) {
        if(!(event.getEntity() instanceof Villager npc)||!(npc.level() instanceof ServerLevel level)
            ||npc.tickCount%20!=1||!npc.isAlive()||npc.isBaby())return;
        CompoundTag data=npc.getPersistentData();
        if(!data.contains(PENDING)||!NewVillagerCultures.ENABLED.get())return;
        CompoundTag pending=data.getCompound(PENDING);
        if(!level.dimension().location().toString().equals(pending.getString("dimension")))return;
        int attempts=pending.getInt("attempts")+1;
        pending.putInt("attempts",attempts);
        try {
            if(assign(level,npc,pending)||attempts>=MAX_ATTEMPTS)data.remove(PENDING);
        }catch(ReflectiveOperationException|LinkageError incompatibility) {
            data.remove(PENDING);
            System.err.println("[TribesOfMCA] Initial MCA assignments unavailable: "+incompatibility);
        }
    }

    private static boolean assign(ServerLevel level,Villager npc,CompoundTag pending)
        throws ReflectiveOperationException {
        BlockPos birth=BlockPos.of(pending.getLong("birth"));
        if(!level.hasChunkAt(birth)||npc.distanceToSqr(birth.getX()+.5,birth.getY(),birth.getZ()+.5)>96*96)return false;
        String culture=npc.getPersistentData().getString("tribes_structure_culture");
        ResourceLocation cultureId=ResourceLocation.tryParse(culture);
        if(cultureId==null)return true;
        String explicit=npc.getPersistentData().getString("tribes_initial_structure");
        ResourceLocation structureId=explicit.isEmpty()?cultureId.withSuffix("_village"):ResourceLocation.tryParse(explicit);
        if(structureId==null||!structureId.getNamespace().equals("tribesofmca"))return true;
        var villageKey=ResourceKey.create(Registries.STRUCTURE,structureId);
        var start=level.structureManager().getStructureWithPieceAt(birth,villageKey);
        if(!start.isValid())return false;
        List<StructurePiece> villageParts=start.getPieces();
        var house=villageParts.stream().filter(p->p.getBoundingBox().isInside(birth)).findFirst();
        if(house.isEmpty())return false;
        var bounds=house.get().getBoundingBox();
        for(int x=bounds.minX()>>4;x<=bounds.maxX()>>4;x++)
            for(int z=bounds.minZ()>>4;z<=bounds.maxZ()>>4;z++)
                if(!level.hasChunkAt(new BlockPos(x<<4,bounds.minY(),z<<4)))return false;

        Object residency=npc.getClass().getMethod("getResidency").invoke(npc);
        Method seekHome=residency.getClass().getMethod("seekHome");
        Method homeVillage=residency.getClass().getMethod("getHomeVillage");
        Method professionSetter=npc.getClass().getMethod("setProfession",VillagerProfession.class);

        var home=npc.getBrain().getMemory(MemoryModuleType.HOME);
        if(home.isEmpty()) {
            var bed=findBed(level,birth,house.get());
            if(bed.isPresent()&&reserve(level,BED,bed.get())) {
                npc.getBrain().setMemory(MemoryModuleType.HOME,GlobalPos.of(level.dimension(),bed.get()));
                home=npc.getBrain().getMemory(MemoryModuleType.HOME);
            }
        }
        String building=npc.getPersistentData().getString("tribes_initial_building");
        boolean hasMcaHome=home.isPresent()&&registerResidence(level,residency,home.get(),house.get(),pending,seekHome,homeVillage,building);
        boolean hasJob=assignJob(level,npc,start.getBoundingBox().getCenter(),villageParts,professionSetter);
        return hasMcaHome&&hasJob;
    }

    private static Optional<BlockPos> findBed(ServerLevel level,BlockPos birth,StructurePiece house) {
        return BlockPos.betweenClosedStream(birth.offset(-2,0,-2),birth.offset(2,0,2))
            .filter(p->house.getBoundingBox().isInside(p)&&level.hasChunkAt(p))
            .filter(p->{
                var state=level.getBlockState(p);
                if(!(state.getBlock() instanceof BedBlock)||state.getValue(BedBlock.PART)!=BedPart.HEAD
                    ||state.getValue(BedBlock.OCCUPIED))return false;
                var foot=level.getBlockState(p.relative(state.getValue(BedBlock.FACING).getOpposite()));
                return foot.is(state.getBlock())&&foot.getValue(BedBlock.PART)==BedPart.FOOT
                    && level.getPoiManager().exists(p,BED);
            })
            .map(BlockPos::immutable)
            .min(Comparator.comparingDouble(p->p.distSqr(birth)));
    }

    private static boolean registerResidence(ServerLevel level,Object residency,GlobalPos home,StructurePiece house,
                                             CompoundTag pending,Method seek,Method getVillage,String buildingType)
        throws ReflectiveOperationException {
        if(!home.dimension().equals(level.dimension())||!house.getBoundingBox().isInside(home.pos()))return true;
        if(!level.hasChunkAt(home.pos()))return false;
        if(!pending.getBoolean("reported")) {
            Class<?> api=Class.forName("forge.net.conczin.mca.server.world.data.VillageManager");
            Object manager=api.getMethod("get",ServerLevel.class).invoke(null,level);
            if(buildingType.isEmpty())api.getMethod("reportBuilding",BlockPos.class).invoke(manager,home.pos());
            else {
                // MCA rejects ambiguous automatic room types. This overload
                // still validates the room and requires the requested type to match.
                Object scan=api.getMethod("analyzeBuilding",BlockPos.class,boolean.class).invoke(manager,home.pos(),true);
                boolean matches=Boolean.TRUE.equals(scan.getClass().getMethod("matchesType",String.class).invoke(scan,buildingType));
                // Base MCA can hide a workroom type and expose only its house
                // classification. Keep its automatic choice in that case.
                String preferred=matches?buildingType:null;
                Object result=api.getMethod("processBuilding",BlockPos.class,boolean.class,boolean.class,String.class)
                    .invoke(manager,home.pos(),false,true,preferred);
                if(!"SUCCESS".equals(result.toString()))return false;
            }
            pending.putBoolean("reported",true);
        }
        seek.invoke(residency);
        var village=(Optional<?>)getVillage.invoke(residency);
        if(village.isEmpty())return false;
        var building=(Optional<?>)village.get().getClass().getMethod("getBuildingAt",net.minecraft.core.Vec3i.class)
            .invoke(village.get(),home.pos());
        return building.isPresent();
    }

    private static boolean assignJob(ServerLevel level,Villager npc,BlockPos center,List<StructurePiece> villageParts,
                                     Method setter) throws ReflectiveOperationException {
        var brain=npc.getBrain();
        if(brain.hasMemoryValue(MemoryModuleType.JOB_SITE)
            ||npc.getVillagerData().getProfession()!=VillagerProfession.NONE)return true;
        if(brain.hasMemoryValue(MemoryModuleType.POTENTIAL_JOB_SITE))return false;
        ResourceLocation id=ResourceLocation.tryParse(npc.getPersistentData().getString(REQUESTED_JOB));
        var profession=id==null?null:ForgeRegistries.VILLAGER_PROFESSIONS.getValue(id);
        if(profession==null||profession==VillagerProfession.NONE||profession==VillagerProfession.NITWIT)return true;
        var type=profession.heldJobSite();
        var work=level.getPoiManager().getInRange(type,center,72,PoiManager.Occupancy.HAS_SPACE)
            .map(PoiRecord::getPos)
            .filter(level::hasChunkAt)
            .filter(p->villageParts.stream().anyMatch(piece->piece.getBoundingBox().isInside(p)))
            .filter(p->PoiTypes.forState(level.getBlockState(p)).filter(type).isPresent())
            .min(Comparator.comparingDouble(p->p.distSqr(npc.blockPosition())));
        if(work.isEmpty()||!reserve(level,type,work.get()))return false;
        try {
            brain.setMemory(MemoryModuleType.JOB_SITE,GlobalPos.of(level.dimension(),work.get()));
            setter.invoke(npc,profession);
            if(npc.getVillagerData().getProfession()==profession
                &&npc.getBrain().getMemory(MemoryModuleType.JOB_SITE)
                    .filter(p->p.pos().equals(work.get())&&p.dimension().equals(level.dimension())).isPresent())return true;
        }catch(ReflectiveOperationException|RuntimeException|LinkageError failure) {
            npc.getBrain().eraseMemory(MemoryModuleType.JOB_SITE);
            level.getPoiManager().release(work.get());
            throw failure;
        }
        npc.getBrain().eraseMemory(MemoryModuleType.JOB_SITE);
        level.getPoiManager().release(work.get());
        return false;
    }

    private static boolean reserve(ServerLevel level,Predicate<Holder<PoiType>> type,BlockPos pos) {
        return level.getPoiManager().take(type,(ignored,p)->p.equals(pos),pos,1).isPresent();
    }
}
