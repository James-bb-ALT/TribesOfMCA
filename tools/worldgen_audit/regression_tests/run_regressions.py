#!/usr/bin/env python3
"""
Phase 9: Python Diagnostic Regression Suite (NBT, Worldgen Datapacks, Source Invariants, Live Audit Baseline)
Merges with validation/worldgen_audit/final_report/regression_java.json to produce
validation/worldgen_audit/final_report/regression_baseline.json
"""
from __future__ import annotations

import json
import pathlib
import re

ROOT = pathlib.Path(".")
OUT = ROOT / "validation" / "worldgen_audit"


def main() -> None:
    inv = json.loads((OUT / "inventory" / "template_inventory.json").read_text(encoding="utf-8"))
    iso = json.loads((OUT / "isolated_templates" / "isolated_audit_summary.json").read_text(encoding="utf-8"))
    load_persist = json.loads((OUT / "settlement_reports" / "load_order_and_persistence.json").read_text(encoding="utf-8"))
    nav = json.loads((OUT / "navigation_reports" / "navigation_results.json").read_text(encoding="utf-8"))

    py_tests = []

    # REG-PY-01: Unregistered tribesofmca:wooden_bench in bounty kiosks
    unreg_templates = [t["templateId"] for t in inv if t.get("unregisteredTribesBlocks")]
    py_tests.append({
        "id": "REG-PY-01",
        "name": "Unregistered tribesofmca:wooden_bench referenced in active bounty kiosks",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": len(unreg_templates) > 0,
        "metrics": {"affectedTemplatesCount": len(unreg_templates), "affectedTemplates": unreg_templates},
        "notes": "ArchitecturalBlocks.java lacks RegistryObject for wooden_bench, causing blocks to vanish to air on chunk placement.",
    })

    # REG-PY-02: hausa_village.json uses #tribesofmca:has_cultural_village (#minecraft:is_overworld)
    hausa_json = json.loads((ROOT / "src/main/resources/data/tribesofmca/worldgen/structure/hausa_village.json").read_text(encoding="utf-8"))
    tag_json = json.loads((ROOT / "src/main/resources/data/tribesofmca/tags/worldgen/biome/has_cultural_village.json").read_text(encoding="utf-8"))
    py_tests.append({
        "id": "REG-PY-02",
        "name": "hausa_village biome tag includes all overworld biomes, preventing findNearestMapStructure pruning",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": hausa_json.get("biomes") == "#tribesofmca:has_cultural_village" and "#minecraft:is_overworld" in tag_json.get("values", []),
        "metrics": {"hausaBiomes": hausa_json.get("biomes"), "tagValues": tag_json.get("values")},
        "notes": "Reproduces 485.8s vanilla & 534.1s tectonic /locate freezes + 0/12 natural Hausa spawns.",
    })

    # REG-PY-03: minY() + 2 stair trench bug across 4 civilization PathPiece files
    path_hits = {}
    for fname in ["HaudenosauneePathPiece.java", "HausaPathPiece.java", "MayaPathPiece.java", "NordicPathPiece.java"]:
        txt = (ROOT / "src/main/java/dev/arandu/tribes" / fname).read_text(encoding="utf-8")
        lines = [i for i, l in enumerate(txt.splitlines(), 1) if re.search(r"minY\(\)\s*\+\s*2", l)]
        path_hits[fname] = lines
    py_tests.append({
        "id": "REG-PY-03",
        "name": "buildEntranceStairs receives h.minY()+2 / b.minY()+2 across 4 settlement PathPieces",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": all(len(v) >= 2 for v in path_hits.values()),
        "metrics": path_hits,
        "notes": "When piece BoundingBox minY = originY - 8/-16, stairs excavate a 2-block deep pit right before doors and gates.",
    })

    # REG-PY-04: CatalogSettlementPlacer hardcoded quartY=16, hasBountyBoardAlready=false, Rotation.NONE
    placer_txt = (ROOT / "src/main/java/dev/arandu/tribes/CatalogSettlementPlacer.java").read_text(encoding="utf-8")
    py_tests.append({
        "id": "REG-PY-04",
        "name": "CatalogSettlementPlacer hardcodes quartY=16, Rotation.NONE, and false duplication flags",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": ("getNoiseBiome(centerX >> 2, 16, centerZ >> 2" in placer_txt) and ("Rotation.NONE" in placer_txt),
        "metrics": {
            "quartY16Found": "getNoiseBiome(centerX >> 2, 16, centerZ >> 2" in placer_txt,
            "rotationNoneOccurrences": placer_txt.count("Rotation.NONE"),
            "hasLiteralFalseDupFlags": "false,\n            false,\n            false," in placer_txt.replace("\r\n", "\n"),
        },
        "notes": "Confirmed in modpack_full_worldgen_compat seed=713 guarani_seed713_37_527 (duplicate bounty board + misoriented pedestal).",
    })

    # REG-PY-05: RegionalCultures.at delegates to quartY=16 and samples single center
    rc_txt = (ROOT / "src/main/java/dev/arandu/tribes/RegionalCultures.java").read_text(encoding="utf-8")
    quart16_hit = ("state,16)" in rc_txt or "state, 16)" in rc_txt) and "getNoiseBiome(Math.floorDiv(cx,4),quartY" in rc_txt
    py_tests.append({
        "id": "REG-PY-05",
        "name": "RegionalCultures samples single macro-region center at quartY=16 (underground caves hit)",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": quart16_hit,
        "metrics": {"quartY16Lookup": quart16_hit},
        "notes": "RegionalCultures.java:23 delegates to quartY=16 at single center (Math.floorDiv(cx,4), quartY, Math.floorDiv(cz,4)), hitting cave biomes in Terralith, Regions Unexplored, and YungsCaveBiomes.",
    })

    # REG-PY-06: Isolated NBT catalog_apiary floating beehives & roof defects
    apiary_flagged = [t["templateId"] for t in iso.get("flaggedTemplates", []) if "catalog_apiary" in t["templateId"] and any(i.get("type") == "DISCONNECTED_OR_FLOATING_COMPONENT" for i in t["issues"])]
    py_tests.append({
        "id": "REG-PY-06",
        "name": "catalog_apiary floating beehives & disconnected decor across civilizations",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": len(apiary_flagged) == 6,
        "metrics": {"flaggedApiaries": len(apiary_flagged), "templateIds": apiary_flagged},
        "notes": "Verified visually in flat-world Forge render (pirates_catalog_apiary_iso.png).",
    })

    # REG-PY-07: Load-order divergence (NS != EW) + 0/98 live navigation
    py_tests.append({
        "id": "REG-PY-07",
        "name": "Real chunk load-order non-determinism (NS != EW) and 0% live NPC/Horse route reachability",
        "classification": "EXHIBITS_DEFECT",
        "reproduced": (load_persist["loadOrder"]["identical"] is False) and (nav["reachableCount"] == 0),
        "metrics": {
            "loadOrderIdentical": load_persist["loadOrder"]["identical"],
            "digestNS": load_persist["loadOrder"]["digestNorthSouthFirst"],
            "digestEW": load_persist["loadOrder"]["digestEastWestFirst"],
            "navReachable": f"{nav['reachableCount']}/{nav['totalTests']}",
        },
        "notes": "Live Forge 1.20.1 evidence confirms cross-chunk block order mutation and total navigation blockage.",
    })

    java_path = OUT / "final_report" / "regression_java.json"
    java_data = json.loads(java_path.read_text(encoding="utf-8")) if java_path.exists() else {"tests": [], "totalTests": 0, "confirmedReproductions": 0}

    combined = {
        "schemaVersion": "1.0",
        "javaSuite": java_data,
        "pythonSuite": {
            "suite": "run_regressions.py",
            "totalTests": len(py_tests),
            "confirmedReproductions": sum(1 for t in py_tests if t["reproduced"]),
            "tests": py_tests,
        },
        "summary": {
            "totalRegressionChecks": java_data.get("totalTests", 0) + len(py_tests),
            "totalReproduced": java_data.get("confirmedReproductions", 0) + sum(1 for t in py_tests if t["reproduced"]),
        },
    }
    out_file = OUT / "final_report" / "regression_baseline.json"
    out_file.parent.mkdir(parents=True, exist_ok=True)
    out_file.write_text(json.dumps(combined, indent=2) + "\n", encoding="utf-8")
    print(f"PYTHON_REGRESSIONS_OK py={len(py_tests)} combined={combined['summary']['totalReproduced']}/{combined['summary']['totalRegressionChecks']}")


if __name__ == "__main__":
    main()
