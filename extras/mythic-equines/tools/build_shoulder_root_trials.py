#!/usr/bin/env python3
"""Build matched, non-promoted Pegasus scapula-root width comparisons."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/MediumHorseGeometry.java"
PRODUCTION = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
VIEWS = ["front", "left", "top", "isometric_front_left"]
POSES = ["fully_open", "half_open", "downstroke"]


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def create_geometry(cap_width: float | None):
    bones, _ = bm.parse_icy_geometry(SOURCE)
    bm.add_wings(bones, structural_scale=0.25)
    cubes = bm.all_cubes(bones)
    bm.pack_addon_uv(cubes)
    if cap_width is not None:
        delta = 4.25 - cap_width
        for side in ("l", "r"):
            cap = next(cube for cube in cubes if cube.name == f"wing_{side}_scapula_cap")
            arm = next(cube for cube in cubes if cube.name == f"wing_{side}_upper_arm")
            cap.size[0] = cap_width
            if side == "r":
                # Keep the body-facing edge fixed while mirroring the shortened cap.
                cap.origin[0] += delta
            arm.size[0] += delta
            if side == "l":
                arm.origin[0] -= delta
    return bones, cubes


def transformed_rows(bones, cubes, pose):
    rows = []
    for cube, vertices in bm.transform_cubes(bones, cubes, pose):
        rows.append({
            "vertices": [[round(float(value), 5) for value in vertex] for vertex in vertices],
            "faces": bm.FACE_INDEXES,
            "material": "original" if cube.source == "original" else "mythic",
        })
    return rows


def main() -> None:
    production = json.loads(PRODUCTION.read_text(encoding="utf-8"))
    source_hash = sha(PRODUCTION)
    base_bones, base_cubes = create_geometry(None)
    rebuilt = bm.geo_document("pegasus_medium", base_bones, base_cubes)
    if rebuilt != production:
        raise SystemExit("Builder output no longer matches the current Pegasus production geometry; stopping trial generation")

    poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    specifications = [("current", None), ("cap_3_75", 3.75), ("cap_3_50", 3.5)]
    scenes = []
    report = {"production_geometry_modified": False, "production_geo_sha256": source_hash,
              "source_java_sha256": sha(SOURCE), "variants": []}
    for label, width in specifications:
        bones, cubes = create_geometry(width)
        candidate_hash = None
        if width is not None:
            candidate_doc = bm.geo_document(f"pegasus_medium_{label}", bones, cubes)
            candidate_path = ROOT / f"validation/pegasus_medium_{label}.geo.json"
            candidate_path.write_text(json.dumps(candidate_doc, indent=2) + "\n", encoding="utf-8")
            candidate_hash = sha(candidate_path)
        report["variants"].append({"name": label, "scapula_cap_width": width or 4.25,
                                    "upper_arm_length": 6.125 + (4.25 - (width or 4.25)),
                                    "candidate_geo": f"validation/pegasus_medium_{label}.geo.json" if candidate_hash else None,
                                    "candidate_geo_sha256": candidate_hash})
        for pose_name in POSES:
            for view in VIEWS:
                scenes.append({"model": f"pegasus_root_{label}", "pose": pose_name,
                               "views": [view], "cubes": transformed_rows(bones, cubes, poses[pose_name])})

    spec_path = ROOT / "validation/shoulder_root_trial_render_spec.json"
    spec_path.write_text(json.dumps({"scenes": scenes, "save_blend_scenes": False}, separators=(",", ":")), encoding="utf-8")
    report["render_spec"] = "validation/shoulder_root_trial_render_spec.json"
    report["render_count"] = len(scenes)
    (ROOT / "validation/SHOULDER_ROOT_TRIAL_BUILD.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"scenes": len(scenes), "poses": POSES, "views_per_variant_pose": len(VIEWS),
                      "production_geo_sha256": source_hash,
                      "variants": [{"name": row["name"], "cap_width": row["scapula_cap_width"],
                                    "geo_sha256": row["candidate_geo_sha256"]} for row in report["variants"]]}, indent=2))


if __name__ == "__main__":
    main()
