#!/usr/bin/env python3
"""Assemble the isolated wing close-ups into one labeled review sheet."""
from pathlib import Path
import hashlib, json
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT/"renders"/"diagnostics"/"wing_closeups"
OUTPUT = SOURCE/"wing_closeup_review.png"
POSES = ("fully_open", "half_open", "folded", "upstroke", "downstroke")
VIEWS = (("top", "Top"), ("isometric_front_left", "Oblique"))
ALL_VIEWS = ("front", "side", "top", "bottom", "isometric_front_left", "isometric_front_right")
CELL_W, CELL_H, HEADER_H = 480, 292, 30
sheet = Image.new("RGB", (CELL_W*4, (CELL_H+HEADER_H)*5), (38,42,45))
draw = ImageDraw.Draw(sheet)
try:
    font = ImageFont.truetype("arial.ttf", 17)
except OSError:
    font = ImageFont.load_default()

for row, pose in enumerate(POSES):
    for side_i, side in enumerate(("l", "r")):
        for view_i, (view, label) in enumerate(VIEWS):
            col = side_i*2 + view_i
            x, y = col*CELL_W, row*(CELL_H+HEADER_H)
            path = SOURCE/f"pegasus_wing_{side}"/pose/f"{view}.png"
            with Image.open(path) as image:
                image = image.convert("RGB")
                image.thumbnail((CELL_W, CELL_H), Image.Resampling.LANCZOS)
                sheet.paste(image, (x+(CELL_W-image.width)//2, y+HEADER_H+(CELL_H-image.height)//2))
            draw.text((x+8, y+6), f"{pose} | wing {side.upper()} | {label}", fill=(238,238,232), font=font)

OUTPUT.parent.mkdir(parents=True, exist_ok=True)
sheet.save(OUTPUT)
geo_path = ROOT/"local_development"/"models"/"pegasus_medium"/"pegasus_medium.geo.json"
geo_hash = hashlib.sha256(geo_path.read_bytes()).hexdigest()
rows = []
for side in ("l", "r"):
    for pose in POSES:
        for view in ALL_VIEWS:
            path = SOURCE/f"pegasus_wing_{side}"/pose/f"{view}.png"
            with Image.open(path) as image:
                width, height = image.size
            rows.append({
                "model": "pegasus_medium", "wing": "left" if side == "l" else "right",
                "pose": pose, "camera": view, "resolution_px": f"{width}x{height}",
                "method": "Blender 4.5.4 Workbench isolated generated wing mesh",
                "geometry_sha256": geo_hash,
                "path_absolute": str(path.resolve()),
                "path_relative": path.relative_to(ROOT).as_posix(),
            })
(ROOT/"reports"/"visual"/"WING_CLOSEUP_RENDER_MANIFEST.json").write_text(
    json.dumps(rows, indent=2), encoding="utf-8")
print(f"{OUTPUT} ({sheet.width}x{sheet.height})")
