#!/usr/bin/env python3
"""Build category-colored Blender diagnostic scenes from the current Geo models."""
from __future__ import annotations

import json
from pathlib import Path

import build_models as bm

ROOT = Path(__file__).resolve().parents[1]
PALETTE = {
    # Highly separated values keep Workbench's studio shading from collapsing
    # neighboring diagnostic classes into nearly identical gray tones.
    "body": [0.48, 0.51, 0.54],
    "horn": [0.98, 0.78, 0.10],
    "wing_structure": [0.08, 0.35, 0.92],
    "primary_feathers": [0.94, 0.94, 0.94],
    "secondary_feathers": [0.10, 0.78, 0.82],
    "coverts": [0.08, 0.20, 0.48],
    "equipment": [0.08, 0.78, 0.20],
    "collision": [0.95, 0.05, 0.04],
}
VIEWS = ["front", "side", "top", "isometric_front_left"]
MODELS = {
    "unicorn_small": {
        "poses": {"bind": {}},
        "highlight_bones": {"horn_root"},
    },
    "pegasus_medium": {
        "poses": json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8")),
        "highlight_prefixes": ("wing_",),
    },
}


def classify_cube(bone_name: str, is_original: bool) -> str:
    if is_original:
        return "body"
    if bone_name == "horn_root":
        return "horn"
    if "primary" in bone_name:
        return "primary_feathers"
    if "secondary" in bone_name:
        return "secondary_feathers"
    if "covert" in bone_name:
        return "coverts"
    if bone_name.startswith("wing_"):
        return "wing_structure"
    return "body"


def load_model(name: str):
    geo_path = ROOT / f"local_development/models/{name}/{name}.geo.json"
    inventory_path = ROOT / f"local_development/models/{name}/GEOMETRY_INVENTORY.json"
    geo = json.loads(geo_path.read_text(encoding="utf-8"))["minecraft:geometry"][0]
    inventory = {(row["bone"], row["id"]): row for row in json.loads(inventory_path.read_text(encoding="utf-8"))}
    bones: dict[str, bm.Bone] = {}
    for row in geo["bones"]:
        bones[row["name"]] = bm.Bone(row["name"], row.get("parent"), list(row.get("pivot", [0, 0, 0])),
                                      list(row.get("rotation", [0, 0, 0])))
    for bone in bones.values():
        if bone.parent:
            bones[bone.parent].children.append(bone.name)
    cubes = []
    per_bone = {}
    for row in geo["bones"]:
        bone_name = row["name"]
        for cube in row.get("cubes", []):
            index = per_bone.get(bone_name, 0)
            per_bone[bone_name] = index + 1
            element_id = f"{bone_name}_{index}"
            element = inventory.get((bone_name, element_id), {})
            source = element.get("source", "original_addition")
            item = bm.Cube(element_id, bone_name, list(cube["origin"]), list(cube["size"]),
                           list(cube.get("pivot", bones[bone_name].pivot)), list(cube.get("rotation", [0, 0, 0])),
                           float(cube.get("inflate", 0)), list(cube.get("uv", [0, 0])), source)
            cubes.append((item, classify_cube(bone_name, source == "original")))
    return geo_path, bones, cubes


def bone_lines(bones, pose, selector):
    selected = []
    for name, bone in bones.items():
        if name == "root":
            continue
        if selector.get("names") and name not in selector["names"]:
            continue
        if selector.get("prefixes") and not name.startswith(selector["prefixes"]):
            continue
        if name == "wing_l_tip_locator" or name == "wing_r_tip_locator":
            continue
        selected.append(bone)
    probes = [bm.Cube("pivot_" + bone.name, bone.name, list(bone.pivot), [0, 0, 0], list(bone.pivot))
              for bone in selected]
    transformed = bm.transform_cubes(bones, probes, pose)
    points = {cube.name.removeprefix("pivot_"): vertices[0] for cube, vertices in transformed}
    lines = []
    for bone in selected:
        if bone.parent and bone.parent in points:
            lines.append({"name": bone.name, "from": points[bone.parent], "to": points[bone.name]})
    return lines


def main():
    scenes = []
    sources = {}
    for model_name, config in MODELS.items():
        geo_path, bones, cubes = load_model(model_name)
        sources[model_name] = {
            "geometry_sha256": __import__("hashlib").sha256(geo_path.read_bytes()).hexdigest().upper(),
            "geometry_path": geo_path.relative_to(ROOT).as_posix(),
        }
        for pose_name, pose in config["poses"].items():
            transformed = bm.transform_cubes(bones, [cube for cube, _ in cubes], pose)
            rows = [{"vertices": [[round(float(v), 5) for v in p] for p in vertices],
                     "faces": bm.FACE_INDEXES, "material": classify_cube(cube.bone, cube.source == "original")}
                    for (cube, _), (_, vertices) in zip(cubes, transformed)]
            scenes.append({"model": model_name + "_grouped_debug", "pose": pose_name,
                           "views": VIEWS, "cubes": rows, "material_palette": PALETTE})
        # A second view adds orange articulated links and pivots to the same neutral pose.
        debug_pose_name = "bind" if model_name == "unicorn_small" else "fully_open"
        debug_pose = config["poses"].get(debug_pose_name, {})
        transformed = bm.transform_cubes(bones, [cube for cube, _ in cubes], debug_pose)
        rows = [{"vertices": [[round(float(v), 5) for v in p] for p in vertices],
                 "faces": bm.FACE_INDEXES, "material": classify_cube(cube.bone, cube.source == "original")}
                for (cube, _), (_, vertices) in zip(cubes, transformed)]
        selector = {"names": config["highlight_bones"]} if "highlight_bones" in config else {"prefixes": config["highlight_prefixes"]}
        scenes.append({"model": model_name + "_rig_debug", "pose": debug_pose_name,
                       "views": ["front", "left", "isometric_front_left"], "cubes": rows,
                       "bone_lines": bone_lines(bones, debug_pose, selector), "material_palette": PALETTE})
    output = ROOT / "validation/grouped_debug_render_spec.json"
    output.write_text(json.dumps({"save_blend_scenes": False, "scenes": scenes, "sources": sources}, separators=(",", ":")),
                      encoding="utf-8")
    print(json.dumps({"spec": output.relative_to(ROOT).as_posix(), "scene_count": len(scenes),
                      "render_count": sum(len(scene["views"]) for scene in scenes), "sources": sources}, indent=2))


if __name__ == "__main__":
    main()
