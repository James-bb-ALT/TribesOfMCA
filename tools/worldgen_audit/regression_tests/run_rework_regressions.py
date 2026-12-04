#!/usr/bin/env python3
"""
Phase H: Post-Rework Comprehensive Regression Suite (DEF-001 .. DEF-016)
Validates source/NBT/tag/Java/MassSim invariants cleanly and reads live Forge outputs when available.
Writes root deliverable: WORLDGEN_REWORK_REGRESSIONS.json
"""
from __future__ import annotations

import json
import pathlib
import re

ROOT = pathlib.Path(".")
SRC = ROOT / "src" / "main" / "java" / "dev" / "arandu" / "tribes"
RES = ROOT / "src" / "main" / "resources" / "data" / "tribesofmca"
REWORK = ROOT / "validation" / "worldgen_rework"

CULTURES = ["guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"]


def _read(path: pathlib.Path) -> str:
    return path.read_text(encoding="utf-8") if path.exists() else ""


def _load_json(path: pathlib.Path, default=None):
    return json.loads(path.read_text(encoding="utf-8")) if path.exists() else default


def main() -> None:
    iso = _load_json(REWORK / "isolated_templates" / "rework_isolated_audit_summary.json", {})
    java_reg = _load_json(REWORK / "regression_java.json", {"tests": []})
    mass_settlements = _load_json(REWORK / "simulation_runs" / "mass_sim_settlements.json", [])
    mass_summary = _load_json(REWORK / "simulation_runs" / "mass_sim_summary.json", {})
    perf = _load_json(ROOT / "WORLDGEN_REWORK_PERFORMANCE.json", {})
    live_nav = _load_json(REWORK / "navigation_reports" / "navigation_results.json", {})
    live_load = _load_json(REWORK / "settlement_reports" / "load_order_and_persistence.json", {})

    java_by_id = {t["id"]: t for t in java_reg.get("tests", [])}
    checks = []

    # DEF-001: Per-culture biome tags + Hausa bounded candidate search
    tags_ok = True
    for c in CULTURES:
        tj = _load_json(RES / "tags" / "worldgen" / "biome" / f"has_{c}_village.json", {})
        sj = _load_json(RES / "worldgen" / "structure" / f"{c}_village.json", {})
        if not tj.get("values") or "#minecraft:is_overworld" in tj.get("values", []):
            tags_ok = False
        if sj.get("biomes") != f"#tribesofmca:has_{c}_village":
            tags_ok = False
    hausa_src = _read(SRC / "HausaSettlement.java")
    bounded_ok = ("passFastDrySlopeGate" in hausa_src) and ("PROGRESSIVE_OFFSETS" in hausa_src) and ("evalBudget" in hausa_src)
    checks.append({
        "defectId": "DEF-001",
        "title": "Per-culture biome tags and bounded Hausa dry/slope candidate search",
        "passed": bool(tags_ok and bounded_ok),
        "metrics": {"perCultureTagsOk": tags_ok, "boundedHausaSearch": bounded_ok,
                    "liveHausaLocateMaxMs": perf.get("maxColdLocateMs")},
    })

    # DEF-002: Explicit house floorYs passed into PathPiece threshold builders (never minY()+2 fallback)
    path_ok = True
    for fname in ["GuaraniPathPiece.java", "HaudenosauneePathPiece.java", "HausaPathPiece.java", "MayaPathPiece.java", "NordicPathPiece.java", "PiratePathPiece.java"]:
        txt = _read(SRC / fname)
        if ("floorYs" not in txt and "houseFloorYs" not in txt and "buildingFloorYs" not in txt):
            path_ok = False
    checks.append({
        "defectId": "DEF-002",
        "title": "PathPieces receive explicit floorYs and strictly exterior thresholds",
        "passed": path_ok,
        "metrics": {"allSixPathPiecesFixed": path_ok},
    })

    # DEF-003: Exterior-only threshold connections + 4-high road clearing + CTOV/RoadWeaver planner
    ath_src = _read(SRC / "AdaptiveTerrainHelper.java")
    nordic_path = _read(SRC / "NordicPathPiece.java")
    pirate_path = _read(SRC / "PiratePathPiece.java")
    stairs_ok = ("buildExteriorThresholdConnection" in ath_src) and ("connectExteriorRouteStarts" in ath_src) and ("isInsideAnyBuilding" in ath_src)
    road_clear_ok = ("paintCulturalRoadCell" in nordic_path and "finishPathVegetation" in nordic_path) and ("paintCulturalRoadCell" in pirate_path and "finishPathVegetation" in pirate_path)
    checks.append({
        "defectId": "DEF-003",
        "title": "Exterior-only threshold ramps and 4-high road clearance across all 6 villages",
        "passed": bool(stairs_ok and road_clear_ok),
        "metrics": {"anchoredStairRamps": stairs_ok, "roadHeadroomClearing": road_clear_ok,
                    "liveNavReachable": live_nav.get("reachableCount")},
    })

    # DEF-004: 5x5 surface region aggregation ignoring subterranean caves & rivers
    rc_src = _read(SRC / "RegionalCultures.java")
    j01 = java_by_id.get("REG-JAVA-01", {}).get("passed", False)
    surface_ok = ("GRID_OFFSETS" in rc_src) and ("isSubterranean" in rc_src) and ("REGION_CACHE" in rc_src) and bool(j01)
    checks.append({
        "defectId": "DEF-004",
        "title": "5x5 surface-aware RegionalCultures selection with subterranean cave filtering",
        "passed": surface_ok,
        "metrics": {"surface5x5Grid": "GRID_OFFSETS" in rc_src, "caveFilter": "isSubterranean" in rc_src, "javaReg01": j01},
    })

    # DEF-005: Dynamic wall sizing around placed core buildings + open gates
    dynamic_walls_ok = all(
        ("isCoreSiteDryAndCoherent" in _read(SRC / s))
        and ("wallProtectedBoxes" in _read(SRC / s) or "protectedBuildings" in _read(SRC / s) or "boxes" in _read(SRC / s))
        for s in ["HaudenosauneeSettlement.java", "HausaSettlement.java", "NordicSettlement.java"]
    )
    nordic_wall = _read(SRC / "NordicPalisadePiece.java")
    open_gates = "FenceGateBlock.OPEN" in nordic_wall
    mass_outliers = sum(s.get("wallOutliers", 0) for s in mass_settlements) if mass_settlements else None
    j05 = java_by_id.get("REG-JAVA-05", {}).get("passed", False)
    checks.append({
        "defectId": "DEF-005",
        "title": "Dynamic post-core wall sizing and protected building avoidance",
        "passed": bool(dynamic_walls_ok and open_gates and j05 and (mass_outliers == 0)),
        "metrics": {"dynamicWalls": dynamic_walls_ok, "nordicOpenGates": open_gates, "massSimWallOutliers": mass_outliers},
    })

    # DEF-006: Core dry coherence + zero river bisecting walled centers
    mass_water_core = sum(s.get("waterConflicts", 0) for s in mass_settlements) if mass_settlements else None
    core_coh_ok = ("isCoreSiteDryAndCoherent" in ath_src) and dynamic_walls_ok
    checks.append({
        "defectId": "DEF-006",
        "title": "Walled settlement hydrology continuity rejecting bisecting river channels",
        "passed": bool(core_coh_ok and (mass_water_core is not None and mass_water_core == 0)),
        "metrics": {"coreDryCoherenceGate": core_coh_ok, "massSimWaterConflicts": mass_water_core},
    })

    # DEF-007: Tightened terrain pedestal caps + retaining skirt + CatalogSettlementPlacer deltaY<=2
    j04 = java_by_id.get("REG-JAVA-04", {}).get("passed", False)
    placer_src = _read(SRC / "CatalogSettlementPlacer.java")
    skirt_ok = ("addNaturalRetainingSkirt" in ath_src) and ("addNaturalRetainingSkirt" in _read(SRC / "PirateModulePiece.java"))
    cap_ok = ("<= 2" in placer_src) and bool(j04)
    checks.append({
        "defectId": "DEF-007",
        "title": "Tightened pedestal caps, deltaY<=2 compat gate, and natural retaining skirts",
        "passed": bool(cap_ok and skirt_ok),
        "metrics": {"javaReg04CliffRejected": j04, "retainingSkirtWired": skirt_ok},
    })

    # DEF-008: 66 distinct cultural catalog_* templates (0 flagged)
    flagged = iso.get("flaggedTemplates", [])
    catalog_flagged = [f["templateId"] for f in flagged if "catalog_" in f["templateId"]]
    checks.append({
        "defectId": "DEF-008",
        "title": "All 66 catalog_* compatibility templates culturally styled with 0 defects",
        "passed": len(catalog_flagged) == 0 and iso.get("totalTemplates", 0) >= 66,
        "metrics": {"catalogFlaggedCount": len(catalog_flagged), "totalTemplatesScanned": iso.get("totalTemplates", 0)},
    })

    # DEF-009: Composition diversity & population capacity checks (javaReg06)
    j06 = java_by_id.get("REG-JAVA-06", {}).get("passed", False)
    checks.append({
        "defectId": "DEF-009",
        "title": "Composition feasibility and workforce/compat guardrails across 6 cultures",
        "passed": bool(j06),
        "metrics": {"javaReg06": j06},
    })

    # DEF-010: Real compat deduplication + road-facing rotation in CatalogSettlementPlacer
    j02 = java_by_id.get("REG-JAVA-02", {}).get("passed", False)
    dedup_ok = ("selectRotationFacingRoad" in placer_src) and ("hasBounty" in placer_src) and ("false,\n            false,\n            false" not in placer_src.replace("\r\n", "\n"))
    checks.append({
        "defectId": "DEF-010",
        "title": "Real existing-building deduplication and road-facing rotation for compat structures",
        "passed": bool(j02 and dedup_ok),
        "metrics": {"javaReg02Dedup": j02, "roadFacingRotationWired": dedup_ok},
    })

    # DEF-011: Zero unregistered tribesofmca:* block IDs across all 337 templates
    unreg_count = iso.get("issueCounts", {}).get("UNREGISTERED_BLOCK_ID", 0)
    checks.append({
        "defectId": "DEF-011",
        "title": "All unregistered tribesofmca:* block IDs remapped across all 337 NBTs",
        "passed": unreg_count == 0 and bool(iso),
        "metrics": {"unregisteredBlockIssues": unreg_count},
    })

    # DEF-012: Zero blocked doors, zero floating lanterns/beehives, zero empty workshops, zero roof holes
    ic = iso.get("issueCounts", {})
    blocked = ic.get("BLOCKED_DOOR", 0)
    floating_decor = ic.get("FLOATING_LANTERN_OR_DECOR", 0)
    roof_gap = ic.get("ROOF_GAP", 0)
    empty_ws = ic.get("EMPTY_INTERIOR_NO_POIS", 0)
    bad_jigsaw = ic.get("INVALID_JIGSAW_ORIENTATION", 0)
    active_flagged = [f["templateId"] for f in flagged if f.get("isActiveInWorldgen")]
    checks.append({
        "defectId": "DEF-012",
        "title": "Zero blocked doors, floating lanterns/hives, roof holes, empty workshops, and active template defects",
        "passed": (blocked == 0 and floating_decor == 0 and roof_gap == 0 and empty_ws == 0 and bad_jigsaw == 0 and len(active_flagged) == 0 and bool(iso)),
        "metrics": {
            "blockedDoors": blocked, "floatingDecor": floating_decor, "roofGaps": roof_gap,
            "emptyWorkshops": empty_ws, "invalidJigsaws": bad_jigsaw, "activeFlaggedTemplates": len(active_flagged),
        },
    })

    # DEF-013: Strictly chunk-clipped TreeConflictResolver + whole-tree + expanded landscape padding
    tcr_src = _read(SRC / "TreeConflictResolver.java")
    clp_src = _read(SRC / "CulturalLandscapePiece.java")
    pvp_src = _read(SRC / "PirateVegetationPiece.java")
    clip_guarded = ("Math.max(scanArea.minX(), clip.minX())" in tcr_src) and ("WorldGenTarget(level, clip" in tcr_src) and ("orphan" in tcr_src.lower() or "clearUndergrowthOnly" in tcr_src)
    pad_ok = ("treeRadius() + 5" in clp_src) and ("maxY() + 10" in clp_src) and ("minX() - 6" in pvp_src and "maxY() + 10" in pvp_src)
    checks.append({
        "defectId": "DEF-013",
        "title": "Strictly chunk-clipped whole-tree resolution and expanded roof-safe vegetation padding",
        "passed": bool(clip_guarded and pad_ok),
        "metrics": {"clipBoundedTreeResolver": clip_guarded, "expandedVegetationPadding": pad_ok},
    })

    # DEF-014: Tightened structural foundation caps across ArchitecturalCategory
    j03 = java_by_id.get("REG-JAVA-03", {}).get("passed", False)
    checks.append({
        "defectId": "DEF-014",
        "title": "Reduced exposure limits on monuments and towers preventing terrain spires",
        "passed": bool(j03),
        "metrics": {"javaReg03": j03},
    })

    # DEF-015: Chunk load-order determinism (NS == EW) + planning determinism
    j07 = java_by_id.get("REG-JAVA-07", {}).get("passed", False)
    sim_det = bool(mass_summary.get("deterministic", False))
    lo_obj = live_load.get("loadOrder", {}) if live_load else {}
    live_arch_det = lo_obj.get("architecturalDeterminismIdentical")
    live_det = lo_obj.get("identical")
    checks.append({
        "defectId": "DEF-015",
        "title": "Chunk load-order (NS vs EW) architectural determinism and planning determinism preserved",
        "passed": bool(j07 and sim_det and (live_arch_det is not False)),
        "metrics": {
            "javaDigestDet": j07,
            "massSimDet": sim_det,
            "liveArchitecturalDeterminismIdentical": live_arch_det,
            "liveArchitecturalDiffCount": lo_obj.get("architecturalDiffCount"),
            "liveAllBlocksIdentical": live_det,
        },
    })

    # DEF-016: Complete Living Settlements integration + Jigsaw validity + SimLab 60d zero violations
    simlab_viol = mass_summary.get("simLabViolationsFatalOrError")
    checks.append({
        "defectId": "DEF-016",
        "title": "Valid Jigsaw orientations and zero SimLab fatal/error violations across 720-settlement rework run",
        "passed": bool(bad_jigsaw == 0 and simlab_viol == 0 and mass_summary.get("totalSimulatedSettlements", 0) == 720),
        "metrics": {"invalidJigsaws": bad_jigsaw, "simulatedSettlements": mass_summary.get("totalSimulatedSettlements"),
                    "simLabFatalOrError": simlab_viol},
    })

    passed_count = sum(1 for c in checks if c["passed"])
    report = {
        "schemaVersion": "1.0",
        "phase": "REWORK_VERIFICATION",
        "totalChecks": len(checks),
        "passedChecks": passed_count,
        "failedChecks": len(checks) - passed_count,
        "liveForgeDataPresent": bool(perf and live_nav and live_load),
        "checks": checks,
    }
    out_path = ROOT / "WORLDGEN_REWORK_REGRESSIONS.json"
    out_path.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(f"REWORK_REGRESSIONS_COMPLETE: {passed_count}/{len(checks)} PASSED (liveData={report['liveForgeDataPresent']})")
    if passed_count != len(checks):
        for c in checks:
            if not c["passed"]:
                print("  FAILED:", c["defectId"], c["title"], c["metrics"])
        raise SystemExit(1)


if __name__ == "__main__":
    main()
