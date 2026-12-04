#!/usr/bin/env python3
"""Render a controlled test of dorsal wing-rib exposure.

The current model keeps five structural ribs at the feather plane. This trial
compares that baseline with ribs lowered 0.75 and 1.5 model units, preserving
their dimensions, pivots, hierarchy, and span. Trial output is diagnostic only.
"""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
RIBS = ("scapula_cap", "upper_arm", "elbow_cover", "forearm", "wrist_blade")


def scene(src: Path, name: str, side: str, offset: float) -> dict:
    bones, _ = bm.parse_icy_geometry(src / bm.JAVA_DIR / "MediumHorseGeometry.java")
    bm.add_wings(bones, structural_scale=0.25)
    cubes = bm.all_cubes(bones)
    for cube in cubes:
        if cube.name.startswith(f"wing_{side}_") and any(cube.name.endswith(rib) for rib in RIBS):
            cube.origin[1] -= offset
    transformed = bm.transform_cubes(bones, cubes, {})
    rows = []
    for cube, vertices in transformed:
        if cube.bone.startswith(f"wing_{side}_"):
            rows.append({
                "vertices": [[round(float(v), 5) for v in point] for point in vertices],
                "faces": bm.FACE_INDEXES,
                "material": "structural" if cube.name.startswith(f"wing_{side}_") and
                    any(cube.name.endswith(rib) for rib in RIBS) else "feather",
            })
    return {"model": name, "pose": "fully_open", "views": [
        "top", "bottom", "isometric_front_left", "side"], "cubes": rows}


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path, default=ROOT / "validation" / "wing_rib_depth_trials.json")
    args = parser.parse_args()
    trials = [("baseline", 0.0), ("ribs_lowered_075", 0.75), ("ribs_lowered_150", 1.5)]
    scenes = [scene(args.icy_source, name, "l", offset) for name, offset in trials]
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes}, indent=2), encoding="utf-8")
    print(json.dumps({"variants": dict(trials), "views_per_variant": 4, "render_count": len(scenes) * 4}))


if __name__ == "__main__":
    main()
