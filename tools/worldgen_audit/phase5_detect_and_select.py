"""Phase 4b & Phase 5: Composition diversity metrics, automated defect detection, worst-case selection, and 11-mode technical renders."""
from __future__ import annotations

import json
import math
import sys
from collections import Counter, defaultdict
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import renderer3d

ROOT = Path(__file__).resolve().parents[2]
SIM_DIR = ROOT / "validation/worldgen_audit/simulation_runs"
RENDERS_DIR = ROOT / "validation/worldgen_audit/simulated_renders"
SNAP_DIR = ROOT / "validation/worldgen_audit/terrain_snapshots"


def compute_diversity_metrics(settlements: list[dict]) -> dict:
    by_civ: dict[str, list[dict]] = defaultdict(list)
    for s in settlements:
        by_civ[s["culture"]].append(s)

    civ_metrics = {}
    for civ, rows in sorted(by_civ.items()):
        tpl_counts: Counter[str] = Counter()
        arch_counts: Counter[str] = Counter()
        set_list: list[set[str]] = []
        pop_cap_failures = 0
        compat_redundancies = 0
        for r in rows:
            arch_counts[r["archetype"]] += 1
            if r["plannedCapacity"] < r["plannedPopulation"]:
                pop_cap_failures += 1
            ids = [b["templateId"] for b in r["buildings"]]
            for tid in ids:
                tpl_counts[tid] += 1
            set_list.append(set(ids))
            # Check Cook + Chef redundancy in small villages
            if any("cook_house" in x for x in ids) and any("chef_house" in x for x in ids) and r["plannedPopulation"] < 18:
                compat_redundancies += 1

        total_picks = sum(tpl_counts.values()) or 1
        entropy = -sum((c / total_picks) * math.log2(c / total_picks) for c in tpl_counts.values() if c > 0)
        # Mean pairwise Jaccard similarity across sample of 30 settlements
        sample = set_list[:30]
        jaccards = []
        for i in range(len(sample)):
            for j in range(i + 1, len(sample)):
                u = len(sample[i] | sample[j])
                jaccards.append(len(sample[i] & sample[j]) / u if u else 1.0)
        mean_jaccard = sum(jaccards) / len(jaccards) if jaccards else 0.0

        civ_metrics[civ] = {
            "settlementCount": len(rows),
            "archetypeDistribution": dict(arch_counts),
            "templateSelectionEntropyBits": round(entropy, 3),
            "meanPairwiseJaccardSimilarity": round(mean_jaccard, 3),
            "populationCapacityFailures": pop_cap_failures,
            "cookChefSmallVillageRedundancies": compat_redundancies,
            "topTemplates": tpl_counts.most_common(12),
        }
    return civ_metrics


def suspicion_score(s: dict) -> float:
    return (
        s.get("maxExposedFoundation", 0) * 15.0
        + s.get("wallOutliers", 0) * 20.0
        + s.get("waterConflicts", 0) * 25.0
        + s.get("rejectedLots", 0) * 12.0
        + (s.get("totalFillVolume", 0) + s.get("totalCutVolume", 0)) * 0.15
        + (0 if s.get("validStart", True) else 50.0)
    )


def main() -> None:
    RENDERS_DIR.mkdir(parents=True, exist_ok=True)
    SNAP_DIR.mkdir(parents=True, exist_ok=True)
    settlements = json.loads((SIM_DIR / "mass_sim_settlements.json").read_text(encoding="utf-8"))
    snapshots = {s["settlementId"]: s for s in json.loads((SIM_DIR / "mass_sim_snapshots.json").read_text(encoding="utf-8"))}

    # 1. Composition diversity
    div = compute_diversity_metrics(settlements)
    (SIM_DIR / "composition_diversity.json").write_text(json.dumps(div, indent=2), encoding="utf-8")

    # 2. Score and select worst, median, and best per civilization
    scored = []
    for s in settlements:
        sc = suspicion_score(s)
        scored.append((sc, s))

    selected: list[dict] = []
    by_civ: dict[str, list[tuple[float, dict]]] = defaultdict(list)
    for sc, s in scored:
        by_civ[s["culture"]].append((sc, s))

    for civ, items in sorted(by_civ.items()):
        items_with_snap = [(sc, s) for sc, s in items if s["settlementId"] in snapshots]
        items_with_snap.sort(key=lambda x: x[0])
        if not items_with_snap:
            continue
        picks = [
            ("best", items_with_snap[0]),
            ("median", items_with_snap[len(items_with_snap) // 2]),
            ("worst_1", items_with_snap[-1]),
            ("worst_2", items_with_snap[-2] if len(items_with_snap) > 1 else items_with_snap[-1]),
        ]
        for tier, (sc, s) in picks:
            sid = s["settlementId"]
            snap = dict(snapshots[sid])
            # Construct simulated finalY & stage progression from buildings
            orig_y = snap["origY"]
            cols, rows_n = len(orig_y), len(orig_y[0])
            final_y = [row[:] for row in orig_y]
            cx, cz, rad = snap["centerX"], snap["centerZ"], snap["radius"]
            step = 4
            for b in snap["buildings"]:
                ty = int(b.get("targetY", 64))
                for ix in range(cols):
                    wx = cx - 80 + ix * step
                    if b["minX"] <= wx <= b["maxX"]:
                        for iz in range(rows_n):
                            wz = cz - 80 + iz * step
                            if b["minZ"] <= wz <= b["maxZ"]:
                                final_y[ix][iz] = ty
            snap["finalY"] = final_y
            snap["routes"] = [[[cx, cz], [(b["minX"] + b["maxX"]) // 2, (b["minZ"] + b["maxZ"]) // 2]] for b in snap["buildings"]]
            wall_pts = []
            if s.get("hasWalledPerimeter"):
                rx, rz = s["wallRx"], s["wallRz"]
                for x in range(cx - rx - 1, cx + rx + 2):
                    for z in range(cz - rz - 1, cz + rz + 2):
                        d = math.hypot((x - cx) / float(rx), (z - cz) / float(rz))
                        if 0.985 <= d <= 1.015:
                            wall_pts.append([x, z])
            snap["wallPoints"] = wall_pts
            prefix = f"{civ}_{tier}_{sid}"
            rendered_modes = renderer3d.render_settlement_technical_modes(snap, RENDERS_DIR / civ, prefix)
            selected.append({
                "tier": tier,
                "culture": civ,
                "settlementId": sid,
                "terrainProfile": s["terrainProfile"],
                "seed": s["seed"],
                "archetype": s["archetype"],
                "suspicionScore": round(sc, 2),
                "maxExposedFoundation": s["maxExposedFoundation"],
                "wallOutliers": s["wallOutliers"],
                "waterConflicts": s["waterConflicts"],
                "rejectedLots": s["rejectedLots"],
                "renderedModes": rendered_modes,
            })

    summary = {
        "totalEvaluated": len(settlements),
        "selectedForRendering": len(selected),
        "selected": selected,
    }
    (RENDERS_DIR / "selected_cases_summary.json").write_text(json.dumps(summary, indent=2), encoding="utf-8")
    print(f"PHASE 5 COMPLETE: evaluated={len(settlements)}, rendered_11_modes_for={len(selected)} settlements.")


if __name__ == "__main__":
    main()
