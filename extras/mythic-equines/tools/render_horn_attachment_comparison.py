#!/usr/bin/env python3
"""Build a contact sheet comparing the live 6 px horn anchor with the rejected 8 px lift."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path

from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1]
CURRENT = ROOT / "renders/in_game/ICY_ARABIAN_CUSTOM_HORN_ONLY_6PX_POSITIVE_X_TICK174.png"
REJECTED = ROOT / "renders/in_game/archive_custom_horn_lift_8px/ICY_ARABIAN_CUSTOM_HORN_ONLY_WORLD_POS_X_TICK174.png"
OUTPUT = ROOT / "renders/contact_sheets/27_unicorn_horn_copper_native_vs_lift_8px.png"
MANIFEST = ROOT / "reports/visual/CONTACT_SHEET_MANIFEST.json"


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def main() -> None:
    panels = []
    for path in (CURRENT, REJECTED):
        with Image.open(path) as image:
            panels.append(image.convert("RGB").resize((770, 504), Image.Resampling.LANCZOS))
    canvas = Image.new("RGB", (1580, 590), (26, 30, 35))
    draw = ImageDraw.Draw(canvas)
    draw.text((24, 14), "Unicorn copper-horn attachment | in-game Forge comparison", fill=(245, 247, 249))
    for index, (panel, label) in enumerate(zip(panels, ("Native Icy lift: 6 px", "Rejected diagnostic lift: 8 px"))):
        x = 14 + index * 790
        canvas.paste(panel, (x, 48))
        draw.text((x + 8, 558), label, fill=(245, 247, 249))
    OUTPUT.parent.mkdir(parents=True, exist_ok=True)
    canvas.save(OUTPUT)

    data = json.loads(MANIFEST.read_text(encoding="utf-8"))
    rows = [row for row in data.get("sheets", []) if row.get("file") != OUTPUT.name]
    rows.append({
        "file": OUTPUT.name,
        "path_relative": OUTPUT.relative_to(ROOT).as_posix(),
        "resolution_px": f"{canvas.width}x{canvas.height}",
        "file_bytes": OUTPUT.stat().st_size,
        "sha256": sha(OUTPUT),
        "method": "Side-by-side composite of two direct Forge 47.4.28 Screenshot.grab captures at the same view/tick; 6 px native attachment compared with the rejected 8 px lift.",
        "sources": [CURRENT.relative_to(ROOT).as_posix(), REJECTED.relative_to(ROOT).as_posix()],
    })
    data["sheets"] = rows
    MANIFEST.write_text(json.dumps(data, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"file": OUTPUT.relative_to(ROOT).as_posix(), "sha256": sha(OUTPUT), "resolution_px": [canvas.width, canvas.height]}))


if __name__ == "__main__":
    main()
