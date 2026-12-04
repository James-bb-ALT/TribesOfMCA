#!/usr/bin/env python3
"""Build matched, non-promoted downward-drape rotation trials for root coverts."""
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
TRIALS = [("current", None), ("drape_x32", 32.0), ("drape_x40", 40.0)]


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def create_geometry(x_rotation: float | None):
    bones, _ = bm.parse_icy_geometry(SOURCE)
    bm.add_wings(bones, structural_scale=0.25)
    cubes = bm.all_cubes(bones)
    bm.pack_addon_uv(cubes)
    if x_rotation is not None:
        for side in ("l", "r"):
            for index in (1, 2, 3):
                bones[f"wing_{side}_covert_{index:02d}"].rotation[0] = x_rotation
    return bones, cubes


def transform(bones, cubes, pose):
    return [{"vertices": [[round(float(v), 5) for v in point] for point in vertices],
             "faces": bm.FACE_INDEXES,
             "material": "original" if cube.source == "original" else "mythic"}
            for cube, vertices in bm.transform_cubes(bones, cubes, pose)]


def main() -> None:
    production = json.loads(PRODUCTION.read_text(encoding="utf-8"))
    production_hash = sha(PRODUCTION)
    base_bones, base_cubes = create_geometry(None)
    if bm.geo_document("pegasus_medium", base_bones, base_cubes) != production:
        raise SystemExit("Builder output no longer matches current production Pegasus geometry")
    poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    scenes, variants = [], []
    for label, x_rotation in TRIALS:
        bones, cubes = create_geometry(x_rotation)
        candidate_path = None
        candidate_hash = None
        if x_rotation is not None:
            candidate_path = ROOT / f"validation/pegasus_root_covert_{label}.geo.json"
            candidate_path.write_text(json.dumps(bm.geo_document(f"pegasus_root_covert_{label}", bones, cubes), indent=2) + "\n", encoding="utf-8")
            candidate_hash = sha(candidate_path)
        variants.append({"name": label, "covert_bone_x_rotation_degrees": x_rotation if x_rotation is not None else 8,
                         "candidate_geo": candidate_path.relative_to(ROOT).as_posix() if candidate_path else None,
                         "candidate_geo_sha256": candidate_hash})
        for pose_name in POSES:
            for view in VIEWS:
                scenes.append({"model": f"pegasus_root_drape_{label}", "pose": pose_name,
                               "views": [view], "cubes": transform(bones, cubes, poses[pose_name])})
    spec_path = ROOT / "validation/root_covert_drape_trial_render_spec.json"
    spec_path.write_text(json.dumps({"scenes": scenes, "save_blend_scenes": False}, separators=(",", ":")), encoding="utf-8")
    report = {"production_geo_sha256": production_hash, "source_java_sha256": sha(SOURCE),
              "production_geometry_modified": False, "poses": POSES, "views": VIEWS,
              "render_count": len(scenes), "render_spec": spec_path.relative_to(ROOT).as_posix(), "variants": variants}
    (ROOT / "validation/ROOT_COVERT_DRAPE_TRIAL_BUILD.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps(report, indent=2))


if __name__ == "__main__":
    main()
