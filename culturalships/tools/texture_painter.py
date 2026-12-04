"""Procedural pixel-art texture and 16x16 icon generator for Cultural Ships."""

from PIL import Image, ImageDraw
import math
import random
from typing import Dict, Tuple

from ship_specs import VesselSpec

# 9 vanilla Boat.Type wood variants with natural, readable Minecraft-matching ramps (dark, mid, light, highlight)
WOOD_RAMPS: Dict[str, Tuple[Tuple[int, int, int], Tuple[int, int, int], Tuple[int, int, int], Tuple[int, int, int]]] = {
    "oak":      ((102, 74, 42),  (148, 113, 70), (178, 141, 90), (200, 166, 112)),
    "spruce":   ((72, 46, 26),   (108, 72, 42),  (132, 92, 54),  (156, 112, 68)),
    "birch":    ((166, 152, 108),(206, 194, 146),(225, 214, 170),(238, 229, 192)),
    "jungle":   ((122, 82, 54),  (164, 118, 82), (188, 142, 102),(208, 165, 126)),
    "acacia":   ((132, 66, 36),  (178, 96, 54),  (204, 120, 74), (222, 146, 98)),
    "dark_oak": ((44, 28, 16),   (68, 44, 24),   (86, 56, 32),   (108, 72, 44)),
    "mangrove": ((88, 36, 32),   (128, 54, 48),  (156, 72, 64),  (180, 96, 86)),
    "cherry":   ((186, 126, 122),(222, 170, 164),(238, 194, 188),(248, 218, 214)),
    "bamboo":   ((156, 140, 62), (198, 180, 88), (220, 204, 112),(236, 222, 142)),
    "warped":   ((22, 92, 96),   (40, 126, 132), (56, 152, 154), (82, 176, 174)),
    "crimson":  ((92, 34, 58),   (126, 48, 82),  (154, 66, 102), (180, 90, 124)),
}

# Cultural trim accent triplets: (shadow, primary, highlight)
CULTURAL_ACCENTS: Dict[str, Tuple[Tuple[int, int, int], Tuple[int, int, int], Tuple[int, int, int]]] = {
    "plain":   ((58, 46, 36),  (92, 74, 58),   (132, 110, 88)),
    "guarani": ((104, 34, 24), (156, 52, 34),  (214, 146, 58)),   # Urucum terracotta + charred rim
    "quill":   ((110, 88, 66), (226, 220, 204),(172, 56, 48)),   # Birch bark + red quill stitching
    "hausa":   ((42, 64, 108), (194, 122, 48), (234, 186, 88)),  # Indigo + Hausa ochre/brass
    "maya":    ((34, 108, 86), (52, 162, 126), (218, 172, 56)),  # Jade + Maya gold fretwork
    "serpent": ((78, 84, 92),  (148, 50, 38),  (212, 164, 62)),  # Forged iron + vermilion & gold
    "pirate":  ((40, 38, 44),  (152, 38, 38),  (212, 168, 68)),  # Caulked pitch + crimson + brass
}

# Swatch layout on 128x128 sheet:
# (0,  0, 64, 36) -> Outer hull planks / bark strakes (UV u=0, v=0)
# (64, 0, 64, 36) -> Deck & thwarts & ribs (UV u=64, v=0)
# (0, 36, 48, 28) -> Gunwale / keel / dark charred hollow / stempost trim (UV u=0, v=36)
# (48,36, 48, 28) -> Oars / rudder / masts / spars (UV u=48, v=36)
# (96,36, 32, 28) -> Rigging cords & iron bands (UV u=96, v=36)
# (0, 64, 64, 32) -> Woven palm thatch / awning canopy / cloth (UV u=0, v=64)
# (64,64, 64, 32) -> Cargo crates / barrels / ceramic jars / woven baskets (UV u=64, v=64)
# (0, 96, 64, 32) -> Cultural carvings / shields / gold/jade/urucum borders (UV u=0, v=96)
# (64,96, 64, 32) -> Extra hull shading / clinker dark strakes (UV u=64, v=96)


def _clamp(c: int) -> int:
    return max(0, min(255, c))


def _jitter(rgb: Tuple[int, int, int], rng: random.Random, amp: int = 8) -> Tuple[int, int, int, int]:
    d = rng.randint(-amp, amp)
    return (_clamp(rgb[0] + d), _clamp(rgb[1] + d), _clamp(rgb[2] + d), 255)


def generate_hull_texture(spec: VesselSpec, wood: str, out_path: str) -> None:
    rng = random.Random(hash((spec.ship_id, wood)) & 0xFFFFFFFF)
    dark, mid, light, hi = WOOD_RAMPS[wood]
    acc_s, acc_m, acc_h = CULTURAL_ACCENTS.get(spec.ornament_style, CULTURAL_ACCENTS["plain"])

    img = Image.new("RGBA", (128, 128), (0, 0, 0, 0))
    px = img.load()

    # 1. Outer Hull (0..64, 0..36)
    for y in range(0, 36):
        for x in range(0, 64):
            if spec.hull_family == "bark_canoe":
                # Birch-bark exterior: pale cream/tan sheets with subtle horizontal lenticels and rare organic bark joins
                bark_base = (224, 212, 184) if wood != "dark_oak" else (186, 170, 142)
                bark_hi = (236, 226, 202)
                bark_mid = (206, 192, 162)
                # Subtle wavy sheet seam only once around x == 31 + gentle stagger (no repeating vertical fence stripes!)
                seam_x = 31 + ((y // 5) % 2)
                if x == seam_x and (y % 4 != 0):
                    c = (132, 104, 72)
                elif x == seam_x and (y % 4 == 0):
                    c = (96, 72, 48)
                elif (y % 5 == 2) and ((x * 3 + y * 7) % 13 < 3):
                    # Authentic horizontal birch lenticel dash
                    c = (146, 128, 98)
                elif y % 9 == 0:
                    c = bark_mid
                elif rng.random() < 0.06:
                    c = (168, 150, 120)
                else:
                    c = bark_hi if rng.random() < 0.34 else bark_base
                px[x, y] = _jitter(c, rng, 5)
            elif spec.hull_family == "dugout":
                # Carved monoxylous trunk: organic flowing curved heartwood grain & subtle adze gouges
                wave = (x + int(math.sin(y * 0.45) * 3)) // 5
                streak = (wave + y) % 6
                c = mid if streak in (1, 2, 4) else (light if streak == 3 else dark)
                if y % 7 == 0 and (x + y) % 4 < 2:
                    c = dark
                px[x, y] = _jitter(c, rng, 6)
            else:
                # Planked / clinker / pirogue strakes with crisp overlapping lap shadow
                plank_row = y % 4
                c = dark if plank_row == 0 else (light if plank_row == 1 else mid)
                if (x + (y // 4) * 9) % 19 == 0 and plank_row != 0:
                    c = dark  # butt joint staggered across courses
                if spec.hull_family == "clinker" and plank_row == 3:
                    c = (max(12, dark[0] - 12), max(10, dark[1] - 10), max(8, dark[2] - 8))
                px[x, y] = _jitter(c, rng, 5)

    # 2. Deck & Thwarts (64..128, 0..36)
    for y in range(0, 36):
        for x in range(64, 128):
            row = y % 3
            c = mid if row == 0 else (light if row == 1 else hi)
            if (x - 64 + (y // 3) * 5) % 12 == 0:
                c = mid
            px[x, y] = _jitter(c, rng, 6)

    # 3. Gunwale / Charred Interior / Dark Trim (0..48, 36..64)
    for y in range(36, 64):
        for x in range(0, 48):
            if spec.hull_family == "dugout":
                c = (max(24, dark[0] - 24), max(18, dark[1] - 20), max(12, dark[2] - 14))
            else:
                c = dark if (y % 3 == 0) else (max(20, dark[0] - 12), max(16, dark[1] - 10), max(10, dark[2] - 8))
            if spec.hull_family == "bark_canoe" and x % 4 == 0 and y % 4 == 0:
                c = acc_m  # stitched root binding highlight
            px[x, y] = _jitter(c, rng, 5)

    # 4. Oars / Masts / Spars (48..96, 36..64)
    for y in range(36, 64):
        for x in range(48, 96):
            c = light if ((x + y) % 5 != 0) else mid
            if y >= 56:  # dipped paddle blade accent
                c = acc_m if (x % 3 == 0) else dark
            px[x, y] = _jitter(c, rng, 6)

    # 5. Rigging Cords, Iron Fittings & Hinged Gunports (96..128, 36..64)
    for y in range(36, 64):
        for x in range(96, 128):
            lx, ly = x - 96, y - 36
            if ly < 14:
                c = (156, 134, 96) if (x + y) % 2 == 0 else (126, 106, 74)
            elif spec.hull_family == "ocean_ship" and lx >= 14:
                # Crisp recessed dark gunport inside timber frame
                if lx in (14, 31) or ly in (14, 27):
                    c = dark
                elif lx in (15, 30) or ly in (15, 26):
                    c = acc_h  # brass/trim port bezel
                else:
                    c = (24, 22, 24)
            else:
                c = (68, 74, 82) if (x + y) % 3 != 0 else (98, 104, 114)
            px[x, y] = _jitter(c, rng, 4)

    # 6. Woven Canopy / Organic Palm Thatch / Linen Awning (0..64, 64..96)
    for y in range(64, 96):
        for x in range(0, 64):
            ly = y - 64
            if spec.canopy_style == "maya_thatch":
                # Fibrous weathered dried palm thatch shingles: organic overlapping straw tufts & deep shingle shadow
                tier = ly // 5
                off_x = (x + tier * 3)
                sub_y = ly % 5
                tuft = (off_x * 7 + ly * 3) % 11
                if sub_y == 4 and (off_x % 3 != 0):
                    c = (84, 66, 36)  # deep shingle undercut shadow
                elif sub_y == 0:
                    c = (132, 108, 56) if off_x % 2 == 0 else (158, 132, 72)
                elif tuft in (0, 5):
                    c = (178, 152, 86)  # sun-bleached palm frond rib
                elif tuft in (2, 7):
                    c = (118, 98, 52)  # olive-tan dried fiber
                else:
                    c = (150, 124, 66)
                px[x, y] = _jitter(c, rng, 8)
            else:
                # Hausa woven cotton awning: warm undyed ecru linen + indigo geometric stripes + woven weft
                stripe = x % 14 in (2, 3) or x % 14 == 9
                weft = (x + y) % 2 == 0
                if stripe:
                    c = acc_m if (x % 14 == 3 or (y % 4 == 0)) else acc_s
                else:
                    c = (224, 212, 184) if weft else (204, 190, 158)
                px[x, y] = _jitter(c, rng, 5)

    # 7. Cargo Crates, Ceramic Jars & Woven Baskets (64..128, 64..96)
    for y in range(64, 96):
        for x in range(64, 128):
            lx, ly = x - 64, y - 64
            if lx < 32:
                # Crate / barrel wood with iron bands
                c = (84, 88, 96) if ly in (4, 5, 22, 23) else (164, 118, 66 if ly % 4 != 0 else 44)
                if lx in (0, 15, 16, 31) or ly in (0, 15, 16, 31):
                    c = (112, 78, 42)
            else:
                # Ceramic jars / woven baskets & sacks
                c = (176, 96, 56) if ly < 16 else (196, 168, 110)
                if ly % 5 == 0:
                    c = acc_h if ly < 16 else (154, 128, 82)
            px[x, y] = _jitter(c, rng, 6)

    # 8. Cultural Trim / Shield / Carved Inlay (0..64, 96..128)
    for y in range(96, 128):
        for x in range(0, 64):
            lx, ly = x % 8, (y - 96) % 8
            if spec.ornament_style in ("maya", "hausa"):
                # Refined wood base with subtle inlaid fretwork rather than loud toy blocks
                border = lx in (0, 7) or ly in (0, 7)
                inlay = ((lx in (2, 5) and 2 <= ly <= 5) or (ly in (2, 5) and 2 <= lx <= 5))
                if border:
                    c = dark
                elif lx in (3, 4) and ly in (3, 4):
                    c = acc_h
                elif inlay:
                    c = acc_m
                else:
                    c = mid
            elif lx in (0, 7) or ly in (0, 7):
                c = acc_s
            elif lx in (3, 4) and ly in (3, 4):
                c = acc_h
            elif (lx == ly) or (lx + ly == 7):
                c = acc_m
            else:
                c = mid if spec.ornament_style in ("plain", "pirate", "guarani") else acc_s
            px[x, y] = _jitter(c, rng, 4)

    # 9. Extra Dark Outer Strake (64..128, 96..128)
    for y in range(96, 128):
        for x in range(64, 128):
            c = dark if (y % 4 == 0) else mid
            px[x, y] = _jitter(c, rng, 6)

    img.save(out_path, "PNG")


def generate_item_icon(spec: VesselSpec, wood: str, out_path: str) -> None:
    """Create crisp 16x16 side-profile item icon matching the vessel's silhouette and wood palette."""
    dark, mid, light, hi = WOOD_RAMPS[wood]
    acc_s, acc_m, acc_h = CULTURAL_ACCENTS.get(spec.ornament_style, CULTURAL_ACCENTS["plain"])
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    draw = ImageDraw.Draw(img)

    # Hull body width proportional to vessel size
    x0 = 3 if spec.length_blocks < 4.5 else (2 if spec.length_blocks < 8.5 else 1)
    x1 = 15 - x0
    hull_y = 11 if not spec.has_sails and not spec.has_canopy else 12

    if spec.hull_family == "bark_canoe":
        draw.line([(x0 + 1, hull_y + 1), (x1 - 1, hull_y + 1)], fill=(224, 214, 188, 255))
        draw.line([(x0, hull_y), (x1, hull_y)], fill=(236, 228, 206, 255))
        draw.point((x0, hull_y - 1), fill=acc_m + (255,))
        draw.point((x1, hull_y - 1), fill=acc_m + (255,))
        draw.line([(x0 + 2, hull_y - 1), (x1 - 2, hull_y - 1)], fill=dark + (255,))
    else:
        draw.rectangle([x0 + 1, hull_y, x1 - 1, hull_y + 2], fill=mid + (255,))
        draw.line([(x0 + 2, hull_y + 2), (x1 - 2, hull_y + 2)], fill=dark + (255,))
        draw.line([(x0, hull_y), (x1, hull_y)], fill=light + (255,))
        # Prow/stern sheer tip
        draw.point((x0, hull_y - 1), fill=hi + (255,))
        draw.point((x1, hull_y - 1), fill=hi + (255,))
        if spec.ornament_style in ("maya", "serpent", "pirate"):
            draw.point((x0, hull_y - 2), fill=acc_h + (255,))

    if spec.has_canopy:
        cx0 = x0 + 3
        cx1 = x1 - 3
        top_fill = (196, 156, 68, 255) if spec.canopy_style == "maya_thatch" else (228, 216, 186, 255)
        draw.rectangle([cx0, hull_y - 3, cx1, hull_y - 2], fill=top_fill)
        draw.point((cx0, hull_y - 1), fill=dark + (255,))
        draw.point((cx1, hull_y - 1), fill=dark + (255,))
    elif spec.has_sails:
        count = len(spec.masts)
        mast_xs = [8] if count == 1 else ([5, 10] if count == 2 else [4, 8, 12])
        for idx, mx in enumerate(mast_xs):
            top_y = 2 if (count == 1 or idx == 1) else 3
            draw.line([(mx, top_y), (mx, hull_y - 1)], fill=dark + (255,))
            if spec.hull_family == "clinker":
                # Striped Viking square sail
                for sy in range(top_y + 1, hull_y - 2):
                    for sx in range(mx - 2, mx + 3):
                        col = (182, 46, 42, 255) if (sx % 2 == 0) else (238, 236, 232, 255)
                        draw.point((sx, sy), fill=col)
            else:
                draw.rectangle([mx - 1, top_y + 1, mx + 2, hull_y - 3], fill=(238, 236, 232, 255))
        if spec.bowsprit_px > 0 and x0 >= 1:
            draw.line([(0, hull_y - 2), (x0 + 1, hull_y - 1)], fill=dark + (255,))
    else:
        # Paddle icon accent
        draw.line([(6, hull_y - 1), (8, hull_y + 3)], fill=hi + (255,))

    img.save(out_path, "PNG")
