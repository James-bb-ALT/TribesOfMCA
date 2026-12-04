#!/usr/bin/env python3
"""Validate and summarize one isolated native GeckoLib mounted rider OBB run."""
from __future__ import annotations

import argparse
import hashlib
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SAMPLE = re.compile(
    r"Native GeckoLib rider OBB audit sample=(\d+) pose=([^ ]+) horse=(\d+) gameTime=(\d+) "
    r"ageTicks=(-?\d+)(?: riderYaw=([-+\d.eE]+) riderBodyYaw=([-+\d.eE]+) riderHeadYaw=([-+\d.eE]+))? "
    r"riderCubes=(\d+) armorCubes=(\d+) wingCubes=(\d+) "
    r"riderPairHits=(\d+) armorPairHits=(\d+) rotations=(\[.*?\]) pairs=(.*)$"
)
SCREENSHOT = re.compile(r"Native mounted rider visual frame=(\d+) material=([^\s]+) screenshot=Saved screenshot as ([^\s]+)")
SAT_MARGIN = re.compile(r"minSatOverlap=([-+\d.eE]+)")


def sha256(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def canonical_geometry_sha256(path: Path) -> str:
    document = json.loads(path.read_text(encoding="utf-8"))
    document["minecraft:geometry"][0]["description"]["identifier"] = "geometry.mythic_equines.shared"
    payload = json.dumps(document, sort_keys=True, separators=(",", ":"), ensure_ascii=False).encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--material", required=True, choices=("leather", "iron", "gold", "diamond", "netherite"))
    parser.add_argument("--log", type=Path, required=True)
    parser.add_argument("--geometry", type=Path, default=ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json")
    parser.add_argument("--runtime-geometry", type=Path,
                        help="Exact GeckoLib model resource packaged in the runClient artifact")
    parser.add_argument("--output", type=Path, required=True)
    parser.add_argument("--frames", type=int, default=17)
    parser.add_argument("--animation", default="animation.harness.wing_flap")
    args = parser.parse_args()
    log_text = args.log.read_text(encoding="utf-8", errors="replace")
    rows = []
    screenshots = []
    for line in log_text.splitlines():
        match = SAMPLE.search(line)
        if not match:
            continue
        rows.append({
            "sample": int(match[1]), "pose": match[2], "horse_entity_id": int(match[3]),
            "game_time": int(match[4]), "age_ticks": int(match[5]),
            "rider_yaw": float(match[6]) if match[6] is not None else None,
            "rider_body_yaw": float(match[7]) if match[7] is not None else None,
            "rider_head_yaw": float(match[8]) if match[8] is not None else None,
            "rider_cuboids": int(match[9]), "armor_cuboids": int(match[10]),
            "wing_cuboids": int(match[11]), "rider_pair_hits": int(match[12]),
            "armor_pair_hits": int(match[13]), "bone_rotations": match[14], "pairs": match[15],
            "contact_sat_overlap_values_world_blocks": [float(value) for value in SAT_MARGIN.findall(match[15])],
        })
    for match in SCREENSHOT.finditer(log_text):
        frame, material, filename = int(match[1]), match[2], match[3]
        path = args.log.parent.parent / "screenshots" / filename
        screenshots.append({
            "frame": frame, "material": material,
            "path": str(path.resolve().relative_to(ROOT)), "sha256": sha256(path) if path.is_file() else None,
            "exists": path.is_file(),
        })
    signatures = {row["bone_rotations"] for row in rows}
    expected_bones = (
        "wing_l_shoulder", "wing_l_elbow", "wing_l_wrist",
        "wing_r_shoulder", "wing_r_elbow", "wing_r_wrist",
    )
    per_bone_signatures = {
        bone: len({match.group(1) for row in rows
                   if (match := re.search(re.escape(bone) + r"=\[([^\]]+)\]", row["bone_rotations"]))})
        for bone in expected_bones
    }
    expected_samples = list(range(args.frames))
    complete = f"Completed native GeckoLib mounted rider/armor OBB audit frames={args.frames} animation={args.animation}" in log_text
    checks = {
        f"exactly_{args.frames}_samples": [row["sample"] for row in rows] == expected_samples,
        "consecutive_game_ticks": len(rows) == args.frames and all(b["game_time"] == a["game_time"] + 1 for a, b in zip(rows, rows[1:])),
        "rider_pose_current_tick": len(rows) == args.frames and all(row["age_ticks"] == 0 for row in rows),
        "rider_body_cuboids_present": len(rows) == args.frames and all(row["rider_cuboids"] == 12 for row in rows),
        "full_armor_present": len(rows) == args.frames and all(row["armor_cuboids"] == 10 for row in rows),
        "all_wing_cuboids_audited": len(rows) == args.frames and all(row["wing_cuboids"] == 146 for row in rows),
        "animation_pose_changes": len(signatures) >= 3,
        "all_six_wing_bones_animate": len(rows) == args.frames and all(count > 1 for count in per_bone_signatures.values()),
        "rider_yaw_stable": len(rows) == args.frames and all(
            row["rider_yaw"] is not None and row["rider_yaw"] == rows[0]["rider_yaw"]
            and row["rider_body_yaw"] == rows[0]["rider_body_yaw"]
            and row["rider_head_yaw"] == rows[0]["rider_head_yaw"]
            for row in rows
        ),
        "zero_rider_and_armor_contacts": len(rows) == args.frames and all(row["rider_pair_hits"] == row["armor_pair_hits"] == 0 for row in rows),
        "sequence_completion_logged": complete,
        "all_expected_visual_frames_exist": sorted(row["frame"] for row in screenshots)
            == (list(range(args.frames)) if args.animation.endswith("flap_from_spec")
                else sorted({0, args.frames // 2, args.frames - 1}))
            and all(row["material"] == args.material and row["exists"] for row in screenshots),
    }
    geometry_hash = sha256(args.geometry)
    runtime_geometry = None
    if args.runtime_geometry is not None:
        runtime_geometry = {
            "path": str(args.runtime_geometry.resolve().relative_to(ROOT)),
            "sha256": sha256(args.runtime_geometry),
            "canonical_geometry_matches_requested_model":
                canonical_geometry_sha256(args.runtime_geometry) == canonical_geometry_sha256(args.geometry),
        }
        checks["runtime_resource_matches_requested_geometry"] = runtime_geometry[
            "canonical_geometry_matches_requested_model"]
    report = {
        "status": "PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS" if all(checks.values()) else "FAIL_NATIVE_GECKOLIB_RIDER_CLEARANCE",
        "scenario": f"Mounted rider wearing full {args.material} armor during one native GeckoLib wing-flap cycle",
        "environment": {"minecraft": "1.20.1", "forge": "47.4.28", "geckolib": "4.8.6", "java": "17"},
        "method": "An isolated Forge runClient mounts a player on the native MythicEquineEntity Pegasus. A GeckoLib render layer captures the 146 rendered wing cuboids from live per-bone render matrices, while RenderPlayerEvent and armor layers capture posed player/armor cuboids. 15-axis OBB SAT runs within the same native entity render pass for each requested game tick.",
        "animation": {"resource": args.animation, "frame_count": len(rows), "interval_ticks": 1, "interval_seconds": 0.05, "distinct_bone_rotation_signatures": len(signatures), "rotation_signatures_per_bone": per_bone_signatures},
        "armor_material": args.material,
        "geometry": {"path": str(args.geometry.resolve()), "sha256": geometry_hash},
        "runtime_geometry": runtime_geometry,
        "checks": checks,
        "audit": {
            "actual_samples": len(rows), "rider_cuboids_per_sample": sorted({row["rider_cuboids"] for row in rows}),
            "armor_cuboids_per_sample": sorted({row["armor_cuboids"] for row in rows}),
            "wing_cuboids_per_sample": sorted({row["wing_cuboids"] for row in rows}),
            "sample_age_ticks": sorted({row["age_ticks"] for row in rows}),
            "rider_yaw_values": sorted({row["rider_yaw"] for row in rows}),
            "rider_body_yaw_values": sorted({row["rider_body_yaw"] for row in rows}),
            "rider_head_yaw_values": sorted({row["rider_head_yaw"] for row in rows}),
            "rider_pair_hits": sum(row["rider_pair_hits"] for row in rows),
            "armor_pair_hits": sum(row["armor_pair_hits"] for row in rows),
            "minimum_contact_sat_overlap_world_blocks": min(
                (value for row in rows for value in row["contact_sat_overlap_values_world_blocks"]),
                default=None,
            ),
            "samples": rows,
        },
        "visual_captures": screenshots,
        "runclient_log": str(args.log.resolve()), "runclient_log_sha256": sha256(args.log),
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"{report['status']}: {len(rows)} native frames, {len(signatures)} distinct rotation signatures, ")
    print(f"rider/armor contacts={report['audit']['rider_pair_hits']}/{report['audit']['armor_pair_hits']}, geometry sha256={geometry_hash}")
    return 0 if all(checks.values()) else 1


if __name__ == "__main__":
    raise SystemExit(main())
