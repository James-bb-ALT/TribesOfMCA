#!/usr/bin/env python3
"""Compose matched baseline/trial horn views for visual review."""
import argparse
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
BASE = ROOT / "renders/diagnostics/horn_ridge_baseline/unicorn_horn_integrated_head/bind"
parser = argparse.ArgumentParser()
parser.add_argument("--candidate", choices=("2x", "helix6"), default="2x")
parser.add_argument("--output", type=Path)
args = parser.parse_args()
TRIAL = ROOT / f"renders/diagnostics/{'horn_ridge_2x' if args.candidate == '2x' else 'horn_helix_6seg'}/unicorn_horn_integrated_head/bind"
OUTPUT = args.output or ROOT / f"renders/diagnostics/horn_ridge_{args.candidate}_comparison.png"
if not OUTPUT.is_absolute():
    OUTPUT = ROOT / OUTPUT
VIEWS = ("side", "top", "isometric_front_left")
CELL_W, CELL_H, LABEL_H = 960, 540, 34
canvas = Image.new("RGB", (CELL_W * 2, (CELL_H + LABEL_H) * len(VIEWS)), (36, 38, 40))
draw = ImageDraw.Draw(canvas)
for row, view in enumerate(VIEWS):
    trial_name = "Ridge height x2 trial" if args.candidate == "2x" else "Six-segment helical ridge trial"
    for col, (name, folder) in enumerate((("Current", BASE), (trial_name, TRIAL))):
        path = folder / f"{view}.png"
        with Image.open(path) as source:
            image = source.convert("RGB").resize((CELL_W, CELL_H), Image.Resampling.LANCZOS)
        x, y = col * CELL_W, row * (CELL_H + LABEL_H)
        canvas.paste(image, (x, y))
        draw.text((x + 10, y + CELL_H + 6), f"{name} | {view}", fill=(230, 230, 230))
OUTPUT.parent.mkdir(parents=True, exist_ok=True)
canvas.save(OUTPUT)
print(f"Wrote {OUTPUT} ({canvas.width}x{canvas.height})")
