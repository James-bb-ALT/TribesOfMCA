#!/usr/bin/env python3
"""Create a non-production Pegasus geometry candidate for clearance review."""
from __future__ import annotations

import argparse
import hashlib
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DEFAULT_SOURCE = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"


def is_target_bone(name: str) -> bool:
    if not name.startswith(("wing_l_secondary_", "wing_r_secondary_", "wing_l_covert_", "wing_r_covert_")):
        return False
    suffix = name.rsplit("_", 1)[-1]
    return suffix.isdigit() and 1 <= int(suffix) <= 4


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--source", type=Path, default=DEFAULT_SOURCE)
    parser.add_argument("--output", type=Path, required=True)
    parser.add_argument("--offset", type=float, default=3.0,
                        help="model units to shift inner feathers outward on both sides")
    args = parser.parse_args()

    doc = json.loads(args.source.read_text(encoding="utf-8"))
    bones = doc["minecraft:geometry"][0]["bones"]
    selected = [bone for bone in bones if is_target_bone(bone["name"])]
    if len(selected) != 16:
        raise SystemExit(f"Expected 16 mirrored secondary/covert bones, found {len(selected)}")

    for bone in selected:
        delta = args.offset if bone["name"].startswith("wing_l_") else -args.offset
        bone.setdefault("pivot", [0.0, 0.0, 0.0])[0] += delta
        for cube in bone.get("cubes", []):
            cube["origin"][0] += delta
            if "pivot" in cube:
                cube["pivot"][0] += delta

    output = args.output.resolve()
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(doc, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"source": str(args.source.resolve()), "output": str(output),
                      "offset_model_units": args.offset, "bones_moved": len(selected),
                      "sha256": hashlib.sha256(output.read_bytes()).hexdigest()}))


if __name__ == "__main__":
    main()
