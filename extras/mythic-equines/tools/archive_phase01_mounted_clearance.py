#!/usr/bin/env python3
"""Archive the current-hash 32-view mounted Forge clearance capture suite."""
from __future__ import annotations

import hashlib
import json
import re
import shutil
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parents[1]
LOG = ROOT / "local_development/forge_harness/run/logs/latest.log"
SOURCE_SCREENSHOTS = ROOT / "local_development/forge_harness/run/screenshots"
GEOMETRY = ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json"
OVERLAY = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/IcyWingOverlayGeometry.java"
OUT = ROOT / "renders/in_game/phase01_current_mounted_clearance"
REPORT = ROOT / "reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"

CAPTURE = re.compile(
    r"Mounted Icy clearance capture pose=(\w+) angle=(\w+) tick=(\d+): Saved screenshot as ([\w_]+)"
)
AUDIT = re.compile(
    r"Rider mesh OBB audit sample=(\d+) pose=(\w+) horse=(\d+) gameTime=(\d+) ageTicks=(\d+) "
    r"riderYaw=([-\d.E]+) riderBodyYaw=([-\d.E]+) riderHeadYaw=([-\d.E]+) "
    r"riderCubes=(\d+) armorCubes=(\d+) wingCubes=(\d+) riderPairHits=(\d+) armorPairHits=(\d+) pairs=\[(.*?)\]"
)


def sha256(path: Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            h.update(block)
    return h.hexdigest()


def main() -> None:
    text = LOG.read_text(encoding="utf-8", errors="replace")
    captures = []
    for pose, angle, tick, filename in CAPTURE.findall(text):
        src = SOURCE_SCREENSHOTS / filename
        if not src.is_file():
            raise SystemExit(f"Missing Forge screenshot: {src}")
        dst = OUT / f"{pose.lower()}_{angle}_{tick}.png"
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(src, dst)
        with Image.open(dst) as im:
            dimensions = [im.width, im.height]
        captures.append({"pose": pose.lower(), "angle": angle, "tick": int(tick),
                         "screenshot": str(dst.resolve()), "path_relative": dst.relative_to(ROOT).as_posix(),
                         "resolution_px": dimensions, "screenshot_sha256": sha256(dst)})

    audits = []
    for match in AUDIT.finditer(text):
        (tick, pose, horse, game_time, age, rider_yaw, body_yaw, head_yaw,
         rider_cubes, armor_cubes, wing_cubes, rider_hits, armor_hits, pairs) = match.groups()
        audits.append({"tick": int(tick), "pose": pose.lower(), "horse_id": int(horse),
                       "game_time": int(game_time), "rider_sample_age_ticks": int(age),
                       "rider_yaw": float(rider_yaw), "rider_body_yaw": float(body_yaw),
                       "rider_head_yaw": float(head_yaw), "rider_cuboids": int(rider_cubes),
                       "armor_cuboids": int(armor_cubes), "wing_cuboids": int(wing_cubes),
                       "rider_pair_hits": int(rider_hits), "armor_pair_hits": int(armor_hits),
                       "pairs": pairs.split(", ") if pairs else []})

    captures.sort(key=lambda row: (row["tick"], row["angle"]))
    capture_ticks = {r["tick"] for r in captures}
    audits = [row for row in audits if row["tick"] in capture_ticks]
    audits.sort(key=lambda row: row["tick"])
    expected = {(r["pose"], r["angle"], r["tick"]) for r in captures}
    audit_ticks = {row["tick"] for row in audits}
    if len(captures) != 32 or len(expected) != 32:
        raise SystemExit(f"Expected 32 unique screenshots; found {len(captures)}")
    if len(audits) != 32 or audit_ticks != {r["tick"] for r in captures}:
        raise SystemExit(f"Expected 32 synchronized OBB audits; found {len(audits)}")

    hit_rows = [row for row in audits if row["rider_pair_hits"] or row["armor_pair_hits"]]
    report = {
        "status": "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT" if not hit_rows else "REVIEW_REQUIRED_CONTACTS",
        "run": "Forge 1.20.1 isolated runClient, fresh run after regenerating the native wing layer from active geometry",
        "engine": {"minecraft": "1.20.1", "forge": "47.4.28", "icys_better_horses": "2.1.8-forge-1.20.1", "geckolib": "4.8.6", "java": "17"},
        "scenario": "Icy Andalusian horse body and tack with current Pegasus wing overlay, mounted player wearing full diamond armor",
        "geometry": {"path": str(GEOMETRY.resolve()), "sha256": sha256(GEOMETRY),
                      "wing_overlay_source": str(OVERLAY.resolve()), "wing_overlay_source_sha256": sha256(OVERLAY),
                      "wing_overlay_generation": "tools/build_icy_wing_overlay.py from active Pegasus geometry; 62 bones, 146 cubes"},
        "geometry_sha256": sha256(GEOMETRY),
        "runclient_log": str(LOG.resolve()), "runclient_log_sha256": sha256(LOG),
        "coverage": {"poses": sorted({r["pose"] for r in captures}), "angles": sorted({r["angle"] for r in captures}),
                     "screenshots": len(captures), "synchronized_obb_audits": len(audits),
                     "sample_interval_seconds": "static pose snapshots; 4 projections per pose"},
        "audit": {"actual_samples": len(audits),
                          "rider_pair_hits": sum(r["rider_pair_hits"] for r in audits),
                          "diamond_armor_pair_hits": sum(r["armor_pair_hits"] for r in audits),
                          "rider_pair_frame_hits": sum(bool(r["rider_pair_hits"]) for r in audits),
                          "armor_pair_frame_hits": sum(bool(r["armor_pair_hits"]) for r in audits),
                          "armor_present_in_every_frame": all(r["armor_cuboids"] == 10 for r in audits),
                          "pair_hits": sum(r["rider_pair_hits"] for r in audits),
                          "armor_pair_hits": sum(r["armor_pair_hits"] for r in audits),
                          "zero_hit_samples": sum(not r["rider_pair_hits"] and not r["armor_pair_hits"] for r in audits),
                          "rider_cuboids_per_sample": sorted({r["rider_cuboids"] for r in audits}),
                          "armor_cuboids_per_sample": sorted({r["armor_cuboids"] for r in audits}),
                          "wing_cuboids_per_sample": sorted({r["wing_cuboids"] for r in audits}),
                          "rider_sample_age_ticks": sorted({r["rider_sample_age_ticks"] for r in audits})},
        "limitations": ["This validates the current temporary Pegasus wing pose overlay on Icy Andalusian body/tack, not packaged Mythic Equines gameplay or original Icy animation retargeting.",
                        "Mounted rider and diamond armor only; other armor finishes are not covered by this suite.",
                        "Rear views can visually occlude the horse body behind the rider; side and elevated views show the body."],
        "captures": captures,
        "obb_audits": audits,
    }
    REPORT.parent.mkdir(parents=True, exist_ok=True)
    REPORT.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"{report['status']}: {len(captures)} renders, {len(audits)} synchronized OBB samples, "
          f"{len(hit_rows)} hit samples, geometry sha256={report['geometry']['sha256']}")


if __name__ == "__main__":
    main()
