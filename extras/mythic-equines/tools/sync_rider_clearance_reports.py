#!/usr/bin/env python3
"""Sync final/visual summary files from the latest mounted rider audit evidence."""
from __future__ import annotations

import hashlib
import json
from collections import defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]


def load(relative: str):
    return json.loads((ROOT / relative).read_text(encoding="utf-8"))


def save(relative: str, value) -> None:
    (ROOT / relative).write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def main() -> None:
    static = load("reports/rigging/RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json")
    dynamic = load("reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json")
    gear = load("reports/rigging/EQUIPMENT_CLEARANCE_CANDIDATE_4_5_SEQUENCE_REFINED.json")
    audit = static["audit"]
    hits = sum(row["pair_hits"] for row in dynamic["frames"])
    clear_static_poses = [name for name, row in audit["poses_summary"].items()
                          if row["max_pair_hits"] == 0]
    residual_poses = [name for name, row in audit["poses_summary"].items()
                      if row["max_pair_hits"] > 0]
    static_hits = sum(row["pair_hits"] for row in static["captures"])
    armor = gear["dynamic_sequences"]["medium_armor"]
    saddle = gear["dynamic_sequences"]["medium_saddle"]
    geometry_hash = static["geometry"]["sha256"]
    animation_manifest = load("reports/visual/ANIMATION_RENDER_MANIFEST.json")
    animation_rows = animation_manifest["renders"]
    animation_groups = defaultdict(list)
    for render in animation_rows:
        animation_groups[render["sequence"]].append(render)
    required_sequences = (
        "unicorn_alert", "unicorn_charge_prepare", "unicorn_charge_run", "unicorn_charge_recover",
        "pegasus_unfold", "pegasus_fold", "pegasus_flap", "pegasus_takeoff", "pegasus_glide",
        "pegasus_bank_left", "pegasus_bank_right", "pegasus_dive", "pegasus_land",
    )
    sequence_coverage = {}
    for name in required_sequences:
        rows = animation_groups[name]
        times = sorted({row["time_ms"] for row in rows})
        views = sorted({row["camera"] for row in rows})
        sequence_coverage[name] = {
            "sampled_frames": len(times), "renders": len(rows), "views": views,
            "max_sample_interval_ms": max((b - a for a, b in zip(times, times[1:])), default=0),
        }
    all_required_present = all(name in animation_groups for name in required_sequences)
    all_required_valid = all(
        len(sequence_coverage[name]["views"]) == 8
        and sequence_coverage[name]["max_sample_interval_ms"] <= 50
        and sequence_coverage[name]["renders"] == sequence_coverage[name]["sampled_frames"] * 8
        for name in required_sequences
    )

    # Preserve the full base collision report and attach the newer mounted-player evidence.
    path = ROOT / "reports/rigging/POSE_COLLISION_REPORT.json"
    collision = json.loads(path.read_text(encoding="utf-8"))
    collision["mounted_rider_mesh_audit"] = {
        "status": "PARTIAL_CANDIDATE_WITH_RESIDUAL_ALTERNATE_POSE",
        "report": "reports/rigging/RIDER_MESH_CLEARANCE_REPORT.md",
        "baseline_json": "reports/rigging/RIDER_MESH_CLEARANCE_BASELINE.json",
        "candidate3_json": "reports/rigging/RIDER_MESH_CLEARANCE_CANDIDATE3.json",
        "candidate4_5_pose_refined_v2_json": "reports/rigging/RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json",
        "dynamic_flap_json": "reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json",
        "baseline_pair_hits": 1270, "candidate3_pair_hits": 838,
        "candidate4_5_refined_pair_hits": static_hits,
        "candidate4_5_refined_zero_hit_views": sum(
            1 for row in static["captures"] if row["pair_hits"] == 0),
        "candidate4_5_refined_samples": len(static["captures"]),
        "candidate4_5_refined_clear_poses": clear_static_poses,
        "candidate4_5_refined_residual_poses": residual_poses,
        "candidate4_5_refined_residual_pair_hits": sum(
            row["pair_hits"] for row in static["captures"] if row["pose"] in residual_poses),
        "dynamic_flap_samples": len(dynamic["frames"]),
        "dynamic_flap_interval_ms": round(dynamic["sequence"]["sample_interval_seconds"] * 1000),
        "dynamic_flap_pair_hits": hits,
        "rider_cuboids": audit["rider_cuboids_per_sample"],
        "wing_cuboids": audit["wing_cuboids_per_sample"],
        "rider_sample_age_ticks": dynamic["audit"]["sample_age_ticks"],
        "candidate_geometry_sha256": geometry_hash,
        "production_geometry_modified": False,
        "equipment_candidate_4_5": {"sampled_frames": gear["overall_dynamic_sample_count"],
                                    "armor_pair_frame_hits": armor["pair_frame_hits"],
                                    "armor_unique_pairs": armor["unique_pairs"],
                                    "saddle_pair_frame_hits": saddle["pair_frame_hits"]},
        "limitations": ["Rider worn armor and held items are untested",
                        "Only the temporary 1 s flap was dynamically audited against the mounted player",
                        "Alternate sweep poses with residual contacts remain under review",
                        "The geometry candidate is not promoted to production"],
    }
    path.write_text(json.dumps(collision, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    # Keep the general equipment report as an index to the latest geometry candidate.
    path = ROOT / "reports/rigging/EQUIPMENT_CLEARANCE_REPORT.json"
    equipment = json.loads(path.read_text(encoding="utf-8"))
    equipment["latest_candidate_4_5_sequence_report"] = "reports/rigging/EQUIPMENT_CLEARANCE_CANDIDATE_4_5_SEQUENCE_REFINED.json"
    equipment["latest_candidate_4_5_summary"] = {
        "sampled_frames": gear["overall_dynamic_sample_count"], "sample_interval_seconds": 0.05,
        "medium_saddle_pair_frame_hits": saddle["pair_frame_hits"],
        "medium_armor_pair_frame_hits": armor["pair_frame_hits"],
        "medium_armor_unique_pairs": armor["unique_pairs"],
        "medium_armor_contact_classification": "ALLOWED_ATTACHMENT_INTERSECTION",
        "candidate_geometry_promoted": False,
    }
    path.write_text(json.dumps(equipment, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    # Record the two latest reviewed outcomes without deleting historical rounds.
    path = ROOT / "reports/visual/VISUAL_DEFECTS.json"
    defects = json.loads(path.read_text(encoding="utf-8"))
    defects["inspection_rounds"] = [row for row in defects["inspection_rounds"]
                                    if row.get("round") not in (6, 7, 8)]
    defects["inspection_rounds"].extend([
        {"round": 6, "status": "reviewed current +4.5 candidate against matched mounted-player captures and refined the selected poses",
         "findings": [{"id": "V19", "issue": "Earlier +3 geometry retained contacts in half-open and upstroke views.",
                       "fix": "Ran a matched 32-view +4.5 outward-pose capture suite and retained the zero-hit outward Sweep A; Sweep B remains an alternate with residual contacts.",
                       "evidence": "reports/rigging/RIDER_MESH_CLEARANCE_POSE_REFINEMENT_COMPARISON.json; renders/contact_sheets/24_rider_mesh_clearance_pose_refinement.png",
                       "state": f"The selected seven static poses have zero contacts; {sum(row['pair_hits'] for row in static['captures'])} hits remain, all in {', '.join(residual_poses)}."}]},
        {"round": 7, "status": "reviewed and corrected the actual mounted 50 ms flap sequence in Forge",
         "findings": [{"id": "V20", "issue": "The first live flap run had four OBB pair hits at 500 ms where secondary feathers touched both rider arms and sleeve overlays.",
                       "fix": "Flipped the temporary downstroke outward yaw sign, regenerated the sequence, and repeated the complete Forge run.",
                       "evidence": "reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json; renders/contact_sheets/25_pegasus_flap_rider_clearance.png; renders/contact_sheets/08_pegasus_flap_sequence.png; reports/visual/ANIMATION_RENDER_MANIFEST.json; renders/in_game/obb_rider_clearance/candidate4_5_flap/",
                       "state": f"{len(dynamic['frames'])} synchronized Forge samples at {dynamic['sequence']['sample_interval_seconds']} s intervals recorded {hits} rider/player cube-pair hits; all 168 corrected Blender views were regenerated and visually reviewed in the flap contact sheet."}]},
        {"round": 8, "status": "visually reviewed the refined candidate equipment SAT highlight after the revised sequence rerun",
         "findings": [{"id": "V21", "issue": "The updated 224-frame equipment audit reports recurring armor intersections that need classification and visual scope review.",
                       "fix": "Inspected the highlight render and classified the only two pairs as wing shoulder-root cubes against the armor central body cube; verified the saddle sequence has no SAT hits and generates no collision highlight.",
                       "evidence": "reports/rigging/EQUIPMENT_CLEARANCE_CANDIDATE_4_5_SEQUENCE_REFINED.json; renders/diagnostics/equipment_clearance_review_4_5_sequence_refined_sat/medium_armor_pegasus_bank_left_0000.png",
                       "state": f"All {armor['pair_frame_hits']} armor pair-frame hits belong to two ALLOWED_ATTACHMENT_INTERSECTION root/body pairs. No feather/armor pair or saddle contact remains in the proxy SAT run; in-game armor surface fit and rider equipment are not proven."}]}
    ])
    defects["blockers"] = [text for text in defects.get("blockers", [])
                            if "player mesh" not in text.lower() and "rider body" not in text.lower()
                            and "primary blockbench session remains an older unsaved document" not in text.lower()
                            and "current generated `.bbmodel` files were not opened" not in text.lower()
                            and "the +4.5 local candidate clears the seven selected static poses" not in text.lower()]
    defects["blockers"].append("The +4.5 local candidate clears the seven selected static poses and sampled flap; alternate sweep contacts, rider-worn equipment, final art approval, and production integration remain open. The two armor root/body pairs are classified as allowed attachments but still need rendered surface review.")
    save("reports/visual/VISUAL_DEFECTS.json", defects)

    coverage = load("reports/visual/VISUAL_COVERAGE.json")
    coverage["final_in_game_screenshots"] = len(list((ROOT / "renders/in_game").rglob("*.png")))
    coverage["mounted_rider_mesh_dynamic_flap_audit"] = {
        "report": "reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json",
        "frames": len(dynamic["frames"]), "interval_ms": round(dynamic["sequence"]["sample_interval_seconds"] * 1000),
        "duration_ms": round(dynamic["sequence"]["duration_seconds"] * 1000), "pair_hits": hits,
        "rider_cuboids": dynamic["audit"]["rider_cuboids_per_sample"],
        "wing_cuboids": dynamic["audit"]["wing_cuboids_per_sample"],
        "sample_age_ticks": dynamic["audit"]["sample_age_ticks"],
        "geometry_sha256": geometry_hash, "diagnostic_screenshots": 3,
        "contact_sheet": "renders/contact_sheets/25_pegasus_flap_rider_clearance.png",
        "production_geometry_modified": False,
    }
    coverage["required_temporary_sequence_coverage"] = {
        "status": "PASS" if all_required_present and all_required_valid else "PARTIAL",
        "required_sequence_count": len(required_sequences),
        "required_sampled_frame_count": sum(row["sampled_frames"] for row in sequence_coverage.values()),
        "required_render_count": sum(row["renders"] for row in sequence_coverage.values()),
        "required_views_per_frame": 8,
        "maximum_sample_interval_ms": 50,
        "sequences": sequence_coverage,
        "additional_sequences": {
            name: {"sampled_frames": len({row["time_ms"] for row in rows}), "renders": len(rows)}
            for name, rows in animation_groups.items() if name not in required_sequences
        },
        "manifest": "reports/visual/ANIMATION_RENDER_MANIFEST.json",
    }
    save("reports/visual/VISUAL_COVERAGE.json", coverage)

    checklist = load("reports/final/MODELING_ACCEPTANCE_CHECKLIST.json")
    note = (f" Latest +4.5 local candidate (geometry SHA-256 {geometry_hash}): 32 synchronized static Forge samples recorded "
            f"{sum(row['pair_hits'] for row in static['captures'])} rider/wing cube-pair hits, all in alternate pose(s) {', '.join(residual_poses)}; "
            f"the selected seven poses are clear. The temporary 1 s flap audit measured {len(dynamic['frames'])} live frames at 50 ms, "
            f"with {hits} rider-body hits. Revised 224-frame equipment SAT reports {armor['pair_frame_hits']} armor hits from two root/body attachment pairs "
            f"and {saddle['pair_frame_hits']} saddle hits. Diagnostic candidate only; production geometry is unchanged.")
    for key in ("GEOMETRY_READY", "RIGGING_READY", "POSE_VALIDATION_READY", "ANIMATION_PHASE_READY"):
        row = checklist[key]
        if "Latest +4.5 local candidate" not in row.get("evidence", ""):
            row["evidence"] = row.get("evidence", "").rstrip() + note
    geometry_validation = load("reports/geometry/GEOMETRY_VALIDATION.json")
    blockbench = geometry_validation.get("blockbench_editable_project_import", {})
    geometry_note = (" Current `.bbmodel` species projects were directly opened in Blockbench 5.2.4 with GeckoLib format confirmed: "
                     "unicorn 27 bones/34 cubes and Pegasus 88 bones/169 cubes; all six named model-file hashes match the import record. "
                     "The four named variant files share those species geometries but were not individually reopened. "
                     "Serialized geometry validation passes the unicorn; Pegasus is PARTIAL only because its untouched Icy source body contains two inherited zero-width mane cubes; no new degenerate cubes were found.")
    if blockbench.get("status") == "PASS" and "Blockbench 5.2.4" not in checklist["GEOMETRY_READY"].get("evidence", ""):
        checklist["GEOMETRY_READY"]["evidence"] = checklist["GEOMETRY_READY"].get("evidence", "").rstrip() + geometry_note
    checklist["GEOMETRY_READY"]["evidence"] = checklist["GEOMETRY_READY"].get("evidence", "").replace(
        "historical isolated Blockbench evidence records model tabs and the GeckoLib Animated Model format, but it predates the current v21 `.bbmodel` hashes, so current editable-project import is unverified; automated validation confirms current schema and element counts.",
        "current unicorn and Pegasus `.bbmodel` species projects were opened in Blockbench 5.2.4 with GeckoLib format and expected bone/cube counts confirmed; all six species/variant hashes match the import record, although the four variant files were not individually reopened.")
    checklist["GEOMETRY_READY"]["missing"] = checklist["GEOMETRY_READY"].get("missing", "").replace(
        "current `.bbmodel` import, ", "variant `.bbmodel` files not individually reopened, ")
    checklist["GEOMETRY_READY"]["missing"] = checklist["GEOMETRY_READY"].get("missing", "").replace(
        "The primary Blockbench session remains an older unsaved document; ", "")
    checklist["RIGGING_READY"]["missing"] = "One temporary GeckoLib loop was exercised in the local harness; original Icy animation retargeting, production interpolation/state-machine integration, and final approved joint limits remain open."
    checklist["POSE_VALIDATION_READY"]["evidence"] = checklist["POSE_VALIDATION_READY"]["evidence"].replace(
        "Sweep B reduces rider silhouette occlusion and was promoted to the temporary upstroke validation pose;",
        "Sweep A was selected for temporary upstroke validation; Sweep B remains an alternate pose with contacts;")
    checklist["ANIMATION_PHASE_READY"]["evidence"] = checklist["ANIMATION_PHASE_READY"]["evidence"].replace(
        "the upstroke sweep B was visually selected", "outward sweep A was selected; sweep B remains a colliding alternate")
    checklist["POSE_VALIDATION_READY"]["missing"] = "Alternate sweep pose contacts, rider-worn equipment, broader transition coverage, medium gear surface fit, and production renderer attachment remain open."
    checklist["ANIMATION_PHASE_READY"]["missing"] = "Original Icy animation retargeting and production-layer attachment remain unverified; temporary sequences are not a production state machine; rider-worn equipment, alternate sweep contacts, art approval, and integration remain open."
    checklist["renders"]["in_game_screenshot_files"] = len(list((ROOT / "renders/in_game").rglob("*.png")))
    checklist["renders"]["rider_mesh_candidate4_5_pose_refined_capture_count"] = len(static["captures"])
    checklist["renders"]["rider_mesh_candidate4_5_pose_refined_pair_hits"] = sum(row["pair_hits"] for row in static["captures"])
    checklist["renders"]["rider_mesh_dynamic_flap_capture_count"] = len(dynamic["frames"])
    checklist["renders"]["rider_mesh_dynamic_flap_pair_hits"] = hits
    checklist["renders"]["rider_mesh_dynamic_flap_interval_ms"] = round(dynamic["sequence"]["sample_interval_seconds"] * 1000)
    checklist["renders"]["rider_mesh_dynamic_flap_diagnostic_screenshots"] = 3
    checklist["renders"]["required_temporary_animation_sequences"] = len(required_sequences)
    checklist["renders"]["required_temporary_animation_sampled_frames"] = sum(row["sampled_frames"] for row in sequence_coverage.values())
    checklist["renders"]["required_temporary_animation_render_files"] = sum(row["renders"] for row in sequence_coverage.values())
    checklist["runtime_geometry"]["rider_mesh_clearance_candidate_sha256"] = geometry_hash
    harness_jars = sorted((ROOT / "local_development/forge_harness/build/libs").glob("*.jar"))
    if len(harness_jars) == 1:
        checklist["runtime_geometry"]["current_harness_jar_sha256"] = hashlib.sha256(harness_jars[0].read_bytes()).hexdigest().upper()
    checklist["runtime_geometry"]["rider_mesh_dynamic_flap"] = {
        "status": dynamic["status"], "samples": len(dynamic["frames"]), "interval_ms": round(dynamic["sequence"]["sample_interval_seconds"] * 1000),
        "pair_hits": hits, "geometry_sha256": geometry_hash,
        "report": "reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json"}
    save("reports/final/MODELING_ACCEPTANCE_CHECKLIST.json", checklist)

    # Add actual in-game samples to the render manifest using their recorded hashes.
    path = ROOT / "reports/visual/RENDER_MANIFEST.json"
    rows = json.loads(path.read_text(encoding="utf-8"))
    known = {row.get("path_relative") for row in rows}
    for ms in (0, 500, 1000):
        relative = f"renders/in_game/obb_rider_clearance/candidate4_5_flap/pegasus_white__flap__rear__{ms}.png"
        image = ROOT / relative
        if relative not in known and image.is_file():
            rows.append({"model": "pegasus_medium", "pose": "pegasus_flap", "camera": "rear",
                         "resolution_px": "1100x720", "method": "Forge 47.4.28 runClient screenshot of mounted Icy Andalusian with local 4.5 candidate overlay",
                         "path_absolute": str(image.resolve()), "path_relative": relative,
                         "geometry_sha256": geometry_hash, "time_ms": ms, "file_bytes": image.stat().st_size,
                         "screenshot_sha256": hashlib.sha256(image.read_bytes()).hexdigest()})
    path.write_text(json.dumps(rows, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

    # Make the latest review sheet discoverable when the visual index is regenerated.
    path = ROOT / "reports/visual/INDEX.html"
    html = path.read_text(encoding="utf-8")
    figure = ('<figure><a href="../../renders/contact_sheets/25_pegasus_flap_rider_clearance.png">'
              '<img src="../../renders/contact_sheets/25_pegasus_flap_rider_clearance.png" loading="lazy" '
              'alt="25 pegasus flap rider clearance"></a><figcaption>25 Pegasus flap rider clearance | '
              'actual Forge frames at 0, 500 and 1000 ms</figcaption></figure>')
    if "25_pegasus_flap_rider_clearance.png" not in html:
        html = html.replace("</main>", figure + "</main>")
        path.write_text(html, encoding="utf-8")

    # Refresh the concise latest-state section in the generated final report.
    path = ROOT / "reports/final/MODELING_FINAL_REPORT.md"
    report = path.read_text(encoding="utf-8")
    marker = "## Current state\n"
    if marker in report:
        report = report[:report.index(marker)] + f"""## Current state

`GEOMETRY_READY`, `RIGGING_READY`, `POSE_VALIDATION_READY`, `ANIMATION_PHASE_READY`, and `TEXTURE_PHASE_READY` remain **PARTIAL** in `MODELING_ACCEPTANCE_CHECKLIST.json`. The +4.5 local candidate has zero rider-body OBB contacts in the seven selected static poses and 21 sampled flap frames, while alternate sweep pose(s) {', '.join(residual_poses)} retain contacts. The candidate is not promoted and production geometry remains unchanged. Required temporary animation coverage is {len(required_sequences)} sequences / {sum(row['sampled_frames'] for row in sequence_coverage.values())} frames / {sum(row['renders'] for row in sequence_coverage.values())} renders at up to 50 ms; the additional `pegasus_brake` sequence adds {len({row['time_ms'] for row in animation_groups.get('pegasus_brake', [])})} frames / {len(animation_groups.get('pegasus_brake', []))} renders. The refined 224-sample Medium Andalusian equipment SAT reports no saddle contacts and only structural wing-root/armor-body attachment contacts. Rider-worn equipment, Arabian/Small tack, final art-direction review, production packaging, and original Icy animation retargeting remain open.

The candidate geometry is `validation/pegasus_inner_feathers_outward_4_5.geo.json`; the exact harness overlay source used for capture is archived at `validation/IcyWingOverlayGeometry.candidate4_5.java`. The active Forge harness overlay source is restored to its original production-equivalent geometry after the validation run. See `reports/rigging/RIDER_MESH_CLEARANCE_REPORT.md` and `reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json`.

See `ANIMATION_HANDOFF.md`, `TEXTURE_HANDOFF.md`, `reports/visual/VISUAL_DEFECTS.json`, `reports/rigging/POSE_COLLISION_REPORT.json`, and `reports/rigging/WING_CONTACT_REVIEW.md`.
"""
    report = report.replace(
        "Prior isolated GeckoLib-plugin import evidence predates the current v21 tapered-feather `.bbmodel` hashes, so the current editable-project UI import is unverified; the automated serialized-model validator confirms schema and element counts only.",
        "On 2026-12-03 the current unicorn and Pegasus `.bbmodel` source projects were opened in Blockbench 5.2.4 with the GeckoLib Animated Model format and expected 27/34 and 88/169 bone/cube counts; all six species/variant model file hashes match the import record. Variant files were not individually reopened. Serialized validation passes the unicorn and reports Pegasus PARTIAL only for two inherited zero-width source mane cubes; no new degenerate geometry was found.")
    report = report.replace("Sweep B was selected and promoted to the temporary upstroke validation pose.",
                            "Sweep A was selected for temporary upstroke validation; Sweep B retains rider contacts.")
    path.write_text(report, encoding="utf-8")

    # Add the mounted runtime result to the animation handoff without weakening caveats.
    path = ROOT / "reports/final/ANIMATION_HANDOFF.md"
    handoff = path.read_text(encoding="utf-8")
    marker = "Do not treat the preview poses as production animations."
    section = ("## Live mounted clearance evidence\n\n"
               f"A Forge 1.20.1 / GeckoLib 4.8.6 harness drove all {len(dynamic['frames'])} frames of the 1.0 s temporary flap at 50 ms intervals "
               f"on a mounted Icy Andalusian. Actual player and wing ModelPart OBB SAT recorded {hits} hits after correcting the temporary downstroke yaw sign. "
               f"The seven selected static poses also have zero hits on the +4.5 local candidate; alternate pose(s) {', '.join(residual_poses)} remain non-clear. "
               f"The revised 224-frame Medium Andalusian equipment SAT found {saddle['pair_frame_hits']} saddle contacts and "
               f"{armor['pair_frame_hits']} armor contacts from two structural root/body attachment pairs. See `reports/rigging/RIDER_MESH_CLEARANCE_REPORT.md`, "
               "`reports/rigging/RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json`, and `renders/contact_sheets/25_pegasus_flap_rider_clearance.png`.\n\n")
    if "## Live mounted clearance evidence" not in handoff and marker in handoff:
        handoff = handoff.replace(marker, section + marker)
    path.write_text(handoff, encoding="utf-8")

    print(f"Synced rider audit reports: static={len(static['captures'])}, dynamic={len(dynamic['frames'])}, hits={hits}")


if __name__ == "__main__":
    main()
