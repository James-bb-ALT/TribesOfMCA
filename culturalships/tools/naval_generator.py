"""Master Cultural Ships generator CLI: builds .bbmodel, Java models, PNG textures, icons, dockyard recipes, and lang."""

import argparse
import json
import os
import sys
from pathlib import Path
from typing import List

SCRIPT_DIR = Path(__file__).resolve().parent
sys.path.insert(0, str(SCRIPT_DIR))

from bbmodel_exporter import export_bbmodel
from hull_builders import build_sail_model, build_vessel_model
from java_model_exporter import export_hull_java_model, export_model_registry_java, export_sail_java_model
from ship_specs import VesselSpec, get_vessel_specs
from texture_painter import WOOD_RAMPS, generate_hull_texture, generate_item_icon


def validate_uv_bounds(group, tex_w: int, tex_h: int, context: str) -> None:
    for box in group.boxes:
        w, h, d = box.size
        u, v = box.uv
        rw = 2 * (int(round(d)) + int(round(w)))
        rh = int(round(d)) + int(round(h))
        if u < 0 or v < 0 or u + rw > tex_w or v + rh > tex_h:
            raise ValueError(
                f"UV overflow in {context}/{group.name}/{box.name}: "
                f"uv=({u},{v}) size=({w:.1f},{h:.1f},{d:.1f}) rect=({u+rw},{v+rh}) > ({tex_w},{tex_h})"
            )
    for child in group.children:
        validate_uv_bounds(child, tex_w, tex_h, f"{context}/{group.name}")


def write_dockyard_recipe(spec: VesselSpec, out_dir: Path) -> None:
    ingredients = []
    for item_id, is_tag, count in spec.dockyard_ingredients:
        key = "tag" if is_tag else "item"
        ingredients.append({key: item_id, "count": count})
    payload = {
        "build_time": spec.dockyard_build_time,
        "ingredients": ingredients,
    }
    out_dir.mkdir(parents=True, exist_ok=True)
    with open(out_dir / f"{spec.ship_id}.json", "w", encoding="utf-8") as f:
        json.dump(payload, f, indent=2)


def write_item_model(ship_id: str, wood: str, out_dir: Path) -> None:
    payload = {
        "parent": "minecraft:item/generated",
        "textures": {
            "layer0": f"culturalships:item/ship/{wood}_{ship_id}"
        },
    }
    out_dir.mkdir(parents=True, exist_ok=True)
    with open(out_dir / f"{wood}_{ship_id}.json", "w", encoding="utf-8") as f:
        json.dump(payload, f, indent=2)


def write_lang_files(all_specs: List[VesselSpec], lang_dir: Path) -> None:
    lang_dir.mkdir(parents=True, exist_ok=True)
    wood_en = {
        "oak": "Oak", "spruce": "Spruce", "birch": "Birch", "jungle": "Jungle",
        "acacia": "Acacia", "dark_oak": "Dark Oak", "mangrove": "Mangrove",
        "cherry": "Cherry", "bamboo": "Bamboo", "warped": "Warped", "crimson": "Crimson",
    }
    wood_pt = {
        "oak": "Carvalho", "spruce": "Pinheiro", "birch": "Betula", "jungle": "Selva",
        "acacia": "Acacia", "dark_oak": "Carvalho Escuro", "mangrove": "Mangue",
        "cherry": "Cerejeira", "bamboo": "Bambu", "warped": "Distorcido", "crimson": "Carmesim",
    }
    en = {"itemGroup.culturalships": "Cultural Ships"}
    pt = {"itemGroup.culturalships": "Embarcacoes Culturais"}

    for spec in all_specs:
        en[f"entity.culturalships.{spec.ship_id}"] = spec.display_name
        pt[f"entity.culturalships.{spec.ship_id}"] = spec.display_name
        for w in WOOD_RAMPS:
            en[f"item.culturalships.{w}_{spec.ship_id}"] = f"{wood_en[w]} {spec.display_name}"
            pt[f"item.culturalships.{w}_{spec.ship_id}"] = f"{spec.display_name} de {wood_pt[w]}"

    with open(lang_dir / "en_us.json", "w", encoding="utf-8") as f:
        json.dump(en, f, indent=2, ensure_ascii=False)
    with open(lang_dir / "pt_br.json", "w", encoding="utf-8") as f:
        json.dump(pt, f, indent=2, ensure_ascii=False)


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate Cultural Ships models, textures, bbmodels, and recipes.")
    parser.add_argument("--vessels", nargs="*", help="Optional subset of ship_ids to build (defaults to all).")
    args = parser.parse_args()

    module_root = SCRIPT_DIR.parent
    all_specs = get_vessel_specs()
    if args.vessels:
        wanted = set(args.vessels)
        selected = [s for s in all_specs if s.ship_id in wanted]
    else:
        selected = all_specs

    gen_java_dir = module_root / "src/main/java/dev/arandu/culturalships/client/model/generated"
    gen_java_dir.mkdir(parents=True, exist_ok=True)
    res_dir = module_root / "src/main/resources"
    bbmodel_root = module_root / "models_bbmodel"

    for spec in selected:
        hull_group = build_vessel_model(spec)
        validate_uv_bounds(hull_group, 128, 128, spec.ship_id)

        sail_group = build_sail_model(spec) if spec.has_sails else None
        if sail_group is not None:
            validate_uv_bounds(sail_group, 128, 64, f"{spec.ship_id}_sail")

        # Textures & item icons across all 9 Minecraft Boat.Type woods
        ship_tex_dir = res_dir / "assets/culturalships/textures/entity/ship" / spec.ship_id
        ship_tex_dir.mkdir(parents=True, exist_ok=True)
        item_tex_dir = res_dir / "assets/culturalships/textures/item/ship"
        item_tex_dir.mkdir(parents=True, exist_ok=True)
        item_model_dir = res_dir / "assets/culturalships/models/item"

        for wood in WOOD_RAMPS:
            generate_hull_texture(spec, wood, str(ship_tex_dir / f"{wood}.png"))
            generate_item_icon(spec, wood, str(item_tex_dir / f"{wood}_{spec.ship_id}.png"))
            write_item_model(spec.ship_id, wood, item_model_dir)

        # Dockyard recipe JSON
        write_dockyard_recipe(spec, res_dir / "data/culturalships/dockyard_recipes")

        # Blockbench editable .bbmodel
        civ_bb_dir = bbmodel_root / spec.civilization
        civ_bb_dir.mkdir(parents=True, exist_ok=True)
        export_bbmodel(
            hull_group,
            spec.ship_id,
            str(ship_tex_dir / "oak.png"),
            str(civ_bb_dir / f"{spec.ship_id}.bbmodel"),
            tex_width=128,
            tex_height=128,
            extra_sail_group=sail_group,
        )

        # Runtime Java models
        export_hull_java_model(spec, hull_group, str(gen_java_dir / f"{spec.class_name}Model.java"))
        if sail_group is not None:
            export_sail_java_model(spec, sail_group, str(gen_java_dir / f"{spec.class_name}SailModel.java"))

        print(f"Generated {spec.ship_id} ({spec.civilization}, family={spec.hull_family}, propulsion={spec.propulsion})")

    # Always wire only the generated models currently emitted in gen_java_dir
    existing_model_classes = {p.name for p in gen_java_dir.glob("*Model.java")}
    wired_specs = [s for s in all_specs if f"{s.class_name}Model.java" in existing_model_classes]
    export_model_registry_java(wired_specs, str(gen_java_dir / "GeneratedCulturalShipModels.java"))
    write_lang_files(all_specs, res_dir / "assets/culturalships/lang")
    print(f"Wired {len(wired_specs)}/{len(all_specs)} vessels in GeneratedCulturalShipModels.java.")


if __name__ == "__main__":
    main()
