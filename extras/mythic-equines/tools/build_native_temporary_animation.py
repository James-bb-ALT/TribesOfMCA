#!/usr/bin/env python3
"""Add the exact temporary Pegasus flap sequence to the isolated GeckoLib harness."""
from __future__ import annotations

import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "validation/temporary_animations/pegasus_flap.json"
TARGET = ROOT / "local_development/forge_harness/src/main/resources/assets/mythicequineharness/animations/harness.animation.json"
GEOMETRY = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
CLIP = "animation.harness.pegasus_flap_from_spec"


def main() -> None:
    sequence = json.loads(SOURCE.read_text(encoding="utf-8"))
    document = json.loads(TARGET.read_text(encoding="utf-8"))
    frames = sequence["frames"]
    geometry = json.loads(GEOMETRY.read_text(encoding="utf-8"))
    geometry_bones = {bone["name"]: bone for bone in geometry["minecraft:geometry"][0]["bones"]}
    expected_bones = set(geometry_bones)
    if any(set(frame["bone_rotations"]) != expected_bones for frame in frames):
        raise SystemExit("temporary animation bone set differs from harness clip")
    rotations: dict[str, dict[str, list[float]]] = {bone: {} for bone in sorted(expected_bones)}
    for frame in frames:
        time = f"{float(frame['time_seconds']):.3f}".rstrip("0").rstrip(".")
        for bone, xyz in frame["bone_rotations"].items():
            # GeckoLib composes the clip with each bone's bind rotation. The
            # GeoModel bind itself is reflected on X/Y in the live GeoBone, so
            # invert the delta from that live bind to reach the source's absolute
            # live rotation. This preserves the same source-angle convention used
            # by the validated main wing joints, including pre-rotated feathers.
            base = [float(v) for v in geometry_bones[bone].get("rotation", [0, 0, 0])]
            live_bind = [-base[0], -base[1], base[2]]
            delta = [float(xyz[i]) - live_bind[i] for i in range(3)]
            rotations[bone][time] = [-delta[0], -delta[1], delta[2]]
    document["animations"][CLIP] = {
        "loop": True,
        "animation_length": float(sequence["duration_seconds"]),
        "bones": {bone: {"rotation": keys} for bone, keys in rotations.items()},
    }
    TARGET.write_text(json.dumps(document, indent=2) + "\n", encoding="utf-8")
    print(f"Wrote {CLIP}: {len(frames)} frames, {len(expected_bones)} bones, {TARGET}")


if __name__ == "__main__":
    main()
