#!/usr/bin/env python3
"""Build a non-promoted feathered scapular mantle geometry trial."""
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
MANTLE_ROWS = [
    (-0.25, 1.75, -1.25, 3.0, 0.625, 5.0, 55),
    (0.5, 1.875, -0.5, 3.25, 0.625, 5.5, 62),
    (1.25, 1.875, 0.25, 3.25, 0.625, 5.5, 68),
    (2.0, 1.75, 1.0, 3.0, 0.625, 5.0, 74),
]


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def create_geometry(add_mantle: bool):
    bones, _ = bm.parse_icy_geometry(SOURCE)
    bm.add_wings(bones, structural_scale=0.25)
    if add_mantle:
        for side, sign in (("l", 1), ("r", -1)):
            anchor = bones[f"wing_{side}_anchor"].pivot
            shoulder = bones[f"wing_{side}_shoulder"]
            for index, (x, y, z, width, thickness, length, yaw) in enumerate(MANTLE_ROWS, 1):
                pivot = [anchor[0] + sign * x, anchor[1] + y, anchor[2] + z]
                name = f"wing_{side}_scapular_mantle_{index:02d}"
                bone = bm.add_bone(bones, name, shoulder.name, pivot, [4, sign * yaw, 0])
                bone.cubes.extend(bm.feather_segments(name, name, pivot, width, thickness, length,
                                                       cover=True, yrot=sign * yaw, xrot=4))
    cubes = bm.all_cubes(bones)
    bm.pack_addon_uv(cubes)
    return bones, cubes


def transform(bones, cubes, pose):
    return [{"vertices": [[round(float(v), 5) for v in point] for point in vertices],
             "faces": bm.FACE_INDEXES,
             "material": "original" if cube.source == "original" else "mythic"}
            for cube, vertices in bm.transform_cubes(bones, cubes, pose)]


def main() -> None:
    production = json.loads(PRODUCTION.read_text(encoding="utf-8"))
    production_hash = sha(PRODUCTION)
    base_bones, base_cubes = create_geometry(False)
    if bm.geo_document("pegasus_medium", base_bones, base_cubes) != production:
        raise SystemExit("Builder output no longer matches current production Pegasus geometry")
    poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    scenes, variants = [], []
    for label, add_mantle in (("current", False), ("scapular_mantle", True)):
        bones, cubes = create_geometry(add_mantle)
        candidate_hash = None
        candidate_path = None
        if add_mantle:
            candidate_path = ROOT / "validation/pegasus_scapular_mantle.geo.json"
            candidate_path.write_text(json.dumps(bm.geo_document("pegasus_medium_scapular_mantle", bones, cubes), indent=2) + "\n", encoding="utf-8")
            candidate_hash = sha(candidate_path)
        variants.append({"name": label, "scapular_mantle_bones": 8 if add_mantle else 0,
                         "scapular_mantle_cubes": 16 if add_mantle else 0,
                         "candidate_geo": candidate_path.relative_to(ROOT).as_posix() if candidate_path else None,
                         "candidate_geo_sha256": candidate_hash})
        for pose_name in POSES:
            for view in VIEWS:
                scenes.append({"model": f"pegasus_scapular_{label}", "pose": pose_name,
                               "views": [view], "cubes": transform(bones, cubes, poses[pose_name])})
    spec_path = ROOT / "validation/scapular_mantle_trial_render_spec.json"
    spec_path.write_text(json.dumps({"scenes": scenes, "save_blend_scenes": False}, separators=(",", ":")), encoding="utf-8")
    report = {"production_geo_sha256": production_hash, "source_java_sha256": sha(SOURCE),
              "production_geometry_modified": False, "poses": POSES, "views": VIEWS,
              "render_count": len(scenes), "render_spec": spec_path.relative_to(ROOT).as_posix(),
              "mantle_parameters": MANTLE_ROWS, "variants": variants}
    (ROOT / "validation/SCAPULAR_MANTLE_TRIAL_BUILD.json").write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps(report, indent=2))


if __name__ == "__main__":
    main()
