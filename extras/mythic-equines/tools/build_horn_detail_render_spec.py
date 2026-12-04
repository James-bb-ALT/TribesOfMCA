#!/usr/bin/env python3
"""Build tightly framed Blender views of the current integrated unicorn horn."""
from __future__ import annotations
import argparse, hashlib, json
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
parser = argparse.ArgumentParser()
parser.add_argument("--source", type=Path, default=ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json")
parser.add_argument("--output", type=Path, default=ROOT / "validation/horn_detail_render_spec.json")
args = parser.parse_args()
source = args.source if args.source.is_absolute() else ROOT / args.source
out = args.output if args.output.is_absolute() else ROOT / args.output
doc = json.loads(source.read_text(encoding="utf-8"))["minecraft:geometry"][0]
bones: dict[str, bm.Bone] = {}
cubes: list[bm.Cube] = []
for row in doc["bones"]:
    bone = bm.Bone(row["name"], row.get("parent"), list(row.get("pivot", [0, 0, 0])), list(row.get("rotation", [0, 0, 0])))
    bones[bone.name] = bone
for row in doc["bones"]:
    if row.get("parent"):
        bones[row["parent"]].children.append(row["name"])
    for i, cube in enumerate(row.get("cubes", [])):
        cubes.append(bm.Cube(f"{row['name']}_{i}", row["name"], list(cube["origin"]), list(cube["size"]),
                             list(cube.get("pivot", row.get("pivot", [0, 0, 0]))), list(cube.get("rotation", [0, 0, 0])),
                             float(cube.get("inflate", 0)), list(cube.get("uv", [0, 0])),
                             "original" if row["name"] not in ("horn_root",) and not row["name"].startswith("horn_") else "mythic"))

# Keep the actual surrounding head, ears, muzzle, mane, and neck context so
# these are integration views, while camera framing isolates the feature.
allowed_bones = {"head2", "snout2", "left_ear2", "right_ear2", "mane2", "mane3", "neck2", "neck3", "horn_root"}
allowed_bones.update(name for name in bones if name.startswith("horn_"))
transformed = bm.transform_cubes(bones, cubes, {})
scene_cubes = []
for cube, vertices in transformed:
    if cube.bone not in allowed_bones:
        continue
    scene_cubes.append({"vertices": [[round(v, 5) for v in vertex] for vertex in vertices],
                        "faces": [list(face) for face in bm.FACE_INDEXES],
                        "material": "mythic" if cube.bone == "horn_root" or cube.bone.startswith("horn_") else "original"})

out.parent.mkdir(parents=True, exist_ok=True)
out.write_text(json.dumps({"save_blend_scenes": False,
                           "source_geometry": str(source.relative_to(ROOT).as_posix()) if source.is_relative_to(ROOT) else str(source),
                           "source_geometry_sha256": hashlib.sha256(source.read_bytes()).hexdigest(),
                           "scenes": [{"model": "unicorn_horn_integrated_head", "pose": "bind",
                                       "views": ["front", "side", "right", "top", "isometric_front_left"],
                                       "cubes": scene_cubes}]}, separators=(",", ":")), encoding="utf-8")
print(json.dumps({"spec": str(out), "source_sha256": hashlib.sha256(source.read_bytes()).hexdigest(),
                  "included_cuboids": len(scene_cubes), "views": 5}))
