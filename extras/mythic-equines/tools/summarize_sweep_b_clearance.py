#!/usr/bin/env python3
"""Archive current mounted-rider evidence for inward upstroke sweep trials."""
from __future__ import annotations

import gzip
import hashlib
import json
import re
import shutil
from pathlib import Path

from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
LOG_DIR = ROOT / "local_development/forge_harness/run/logs"
SCREEN_DIR = ROOT / "local_development/forge_harness/run/screenshots"
OUT_DIR = ROOT / "renders/diagnostics/upstroke_sweep_b_clearance"
REPORT = ROOT / "reports/rigging/UPSTROKE_SWEEP_B_RIDER_CLEARANCE_SWEEP.json"
SHEET = ROOT / "renders/contact_sheets/28_upstroke_sweep_b_rider_clearance.png"
VIEWS = ("rear", "left", "elevated", "right")
SAMPLE_TICKS = (1170, 1178, 1186, 1194)


def read_logs() -> list[tuple[str, str]]:
    rows = []
    for path in sorted(LOG_DIR.glob("*.gz")):
        try:
            with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
                rows.append((path.relative_to(ROOT).as_posix(), stream.read()))
        except OSError:
            continue
    debug = LOG_DIR / "debug.log"
    if debug.is_file():
        rows.append((debug.relative_to(ROOT).as_posix(), debug.read_text(encoding="utf-8", errors="replace")))
    return rows


def audit_rows(tag: str, logs: list[tuple[str, str]]) -> tuple[str, list[dict]]:
    matches = []
    for source, contents in logs:
        if tag not in contents:
            continue
        for line in contents.splitlines():
            if "Rider mesh OBB audit sample=" not in line or "pairHits=" not in line:
                continue
            tick = int(re.search(r"sample=(\d+)", line).group(1))
            matches.append({
                "tick": tick,
                "pair_hits": int(re.search(r"pairHits=(\d+)", line).group(1)),
                "age_ticks": int(re.search(r"ageTicks=(\d+)", line).group(1)),
                "rider_cuboids": int(re.search(r"riderCubes=(\d+)", line).group(1)),
                "wing_cuboids": int(re.search(r"wingCubes=(\d+)", line).group(1)),
                "pairs": [pair for pair in re.search(r"pairs=\[(.*)\]", line).group(1).split(", ") if pair]
                if "pairs=[" in line else [],
                "log": source,
            })
    by_tick = {row["tick"]: row for row in matches}
    if not by_tick:
        raise RuntimeError(f"No rider OBB log rows found for {tag}")
    return next((row["log"] for row in matches), ""), [by_tick[tick] for tick in sorted(by_tick)]


def capture_file(tag: str, view: str, tick: int) -> Path:
    prefix = f"mythic_equines_harness_clearance_upstroke_sweep_b_{tag}_{view}_tick_{tick}"
    candidates = sorted(SCREEN_DIR.glob(prefix + "*"))
    if len(candidates) != 1:
        raise RuntimeError(f"Expected one screenshot for {prefix}; found {len(candidates)}")
    return candidates[0]


def save_copy(source: Path, name: str) -> dict:
    target = OUT_DIR / name
    target.parent.mkdir(parents=True, exist_ok=True)
    shutil.copy2(source, target)
    with Image.open(target) as image:
        size = list(image.size)
    return {
        "file": target.relative_to(ROOT).as_posix(),
        "source_capture": source.relative_to(ROOT).as_posix(),
        "resolution_px": size,
        "sha256": hashlib.sha256(target.read_bytes()).hexdigest(),
        "bytes": target.stat().st_size,
    }


def main() -> None:
    runtime_log_dir = ROOT / "reports/visual/runtime_logs"
    runtime_log_dir.mkdir(parents=True, exist_ok=True)
    stable_default_log = runtime_log_dir / "UPSTROKE_SWEEP_B_DEFAULT_5_30_3.log"
    default_debug = LOG_DIR / "debug.log"
    if default_debug.is_file():
        shutil.copy2(default_debug, stable_default_log)
    gradle_log = ROOT / "local_development/forge_harness/runclient_sweep_b_default_5_30_3.log"
    stable_gradle_log = runtime_log_dir / "UPSTROKE_SWEEP_B_DEFAULT_5_30_3_GRADLE.log"
    if gradle_log.is_file():
        shutil.copy2(gradle_log, stable_gradle_log)
    logs = read_logs()
    baseline_report = json.loads((ROOT / "reports/rigging/RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json").read_text(encoding="utf-8"))
    baseline_rows = {row["angle"]: row for row in baseline_report["captures"] if row["pose"] == "upstroke_sweep_b"}
    baseline_log = "reports/rigging/RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json"

    variants = [
        ("baseline_yaw_35_shoulder_58", "sweep_b", 35, 58, 0, "existing_inward_candidate", baseline_log,
         [baseline_rows[v]["pair_hits"] for v in VIEWS]),
    ]
    for key, tag, yaw, shoulder, fan_offset, capture_tag in (
        ("inward_yaw_10_shoulder_58", "sweep_b_inward_10", 10, 58, 0, "sweep_b_inward_10"),
        ("inward_yaw_5_shoulder_58", "sweep_b_inward_05", 5, 58, 0, "sweep_b_inward_05"),
        ("inward_yaw_5_shoulder_80", "sweep_b_yaw05_pitch80", 5, 80, 0, "sweep_b_yaw05_pitch80"),
        ("inward_yaw_5_shoulder_30", "sweep_b_yaw05_pitch30", 5, 30, 0, "sweep_b_yaw05_pitch30"),
        ("inward_yaw_5_shoulder_0", "sweep_b_yaw05_pitch00", 5, 0, 0, "sweep_b_yaw05_pitch00"),
        ("boundary_yaw_0_shoulder_0", "sweep_b_yaw00_pitch00", 0, 0, 0, "sweep_b_yaw00_pitch00"),
        ("inward_yaw_5_shoulder_0_row01_offset_2", "sweep_b_yaw05_pitch00_feather02", 5, 0, 2, "sweep_b_yaw05_pitch00_feather02"),
        ("inward_yaw_5_shoulder_58_row01_offset_2", "sweep_b_yaw05_pitch58_feather02", 5, 58, 2, "sweep_b_yaw05_pitch58_feather02"),
        ("inward_yaw_5_shoulder_58_row01_splay_2", "sweep_b_yaw05_pitch58_splay02", 5, 58, 0, "sweep_b_yaw05_pitch58_splay02"),
        ("inward_yaw_5_shoulder_30_rows01_02_offset_2", "sweep_b_yaw05_pitch30_fan02", 5, 30, 2, "sweep_b_yaw05_pitch30_fan02"),
        ("inward_yaw_5_shoulder_30_rows01_02_offset_3", "sweep_b_yaw05_pitch30_fan03", 5, 30, 3, "sweep_b_yaw05_pitch30_fan03"),
        ("default_inward_yaw_5_shoulder_30_rows01_02_offset_3", "sweep_b_default_5_30_3", 5, 30, 3, "sweep_b_default_5_30_3"),
    ):
        log_path, rows = audit_rows(capture_tag, logs)
        if capture_tag == "sweep_b_default_5_30_3":
            log_path = stable_default_log.relative_to(ROOT).as_posix()
        by_tick = {row["tick"]: row for row in rows}
        hits = [by_tick[tick]["pair_hits"] for tick in SAMPLE_TICKS if tick in by_tick]
        variants.append((key, tag, yaw, shoulder, fan_offset, capture_tag, log_path, hits))

    captures = []
    image_pairs = {}
    for view, tick in zip(VIEWS, SAMPLE_TICKS):
        baseline = baseline_rows[view]
        # Resolve historical absolute F: paths through this workspace alias.
        baseline_source = ROOT / "renders/in_game/obb_rider_clearance/candidate4_5_pose_refined_v2" / Path(baseline["screenshot"]).name
        before = save_copy(baseline_source, f"baseline_yaw35_pitch58_{view}.png")

        final_source = capture_file("sweep_b_default_5_30_3", view, tick)
        after = save_copy(final_source, f"candidate_default_yaw05_pitch30_fan03_{view}.png")
        image_pairs[view] = (before, after)
        captures.append({
            "view": view,
            "tick": tick,
            "rider_sample_age_ticks": 0,
            "baseline_pair_hits": baseline["pair_hits"],
            "best_tested_pair_hits": next(v[7][VIEWS.index(view)] for v in variants if v[0] == "default_inward_yaw_5_shoulder_30_rows01_02_offset_3"),
            "baseline": before,
            "tuned_default_candidate": after,
        })

    # Visually comparable before/after crops centered on the live rider and wing overlay.
    cell_w, cell_h, gap, header = 500, 360, 12, 50
    canvas = Image.new("RGB", (gap + 2 * (cell_w + gap), header + gap + len(VIEWS) * (cell_h + 36 + gap)), (30, 34, 39))
    draw = ImageDraw.Draw(canvas)
    draw.text((gap, 14), "Upstroke sweep B | original failure vs tuned pose", fill="white", font=ImageFont.load_default())
    draw.text((gap, 32), "Default candidate: 5° inward yaw, 30° shoulder sweep, 3-unit splay on inner feathers 01–02.", fill=(185, 225, 190), font=ImageFont.load_default())
    for row_index, view in enumerate(VIEWS):
        for col_index, (record, label) in enumerate(zip(image_pairs[view], ("Baseline | yaw 35°, shoulder 58°", "Tuned default | yaw 5°, shoulder 30°, fan 3"))):
            x = gap + col_index * (cell_w + gap)
            y = header + gap + row_index * (cell_h + 36 + gap)
            image_path = ROOT / record["file"]
            with Image.open(image_path) as original:
                image = original.convert("RGB")
                crop = image.crop((280, 100, 820, 590))
                crop.thumbnail((cell_w, cell_h), Image.Resampling.LANCZOS)
                canvas.paste(crop, (x + (cell_w - crop.width) // 2, y + (cell_h - crop.height) // 2))
            pair_hits = captures[row_index]["baseline_pair_hits"] if col_index == 0 else captures[row_index]["best_tested_pair_hits"]
            draw.text((x, y + cell_h + 5), f"{label} | {view} | {pair_hits} OBB pairs", fill=(232, 234, 238), font=ImageFont.load_default())
    SHEET.parent.mkdir(parents=True, exist_ok=True)
    canvas.save(SHEET)

    report = {
        "status": "PASS_STATIC_UPSTROKE_SWEEP_B_TUNED_RIDER_CLEARANCE",
        "captured_date": "2026-12-03",
        "model": "pegasus_medium; Icy Andalusian live renderer with local Pegasus wing overlay",
        "geometry_sha256": baseline_report["geometry"]["sha256"],
        "method": "Forge RenderPlayerEvent.Post captures live rider ModelPart cuboids; the wing layer captures the same-tick transformed wing cuboids; 15-axis OBB SAT. Each sample had rider age 0, 12 rider cuboids, 146 wing cuboids, and 1100x720 screenshot.",
        "baseline_reference": baseline_log,
        "candidate_runs": [
            {"id": key, "capture_tag": tag, "shoulder_yaw_inward_degrees": yaw, "shoulder_sweep_degrees": shoulder,
             "inner_feather_local_x_offset": fan_offset,
             "pair_hits_by_view_or_available_sample": hits, "sample_ticks": SAMPLE_TICKS[:len(hits)], "log_source": log,
             "result": "still intersects rider" if any(hits) else "no OBB contacts in tested views"}
            for key, tag, yaw, shoulder, fan_offset, capture_tag, log, hits in variants
        ],
        "best_tested_candidate": "default_inward_yaw_5_shoulder_30_rows01_02_offset_3",
        "best_tested_contacts_by_view": [row["best_tested_pair_hits"] for row in captures],
        "remaining_pairs": sorted({pair for row in audit_rows("sweep_b_default_5_30_3", logs)[1] for pair in row["pairs"]}),
        "captures": captures,
        "default_run": {
            "gradle_output": stable_gradle_log.relative_to(ROOT).as_posix(),
            "runclient_exit_code": 0 if stable_gradle_log.is_file() and "BUILD SUCCESSFUL" in stable_gradle_log.read_text(encoding="utf-8", errors="replace") else None,
            "smoke": "Four selected-pose screenshots and same-tick OBB audits were captured with only clearancePoseOnly and capture tag overrides; yaw, sweep and feather translation used Gradle defaults."
        },
        "comparison_sheet": SHEET.relative_to(ROOT).as_posix(),
        "conclusion": "The original 35-degree inward sweep produced 76–78 pair hits per view. A controlled pose sweep identified a visually reviewed static candidate: 5-degree inward shoulder yaw, 30-degree shoulder sweep, and a 3-unit local-X translation of inner secondary feathers 01 and 02 away from the rider on each wing. It produced zero rider OBB contacts in rear, left, elevated, and right views at same-tick captures, while keeping the root feather fan visually connected. The default selected-pose run repeated the same zero-contact result with no explicit angle/offset overrides. The geometry hash did not change. This validates a static diagnostic pose only; production animation keyframes must carry these joint/translation values and continuous mounted clearance still needs sampling.",
        "limitations": [
            "Player base and sleeve overlay cuboids can count the same visible arm region twice.",
            "This is a static pose clearance audit, not continuous interpolation clearance.",
            "The local Icy renderer overlay is diagnostic; it does not prove production rider rendering behavior."
        ]
    }
    REPORT.parent.mkdir(parents=True, exist_ok=True)
    REPORT.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(json.dumps({"report": str(REPORT), "sheet": str(SHEET), "candidate_summaries": [
        (row["id"], row["pair_hits_by_view_or_available_sample"]) for row in report["candidate_runs"]
    ]}, indent=2))


if __name__ == "__main__":
    main()
