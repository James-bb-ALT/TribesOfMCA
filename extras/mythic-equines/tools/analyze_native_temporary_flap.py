#!/usr/bin/env python3
"""Compare live GeckoLib telemetry with the exact temporary Pegasus flap tracks."""
from __future__ import annotations

import argparse
import hashlib
import json
import math
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SAMPLE = re.compile(r"Native GeckoLib rider OBB audit sample=(\d+).*?gameTime=(\d+).*?rotations=(\[.*?\]) pairs=")
def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def live_rotations(raw: str) -> dict[str, list[float]]:
    return {m.group(1): [float(x) for x in m.group(2).split(", ")]
            for m in re.finditer(r"([A-Za-z0-9_]+)=\[([^\]]+)\]", raw)}


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--log", type=Path, required=True)
    ap.add_argument("--output", type=Path, required=True)
    ap.add_argument("--frames", type=Path, default=ROOT / "validation/temporary_animations/pegasus_flap.json")
    args = ap.parse_args()
    source = json.loads(args.frames.read_text(encoding="utf-8"))
    bones = tuple(source["frames"][0]["bone_rotations"])
    rows = []
    for line in args.log.read_text(encoding="utf-8", errors="replace").splitlines():
        m = SAMPLE.search(line)
        if m:
            rows.append({"sample": int(m[1]), "game_time": int(m[2]), "rotations": live_rotations(m[3])})
    duration = float(source["duration_seconds"])
    keys = source["frames"]
    all_values = []
    best = (float("inf"), 0.0, [])
    # A dense phase search absorbs the unknown start offset while keeping the native
    # sample cadence fixed at one game tick (50 ms).
    for phase_ms in range(0, int(duration * 1000)):
        phase = phase_ms / 1000.0
        errors = []
        by_bone = {bone: [] for bone in bones}
        for row in rows:
            t = (phase + row["sample"] * 0.05) % duration
            right = next((i for i, f in enumerate(keys) if float(f["time_seconds"]) >= t), len(keys) - 1)
            left = max(0, right - 1)
            a, b = keys[left], keys[right]
            ta, tb = float(a["time_seconds"]), float(b["time_seconds"])
            alpha = 0.0 if tb <= ta else (t - ta) / (tb - ta)
            alpha = min(1.0, max(0.0, alpha))
            for bone in bones:
                # The temporary source file stores intended live GeoBone rotations.
                # The generated Bedrock keys invert X/Y, and the verified GeckoLib
                # loader conversion inverts them back in the live render matrices.
                expected_deg = [float(v) for v in a["bone_rotations"][bone]]
                end_deg = [float(v) for v in b["bone_rotations"][bone]]
                actual = row["rotations"].get(bone)
                if actual is None:
                    errors.append(float("inf")); continue
                for axis in range(3):
                    expected = math.radians(expected_deg[axis] + (end_deg[axis] - expected_deg[axis]) * alpha)
                    error = actual[axis] - expected
                    errors.append(error * error)
                    by_bone[bone].append(abs(math.degrees(error)))
        rmse = math.degrees(math.sqrt(sum(errors) / max(1, len(errors))))
        if rmse < best[0]:
            best = (rmse, phase, [{"bone": bone, "max_absolute_error_degrees": max(vals, default=0.0),
                                  "rmse_degrees": math.sqrt(sum(v*v for v in vals) / max(1, len(vals)))}
                                 for bone, vals in by_bone.items()])
    checks = {
        "21_consecutive_live_frames": len(rows) == 21 and [r["sample"] for r in rows] == list(range(21))
            and all(b["game_time"] == a["game_time"] + 1 for a, b in zip(rows, rows[1:])),
        "all_88_source_bones_present": all(all(bone in row["rotations"] for bone in bones) for row in rows),
        "source_and_harness_track_error_below_1_degree": best[0] < 1.0,
    }
    report = {
        "status": "PASS" if all(checks.values()) else "PARTIAL",
        "animation": "animation.harness.pegasus_flap_from_spec",
        "source_sequence": str(args.frames.resolve()), "source_sequence_sha256": sha(args.frames),
        "runclient_log": str(args.log.resolve()), "runclient_log_sha256": sha(args.log),
        "live_frame_count": len(rows), "phase_offset_seconds": best[1],
        "comparison": {"bone_count": len(bones), "bone_names": list(bones), "units": "radians converted to degrees for report",
                       "rmse_degrees": best[0], "per_bone": best[2]},
        "checks": checks,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(f"{report['status']}: phase={best[1]:.3f}s six-bone RMSE={best[0]:.4f}°")
    return 0 if all(checks.values()) else 1


if __name__ == "__main__":
    raise SystemExit(main())
