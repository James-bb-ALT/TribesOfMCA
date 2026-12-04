"""Verify new Nordic/Pirate NBT revisions only change invalid Jigsaw orientations."""
from __future__ import annotations

from pathlib import Path
import hashlib
import json
import nbtlib

ROOT = Path(__file__).resolve().parents[1]
DATA = ROOT / "src/main/resources/data/tribesofmca/structures"
manifest = json.loads((ROOT / "docs/villages-2400.json").read_text(encoding="utf-8"))
valid_orientations = {
    "down_east", "down_north", "down_south", "down_west",
    "up_east", "up_north", "up_south", "up_west",
    "west_up", "east_up", "north_up", "south_up",
}


def template(identifier: str):
    return nbtlib.load(DATA / f"{identifier.split(':', 1)[1]}.nbt")


def connectors(data):
    result = []
    for block in data["blocks"]:
        state = data["palette"][int(block["state"])]
        if str(state["Name"]) != "minecraft:jigsaw" or "nbt" not in block:
            continue
        nbt = block["nbt"]
        result.append({
            "position": list(map(int, block["pos"])), "id": str(state["Name"]),
            "name": str(nbt["name"]), "target": str(nbt["target"]), "pool": str(nbt["pool"]),
            "final_state": str(nbt["final_state"]), "joint": str(nbt["joint"]),
        })
    return result


assert manifest["version"] == 2400
assert len(manifest["templates"]) == 28
total_fixes = 0
for row in manifest["templates"]:
    path = DATA / f"{row['id'].split(':', 1)[1]}.nbt"
    assert hashlib.sha256(path.read_bytes()).hexdigest() == row["sha256"], row["id"]
    current = template(row["id"])
    assert int(current["DataVersion"]) == 3465, row["id"]
    assert list(map(int, current["size"])) == row["size"], row["id"]
    total_fixes += row["orientation_fixes"]
    palette = current["palette"]
    observed_fixes = 0
    for state in palette:
        if str(state["Name"]) != "minecraft:jigsaw":
            continue
        orientation = str(state.get("Properties", {}).get("orientation", ""))
        assert orientation in valid_orientations, (row["id"], orientation)
        if orientation == "south_up":
            observed_fixes += 1
    assert observed_fixes == row["orientation_fixes"], row["id"]
    assert row["connectors"] == connectors(current), row["id"]

    source_id = row["id"].replace("/nordic/rev21_", "/nordic/rev20_").replace("/pirates/rev22_", "/pirates/rev21_")
    before = template(source_id)
    assert current["size"] == before["size"]
    assert current["entities"] == before["entities"]
    assert current["blocks"] == before["blocks"]
    assert len(current["palette"]) == len(before["palette"])
    for current_state, previous_state in zip(current["palette"], before["palette"]):
        if current_state.get("Properties", {}).get("orientation") != previous_state.get("Properties", {}).get("orientation"):
            assert str(current_state["Name"]) == str(previous_state["Name"]) == "minecraft:jigsaw"
            assert current_state["Properties"]["orientation"] == "south_up"
            current_state["Properties"]["orientation"] = previous_state["Properties"]["orientation"]
    assert current["palette"] == before["palette"], row["id"]

assert total_fixes == 25, total_fixes
print(f"PASS {len(manifest['templates'])} revised templates; {total_fixes} Jigsaw orientations fixed; interiors, entities, block geometry and prior revisions preserved")
