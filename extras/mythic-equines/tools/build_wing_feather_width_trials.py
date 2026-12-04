#!/usr/bin/env python3
"""Compare controlled reductions to flight-feather width.

Trial only: roots, lengths, pivots, hierarchy and structural ribs remain fixed.
"""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]


def build_scene(src: Path, label: str, side: str, width_scale: float) -> dict:
    bones, _ = bm.parse_icy_geometry(src / bm.JAVA_DIR / "MediumHorseGeometry.java")
    bm.add_wings(bones, structural_scale=0.25)
    cubes = bm.all_cubes(bones)
    for cube in cubes:
        if not cube.bone.startswith(f"wing_{side}_"):
            continue
        if "_primary_" not in cube.bone and "_secondary_" not in cube.bone:
            continue
        old_width = cube.size[0]
        cube.size[0] *= width_scale
        cube.origin[0] += (old_width - cube.size[0]) / 2
    transformed = bm.transform_cubes(bones, cubes, {})
    rows = []
    for cube, vertices in transformed:
        if cube.bone.startswith(f"wing_{side}_"):
            rows.append({
                "vertices": [[round(float(v), 5) for v in point] for point in vertices],
                "faces": bm.FACE_INDEXES,
                "material": "feather" if "_primary_" in cube.bone or "_secondary_" in cube.bone else "structural",
            })
    return {"model": label, "pose": "fully_open", "views": [
        "top", "bottom", "isometric_front_left", "side"], "cubes": rows}


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path, default=ROOT / "validation" / "wing_feather_width_trials.json")
    args = parser.parse_args()
    variants = [("baseline", 1.0), ("flight_feathers_090", 0.9), ("flight_feathers_080", 0.8)]
    scenes = [build_scene(args.icy_source, label, "l", scale) for label, scale in variants]
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes}, indent=2), encoding="utf-8")
    print(json.dumps({"width_scales": dict(variants), "views_per_variant": 4, "render_count": len(scenes) * 4}))


if __name__ == "__main__":
    main()
