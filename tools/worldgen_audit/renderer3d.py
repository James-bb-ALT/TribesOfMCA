"""3D BlockState voxel renderer (real Tribes + Vanilla 1.20.1 textures) & 11-mode technical map engine."""
from __future__ import annotations

import hashlib
import io
import json
import math
import os
import zipfile
from pathlib import Path
from typing import Any
import numpy as np
from PIL import Image, ImageDraw, ImageFont
import nbtlib

ROOT = Path(__file__).resolve().parents[2]
TRIBES_TEX_DIR = ROOT / "src/main/resources/assets/tribesofmca/textures/block"
VANILLA_JAR = Path(os.environ.get("APPDATA", "")) / "ModrinthApp/meta/versions/1.20.1-47.4.28/1.20.1-47.4.28.jar"

_COLOR_CACHE: dict[str, tuple[int, int, int, int]] = {}
_TEX_INIT = False

# Explicit fallback/override colors for biomes/foliage/special blocks
EXPLICIT_COLORS: dict[str, tuple[int, int, int, int]] = {
    "minecraft:grass_block": (106, 158, 72, 255),
    "minecraft:dirt": (134, 96, 67, 255),
    "minecraft:coarse_dirt": (119, 85, 59, 255),
    "minecraft:dirt_path": (176, 149, 98, 255),
    "minecraft:packed_mud": (142, 106, 79, 255),
    "minecraft:sand": (219, 207, 163, 255),
    "minecraft:water": (52, 108, 185, 175),
    "minecraft:lava": (225, 92, 24, 235),
    "minecraft:oak_leaves": (74, 128, 48, 235),
    "minecraft:jungle_leaves": (66, 134, 44, 235),
    "minecraft:spruce_leaves": (58, 92, 58, 235),
    "minecraft:birch_leaves": (92, 136, 66, 235),
    "minecraft:acacia_leaves": (84, 126, 46, 235),
    "minecraft:dark_oak_leaves": (60, 108, 40, 235),
    "minecraft:mangrove_leaves": (76, 132, 48, 235),
    "minecraft:glass": (180, 220, 235, 110),
    "minecraft:glass_pane": (180, 220, 235, 125),
    "minecraft:lantern": (245, 200, 90, 255),
    "minecraft:torch": (250, 210, 95, 255),
    "minecraft:wall_torch": (250, 210, 95, 255),
    "minecraft:campfire": (230, 120, 45, 255),
    "minecraft:soul_campfire": (80, 200, 220, 255),
    "minecraft:farmland": (98, 65, 38, 255),
    "minecraft:wheat": (188, 175, 68, 255),
    "minecraft:carrots": (96, 168, 62, 255),
    "minecraft:potatoes": (86, 155, 64, 255),
    "minecraft:jigsaw": (195, 70, 210, 220),
    "minecraft:barrier": (255, 0, 0, 40),
}

CATEGORY_COLORS: dict[str, tuple[int, int, int]] = {
    "RESIDENTIAL": (76, 175, 80),
    "COMMERCIAL_OR_STORAGE": (255, 183, 77),
    "WORKSHOP_OR_PRODUCTION": (255, 112, 67),
    "RELIGIOUS_OR_MONUMENT": (171, 71, 188),
    "CIVIC_OR_ADMIN": (66, 165, 245),
    "AGRICULTURAL": (156, 204, 101),
    "DEFENSIVE": (239, 83, 80),
    "NAVAL_OR_DOCK": (38, 198, 218),
    "STILT_OR_GRANARY": (141, 110, 99),
    "OTHER": (158, 158, 158),
}


def _avg_png_rgba(raw: bytes) -> tuple[int, int, int, int] | None:
    try:
        im = Image.open(io.BytesIO(raw)).convert("RGBA")
        arr = np.array(im, dtype=np.float32)
        alpha = arr[:, :, 3]
        mask = alpha > 20
        if not np.any(mask):
            return None
        rgb = arr[mask][:, :3].mean(axis=0)
        a_mean = float(alpha[mask].mean())
        return (int(rgb[0]), int(rgb[1]), int(rgb[2]), int(min(255, max(160, a_mean))))
    except Exception:
        return None


def init_texture_cache() -> None:
    global _TEX_INIT
    if _TEX_INIT:
        return
    _TEX_INIT = True
    for k, v in EXPLICIT_COLORS.items():
        _COLOR_CACHE[k] = v

    if TRIBES_TEX_DIR.is_dir():
        for png in TRIBES_TEX_DIR.glob("*.png"):
            col = _avg_png_rgba(png.read_bytes())
            if col:
                _COLOR_CACHE[f"tribesofmca:{png.stem}"] = col

    if VANILLA_JAR.is_file():
        try:
            with zipfile.ZipFile(VANILLA_JAR, "r") as zf:
                for name in zf.namelist():
                    if name.startswith("assets/minecraft/textures/block/") and name.endswith(".png"):
                        stem = Path(name).stem
                        key = f"minecraft:{stem}"
                        if key in _COLOR_CACHE:
                            continue
                        col = _avg_png_rgba(zf.read(name))
                        if col:
                            _COLOR_CACHE[key] = col
        except Exception:
            pass


def block_rgba(block_id: str) -> tuple[int, int, int, int]:
    init_texture_cache()
    if block_id in _COLOR_CACHE:
        return _COLOR_CACHE[block_id]
    ns, path = block_id.split(":", 1) if ":" in block_id else ("minecraft", block_id)
    # Try normalized suffixes (_top, _side, _planks, removing _stairs/_slab/_wall/_fence)
    candidates = [
        f"{ns}:{path}_top",
        f"{ns}:{path}_side",
        f"{ns}:{path}_front",
        f"{ns}:{path}s",
    ]
    for suf in ("_stairs", "_slab", "_wall", "_fence_gate", "_fence", "_door", "_trapdoor", "_button", "_pressure_plate"):
        if path.endswith(suf):
            base = path[: -len(suf)]
            candidates.extend([f"{ns}:{base}", f"{ns}:{base}_planks", f"{ns}:{base}_block", f"{ns}:{base}s"])
    if ns == "tribesofmca":
        # Common architectural texture names
        if "thatch" in path:
            candidates.append("tribesofmca:thatch_block")
        if "shingle" in path:
            candidates.append("tribesofmca:wooden_shingle")
        if "turf_roof" in path:
            candidates.append("minecraft:grass_block")
        if "clay_roof" in path:
            candidates.append("tribesofmca:clay_roof_tile")
        if "adobe" in path:
            candidates.append("tribesofmca:adobe_block")
        if "limestone" in path:
            candidates.append("tribesofmca:limestone_block")
        if "bark" in path:
            candidates.append("tribesofmca:bark_wall")
        if "palisade" in path:
            candidates.append("tribesofmca:palisade_log")
        if "colonial" in path:
            candidates.append("tribesofmca:white_plaster_wall")
        if "dock" in path:
            candidates.append("tribesofmca:dock_planks")

    for c in candidates:
        if c in _COLOR_CACHE:
            _COLOR_CACHE[block_id] = _COLOR_CACHE[c]
            return _COLOR_CACHE[c]

    # Semantic fallback
    p = path.lower()
    if "water" in p:
        col = (52, 108, 185, 175)
    elif "leaves" in p or "foliage" in p or "sapling" in p or "fern" in p or "grass" in p:
        col = (68, 128, 52, 230)
    elif "log" in p or "wood" in p or "plank" in p or "beam" in p or "bark" in p or "barrel" in p or "chest" in p or "door" in p:
        col = (138, 96, 56, 255)
    elif "thatch" in p or "hay" in p or "straw" in p:
        col = (194, 166, 82, 255)
    elif "adobe" in p or "terracotta" in p or "mud" in p or "clay" in p or "sand" in p:
        col = (192, 146, 102, 255)
    elif "limestone" in p or "stucco" in p or "quartz" in p or "white" in p:
        col = (218, 214, 198, 255)
    elif "stone" in p or "cobble" in p or "brick" in p or "andesite" in p or "deepslate" in p:
        col = (128, 130, 126, 255)
    elif "bed" in p:
        col = (182, 54, 54, 255)
    elif "copper" in p:
        col = (88, 162, 142, 255)
    elif "lantern" in p or "torch" in p or "candle" in p or "glow" in p:
        col = (248, 206, 92, 255)
    else:
        h = hashlib.md5(block_id.encode("utf-8")).digest()
        col = (80 + h[0] % 130, 80 + h[1] % 130, 80 + h[2] % 130, 255)
    _COLOR_CACHE[block_id] = col
    return col


def struct_category_color(block_id: str) -> tuple[int, int, int, int]:
    p = block_id.split(":", 1)[-1].lower()
    if "water" in p or "ice" == p:
        return (50, 130, 220, 180)
    if "door" in p or "gate" in p:
        return (255, 225, 55, 255)
    if any(k in p for k in ("bed", "lectern", "chest", "barrel", "jar", "basket", "crate", "anvil", "smithing", "smoker", "furnace", "crafting_table", "cauldron", "beehive", "enchanting", "waystone", "bounty", "skillet", "cooking_pot", "stove", "totem", "altar")):
        return (240, 60, 220, 255)
    if any(k in p for k in ("roof", "thatch", "shingle", "clay_roof", "turf_roof", "stairs", "ridge", "eave")):
        return (225, 115, 55, 255)
    if any(k in p for k in ("foundation", "stone_base", "cobble", "stone_brick", "limestone", "packed_mud")):
        return (125, 135, 145, 255)
    if any(k in p for k in ("leaves", "sapling", "flower", "grass", "fern", "crop", "wheat", "carrot", "potato", "bamboo", "vine")):
        return (75, 185, 75, 235)
    if any(k in p for k in ("wall", "plank", "log", "adobe", "plaster", "bark", "panel", "beam", "pillar", "column")):
        return (210, 185, 135, 255)
    if any(k in p for k in ("lantern", "torch", "candle", "campfire")):
        return (255, 245, 130, 255)
    return (175, 175, 185, 255)


def is_thin_or_cross(block_id: str) -> bool:
    p = block_id.split(":", 1)[-1].lower()
    return any(k in p for k in ("fence", "wall", "pane", "bars", "torch", "lantern", "flower", "grass", "fern", "sapling", "vine", "wheat", "carrot", "potato", "crop", "candle", "rod", "rail"))


def nbt_to_voxels(nbt_path: Path) -> tuple[tuple[int, int, int], dict[tuple[int, int, int], tuple[str, dict[str, str]]]]:
    nbt = nbtlib.load(nbt_path)
    w, h, d = [int(v) for v in nbt["size"]]
    palette_entries = nbt.get("palette", [])
    if not palette_entries and "palettes" in nbt and len(nbt["palettes"]) > 0:
        palette_entries = nbt["palettes"][0]
    palette = []
    for p in palette_entries:
        name = str(p["Name"])
        props = {str(k): str(v) for k, v in p.get("Properties", {}).items()}
        palette.append((name, props))

    voxels: dict[tuple[int, int, int], tuple[str, dict[str, str]]] = {}
    for blk in nbt.get("blocks", []):
        st = int(blk["state"])
        bname, bprops = palette[st] if st < len(palette) else ("minecraft:air", {})
        if bname in {"minecraft:air", "minecraft:cave_air", "minecraft:void_air", "minecraft:structure_void"}:
            continue
        x, y, z = [int(c) for c in blk["pos"]]
        voxels[(x, y, z)] = (bname, bprops)
    return (w, h, d), voxels


def render_orthographic(
    dims: tuple[int, int, int],
    voxels: dict[tuple[int, int, int], tuple[str, dict[str, str]]],
    direction: str,
    width_px: int = 320,
    height_px: int = 240,
    mode: str = "arch",
    bg: tuple[int, int, int] = (24, 28, 36),
    highlight_poi: bool = False,
) -> Image.Image:
    w, h, d = dims
    if direction in ("front", "back"):
        u_max, v_max = w, h
    elif direction in ("left", "right"):
        u_max, v_max = d, h
    else:  # top
        u_max, v_max = w, d

    canvas = np.full((v_max, u_max, 3), bg, dtype=np.uint8)
    best_depth = np.full((v_max, u_max), -10**9, dtype=np.int32)

    for (x, y, z), (bname, _) in voxels.items():
        if direction == "front":      # looking from +Z toward -Z
            u, v, depth = x, h - 1 - y, z
        elif direction == "back":     # looking from -Z toward +Z
            u, v, depth = w - 1 - x, h - 1 - y, -z
        elif direction == "left":     # looking from -X toward +X
            u, v, depth = z, h - 1 - y, -x
        elif direction == "right":    # looking from +X toward -X
            u, v, depth = d - 1 - z, h - 1 - y, x
        else:                         # top: looking from +Y down
            u, v, depth = x, z, y

        if not (0 <= u < u_max and 0 <= v < v_max):
            continue
        if depth <= best_depth[v, u]:
            continue
        best_depth[v, u] = depth
        rgba = struct_category_color(bname) if mode == "geom" else block_rgba(bname)
        r, g, b, a = rgba
        if highlight_poi and struct_category_color(bname)[:3] == (240, 60, 220):
            r, g, b = 255, 65, 235
        shade = 0.85 if direction in ("left", "right") else (1.0 if direction == "top" else 0.92)
        if a < 220:
            r = int(r * 0.7 + bg[0] * 0.3)
            g = int(g * 0.7 + bg[1] * 0.3)
            b = int(b * 0.7 + bg[2] * 0.3)
        canvas[v, u] = (min(255, int(r * shade)), min(255, int(g * shade)), min(255, int(b * shade)))

    img = Image.fromarray(canvas, "RGB")
    scale = max(1, min(width_px // max(1, u_max), height_px // max(1, v_max)))
    resized = img.resize((u_max * scale, v_max * scale), Image.Resampling.NEAREST)
    out = Image.new("RGB", (width_px, height_px), bg)
    out.paste(resized, ((width_px - resized.width) // 2, (height_px - resized.height) // 2))
    return out


def render_isometric(
    dims: tuple[int, int, int],
    voxels: dict[tuple[int, int, int], tuple[str, dict[str, str]]],
    yaw_deg: float = 45.0,
    pitch_deg: float = 30.0,
    width_px: int = 440,
    height_px: int = 340,
    mode: str = "arch",
    bg: tuple[int, int, int] = (22, 26, 34),
    cut_y_max: int | None = None,
    cut_x_max: int | None = None,
    highlight_poi: bool = False,
) -> Image.Image:
    """Fast painter's-algorithm voxel projection with 3-face shading."""
    w, h, d = dims
    cx, cy, cz = w / 2.0, h / 2.0, d / 2.0
    yaw = math.radians(yaw_deg)
    pitch = math.radians(pitch_deg)
    cyw, syw = math.cos(yaw), math.sin(yaw)
    cpt, spt = math.cos(pitch), math.sin(pitch)

    span = max(1.0, math.sqrt(w * w + h * h + d * d))
    px_per_block = max(2.0, min(width_px, height_px) * 0.78 / span)
    tile = max(2, int(round(px_per_block)))

    items = []
    for (x, y, z), (bname, _) in voxels.items():
        if cut_y_max is not None and y > cut_y_max:
            continue
        if cut_x_max is not None and x > cut_x_max:
            continue
        dx, dy, dz = x - cx, y - cy, z - cz
        rx = dx * cyw - dz * syw
        rz0 = dx * syw + dz * cyw
        ry = dy * cpt - rz0 * spt
        depth = dy * spt + rz0 * cpt
        sx = int(round(width_px * 0.5 + rx * px_per_block))
        sy = int(round(height_px * 0.52 - ry * px_per_block))
        items.append((depth, sx, sy, bname, y))

    items.sort(key=lambda it: it[0])
    img = Image.new("RGB", (width_px, height_px), bg)
    draw = ImageDraw.Draw(img)

    half = max(1, tile // 2 + 1)
    top_h = max(1, tile // 3 + 1)
    for _, sx, sy, bname, y in items:
        if sx < -tile or sx > width_px + tile or sy < -tile or sy > height_px + tile:
            continue
        rgba = struct_category_color(bname) if mode == "geom" else block_rgba(bname)
        r, g, b, a = rgba
        if highlight_poi and struct_category_color(bname)[:3] == (240, 60, 220):
            r, g, b = 255, 65, 235
        # Subtle elevation tint
        ef = 0.90 + min(0.16, y * 0.008)
        top_c = (min(255, int(r * ef)), min(255, int(g * ef)), min(255, int(b * ef)))
        side_c = (min(255, int(r * 0.78 * ef)), min(255, int(g * 0.78 * ef)), min(255, int(b * 0.78 * ef)))
        if is_thin_or_cross(bname):
            q = max(1, half // 2)
            draw.rectangle((sx - q, sy - half, sx + q, sy + half), fill=top_c)
        else:
            draw.rectangle((sx - half, sy - half + top_h, sx + half, sy + half), fill=side_c)
            draw.rectangle((sx - half, sy - half, sx + half, sy - half + top_h), fill=top_c)
    return img


def render_template_sheet(
    nbt_path: Path,
    template_id: str,
    culture: str,
    category: str,
    door_coords: list[dict],
    out_png: Path,
    validation_summary: dict | None = None,
) -> dict[str, Any]:
    """Render up to 12 required perspectives into one composite sheet and return perspective metadata."""
    dims, voxels = nbt_to_voxels(nbt_path)
    w, h, d = dims
    panels: list[tuple[str, Image.Image]] = []
    skipped: list[dict[str, str]] = []

    # 1..5 Orthographic faces + top
    panels.append(("1_Fachada_Frontal", render_orthographic(dims, voxels, "front", 320, 220)))
    panels.append(("2_Fachada_Traseira", render_orthographic(dims, voxels, "back", 320, 220)))
    panels.append(("3_Lateral_Esquerda", render_orthographic(dims, voxels, "left", 320, 220)))
    panels.append(("4_Lateral_Direita", render_orthographic(dims, voxels, "right", 320, 220)))
    panels.append(("5_Vista_Superior", render_orthographic(dims, voxels, "top", 320, 220)))

    # 6..7 Isometric front & back
    panels.append(("6_Iso_Frontal", render_isometric(dims, voxels, 45.0, 28.0, 320, 220, "arch")))
    panels.append(("7_Iso_Traseira", render_isometric(dims, voxels, 225.0, 28.0, 320, 220, "arch")))

    # 8 Interior horizontal slice (if height >= 4)
    if h >= 4:
        floor_y = 2 if (culture != "villages" and "catalog_" not in template_id and "rev" in template_id) else 0
        slice_y = min(h - 1, floor_y + 2)
        panels.append((f"8_Interior_Corte_Y{slice_y}", render_isometric(dims, voxels, 45.0, 42.0, 320, 220, "arch", cut_y_max=slice_y)))
    else:
        skipped.append({"perspective": "8_Interior", "reason": f"Flat open template (height={h} < 4), no enclosed interior"})

    # 9 Vertical cross-section
    if w >= 3:
        panels.append((f"9_Corte_Vertical_X{w // 2}", render_isometric(dims, voxels, 55.0, 22.0, 320, 220, "geom", cut_x_max=w // 2)))
    else:
        skipped.append({"perspective": "9_Corte_Vertical", "reason": f"Too narrow (width={w} < 3)"})

    # 10 Foundation slice (Y <= 2)
    panels.append(("10_Fundacao_Y0_2", render_isometric(dims, voxels, 45.0, 35.0, 320, 220, "geom", cut_y_max=min(2, h - 1))))

    # 11 Main entrance closeup
    if door_coords:
        dc = door_coords[0]
        sub = {p: val for p, val in voxels.items() if abs(p[0] - dc["x"]) <= 3 and abs(p[2] - dc["z"]) <= 3 and p[1] <= dc["y"] + 3}
        panels.append(("11_Entrada_Principal", render_isometric(dims, sub, 35.0, 25.0, 320, 220, "arch")))
    else:
        panels.append(("11_Acesso_Frontal_Zoom", render_isometric(dims, voxels, 15.0, 22.0, 320, 220, "arch")))

    # 12 Functional equipment / POIs highlight
    panels.append(("12_Equipamentos_POIs", render_isometric(dims, voxels, 45.0, 38.0, 320, 220, "geom", cut_y_max=max(2, h - 2), highlight_poi=True)))

    cols = 4
    rows = math.ceil(len(panels) / cols)
    pw, ph = 320, 220
    header_h = 54
    sheet = Image.new("RGB", (cols * pw + 24, header_h + rows * (ph + 26) + 12), (16, 19, 25))
    draw = ImageDraw.Draw(sheet)
    status_str = validation_summary.get("status", "SIMULATED") if validation_summary else "SIMULATED"
    defects_cnt = validation_summary.get("defectCount", 0) if validation_summary else 0
    draw.text((12, 10), f"{template_id} | civ={culture} | cat={category} | size={w}x{h}x{d} | status={status_str} (issues={defects_cnt})", fill=(240, 240, 245))
    draw.text((12, 30), f"Perspectives={len(panels)} | Skipped={len(skipped)} | Mode: Architectural + Geometric/POI (Tribes + Vanilla textures)", fill=(165, 190, 210))

    for idx, (label, pim) in enumerate(panels):
        r = idx // cols
        c = idx % cols
        x0 = 12 + c * pw
        y0 = header_h + r * (ph + 26)
        sheet.paste(pim, (x0, y0 + 20))
        draw.text((x0 + 6, y0 + 3), label, fill=(215, 225, 235))

    out_png.parent.mkdir(parents=True, exist_ok=True)
    sheet.save(out_png)
    return {"renderedPerspectives": [p[0] for p in panels], "skippedPerspectives": skipped}


# ---------------------------------------------------------------------------
# 11 Technical Render Modes for Settlements (Simulated Grids or Real .mca)
# ---------------------------------------------------------------------------

def _height_color(y: int, min_y: int = 50, max_y: int = 110) -> tuple[int, int, int]:
    t = max(0.0, min(1.0, (y - min_y) / max(1.0, max_y - min_y)))
    if t < 0.35:
        u = t / 0.35
        return (int(40 + 30 * u), int(105 + 85 * u), int(65 + 25 * u))
    if t < 0.7:
        u = (t - 0.35) / 0.35
        return (int(70 + 140 * u), int(190 - 20 * u), int(90 - 40 * u))
    u = (t - 0.7) / 0.3
    return (int(210 + 40 * u), int(170 - 95 * u), int(50 + 25 * u))


def render_settlement_technical_modes(
    sim_data: dict[str, Any],
    out_dir: Path,
    prefix: str,
) -> dict[str, str]:
    """
    Generate all 11 technical render modes from a settlement snapshot dict containing:
    centerX, centerZ, radius, step, gridCols, gridRows,
    origY[][], finalY[][], waterMask[][], waterDepth[][],
    origTrees[(x,z)], preservedTrees[(x,z)], removedTrees[(x,z)], damagedTrees[(x,z)], plantedTrees[(x,z)],
    buildings[{id, category, minX, maxX, minZ, maxZ, targetY, exposedFoundation, cutVol, fillVol, reachable, conflict}],
    routes[[[x,z], ...]],
    wallPoints[[x,z], ...] (optional)
    """
    out_dir.mkdir(parents=True, exist_ok=True)
    cx = int(sim_data["centerX"])
    cz = int(sim_data["centerZ"])
    rad = int(sim_data.get("radius", 64))
    size = rad * 2 + 1
    orig_y = np.array(sim_data["origY"], dtype=np.int32)
    final_y = np.array(sim_data.get("finalY", sim_data["origY"]), dtype=np.int32)
    water = np.array(sim_data["waterMask"], dtype=bool)
    wdepth = np.array(sim_data.get("waterDepth", np.zeros_like(orig_y)), dtype=np.int32)
    buildings = sim_data.get("buildings", [])
    routes = sim_data.get("routes", [])
    wall_pts = sim_data.get("wallPoints", [])
    scale = max(3, 512 // size)

    def blank(bg=(24, 28, 34)) -> np.ndarray:
        return np.full((size, size, 3), bg, dtype=np.uint8)

    def finish(arr: np.ndarray, title: str, fname: str) -> str:
        im = Image.fromarray(arr, "RGB").resize((size * scale, size * scale), Image.Resampling.NEAREST)
        draw = ImageDraw.Draw(im)
        draw.rectangle((4, 4, min(im.width - 4, 480), 26), fill=(12, 14, 18))
        draw.text((10, 8), title, fill=(240, 240, 245))
        p = out_dir / f"{prefix}_{fname}.png"
        im.save(p)
        return p.relative_to(ROOT).as_posix()

    def to_local(wx: int, wz: int) -> tuple[int, int] | None:
        lx, lz = wx - (cx - rad), wz - (cz - rad)
        return (lx, lz) if 0 <= lx < size and 0 <= lz < size else None

    def resample_grid(grid: np.ndarray) -> np.ndarray:
        gh, gw = grid.shape
        if gh == size and gw == size:
            return grid
        # Nearest-neighbor upsample to size x size
        yi = np.clip((np.arange(size) * (gh - 1) / max(1, size - 1)).round().astype(int), 0, gh - 1)
        xi = np.clip((np.arange(size) * (gw - 1) / max(1, size - 1)).round().astype(int), 0, gw - 1)
        return grid[np.ix_(yi, xi)]

    oY = resample_grid(orig_y)
    fY = resample_grid(final_y)
    wM = resample_grid(water.astype(np.int32)) > 0
    wD = resample_grid(wdepth)

    outputs: dict[str, str] = {}

    # 1. Architectural top-down + isometric overview
    a1 = blank((92, 138, 66))
    for z in range(size):
        for x in range(size):
            if wM[x, z]:
                a1[z, x] = (45, 98, 175)
            else:
                shade = max(-25, min(25, (int(fY[x, z]) - 64) * 2))
                a1[z, x] = (max(0, min(255, 96 + shade)), max(0, min(255, 142 + shade)), max(0, min(255, 68 + shade)))
    for r in routes:
        for pt in r:
            loc = to_local(int(pt[0]), int(pt[1]))
            if loc:
                a1[max(0, loc[1]-1):min(size, loc[1]+2), max(0, loc[0]-1):min(size, loc[0]+2)] = (180, 152, 102)
    for wp in wall_pts:
        loc = to_local(int(wp[0]), int(wp[1]))
        if loc:
            a1[loc[1], loc[0]] = (115, 82, 52)
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            a1[z0:z1+1, x0:x1+1] = (176, 126, 78)
    outputs["01_architectural"] = finish(a1, f"{prefix} | 01 Architectural Overview", "01_architectural")

    # 2. Geometric category
    a2 = blank((42, 46, 54))
    a2[wM.T] = (40, 110, 200)
    for r in routes:
        for pt in r:
            loc = to_local(int(pt[0]), int(pt[1]))
            if loc:
                a2[loc[1], loc[0]] = (235, 205, 95)
    for wp in wall_pts:
        loc = to_local(int(wp[0]), int(wp[1]))
        if loc:
            a2[loc[1], loc[0]] = (235, 70, 70)
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            col = CATEGORY_COLORS.get(b.get("category", "OTHER"), (180, 180, 180))
            a2[z0:z1+1, x0:x1+1] = col
    outputs["02_geometric"] = finish(a2, f"{prefix} | 02 Geometric Structural Categories", "02_geometric")

    # 3. Altitude map (final vs original)
    a3 = blank()
    mn, mx = int(min(oY.min(), fY.min())), int(max(oY.max(), fY.max()))
    for z in range(size):
        for x in range(size):
            a3[z, x] = (35, 85, 165) if wM[x, z] else _height_color(int(fY[x, z]), mn, mx)
    outputs["03_altitude"] = finish(a3, f"{prefix} | 03 Altitude Map ({mn}..{mx})", "03_altitude")

    # 4. Terraforming cut-and-fill map
    a4 = blank((58, 66, 62))
    diff = fY - oY
    for z in range(size):
        for x in range(size):
            dval = int(diff[x, z])
            if dval > 0:
                a4[z, x] = (min(255, 130 + dval * 25), 95, 50)   # Fill = orange/red
            elif dval < 0:
                a4[z, x] = (65, 145, min(255, 150 + abs(dval) * 25))  # Cut = cyan/blue
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            cv, fv = b.get("cutVol", 0), b.get("fillVol", 0)
            if fv > cv and fv > 0:
                a4[z0:z1+1, x0:x1+1] = (235, 125, 45)
            elif cv > 0:
                a4[z0:z1+1, x0:x1+1] = (65, 185, 230)
    outputs["04_terraforming"] = finish(a4, f"{prefix} | 04 Terraforming (Blue=Cut, Orange=Fill)", "04_terraforming")

    # 5. Foundation map
    a5 = blank((32, 36, 42))
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            ef = int(b.get("exposedFoundation", 0))
            if ef <= 2:
                col = (70, 195, 95)
            elif ef == 3:
                col = (240, 200, 60)
            elif ef <= 5:
                col = (245, 125, 45)
            else:
                col = (230, 45, 55)
            a5[z0:z1+1, x0:x1+1] = col
    outputs["05_foundations"] = finish(a5, f"{prefix} | 05 Exposed Foundations (G<=2, Y=3, O<=5, R>5)", "05_foundations")

    # 6. Connectivity map
    a6 = blank((30, 32, 38))
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            a6[z0:z1+1, x0:x1+1] = (65, 190, 95) if b.get("reachable", True) else (235, 50, 55)
    for r in routes:
        for pt in r:
            loc = to_local(int(pt[0]), int(pt[1]))
            if loc:
                a6[loc[1], loc[0]] = (245, 225, 85)
    outputs["06_connectivity"] = finish(a6, f"{prefix} | 06 Connectivity (Green=OK, Red=Unreachable, Yellow=Path)", "06_connectivity")

    # 7. Vegetation map
    a7 = blank((45, 54, 45))
    for k, col in [("preservedTrees", (60, 180, 75)), ("plantedTrees", (70, 225, 175)), ("removedTrees", (150, 150, 150)), ("damagedTrees", (245, 65, 65))]:
        for pt in sim_data.get(k, []):
            loc = to_local(int(pt[0]), int(pt[1]))
            if loc:
                a7[max(0, loc[1]-1):min(size, loc[1]+2), max(0, loc[0]-1):min(size, loc[0]+2)] = col
    outputs["07_vegetation"] = finish(a7, f"{prefix} | 07 Vegetation (G=Preserved, Cyan=Planted, R=Damaged)", "07_vegetation")

    # 8. Hydrology map
    a8 = blank((78, 92, 72))
    for z in range(size):
        for x in range(size):
            if wM[x, z]:
                d = int(wD[x, z])
                a8[z, x] = (20, 65, 155) if d >= 4 else ((45, 110, 200) if d >= 2 else (95, 165, 225))
    for b in buildings:
        if b.get("waterConflict"):
            x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
            z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
            if x0 <= x1 and z0 <= z1:
                a8[z0:z1+1, x0:x1+1] = (240, 60, 60)
    outputs["08_hydrology"] = finish(a8, f"{prefix} | 08 Hydrology & Navigable Water", "08_hydrology")

    # 9. Zoning map
    a9 = blank((34, 38, 44))
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            a9[z0:z1+1, x0:x1+1] = CATEGORY_COLORS.get(b.get("category", "OTHER"), (180, 180, 180))
    outputs["09_zoning"] = finish(a9, f"{prefix} | 09 Functional Zoning", "09_zoning")

    # 10. Conflict map
    a10 = blank((32, 34, 38))
    for b in buildings:
        x0, x1 = max(0, b["minX"] - (cx - rad)), min(size - 1, b["maxX"] - (cx - rad))
        z0, z1 = max(0, b["minZ"] - (cz - rad)), min(size - 1, b["maxZ"] - (cz - rad))
        if x0 <= x1 and z0 <= z1:
            has_conf = bool(b.get("conflict") or b.get("waterConflict") or b.get("exposedFoundation", 0) > 3 or not b.get("reachable", True))
            a10[z0:z1+1, x0:x1+1] = (235, 55, 55) if has_conf else (60, 160, 90)
    for wp in wall_pts:
        loc = to_local(int(wp[0]), int(wp[1]))
        if loc:
            a10[loc[1], loc[0]] = (240, 195, 65)
    outputs["10_conflicts"] = finish(a10, f"{prefix} | 10 Spatial & Structural Conflicts", "10_conflicts")

    # 11. Vertical cross-section (Z = cz slice across X)
    ch = 160
    cw = size * scale
    sec = Image.new("RGB", (cw, ch), (18, 22, 28))
    sdraw = ImageDraw.Draw(sec)
    mid_z = size // 2
    y_min = int(oY[:, mid_z].min())
    y_max = int(max(int(oY[:, mid_z].max()), int(fY[:, mid_z].max())))
    span_y = max(1, y_max - y_min + 12)
    px_per_y = min(4.0, (ch - 28) / float(span_y))
    base_y = y_min - 4
    for x in range(size):
        oy_val = int(oY[x, mid_z])
        fy_val = int(fY[x, mid_z])
        px = x * scale
        oy_px = max(10, min(ch - 2, int(ch - 10 - max(0.0, (oy_val - base_y) * px_per_y))))
        fy_px = max(10, min(ch - 2, int(ch - 10 - max(0.0, (fy_val - base_y) * px_per_y))))
        sdraw.rectangle((px, fy_px, px + scale - 1, ch - 1), fill=(95, 125, 78))
        if fy_val != oy_val:
            sdraw.line((px, oy_px, px + scale - 1, oy_px), fill=(240, 180, 60), width=1)
    for b in buildings:
        if b["minZ"] <= cz <= b["maxZ"]:
            bx0 = max(0, (b["minX"] - (cx - rad)) * scale)
            bx1 = min(cw - 1, (b["maxX"] - (cx - rad)) * scale)
            if bx1 <= bx0:
                bx1 = min(cw - 1, bx0 + 2)
            ty = max(12, min(ch - 2, int(ch - 10 - max(0.0, (int(b.get("targetY", 64)) - base_y) * px_per_y))))
            by0 = max(10, ty - 24)
            by1 = max(by0 + 2, ty)
            sdraw.rectangle((bx0, by0, bx1, by1), outline=(245, 225, 110), width=2)
    sdraw.text((8, 6), f"{prefix} | 11 Vertical Terrain/Foundation Cut (Z={cz})", fill=(240, 240, 245))
    p11 = out_dir / f"{prefix}_11_cross_section.png"
    sec.save(p11)
    outputs["11_cross_section"] = p11.relative_to(ROOT).as_posix()
    return outputs
