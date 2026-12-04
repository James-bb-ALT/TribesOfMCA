#!/usr/bin/env python3
"""Validate mirrored Pegasus wing hierarchy and cuboid geometry at bind pose."""
from __future__ import annotations

import hashlib
import argparse
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MODEL = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
REPORT = ROOT / "reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json"
TOLERANCE = 1e-5


def close(a: float, b: float) -> bool:
    return abs(a - b) <= TOLERANCE


def reflected_cube_matches(left: dict, right: dict) -> bool:
    lo, ls = left["origin"], left["size"]
    ro, rs = right["origin"], right["size"]
    lp = left.get("pivot", [0, 0, 0])
    rp = right.get("pivot", [0, 0, 0])
    lr = left.get("rotation", [0, 0, 0])
    rr = right.get("rotation", [0, 0, 0])
    expected_origin = [-lo[0] - ls[0], lo[1], lo[2]]
    expected_pivot = [-lp[0], lp[1], lp[2]]
    expected_rotation = [lr[0], -lr[1], -lr[2]]
    return (
        all(close(a, b) for a, b in zip(ro, expected_origin))
        and all(close(a, b) for a, b in zip(rs, ls))
        and all(close(a, b) for a, b in zip(rp, expected_pivot))
        and all(close(a, b) for a, b in zip(rr, expected_rotation))
        and close(float(left.get("inflate", 0)), float(right.get("inflate", 0)))
    )


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--model", type=Path, default=MODEL)
    parser.add_argument("--output", type=Path, default=REPORT)
    args = parser.parse_args()
    model_path = args.model.resolve()
    report_path = args.output.resolve()
    raw = model_path.read_bytes()
    model = json.loads(raw)
    bones = model["minecraft:geometry"][0]["bones"]
    by_name = {bone["name"]: bone for bone in bones}
    left_names = sorted(name for name in by_name if name.startswith("wing_l_"))
    errors = []
    cube_pairs = 0
    for left_name in left_names:
        right_name = left_name.replace("wing_l_", "wing_r_", 1)
        left, right = by_name[left_name], by_name.get(right_name)
        if right is None:
            errors.append({"left_bone": left_name, "error": "missing mirrored right bone"})
            continue
        left_parent = left.get("parent", "")
        right_parent = right.get("parent", "")
        expected_parent = left_parent.replace("wing_l_", "wing_r_", 1) if left_parent.startswith("wing_l_") else left_parent
        if right_parent != expected_parent:
            errors.append({"left_bone": left_name, "right_bone": right_name, "error": "parent hierarchy is not mirrored"})
        lp, rp = left.get("pivot", [0, 0, 0]), right.get("pivot", [0, 0, 0])
        if not all(close(a, b) for a, b in zip(rp, [-lp[0], lp[1], lp[2]])):
            errors.append({"left_bone": left_name, "right_bone": right_name, "error": "bone pivots are not mirrored"})
        lr, rr = left.get("rotation", [0, 0, 0]), right.get("rotation", [0, 0, 0])
        if not all(close(a, b) for a, b in zip(rr, [lr[0], -lr[1], -lr[2]])):
            errors.append({"left_bone": left_name, "right_bone": right_name, "error": "bind rotations are not mirrored"})
        left_cubes, right_cubes = left.get("cubes", []), right.get("cubes", [])
        if len(left_cubes) != len(right_cubes):
            errors.append({"left_bone": left_name, "right_bone": right_name, "error": "cuboid counts differ"})
            continue
        for index, (left_cube, right_cube) in enumerate(zip(left_cubes, right_cubes)):
            cube_pairs += 1
            if not reflected_cube_matches(left_cube, right_cube):
                errors.append({"left_bone": left_name, "right_bone": right_name,
                               "cube_index": index, "error": "cuboid bounds, pivot or rotation differ after X reflection"})

    paired_right = {name.replace("wing_l_", "wing_r_", 1) for name in left_names}
    extra_right = sorted(name for name in by_name if name.startswith("wing_r_") and name not in paired_right)
    errors.extend({"right_bone": name, "error": "unpaired right bone"} for name in extra_right)
    result = {
        "status": "PASS" if left_names and not errors else "FAIL",
        "scope": "Pegasus wing hierarchies and bind-pose cuboid geometry reflected across X=0; excludes original body symmetry and animated local-axis interpolation.",
        "model": model_path.relative_to(ROOT).as_posix(),
        "geometry_sha256": hashlib.sha256(raw).hexdigest(),
        "tolerance": TOLERANCE,
        "left_bone_pairs_checked": len(left_names),
        "cuboid_pairs_checked": cube_pairs,
        "errors": errors,
    }
    report_path.parent.mkdir(parents=True, exist_ok=True)
    report_path.write_text(json.dumps(result, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"status": result["status"], "bone_pairs": len(left_names),
                      "cuboid_pairs": cube_pairs, "errors": len(errors),
                      "report": report_path.relative_to(ROOT).as_posix()}, indent=2))
    if errors:
        raise SystemExit(1)


if __name__ == "__main__":
    main()
