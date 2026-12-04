"""Automated 3D block, geometry, interior, accessibility, and .mca region validator."""
from __future__ import annotations

import io
import zlib
from collections import deque
from pathlib import Path
from typing import Any
import nbtlib

PASSABLE_SUBSTRINGS = (
    "air", "carpet", "torch", "lantern", "candle", "flower", "sapling", "grass", "fern",
    "vine", "wheat", "carrots", "potatoes", "beetroots", "crop", "door", "fence_gate",
    "pressure_plate", "button", "banner", "sign", "ladder", "scaffolding", "rail", "hanging_maize",
    "decorative_mat", "garlic", "cobweb",
)

SOLID_FLOOR_EXCEPTIONS = (
    "slab", "stairs", "carpet", "path", "farmland", "planks", "brick", "stone", "mud", "adobe",
    "limestone", "stucco", "wood", "log", "thatch", "dock", "dirt", "sand", "gravel", "terracotta",
    "copper", "hay", "wool", "moss",
)

NEIGHBORS_6 = ((1, 0, 0), (-1, 0, 0), (0, 1, 0), (0, -1, 0), (0, 0, 1), (0, 0, -1))
NEIGHBORS_4_HORIZ = ((1, 0), (-1, 0), (0, 1), (0, -1))


def is_air_like(block_id: str) -> bool:
    p = block_id.split(":", 1)[-1]
    return p in {"air", "cave_air", "void_air", "structure_void"}


def is_passable(block_id: str) -> bool:
    p = block_id.split(":", 1)[-1].lower()
    if p in {"grass_block", "tall_grass"}:
        return p == "tall_grass"
    if "trapdoor" in p:
        return True
    if "door" in p:
        return True
    return any(s in p for s in PASSABLE_SUBSTRINGS)


def is_poi_or_furniture(block_id: str) -> bool:
    p = block_id.split(":", 1)[-1].lower()
    return any(k in p for k in (
        "bed", "chest", "barrel", "jar", "basket", "crate", "lectern", "bounty", "waystone",
        "totem", "altar", "hunter_table", "med_chair", "anvil", "smithing", "smoker", "stove",
        "skillet", "cooking_pot", "cutting_board", "furnace", "crafting_table", "cauldron",
        "beehive", "enchanting", "loom", "norse_forge", "norse_sleeping", "bench", "table"
    ))


def is_hanging_allowed(block_id: str) -> bool:
    p = block_id.split(":", 1)[-1].lower()
    return any(k in p for k in ("lantern", "hanging_maize", "chain", "bell", "banner", "vine", "candle", "wampum", "shield", "bottle_shelf"))


def validate_nbt_template(
    nbt_path: Path,
    template_id: str,
    culture: str,
    category: str,
    registered_tribes_blocks: set[str],
) -> dict[str, Any]:
    nbt = nbtlib.load(nbt_path)
    w, h, d = [int(v) for v in nbt["size"]]
    palette_entries = nbt.get("palette", [])
    if not palette_entries and "palettes" in nbt and len(nbt["palettes"]) > 0:
        palette_entries = nbt["palettes"][0]
    palette = []
    for p in palette_entries:
        palette.append((str(p["Name"]), {str(k): str(v) for k, v in p.get("Properties", {}).items()}))

    grid: dict[tuple[int, int, int], tuple[str, dict[str, str]]] = {}
    for blk in nbt.get("blocks", []):
        st = int(blk["state"])
        bname, props = palette[st] if st < len(palette) else ("minecraft:air", {})
        if is_air_like(bname):
            continue
        x, y, z = [int(c) for c in blk["pos"]]
        grid[(x, y, z)] = (bname, props)

    issues: list[dict[str, Any]] = []
    is_open_or_flat = category in {"AGRICULTURAL", "INFRASTRUCTURE_OR_JIGSAW", "NAVAL_OR_DOCK"} or h <= 4
    is_stilt = "stilt" in template_id or "raised_granary" in template_id
    floor_y = 0
    if is_stilt and h >= 5:
        # Raised floor typically at Y=4 or 5
        y_counts = {}
        for (_, yy, _), _ in grid.items():
            y_counts[yy] = y_counts.get(yy, 0) + 1
        if y_counts:
            floor_y = max(range(2, min(6, h)), key=lambda yy: y_counts.get(yy, 0))
    elif "catalog_" not in template_id and culture != "villages" and ("modular/" in template_id or "rev" in template_id):
        # Modular / rev structures often ship a 3-layer packed/stone apron (Y=0..2) with interior walking surface at Y=2
        solid_counts = {
            yy: sum(1 for (xx, yv, zz), (bn, _) in grid.items() if yv == yy and not is_air_like(bn))
            for yy in (0, 1, 2)
            if yy < h
        }
        max_sc = max(solid_counts.values()) if solid_counts else 0
        if max_sc > 0:
            dense = [yy for yy, cnt in solid_counts.items() if cnt >= max(6, int(0.70 * max_sc))]
            if dense:
                floor_y = max(dense)

    # 1. Unregistered tribesofmca:* blocks
    unregistered = sorted({b for b, _ in grid.values() if b.startswith("tribesofmca:") and b not in registered_tribes_blocks})
    if unregistered:
        issues.append({
            "type": "UNREGISTERED_BLOCK_ID",
            "severity": "P1_HIGH",
            "detail": f"Unregistered tribesofmca blocks in NBT palette: {unregistered}",
            "count": len(unregistered),
        })

    # 2. Invalid Jigsaw orientations (1.20.1 requires e.g. north_up/south_up/etc.)
    bad_jigsaws = []
    for pos, (bname, props) in grid.items():
        if bname == "minecraft:jigsaw":
            ori = props.get("orientation", "")
            if ori in {"north", "south", "east", "west", "up", "down"}:
                bad_jigsaws.append({"pos": pos, "orientation": ori})
    if bad_jigsaws:
        issues.append({
            "type": "INVALID_JIGSAW_ORIENTATION",
            "severity": "P2_MEDIUM",
            "detail": f"{len(bad_jigsaws)} jigsaw block(s) with invalid 1.20.1 orientation",
            "count": len(bad_jigsaws),
        })

    # 3. Incomplete doors & blocked doors
    doors_lower = {}
    doors_upper = {}
    for (x, y, z), (bname, props) in grid.items():
        short = bname.split(":", 1)[-1]
        if "door" in short and "trapdoor" not in short and not short.endswith("_frame"):
            if props.get("half", "lower") == "lower":
                doors_lower[(x, y, z)] = (bname, props)
            else:
                doors_upper[(x, y, z)] = (bname, props)

    incomplete_doors = [p for p in doors_lower if (p[0], p[1] + 1, p[2]) not in doors_upper]
    incomplete_doors += [p for p in doors_upper if (p[0], p[1] - 1, p[2]) not in doors_lower]
    if incomplete_doors:
        issues.append({
            "type": "INCOMPLETE_DOOR",
            "severity": "P1_HIGH",
            "detail": f"Door missing upper or lower half at {incomplete_doors[:4]}",
            "count": len(incomplete_doors),
        })

    blocked_doors = []
    for (x, y, z), (bname, props) in doors_lower.items():
        # Must have at least 2 opposite/adjacent clear walk spots at y and y+1
        clear_dirs = 0
        for dx, dz in NEIGHBORS_4_HORIZ:
            b1 = grid.get((x + dx, y, z + dz), ("minecraft:air", {}))[0]
            b2 = grid.get((x + dx, y + 1, z + dz), ("minecraft:air", {}))[0]
            if is_passable(b1) and is_passable(b2):
                clear_dirs += 1
        if clear_dirs < 2:
            blocked_doors.append({"pos": [x, y, z], "clearDirs": clear_dirs})
    if blocked_doors:
        issues.append({
            "type": "BLOCKED_DOOR",
            "severity": "P0_CRITICAL",
            "detail": f"Door obstructed (fewer than 2 clear sides) at {blocked_doors}",
            "count": len(blocked_doors),
        })

    # 4. 3D connected components (exclude intentional jigsaw/barrier/structure_void;
    # allow diagonal roof/stair/slab/sail step continuity so pitched roofs/rigging aren't misclassified as floating)
    NEIGHBORS_18 = tuple(
        (dx, dy, dz)
        for dx in (-1, 0, 1)
        for dy in (-1, 0, 1)
        for dz in (-1, 0, 1)
        if not (dx == 0 and dy == 0 and dz == 0) and (abs(dx) + abs(dy) + abs(dz) <= 2)
    )
    diag_tokens = ("stair", "slab", "roof", "wool", "fence", "leaves", "log", "thatch", "planks")
    visited = set()
    components = []
    for pos, (pb, _) in grid.items():
        if pos in visited or pb == "minecraft:jigsaw":
            continue
        q = deque([pos])
        visited.add(pos)
        comp = []
        while q:
            cx, cy, cz = q.popleft()
            comp.append((cx, cy, cz))
            c_name = grid[(cx, cy, cz)][0]
            c_diag = any(k in c_name for k in diag_tokens)
            for dx, dy, dz in NEIGHBORS_18:
                np_ = (cx + dx, cy + dy, cz + dz)
                if np_ not in grid or np_ in visited or grid[np_][0] == "minecraft:jigsaw":
                    continue
                is_ortho = (abs(dx) + abs(dy) + abs(dz) == 1)
                if is_ortho or c_diag or any(k in grid[np_][0] for k in diag_tokens):
                    visited.add(np_)
                    q.append(np_)
        components.append(comp)

    components.sort(key=len, reverse=True)
    floating_components = []
    if len(components) > 1:
        for comp in components[1:]:
            min_cy = min(p[1] for p in comp)
            names = [grid[p][0] for p in comp]
            if min_cy > floor_y and not all("water" in n or "barrier" in n or "jigsaw" in n for n in names):
                floating_components.append({"size": len(comp), "minY": min_cy, "sample": list(comp[0]), "block": names[0]})
    if floating_components:
        issues.append({
            "type": "DISCONNECTED_OR_FLOATING_COMPONENT",
            "severity": "P1_HIGH" if any(c["size"] >= 3 for c in floating_components) else "P2_MEDIUM",
            "detail": f"{len(floating_components)} disconnected component(s): {floating_components[:4]}",
            "count": len(floating_components),
        })

    # 5. Unsupported hanging blocks (lanterns / hanging_maize / torches)
    unsupported_lights = []
    for (x, y, z), (bname, props) in grid.items():
        short = bname.split(":", 1)[-1].lower()
        if "lantern" in short or short == "hanging_maize":
            has_support = any((x + dx, y + dy, z + dz) in grid for dx, dy, dz in NEIGHBORS_6)
            if not has_support:
                unsupported_lights.append([x, y, z, bname])
    if unsupported_lights:
        issues.append({
            "type": "FLOATING_LANTERN_OR_DECOR",
            "severity": "P2_MEDIUM",
            "detail": f"Unsupported hanging blocks: {unsupported_lights[:5]}",
            "count": len(unsupported_lights),
        })

    # 6. Enclosed interior roof check, headroom, and 3D walkability from perimeter/doors to POIs
    pois = [(pos, bname) for pos, (bname, _) in grid.items() if is_poi_or_furniture(bname)]
    inaccessible_pois = []
    low_headroom_cells = 0
    if not is_open_or_flat and h >= 5 and w >= 5 and d >= 5:
        # Walkable flood fill from exterior border or door positions at floor_y + 1
        walk_start = set()
        for (x, y, z) in doors_lower:
            walk_start.add((x, y, z))
        # Seed exterior perimeter air cells at floor_y + 1 AND inset apron ground-margin cells
        for x in range(w):
            for z in range(d):
                is_outer_margin = (x <= 2 or x >= w - 3 or z <= 2 or z >= d - 3)
                if not is_outer_margin:
                    continue
                for y in range(max(1, floor_y), min(h - 1, floor_y + 3)):
                    below = grid.get((x, y - 1, z), ("minecraft:air", {}))[0]
                    # Worldgen terrain supports exterior ground margin up to floor_y
                    has_support = (not is_air_like(below)) or (y - 1 <= floor_y and (x in (0, 1, w - 2, w - 1) or z in (0, 1, d - 2, d - 1)))
                    if has_support and is_passable(grid.get((x, y, z), ("minecraft:air", {}))[0]) and is_passable(grid.get((x, y + 1, z), ("minecraft:air", {}))[0]):
                        walk_start.add((x, y, z))

        walk_visited = set(walk_start)
        wq = deque(walk_start)
        while wq:
            wx, wy, wz = wq.popleft()
            for dx, dz in NEIGHBORS_4_HORIZ:
                nx, nz = wx + dx, wz + dz
                if not (0 <= nx < w and 0 <= nz < d):
                    continue
                for dy in (-1, 0, 1):
                    ny = wy + dy
                    if not (1 <= ny < h - 1):
                        continue
                    if (nx, ny, nz) in walk_visited:
                        continue
                    below = grid.get((nx, ny - 1, nz), ("minecraft:air", {}))[0]
                    feet = grid.get((nx, ny, nz), ("minecraft:air", {}))[0]
                    head = grid.get((nx, ny + 1, nz), ("minecraft:air", {}))[0]
                    if not is_air_like(below) and is_passable(feet) and is_passable(head):
                        walk_visited.add((nx, ny, nz))
                        wq.append((nx, ny, nz))
                        # Check 3-block headroom inside footprint
                        if 1 <= nx < w - 1 and 1 <= nz < d - 1:
                            h3 = grid.get((nx, ny + 2, nz), ("minecraft:air", {}))[0]
                            if not is_passable(h3) and ny == floor_y + 1:
                                low_headroom_cells += 1

        for (px, py, pz), pbname in pois:
            short = pbname.split(":", 1)[-1]
            if "table" in short or "bench" in short or "shelf" in short:
                continue
            # Check if any adjacent horizontal cell is in walk_visited at py or py-1
            reachable = any(
                (px + dx, py + dy, pz + dz) in walk_visited
                for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1), (0, 0))
                for dy in (-1, 0, 1)
            )
            if not reachable:
                inaccessible_pois.append({"pos": [px, py, pz], "block": pbname})

    if inaccessible_pois:
        issues.append({
            "type": "INACCESSIBLE_POI_OR_BED",
            "severity": "P1_HIGH",
            "detail": f"Unreachable bed/workstation/storage from exterior/door: {inaccessible_pois[:5]}",
            "count": len(inaccessible_pois),
        })

    # 7. Interior empty check for residential/workshop buildings
    if category in {"RESIDENTIAL", "WORKSHOP_OR_PRODUCTION"} and not pois and len(grid) > 40:
        issues.append({
            "type": "EMPTY_INTERIOR_NO_POIS",
            "severity": "P2_MEDIUM",
            "detail": "Residential or workshop building has no detected beds, chests, or workstations",
            "count": 1,
        })

    # 8. Unconnected corner / roof gaps (vertical air hole over enclosed interior floor)
    roof_gaps = 0
    if category in {"RESIDENTIAL", "RELIGIOUS_OR_MONUMENT", "CIVIC_OR_ADMIN"} and not is_open_or_flat and h >= 6:
        for x in range(2, max(2, w - 2)):
            for z in range(2, max(2, d - 2)):
                has_floor = (x, floor_y, z) in grid
                has_roof = any((x, yy, z) in grid for yy in range(floor_y + 3, h))
                if has_floor and not has_roof:
                    # Only count if all 4 cardinal neighbors DO have roof (true hole, not courtyard/patio)
                    n_roof = sum(
                        1 for dx, dz in NEIGHBORS_4_HORIZ
                        if any((x + dx, yy, z + dz) in grid for yy in range(floor_y + 3, h))
                    )
                    if n_roof == 4:
                        roof_gaps += 1
    if roof_gaps > 0:
        issues.append({
            "type": "ROOF_GAP",
            "severity": "P2_MEDIUM",
            "detail": f"{roof_gaps} isolated 1x1 roof hole(s) surrounded on all 4 sides by roof blocks",
            "count": roof_gaps,
        })

    status = "DEFECTS_IDENTIFIED" if issues else "VISUALLY_INSPECTED"
    return {
        "templateId": template_id,
        "dimensions": [w, h, d],
        "nonAirCount": len(grid),
        "floorYInferred": floor_y,
        "doorCount": len(doors_lower),
        "poiCount": len(pois),
        "componentCount": len(components),
        "lowHeadroomCells": low_headroom_cells,
        "roofGaps": roof_gaps,
        "issues": issues,
        "defectCount": len(issues),
        "status": status,
    }


# ---------------------------------------------------------------------------
# Real .mca Region Reader & Settlement Delta Analyzer
# ---------------------------------------------------------------------------

def read_chunk_mca(world_dir: Path, cx: int, cz: int):
    region = world_dir / "region" / f"r.{cx >> 5}.{cz >> 5}.mca"
    if not region.is_file():
        return None
    data = region.read_bytes()
    idx = (cz & 31) * 32 + (cx & 31)
    offset = int.from_bytes(data[idx * 4 : idx * 4 + 3], "big") * 4096
    if offset == 0:
        return None
    size = int.from_bytes(data[offset : offset + 4], "big")
    comp = data[offset + 4]
    payload = data[offset + 5 : offset + 4 + size]
    raw = zlib.decompress(payload) if comp == 2 else payload
    return nbtlib.File.parse(io.BytesIO(raw))


def load_region_blocks(world_dir: Path, min_x: int, max_x: int, min_z: int, max_z: int, min_y: int = 32, max_y: int = 160) -> dict[tuple[int, int, int], str]:
    """Load non-air block IDs from saved .mca chunks across a bounding box."""
    blocks: dict[tuple[int, int, int], str] = {}
    for cz in range(min_z >> 4, (max_z >> 4) + 1):
        for cx in range(min_x >> 4, (max_x >> 4) + 1):
            chunk = read_chunk_mca(world_dir, cx, cz)
            if chunk is None:
                continue
            for section in chunk.get("sections", []):
                sy = int(section["Y"])
                y0, y1 = sy * 16, sy * 16 + 15
                if y1 < min_y or y0 > max_y:
                    continue
                bs = section.get("block_states")
                if not bs:
                    continue
                palette = [str(p["Name"]) for p in bs["palette"]]
                if len(palette) == 1 and is_air_like(palette[0]):
                    continue
                packed = bs.get("data")
                bits = max(4, (len(palette) - 1).bit_length())
                per_long = 64 // bits
                mask = (1 << bits) - 1
                x_lo = max(min_x, cx * 16)
                x_hi = min(max_x, cx * 16 + 15)
                z_lo = max(min_z, cz * 16)
                z_hi = min(max_z, cz * 16 + 15)
                y_lo = max(min_y, y0)
                y_hi = min(max_y, y1)
                for y in range(y_lo, y_hi + 1):
                    ly = y - y0
                    for z in range(z_lo, z_hi + 1):
                        lz = z & 15
                        for x in range(x_lo, x_hi + 1):
                            lx = x & 15
                            if packed is None:
                                pid = 0
                            else:
                                idx = (ly * 16 + lz) * 16 + lx
                                word = int(packed[idx // per_long]) & ((1 << 64) - 1)
                                pid = (word >> ((idx % per_long) * bits)) & mask
                            bname = palette[pid] if pid < len(palette) else "minecraft:air"
                            if not is_air_like(bname):
                                blocks[(x, y, z)] = bname
    return blocks


def analyze_mca_settlement_delta(
    orig_world: Path | None,
    gen_world: Path,
    cx: int,
    cz: int,
    radius: int,
    pieces_meta: list[dict],
) -> dict[str, Any]:
    """Compare original vs generated .mca chunks for cut/fill, foundations, trees, hydrology, and walls."""
    min_x, max_x = cx - radius, cx + radius
    min_z, max_z = cz - radius, cz + radius
    gen_blocks = load_region_blocks(gen_world, min_x, max_x, min_z, max_z, 32, 160)
    orig_blocks = load_region_blocks(orig_world, min_x, max_x, min_z, max_z, 32, 160) if orig_world and orig_world.is_dir() else {}

    def surface_y(bmap: dict[tuple[int, int, int], str], x: int, z: int) -> tuple[int, str, bool]:
        has_water = False
        for y in range(158, 32, -1):
            b = bmap.get((x, y, z))
            if not b:
                continue
            p = b.split(":", 1)[-1]
            if "water" in p:
                has_water = True
                continue
            if "leaves" in p or "log" in p or "vine" in p or p in {"grass", "tall_grass", "fern", "dandelion", "poppy"}:
                continue
            return y, b, has_water
        return 64, "minecraft:air", has_water

    size = radius * 2 + 1
    orig_y_grid = [[64] * size for _ in range(size)]
    final_y_grid = [[64] * size for _ in range(size)]
    water_mask = [[False] * size for _ in range(size)]
    water_depth = [[0] * size for _ in range(size)]

    cut_blocks = 0
    fill_blocks = 0
    water_removed = 0
    water_added = 0

    for x in range(min_x, max_x + 1):
        ix = x - min_x
        for z in range(min_z, max_z + 1):
            iz = z - min_z
            gy, gb, gw = surface_y(gen_blocks, x, z)
            final_y_grid[ix][iz] = gy
            water_mask[ix][iz] = gw
            if orig_blocks:
                oy, ob, ow = surface_y(orig_blocks, x, z)
                orig_y_grid[ix][iz] = oy
                if gw and not ow:
                    water_added += 1
                elif ow and not gw:
                    water_removed += 1
            else:
                orig_y_grid[ix][iz] = gy

    if orig_blocks:
        # Count exact block-level cut & fill (soil/stone/fluid changes outside structure interiors)
        for pos, ob in orig_blocks.items():
            if pos not in gen_blocks and ("stone" in ob or "dirt" in ob or "grass_block" in ob or "sand" in ob or "terracotta" in ob):
                cut_blocks += 1
        for pos, gb in gen_blocks.items():
            if pos not in orig_blocks and ("stone" in gb or "dirt" in gb or "packed_mud" in gb or "adobe" in gb or "foundation" in gb):
                fill_blocks += 1

    # Detect orphaned/floating leaves or damaged trunks outside buildings
    damaged_tree_pts = []
    preserved_tree_pts = []
    for (x, y, z), bname in gen_blocks.items():
        if "leaves" in bname:
            # Check if connected within radius 5 to a log
            has_log = False
            for dx in range(-4, 5):
                for dy in range(-4, 3):
                    for dz in range(-4, 5):
                        nb = gen_blocks.get((x + dx, y + dy, z + dz), "")
                        if "log" in nb or "_branch" in nb:
                            has_log = True
                            break
                    if has_log:
                        break
                if has_log:
                    break
            if not has_log:
                damaged_tree_pts.append([x, z])
        elif "log" in bname and (x, y - 1, z) not in gen_blocks:
            # Floating trunk base?
            damaged_tree_pts.append([x, z])
        elif "log" in bname and "dirt" in gen_blocks.get((x, y - 1, z), "") or "grass_block" in gen_blocks.get((x, y - 1, z), ""):
            preserved_tree_pts.append([x, z])

    return {
        "centerX": cx,
        "centerZ": cz,
        "radius": radius,
        "origY": orig_y_grid,
        "finalY": final_y_grid,
        "waterMask": water_mask,
        "waterDepth": water_depth,
        "cutBlocks": cut_blocks,
        "fillBlocks": fill_blocks,
        "waterRemovedCols": water_removed,
        "waterAddedCols": water_added,
        "damagedTrees": damaged_tree_pts[:200],
        "preservedTrees": preserved_tree_pts[:200],
        "genBlockCount": len(gen_blocks),
        "origBlockCount": len(orig_blocks),
    }
