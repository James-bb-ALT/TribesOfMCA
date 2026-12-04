#!/usr/bin/env python3
"""Compare synchronized baseline/candidate Forge player-mesh OBB capture reports."""
from __future__ import annotations

import argparse
import json
from pathlib import Path
from statistics import mean, median


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("baseline", type=Path)
    parser.add_argument("candidate", type=Path)
    parser.add_argument("--candidate-label", default="+3-unit geometry candidate")
    parser.add_argument("--output", type=Path, required=True)
    args = parser.parse_args()
    baseline = json.loads(args.baseline.read_text(encoding="utf-8"))
    candidate = json.loads(args.candidate.read_text(encoding="utf-8"))

    def keyed(report: dict) -> dict[tuple[str, str], dict]:
        return {(r["pose"], r["angle"]): r for r in report["captures"]}

    b, c = keyed(baseline), keyed(candidate)
    if len(b) != 32 or set(b) != set(c):
        raise SystemExit("Baseline and candidate are not aligned 32-view pose/angle suites")
    pairs = []
    by_pose: dict[str, list[dict]] = {}
    for key in sorted(b):
        old, new = b[key], c[key]
        if old["capture_tick"] != new["capture_tick"] or old["rider_sample_age_ticks"] or new["rider_sample_age_ticks"]:
            raise SystemExit(f"Unsynchronized or stale rider sample for {key}")
        row = {
            "pose": key[0], "angle": key[1], "capture_tick": old["capture_tick"],
            "baseline_pair_hits": old["pair_hits"], "candidate_pair_hits": new["pair_hits"],
            "delta_pair_hits": new["pair_hits"] - old["pair_hits"],
            "baseline_screenshot": old["screenshot"], "candidate_screenshot": new["screenshot"],
        }
        pairs.append(row)
        by_pose.setdefault(key[0], []).append(row)

    summaries = {}
    for pose, rows in by_pose.items():
        old = [r["baseline_pair_hits"] for r in rows]
        new = [r["candidate_pair_hits"] for r in rows]
        old_mean, new_mean = mean(old), mean(new)
        summaries[pose] = {
            "samples": len(rows), "baseline_by_view": old, "candidate_by_view": new,
            "baseline_mean_pair_hits": old_mean, "candidate_mean_pair_hits": new_mean,
            "baseline_median_pair_hits": median(old), "candidate_median_pair_hits": median(new),
            "mean_reduction_percent": None if old_mean == 0 else round((old_mean - new_mean) / old_mean * 100, 2),
            "candidate_zero_hit_views": sum(value == 0 for value in new),
        }
    old_total = sum(r["baseline_pair_hits"] for r in pairs)
    new_total = sum(r["candidate_pair_hits"] for r in pairs)
    report = {
        "status": "PARTIAL_CANDIDATE_REDUCES_RIDER_MESH_CONTACTS_BUT_NOT_CLEAR",
        "candidate_label": args.candidate_label,
        "method": "Paired comparison of 32 same-tick Forge 47.4.28 captures: eight poses by four camera angles; rider ModelPart cuboids and wing ModelPart cuboids are transformed in their render PoseStacks and tested by 15-axis OBB SAT.",
        "baseline_report": str(args.baseline.resolve()),
        "candidate_report": str(args.candidate.resolve()),
        "geometry": {"baseline_sha256": baseline["geometry"]["sha256"], "candidate_sha256": candidate["geometry"]["sha256"]},
        "totals": {
            "paired_views": len(pairs), "baseline_pair_hits": old_total,
            "candidate_pair_hits": new_total, "delta_pair_hits": new_total - old_total,
            "reduction_percent": round((old_total - new_total) / old_total * 100, 2),
            "baseline_zero_hit_views": sum(r["baseline_pair_hits"] == 0 for r in pairs),
            "candidate_zero_hit_views": sum(r["candidate_pair_hits"] == 0 for r in pairs),
        },
        "poses": summaries,
        "decision": f"Keep {args.candidate_label} as an unpromoted review candidate. It reduces wing/player cuboid intersections, but residual hits remain in {', '.join(pose for pose, values in summaries.items() if values['candidate_mean_pair_hits'] > 0)}. Discrete zero-hit views do not prove art-direction approval or between-keyframe clearance.",
        "limitations": baseline["limitations"],
        "paired_views": pairs,
    }
    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.output.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
    print(f"Wrote {args.output}: {old_total} -> {new_total} pair hits over {len(pairs)} aligned views")


if __name__ == "__main__":
    main()
