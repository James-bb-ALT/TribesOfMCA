#!/usr/bin/env python3
"""
Compose crisp technical and comparative PNG boards for all 26 Cultural Ships vessels
using real Minecraft screenshots, editable .bbmodel silhouettes, 16x16 item icons,
and catalog telemetry parsed from CulturalShipCatalog.java + ship_specs.py.
"""

from __future__ import annotations

import json
import math
import re
from pathlib import Path
from typing import Any, Dict, List, Tuple

from PIL import Image, ImageDraw, ImageFont

from ship_specs import get_vessel_specs

TOOLS_DIR = Path(__file__).resolve().parent
MODULE_DIR = TOOLS_DIR.parent
DOCS_DIR = MODULE_DIR / "docs"
BOARDS_DIR = DOCS_DIR / "boards"
MODELS_BB_DIR = MODULE_DIR / "models_bbmodel"
ICONS_DIR = MODULE_DIR / "src" / "main" / "resources" / "assets" / "culturalships" / "textures" / "item" / "ship"
SHOTS_DIR = MODULE_DIR / "run" / "screenshots"
CATALOG_JAVA = MODULE_DIR / "src" / "main" / "java" / "dev" / "arandu" / "culturalships" / "registry" / "CulturalShipCatalog.java"

BG = (18, 22, 29)
CARD_BG = (28, 34, 44)
BORDER = (72, 86, 108)
TEXT_MAIN = (238, 242, 248)
TEXT_MUTED = (165, 178, 198)
ACCENTS = {
    "guarani": (212, 148, 72),
    "haudenosaunee": (162, 118, 214),
    "hausa": (92, 194, 134),
    "maya": (48, 186, 176),
    "nordic": (108, 164, 232),
    "pirate": (224, 98, 92),
}

CIV_TITLES = {
    "guarani": ("GUARANI — Igaras Monoxilas Fluviais", "Dugout hulls carved from tropical trunks • Pure oar propulsion"),
    "haudenosaunee": ("HAUDENOSAUNEE — Canoas de Casca Costurada", "Lightweight upturned birch-bark hulls • Fast agile paddling"),
    "hausa": ("HAUCA — Pirogas e Barcos Mercantes Fluviais", "Wide stable flat-bottom skiffs & canopied ceramic barges"),
    "maya": ("MAIA — Canoas Escalonadas e Mercantes", "Broad-beam cedar hulls with jaguar-crest stems & thatch flagship"),
    "nordic": ("NORDICA — Cascos Trincados, Knarr & Longships", "Clinker strakes, dragon stems, red square sails (+ Small Ships Drakkar)"),
    "pirate": ("PIRATA — Frota Caribenha e Oceanica", "Sloops, Schooners, Brigantines & 3-mast Frigate (+ Small Ships Brigg & Galleon)"),
}

REUSED_META = {
    "nordic_drakkar": {
        "display_name": "Drakkar (Small Ships)",
        "length": 14.5, "width": 4.2, "seats": 16, "cargo": 108,
        "health": 400, "speed": 35.0, "propulsion": "OAR_AND_SAIL",
        "origin": "REUSED: smallships:drakkar", "alloc": "I:0 R:1-5 C:3-12",
    },
    "pirate_brigg": {
        "display_name": "Brigue (Small Ships)",
        "length": 12.0, "width": 4.0, "seats": 10, "cargo": 162,
        "health": 500, "speed": 32.0, "propulsion": "SAIL",
        "origin": "REUSED: smallships:brigg", "alloc": "I:0 R:1-4 C:3-15",
    },
    "pirate_galleon": {
        "display_name": "Galeao (Small Ships)",
        "length": 16.5, "width": 5.2, "seats": 20, "cargo": 216,
        "health": 700, "speed": 28.0, "propulsion": "SAIL",
        "origin": "REUSED: smallships:galleon", "alloc": "I:0 R:1-4 C:3-15",
    },
}


def load_font(size: int, bold: bool = False) -> ImageFont.FreeTypeFont | ImageFont.ImageFont:
    candidates = [
        "C:/Windows/Fonts/segoeui.ttf" if not bold else "C:/Windows/Fonts/segoeuib.ttf",
        "C:/Windows/Fonts/arial.ttf" if not bold else "C:/Windows/Fonts/arialbd.ttf",
        "C:/Windows/Fonts/consola.ttf",
    ]
    for path in candidates:
        p = Path(path)
        if p.exists():
            return ImageFont.truetype(str(p), size=size)
    return ImageFont.load_default()


def parse_catalog_java() -> Dict[str, Dict[str, Any]]:
    text = CATALOG_JAVA.read_text(encoding="utf-8")
    specs = {s.ship_id: s for s in get_vessel_specs()}
    entries: Dict[str, Dict[str, Any]] = {}

    pattern = re.compile(
        r'register\(custom\(\s*"([^"]+)",\s*Civilization\.([A-Z]+),\s*"([^"]+)",\s*"([^"]+)",\s*'
        r'HullProfileType\.([A-Z_]+),\s*PropulsionKind\.([A-Z_]+),\s*([0-9.F]+),\s*([0-9.F]+),\s*([0-9.]+),\s*([0-9.]+),\s*'
        r'(\d+),\s*([0-9.F]+),\s*([0-9.F]+),.*?new VillageAllocation\((\d+),\s*(\d+),\s*(\d+),\s*(\d+),\s*(\d+),\s*(\d+)\)\s*\)\);',
        re.DOTALL,
    )
    for m in pattern.finditer(text):
        sid = m.group(1)
        civ = m.group(2).lower()
        entries[sid] = {
            "id": sid,
            "civ": civ,
            "display_name": m.group(3),
            "role": m.group(4),
            "profile": m.group(5),
            "propulsion": m.group(6),
            "length": float(m.group(9)),
            "width": float(m.group(10)),
            "cargo": int(m.group(11)),
            "health": float(m.group(12).rstrip("F")),
            "speed": float(m.group(13).rstrip("F")),
            "seats": specs[sid].thwart_count if sid in specs and specs[sid].thwart_count > 0 else _seat_guess(m.group(0)),
            "origin": f"CUSTOM: culturalships:{sid}",
            "alloc": f"I:{m.group(14)}-{m.group(15)} R:{m.group(16)}-{m.group(17)} C:{m.group(18)}-{m.group(19)}",
            "spec": specs.get(sid),
        }

    # Parse exact seat count passed to canoeSeats / sailingCrewSeats / armedSeats
    for sid, rec in entries.items():
        idx = text.find(f'"{sid}"')
        end_idx = text.find("));", idx)
        block = text[idx:end_idx]
        sm = re.search(r'(?:canoeSeats|sailingCrewSeats|armedSeats)\((\d+)', block)
        if sm:
            rec["seats"] = int(sm.group(1))

    reused_pat = re.compile(
        r'register\(reused\(\s*"([^"]+)",\s*Civilization\.([A-Z]+),\s*"([^"]+)",\s*"([^"]+)",\s*'
        r'new ResourceLocation\("([^"]+)",\s*"([^"]+)"\)',
        re.DOTALL,
    )
    for m in reused_pat.finditer(text):
        sid = m.group(1)
        civ = m.group(2).lower()
        rm = REUSED_META[sid]
        entries[sid] = {
            "id": sid,
            "civ": civ,
            "display_name": rm["display_name"],
            "role": m.group(4),
            "propulsion": rm["propulsion"],
            "length": rm["length"],
            "width": rm["width"],
            "cargo": rm["cargo"],
            "health": rm["health"],
            "speed": rm["speed"],
            "seats": rm["seats"],
            "origin": rm["origin"],
            "alloc": rm["alloc"],
            "spec": None,
        }
    return entries


def _seat_guess(chunk: str) -> int:
    m = re.search(r'(?:canoeSeats|sailingCrewSeats|armedSeats)\((\d+)', chunk)
    return int(m.group(1)) if m else 2


def render_bbmodel_blueprint(draw: ImageDraw.ImageDraw, civ: str, sid: str, box: Tuple[int, int, int, int], accent: Tuple[int, int, int]) -> None:
    """Draw dual blueprint views (Side X-Y profile on left + Plan X-Z deck layout on right) from editable .bbmodel."""
    x0, y0, x1, y1 = box
    draw.rectangle([x0, y0, x1, y1], fill=(14, 18, 25), outline=(46, 56, 72), width=1)
    mid_x = (x0 + x1) // 2
    for gx in range(x0 + 16, x1, 24):
        draw.line([(gx, y0 + 1), (gx, y1 - 1)], fill=(23, 29, 39), width=1)
    for gy in range(y0 + 16, y1, 24):
        draw.line([(x0 + 1, gy), (x1 - 1, gy)], fill=(23, 29, 39), width=1)
    draw.line([(mid_x, y0 + 2), (mid_x, y1 - 2)], fill=(48, 60, 78), width=1)

    bb_path = MODELS_BB_DIR / civ / f"{sid}.bbmodel"
    if not bb_path.exists():
        font_s = load_font(12)
        draw.text((x0 + 10, (y0 + y1) // 2 - 8), "Native Small Ships Model (Dependency Ref)", fill=TEXT_MUTED, font=font_s)
        return

    data = json.loads(bb_path.read_text(encoding="utf-8"))
    side_rects: List[Tuple[float, float, float, float]] = []
    plan_rects: List[Tuple[float, float, float, float]] = []
    min_x, max_x = 1e9, -1e9
    min_y, max_y = 1e9, -1e9
    min_z, max_z = 1e9, -1e9
    for el in data.get("elements", []):
        fx, fy, fz = el["from"]
        tx, ty, tz = el["to"]
        lx0, lx1 = min(fx, tx), max(fx, tx)
        ly0, ly1 = min(fy, ty), max(fy, ty)
        lz0, lz1 = min(fz, tz), max(fz, tz)
        side_rects.append((lx0, ly0, lx1, ly1))
        plan_rects.append((lx0, lz0, lx1, lz1))
        min_x, max_x = min(min_x, lx0), max(max_x, lx1)
        min_y, max_y = min(min_y, ly0), max(max_y, ly1)
        min_z, max_z = min(min_z, lz0), max(max_z, lz1)

    if not side_rects:
        return
    pad = 8
    # Left half: Side profile (X vs Y)
    sx = max(16.0, max_x - min_x)
    sy = max(16.0, max_y - min_y)
    scale_side = min(((mid_x - x0) - 2 * pad) / sx, ((y1 - y0) - 2 * pad) / sy)
    ox_l = x0 + ((mid_x - x0) - sx * scale_side) * 0.5
    oy_l = y0 + ((y1 - y0) - sy * scale_side) * 0.5
    for lx0, ly0, lx1, ly1 in side_rects:
        px0 = ox_l + (lx0 - min_x) * scale_side
        px1 = ox_l + (lx1 - min_x) * scale_side
        py0 = oy_l + (max_y - ly1) * scale_side
        py1 = oy_l + (max_y - ly0) * scale_side
        draw.rectangle([px0, py0, max(px0 + 1, px1), max(py0 + 1, py1)], fill=(accent[0] // 2, accent[1] // 2, accent[2] // 2), outline=accent)

    # Right half: Top plan silhouette (X vs Z)
    sz = max(12.0, max_z - min_z)
    scale_plan = min(((x1 - mid_x) - 2 * pad) / sx, ((y1 - y0) - 2 * pad) / sz)
    ox_r = mid_x + ((x1 - mid_x) - sx * scale_plan) * 0.5
    oy_r = y0 + ((y1 - y0) - sz * scale_plan) * 0.5
    for lx0, lz0, lx1, lz1 in plan_rects:
        px0 = ox_r + (lx0 - min_x) * scale_plan
        px1 = ox_r + (lx1 - min_x) * scale_plan
        pz0 = oy_r + (lz0 - min_z) * scale_plan
        pz1 = oy_r + (lz1 - min_z) * scale_plan
        draw.rectangle([px0, pz0, max(px0 + 1, px1), max(pz0 + 1, pz1)], fill=(36, 48, 66), outline=(120, 150, 190))


def paste_screenshot(canvas: Image.Image, img_path: Path, box: Tuple[int, int, int, int], zoom_crop: float = 1.0) -> None:
    x0, y0, x1, y1 = box
    w, h = x1 - x0, y1 - y0
    if not img_path.exists():
        draw = ImageDraw.Draw(canvas)
        draw.rectangle([x0, y0, x1, y1], fill=(35, 25, 25), outline=(120, 60, 60))
        return
    src = Image.open(img_path).convert("RGB")
    if zoom_crop > 1.0:
        cw = int(src.width / zoom_crop)
        ch = int(src.height / zoom_crop)
        cx = (src.width - cw) // 2
        cy = (src.height - ch) // 2
        src = src.crop((cx, cy, cx + cw, cy + ch))
    # Preserve aspect cover-fit centered
    src_ratio = src.width / src.height
    dst_ratio = w / h
    if src_ratio > dst_ratio:
        new_w = int(src.height * dst_ratio)
        left = (src.width - new_w) // 2
        src = src.crop((left, 0, left + new_w, src.height))
    else:
        new_h = int(src.width / dst_ratio)
        top = (src.height - new_h) // 2
        src = src.crop((0, top, src.width, top + new_h))
    resized = src.resize((w, h), Image.Resampling.LANCZOS)
    canvas.paste(resized, (x0, y0))


def paste_item_icon(canvas: Image.Image, sid: str, x: int, y: int, size: int = 36) -> None:
    for prefix in ("oak", "spruce", "jungle"):
        p = ICONS_DIR / f"{prefix}_{sid}.png"
        if p.exists():
            icon = Image.open(p).convert("RGBA").resize((size, size), Image.Resampling.NEAREST)
            canvas.paste(icon, (x, y), icon)
            return


def build_civ_board(civ: str, items: List[Dict[str, Any]]) -> Path:
    accent = ACCENTS[civ]
    title, subtitle = CIV_TITLES[civ]
    cols = 2 if len(items) <= 4 else 3
    rows = math.ceil(len(items) / cols)
    card_w, card_h = 540, 395
    margin, gap, header_h = 28, 20, 96
    board_w = margin * 2 + cols * card_w + (cols - 1) * gap
    board_h = margin * 2 + header_h + rows * card_h + (rows - 1) * gap

    canvas = Image.new("RGB", (board_w, board_h), BG)
    draw = ImageDraw.Draw(canvas)
    f_title = load_font(28, bold=True)
    f_sub = load_font(15)
    f_card = load_font(19, bold=True)
    f_meta = load_font(13)
    f_small = load_font(12)

    draw.rectangle([margin, margin, board_w - margin, margin + header_h - 14], fill=CARD_BG, outline=accent, width=2)
    draw.text((margin + 18, margin + 12), title, fill=TEXT_MAIN, font=f_title)
    draw.text((margin + 18, margin + 49), f"{subtitle}  |  {len(items)} embarcações  |  Minecraft Forge 1.20.1 + Small Ships 2.0.2", fill=TEXT_MUTED, font=f_sub)

    for idx, item in enumerate(items):
        r, c = divmod(idx, cols)
        cx = margin + c * (card_w + gap)
        cy = margin + header_h + r * (card_h + gap)
        draw.rounded_rectangle([cx, cy, cx + card_w, cy + card_h], radius=8, fill=CARD_BG, outline=BORDER, width=2)

        # Card Header with Icon
        paste_item_icon(canvas, item["id"], cx + 12, cy + 10, 32)
        draw.text((cx + 52, cy + 9), f"{item['display_name']}", fill=TEXT_MAIN, font=f_card)
        draw.text((cx + 52, cy + 32), f"{item['origin']}  |  {item['propulsion']}", fill=accent, font=f_small)

        # Live Minecraft render
        shot_box = (cx + 12, cy + 54, cx + card_w - 12, cy + 258)
        paste_screenshot(canvas, SHOTS_DIR / f"solo_{item['id']}.png", shot_box, zoom_crop=1.18)
        draw.rectangle(shot_box, outline=BORDER, width=1)

        # .bbmodel Blueprint strip
        bp_box = (cx + 12, cy + 266, cx + card_w - 12, cy + 332)
        render_bbmodel_blueprint(draw, item["civ"], item["id"], bp_box, accent)

        # Specs Footer
        line1 = f"Dimensões: {item['length']:.1f} x {item['width']:.2f} blocos   |   Assentos: {item['seats']}   |   Carga: {item['cargo']} slots"
        line2 = f"HP: {int(item['health'])}   |   Vel. Máx: {item['speed']:.1f} km/h   |   Vilas: {item['alloc']}"
        draw.text((cx + 14, cy + 340), line1, fill=TEXT_MAIN, font=f_meta)
        draw.text((cx + 14, cy + 362), line2, fill=TEXT_MUTED, font=f_meta)

    out_path = BOARDS_DIR / f"board_{civ}.png"
    canvas.save(out_path)
    return out_path


def build_all_26_grid(all_items: List[Dict[str, Any]]) -> Path:
    cols = 6
    rows = math.ceil(len(all_items) / cols)
    card_w, card_h = 310, 224
    margin, gap, header_h = 24, 14, 76
    board_w = margin * 2 + cols * card_w + (cols - 1) * gap
    board_h = margin * 2 + header_h + rows * card_h + (rows - 1) * gap

    canvas = Image.new("RGB", (board_w, board_h), BG)
    draw = ImageDraw.Draw(canvas)
    f_title = load_font(26, bold=True)
    f_card = load_font(14, bold=True)
    f_meta = load_font(11)

    draw.rectangle([margin, margin, board_w - margin, margin + header_h - 12], fill=CARD_BG, outline=BORDER, width=2)
    draw.text((margin + 16, margin + 12), "CULTURAL SHIPS — Catálogo Técnico Completo (26 Embarcações / 6 Civilizações)", fill=TEXT_MAIN, font=f_title)
    draw.text((margin + 16, margin + 43), "23 Embarcações Originais (.bbmodel + HierarchicalModel + SailModel) + 3 Referências Nativas Small Ships (Drakkar, Brigue, Galeão)", fill=TEXT_MUTED, font=load_font(13))

    for idx, item in enumerate(all_items):
        r, c = divmod(idx, cols)
        cx = margin + c * (card_w + gap)
        cy = margin + header_h + r * (card_h + gap)
        accent = ACCENTS[item["civ"]]
        draw.rounded_rectangle([cx, cy, cx + card_w, cy + card_h], radius=6, fill=CARD_BG, outline=accent, width=2)
        civ_short = "HAUDE" if item["civ"] == "haudenosaunee" else item["civ"].upper()
        title_str = f"{civ_short} | {item['display_name']}"
        if len(title_str) > 31:
            title_str = title_str[:29] + ".."
        draw.text((cx + 10, cy + 7), title_str, fill=TEXT_MAIN, font=f_card)
        shot_box = (cx + 8, cy + 28, cx + card_w - 8, cy + 168)
        paste_screenshot(canvas, SHOTS_DIR / f"solo_{item['id']}.png", shot_box, zoom_crop=1.18)
        paste_item_icon(canvas, item["id"], cx + 10, cy + 174, 24)
        draw.text((cx + 40, cy + 174), f"{item['length']:.1f}x{item['width']:.1f}b | {item['seats']}p | {item['cargo']}sl", fill=TEXT_MAIN, font=f_meta)
        draw.text((cx + 40, cy + 191), f"{item['propulsion']} | {item['speed']:.0f}km/h | HP {int(item['health'])}", fill=TEXT_MUTED, font=f_meta)

    out_path = BOARDS_DIR / "board_all_26_technical.png"
    canvas.save(out_path)
    return out_path


def build_comparison_board(all_items: List[Dict[str, Any]]) -> Path:
    board_w, board_h = 1800, 1280
    canvas = Image.new("RGB", (board_w, board_h), BG)
    draw = ImageDraw.Draw(canvas)
    f_title = load_font(28, bold=True)
    f_sub = load_font(15)
    f_row = load_font(13, bold=True)
    f_small = load_font(12)

    draw.rectangle([24, 20, board_w - 24, 88], fill=CARD_BG, outline=BORDER, width=2)
    draw.text((40, 28), "CULTURAL SHIPS — Prancha Comparativa Geral (26 Embarcações em Escala Minecraft 1.20.1)", fill=TEXT_MAIN, font=f_title)
    draw.text((40, 62), "Captura real do porto de testes em Small Ships 2.0.2 + comparativo proporcional de comprimento, boca, assentos e capacidade de carga", fill=TEXT_MUTED, font=f_sub)

    # Top half: Real 26-vessel harbor screenshot + bow perspective inset
    paste_screenshot(canvas, SHOTS_DIR / "harbor_26_overview.png", (24, 102, 1180, 620), zoom_crop=1.05)
    draw.rectangle([24, 102, 1180, 620], outline=BORDER, width=2)
    paste_screenshot(canvas, SHOTS_DIR / "harbor_26_bow_perspective.png", (1196, 102, 1776, 420), zoom_crop=1.02)
    draw.rectangle([1196, 102, 1776, 420], outline=BORDER, width=2)

    # Civilization summary box on right below bow perspective
    draw.rectangle([1196, 434, 1776, 620], fill=CARD_BG, outline=BORDER, width=2)
    draw.text((1212, 446), "Resumo por Civilização (Interior / Fluvial / Costeira)", fill=TEXT_MAIN, font=load_font(16, bold=True))
    y_sum = 474
    for civ in ("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirate"):
        civ_rows = [x for x in all_items if x["civ"] == civ]
        max_len = max(x["length"] for x in civ_rows)
        min_len = min(x["length"] for x in civ_rows)
        draw.rectangle([1212, y_sum + 3, 1222, y_sum + 15], fill=ACCENTS[civ])
        draw.text((1230, y_sum), f"{civ.upper():14s}: {len(civ_rows)} barcos  ({min_len:.1f}–{max_len:.1f}b)  |  {civ_rows[0]['alloc']}", fill=TEXT_MAIN, font=f_small)
        y_sum += 22

    # Bottom half: 26-vessel proportional length bar chart (sorted in 2 columns of 13 rows)
    draw.rectangle([24, 636, board_w - 24, board_h - 20], fill=CARD_BG, outline=BORDER, width=2)
    draw.text((40, 648), "Escala Proporcional Real das 26 Embarcações (Comprimento em Blocos • Boca • Capacidade)", fill=TEXT_MAIN, font=load_font(17, bold=True))

    max_len_val = max(x["length"] for x in all_items)
    bar_max_w = 430
    for idx, item in enumerate(all_items):
        col = 0 if idx < 13 else 1
        row = idx % 13
        bx = 40 + col * 876
        by = 684 + row * 43
        accent = ACCENTS[item["civ"]]
        draw.text((bx, by + 4), f"{item['civ'][:3].upper()} | {item['display_name']}", fill=TEXT_MAIN, font=f_row)
        bar_x0 = bx + 275
        bar_w = max(14, int((item["length"] / max_len_val) * bar_max_w))
        draw.rounded_rectangle([bar_x0, by + 4, bar_x0 + bar_w, by + 24], radius=4, fill=accent)
        stats = f"{item['length']:.1f}b x {item['width']:.2f}b  |  {item['seats']}p  |  {item['cargo']}sl"
        draw.text((bar_x0 + bar_w + 10, by + 5), stats, fill=TEXT_MUTED, font=f_small)

    out_path = BOARDS_DIR / "board_26_comparison.png"
    canvas.save(out_path)
    return out_path


def main() -> None:
    BOARDS_DIR.mkdir(parents=True, exist_ok=True)
    catalog = parse_catalog_java()
    civ_order = {c: i for i, c in enumerate(("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirate"))}
    all_items = sorted(catalog.values(), key=lambda x: (civ_order.get(x["civ"], 99), x["length"]))

    generated: List[Path] = []
    for civ in ("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirate"):
        civ_items = [x for x in all_items if x["civ"] == civ]
        generated.append(build_civ_board(civ, civ_items))
    generated.append(build_all_26_grid(all_items))
    generated.append(build_comparison_board(all_items))

    for p in generated:
        print(f"Generated board: {p}")


if __name__ == "__main__":
    main()
