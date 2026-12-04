#!/usr/bin/env python3
"""Summarize render-time OBB samples for a 50 ms mounted wing sequence."""
from __future__ import annotations

import argparse
import gzip
import hashlib
import json
import re
from pathlib import Path


AUDIT = re.compile(
    r"Rider mesh OBB audit sample=(\d+) pose=(\w+) horse=(\d+) gameTime=(\d+) "
    r"ageTicks=(\d+) riderCubes=(\d+) armorCubes=(\d+) wingCubes=(\d+) "
    r"riderPairHits=(\d+) armorPairHits=(\d+) pairs=\[(.*?)\]"
)


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def read_log(path: Path) -> str:
    if path.suffix.lower() == ".gz":
        with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
            return stream.read()
    return path.read_text(encoding="utf-8", errors="replace")


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--name", default="pegasus_flap")
    parser.add_argument("--log", required=True, type=Path)
    parser.add_argument("--sequence", required=True, type=Path)
    parser.add_argument("--geometry", required=True, type=Path)
    parser.add_argument("--output", required=True, type=Path)
    parser.add_argument("--armor-label", default="diamond", help="Armor material label recorded in the report")
    args = parser.parse_args()

    sequence = json.loads(args.sequence.read_text(encoding="utf-8"))
    sequence_name = sequence["sequence"]
    lines = read_log(args.log).splitlines()
    rows = []
    for line in lines:
        match = AUDIT.search(line)
        if not match or match.group(2) != f"{sequence_name}_50ms":
            continue
        sample, _, horse, game_time, age, rider_count, armor_count, wing_count, hits, armor_hits, pairs = match.groups()
        frame = sequence["frames"][int(sample)]
        rows.append({
            "frame": int(sample), "time_ms": frame["time_ms"], "horse_id": int(horse),
            "source_sequence": frame.get("source_sequence", sequence_name),
            "source_frame_index": frame.get("source_frame_index", int(sample)),
            "game_time": int(game_time), "rider_sample_age_ticks": int(age),
            "rider_cuboids": int(rider_count), "armor_cuboids": int(armor_count), "wing_cuboids": int(wing_count),
            "pair_hits": int(hits), "armor_pair_hits": int(armor_hits),
            "reported_pairs_first_24": pairs.split(", ") if pairs else [],
        })

    rows.sort(key=lambda row: row["frame"])
    expected = sequence["frame_count"]
    if len(rows) != expected or [row["frame"] for row in rows] != list(range(expected)):
        raise SystemExit(f"Expected ordered frames 0..{expected - 1}; found {len(rows)} samples")
    if any(row["rider_sample_age_ticks"] != 0 for row in rows):
        raise SystemExit("At least one rider mesh sample is not synchronized to the wing render")

    hits = sum(row["pair_hits"] for row in rows)
    armor_hits = sum(row["armor_pair_hits"] for row in rows)
    armor_counts = sorted({row["armor_cuboids"] for row in rows})
    armor_present = all(row["armor_cuboids"] > 0 for row in rows)
    report = {
        "status": "PASS_ZERO_RIDER_MESH_OBB_CONTACTS" if hits == 0 and armor_hits == 0 else "REVIEW_REQUIRED_RIDER_MESH_OBB_CONTACTS",
        "run": args.name,
        "scenario": (f"Mounted rider wearing full {args.armor_label} armor during {expected} samples across ten temporary Pegasus sequences"
                     if armor_present and sequence.get("source_sequences") else
                     f"Mounted rider wearing full {args.armor_label} armor during the {expected}-frame temporary Pegasus flap sequence"
                     if armor_present else "Mounted rider body during the temporary Pegasus flap sequence"),
        "engine": {"minecraft": "1.20.1", "forge": "47.4.28", "icy_better_horses": "2.1.8", "geckolib": "4.8.6", "java": "17"},
        "method": "Isolated Forge runClient harness applies each temporary sequence frame directly to the live wing ModelParts. RenderPlayerEvent.Post captures transformed rider ModelPart cube corners; the horse renderer transforms live wing cube corners; 15-axis OBB SAT runs during the same render tick.",
        "sequence": {"path": str(args.sequence.resolve()), "name": sequence["sequence"],
                     "sha256": sha256(args.sequence), "duration_seconds": sequence["duration_seconds"],
                     "sample_interval_seconds": sequence["sample_interval_seconds"],
                     "frame_count": expected, "status": sequence["status"],
                     "source_sequences": sequence.get("source_sequences", [])},
        "geometry": {"path": str(args.geometry.resolve()), "sha256": sha256(args.geometry)},
        "runclient_log": str(args.log.resolve()),
        "runclient_log_sha256": sha256(args.log),
        "audit": {"expected_samples": expected, "actual_samples": len(rows), "pair_hits": hits,
                  "armor_pair_hits": armor_hits,
                  "zero_hit_frames": sum(row["pair_hits"] == 0 for row in rows),
                  "rider_cuboids_per_sample": sorted({row["rider_cuboids"] for row in rows}),
                  "armor_cuboids_per_sample": armor_counts,
                  "armor_present_in_every_frame": armor_present,
                  "wing_cuboids_per_sample": sorted({row["wing_cuboids"] for row in rows}),
                  "sample_age_ticks": sorted({row["rider_sample_age_ticks"] for row in rows}),
                  "hit_count_definition": "Wing-cube/player-body-cube and wing-cube/visible-armor-cube OBB intersections; rider base and clothing cubes are independently counted."},
        "sequence_summaries": {name: {
            "frames": sum(row["source_sequence"] == name for row in rows),
            "rider_pair_hits": sum(row["pair_hits"] for row in rows if row["source_sequence"] == name),
            "armor_pair_hits": sum(row["armor_pair_hits"] for row in rows if row["source_sequence"] == name),
            "zero_hit_frames": sum(row["pair_hits"] == 0 and row["armor_pair_hits"] == 0 for row in rows if row["source_sequence"] == name),
        } for name in dict.fromkeys(row["source_sequence"] for row in rows)},
        "limitations": [
            "This sequence is a temporary pose approximation driven through the validation overlay, not a production GeckoLib animation hookup.",
            *([f"Full {args.armor_label} rider armor was present during all samples; other armor models/finishes were not tested."] if armor_present else ["No worn armor cuboids were present during this run; armor clearance is not covered."]),
            "The result applies to the geometry hash and Icy Andalusian mount/tack setup recorded above; this temporary sequence does not validate packaged production animation interpolation.",
        ],
        "frames": rows,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(f"{report['status']}: {len(rows)} frames, {hits} pair hits, geometry sha256={report['geometry']['sha256']}")


if __name__ == "__main__":
    main()
