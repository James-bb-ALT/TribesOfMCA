#!/usr/bin/env python3
"""Build local Mythic Equines geometry from an explicitly supplied Icy source tree.

The generated horse bodies include Icy asset geometry and are therefore local-only
under Icy's BML. Do not copy the local_development output into a public release.
"""
from __future__ import annotations

import argparse
import base64
import hashlib
from io import BytesIO
import json
import math
import re
import uuid
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any
from PIL import Image

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from mpl_toolkits.mplot3d.art3d import Poly3DCollection

ROOT = Path(__file__).resolve().parents[1]
JAVA_DIR = Path("src/main/java/icy/betterhorses/net/client/render")
FACE_INDEXES = [(0, 3, 2, 1), (4, 5, 6, 7), (1, 2, 6, 5),
                (0, 4, 7, 3), (3, 7, 6, 2), (0, 1, 5, 4)]
NUM = r"[-+]?(?:\d+(?:\.\d*)?|\.\d+)(?:[fF])?"
TEXTURE_SIZE = 256
ADDON_UV_X = 128
UV_GUTTER = 2
DEFAULT_WING_ROOT_SPREAD = 2.0
DEFAULT_INNER_FEATHER_CLEARANCE_OFFSET = 2.0
DEFAULT_COVERT_01_CLEARANCE_OFFSET = 0.5


def num(s: str) -> float:
    return float(s.rstrip("fF"))


def floats(s: str) -> list[float]:
    return [num(x) for x in re.findall(NUM, s)]


def uuid5(name: str) -> str:
    return str(uuid.uuid5(uuid.NAMESPACE_URL, "mythic-equines:" + name))


@dataclass
class Cube:
    name: str
    bone: str
    origin: list[float]
    size: list[float]
    pivot: list[float] = field(default_factory=lambda: [0, 0, 0])
    rotation: list[float] = field(default_factory=lambda: [0, 0, 0])
    inflate: float = 0.0
    uv: list[int] = field(default_factory=lambda: [0, 0])
    source: str = "original"


@dataclass
class Bone:
    name: str
    parent: str | None
    pivot: list[float]
    rotation: list[float] = field(default_factory=lambda: [0, 0, 0])
    cubes: list[Cube] = field(default_factory=list)
    children: list[str] = field(default_factory=list)


def parse_icy_geometry(path: Path, require_body: bool = True) -> tuple[dict[str, Bone], list[Cube]]:
    source = path.read_text(encoding="utf-8")
    declarations = re.compile(r"PartDefinition\s+p_(\w+)\s*=\s*(\w+)\.addOrReplaceChild\(")
    bones: dict[str, Bone] = {"root": Bone("root", None, [0, 24, 0])}
    variables = {"root": "root"}
    cubes: list[Cube] = []
    for match in declarations.finditer(source):
        var, parent_var = match.group(1), match.group(2)
        start = match.end()
        depth, end = 1, start
        while depth and end < len(source):
            if source[end] == "(": depth += 1
            elif source[end] == ")": depth -= 1
            end += 1
        body = source[start:end - 1]
        nm = re.match(r'\s*"([^"]+)"\s*,', body)
        pose_match = re.search(r"PartPose\.(offsetAndRotation|offset)\(([^)]*)\)", body)
        if not nm or not pose_match:
            continue
        name = nm.group(1)
        values = floats(pose_match.group(2))
        off = values[:3]
        rot = values[3:6] if pose_match.group(1) == "offsetAndRotation" else [0, 0, 0]
        parent = variables.get(parent_var, "root")
        # Java model-space points down; convert the body's 24 px ground plane to +Y-up.
        local_pivot = [off[0], -off[1], off[2]]
        parent_bone = bones[parent]
        gp = [parent_bone.pivot[i] + local_pivot[i] for i in range(3)]
        bone = Bone(name, parent, gp, [-math.degrees(rot[0]), math.degrees(rot[1]), -math.degrees(rot[2])])
        bones[name] = bone
        parent_bone.children.append(name)
        variables["p_" + var] = name
        cubes_text = body[:pose_match.start()]
        for n, cm in enumerate(re.finditer(r"\.texOffs\(([^)]*)\)\.addBox\(([^)]*)\)", cubes_text)):
            uv = [int(round(x)) for x in floats(cm.group(1))[:2]]
            args = cm.group(2)
            vals = floats(args)
            if len(vals) < 6:
                continue
            xyz, size = vals[:3], vals[3:6]
            inf = vals[6] if len(vals) > 6 else 0.0
            # CubeListBuilder origins are local to the parent ModelPart. Store in model-space.
            ox, oy, oz = xyz
            gx = parent_bone.pivot[0] + off[0] + ox
            gy_java = (-parent_bone.pivot[1] + 24) + off[1] + oy
            gy = 24 - (gy_java + size[1])
            gz = parent_bone.pivot[2] + off[2] + oz
            # Bone rotations are applied by the hierarchy; cube rotations must stay local.
            cube = Cube(f"{name}_{n}", name, [gx, gy, gz], size, bone.pivot.copy(), [0, 0, 0], inf, uv)
            bone.cubes.append(cube)
            cubes.append(cube)
    if require_body and not any(c.bone == "body" for c in cubes):
        raise ValueError(f"Could not extract body geometry from {path}")
    return bones, cubes


def add_bone(bones: dict[str, Bone], name: str, parent: str, pivot: list[float], rot=None) -> Bone:
    b = Bone(name, parent, list(pivot), list(rot or [0, 0, 0]))
    bones[name] = b
    bones[parent].children.append(name)
    return b


def add_cube(bones: dict[str, Bone], name: str, bone: str, origin, size, pivot=None, rotation=None,
             inflate=0.0, uv=(0, 0), source="mythic") -> Cube:
    c = Cube(name, bone, list(map(float, origin)), list(map(float, size)),
             list(map(float, pivot or bones[bone].pivot)), list(map(float, rotation or [0, 0, 0])),
             float(inflate), list(uv), source)
    bones[bone].cubes.append(c)
    return c


def add_horn(bones: dict[str, Bone], body_name: str) -> None:
    head = bones["head2"]
    # Seat a compact horn on the midline of the forehead, ahead of the mane.
    skull_front_z = head.pivot[2] - 4.0
    horn_pivot = [head.pivot[0], head.pivot[1] + 6.0,
                  skull_front_z + 0.45]
    # The idle Icy head and neck tilt back in world space. Give the horn
    # enough forward rake to remain ahead of its base in that live pose.
    root = add_bone(bones, "horn_root", "head2", horn_pivot, [-49.0, 0, 0])
    horn = [
        ("horn_00_root", (-1.5, -0.375, -1.5), (3, 2, 3)),
        ("horn_01", (-1.375, 1.5, -1.375), (2.75, 2.125, 2.75)),
        ("horn_02", (-1.1875, 3.5, -1.1875), (2.375, 2.125, 2.375)),
        ("horn_03", (-1, 5.5, -1), (2, 1.875, 2)),
        ("horn_04", (-0.75, 7.25, -0.75), (1.5, 1.625, 1.5)),
        ("horn_05", (-0.5, 8.75, -0.5), (1, 1.375, 1)),
        ("horn_06_tip", (-0.25, 10, -0.25), (0.5, 1, 0.5)),
    ]
    for name, org, size in horn:
        scale = (0.62, 0.64, 0.62)
        origin = [horn_pivot[i] + org[i] * scale[i] for i in range(3)]
        add_cube(bones, name, root.name, origin, [size[i] * scale[i] for i in range(3)], horn_pivot, [0, 0, 0],
                 uv=(0, 0), source="original_addition")

    # Low-relief cuboids follow the rotating square shell to form a continuous
    # readable helical ridge. Their centers sit on the shell surface so half of
    # each ridge embeds into the axial segment instead of floating beside it.
    ridge_spec = [
        ("ridge_00", 0.875, 0, 2.25, 0.375, 0.5),
        ("ridge_01", 2.625, 60, 2, 0.375, 0.5),
        ("ridge_02", 4.625, 120, 1.75, 0.3125, 0.4375),
        ("ridge_03", 6.375, 180, 1.375, 0.3125, 0.375),
        ("ridge_04", 8, 240, 1, 0.25, 0.3125),
        ("ridge_05", 9.375, 300, 0.6875, 0.1875, 0.25),
    ]
    shell_y = [0.625, 1.5, 3.5, 5.5, 7.25, 8.75, 11]
    shell_width = [3, 2.75, 2.375, 2, 1.5, 1, 0.5]
    for name, y, azimuth, width, height, depth in ridge_spec:
        for i in range(len(shell_y) - 1):
            if shell_y[i] <= y <= shell_y[i + 1]:
                t = (y - shell_y[i]) / (shell_y[i + 1] - shell_y[i])
                section = shell_width[i] + t * (shell_width[i + 1] - shell_width[i])
                break
        theta = math.radians(azimuth)
        radial = (section / 2) / max(abs(math.sin(theta)), abs(math.cos(theta)))
        # Place the cuboid's inner/outer halves across the shell surface.
        # The source horn's axial cubes occupy the -Z side of the local section.
        center = [0.0, y, -radial]
        origin = [horn_pivot[0] + (center[0] - width / 2) * scale[0],
                  horn_pivot[1] + (center[1] - height / 2) * scale[1],
                  horn_pivot[2] + (center[2] - depth / 2) * scale[2]]
        add_cube(bones, name, root.name, origin, [width * scale[0], height * scale[1], depth * scale[2]], horn_pivot,
                 [0, azimuth, 0], uv=(0, 0), source="original_addition")


def feather_segments(prefix: str, bone: str, pivot: list[float], w: float, t: float, length: float,
                     cover=False, yrot=0.0, xrot=0.0) -> list[Cube]:
    o = 0.125
    if cover:
        dims = [([-0.5*w, -0.5*t, 0], [w, t, 0.7*length + o]),
                ([-0.35*w, -0.4*t, 0.7*length], [0.7*w, 0.8*t, 0.3*length])]
    else:
        dims = [([-0.5*w, -0.5*t, 0], [w, t, 0.58*length + o]),
                ([-0.39*w, -0.43*t, 0.58*length], [0.78*w, 0.86*t, 0.28*length + o]),
                ([-0.20*w, -0.30*t, 0.86*length], [0.40*w, 0.60*t, 0.14*length])]
    out = []
    for i, (rel, size) in enumerate(dims):
        origin = [pivot[j] + rel[j] for j in range(3)]
        c = Cube(f"{prefix}_seg_{i+1}", bone, origin, size, list(pivot), [0, 0, 0], 0, [0, 0], "original_addition")
        out.append(c)
    return out


SECONDARIES = [
    (2,-.5,2.25,2.75,.625,9,3),(4,-.625,2.5,2.875,.625,10,5),(6,-.5,2.75,3,.625,11,7),
    (8,-.625,3.25,3,.625,11.5,9),(10,-.5,3.5,3,.625,12,11),(12,-.625,3.75,3,.625,12,13),
    (14,-.5,4,2.875,.625,11.5,16),(16.25,-.625,4.5,2.75,.625,11,20)]
PRIMARIES = [
    (18.25,-.625,5,2.75,.75,14,14),(19.5,-.5,5,2.875,.75,15,20),(20.75,-.625,5.125,3,.75,15.5,27),
    (22,-.5,5.25,3,.75,15,34),(23.25,-.625,5.375,2.75,.6875,14,42),(24.5,-.5,5.5,2.5,.6875,12,50),
    (25.5,-.625,5.625,2.25,.625,10,58),(26.5,-.5,5.75,1.875,.5625,8,66)]
COVERTS = [
    (1.5,.625,.75,2.75,.625,4,5),(4,.75,1.25,3,.625,4.5,7),(6.5,.875,1.75,3,.625,5,10),
    (8.25,1,2,2.75,.625,5,13),(10.5,1.125,2.25,3,.625,5.5,16),(13,1,2.75,3,.625,5.5,20),
    (15.5,.875,3.25,2.875,.625,5.25,24),(18,.75,3.75,2.75,.5625,5,30),
    (21,.625,4.25,2.5,.5625,4.5,39),(24,.5,4.75,2.25,.5,4,48)]
# Short overlapping scapular feathers cover the socket and upper arm.
MANTLE_COVERTS = [
    (-1.4, .65, -.8, 2.0, .75, 4.2, 8),
    (.25, .78, -.55, 2.15, .75, 5.15, 12),
    (1.9, .9, -.3, 2.3, .75, 5.65, 16),
    (3.6, .92, 0, 2.45, .75, 5.9, 18),
    (5.35, .98, .4, 2.55, .75, 5.9, 20),
    (7.15, 1.0, .8, 2.55, .75, 5.65, 22),
    (9.0, 1.12, 1.2, 2.55, .75, 5.25, 24),
    (10.85, 1.15, 1.65, 2.45, .75, 4.8, 26),
]


def add_wings(bones: dict[str, Bone], body_bone="body", structural_scale: float = 1.0,
              root_spread: float = 0.0, root_height_offset: float = 0.0,
              mantle_coverts: bool = False) -> None:
    if not 0 < structural_scale <= 1:
        raise ValueError("structural_scale must be in (0, 1]")
    if root_spread < 0:
        raise ValueError("wing root spread must be non-negative")
    # Derive the scapular location from the imported body cuboid, keeping the 0.25 px
    # penetration of the supplied formula and the wing root behind the neck.
    body_cubes = bones[body_bone].cubes
    min_x = min(c.origin[0] for c in body_cubes)
    max_x = max(c.origin[0] + c.size[0] for c in body_cubes)
    min_y = min(c.origin[1] for c in body_cubes)
    max_y = max(c.origin[1] + c.size[1] for c in body_cubes)
    min_z = min(c.origin[2] for c in body_cubes)
    max_z = max(c.origin[2] + c.size[2] for c in body_cubes)
    body_width, body_height, body_length = max_x-min_x, max_y-min_y, max_z-min_z
    dorsal_y = max_y - 0.20 * body_height + root_height_offset
    anchor_z = min_z + 0.20 * body_length
    for side, sign in (("l", 1), ("r", -1)):
        # A small mirrored lateral spread keeps the root and first covert row clear
        # of a mounted armored rider while retaining the visible scapular connection.
        anchor_x = sign * (body_width / 2 + 0.25 + root_spread)
        anchor = add_bone(bones, f"wing_{side}_anchor", body_bone, [anchor_x, dorsal_y, anchor_z])
        shoulder = add_bone(bones, f"wing_{side}_shoulder", anchor.name, [anchor_x, dorsal_y, anchor_z])
        elbow = add_bone(bones, f"wing_{side}_elbow", shoulder.name,
                         [anchor_x + sign*9, dorsal_y+1, anchor_z+2])
        wrist = add_bone(bones, f"wing_{side}_wrist", elbow.name,
                         [anchor_x + sign*18, dorsal_y+1, anchor_z+4])
        # Global local-to-body positions for structural cubes. Mirror cube origins without negative scale.
        # Moving the articulation roots farther out should not pull the scapula
        # plate and upper-arm root away from the body at the bind pose.
        root_spread_delta = root_spread - 2.0
        structural = [
            ("scapula_cap", shoulder, -3.0-root_spread_delta,-1.75,-1.5,6.5,3.5,4),
            ("upper_arm", shoulder, 3.375-root_spread_delta,-.75,-.5,6.125,2.5,3.5),
            ("elbow_cover", elbow, 8.25,-.25,1,2.5,2.5,3),
            ("forearm", elbow, 9.75,0,1.75,8.75,1.75,3),
            ("wrist_blade", wrist, 17.5,.125,3.25,9.5,1.25,2.75),
        ]
        for name, bone, x,y,z,w,h,l in structural:
            # Keep each segment's length, pivot, and center while reducing its
            # cross-section. Narrow support ribs expose the feather fan instead
            # of reading as five oversized cuboid bars.
            rib_scale = max(structural_scale, .55) if mantle_coverts and name == "scapula_cap" else structural_scale
            scaled_h = round(h * rib_scale * 16) / 16
            scaled_l = round(l * rib_scale * 16) / 16
            y += (h - scaled_h) / 2
            z += (l - scaled_l) / 2
            h, l = scaled_h, scaled_l
            gx = anchor_x + x if sign > 0 else anchor_x - x - w
            add_cube(bones, f"wing_{side}_{name}", bone.name,
                     [gx, dorsal_y+y, anchor_z+z], [w,h,l], bone.pivot, source="original_addition")
        categories = [("secondary", SECONDARIES, shoulder),
                      ("primary", PRIMARIES, wrist),
                      ("covert", COVERTS, shoulder)]
        if mantle_coverts:
            categories.append(("mantle", MANTLE_COVERTS, shoulder))
        for cat, rows, parent in categories:
            for i,(x,y,z,w,t,length,ry) in enumerate(rows,1):
                # Secondaries/covers switch to the elbow or wrist at the anatomical joints.
                bone_parent = parent
                if cat == "secondary" and i >= 5: bone_parent = elbow
                if cat == "covert" and 5 <= i <= 7: bone_parent = elbow
                if cat == "covert" and i >= 8: bone_parent = wrist
                if cat == "mantle" and i >= 7: bone_parent = elbow
                gx = anchor_x + x if sign > 0 else anchor_x - x
                pivot = [gx, dorsal_y+y, anchor_z+z]
                bname = f"wing_{side}_{cat}_{i:02d}"
                rot = [2, ry if sign > 0 else -ry, 0] if cat == "primary" else ([3, ry if sign > 0 else -ry, 0] if cat == "secondary" else [8, ry if sign > 0 else -ry, 0])
                feather_bone = add_bone(bones, bname, bone_parent.name, pivot, rot)
                feather_bone.cubes.extend(feather_segments(bname, bname, pivot, w,t,length,cat in {"covert", "mantle"},ry if sign>0 else -ry,rot[0]))
        # Optional tip locator makes the 27-unit span inspectable without visible geometry.
        add_bone(bones, f"wing_{side}_tip_locator", wrist.name,
                 [anchor_x+sign*27, dorsal_y+.5, anchor_z+6])


def all_cubes(bones: dict[str, Bone]) -> list[Cube]:
    return [c for b in bones.values() for c in b.cubes]


def shift_inner_feathers_outward(bones: dict[str, Bone], distance: float) -> int:
    """Clear saddle/armor volume by moving inner secondaries and coverts outward.

    The wing roots remain anchored to the body. Only secondary/covert rows 01–04
    move; their pivots and cubes move together so their articulation is preserved.
    The scapular mantle stays in place over the attachment.
    """
    if distance < 0:
        raise ValueError("inner feather clearance offset must be non-negative")
    selected = [bone for name, bone in bones.items()
                if name.startswith(("wing_l_secondary_", "wing_r_secondary_",
                                    "wing_l_covert_", "wing_r_covert_"))
                and name.rsplit("_", 1)[-1].isdigit()
                and 1 <= int(name.rsplit("_", 1)[-1]) <= 4]
    if distance and len(selected) != 16:
        raise ValueError(f"Expected 16 inner feather bones, found {len(selected)}")
    for bone in selected:
        delta = distance if bone.name.startswith("wing_l_") else -distance
        bone.pivot[0] += delta
        for cube in bone.cubes:
            cube.origin[0] += delta
            cube.pivot[0] += delta
    return len(selected)


def shift_covert_01_outward(bones: dict[str, Bone], distance: float) -> int:
    """Move only the innermost left/right coverts outward symmetrically."""
    if distance < 0:
        raise ValueError("covert 01 clearance offset must be non-negative")
    for side, sign in (("l", 1), ("r", -1)):
        bone = bones.get(f"wing_{side}_covert_01")
        if bone is None:
            raise ValueError(f"Missing wing_{side}_covert_01")
        delta = sign * distance
        bone.pivot[0] += delta
        for cube in bone.cubes:
            cube.origin[0] += delta
            cube.pivot[0] += delta
    return 2


def pack_addon_uv(cubes: list[Cube]) -> None:
    """Pack new box-UV islands into the right half of a 256px atlas.

    The Icy body keeps its original 128px texel coordinates in the left half.
    Each added cube receives its own non-overlapping box-UV rectangle and a
    two-pixel gutter. Dimensions are conservatively rounded up to whole pixels.
    """
    added = [c for c in cubes if c.source != "original"]
    rectangles = []
    for cube in added:
        x, y, z = map(abs, cube.size)
        width = math.ceil(2 * (x + z)) + UV_GUTTER
        height = math.ceil(y + 2 * z) + UV_GUTTER
        if width > TEXTURE_SIZE - ADDON_UV_X or height > TEXTURE_SIZE:
            raise ValueError(f"UV island too large for atlas: {cube.name} {width}x{height}")
        rectangles.append((cube.name, cube, width, height))

    # Deterministic shelf packing: tallest islands first, stable by element ID.
    rectangles.sort(key=lambda row: (-row[3], -row[2], row[0]))
    x = y = shelf_height = 0
    for _, cube, width, height in rectangles:
        if x + width > TEXTURE_SIZE - ADDON_UV_X:
            y += shelf_height
            x = 0
            shelf_height = 0
        if y + height > TEXTURE_SIZE:
            raise ValueError("Added geometry UVs do not fit the reserved atlas region")
        cube.uv = [ADDON_UV_X + x + UV_GUTTER // 2, y + UV_GUTTER // 2]
        x += width
        shelf_height = max(shelf_height, height)


def geo_document(name: str, bones: dict[str, Bone], cubes: list[Cube]) -> dict[str, Any]:
    order = list(bones.values())
    geobones = []
    bybone = {b.name: [] for b in order}
    for c in cubes:
        uv = c.uv
        bybone[c.bone].append({"origin": [round(x,5) for x in c.origin],
            "size": [round(x,5) for x in c.size], "pivot": [round(x,5) for x in c.pivot],
            "rotation": [round(x,5) for x in c.rotation], "inflate": c.inflate,
            "uv": uv, "mirror": False})
    for b in order:
        row = {"name": b.name, "pivot": [round(x,5) for x in b.pivot], "rotation": b.rotation}
        if b.parent: row["parent"] = b.parent
        if bybone[b.name]: row["cubes"] = bybone[b.name]
        geobones.append(row)
    return {"format_version":"1.12.0","minecraft:geometry":[{"description":{
        "identifier":f"geometry.mythic_equines.{name}","texture_width":TEXTURE_SIZE,"texture_height":TEXTURE_SIZE,
        "visible_bounds_width":8,"visible_bounds_height":5,"visible_bounds_offset":[0,1.5,0]},"bones":geobones}]}


def horn_overlay_document(bones: dict[str, Bone]) -> dict[str, Any]:
    """Export only authored horn geometry, rebased at the live head2 origin."""
    head = bones["head2"]
    horn = bones["horn_root"]
    root = Bone("root", None, [0.0, 0.0, 0.0])
    # Icy supplies the Y-down head matrix. GeckoLib 4's BakedModelFactory
    # negates X positions and X/Y rotations when reading Geo JSON. Encode
    # those inverses here so the baked horn matches the offline head-space fit.
    local_horn = Bone("horn_root", "root",
                      [head.pivot[0] - horn.pivot[0],
                       -(horn.pivot[1] - head.pivot[1]),
                       horn.pivot[2] - head.pivot[2]],
                      [horn.rotation[0], -horn.rotation[1], -horn.rotation[2]])
    root.children.append(local_horn.name)
    local_cubes = [Cube(c.name, local_horn.name,
                        [head.pivot[0] - c.origin[0] - c.size[0],
                         -(c.origin[1] - head.pivot[1]) - c.size[1],
                         c.origin[2] - head.pivot[2]],
                        list(c.size),
                        [head.pivot[0] - c.pivot[0],
                         -(c.pivot[1] - head.pivot[1]),
                         c.pivot[2] - head.pivot[2]],
                        [c.rotation[0], -c.rotation[1], -c.rotation[2]],
                        c.inflate, list(c.uv), c.source)
                   for c in horn.cubes]
    return geo_document("unicorn_horn", {root.name: root, local_horn.name: local_horn}, local_cubes)


def bbmodel(name: str, bones: dict[str, Bone], cubes: list[Cube]) -> dict[str, Any]:
    elements=[]
    bybone={b.name:[] for b in bones.values()}
    for c in cubes:
        x,y,z=c.origin; w,h,l=c.size
        element={"name":c.name,"box_uv":True,"rescale":False,"locked":False,
            "from":[round(x,5),round(y,5),round(z,5)],"to":[round(x+w,5),round(y+h,5),round(z+l,5)],
            "autouv":0,"color":0,"inflate":c.inflate,"origin":[round(a,5) for a in c.pivot],
            "rotation":[round(a,5) for a in c.rotation],"uv_offset":c.uv,"type":"cube","uuid":uuid5(name+":"+c.name)}
        elements.append(element); bybone[c.bone].append(element["uuid"])
    groups=[]
    for b in bones.values():
        groups.append({"name":b.name,"origin":[round(x,5) for x in b.pivot],"rotation":b.rotation,
            "color":0,"uuid":uuid5(name+":bone:"+b.name),"export":True,"mirror_uv":False,
            "isOpen":True,"locked":False,"visibility":True,"autouv":0})
    group_by_name={g["name"]:g for g in groups}
    def nested_group(bname):
        node={"uuid":group_by_name[bname]["uuid"],"isOpen":True,
              "children":list(bybone[bname])+[nested_group(ch) for ch in bones[bname].children]}
        return node
    outliner=[nested_group(b.name) for b in bones.values() if b.parent is None]
    texture_path=ROOT/"local_development/textures/neutral_diagnostic.png"
    texture_path.parent.mkdir(parents=True,exist_ok=True)
    im=Image.new("RGBA",(TEXTURE_SIZE,TEXTURE_SIZE),(128,137,142,255))
    im.save(texture_path)
    buffer=BytesIO(); im.save(buffer,format="PNG")
    data="data:image/png;base64,"+base64.b64encode(buffer.getvalue()).decode("ascii")
    texture={"path":"../../textures/neutral_diagnostic.png","name":"neutral_diagnostic.png","folder":"",
        "namespace":"mythic_equines","id":"0","width":TEXTURE_SIZE,"height":TEXTURE_SIZE,"uv_width":TEXTURE_SIZE,"uv_height":TEXTURE_SIZE,
        "particle":True,"use_as_default":True,"layers_enabled":False,"sync_to_project":"","render_mode":"default",
        "render_sides":"auto","frame_time":1,"frame_order_type":"loop","frame_order":"","frame_interpolate":False,
        "visible":True,"internal":True,"saved":True,"uuid":uuid5("neutral_diagnostic_texture"),
        "relative_path":"../../textures/neutral_diagnostic.png","source":data}
    return {"meta":{"format_version":"5.0","model_format":"geckolib_model","box_uv":True},
        "name":name,"model_identifier":name,"visible_box":[8,5,8],"variable_placeholders":"",
        "variable_placeholder_buttons":[],"timeline_setups":[],"unhandled_root_fields":{},
        "resolution":{"width":TEXTURE_SIZE,"height":TEXTURE_SIZE},"elements":elements,"groups":groups,"outliner":outliner,"textures":[texture]}


def vec_add(a,b): return [a[i]+b[i] for i in range(3)]

def rotation_matrix(deg):
    x,y,z=[math.radians(v) for v in deg]
    cx,sx=math.cos(x),math.sin(x); cy,sy=math.cos(y),math.sin(y); cz,sz=math.cos(z),math.sin(z)
    # GeckoLib/Blockbench XYZ Euler composition, applied X then Y then Z.
    return [[cz*cy,cz*sy*sx-sz*cx,cz*sy*cx+sz*sx],
            [sz*cy,sz*sy*sx+cz*cx,sz*sy*cx-cz*sx],[-sy,cy*sx,cy*cx]]

def mat_vec(m,v): return [sum(m[i][j]*v[j] for j in range(3)) for i in range(3)]

def mat_mul(a,b): return [[sum(a[i][k]*b[k][j] for k in range(3)) for j in range(3)] for i in range(3)]
def mat_transpose(a): return [[a[j][i] for j in range(3)] for i in range(3)]
def matrix_euler(m):
    y=math.asin(max(-1.0,min(1.0,-m[2][0]))); cy=math.cos(y)
    if abs(cy)>1e-7:
        x=math.atan2(m[2][1],m[2][2]); z=math.atan2(m[1][0],m[0][0])
    else:
        x=math.atan2(-m[1][2],m[1][1]); z=0.0
    return [math.degrees(x),math.degrees(y),math.degrees(z)]

def cancel_parent_rotation(bones, pose, bone):
    """Return a local feather Euler rotation that preserves its bind orientation."""
    ancestors=[]; parent=bone.parent
    while parent:
        ancestors.append(parent); parent=bones[parent].parent
    global_matrix=[[1,0,0],[0,1,0],[0,0,1]]
    for name in reversed(ancestors):
        global_matrix=mat_mul(rotation_matrix(pose.get(name,bones[name].rotation)),global_matrix)
    target=rotation_matrix(bone.rotation)
    local=mat_mul(mat_transpose(global_matrix),target)
    return [round(v,5) for v in matrix_euler(local)]


def transform_cubes(bones: dict[str,Bone], cubes: list[Cube], pose: dict[str,list[float]]|None=None):
    pose=pose or {}
    result=[]
    chain_cache={}
    for c in cubes:
        if c.bone not in chain_cache:
            chain=[]; n=c.bone
            while n:
                b = bones[n]
                rot = pose.get(n, b.rotation)
                if any(rot):
                    chain.append((b.pivot, rotation_matrix(rot)))
                n = b.parent
            chain_cache[c.bone] = chain
        def point(p):
            out=list(p)
            # Pivots are in bind space. Compose from the innermost local
            # rotation outward, so each ancestor also carries the child axes.
            for pivot, rotation in chain_cache[c.bone]:
                q = mat_vec(rotation, [out[i]-pivot[i] for i in range(3)])
                out = [pivot[i]+q[i] for i in range(3)]
            return out
        cr=rotation_matrix(c.rotation) if c.rotation != [0,0,0] else None
        def cube_point(p):
            if cr is None: return p
            d=[p[i]-c.pivot[i] for i in range(3)]; q=mat_vec(cr,d)
            return [c.pivot[i]+q[i] for i in range(3)]
        pts=[[c.origin[0],c.origin[1],c.origin[2]], [c.origin[0]+c.size[0],c.origin[1],c.origin[2]],
             [c.origin[0]+c.size[0],c.origin[1]+c.size[1],c.origin[2]],[c.origin[0],c.origin[1]+c.size[1],c.origin[2]],
             [c.origin[0],c.origin[1],c.origin[2]+c.size[2]],[c.origin[0]+c.size[0],c.origin[1],c.origin[2]+c.size[2]],
             [c.origin[0]+c.size[0],c.origin[1]+c.size[1],c.origin[2]+c.size[2]],[c.origin[0],c.origin[1]+c.size[1],c.origin[2]+c.size[2]]]
        result.append((c,[point(cube_point(p)) for p in pts]))
    return result


def render(path: Path, model: str, transformed, view: str, color=(.68,.71,.74), title=None):
    camera={"iso":(35,-45),"front":(10,-90),"side":(5,0),"top":(90,-90),"bottom":(-90,-90)}[view]
    fig=plt.figure(figsize=(7,7),dpi=170,facecolor="#f4f3ef")
    ax=fig.add_subplot(111,projection="3d",proj_type="ortho",computed_zorder=False)
    poly=[]; fc=[]
    for c,verts in transformed:
        col=(.60,.63,.66) if c.source=="original" else color
        for fi,face in enumerate(FACE_INDEXES):
            poly.append([verts[i] for i in face])
            # Neutral diagnostic directional shading, retaining one base material.
            shade=[.88,.62,.72,.55,1.0,.42][fi]
            fc.append(tuple(min(1,cc*shade) for cc in col))
    coll=Poly3DCollection(poly,facecolors=fc,edgecolors=(.16,.18,.2,.52),linewidths=.24)
    ax.add_collection3d(coll)
    pts=[p for _,v in transformed for p in v]
    lo=[min(p[i] for p in pts) for i in range(3)]; hi=[max(p[i] for p in pts) for i in range(3)]
    center=[(lo[i]+hi[i])/2 for i in range(3)]; span=max(hi[i]-lo[i] for i in range(3))*0.62
    ax.set_xlim(center[0]-span,center[0]+span); ax.set_ylim(center[2]-span,center[2]+span); ax.set_zlim(center[1]-span,center[1]+span)
    ax.view_init(elev=camera[0],azim=camera[1]); ax.set_box_aspect((1,1,1)); ax.set_axis_off()
    ax.set_title(title or f"{model} / {view}",fontsize=11,color="#263238",pad=10)
    fig.tight_layout(pad=0.3); path.parent.mkdir(parents=True,exist_ok=True); fig.savefig(path,bbox_inches="tight",facecolor=fig.get_facecolor()); plt.close(fig)


def cube_inventory(cubes, bones):
    rows=[]
    for c in cubes:
        x,y,z=c.origin; w,h,l=c.size
        v=[[x,y,z],[x+w,y,z],[x+w,y+h,z],[x,y+h,z],[x,y,z+l],[x+w,y,z+l],[x+w,y+h,z+l],[x,y+h,z+l]]
        rows.append({"id":c.name,"bone":c.bone,"parent":bones[c.bone].parent,"origin":c.origin,"dimensions":c.size,
            "pivot":c.pivot,"rotation":c.rotation,"inflate":c.inflate,"vertices":v,"faces":FACE_INDEXES,
            "source":c.source,"uv_offset":c.uv,"uv_box_bounds":[c.uv[0],c.uv[1],c.uv[0]+2*(w+l),c.uv[1]+h+2*l],
            "texture_atlas_px":[TEXTURE_SIZE,TEXTURE_SIZE],
            "material":"neutral_original" if c.source=="original" else "neutral_new","bbox":{"min":c.origin,"max":[x+w,y+h,z+l]},
            "overlap_class":"unassessed" if c.source=="original" else "intentional_segment_join"})
    return rows


def main():
    ap=argparse.ArgumentParser()
    ap.add_argument("--icy-source",type=Path,required=True,help="Local source checkout at the verified Icy revision")
    ap.add_argument("--inner-feather-clearance-offset",type=float,default=DEFAULT_INNER_FEATHER_CLEARANCE_OFFSET,
                    help="Move inner secondary/covert bones 01-04 outward symmetrically in model units")
    ap.add_argument("--wing-root-spread",type=float,default=DEFAULT_WING_ROOT_SPREAD,
                    help="Move left/right wing roots outward symmetrically in model units")
    ap.add_argument("--covert-01-clearance-offset",type=float,default=DEFAULT_COVERT_01_CLEARANCE_OFFSET,
                    help="Additional symmetric outward shift of only the innermost covert feather (default: 0.5; use 0 to disable)")
    ap.add_argument("--wing-root-height-offset",type=float,default=0.0,
                    help="Move the complete wing rig vertically from the computed dorsal anchor in model units")
    ap.add_argument("--models-only", action="store_true", help="Export models without replacing historical render manifests")
    args=ap.parse_args()
    src=args.icy_source
    cases={"unicorn_small":"SmallHorseGeometry.java","pegasus_medium":"MediumHorseGeometry.java"}
    built={}
    for name,file in cases.items():
        bones,cubes=parse_icy_geometry(src/JAVA_DIR/file)
        if name.startswith("unicorn"): add_horn(bones,name)
        else:
            add_wings(bones, structural_scale=0.35, root_spread=args.wing_root_spread,
                      root_height_offset=args.wing_root_height_offset, mantle_coverts=True)
            shift_inner_feathers_outward(bones, args.inner_feather_clearance_offset)
            shift_covert_01_outward(bones, args.covert_01_clearance_offset)
        cubes=all_cubes(bones)
        pack_addon_uv(cubes)
        built[name]=(bones,cubes)
        out=ROOT/"local_development"/"models"/name
        out.mkdir(parents=True,exist_ok=True)
        (out/(name+".geo.json")).write_text(json.dumps(geo_document(name,bones,cubes),indent=2)+"\n",encoding="utf-8")
        (out/(name+".bbmodel")).write_text(json.dumps(bbmodel(name,bones,cubes),indent=2),encoding="utf-8")
        (out/("GEOMETRY_INVENTORY.json")).write_text(json.dumps(cube_inventory(cubes,bones),indent=2),encoding="utf-8")
    # Material variants intentionally share their species geometry. Emit four
    # separately named local composites so downstream tooling can select them.
    aliases={"unicorn_white":"unicorn_small","unicorn_black":"unicorn_small",
             "pegasus_white":"pegasus_medium","pegasus_black":"pegasus_medium"}
    variant_dir=ROOT/"local_development"/"composed_models"
    variant_dir.mkdir(parents=True,exist_ok=True)
    for variant,base_name in aliases.items():
        base_dir=ROOT/"local_development"/"models"/base_name
        geo=json.loads((base_dir/(base_name+".geo.json")).read_text(encoding="utf-8"))
        geo["minecraft:geometry"][0]["description"]["identifier"]=f"geometry.mythic_equines.{variant}"
        bb=json.loads((base_dir/(base_name+".bbmodel")).read_text(encoding="utf-8"))
        bb["name"]=variant; bb["model_identifier"]=variant
        for texture in bb.get("textures",[]):
            texture["path"]="../textures/neutral_diagnostic.png"
            texture["relative_path"]="../textures/neutral_diagnostic.png"
        (variant_dir/(variant+".geo.json")).write_text(json.dumps(geo,indent=2)+"\n",encoding="utf-8")
        (variant_dir/(variant+".bbmodel")).write_text(json.dumps(bb,indent=2),encoding="utf-8")
    # Keep the isolated Forge harness byte-for-byte synchronized with the
    # named GeckoLib exports so runtime collision reports cannot audit stale geometry.
    harness_geo_dir = ROOT/"local_development/forge_harness/src/main/resources/assets/mythicequineharness/geo"
    harness_geo_dir.mkdir(parents=True, exist_ok=True)
    for variant in aliases:
        (harness_geo_dir/(variant+".geo.json")).write_bytes((variant_dir/(variant+".geo.json")).read_bytes())
    horn_overlay = horn_overlay_document(built["unicorn_small"][0])
    (variant_dir/"unicorn_horn.geo.json").write_text(json.dumps(horn_overlay,indent=2)+"\n",encoding="utf-8")
    harness_geo = ROOT/"local_development/forge_harness/src/main/resources/assets/mythicequineharness/geo/unicorn_horn.geo.json"
    harness_geo.parent.mkdir(parents=True,exist_ok=True)
    harness_geo.write_text(json.dumps(horn_overlay,indent=2)+"\n",encoding="utf-8")
    (variant_dir/"VARIANT_GEOMETRY_MAP.json").write_text(json.dumps({
        "Ivory":"unicorn_white","Obsidian":"unicorn_black",
        "Celestial":"pegasus_white","Eclipse":"pegasus_black",
        "shared_geometry":{"unicorn_white":"unicorn_small","unicorn_black":"unicorn_small",
            "pegasus_white":"pegasus_medium","pegasus_black":"pegasus_medium"},
        "status":"local_only_non_redistributable_composites"},indent=2),encoding="utf-8")
    production = ROOT/"production-addon"
    wing_overlay = geo_document("pegasus_wings", built["pegasus_medium"][0], built["pegasus_medium"][1])
    geometry = wing_overlay["minecraft:geometry"][0]
    geometry["bones"] = [
        {"name": row["name"], "pivot": row["pivot"]} if row["name"] == "body" else row
        for row in geometry["bones"] if row["name"] == "body" or row["name"].startswith("wing_")
    ]
    authored = production/"src/main/geometry"
    authored.mkdir(parents=True, exist_ok=True)
    (authored/"pegasus_wings.geo.json").write_text(json.dumps(wing_overlay,indent=2)+"\n",encoding="utf-8")
    resources = production/"src/main/resources/assets/mythicequineproduction"
    (resources/"geo").mkdir(parents=True, exist_ok=True)
    (resources/"textures").mkdir(parents=True, exist_ok=True)
    (resources/"geo/mythic_horn.geo.json").write_text(json.dumps(horn_overlay,indent=2)+"\n",encoding="utf-8")
    (resources/"textures/neutral_diagnostic.png").write_bytes((ROOT/"local_development/textures/neutral_diagnostic.png").read_bytes())
    if args.models_only:
        return
    render_root=ROOT/"renders"
    renders=[]
    blender_scenes=[]
    pose_dict={"fully_open":{},"folded":{
        "wing_l_shoulder":[-5,0,-65],"wing_l_elbow":[0,0,-15],"wing_l_wrist":[5,0,-10],
        "wing_r_shoulder":[-5,0,65],"wing_r_elbow":[0,0,15],"wing_r_wrist":[5,0,10]},
        "half_open":{"wing_l_shoulder":[-3,-35,25],"wing_l_elbow":[0,-12,12],"wing_l_wrist":[0,4,-5],
        "wing_r_shoulder":[-3,35,-25],"wing_r_elbow":[0,12,-12],"wing_r_wrist":[0,-4,5]},
        "upstroke":{"wing_l_shoulder":[-8,8,58],"wing_l_elbow":[0,-5,20],"wing_l_wrist":[5,5,-12],
        "wing_r_shoulder":[-8,-8,-58],"wing_r_elbow":[0,5,-20],"wing_r_wrist":[5,-5,12]},
        "downstroke":{"wing_l_shoulder":[12,3,-48],"wing_l_elbow":[-5,10,-18],"wing_l_wrist":[-8,8,14],
        "wing_r_shoulder":[12,-3,48],"wing_r_elbow":[-5,-10,18],"wing_r_wrist":[-8,-8,-14]},
        "glide":{"wing_l_shoulder":[-3,-8,10],"wing_l_elbow":[0,-3,3],"wing_l_wrist":[2,5,5],
        "wing_r_shoulder":[-3,8,-10],"wing_r_elbow":[0,3,-3],"wing_r_wrist":[2,-5,-5]}}
    # Feather bones inherit the articulated shoulder/elbow/wrist fold. The earlier
    # per-feather counter-rotation held most feathers in the open global plane,
    # making the static fold broad and allowing the far wing to ride above the back.
    pose_file = ROOT/"validation"/"test_poses.json"
    pose_file.parent.mkdir(parents=True,exist_ok=True)
    if pose_file.is_file():
        # Keep the reviewed pose suite authoritative. Regenerating it from these
        # bootstrap defaults would silently discard later clearance corrections.
        pose_dict = json.loads(pose_file.read_text(encoding="utf-8"))
    else:
        pose_file.write_text(json.dumps(pose_dict,indent=2),encoding="utf-8")
    for model,(bones,cubes) in built.items():
        poses={"bind":{}}
        if model.startswith("pegasus"): poses.update(pose_dict)
        for pose,rot in poses.items():
            transformed=transform_cubes(bones,cubes,rot)
            views=["front","rear","left","right","top","bottom","isometric_front_left","isometric_front_right","isometric_rear_left","isometric_rear_right","isometric_elevated","isometric_lower"]
            if model.startswith("pegasus") and pose in ("fully_open","folded","half_open"):
                views += [f"turntable_{angle:03d}" for angle in range(0,360,15)]
            blender_scenes.append({"model":model,"pose":pose,"views":views,"cubes":[
                {"vertices":[[round(a,5) for a in vertex] for vertex in vertices],
                 "faces":[list(face) for face in FACE_INDEXES],
                 "material":"original" if cube.source=="original" else "mythic"}
                for cube,vertices in transformed]})
            for view in views:
                path=render_root/model/pose/f"{view}.png"
                renders.append({"model":model,"pose":pose,"camera":view,"resolution_px":"1920x1080",
                    "method":"Blender 4.5.4 Workbench studio orthographic render from generated cube geometry",
                    "geometry_sha256":hashlib.sha256((ROOT/"local_development/models"/model/(model+".geo.json")).read_bytes()).hexdigest(),
                    "path_absolute":str(path.resolve()),"path_relative":path.relative_to(ROOT).as_posix()})
    (ROOT/"reports/visual").mkdir(parents=True,exist_ok=True)
    (ROOT/"reports/visual/RENDER_MANIFEST.json").write_text(json.dumps(renders,indent=2),encoding="utf-8")
    (ROOT/"validation/blender_render_spec.json").write_text(json.dumps({"scenes":blender_scenes},indent=1),encoding="utf-8")
    print(json.dumps({k:{"bones":len(v[0]),"cubes":len(v[1]),"renders":sum(r['model']==k for r in renders)} for k,v in built.items()},indent=2))

if __name__=="__main__": main()
