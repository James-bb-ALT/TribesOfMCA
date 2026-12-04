#!/usr/bin/env python3
"""Compare production wing geometry with a feather-supported compact-joint trial."""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
STRUCTURAL = ("scapula_cap", "upper_arm", "elbow_cover", "forearm", "wrist_blade")
VIEWS = ["top", "side", "isometric_front_left"]


def get_cubes(src: Path, compact: bool):
    bones, _ = bm.parse_icy_geometry(src / bm.JAVA_DIR / "MediumHorseGeometry.java")
    bm.add_wings(bones)
    cubes = bm.all_cubes(bones)
    if compact:
        cubes = [c for c in cubes if not any(c.name.endswith("_" + p) for p in STRUCTURAL)]
        for side, sign in (("l", 1), ("r", -1)):
            anchor_name = f"wing_{side}_anchor"
            shoulder = bones[f"wing_{side}_shoulder"]
            elbow = bones[f"wing_{side}_elbow"]
            wrist = bones[f"wing_{side}_wrist"]
            anchor_x, dorsal_y, anchor_z = bones[anchor_name].pivot
            caps = (
                ("shoulder_joint_cap", shoulder, anchor_x + sign * 0.5, dorsal_y, anchor_z, (1.5, 1.5, 1.75)),
                ("elbow_joint_cap", elbow, elbow.pivot[0], elbow.pivot[1], elbow.pivot[2], (1.5, 1.5, 1.75)),
                ("wrist_joint_cap", wrist, wrist.pivot[0], wrist.pivot[1], wrist.pivot[2], (1.5, 1.25, 1.5)),
            )
            for name, bone, cx, cy, cz, size in caps:
                origin = [cx - size[0] / 2, cy - size[1] / 2, cz - size[2] / 2]
                cube = bm.add_cube(bones, f"wing_{side}_{name}", bone.name,
                                   origin, size, bone.pivot, source="diagnostic_trial")
                cubes.append(cube)
    return bones, cubes


def scene(label: str, bones, cubes):
    transformed = bm.transform_cubes(bones, cubes, {})
    rows = [{"vertices": [[round(float(v), 5) for v in p] for p in vertices],
             "faces": bm.FACE_INDEXES,
             "material": "original" if cube.source == "original" else "mythic"}
            for cube, vertices in transformed
            if cube.source == "original" or cube.bone.startswith("wing_")]
    return {"model": label, "pose": "fully_open", "views": VIEWS, "cubes": rows}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path,
                        default=ROOT / "validation" / "wing_streamlined_joint_trial.json")
    args = parser.parse_args()
    scenes = []
    for label, compact in (("current_full_horse", False), ("compact_joints_full_horse", True)):
        bones, cubes = get_cubes(args.icy_source, compact)
        scenes.append(scene(label, bones, cubes))
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes},
                                      separators=(",", ":")), encoding="utf-8")
    print(json.dumps({"scenes": len(scenes), "renders": len(scenes) * len(VIEWS),
                      "body_context": True, "compact_joints": 3,
                      "changed": "diagnostic meshes only"}))


if __name__ == "__main__":
    main()
