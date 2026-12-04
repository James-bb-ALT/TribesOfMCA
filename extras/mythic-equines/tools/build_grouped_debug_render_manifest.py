#!/usr/bin/env python3
"""Verify grouped-debug PNGs and write their geometry-linked manifest."""
from __future__ import annotations

import json
import struct
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SPEC = ROOT / "validation/grouped_debug_render_spec.json"
OUTPUT = ROOT / "reports/visual/GROUPED_DEBUG_RENDER_MANIFEST.json"
RENDER_ROOT = ROOT / "renders/diagnostics/grouped_debug"


def png_size(path: Path) -> tuple[int, int]:
    with path.open("rb") as stream:
        header = stream.read(24)
    if header[:8] != b"\x89PNG\r\n\x1a\n" or header[12:16] != b"IHDR":
        raise ValueError(f"Not a PNG with an IHDR header: {path}")
    return struct.unpack(">II", header[16:24])


def main() -> None:
    spec = json.loads(SPEC.read_text(encoding="utf-8"))
    rows = []
    for scene in spec["scenes"]:
        for camera in scene["views"]:
            path = RENDER_ROOT / scene["model"] / scene["pose"] / f"{camera}.png"
            if not path.is_file():
                raise FileNotFoundError(path)
            width, height = png_size(path)
            if (width, height) != (1920, 1080):
                raise ValueError(f"Unexpected dimensions {width}x{height}: {path}")
            rows.append({
                "model": scene["model"], "geometry_sha256": spec["sources"][scene["model"].removesuffix("_grouped_debug").removesuffix("_rig_debug")]["geometry_sha256"],
                "pose": scene["pose"], "time_ms": None, "camera": camera,
                "resolution": [width, height], "method": "Blender 4.5.4 Workbench material-color diagnostic",
                "path_absolute": str(path.resolve()), "path_relative": path.relative_to(ROOT).as_posix(),
            })
    manifest = {"render_count": len(rows), "geometry_sources": spec["sources"], "renders": rows}
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    OUTPUT.write_text(json.dumps(manifest, indent=2), encoding="utf-8")
    print(json.dumps({"manifest": OUTPUT.relative_to(ROOT).as_posix(), "renders": len(rows),
                      "resolution": "1920x1080", "missing": 0}, indent=2))


if __name__ == "__main__":
    main()
