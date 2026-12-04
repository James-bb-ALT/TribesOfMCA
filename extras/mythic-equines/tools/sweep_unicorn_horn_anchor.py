#!/usr/bin/env python3
"""Test small horn-root translations against Icy Small tack without editing the model."""
from __future__ import annotations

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
SEQUENCES = ROOT / "validation/temporary_animations"


def prepare_frames():
    bones, cubes = eq.load_geo(MODEL)
    horn = [cube for cube in cubes if cube.bone == "horn_root"]
    gear = {}
    for key, filename in (("saddle", "SmallSaddleGeometry.java"), ("armor", "SmallArmorGeometry.java")):
        gear_bones, raw = bm.parse_icy_geometry(SOURCE / filename, require_body=False)
        gear[key] = (gear_bones, eq.inflate_equipment(raw))

    armor_bones, _ = bm.parse_icy_geometry(SOURCE / "SmallArmorGeometry.java", require_body=False)
    head = armor_bones["head2"].pivot
    rods = []
    for name, local, size in (("copper_rod_lower", (-2, -12, -3), (4, 4, 4)),
                              ("copper_rod_tip", (-1, -4, -2), (2, 2, 2))):
        origin = [head[0] + local[0], head[1] - (local[1] + size[1]), head[2] + local[2]]
        rods.append(bm.Cube(name, "head2", origin, list(size), list(head), [0, 0, 0], 0, [8, 0], "equipment"))
    gear["rod"] = (armor_bones, rods)

    frames = []
    for path in sorted(SEQUENCES.glob("unicorn_*.json")):
        for frame in json.loads(path.read_text(encoding="utf-8"))["frames"]:
            rotations = frame.get("bone_rotations", {})
            transformed_horn = eq.transform_equipment(bones, horn, rotations)
            transformed_gear = {name: eq.transform_equipment(*parts, rotations) for name, parts in gear.items()}
            transformed_gear["armor"] = [(cube, vertices) for cube, vertices in transformed_gear["armor"]
                                          if cube.bone == "head2"]
            frames.append((transformed_horn, transformed_gear))
    return frames


def measure(frames, offset_x: float, offset_z: float):
    hits = {"rod": 0, "saddle_unplated": 0, "saddle_with_copper_plates": 0, "armor": 0}
    for horn, equipment in frames:
        for kind in hits:
            gear_kind = "saddle" if kind.startswith("saddle_") else kind
            plated = kind in ("rod", "armor", "saddle_with_copper_plates")
            offset_y = 6.0 if plated else 0.0
            for _, vertices in horn:
                moved = [(point[0] + offset_x, point[1] + offset_y, point[2] + offset_z)
                         for point in vertices]
                for _, target in equipment[gear_kind]:
                    if eq.broad_overlap(moved, target) and fr.sat_intersect(moved, target):
                        hits[kind] += 1
    return {
        "offset_x": offset_x,
        "offset_z": offset_z,
        "pair_frame_hits": hits,
        "armored_pair_frame_hits": hits["rod"] + hits["saddle_with_copper_plates"] + hits["armor"],
        "unplated_saddle_pair_frame_hits": hits["saddle_unplated"],
    }


def write_sweep(frames, label: str, offsets, path: Path, method: str):
    results = sorted((measure(frames, x, z) for x, z in offsets),
                     key=lambda row: (row["armored_pair_frame_hits"], row["pair_frame_hits"]["rod"],
                                      abs(row["offset_x"]) + abs(row["offset_z"])))
    best_unplated = min(results, key=lambda row: (row["unplated_saddle_pair_frame_hits"],
                                                  abs(row["offset_x"]) + abs(row["offset_z"])))
    report = {
        "status": "DIAGNOSTIC_ONLY_NOT_PROMOTED",
        "model": MODEL.relative_to(ROOT).as_posix(),
        "geometry_sha256": __import__("hashlib").sha256(MODEL.read_bytes()).hexdigest(),
        "method": method,
        "sample_count": len(frames),
        "baseline": next(row for row in results if row["offset_x"] == 0 and row["offset_z"] == 0),
        "best_candidate": results[0],
        "best_unplated_saddle_candidate": best_unplated,
        "all_offsets": results,
        "candidate_runtime_captures": [],
        "disposition": "No offset was promoted: tested candidates retain equipment SAT contacts and require controlled in-game anatomical comparison.",
    }
    if label == "sagittal":
        report["candidate_runtime_captures"] = [
            "renders/in_game/horn_anchor_zminus2_trial/ICY_ARABIAN_CUSTOM_HORN_ONLY_NATIVE6_ZMINUS2_POSITIVE_X_TICK174.png",
            "renders/in_game/horn_anchor_zminus2_trial/ICY_ARABIAN_CUSTOM_HORN_ONLY_NATIVE6_ZMINUS2_POSITIVE_Z_TICK177.png",
            "renders/in_game/horn_anchor_zminus2_trial/ICY_ARABIAN_CUSTOM_HORN_ONLY_NATIVE6_ZMINUS2_NEGATIVE_X_TICK180.png",
        ]
    path.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return report


def main() -> None:
    frames = prepare_frames()
    lateral = [(x, z) for x in (-1, 0, 1) for z in (-1, 0, 1)]
    sagittal = [(0, i / 4) for i in range(-16, 17)]
    a = write_sweep(frames, "lateral", lateral, ROOT / "reports/rigging/HORN_ANCHOR_LATERAL_SWEEP.json",
                    "Grid of ±1 model-unit lateral X/Z translations at the native 6 px armor lift; exact Small saddle, armor-head and copper-rod OBB SAT across all temporary unicorn animation frames.")
    b = write_sweep(frames, "sagittal", sagittal, ROOT / "reports/rigging/HORN_ANCHOR_SAGITTAL_SWEEP.json",
                    "Centerline-only Z translation from -4 to +4 model units in 0.25-unit increments at the native 6 px armor lift; exact Small saddle, armor-head and copper-rod OBB SAT across all temporary unicorn animation frames.")
    print(json.dumps({"samples": len(frames), "lateral_best_armored": a["best_candidate"],
                      "sagittal_best_armored": b["best_candidate"],
                      "sagittal_best_unplated": b["best_unplated_saddle_candidate"]}))


if __name__ == "__main__":
    main()
