from __future__ import annotations
import json
import hashlib
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SEQUENCES = (
    "pegasus_bank_left", "pegasus_bank_right", "pegasus_brake", "pegasus_dive",
    "pegasus_flap", "pegasus_fold", "pegasus_glide", "pegasus_land",
    "pegasus_takeoff", "pegasus_unfold",
)
source_dir = ROOT / "validation/temporary_animations"
frames = []
sources = []
for name in SEQUENCES:
    path = source_dir / f"{name}.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    if len(data.get("frames", [])) != data.get("frame_count"):
        raise SystemExit(f"Frame count mismatch in {path}")
    sources.append({"name": name, "path": path.relative_to(ROOT).as_posix(), "sha256": hashlib.sha256(path.read_bytes()).hexdigest(),
                    "frame_count": data["frame_count"], "duration_seconds": data["duration_seconds"]})
    for local_index, row in enumerate(data["frames"]):
        frames.append({**row, "source_sequence": name, "source_frame_index": local_index})
output = {
    "sequence": "pegasus_mounted_clearance_all",
    "status": "TEMPORARY_APPROXIMATION_NOT_ENGINE_VALIDATED",
    "sample_interval_seconds": 0.05,
    "frame_count": len(frames),
    "duration_seconds": sum(item["duration_seconds"] for item in sources),
    "source_sequences": sources,
    "source_frame_count_sum": sum(item["frame_count"] for item in sources),
    "frames": frames,
}
if len(frames) != output["source_frame_count_sum"] or len(sources) != 10:
    raise SystemExit("Unexpected aggregate sequence dimensions")
out_path = source_dir / f"{output['sequence']}.json"
out_path.write_text(json.dumps(output, indent=2) + "\n", encoding="utf-8")
print(f"Wrote {out_path}: {len(sources)} sequences, {len(frames)} frames")
