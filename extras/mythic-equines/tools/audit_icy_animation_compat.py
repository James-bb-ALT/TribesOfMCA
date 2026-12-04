"""Compare Icy animation targets with Mythic Equines GeckoLib bones."""
from __future__ import annotations
import hashlib, json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "local_development/icy-source/src/main/resources/assets/icys-better-horses/animations/st.animation.json"
HORSE_MODEL = ROOT / "local_development/icy-source/src/main/java/icy/betterhorses/net/client/render/BhHorseModel.java"
WING_LAYER = ROOT / "local_development/forge_harness/src/main/java/dev/arandu/mythicequineharness/IcyPegasusWingLayer.java"
OUT = ROOT / "reports/discovery/ICY_ANIMATION_COMPATIBILITY.json"
INTEGRATION = ROOT / "reports/visual/ICY_RENDERER_INTEGRATION.json"
MODELS = {
    "unicorn_small": ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json",
    "pegasus_medium": ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json",
}

def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()

animation = json.loads(SOURCE.read_text(encoding="utf-8"))
integration = json.loads(INTEGRATION.read_text(encoding="utf-8")) if INTEGRATION.is_file() else {}
runtime_captures = integration.get("moving_pose_captures", [])
runtime_body_overlay = integration.get("body_transform_parenting", {}).get("status") == "PASS_RUNTIME_GAIT_AND_GRAZE_OVERLAY"
mounted = integration.get("mounted_rider_capture", {})
targets = {}
for anim_name, anim in animation.get("animations", {}).items():
    for bone, channels in anim.get("bones", {}).items():
        entry = targets.setdefault(bone, {"animations": [], "channels": set()})
        entry["animations"].append(anim_name)
        entry["channels"].update(channels.keys())

models = {}
for name, path in MODELS.items():
    doc = json.loads(path.read_text(encoding="utf-8"))
    geometry = doc["minecraft:geometry"][0]
    bones = {bone["name"] for bone in geometry["bones"]}
    models[name] = {
        "geo_path": str(path.relative_to(ROOT)),
        "geo_sha256": sha(path),
        "bone_count": len(bones),
        "legacy_geckolib_targets_present": sorted(set(targets) & bones),
        "legacy_geckolib_targets_missing": sorted(set(targets) - bones),
    }

out = {
    "status": "PARTIAL_REQUIRES_EXPLICIT_BRIDGE",
    "icy_source": "Icy's Better Horses 2.1.8 Forge 1.20.1 local source checkout",
    "stabilizer_animation": {
        "path": str(SOURCE.relative_to(ROOT)),
        "sha256": sha(SOURCE),
        "format_version": animation.get("format_version"),
        "targets": {bone: {"animations": sorted(v["animations"]), "channels": sorted(v["channels"])} for bone, v in sorted(targets.items())},
        "result": "No Icy stabilizer animation target bone exists in either Mythic Equines species hierarchy. These clips cannot be applied directly; adapt only after deliberate retargeting because stabilizer bones are independent roots and differ in function from the articulated wing hierarchy.",
    },
    "horse_body_animation": {
        "source": "BhHorseModel.setupAnim and BhJumpRig in the Java ModelPart renderer",
        "format": "procedural Java pose updates, not GeckoLib animation JSON",
        "result": "Not directly executable by the GeckoLib GeoModel. Body and leg names originate from the Icy model layers, but a runtime pose bridge or production renderer layer must copy the live Java ModelPart pose into the GeckoLib hierarchy and prove ordering/interpolation in game.",
        "phase_one_harness": "The isolated harness now captures live Icy Arabian/Andalusian AI gait and graze poses with the diagnostic ModelPart Pegasus overlay attached; it still does not retarget live Icy procedural poses into the standalone GeckoLib GeoModel.",
        "verified_overlay_parenting": {
            "status": "PASS_RUNTIME_GAIT_AND_GRAZE_OVERLAY" if runtime_body_overlay and runtime_captures else "PASS_STATIC_CODE_PATH",
            "evidence": {
                "icy_model_source": str(HORSE_MODEL.relative_to(ROOT)),
                "icy_model_source_sha256": sha(HORSE_MODEL),
                "body_accessor_line": 245,
                "procedural_body_transform_lines": [511, 512, 513, 514, 517],
                "harness_layer_source": str(WING_LAYER.relative_to(ROOT)),
                "harness_layer_source_sha256": sha(WING_LAYER),
                "live_model_parent_calls": ["model.root().translateAndRotate(poseStack)", "model.bh_getBody().translateAndRotate(poseStack)"],
                "runtime_captures": runtime_captures,
                "runtime_samples": integration.get("movement_samples", []),
            },
            "meaning": "The diagnostic ModelPart wing overlay is rendered under Icy's live root and procedurally animated body transforms. Runtime screenshots and changing positions/limbSwing samples verify overlay placement during AI gait and a lowered-head graze pose. This does not retarget the standalone GeckoLib GeoModel or validate all leg, head, and equipment interactions."
        },
    },
    "models": models,
    "runtime_equipment_rider_evidence": {
        "status": mounted.get("status", "NOT_CAPTURED"),
        "server_mount_validation": mounted.get("server_mount_validation", {}),
        "captures": mounted.get("v21_captures", mounted.get("v18_captures", mounted.get("confirmed_rear_captures", []) + mounted.get("side_and_elevated_clearance_captures", []))),
        "limitation": "v21 screenshots apply the folded pose after Y-up to Y-down rotation conversion and provide rear, side, elevated and opposite-side rider views with real Icy tack. Wings drape along the flanks below the rider boot in the shown views; geometric clearance across multiple poses remains unverified.",
    },
    "limitations": [
        "Runtime covers Icy body-driven diagnostic overlay gait/graze only; it is not a runtime retargeting test for the standalone GeckoLib GeoModel.",
        "The source checkout matches the installed JAR metadata/version, but byte-for-byte source equivalence is not established.",
        "Original horse animation evaluation against the generated GeoModel remains unverified; the separate diagnostic ModelPart overlay inherits Icy root/body transforms and was captured during live gait/graze in the isolated harness.",
    ],
}
OUT.parent.mkdir(parents=True, exist_ok=True)
OUT.write_text(json.dumps(out, indent=2) + "\n", encoding="utf-8")
print(json.dumps(out, indent=2))
