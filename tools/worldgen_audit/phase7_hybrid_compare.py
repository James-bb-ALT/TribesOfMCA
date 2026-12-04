"""Phase 7: Hybrid correlation across Layers A-E, zoomed defect closeups, and 6-panel comparative visual boards."""
from __future__ import annotations

import json
import math
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[2]
ISO_DIR = ROOT / "validation/worldgen_audit/isolated_templates"
FLAT_DIR = ISO_DIR / "flat_cross_check"
SIM_DIR = ROOT / "validation/worldgen_audit/simulated_renders"
SNAP_DIR = ROOT / "validation/worldgen_audit/terrain_snapshots"
REAL_MCA_DIR = SIM_DIR / "real_mca"
SHOTS_DIR = ROOT / "validation/worldgen_audit/real_screenshots"
OUT_BOARDS = ROOT / "validation/worldgen_audit/visual_comparisons"
OUT_CLOSEUPS = ROOT / "validation/worldgen_audit/defect_closeups"


def _load_or_placeholder(rel_path: str | Path, label: str, size=(560, 340)) -> Image.Image:
    p = rel_path if isinstance(rel_path, Path) else (ROOT / rel_path)
    if p.is_file():
        with Image.open(p) as im:
            im = im.convert("RGB")
            im.thumbnail(size, Image.Resampling.LANCZOS)
            canvas = Image.new("RGB", size, (18, 22, 30))
            canvas.paste(im, ((size[0] - im.width) // 2, (size[1] - im.height) // 2))
            return canvas
    canvas = Image.new("RGB", size, (34, 24, 28))
    d = ImageDraw.Draw(canvas)
    d.text((16, size[1] // 2 - 8), f"MISSING IMAGE: {label}", fill=(245, 160, 160))
    return canvas


def _save_closeup_crop(src_rel: str, out_name: str, box_norm: tuple[float, float, float, float], note: str) -> str:
    p = ROOT / src_rel
    OUT_CLOSEUPS.mkdir(parents=True, exist_ok=True)
    out = OUT_CLOSEUPS / out_name
    if p.is_file():
        with Image.open(p) as im:
            im = im.convert("RGB")
            w, h = im.size
            x0, y0, x1, y1 = int(w * box_norm[0]), int(h * box_norm[1]), int(w * box_norm[2]), int(h * box_norm[3])
            crop = im.crop((x0, y0, x1, y1)).resize((960, 540), Image.Resampling.LANCZOS)
            d = ImageDraw.Draw(crop)
            d.rectangle((0, 0, 960, 34), fill=(12, 16, 24))
            d.text((12, 10), f"DEFECT CLOSEUP: {note} | src={Path(src_rel).name}", fill=(255, 220, 120))
            crop.save(out)
    else:
        ph = _load_or_placeholder(src_rel, note, (960, 540))
        ph.save(out)
    return out.relative_to(ROOT).as_posix()


def _text_panel(title: str, lines: list[str], size=(560, 340)) -> Image.Image:
    img = Image.new("RGB", size, (16, 20, 28))
    d = ImageDraw.Draw(img)
    d.rectangle((0, 0, size[0], 30), fill=(32, 40, 56))
    d.text((12, 8), title, fill=(130, 210, 255))
    y = 42
    for ln in lines:
        # Simple wrap at ~76 chars
        while len(ln) > 76:
            d.text((12, y), ln[:76], fill=(228, 234, 242))
            y += 18
            ln = "  " + ln[76:]
        d.text((12, y), ln, fill=(228, 234, 242))
        y += 20
        if y > size[1] - 20:
            break
    return img


def _make_board(filename: str, header: str, subheader: str, panels: list[tuple[str, Image.Image]]) -> dict:
    pw, ph = 560, 340
    cols, rows = 3, 2
    title_h = 64
    pad = 14
    board = Image.new("RGB", (cols * (pw + pad) + pad, title_h + rows * (ph + 30 + pad) + pad), (10, 12, 18))
    d = ImageDraw.Draw(board)
    d.text((16, 10), header, fill=(255, 235, 165))
    d.text((16, 34), subheader, fill=(175, 195, 220))
    for idx, (ptitle, pimg) in enumerate(panels[:6]):
        r, c = divmod(idx, 3)
        x = pad + c * (pw + pad)
        y = title_h + r * (ph + 30 + pad)
        d.rectangle((x, y, x + pw, y + 26), fill=(26, 32, 44))
        d.text((x + 8, y + 6), ptitle, fill=(220, 235, 255))
        board.paste(pimg, (x, y + 28))
    OUT_BOARDS.mkdir(parents=True, exist_ok=True)
    out = OUT_BOARDS / filename
    board.save(out)
    return {"board": out.relative_to(ROOT).as_posix(), "header": header, "subheader": subheader}


def main() -> None:
    OUT_BOARDS.mkdir(parents=True, exist_ok=True)
    OUT_CLOSEUPS.mkdir(parents=True, exist_ok=True)

    # Extract zoomed defect closeups from real 1920x1080 Minecraft screenshots
    closeups = {
        "guarani_modpack_pedestal": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/modpack_full_worldgen_compat_seed713/guarani_seed713_37_527_closeup_catalog_waystone_monument.png",
            "closeup_guarani_waystone_pedestal_and_severed_trees.png",
            (0.28, 0.25, 0.80, 0.88),
            "4-5 block vertical cobble pedestal + inaccessible Waystone + floating tree leaves",
        ),
        "guarani_tectonic_bamboo": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/tectonic_seed713/guarani_seed713_-368_424_closeup_rev16_bounty_board_kiosk.png",
            "closeup_guarani_tectonic_bamboo_and_empty_kiosk.png",
            (0.20, 0.20, 0.85, 0.90),
            "Bamboo inside paths + severed tree canopy + empty rev16_bounty_board_kiosk",
        ),
        "haud_tectonic_trench": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_closeup_rev17_palisade_gate.png",
            "closeup_haudenosaunee_gate_stair_trench_and_outside_farm.png",
            (0.05, 0.45, 0.65, 0.98),
            "Sunken buildEntranceStairs plank trench + out-of-wall three_sisters_field",
        ),
        "haud_tectonic_wall_clip": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_top_ortho.png",
            "closeup_haudenosaunee_palisade_clips_longhouse.png",
            (0.20, 0.55, 0.55, 0.92),
            "Palisade intersects bark_longhouse_large corner",
        ),
        "hausa_flat_kiosk_missing": _save_closeup_crop(
            "validation/worldgen_audit/isolated_templates/flat_cross_check/guarani_bounty_kiosk_iso.png",
            "closeup_bounty_kiosk_missing_unregistered_bench.png",
            (0.25, 0.35, 0.75, 0.95),
            "Unregistered tribesofmca:wooden_bench & adobe_wall dropped to air",
        ),
        "maya_modpack_branched_tree": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/modpack_full_worldgen_compat_seed713/maya_seed713_-96_172_closeup_catalog_apiary.png",
            "closeup_maya_modpack_branched_tree_through_apiary.png",
            (0.20, 0.30, 0.78, 0.92),
            "Branched tree limbs over catalog_apiary + open diagonal plank roof stripes",
        ),
        "nordic_vanilla_river_breach": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/vanilla_seed713/nordic_seed713_96_434_aerial.png",
            "closeup_nordic_vanilla_palisade_river_breach.png",
            (0.20, 0.32, 0.78, 0.92),
            "River channel breaches Nordic palisade wall + wall cuts farm terrace",
        ),
        "nordic_vanilla_gate_plinth": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/vanilla_seed713/nordic_seed713_96_434_closeup_rev21_timber_gate.png",
            "closeup_nordic_vanilla_gate_stone_plinth.png",
            (0.28, 0.35, 0.85, 0.98),
            "6-block vertical stone foundation plinth & pit drop at rev21_timber_gate",
        ),
        "pirates_vanilla_apron": _save_closeup_crop(
            "validation/worldgen_audit/real_screenshots/vanilla_seed713/pirates_seed713_106_-120_closeup_PirateDockPiece.png",
            "closeup_pirates_vanilla_overhanging_plaza_apron.png",
            (0.02, 0.32, 0.58, 0.88),
            "Harbor square dirt apron overhang + unbridged hillside house",
        ),
        "pirates_flat_floating_hives": _save_closeup_crop(
            "validation/worldgen_audit/isolated_templates/flat_cross_check/pirates_catalog_apiary_iso.png",
            "closeup_catalog_apiary_floating_beehives.png",
            (0.30, 0.32, 0.72, 0.82),
            "Floating beehives with air below + open gable & gapped diagonal roof",
        ),
    }

    boards = []
    boards.append(_make_board(
        "board_01_guarani_modpack_compat_cliffs.png",
        "HYBRID BOARD 01: GUARANI | modpack_full_worldgen_compat seed=713 | ID: guarani_seed713_37_527",
        "Catalog compat box pedestals (4-5 blocks), unregistered bench drops, cultural clash, and severed canopies",
        [
            ("A. Isolated Template Sheet (catalog_waystone_monument)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/guarani/catalog_waystone_monument_sheet.png", "isolated")),
            ("B. Real .mca Exposed Foundations Map", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/guarani_seed713_37_527_05_foundations.png", "mca foundations")),
            ("C. Real Minecraft 1920x1080 Aerial", _load_or_placeholder("validation/worldgen_audit/real_screenshots/modpack_full_worldgen_compat_seed713/guarani_seed713_37_527_aerial.png", "aerial")),
            ("D. Real Defect Closeup (Waystone Pedestal)", _load_or_placeholder(closeups["guarani_modpack_pedestal"], "closeup")),
            ("E. Real .mca Cross-Section (Z Cut)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/guarani_seed713_37_527_11_cross_section.png", "cross")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. CatalogSettlementPlacer.java:33 hardcodes quartY=16 and places",
                "   compat structures with Rotation.NONE onto steep terrain slopes.",
                "2. CatalogSettlementPlacer.java:53 passes hasBountyBoardAlready=false",
                "   causing duplicate bounty board next to rev16_bounty_board_kiosk.",
                "3. rev16_bounty_board_kiosk.nbt references unregistered wooden_bench.",
                "4. CompatStructureRegistry uses identical cobble silhouettes.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_02_guarani_tectonic_bamboo_vegetation.png",
        "HYBRID BOARD 02: GUARANI | tectonic seed=713 | ID: guarani_seed713_-368_424",
        "Bamboo/jungle canopy remnants inside village core + missing bench inside rev16_bounty_board_kiosk",
        [
            ("A. Isolated Template Sheet (rev16_bounty_board_kiosk)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/guarani/rev16_bounty_board_kiosk_sheet.png", "isolated")),
            ("B. Simulated Worst Stage Progression (Guarani Tectonic)", _load_or_placeholder("validation/worldgen_audit/terrain_snapshots/guarani_worst_1_tectonic_profile__guarani__seed10009_stages.png", "stages")),
            ("C. Real Minecraft 1920x1080 Aerial (Tectonic)", _load_or_placeholder("validation/worldgen_audit/real_screenshots/tectonic_seed713/guarani_seed713_-368_424_aerial.png", "aerial")),
            ("D. Real Defect Closeup (Bamboo + Floating Canopy + Empty Kiosk)", _load_or_placeholder(closeups["guarani_tectonic_bamboo"], "closeup")),
            ("E. Real .mca Conflicts & Vegetation Map", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/guarani_seed713_-368_424_07_vegetation.png", "veg")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. TreeConflictResolver clears logs but leaves floating canopy leaves",
                "   and fails to strip bamboo / tall jungle stalks along paths.",
                "2. rev16_bounty_board_kiosk.nbt contains unregistered ID",
                "   tribesofmca:wooden_bench -> silently drops to minecraft:air.",
                "3. Tectonic census: only 11/441 regions (2.5%) selected Guarani;",
                "   277/441 (62.8%) locked to Pirates by coastal macro-center.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_03_haudenosaunee_tectonic_palisade_stairs.png",
        "HYBRID BOARD 03: HAUDENOSAUNEE | tectonic seed=713 | ID: haudenosaunee_seed713_-28_-22",
        "Sunken buildEntranceStairs trench, out-of-wall three_sisters_field, and palisade clipping bark_longhouse_large",
        [
            ("A. Isolated Template Sheet (rev17_bark_longhouse_large)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/haudenosaunee/rev17_bark_longhouse_large_sheet.png", "isolated")),
            ("B. Real Minecraft 1920x1080 Top-Down Blueprint", _load_or_placeholder("validation/worldgen_audit/real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_top_ortho.png", "top")),
            ("C. Real Minecraft 1920x1080 Aerial", _load_or_placeholder("validation/worldgen_audit/real_screenshots/tectonic_seed713/haudenosaunee_seed713_-28_-22_aerial.png", "aerial")),
            ("D. Real Defect Closeup (Sunken Gate Stairs + Outside Farm)", _load_or_placeholder(closeups["haud_tectonic_trench"], "closeup")),
            ("E. Simulated Worst Palisade Conflict Map", _load_or_placeholder("validation/worldgen_audit/simulated_renders/haudenosaunee/haudenosaunee_worst_1_tectonic_profile__haudenosaunee__seed10006_10_conflicts.png", "conflicts")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. HaudenosauneePathPiece.java:71 passes h.minY()+2 as floorY,",
                "   when minY = originY - 8 -> stairs dig a trench 8 blocks low!",
                "2. HaudenosauneeSettlement.java places three_sisters_field outside",
                "   the circular palisade ring and places palisade without lot",
                "   collision exclusion against bark_longhouse_large.",
                "3. Mass sim: 120/120 (100%) Haudenosaunee towns have wall outliers.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_04_hausa_simulation_wall_blocked_doors.png",
        "HYBRID BOARD 04: HAUSA | Isolated + Mass Sim + Real Locate Stall (0/12 Natural Spawns)",
        "Blocked interior doors (rev18_gida_large), 100% simulated wall outliers, 23-block foundation, and 85-534s /locate freeze",
        [
            ("A. Isolated Template Sheet (rev18_gida_large)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/hausa/rev18_gida_large_sheet.png", "isolated")),
            ("B. Simulated Worst Stage Progression (23-block foundation)", _load_or_placeholder("validation/worldgen_audit/terrain_snapshots/hausa_worst_1_modpack_extreme_profile__hausa__seed10003_stages.png", "stages")),
            ("C. Simulated 10_Conflicts Map (Wall Intersections)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/hausa/hausa_worst_1_modpack_extreme_profile__hausa__seed10003_10_conflicts.png", "conflicts")),
            ("D. Real Flat-World Closeup (Kiosk + Background Gida)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/flat_cross_check/maya_catalog_chef_house_iso.png", "flat")),
            ("E. Simulated 05_Foundations Map", _load_or_placeholder("validation/worldgen_audit/simulated_renders/hausa/hausa_worst_1_modpack_extreme_profile__hausa__seed10003_05_foundations.png", "found")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. hausa_village.json uses #is_overworld; HausaSettlement.findLotPlacement",
                "   spins up to 1,089 ring offsets x planDryLot NoiseRouter queries,",
                "   freezing server thread 171s-534s on ONE /locate (0/11 spawns!).",
                "2. rev18_gida_large doors (5,3,15) & (13,3,15) blocked by solid",
                "   tribesofmca:hausa_vertical_frieze (ArchitecturalBlocks.java:103).",
                "3. HausaPathPiece:71 minY+2 bug + 120/120 sim settlements have outliers.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_05_maya_vanilla_and_modpack_trees.png",
        "HYBRID BOARD 05: MAYA | vanilla seed=713 & modpack seed=713 | maya_seed713_-96_172",
        "Branched procedural trees piercing catalog_apiary, striped diagonal roofs, and 0/11 live NPC reachability",
        [
            ("A. Isolated Template Sheet (catalog_apiary)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/maya/catalog_apiary_sheet.png", "isolated")),
            ("B. Real .mca Terraforming Cut Map (Vanilla Maya)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/maya_seed713_64_64_04_terraforming.png", "terraforming")),
            ("C. Real Minecraft 1920x1080 Aerial (Vanilla Maya)", _load_or_placeholder("validation/worldgen_audit/real_screenshots/vanilla_seed713/maya_seed713_64_64_aerial.png", "aerial")),
            ("D. Real Defect Closeup (Branched Tree vs catalog_apiary)", _load_or_placeholder(closeups["maya_modpack_branched_tree"], "closeup")),
            ("E. Real .mca Cross-Section (Modpack Maya)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/maya_seed713_-96_172_11_cross_section.png", "cross")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. Branched (0.9.1) generates trees after or outside Tribes",
                "   TreeConflictResolver cleanup (200 damaged trees on modpack Maya).",
                "2. MayaPathPiece:82 passes h.minY()+2 (minY=originY-16 -> stairs",
                "   offset -14 blocks), explaining 0% NPC bed-to-plaza reachability.",
                "3. catalog_apiary has 4 floating beehives + striped gapped roof.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_06_nordic_vanilla_river_breach_gate.png",
        "HYBRID BOARD 06: NORDIC | vanilla seed=713 | ID: nordic_seed713_96_434",
        "River bisecting Nordic palisade wall, 6-block stone gate plinth, and birch trees blocking streets",
        [
            ("A. Isolated Template Sheet (rev21_timber_gate)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/nordic/rev21_timber_gate_sheet.png", "isolated")),
            ("B. Real .mca Terraforming & River Cut Map", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/nordic_seed713_96_434_04_terraforming.png", "terra")),
            ("C. Real Minecraft 1920x1080 Aerial", _load_or_placeholder("validation/worldgen_audit/real_screenshots/vanilla_seed713/nordic_seed713_96_434_aerial.png", "aerial")),
            ("D. Real Defect Closeup (6-Block Gate Plinth + Birch)", _load_or_placeholder(closeups["nordic_vanilla_gate_plinth"], "closeup")),
            ("E. Real .mca Cross-Section (15-Block River Gorge)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/nordic_seed713_96_434_11_cross_section.png", "cross")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. NordicPalisadePiece skips water columns -> wide open breach",
                "   across the north-south river channel; never runs TreeConflictResolver.",
                "2. NordicPathPiece:74 minY+2 bug breaks gate/building stairs;",
                "   live NPC and horse both failed plaza-to-gate navigation.",
                "3. NordicSettlement.java:133 adds palisade unconditionally.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_07_nordic_tectonic_watchtower_outlier.png",
        "HYBRID BOARD 07: NORDIC | tectonic & terralith seed=713 | IDs: nordic_seed713_1_-30 & 39_36",
        "Watchtower stranded outside palisade (d=1.158 > 1.0), empty bounty kiosk, and out-of-wall buildings",
        [
            ("A. Isolated Template Sheet (rev21_watchtower)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/nordic/rev21_watchtower_sheet.png", "isolated")),
            ("B. Simulated Worst Stage Progression (Nordic)", _load_or_placeholder("validation/worldgen_audit/terrain_snapshots/nordic_worst_1_tectonic_profile__nordic__seed10002_stages.png", "stages")),
            ("C. Real Minecraft 1920x1080 Aerial (Tectonic)", _load_or_placeholder("validation/worldgen_audit/real_screenshots/tectonic_seed713/nordic_seed713_1_-30_aerial.png", "aerial")),
            ("D. Real Terralith Closeup (Empty Kiosk + Trees)", _load_or_placeholder("validation/worldgen_audit/real_screenshots/terralith_seed713/nordic_seed713_39_36_closeup_rev20_bounty_board_kiosk.png", "terralith")),
            ("E. Real .mca Conflicts Map (Vanilla Nordic)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/nordic_seed713_96_434_10_conflicts.png", "conflicts")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. NordicSettlement.java places watchtower at (+-34,44) -> elliptical",
                "   radius d = 1.158 > 1.0, stranding towers outside the palisade.",
                "2. norse_harbor / norse_shipyard also outside radius and use",
                "   planDryLot with zero coastal/waterfront check.",
                "3. rev20_bounty_board_kiosk drops wooden_bench to air on spawn.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_08_pirates_vanilla_dock_and_slope.png",
        "HYBRID BOARD 08: PIRATES | vanilla seed=713 & flat-world | ID: pirates_seed713_106_-120",
        "Overhanging harbor_square dirt apron on sloped coast + floating beehives + 44-82% macro-region dominance",
        [
            ("A. Isolated Template Sheet (catalog_apiary)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/pirates/catalog_apiary_sheet.png", "isolated")),
            ("B. Real .mca Cross-Section (Coastal Slope)", _load_or_placeholder("validation/worldgen_audit/simulated_renders/real_mca/pirates_seed713_106_-120_11_cross_section.png", "cross")),
            ("C. Real Minecraft 1920x1080 Aerial (Vanilla Pirates)", _load_or_placeholder("validation/worldgen_audit/real_screenshots/vanilla_seed713/pirates_seed713_106_-120_aerial.png", "aerial")),
            ("D. Real Defect Closeup (Overhanging Plaza Apron)", _load_or_placeholder(closeups["pirates_vanilla_apron"], "closeup")),
            ("E. Real Flat-World Compat Cross-Check (Floating Hives)", _load_or_placeholder(closeups["pirates_flat_floating_hives"], "flat hives")),
            ("F. Confirmed Root Causes (Layers A-E)", _text_panel("Confirmed Root Causes", [
                "1. PirateSettlement.java:172 pushes fixed site.landY() into",
                "   routeFloors -> harbor_square dirt apron juts over sloped banks.",
                "2. RegionalCultures.at checks only 1024x1024 center (quartY=16):",
                "   locks 44% Vanilla / 63% Tectonic / 82% Continents to Pirates!",
                "3. rev22_covered_shipyard contains stray external jigsaw block.",
            ])),
        ],
    ))

    boards.append(_make_board(
        "board_09_compat_catalog_systematic_roofs.png",
        "HYBRID BOARD 09: COMPAT CATALOG SYSTEMIC DEFECTS | 66/66 catalog_*.nbt Templates",
        "Uniform cross-culture boxes, striped diagonal-only air-gapped roofs, open gables, and floating beehives verified in-game",
        [
            ("A. Flat-World Real: maya/catalog_chef_house (Striped Roof)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/flat_cross_check/maya_catalog_chef_house_iso.png", "chef")),
            ("B. Flat-World Real: nordic/catalog_copper_golem_workshop", _load_or_placeholder("validation/worldgen_audit/isolated_templates/flat_cross_check/nordic_catalog_copper_workshop_iso.png", "workshop")),
            ("C. Flat-World Real: haud/catalog_waystone_monument", _load_or_placeholder("validation/worldgen_audit/isolated_templates/flat_cross_check/haud_catalog_waystone_iso.png", "waystone")),
            ("D. Natural Modpack Real: guarani_seed713 copper_workshop", _load_or_placeholder("validation/worldgen_audit/real_screenshots/modpack_full_worldgen_compat_seed713/guarani_seed713_37_527_closeup_catalog_copper_golem_workshop.png", "modpack workshop")),
            ("E. Isolated NBT Sheet: chef_house (ROOF_GAP + NO_BACKING)", _load_or_placeholder("validation/worldgen_audit/isolated_templates/maya/catalog_chef_house_sheet.png", "chef sheet")),
            ("F. Confirmed Systemic Causes", _text_panel("Confirmed Systemic Root Causes", [
                "1. CompatStructureRegistry.java:127-172 uses copy-pasted dimensions",
                "   and diagonal-stepped roof blocks without backing -> rain gaps.",
                "2. 47 templates across all 6 cultures contain floating lanterns/decor",
                "   with air on all 6 faces; catalog_apiary has 4 hovering beehives.",
                "3. Vampirism & Croptopia JARs absent -> live tests BLOCKED, while",
                "   static & simulated checks confirm same catalog roof defects.",
            ])),
        ],
    ))

    manifest_path = OUT_BOARDS / "boards_manifest.json"
    manifest_path.write_text(json.dumps({"boards": boards, "closeups": closeups}, indent=2), encoding="utf-8")
    print(f"PHASE 7 COMPLETE: boards={len(boards)}, closeups={len(closeups)}")


if __name__ == "__main__":
    main()
