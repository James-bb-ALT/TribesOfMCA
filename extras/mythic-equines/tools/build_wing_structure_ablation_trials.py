#!/usr/bin/env python3
"""Render diagnostic wing meshes with structural cubes removed one at a time."""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
PARTS = ("scapula_cap", "upper_arm", "elbow_cover", "forearm", "wrist_blade")
TRIALS = (
    ("current", frozenset()),
    ("no_scapula_cap", frozenset({"scapula_cap"})),
    ("no_upper_arm", frozenset({"upper_arm"})),
    ("no_elbow_cover", frozenset({"elbow_cover"})),
    ("no_forearm", frozenset({"forearm"})),
    ("no_wrist_blade", frozenset({"wrist_blade"})),
    ("feathers_only", frozenset(PARTS)),
)


def build(src: Path, omitted: frozenset[str]):
    bones, _ = bm.parse_icy_geometry(src / bm.JAVA_DIR / "MediumHorseGeometry.java")
    bm.add_wings(bones)
    cubes = [c for c in bm.all_cubes(bones)
             if not any(c.name.endswith("_" + part) for part in omitted)]
    return bones, cubes


def scene(label: str, side: str, bones, cubes):
    transformed = bm.transform_cubes(bones, cubes, {})
    rows = [{"vertices": [[round(float(v), 5) for v in p] for p in vertices],
             "faces": bm.FACE_INDEXES, "material": "mythic"}
            for cube, vertices in transformed if cube.bone.startswith(f"wing_{side}_")]
    return {"model": f"{label}_wing_{side}", "pose": "fully_open",
            "views": ["top", "side", "isometric_front_left"], "cubes": rows}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path,
                        default=ROOT / "validation" / "wing_structure_ablation_trials.json")
    args = parser.parse_args()
    scenes = []
    for label, omitted in TRIALS:
        bones, cubes = build(args.icy_source, omitted)
        scenes.extend(scene(label, side, bones, cubes) for side in ("l", "r"))
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes},
                                      separators=(",", ":")), encoding="utf-8")
    print(json.dumps({"variants": [label for label, _ in TRIALS],
                      "scenes": len(scenes), "renders": len(scenes) * 3,
                      "omitted_structures": list(PARTS),
                      "changed": "diagnostic meshes only"}))


if __name__ == "__main__":
    main()
