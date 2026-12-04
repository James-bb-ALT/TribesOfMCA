#!/usr/bin/env python3
"""Check all named editable/export variants against their species model source."""
from __future__ import annotations

import hashlib
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
COMPOSED = ROOT / "local_development/composed_models"
SOURCE_MODELS = ROOT / "local_development/models"
REPORT = ROOT / "reports/geometry/VARIANT_IMPORT_VALIDATION.json"
EXPECTED = {
    "Ivory": ("unicorn_white", "unicorn_small"),
    "Obsidian": ("unicorn_black", "unicorn_small"),
    "Celestial": ("pegasus_white", "pegasus_medium"),
    "Eclipse": ("pegasus_black", "pegasus_medium"),
}


def sha256(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest().upper()


def outliner_membership(nodes: list, parent: str | None = None):
    groups, elements = {}, {}
    for node in nodes:
        if isinstance(node, dict):
            uuid = node["uuid"]
            groups[uuid] = parent
            child_groups, child_elements = outliner_membership(node.get("children", []), uuid)
            groups.update(child_groups)
            elements.update(child_elements)
        else:
            elements[node] = parent
    return groups, elements


def main() -> None:
    mapping = json.loads((COMPOSED / "VARIANT_GEOMETRY_MAP.json").read_text(encoding="utf-8"))
    rows = []
    errors = []
    for display_name, (variant, source) in EXPECTED.items():
        bb_path = COMPOSED / f"{variant}.bbmodel"
        geo_path = COMPOSED / f"{variant}.geo.json"
        source_geo = SOURCE_MODELS / source / f"{source}.geo.json"
        bb = json.loads(bb_path.read_text(encoding="utf-8"))
        geo = json.loads(geo_path.read_text(encoding="utf-8"))
        source_model = json.loads(source_geo.read_text(encoding="utf-8"))
        bones = geo["minecraft:geometry"][0]["bones"]
        source_bones = source_model["minecraft:geometry"][0]["bones"]
        geo_description = geo["minecraft:geometry"][0]["description"]
        source_description = source_model["minecraft:geometry"][0]["description"]
        bb_bones = [group["name"] for group in bb.get("groups", [])]
        groups_by_uuid = {group["uuid"]: group for group in bb.get("groups", [])}
        bb_cubes = [element for element in bb.get("elements", []) if element.get("type") == "cube"]
        export_bones = {bone["name"] for bone in bones}
        geo_bone_by_name = {bone["name"]: bone for bone in bones}
        outliner_groups, outliner_elements = outliner_membership(bb.get("outliner", []))
        outliner_hierarchy_matches = True
        outliner_cube_ownership_matches = True
        for group in bb.get("groups", []):
            geo_parent = geo_bone_by_name[group["name"]].get("parent")
            outliner_parent_uuid = outliner_groups.get(group["uuid"])
            expected_parent_uuid = next((g["uuid"] for g in bb.get("groups", []) if g["name"] == geo_parent), None)
            outliner_hierarchy_matches &= outliner_parent_uuid == expected_parent_uuid
            owned = sum(1 for element in bb_cubes if outliner_elements.get(element["uuid"]) == group["uuid"])
            outliner_cube_ownership_matches &= owned == len(geo_bone_by_name[group["name"]].get("cubes", []))
        outliner_references_match = (set(outliner_groups) == set(groups_by_uuid)
                                     and set(outliner_elements) == {element["uuid"] for element in bb.get("elements", [])})
        counts = {"bones": len(bones), "cubes": sum(len(bone.get("cubes", [])) for bone in bones)}
        checks = {
            "variant_map_matches": mapping.get(display_name) == variant,
            "bbmodel_is_geckolib": bb.get("meta", {}).get("model_format") == "geckolib_model",
            "bbmodel_bone_order_matches_geo": bb_bones == [bone["name"] for bone in bones],
            "bbmodel_cube_count_matches_geo": len(bb_cubes) == counts["cubes"],
            "outliner_references_match": outliner_references_match,
            "outliner_hierarchy_matches_geo": outliner_hierarchy_matches,
            "outliner_cube_ownership_matches_geo": outliner_cube_ownership_matches,
            "variant_bones_match_species_export": bones == source_bones,
            "variant_dimensions_match_species_export": {k: v for k, v in geo_description.items() if k != "identifier"}
                == {k: v for k, v in source_description.items() if k != "identifier"},
            "variant_identifier_is_specific": geo_description.get("identifier") == f"geometry.mythic_equines.{variant}",
            "bone_order_matches_species_source": [b["name"] for b in bones] == [b["name"] for b in source_bones],
        }
        failed = [name for name, passed in checks.items() if not passed]
        if failed:
            errors.append({"variant": display_name, "failed_checks": failed})
        rows.append({"variant": display_name, "model_file": bb_path.relative_to(ROOT).as_posix(),
                     "geometry_file": geo_path.relative_to(ROOT).as_posix(), "source_species_model": source,
                     "geometry_sha256": sha256(geo_path), "species_source_geometry_sha256": sha256(source_geo),
                     "bone_count": counts["bones"], "cube_count": counts["cubes"], "checks": checks,
                     "blockbench_open_verified": False})
    result = {"status": "PASS" if not errors else "FAIL", "variant_count": len(rows),
              "note": "JSON/structure and geometry equivalence only; this does not claim each file was opened in Blockbench.",
              "variants": rows, "errors": errors}
    REPORT.parent.mkdir(parents=True, exist_ok=True)
    REPORT.write_text(json.dumps(result, indent=2), encoding="utf-8")
    print(json.dumps({"status": result["status"], "variants": len(rows), "errors": errors,
                      "report": REPORT.relative_to(ROOT).as_posix()}, indent=2))
    if errors:
        raise SystemExit(1)


if __name__ == "__main__":
    main()
