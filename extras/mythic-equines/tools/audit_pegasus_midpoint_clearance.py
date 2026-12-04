#!/usr/bin/env python3
"""Audit linear-interpolated Pegasus pose midpoints against body and medium tack."""
from __future__ import annotations

import argparse
import hashlib
import json
from collections import defaultdict
from pathlib import Path

import build_models as bm
import validate_equipment_clearance as equipment

ROOT = Path(__file__).resolve().parents[1]
JAVA = Path("src/main/java/icy/betterhorses/net/client/render")


def interpolate_rotations(left: dict, right: dict) -> dict:
    result = {}
    for bone in left.keys() | right.keys():
        a = left.get(bone, [0.0, 0.0, 0.0])
        b = right.get(bone, [0.0, 0.0, 0.0])
        if len(a) != len(b):
            raise ValueError(f"Rotation channel shape changed for {bone}")
        result[bone] = [(float(x) + float(y)) * 0.5 for x, y in zip(a, b)]
    return result


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--model", type=Path, default=ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json")
    parser.add_argument("--output", type=Path, default=ROOT / "reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json")
    args = parser.parse_args()

    model_path = args.model.resolve()
    bones, cubes = equipment.load_geo(model_path)
    source_root = args.icy_source.resolve() / JAVA
    gears = {}
    for gear, filename in (("medium_armor", "MediumArmorGeometry.java"), ("medium_saddle", "MediumSaddleGeometry.java")):
        path = source_root / filename
        gear_bones, raw_cubes = bm.parse_icy_geometry(path, require_body=False)
        gears[gear] = {
            "bones": gear_bones,
            "cubes": equipment.inflate_equipment(raw_cubes),
            "source": path,
            "sha256": hashlib.sha256(path.read_bytes()).hexdigest(),
        }

    results = []
    totals = defaultdict(lambda: {"midpoints": 0, "pair_hits": 0, "unexpected_pair_hits": 0, "unique_pairs": set()})
    sequence_files = sorted(path for path in (ROOT / "validation/temporary_animations").glob("pegasus_*.json")
                            if path.name != "pegasus_banks.json")
    for path in sequence_files:
        sequence = json.loads(path.read_text(encoding="utf-8"))
        frames = sequence.get("frames", [])
        if len(frames) < 2:
            raise SystemExit(f"Sequence has fewer than two frames: {path.name}")
        sequence_result = {"sequence": sequence["sequence"], "source": path.relative_to(ROOT).as_posix(),
                           "frame_count": len(frames), "midpoint_count": len(frames) - 1,
                           "sample_interval_seconds": sequence.get("sample_interval_seconds"),
                           "equipment": {}, "body": {"pair_hits": 0, "unexpected_pair_hits": 0, "unique_pairs": []}}
        body_pairs = set()
        for index, (left_frame, right_frame) in enumerate(zip(frames, frames[1:])):
            rotations = interpolate_rotations(left_frame["bone_rotations"], right_frame["bone_rotations"])
            midpoint_time = (float(left_frame["time_seconds"]) + float(right_frame["time_seconds"])) * 0.5
            transformed = bm.transform_cubes(bones, cubes, rotations)
            body_contacts = equipment.collision_rows(
                [(cube, verts) for cube, verts in transformed if cube.bone.startswith("wing_")],
                [(cube, verts) for cube, verts in transformed if cube.source == "original"],
            )
            for contact in body_contacts:
                body_pairs.add((contact["wing_element"], contact["equipment_element"]))
                sequence_result["body"]["pair_hits"] += 1
                if contact["classification"] != "ALLOWED_ATTACHMENT_INTERSECTION":
                    sequence_result["body"]["unexpected_pair_hits"] += 1
            for gear_name, gear in gears.items():
                gear_transformed = equipment.transform_equipment(gear["bones"], gear["cubes"], rotations)
                contacts = equipment.collision_rows(
                    [(cube, verts) for cube, verts in transformed if cube.bone.startswith("wing_")],
                    gear_transformed,
                )
                row = sequence_result["equipment"].setdefault(gear_name, {
                    "pair_hits": 0, "unexpected_pair_hits": 0, "unique_pairs": set(), "first_contacts": [],
                })
                for contact in contacts:
                    pair = (contact["wing_element"], contact["equipment_element"])
                    row["unique_pairs"].add(pair)
                    row["pair_hits"] += 1
                    if contact["classification"] != "ALLOWED_ATTACHMENT_INTERSECTION":
                        row["unexpected_pair_hits"] += 1
                    if len(row["first_contacts"]) < 8:
                        row["first_contacts"].append({"midpoint_after_frame": index, "time_seconds": midpoint_time,
                                                      **contact})
        sequence_result["body"]["unique_pairs"] = [list(pair) for pair in sorted(body_pairs)]
        for gear_name, row in sequence_result["equipment"].items():
            row["unique_pairs"] = [list(pair) for pair in sorted(row["unique_pairs"])]
            totals[gear_name]["midpoints"] += len(frames) - 1
            totals[gear_name]["pair_hits"] += row["pair_hits"]
            totals[gear_name]["unexpected_pair_hits"] += row["unexpected_pair_hits"]
            totals[gear_name]["unique_pairs"].update(map(tuple, row["unique_pairs"]))
        results.append(sequence_result)

    unexpected_body = sum(row["body"]["unexpected_pair_hits"] for row in results)
    body_pair_hits = sum(row["body"]["pair_hits"] for row in results)
    body_unique_pairs = {tuple(pair) for row in results for pair in row["body"]["unique_pairs"]}
    unexpected_gear = sum(values["unexpected_pair_hits"] for values in totals.values())
    report = {
        "status": "PASS_NO_UNEXPECTED_MIDPOINT_CONTACTS" if unexpected_body == 0 and unexpected_gear == 0 else "REVIEW_REQUIRED_MIDPOINT_CONTACTS",
        "method": "For every adjacent 50 ms temporary animation sample, linearly interpolates each exported bone Euler channel at t=0.5 and reruns OBB SAT against original Pegasus body cuboids and exact Icy Medium armor/saddle cuboids.",
        "scope_limitations": [
            "This is a deterministic midpoint simulation of the authored temporary linear-interpolation assumption; it is not a Forge or GeckoLib runtime capture.",
            "Only the midpoint of each 50 ms interval is sampled; extrema can occur elsewhere within an interval.",
            "Rider and rider-worn armor are covered by the separate same-tick Forge capture reports; this Python audit covers horse body and Icy Medium saddle/armor.",
        ],
        "geometry": {"path": str(model_path), "sha256": hashlib.sha256(model_path.read_bytes()).hexdigest()},
        "equipment_sources": {name: {"path": str(row["source"]), "sha256": row["sha256"],
                                     "cuboids": len(row["cubes"])} for name, row in gears.items()},
        "totals": {
            "sequences": len(results),
            "midpoints_per_sequence": {row["sequence"]: row["midpoint_count"] for row in results},
            "body_pair_hits": body_pair_hits,
            "body_unexpected_pair_hits": unexpected_body,
            "body_unique_pairs": len(body_unique_pairs),
            "equipment": {name: {"midpoints": row["midpoints"], "pair_hits": row["pair_hits"],
                                 "unexpected_pair_hits": row["unexpected_pair_hits"],
                                 "unique_pairs": len(row["unique_pairs"])}
                          for name, row in totals.items()},
        },
        "sequences": results,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"status": report["status"], **report["totals"], "report": str(args.output.resolve())}, indent=2))
    if unexpected_body or unexpected_gear:
        raise SystemExit(1)


if __name__ == "__main__":
    main()
