#!/usr/bin/env python3
"""
Phase G: Post-Rework Validation of all 337 NBT templates + 66 catalog_* sheets & 11 category strips.
Writes strictly to validation/worldgen_rework/isolated_templates/ (preserves validation/worldgen_audit/).
"""
from __future__ import annotations

import json
import sys
import time
from collections import Counter, defaultdict
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / "tools" / "worldgen_audit"))

import block_validator
import phase1_inventory
import renderer3d

INV_FILE = ROOT / "validation/worldgen_audit/inventory/template_inventory.json"
OUT_DIR = ROOT / "validation/worldgen_rework/isolated_templates"
SHEETS_DIR = OUT_DIR / "catalog_66_sheets"


def main() -> None:
    t0 = time.monotonic()
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    SHEETS_DIR.mkdir(parents=True, exist_ok=True)

    templates = json.loads(INV_FILE.read_text(encoding="utf-8"))
    reg_blocks = phase1_inventory.extract_registered_tribes_blocks()
    renderer3d.init_texture_cache()

    issue_counts: Counter[str] = Counter()
    by_status: Counter[str] = Counter()
    flagged: list[dict] = []
    catalog_sheets_by_cat: dict[str, list[tuple[str, Path]]] = defaultdict(list)

    for t in templates:
        tid = t["templateId"]
        civ = t["culture"]
        name = t["name"]
        nbt_path = ROOT / t["file"]
        val = block_validator.validate_nbt_template(nbt_path, tid, civ, t["category"], reg_blocks)
        by_status[val["status"]] += 1
        for iss in val["issues"]:
            issue_counts[iss["type"]] += iss.get("count", 1)
        if val["issues"]:
            flagged.append({
                "templateId": tid,
                "culture": civ,
                "isActiveInWorldgen": t["isActiveInWorldgen"],
                "issues": val["issues"],
            })

        if name.startswith("catalog_") or val["issues"] or name in (
            "rev18_gida_large", "rev16_oga_small", "craft_courtyard",
            "rev21_carpentry_workshop", "rev22_cargo_warehouse", "rev16_bounty_board_kiosk",
        ):
            sheet_path = OUT_DIR / civ / f"{name}_sheet.png"
            renderer3d.render_template_sheet(nbt_path, tid, civ, t["category"], t["doorCoords"], sheet_path, val)
            if name.startswith("catalog_"):
                catalog_sheets_by_cat[name].append((civ, sheet_path))

    # Assemble 11 horizontal 6-culture category comparison sheets (Guarani..Pirates side by side)
    for cat_name, items in sorted(catalog_sheets_by_cat.items()):
        items.sort(key=lambda x: x[0])
        imgs = [Image.open(p) for _, p in items]
        if not imgs:
            continue
        thumb_w = 540
        scale_imgs = [im.resize((thumb_w, int(im.height * thumb_w / im.width)), Image.Resampling.LANCZOS) for im in imgs]
        cols = 3
        rows = (len(scale_imgs) + cols - 1) // cols
        cell_h = max(im.height for im in scale_imgs) + 28
        canvas = Image.new("RGB", (cols * thumb_w + 40, rows * cell_h + 48), (15, 23, 42))
        draw = ImageDraw.Draw(canvas)
        draw.text((16, 12), f"REWORK 66 CATALOG CATEGORY: {cat_name} (All 6 Cultures)", fill=(248, 250, 252))
        for idx, ((civ, _), im) in enumerate(zip(items, scale_imgs)):
            r, c = divmod(idx, cols)
            x0, y0 = 16 + c * (thumb_w + 6), 40 + r * cell_h
            draw.text((x0, y0), civ.upper(), fill=(56, 189, 248))
            canvas.paste(im, (x0, y0 + 18))
        canvas.save(SHEETS_DIR / f"{cat_name}_6cultures.png")

    summary = {
        "totalTemplates": len(templates),
        "elapsedSeconds": round(time.monotonic() - t0, 2),
        "byStatus": dict(by_status),
        "issueCounts": dict(issue_counts),
        "flaggedTemplatesCount": len(flagged),
        "flaggedTemplates": flagged,
    }
    (OUT_DIR / "rework_isolated_audit_summary.json").write_text(json.dumps(summary, indent=2) + "\n", encoding="utf-8")
    print(
        f"REWORK_337_AUDIT_COMPLETE: total={len(templates)}, clean={by_status['VISUALLY_INSPECTED']}, "
        f"flagged={len(flagged)}, issues={dict(issue_counts)}"
    )


if __name__ == "__main__":
    main()
