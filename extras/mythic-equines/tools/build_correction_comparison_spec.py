"""Create a fair same-camera render pair for the wing shoulder correction."""
import hashlib
import json
import sys
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
SOURCE = Path(sys.argv[1]).resolve()
source_path = SOURCE / bm.JAVA_DIR / "MediumHorseGeometry.java"
bones, _ = bm.parse_icy_geometry(source_path)
bm.add_wings(bones)
cubes = bm.all_cubes(bones)
pose = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))["fully_open"]

variants = []
for label in ("before", "after"):
    variant = []
    for cube in cubes:
        if label == "before" and cube.name.endswith("_upper_arm"):
            # Restore the prior 2.5-unit start / 7-unit length while preserving
            # the current 9.5-unit endpoint on both mirrored wings.
            if cube.name.startswith("wing_l_"):
                cube.origin[0] -= 0.875
            cube.size[0] += 0.875
    transformed = bm.transform_cubes(bones, cubes, pose)
    rows = [{"vertices": [[round(v, 5) for v in vertex] for vertex in vertices],
             "faces": [list(face) for face in bm.FACE_INDEXES],
             "material": "original" if cube.source == "original" else "mythic"}
            for cube, vertices in transformed]
    canonical = json.dumps(rows, sort_keys=True, separators=(",", ":")).encode()
    variants.append((label, rows, hashlib.sha256(canonical).hexdigest()))
    if label == "before":
        # Undo the temporary mutation before producing the final geometry row.
        for cube in cubes:
            if cube.name.endswith("_upper_arm"):
                if cube.name.startswith("wing_l_"):
                    cube.origin[0] += 0.875
                cube.size[0] -= 0.875

views = ["isometric_front_left", "left", "front"]
scenes = [{"model": f"pegasus_shoulder_{label}", "pose": "same_camera_open_pose",
           "views": views, "cubes": rows} for label, rows, _ in variants]
spec = {"save_blend_scenes": False, "scenes": scenes}
(ROOT / "validation/shoulder_correction_render_spec.json").write_text(json.dumps(spec), encoding="utf-8")
manifest = []
for label, _, geometry_hash in variants:
    for view in views:
        relative = f"renders/comparisons/shoulder_correction/pegasus_shoulder_{label}/same_camera_open_pose/{view}.png"
        manifest.append({"model": "pegasus_medium", "comparison": label,
            "pose": "fully_open (all pose rotations zero)", "camera": view,
            "resolution_px": "1920x1080", "method": "Blender 4.5.4 Workbench; same source body, same view, only upper-arm start/length differs",
            "source_sha256": hashlib.sha256(source_path.read_bytes()).hexdigest(),
            "comparison_geometry_sha256": geometry_hash,
            "path_relative": relative, "path_absolute": str((ROOT/relative).resolve())})
(ROOT / "reports/visual/SHOULDER_CORRECTION_COMPARISON.json").write_text(json.dumps(manifest, indent=2), encoding="utf-8")
print(json.dumps({"scenes": len(scenes), "views_each": len(views), "variants": [x[0] for x in variants]}))
