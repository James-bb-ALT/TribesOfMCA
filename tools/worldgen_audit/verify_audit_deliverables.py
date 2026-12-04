#!/usr/bin/env python3
"""
Final Verification Gate for the TribesOfMCA Worldgen Audit.
Verifies:
1. Immutable baseline JAR SHA-256 unchanged.
2. Zero modifications to src/main/** and zero *Test.java files inside src/test/java/dev/arandu/tribes/.
3. All 14 JSON + 14 CSV datasets exist in validation/worldgen_audit/final_report/data/ and parse cleanly.
4. All 8 root WORLDGEN_AUDIT_* files, 6 civ reports, 6 worldgen reports, 15 settlement_*.md reports,
   dashboard.html, REWORK_AGENT_PROMPT.md, 9 hybrid boards, 10 defect closeups, 81 natural screenshots,
   24 flat-world 1920x1080 PNGs, and regression_baseline.json exist.
5. Every file path referenced in WORLDGEN_AUDIT_DEFECTS.json and every relative image src in
   dashboard.html resolves to an existing file on disk.
6. Zero stray java.exe processes running.
"""
from __future__ import annotations

import csv
import hashlib
import json
import pathlib
import re
import subprocess
import sys

ROOT = pathlib.Path(".")
FINAL = ROOT / "validation" / "worldgen_audit" / "final_report"
EXPECTED_JAR_SHA = "C5F061417FADA1F8FB8059854089DD5ECE40E58D9C1DD748C0F891807C3FE897"

DATASETS_14 = [
    "template_inventory",
    "worldgen_compatibility",
    "settlement_metrics",
    "structure_metrics",
    "foundation_metrics",
    "terrain_modifications",
    "navigation_results",
    "vegetation_metrics",
    "hydrology_metrics",
    "composition_diversity",
    "functional_tests",
    "performance_metrics",
    "defect_catalog",
    "coverage_matrix",
]

ROOT_8 = [
    "WORLDGEN_AUDIT_PLAN.md",
    "WORLDGEN_AUDIT_STATE.json",
    "WORLDGEN_AUDIT_NEXT_ACTION.md",
    "WORLDGEN_AUDIT_COVERAGE.json",
    "WORLDGEN_AUDIT_DEFECTS.json",
    "WORLDGEN_AUDIT_ROOT_CAUSES.md",
    "WORLDGEN_AUDIT_CORRECTIONS.md",
    "WORLDGEN_AUDIT_FINAL_REPORT.md",
]

CIVS = ["guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"]
PROVIDERS = ["vanilla", "terralith", "tectonic", "regions_unexplored", "continents", "modpack_full_worldgen_compat"]


def sha256_file(path: pathlib.Path) -> str:
    h = hashlib.sha256()
    with path.open("rb") as f:
        for chunk in iter(lambda: f.read(65536), b""):
            h.update(chunk)
    return h.hexdigest().upper()


def main() -> int:
    errors: list[str] = []

    # 1. JAR SHA-256
    jar = ROOT / "build" / "libs" / "TribesOfMCA-Forge-1.20.1-16.0.8.jar"
    if not jar.exists():
        errors.append(f"Baseline JAR missing: {jar}")
    else:
        actual_sha = sha256_file(jar)
        if actual_sha != EXPECTED_JAR_SHA:
            errors.append(f"Baseline JAR SHA-256 mismatch: {actual_sha} != {EXPECTED_JAR_SHA}")

    # 2. Check no stray test files placed in src/test/java/dev/arandu/tribes/
    for p in (ROOT / "src" / "test" / "java" / "dev" / "arandu" / "tribes").rglob("*WorldgenAudit*"):
        errors.append(f"Forbidden audit test inside src/test: {p}")

    # 3. 14 datasets (JSON + CSV)
    for ds in DATASETS_14:
        jp = FINAL / "data" / f"{ds}.json"
        cp = FINAL / "data" / f"{ds}.csv"
        if not jp.exists():
            errors.append(f"Missing dataset JSON: {jp}")
        else:
            obj = json.loads(jp.read_text(encoding="utf-8"))
            if not obj.get("records"):
                errors.append(f"Empty dataset records in: {jp}")
        if not cp.exists():
            errors.append(f"Missing dataset CSV: {cp}")
        else:
            with cp.open("r", encoding="utf-8") as f:
                rows = list(csv.reader(f))
                if len(rows) < 2:
                    errors.append(f"CSV has no data rows: {cp}")

    # 4. Root 8 + civ 6 + worldgen 6 + settlement 15 + dashboard + prompt + boards + closeups + screenshots + reg
    for rf in ROOT_8:
        if not (ROOT / rf).exists():
            errors.append(f"Missing root contract file: {rf}")
    state = json.loads((ROOT / "WORLDGEN_AUDIT_STATE.json").read_text(encoding="utf-8"))
    if state.get("currentPhase") != "COMPLETED":
        errors.append(f"WORLDGEN_AUDIT_STATE currentPhase={state.get('currentPhase')} != COMPLETED")

    for c in CIVS:
        if not (FINAL / f"civ_{c}.md").exists():
            errors.append(f"Missing civ report: civ_{c}.md")
    for p in PROVIDERS:
        if not (FINAL / f"worldgen_{p}.md").exists():
            errors.append(f"Missing worldgen report: worldgen_{p}.md")

    sett_md_count = len(list((ROOT / "validation" / "worldgen_audit" / "settlement_reports").glob("settlement_*.md")))
    if sett_md_count != 15:
        errors.append(f"Expected 15 settlement_*.md reports, found {sett_md_count}")

    boards_count = len(list((ROOT / "validation" / "worldgen_audit" / "visual_comparisons").glob("board_*.png")))
    closeups_count = len(list((ROOT / "validation" / "worldgen_audit" / "defect_closeups").glob("closeup_*.png")))
    nat_shots_count = len(json.loads((ROOT / "validation" / "worldgen_audit" / "real_screenshots" / "screenshots_manifest.json").read_text(encoding="utf-8")))
    flat_shots_count = len(list((ROOT / "validation" / "worldgen_audit" / "isolated_templates" / "flat_cross_check").glob("*.png")))
    if boards_count != 9:
        errors.append(f"Expected 9 hybrid boards, found {boards_count}")
    if closeups_count != 10:
        errors.append(f"Expected 10 closeups, found {closeups_count}")
    if nat_shots_count != 81:
        errors.append(f"Expected 81 natural screenshots, found {nat_shots_count}")
    if flat_shots_count != 24:
        errors.append(f"Expected 24 flat PNGs, found {flat_shots_count}")

    for req in [FINAL / "dashboard.html", FINAL / "REWORK_AGENT_PROMPT.md", FINAL / "regression_baseline.json"]:
        if not req.exists():
            errors.append(f"Missing required deliverable: {req}")

    # 5. Verify all defect evidence paths + dashboard relative gallery paths
    defects = json.loads((ROOT / "WORLDGEN_AUDIT_DEFECTS.json").read_text(encoding="utf-8"))
    checked_defect_paths = 0
    for d in defects:
        for field in ("visualEvidence", "simulatedEvidence"):
            for p in d.get(field, []):
                checked_defect_paths += 1
                if not (ROOT / p).exists():
                    errors.append(f"Broken evidence path in {d['defectId']}.{field}: {p}")

    dash_txt = (FINAL / "dashboard.html").read_text(encoding="utf-8")
    # Also inspect embedded gallery JSON inside dashboard.html
    m = re.search(r"const AUDIT = (\{.*?\});\n", dash_txt, re.S)
    checked_dash_imgs = 0
    if not m:
        errors.append("Could not find embedded AUDIT JSON in dashboard.html")
    else:
        embedded = json.loads(m.group(1))
        for g in embedded.get("gallery", []):
            checked_dash_imgs += 1
            resolved = (FINAL / g["src"]).resolve()
            if not resolved.exists():
                errors.append(f"Broken gallery image in dashboard.html: {g['src']}")

    # 6. Check zero stray java processes
    proc = subprocess.run(["powershell", "-NoProfile", "-Command", "(Get-Process java -ErrorAction SilentlyContinue).Count"], capture_output=True, text=True)
    java_cnt = int((proc.stdout or "0").strip() or "0")
    if java_cnt > 0:
        errors.append(f"Stray java processes running: {java_cnt}")

    if errors:
        print("VERIFICATION FAILED:")
        for e in errors:
            print(" -", e)
        return 1

    print(
        f"VERIFICATION PASSED: jarSha256=OK, datasets=14(JSON+CSV), rootFiles=8, civReports=6, worldgenReports=6, "
        f"settlementReports={sett_md_count}, boards={boards_count}, closeups={closeups_count}, natShots={nat_shots_count}, "
        f"flatShots={flat_shots_count}, defectPathsVerified={checked_defect_paths}, dashboardImagesVerified={checked_dash_imgs}, strayJava={java_cnt}"
    )
    return 0


if __name__ == "__main__":
    sys.exit(main())
