#!/usr/bin/env python3
"""Render a controlled pose comparison from the current local GeckoLib geo file.

Usage: python tools/render_pose_experiment.py [geo.json] [output-spec.json]
The output is diagnostic only and never changes the model or source pose files.
"""
from __future__ import annotations
import json
import sys
from pathlib import Path

import build_models as bm
import finalize_reports as fr

ROOT = Path(__file__).resolve().parents[1]
GEO = Path(sys.argv[1]).resolve() if len(sys.argv) > 1 else ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
OUT = Path(sys.argv[2]).resolve() if len(sys.argv) > 2 else ROOT / "validation/pose_experiment_render_spec.json"
doc = json.loads(GEO.read_text(encoding="utf-8"))["minecraft:geometry"][0]
rows = doc["bones"]
bones: dict[str, bm.Bone] = {}
cube_rows: list[bm.Cube] = []
for row in rows:
    b = bm.Bone(row["name"], row.get("parent"), list(row.get("pivot", [0, 0, 0])), list(row.get("rotation", [0, 0, 0])))
    bones[b.name] = b
for row in rows:
    if row.get("parent"):
        bones[row["parent"]].children.append(row["name"])
    for i, cube in enumerate(row.get("cubes", [])):
        c = bm.Cube(f"{row['name']}_{i}", row["name"], list(cube["origin"]), list(cube["size"]),
                    list(cube.get("pivot", row.get("pivot", [0, 0, 0]))), list(cube.get("rotation", [0, 0, 0])),
                    float(cube.get("inflate", 0)), list(cube.get("uv", [0, 0])),
                    "mythic" if row["name"].startswith("wing_") else "original")
        cube_rows.append(c)

poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
previous = {
    "wing_l_shoulder": [-5, 72, -45], "wing_l_elbow": [0, 18, -20.25], "wing_l_wrist": [5, -6, 15.75],
    "wing_r_shoulder": [-5, -72, 45], "wing_r_elbow": [0, -18, 20.25], "wing_r_wrist": [5, 6, -15.75],
}
baseline = poses["folded"]
candidate = {
    "wing_l_shoulder": [-5, 0, -45], "wing_l_elbow": [0, 0, -25], "wing_l_wrist": [5, 0, -20],
    "wing_r_shoulder": [-5, 0, 45], "wing_r_elbow": [0, 0, 25], "wing_r_wrist": [5, 0, 20],
}
scenes = []
collision_rows = {}
views = ["front", "rear", "left", "right", "isometric_front_left", "isometric_rear_left", "top"]
for label, pose in (("folded_previous_forward_sweep", previous),
                    ("folded_side_drape_current", baseline), ("folded_side_drape_tighter", candidate)):
    moved = bm.transform_cubes(bones, cube_rows, pose)
    boxes = []
    for cube, vertices in moved:
        lo = [min(v[i] for v in vertices) for i in range(3)]
        hi = [max(v[i] for v in vertices) for i in range(3)]
        boxes.append((cube, vertices, lo, hi))
    counts = {"wing_vs_original": 0, "cross_wing": 0, "same_wing_review": 0, "wing_internal": 0}
    examples = {key: [] for key in counts}
    for i, (a, av, alo, ahi) in enumerate(boxes):
        for b, bv, blo, bhi in boxes[i+1:]:
            if a.source == b.source == "original":
                continue
            if not all(ahi[k] >= blo[k]-1e-7 and bhi[k] >= alo[k]-1e-7 for k in range(3)):
                continue
            if not fr.sat_intersect(av, bv):
                continue
            awing, bwing = a.bone.startswith("wing_"), b.bone.startswith("wing_")
            if awing and bwing:
                al, bl = a.bone.startswith("wing_l_"), b.bone.startswith("wing_l_")
                kind = "wing_internal" if a.bone == b.bone and a.name.split("_seg_")[0] == b.name.split("_seg_")[0] else ("same_wing_review" if al == bl else "cross_wing")
            elif awing or bwing:
                kind = "wing_vs_original"
            else:
                continue
            counts[kind] += 1
            if len(examples[kind]) < 12:
                examples[kind].append([a.name, b.name])
    collision_rows[label] = {"counts": counts, "example_pairs": examples}
    scenes.append({"model": label, "pose": label, "views": views, "cubes": [
        {"vertices": [[round(v, 5) for v in vertex] for vertex in vertices],
         "faces": [list(face) for face in bm.FACE_INDEXES], "material": "original"}
        for _, vertices in moved]})
OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes}, separators=(",", ":")), encoding="utf-8")
report = {"geometry": str(GEO), "sha256": __import__("hashlib").sha256(GEO.read_bytes()).hexdigest(),
          "scenes": [scene["model"] for scene in scenes], "views_each": len(views),
          "poses": {"folded_previous_forward_sweep": previous, "folded_side_drape_current": baseline,
                    "folded_side_drape_tighter": candidate},
          "collision_audit": collision_rows, "spec": str(OUT),
          "note": "Static diagnostic comparison; SAT detects cuboid contact candidates, not visual severity."}
(ROOT / "reports/rigging/FOLDED_POSE_EXPERIMENT.json").write_text(json.dumps(report, indent=2), encoding="utf-8")
print(json.dumps(report))
