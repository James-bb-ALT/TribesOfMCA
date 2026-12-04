package dev.arandu.tribes;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Shared static architecture plus functional benches and storage containers. */
public final class ArchitecturalBlocks {
    public static final DeferredRegister<Block> BLOCKS=DeferredRegister.create(ForgeRegistries.BLOCKS,"tribesofmca");
    public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(ForgeRegistries.ITEMS,"tribesofmca");
    public static final DeferredRegister<net.minecraft.world.item.CreativeModeTab> CREATIVE_TABS=DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB,"tribesofmca");
    public static final RegistryObject<net.minecraft.world.item.CreativeModeTab> TRIBES_TAB=CREATIVE_TABS.register("tribesofmca_tab",()->net.minecraft.world.item.CreativeModeTab.builder()
        .title(net.minecraft.network.chat.Component.translatable("itemGroup.tribesofmca"))
        .icon(()->new net.minecraft.world.item.ItemStack(ForgeRegistries.ITEMS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","thatch_block"))))
        .displayItems((params,output)->{
            ITEMS.getEntries().forEach(entry->output.accept(entry.get()));
            CulturalHeadgear.ITEMS.getEntries().forEach(entry->output.accept(entry.get()));
            CulturalProps.ITEMS.getEntries().forEach(entry->output.accept(entry.get()));
        })
        .build());
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES=DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES,"tribesofmca");
    public static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,"tribesofmca");
    public static final RegistryObject<EntityType<SeatEntity>> SEAT_ENTITY=ENTITIES.register("seat",
        ()->EntityType.Builder.<SeatEntity>of(SeatEntity::new,MobCategory.MISC).sized(0.01f,0.01f).noSummon().build("seat"));
    public static final RegistryObject<BlockEntityType<StorageBlockEntity>> STORAGE_BE=BLOCK_ENTITIES.register("storage",
        ()->BlockEntityType.Builder.of(StorageBlockEntity::new,
            ForgeRegistries.BLOCKS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","woven_basket")),
            ForgeRegistries.BLOCKS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","clay_storage_jar")),
            ForgeRegistries.BLOCKS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","norse_storage_barrel")),
            ForgeRegistries.BLOCKS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","wooden_crate")),
            ForgeRegistries.BLOCKS.getValue(new net.minecraft.resources.ResourceLocation("tribesofmca","cargo_barrel"))
        ).build(null));
    public static final RegistryObject<Block> THATCH=register("thatch_block",()->new Block(properties()));
    static {
        register("thatch_stairs",()->new StairBlock(()->THATCH.get().defaultBlockState(),properties()));
        register("thatch_slab",()->new SlabBlock(properties()));
        register("thatch_ridge",()->new SlabBlock(properties()));
        register("thatch_eave",()->new SlabBlock(properties()));
        register("thatch_corner",()->new StairBlock(()->THATCH.get().defaultBlockState(),properties()));
        register("bound_log",Beam::new);
        register("round_log",Beam::new);
        register("crossed_rafters",()->new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.JUNGLE_LOG).noOcclusion()));
        register("woven_panel",()->new Block(BlockBehaviour.Properties.copy(Blocks.BAMBOO_MOSAIC)));
        register("painted_clay",()->new Block(BlockBehaviour.Properties.copy(Blocks.TERRACOTTA)));
        register("woven_basket",()->new StorageBlock(BlockBehaviour.Properties.copy(Blocks.BAMBOO_MOSAIC).noOcclusion(),Block.box(2,0,2,14,11,14)));
        register("hanging_maize",()->new ShapeBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).noOcclusion().strength(.2f),Block.box(4,5,4,12,16,12)));

        // Haudenosaunee bark, bent-wood frame and palisade library (static baked models).
        register("bark_panel",()->new DirectionalShapeBlock(woodNoOcclude(),Block.box(0,0,12,16,16,16),Block.box(0,0,0,16,16,4),Block.box(12,0,0,16,16,16),Block.box(0,0,0,4,16,16)));
        register("bark_wall",()->new Block(woodSolid()));
        register("bark_roof",()->new Block(woodSolid()));
        register("bark_roof_slope_22",()->new FacingBlock(woodNoOcclude()));
        register("bark_roof_slope_45",()->new FacingBlock(woodNoOcclude()));
        register("bark_roof_slope_67",()->new FacingBlock(woodNoOcclude()));
        register("bark_roof_cap",()->new RotatedPillarBlock(woodNoOcclude()));
        register("bark_roof_end",()->new FacingBlock(woodNoOcclude()));
        register("bent_wooden_beam",()->new FacingBlock(woodNoOcclude()));
        register("bound_wooden_beam",()->new RotatedPillarBlock(woodNoOcclude()));
        register("wooden_lattice",()->new DirectionalShapeBlock(woodNoOcclude(),Block.box(0,0,6,16,16,10),Block.box(0,0,6,16,16,10),Block.box(6,0,0,10,16,16),Block.box(6,0,0,10,16,16)));
        register("woven_bark_panel",()->new Block(woodSolid()));
        register("palisade_log",()->new ShapeBlock(woodNoOcclude(),Block.box(2,0,2,14,16,14)));
        register("palisade_spike",()->new ShapeBlock(woodNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("palisade_brace",()->new FacingBlock(woodNoOcclude()));
        register("palisade_corner",()->new FacingBlock(woodNoOcclude()));
        register("palisade_gate",()->new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.DARK_OAK_FENCE_GATE).noOcclusion(),WoodType.DARK_OAK));
        register("wampum_rack",()->new DirectionalShapeBlock(woodNoOcclude(),Block.box(1,2,12,15,15,16),Block.box(1,2,0,15,15,4),Block.box(12,2,1,16,15,15),Block.box(0,2,1,4,15,15)));

        // Hausa adobe, geometric relief, arch, dome and zankwaye pinnacle library.
        var adobe=register("adobe_block",()->new Block(adobeSolid()));
        register("adobe_bricks",()->new Block(adobeSolid()));
        register("adobe_plaster",()->new Block(adobeSolid()));
        register("adobe_stairs",()->new StairBlock(()->adobe.get().defaultBlockState(),adobeSolid()));
        register("adobe_slab",()->new SlabBlock(adobeSolid()));
        register("adobe_wall",()->new WallBlock(adobeSolid()));
        register("adobe_pillar",()->new ShapeBlock(adobeNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("adobe_buttress",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_geometric_relief",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_decorated_adobe",()->new Block(adobeSolid()));
        register("hausa_horizontal_frieze",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_vertical_frieze",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_decorated_column",()->new ShapeBlock(adobeNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("hausa_door_frame",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_window_frame",()->new FacingBlock(adobeNoOcclude()));
        register("hausa_pinnacle",()->new ShapeBlock(adobeNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("hausa_pinnacle_corner",()->new ShapeBlock(adobeNoOcclude(),Block.box(2,0,2,14,16,14)));
        register("adobe_arch",()->new FacingBlock(adobeNoOcclude()));
        register("adobe_arch_corner",()->new FacingBlock(adobeNoOcclude()));
        register("adobe_arch_pointed",()->new FacingBlock(adobeNoOcclude()));
        register("adobe_vault",()->new RotatedPillarBlock(adobeNoOcclude()));
        register("adobe_dome",()->new FacingBlock(adobeNoOcclude()));
        register("adobe_dome_cap",()->new ShapeBlock(adobeNoOcclude(),Block.box(2,0,2,14,14,14)));
        register("adobe_parapet",()->new FacingBlock(adobeNoOcclude()));
        register("adobe_roof_edge",()->new FacingBlock(adobeNoOcclude()));
        register("palm_wood_beam",()->new RotatedPillarBlock(woodNoOcclude()));
        register("woven_palm_roof",()->new SlabBlock(properties()));
        register("conical_thatch_roof",()->new FacingBlock(properties().noOcclusion()));
        register("market_awning",()->new FacingBlock(BlockBehaviour.Properties.copy(Blocks.ORANGE_WOOL).noOcclusion()));
        register("clay_storage_jar",()->new StorageBlock(adobeNoOcclude(),Block.box(3,0,3,13,14,13)));
        register("hanging_fabric",()->new DirectionalShapeBlock(BlockBehaviour.Properties.copy(Blocks.ORANGE_WOOL).noCollission().noOcclusion(),Block.box(1,0,0,15,16,3),Block.box(1,0,13,15,16,16),Block.box(13,0,1,16,16,15),Block.box(0,0,1,3,16,15)));
        register("decorative_mat",()->new ShapeBlock(BlockBehaviour.Properties.copy(Blocks.ORANGE_CARPET).noOcclusion(),Block.box(0,0,0,16,1,16)));

        // Maya limestone, stucco, corbel vault, stela, ballcourt ring and apsidal thatch library.
        var limestone=register("limestone_block",()->new Block(stoneSolid()));
        register("limestone_bricks",()->new Block(stoneSolid()));
        register("limestone_stairs",()->new StairBlock(()->limestone.get().defaultBlockState(),stoneSolid()));
        register("limestone_slab",()->new SlabBlock(stoneSolid()));
        register("limestone_wall",()->new WallBlock(stoneSolid()));
        register("weathered_limestone",()->new Block(stoneSolid()));
        register("carved_limestone",()->new Block(stoneSolid()));
        register("white_stucco",()->new Block(stoneSolid()));
        register("red_stucco",()->new Block(stoneSolid()));
        register("ochre_stucco",()->new Block(stoneSolid()));
        register("painted_stucco",()->new FacingBlock(stoneSolid()));
        register("maya_geometric_frieze",()->new FacingBlock(stoneNoOcclude()));
        register("maya_carved_panel",()->new FacingBlock(stoneSolid()));
        register("maya_decorated_cornice",()->new FacingBlock(stoneNoOcclude()));
        register("maya_relief_block",()->new FacingBlock(stoneSolid()));
        register("maya_carved_column",()->new ShapeBlock(stoneNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("maya_stela",()->new DirectionalShapeBlock(stoneNoOcclude(),Block.box(2,0,4,14,16,12),Block.box(2,0,4,14,16,12),Block.box(4,0,2,12,16,14),Block.box(4,0,2,12,16,14)));
        register("maya_altar",()->new ShapeBlock(stoneNoOcclude(),Block.box(1,0,1,15,10,15)));
        register("maya_roof_comb",()->new FacingBlock(stoneNoOcclude()));
        register("maya_decorative_mask",()->new FacingBlock(stoneNoOcclude()));
        register("maya_stair_balustrade",()->new FacingBlock(stoneNoOcclude()));
        register("limestone_column",()->new ShapeBlock(stoneNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("limestone_capital",()->new ShapeBlock(stoneNoOcclude(),Block.box(1,0,1,15,16,15)));
        register("limestone_architrave",()->new FacingBlock(stoneSolid()));
        register("corbel_vault",()->new FacingBlock(stoneNoOcclude()));
        register("corbel_vault_corner",()->new FacingBlock(stoneNoOcclude()));
        register("stepped_platform_edge",()->new FacingBlock(stoneNoOcclude()));
        register("sloped_stone_wall",()->new FacingBlock(stoneNoOcclude()));
        register("ballcourt_stone_ring",()->new FacingBlock(stoneNoOcclude()));
        register("rounded_stone_wall",()->new FacingBlock(stoneNoOcclude()));
        register("rounded_stone_roof",()->new FacingBlock(stoneNoOcclude()));
        register("rounded_thatch_end",()->new FacingBlock(properties().noOcclusion()));
        register("palm_thatch_roof",()->new StairBlock(()->THATCH.get().defaultBlockState(),properties().noOcclusion()));
        register("woven_wooden_wall",()->new Block(woodSolid()));
        register("wooden_roof_beam",()->new RotatedPillarBlock(woodNoOcclude()));

        // Norse wood-shingle, turf-roof, stone-foundation, carving and furniture library.
        var shingle=register("wooden_shingle_block",()->new Block(woodSolid()));
        register("wooden_shingle_stairs",()->new StairBlock(()->shingle.get().defaultBlockState(),woodSolid()));
        register("wooden_shingle_slab",()->new SlabBlock(woodSolid()));
        register("wooden_shingle_corner",()->new StairBlock(()->shingle.get().defaultBlockState(),woodSolid()));
        register("wooden_shingle_ridge",()->new SlabBlock(woodSolid()));
        register("wooden_shingle_eave",()->new FacingBlock(woodNoOcclude()));
        register("curved_wooden_roof",()->new FacingBlock(woodNoOcclude()));
        register("wooden_roof_end",()->new FacingBlock(woodNoOcclude()));
        var turf=register("turf_roof_block",()->new Block(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(0.9f)));
        register("turf_roof_stairs",()->new StairBlock(()->turf.get().defaultBlockState(),BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(0.9f)));
        register("turf_roof_slab",()->new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(0.9f)));
        register("turf_roof_corner",()->new StairBlock(()->turf.get().defaultBlockState(),BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(0.9f)));
        register("turf_roof_edge",()->new FacingBlock(woodNoOcclude()));
        register("turf_roof_ridge",()->new SlabBlock(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK).strength(0.9f)));
        register("norse_wooden_beam",()->new RotatedPillarBlock(woodNoOcclude()));
        register("norse_carved_beam",()->new RotatedPillarBlock(woodNoOcclude()));
        register("norse_diagonal_brace",()->new FacingBlock(woodNoOcclude()));
        register("norse_wooden_column",()->new ShapeBlock(woodNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("norse_roof_support",()->new FacingBlock(woodNoOcclude()));
        register("norse_vertical_planks",()->new Block(woodSolid()));
        register("norse_wooden_railing",()->new FacingBlock(woodNoOcclude()));
        register("stone_foundation",()->new Block(stoneSolid()));
        register("rough_stone_wall",()->new WallBlock(stoneSolid()));
        register("norse_dragon_roof_finial",()->new FacingBlock(woodNoOcclude()));
        register("norse_carved_roof_end",()->new FacingBlock(woodNoOcclude()));
        register("norse_crossed_beam",()->new FacingBlock(woodNoOcclude()));
        register("norse_carved_pillar",()->new ShapeBlock(woodNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("norse_knotwork_panel",()->new FacingBlock(woodSolid()));
        register("norse_carved_door_frame",()->new FacingBlock(woodNoOcclude()));
        register("norse_round_shield",()->new DirectionalShapeBlock(woodNoOcclude(),Block.box(2,2,13,14,14,16),Block.box(2,2,0,14,14,3),Block.box(13,2,2,16,14,14),Block.box(0,2,2,3,14,14)));
        register("norse_decorative_frieze",()->new FacingBlock(woodSolid()));
        register("norse_long_table",()->new ShapeBlock(woodNoOcclude(),Block.box(1,0,0,15,14,16)));
        register("norse_wooden_bench",()->new BenchBlock(woodNoOcclude()));
        register("norse_sleeping_platform",()->new FacingBlock(woodNoOcclude()));
        register("norse_food_rack",()->new FacingBlock(woodNoOcclude()));
        register("norse_weapon_rack",()->new DirectionalShapeBlock(woodNoOcclude(),Block.box(1,1,12,15,15,16),Block.box(1,1,0,15,15,4),Block.box(12,1,1,16,15,15),Block.box(0,1,1,4,15,15)));
        register("norse_storage_barrel",()->new StorageBlock(woodNoOcclude(),Block.box(2,0,2,14,15,14)));
        register("norse_hay_rack",()->new FacingBlock(woodNoOcclude()));
        register("norse_animal_trough",()->new FacingBlock(woodNoOcclude()));
        register("norse_forge_hearth",()->new FacingBlock(stoneSolid()));
        register("norse_forge_bellows",()->new FacingBlock(woodNoOcclude()));
        register("norse_stone_hearth",()->new ShapeBlock(stoneNoOcclude(),Block.box(0,0,0,16,16,16)));

        // Pirate Caribbean colonial, clay-tile, harbor, naval and coastal-fort library.
        var clayTile=register("clay_roof_tile",()->new Block(adobeSolid()));
        register("clay_roof_tile_stairs",()->new StairBlock(()->clayTile.get().defaultBlockState(),adobeSolid()));
        register("clay_roof_tile_slab",()->new SlabBlock(adobeSolid()));
        register("clay_roof_ridge",()->new SlabBlock(adobeSolid()));
        register("clay_roof_corner",()->new StairBlock(()->clayTile.get().defaultBlockState(),adobeSolid()));
        register("clay_roof_eave",()->new FacingBlock(adobeNoOcclude()));
        register("weathered_clay_roof_tile",()->new Block(adobeSolid()));
        register("white_plaster_wall",()->new Block(adobeSolid()));
        register("weathered_plaster_wall",()->new Block(adobeSolid()));
        register("colonial_brick_wall",()->new Block(stoneSolid()));
        register("colonial_stone_base",()->new Block(stoneSolid()));
        register("colonial_wooden_column",()->new ShapeBlock(woodNoOcclude(),Block.box(3,0,3,13,16,13)));
        register("colonial_arch",()->new FacingBlock(adobeNoOcclude()));
        register("colonial_arcade",()->new FacingBlock(adobeNoOcclude()));
        register("colonial_balcony",()->new ColonialBalconyBlock(woodNoOcclude()));
        register("colonial_railing",()->new net.minecraft.world.level.block.FenceBlock(woodNoOcclude()));
        register("wooden_shutters",()->new FacingBlock(woodNoOcclude()));
        register("colonial_window_frame",()->new FacingBlock(woodNoOcclude()));
        register("colonial_door_frame",()->new FacingBlock(woodNoOcclude()));
        register("colonial_cornice",()->new FacingBlock(adobeNoOcclude()));
        register("colonial_wall_lantern",()->new FacingBlock(woodNoOcclude()));
        register("dock_planks",()->new Block(woodSolid()));
        register("dock_support_pillar",()->new ShapeBlock(woodNoOcclude(),Block.box(2,0,2,14,16,14)));
        register("dock_cross_brace",()->new FacingBlock(woodNoOcclude()));
        register("dock_mooring_post",()->new ShapeBlock(woodNoOcclude(),Block.box(4,0,4,12,16,12)));
        register("rope_coil",()->new ShapeBlock(properties().noOcclusion(),Block.box(2,0,2,14,7,14)));
        register("cargo_net",()->new FacingBlock(properties().noOcclusion()));
        register("wooden_crate",()->new StorageBlock(woodSolid(),Shapes.block()));
        register("cargo_barrel",()->new StorageBlock(woodNoOcclude(),Block.box(2,0,2,14,15,14)));
        register("harbor_crane",()->new FacingBlock(woodNoOcclude()));
        register("anchor_decoration",()->new FacingBlock(stoneNoOcclude()));
        register("tavern_table",()->new ShapeBlock(woodNoOcclude(),Block.box(1,0,1,15,14,15)));
        register("tavern_bench",()->new BenchBlock(woodNoOcclude()));
        register("tavern_counter",()->new FacingBlock(woodSolid()));
        register("bottle_shelf",()->new FacingBlock(woodNoOcclude()));
        register("fabric_awning",()->new FacingBlock(properties().noOcclusion()));
        register("navigation_table",()->new FacingBlock(woodNoOcclude()));
        register("coastal_fort_stone",()->new Block(stoneSolid()));
        register("fort_bastion_corner",()->new FacingBlock(stoneSolid()));
        register("fort_parapet",()->new FacingBlock(stoneNoOcclude()));
        register("fort_embrasure",()->new FacingBlock(stoneNoOcclude()));
        register("fort_cannon_mount",()->new FacingBlock(stoneNoOcclude()));
    }
    private static BlockBehaviour.Properties properties(){return BlockBehaviour.Properties.copy(Blocks.HAY_BLOCK).strength(.7f);}
    private static BlockBehaviour.Properties woodSolid(){return BlockBehaviour.Properties.copy(Blocks.DARK_OAK_PLANKS).strength(1.5f);}
    private static BlockBehaviour.Properties woodNoOcclude(){return BlockBehaviour.Properties.copy(Blocks.DARK_OAK_PLANKS).strength(1.5f).noOcclusion();}
    private static BlockBehaviour.Properties adobeSolid(){return BlockBehaviour.Properties.copy(Blocks.TERRACOTTA).strength(1.4f);}
    private static BlockBehaviour.Properties adobeNoOcclude(){return BlockBehaviour.Properties.copy(Blocks.TERRACOTTA).strength(1.4f).noOcclusion();}
    private static BlockBehaviour.Properties stoneSolid(){return BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).strength(1.8f);}
    private static BlockBehaviour.Properties stoneNoOcclude(){return BlockBehaviour.Properties.copy(Blocks.STONE_BRICKS).strength(1.8f).noOcclusion();}
    private static RegistryObject<Block> register(String name,java.util.function.Supplier<Block> block){
        var result=BLOCKS.register(name,block);
        ITEMS.register(name,()->new BlockItem(result.get(),new Item.Properties()));
        return result;
    }
    private ArchitecturalBlocks(){}
    private static final class Beam extends RotatedPillarBlock {
        Beam(){super(BlockBehaviour.Properties.copy(Blocks.JUNGLE_LOG).noOcclusion());}
        private static final net.minecraft.world.phys.shapes.VoxelShape Y=Block.box(2,0,2,14,16,14),X=Block.box(0,2,2,16,14,14),Z=Block.box(2,2,0,14,14,16);
        @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(net.minecraft.world.level.block.state.BlockState state,net.minecraft.world.level.BlockGetter level,net.minecraft.core.BlockPos pos,net.minecraft.world.phys.shapes.CollisionContext context){return switch(state.getValue(AXIS)){case X->X;case Y->Y;case Z->Z;};}
    }
    static void creative(net.minecraftforge.event.BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey().equals(net.minecraft.world.item.CreativeModeTabs.BUILDING_BLOCKS))
            ITEMS.getEntries().forEach(item->event.accept(item.get()));
    }
    private static final class BenchBlock extends FacingBlock {
        private static final VoxelShape NS=Block.box(0,0,3,16,9,13), EW=Block.box(3,0,0,13,9,16);
        BenchBlock(BlockBehaviour.Properties props){super(props);}
        @Override public VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,BlockPos pos,CollisionContext context){
            Direction d=state.getValue(FACING);
            return (d==Direction.EAST||d==Direction.WEST)?EW:NS;
        }
        @Override public InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
            if(player.isShiftKeyDown())return InteractionResult.PASS;
            if(!level.isClientSide){
                List<SeatEntity> existing=level.getEntitiesOfClass(SeatEntity.class,new AABB(pos));
                if(existing.isEmpty()){
                    SeatEntity seat=SEAT_ENTITY.get().create(level);
                    if(seat!=null){
                        seat.moveTo(pos.getX()+0.5,pos.getY()+0.42,pos.getZ()+0.5,player.getYRot(),0f);
                        level.addFreshEntity(seat);
                        player.startRiding(seat);
                    }
                }
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }
    private static final class StorageBlock extends Block implements EntityBlock {
        private final VoxelShape shape;
        StorageBlock(BlockBehaviour.Properties props,VoxelShape shape){super(props);this.shape=shape;}
        @Override public VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,BlockPos pos,CollisionContext context){return shape;}
        @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new StorageBlockEntity(pos,state);}
        @Override public InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
            if(level.isClientSide)return InteractionResult.SUCCESS;
            if(level.getBlockEntity(pos) instanceof StorageBlockEntity container){
                player.openMenu(container);
            }
            return InteractionResult.CONSUME;
        }
        @Override public void onRemove(BlockState state,Level level,BlockPos pos,BlockState newState,boolean moved){
            if(!state.is(newState.getBlock())){
                if(level.getBlockEntity(pos) instanceof StorageBlockEntity container){
                    Containers.dropContents(level,pos,container);
                }
                super.onRemove(state,level,pos,newState,moved);
            }
        }
    }
    private static class FacingBlock extends HorizontalDirectionalBlock {
        FacingBlock(BlockBehaviour.Properties props){super(props);registerDefaultState(stateDefinition.any().setValue(FACING,Direction.NORTH));}
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder){builder.add(FACING);}
        @Override public BlockState getStateForPlacement(BlockPlaceContext ctx){return defaultBlockState().setValue(FACING,ctx.getHorizontalDirection().getOpposite());}
    }
    private static final class ShapeBlock extends Block {
        private final VoxelShape shape;
        ShapeBlock(BlockBehaviour.Properties props,VoxelShape shape){super(props);this.shape=shape;}
        @Override public VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,net.minecraft.core.BlockPos pos,CollisionContext context){return shape;}
    }
    private static final class DirectionalShapeBlock extends FacingBlock {
        private final VoxelShape north,south,east,west;
        DirectionalShapeBlock(BlockBehaviour.Properties props,VoxelShape north,VoxelShape south,VoxelShape east,VoxelShape west){
            super(props);this.north=north;this.south=south;this.east=east;this.west=west;
        }
        @Override public VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,net.minecraft.core.BlockPos pos,CollisionContext context){
            return switch(state.getValue(FACING)){case SOUTH->south;case EAST->east;case WEST->west;default->north;};
        }
    }

    public static final class ColonialBalconyBlock extends FacingBlock {
        public static final net.minecraft.world.level.block.state.properties.EnumProperty<net.minecraft.world.level.block.state.properties.StairsShape> SHAPE =
            net.minecraft.world.level.block.state.properties.BlockStateProperties.STAIRS_SHAPE;
        private static final VoxelShape FLOOR = Block.box(0,0,0,16,3,16);
        private static final VoxelShape RAIL_N = Block.box(0,3,0,16,13,2);
        private static final VoxelShape RAIL_S = Block.box(0,3,14,16,13,16);
        private static final VoxelShape RAIL_E = Block.box(14,3,0,16,13,16);
        private static final VoxelShape RAIL_W = Block.box(0,3,0,2,13,16);

        ColonialBalconyBlock(BlockBehaviour.Properties props) {
            super(props);
            registerDefaultState(defaultBlockState().setValue(SHAPE, net.minecraft.world.level.block.state.properties.StairsShape.STRAIGHT));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(SHAPE);
        }

        @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
            BlockPos pos = ctx.getClickedPos();
            BlockState base = defaultBlockState().setValue(FACING, ctx.getHorizontalDirection().getOpposite());
            return base.setValue(SHAPE, computeShape(base, ctx.getLevel(), pos));
        }

        @Override public BlockState updateShape(BlockState state, Direction dir, BlockState neighborState, net.minecraft.world.level.LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
            return dir.getAxis().isHorizontal() ? state.setValue(SHAPE, computeShape(state, level, pos)) : super.updateShape(state, dir, neighborState, level, pos, neighborPos);
        }

        private static net.minecraft.world.level.block.state.properties.StairsShape computeShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos) {
            Direction facing = state.getValue(FACING);
            BlockState front = level.getBlockState(pos.relative(facing));
            if (front.getBlock() instanceof ColonialBalconyBlock) {
                Direction ff = front.getValue(FACING);
                if (ff.getAxis() != facing.getAxis() && isDifferentOrientation(state, level, pos, ff.getOpposite())) {
                    return ff == facing.getCounterClockWise()
                        ? net.minecraft.world.level.block.state.properties.StairsShape.OUTER_LEFT
                        : net.minecraft.world.level.block.state.properties.StairsShape.OUTER_RIGHT;
                }
            }
            BlockState back = level.getBlockState(pos.relative(facing.getOpposite()));
            if (back.getBlock() instanceof ColonialBalconyBlock) {
                Direction bf = back.getValue(FACING);
                if (bf.getAxis() != facing.getAxis() && isDifferentOrientation(state, level, pos, bf)) {
                    return bf == facing.getCounterClockWise()
                        ? net.minecraft.world.level.block.state.properties.StairsShape.INNER_LEFT
                        : net.minecraft.world.level.block.state.properties.StairsShape.INNER_RIGHT;
                }
            }
            return net.minecraft.world.level.block.state.properties.StairsShape.STRAIGHT;
        }

        private static boolean isDifferentOrientation(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, Direction dir) {
            BlockState other = level.getBlockState(pos.relative(dir));
            return !(other.getBlock() instanceof ColonialBalconyBlock) || other.getValue(FACING) != state.getValue(FACING);
        }

        @Override public VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, CollisionContext context) {
            Direction f = state.getValue(FACING);
            var s = state.getValue(SHAPE);
            VoxelShape main = switch (f) { case SOUTH -> RAIL_S; case EAST -> RAIL_E; case WEST -> RAIL_W; default -> RAIL_N; };
            return switch (s) {
                case INNER_LEFT -> Shapes.or(FLOOR, main, switch (f.getCounterClockWise()) { case SOUTH -> RAIL_S; case EAST -> RAIL_E; case WEST -> RAIL_W; default -> RAIL_N; });
                case INNER_RIGHT -> Shapes.or(FLOOR, main, switch (f.getClockWise()) { case SOUTH -> RAIL_S; case EAST -> RAIL_E; case WEST -> RAIL_W; default -> RAIL_N; });
                case OUTER_LEFT -> Shapes.or(FLOOR, cornerPost(f, true));
                case OUTER_RIGHT -> Shapes.or(FLOOR, cornerPost(f, false));
                default -> Shapes.or(FLOOR, main);
            };
        }

        private static VoxelShape cornerPost(Direction f, boolean left) {
            return switch (f) {
                case NORTH -> left ? Block.box(0,3,0,2,13,2) : Block.box(14,3,0,16,13,2);
                case SOUTH -> left ? Block.box(14,3,14,16,13,16) : Block.box(0,3,14,2,13,16);
                case EAST -> left ? Block.box(14,3,0,16,13,2) : Block.box(14,3,14,16,13,16);
                default -> left ? Block.box(0,3,14,2,13,16) : Block.box(0,3,0,2,13,2);
            };
        }
    }
}
