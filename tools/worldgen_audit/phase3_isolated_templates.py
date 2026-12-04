"""Phase 3: Render & validate 100% of all 337 isolated NBT templates individually."""
from __future__ import annotations

import json
import sys
import time
from collections import Counter
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import block_validator
import phase1_inventory
import renderer3d

ROOT = Path(__file__).resolve().parents[2]
INV_FILE = ROOT / "validation/worldgen_audit/inventory/template_inventory.json"
OUT_DIR = ROOT / "validation/worldgen_audit/isolated_templates"


def main() -> None:
    t0 = time.monotonic()
    templates = json.loads(INV_FILE.read_text(encoding="utf-8"))
    reg_blocks = phase1_inventory.extract_registered_tribes_blocks()
    renderer3d.init_texture_cache()

    issue_counts: Counter[str] = Counter()
    by_status: Counter[str] = Counter()
    flagged_templates: list[dict] = []
    results: list[dict] = []

    for idx, t in enumerate(templates, 1):
        tid = t["templateId"]
        civ = t["culture"]
        name = t["name"]
        nbt_path = ROOT / t["file"]

        val = block_validator.validate_nbt_template(
            nbt_path, tid, civ, t["category"], reg_blocks
        )
        sheet_path = OUT_DIR / civ / f"{name}_sheet.png"
        card_json = OUT_DIR / civ / f"{name}.json"
        prev_status = None
        if card_json.is_file():
            try:
                prev_status = json.loads(card_json.read_text(encoding="utf-8")).get("validationStatus")
            except Exception:
                prev_status = None
        if sheet_path.is_file() and prev_status == val["status"]:
            render_meta = json.loads(card_json.read_text(encoding="utf-8")).get("rendering", {})
            render_meta.pop("sheetPng", None)
        else:
            render_meta = renderer3d.render_template_sheet(
                nbt_path, tid, civ, t["category"], t["doorCoords"], sheet_path, val
            )

        card = {
            **t,
            "validation": val,
            "rendering": {
                "sheetPng": sheet_path.relative_to(ROOT).as_posix(),
                **render_meta,
            },
            "validationStatus": val["status"],
        }
        t["validationStatus"] = val["status"]

        card_json = OUT_DIR / civ / f"{name}.json"
        card_json.write_text(json.dumps(card, indent=2), encoding="utf-8")

        md_lines = [
            f"# Template Card: `{tid}`",
            "",
            f"- **Culture:** `{civ}`",
            f"- **Origin:** `{t['origin']}`",
            f"- **Category:** `{t['category']}`",
            f"- **File:** `{t['file']}`",
            f"- **Dimensions (W×H×D):** `{t['width']}×{t['height']}×{t['depth']}`",
            f"- **Non-Air Blocks:** `{t['nonAirBlocks']}` (`{t['uniqueBlockTypes']}` unique)",
            f"- **Doors:** `{t['doorCount']}` (Inferred entrance side: `{t['inferredEntranceSide']}`)",
            f"- **POIs detected:** `{json.dumps(t['poiCounts'])}`",
            f"- **Dependencies:** `{', '.join(t['dependencies']) or 'none'}`",
            f"- **Active in Worldgen:** `{t['isActiveInWorldgen']}` (Used by: `{', '.join(t['usedBy']) or 'none'}`)",
            f"- **Validation Status:** `{val['status']}`",
            "",
            "## Perspectives Rendered",
            ", ".join(render_meta["renderedPerspectives"]),
            "",
            "## Automated Block & Geometry Checks",
            f"- Connected components: `{val['componentCount']}`",
            f"- Inferred floor Y: `{val['floorYInferred']}`",
            f"- Low headroom cells (<3): `{val['lowHeadroomCells']}`",
            f"- Roof gaps: `{val['roofGaps']}`",
            "",
            "## Detected Issues",
        ]
        if val["issues"]:
            for iss in val["issues"]:
                md_lines.append(f"- **[{iss['severity']}] {iss['type']}**: {iss['detail']}")
                issue_counts[iss["type"]] += 1
            flagged_templates.append({
                "templateId": tid,
                "culture": civ,
                "origin": t["origin"],
                "category": t["category"],
                "isActiveInWorldgen": t["isActiveInWorldgen"],
                "sheetPng": card["rendering"]["sheetPng"],
                "issues": val["issues"],
            })
        else:
            md_lines.append("- None detected by automated 3D geometry validator.")
        md_lines.extend(["", f"![Template Sheet]({name}_sheet.png)", ""])
        (OUT_DIR / civ / f"{name}.md").write_text("\n".join(md_lines), encoding="utf-8")

        by_status[val["status"]] += 1
        results.append(card)
        if idx % 50 == 0 or idx == len(templates):
            print(f"[{idx}/{len(templates)}] rendered & validated...", flush=True)

    INV_FILE.write_text(json.dumps(templates, indent=2), encoding="utf-8")
    summary = {
        "totalTemplates": len(templates),
        "elapsedSeconds": round(time.monotonic() - t0, 2),
        "byStatus": dict(by_status),
        "issueCounts": dict(issue_counts),
        "flaggedTemplatesCount": len(flagged_templates),
        "flaggedTemplates": flagged_templates,
    }
    (OUT_DIR / "isolated_audit_summary.json").write_text(json.dumps(summary, indent=2), encoding="utf-8")
    print("PHASE 3 ISOLATED AUDIT COMPLETE:", json.dumps({
        "total": summary["totalTemplates"],
        "elapsedSeconds": summary["elapsedSeconds"],
        "byStatus": summary["byStatus"],
        "issueCounts": summary["issueCounts"],
    }, indent=2))


if __name__ == "__main__":
    main()
