#!/usr/bin/env python3
"""Hash, validate, and sheet synchronized live-Forge Icy jump screenshots."""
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
REPORT = ROOT / "reports/visual/ICY_JAVA_JUMP_VISUAL_CAPTURE.json"
CONTACT = ROOT / "renders/contact_sheets/43_icy_java_jump_pose_runtime.png"
OFFSETS = (0, 4, 8, 12, 16)
VIEWS = ("front", "left", "rear", "right")
SHOT = re.compile(
    r"Icy jump visual screenshot frame=(\d+) targetOffset=(\d+) capturedOffset=(\d+) "
    r"gameTime=(\d+) breed=andalusian view=(front|left|rear|right) screenshot=Saved screenshot as "
    r"(mythic_equines_icy_jump_andalusian_view_(?:front|left|rear|right)_frame_\d+)"
)
TRIGGER = re.compile(
    r"Triggered Icy jump pose sample: breed=(entity\.icys-better-horses\.andalusian_horse) "
    r"executeRidersJump=([^ ]+) input=([^ ]+) testVerticalImpulse=([^ ]+) "
    r"velocityAfter=(\([^)]*\)) delayTicks=(\d+)"
)
START = re.compile(r"Icy jump visual sequence began breed=([^\s]+) gameTime=(\d+) verticalVelocity=([^\s]+)")


def sha(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def read_log(path: Path) -> str:
    if path.suffix == ".gz":
        with gzip.open(path, "rt", encoding="utf-8", errors="replace") as stream:
            return stream.read()
    return path.read_text(encoding="utf-8", errors="replace")


def main() -> None:
    candidates: dict[str, tuple[float, Path, str, list[re.Match[str]]]] = {}
    for path in LOG_DIR.iterdir():
        if path.name != "latest.log" and path.suffix != ".gz":
            continue
        try:
            content = read_log(path)
        except OSError:
            continue
        shots = [match for match in SHOT.finditer(content)]
        if not shots or "Completed Icy jump visual sequence frames=5 breed=andalusian offsets=[0, 4, 8, 12, 16]" not in content:
            continue
        by_view: dict[str, list[re.Match[str]]] = {}
        for match in shots:
            by_view.setdefault(match.group(5), []).append(match)
        for view, view_shots in by_view.items():
            prior = candidates.get(view)
            if prior is None or path.stat().st_mtime > prior[0]:
                candidates[view] = (path.stat().st_mtime, path, content, view_shots)
    if tuple(view for view in VIEWS if view in candidates) != VIEWS:
        raise SystemExit(f"Expected completed captures from views {VIEWS}, found {tuple(candidates)}")

    frames = []
    images = []
    run_details = {}
    for view in VIEWS:
        _, log_path, log, shots = candidates[view]
        trigger, start = TRIGGER.search(log), START.search(log)
        if not trigger or not start:
            raise SystemExit(f"Jump trigger or positive vertical velocity marker missing for view {view}")
        by_offset = {int(match.group(2)): match for match in shots}
        if tuple(sorted(by_offset)) != OFFSETS:
            raise SystemExit(f"Expected offsets {OFFSETS} for {view}, found {tuple(sorted(by_offset))}")
        run_details[view] = {
            "run_log": str(log_path.relative_to(ROOT)).replace("\\", "/"),
            "run_log_sha256": hashlib.sha256(log_path.read_bytes()).hexdigest(),
            "first_positive_vertical_velocity": {"game_time": int(start.group(2)), "vertical_velocity": float(start.group(3))},
            "jump_trigger": {"vanilla_execute_riders_jump_scale": float(trigger.group(2)), "input": trigger.group(3),
                             "harness_vertical_impulse": float(trigger.group(4)), "velocity_after_trigger": trigger.group(5),
                             "post_mount_delay_ticks": int(trigger.group(6))},
        }
        for offset in OFFSETS:
            match = by_offset[offset]
            basename = match.group(6)
            source = SCREENSHOTS / basename
            if not source.is_file():
                source = SCREENSHOTS / f"{basename}.png"
            if not source.is_file():
                raise SystemExit(f"Screenshot file not found: {basename}")
            with Image.open(source) as opened:
                image = opened.convert("RGB")
            if image.size != (1100, 720):
                raise SystemExit(f"Unexpected screenshot size for {basename}: {image.size}")
            destination = DEST / f"{basename}.png"
            destination.parent.mkdir(parents=True, exist_ok=True)
            image.save(destination, format="PNG")
            frames.append({
                "frame": int(match.group(1)), "target_offset_ticks": offset,
                "captured_offset_ticks": int(match.group(3)), "game_time": int(match.group(4)), "view": view,
                "source_file": str(source.relative_to(ROOT)).replace("\\", "/"),
                "path": str(destination.relative_to(ROOT)).replace("\\", "/"),
                "width": image.width, "height": image.height, "sha256": sha(destination),
                "method": "Minecraft Forge Screenshot.grab from live Icy Andalusian renderer",
            })
            images.append(image)

    thumb_w, thumb_h, label_h, pad = 320, 210, 34, 10
    sheet = Image.new("RGB", (4 * (thumb_w + pad) + pad, 5 * (thumb_h + label_h + pad) + pad), (235, 235, 235))
    draw = ImageDraw.Draw(sheet)
    for frame, image in zip(frames, images):
        col, row = VIEWS.index(frame["view"]), OFFSETS.index(frame["captured_offset_ticks"])
        x, y = pad + col * (thumb_w + pad), pad + row * (thumb_h + label_h + pad)
        thumb = image.copy()
        thumb.thumbnail((thumb_w, thumb_h), Image.Resampling.LANCZOS)
        sheet.paste(thumb, (x, y))
        draw.text((x, y + thumb_h + 4), f"{frame['view']} · t+{frame['captured_offset_ticks']} · {frame['game_time']}", fill=(20, 20, 20))
    CONTACT.parent.mkdir(parents=True, exist_ok=True)
    sheet.save(CONTACT)

    result = {
        "status": "PASS", "breed": "andalusian", "entity_type": "entity.icys-better-horses.andalusian_horse",
        "capture_offsets_ticks": list(OFFSETS), "camera_views": list(VIEWS),
        "sample_interval_seconds": 0.05, "frame_count": len(frames), "resolution": [1100, 720],
        "camera_basis": "four cardinal directions relative to horse yaw; elevated fixed camera height",
        "per_view_runs": run_details, "frames": frames,
        "contact_sheet": str(CONTACT.relative_to(ROOT)).replace("\\", "/"),
        "limitations": [
            "Images are real Forge captures of the original Icy Java renderer with the diagnostic folded wing overlay.",
            "The harness executes vanilla executeRidersJump and the original Icy jump cue, then applies a documented vertical impulse to align capture time.",
            "Each run captures five offsets from one elevated cardinal camera view; the views are separate repeat runs and do not replace the separate OBB collision report.",
        ],
    }
    REPORT.parent.mkdir(parents=True, exist_ok=True)
    REPORT.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(f"status=PASS frames={len(frames)} views={list(VIEWS)} offsets={list(OFFSETS)} contact_sheet={result['contact_sheet']}")


if __name__ == "__main__":
    main()
