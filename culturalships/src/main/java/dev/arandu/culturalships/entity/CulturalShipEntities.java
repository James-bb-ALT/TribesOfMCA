package dev.arandu.culturalships.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Distinct concrete entity subclasses for each custom vessel so Small Ships' per-Class
 * SailModel / ShipRenderRegistry binds cleanly without collisions.
 */
public final class CulturalShipEntities {
    private static final Map<String, Class<? extends CulturalShipEntity>> ENTITY_CLASSES = new LinkedHashMap<>();
    private static final Map<Class<?>, String> IDS_BY_CLASS = new LinkedHashMap<>();

    static {
        reg("guarani_igara_small", GuaraniIgaraSmallEntity.class);
        reg("guarani_igara_medium", GuaraniIgaraMediumEntity.class);
        reg("guarani_igara_large", GuaraniIgaraLargeEntity.class);

        reg("haudenosaunee_bark_canoe_small", HaudenosauneeBarkCanoeSmallEntity.class);
        reg("haudenosaunee_travel_canoe", HaudenosauneeTravelCanoeEntity.class);
        reg("haudenosaunee_collective_canoe", HaudenosauneeCollectiveCanoeEntity.class);

        reg("hausa_kwale_kwale", HausaKwaleKwaleEntity.class);
        reg("hausa_abara", HausaAbaraEntity.class);
        reg("hausa_river_merchant", HausaRiverMerchantEntity.class);

        reg("maya_fishing_canoe", MayaFishingCanoeEntity.class);
        reg("maya_transport_canoe", MayaTransportCanoeEntity.class);
        reg("maya_merchant_canoe", MayaMerchantCanoeEntity.class);
        reg("maya_covered_merchant_canoe", MayaCoveredMerchantCanoeEntity.class);

        reg("nordic_fishing_boat", NordicFishingBoatEntity.class);
        reg("nordic_karvi", NordicKarviEntity.class);
        reg("nordic_knarr", NordicKnarrEntity.class);
        reg("nordic_snekkja", NordicSnekkjaEntity.class);
        reg("nordic_longship", NordicLongshipEntity.class);

        reg("pirate_boat", PirateBoatEntity.class);
        reg("pirate_sloop", PirateSloopEntity.class);
        reg("pirate_schooner", PirateSchoonerEntity.class);
        reg("pirate_brigantine", PirateBrigantineEntity.class);
        reg("pirate_frigate", PirateFrigateEntity.class);
    }

    private static void reg(String shipId, Class<? extends CulturalShipEntity> cls) {
        ENTITY_CLASSES.put(shipId, cls);
        IDS_BY_CLASS.put(cls, shipId);
    }

    private CulturalShipEntities() {
    }

    public static String idFor(Class<?> entityClass) {
        String id = IDS_BY_CLASS.get(entityClass);
        if (id == null) {
            throw new IllegalArgumentException("Unmapped cultural ship entity class: " + entityClass.getName());
        }
        return id;
    }

    public static Map<String, Class<? extends CulturalShipEntity>> entityClasses() {
        return Collections.unmodifiableMap(ENTITY_CLASSES);
    }

    public static Class<? extends CulturalShipEntity> classFor(String shipId) {
        Class<? extends CulturalShipEntity> cls = ENTITY_CLASSES.get(shipId);
        if (cls == null) {
            throw new IllegalArgumentException("Missing entity class mapping for " + shipId);
        }
        return cls;
    }

    public static CulturalShipEntity create(String shipId, EntityType<? extends Boat> type, Level level) {
        return switch (shipId) {
            case "guarani_igara_small" -> new GuaraniIgaraSmallEntity(type, level);
            case "guarani_igara_medium" -> new GuaraniIgaraMediumEntity(type, level);
            case "guarani_igara_large" -> new GuaraniIgaraLargeEntity(type, level);
            case "haudenosaunee_bark_canoe_small" -> new HaudenosauneeBarkCanoeSmallEntity(type, level);
            case "haudenosaunee_travel_canoe" -> new HaudenosauneeTravelCanoeEntity(type, level);
            case "haudenosaunee_collective_canoe" -> new HaudenosauneeCollectiveCanoeEntity(type, level);
            case "hausa_kwale_kwale" -> new HausaKwaleKwaleEntity(type, level);
            case "hausa_abara" -> new HausaAbaraEntity(type, level);
            case "hausa_river_merchant" -> new HausaRiverMerchantEntity(type, level);
            case "maya_fishing_canoe" -> new MayaFishingCanoeEntity(type, level);
            case "maya_transport_canoe" -> new MayaTransportCanoeEntity(type, level);
            case "maya_merchant_canoe" -> new MayaMerchantCanoeEntity(type, level);
            case "maya_covered_merchant_canoe" -> new MayaCoveredMerchantCanoeEntity(type, level);
            case "nordic_fishing_boat" -> new NordicFishingBoatEntity(type, level);
            case "nordic_karvi" -> new NordicKarviEntity(type, level);
            case "nordic_knarr" -> new NordicKnarrEntity(type, level);
            case "nordic_snekkja" -> new NordicSnekkjaEntity(type, level);
            case "nordic_longship" -> new NordicLongshipEntity(type, level);
            case "pirate_boat" -> new PirateBoatEntity(type, level);
            case "pirate_sloop" -> new PirateSloopEntity(type, level);
            case "pirate_schooner" -> new PirateSchoonerEntity(type, level);
            case "pirate_brigantine" -> new PirateBrigantineEntity(type, level);
            case "pirate_frigate" -> new PirateFrigateEntity(type, level);
            default -> throw new IllegalArgumentException("Unknown cultural ship id: " + shipId);
        };
    }

    public static final class GuaraniIgaraSmallEntity extends CulturalOarShipEntity {
        public GuaraniIgaraSmallEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "guarani_igara_small"); }
    }
    public static final class GuaraniIgaraMediumEntity extends CulturalOarShipEntity {
        public GuaraniIgaraMediumEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "guarani_igara_medium"); }
    }
    public static final class GuaraniIgaraLargeEntity extends CulturalOarShipEntity {
        public GuaraniIgaraLargeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "guarani_igara_large"); }
    }
    public static final class HaudenosauneeBarkCanoeSmallEntity extends CulturalOarShipEntity {
        public HaudenosauneeBarkCanoeSmallEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "haudenosaunee_bark_canoe_small"); }
    }
    public static final class HaudenosauneeTravelCanoeEntity extends CulturalOarShipEntity {
        public HaudenosauneeTravelCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "haudenosaunee_travel_canoe"); }
    }
    public static final class HaudenosauneeCollectiveCanoeEntity extends CulturalOarShipEntity {
        public HaudenosauneeCollectiveCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "haudenosaunee_collective_canoe"); }
    }
    public static final class HausaKwaleKwaleEntity extends CulturalOarShipEntity {
        public HausaKwaleKwaleEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "hausa_kwale_kwale"); }
    }
    public static final class HausaAbaraEntity extends CulturalOarShipEntity {
        public HausaAbaraEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "hausa_abara"); }
    }
    public static final class HausaRiverMerchantEntity extends CulturalOarShipEntity {
        public HausaRiverMerchantEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "hausa_river_merchant"); }
    }
    public static final class MayaFishingCanoeEntity extends CulturalOarShipEntity {
        public MayaFishingCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "maya_fishing_canoe"); }
    }
    public static final class MayaTransportCanoeEntity extends CulturalOarShipEntity {
        public MayaTransportCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "maya_transport_canoe"); }
    }
    public static final class MayaMerchantCanoeEntity extends CulturalOarShipEntity {
        public MayaMerchantCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "maya_merchant_canoe"); }
    }
    public static final class MayaCoveredMerchantCanoeEntity extends CulturalOarShipEntity {
        public MayaCoveredMerchantCanoeEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "maya_covered_merchant_canoe"); }
    }
    public static final class NordicFishingBoatEntity extends CulturalOarShipEntity {
        public NordicFishingBoatEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "nordic_fishing_boat"); }
    }
    public static final class NordicKarviEntity extends CulturalOarSailShipEntity {
        public NordicKarviEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "nordic_karvi"); }
    }
    public static final class NordicKnarrEntity extends CulturalSailShipEntity {
        public NordicKnarrEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "nordic_knarr"); }
    }
    public static final class NordicSnekkjaEntity extends CulturalOarSailShipEntity {
        public NordicSnekkjaEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "nordic_snekkja"); }
    }
    public static final class NordicLongshipEntity extends CulturalOarSailShipEntity {
        public NordicLongshipEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "nordic_longship"); }
    }
    public static final class PirateBoatEntity extends CulturalOarShipEntity {
        public PirateBoatEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "pirate_boat"); }
    }
    public static final class PirateSloopEntity extends CulturalArmedSailShipEntity {
        public PirateSloopEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "pirate_sloop"); }
    }
    public static final class PirateSchoonerEntity extends CulturalArmedSailShipEntity {
        public PirateSchoonerEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "pirate_schooner"); }
    }
    public static final class PirateBrigantineEntity extends CulturalArmedSailShipEntity {
        public PirateBrigantineEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "pirate_brigantine"); }
    }
    public static final class PirateFrigateEntity extends CulturalArmedSailShipEntity {
        public PirateFrigateEntity(EntityType<? extends Boat> type, Level level) { super(type, level, "pirate_frigate"); }
    }
}
