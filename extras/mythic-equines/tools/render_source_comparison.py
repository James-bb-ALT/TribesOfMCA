"""Build body-only comparison scenes from Icy's verified Java geometry."""
import hashlib
import json
import sys
from pathlib import Path
import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
SOURCE = Path(sys.argv[1]).resolve()
VIEWS = [
    "front", "rear", "left", "right", "top", "bottom",
    "isometric_front_left", "isometric_front_right",
    "isometric_rear_left", "isometric_rear_right",
    "isometric_elevated", "isometric_lower",
]
CASES = {
    "source_arabian": "SmallHorseGeometry.java",
    "source_andalusian": "MediumHorseGeometry.java",
}
scenes = []
manifest = []
for model, java_name in CASES.items():
    source_path = SOURCE / bm.JAVA_DIR / java_name
    bones, cubes = bm.parse_icy_geometry(source_path)
    transformed = bm.transform_cubes(bones, cubes)
    scenes.append({
        "model": model,
        "pose": "source_body",
        "views": VIEWS,
        "cubes": [
            {
                "vertices": [[round(v, 5) for v in vertex] for vertex in vertices],
                "faces": [list(face) for face in bm.FACE_INDEXES],
                "material": "original",
            }
            for _, vertices in transformed
        ],
    })
    body_hash = hashlib.sha256(source_path.read_bytes()).hexdigest()
    for view in VIEWS:
        path = ROOT / "renders/comparisons/source_horses" / model / "source_body" / f"{view}.png"
        manifest.append({
            "model": model,
            "source_java": java_name,
            "source_sha256": body_hash,
            "pose": "source_body",
            "camera": view,
            "resolution_px": "1920x1080",
            "path_absolute": str(path.resolve()),
            "path_relative": path.relative_to(ROOT).as_posix(),
            "method": "Blender 4.5.4 Workbench; body-only Java ModelPart cubes",
        })

spec = {"save_blend_scenes": False, "scenes": scenes}
(ROOT / "validation/source_body_render_spec.json").write_text(json.dumps(spec), encoding="utf-8")
(ROOT / "reports/visual/SOURCE_BODY_RENDER_MANIFEST.json").write_text(
    json.dumps(manifest, indent=2), encoding="utf-8"
)
print(json.dumps({"scenes": len(scenes), "renders": len(manifest)}))
