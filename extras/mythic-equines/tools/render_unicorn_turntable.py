#!/usr/bin/env python3
"""Render and register the missing 24-view unicorn turntable."""
from __future__ import annotations

import argparse
import hashlib
import json
import re
import shutil
import subprocess
from pathlib import Path

from PIL import Image, ImageDraw, ImageFont

ROOT = Path(__file__).resolve().parents[1]
ANGLES = list(range(0, 360, 15))


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1024 * 1024), b""):
            digest.update(block)
    return digest.hexdigest()


def generate(spec_path: Path) -> None:
    source = json.loads(spec_path.read_text(encoding="utf-8"))
    model = next(row for row in source["scenes"] if row["model"] == "unicorn_small")
    spec = {
        "scenes": [{"model": "unicorn_small", "pose": "turntable",
                    "views": [f"turntable_{angle:03d}" for angle in ANGLES],
                    "cubes": model["cubes"]}],
        "save_blend_scenes": True,
    }
    target = ROOT / "validation/unicorn_turntable_render_spec.json"
    target.write_text(json.dumps(spec, separators=(",", ":")), encoding="utf-8")


def register() -> None:
    model_dir = ROOT / "renders/unicorn_small/turntable"
    images = [model_dir / f"turntable_{angle:03d}.png" for angle in ANGLES]
    missing = [str(path) for path in images if not path.is_file()]
    if missing:
        raise SystemExit("Turntable render output missing:\n" + "\n".join(missing))

    manifest_path = ROOT / "reports/visual/RENDER_MANIFEST.json"
    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    original = next(row for row in manifest if row["model"] == "unicorn_small" and row["pose"] == "bind")
    manifest = [row for row in manifest if not (row["model"] == "unicorn_small" and row["pose"] == "turntable")]
    for angle, path in zip(ANGLES, images):
        rel = path.relative_to(ROOT).as_posix()
        manifest.append({
            "model": "unicorn_small", "pose": "turntable", "camera": f"turntable_{angle:03d}",
            "camera_angle_degrees": angle,
            "resolution_px": "1920x1080",
            "method": "Blender 4.5.4 Workbench studio orthographic camera orbit around the generated unicorn geometry",
            "path_absolute": str(path.resolve()), "path_relative": rel,
            "geometry_sha256": original["geometry_sha256"], "time_ms": None,
            "file_bytes": path.stat().st_size, "screenshot_sha256": sha256(path),
        })
    manifest_path.write_text(json.dumps(manifest, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    coverage_path = ROOT / "reports/visual/VISUAL_COVERAGE.json"
    coverage = json.loads(coverage_path.read_text(encoding="utf-8"))
    row = coverage["models"]["unicorn_small"]
    row["turntable_views"] = [f"turntable_{angle:03d}" for angle in ANGLES]
    row["views"] = sorted(set(row["views"]) | set(row["turntable_views"]))
    row["renders"] = sum(1 for item in manifest if item["model"] == "unicorn_small")
    coverage["rendered_files"] = len(manifest)
    coverage["individual_camera_views"] = len(manifest)
    coverage["unicorn_turntable"] = {
        "status": "PASS", "views": len(images), "increment_degrees": 15,
        "geometry_sha256": original["geometry_sha256"],
        "render_manifest": "reports/visual/RENDER_MANIFEST.json",
    }
    coverage_path.write_text(json.dumps(coverage, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    sheet_path = ROOT / "renders/contact_sheets/26_unicorn_turntable_360.png"
    gap, header, cols, cell_w, cell_h, label_h = 12, 42, 6, 320, 200, 24
    rows = (len(images) + cols - 1) // cols
    canvas = Image.new("RGB", (gap + cols * (cell_w + gap), header + gap + rows * (cell_h + label_h + gap)), (28, 31, 36))
    draw = ImageDraw.Draw(canvas)
    draw.text((gap, 12), "Unicorn | 360-degree turntable | 15-degree increments", fill="white", font=ImageFont.load_default())
    for index, (angle, path) in enumerate(zip(ANGLES, images)):
        x = gap + (index % cols) * (cell_w + gap)
        y = header + gap + (index // cols) * (cell_h + label_h + gap)
        with Image.open(path) as image:
            thumb = image.convert("RGB")
            thumb.thumbnail((cell_w, cell_h), Image.Resampling.LANCZOS)
        canvas.paste(thumb, (x + (cell_w - thumb.width) // 2, y + (cell_h - thumb.height) // 2))
        draw.text((x, y + cell_h + 4), f"{angle:03d} degrees", fill=(230, 232, 236), font=ImageFont.load_default())
    canvas.save(sheet_path)

    sheet_manifest_path = ROOT / "reports/visual/CONTACT_SHEET_MANIFEST.json"
    sheet_manifest = json.loads(sheet_manifest_path.read_text(encoding="utf-8"))
    sheet_manifest["sheets"] = [row for row in sheet_manifest["sheets"] if row["file"] != sheet_path.name]
    with Image.open(sheet_path) as image:
        sheet_manifest["sheets"].append({
            "file": sheet_path.name, "path_relative": sheet_path.relative_to(ROOT).as_posix(),
            "resolution_px": f"{image.width}x{image.height}", "file_bytes": sheet_path.stat().st_size,
            "sha256": sha256(sheet_path),
        })
    sheet_manifest["generated_sheet_count"] = len(sheet_manifest["sheets"])
    sheet_manifest_path.write_text(json.dumps(sheet_manifest, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    checklist_path = ROOT / "reports/final/MODELING_ACCEPTANCE_CHECKLIST.json"
    checklist = json.loads(checklist_path.read_text(encoding="utf-8"))
    checklist["renders"]["static_files"] = len(manifest)
    checklist_path.write_text(json.dumps(checklist, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    final_report_path = ROOT / "reports/final/MODELING_FINAL_REPORT.md"
    final_report = final_report_path.read_text(encoding="utf-8")
    final_report, replacements = re.subn(r"\b\d+(?= valid static Blender Workbench files)", str(len(manifest)), final_report, count=1)
    if replacements != 1:
        raise SystemExit("Could not update the static render total in MODELING_FINAL_REPORT.md")
    final_report_path.write_text(final_report, encoding="utf-8")
    print(f"Registered {len(images)} unicorn turntable renders and {sheet_path.relative_to(ROOT)}")


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--blender", type=Path, help="Blender executable; defaults to PATH or the standard Windows install")
    parser.add_argument("--render-only", action="store_true", help="Render images without changing manifests or contact sheets")
    parser.add_argument("--register-only", action="store_true", help="Update manifests and contact sheet from already-rendered images")
    args = parser.parse_args()
    spec_source = ROOT / "validation/blender_render_spec.json"
    if not args.register_only:
        generate(spec_source)
    executable = args.blender or (Path(shutil.which("blender")) if shutil.which("blender") else Path(r"C:\Program Files\Blender Foundation\Blender 4.5\blender.exe"))
    if not executable.is_file():
        raise SystemExit(f"Blender executable not found: {executable}")
    if not args.register_only:
        subprocess.run([str(executable), "-b", "--python", str(ROOT / "tools/render_blender.py"), "--",
                        str(ROOT / "validation/unicorn_turntable_render_spec.json"), str(ROOT / "renders")],
                       check=True, cwd=ROOT)
    if not args.render_only:
        register()


if __name__ == "__main__":
    main()
