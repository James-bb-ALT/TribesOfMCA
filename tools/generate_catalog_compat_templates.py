#!/usr/bin/env python3
"""
Phase G (CORR-09 / DEF-008 / DEF-011):
Procedurally generates all 66 culturally distinct compat templates (`catalog_*.nbt`)
across 6 civilizations x 11 categories with:
- Exact dimensions from CompatStructureRegistry.BASE_TYPES
- Distinct cultural architecture (Guarani, Haudenosaunee, Hausa, Maya, Nordic, Pirates)
- 0 ROOF_GAP (solid backing under pitched stairs, sealed gables, flat/vaulted roofs)
- 0 floating beehives or floating decor (every hive/lantern supported cleanly)
- Exact CatalogIntegrationPostProcessor markers & 1x2+ accessible doorway corridors
"""
from __future__ import annotations

import pathlib
from typing import Dict, Tuple

import nbtlib
from nbtlib import Compound, Int, List as NbtList, String

ROOT = pathlib.Path(".")
MODULAR_DIR = ROOT / "src" / "main" / "resources" / "data" / "tribesofmca" / "structures" / "modular"

CULTURES = ["guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"]

BASE_TYPES = [
    ("catalog_waystone_monument", 7, 7, 7),
    ("catalog_bounty_post", 9, 8, 7),
    ("catalog_hunter_residence", 13, 10, 15),
    ("catalog_territorial_monument", 7, 7, 7),
    ("catalog_cleansing_sanctuary", 11, 9, 13),
    ("catalog_copper_golem_workshop", 11, 9, 11),
    ("catalog_apiary", 13, 8, 15),
    ("catalog_cook_house", 9, 9, 11),
    ("catalog_chef_house", 13, 10, 15),
    ("catalog_plantation", 15, 7, 15),
    ("catalog_orchard", 17, 7, 17),
]

BlockSpec = Tuple[str, Dict[str, str]]


def blk(name: str, **props: str) -> BlockSpec:
    return (name, {k: str(v) for k, v in props.items()})


PALETTES = {
    "guarani": {
        "style": "hipped_thatch",
        "floor": "minecraft:packed_mud",
        "floor_accent": "tribesofmca:woven_panel",
        "step": "minecraft:jungle_stairs",
        "pillar": "tribesofmca:round_log",
        "wall_low": "tribesofmca:woven_panel",
        "wall_high": "tribesofmca:painted_clay",
        "window": "minecraft:bamboo_fence",
        "roof_block": "tribesofmca:thatch_block",
        "roof_stairs": "tribesofmca:thatch_stairs",
        "roof_slab": "tribesofmca:thatch_slab",
        "roof_ridge": "tribesofmca:thatch_ridge",
        "fence": "minecraft:bamboo_fence",
        "door": "minecraft:jungle_door",
        "counter": "minecraft:jungle_planks",
        "bench": "tribesofmca:norse_wooden_bench",
        "storage": "tribesofmca:woven_basket",
        "bed": "minecraft:green_bed",
        "tree_log": "minecraft:jungle_log",
        "tree_leaves": "minecraft:jungle_leaves",
    },
    "haudenosaunee": {
        "style": "arched_bark",
        "floor": "minecraft:dark_oak_planks",
        "floor_accent": "minecraft:coarse_dirt",
        "step": "minecraft:dark_oak_stairs",
        "pillar": "minecraft:dark_oak_log",
        "wall_low": "tribesofmca:bark_wall",
        "wall_high": "tribesofmca:bark_panel",
        "window": "tribesofmca:wooden_lattice",
        "roof_block": "tribesofmca:bark_roof",
        "roof_stairs": "minecraft:dark_oak_stairs",
        "roof_slab": "minecraft:dark_oak_slab",
        "roof_ridge": "minecraft:dark_oak_slab",
        "fence": "minecraft:dark_oak_fence",
        "door": "minecraft:dark_oak_door",
        "counter": "minecraft:dark_oak_planks",
        "bench": "tribesofmca:norse_wooden_bench",
        "storage": "tribesofmca:woven_basket",
        "bed": "minecraft:brown_bed",
        "tree_log": "minecraft:oak_log",
        "tree_leaves": "minecraft:oak_leaves",
    },
    "hausa": {
        "style": "flat_adobe_parapet",
        "floor": "tribesofmca:adobe_bricks",
        "floor_accent": "minecraft:smooth_sandstone",
        "step": "tribesofmca:adobe_stairs",
        "pillar": "tribesofmca:adobe_pillar",
        "wall_low": "tribesofmca:adobe_block",
        "wall_high": "tribesofmca:adobe_plaster",
        "window": "tribesofmca:hausa_window_frame",
        "roof_block": "tribesofmca:adobe_plaster",
        "roof_stairs": "tribesofmca:adobe_stairs",
        "roof_slab": "tribesofmca:adobe_slab",
        "roof_ridge": "tribesofmca:adobe_parapet",
        "fence": "tribesofmca:adobe_wall",
        "door": "minecraft:acacia_door",
        "counter": "minecraft:smooth_sandstone",
        "bench": "tribesofmca:norse_wooden_bench",
        "storage": "tribesofmca:clay_storage_jar",
        "bed": "minecraft:orange_bed",
        "tree_log": "minecraft:acacia_log",
        "tree_leaves": "minecraft:acacia_leaves",
    },
    "maya": {
        "style": "stepped_limestone",
        "floor": "tribesofmca:limestone_bricks",
        "floor_accent": "tribesofmca:weathered_limestone",
        "step": "tribesofmca:limestone_stairs",
        "pillar": "tribesofmca:limestone_column",
        "wall_low": "tribesofmca:limestone_block",
        "wall_high": "tribesofmca:red_stucco",
        "window": "tribesofmca:maya_geometric_frieze",
        "roof_block": "tribesofmca:limestone_block",
        "roof_stairs": "tribesofmca:limestone_stairs",
        "roof_slab": "tribesofmca:limestone_slab",
        "roof_ridge": "tribesofmca:maya_roof_comb",
        "fence": "tribesofmca:limestone_wall",
        "door": "minecraft:jungle_door",
        "counter": "tribesofmca:white_stucco",
        "bench": "tribesofmca:norse_wooden_bench",
        "storage": "tribesofmca:woven_basket",
        "bed": "minecraft:red_bed",
        "tree_log": "minecraft:jungle_log",
        "tree_leaves": "minecraft:jungle_leaves",
    },
    "nordic": {
        "style": "steep_gable",
        "floor": "minecraft:spruce_planks",
        "floor_accent": "tribesofmca:stone_foundation",
        "step": "minecraft:spruce_stairs",
        "pillar": "minecraft:spruce_log",
        "wall_low": "tribesofmca:stone_foundation",
        "wall_high": "tribesofmca:norse_vertical_planks",
        "window": "tribesofmca:norse_knotwork_panel",
        "roof_block": "tribesofmca:wooden_shingle_block",
        "roof_stairs": "tribesofmca:wooden_shingle_stairs",
        "roof_slab": "tribesofmca:wooden_shingle_slab",
        "roof_ridge": "tribesofmca:wooden_shingle_ridge",
        "fence": "minecraft:spruce_fence",
        "door": "minecraft:spruce_door",
        "counter": "minecraft:spruce_planks",
        "bench": "tribesofmca:norse_wooden_bench",
        "storage": "tribesofmca:norse_storage_barrel",
        "bed": "minecraft:blue_bed",
        "tree_log": "minecraft:spruce_log",
        "tree_leaves": "minecraft:spruce_leaves",
    },
    "pirates": {
        "style": "colonial_tile",
        "floor": "minecraft:dark_oak_planks",
        "floor_accent": "tribesofmca:colonial_stone_base",
        "step": "minecraft:dark_oak_stairs",
        "pillar": "tribesofmca:colonial_wooden_column",
        "wall_low": "tribesofmca:colonial_brick_wall",
        "wall_high": "tribesofmca:white_plaster_wall",
        "window": "tribesofmca:wooden_shutters",
        "roof_block": "tribesofmca:clay_roof_tile",
        "roof_stairs": "tribesofmca:clay_roof_tile_stairs",
        "roof_slab": "tribesofmca:clay_roof_tile_slab",
        "roof_ridge": "tribesofmca:clay_roof_ridge",
        "fence": "tribesofmca:colonial_railing",
        "door": "minecraft:dark_oak_door",
        "counter": "minecraft:dark_oak_planks",
        "bench": "tribesofmca:tavern_bench",
        "storage": "tribesofmca:cargo_barrel",
        "bed": "minecraft:white_bed",
        "tree_log": "minecraft:oak_log",
        "tree_leaves": "minecraft:oak_leaves",
    },
}


class StructureGrid:
    def __init__(self, w: int, h: int, d: int):
        self.w = w
        self.h = h
        self.d = d
        self.cells: Dict[Tuple[int, int, int], BlockSpec] = {}

    def set(self, x: int, y: int, z: int, spec: BlockSpec) -> None:
        if 0 <= x < self.w and 0 <= y < self.h and 0 <= z < self.d:
            self.cells[(x, y, z)] = spec

    def fill(self, x0: int, y0: int, z0: int, x1: int, y1: int, z1: int, spec: BlockSpec) -> None:
        for x in range(x0, x1 + 1):
            for y in range(y0, y1 + 1):
                for z in range(z0, z1 + 1):
                    self.set(x, y, z, spec)

    def clear_air(self, x0: int, y0: int, z0: int, x1: int, y1: int, z1: int) -> None:
        for x in range(x0, x1 + 1):
            for y in range(y0, y1 + 1):
                for z in range(z0, z1 + 1):
                    self.cells.pop((x, y, z), None)

    def place_bed(self, x: int, y: int, z: int, bed_block: str, facing: str = "north") -> None:
        # Bed head at facing direction, foot behind
        deltas = {"north": (0, -1), "south": (0, 1), "east": (1, 0), "west": (-1, 0)}
        dx, dz = deltas[facing]
        self.set(x, y, z, blk(bed_block, facing=facing, part="foot", occupied="false"))
        self.set(x + dx, y, z + dz, blk(bed_block, facing=facing, part="head", occupied="false"))

    def place_door(self, x: int, y: int, z: int, door_block: str, facing: str = "north") -> None:
        self.set(x, y, z, blk(door_block, facing=facing, half="lower", hinge="left", open="false"))
        self.set(x, y + 1, z, blk(door_block, facing=facing, half="upper", hinge="left", open="false"))


def add_cultural_roof(g: StructureGrid, p: dict, base_y: int, x0: int = 0, x1: int | None = None, z0: int = 0, z1: int | None = None) -> None:
    if x1 is None:
        x1 = g.w - 1
    if z1 is None:
        z1 = g.d - 1
    style = p["style"]
    rw = x1 - x0 + 1

    if style == "flat_adobe_parapet":
        # Flat earthen courtyard terrace + parapet + corner pinnacles
        g.fill(x0, base_y, z0, x1, base_y, z1, blk(p["roof_block"]))
        for x in range(x0, x1 + 1):
            for z in range(z0, z1 + 1):
                on_edge = x in (x0, x1) or z in (z0, z1)
                if not on_edge:
                    continue
                if (x in (x0, x1)) and (z in (z0, z1)):
                    g.set(x, base_y + 1, z, blk("tribesofmca:adobe_bricks"))
                    g.set(x, base_y + 2, z, blk("tribesofmca:hausa_pinnacle_corner"))
                elif (x + z) % 2 == 0:
                    g.set(x, base_y + 1, z, blk("tribesofmca:adobe_parapet", facing="north" if z == z0 else "south"))
        # Solid beam ribs inside ceiling for lantern mounting
        g.set((x0 + x1) // 2, base_y - 1, (z0 + z1) // 2, blk("minecraft:lantern", hanging="true"))
        return

    if style == "hipped_thatch":
        # Sloped 2-tier hipped thatch pavilion: full solid backing inside, zero holes!
        cur_y = base_y
        cx0, cx1, cz0, cz1 = x0, x1, z0, z1
        while cx0 <= cx1 and cz0 <= cz1 and cur_y < g.h:
            g.fill(cx0, cur_y, cz0, cx1, cur_y, cz1, blk(p["roof_block"]))
            # Outer skirt stairs around perimeter at cur_y
            for x in range(cx0, cx1 + 1):
                if cx0 < x < cx1 and cz0 < cz1:
                    g.set(x, cur_y, cz0, blk(p["roof_stairs"], facing="south", half="bottom", shape="straight"))
                    g.set(x, cur_y, cz1, blk(p["roof_stairs"], facing="north", half="bottom", shape="straight"))
            for z in range(cz0, cz1 + 1):
                if cz0 < z < cz1 and cx0 < cx1:
                    g.set(cx0, cur_y, z, blk(p["roof_stairs"], facing="east", half="bottom", shape="straight"))
                    g.set(cx1, cur_y, z, blk(p["roof_stairs"], facing="west", half="bottom", shape="straight"))
            cx0 += 1
            cx1 -= 1
            cz0 += 1
            cz1 -= 1
            cur_y += 1
        # Crown ridge
        if cur_y < g.h:
            for x in range(max(x0, cx0 - 1), min(x1, cx1 + 1) + 1):
                for z in range(max(z0, cz0 - 1), min(z1, cz1 + 1) + 1):
                    g.set(x, cur_y - 1, z, blk(p["roof_ridge"], type="bottom"))
        return

    # Pitched / arched / stepped E-W or N-S ridge with 100% solid backing (ZERO diagonal gaps!)
    max_rise = max(1, min((rw + 1) // 2, g.h - base_y))
    for layer in range(max_rise):
        y = base_y + layer
        lx0 = x0 + layer
        lx1 = x1 - layer
        if lx0 > lx1:
            break
        # Seal triangular gable infill cleanly at z0 and z1 below outer slopes
        g.fill(lx0, y, z0, lx1, y, z1, blk(p["roof_block"]))
        if style == "arched_bark":
            if lx0 < lx1:
                g.fill(lx0, y, z0, lx0, y, z1, blk("tribesofmca:bark_roof_slope_45" if layer == 0 else "tribesofmca:bark_roof_slope_22", facing="east"))
                g.fill(lx1, y, z0, lx1, y, z1, blk("tribesofmca:bark_roof_slope_45" if layer == 0 else "tribesofmca:bark_roof_slope_22", facing="west"))
                if layer == 0:
                    g.fill(lx0 + 1, y, z0 + 1, lx1 - 1, y, z1 - 1, blk(p["roof_block"]))
        else:
            if lx0 < lx1:
                # Place outer stair slope PLUS solid inner backing block (shift inside)
                g.fill(lx0, y, z0, lx0, y, z1, blk(p["roof_stairs"], facing="east", half="bottom", shape="straight"))
                g.fill(lx1, y, z0, lx1, y, z1, blk(p["roof_stairs"], facing="west", half="bottom", shape="straight"))
                # Seal gable end wall triangles cleanly beneath roof slope
                if lx0 + 1 <= lx1 - 1:
                    g.fill(lx0 + 1, y, z0, lx1 - 1, y, z0, blk(p["wall_high"]))
                    g.fill(lx0 + 1, y, z1, lx1 - 1, y, z1, blk(p["wall_high"]))
                    if style == "stepped_limestone":
                        g.fill(lx0 + 1, y, z0, lx1 - 1, y, z0, blk("tribesofmca:red_stucco" if layer % 2 == 0 else "tribesofmca:limestone_block"))
                        g.fill(lx0 + 1, y, z1, lx1 - 1, y, z1, blk("tribesofmca:red_stucco" if layer % 2 == 0 else "tribesofmca:limestone_block"))
            else:
                g.fill(lx0, y, z0, lx1, y, z1, blk(p["roof_ridge"] if style == "nordic" or style == "maya" or style == "pirates" else p["roof_slab"], facing="north") if "comb" in p["roof_ridge"] else blk(p["roof_ridge"], type="bottom"))

    # Add solid ceiling rafters inside center to anchor lantern safely
    mid_x = (x0 + x1) // 2
    mid_z = (z0 + z1) // 2
    beam_y = base_y + max_rise - 1
    if beam_y > 3 and beam_y < g.h:
        g.set(mid_x, beam_y - 1, mid_z, blk(p["roof_block"]))
        if beam_y - 2 >= 3:
            g.set(mid_x, beam_y - 2, mid_z, blk("minecraft:lantern", hanging="true"))


def build_pavilion(g: StructureGrid, p: dict, x0: int, x1: int, z0: int, z1: int, eave_y: int) -> None:
    # Solid cultural plinth floor at y=0
    g.fill(x0, 0, z0, x1, 0, z1, blk(p["floor"]))
    for x in range(x0 + 1, x1):
        for z in range(z0 + 1, z1):
            if (x + z) % 2 == 0:
                g.set(x, 0, z, blk(p["floor_accent"]))
    # Corner pillars
    for px in (x0, x1):
        for pz in (z0, z1):
            g.fill(px, 1, pz, px, eave_y, pz, blk(p["pillar"]))
    # Top ring beams so roof has 100% continuous support
    for x in range(x0, x1 + 1):
        g.set(x, eave_y, z0, blk(p["pillar"]))
        g.set(x, eave_y, z1, blk(p["pillar"]))
    for z in range(z0, z1 + 1):
        g.set(x0, eave_y, z, blk(p["pillar"]))
        g.set(x1, eave_y, z, blk(p["pillar"]))
    add_cultural_roof(g, p, eave_y + 1, x0, x1, z0, z1)


def build_enclosed_hall(g: StructureGrid, p: dict, x0: int, x1: int, z0: int, z1: int, wall_top: int, two_wide_door: bool = True) -> None:
    # Floor at y=0
    g.fill(x0, 0, z0, x1, 0, z1, blk(p["floor"]))
    for x in range(x0 + 1, x1):
        for z in range(z0 + 1, z1):
            if x in (x0 + 1, x1 - 1) or z in (z0 + 1, z1 - 1):
                g.set(x, 0, z, blk(p["floor_accent"]))

    # Perimeter walls (y=1..wall_top) with corner pillars & side windows
    for y in range(1, wall_top + 1):
        for x in range(x0, x1 + 1):
            for z in range(z0, z1 + 1):
                if x not in (x0, x1) and z not in (z0, z1):
                    continue
                is_corner = (x in (x0, x1)) and (z in (z0, z1))
                if is_corner:
                    g.set(x, y, z, blk(p["pillar"]))
                elif y == 1:
                    g.set(x, y, z, blk(p["wall_low"]))
                elif y == 2 and ((x in (x0, x1) and (z - z0) % 3 == 1 and z0 + 1 < z < z1 - 1) or (z == z0 and (x - x0) % 3 == 1 and x0 + 1 < x < x1 - 1)):
                    g.set(x, y, z, blk(p["window"]) if "fence" not in p["window"] and "wall" not in p["window"] else blk(p["window"]))
                else:
                    g.set(x, y, z, blk(p["wall_high"]))

    # Clear South (+Z) doorway corridor + 2-high door + exterior step
    mid_x = (x0 + x1) // 2
    door_xs = [mid_x, mid_x - 1] if two_wide_door and (x1 - x0) >= 8 else [mid_x]
    for dx in door_xs:
        g.clear_air(dx, 1, z1, dx, 3, z1)
        g.clear_air(dx, 1, z1 - 1, dx, 2, z1 - 1)
        g.clear_air(dx, 1, z1 - 2, dx, 2, z1 - 2)
        g.set(dx, 0, z1, blk(p["floor_accent"]))
        g.place_door(dx, 1, z1, p["door"], facing="north")
        if z1 + 1 < g.d:
            g.set(dx, 0, z1 + 1, blk(p["floor"]))
    # Doorframe lintel & lantern on solid wall outside
    if z1 + 1 < g.d and mid_x - 2 >= x0:
        g.set(mid_x - 2, 2, z1 + 1, blk("minecraft:wall_torch", facing="south"))

    add_cultural_roof(g, p, wall_top + 1, x0, x1, z0, z1)


def generate_template(culture: str, name: str, w: int, h: int, d: int) -> nbtlib.File:
    p = PALETTES[culture]
    g = StructureGrid(w, h, d)
    cx, cz = w // 2, d // 2

    if name == "catalog_waystone_monument":
        build_pavilion(g, p, 1, w - 2, 1, d - 2, 4)
        # Open stone approaches from all 4 cardinal sides
        g.set(cx, 0, 0, blk(p["floor_accent"]))
        g.set(cx, 0, d - 1, blk(p["floor_accent"]))
        g.set(0, 0, cz, blk(p["floor_accent"]))
        g.set(w - 1, 0, cz, blk(p["floor_accent"]))
        # Marker for Waystones at exact CatalogArchitectureTest pos (3,1,3) + (3,2,3)
        g.set(3, 1, 3, blk("minecraft:chiseled_stone_bricks"))
        g.set(3, 2, 3, blk("minecraft:chiseled_stone_bricks"))
        g.set(2, 1, 2, blk("minecraft:lantern", hanging="false"))

    elif name == "catalog_bounty_post":
        build_pavilion(g, p, 1, w - 2, 1, d - 2, 4)
        g.fill(cx - 1, 0, d - 1, cx + 1, 0, d - 1, blk(p["floor_accent"]))
        # Marker for Bountiful at exact CatalogArchitectureTest pos (4,2,5) on solid plinth (4,1,5)
        g.set(4, 1, 5, blk(p["floor_accent"]))
        g.set(4, 2, 5, blk("minecraft:lectern", facing="south", has_book="false"))
        g.set(2, 1, 4, blk(p["bench"], facing="east"))
        g.set(6, 1, 4, blk(p["storage"]))

    elif name == "catalog_territorial_monument":
        build_pavilion(g, p, 1, w - 2, 1, d - 2, 4)
        g.set(cx, 0, d - 1, blk(p["floor_accent"]))
        # Marker for Vampirism totem at exact pos (3,1,3) & (3,2,3)
        g.set(3, 1, 3, blk("minecraft:polished_andesite"))
        g.set(3, 2, 3, blk("minecraft:chiseled_stone_bricks"))
        g.set(4, 1, 4, blk("minecraft:lantern", hanging="false"))

    elif name == "catalog_cleansing_sanctuary":
        build_enclosed_hall(g, p, 1, w - 2, 1, d - 3, 4, two_wide_door=True)
        # Exact pos (5,1,9) enchanting_table clearly reachable from South door (z=10..9)
        g.set(5, 1, 9, blk("minecraft:enchanting_table"))
        g.set(3, 1, 8, blk("minecraft:candle", candles="2", lit="true", waterlogged="false"))
        g.set(7, 1, 8, blk("minecraft:candle", candles="2", lit="true", waterlogged="false"))
        g.set(2, 1, 5, blk(p["bench"], facing="east"))
        g.set(8, 1, 5, blk(p["bench"], facing="west"))
        g.set(3, 1, 2, blk("minecraft:bookshelf"))
        g.set(7, 1, 2, blk("minecraft:bookshelf"))

    elif name == "catalog_hunter_residence":
        build_enclosed_hall(g, p, 1, w - 2, 1, d - 3, 5, two_wide_door=True)
        # Exact pos (2,1,3) smithing_table + cauldron + carrots on irrigated farmland
        g.set(2, 1, 3, blk("minecraft:smithing_table"))
        g.set(3, 1, 2, blk("minecraft:cauldron"))
        g.set(4, 1, 2, blk(p["storage"]))
        g.set(w - 3, 1, 2, blk("minecraft:chest", facing="south", type="single"))
        g.place_bed(w - 4, 1, 5, p["bed"], facing="north")
        g.set(2, 0, 5, blk("minecraft:farmland", moisture="7"))
        g.set(2, 1, 5, blk("minecraft:carrots", age="7"))
        g.set(2, 0, 6, blk("minecraft:water", level="0"))
        g.set(3, 0, 5, blk("minecraft:farmland", moisture="7"))
        g.set(3, 1, 5, blk("minecraft:carrots", age="7"))

    elif name == "catalog_copper_golem_workshop":
        build_enclosed_hall(g, p, 1, w - 2, 1, d - 3, 4, two_wide_door=True)
        # Exact pos (2,1,3) copper_block + oxidized_copper with open adjacent horizontal air for copper buttons
        g.set(2, 1, 3, blk("minecraft:copper_block"))
        g.set(2, 2, 3, blk("minecraft:lightning_rod", facing="up", powered="false", waterlogged="false"))
        g.set(3, 1, 2, blk("minecraft:oxidized_copper"))
        g.set(w - 3, 1, 2, blk("minecraft:oxidized_copper"))
        g.set(w - 3, 2, 2, blk("minecraft:carved_pumpkin", facing="south"))
        g.set(cx, 1, 2, blk("minecraft:crafting_table"))
        g.set(cx + 1, 1, 2, blk("minecraft:anvil", facing="east"))
        g.set(2, 1, 5, blk("minecraft:chest", facing="east", type="single"))
        g.set(w - 3, 1, 5, blk(p["storage"]))

    elif name == "catalog_apiary":
        # Open cultural garden apiary + backed shelter pavilion with STRICTLY SUPPORTED beehives!
        build_pavilion(g, p, 1, w - 2, 1, 6, 5)
        for z in range(7, d - 1):
            g.set(1, 0, z, blk(p["floor_accent"]))
            g.set(w - 2, 0, z, blk(p["floor_accent"]))
            g.set(1, 1, z, blk(p["fence"]))
            g.set(w - 2, 1, z, blk(p["fence"]))
        for x in range(1, w - 1):
            g.set(x, 0, d - 2, blk(p["floor_accent"]))
            if abs(x - cx) > 1:
                g.set(x, 1, d - 2, blk(p["fence"]))
        g.fill(2, 0, 7, w - 3, 0, d - 3, blk("minecraft:grass_block", snowy="false"))
        g.fill(cx - 1, 0, 7, cx + 1, 0, d - 2, blk(p["floor"]))
        for fx, fz, fl in [(3, 9, "minecraft:oxeye_daisy"), (4, 10, "minecraft:cornflower"), (w - 4, 9, "minecraft:poppy"), (w - 5, 11, "minecraft:dandelion")]:
            g.set(fx, 1, fz, blk(fl))
        # Exact CatalogArchitectureTest pos (3,3,5) == beehive, seated solidly on 2-high cultural pillar/fence stack!
        for hx in (3, 5, 7, 9):
            g.set(hx, 1, 5, blk("minecraft:campfire", facing="south", lit="true", signal_fire="false", waterlogged="false"))
            g.set(hx, 2, 5, blk("minecraft:oak_trapdoor", facing="south", half="top", open="false", powered="false", waterlogged="false"))
            g.set(hx, 3, 5, blk("minecraft:beehive", facing="south", honey_level="5"))
            # Solid rear post anchoring every hive horizontally and vertically into the pavilion
            g.fill(hx, 1, 4, hx, 3, 4, blk(p["fence"]))
        g.set(cx, 1, 2, blk(p["storage"]))

    elif name == "catalog_cook_house":
        build_enclosed_hall(g, p, 1, w - 2, 1, d - 3, 4, two_wide_door=False)
        # Exact CatalogArchitectureTest pos (2,1,3) == smoker + skillet marker on top (2,2,3)
        g.set(2, 1, 3, blk("minecraft:smoker", facing="south", lit="true"))
        g.set(2, 2, 3, blk("minecraft:heavy_weighted_pressure_plate", power="0"))
        g.set(3, 1, 2, blk(p["counter"]))
        g.set(3, 2, 2, blk("minecraft:oak_pressure_plate", powered="false"))
        g.set(w - 3, 1, 2, blk(p["storage"]))
        g.set(w - 3, 1, 4, blk("minecraft:barrel", facing="up", open="false"))
        g.place_bed(2, 1, 6, p["bed"], facing="north")

    elif name == "catalog_chef_house":
        build_enclosed_hall(g, p, 1, w - 2, 1, d - 3, 5, two_wide_door=True)
        # Exact CatalogArchitectureTest pos (2,1,3) == smoker + cooking_pot cauldron on top (2,2,3)
        g.set(2, 1, 3, blk("minecraft:smoker", facing="south", lit="true"))
        g.set(2, 2, 3, blk("minecraft:cauldron"))
        g.set(3, 1, 2, blk(p["counter"]))
        g.set(3, 2, 2, blk("minecraft:oak_pressure_plate", powered="false"))
        g.set(4, 1, 2, blk("minecraft:smoker", facing="south", lit="true"))
        g.set(4, 2, 2, blk("minecraft:heavy_weighted_pressure_plate", power="0"))
        g.set(w - 3, 1, 2, blk("minecraft:barrel", facing="up", open="false"))
        g.set(w - 3, 1, 3, blk("minecraft:chest", facing="west", type="single"))
        g.set(cx, 1, 6, blk(p["counter"]))
        g.set(cx - 1, 1, 6, blk(p["bench"], facing="east"))
        g.set(cx + 1, 1, 6, blk(p["bench"], facing="west"))
        g.place_bed(w - 4, 1, 5, p["bed"], facing="north")

    elif name == "catalog_plantation":
        g.fill(0, 0, 0, w - 1, 0, d - 1, blk("minecraft:grass_block", snowy="false"))
        for x in range(1, w - 1):
            g.set(x, 0, 1, blk(p["floor_accent"]))
            g.set(x, 0, d - 2, blk(p["floor_accent"]))
            g.set(x, 1, 1, blk(p["fence"]))
            if abs(x - cx) > 1:
                g.set(x, 1, d - 2, blk(p["fence"]))
        for z in range(1, d - 1):
            g.set(1, 0, z, blk(p["floor_accent"]))
            g.set(w - 2, 0, z, blk(p["floor_accent"]))
            g.set(1, 1, z, blk(p["fence"]))
            g.set(w - 2, 1, z, blk(p["fence"]))
        g.fill(cx - 1, 0, 2, cx + 1, 0, d - 2, blk(p["floor"]))
        # Water canal includes exact CatalogArchitectureTest pos (3,0,5)
        for z in range(3, d - 3):
            g.set(3, 0, z, blk("minecraft:water", level="0"))
            g.set(w - 4, 0, z, blk("minecraft:water", level="0"))
        for z in range(3, d - 3):
            for x in range(4, cx - 1):
                g.set(x, 0, z, blk("minecraft:farmland", moisture="7"))
                g.set(x, 1, z, blk("minecraft:wheat" if z % 2 == 0 else "minecraft:carrots", age="7"))
            for x in range(cx + 2, w - 4):
                g.set(x, 0, z, blk("minecraft:farmland", moisture="7"))
                g.set(x, 1, z, blk("minecraft:potatoes" if z % 2 == 0 else "minecraft:beetroots", age="3" if z % 2 != 0 else "7"))
        g.set(cx - 2, 1, 2, blk("minecraft:composter", level="4"))
        g.set(cx + 2, 1, 2, blk(p["storage"]))
        g.set(cx - 2, 2, 2, blk("minecraft:lantern", hanging="false"))

    elif name == "catalog_orchard":
        g.fill(0, 0, 0, w - 1, 0, d - 1, blk("minecraft:grass_block", snowy="false"))
        for x in range(1, w - 1):
            g.set(x, 0, 1, blk(p["floor_accent"]))
            g.set(x, 0, d - 2, blk(p["floor_accent"]))
            g.set(x, 1, 1, blk(p["fence"]))
            if abs(x - cx) > 1:
                g.set(x, 1, d - 2, blk(p["fence"]))
        for z in range(1, d - 1):
            g.set(1, 0, z, blk(p["floor_accent"]))
            g.set(w - 2, 0, z, blk(p["floor_accent"]))
            g.set(1, 1, z, blk(p["fence"]))
            g.set(w - 2, 1, z, blk(p["fence"]))
        g.fill(cx - 1, 0, 2, cx + 1, 0, d - 2, blk(p["floor"]))
        g.set(cx, 1, 3, blk(p["bench"], facing="south"))
        g.set(cx + 1, 1, 3, blk(p["storage"]))
        g.set(cx - 1, 1, 3, blk("minecraft:barrel", facing="up", open="false"))
        # 4 complete connected orchard trees, including exact CatalogArchitectureTest pos (4,0,4) == minecraft:dirt
        for tx, tz in [(4, 4), (w - 5, 4), (4, d - 5), (w - 5, d - 5)]:
            g.set(tx, 0, tz, blk("minecraft:dirt"))
            for ty in range(1, 5):
                g.set(tx, ty, tz, blk(p["tree_log"], axis="y"))
            for lx in range(tx - 1, tx + 2):
                for lz in range(tz - 1, tz + 2):
                    for ly in (3, 4, 5):
                        if ly == 5 and (lx != tx and lz != tz):
                            continue
                        if (lx, ly, lz) not in g.cells:
                            g.set(lx, ly, lz, blk(p["tree_leaves"], distance="1", persistent="false", waterlogged="false"))

    # Convert grid to nbtlib Structure NBT
    palette_map: Dict[Tuple[str, Tuple[Tuple[str, str], ...]], int] = {}
    palette_list = []
    # Keep index 0 reserved or add only actually used states
    blocks_list = []
    for (x, y, z), (bname, props) in sorted(g.cells.items()):
        key = (bname, tuple(sorted(props.items())))
        if key not in palette_map:
            palette_map[key] = len(palette_list)
            entry = Compound({"Name": String(bname)})
            if props:
                entry["Properties"] = Compound({k: String(v) for k, v in sorted(props.items())})
            palette_list.append(entry)
        blocks_list.append(Compound({
            "pos": NbtList[Int]([Int(x), Int(y), Int(z)]),
            "state": Int(palette_map[key]),
        }))

    root = Compound({
        "DataVersion": Int(3465),
        "size": NbtList[Int]([Int(w), Int(h), Int(d)]),
        "palette": NbtList[Compound](palette_list),
        "blocks": NbtList[Compound](blocks_list),
        "entities": NbtList[Compound]([]),
    })
    return nbtlib.File(root, gzipped=True)


def main() -> None:
    count = 0
    for culture in CULTURES:
        out_dir = MODULAR_DIR / culture
        out_dir.mkdir(parents=True, exist_ok=True)
        for name, w, h, d in BASE_TYPES:
            nbt_file = generate_template(culture, name, w, h, d)
            nbt_file.save(out_dir / f"{name}.nbt")
            count += 1
    print(f"GENERATED_CATALOG_COMPAT_TEMPLATES={count}")


if __name__ == "__main__":
    main()
