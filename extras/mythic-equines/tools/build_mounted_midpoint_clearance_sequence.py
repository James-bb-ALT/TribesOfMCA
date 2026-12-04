from __future__ import annotations
import hashlib
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
NAMES = (
    "pegasus_bank_left", "pegasus_bank_right", "pegasus_brake", "pegasus_dive",
    "pegasus_flap", "pegasus_fold", "pegasus_glide", "pegasus_land",
    "pegasus_takeoff", "pegasus_unfold",
)
sources = []
frames = []
source_dir = ROOT / "validation/temporary_animations"
for name in NAMES:
    path = source_dir / f"{name}.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    rows = data.get("frames", [])
    if len(rows) != data.get("frame_count") or len(rows) < 2:
        raise SystemExit(f"Invalid source sequence dimensions: {path}")
    sources.append({"name": name, "path": path.relative_to(ROOT).as_posix(),
                    "sha256": hashlib.sha256(path.read_bytes()).hexdigest(),
                    "frame_count": len(rows), "duration_seconds": data["duration_seconds"],
                    "midpoint_count": len(rows) - 1})
    for interval, (left, right) in enumerate(zip(rows, rows[1:])):
        left_channels, right_channels = left["bone_rotations"], right["bone_rotations"]
        rotations = {}
        for bone in left_channels.keys() | right_channels.keys():
            a = left_channels.get(bone, [0.0, 0.0, 0.0])
            b = right_channels.get(bone, [0.0, 0.0, 0.0])
            if len(a) != len(b):
                raise SystemExit(f"Rotation channel shape changed: {name}/{bone}")
            rotations[bone] = [(float(x) + float(y)) * 0.5 for x, y in zip(a, b)]
        t = (float(left["time_seconds"]) + float(right["time_seconds"])) * 0.5
        frames.append({"time_seconds": t, "time_ms": int(round(t * 1000)),
                       "bone_rotations": rotations, "source_sequence": name,
                       "source_frame_index": interval, "source_interval": [interval, interval + 1]})
output = {
    "sequence": "pegasus_mounted_clearance_midpoints",
    "status": "TEMPORARY_LINEAR_INTERPOLATION_MIDPOINT_SIMULATION_NOT_ENGINE_VALIDATED",
    "sample_interval_seconds": 0.025,
    "frame_count": len(frames),
    "duration_seconds": sum(row["duration_seconds"] for row in sources),
    "interpolation": "Component-wise arithmetic midpoint for each Euler rotation channel, matching audit_pegasus_midpoint_clearance.py.",
    "source_sequences": sources,
    "source_frame_count_sum": sum(row["frame_count"] for row in sources),
    "frames": frames,
}
if len(sources) != 10 or len(frames) != sum(row["midpoint_count"] for row in sources):
    raise SystemExit("Aggregate midpoint sequence dimensions mismatch")
out = source_dir / f"{output['sequence']}.json"
out.write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
print(f"Wrote {out}: {len(sources)} sequences, {len(frames)} interpolated midpoint poses")
