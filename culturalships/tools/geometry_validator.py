#!/usr/bin/env python3
"""
Automated geometry, watertightness, UV, rigging, and passenger clearance validator
for Cultural Ships (.bbmodel + CulturalShipCatalog.java metadata).
"""

from __future__ import annotations

import json
import math
import os
import re
import sys
from pathlib import Path
from typing import Any

PX_PER_BLOCK = 16.0 / 1.3
BLOCK_PER_PX = 1.3 / 16.0

ROOT_DIR = Path(__file__).resolve().parents[1]
REPO_ROOT = ROOT_DIR.parent
BBMODEL_DIR = ROOT_DIR / "models_bbmodel"
CATALOG_JAVA = ROOT_DIR / "src/main/java/dev/arandu/culturalships/registry/CulturalShipCatalog.java"
REPORT_DIR = REPO_ROOT / "validation/naval_rework/geometry_reports"

TEXTURE_SIZES = {
    "hull": (128, 128),
    "sail": (128, 64),
}


def euler_xyz_to_matrix(rx_deg: float, ry_deg: float, rz_deg: float) -> list[list[float]]:
    """Blockbench / Mojang XYZ intrinsic/Euler rotation matching bbmodel_exporter."""
    rx = math.radians(rx_deg)
    ry = math.radians(ry_deg)
    rz = math.radians(rz_deg)
    cx, sx = math.cos(rx), math.sin(rx)
    cy, sy = math.cos(ry), math.sin(ry)
    cz, sz = math.cos(rz), math.sin(rz)

    # R = Rz * Ry * Rx (standard XYZ local -> parent)
    return [
        [cy * cz, sx * sy * cz - cx * sz, cx * sy * cz + sx * sz],
        [cy * sz, sx * sy * sz + cx * cz, cx * sy * sz - sx * cz],
        [-sy, sx * cy, cx * cy],
    ]


def mat_vec(m: list[list[float]], v: tuple[float, float, float]) -> tuple[float, float, float]:
    return (
        m[0][0] * v[0] + m[0][1] * v[1] + m[0][2] * v[2],
        m[1][0] * v[0] + m[1][1] * v[1] + m[1][2] * v[2],
        m[2][0] * v[0] + m[2][1] * v[1] + m[2][2] * v[2],
    )


def mat_mul(a: list[list[float]], b: list[list[float]]) -> list[list[float]]:
    out = [[0.0] * 3 for _ in range(3)]
    for i in range(3):
        for j in range(3):
            out[i][j] = a[i][0] * b[0][j] + a[i][1] * b[1][j] + a[i][2] * b[2][j]
    return out


class TransformNode:
    def __init__(self, origin: tuple[float, float, float], rot: tuple[float, float, float]):
        self.origin = origin
        self.rot = rot
        self.mat = euler_xyz_to_matrix(*rot)

    def apply(self, pt: tuple[float, float, float]) -> tuple[float, float, float]:
        # Blockbench point relative to pivot origin
        rel = (pt[0] - self.origin[0], pt[1] - self.origin[1], pt[2] - self.origin[2])
        r = mat_vec(self.mat, rel)
        return (r[0] + self.origin[0], r[1] + self.origin[1], r[2] + self.origin[2])

    def unapply(self, pt: tuple[float, float, float]) -> tuple[float, float, float]:
        # Invert orthogonal rotation: M^T * (pt - origin) + origin
        rel = (pt[0] - self.origin[0], pt[1] - self.origin[1], pt[2] - self.origin[2])
        mt = [
            [self.mat[0][0], self.mat[1][0], self.mat[2][0]],
            [self.mat[0][1], self.mat[1][1], self.mat[2][1]],
            [self.mat[0][2], self.mat[1][2], self.mat[2][2]],
        ]
        r = mat_vec(mt, rel)
        return (r[0] + self.origin[0], r[1] + self.origin[1], r[2] + self.origin[2])


def build_group_map(bb: dict[str, Any]) -> tuple[dict[str, list[TransformNode]], set[str]]:
    """Map element UUID -> stack of ancestor (origin, rotation) transforms in Y-up bbmodel coords, plus sail UUIDs."""
    parents: dict[str, list[TransformNode]] = {}
    sail_uuids: set[str] = set()

    def walk(nodes: list[Any], chain: list[TransformNode], in_sail: bool) -> None:
        for item in nodes:
            if isinstance(item, str):
                parents[item] = list(chain)
                if in_sail:
                    sail_uuids.add(item)
            elif isinstance(item, dict):
                gname = item.get("name", "")
                orig = tuple(float(x) for x in item.get("origin", [0, 0, 0]))
                rot = tuple(float(x) for x in item.get("rotation", [0, 0, 0]))
                node = TransformNode(orig, rot)
                children = item.get("children", [])
                walk(children, chain + [node], in_sail or gname == "sail_root")

    walk(bb.get("outliner", []), [], False)
    return parents, sail_uuids


def element_world_obb(el: dict[str, Any], chain: list[TransformNode]) -> dict[str, Any]:
    """Compute exact 8 corners + AABB + oriented face centers of a .bbmodel cube in Y-up bbmodel space."""
    f = [float(x) for x in el["from"]]
    t = [float(x) for x in el["to"]]
    orig = tuple(float(x) for x in el.get("origin", [0, 0, 0]))
    rot = tuple(float(x) for x in el.get("rotation", [0, 0, 0]))
    self_node = TransformNode(orig, rot)

    local_corners = [
        (x, y, z)
        for x in (f[0], t[0])
        for y in (f[1], t[1])
        for z in (f[2], t[2])
    ]

    # Note: in bbmodel format, group rotations transform element corners around group's origin,
    # applied from innermost group outward (same hierarchical TransformNode order).
    # First cube's own rotation around cube's origin, then inner->outer groups.
    full_chain = [self_node] + list(reversed(chain))

    world_corners = []
    for c in local_corners:
        p = c
        for node in full_chain:
            p = node.apply(p)
        world_corners.append(p)

    xs = [c[0] for c in world_corners]
    ys = [c[1] for c in world_corners]
    zs = [c[2] for c in world_corners]

    # Fore face = min X corners (indices 0..3 since x runs over f[0] first), Aft face = max X corners (indices 4..7)
    fore_corners = world_corners[:4]
    aft_corners = world_corners[4:]

    return {
        "name": el.get("name", ""),
        "from": f,
        "to": t,
        "dims": (t[0] - f[0], t[1] - f[1], t[2] - f[2]),
        "rot": rot,
        "chain_depth": len(chain),
        "full_chain": full_chain,
        "corners": world_corners,
        "fore_corners": fore_corners,
        "aft_corners": aft_corners,
        "aabb": (min(xs), min(ys), min(zs), max(xs), max(ys), max(zs)),
        "uv_offset": tuple(el.get("uv_offset", [0, 0])),
    }


def distance_point_to_solid_obb(pt: tuple[float, float, float], obb: dict[str, Any]) -> float:
    """Exact 3D distance from a world point to a solid oriented box volume (0.0 if inside)."""
    p = pt
    for node in reversed(obb["full_chain"]):
        p = node.unapply(p)
    f, t = obb["from"], obb["to"]
    dx = max(0.0, f[0] - p[0], p[0] - t[0])
    dy = max(0.0, f[1] - p[1], p[1] - t[1])
    dz = max(0.0, f[2] - p[2], p[2] - t[2])
    return math.sqrt(dx * dx + dy * dy + dz * dz)


def cross_section_at_fraction(obb: dict[str, Any], u: float) -> list[tuple[float, float, float]]:
    """Transform the 4 corners of cross-section slice u in [0=fore, 1=aft] into world coords."""
    f, t = obb["from"], obb["to"]
    x = f[0] + u * (t[0] - f[0])
    pts = []
    for y in (f[1], t[1]):
        for z in (f[2], t[2]):
            p = (x, y, z)
            for node in obb["full_chain"]:
                p = node.apply(p)
            pts.append(p)
    return pts


def segment_distance_point_to_quad_aabb(p: tuple[float, float, float], quad: list[tuple[float, float, float]]) -> float:
    """Fast tight distance bound from point p to the bounding rectangle / plane of 4 corners."""
    # Exact projection onto quad plane + triangle pair would be even tighter, let's do exact min point-to-triangle!
    def pt_tri(pt, a, b, c):
        # Compute barycentric clamp distance in 3D (standard Ericson closestPtPointTriangle)
        ab = (b[0] - a[0], b[1] - a[1], b[2] - a[2])
        ac = (c[0] - a[0], c[1] - a[1], c[2] - a[2])
        ap = (pt[0] - a[0], pt[1] - a[1], pt[2] - a[2])
        d1 = ab[0]*ap[0] + ab[1]*ap[1] + ab[2]*ap[2]
        d2 = ac[0]*ap[0] + ac[1]*ap[1] + ac[2]*ap[2]
        if d1 <= 0.0 and d2 <= 0.0:
            closest = a
        else:
            bp = (pt[0] - b[0], pt[1] - b[1], pt[2] - b[2])
            d3 = ab[0]*bp[0] + ab[1]*bp[1] + ab[2]*bp[2]
            d4 = ac[0]*bp[0] + ac[1]*bp[1] + ac[2]*bp[2]
            if d3 >= 0.0 and d4 <= d3:
                closest = b
            else:
                vc = d1*d4 - d3*d2
                if vc <= 0.0 and d1 >= 0.0 and d3 <= 0.0:
                    v = d1 / (d1 - d3)
                    closest = (a[0] + v*ab[0], a[1] + v*ab[1], a[2] + v*ab[2])
                else:
                    cp = (pt[0] - c[0], pt[1] - c[1], pt[2] - c[2])
                    d5 = ab[0]*cp[0] + ab[1]*cp[1] + ab[2]*cp[2]
                    d6 = ac[0]*cp[0] + ac[1]*cp[1] + ac[2]*cp[2]
                    if d6 >= 0.0 and d5 <= d6:
                        closest = c
                    else:
                        vb = d5*d2 - d1*d6
                        if vb <= 0.0 and d2 >= 0.0 and d6 <= 0.0:
                            w = d2 / (d2 - d6)
                            closest = (a[0] + w*ac[0], a[1] + w*ac[1], a[2] + w*ac[2])
                        else:
                            va = d3*d6 - d5*d4
                            if va <= 0.0 and (d4 - d3) >= 0.0 and (d5 - d6) >= 0.0:
                                w = (d4 - d3) / ((d4 - d3) + (d5 - d6))
                                closest = (b[0] + w*(c[0]-b[0]), b[1] + w*(c[1]-b[1]), b[2] + w*(c[2]-b[2]))
                            else:
                                denom = 1.0 / (va + vb + vc)
                                v = vb * denom
                                w = vc * denom
                                closest = (a[0] + ab[0]*v + ac[0]*w, a[1] + ab[1]*v + ac[1]*w, a[2] + ab[2]*v + ac[2]*w)
        return math.sqrt((pt[0]-closest[0])**2 + (pt[1]-closest[1])**2 + (pt[2]-closest[2])**2)

    # Quad vertices are in cartesian loop (y in 0..1, z in 0..1): 0=(f,f), 1=(f,t), 2=(t,f), 3=(t,t)
    d1 = pt_tri(p, quad[0], quad[1], quad[2])
    d2 = pt_tri(p, quad[1], quad[3], quad[2])
    return min(d1, d2)


def aabb_distance(a: tuple[float, float, float, float, float, float],
                  b: tuple[float, float, float, float, float, float]) -> tuple[float, float, float, float]:
    """Return (dx, dy, dz, euclidean) gap between two AABBs (0 if overlapping on axis)."""
    dx = max(0.0, a[0] - b[3], b[0] - a[3])
    dy = max(0.0, a[1] - b[4], b[1] - a[4])
    dz = max(0.0, a[2] - b[5], b[2] - a[5])
    return dx, dy, dz, math.sqrt(dx * dx + dy * dy + dz * dz)


def parse_catalog_runtime_metadata() -> dict[str, dict[str, Any]]:
    """Parse renderPoseHeight, entityHeight, propulsion, canoe/sailing/armed seats from CulturalShipCatalog.java."""
    text = CATALOG_JAVA.read_text(encoding="utf-8")
    entries: dict[str, dict[str, Any]] = {}
    # Match register(custom( ... )); blocks
    pattern = re.compile(r'register\(custom\((.*?)\)\);', re.DOTALL)
    for m in pattern.finditer(text):
        block = m.group(1)
        id_m = re.search(r'"([a-z0-9_]+)"', block)
        if not id_m:
            continue
        vid = id_m.group(1)
        # Extract floats cleanly around renderPoseHeight
        nums = re.findall(r'HullProfileType\.[A-Z_]+,\s*PropulsionKind\.([A-Z_]+),\s*'
                          r'([0-9.]+)F,\s*([0-9.]+)F,\s*([0-9.]+),\s*([0-9.]+),\s*'
                          r'([0-9]+),\s*([0-9.]+)F,\s*([0-9.]+)F,\s*([0-9.]+)F,\s*([0-9.]+)F,\s*'
                          r'([0-9.]+)F,\s*([0-9.]+)F,\s*([0-9.]+)F,\s*([0-9.]+)F', block)
        propulsion = "OAR"
        entity_height = 1.25
        render_pose_height = 2.95
        if nums:
            g = nums[0]
            propulsion = g[0]
            entity_height = float(g[2])
            render_pose_height = float(g[13])

        seats = []
        cm = re.search(r'canoeSeats\((\d+),\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F\)', block)
        if cm:
            cnt, span, sy, sh = int(cm.group(1)), float(cm.group(2)), float(cm.group(3)), float(cm.group(4))
            seats.append({"mode": "canoeSeats", "count": cnt, "seatY": sy, "sideH": sh, "span": span})
        sm = re.search(r'sailingCrewSeats\((\d+),\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F\)', block)
        if sm:
            cnt, vs, vb, sy, sh = int(sm.group(1)), float(sm.group(2)), float(sm.group(3)), float(sm.group(4)), float(sm.group(5))
            seats.append({"mode": "sailingCrewSeats", "count": cnt, "seatY": sy, "sideH": sh, "vStern": vs, "vBow": vb})
        am = re.search(r'armedSeats\((\d+),\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*([-0-9.]+)F,\s*(\d+)\)', block)
        if am:
            cnt, vs, vb, mdy, qdy, sh, cps = int(am.group(1)), float(am.group(2)), float(am.group(3)), float(am.group(4)), float(am.group(5)), float(am.group(6)), int(am.group(7))
            seats.append({"mode": "armedSeats", "count": cnt, "seatY": mdy, "driverSeatY": qdy, "sideH": sh, "vStern": vs, "vBow": vb, "cannonsPerSide": cps})

        entries[vid] = {
            "propulsion": propulsion,
            "entityHeight": entity_height,
            "renderPoseHeight": render_pose_height,
            "seats": seats,
        }
    return entries


def validate_hull_bbmodel(bb_path: Path, runtime_meta: dict[str, Any] | None) -> tuple[dict[str, Any], dict[str, Any] | None]:
    data = json.loads(bb_path.read_text(encoding="utf-8"))
    vid = bb_path.stem
    parents, sail_uuids = build_group_map(data)
    elements = data.get("elements", [])
    res_w = int(data.get("resolution", {}).get("width", 128))
    res_h = int(data.get("resolution", {}).get("height", 128))

    obbs = []
    sail_elements = []
    uv_errors = []
    degeneracy_errors = []

    for el in elements:
        uuid = el.get("uuid", "")
        if uuid in sail_uuids:
            sail_elements.append(el)
            continue
        chain = parents.get(uuid, [])
        obb = element_world_obb(el, chain)
        obbs.append(obb)

        dx, dy, dz = obb["dims"]
        if any(math.isnan(v) or math.isinf(v) for v in obb["aabb"]):
            degeneracy_errors.append(f"NaN/Inf in {obb['name']}")
        if dx < 0.04 or dy < 0.04 or dz < 0.04:
            degeneracy_errors.append(f"Thin/degenerate cube {obb['name']}: dims=({dx:.3f},{dy:.3f},{dz:.3f})")

        # Mirror Forge CubeListBuilder / naval_generator UV box footprint
        u, v = obb["uv_offset"]
        w, h, d = math.floor(dx), math.floor(dy), math.floor(dz)
        if u < 0 or v < 0 or u + 2 * (d + w) > res_w or v + (d + h) > res_h:
            uv_errors.append(f"{obb['name']} UV ({u},{v}) size ({w},{h},{d}) exceeds {res_w}x{res_h}")

    # Station continuity analysis on side strakes and gunwales
    port_groups: dict[int, dict[int, dict]] = {}
    stbd_groups: dict[int, dict[int, dict]] = {}
    gunwale_p: dict[int, dict] = {}
    gunwale_s: dict[int, dict] = {}
    floor_parts: dict[int, dict] = {}
    bottom_parts: dict[int, dict[int, dict]] = {}
    bilge_p: dict[int, dict] = {}
    bilge_s: dict[int, dict] = {}
    stems: list[dict] = []
    oars: list[dict] = []
    shields: list[dict] = []
    canopies: list[dict] = []
    masts: list[dict] = []

    for obb in obbs:
        name = obb["name"]
        m = re.match(r"^(port|stbd)_(\d+)_(\d+)$", name)
        if m:
            side, st, sidx = m.group(1), int(m.group(2)), int(m.group(3))
            tbl = port_groups if side == "port" else stbd_groups
            tbl.setdefault(st, {})[sidx] = obb
            continue
        m = re.match(r"^bottom_(\d+)_(\d+)$", name)
        if m:
            bottom_parts.setdefault(int(m.group(1)), {})[int(m.group(2))] = obb
            continue
        m = re.match(r"^gunwale_(p|s)_(\d+)$", name)
        if m:
            (gunwale_p if m.group(1) == "p" else gunwale_s)[int(m.group(2))] = obb
            continue
        m = re.match(r"^floor_(\d+)$", name)
        if m:
            floor_parts[int(m.group(1))] = obb
            continue
        m = re.match(r"^bilge_(p|s)_(\d+)$", name)
        if m:
            (bilge_p if m.group(1) == "p" else bilge_s)[int(m.group(2))] = obb
            continue
        if any(k in name for k in ("stem", "cutwater", "transom", "dragon", "serpent", "prow", "stern")):
            stems.append(obb)
        if name.startswith(("oar_", "paddle_", "steer_")):
            oars.append(obb)
        if "shield" in name:
            shields.append(obb)
        if any(k in name for k in ("roof", "canopy", "awning", "arch", "thatch", "ridge")):
            canopies.append(obb)
        if "mast" in name and "stay" not in name and "yard" not in name:
            masts.append(obb)

    seam_gaps = []
    max_seam_gap = 0.0

    def check_series_continuity(
        series_map: dict[int, dict],
        label: str,
        extra_neighbors: dict[int, list[dict]] | None = None,
    ) -> None:
        nonlocal max_seam_gap
        keys = sorted(series_map.keys())
        for a, b in zip(keys, keys[1:]):
            ca = series_map[a]
            cb = series_map[b]
            pool_b = [cb] + (extra_neighbors.get(b, []) if extra_neighbors else [])
            pool_a = [ca] + (extra_neighbors.get(a, []) if extra_neighbors else [])
            # Check that across station boundary, full strake cross-section seals into neighbor station's shell pool
            best_ab = min(
                max(min(distance_point_to_solid_obb(pt, nb) for nb in pool_b) for pt in cross_section_at_fraction(ca, u))
                for u in (0.55, 0.65, 0.75, 0.82, 0.88, 0.94, 1.0)
            )
            best_ba = min(
                max(min(distance_point_to_solid_obb(pt, na) for na in pool_a) for pt in cross_section_at_fraction(cb, u))
                for u in (0.0, 0.06, 0.12, 0.18, 0.25, 0.35, 0.45)
            )
            gap = max(best_ab, best_ba)
            if gap > max_seam_gap:
                max_seam_gap = gap
            if gap > 0.35:
                seam_gaps.append(f"{label} {a}->{b}: seam_gap={gap:.3f}px")

    max_strake_idx = max([max(v.keys()) for v in port_groups.values()], default=-1)
    for s_idx in range(max_strake_idx + 1):
        p_extra = {st: [v for idx, v in port_groups[st].items() if idx != s_idx] + ([gunwale_p[st]] if st in gunwale_p else []) for st in port_groups}
        s_extra = {st: [v for idx, v in stbd_groups[st].items() if idx != s_idx] + ([gunwale_s[st]] if st in gunwale_s else []) for st in stbd_groups}
        check_series_continuity({st: port_groups[st][s_idx] for st in port_groups if s_idx in port_groups[st]}, f"port_strake_{s_idx}", p_extra)
        check_series_continuity({st: stbd_groups[st][s_idx] for st in stbd_groups if s_idx in stbd_groups[st]}, f"stbd_strake_{s_idx}", s_extra)

    check_series_continuity(gunwale_p, "gunwale_p")
    check_series_continuity(gunwale_s, "gunwale_s")
    check_series_continuity(floor_parts, "floor")
    if bottom_parts:
        st_keys = sorted(bottom_parts.keys())
        for a, b in zip(st_keys, st_keys[1:]):
            planks_a = list(bottom_parts[a].values())
            planks_b = list(bottom_parts[b].values())
            # Narrower floor slice at the station boundary seals into wider station floor planks
            gap_ab = min(
                max(min(distance_point_to_solid_obb(pt, pb) for pb in planks_b) for pt in cross_section_at_fraction(planks_a[0], u))
                for u in (0.65, 0.78, 0.88, 0.96, 1.0)
            )
            gap_ba = min(
                max(min(distance_point_to_solid_obb(pt, pa) for pa in planks_a) for pt in cross_section_at_fraction(planks_b[0], u))
                for u in (0.0, 0.04, 0.12, 0.22, 0.35)
            )
            gap_b = min(gap_ab, gap_ba)
            if gap_b > max_seam_gap:
                max_seam_gap = gap_b
            if gap_b > 0.35:
                seam_gaps.append(f"bottom_planks {a}->{b}: seam_gap={gap_b:.3f}px")

    # Vertical abutment check: gunwale vs top strake, top strake vs lower strakes, bottom strake vs floor/bilge
    vertical_gaps = []
    for st, strakes in sorted(port_groups.items()):
        ordered = [strakes[k] for k in sorted(strakes.keys())]
        for hi, lo in zip(ordered, ordered[1:]):
            # Remember bbmodel Y-up: hi has larger Y than lo
            _, dy, dz, _ = aabb_distance(hi["aabb"], lo["aabb"])
            if max(dy, dz) > 0.25:
                vertical_gaps.append(f"port_{st} strake gap dy={dy:.3f} dz={dz:.3f}")
        if st in gunwale_p and ordered:
            _, dy, dz, _ = aabb_distance(gunwale_p[st]["aabb"], ordered[0]["aabb"])
            if max(dy, dz) > 0.25:
                vertical_gaps.append(f"gunwale_p_{st} -> strake0 gap dy={dy:.3f} dz={dz:.3f}")

    # Bow/Stern terminal convergence check
    bow_stern_issues = []
    if port_groups:
        st_min = min(port_groups.keys())
        st_max = max(port_groups.keys())
        for label, st_idx, use_fore in (("bow", st_min, True), ("stern", st_max, False)):
            if st_idx in port_groups and 0 in port_groups[st_idx]:
                obb_p = port_groups[st_idx][0]
                corners = obb_p["fore_corners"] if use_fore else obb_p["aft_corners"]
                # Distance to symmetry center (z = 0) or nearest stem/transom cube
                z_edge = min(abs(c[2]) for c in corners)
                stem_overlap = any(aabb_distance(obb_p["aabb"], s["aabb"])[3] <= 0.20 for s in stems)
                if z_edge > 0.35 and not stem_overlap:
                    bow_stern_issues.append(f"{label} strake z_min={z_edge:.2f}px does not reach z=0 or overlap stem/transom")

    # Shield vs oar proximity collision check
    shield_oar_collisions = []
    for sh in shields:
        for oar in oars:
            if aabb_distance(sh["aabb"], oar["aabb"])[3] < 0.05:
                shield_oar_collisions.append(f"{sh['name']} overlaps {oar['name']}")

    # Passenger headroom / canopy clearance check
    clearance_issues = []
    if runtime_meta and runtime_meta.get("seats"):
        render_h = runtime_meta["renderPoseHeight"]
        ent_h = runtime_meta["entityHeight"]
        # World Y above ship.getY() where model Y-up value ym sits:
        # In Forge Y-down: model_yd = -ym, worldY = renderPoseHeight - 1.3*(24 - ym)/16.0
        def bb_y_to_world(ym: float) -> float:
            return render_h - 1.3 * (24.0 - ym) / 16.0

        def world_to_bb_y(wy: float) -> float:
            return 24.0 - (render_h - wy) * (16.0 / 1.3)

        hull_min_y_bb = min(o["aabb"][1] for o in obbs)
        roof_obs = [c for c in canopies if any(k in c["name"] for k in ("roof", "awning", "thatch", "ridge", "canopy"))]

        for sinfo in runtime_meta["seats"]:
            seat_y = sinfo["seatY"]
            rider_world_y = ent_h - 0.35 + seat_y
            # Note: Seated rider torso+head sits ~0.35b lower with sitting villager mixin + bent legs (~1.42b above seat_y)
            # Flag if canopy underside leaves < 1.55 blocks above rider's seat attachment point!
            if roof_obs:
                lowest_roof_bb_y = min(c["aabb"][1] for c in roof_obs)
                roof_world_y = bb_y_to_world(lowest_roof_bb_y)
                headroom_blocks = roof_world_y - rider_world_y
                if headroom_blocks < 1.65:
                    clearance_issues.append(
                        f"Low canopy headroom: {headroom_blocks:.2f}b (< 1.65b threshold; "
                        f"rider_y={rider_world_y:.2f} roof_y={roof_world_y:.2f})"
                    )
                if rider_world_y < bb_y_to_world(hull_min_y_bb):
                    clearance_issues.append(f"Seat below keel: rider_y={rider_world_y:.2f}")

    hull_rep = {
        "vessel": vid,
        "element_count": len(obbs),
        "max_seam_gap_px": round(max_seam_gap, 4),
        "seam_gaps_count": len(seam_gaps),
        "seam_gaps_sample": seam_gaps[:8],
        "vertical_gaps_count": len(vertical_gaps),
        "vertical_gaps_sample": vertical_gaps[:8],
        "bow_stern_issues": bow_stern_issues,
        "uv_errors": uv_errors,
        "degeneracy_errors": degeneracy_errors,
        "shield_oar_collisions": shield_oar_collisions,
        "clearance_issues": clearance_issues,
        "passed": (
            max_seam_gap <= 0.35
            and len(vertical_gaps) == 0
            and len(bow_stern_issues) == 0
            and len(uv_errors) == 0
            and len(degeneracy_errors) == 0
            and len(shield_oar_collisions) == 0
            and len(clearance_issues) == 0
        ),
    }
    sail_rep = validate_sail_elements(f"{vid}_sail", sail_elements, parents) if sail_elements else None
    return hull_rep, sail_rep


def validate_sail_elements(vid: str, elements: list[dict[str, Any]], parents: dict[str, list[TransformNode]]) -> dict[str, Any]:
    res_w, res_h = 128, 64
    uv_errors = []
    panel_count = 0
    rotated_panel_count = 0
    thick_stair_panels = 0
    for el in elements:
        obb = element_world_obb(el, parents.get(el.get("uuid", ""), []))
        u, v = obb["uv_offset"]
        dx, dy, dz = obb["dims"]
        w, h, d = math.floor(dx), math.floor(dy), math.floor(dz)
        if u < 0 or v < 0 or u + 2 * (d + w) > res_w or v + (d + h) > res_h:
            uv_errors.append(f"{obb['name']} UV ({u},{v}) size ({w},{h},{d}) exceeds {res_w}x{res_h}")
        name = obb["name"]
        if any(k in name for k in ("s1_", "s2_", "s3_", "s4_", "top_", "gs", "gtop_", "jib_")) and "rp" not in name and "rs" not in name and "furled" not in name and "luff" not in name and "leech" not in name:
            panel_count += 1
            chain = parents.get(el.get("uuid", ""), [])
            has_rot = any(abs(r) > 0.5 for r in obb["rot"]) or any(
                any(abs(gr) > 0.5 for gr in n.rot) for n in chain
            )
            if has_rot:
                rotated_panel_count += 1
            elif dx > 1.5 and dy > 1.5 and dz > 1.5:
                thick_stair_panels += 1

    sail_issues = []
    if panel_count > 0 and rotated_panel_count == 0:
        sail_issues.append(f"Flat unrotated sail panels ({panel_count} panels, 0 cambered/rotated)")
    if thick_stair_panels > 0:
        sail_issues.append(f"{thick_stair_panels} unrotated thick stair-step sail blocks")

    return {
        "sail_file": vid,
        "panel_count": panel_count,
        "rotated_panel_count": rotated_panel_count,
        "sail_issues": sail_issues,
        "uv_errors": uv_errors,
        "passed": len(uv_errors) == 0 and len(sail_issues) == 0,
    }


def validate_sail_bbmodel(bb_path: Path) -> dict[str, Any]:
    data = json.loads(bb_path.read_text(encoding="utf-8"))
    parents, _ = build_group_map(data)
    return validate_sail_elements(bb_path.stem, data.get("elements", []), parents)


def main() -> int:
    REPORT_DIR.mkdir(parents=True, exist_ok=True)
    tag = sys.argv[1] if len(sys.argv) > 1 else "current"
    runtime_catalog = parse_catalog_runtime_metadata()

    hull_reports = []
    sail_reports = []

    for bb in sorted(BBMODEL_DIR.rglob("*.bbmodel")):
        if bb.stem.endswith("_sail"):
            sail_reports.append(validate_sail_bbmodel(bb))
        else:
            meta = runtime_catalog.get(bb.stem)
            hrep, srep = validate_hull_bbmodel(bb, meta)
            hull_reports.append(hrep)
            if srep is not None:
                sail_reports.append(srep)

    hull_passed = sum(1 for r in hull_reports if r["passed"])
    sail_passed = sum(1 for r in sail_reports if r["passed"])
    report = {
        "tag": tag,
        "hull_total": len(hull_reports),
        "hull_passed": hull_passed,
        "sail_total": len(sail_reports),
        "sail_passed": sail_passed,
        "hulls": hull_reports,
        "sails": sail_reports,
    }
    out_json = REPORT_DIR / f"{tag}_report.json"
    out_json.write_text(json.dumps(report, indent=2), encoding="utf-8")

    lines = [
        f"# Geometry Validation Report ({tag})",
        f"- Hulls Passed: {hull_passed}/{len(hull_reports)}",
        f"- Sails Passed: {sail_passed}/{len(sail_reports)}",
        "",
        "## Hull Summary",
    ]
    for r in hull_reports:
        status = "PASS" if r["passed"] else "FAIL"
        lines.append(
            f"- **{r['vessel']}** [{status}] max_seam_gap={r['max_seam_gap_px']}px "
            f"seam_gaps={r['seam_gaps_count']} vert_gaps={r['vertical_gaps_count']} "
            f"bow_stern={len(r['bow_stern_issues'])} clearance={len(r['clearance_issues'])} uv={len(r['uv_errors'])}"
        )
        for sample in (r["seam_gaps_sample"][:2] + r["bow_stern_issues"][:2] + r["clearance_issues"][:2] + r["shield_oar_collisions"][:2]):
            lines.append(f"  - {sample}")
    lines.append("")
    lines.append("## Sail Summary")
    for s in sail_reports:
        status = "PASS" if s["passed"] else "FAIL"
        lines.append(f"- **{s['sail_file']}** [{status}] panels={s['panel_count']} rotated={s['rotated_panel_count']} issues={s['sail_issues']}")

    (REPORT_DIR / f"{tag}_report.md").write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"[Validator:{tag}] Hulls={hull_passed}/{len(hull_reports)} Sails={sail_passed}/{len(sail_reports)} -> {out_json}")
    return 0 if (hull_passed == len(hull_reports) and sail_passed == len(sail_reports)) else 1


if __name__ == "__main__":
    raise SystemExit(main())
