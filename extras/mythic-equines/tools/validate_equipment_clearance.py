#!/usr/bin/env python3
"""Audit Pegasus wing cuboids against the exact Icy Medium saddle and armor layers."""
from __future__ import annotations

import argparse
import hashlib
import json
import sys
from collections import defaultdict
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import build_models as bm
import finalize_reports as fr

ROOT = Path(__file__).resolve().parents[1]
JAVA = Path("src/main/java/icy/betterhorses/net/client/render")


def load_geo(path: Path):
    rows = json.loads(path.read_text(encoding="utf-8"))["minecraft:geometry"][0]["bones"]
    bones: dict[str, bm.Bone] = {}
    cubes: list[bm.Cube] = []
    for row in rows:
        bone = bm.Bone(row["name"], row.get("parent"), list(row.get("pivot", [0, 0, 0])),
                       list(row.get("rotation", [0, 0, 0])))
        bones[bone.name] = bone
    for row in rows:
        if row.get("parent"):
            bones[row["parent"]].children.append(row["name"])
        for i, entry in enumerate(row.get("cubes", [])):
            cube = bm.Cube(f'{row["name"]}_{i}', row["name"], list(entry["origin"]),
                           list(entry["size"]), list(entry.get("pivot", row.get("pivot", [0, 0, 0]))),
                           list(entry.get("rotation", [0, 0, 0])), float(entry.get("inflate", 0)),
                           list(entry.get("uv", [0, 0])),
                           "mythic" if row["name"].startswith("wing_") or row["name"] in {"horn_root"} else "original")
            bone.cubes.append(cube)
            cubes.append(cube)
    return bones, cubes


def bounds(verts):
    return ([min(p[i] for p in verts) for i in range(3)],
            [max(p[i] for p in verts) for i in range(3)])


def broad_overlap(a, b):
    alo, ahi = bounds(a)
    blo, bhi = bounds(b)
    return all(ahi[i] >= blo[i] - 1e-7 and bhi[i] >= alo[i] - 1e-7 for i in range(3))


def inflate_equipment(cubes):
    out = []
    for cube in cubes:
        c = bm.Cube(cube.name, cube.bone, list(cube.origin), list(cube.size), list(cube.pivot),
                    list(cube.rotation), 0.0, list(cube.uv), "equipment")
        # CubeDeformation is applied by ModelPart when rendered. Expand here so SAT
        # includes the actual saddle/armor shell instead of the undeformed source box.
        if cube.inflate:
            c.origin = [v - cube.inflate for v in c.origin]
            c.size = [v + 2.0 * cube.inflate for v in c.size]
        out.append(c)
    return out


def transform_equipment(bones, cubes, rotations):
    compatible = {name: rot for name, rot in rotations.items() if name in bones}
    return bm.transform_cubes(bones, cubes, compatible)


def collision_rows(wings, equipment):
    collisions = []
    for wc, wv in wings:
        if not wc.bone.startswith("wing_"):
            continue
        for ec, ev in equipment:
            if broad_overlap(wv, ev) and fr.sat_intersect(wv, ev):
                collisions.append({"wing_element": wc.name, "wing_bone": wc.bone,
                                   "equipment_element": ec.name, "equipment_bone": ec.bone,
                                   "classification": ("ALLOWED_ATTACHMENT_INTERSECTION"
                                                      if wc.bone in {"wing_l_shoulder", "wing_r_shoulder"}
                                                      and ec.bone == "body"
                                                      else "POTENTIAL_VISUAL_INTERSECTION")})
    return collisions


def render_first_contact(root, model_bones, model_cubes, gear_bones, gear_cubes,
                         rotations, wing_name, gear_name, output):
    full = bm.transform_cubes(model_bones, model_cubes, rotations)
    gear = transform_equipment(gear_bones, gear_cubes, rotations)
    pairs = collision_rows(full, gear)
    if not pairs:
        return None
    wing_names = {row["wing_element"] for row in pairs}
    gear_names = {row["equipment_element"] for row in pairs}
    shown = []
    for cube, verts in full:
        if cube.source == "original" and cube.bone == "body":
            shown.append((cube, verts))
        elif cube.name in wing_names:
            contact = bm.Cube(cube.name, cube.bone, list(cube.origin), list(cube.size), list(cube.pivot),
                              list(cube.rotation), cube.inflate, list(cube.uv), "collision")
            shown.append((contact, verts))
    for cube, verts in gear:
        if cube.name in gear_names:
            contact = bm.Cube(cube.name, cube.bone, list(cube.origin), list(cube.size), list(cube.pivot),
                              list(cube.rotation), cube.inflate, list(cube.uv), "collision")
            shown.append((contact, verts))
    output.parent.mkdir(parents=True, exist_ok=True)
    bm.render(output, "pegasus_equipment_collision", shown, "iso",
              color=(0.95, 0.12, 0.08), title=f"{wing_name} vs {gear_name}: SAT candidates")
    return {"file": output.relative_to(root).as_posix(), "pairs": pairs}


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--model", type=Path,
                        default=ROOT / "local_development/models/pegasus_medium/pegasus_medium.geo.json",
                        help="Pegasus GeckoLib geometry to audit")
    parser.add_argument("--output", type=Path,
                        default=ROOT / "reports/rigging/EQUIPMENT_CLEARANCE_REPORT.json",
                        help="JSON report path")
    parser.add_argument("--render-dir", type=Path,
                        default=ROOT / "renders/diagnostics/equipment_clearance",
                        help="Directory for contact highlight renders")
    args = parser.parse_args()
    source_root = args.icy_source.resolve() / JAVA
    model_path = args.model.resolve()
    model_bones, model_cubes = load_geo(model_path)
    wing_cubes = [c for c in model_cubes if c.bone.startswith("wing_")]
    gear_sources = {
        "medium_armor": source_root / "MediumArmorGeometry.java",
        "medium_saddle": source_root / "MediumSaddleGeometry.java",
    }
    gear_models = {}
    for name, path in gear_sources.items():
        gear_bones, raw = bm.parse_icy_geometry(path, require_body=False)
        cubes = inflate_equipment(raw)
        gear_models[name] = (path, gear_bones, cubes)

    static_poses = json.loads((ROOT / "validation/test_poses.json").read_text(encoding="utf-8"))
    sequences = []
    for path in sorted((ROOT / "validation/temporary_animations").glob("pegasus_*.json")):
        if path.name == "pegasus_banks.json":
            continue
        sequences.append((path.stem, json.loads(path.read_text(encoding="utf-8"))["frames"], path))

    summary = {name: {"samples": 0, "pair_frame_hits": 0, "unique_pairs": set(),
                      "pairs_by_sequence": defaultdict(set), "first_contact": None}
               for name in gear_models}
    static_summary = {}
    for pose_name, rotations in static_poses.items():
        for gear_name, (_, gear_bones, gear_cubes) in gear_models.items():
            full = bm.transform_cubes(model_bones, model_cubes, rotations)
            gear = transform_equipment(gear_bones, gear_cubes, rotations)
            pairs = collision_rows(full, gear)
            static_summary.setdefault(pose_name, {})[gear_name] = {"candidate_count": len(pairs), "pairs": pairs}

    for seq_name, frames, seq_path in sequences:
        for frame_index, frame in enumerate(frames):
            rotations = frame.get("bone_rotations", {})
            full = bm.transform_cubes(model_bones, model_cubes, rotations)
            for gear_name, (_, gear_bones, gear_cubes) in gear_models.items():
                transformed_gear = transform_equipment(gear_bones, gear_cubes, rotations)
                pairs = collision_rows(full, transformed_gear)
                row = summary[gear_name]
                row["samples"] += 1
                row["pair_frame_hits"] += len(pairs)
                for pair in pairs:
                    pair_id = (pair["wing_element"], pair["equipment_element"])
                    row["unique_pairs"].add(pair_id)
                    row["pairs_by_sequence"][seq_name].add(pair_id)
                if pairs and row["first_contact"] is None:
                    row["first_contact"] = {"sequence": seq_name, "frame_index": frame_index,
                                             "time_seconds": frame.get("time_seconds", 0.0),
                                             "rotations": rotations, "pairs": pairs,
                                             "sequence_file": str(seq_path.relative_to(ROOT))}

    render_evidence = []
    for gear_name, data in summary.items():
        first = data["first_contact"]
        if not first:
            continue
        path, gear_bones, gear_cubes = gear_models[gear_name]
        render_row = render_first_contact(ROOT, model_bones, model_cubes, gear_bones, gear_cubes,
                                          first["rotations"], first["sequence"], gear_name,
                                          args.render_dir.resolve() /
                                          f'{gear_name}_{first["sequence"]}_{first["frame_index"]:04d}.png')
        if render_row:
            render_evidence.append({"equipment": gear_name, "source": str(path.relative_to(args.icy_source.resolve())),
                                    "time_seconds": first["time_seconds"], **render_row})

    result = {
        "status": "REVIEW_REQUIRED" if any(v["unique_pairs"] for v in summary.values()) else "PASS_NO_WING_EQUIPMENT_CONTACTS",
        "model": "pegasus_medium",
        "geometry_path": str(model_path),
        "geometry_sha256": hashlib.sha256(model_path.read_bytes()).hexdigest(),
        "method": "AABB broad-phase + OBB SAT against Icy's actual Java ModelPart adult Andalusian armor and saddle cuboids; CubeDeformation included for equipment; wing-body coordinates share MediumHorseGeometry's 24-pixel model basis",
        "scope_limitations": ["Only medium Andalusian equipment layers were audited; Arabian/Small layers, passenger geometry, and equipment inventory combinations require separate checks.",
                             "SAT tests cuboid volumes; small intended wing-root attachments are reported for review rather than auto-exempted.",
                             "Rendered layer offsets/draw order are not included; the source model-part cuboids are used in their authored coordinates."],
        "equipment_sources": {name: {"relative_source": str(path.relative_to(args.icy_source.resolve())),
                                     "sha256": hashlib.sha256(path.read_bytes()).hexdigest(),
                                     "cube_count": len(cubes),
                                     "bones": len(bones)}
                              for name, (path, bones, cubes) in gear_models.items()},
        "static_poses": static_summary,
        "dynamic_sequences": {name: {"sampled_frames": data["samples"], "sample_interval_seconds": 0.05,
                                      "pair_frame_hits": data["pair_frame_hits"],
                                      "unique_pair_count": len(data["unique_pairs"]),
                                      "unique_pairs": [list(pair) for pair in sorted(data["unique_pairs"])],
                                      "sequences_with_contacts": {seq: len(pairs) for seq, pairs in data["pairs_by_sequence"].items()},
                                      "first_contact": ({k: v for k, v in data["first_contact"].items() if k != "rotations"}
                                                        if data["first_contact"] else None)}
                            for name, data in summary.items()},
        "highlight_renders": render_evidence,
        "overall_dynamic_sample_count": sum(v["samples"] for v in summary.values()) // max(1, len(summary)),
    }
    output = args.output.resolve()
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"status": result["status"], "samples": result["overall_dynamic_sample_count"],
                      "equipment": {name: {"cubes": info["cube_count"],
                                            "unique_pairs": result["dynamic_sequences"][name]["unique_pair_count"],
                                            "hits": result["dynamic_sequences"][name]["pair_frame_hits"]}
                                    for name, info in result["equipment_sources"].items()},
                      "highlight_renders": len(render_evidence), "report": str(output)}))


if __name__ == "__main__":
    main()
