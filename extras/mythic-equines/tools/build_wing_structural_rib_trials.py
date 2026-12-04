#!/usr/bin/env python3
"""Compare narrow structural ribs with the current wings on the Icy horse body."""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
PARTS = ("scapula_cap", "upper_arm", "elbow_cover", "forearm", "wrist_blade")
VIEWS = ["top", "side", "isometric_front_left"]


def build(src: Path, scale: float):
    bones, _ = bm.parse_icy_geometry(src / bm.JAVA_DIR / "MediumHorseGeometry.java")
    bm.add_wings(bones)
    cubes = bm.all_cubes(bones)
    if scale < 1:
        for cube in cubes:
            if not any(cube.name.endswith("_" + part) for part in PARTS):
                continue
            for axis in (1, 2):
                old_size = cube.size[axis]
                cube.size[axis] = round(old_size * scale * 16) / 16
                cube.origin[axis] += (old_size - cube.size[axis]) / 2
    return bones, cubes


def make_scene(label: str, pose_name: str, pose: dict, bones, cubes):
    transformed = bm.transform_cubes(bones, cubes, pose)
    rows = [{"vertices": [[round(float(v), 5) for v in p] for p in vertices],
             "faces": bm.FACE_INDEXES,
             "material": "original" if cube.source == "original" else "mythic"}
            for cube, vertices in transformed
            if cube.source == "original" or cube.bone.startswith("wing_")]
    return {"model": label, "pose": pose_name, "views": VIEWS, "cubes": rows}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path,
                        default=ROOT / "validation" / "wing_structural_rib_trials.json")
    parser.add_argument("--poses", type=Path, default=ROOT / "validation" / "test_poses.json")
    args = parser.parse_args()
    pose_rows = json.loads(args.poses.read_text(encoding="utf-8"))
    pose_rows = {"fully_open": {}, **pose_rows}
    scenes = []
    for label, scale in (("current_full_horse", 1), ("ribs_025_full_horse", .25)):
        bones, cubes = build(args.icy_source, scale)
        for pose_name, pose in pose_rows.items():
            scenes.append(make_scene(label, pose_name, pose, bones, cubes))
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes},
                                      separators=(",", ":")), encoding="utf-8")
    print(json.dumps({"scales": [1, .25], "poses": list(pose_rows), "scenes": len(scenes),
                      "renders": len(scenes) * len(VIEWS), "body_context": True,
                      "changed": "diagnostic meshes only"}))


if __name__ == "__main__":
    main()
