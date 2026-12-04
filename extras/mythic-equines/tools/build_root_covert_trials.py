#!/usr/bin/env python3
"""Build matched, non-promoted Pegasus root-covert placement trials."""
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
TRIALS = [("current", 0.0), ("inboard_025", 0.25), ("inboard_050", 0.5)]


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def create_geometry(offset: float):
    bones, _ = bm.parse_icy_geometry(SOURCE)
    bm.add_wings(bones, structural_scale=0.25)
    cubes = bm.all_cubes(bones)
    bm.pack_addon_uv(cubes)
    if offset:
        for side, sign in (("l", -1), ("r", 1)):
            for index in (1, 2, 3):
                bone = bones[f"wing_{side}_covert_{index:02d}"]
                delta = [sign * offset, -offset / 2, -offset / 2]
                bone.pivot = [bone.pivot[i] + delta[i] for i in range(3)]
                for cube in bone.cubes:
                    cube.origin = [cube.origin[i] + delta[i] for i in range(3)]
                    cube.pivot = [cube.pivot[i] + delta[i] for i in range(3)]
    return bones, cubes


def transformed_rows(bones, cubes, pose):
    return [{
        "vertices": [[round(float(value), 5) for value in vertex] for vertex in vertices],
        "faces": bm.FACE_INDEXES,
        "material": "original" if cube.source == "original" else "mythic",
    } for cube, vertices in bm.transform_cubes(bones, cubes, pose)]


def main() -> None:
    production = json.loads(PRODUCTION.read_text(encoding="utf-8"))
    production_hash = sha(PRODUCTION)
    baseline_bones, baseline_cubes = create_geometry(0.0)
    if bm.geo_document("pegasus_medium", baseline_bones, baseline_cubes) != production:
        raise SystemExit("Builder output no longer matches the current Pegasus geometry")
    poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    scenes, variant_rows = [], []
    for label, offset in TRIALS:
        bones, cubes = create_geometry(offset)
        candidate_hash = None
        candidate_path = None
        if offset:
            candidate_path = ROOT / f"validation/pegasus_root_covert_{label}.geo.json"
            candidate_path.write_text(json.dumps(bm.geo_document(f"pegasus_root_covert_{label}", bones, cubes), indent=2) + "\n", encoding="utf-8")
            candidate_hash = sha(candidate_path)
        variant_rows.append({"name": label, "inboard_offset_units": offset,
                             "downward_offset_units": offset / 2, "forward_offset_units": offset / 2,
                             "candidate_geo": candidate_path.relative_to(ROOT).as_posix() if candidate_path else None,
                             "candidate_geo_sha256": candidate_hash})
        for pose_name in POSES:
            for view in VIEWS:
                scenes.append({"model": f"pegasus_root_covert_{label}", "pose": pose_name,
                               "views": [view], "cubes": transformed_rows(bones, cubes, poses[pose_name])})
    spec_path = ROOT / "validation/root_covert_trial_render_spec.json"
    spec_path.write_text(json.dumps({"scenes": scenes, "save_blend_scenes": False}, separators=(",", ":")), encoding="utf-8")
    report = {"production_geo_sha256": production_hash, "source_java_sha256": sha(SOURCE),
              "production_geometry_modified": False, "poses": POSES, "views": VIEWS,
              "render_count": len(scenes), "render_spec": spec_path.relative_to(ROOT).as_posix(),
              "variants": variant_rows}
    out = ROOT / "validation/ROOT_COVERT_TRIAL_BUILD.json"
    out.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps(report, indent=2))


if __name__ == "__main__":
    main()
