"""Audit cuboid polygon winding in the generated polygon inventory."""
from __future__ import annotations

import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "reports/geometry/POLYGON_INVENTORY.json"
OUT = ROOT / "reports/geometry/POLYGON_WINDING_VALIDATION.json"


def sub(a, b):
    return tuple(x - y for x, y in zip(a, b))


def cross(a, b):
    return (a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0])


def dot(a, b):
    return sum(x * y for x, y in zip(a, b))


inventory = json.loads(SOURCE.read_text(encoding="utf-8"))
models = {}
for model in inventory:
    checked, skipped, invalid = 0, 0, []
    for element in model["elements"]:
        vertices = element["vertices"]
        center = tuple((element["bbox"]["min"][i] + element["bbox"]["max"][i]) / 2 for i in range(3))
        if any(abs(element["dimensions"][i]) < 1e-9 for i in range(3)):
            skipped += 1
            continue
        for face_index, face in enumerate(element["faces"]):
            a, b, c = (vertices[face[i]] for i in range(3))
            normal = cross(sub(b, a), sub(c, a))
            face_center = tuple(sum(vertices[v][axis] for v in face) / len(face) for axis in range(3))
            outward = dot(normal, sub(face_center, center))
            checked += 1
            if outward <= 1e-9:
                invalid.append({"element": element["id"], "face": face_index, "outward_dot": outward})
    models[model["model"]] = {
        "status": "PASS" if not invalid else "FAIL",
        "faces_checked": checked,
        "degenerate_source_cuboids_skipped": skipped,
        "inward_or_degenerate_faces": invalid,
    }

result = {
    "scope": "Cuboid polygon vertex winding against each cuboid center in the serialized inventory. Does not inspect runtime GPU normals, triangulation, shading, or rotated-world transforms.",
    "models": models,
    "status": "PASS" if all(m["status"] == "PASS" for m in models.values()) else "FAIL",
}
OUT.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
print(json.dumps(result, indent=2))
raise SystemExit(0 if result["status"] == "PASS" else 1)
