#!/usr/bin/env python3
"""Validate Forge runtime OBB samples for Icy Java horse gait overlays."""
from __future__ import annotations

import gzip
import hashlib
import json
import re
import shutil
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1]
LOG_DIR = ROOT / "local_development/forge_harness/run/logs"
JAR = ROOT / "local_development/forge_harness/libs/icys-better-horses-2.1.8-forge-1.20.1.jar"
PATTERN = re.compile(
    r"Icy body-wing OBB audit sample=(\d+) breed=([^ ]+) horse=(\d+) gameTime=(\d+) "
    r"limbSwing=([^ ]+) limbSwingAmount=([^ ]+) bodyCuboids=(\d+) wingCuboids=(\d+) "
    r"skippedDegenerateBodyCuboids=(\d+) pairHits=(\d+) bodyRotation=(\[[^]]+\]) "
    r"neckRotation=(\[[^]]+\]) headRotation=(\[[^]]+\])(?: auditMicros=(\d+))?"
)


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def logs():
    for path in sorted(LOG_DIR.iterdir()):
        if path.name == "latest.log":
            yield path, path.read_text(encoding="utf-8", errors="replace")
        elif path.suffix == ".gz":
            try:
                with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
                    yield path, stream.read()
            except OSError:
                continue


def capture(breed: str) -> dict:
    entity = f"entity.icys-better-horses.{breed}_horse"
    candidates = []
    for path, content in logs():
        rows = [m.groups() for m in PATTERN.finditer(content) if m.group(2) == entity]
        complete = f"Completed Icy procedural body-wing collision audit frames=48 breed=[{entity}]" in content
        if rows:
            candidates.append((len(rows), complete, path.stat().st_mtime, path, content, rows))
    if not candidates:
        raise SystemExit(f"No runtime rows found for {entity}")
    _, complete, _, path, content, raw_rows = max(candidates, key=lambda x: (x[1], x[0], x[2]))
    rows = []
    for x in raw_rows:
        rows.append({
            "sample": int(x[0]), "entity": x[1], "horse_id": int(x[2]), "game_time": int(x[3]),
            "limb_swing": float(x[4]), "limb_swing_amount": float(x[5]),
            "body_cuboids": int(x[6]), "wing_cuboids": int(x[7]),
            "skipped_degenerate_body_cuboids": int(x[8]), "pair_hits": int(x[9]),
            "body_rotation": json.loads(x[10]), "neck_rotation": json.loads(x[11]),
            "head_rotation": json.loads(x[12]),
            "audit_micros": int(x[13]) if x[13] else None,
        })
    rows.sort(key=lambda row: row["sample"])
    expected_skipped = 0 if breed == "arabian" else 2
    sample_ids = [r["sample"] for r in rows]
    contiguous_ticks = len(rows) == 48 and all(
        rows[i]["game_time"] == rows[i - 1]["game_time"] + 1 for i in range(1, len(rows))
    )
    active = sum(r["limb_swing_amount"] > .01 for r in rows)
    visual_captures = []
    screenshot_dir = ROOT / "local_development/forge_harness/run/screenshots"
    for frame in (0, 15, 30, 47):
        stem = f"mythic_equines_icy_body_wing_{breed}_frame_{frame:02d}"
        screenshot = screenshot_dir / stem
        if not screenshot.is_file():
            screenshot = screenshot_dir / f"{stem}.png"
        if not screenshot.is_file():
            continue
        with Image.open(screenshot) as image:
            width, height = image.size
            image.verify()
        destination = ROOT / "renders/in_game" / f"{stem}.png"
        destination.parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(screenshot, destination)
        visual_captures.append({
            "visual_sequence_tick": frame,
            "source_file": str(screenshot.relative_to(ROOT)).replace("\\", "/"),
            "path": str(destination.relative_to(ROOT)).replace("\\", "/"),
            "width": width,
            "height": height,
            "sha256": sha(destination),
            "method": "Minecraft Forge Screenshot.grab from live Icy renderer",
            "capture_relation": "separate post-OBB visual sequence; ordinal is not the OBB sample index",
        })
    pass_capture = (
        len(rows) == 48 and sample_ids == list(range(48)) and complete and contiguous_ticks
        and all(r["body_cuboids"] == 21 and r["wing_cuboids"] == 146 for r in rows)
        and all(r["skipped_degenerate_body_cuboids"] == expected_skipped for r in rows)
        and all(r["pair_hits"] == 0 for r in rows)
        and active == 48
        and len({tuple(r["body_rotation"]) for r in rows}) > 1
        and [item["visual_sequence_tick"] for item in visual_captures] == [0, 15, 30, 47]
        and all(item["width"] == 1100 and item["height"] == 720 for item in visual_captures)
    )
    log_bytes = path.read_bytes()
    return {
        "status": "PASS" if pass_capture else "FAIL",
        "breed": breed,
        "entity_type": entity,
        "source": "Icy Better Horses Java procedural renderer with runtime Pegasus overlay",
        "sample_interval_seconds": 0.05,
        "sample_count": len(rows),
        "sample_ids": sample_ids,
        "game_time_start": rows[0]["game_time"] if rows else None,
        "game_time_end": rows[-1]["game_time"] if rows else None,
        "contiguous_game_ticks": contiguous_ticks,
        "limb_swing_amount_active_threshold": 0.01,
        "frames_above_limb_swing_threshold": active,
        "frames_with_any_limb_swing": sum(r["limb_swing_amount"] > 0 for r in rows),
        "body_cuboids_per_sample": sorted({r["body_cuboids"] for r in rows}),
        "wing_cuboids_per_sample": sorted({r["wing_cuboids"] for r in rows}),
        "skipped_degenerate_body_cuboids_per_sample": sorted({r["skipped_degenerate_body_cuboids"] for r in rows}),
        "body_wing_pair_hits": sum(r["pair_hits"] for r in rows),
        "distinct_body_rotations": len({tuple(r["body_rotation"]) for r in rows}),
        "distinct_neck_rotations": len({tuple(r["neck_rotation"]) for r in rows}),
        "distinct_head_rotations": len({tuple(r["head_rotation"]) for r in rows}),
        "audit_micros_max": max((r["audit_micros"] for r in rows if r["audit_micros"] is not None), default=None),
        "audit_micros_mean": (sum(r["audit_micros"] for r in rows if r["audit_micros"] is not None)
                              / sum(r["audit_micros"] is not None for r in rows)) if any(r["audit_micros"] is not None for r in rows) else None,
        "completed_marker_found": complete,
        "run_log": str(path.relative_to(ROOT)).replace("\\", "/"),
        "run_log_sha256": hashlib.sha256(log_bytes).hexdigest(),
        "icy_mod_jar_sha256": sha(JAR),
        "visual_captures": visual_captures,
        "samples": rows,
        "limitations": [
            "Tests body-wing OBB clearance while the overlay inherits the live Icy Java model transforms.",
            "This is not a retargeted Icy flight animation, production add-on integration, or rider/equipment clearance audit.",
        "The OBB window contains 48 consecutive active gait samples. Screenshots are captured in a separate post-audit sequence and are not synchronized to same-ordinal OBB poses.",
            "Degenerate source body cubes are skipped by the OBB collector and counted separately.",
        ],
    }


def main():
    results = []
    for breed in ("arabian", "andalusian"):
        result = capture(breed)
        target = ROOT / f"reports/rigging/ICY_JAVA_BODY_WING_CLEARANCE_{breed.upper()}_CURRENT_GEOMETRY.json"
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
        results.append((breed, result["status"], result["sample_count"], result["frames_above_limb_swing_threshold"], result["body_wing_pair_hits"], result["run_log"]))
    for row in results:
        print("breed=%s status=%s samples=%d active_gait=%d hits=%d log=%s" % row)
    if any(row[1] != "PASS" for row in results):
        raise SystemExit(1)
    build_contact_sheet()


def build_contact_sheet():
    paths = [ROOT / "renders/in_game" / f"mythic_equines_icy_body_wing_{breed}_frame_{frame:02d}.png"
             for breed in ("arabian", "andalusian") for frame in (0, 15, 30, 47)]
    if not all(path.is_file() for path in paths):
        raise SystemExit("Cannot build Icy gait contact sheet: missing screenshots")
    thumb_w, thumb_h, label_h, pad = 440, 288, 34, 12
    sheet = Image.new("RGB", (4 * (thumb_w + pad) + pad, 2 * (thumb_h + label_h + pad) + pad), (232, 232, 232))
    draw = ImageDraw.Draw(sheet)
    for index, path in enumerate(paths):
        breed = "Arabian" if index < 4 else "Andalusian"
        frame = (0, 15, 30, 47)[index % 4]
        x = pad + (index % 4) * (thumb_w + pad)
        y = pad + (index // 4) * (thumb_h + label_h + pad)
        with Image.open(path) as source:
            thumbnail = source.convert("RGB")
            thumbnail.thumbnail((thumb_w, thumb_h), Image.Resampling.LANCZOS)
            sheet.paste(thumbnail, (x, y))
        draw.text((x, y + thumb_h + 4), f"{breed} · visual sequence tick {frame}/47", fill=(25, 25, 25))
    target = ROOT / "renders/contact_sheets/42_icy_java_body_wing_gait_runtime.png"
    target.parent.mkdir(parents=True, exist_ok=True)
    sheet.save(target)


if __name__ == "__main__":
    main()
