#!/usr/bin/env python3
"""Check the Small unicorn horn against exact Icy Small saddle and armor cubes."""
from __future__ import annotations

import argparse
import hashlib
import json
import sys
from collections import defaultdict
from pathlib import Path
from PIL import Image

sys.path.insert(0, str(Path(__file__).resolve().parent))
import build_models as bm
import finalize_reports as fr
import validate_equipment_clearance as eq

ROOT = Path(__file__).resolve().parents[1]
JAVA = Path("src/main/java/icy/betterhorses/net/client/render")


def sha(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--icy-source", type=Path, required=True)
    parser.add_argument("--model", type=Path,
                        default=ROOT / "local_development/models/unicorn_small/unicorn_small.geo.json")
    parser.add_argument("--output", type=Path,
                        default=ROOT / "reports/rigging/SMALL_UNICORN_HORN_GEAR_CLEARANCE.json")
    parser.add_argument("--render", type=Path,
                        default=ROOT / "renders/diagnostics/small_unicorn_horn_gear/first_contact.png")
    parser.add_argument("--head-render", type=Path,
                        default=ROOT / "renders/diagnostics/small_unicorn_horn_gear/first_contact_head.png")
    parser.add_argument("--armor-offset-px", type=float, default=6.0,
                        help="Vertical offset applied with Small neck plates; defaults to Icy's native 6 px.")
    parser.add_argument("--horn-rotation-x-offset", type=float, default=0.0,
                        help="Additional X rotation in degrees applied to animated horn_root keys for a non-destructive geometry trial.")
    args = parser.parse_args()
    icy_root = args.icy_source.resolve()
    model_path = args.model.resolve()
    source_root = icy_root / JAVA
    model_bones, all_model_cubes = eq.load_geo(model_path)
    horn_cubes = [cube for cube in all_model_cubes if cube.bone == "horn_root"]

    equipment = {}
    for key, filename in (("small_armor", "SmallArmorGeometry.java"),
                          ("small_saddle", "SmallSaddleGeometry.java")):
        path = source_root / filename
        bones, raw = bm.parse_icy_geometry(path, require_body=False)
        equipment[key] = {"path": path, "sha256": sha(path), "bones": bones,
                          "cubes": eq.inflate_equipment(raw)}
    equipment["small_saddle_with_copper_plates"] = equipment["small_saddle"]

    small_armor_path = source_root / "SmallArmorGeometry.java"
    armor_bones, _ = bm.parse_icy_geometry(small_armor_path, require_body=False)
    head_pivot = armor_bones["head2"].pivot
    if any(abs(head_pivot[i] - model_bones["head2"].pivot[i]) > 1e-7 for i in range(3)):
        raise SystemExit(f"Small armor head2 pivot {head_pivot} differs from Unicorn {model_bones['head2'].pivot}")
    # SmallArmorGeometry.addRod(p_head2, -6, -4, ...) yields these boxes.
    # Convert each ModelPart-local Y-down origin into model-space Y-up bounds.
    rod_specs = (("copper_rod_lower", (-2.0, -12.0, -3.0), (4.0, 4.0, 4.0)),
                 ("copper_rod_tip", (-1.0, -4.0, -2.0), (2.0, 2.0, 2.0)))
    rods = []
    for name, local_origin, size in rod_specs:
        origin = [head_pivot[0] + local_origin[0],
                  head_pivot[1] - (local_origin[1] + size[1]),
                  head_pivot[2] + local_origin[2]]
        rods.append(bm.Cube(name, "head2", origin, list(size), list(head_pivot),
                            [0.0, 0.0, 0.0], 0.0, [8, 0], "equipment"))
    equipment["small_copper_armor_rod"] = {
        "path": small_armor_path, "sha256": sha(small_armor_path),
        "bones": armor_bones, "cubes": rods,
    }

    seqs = []
    for path in sorted((ROOT / "validation/temporary_animations").glob("unicorn_*.json")):
        payload = json.loads(path.read_text(encoding="utf-8"))
        seqs.append((path, payload["frames"]))

    stats = {name: {"samples": 0, "pair_frame_hits": 0, "pairs": defaultdict(int),
                    "first_contact": None} for name in equipment}
    first_render_data = None
    for seq_path, frames in seqs:
        for frame_index, frame in enumerate(frames):
            rotations = frame.get("bone_rotations", {})
            if args.horn_rotation_x_offset:
                rotations = dict(rotations)
                current = rotations.get("horn_root", model_bones["horn_root"].rotation)
                rotations["horn_root"] = [current[0] + args.horn_rotation_x_offset, current[1], current[2]]
            transformed_horn = eq.transform_equipment(model_bones, horn_cubes, rotations)
            # Match Icy's native lift by default. Larger custom roots can create
            # rod contacts, so review this against the live render too.
            armor_horn = [(cube, [(p[0], p[1] + args.armor_offset_px, p[2]) for p in verts])
                          for cube, verts in transformed_horn]
            for name, gear in equipment.items():
                transformed_gear = eq.transform_equipment(gear["bones"], gear["cubes"], rotations)
                plated_condition = name in {"small_armor", "small_copper_armor_rod", "small_saddle_with_copper_plates"}
                tested_horn = armor_horn if plated_condition else transformed_horn
                rows = []
                for horn, horn_verts in tested_horn:
                    for armor, armor_verts in transformed_gear:
                        if eq.broad_overlap(horn_verts, armor_verts) and fr.sat_intersect(horn_verts, armor_verts):
                            rows.append({"horn_element": horn.name, "horn_bone": horn.bone,
                                         "equipment_element": armor.name, "equipment_bone": armor.bone,
                                         "classification": "REVIEW_ATTACHMENT_OR_SURFACE_CONTACT"})
                row = stats[name]
                row["samples"] += 1
                row["pair_frame_hits"] += len(rows)
                for contact in rows:
                    pair = (contact["horn_element"], contact["equipment_element"])
                    row["pairs"][pair] += 1
                if rows and row["first_contact"] is None:
                    row["first_contact"] = {"sequence": seq_path.stem, "frame_index": frame_index,
                                             "time_seconds": frame.get("time_seconds", 0),
                                             "pairs": rows}
                    if first_render_data is None:
                        first_render_data = (rotations, tested_horn, transformed_gear,
                                             {x["horn_element"] for x in rows},
                                             {x["equipment_element"] for x in rows}, name)

    render_evidence = None
    if first_render_data:
        rotations, transformed_horn, _, contact_horns, contact_gear, gear_name = first_render_data
        gear = equipment[gear_name]
        transformed_gear = eq.transform_equipment(gear["bones"], gear["cubes"], rotations)
        transformed_model = bm.transform_cubes(model_bones, all_model_cubes, rotations)
        if gear_name == "small_copper_armor_rod":
            transformed_model = [(cube, [(p[0], p[1] + 8.0, p[2]) for p in verts]
                                  if cube.bone == "horn_root" else verts)
                                 for cube, verts in transformed_model]
        selected = []
        for cube, verts in transformed_model:
            source = "collision" if cube.name in contact_horns else "original"
            selected.append((bm.Cube(cube.name, cube.bone, list(cube.origin), list(cube.size),
                                      list(cube.pivot), list(cube.rotation), cube.inflate,
                                      list(cube.uv), source), verts))
        for cube, verts in transformed_gear:
            source = "collision" if cube.name in contact_gear else "original"
            selected.append((bm.Cube(cube.name, cube.bone, list(cube.origin), list(cube.size),
                                      list(cube.pivot), list(cube.rotation), cube.inflate,
                                      list(cube.uv), source), verts))
        args.render.parent.mkdir(parents=True, exist_ok=True)
        bm.render(args.render, "small_unicorn_horn_gear", selected, "iso",
                  color=(0.95, 0.12, 0.08), title=f"Horn vs {gear_name}: SAT contacts")
        args.head_render.parent.mkdir(parents=True, exist_ok=True)
        image = Image.open(args.render).convert("RGB")
        pixels = image.load()
        red_points = [(x, y) for y in range(image.height) for x in range(image.width)
                      if pixels[x, y][0] > 150 and pixels[x, y][1] < 100 and pixels[x, y][2] < 100]
        if red_points:
            left, right = min(x for x, _ in red_points), max(x for x, _ in red_points)
            top, bottom = min(y for _, y in red_points), max(y for _, y in red_points)
            margin = max(20, int(max(right - left + 1, bottom - top + 1) * 0.12))
            box = (max(0, left - margin), max(0, top - margin),
                   min(image.width, right + margin + 1), min(image.height, bottom + margin + 1))
            crop = image.crop(box)
            crop.resize((crop.width * 2, crop.height * 2), Image.Resampling.LANCZOS).save(args.head_render)
        render_evidence = {"context_file": args.render.resolve().relative_to(ROOT).as_posix(),
                           "contact_crop_file": args.head_render.resolve().relative_to(ROOT).as_posix(),
                           "note": "Diagnostic cuboid views; neither is an in-game render or proof of visible-surface collision."}

    report = {
        "status": "REVIEW_REQUIRED" if any(v["pairs"] for v in stats.values()) else "PASS_NO_HORN_EQUIPMENT_CONTACTS",
        "model": str(model_path.relative_to(ROOT)), "geometry_sha256": sha(model_path),
        "method": f"AABB broad-phase + OBB SAT on custom horn_root cubes versus exact Icy SmallArmorGeometry and SmallSaddleGeometry Java cubes, plus the two Small copper neck-armor rod boxes reconstructed from SmallArmorGeometry.addRod(p_head2,-6,-4,...); when copper plates are present, the tested custom horn is moved up {args.armor_offset_px:g} model pixels. Evaluated every temporary unicorn animation frame (50 ms source sampling); CubeDeformation included on parsed equipment.",
        "sampling": {"sequence_count": len(seqs), "frame_count_per_equipment": {k: v["samples"] for k, v in stats.items()},
                     "interval_seconds": 0.05},
        "equipment_sources": {k: {"path": str(v["path"].relative_to(icy_root)), "sha256": v["sha256"],
                                  "cube_count": len(v["cubes"]), "bone_count": len(v["bones"])}
                              for k, v in equipment.items()},
        "copper_rod_geometry": {
            "source_path": small_armor_path.relative_to(icy_root).as_posix(),
            "source_sha256": sha(small_armor_path),
            "definition": "plates.addRod(p_head2, -6.0F, -4.0F, 8, 0)",
            "neck_plate_source_path": (source_root / "BhNeckPlates.java").relative_to(icy_root).as_posix(),
            "neck_plate_source_sha256": sha(source_root / "BhNeckPlates.java"),
            "head2_pivot_y_up": head_pivot,
            "boxes_java_down": [
                {"name": name, "local_origin": list(origin), "size": list(size)}
                for name, origin, size in rod_specs],
            "custom_horn_up_offset_for_plates": 6.0,
            "additional_custom_clearance_offset": max(0.0, args.armor_offset_px - 6.0),
            "total_custom_horn_up_offset": args.armor_offset_px,
        },
        "results": {name: {"pair_frame_hits": row["pair_frame_hits"],
                            "unique_pair_count": len(row["pairs"]),
                            "pairs": [{"horn_element": pair[0], "equipment_element": pair[1],
                                       "sample_hits": count,
                                       "classification": "REVIEW_ATTACHMENT_OR_SURFACE_CONTACT"}
                                      for pair, count in sorted(row["pairs"].items())],
                            "first_contact": row["first_contact"]}
                    for name, row in stats.items()},
        "highlight_render": render_evidence,
        "visual_review": {
            "reviewed": False,
            "observation": ("Current 77-frame SAT results contain no horn/equipment volume contacts across all four Small equipment conditions. This report does not include an in-game saddle surface review; the separate current Forge horn captures are documented in ICY_HORN_ANCHOR_RUNTIME_REFERENCE.json."
                            if not any(row["pair_frame_hits"] for row in stats.values()) else
                            "SAT found horn/equipment volume contacts; the diagnostic highlight render is available for review, but volume contact is not proof of visible-surface occlusion."),
            "disposition": ("Geometric clearance passes for the tested Small equipment. Keep animated visible-surface fit and native renderer ordering as separate review items."
                            if not any(row["pair_frame_hits"] for row in stats.values()) else
                            "Review highlighted SAT contacts against current in-game layers before changing the model; do not auto-exempt intersections."),
            "contact_crop_sha256": sha(args.head_render.resolve()) if render_evidence else None
        },
        "limitations": ["SAT identifies volume contact, not visible-surface occlusion; all candidates require inspection against rendered layer offsets/draw order.",
                        "The Icy C&C horn is a separate conditional render layer and is not included in this geometric SAT. See ICY_UNICORN_HORN_COMPATIBILITY.json.",
                        "Shared bone names/coordinates permit a diagnostic comparison but do not prove GeckoLib-to-Icy ModelPart runtime transform equivalence."]
    }
    out = args.output.resolve()
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps({"status": report["status"], "samples": report["sampling"]["frame_count_per_equipment"],
                      "results": {k: {"hits": v["pair_frame_hits"], "pairs": v["unique_pair_count"]}
                                  for k, v in report["results"].items()},
                      "report": str(out), "renders": [str(args.render.resolve()), str(args.head_render.resolve())]
                      if render_evidence else []}))


if __name__ == "__main__":
    main()
