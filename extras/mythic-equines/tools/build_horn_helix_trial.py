#!/usr/bin/env python3
"""Build a non-promoted six-segment helical horn-ridge trial."""
from __future__ import annotations

import argparse
import hashlib
import json
import math
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json"


def normalize(v):
    n = math.sqrt(sum(x * x for x in v))
    return [x / n for x in v]


def cross(a, b):
    return [a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]]


def dot(a, b):
    return sum(x * y for x, y in zip(a, b))


def matrix_euler(m):
    y = math.asin(max(-1.0, min(1.0, -m[2][0])))
    cy = math.cos(y)
    if abs(cy) > 1e-7:
        x = math.atan2(m[2][1], m[2][2])
        z = math.atan2(m[1][0], m[0][0])
    else:
        x = math.atan2(-m[1][2], m[1][1])
        z = 0.0
    return [round(math.degrees(v), 5) for v in (x, y, z)]


def shell_section(y):
    ys = (0.625, 1.5, 3.5, 5.5, 7.25, 8.75, 11.0)
    ws = (3.0, 2.75, 2.375, 2.0, 1.5, 1.0, 0.5)
    for i in range(len(ys) - 1):
        if ys[i] <= y <= ys[i + 1]:
            t = (y - ys[i]) / (ys[i + 1] - ys[i])
            return ws[i] + t * (ws[i + 1] - ws[i])
    return ws[0] if y < ys[0] else ws[-1]


def surface_point(y, theta):
    section = shell_section(y)
    s, c = math.sin(theta), math.cos(theta)
    radius = (section / 2) / max(abs(s), abs(c))
    return [-radius * s, y, -radius * c]


def surface_normal(theta):
    return normalize([-math.sin(theta), 0.0, -math.cos(theta)])


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()

    data = json.loads(SOURCE.read_text(encoding="utf-8"))
    bones = data["minecraft:geometry"][0]["bones"]
    horn = next(row for row in bones if row["name"] == "horn_root")
    cubes = horn["cubes"]
    if len(cubes) != 13:
        raise SystemExit(f"Expected 7 axial cubes + 6 existing ridge cubes; found {len(cubes)}")
    axial = cubes[:7]
    root_pivot = horn["pivot"]

    y_start, y_end, turns = 0.625, 10.125, 6
    step_y = (y_end - y_start) / turns
    ridges = []
    for i in range(turns):
        y0, y1 = y_start + i * step_y, y_start + (i + 1) * step_y
        t0, t1 = math.radians(i * 60), math.radians((i + 1) * 60)
        p0, p1 = surface_point(y0, t0), surface_point(y1, t1)
        center = [(p0[k] + p1[k]) / 2 + root_pivot[k] for k in range(3)]
        along = normalize([p1[k] - p0[k] for k in range(3)])
        normal = surface_normal((t0 + t1) / 2)
        along = normalize([along[k] - dot(along, normal) * normal[k] for k in range(3)])
        across = normalize(cross(normal, along))
        # Matrix columns correspond to local X (helix direction), Y (ribbon width), Z (outward normal).
        rotation = [[along[r], across[r], normal[r]] for r in range(3)]
        shell = shell_section((y0 + y1) / 2)
        path_length = math.sqrt(sum((p1[k] - p0[k]) ** 2 for k in range(3)))
        size = [round(path_length * 0.96, 5), round(max(0.1875, min(0.4375, shell * 0.14)), 5),
                round(max(0.1875, min(0.5, shell * 0.16)), 5)]
        origin = [round(center[k] - size[k] / 2, 5) for k in range(3)]
        ridges.append({"origin": origin, "size": size, "pivot": [round(v, 5) for v in center],
                       "rotation": matrix_euler(rotation), "inflate": 0.0,
                       "uv": [229 + i, 1], "mirror": False})

    horn["cubes"] = axial + ridges
    output = args.output if args.output.is_absolute() else ROOT / args.output
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({
        "status": "NON_PROMOTED_HELICAL_GEOMETRY_TRIAL",
        "source_sha256": hashlib.sha256(SOURCE.read_bytes()).hexdigest(),
        "output": str(output.resolve()),
        "output_sha256": hashlib.sha256(output.read_bytes()).hexdigest(),
        "axial_cubes_unchanged": len(axial),
        "helical_segments": len(ridges),
        "angular_step_degrees": 360 / turns,
        "production_geometry_modified": False,
        "ridge_segments": ridges,
    }, indent=2))


if __name__ == "__main__":
    main()
