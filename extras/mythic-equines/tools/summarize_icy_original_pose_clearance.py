#!/usr/bin/env python3
"""Validate and contact-sheet live Icy graze/rear pose OBB captures."""
from __future__ import annotations

import gzip
import hashlib
import json
import re
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1]
LOG_DIR = ROOT / "local_development/forge_harness/run/logs"
SCREENSHOTS = ROOT / "local_development/forge_harness/run/screenshots"
DEST = ROOT / "renders/in_game"
REPORT = ROOT / "reports/visual/ICY_JAVA_ORIGINAL_POSES_RUNTIME.json"
CONTACT = ROOT / "renders/contact_sheets/44_icy_java_original_poses_runtime.png"
BREEDS = ("arabian", "andalusian")
POSES = ("graze", "rear")
VIEWS = ("front", "left", "rear", "right")
ROW = re.compile(
    r"\[(\d{2}[A-Za-z]{3}\d{4} \d{2}:\d{2}:\d{2}\.\d{3})\].*?"
    r"Icy body-wing OBB audit sample=(\d+) breed=(entity\.icys-better-horses\.(?:arabian|andalusian)_horse) "
    r"horse=(\d+) gameTime=(\d+) limbSwing=([^ ]+) limbSwingAmount=([^ ]+) "
    r"eatAnimation=([^ ]+) standAnimation=([^ ]+) bodyCuboids=(\d+) wingCuboids=(\d+) "
    r"skippedDegenerateBodyCuboids=(\d+) pairHits=(\d+) bodyRotation=(\[[^]]+\]) "
    r"neckRotation=(\[[^]]+\]) headRotation=(\[[^]]+\]).*?"
    r"groundY=([^ \r\n]+) cameraY=([^ \r\n]+) minimumWingYCameraRelative=([^ \r\n]+) groundClearanceWorld=([^ \r\n]+) "
    r"riderPairHits=(-?\d+) riderCubes=(\d+) riderAgeTicks=(-?\d+) armorPairHits=(-?\d+) armorCubes=(\d+)"
)
SHOT = re.compile(
    r"Icy original pose visual screenshot breed=(arabian|andalusian) pose=(graze|rear) "
    r"view=(front|left|rear|right) screenshot=Saved screenshot as "
    r"(mythic_equines_icy_(arabian|andalusian)_(graze|rear)_view_(front|left|rear|right))"
)
DONE = re.compile(
    r"Completed Icy procedural body-wing static-pose collision audit frames=48 "
    r"breed=\[(entity\.icys-better-horses\.(arabian|andalusian)_horse)\] sampling_seconds=0\.05 pose=(graze|rear)"
)


def read_log(path: Path) -> str:
    if path.suffix == ".gz":
        with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
            return stream.read()
    return path.read_text(encoding="utf-8", errors="replace")


def sha(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def main() -> None:
    runs = {}
    for path in LOG_DIR.iterdir():
        if path.name != "latest.log" and path.suffix != ".gz":
            continue
        try:
            log = read_log(path)
        except OSError:
            continue
        for done in DONE.finditer(log):
            key = (done.group(2), done.group(3))
            matches = [row for row in ROW.finditer(log) if row.group(3) == done.group(1)]
            shots = [shot for shot in SHOT.finditer(log) if (shot.group(1), shot.group(2)) == key]
            if matches and len(shots) == 4:
                prior = runs.get(key)
                if prior is None or path.stat().st_mtime > prior[0]:
                    runs[key] = (path.stat().st_mtime, path, log, matches, shots)
    expected = {(breed, pose) for breed in BREEDS for pose in POSES}
    if set(runs) != expected:
        raise SystemExit(f"Expected complete pose runs {sorted(expected)}, found {sorted(runs)}")

    scenarios = []
    image_by_cell = {}
    for breed in BREEDS:
        for pose in POSES:
            _, log_path, log, raw_rows, shots = runs[(breed, pose)]
            rows = []
            for match in raw_rows:
                g = match.groups()
                rows.append({
                    "captured_at": g[0], "sample": int(g[1]), "entity_type": g[2], "horse_id": int(g[3]),
                    "game_time": int(g[4]), "limb_swing": float(g[5]), "limb_swing_amount": float(g[6]),
                    "eat_animation": float(g[7]), "stand_animation": float(g[8]),
                    "body_cuboids": int(g[9]), "wing_cuboids": int(g[10]),
                    "skipped_degenerate_body_cuboids": int(g[11]), "pair_hits": int(g[12]),
                    "body_rotation": json.loads(g[13]), "neck_rotation": json.loads(g[14]),
                    "head_rotation": json.loads(g[15]), "ground_y": float(g[16]), "camera_y": float(g[17]),
                    "minimum_wing_y_camera_relative": float(g[18]), "ground_clearance_world": float(g[19]),
                    "rider_pair_hits": int(g[20]), "rider_cuboids": int(g[21]),
                    "rider_age_ticks": int(g[22]), "rider_armor_pair_hits": int(g[23]),
                    "rider_armor_cuboids": int(g[24]),
                })
            rows.sort(key=lambda row: row["sample"])
            contiguous = len(rows) == 48 and [r["sample"] for r in rows] == list(range(48)) and all(
                rows[i]["game_time"] == rows[i - 1]["game_time"] + 1 for i in range(1, len(rows))
            )
            active_min = min(r["eat_animation"] if pose == "graze" else r["stand_animation"] for r in rows)
            inactive_max = max(r["stand_animation"] if pose == "graze" else r["eat_animation"] for r in rows)
            expected_skips = 2 if breed == "andalusian" else 0
            checks = {
                "contiguous_48_ticks": contiguous,
                "pose_weight_active": active_min >= 0.98,
                "opposite_pose_weight_inactive": inactive_max <= 0.05,
                "body_and_wing_counts": all(r["body_cuboids"] == 21 and r["wing_cuboids"] == 146 for r in rows),
                "known_degenerate_source_cubes_only": all(r["skipped_degenerate_body_cuboids"] == expected_skips for r in rows),
                "zero_body_wing_obb_contacts": all(r["pair_hits"] == 0 for r in rows),
                "wing_ground_clearance_nonnegative": all(r["ground_clearance_world"] >= -0.001 for r in rows),
                "mounted_rider_sample_synchronized": all(r["rider_age_ticks"] in (0, 1) and r["rider_cuboids"] >= 12 for r in rows),
                "zero_wing_rider_obb_contacts": all(r["rider_pair_hits"] == 0 for r in rows),
                "mounted_rider_armor_sample_available": all(r["rider_armor_cuboids"] == 10 for r in rows),
                "zero_wing_rider_armor_obb_contacts": all(r["rider_armor_pair_hits"] == 0 for r in rows),
            }
            shot_records = []
            for shot in shots:
                view, basename = shot.group(3), shot.group(4)
                source = SCREENSHOTS / basename
                if not source.is_file():
                    source = SCREENSHOTS / f"{basename}.png"
                if not source.is_file():
                    raise SystemExit(f"Missing Forge screenshot: {basename}")
                with Image.open(source) as opened:
                    image = opened.convert("RGB")
                if image.size != (1100, 720):
                    raise SystemExit(f"Unexpected screenshot size for {basename}: {image.size}")
                destination = DEST / f"{basename}.png"
                destination.parent.mkdir(parents=True, exist_ok=True)
                image.save(destination, format="PNG")
                image_by_cell[(breed, pose, view)] = image
                shot_records.append({
                    "view": view, "source_file": str(source.relative_to(ROOT)).replace("\\", "/"),
                    "path": str(destination.relative_to(ROOT)).replace("\\", "/"),
                    "width": image.width, "height": image.height, "sha256": sha(destination),
                })
            checks["four_real_forge_views"] = {s["view"] for s in shot_records} == set(VIEWS) and len(shot_records) == 4
            scenarios.append({
                "breed": breed, "pose": pose, "status": "PASS" if all(checks.values()) else "FAIL",
                "sample_count": len(rows), "game_time_start": rows[0]["game_time"], "game_time_end": rows[-1]["game_time"],
                "pose_weight_range": [min(r["eat_animation"] if pose == "graze" else r["stand_animation"] for r in rows),
                                      max(r["eat_animation"] if pose == "graze" else r["stand_animation"] for r in rows)],
                "opposite_pose_weight_max": inactive_max,
                "body_cuboids_per_sample": sorted({r["body_cuboids"] for r in rows}),
                "wing_cuboids_per_sample": sorted({r["wing_cuboids"] for r in rows}),
                "skipped_degenerate_body_cuboids_per_sample": sorted({r["skipped_degenerate_body_cuboids"] for r in rows}),
                "body_wing_pair_hits": sum(r["pair_hits"] for r in rows),
                "minimum_wing_ground_clearance_blocks": min(r["ground_clearance_world"] for r in rows),
                "maximum_wing_ground_clearance_blocks": max(r["ground_clearance_world"] for r in rows),
                "rider_body_pair_hits": sum(r["rider_pair_hits"] for r in rows),
                "rider_armor_pair_hits": sum(r["rider_armor_pair_hits"] for r in rows),
                "distinct_body_neck_head_rotations": [len({tuple(r[k]) for r in rows}) for k in ("body_rotation", "neck_rotation", "head_rotation")],
                "checks": checks, "run_log": str(log_path.relative_to(ROOT)).replace("\\", "/"),
                "run_log_sha256": hashlib.sha256(log_path.read_bytes()).hexdigest(),
                "screenshots": sorted(shot_records, key=lambda row: VIEWS.index(row["view"])),
            })

    thumb_w, thumb_h, label_h, pad = 320, 210, 34, 10
    sheet = Image.new("RGB", (4 * (thumb_w + pad) + pad, 4 * (thumb_h + label_h + pad) + pad), (235, 235, 235))
    draw = ImageDraw.Draw(sheet)
    for row, (breed, pose) in enumerate(( (b, p) for b in BREEDS for p in POSES )):
        for col, view in enumerate(VIEWS):
            x, y = pad + col * (thumb_w + pad), pad + row * (thumb_h + label_h + pad)
            image = image_by_cell[(breed, pose, view)]
            thumb = image.copy()
            thumb.thumbnail((thumb_w, thumb_h), Image.Resampling.LANCZOS)
            sheet.paste(thumb, (x, y))
            draw.text((x, y + thumb_h + 4), f"{breed} {pose} · {view}", fill=(20, 20, 20))
    CONTACT.parent.mkdir(parents=True, exist_ok=True)
    sheet.save(CONTACT)
    result = {
        "status": "PASS" if all(s["status"] == "PASS" for s in scenarios) else "FAIL",
        "source": "Live Icy BhHorseModel/BhEquineGait procedural state, Forge 47.4.28 harness",
        "sampling": {"interval_seconds": 0.05, "ticks_per_scenario": 48, "breed_count": 2, "pose_count": 2},
        "scenario_count": len(scenarios), "sample_count_total": sum(s["sample_count"] for s in scenarios),
        "zero_obb_contact_scenarios": sum(s["body_wing_pair_hits"] == 0 for s in scenarios),
        "scenarios": scenarios, "contact_sheet": str(CONTACT.relative_to(ROOT)).replace("\\", "/"),
        "limitations": [
            "The harness holds the original Icy eating/rearing entity flags to obtain steady validation poses; it does not retarget these poses to production GeckoLib.",
            "The four image angles are captured after each 48-tick OBB run while the held pose remains active; the image callbacks are not same-tick OBB samples.",
            "Two degenerate Andalusian source body cuboids are skipped by the SAT collector and are recorded per run.",
        ],
    }
    REPORT.parent.mkdir(parents=True, exist_ok=True)
    REPORT.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"status={result['status']} scenarios={len(scenarios)} samples={result['sample_count_total']} views_per_scenario=4 contact_sheet={result['contact_sheet']}")
    if result["status"] != "PASS":
        raise SystemExit(1)


if __name__ == "__main__":
    main()
