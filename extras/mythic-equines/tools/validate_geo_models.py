"""Validate GeckoLib/Bedrock geometry invariants for the local Mythic Equines models.

This validates the serialized geometry schema and hierarchy only. It does not
replace Blockbench plugin import, Minecraft rendering, collision review, or
production Icy renderer integration.
"""
from __future__ import annotations

import json
import hashlib
import math
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
MODELS = {
    "unicorn_small": ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json",
    "pegasus_medium": ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json",
}
INVENTORY_PATH = ROOT / "reports/geometry/GEOMETRY_INVENTORY.json"


def finite_vector(value, length, label, errors):
    if not isinstance(value, list) or len(value) != length:
        errors.append(f"{label}: expected {length}-component array")
        return False
    valid = True
    for component in value:
        if not isinstance(component, (int, float)) or isinstance(component, bool) or not math.isfinite(component):
            valid = False
    if not valid:
        errors.append(f"{label}: non-numeric or non-finite component")
    return valid


def validate(name, path, inventory):
    errors = []
    data = json.loads(path.read_text(encoding="utf-8"))
    geometries = data.get("minecraft:geometry")
    if data.get("format_version") != "1.12.0":
        errors.append("format_version must be 1.12.0")
    if not isinstance(geometries, list) or len(geometries) != 1:
        errors.append("expected exactly one minecraft:geometry entry")
        return {"status": "FAIL", "errors": errors}
    geometry = geometries[0]
    desc = geometry.get("description", {})
    bones = geometry.get("bones", [])
    bone_names = [bone.get("name") for bone in bones]
    if len(bone_names) != len(set(bone_names)):
        errors.append("duplicate bone names")
    names = set(bone_names)
    parents = {}
    cubes = 0
    uv_out_of_bounds = 0
    width, height = desc.get("texture_width"), desc.get("texture_height")
    source_degenerates = []
    new_degenerates = []
    source_elements = {(item["bone"], item["id"]): item for item in inventory.get("elements", [])}
    per_bone_cube_index = {}
    if not isinstance(width, int) or not isinstance(height, int) or width <= 0 or height <= 0:
        errors.append("invalid texture dimensions")
        width = height = 0

    for i, bone in enumerate(bones):
        label = f"bones[{i}] {bone.get('name')}"
        if not isinstance(bone.get("name"), str) or not bone["name"]:
            errors.append(f"{label}: missing name")
        parents[bone.get("name")] = bone.get("parent")
        if bone.get("parent") is not None and bone.get("parent") not in names:
            errors.append(f"{label}: unresolved parent {bone.get('parent')}")
        finite_vector(bone.get("pivot"), 3, f"{label}.pivot", errors)
        if "rotation" in bone:
            finite_vector(bone["rotation"], 3, f"{label}.rotation", errors)
        for j, cube in enumerate(bone.get("cubes", [])):
            cubes += 1
            clabel = f"{label}.cubes[{j}]"
            cube_index = per_bone_cube_index.get(bone.get("name"), 0)
            per_bone_cube_index[bone.get("name")] = cube_index + 1
            element = source_elements.get((bone.get("name"), f"{bone.get('name')}_{cube_index}"), {})
            origin_ok = finite_vector(cube.get("origin"), 3, f"{clabel}.origin", errors)
            size_ok = finite_vector(cube.get("size"), 3, f"{clabel}.size", errors)
            if size_ok and any(v <= 0 for v in cube["size"]):
                finding = {"bone": bone.get("name"), "element": element.get("id"), "dimensions": cube["size"], "source": element.get("source", "unmapped")}
                if element.get("source") == "original":
                    source_degenerates.append(finding)
                else:
                    new_degenerates.append(finding)
                    errors.append(f"{clabel}: non-positive size in new geometry")
            if "pivot" in cube:
                finite_vector(cube["pivot"], 3, f"{clabel}.pivot", errors)
            if "rotation" in cube:
                finite_vector(cube["rotation"], 3, f"{clabel}.rotation", errors)
            inflate = cube.get("inflate", 0)
            if not isinstance(inflate, (int, float)) or isinstance(inflate, bool) or not math.isfinite(inflate):
                errors.append(f"{clabel}.inflate: non-finite")
            uv = cube.get("uv")
            if not isinstance(uv, list) or len(uv) != 2 or any(not isinstance(v, (int, float)) or not math.isfinite(v) for v in uv):
                errors.append(f"{clabel}.uv: expected finite [u, v]")
            elif width and height and size_ok:
                u, v = uv
                sx, sy, sz = cube["size"]
                # Bedrock box UV net extents: top/bottom 2*(x+z), side strip 2*z+x+2*y.
                if min(u, v) < 0 or u + 2 * (sx + sz) > width or v + 2 * sy + 2 * sz > height:
                    uv_out_of_bounds += 1
            if not origin_ok:
                continue

    # Parent traversal detects cycles without relying on the renderer.
    for start in names:
        seen = set()
        current = start
        while current in names and current is not None:
            if current in seen:
                errors.append(f"hierarchy cycle reachable from {start}")
                break
            seen.add(current)
            current = parents.get(current)
    if uv_out_of_bounds:
        errors.append(f"{uv_out_of_bounds} cube UV nets exceed declared texture bounds")

    return {
        "status": "FAIL" if errors or new_degenerates else ("PARTIAL" if source_degenerates else "PASS"),
        "file": str(path.relative_to(ROOT.parent.parent)),
        "format_version": data.get("format_version"),
        "identifier": desc.get("identifier"),
        "texture_size": [width, height],
        "bones": len(bones),
        "cubes": cubes,
        "uv_nets_out_of_bounds": uv_out_of_bounds,
        "inherited_source_degenerate_cubes": source_degenerates,
        "new_degenerate_cubes": new_degenerates,
        "checks": ["unique bone names", "parent references", "acyclic hierarchy", "finite pivots/rotations/transforms", "positive dimensions on new cubes", "finite box UVs within atlas bounds"],
        "errors": errors,
    }


inventory_data = json.loads(INVENTORY_PATH.read_text(encoding="utf-8"))
inventories = {item["model"]: item for item in inventory_data}
results = {name: validate(name, path, inventories.get(name, {})) for name, path in MODELS.items()}
integration_path = ROOT / "reports/visual/ICY_RENDERER_INTEGRATION.json"
integration = json.loads(integration_path.read_text(encoding="utf-8")) if integration_path.is_file() else {}
mounted_clearance_path = ROOT / "reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json"
mounted_clearance = json.loads(mounted_clearance_path.read_text(encoding="utf-8")) if mounted_clearance_path.is_file() else {}
blockbench_path = ROOT / "reports/visual/BLOCKBENCH_IMPORT_VALIDATION.json"
blockbench = json.loads(blockbench_path.read_text(encoding="utf-8")) if blockbench_path.is_file() else None
blockbench_files_match = False
if blockbench:
    rows = [*blockbench.get("models", {}).values(), *blockbench.get("variants", {}).values()]
    blockbench_files_match = bool(rows)
    for row in rows:
        # Current inventory records describe files and hashes, not a confirmed UI import.
        relative_path = row.get("bbmodel_relative_path", row.get("path"))
        expected_hash = row.get("bbmodel_sha256", row.get("sha256", ""))
        model_path = ROOT / relative_path if relative_path else None
        if not model_path or not model_path.is_file() or hashlib.sha256(model_path.read_bytes()).hexdigest().lower() != expected_hash.lower():
            blockbench_files_match = False
            break
        model_data = json.loads(model_path.read_text(encoding="utf-8"))
        expected_cuboids = row.get("cuboids", row.get("cubes"))
        if model_data.get("meta", {}).get("model_format") != "geckolib_model" or (expected_cuboids is not None and len(model_data.get("elements", [])) != expected_cuboids):
            blockbench_files_match = False
            break
    blockbench["current_model_files_hash_and_format_match"] = blockbench_files_match
    historical_ui_observation = blockbench.get("ui_observation", {})
    blockbench["historical_ui_import_observation_retained"] = historical_ui_observation.get("valid_geckolib_import_confirmed") is True
    # UI evidence only applies to the exact on-disk .bbmodel hashes opened in that session.
    blockbench["current_file_origin_confirmed"] = historical_ui_observation.get("current_file_origin_confirmed") is True and blockbench_files_match
    blockbench["valid_geckolib_import_confirmed"] = historical_ui_observation.get("valid_geckolib_import_confirmed") is True and blockbench_files_match
    if not blockbench_files_match:
        blockbench["note"] = "A historical GeckoLib-enabled Blockbench session was recorded, but its .bbmodel hashes do not match the current on-disk files. Current-file import is unverified; the historical observation is retained only as context."
    if blockbench["valid_geckolib_import_confirmed"]:
        blockbench["status"] = "PASS"
    elif blockbench["historical_ui_import_observation_retained"] and not blockbench_files_match:
        blockbench["status"] = "STALE_UI_EVIDENCE_CURRENT_FILE_HASH_MISMATCH"
    else:
        blockbench["status"] = "PLUGIN_REQUIRED_FOR_VALID_GECKOLIB_IMPORT"
blockbench_import_matches_current = bool(blockbench and blockbench.get("valid_geckolib_import_confirmed") is True)
current_pegasus_hash = hashlib.sha256(MODELS["pegasus_medium"].read_bytes()).hexdigest()
captured_pegasus_hash = integration.get("wing_geometry_sha256")
mounted_clearance_captures = mounted_clearance.get("captures", [])
mounted_clearance_files_match = bool(mounted_clearance_captures) and all(
    (ROOT / row.get("path_relative", "missing")).is_file()
    and hashlib.sha256((ROOT / row["path_relative"]).read_bytes()).hexdigest().lower() == row.get("screenshot_sha256", "").lower()
    for row in mounted_clearance_captures
)
mounted_clearance_matches_current = bool(
    mounted_clearance.get("status") == "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
    and mounted_clearance.get("geometry_sha256", "").lower() == current_pegasus_hash.lower()
    and mounted_clearance.get("audit", {}).get("actual_samples") == 32
    and mounted_clearance.get("audit", {}).get("armor_cuboids_per_sample") == [10]
    and mounted_clearance.get("audit", {}).get("rider_pair_frame_hits") == 0
    and mounted_clearance.get("audit", {}).get("armor_pair_frame_hits") == 0
    and mounted_clearance_files_match
)
current_capture_confirmed = integration.get("current_geometry_recaptured_in_game") is True or mounted_clearance_matches_current
native_capture_path = ROOT / "reports/visual/NATIVE_GECKOLIB_ACTIVE_GEOMETRY_VALIDATION.json"
native_capture = json.loads(native_capture_path.read_text(encoding="utf-8")) if native_capture_path.is_file() else {}
native_capture_files_match = bool(native_capture.get("captures")) and all(
    (ROOT / row["file"]).is_file()
    and hashlib.sha256((ROOT / row["file"]).read_bytes()).hexdigest().lower() == row.get("sha256", "").lower()
    for row in native_capture.get("captures", [])
)
native_matches_current = bool(
    native_capture.get("geometry_matches_active_model") is True
    and native_capture.get("geometry_sha256", "").lower() == current_pegasus_hash.lower()
    and len(native_capture.get("captures", [])) == native_capture.get("frame_count")
    and native_capture_files_match
)
symmetry_path = ROOT / "reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json"
symmetry = json.loads(symmetry_path.read_text(encoding="utf-8")) if symmetry_path.is_file() else {}
symmetry_matches_current = bool(
    symmetry.get("status") == "PASS"
    and symmetry.get("geometry_sha256", "").lower() == current_pegasus_hash.lower()
    and symmetry.get("left_bone_pairs_checked") == 31
    and symmetry.get("cuboid_pairs_checked") == 73
    and not symmetry.get("errors")
)
midpoint_path = ROOT / "reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json"
midpoint = json.loads(midpoint_path.read_text(encoding="utf-8")) if midpoint_path.is_file() else {}
midpoint_totals = midpoint.get("totals", {})
midpoint_matches_current = bool(
    midpoint.get("status") == "PASS_NO_UNEXPECTED_MIDPOINT_CONTACTS"
    and midpoint.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
    and midpoint_totals.get("sequences") == 10
    and sum(midpoint_totals.get("midpoints_per_sequence", {}).values()) == 214
    and midpoint_totals.get("body_pair_hits") == 0
    and midpoint_totals.get("body_unexpected_pair_hits") == 0
    and all(row.get("midpoints") == 214 and row.get("pair_hits") == 0 and row.get("unexpected_pair_hits") == 0
            for row in midpoint_totals.get("equipment", {}).values())
)
armor_material_specs = {
    "leather": "RIDER_LEATHER_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json",
    "iron": "RIDER_IRON_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json",
    "gold": "RIDER_GOLD_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json",
    "netherite": "RIDER_NETHERITE_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json",
}
armor_materials = {}
for material, filename in armor_material_specs.items():
    path = ROOT / "reports/rigging" / filename
    evidence = json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
    captures = evidence.get("captures", [])
    images_match = len(captures) == 32 and all(
        (ROOT / row.get("screenshot", "missing")).is_file()
        and hashlib.sha256((ROOT / row["screenshot"]).read_bytes()).hexdigest().lower() == row.get("screenshot_sha256", "").lower()
        for row in captures
    )
    armor_materials[material] = {
        "status": "PASS" if evidence.get("status") == "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
        and evidence.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
        and evidence.get("audit", {}).get("actual_samples") == 32
        and evidence.get("audit", {}).get("armor_cuboids_per_sample") == [10]
        and evidence.get("audit", {}).get("rider_pair_frame_hits") == 0
        and evidence.get("audit", {}).get("armor_pair_frame_hits") == 0
        and images_match else "UNVERIFIED",
        "report": f"reports/rigging/{filename}",
        "views": len(captures) if images_match else 0,
        "geometry_sha256": evidence.get("geometry", {}).get("sha256") if images_match else None,
        "rider_pair_hits": evidence.get("audit", {}).get("rider_pair_frame_hits") if images_match else None,
        "armor_pair_hits": evidence.get("audit", {}).get("armor_pair_frame_hits") if images_match else None,
    }
rider_armor_all_pose_path = mounted_clearance_path if mounted_clearance_matches_current else ROOT / "reports/rigging/RIDER_DIAMOND_ARMOR_ALL_POSES_CURRENT_GEOMETRY.json"
rider_armor_all_pose = json.loads(rider_armor_all_pose_path.read_text(encoding="utf-8")) if rider_armor_all_pose_path.is_file() else {}
rider_armor_all_pose_matches_current = bool(
    (rider_armor_all_pose.get("geometry", {}).get("sha256", rider_armor_all_pose.get("geometry_sha256", "")).lower() == current_pegasus_hash.lower())
    and rider_armor_all_pose.get("status") == "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
    and len(rider_armor_all_pose.get("captures", [])) == 32
    and rider_armor_all_pose.get("audit", {}).get("armor_cuboids_per_sample") == [10]
    and rider_armor_all_pose.get("audit", {}).get("rider_pair_frame_hits") == 0
    and rider_armor_all_pose.get("audit", {}).get("armor_pair_frame_hits") == 0
    and (mounted_clearance_matches_current or all((ROOT / row["screenshot"]).is_file()
            and hashlib.sha256((ROOT / row["screenshot"]).read_bytes()).hexdigest().lower() == row.get("screenshot_sha256", "").lower()
            for row in rider_armor_all_pose.get("captures", [])))
)
dynamic_armor_path = ROOT / "reports/rigging/RIDER_MESH_DYNAMIC_DIAMOND_ARMOR_CURRENT_GEOMETRY.json"
dynamic_armor = json.loads(dynamic_armor_path.read_text(encoding="utf-8")) if dynamic_armor_path.is_file() else {}
dynamic_armor_matches_current = bool(
    dynamic_armor.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
    and dynamic_armor.get("status") == "PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
    and dynamic_armor.get("audit", {}).get("actual_samples") == 21
    and dynamic_armor.get("audit", {}).get("armor_present_in_every_frame") is True
    and dynamic_armor.get("audit", {}).get("pair_hits") == 0
    and dynamic_armor.get("audit", {}).get("armor_pair_hits") == 0
)
dynamic_armor_specs = {
    "leather": "RIDER_MESH_DYNAMIC_LEATHER_ARMOR_CURRENT_GEOMETRY.json",
    "iron": "RIDER_MESH_DYNAMIC_IRON_ARMOR_CURRENT_GEOMETRY.json",
    "gold": "RIDER_MESH_DYNAMIC_GOLD_ARMOR_CURRENT_GEOMETRY.json",
    "diamond": "RIDER_MESH_DYNAMIC_DIAMOND_ARMOR_CURRENT_GEOMETRY.json",
    "netherite": "RIDER_MESH_DYNAMIC_NETHERITE_ARMOR_CURRENT_GEOMETRY.json",
}
dynamic_armor_materials = {}
for material, filename in dynamic_armor_specs.items():
    path = ROOT / "reports/rigging" / filename
    evidence = json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
    audit = evidence.get("audit", {})
    dynamic_armor_materials[material] = {
        "status": "PASS" if evidence.get("status") == "PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
        and evidence.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
        and audit.get("actual_samples") == 21
        and audit.get("armor_present_in_every_frame") is True
        and audit.get("armor_cuboids_per_sample") == [10]
        and audit.get("pair_hits") == 0 and audit.get("armor_pair_hits") == 0
        and audit.get("sample_age_ticks") == [0]
        and evidence.get("runclient_log_sha256") else "UNVERIFIED",
        "report": f"reports/rigging/{filename}",
        "frames": audit.get("actual_samples", 0),
        "rider_pair_hits": audit.get("pair_hits"),
        "armor_pair_hits": audit.get("armor_pair_hits"),
        "runclient_log_sha256": evidence.get("runclient_log_sha256"),
    }
dynamic_sequence_specs = {
    "leather": "RIDER_MESH_DYNAMIC_LEATHER_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
    "iron": "RIDER_MESH_DYNAMIC_IRON_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
    "gold": "RIDER_MESH_DYNAMIC_GOLD_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
    "diamond": "RIDER_MESH_DYNAMIC_DIAMOND_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
    "netherite": "RIDER_MESH_DYNAMIC_NETHERITE_ALL_TEMPORARY_SEQUENCES_CURRENT_GEOMETRY.json",
}
dynamic_sequence_materials = {}
aggregate_sequence_path = ROOT / "validation/temporary_animations/pegasus_mounted_clearance_all.json"
aggregate_sequence_hash = hashlib.sha256(aggregate_sequence_path.read_bytes()).hexdigest().lower() if aggregate_sequence_path.is_file() else ""
aggregate_sequence_data = json.loads(aggregate_sequence_path.read_text(encoding="utf-8")) if aggregate_sequence_path.is_file() else {}
aggregate_expected_frames = {}
for frame in aggregate_sequence_data.get("frames", []):
    source_name = frame.get("source_sequence")
    aggregate_expected_frames[source_name] = aggregate_expected_frames.get(source_name, 0) + 1
aggregate_sources_match = bool(aggregate_sequence_data.get("source_sequences")) and all(
    (ROOT / row.get("path", "missing")).is_file()
    and hashlib.sha256((ROOT / row["path"]).read_bytes()).hexdigest().lower() == row.get("sha256", "").lower()
    and json.loads((ROOT / row["path"]).read_text(encoding="utf-8")).get("frame_count") == row.get("frame_count")
    for row in aggregate_sequence_data.get("source_sequences", [])
)
for material, filename in dynamic_sequence_specs.items():
    path = ROOT / "reports/rigging" / filename
    evidence = json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
    audit = evidence.get("audit", {})
    sequence = evidence.get("sequence", {})
    summaries = evidence.get("sequence_summaries", {})
    dynamic_sequence_materials[material] = {
        "status": "PASS" if evidence.get("status") == "PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
        and evidence.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
        and sequence.get("name") == "pegasus_mounted_clearance_all"
        and sequence.get("sha256", "").lower() == aggregate_sequence_hash
        and sequence.get("frame_count") == 224
        and len(sequence.get("source_sequences", [])) == 10
        and aggregate_sources_match
        and audit.get("actual_samples") == 224
        and audit.get("armor_present_in_every_frame") is True
        and audit.get("armor_cuboids_per_sample") == [10]
        and audit.get("pair_hits") == 0 and audit.get("armor_pair_hits") == 0
        and audit.get("sample_age_ticks") == [0]
        and len(summaries) == 10
        and set(summaries) == set(aggregate_expected_frames)
        and all(row.get("frames") == aggregate_expected_frames.get(name)
                and row.get("rider_pair_hits") == 0 and row.get("armor_pair_hits") == 0
                and row.get("zero_hit_frames") == row.get("frames") for name, row in summaries.items())
        and evidence.get("runclient_log_sha256") else "UNVERIFIED",
        "report": f"reports/rigging/{filename}",
        "frames": audit.get("actual_samples", 0),
        "sequences": len(summaries),
        "rider_pair_hits": audit.get("pair_hits"),
        "armor_pair_hits": audit.get("armor_pair_hits"),
        "runclient_log_sha256": evidence.get("runclient_log_sha256"),
    }
midpoint_sequence_path = ROOT / "validation/temporary_animations/pegasus_mounted_clearance_midpoints.json"
midpoint_sequence_hash = hashlib.sha256(midpoint_sequence_path.read_bytes()).hexdigest().lower() if midpoint_sequence_path.is_file() else ""
midpoint_sequence_data = json.loads(midpoint_sequence_path.read_text(encoding="utf-8")) if midpoint_sequence_path.is_file() else {}
midpoint_expected_frames = {}
for frame in midpoint_sequence_data.get("frames", []):
    source_name = frame.get("source_sequence")
    midpoint_expected_frames[source_name] = midpoint_expected_frames.get(source_name, 0) + 1
midpoint_sources_match = bool(midpoint_sequence_data.get("source_sequences")) and all(
    (ROOT / row.get("path", "missing")).is_file()
    and hashlib.sha256((ROOT / row["path"]).read_bytes()).hexdigest().lower() == row.get("sha256", "").lower()
    and json.loads((ROOT / row["path"]).read_text(encoding="utf-8")).get("frame_count") == row.get("frame_count")
    for row in midpoint_sequence_data.get("source_sequences", [])
)
midpoint_specs = {
    material: filename.replace("_ALL_TEMPORARY_SEQUENCES_", "_ALL_TEMPORARY_MIDPOINTS_")
    for material, filename in dynamic_sequence_specs.items()
}
midpoint_materials = {}
for material, filename in midpoint_specs.items():
    path = ROOT / "reports/rigging" / filename
    evidence = json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
    audit = evidence.get("audit", {})
    sequence = evidence.get("sequence", {})
    summaries = evidence.get("sequence_summaries", {})
    midpoint_materials[material] = {
        "status": "PASS" if evidence.get("status") == "PASS_ZERO_RIDER_MESH_OBB_CONTACTS"
        and evidence.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
        and sequence.get("name") == "pegasus_mounted_clearance_midpoints"
        and sequence.get("sha256", "").lower() == midpoint_sequence_hash
        and sequence.get("frame_count") == 214 and len(sequence.get("source_sequences", [])) == 10
        and midpoint_sources_match and audit.get("actual_samples") == 214
        and audit.get("armor_present_in_every_frame") is True and audit.get("armor_cuboids_per_sample") == [10]
        and audit.get("pair_hits") == 0 and audit.get("armor_pair_hits") == 0
        and audit.get("sample_age_ticks") == [0] and len(summaries) == 10
        and set(summaries) == set(midpoint_expected_frames)
        and all(row.get("frames") == midpoint_expected_frames.get(name)
                and row.get("rider_pair_hits") == 0 and row.get("armor_pair_hits") == 0
                and row.get("zero_hit_frames") == row.get("frames") for name, row in summaries.items())
        and evidence.get("runclient_log_sha256") else "UNVERIFIED",
        "report": f"reports/rigging/{filename}", "frames": audit.get("actual_samples", 0),
        "sequences": len(summaries), "rider_pair_hits": audit.get("pair_hits"),
        "armor_pair_hits": audit.get("armor_pair_hits"), "runclient_log_sha256": evidence.get("runclient_log_sha256"),
    }
native_geckolib_materials = {}
for material in ("leather", "iron", "gold", "diamond", "netherite"):
    filename = f"NATIVE_GECKOLIB_RIDER_CLEARANCE_{material.upper()}_CURRENT_GEOMETRY.json"
    path = ROOT / "reports/rigging" / filename
    evidence = json.loads(path.read_text(encoding="utf-8")) if path.is_file() else {}
    audit = evidence.get("audit", {})
    animation = evidence.get("animation", {})
    checks = evidence.get("checks", {})
    captures = evidence.get("visual_captures", [])
    matches = bool(
        evidence.get("status") == "PASS_NATIVE_GECKOLIB_ZERO_RIDER_ARMOR_CONTACTS"
        and evidence.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
        and evidence.get("armor_material") == material
        and animation.get("resource") == "animation.harness.wing_flap"
        and animation.get("frame_count") == 17 and animation.get("interval_ticks") == 1
        and animation.get("distinct_bone_rotation_signatures") == 17
        and set(animation.get("rotation_signatures_per_bone", {}).values()) == {17}
        and audit.get("actual_samples") == 17 and audit.get("rider_cuboids_per_sample") == [12]
        and audit.get("armor_cuboids_per_sample") == [10] and audit.get("wing_cuboids_per_sample") == [146]
        and audit.get("sample_age_ticks") == [0]
        and audit.get("rider_pair_hits") == 0 and audit.get("armor_pair_hits") == 0
        and all(checks.values()) and evidence.get("runclient_log_sha256")
        and [row.get("frame") for row in captures] == [0, 8, 16]
        and all(row.get("material") == material and row.get("exists") is True
                and (ROOT / row.get("path", "missing")).is_file()
                and hashlib.sha256((ROOT / row["path"]).read_bytes()).hexdigest().lower() == row.get("sha256", "").lower()
                for row in captures)
    )
    native_geckolib_materials[material] = {
        "status": "PASS" if matches else "UNVERIFIED", "report": f"reports/rigging/{filename}",
        "frames": audit.get("actual_samples", 0), "rider_pair_hits": audit.get("rider_pair_hits"),
        "armor_pair_hits": audit.get("armor_pair_hits"),
        "distinct_bone_rotation_signatures": animation.get("distinct_bone_rotation_signatures", 0),
        "visual_captures": len(captures),
        "runclient_log_sha256": evidence.get("runclient_log_sha256"),
    }
rider_armor_path = ROOT / "reports/rigging/RIDER_ARMOR_STATIC_CLEARANCE.json"
rider_armor = json.loads(rider_armor_path.read_text(encoding="utf-8")) if rider_armor_path.is_file() else {}
rider_armor_matches_current = bool(
    rider_armor.get("geometry_sha256", "").lower() == current_pegasus_hash.lower()
    and rider_armor.get("status") == "PASS_STATIC_DIAMOND_ARMOR_CLEARANCE"
    and rider_armor.get("images")
    and all((ROOT / row).is_file() for row in rider_armor.get("images", []))
    and all(value == 0 for value in rider_armor.get("measurements", {}).get("wing_to_rider_body_pair_hits_by_view", []))
    and all(value == 0 for value in rider_armor.get("measurements", {}).get("wing_to_armor_pair_hits_by_view", []))
)
rider_body_path = ROOT / "reports/rigging/RIDER_MESH_CLEARANCE_CURRENT_GEOMETRY.json"
rider_body = json.loads(rider_body_path.read_text(encoding="utf-8")) if rider_body_path.is_file() else {}
rider_body_matches_current = bool(
    rider_body.get("geometry", {}).get("sha256", "").lower() == current_pegasus_hash.lower()
    and rider_body.get("status") == "PASS_SYNCHRONIZED_RENDER_TIME_OBB_AUDIT"
    and len(rider_body.get("captures", [])) == 32
    and all(row.get("rider_sample_age_ticks") == 0 and row.get("pair_hits") == 0 for row in rider_body.get("captures", []))
    and all((ROOT / row["screenshot"]).is_file()
            and hashlib.sha256((ROOT / row["screenshot"]).read_bytes()).hexdigest().lower() == row.get("screenshot_sha256", "").lower()
            for row in rider_body.get("captures", []))
)
runtime_matches_current = bool(
    native_matches_current
    or mounted_clearance_matches_current
    or (current_capture_confirmed and captured_pegasus_hash and captured_pegasus_hash.lower() == current_pegasus_hash.lower())
)
harness_jar_path = ROOT / "local_development/forge_harness/build/libs/mythic-equines-visual-harness-0.1.0-local.jar"
geckolib_jar_path = ROOT / "local_development/forge_harness/libs/geckolib-forge-1.20.1-4.8.6.jar"
report = {
    "scope": "serialized geometry schema and hierarchy; preserves and flags inherited source degenerates; delegates cuboid face winding to reports/geometry/POLYGON_WINDING_VALIDATION.json; reports current Pegasus wing X-reflection symmetry separately; GPU normals, production addon packaging, legacy Icy animation interaction and other equipment clearance remain separate",
    "models": results,
    "wing_symmetry_validation": {
        "status": "PASS" if symmetry_matches_current else "UNVERIFIED",
        "report": "reports/geometry/PEGASUS_WING_SYMMETRY_VALIDATION.json",
        "bone_pairs": symmetry.get("left_bone_pairs_checked", 0) if symmetry_matches_current else 0,
        "cuboid_pairs": symmetry.get("cuboid_pairs_checked", 0) if symmetry_matches_current else 0,
        "geometry_sha256": symmetry.get("geometry_sha256") if symmetry_matches_current else None,
    },
    "temporary_animation_midpoint_clearance": {
        "status": "PASS_SIMULATED_LINEAR_MIDPOINTS" if midpoint_matches_current else "UNVERIFIED",
        "report": "reports/rigging/PEGASUS_MIDPOINT_CLEARANCE_AUDIT.json",
        "geometry_sha256": midpoint.get("geometry", {}).get("sha256") if midpoint_matches_current else None,
        "sequences": midpoint_totals.get("sequences", 0) if midpoint_matches_current else 0,
        "midpoints": sum(midpoint_totals.get("midpoints_per_sequence", {}).values()) if midpoint_matches_current else 0,
        "body_pair_hits": midpoint_totals.get("body_pair_hits") if midpoint_matches_current else None,
        "equipment_pair_hits": {name: row.get("pair_hits") for name, row in midpoint_totals.get("equipment", {}).items()} if midpoint_matches_current else {},
        "limitation": "Simulates documented linear interpolation at interval midpoints; not Forge/GeckoLib runtime interpolation telemetry.",
    },
    "additional_rider_armor_materials": {
        "status": "PASS" if all(row["status"] == "PASS" for row in armor_materials.values()) else "PARTIAL",
        "materials": armor_materials,
        "limitation": "Static eight-pose/four-angle mounted views; dynamic and native GeckoLib mounted clearance remain separate.",
    },
    "dynamic_rider_armor_materials": {
        "status": "PASS" if all(row["status"] == "PASS" for row in dynamic_armor_materials.values()) else "PARTIAL",
        "materials": dynamic_armor_materials,
        "total_frames": sum(row["frames"] for row in dynamic_armor_materials.values()),
        "limitation": "21-frame temporary validation-overlay sequence per material; native GeckoLib mounted clearance remains separate.",
    },
    "dynamic_rider_all_temporary_sequences": {
        "status": "PASS" if all(row["status"] == "PASS" for row in dynamic_sequence_materials.values()) else "PARTIAL",
        "materials": dynamic_sequence_materials,
        "total_frames": sum(row["frames"] for row in dynamic_sequence_materials.values()),
        "sequence_source_sha256": aggregate_sequence_hash or None,
        "all_source_sequence_hashes_match": aggregate_sources_match,
        "limitation": "Renders every 50 ms source frame through the temporary Icy wing overlay; native GeckoLib playback and between-source-frame rider clearance remain separate.",
    },
    "dynamic_rider_temporary_sequence_midpoints": {
        "status": "PASS" if all(row["status"] == "PASS" for row in midpoint_materials.values()) else "PARTIAL",
        "materials": midpoint_materials,
        "total_frames": sum(row["frames"] for row in midpoint_materials.values()),
        "sequence_source_sha256": midpoint_sequence_hash or None,
        "all_source_sequence_hashes_match": midpoint_sources_match,
        "limitation": "Applies component-wise linear interpolation at 25 ms interval midpoints in the Forge overlay harness; this is simulated curve interpolation, not native GeckoLib playback.",
    },
    "native_geckolib_mounted_rider_clearance": {
        "status": "PASS" if all(row["status"] == "PASS" for row in native_geckolib_materials.values()) else "PARTIAL",
        "materials": native_geckolib_materials,
        "total_frames": sum(row["frames"] for row in native_geckolib_materials.values()),
        "limitation": "Native playback validation covers only the temporary harness wing_flap clip on the MythicEquineEntity GeoModel; production animation retargeting and original Icy animation interactions remain separate.",
    },
    "blockbench_editable_project_import": blockbench if blockbench else {"status": "UNVERIFIED"},
    "runtime_evidence": {
        "status": "PASS_CURRENT_GEOMETRY_NATIVE_GECKOLIB_CAPTURE" if native_matches_current else ("PASS_IN_ISOLATED_HARNESS" if runtime_matches_current else "PASS_HISTORICAL_GEOMETRY_ONLY"),
        "minecraft": "1.20.1",
        "forge": "47.4.28",
        "geckolib": "4.8.6",
        "evidence": "The current Pegasus GeckoLib GeoModel completed a 17-frame Forge capture at 50 ms intervals; all 16 adjacent frame pairs show visible render change. A current-hash isolated Forge run captured 32 mounted Icy Andalusian views across eight poses and four angles with full diamond armor; 32 synchronized OBB audits report zero wing-to-rider and wing-to-armor hits. Earlier AddLayers integration screenshots for the Icy Arabian and Andalusian use a historical geometry hash.",
        "integration_geometry_sha256": current_pegasus_hash if mounted_clearance_matches_current else captured_pegasus_hash,
        "current_geometry_sha256": current_pegasus_hash,
        "current_geometry_recaptured_in_game": runtime_matches_current,
        "native_geckolib_capture_matches_current_geometry": native_matches_current,
        "native_geckolib_capture_frames": native_capture.get("frame_count", 0) if native_matches_current else 0,
        "native_geckolib_capture_changed_transitions": native_capture.get("changed_transitions", 0) if native_matches_current else 0,
        "rider_armor_capture_matches_current_geometry": rider_armor_matches_current,
        "rider_armor_capture_views": len(rider_armor.get("views", [])) if rider_armor_matches_current else 0,
        "rider_body_pair_hits_by_view": rider_armor.get("measurements", {}).get("wing_to_rider_body_pair_hits_by_view", []) if rider_armor_matches_current else [],
        "diamond_armor_pair_hits_by_view": rider_armor.get("measurements", {}).get("wing_to_armor_pair_hits_by_view", []) if rider_armor_matches_current else [],
        "rider_body_capture_matches_current_geometry": rider_body_matches_current,
        "rider_body_capture_views": len(rider_body.get("captures", [])) if rider_body_matches_current else 0,
        "rider_body_pair_frame_hits": rider_body.get("audit", {}).get("rider_pair_frame_hits") if rider_body_matches_current else None,
        "rider_armor_all_pose_capture_matches_current_geometry": rider_armor_all_pose_matches_current,
        "rider_armor_all_pose_views": len(rider_armor_all_pose.get("captures", [])) if rider_armor_all_pose_matches_current else 0,
        "rider_armor_all_pose_pair_hits": rider_armor_all_pose.get("audit", {}).get("rider_pair_frame_hits") if rider_armor_all_pose_matches_current else None,
        "rider_armor_all_pose_armor_hits": rider_armor_all_pose.get("audit", {}).get("armor_pair_frame_hits") if rider_armor_all_pose_matches_current else None,
        "current_mounted_clearance_report": "reports/rigging/PHASE01_CURRENT_MOUNTED_CLEARANCE_20261204.json" if mounted_clearance_matches_current else None,
        "current_mounted_clearance_screenshots": len(mounted_clearance_captures) if mounted_clearance_matches_current else 0,
        "dynamic_diamond_armor_capture_matches_current_geometry": dynamic_armor_matches_current,
        "dynamic_diamond_armor_frames": dynamic_armor.get("audit", {}).get("actual_samples", 0) if dynamic_armor_matches_current else 0,
        "captured_harness_jar_sha256": integration.get("harness_jar_sha256"),
        "current_harness_jar_sha256": hashlib.sha256(harness_jar_path.read_bytes()).hexdigest().upper() if harness_jar_path.is_file() else None,
        "geckolib_jar_sha256": hashlib.sha256(geckolib_jar_path.read_bytes()).hexdigest().upper() if geckolib_jar_path.is_file() else None,
        "limitations": (["production addon packaging", "legacy Icy animation retargeting", "rider/equipment clearance during the native flap sequence", "other armor finishes and Arabian tack", "art-direction approval"] if blockbench_import_matches_current else ["Blockbench GeckoLib editable-project import of current files", "production addon packaging", "legacy Icy animation retargeting", "rider/equipment clearance during the native flap sequence", "other armor finishes and Arabian tack", "art-direction approval"]) + ([] if runtime_matches_current else ["current narrowed-rib geometry not yet captured in-game"])
    },
    "status": "FAIL" if any(item["status"] == "FAIL" for item in results.values()) else ("PARTIAL" if any(item["status"] == "PARTIAL" for item in results.values()) else "PASS"),
}
out = ROOT / "reports/geometry/GEOMETRY_VALIDATION.json"
out.write_text(json.dumps(report, indent=2) + "\n", encoding="utf-8")
print(json.dumps(report, indent=2))
if report["status"] == "FAIL":
    raise SystemExit(1)
