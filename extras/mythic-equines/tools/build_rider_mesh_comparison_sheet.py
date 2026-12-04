#!/usr/bin/env python3
"""Build the reviewed Forge baseline versus current 4.5 V2 rider-clearance sheet."""
from __future__ import annotations

import json
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
REPORTS = ROOT / "reports/rigging"
OUTPUT = ROOT / "renders/contact_sheets/24_rider_mesh_clearance_pose_refinement.png"
POSE_ORDER = ["folded", "glide", "half_open", "upstroke", "downstroke", "fully_open",
              "upstroke_sweep_a", "upstroke_sweep_b"]
VIEWS = ["rear", "left"]
CELL = (480, 320)
GAP, HEADER = 12, 42


def captures(path: Path) -> dict[tuple[str, str], Path]:
    report = json.loads(path.read_text(encoding="utf-8"))
    return {(row["pose"], row["angle"]): Path(row["screenshot"]) for row in report["captures"]}


def main() -> None:
    baseline = captures(REPORTS / "RIDER_MESH_CLEARANCE_BASELINE.json")
    current = captures(REPORTS / "RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json")
    columns = 4
    rows = len(POSE_ORDER)
    canvas = Image.new("RGB", (GAP + columns * (CELL[0] + GAP), HEADER + GAP + rows * (CELL[1] + 34 + GAP)),
                       (28, 31, 36))
    draw = ImageDraw.Draw(canvas)
    draw.text((GAP, 12), "+4.5 local candidate V2 | live Forge rider OBB | baseline vs refined pose", fill="white",
              font=ImageFont.load_default())
    for row_index, pose in enumerate(POSE_ORDER):
        for view_index, view in enumerate(VIEWS):
            for candidate_index, (data, label) in enumerate(((baseline, "Baseline"), (current, "+4.5 refined V2"))):
                column = view_index * 2 + candidate_index
                x = GAP + column * (CELL[0] + GAP)
                y = HEADER + GAP + row_index * (CELL[1] + 34 + GAP)
                image_path = data[(pose, view)]
                with Image.open(image_path) as image:
                    image = image.convert("RGB")
                    image.thumbnail(CELL, Image.Resampling.LANCZOS)
                    canvas.paste(image, (x + (CELL[0] - image.width) // 2, y + (CELL[1] - image.height) // 2))
                draw.text((x, y + CELL[1] + 5), f"{label} | {pose} | {view}", fill=(230, 232, 236),
                          font=ImageFont.load_default())
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    canvas.save(OUTPUT)
    print(OUTPUT)


if __name__ == "__main__":
    main()
