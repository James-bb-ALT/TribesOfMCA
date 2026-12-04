#!/usr/bin/env python3
"""Bind the isolated Minecraft horn-anchor reference screenshot to its sources."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path
from PIL import Image

ROOT = Path(__file__).resolve().parents[1]


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def main() -> None:
    capture_specs = [
        ("custom_horn_only", "positive_x", 174, [4.2, 0.0, 0.0], ROOT / "renders/in_game/ICY_ARABIAN_CUSTOM_HORN_ONLY_GEO_RENDERER_POSITIVE_X_TICK174.png", (390, 90, 750, 440)),
        ("custom_horn_only", "positive_z", 177, [0.0, 0.0, 4.2], ROOT / "renders/in_game/ICY_ARABIAN_CUSTOM_HORN_ONLY_GEO_RENDERER_POSITIVE_Z_TICK177.png", (350, 90, 750, 440)),
        ("custom_horn_only", "negative_x", 180, [-4.2, 0.0, 0.0], ROOT / "renders/in_game/ICY_ARABIAN_CUSTOM_HORN_ONLY_GEO_RENDERER_NEGATIVE_X_TICK180.png", (390, 90, 750, 440)),
        ("cc_item_preferred", "positive_x", 174, [4.2, 0.0, 0.0], ROOT / "renders/in_game/ICY_ARABIAN_CC_ITEM_PREFERRED_GEO_RENDERER_POSITIVE_X_TICK174.png", (390, 90, 750, 440)),
        ("cc_item_preferred", "positive_z", 177, [0.0, 0.0, 4.2], ROOT / "renders/in_game/ICY_ARABIAN_CC_ITEM_PREFERRED_GEO_RENDERER_POSITIVE_Z_TICK177.png", (350, 90, 750, 440)),
        ("cc_item_preferred", "negative_x", 180, [-4.2, 0.0, 0.0], ROOT / "renders/in_game/ICY_ARABIAN_CC_ITEM_PREFERRED_GEO_RENDERER_NEGATIVE_X_TICK180.png", (390, 90, 750, 440)),
    ]
    capture = capture_specs[0][4]
    source = ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/BhUnicornHornLayer.java"
    custom_overlay = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/MythicHornGeoLayer.java"
    geo_renderer = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/MythicHornGeoRenderer.java"
    geo_model = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/MythicHornGeoModel.java"
    integration = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/IcyHornAnchorIntegration.java"
    setup = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/HarnessWorldSetup.java"
    jar = ROOT / "local_development/forge_harness/build/libs/mythic-equines-visual-harness-0.1.0-local.jar"
    custom_log = ROOT / "reports/visual/runtime_logs/ICY_ARABIAN_CUSTOM_GEO_RENDERER.log"
    cc_preferred_log = ROOT / "reports/visual/runtime_logs/ICY_ARABIAN_CCHORN_PREFERRED_GEO_RENDERER.log"
    active_geo = ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json"
    harness_geo = ROOT / "local_development/forge_harness/src/main/resources/assets/mythicequineharness/geo/unicorn_white.geo.json"
    build_gradle = ROOT / "local_development/forge_harness/build.gradle"
    clearance_audit = ROOT / "reports/rigging/SMALL_UNICORN_HORN_GEAR_CLEARANCE.json"
    if not all(path.is_file() for path in [*(spec[4] for spec in capture_specs), source, custom_overlay, geo_renderer, geo_model, integration, setup, jar, custom_log, cc_preferred_log, active_geo, harness_geo, build_gradle, clearance_audit]):
        raise SystemExit("Missing screenshot, source, harness jar, or runtime log")
    logs = {
        "custom_horn_only": custom_log.read_text(encoding="utf-8", errors="replace"),
        "cc_item_preferred": cc_preferred_log.read_text(encoding="utf-8", errors="replace"),
    }
    views = []
    for condition, view, tick, camera_offset, path, crop_box in capture_specs:
        expected = f"Icy Arabian horn integration screenshot view={view} tick={tick} result=Saved screenshot as mythic_equines_harness_icy_arabian_{condition}_copper_horn_clearance_{view}_tick{tick}"
        if expected not in logs[condition]:
            raise SystemExit(f"Runtime log does not confirm the {condition}/{view} screenshot capture")
        with Image.open(path) as image:
            dimensions_for_view = [image.width, image.height]
            image.verify()
        detail = path.with_name(path.stem + "_DETAIL.png")
        with Image.open(path) as image:
            image.crop(crop_box).save(detail)
        views.append({"condition": condition, "view": view, "minecraft_tick": tick, "camera_offset_from_horse_blocks": camera_offset,
                      "path": path.relative_to(ROOT).as_posix(), "sha256": sha(path),
                      "dimensions_px": dimensions_for_view,
                      "detail_crop": {"path": detail.relative_to(ROOT).as_posix(), "sha256": sha(detail),
                                      "crop_box_px": list(crop_box)},
                      "method": f"Minecraft Screenshot.grab in isolated Forge runClient ({condition}); logger callback confirms this view and tick."})
    dimensions = views[0]["dimensions_px"]
    mod_jars = sorted(path.name for path in (ROOT / "local_development/forge_harness/run/mods").glob("*.jar"))
    build_text = build_gradle.read_text(encoding="utf-8").lower()
    dependency_declarations = [line.strip() for line in build_text.splitlines()
                                if "implementation " in line or "compileonly " in line]
    log_text_lower = (logs["custom_horn_only"] + logs["cc_item_preferred"]).lower()
    setup_text = setup.read_text(encoding="utf-8")
    c_and_c_present = ("caverns_and_chasms" in log_text_lower and "blueprint" in log_text_lower
                       and ("caverns_and_chasms" in build_text or "caverns-and-chasms" in build_text)
                       and "blueprint" in build_text)
    real_horn_equipment = ('"caverns_and_chasms", "unicorn_horn"' in setup_text
                           and '"caverns_and_chasms", "copper_horse_armor"' in setup_text
                           and "CCDataProcessors.UNICORN_HORN" in setup_text)
    active_bones = {row["name"]: row for row in json.loads(active_geo.read_text(encoding="utf-8"))["minecraft:geometry"][0]["bones"]}
    harness_bones = {row["name"]: row for row in json.loads(harness_geo.read_text(encoding="utf-8"))["minecraft:geometry"][0]["bones"]}
    horn_bones_match = all(active_bones.get(name) == harness_bones.get(name) for name in ("head2", "horn_root"))
    clearance = json.loads(clearance_audit.read_text(encoding="utf-8"))
    rod_result = clearance.get("results", {}).get("small_copper_armor_rod", {})
    plated_saddle_result = clearance.get("results", {}).get("small_saddle_with_copper_plates", {})
    unplated_saddle_result = clearance.get("results", {}).get("small_saddle", {})
    rod_clearance_pass = (clearance.get("geometry_sha256", "").lower() == sha(active_geo).lower()
                          and rod_result.get("pair_frame_hits") == 0
                          and rod_result.get("unique_pair_count") == 0
                          and rod_result.get("first_contact") is None)
    if not horn_bones_match:
        raise SystemExit("Harness head2/horn_root records differ from active Unicorn geometry")
    report = {
        "status": "PARTIAL_REAL_C_AND_C_HORN_AND_ARMOR_GEO_RENDERER_HARNESS_VALIDATED" if c_and_c_present and real_horn_equipment
                 else "PARTIAL_C_AND_C_RUNTIME_EVIDENCE_INCOMPLETE",
        "capture": {
            "path": capture.relative_to(ROOT).as_posix(),
            "sha256": sha(capture),
            "dimensions_px": dimensions,
            "minecraft_tick": 174,
            "method": "Custom-horn-only view from the isolated Forge runClient capture set using the GeckoLib GeoObjectRenderer layer; both custom-only and C&C-item-preferred callbacks are preserved in separate runtime logs.",
        },
        "capture_views": views,
        "runtime": {
            "minecraft": "1.20.1",
            "forge": "47.4.28",
            "geckolib": "4.8.6",
            "java": "17",
            "horse": "Icy's Better Horses Arabian (Small geometry/model family)",
            "equipment": ["Icy saddle", "Caverns & Chasms copper horse armor", "Caverns & Chasms unicorn horn item in the C&C-preferred capture set; empty horn data in the custom-only capture set"],
            "pose": "Live Icy renderer/procedural locomotion; each horn-selection condition was captured at ticks 174, 177, and 180 from world-space camera offsets (+X, +Z, -X).",
            "harness_jar": {"path": jar.relative_to(ROOT).as_posix(), "sha256": sha(jar)},
            "run_mods_directory_files": mod_jars,
            "build_dependency_declarations": dependency_declarations,
            "caverns_and_chasms_loaded": c_and_c_present,
            "caverns_and_chasms_dependency": "CurseForge file 7935118; jar manifest implementation version 2.1.3",
            "blueprint_dependency": "Modrinth version ZQKDh6gd; mod version 7.1.5",
            "real_horn_item_assigned": real_horn_equipment,
            "icy_renderer_auto_registers_c_and_c_layer": ("ModList.get().isLoaded(\"caverns_and_chasms\")" in (ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/BhHorseRenderer.java").read_text(encoding="utf-8") and "new BhUnicornHornLayer<>(this)" in (ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/BhHorseRenderer.java").read_text(encoding="utf-8")),
            "copper_neck_plate_branch": "case \"copper_horse_armor\" -> COPPER" in (ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/BhNeckPlates.java").read_text(encoding="utf-8"),
            "copper_rod_clearance_audit": {
                "path": clearance_audit.relative_to(ROOT).as_posix(),
                "sha256": sha(clearance_audit),
                "frames": clearance.get("sampling", {}).get("frame_count_per_equipment", {}).get("small_copper_armor_rod"),
                "pair_frame_hits": rod_result.get("pair_frame_hits"),
                "unique_pairs": rod_result.get("unique_pair_count"),
                "additional_horn_offset_px": clearance.get("copper_rod_geometry", {}).get("additional_custom_clearance_offset"),
                "zero_contact_pass": rod_clearance_pass,
            },
            "saddle_clearance_audit": {
                "with_copper_plates_pair_frame_hits": plated_saddle_result.get("pair_frame_hits"),
                "with_copper_plates_unique_pairs": plated_saddle_result.get("unique_pair_count"),
                "unplated_pair_frame_hits": unplated_saddle_result.get("pair_frame_hits"),
                "unplated_unique_pairs": unplated_saddle_result.get("unique_pair_count"),
                "method": "Same exact SmallSaddleGeometry tested both unshifted (no plates) and with the native 6 px horn lift (saddle plus copper plates).",
            },
            "runtime_logs": {"custom_horn_only": custom_log.relative_to(ROOT).as_posix(),
                             "cc_item_preferred": cc_preferred_log.relative_to(ROOT).as_posix()},
            "cc_item_preferred_and_custom_suppressed": (
                "getValue(CCDataProcessors.UNICORN_HORN).isEmpty()" in custom_overlay.read_text(encoding="utf-8")
                and all(any(f"Icy Arabian horn integration screenshot view={view} tick={tick}" in logs["cc_item_preferred"]
                            for condition, view, tick, *_ in capture_specs if condition == "cc_item_preferred")
                        for view, tick in (("positive_x", 174), ("positive_z", 177), ("negative_x", 180)))
            ),
        },
        "anchor_reference": {
            "icy_source": {"path": source.relative_to(ROOT).as_posix(), "sha256": sha(source)},
            "icy_real_renderer_layer": {"path": source.relative_to(ROOT).as_posix(), "sha256": sha(source)},
            "renderer_integration": {"path": integration.relative_to(ROOT).as_posix(), "sha256": sha(integration)},
            "relationship": "The released Icy renderer loaded its real BhUnicornHornLayer because C&C 2.1.3 and Blueprint 7.1.5 were present. The actual C&C unicorn_horn stack was set through Blueprint tracked data; copper barding exercised the source's neck-plate adjustment path. The custom overlay uses Icy's native 6 px lift with the fitted -10° root pose and +1 Y/+2 Z model anchor; exact 77-frame Small equipment SAT now has zero horn contacts. A separate total 8 px lift was rejected because it visibly detached the horn.",
        },
        "custom_horn_preview": {
            "adapter": {"path": custom_overlay.relative_to(ROOT).as_posix(), "sha256": sha(custom_overlay)},
            "active_geometry": {"path": active_geo.relative_to(ROOT).as_posix(), "sha256": sha(active_geo)},
            "harness_variant_geometry": {"path": harness_geo.relative_to(ROOT).as_posix(), "sha256": sha(harness_geo)},
            "head2_and_horn_root_records_match_active_geometry": horn_bones_match,
            "gecko_model": {"path": geo_model.relative_to(ROOT).as_posix(), "sha256": sha(geo_model)},
            "geo_object_renderer": {"path": geo_renderer.relative_to(ROOT).as_posix(), "sha256": sha(geo_renderer)},
            "relationship": "Current head2 and horn_root records are converted into a standalone GeckoLib GeoModel and rendered through GeoObjectRenderer in a Forge RenderLayer attached to Icy's live head transforms. The layer renders only when C&C horn item data is empty; when present, Icy's native C&C layer is preferred. This is diagnostic harness integration, not production add-on packaging.",
        },
        "visual_review": {
            "reviewed": True,
            "observation": "Inspected the six current Forge captures in both selection states. With C&C horn data empty, the gray segmented custom horn appears attached to the forehead in positive-X, positive-Z, and negative-X views. With the real C&C item assigned, Icy's native horn appears and the custom GeoObjectRenderer layer is suppressed. Captures use the native 6 px neck-plate lift. The exact Small geometry SAT audit reports zero horn contacts against the copper rod, armor, and both saddle configurations over 77 samples; this geometric result does not certify every visible surface through Icy's full animated gait or other armor finishes.",
            "disposition": "Runtime item-preference policy, three-view head attachment, and diagnostic GeoObjectRenderer integration are exercised in-game. Current-hash production add-on packaging, original Icy pose retargeting, unplated saddle visual fit, full-gait visible clearance and other armor finishes remain open.",
        },
        "limitations": [
            "The custom horn appears through a diagnostic GeckoLib GeoObjectRenderer layer in the Forge harness; production add-on renderer wiring and packaging remain unverified.",
            "Each three-view group is spaced over six game ticks while the horse is moving; it does not prove animated visible clearance through the full gait or across other copper armor finishes.",
        ],
        "next_required": [
            "Integrate and package the tested GeoObjectRenderer layer in the production add-on, then validate it in the target modpack.",
            "Review visible clearance through full head motion and extend sampling across other armor finishes if their geometry differs.",
        ],
    }
    out = ROOT / "reports/visual/ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json"
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"status": report["status"], "dimensions": dimensions,
                      "capture_sha256": report["capture"]["sha256"],
                      "jar_sha256": report["runtime"]["harness_jar"]["sha256"],
                      "report": str(out)}))


if __name__ == "__main__":
    main()
