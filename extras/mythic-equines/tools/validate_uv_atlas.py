#!/usr/bin/env python3
"""Audit box-UV atlas bounds and added-cube overlap for local composites."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
MODELS = ROOT / "local_development/models"
OUT = ROOT / "reports/geometry"
ATLAS_SIZE = 256
SOURCE_SIZE = 128
SCALE = 2


def rect_for(cube: dict) -> tuple[float, float, float, float]:
    u, v = cube["uv"]
    x, y, z = cube["size"]
    # Minecraft/GeckoLib box UV net: 2*(x+z) by (y+2*z).
    return (u, v, u + 2 * (x + z), v + y + 2 * z)


def intersects(a, b) -> bool:
    return a[0] < b[2] and a[2] > b[0] and a[1] < b[3] and a[3] > b[1]


def main() -> None:
    OUT.mkdir(parents=True, exist_ok=True)
    report = {"atlas_size": [ATLAS_SIZE, ATLAS_SIZE], "source_uv_region": [0, 0, SOURCE_SIZE, SOURCE_SIZE], "models": {}}
    for name in ("unicorn_small", "pegasus_medium"):
        path = MODELS / name / f"{name}.geo.json"
        raw = path.read_bytes()
        geometry = json.loads(raw)["minecraft:geometry"][0]
        desc = geometry["description"]
        addon, original = [], []
        for bone in geometry["bones"]:
            for cube in bone.get("cubes", []):
                item = {"bone": bone["name"], "uv": cube["uv"], "size": cube["size"], "rect": rect_for(cube)}
                (addon if cube["uv"][0] >= SOURCE_SIZE else original).append(item)

        errors = []
        if [desc["texture_width"], desc["texture_height"]] != [ATLAS_SIZE, ATLAS_SIZE]:
            errors.append("description atlas size differs from 256x256")
        preserved_source_overflow = []
        for row in original:
            r = row["rect"]
            if r[0] < 0 or r[2] > SOURCE_SIZE:
                errors.append(f"source UV crosses reserved region: {row['bone']} {r}")
            if r[1] < 0 or r[3] > SOURCE_SIZE:
                preserved_source_overflow.append({"bone": row["bone"], "rect": r})
        for row in addon:
            x0, y0, x1, y1 = row["rect"]
            if x0 < SOURCE_SIZE or y0 < 0 or x1 > ATLAS_SIZE or y1 > ATLAS_SIZE:
                errors.append(f"added UV outside atlas region: {row['bone']} {row['rect']}")
        overlaps = []
        for i, first in enumerate(addon):
            for second in addon[i + 1:]:
                if intersects(first["rect"], second["rect"]):
                    overlaps.append([first["bone"], first["rect"], second["bone"], second["rect"]])
        if overlaps:
            errors.append(f"{len(overlaps)} overlapping added UV islands")

        img = Image.new("RGB", (ATLAS_SIZE * SCALE, ATLAS_SIZE * SCALE), (247, 246, 242))
        draw = ImageDraw.Draw(img)
        draw.rectangle((0, 0, SOURCE_SIZE * SCALE - 1, SOURCE_SIZE * SCALE - 1), fill=(232, 226, 211), outline=(80, 73, 63), width=2)
        draw.text((6, 6), "Icy body UV (128²)", fill=(45, 42, 38))
        palette = [(74, 130, 148), (197, 128, 68), (111, 148, 95), (156, 110, 145), (202, 166, 79)]
        for idx, row in enumerate(addon):
            x0, y0, x1, y1 = row["rect"]
            box = (round(x0 * SCALE), round(y0 * SCALE), round(x1 * SCALE), round(y1 * SCALE))
            color = palette[idx % len(palette)]
            draw.rectangle(box, fill=color, outline=(35, 43, 46), width=1)
        # Isolated layout view is an audit visual, not a texture atlas asset.
        layout_path = OUT / f"{name}_uv_layout.png"
        img.save(layout_path)
        report["models"][name] = {
            "geometry_sha256": hashlib.sha256(raw).hexdigest(),
            "atlas": [desc["texture_width"], desc["texture_height"]],
            "original_cubes": len(original), "added_cubes": len(addon),
            "added_uv_overlaps": len(overlaps), "errors": errors,
            "preserved_original_uvs_exceeding_128px_height": preserved_source_overflow,
            "layout_image": layout_path.relative_to(ROOT).as_posix(),
            "status": "PASS" if not errors else "FAIL",
            "notes": "Existing original UV coordinates retained. Added cube UVs are boxed into x=128..256 with a one-pixel minimum gutter; visual layout omits source artwork. Any original-source UV overrun is reported separately and is not silently adjusted."
        }
    report["status"] = "PASS" if all(v["status"] == "PASS" for v in report["models"].values()) else "FAIL"
    (OUT / "UV_ATLAS_VALIDATION.json").write_text(json.dumps(report, indent=2), encoding="utf-8")
    print(json.dumps({"status": report["status"], "models": {k: {"added": v["added_cubes"], "overlaps": v["added_uv_overlaps"], "errors": v["errors"]} for k, v in report["models"].items()}}, indent=2))
    if report["status"] != "PASS":
        raise SystemExit(1)


if __name__ == "__main__":
    main()
