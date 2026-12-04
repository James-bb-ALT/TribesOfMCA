#!/usr/bin/env python3
"""Generate a private, non-promoted horn-ridge proportion trial."""
from __future__ import annotations

import argparse
import hashlib
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json"


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--height-scale", type=float, required=True)
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    if not 1.0 < args.height_scale <= 4.0:
        raise SystemExit("height scale must be > 1.0 and <= 4.0")

    data = json.loads(SOURCE.read_text(encoding="utf-8"))
    bones = data["minecraft:geometry"][0]["bones"]
    horn = next(row for row in bones if row["name"] == "horn_root")
    cubes = horn["cubes"]
    if len(cubes) != 13:
        raise SystemExit(f"Expected 7 axial horn cubes and 6 ridge cubes; found {len(cubes)}")

    changes = []
    for index, cube in enumerate(cubes[7:]):
        old_height = cube["size"][1]
        new_height = round(old_height * args.height_scale, 5)
        cube["origin"][1] = round(cube["origin"][1] - (new_height - old_height) / 2, 5)
        cube["size"][1] = new_height
        changes.append({
            "ridge_index": index,
            "old_height": old_height,
            "new_height": new_height,
            "center_preserved": True,
        })

    output = args.output if args.output.is_absolute() else ROOT / args.output
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(data, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({
        "status": "NON_PROMOTED_VISUAL_TRIAL",
        "source": str(SOURCE.resolve()),
        "source_sha256": hashlib.sha256(SOURCE.read_bytes()).hexdigest(),
        "output": str(output.resolve()),
        "output_sha256": hashlib.sha256(output.read_bytes()).hexdigest(),
        "height_scale": args.height_scale,
        "axial_cubes_unchanged": 7,
        "ridge_cubes_modified": len(changes),
        "changes": changes,
        "production_geometry_modified": False,
    }, indent=2))


if __name__ == "__main__":
    main()
