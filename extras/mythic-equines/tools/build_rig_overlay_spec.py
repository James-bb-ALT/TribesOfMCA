"""Create diagnostic Blender scenes with actual current-model bone pivots."""
import json
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
SOURCE = Path(__import__("sys").argv[1]).resolve()
pose_map = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
views = [
    "front", "rear", "left", "right", "top", "bottom",
    "isometric_front_left", "isometric_front_right",
    "isometric_rear_left", "isometric_rear_right",
    "isometric_elevated", "isometric_lower",
]
cases = [
    ("unicorn_small", "SmallHorseGeometry.java", "bind"),
    ("pegasus_medium", "MediumHorseGeometry.java", "fully_open"),
    ("pegasus_medium", "MediumHorseGeometry.java", "folded"),
]
scenes = []
for model, java_name, pose_name in cases:
    bones, cubes = bm.parse_icy_geometry(SOURCE / bm.JAVA_DIR / java_name)
    if model == "unicorn_small":
        bm.add_horn(bones, model)
    else:
        bm.add_wings(bones, structural_scale=0.25)
        bm.shift_inner_feathers_outward(bones, 4.5)
    cubes = bm.all_cubes(bones)
    pose = pose_map.get(pose_name, {})
    moved = bm.transform_cubes(bones, cubes, pose)
    marker_cubes = [
        bm.Cube("__pivot_" + name, name, bone.pivot.copy(), [0, 0, 0], bone.pivot.copy())
        for name, bone in bones.items()
    ]
    markers = bm.transform_cubes(bones, marker_cubes, pose)
    pivot_points = {
        cube.bone: [sum(vertex[i] for vertex in verts) / 8 for i in range(3)]
        for cube, verts in markers
    }
    lines = []
    for name, bone in bones.items():
        if bone.parent is None:
            lines.append({"name": name, "from": pivot_points[name], "to": pivot_points[name]})
        else:
            lines.append({"name": name, "from": pivot_points[bone.parent], "to": pivot_points[name]})
    scenes.append({
        "model": model,
        "pose": pose_name,
        "views": views,
        "bone_lines": lines,
        "cubes": [
            {
                "vertices": [[round(v, 5) for v in vertex] for vertex in vertices],
                "faces": [list(face) for face in bm.FACE_INDEXES],
                "material": "original" if cube.source == "original" else "mythic",
            }
            for cube, vertices in moved
        ],
    })
(ROOT / "validation/rig_overlay_render_spec.json").write_text(
    json.dumps({"save_blend_scenes": False, "scenes": scenes}, separators=(",", ":")),
    encoding="utf-8",
)
print(json.dumps({"scenes": len(scenes), "bones": [len(s["bone_lines"]) for s in scenes]}))
