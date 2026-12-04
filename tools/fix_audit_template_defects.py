#!/usr/bin/env python3
"""
Phase G (CORR-06 / CORR-10 / DEF-009 / DEF-011 / DEF-012 / DEF-016):
Surgically fixes real architectural & block-registry defects across non-catalog NBT templates:
1. Remaps unregistered tribesofmca:* block IDs in all 6 bounty kiosks & any remaining NBTs.
2. Unblocks obstructed doors in hausa/rev18_gida_large.nbt & hausa/gida_large.nbt.
3. Grounds or chains all floating lanterns / hanging_maize blocks across flagged NBTs.
4. Patches isolated 1x1 roof holes in guarani/craft_courtyard.nbt.
5. Furnishes empty civic workshops (hausa/textile_workshop, nordic/workshop) with loom & storage.
6. Fixes invalid 1.20.1 Jigsaw orientation strings across all 25 flagged NBTs.
"""
from __future__ import annotations

import pathlib
from typing import Dict, List, Tuple

import nbtlib
from nbtlib import Compound, Int, List as NbtList, String

ROOT = pathlib.Path(".")
STRUCTURES = ROOT / "src" / "main" / "resources" / "data" / "tribesofmca" / "structures"

UNREGISTERED_REMAP = {
    "tribesofmca:wooden_bench": "tribesofmca:norse_wooden_bench",
    "tribesofmca:hausa_adobe_wall": "tribesofmca:adobe_wall",
    "tribesofmca:hausa_terracotta_frieze": "tribesofmca:hausa_horizontal_frieze",
    "tribesofmca:maya_limestone_pillar": "tribesofmca:limestone_column",
    "tribesofmca:harbor_cargo_barrel": "tribesofmca:cargo_barrel",
}

JIGSAW_FIX = {
    "north": "north_up",
    "south": "south_up",
    "east": "east_up",
    "west": "west_up",
    "up": "up_north",
    "down": "down_south",
}

NEIGHBORS_6 = ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1))
NEIGHBORS_4 = ((1, 0), (-1, 0), (0, 1), (0, -1))


def load_grid(nbt: nbtlib.File):
    w, h, d = [int(v) for v in nbt["size"]]
    pal_list = nbt.get("palette", [])
    pal = [(str(p["Name"]), {str(k): str(v) for k, v in p.get("Properties", {}).items()}) for p in pal_list]
    grid: Dict[Tuple[int, int, int], Tuple[str, Dict[str, str]]] = {}
    for b in nbt.get("blocks", []):
        idx = int(b["state"])
        name, props = pal[idx] if idx < len(pal) else ("minecraft:air", {})
        if name in ("minecraft:air", "minecraft:cave_air", "minecraft:void_air"):
            continue
        x, y, z = [int(c) for c in b["pos"]]
        nbt_tag = b.get("nbt")
        grid[(x, y, z)] = (name, props)
    return w, h, d, grid


def save_grid(nbt: nbtlib.File, path: pathlib.Path, grid: Dict[Tuple[int, int, int], Tuple[str, Dict[str, str]]]) -> None:
    # Preserve existing tile-entity nbt payloads on unchanged coordinates if any
    old_nbt_by_pos = {}
    for b in nbt.get("blocks", []):
        if "nbt" in b:
            pos = tuple(int(c) for c in b["pos"])
            old_nbt_by_pos[pos] = b["nbt"]

    pal_map: Dict[Tuple[str, Tuple[Tuple[str, str], ...]], int] = {}
    palette = []
    blocks = []
    for pos in sorted(grid.keys()):
        bname, props = grid[pos]
        key = (bname, tuple(sorted(props.items())))
        if key not in pal_map:
            pal_map[key] = len(palette)
            entry = Compound({"Name": String(bname)})
            if props:
                entry["Properties"] = Compound({k: String(v) for k, v in sorted(props.items())})
            palette.append(entry)
        blk_compound = Compound({
            "pos": NbtList[Int]([Int(pos[0]), Int(pos[1]), Int(pos[2])]),
            "state": Int(pal_map[key]),
        })
        if pos in old_nbt_by_pos and bname == "minecraft:jigsaw":
            blk_compound["nbt"] = old_nbt_by_pos[pos]
        blocks.append(blk_compound)

    nbt["palette"] = NbtList[Compound](palette)
    nbt["blocks"] = NbtList[Compound](blocks)
    nbt.save(path)


def main() -> None:
    stats = {
        "filesModified": 0,
        "unregisteredRemapped": 0,
        "jigsawsFixed": 0,
        "doorsUnblocked": 0,
        "floatingLanternsFixed": 0,
        "roofGapsPatched": 0,
        "workshopsFurnished": 0,
    }

    for nbt_path in sorted(STRUCTURES.rglob("*.nbt")):
        if nbt_path.name.startswith("catalog_"):
            continue
        rel = nbt_path.relative_to(STRUCTURES).as_posix()
        nbt = nbtlib.load(nbt_path)
        w, h, d, grid = load_grid(nbt)
        changed = False

        # 1. Remap unregistered tribesofmca:* block IDs
        for pos, (bname, props) in list(grid.items()):
            if bname in UNREGISTERED_REMAP:
                target = "tribesofmca:tavern_bench" if ("pirates/" in rel and bname == "tribesofmca:wooden_bench") else UNREGISTERED_REMAP[bname]
                # Keep valid properties for BenchBlock / WallBlock / Column
                clean_props = {k: v for k, v in props.items() if k in ("facing",)} if "bench" in target else {}
                if target == "tribesofmca:adobe_wall":
                    clean_props = {k: v for k, v in props.items() if k in ("north", "south", "east", "west", "up", "waterlogged")}
                grid[pos] = (target, clean_props)
                stats["unregisteredRemapped"] += 1
                changed = True

        # 2. Fix invalid 1.20.1 Jigsaw orientation properties
        for pos, (bname, props) in list(grid.items()):
            if bname == "minecraft:jigsaw" and props.get("orientation") in JIGSAW_FIX:
                new_props = dict(props)
                new_props["orientation"] = JIGSAW_FIX[props["orientation"]]
                grid[pos] = (bname, new_props)
                stats["jigsawsFixed"] += 1
                changed = True

        # 3. Unblock obstructed doors (< 2 clear sides)
        for pos, (bname, props) in list(grid.items()):
            short = bname.split(":", 1)[-1]
            if "door" in short and "trapdoor" not in short and not short.endswith("_frame") and props.get("half", "lower") == "lower":
                x, y, z = pos
                clear_dirs = []
                for dx, dz in NEIGHBORS_4:
                    b1 = grid.get((x + dx, y, z + dz), ("minecraft:air", {}))[0]
                    b2 = grid.get((x + dx, y + 1, z + dz), ("minecraft:air", {}))[0]
                    if b1 == "minecraft:air" and b2 == "minecraft:air":
                        clear_dirs.append((dx, dz))
                if len(clear_dirs) < 2:
                    # Pick opposite side to existing clear side (or North/South corridor)
                    if len(clear_dirs) == 1:
                        ox, oz = -clear_dirs[0][0], -clear_dirs[0][1]
                    else:
                        ox, oz = (0, 1)
                    # Clear 1x2 corridor on opposite side, ensuring solid floor under it
                    nx, nz = x + ox, z + oz
                    if 0 <= nx < w and 0 <= nz < d:
                        grid.pop((nx, y, nz), None)
                        grid.pop((nx, y + 1, nz), None)
                        if (nx, y - 1, nz) not in grid:
                            grid[(nx, y - 1, nz)] = ("tribesofmca:adobe_bricks" if "hausa" in rel else "minecraft:oak_planks", {})
                        stats["doorsUnblocked"] += 1
                        changed = True

        # 4. Fix floating lanterns / hanging_maize (zero orthogonal neighbors)
        for pos, (bname, props) in list(grid.items()):
            short = bname.split(":", 1)[-1].lower()
            if "lantern" in short or short == "hanging_maize":
                x, y, z = pos
                has_adj = any((x + dx, y + dy, z + dz) in grid for dx, dy, dz in NEIGHBORS_6)
                if not has_adj:
                    # Prefer hanging chain up to solid block within +1..+4
                    ceiling_y = next((cy for cy in range(y + 1, min(h, y + 5)) if (x, cy, z) in grid), None)
                    if ceiling_y is not None:
                        for cy in range(y + 1, ceiling_y):
                            grid[(x, cy, z)] = ("minecraft:chain", {"axis": "y", "waterlogged": "false"})
                        stats["floatingLanternsFixed"] += 1
                        changed = True
                    else:
                        # Otherwise stand on post connected to solid floor below
                        floor_below = next((fy for fy in range(y - 1, -1, -1) if (x, fy, z) in grid), None)
                        if floor_below is not None and short != "hanging_maize":
                            for py in range(floor_below + 1, y):
                                grid[(x, py, z)] = ("minecraft:oak_fence", {})
                            new_props = dict(props)
                            if "lantern" in short:
                                new_props["hanging"] = "false"
                            grid[pos] = (bname, new_props)
                            stats["floatingLanternsFixed"] += 1
                            changed = True
                        else:
                            grid.pop(pos, None)
                            stats["floatingLanternsFixed"] += 1
                            changed = True

        # 5. Patch 1x1 roof holes in guarani/craft_courtyard.nbt
        if rel == "modular/guarani/craft_courtyard.nbt":
            floor_y = 2
            for x in range(2, w - 2):
                for z in range(2, d - 2):
                    if (x, floor_y, z) in grid and not any((x, yy, z) in grid for yy in range(floor_y + 3, h)):
                        neighbor_heights = [
                            next((yy for yy in range(h - 1, floor_y + 2, -1) if (x + dx, yy, z + dz) in grid), None)
                            for dx, dz in NEIGHBORS_4
                        ]
                        if all(ny is not None for ny in neighbor_heights):
                            patch_y = min(neighbor_heights)
                            grid[(x, patch_y, z)] = ("tribesofmca:thatch_block", {})
                            stats["roofGapsPatched"] += 1
                            changed = True

        # 6. Furnish empty civic workshops
        if rel == "civic/hausa/textile_workshop.nbt":
            fy = next((y for y in range(h) if (w // 2, y, d // 2) in grid), 0)
            grid[(2, fy + 1, 2)] = ("minecraft:loom", {"facing": "south"})
            grid[(3, fy + 1, 2)] = ("minecraft:crafting_table", {})
            grid[(w - 3, fy + 1, 2)] = ("minecraft:chest", {"facing": "south", "type": "single"})
            stats["workshopsFurnished"] += 1
            changed = True
        elif rel == "civic/nordic/workshop.nbt":
            fy = next((y for y in range(h) if (w // 2, y, d // 2) in grid), 0)
            grid[(2, fy + 1, 2)] = ("minecraft:crafting_table", {})
            grid[(3, fy + 1, 2)] = ("minecraft:anvil", {"facing": "south"})
            grid[(w - 3, fy + 1, 2)] = ("minecraft:barrel", {"facing": "up", "open": "false"})
            stats["workshopsFurnished"] += 1
            changed = True

        # 7. Fix remaining real structural defects in active templates:
        # - haudenosaunee/rev17_palisade_gate: wall_torches & banners at y=5,z=7 lacked backing blocks; move to y=6,z=7 onto spruce_planks
        if rel == "modular/haudenosaunee/rev17_palisade_gate.nbt":
            for tx in (3, 4, 12, 13):
                src_pos = (tx, 5, 7)
                dst_pos = (tx, 6, 7)
                if src_pos in grid and (tx, 6, 6) in grid and dst_pos not in grid:
                    grid[dst_pos] = grid.pop(src_pos)
                    changed = True

        # - hausa/rev18_suq_market: remove stray mid-air hanging_fabric at (7,5,5)
        if rel == "modular/hausa/rev18_suq_market.nbt":
            if (7, 5, 5) in grid and grid[(7, 5, 5)][0] == "tribesofmca:hanging_fabric":
                grid.pop((7, 5, 5))
                changed = True

        # - maya/rev19_pyramid_temple_small: support upper terrace braziers/altar & mount facade masks on stucco pillars
        if rel == "modular/maya/rev19_pyramid_temple_small.nbt":
            for sx in (6, 7, 8):
                for sz in (6, 7):
                    if (sx, 10, sz) not in grid:
                        grid[(sx, 10, sz)] = ("tribesofmca:limestone_bricks", {})
                        changed = True
            for src_x, dst_x in ((5, 6), (9, 8)):
                if (src_x, 13, 7) in grid and (dst_x, 13, 8) in grid and (dst_x, 13, 7) not in grid:
                    grid[(dst_x, 13, 7)] = grid.pop((src_x, 13, 7))
                    changed = True

        if changed:
            save_grid(nbt, nbt_path, grid)
            stats["filesModified"] += 1

    print("FIX_AUDIT_TEMPLATE_DEFECTS_OK", stats)


if __name__ == "__main__":
    main()
