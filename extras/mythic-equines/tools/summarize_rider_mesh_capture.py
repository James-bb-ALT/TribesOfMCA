#!/usr/bin/env python3
"""Summarize one synchronized Forge rider/wing OBB capture suite."""
from __future__ import annotations

import argparse
import hashlib
import json
import re
import shutil
from pathlib import Path

from PIL import Image


AUDIT = re.compile(
    r"Rider mesh OBB audit sample=(\d+) pose=(\w+) horse=(\d+) gameTime=(\d+) "
    r"ageTicks=(\d+) riderCubes=(\d+) armorCubes=(\d+) wingCubes=(\d+) "
    r"riderPairHits=(\d+) armorPairHits=(\d+) pairs=\[(.*?)\]"
)
CAPTURE = re.compile(r"mythic_equines_harness_clearance_(?P<pose>upstroke_sweep_a|upstroke_sweep_b|fully_open|half_open|downstroke|upstroke|folded|glide)(?:_(?P<tag>.+?))?_(?P<angle>rear|left|elevated|right)_tick_(?P<tick>\d+)")


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--name", required=True)
    parser.add_argument("--log", type=Path, required=True)
    parser.add_argument("--screenshots", type=Path, required=True)
    parser.add_argument("--geometry", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    parser.add_argument("--require-armor", action="store_true", help="Require visible rider armor in every captured pose/view")
    parser.add_argument("--armor-label", default="diamond", help="Armor material label recorded in the report")
    parser.add_argument("--capture-tag", default="", help="Filter screenshots using their capture tag, e.g. diamond_all_poses")
    parser.add_argument("--copy-to", type=Path, help="Copy matched screenshots into this curated evidence directory")
    args = parser.parse_args()

    rows = []
    static_poses = {"folded", "glide", "half_open", "upstroke", "downstroke", "fully_open", "upstroke_sweep_a", "upstroke_sweep_b"}
    for line in args.log.read_text(encoding="utf-8", errors="replace").splitlines():
        match = AUDIT.search(line)
        if not match:
            continue
        tick, pose, horse, game_time, age, rider_count, armor_count, wing_count, hits, armor_hits, pairs = match.groups()
        if pose.lower() not in static_poses:
            continue
        pairs = pairs.split(", ") if pairs else []
        rows.append({
            "capture_tick": int(tick), "pose": pose.lower(), "horse_id": int(horse),
            "game_time": int(game_time), "rider_sample_age_ticks": int(age),
            "rider_cuboids": int(rider_count), "armor_cuboids": int(armor_count), "wing_cuboids": int(wing_count),
            "pair_hits": int(hits), "armor_pair_hits": int(armor_hits), "reported_pairs_first_24": pairs,
        })

    captures = []
    for row in rows:
        match = next((m for p in args.screenshots.iterdir() if p.is_file()
                      if (m := CAPTURE.search(p.stem)) and int(m.group("tick")) == row["capture_tick"]
                      and m.group("pose").upper() == row["pose"].upper()
                      and (m.group("tag") or "") == args.capture_tag), None)
        if match is None:
            raise SystemExit(f"Missing screenshot for audit sample tick={row['capture_tick']} pose={row['pose']}")
        image_path = next(p for p in args.screenshots.iterdir() if p.is_file() and p.stem == match.string)
        source_image_path = image_path
        if args.copy_to:
            args.copy_to.mkdir(parents=True, exist_ok=True)
            image_path = args.copy_to / (image_path.name if image_path.suffix.lower() == ".png" else image_path.name + ".png")
            shutil.copy2(source_image_path, image_path)
        with Image.open(image_path) as image:
            width, height = image.size
        captures.append({
            **row, "angle": match.group("angle"), "screenshot": str(image_path.resolve()),
            "source_screenshot": str(source_image_path.resolve()) if args.copy_to else None,
            "resolution_px": [width, height], "screenshot_sha256": sha256(image_path),
        })

    if len(captures) != 32:
        raise SystemExit(f"Expected 32 synchronized samples, found {len(captures)}")
    if len({(r["capture_tick"], r["pose"]) for r in captures}) != 32:
        raise SystemExit("Duplicate pose/tick audit sample detected")
    if any(r["rider_sample_age_ticks"] != 0 for r in captures):
        raise SystemExit("At least one rider sample is from a different game tick")
    if args.require_armor and any(r["armor_cuboids"] <= 0 for r in captures):
        raise SystemExit("Expected visible rider armor in every synchronized pose/view capture")

    summaries = {}
    for pose in dict.fromkeys(r["pose"] for r in captures):
        values = sorted(r["pair_hits"] for r in captures if r["pose"] == pose)
        summaries[pose] = {
            "samples": len(values), "min_pair_hits": values[0],
            "median_pair_hits": values[len(values) // 2], "max_pair_hits": values[-1],
            "pair_hits_by_view": [r["pair_hits"] for r in captures if r["pose"] == pose],
        }
    rider_pair_hits = sum(r["pair_hits"] for r in captures)
    armor_pair_hits = sum(r["armor_pair_hits"] for r in captures)

    report = {
        "status": "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT" if rider_pair_hits == 0 and armor_pair_hits == 0 else "REVIEW_REQUIRED_RENDER_TIME_OBB_CONTACTS",
        "run": args.name,
        "scenario": f"Mounted Icy Andalusian with full {args.armor_label} rider armor; eight static wing poses × four views" if args.require_armor else "Mounted rider body clearance across eight static wing poses × four views",
        "method": "Forge RenderPlayerEvent.Post captures actual posed player ModelPart cuboids; a Mixin captures visible HumanoidArmorLayer ModelPart cuboids; wing layer transforms exported GeoModel ModelParts in its live horse renderer stack; OBB SAT uses same-render-tick transformed cube corners.",
        "engine": {"minecraft": "1.20.1", "forge": "47.4.28", "icy_better_horses": "2.1.8", "java": "17"},
        "geometry": {"path": str(args.geometry.resolve()), "sha256": sha256(args.geometry)},
        "audit": {
            "expected_samples": 32, "actual_samples": len(captures),
            "poses": list(summaries), "views_per_pose": 4,
            "rider_pair_frame_hits": rider_pair_hits, "armor_pair_frame_hits": armor_pair_hits,
            "rider_cuboids_per_sample": sorted(set(r["rider_cuboids"] for r in captures)),
            "armor_cuboids_per_sample": sorted(set(r["armor_cuboids"] for r in captures)),
            "wing_cuboids_per_sample": sorted(set(r["wing_cuboids"] for r in captures)),
            "rider_sample_age_ticks": sorted(set(r["rider_sample_age_ticks"] for r in captures)),
            "pair_hits_are": "count of wing-cube/player-body-cube OBB pairs that intersect, not unique surfaces or severity; duplicate base/outer clothing layers are included",
            "poses_summary": summaries,
        },
        "limitations": [
            "Player cuboids include overlapping base and clothing overlay layers, so pair_hits are conservative and can count the same visible region more than once.",
            *([f"This checks full {args.armor_label} rider armor only; other armor models/finishes are not included."] if args.require_armor else ["This audit measures rider body mesh only; rider equipment and horse equipment are not part of the player mesh comparison."]),
            "SAT proves cuboid volume overlap for captured static poses; it does not judge whether a contact is visually acceptable or test interpolation between these samples.",
        ],
        "captures": captures,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(f"Wrote {args.output}: {len(captures)} captures, {len(summaries)} poses, geometry sha256={report['geometry']['sha256']}")


if __name__ == "__main__":
    main()
