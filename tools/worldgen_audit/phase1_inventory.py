"""Phase 1: Complete real-repository inventory of NBT templates, compat structures, and worldgen mods."""
from __future__ import annotations

import csv
import hashlib
import json
import re
from collections import Counter, defaultdict
from pathlib import Path
import nbtlib

ROOT = Path(__file__).resolve().parents[2]
OUT_INV = ROOT / "validation/worldgen_audit/inventory"
OUT_WG = ROOT / "validation/worldgen_audit/worldgen_matrix"
STRUCTURES_DIR = ROOT / "src/main/resources/data/tribesofmca/structures"
ARCH_BLOCKS_FILE = ROOT / "src/main/java/dev/arandu/tribes/ArchitecturalBlocks.java"
CULTURAL_PROPS_FILE = ROOT / "src/main/java/dev/arandu/tribes/CulturalProps.java"
COMPAT_REG_FILE = ROOT / "src/main/java/dev/arandu/tribes/living/CompatStructureRegistry.java"
SETTLEMENT_FILES = [
    ROOT / "src/main/java/dev/arandu/tribes/GuaraniSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/HaudenosauneeSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/HausaSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/MayaSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/NordicSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/PirateSettlement.java",
    ROOT / "src/main/java/dev/arandu/tribes/PirateShipStructure.java",
    ROOT / "src/main/java/dev/arandu/tribes/CulturalGhostVillageStructure.java",
    ROOT / "src/main/java/dev/arandu/tribes/CulturalVillageStructure.java",
    ROOT / "src/main/java/dev/arandu/tribes/NavalIntegrationAdapter.java",
]

HYDROGEN_LATEST_PREFIX = {
    "guarani": "rev16_",
    "haudenosaunee": "rev17_",
    "hausa": "rev18_",
    "maya": "rev19_",
    "nordic": "rev21_",
    "pirates": "rev22_",
}


def extract_registered_tribes_blocks() -> set[str]:
    text = ARCH_BLOCKS_FILE.read_text(encoding="utf-8")
    blocks = set(re.findall(r'register\("([a-z0-9_]+)"', text))
    # Also THATCH explicit register
    blocks.update(re.findall(r'BLOCKS\.register\("([a-z0-9_]+)"', text))
    return {f"tribesofmca:{b}" for b in blocks}


def extract_code_references() -> dict[str, set[str]]:
    refs: dict[str, set[str]] = defaultdict(set)
    # 1. Settlement Java classes
    for f in SETTLEMENT_FILES:
        txt = f.read_text(encoding="utf-8")
        # Direct modular paths
        for m in re.finditer(r'modular/([a-z]+)/([a-z0-9_]+)', txt):
            refs[f"tribesofmca:modular/{m.group(1)}/{m.group(2)}"].add(f.name)
        # Prefix patterns like "modular/guarani/rev16_"+lot.name()
        for m in re.finditer(r'"modular/([a-z]+)/([a-z0-9_]+)"\s*\+', txt):
            civ, prefix = m.group(1), m.group(2)
            # Find string literals inside Lot(...) or switch
            for lit in re.finditer(r'new\s+Lot\("([a-z0-9_]+)"', txt):
                refs[f"tribesofmca:modular/{civ}/{prefix}{lit.group(1)}"].add(f.name)
            for lit in re.finditer(r'->\s*"([a-z0-9_]+)"', txt):
                refs[f"tribesofmca:modular/{civ}/{prefix}{lit.group(1)}"].add(f.name)
            for lit in re.finditer(r'String\s+temple\s*=\s*switch.*?default\s*->\s*"([a-z0-9_]+)"', txt, re.S):
                pass
            if civ == "maya":
                for tname in ("pyramid_temple_small", "pyramid_temple_medium", "pyramid_temple"):
                    refs[f"tribesofmca:modular/maya/{prefix}{tname}"].add(f.name)
            if civ == "nordic":
                for tname in ("turf_house", "fishing_hut", "carpentry_workshop", "norse_harbor", "norse_shipyard"):
                    refs[f"tribesofmca:modular/nordic/{prefix}{tname}"].add(f.name)
        if f.name == "NavalIntegrationAdapter.java":
            for vc in ("ocean_sloop", "ocean_brigantine", "ocean_galleon"):
                refs[f"tribesofmca:modular/pirates/rev22_{vc}"].add(f.name)

    # 2. CompatStructureRegistry
    compat_txt = COMPAT_REG_FILE.read_text(encoding="utf-8")
    for m in re.finditer(r'new BaseTypeDef\("(catalog_[a-z0-9_]+)"', compat_txt):
        tname = m.group(1)
        for civ in ("guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"):
            refs[f"tribesofmca:modular/{civ}/{tname}"].add("CompatStructureRegistry.java")

    # 3. Template pools
    pool_dir = ROOT / "src/main/resources/data/tribesofmca/worldgen/template_pool"
    for pj in pool_dir.rglob("*.json"):
        ptxt = pj.read_text(encoding="utf-8")
        for m in re.finditer(r'"location"\s*:\s*"(tribesofmca:[^"]+)"', ptxt):
            refs[m.group(1)].add(f"pool:{pj.relative_to(pool_dir).as_posix()}")

    # 4. CulturalBlueprintCatalog
    bp_file = ROOT / "src/main/java/dev/arandu/tribes/living/CulturalBlueprintCatalog.java"
    if bp_file.exists():
        btxt = bp_file.read_text(encoding="utf-8")
        for m in re.finditer(r'modular/([a-z]+)/([a-z0-9_]+)', btxt):
            refs[f"tribesofmca:modular/{m.group(1)}/{m.group(2)}"].add("CulturalBlueprintCatalog.java")

    return refs


def classify_category(path: str) -> str:
    p = path.lower()
    if any(k in p for k in ("dock", "shipyard", "pier", "harbor_quay", "ocean_", "drydock")):
        return "NAVAL_OR_DOCK"
    if any(k in p for k in ("granary", "palafita", "stilt")):
        return "STILT_OR_GRANARY"
    if any(k in p for k in ("watchtower", "signal_tower", "coastal_fort", "gate", "tower", "fort", "palisade", "wall")):
        return "DEFENSIVE"
    if any(k in p for k in ("pyramid", "temple", "opy_prayer", "monument", "mosque", "observatory", "ball_court", "cleansing_sanctuary")):
        return "RELIGIOUS_OR_MONUMENT"
    if any(k in p for k in ("plaza", "square", "moot", "council", "palace", "chieftain", "tatyi", "courtyard", "bounty", "waystone", "hunter_residence")):
        return "CIVIC_OR_ADMIN"
    if any(k in p for k in ("market", "suq", "tavern", "warehouse", "store")):
        return "COMMERCIAL_OR_STORAGE"
    if any(k in p for k in ("farm", "garden", "three_sisters", "plantation", "orchard", "apiary")):
        return "AGRICULTURAL"
    if any(k in p for k in ("smithy", "workshop", "forge", "kitchen", "cook_house", "chef_house", "workyard", "sailmakers", "ropewalk", "net_loft", "shelter", "weaving", "dyer", "carver", "woodcraft", "leather", "fiber")):
        return "WORKSHOP_OR_PRODUCTION"
    if any(k in p for k in ("street", "corner", "start", "landing")):
        return "INFRASTRUCTURE_OR_JIGSAW"
    if any(k in p for k in ("oga_", "longhouse", "gida_", "thatched_home", "house_", "turf_house", "fishing_hut", "captains_residence")):
        return "RESIDENTIAL"
    return "OTHER"


def detect_pois(palette_names: list[str]) -> dict[str, int]:
    counts: dict[str, int] = Counter()
    for name in palette_names:
        short = name.split(":", 1)[-1]
        if "bed" in short or short == "norse_sleeping_platform":
            counts["beds_or_platforms"] += 1
        elif short in {"chest", "barrel", "woven_basket", "clay_storage_jar", "norse_storage_barrel", "wooden_crate", "cargo_barrel"}:
            counts["storage"] += 1
        elif short in {"crafting_table", "furnace", "blast_furnace", "smoker", "smithing_table", "anvil", "loom", "cartography_table", "fletching_table", "grindstone", "stonecutter", "composter", "brewing_stand", "cauldron", "enchanting_table", "lectern", "beehive", "bee_nest", "norse_forge_hearth"}:
            counts["workstations_or_markers"] += 1
        elif short == "bell":
            counts["bell"] += 1
        elif "lantern" in short or "torch" in short or "candle" in short or "campfire" in short:
            counts["lighting"] += 1
        elif "door" in short or "gate" in short:
            counts["doors_gates"] += 1
        elif "jigsaw" in short:
            counts["jigsaw"] += 1
        elif short in {"wheat", "carrots", "potatoes", "beetroots", "farmland", "sweet_berry_bush"} or "sapling" in short:
            counts["crops_or_saplings"] += 1
    return dict(counts)


def infer_origin(rel_parts: list[str], culture: str, name: str) -> str:
    if rel_parts[0] == "civic":
        return "civic_expansion_18"
    m = re.match(r"^(rev\d+)_", name)
    if m:
        rev = m.group(1)
        latest = HYDROGEN_LATEST_PREFIX.get(culture)
        return f"hydrogen_{rev}_active" if rev + "_" == latest else f"hydrogen_{rev}_prior"
    if name.startswith("catalog_"):
        return "compat_catalog_66"
    if culture == "villages":
        return "legacy_villages_root"
    return "base_or_legacy_modular"


def expected_dependencies(name: str, palette_names: list[str]) -> list[str]:
    deps = set()
    mapping = {
        "catalog_waystone_monument": ["waystones"],
        "catalog_bounty_post": ["bountiful"],
        "bounty_board_kiosk": ["bountiful"],
        "catalog_hunter_residence": ["vampirism"],
        "catalog_territorial_monument": ["vampirism"],
        "catalog_cleansing_sanctuary": ["vampirism"],
        "catalog_copper_golem_workshop": ["friendsandfoes"],
        "catalog_apiary": ["friendsandfoes"],
        "catalog_cook_house": ["chefsdelight", "farmersdelight"],
        "catalog_chef_house": ["chefsdelight", "farmersdelight"],
        "catalog_plantation": ["croptopia"],
        "catalog_orchard": ["croptopia"],
    }
    for k, v in mapping.items():
        if k in name:
            deps.update(v)
    for b in palette_names:
        ns = b.split(":", 1)[0]
        if ns not in {"minecraft", "tribesofmca"}:
            deps.add(ns)
    return sorted(deps)


def inspect_templates(registered_blocks: set[str], code_refs: dict[str, set[str]]) -> list[dict]:
    records = []
    nbt_files = sorted(STRUCTURES_DIR.rglob("*.nbt"))
    for path in nbt_files:
        rel = path.relative_to(STRUCTURES_DIR).as_posix()
        parts = rel.split("/")
        culture = parts[1] if parts[0] in {"modular", "civic"} and len(parts) >= 3 else parts[0]
        stem = path.stem
        tid = "tribesofmca:" + rel[:-4]
        raw_bytes = path.read_bytes()
        sha = hashlib.sha256(raw_bytes).hexdigest()

        nbt = nbtlib.load(path)
        size = [int(v) for v in nbt["size"]]
        w, h, d = size[0], size[1], size[2]

        palette_entries = nbt.get("palette", [])
        if not palette_entries and "palettes" in nbt and len(nbt["palettes"]) > 0:
            palette_entries = nbt["palettes"][0]
        palette_names = [str(p["Name"]) for p in palette_entries]
        block_counts_by_id: Counter[str] = Counter()
        door_positions = []
        poi_positions = []
        min_block_y, max_block_y = h, -1

        for blk in nbt.get("blocks", []):
            state_idx = int(blk["state"])
            bname = palette_names[state_idx] if state_idx < len(palette_names) else "unknown"
            if bname in {"minecraft:air", "minecraft:structure_void"}:
                continue
            block_counts_by_id[bname] += 1
            pos = [int(c) for c in blk["pos"]]
            min_block_y = min(min_block_y, pos[1])
            max_block_y = max(max_block_y, pos[1])
            short = bname.split(":", 1)[-1]
            if "door" in short and "trapdoor" not in short and not short.endswith("_frame"):
                props = dict(blk.get("Properties", {}))
                if str(props.get("half", "lower")) == "lower":
                    door_positions.append({"x": pos[0], "y": pos[1], "z": pos[2], "block": bname})
            if short in {"bed", "lectern", "enchanting_table", "smithing_table", "cauldron", "beehive", "smoker", "bell"} or "bed" in short:
                poi_positions.append({"x": pos[0], "y": pos[1], "z": pos[2], "block": bname})

        unregistered_tribes = sorted(
            b for b in block_counts_by_id
            if b.startswith("tribesofmca:") and b not in registered_blocks
        )
        entities = [
            str(e.get("id", e.get("nbt", {}).get("id", "unknown")))
            for e in nbt.get("entities", [])
        ]

        # Infer entrance side from door_positions or boundary air openings at floor Y
        entrance_side = "NONE_DETECTED"
        if door_positions:
            # Find door closest to perimeter
            best = min(door_positions, key=lambda p: min(p["x"], w - 1 - p["x"], p["z"], d - 1 - p["z"]))
            dists = {"WEST(x=0)": best["x"], "EAST(x=W-1)": w - 1 - best["x"], "NORTH(z=0)": best["z"], "SOUTH(z=D-1)": d - 1 - best["z"]}
            entrance_side = min(dists, key=dists.get)

        used_by = sorted(code_refs.get(tid, set()))
        origin = infer_origin(parts, culture, stem)
        category = classify_category(stem)
        top_materials = [f"{k}({v})" for k, v in block_counts_by_id.most_common(8)]
        is_active_wg = any(u.endswith("Settlement.java") or u == "CompatStructureRegistry.java" or u == "NavalIntegrationAdapter.java" or u == "CulturalGhostVillageStructure.java" for u in used_by)
        is_active_living = "CulturalBlueprintCatalog.java" in used_by

        records.append({
            "templateId": tid,
            "file": path.relative_to(ROOT).as_posix(),
            "sha256": sha,
            "culture": culture,
            "name": stem,
            "origin": origin,
            "category": category,
            "width": w,
            "height": h,
            "depth": d,
            "nonAirBlocks": sum(block_counts_by_id.values()),
            "uniqueBlockTypes": len(block_counts_by_id),
            "minNonAirY": min_block_y if max_block_y >= 0 else 0,
            "maxNonAirY": max_block_y if max_block_y >= 0 else 0,
            "topMaterials": "; ".join(top_materials),
            "doorCount": len(door_positions),
            "inferredEntranceSide": entrance_side,
            "doorCoords": door_positions,
            "poiCounts": detect_pois(list(block_counts_by_id.keys())),
            "entityCount": len(entities),
            "entities": entities,
            "dependencies": expected_dependencies(stem, list(block_counts_by_id.keys())),
            "unregisteredTribesBlocks": unregistered_tribes,
            "usedBy": used_by,
            "isActiveInWorldgen": is_active_wg,
            "isActiveInLivingExpansion": is_active_living,
            "validationStatus": "NOT_INSPECTED",
        })
    return records


def build_worldgen_matrix() -> list[dict]:
    pack_dir = Path(r"C:\Users\victo\AppData\Roaming\ModrinthApp\profiles\Optimized fps\mods")
    pack_jars = {p.name.lower(): p.name for p in pack_dir.glob("*.jar")} if pack_dir.is_dir() else {}

    def find_jar(prefix: str) -> str:
        for k, v in pack_jars.items():
            if prefix in k:
                return v
        return ""

    entries = [
        ("minecraft_vanilla", "Vanilla 1.20.1 Overworld", "BASELINE_TERRAIN", "1.20.1", "EXPLICITLY_SUPPORTED", "Built-in", "Baseline reference worldgen; all 6 climate tags include vanilla biomes."),
        ("terralith", "Terralith", "TERRAIN_AND_BIOME_DATAPACK", "2.5.4", "EXPLICITLY_SUPPORTED", find_jar("terralith_"), "All 6 climate_*.json tags include terralith:* biomes (required:false); however RegionalCultures.isBiomeValidForCulture rejects amethyst/moonlight/lavender/blooming biomes listed in tags!"),
        ("tectonic", "Tectonic (+Lithostitched)", "TERRAIN_OVERHAUL", "3.0.17 (+1.4.12)", "EXPLICITLY_SUPPORTED", find_jar("tectonic-"), "Listed in TerrainBiomeCompatTest & tools/qa2100/run.py; uses vanilla/overworld biome IDs with extreme cliffs, deep rivers, and underground river valleys."),
        ("regions_unexplored", "Regions Unexplored (+TerraBlender)", "BIOME_EXPANSION", "0.5.6 (+3.0.1.11)", "EXPLICITLY_SUPPORTED", find_jar("regionsunexplored"), "All 6 climate_*.json tags include regions_unexplored:* biomes (required:false)."),
        ("continents", "Continents", "CONTINENTAL_TERRAIN_DATAPACK", "v1.1.14", "EXPLICITLY_SUPPORTED", find_jar("continents_"), "Listed in TerrainBiomeCompatTest & tools/qa2100/run.py; reshapes landmasses/oceans/islands."),
        ("terrablender", "TerraBlender", "BIOME_LIBRARY", "3.0.1.11", "EXPLICITLY_SUPPORTED", find_jar("terrablender-"), "Biome region injection library (NOT an independent terrain generator); required by Regions Unexplored / BOP / BYG / BWG."),
        ("biomesoplenty", "Biomes O' Plenty", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_*.json tags and TerrainBiomeCompatTest; JAR not present in local modpack/QA stack -> live MC BLOCKED."),
        ("byg", "Oh The Biomes You'll Go (BYG)", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_*.json tags and TerrainBiomeCompatTest; JAR not present -> live MC BLOCKED."),
        ("biomeswevegone", "Oh The Biomes We've Gone (BWG)", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_*.json tags and TerrainBiomeCompatTest; JAR not present -> live MC BLOCKED."),
        ("wwoo", "William Wythers' Overhauled Overworld", "TERRAIN_AND_BIOME_OVERHAUL", "N/A (absent)", "UNSUPPORTED", "", "Not referenced in tags, code, or modpack; JAR absent."),
        ("natures_spirit", "Nature's Spirit", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_*.json tags & TerrainBiomeCompatTest; JAR absent -> live MC BLOCKED."),
        ("atmospheric", "Atmospheric", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_maya/hausa tags & TerrainBiomeCompatTest; JAR absent -> live MC BLOCKED."),
        ("autumnity", "Autumnity", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_haudenosaunee tag & TerrainBiomeCompatTest; JAR absent -> live MC BLOCKED."),
        ("environmental", "Environmental", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_guarani tag & TerrainBiomeCompatTest; JAR absent -> live MC BLOCKED."),
        ("ecologics", "Ecologics", "BIOME_EXPANSION", "N/A (absent)", "DECLARED_BUT_UNVALIDATED", "", "Declared in climate_pirates tag & TerrainBiomeCompatTest; JAR absent -> live MC BLOCKED."),
        ("yungs_cave_biomes", "YUNG's Cave Biomes", "CAVE_BIOME_MOD", "2.0.5", "GENERICALLY_COMPATIBLE", find_jar("yungscavebiomes"), "Present in modpack; affects underground 3D biomes (exposed by hardcoded quartY=16 sampling in Nordic/Catalog!)."),
        ("structory", "Structory", "STRUCTURE_MOD", "1.3.5", "GENERICALLY_COMPATIBLE", find_jar("structory_"), "Present in modpack; independent structure set, potential spatial conflict with Tribes villages."),
        ("villages_and_pillages", "Villages & Pillages", "STRUCTURE_MOD", "2.0.0", "GENERICALLY_COMPATIBLE", find_jar("villagesandpillages"), "Present in modpack; independent structure set."),
        ("branched", "Branched", "TREE_MORPHOLOGY_MOD", "0.9.1", "EXPLICITLY_SUPPORTED", find_jar("branched-"), "Reflective integration via BranchedIntegrationAdapter + TreeConflictResolver."),
        ("ctov", "ChoiceTheorem's Overhauled Village", "VILLAGE_STRUCTURE_MOD", "N/A (absent in 1.20.1)", "GENERICALLY_COMPATIBLE", "", "Referenced in qa2100/run.py pattern & docs; shares minecraft:villages exclusion zone."),
        ("towns_and_towers", "Towns and Towers", "VILLAGE_STRUCTURE_MOD", "disabled in profile", "PARTIALLY_COMPATIBLE", "", "Disabled in Optimized fps profile due to separate datapack crash noted in validation/village_generation/README.md."),
        ("amplified_nether", "Amplified Nether", "NETHER_TERRAIN_DATAPACK", "1.2.15", "GENERICALLY_COMPATIBLE", find_jar("amplified_nether"), "Nether-only; Tribes villages spawn in Overworld."),
    ]
    rows = []
    for mid, name, kind, ver, cls, jar, notes in entries:
        rows.append({
            "modId": mid,
            "name": name,
            "kind": kind,
            "version": ver,
            "classification": cls,
            "localJar": jar,
            "runnableInLiveMc": bool(jar) or mid == "minecraft_vanilla",
            "notes": notes,
        })
    return rows


def main() -> None:
    reg_blocks = extract_registered_tribes_blocks()
    code_refs = extract_code_references()
    templates = inspect_templates(reg_blocks, code_refs)

    # Save template_inventory.json & .csv
    (OUT_INV / "template_inventory.json").write_text(json.dumps(templates, indent=2), encoding="utf-8")
    csv_cols = [
        "templateId", "file", "culture", "name", "origin", "category",
        "width", "height", "depth", "nonAirBlocks", "uniqueBlockTypes",
        "doorCount", "inferredEntranceSide", "entityCount", "isActiveInWorldgen",
        "dependencies", "unregisteredTribesBlocks", "usedBy", "validationStatus"
    ]
    with (OUT_INV / "template_inventory.csv").open("w", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=csv_cols)
        w.writeheader()
        for t in templates:
            row = {k: t[k] for k in csv_cols}
            row["dependencies"] = "|".join(t["dependencies"])
            row["unregisteredTribesBlocks"] = "|".join(t["unregisteredTribesBlocks"])
            row["usedBy"] = "|".join(t["usedBy"])
            w.writerow(row)

    # Summary stats
    by_civ = Counter(t["culture"] for t in templates)
    by_origin = Counter(t["origin"] for t in templates)
    by_cat = Counter(t["category"] for t in templates)
    unreg = [t["templateId"] for t in templates if t["unregisteredTribesBlocks"]]
    inactive_hydrogen = [
        t["templateId"] for t in templates
        if t["origin"].startswith("hydrogen_") and not t["isActiveInWorldgen"]
    ]
    summary = {
        "totalTemplates": len(templates),
        "byCulture": dict(by_civ),
        "byOrigin": dict(by_origin),
        "byCategory": dict(by_cat),
        "activeInWorldgenCount": sum(1 for t in templates if t["isActiveInWorldgen"]),
        "compatCatalogCount": sum(1 for t in templates if t["origin"] == "compat_catalog_66"),
        "templatesWithUnregisteredTribesBlocks": unreg,
        "inactiveHydrogenTemplatesCount": len(inactive_hydrogen),
        "registeredTribesBlocksCount": len(reg_blocks),
    }
    (OUT_INV / "template_summary.json").write_text(json.dumps(summary, indent=2), encoding="utf-8")

    # Worldgen compatibility matrix
    wg_rows = build_worldgen_matrix()
    (OUT_WG / "worldgen_compatibility.json").write_text(json.dumps(wg_rows, indent=2), encoding="utf-8")
    with (OUT_WG / "worldgen_compatibility.csv").open("w", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=list(wg_rows[0].keys()))
        w.writeheader()
        w.writerows(wg_rows)

    print("INVENTORY SUMMARY:", json.dumps(summary, indent=2))


if __name__ == "__main__":
    main()
