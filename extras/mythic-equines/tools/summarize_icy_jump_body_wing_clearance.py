#!/usr/bin/env python3
"""Validate the isolated live-Icy jump/recovery body-wing OBB capture."""
from __future__ import annotations

import gzip
import hashlib
import json
import re
import argparse
from datetime import datetime
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
LOG_DIR = ROOT / "local_development/forge_harness/run/logs"
JAR = ROOT / "local_development/forge_harness/libs/icys-better-horses-2.1.8-forge-1.20.1.jar"
ROW = re.compile(
    r"\[(\d{2}[A-Za-z]{3}\d{4} \d{2}:\d{2}:\d{2}\.\d{3})\].*?"
    r"Icy body-wing OBB audit sample=(\d+) breed=([^ ]+) horse=(\d+) gameTime=(\d+) "
    r"limbSwing=([^ ]+) limbSwingAmount=([^ ]+) bodyCuboids=(\d+) wingCuboids=(\d+) "
    r"skippedDegenerateBodyCuboids=(\d+) pairHits=(\d+) bodyRotation=(\[[^]]+\]) "
    r"neckRotation=(\[[^]]+\]) headRotation=(\[[^]]+\])(?: auditMicros=(\d+))?"
)
TRIGGER = re.compile(
    r"\[(\d{2}[A-Za-z]{3}\d{4} \d{2}:\d{2}:\d{2}\.\d{3})\].*?"
    r"Triggered Icy jump pose sample: breed=([^ ]+) executeRidersJump=([^ ]+) "
    r"input=([^ ]+) testVerticalImpulse=([^ ]+) velocityAfter=(\([^)]*\)) delayTicks=(\d+)"
)


def read_log(path: Path) -> str:
    if path.suffix == ".gz":
        with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
            return stream.read()
    return path.read_text(encoding="utf-8", errors="replace")


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--breed", choices=("arabian", "andalusian"), default="andalusian")
    breed = parser.parse_args().breed
    entity = f"entity.icys-better-horses.{breed}_horse"
    report = ROOT / f"reports/rigging/ICY_JAVA_BODY_WING_JUMP_CLEARANCE_{breed.upper()}_CURRENT_GEOMETRY.json"
    candidates = []
    for path in LOG_DIR.iterdir():
        if path.name != "latest.log" and path.suffix != ".gz":
            continue
        try:
            content = read_log(path)
        except OSError:
            continue
        rows = [match for match in ROW.finditer(content) if match.group(3) == entity]
        marker = f"Completed Icy procedural body-wing jump-recovery collision audit frames=48 breed=[{entity}]"
        trigger = next((match for match in TRIGGER.finditer(content) if match.group(2) == entity), None)
        if rows and trigger:
            candidates.append((marker in content, len(rows), path.stat().st_mtime, path, content, rows, trigger, marker in content))
    if not candidates:
        raise SystemExit(f"No Icy jump/recovery rows found for {entity}")
    _, _, _, path, content, raw_rows, trigger, complete = max(candidates, key=lambda item: (item[0], item[1], item[2]))
    rows = []
    for match in raw_rows:
        groups = match.groups()
        rows.append({
            "captured_at": groups[0], "sample": int(groups[1]), "entity": groups[2],
            "horse_id": int(groups[3]), "game_time": int(groups[4]),
            "limb_swing": float(groups[5]), "limb_swing_amount": float(groups[6]),
            "body_cuboids": int(groups[7]), "wing_cuboids": int(groups[8]),
            "skipped_degenerate_body_cuboids": int(groups[9]), "pair_hits": int(groups[10]),
            "body_rotation": json.loads(groups[11]), "neck_rotation": json.loads(groups[12]),
            "head_rotation": json.loads(groups[13]),
            "audit_micros": int(groups[14]) if groups[14] else None,
        })
    rows.sort(key=lambda row: row["sample"])
    trigger_time = datetime.strptime(trigger.group(1), "%d%b%Y %H:%M:%S.%f")
    first_capture_time = datetime.strptime(rows[0]["captured_at"], "%d%b%Y %H:%M:%S.%f")
    cue_to_first_capture_ms = round((first_capture_time - trigger_time).total_seconds() * 1000, 3)
    contiguous = len(rows) == 48 and [row["sample"] for row in rows] == list(range(48)) and all(
        rows[index]["game_time"] == rows[index - 1]["game_time"] + 1 for index in range(1, len(rows))
    )
    max_neck_excursion = max(abs(value) for row in rows[:8] for value in row["neck_rotation"])
    max_head_excursion = max(abs(value) for row in rows[:8] for value in row["head_rotation"])
    gate_in_source = "icyBodyAuditHorse.getDeltaMovement().y <= 0.05" in (
        ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/HarnessScreenshots.java"
    ).read_text(encoding="utf-8")
    passed = (
        complete and contiguous and cue_to_first_capture_ms <= 500 and gate_in_source
        and trigger.group(3) == "1.0" and trigger.group(4) == "ZERO"
        and all(row["body_cuboids"] == 21 and row["wing_cuboids"] == 146 for row in rows)
        and all(row["skipped_degenerate_body_cuboids"] == (2 if breed == "andalusian" else 0) and row["pair_hits"] == 0 for row in rows)
        and max_neck_excursion > 0.3 and max_head_excursion > 0.2
    )
    report.parent.mkdir(parents=True, exist_ok=True)
    result = {
        "status": "PASS" if passed else "FAIL",
        "breed": breed,
        "entity_type": entity,
        "source": "Icy Java BhHorseModel/BhEquineGait/BhJumpRig with Forge harness runtime Pegasus wing overlay",
        "sample_interval_seconds": 0.05,
        "sample_count": len(rows),
        "sample_ids": [row["sample"] for row in rows],
        "game_time_start": rows[0]["game_time"] if rows else None,
        "game_time_end": rows[-1]["game_time"] if rows else None,
        "contiguous_game_ticks": contiguous,
        "body_cuboids_per_sample": sorted({row["body_cuboids"] for row in rows}),
        "wing_cuboids_per_sample": sorted({row["wing_cuboids"] for row in rows}),
        "skipped_degenerate_body_cuboids_per_sample": sorted({row["skipped_degenerate_body_cuboids"] for row in rows}),
        "body_wing_pair_hits": sum(row["pair_hits"] for row in rows),
        "distinct_body_rotations": len({tuple(row["body_rotation"]) for row in rows}),
        "distinct_neck_rotations": len({tuple(row["neck_rotation"]) for row in rows}),
        "distinct_head_rotations": len({tuple(row["head_rotation"]) for row in rows}),
        "max_neck_rotation_first_8_samples_radians": max_neck_excursion,
        "max_head_rotation_first_8_samples_radians": max_head_excursion,
        "jump_trigger": {
            "captured_at": trigger.group(1), "entity_type": trigger.group(2),
            "vanilla_execute_riders_jump_scale": float(trigger.group(3)),
            "input": trigger.group(4), "harness_vertical_test_impulse": float(trigger.group(5)),
            "velocity_after_trigger": trigger.group(6), "post_mount_delay_ticks": int(trigger.group(7)),
            "milliseconds_to_first_pose_sample": cue_to_first_capture_ms,
        },
        "first_sample_gate": "Harness waits until horse vertical delta movement exceeds 0.05 before requesting sample 0.",
        "completion_marker_found": complete,
        "run_log": str(path.relative_to(ROOT)).replace("\\", "/"),
        "run_log_sha256": hashlib.sha256(path.read_bytes()).hexdigest(),
        "icy_mod_jar_sha256": hashlib.sha256(JAR.read_bytes()).hexdigest(),
        "samples": rows,
        "limitations": [
            "This run executes vanilla executeRidersJump and the Icy jump cue, with a documented harness vertical impulse used to ensure a synchronized airborne capture.",
            "The 48-frame window includes the takeoff transition and recovery; the first sample is gated on positive vertical movement, but per-frame entity velocity is not serialized in the OBB row.",
            "Synchronized jump screenshots are reported separately; the visual multi-angle runs and OBB sample run are not the same capture session.",
            f"This validates live Icy pose response and wing/body clearance for the {breed.title()} renderer only; it does not retarget the pose to production GeckoLib or validate rider clearance.",
        ],
    }
    report.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"status={result['status']} breed={breed} samples={len(rows)} hits={result['body_wing_pair_hits']} "
          f"cue_to_first_sample_ms={cue_to_first_capture_ms} log={result['run_log']}")
    if not passed:
        raise SystemExit(1)


if __name__ == "__main__":
    main()
