#!/usr/bin/env python3
"""Compare live GeckoLib GeoBone rotations with the harness clip keyframes."""
from __future__ import annotations

import hashlib
import json
import math
import re
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ANIMATION = ROOT / "local_development/forge_harness/src/main/resources/assets/mythicequineharness/animations/harness.animation.json"
BUILT_ANIMATION = ROOT / "local_development/forge_harness/build/resources/main/assets/mythicequineharness/animations/harness.animation.json"
JAR = ROOT / "local_development/forge_harness/build/libs/mythic-equines-visual-harness-0.1.0-local.jar"
GEOMETRY = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
ROTATIONS = re.compile(r"(wing_[lr]_(?:shoulder|elbow|wrist))=\[([^\]]+)\]")
MATERIALS = ("leather", "iron", "gold", "diamond", "netherite")
EXPECTED_LIVE_AXIS_SIGN = (-1.0, -1.0, 1.0)


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def expected_at(animation: dict, bone: str, time_seconds: float) -> list[float]:
    length = float(animation["animation_length"])
    t = time_seconds % length
    keys = sorted((float(time), values) for time, values in animation["bones"][bone]["rotation"].items())
    for (t0, start), (t1, end) in zip(keys, keys[1:]):
        if t <= t1:
            blend = (t - t0) / (t1 - t0)
            return [EXPECTED_LIVE_AXIS_SIGN[axis] * (float(start[axis]) + (float(end[axis]) - float(start[axis])) * blend)
                    for axis in range(3)]
    return [EXPECTED_LIVE_AXIS_SIGN[axis] * float(keys[-1][1][axis]) for axis in range(3)]


def read_samples(material: str) -> tuple[dict, list[dict]]:
    path = ROOT / "reports/rigging" / f"NATIVE_GECKOLIB_RIDER_CLEARANCE_{material.upper()}_CURRENT_GEOMETRY.json"
    report = json.loads(path.read_text(encoding="utf-8"))
    rows = []
    for row in report["audit"]["samples"]:
        rotations = {
            bone: [math.degrees(float(value.strip())) for value in values.split(",")]
            for bone, values in ROTATIONS.findall(row["bone_rotations"])
        }
        rows.append({"sample": int(row["sample"]), "game_time": int(row["game_time"]), "rotations_degrees": rotations})
    return report, rows


def residuals_for_phase(animation: dict, rows: list[dict], phase: float) -> list[float]:
    errors = []
    for frame, row in enumerate(rows):
        for bone, observed in row["rotations_degrees"].items():
            expected = expected_at(animation, bone, phase + frame * 0.05)
            errors.extend(observed[axis] - expected[axis] for axis in range(3))
    return errors


def fit_phase(animation: dict, rows: list[dict]) -> tuple[float, list[float]]:
    length = float(animation["animation_length"])
    coarse = [i / 1000 for i in range(round(length * 1000))]
    phase = min(coarse, key=lambda value: sum(x * x for x in residuals_for_phase(animation, rows, value)))
    fine = [((round(phase * 100000) + delta) / 100000) % length for delta in range(-100, 101)]
    phase = min(fine, key=lambda value: sum(x * x for x in residuals_for_phase(animation, rows, value)))
    return phase, residuals_for_phase(animation, rows, phase)


def main() -> None:
    animation_doc = json.loads(ANIMATION.read_text(encoding="utf-8"))
    animation = animation_doc["animations"]["animation.harness.wing_flap"]
    geometry_hash = sha(GEOMETRY)
    source_hash = sha(ANIMATION)
    resource_checks = {
        "source_and_build_resource_match": sha(BUILT_ANIMATION) == source_hash,
        "source_and_harness_jar_match": False,
    }
    with zipfile.ZipFile(JAR) as jar:
        resource = "assets/mythicequineharness/animations/harness.animation.json"
        jar_bytes = jar.read(resource)
        resource_checks["source_and_harness_jar_match"] = hashlib.sha256(jar_bytes).hexdigest() == source_hash

    run_results = {}
    all_valid = True
    for material in MATERIALS:
        capture, rows = read_samples(material)
        valid_geometry = capture.get("geometry", {}).get("sha256", "").lower() == geometry_hash.lower()
        phase, errors = fit_phase(animation, rows)
        max_abs = max(map(abs, errors), default=float("inf"))
        rmse = math.sqrt(sum(value * value for value in errors) / len(errors)) if errors else float("inf")
        valid = (len(rows) == 17 and all(len(row["rotations_degrees"]) == 6 for row in rows)
                 and all(rows[i + 1]["game_time"] - rows[i]["game_time"] == 1 for i in range(len(rows) - 1))
                 and valid_geometry and rmse <= 1.0 and max_abs <= 3.0
                 and capture.get("audit", {}).get("rider_pair_hits") == 0
                 and capture.get("audit", {}).get("armor_pair_hits") == 0)
        all_valid &= valid
        absolute_errors = sorted(map(abs, errors))
        p95 = absolute_errors[int(0.95 * (len(absolute_errors) - 1))]
        within_one_degree = sum(value <= 1.0 for value in absolute_errors)
        run_results[material] = {
            "source_report": f"reports/rigging/NATIVE_GECKOLIB_RIDER_CLEARANCE_{material.upper()}_CURRENT_GEOMETRY.json",
            "source_report_sha256": sha(ROOT / "reports/rigging" / f"NATIVE_GECKOLIB_RIDER_CLEARANCE_{material.upper()}_CURRENT_GEOMETRY.json"),
            "geometry_matches_current": valid_geometry,
            "samples": len(rows),
            "fitted_clip_phase_seconds": round(phase, 5),
            "rotation_axis_sign_applied_to_source_xyz": list(EXPECTED_LIVE_AXIS_SIGN),
            "rotation_component_count": len(errors),
            "rmse_degrees": round(rmse, 6),
            "p95_absolute_error_degrees": round(p95, 6),
            "components_within_1_degree": within_one_degree,
            "component_count": len(absolute_errors),
            "maximum_absolute_error_degrees": round(max_abs, 6),
            "rider_pair_hits": capture["audit"]["rider_pair_hits"],
            "armor_pair_hits": capture["audit"]["armor_pair_hits"],
            "status": "PASS" if valid else "FAIL",
        }

    report = {
        "status": "PASS_NATIVE_GECKOLIB_LINEAR_INTERPOLATION" if all_valid and all(resource_checks.values()) else "FAIL_NATIVE_GECKOLIB_LINEAR_INTERPOLATION",
        "environment": {"minecraft": "1.20.1", "forge": "47.4.28", "geckolib": "4.8.6", "java": "17"},
        "geometry_sha256": geometry_hash,
        "animation": {"resource": "animation.harness.wing_flap", "length_seconds": animation["animation_length"],
            "keyframes_per_bone": {name: sorted(float(t) for t in bone["rotation"]) for name, bone in animation["bones"].items()},
            "source_path": ANIMATION.relative_to(ROOT).as_posix(), "source_sha256": source_hash,
            "built_resource_sha256": sha(BUILT_ANIMATION), "jar_sha256": sha(JAR),
            "jar_resource_sha256": hashlib.sha256(jar_bytes).hexdigest()},
        "method": "For each of five separate mounted material captures, fit the clip's 0.8 s linear keyframe phase to 17 consecutive live GeoBone rotation samples. Convert radians to degrees and apply the X/Y sign conversion (-1,-1,+1) observed between GeckoLib GeoBone local rotations and Bedrock animation JSON values. The phase is independently fitted because capture runs begin at different points in the loop.",
        "thresholds": {"rmse_degrees_max": 1.0, "maximum_absolute_error_degrees_max": 3.0, "note": "Up to half-tick render sampling jitter can affect an individual component; phase is fitted per run from consecutive game ticks."},
        "resource_identity_checks": resource_checks,
        "runs": run_results,
        "checks": {"all_five_material_runs_pass": all(result["status"] == "PASS" for result in run_results.values()),
            "current_geometry_hash_matches": all(result["geometry_matches_current"] for result in run_results.values()),
            "clip_source_matches_built_resources": all(resource_checks.values()),
            "rider_and_armor_obb_contacts_zero": all(result["rider_pair_hits"] == 0 and result["armor_pair_hits"] == 0 for result in run_results.values())},
        "scope_note": "This verifies GeckoLib interpolation and local rotation sign conversion for the diagnostic harness clip on the current geometry. The harness clip is not the generated temporary Pegasus sequence, and this does not validate production renderer integration or original Icy pose retargeting.",
    }
    output = ROOT / "reports/rigging/NATIVE_GECKOLIB_INTERPOLATION_VALIDATION.json"
    output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"status": report["status"], "resource_identity_checks": resource_checks,
        "runs": {name: {"status": row["status"], "rmse_degrees": row["rmse_degrees"],
            "maximum_absolute_error_degrees": row["maximum_absolute_error_degrees"],
            "phase_seconds": row["fitted_clip_phase_seconds"]} for name, row in run_results.items()},
        "output": output.as_posix()}, indent=2))


if __name__ == "__main__":
    main()
