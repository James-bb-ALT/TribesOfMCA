#!/usr/bin/env python3
"""Cross-check copper horn lift and centerline placement against exact Small equipment SAT."""
from __future__ import annotations

import hashlib
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(Path(__file__).resolve().parent))
import build_models as bm
import finalize_reports as fr
import validate_equipment_clearance as eq

SOURCE = ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render"
MODEL = ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json"


def prepare_frames():
    bones, all_cubes = eq.load_geo(MODEL)
    horn = [cube for cube in all_cubes if cube.bone == "horn_root"]
    armor_bones, armor_raw = bm.parse_icy_geometry(SOURCE / "SmallArmorGeometry.java", require_body=False)
    saddle_bones, saddle_raw = bm.parse_icy_geometry(SOURCE / "SmallSaddleGeometry.java", require_body=False)
    equipment = {
        "armor": (armor_bones, eq.inflate_equipment(armor_raw)),
        "saddle": (saddle_bones, eq.inflate_equipment(saddle_raw)),
    }
    head = armor_bones["head2"].pivot
    rods = []
    for name, local, size in (("copper_rod_lower", (-2, -12, -3), (4, 4, 4)),
                              ("copper_rod_tip", (-1, -4, -2), (2, 2, 2))):
        origin = [head[0] + local[0], head[1] - (local[1] + size[1]), head[2] + local[2]]
        rods.append(bm.Cube(name, "head2", origin, list(size), list(head), [0, 0, 0], 0, [8, 0], "equipment"))
    equipment["rod"] = (armor_bones, rods)

    frames = []
    for path in sorted((ROOT / "validation/temporary_animations").glob("unicorn_*.json")):
        for frame in json.loads(path.read_text(encoding="utf-8"))["frames"]:
            rotations = frame.get("bone_rotations", {})
            transformed_horn = eq.transform_equipment(bones, horn, rotations)
            transformed_equipment = {name: eq.transform_equipment(*parts, rotations)
                                     for name, parts in equipment.items()}
            transformed_equipment["armor"] = [(cube, vertices) for cube, vertices in transformed_equipment["armor"]
                                               if cube.bone == "head2"]
            frames.append((transformed_horn, transformed_equipment))
    return frames


def main() -> None:
    frames = prepare_frames()
    results = []
    for z in (-4, -3, -2, -1, 0):
        for quarter in range(24, 33):
            lift = quarter / 4
            hits = {"rod": 0, "saddle_with_copper_plates": 0, "armor": 0}
            for horn, equipment in frames:
                for kind in hits:
                    gear = "saddle" if kind == "saddle_with_copper_plates" else kind
                    for _, vertices in horn:
                        moved = [(p[0], p[1] + lift, p[2] + z) for p in vertices]
                        for _, target in equipment[gear]:
                            if eq.broad_overlap(moved, target) and fr.sat_intersect(moved, target):
                                hits[kind] += 1
            results.append({"offset_z": z, "copper_lift_px": lift, "pair_frame_hits": hits,
                            "armored_total_pair_frame_hits": sum(hits.values())})
    results.sort(key=lambda row: (row["armored_total_pair_frame_hits"], row["copper_lift_px"], abs(row["offset_z"])))
    report = {
        "status": "DIAGNOSTIC_ONLY_NOT_PROMOTED",
        "model": MODEL.relative_to(ROOT).as_posix(),
        "geometry_sha256": hashlib.sha256(MODEL.read_bytes()).hexdigest(),
        "method": "AABB broad-phase and OBB SAT across 67 temporary animation frames; centerline Z placements −4/−3/−2/−1/0 crossed with copper lifts 6.0–8.0 px in 0.25 px increments. Equipment: exact SmallArmorGeometry head, reconstructed copper rods, and exact SmallSaddleGeometry with the same copper lift.",
        "unplated_saddle_reference": {"pair_frame_hits": 134, "unique_pairs": 2, "copper_lift_px": 0},
        "baseline": next(row for row in results if row["offset_z"] == 0 and row["copper_lift_px"] == 6),
        "best_candidate": results[0],
        "minimum_lift_with_zero_rod_contacts": min((row for row in results if row["pair_frame_hits"]["rod"] == 0),
                                                   key=lambda row: (row["copper_lift_px"], abs(row["offset_z"]))),
        "all_trials": results,
        "disposition": "No candidate promoted: the Forge trial at Z −2/lift 7 px has 12 rod pair-frame contacts but its screenshot shows a visible forehead-root gap. The 0-contact SAT candidates require still greater displacement and are rejected as anatomically detached. Keep native 6 px pending a different rod/anchor solution.",
    }
    path = ROOT / "reports/rigging/HORN_ANCHOR_COPPER_LIFT_SWEEP.json"
    path.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"samples": len(frames), "baseline": report["baseline"],
                      "best_candidate": report["best_candidate"],
                      "minimum_lift_zero_rod": report["minimum_lift_with_zero_rod_contacts"],
                      "report": path.relative_to(ROOT).as_posix()}))


if __name__ == "__main__":
    main()
