# Mounted rider mesh clearance audit

## Method

Forge 47.4.28 `RenderPlayerEvent.Post` captured the actual posed player model while mounted on Icy's Andalusian. The harness transformed each player's head, torso, arms, sleeves, legs, and pants cubes through the live render pose, then compared them with the live wing `ModelPart` cubes using 15-axis OBB SAT. Static comparisons accept only same-game-tick samples (age 0).

The capture run was originally labeled a local +4.5-unit candidate. Its SHA-256 `8ba1251a541ed75a51a6f7e300d9b5a11725dd35ab94a972b3ff390343f253ef` now exactly matches the active Pegasus GeoModel source and local export. This validates that geometry hash in the isolated harness; it does not represent a packaged production add-on.

## Static pose results

The original baseline produced 1,270 intersecting wing/player cube pairs across 32 views (8 poses × 4 camera angles). The older +3-unit candidate produced 838 pairs. The current +4.5 candidate with refined outward static poses produced 310 pairs, a 75.59% reduction from baseline, with 28/32 zero-hit views.

| Pose | Baseline hits by rear/left/elevated/right | +4.5 V2 hits |
| --- | --- | --- |
| Folded | 24 / 24 / 24 / 24 | 0 / 0 / 0 / 0 |
| Glide | 16 / 18 / 18 / 18 | 0 / 0 / 0 / 0 |
| Half-open | 58 / 56 / 52 / 56 | 0 / 0 / 0 / 0 |
| Upstroke | 92 / 92 / 92 / 90 | 0 / 0 / 0 / 0 |
| Downstroke | 24 / 26 / 28 / 28 | 0 / 0 / 0 / 0 |
| Fully open | 10 / 10 / 10 / 12 | 0 / 0 / 0 / 0 |
| Upstroke sweep A | 0 / 0 / 0 / 0 | 0 / 0 / 0 / 0 |
| Upstroke sweep B | 92 / 92 / 92 / 92 | 78 / 78 / 78 / 76 |
| **Total** | **1,270** | **310** |

Sweep B is a rejected stress pose: its shoulder yaw is reversed relative to the approved outward upstroke, sweeping the inner secondaries across the rider's arms and legs. Its 76–78 cube-pair contacts per view match the visible overlap in [contact sheet 24](../../renders/contact_sheets/24_rider_mesh_clearance_pose_refinement.png). Sweep A is the selected validation upstroke and has zero hits. Sweep B is recorded as a pose limitation and is not approved for the animation handoff. See [V2 samples](RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json) and [paired comparison](RIDER_MESH_CLEARANCE_POSE_REFINEMENT_COMPARISON.json).

## Dynamic 50 ms flap result

A separate isolated Forge run applied all 21 frames of the regenerated 1.0-second temporary `pegasus_flap` sequence directly to the live wing ModelParts. Every frame paired 12 mounted-player cubes with 146 wing cubes at the same game tick. The first run exposed four pair hits at 500 ms (secondary feathers against both arms and sleeve overlays). I corrected the temporary downstroke yaw sign and repeated the full run. The corrected sequence records **0 pair hits across all 21 frames**.

This is a diagnostic pose driver, not a production GeckoLib animation attachment or full interpolation test between 50 ms samples. It does not cover rider-worn armor or held items. Direct Forge screenshots at 0, 500, and 1,000 ms are in [the capture folder](../../renders/in_game/obb_rider_clearance/candidate4_5_flap/); see [contact sheet 25](../../renders/contact_sheets/25_pegasus_flap_rider_clearance.png) and [frame report](RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json).

## Equipment scope and decision

The matching 224-sample current-geometry equipment SAT report (`EQUIPMENT_CLEARANCE_PRODUCTION.json`) found 0 saddle contacts. Armor reported 448 pair-frame hits from only two repeated pairs: left/right structural shoulder root against the armor's central body cube. The feather/equipment contacts present in earlier candidates were eliminated; the two root contacts are `ALLOWED_ATTACHMENT_INTERSECTION` pairs and remain flagged for rendered surface review. Only adult Medium Andalusian tack was tested.

The 4.5-unit inner-feather offset is now the active local geometry because revalidation removed every medium saddle contact and all non-root armor contacts. Keep the refined pose set with sweep B excluded; The selected static poses and sampled flap have zero rider-body OBB contacts. Sweep B is an explicitly rejected inward-sweep stress pose; it is not part of the approved pose set. Rider-worn equipment, Arabian/Small tack, visual approval, and production integration remain open. SAT counts cube-volume contacts and may count overlapping player clothing layers separately.

## Evidence and reproduction

- [Baseline sample JSON](RIDER_MESH_CLEARANCE_BASELINE.json)
- [+3 candidate sample JSON](RIDER_MESH_CLEARANCE_CANDIDATE3.json)
- [+4.5 V2 sample JSON](RIDER_MESH_CLEARANCE_CANDIDATE4_5_POSE_REFINED_V2.json)
- [Dynamic flap report](RIDER_MESH_DYNAMIC_FLAP_CLEARANCE.json)
- [Equipment sequence report](EQUIPMENT_CLEARANCE_CANDIDATE_4_5_SEQUENCE_REFINED.json)
- [Baseline and +3 comparison](RIDER_MESH_CLEARANCE_COMPARISON.json)
- [Baseline and +4.5 V2 comparison](RIDER_MESH_CLEARANCE_POSE_REFINEMENT_COMPARISON.json)
- [Screenshots: baseline](../../renders/in_game/obb_rider_clearance/baseline_sync)
- [Screenshots: +4.5 static candidate](../../renders/in_game/obb_rider_clearance/candidate4_5_pose_refined_v2)
- [Screenshots: dynamic flap](../../renders/in_game/obb_rider_clearance/candidate4_5_flap)
- Audit implementation: `local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/RiderMeshClearanceAudit.java`.
- Reproduction tools: `tools/summarize_rider_mesh_capture.py`, `tools/summarize_dynamic_rider_mesh_capture.py`, and `tools/compare_rider_mesh_captures.py`.
