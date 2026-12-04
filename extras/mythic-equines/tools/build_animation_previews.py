"""Create lightweight GIF previews from the 50 ms diagnostic render manifest."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parents[1]
MANIFEST = ROOT / "reports/visual/ANIMATION_RENDER_MANIFEST.json"
OUT = ROOT / "renders/animation_previews"
OUT.mkdir(parents=True, exist_ok=True)

rows = json.loads(MANIFEST.read_text(encoding="utf-8"))["renders"]
sequences = sorted({row["sequence"] for row in rows})
entries = []
for sequence in sequences:
    frames = sorted(
        (row for row in rows if row["sequence"] == sequence and row["camera"] == "isometric_front"),
        key=lambda row: row["time_ms"],
    )
    if not frames:
        continue
    images: list[Image.Image] = []
    palette_reference = None
    for row in frames:
        source = ROOT / row["path_relative"]
        with Image.open(source) as image:
            rgb = image.convert("RGB")
            rgb.thumbnail((640, 360), Image.Resampling.LANCZOS)
            canvas = Image.new("RGB", (640, 360), (35, 38, 42))
            canvas.paste(rgb, ((640 - rgb.width) // 2, (360 - rgb.height) // 2))
        if palette_reference is None:
            palette_reference = canvas.quantize(colors=128, method=Image.Quantize.MEDIANCUT)
            quantized = palette_reference.copy()
        else:
            quantized = canvas.quantize(palette=palette_reference, dither=Image.Dither.NONE)
        images.append(quantized)
        canvas.close()
    target = OUT / f"{sequence}__isometric_front__50ms.gif"
    images[0].save(
        target,
        save_all=True,
        append_images=images[1:],
        duration=50,
        loop=0,
        optimize=True,
        disposal=2,
    )
    for image in images:
        image.close()
    digest = hashlib.sha256(target.read_bytes()).hexdigest()
    entries.append({
        "sequence": sequence,
        "camera": "isometric_front",
        "source_sample_interval_ms": 50,
        "source_frame_count": len(frames),
        "duration_ms": frames[-1]["time_ms"] - frames[0]["time_ms"],
        "resolution_px": "640x360",
        "file": target.relative_to(ROOT).as_posix(),
        "source_png_manifest": str(MANIFEST.relative_to(ROOT)),
        "sha256": digest,
        "file_bytes": target.stat().st_size,
        "method": "Pillow GIF preview; every isometric_front source frame preserved at 50 ms, fit to 640x360; diagnostic preview only",
    })

out_manifest = {
    "generated_by": "tools/build_animation_previews.py",
    "source_manifest": str(MANIFEST.relative_to(ROOT)),
    "camera": "isometric_front",
    "source_sample_interval_ms": 50,
    "preview_count": len(entries),
    "previews": entries,
}
(ROOT / "reports/visual/ANIMATION_PREVIEW_MANIFEST.json").write_text(
    json.dumps(out_manifest, indent=2, ensure_ascii=False) + "\n", encoding="utf-8"
)
print(json.dumps({"preview_count": len(entries), "total_bytes": sum(x["file_bytes"] for x in entries), "output": str(OUT)}))
