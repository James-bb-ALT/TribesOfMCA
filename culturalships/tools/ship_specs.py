"""Parametric architectural specifications for all 23 original Cultural Ships vessels."""

from dataclasses import dataclass, field
from typing import List, Tuple

# Small Ships renders models with scale(-1.3, -1.3, 1.3), where 16 px = 1.0 unscaled block.
# Therefore 1 world block = 16 / 1.3 = 12.307692 model pixels.
PX_PER_BLOCK = 16.0 / 1.3


@dataclass
class MastSpec:
    x_px: float
    height_px: float
    yard_width_px: float
    radius_px: float = 1.2
    sail_style: str = "square"  # square | viking | gaff | lateen
    topsail_height_px: float = 0.0
    crows_nest: bool = False


@dataclass
class VesselSpec:
    ship_id: str
    civilization: str
    display_name: str
    class_name: str
    hull_family: str  # dugout | bark_canoe | river_pirogue | maya_canoe | clinker | ocean_ship
    length_blocks: float
    width_blocks: float
    hull_depth_px: float
    freeboard_px: float
    bow_sheer_px: float
    stern_sheer_px: float
    taper_power: float
    thwart_count: int
    oar_pairs: int
    has_rudder: bool = False
    has_canopy: bool = False
    canopy_style: str = "none"  # none | awning | maya_thatch
    cargo_clusters: int = 1
    cargo_style: str = "sacks"  # sacks | baskets | ceramic | barrels
    ornament_style: str = "plain"  # plain | guarani | quill | hausa | maya | serpent | pirate
    shields_per_side: int = 0
    cannon_ports_per_side: int = 0
    bowsprit_px: float = 0.0
    raised_forecastle_px: float = 0.0
    raised_quarterdeck_px: float = 0.0
    masts: List[MastSpec] = field(default_factory=list)
    propulsion: str = "OAR"  # OAR | SAIL | OAR_AND_SAIL
    biome_hint: str = "neutral"
    dockyard_build_time: int = 800
    dockyard_ingredients: List[Tuple[str, bool, int]] = field(default_factory=list)  # (id, is_tag, count)

    @property
    def length_px(self) -> float:
        return self.length_blocks * PX_PER_BLOCK

    @property
    def width_px(self) -> float:
        return self.width_blocks * PX_PER_BLOCK

    @property
    def has_sails(self) -> bool:
        return bool(self.masts)


def to_pascal(ship_id: str) -> str:
    return "".join(part.capitalize() for part in ship_id.split("_"))


def get_vessel_specs() -> List[VesselSpec]:
    return [
        # =====================================================================
        # 1. GUARANI — Monoxylous Dugout Canoes (Igaras)
        # =====================================================================
        VesselSpec(
            ship_id="guarani_igara_small",
            civilization="guarani",
            display_name="Igara Pequena",
            class_name="GuaraniIgaraSmall",
            hull_family="dugout",
            length_blocks=3.0, width_blocks=1.15,
            hull_depth_px=4.5, freeboard_px=5.5,
            bow_sheer_px=3.5, stern_sheer_px=2.5, taper_power=1.65,
            thwart_count=2, oar_pairs=1,
            cargo_clusters=1, cargo_style="baskets", ornament_style="guarani",
            dockyard_build_time=600,
            dockyard_ingredients=[("minecraft:planks", True, 16), ("minecraft:wooden_shovel", False, 2)],
        ),
        VesselSpec(
            ship_id="guarani_igara_medium",
            civilization="guarani",
            display_name="Igara Media",
            class_name="GuaraniIgaraMedium",
            hull_family="dugout",
            length_blocks=4.6, width_blocks=1.35,
            hull_depth_px=5.0, freeboard_px=6.5,
            bow_sheer_px=4.5, stern_sheer_px=3.0, taper_power=1.55,
            thwart_count=4, oar_pairs=2,
            cargo_clusters=2, cargo_style="baskets", ornament_style="guarani",
            dockyard_build_time=900,
            dockyard_ingredients=[("minecraft:planks", True, 28), ("minecraft:wooden_shovel", False, 4), ("minecraft:chest", False, 1)],
        ),
        VesselSpec(
            ship_id="guarani_igara_large",
            civilization="guarani",
            display_name="Igara Grande",
            class_name="GuaraniIgaraLarge",
            hull_family="dugout",
            length_blocks=6.8, width_blocks=1.60,
            hull_depth_px=5.5, freeboard_px=7.5,
            bow_sheer_px=5.5, stern_sheer_px=4.0, taper_power=1.45,
            thwart_count=6, oar_pairs=3,
            cargo_clusters=3, cargo_style="baskets", ornament_style="guarani",
            dockyard_build_time=1400,
            dockyard_ingredients=[("minecraft:planks", True, 48), ("minecraft:wooden_shovel", False, 6), ("minecraft:chest", False, 2)],
        ),

        # =====================================================================
        # 2. HAUDENOSAUNEE — Stitched Birch-Bark Canoes
        # =====================================================================
        VesselSpec(
            ship_id="haudenosaunee_bark_canoe_small",
            civilization="haudenosaunee",
            display_name="Canoa de Casca Pequena",
            class_name="HaudenosauneeBarkCanoeSmall",
            hull_family="bark_canoe",
            length_blocks=3.1, width_blocks=1.05,
            hull_depth_px=4.0, freeboard_px=6.0,
            bow_sheer_px=6.5, stern_sheer_px=5.5, taper_power=1.9,
            thwart_count=2, oar_pairs=1,
            cargo_clusters=1, cargo_style="sacks", ornament_style="quill",
            dockyard_build_time=600,
            dockyard_ingredients=[("minecraft:planks", True, 12), ("minecraft:string", False, 8), ("minecraft:wooden_shovel", False, 2)],
        ),
        VesselSpec(
            ship_id="haudenosaunee_travel_canoe",
            civilization="haudenosaunee",
            display_name="Canoa de Viagem",
            class_name="HaudenosauneeTravelCanoe",
            hull_family="bark_canoe",
            length_blocks=4.8, width_blocks=1.25,
            hull_depth_px=4.5, freeboard_px=6.8,
            bow_sheer_px=7.5, stern_sheer_px=6.5, taper_power=1.8,
            thwart_count=4, oar_pairs=2,
            cargo_clusters=2, cargo_style="sacks", ornament_style="quill",
            dockyard_build_time=950,
            dockyard_ingredients=[("minecraft:planks", True, 24), ("minecraft:string", False, 14), ("minecraft:wooden_shovel", False, 4), ("minecraft:chest", False, 1)],
        ),
        VesselSpec(
            ship_id="haudenosaunee_collective_canoe",
            civilization="haudenosaunee",
            display_name="Canoa Coletiva",
            class_name="HaudenosauneeCollectiveCanoe",
            hull_family="bark_canoe",
            length_blocks=7.0, width_blocks=1.50,
            hull_depth_px=5.0, freeboard_px=7.5,
            bow_sheer_px=9.0, stern_sheer_px=7.5, taper_power=1.7,
            thwart_count=6, oar_pairs=4,
            cargo_clusters=3, cargo_style="sacks", ornament_style="quill",
            dockyard_build_time=1450,
            dockyard_ingredients=[("minecraft:planks", True, 40), ("minecraft:string", False, 20), ("minecraft:wooden_shovel", False, 6), ("minecraft:chest", False, 2)],
        ),

        # =====================================================================
        # 3. HAUSA — Broad River Skiffs, Ferries, and Covered Merchant Barges
        # =====================================================================
        VesselSpec(
            ship_id="hausa_kwale_kwale",
            civilization="hausa",
            display_name="Kwale-Kwale",
            class_name="HausaKwaleKwale",
            hull_family="river_pirogue",
            length_blocks=3.8, width_blocks=1.30,
            hull_depth_px=4.5, freeboard_px=6.5,
            bow_sheer_px=5.0, stern_sheer_px=4.0, taper_power=1.4,
            thwart_count=2, oar_pairs=1,
            cargo_clusters=1, cargo_style="ceramic", ornament_style="hausa",
            dockyard_build_time=750,
            dockyard_ingredients=[("minecraft:planks", True, 22), ("minecraft:wooden_shovel", False, 2), ("minecraft:chest", False, 1)],
        ),
        VesselSpec(
            ship_id="hausa_abara",
            civilization="hausa",
            display_name="Abara",
            class_name="HausaAbara",
            hull_family="river_pirogue",
            length_blocks=5.8, width_blocks=1.95,
            hull_depth_px=5.5, freeboard_px=7.5,
            bow_sheer_px=6.0, stern_sheer_px=5.0, taper_power=1.25,
            thwart_count=4, oar_pairs=2,
            has_rudder=True,
            cargo_clusters=3, cargo_style="ceramic", ornament_style="hausa",
            dockyard_build_time=1350,
            dockyard_ingredients=[("minecraft:planks", True, 52), ("minecraft:wooden_shovel", False, 4), ("minecraft:chest", False, 2)],
        ),
        VesselSpec(
            ship_id="hausa_river_merchant",
            civilization="hausa",
            display_name="Barco Mercante Hauca",
            class_name="HausaRiverMerchant",
            hull_family="river_pirogue",
            length_blocks=8.6, width_blocks=2.75,
            hull_depth_px=6.5, freeboard_px=9.0,
            bow_sheer_px=7.0, stern_sheer_px=6.0, taper_power=1.15,
            thwart_count=5, oar_pairs=3,
            has_rudder=True, has_canopy=True, canopy_style="awning",
            cargo_clusters=4, cargo_style="ceramic", ornament_style="hausa",
            dockyard_build_time=2100,
            dockyard_ingredients=[("minecraft:planks", True, 96), ("minecraft:white_wool", False, 12), ("minecraft:string", False, 8), ("minecraft:chest", False, 4)],
        ),

        # =====================================================================
        # 4. MAYA — Stepped Cedar Canoes & Covered Merchant Flagship
        # =====================================================================
        VesselSpec(
            ship_id="maya_fishing_canoe",
            civilization="maya",
            display_name="Canoa de Pesca Maia",
            class_name="MayaFishingCanoe",
            hull_family="maya_canoe",
            length_blocks=3.2, width_blocks=1.15,
            hull_depth_px=4.5, freeboard_px=6.0,
            bow_sheer_px=5.0, stern_sheer_px=4.5, taper_power=1.55,
            thwart_count=2, oar_pairs=1,
            cargo_clusters=1, cargo_style="baskets", ornament_style="maya",
            dockyard_build_time=650,
            dockyard_ingredients=[("minecraft:planks", True, 18), ("minecraft:wooden_shovel", False, 2)],
        ),
        VesselSpec(
            ship_id="maya_transport_canoe",
            civilization="maya",
            display_name="Canoa de Transporte Maia",
            class_name="MayaTransportCanoe",
            hull_family="maya_canoe",
            length_blocks=5.3, width_blocks=1.55,
            hull_depth_px=5.0, freeboard_px=7.2,
            bow_sheer_px=6.5, stern_sheer_px=5.5, taper_power=1.40,
            thwart_count=4, oar_pairs=2,
            cargo_clusters=2, cargo_style="baskets", ornament_style="maya",
            dockyard_build_time=1150,
            dockyard_ingredients=[("minecraft:planks", True, 38), ("minecraft:wooden_shovel", False, 4), ("minecraft:chest", False, 2)],
        ),
        VesselSpec(
            ship_id="maya_merchant_canoe",
            civilization="maya",
            display_name="Canoa Mercante Maia",
            class_name="MayaMerchantCanoe",
            hull_family="maya_canoe",
            length_blocks=7.8, width_blocks=2.35,
            hull_depth_px=6.0, freeboard_px=8.5,
            bow_sheer_px=7.5, stern_sheer_px=6.5, taper_power=1.25,
            thwart_count=5, oar_pairs=3,
            has_rudder=True,
            cargo_clusters=4, cargo_style="ceramic", ornament_style="maya",
            dockyard_build_time=1950,
            dockyard_ingredients=[("minecraft:planks", True, 78), ("minecraft:wooden_shovel", False, 6), ("minecraft:chest", False, 4)],
        ),
        VesselSpec(
            ship_id="maya_covered_merchant_canoe",
            civilization="maya",
            display_name="Grande Canoa Coberta Maia",
            class_name="MayaCoveredMerchantCanoe",
            hull_family="maya_canoe",
            length_blocks=10.2, width_blocks=2.90,
            hull_depth_px=7.0, freeboard_px=10.0,
            bow_sheer_px=9.0, stern_sheer_px=8.0, taper_power=1.20,
            thwart_count=6, oar_pairs=4,
            has_rudder=True, has_canopy=True, canopy_style="maya_thatch",
            cargo_clusters=4, cargo_style="ceramic", ornament_style="maya",
            dockyard_build_time=2800,
            dockyard_ingredients=[("minecraft:planks", True, 124), ("minecraft:hay_block", False, 12), ("minecraft:string", False, 12), ("minecraft:chest", False, 6)],
        ),

        # =====================================================================
        # 5. NORDIC — Clinker Boats & Longships (+ Small Ships Drakkar link)
        # =====================================================================
        VesselSpec(
            ship_id="nordic_fishing_boat",
            civilization="nordic",
            display_name="Barco de Pesca Nordico",
            class_name="NordicFishingBoat",
            hull_family="clinker",
            length_blocks=4.3, width_blocks=1.65,
            hull_depth_px=5.5, freeboard_px=7.5,
            bow_sheer_px=7.5, stern_sheer_px=6.5, taper_power=1.55,
            thwart_count=3, oar_pairs=2,
            has_rudder=True,
            cargo_clusters=2, cargo_style="barrels", ornament_style="serpent",
            propulsion="OAR",
            dockyard_build_time=950,
            dockyard_ingredients=[("minecraft:planks", True, 36), ("minecraft:iron_nugget", False, 10), ("minecraft:wooden_shovel", False, 4)],
        ),
        VesselSpec(
            ship_id="nordic_karvi",
            civilization="nordic",
            display_name="Karvi",
            class_name="NordicKarvi",
            hull_family="clinker",
            length_blocks=6.4, width_blocks=2.15,
            hull_depth_px=6.5, freeboard_px=9.0,
            bow_sheer_px=12.0, stern_sheer_px=10.0, taper_power=1.5,
            thwart_count=4, oar_pairs=3,
            has_rudder=True,
            cargo_clusters=2, cargo_style="barrels", ornament_style="serpent",
            shields_per_side=3,
            masts=[MastSpec(x_px=-2.0, height_px=66.0, yard_width_px=34.0, sail_style="viking")],
            propulsion="OAR_AND_SAIL",
            dockyard_build_time=1800,
            dockyard_ingredients=[("minecraft:planks", True, 68), ("minecraft:white_wool", False, 16), ("minecraft:string", False, 12), ("minecraft:iron_nugget", False, 16)],
        ),
        VesselSpec(
            ship_id="nordic_knarr",
            civilization="nordic",
            display_name="Knarr",
            class_name="NordicKnarr",
            hull_family="clinker",
            length_blocks=8.2, width_blocks=3.60,
            hull_depth_px=10.5, freeboard_px=14.5,
            bow_sheer_px=11.0, stern_sheer_px=10.5, taper_power=1.05,
            thwart_count=4, oar_pairs=0,
            has_rudder=True,
            cargo_clusters=4, cargo_style="barrels", ornament_style="plain",
            masts=[MastSpec(x_px=2.0, height_px=86.0, yard_width_px=46.0, sail_style="viking")],
            propulsion="SAIL",
            dockyard_build_time=3000,
            dockyard_ingredients=[("minecraft:planks", True, 140), ("minecraft:white_wool", False, 28), ("minecraft:string", False, 18), ("minecraft:iron_nugget", False, 32)],
        ),
        VesselSpec(
            ship_id="nordic_snekkja",
            civilization="nordic",
            display_name="Snekkja",
            class_name="NordicSnekkja",
            hull_family="clinker",
            length_blocks=9.8, width_blocks=2.25,
            hull_depth_px=6.5, freeboard_px=9.5,
            bow_sheer_px=15.0, stern_sheer_px=13.0, taper_power=1.65,
            thwart_count=6, oar_pairs=4,
            has_rudder=True,
            cargo_clusters=2, cargo_style="barrels", ornament_style="serpent",
            shields_per_side=5,
            masts=[MastSpec(x_px=-1.5, height_px=82.0, yard_width_px=42.0, sail_style="viking")],
            propulsion="OAR_AND_SAIL",
            dockyard_build_time=2350,
            dockyard_ingredients=[("minecraft:planks", True, 92), ("minecraft:white_wool", False, 24), ("minecraft:string", False, 16), ("minecraft:iron_nugget", False, 20)],
        ),
        VesselSpec(
            ship_id="nordic_longship",
            civilization="nordic",
            display_name="Longship Nordico",
            class_name="NordicLongship",
            hull_family="clinker",
            length_blocks=11.5, width_blocks=2.45,
            hull_depth_px=7.0, freeboard_px=10.5,
            bow_sheer_px=18.0, stern_sheer_px=15.0, taper_power=1.65,
            thwart_count=8, oar_pairs=6,
            has_rudder=True,
            cargo_clusters=3, cargo_style="barrels", ornament_style="serpent",
            shields_per_side=7,
            masts=[MastSpec(x_px=-1.0, height_px=96.0, yard_width_px=50.0, sail_style="viking")],
            propulsion="OAR_AND_SAIL",
            dockyard_build_time=2900,
            dockyard_ingredients=[("minecraft:planks", True, 120), ("minecraft:white_wool", False, 32), ("minecraft:string", False, 24), ("minecraft:iron_nugget", False, 28)],
        ),

        # =====================================================================
        # 6. PIRATE — Caribbean & Ocean Sailing Fleet (+ Brigg & Galleon links)
        # =====================================================================
        VesselSpec(
            ship_id="pirate_boat",
            civilization="pirate",
            display_name="Bote Pirata",
            class_name="PirateBoat",
            hull_family="ocean_ship",
            length_blocks=3.6, width_blocks=1.45,
            hull_depth_px=5.0, freeboard_px=6.5,
            bow_sheer_px=4.0, stern_sheer_px=3.0, taper_power=1.45,
            thwart_count=3, oar_pairs=1,
            cargo_clusters=1, cargo_style="barrels", ornament_style="pirate",
            propulsion="OAR",
            dockyard_build_time=700,
            dockyard_ingredients=[("minecraft:planks", True, 24), ("minecraft:wooden_shovel", False, 2)],
        ),
        VesselSpec(
            ship_id="pirate_sloop",
            civilization="pirate",
            display_name="Sloop Pirata",
            class_name="PirateSloop",
            hull_family="ocean_ship",
            length_blocks=7.2, width_blocks=2.45,
            hull_depth_px=8.0, freeboard_px=11.0,
            bow_sheer_px=6.5, stern_sheer_px=7.0, taper_power=1.35,
            thwart_count=0, oar_pairs=0,
            has_rudder=True,
            cargo_clusters=2, cargo_style="barrels", ornament_style="pirate",
            cannon_ports_per_side=1, bowsprit_px=20.0, raised_quarterdeck_px=4.0,
            masts=[MastSpec(x_px=-2.0, height_px=96.0, yard_width_px=42.0, sail_style="gaff", topsail_height_px=20.0, crows_nest=True)],
            propulsion="SAIL",
            dockyard_build_time=2400,
            dockyard_ingredients=[("minecraft:planks", True, 96), ("minecraft:white_wool", False, 32), ("minecraft:string", False, 18), ("minecraft:iron_nugget", False, 24)],
        ),
        VesselSpec(
            ship_id="pirate_schooner",
            civilization="pirate",
            display_name="Escuna Pirata",
            class_name="PirateSchooner",
            hull_family="ocean_ship",
            length_blocks=9.2, width_blocks=2.85,
            hull_depth_px=9.0, freeboard_px=12.5,
            bow_sheer_px=7.5, stern_sheer_px=8.5, taper_power=1.35,
            thwart_count=0, oar_pairs=0,
            has_rudder=True,
            cargo_clusters=3, cargo_style="barrels", ornament_style="pirate",
            cannon_ports_per_side=2, bowsprit_px=26.0, raised_quarterdeck_px=5.0,
            masts=[
                MastSpec(x_px=-18.0, height_px=98.0, yard_width_px=40.0, sail_style="gaff", topsail_height_px=22.0, crows_nest=True),
                MastSpec(x_px=16.0, height_px=106.0, yard_width_px=44.0, sail_style="gaff", topsail_height_px=22.0),
            ],
            propulsion="SAIL",
            dockyard_build_time=3400,
            dockyard_ingredients=[("minecraft:planks", True, 168), ("minecraft:white_wool", False, 48), ("minecraft:string", False, 24), ("minecraft:iron_ingot", False, 8)],
        ),
        VesselSpec(
            ship_id="pirate_brigantine",
            civilization="pirate",
            display_name="Bergantim Pirata",
            class_name="PirateBrigantine",
            hull_family="ocean_ship",
            length_blocks=10.8, width_blocks=3.40,
            hull_depth_px=10.5, freeboard_px=14.0,
            bow_sheer_px=8.5, stern_sheer_px=9.5, taper_power=1.30,
            thwart_count=0, oar_pairs=0,
            has_rudder=True,
            cargo_clusters=4, cargo_style="barrels", ornament_style="pirate",
            cannon_ports_per_side=2, bowsprit_px=30.0, raised_forecastle_px=3.0, raised_quarterdeck_px=6.5,
            masts=[
                MastSpec(x_px=-22.0, height_px=112.0, yard_width_px=48.0, sail_style="square", topsail_height_px=26.0, crows_nest=True),
                MastSpec(x_px=18.0, height_px=116.0, yard_width_px=46.0, sail_style="gaff", topsail_height_px=24.0, crows_nest=True),
            ],
            propulsion="SAIL",
            dockyard_build_time=4000,
            dockyard_ingredients=[("minecraft:planks", True, 224), ("minecraft:white_wool", False, 64), ("minecraft:string", False, 28), ("minecraft:iron_ingot", False, 12)],
        ),
        VesselSpec(
            ship_id="pirate_frigate",
            civilization="pirate",
            display_name="Fragata Pirata",
            class_name="PirateFrigate",
            hull_family="ocean_ship",
            length_blocks=13.2, width_blocks=4.10,
            hull_depth_px=13.0, freeboard_px=18.0,
            bow_sheer_px=10.0, stern_sheer_px=12.0, taper_power=1.25,
            thwart_count=0, oar_pairs=0,
            has_rudder=True,
            cargo_clusters=4, cargo_style="barrels", ornament_style="pirate",
            cannon_ports_per_side=4, bowsprit_px=38.0, raised_forecastle_px=5.0, raised_quarterdeck_px=9.0,
            masts=[
                MastSpec(x_px=-40.0, height_px=118.0, yard_width_px=50.0, sail_style="square", topsail_height_px=26.0, crows_nest=True),
                MastSpec(x_px=0.0, height_px=138.0, yard_width_px=58.0, sail_style="square", topsail_height_px=30.0, crows_nest=True),
                MastSpec(x_px=38.0, height_px=106.0, yard_width_px=40.0, sail_style="gaff", topsail_height_px=20.0),
            ],
            propulsion="SAIL",
            dockyard_build_time=4900,
            dockyard_ingredients=[("minecraft:planks", True, 312), ("minecraft:white_wool", False, 104), ("minecraft:string", False, 44), ("minecraft:iron_ingot", False, 24)],
        ),
    ]
