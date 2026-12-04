#!/usr/bin/env python3
"""Build isolated, close-framed Blender views of each Pegasus wing and pose."""
from __future__ import annotations
import argparse, json
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--output", type=Path, default=ROOT/"validation"/"wing_closeup_render_spec.json")
    args = parser.parse_args()
    src = args.icy_source
    bones, _ = bm.parse_icy_geometry(src/bm.JAVA_DIR/"MediumHorseGeometry.java")
    bm.add_wings(bones, structural_scale=0.25)
    bm.shift_inner_feathers_outward(bones, 4.5)
    cubes = bm.all_cubes(bones)
    pose_map = json.loads((ROOT/"validation"/"test_poses.json").read_text(encoding="utf-8"))
    POSES = {name: pose_map[name] for name in
             ("fully_open", "folded", "half_open", "upstroke", "downstroke", "glide")}
    scenes = []
    for pose_name, pose in POSES.items():
        transformed = bm.transform_cubes(bones, cubes, pose)
        for side in ("l", "r"):
            rows = []
            for cube, vertices in transformed:
                if not cube.bone.startswith(f"wing_{side}_"):
                    continue
                rows.append({
                    "vertices": [[round(float(v), 5) for v in point] for point in vertices],
                    "faces": bm.FACE_INDEXES,
                    "material": "mythic",
                })
            scenes.append({
                "model": f"pegasus_wing_{side}", "pose": pose_name,
                "views": ["front", "side", "top", "bottom", "isometric_front_left", "isometric_front_right"],
                "cubes": rows,
            })
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps({"scenes": scenes, "save_blend_scenes": False}, indent=2), encoding="utf-8")
    print(json.dumps({"scenes": len(scenes), "poses": list(POSES), "views_per_scene": 6,
                      "render_count": len(scenes)*6, "output": str(args.output)}))

if __name__ == "__main__":
    main()
