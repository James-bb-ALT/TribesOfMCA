package dev.arandu.culturalships.registry;

import com.talhanation.smallships.api.ShipItems;
import com.talhanation.smallships.api.ShipRegistry;
import com.talhanation.smallships.api.ShipType;
import dev.arandu.culturalships.entity.CulturalShipEntities;
import dev.arandu.culturalships.entity.CulturalShipEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Registers Cultural Ships entities, dockyard ShipTypes, boat wood items, and dedicated creative tab.
 */
public final class CulturalShipRegistry {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, CulturalShipCatalog.MOD_ID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CulturalShipCatalog.MOD_ID);

    private static final Map<String, RegistryObject<EntityType<CulturalShipEntity>>> ENTITIES = new LinkedHashMap<>();
    private static final Map<String, ShipType> SHIP_TYPES = new LinkedHashMap<>();

    static {
        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            String shipId = def.id();
            RegistryObject<EntityType<CulturalShipEntity>> registered = ENTITY_TYPES.register(
                shipId,
                () -> EntityType.Builder.<CulturalShipEntity>of(
                        (entityType, level) -> CulturalShipEntities.create(shipId, entityType, level),
                        MobCategory.MISC
                    )
                    .sized(def.entityWidth(), def.entityHeight())
                    .clientTrackingRange(20)
                    .updateInterval(10)
                    .setShouldReceiveVelocityUpdates(true)
                    .build(new ResourceLocation(CulturalShipCatalog.MOD_ID, shipId).toString())
            );
            ENTITIES.put(shipId, registered);
        }
    }

    public static final RegistryObject<CreativeModeTab> CULTURAL_SHIPS_TAB = CREATIVE_TABS.register(
        "cultural_ships_tab",
        () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.culturalships"))
            .icon(() -> {
                Item icon = ShipItems.get(new ResourceLocation(CulturalShipCatalog.MOD_ID, "guarani_igara_small"), Boat.Type.OAK);
                return icon != null ? new ItemStack(icon) : ItemStack.EMPTY;
            })
            .displayItems((parameters, output) -> {
                for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
                    ResourceLocation id = new ResourceLocation(CulturalShipCatalog.MOD_ID, def.id());
                    for (Boat.Type wood : Boat.Type.values()) {
                        Item item = ShipItems.get(id, wood);
                        if (item != null) {
                            output.accept(item);
                        }
                    }
                }
            })
            .build()
    );

    private CulturalShipRegistry() {
    }

    public static void init(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
        // Must run during mod construction before RegisterEvent so ShipItemsImpl binds to our modEventBus.
        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            String shipId = def.id();
            ShipItems.register(CulturalShipCatalog.MOD_ID, shipId, (level, x, y, z) -> summon(shipId, level, x, y, z));
        }
    }

    public static void registerShipTypes() {
        for (CulturalShipDefinition def : CulturalShipCatalog.custom()) {
            String shipId = def.id();
            ResourceLocation id = new ResourceLocation(CulturalShipCatalog.MOD_ID, shipId);
            if (ShipRegistry.get(id) != null) {
                continue;
            }
            ShipType.Builder builder = ShipType.builder(id, (level, x, y, z) -> summon(shipId, level, x, y, z))
                .buildTime(def.dockyardBuildTime());
            for (CulturalShipDefinition.RecipeIngredientSpec spec : def.dockyardIngredients()) {
                ResourceLocation rl = new ResourceLocation(spec.id());
                if (spec.isTag()) {
                    builder.ingredient(TagKey.create(Registries.ITEM, rl), spec.amount());
                } else {
                    builder.ingredient(BuiltInRegistries.ITEM.get(rl), spec.amount());
                }
            }
            SHIP_TYPES.put(shipId, ShipRegistry.register(builder.build()));
        }
    }

    public static CulturalShipEntity summon(String shipId, net.minecraft.world.level.Level level, double x, double y, double z) {
        EntityType<CulturalShipEntity> type = entityType(shipId);
        CulturalShipEntity ship = CulturalShipEntities.create(shipId, type, level);
        ship.setPos(x, y, z);
        ship.xo = x;
        ship.yo = y;
        ship.zo = z;
        return ship;
    }

    public static EntityType<CulturalShipEntity> entityType(String shipId) {
        RegistryObject<EntityType<CulturalShipEntity>> obj = ENTITIES.get(shipId);
        if (obj == null) {
            throw new IllegalArgumentException("Unregistered ship EntityType: " + shipId);
        }
        return obj.get();
    }

    public static Map<String, RegistryObject<EntityType<CulturalShipEntity>>> entities() {
        return Collections.unmodifiableMap(ENTITIES);
    }

    public static Map<String, ShipType> registeredShipTypes() {
        return Collections.unmodifiableMap(SHIP_TYPES);
    }
}
