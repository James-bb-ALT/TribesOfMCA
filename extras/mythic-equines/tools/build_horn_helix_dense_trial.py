#!/usr/bin/env python3
"""Build a non-promoted, densely sampled four-turn horn helix trial."""
from __future__ import annotations

import hashlib
import json
import math
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json"
OUTPUT = ROOT / "validation/unicorn_horn_refined_axial_36helix.geo.json"


def normalize(v):
    n = math.sqrt(sum(x*x for x in v))
    return [x/n for x in v]


def cross(a, b):
    return [a[1]*b[2]-a[2]*b[1], a[2]*b[0]-a[0]*b[2], a[0]*b[1]-a[1]*b[0]]


def dot(a, b):
    return sum(x*y for x, y in zip(a, b))


def matrix_euler(m):
    y = math.asin(max(-1.0, min(1.0, -m[2][0])))
    cy = math.cos(y)
    if abs(cy) > 1e-7:
        x, z = math.atan2(m[2][1], m[2][2]), math.atan2(m[1][0], m[0][0])
    else:
        x, z = math.atan2(-m[1][2], m[1][1]), 0.0
    return [round(math.degrees(v), 5) for v in (x, y, z)]


def shell_section(y):
    ys = (0.625, 1.5, 3.5, 5.5, 7.25, 8.75, 11.0)
    ws = (3.0, 2.75, 2.375, 2.0, 1.5, 1.0, 0.5)
    for i in range(len(ys)-1):
        if ys[i] <= y <= ys[i+1]:
            t = (y-ys[i])/(ys[i+1]-ys[i])
            return ws[i] + t*(ws[i+1]-ws[i])
    return ws[0] if y < ys[0] else ws[-1]


def surface_point(y, theta):
    section = shell_section(y)
    s, c = math.sin(theta), math.cos(theta)
    radius = (section/2)/max(abs(s), abs(c))
    return [-radius*s, y, -radius*c]


def pack_addon_uv(bones):
    rows = []
    for bone in bones:
        for cube in bone.get("cubes", []):
            if cube["uv"][0] < 128:
                continue
            x, y, z = map(abs, cube["size"])
            w, h = math.ceil(2*(x+z))+2, math.ceil(y+2*z)+2
            if w > 128 or h > 256:
                raise ValueError(f"UV island too large: {bone['name']} {w}x{h}")
            rows.append((-(h), -w, bone["name"], cube, w, h))
    rows.sort(key=lambda r: r[:3])
    x = y = shelf = 0
    for _, _, _, cube, w, h in rows:
        if x+w > 128:
            y += shelf
            x = 0
            shelf = 0
        if y+h > 256:
            raise ValueError("Candidate addon UVs exceed the reserved atlas")
        cube["uv"] = [128+x+1, y+1]
        x += w
        shelf = max(shelf, h)


def main():
    source_bytes = SOURCE.read_bytes()
    data = json.loads(source_bytes)
    geometry = data["minecraft:geometry"][0]
    horn = next(row for row in geometry["bones"] if row["name"] == "horn_root")
    cubes = horn["cubes"]
    if len(cubes) != 13:
        raise SystemExit(f"Expected current 7 axial + 6 ridge cubes; got {len(cubes)}")
    pivot = horn["pivot"]
    axial_count = 24
    axial_min, axial_max = -0.375, 11.0
    axial_step = (axial_max-axial_min)/axial_count
    axial = []
    for i in range(axial_count):
        low, high = axial_min+i*axial_step, axial_min+(i+1)*axial_step
        width = round(shell_section((low+high)/2), 5)
        axial.append({"origin":[round(pivot[0]-width/2,5), round(pivot[1]+low,5), round(pivot[2]-width/2,5)],
                      "size":[width,round(axial_step+0.03125,5),width],
                      "pivot":list(pivot),"rotation":[0,0,0],"inflate":0.0,
                      "uv":[128,0],"mirror":False})
    count, turns = 36, 3
    y0, y1 = 0.375, 10.625
    step = (y1-y0)/count
    ridges = []
    for i in range(count):
        a0 = math.radians(i*360*turns/count)
        a1 = math.radians((i+1)*360*turns/count)
        lo, hi = y0+i*step, y0+(i+1)*step
        p0, p1 = surface_point(lo, a0), surface_point(hi, a1)
        center = [(p0[k]+p1[k])/2+pivot[k] for k in range(3)]
        normal = normalize([-math.sin((a0+a1)/2), 0.0, -math.cos((a0+a1)/2)])
        along = normalize([p1[k]-p0[k] for k in range(3)])
        along = normalize([along[k]-dot(along, normal)*normal[k] for k in range(3)])
        across = normalize(cross(normal, along))
        matrix = [[along[r], across[r], normal[r]] for r in range(3)]
        shell = shell_section((lo+hi)/2)
        path = math.sqrt(sum((p1[k]-p0[k])**2 for k in range(3)))
        size = [round(path*0.98, 5), round(max(0.1875, min(0.3125, shell*0.09)), 5),
                round(max(0.1875, min(0.3125, shell*0.09)), 5)]
        ridges.append({"origin":[round(center[k]-size[k]/2, 5) for k in range(3)],
                       "size":size,"pivot":[round(v,5) for v in center],
                       "rotation":matrix_euler(matrix),"inflate":0.0,"uv":[128,0],"mirror":False})
    horn["cubes"] = axial+ridges
    pack_addon_uv(geometry["bones"])
    OUTPUT.write_text(json.dumps(data,indent=2)+"\n",encoding="utf-8")
    print(json.dumps({"status":"NON_PROMOTED_DENSE_HELIX_TRIAL","source_sha256":hashlib.sha256(source_bytes).hexdigest(),
      "output":str(OUTPUT.resolve()),"output_sha256":hashlib.sha256(OUTPUT.read_bytes()).hexdigest(),
      "axial_segments":len(axial),"axial_length_units":round(axial_max-axial_min,5),"helical_segments":count,"turns":turns,
      "angular_step_degrees":360*turns/count,"maximum_vertical_spacing":round(step,5),
      "production_geometry_modified":False},indent=2))


if __name__ == "__main__":
    main()
