#!/usr/bin/env python3
"""Static clearance trial for shifting the complete Pegasus wing rig along one model axis."""
from __future__ import annotations

import argparse
import json
from pathlib import Path

import validate_equipment_clearance as audit
import build_models as bm
import finalize_reports as fr

ROOT = Path(__file__).resolve().parents[1]


def shift_wing_axis(bones, cubes, axis, delta):
    component = {"x": 0, "y": 1, "z": 2}[axis]
    for name, bone in bones.items():
        if name.startswith("wing_"):
            bone.pivot[component] += delta
    for cube in cubes:
        if cube.bone.startswith("wing_"):
            cube.origin[component] += delta
            cube.pivot[component] += delta


def shift_root_feathers_outward(bones, cubes, distance):
    """Move only inner secondaries/coverts away from the saddle on each side."""
    selected = {name for name in bones
                if name.startswith(("wing_l_secondary_0", "wing_r_secondary_0",
                                    "wing_l_covert_0", "wing_r_covert_0"))
                and name.rsplit("_", 1)[-1].isdigit()
                and int(name.rsplit("_", 1)[-1]) <= 4}
    for name in selected:
        direction = 1 if name.startswith("wing_l_") else -1
        delta = direction * distance
        bones[name].pivot[0] += delta
        for cube in cubes:
            if cube.bone == name:
                cube.origin[0] += delta
                cube.pivot[0] += delta


def count_contact(a_rows, b_rows):
    return sum(1 for ac, av in a_rows for bc, bv in b_rows
               if ac.bone.startswith("wing_") and audit.broad_overlap(av, bv) and fr.sat_intersect(av, bv))


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--axis", choices=("x", "y", "z"), default="z")
    parser.add_argument("--root-feathers-outward", action="store_true",
                        help="move only secondaries 01-04 and coverts 01-04 laterally outward")
    parser.add_argument("--offsets", type=float, nargs="+", default=[0, -1, -2, -3])
    args = parser.parse_args()
    model_path = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
    static = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    src_root = args.icy_source.resolve() / audit.JAVA
    equipment = {}
    for name, filename in (("medium_armor", "MediumArmorGeometry.java"),
                           ("medium_saddle", "MediumSaddleGeometry.java")):
        # Each equipment hierarchy is parsed independently because its pose keys
        # are the exact original Icy bone names. Preserve CubeDeformation.
        bones, raw = bm.parse_icy_geometry(src_root / filename, require_body=False)
        equipment[name] = (bones, audit.inflate_equipment(raw))
    direction = {"x":{"negative":"horse left","positive":"horse right"},
                 "y":{"negative":"up","positive":"down"},
                 "z":{"negative":"forward toward horse head","positive":"aft toward tail"}}
    method = ("six static Pegasus poses; current gear sources and deformation; inner secondaries/coverts shifted outward symmetrically"
              if args.root_feathers_outward else
              f"six static Pegasus poses; current gear sources and deformation; whole rig shifted along model {args.axis.upper()}")
    result = {"method":method,
              "axis": "symmetric_outward_x" if args.root_feathers_outward else args.axis,
              "offsets_model_units":{"positive":"outward from body on both sides"} if args.root_feathers_outward else direction[args.axis],
              "trials":[]}
    for dz in args.offsets:
        bones, cubes = audit.load_geo(model_path)
        if args.root_feathers_outward:
            shift_root_feathers_outward(bones, cubes, dz)
        else:
            shift_wing_axis(bones, cubes, args.axis, dz)
        pose_results = {}
        for pose_name, rotations in static.items():
            full = bm.transform_cubes(bones, cubes, rotations)
            pose_results[pose_name] = {}
            for gear_name, (gear_bones, gear_cubes) in equipment.items():
                gear = audit.transform_equipment(gear_bones, gear_cubes, rotations)
                pose_results[pose_name][gear_name] = count_contact(full, gear)
            # New-vs-original body contacts show whether shifting removes the wing root.
            source = [(c, v) for c, v in full if c.source == "original"]
            additions = [(c, v) for c, v in full if c.source != "original" and c.bone.startswith("wing_")]
            pose_results[pose_name]["wing_vs_original_contacts"] = count_contact(additions, source)
        result["trials"].append({f"wing_offset_{args.axis}":dz,"static_contact_counts":pose_results})
    suffix = "root_feathers_outward" if args.root_feathers_outward else args.axis
    out = ROOT / f"validation/equipment_clearance_trials_{suffix}.json"
    out.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    compact = [{"offset":row[f"wing_offset_{args.axis}"],"poses":row["static_contact_counts"]} for row in result["trials"]]
    print(json.dumps({"report":str(out),"trials":compact}))


if __name__ == "__main__":
    main()
