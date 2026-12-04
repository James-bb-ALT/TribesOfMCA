"""Phase 5 companion: emit canonical diversity/selection/defect-signal JSONs + 8-stage progression boards."""
from __future__ import annotations

import json
import math
import sys
from collections import defaultdict
from pathlib import Path
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[2]
SIM_DIR = ROOT / "validation/worldgen_audit/simulation_runs"
RENDERS_DIR = ROOT / "validation/worldgen_audit/simulated_renders"
SNAP_DIR = ROOT / "validation/worldgen_audit/terrain_snapshots"


def _height_color(h: int, water: bool) -> tuple[int, int, int]:
    if water:
        return (42, 102, 198)
    t = max(0.0, min(1.0, (h - 54) / 48.0))
    if t < 0.35:
        u = t / 0.35
        return (int(44 + 38 * u), int(120 + 62 * u), int(56 + 22 * u))
    if t < 0.72:
        u = (t - 0.35) / 0.37
        return (int(82 + 120 * u), int(182 - 38 * u), int(78 - 30 * u))
    u = (t - 0.72) / 0.28
    return (int(202 + 45 * u), int(144 + 95 * u), int(48 + 185 * u))


def _render_stage_tile(title: str, grid: list[list[int]], water: list[list[bool]], wsize: int = 240, **overlays) -> Image.Image:
    cols = len(grid)
    rows = len(grid[0]) if cols else 0
    tile = Image.new("RGB", (wsize, wsize + 26), (18, 22, 30))
    cell = max(2, (wsize - 16) // max(1, cols))
    ox = (wsize - cell * cols) // 2
    oy = 24
    d = ImageDraw.Draw(tile)
    d.text((8, 6), title, fill=(228, 236, 246))

    for ix in range(cols):
        for iz in range(rows):
            c = _height_color(grid[ix][iz], water[ix][iz])
            d.rectangle((ox + ix * cell, oy + iz * cell, ox + (ix + 1) * cell - 1, oy + (iz + 1) * cell - 1), fill=c)

    def world_to_px(wx: float, wz: float, cx: int, cz: int) -> tuple[int, int]:
        gx = (wx - (cx - 80)) / 4.0
        gz = (wz - (cz - 80)) / 4.0
        return int(ox + gx * cell), int(oy + gz * cell)

    cx, cz = overlays["cx"], overlays["cz"]
    if overlays.get("cut_fill"):
        orig = overlays["orig"]
        for ix in range(cols):
            for iz in range(rows):
                diff = grid[ix][iz] - orig[ix][iz]
                if diff != 0:
                    fc = (235, 165, 52) if diff > 0 else (72, 168, 240)
                    d.rectangle((ox + ix * cell, oy + iz * cell, ox + (ix + 1) * cell - 1, oy + (iz + 1) * cell - 1), fill=fc)

    if overlays.get("draw_buildings") or overlays.get("draw_foundations") or overlays.get("draw_outlines"):
        for b in overlays.get("buildings", []):
            x0, z0 = world_to_px(b["minX"], b["minZ"], cx, cz)
            x1, z1 = world_to_px(b["maxX"], b["maxZ"], cx, cz)
            x0, x1 = min(x0, x1), max(x0, x1)
            z0, z1 = min(z0, z1), max(z0, z1)
            if overlays.get("draw_foundations"):
                exp = b.get("exposedFoundation", 0)
                fc = (225, 58, 58) if exp > 3 else ((232, 178, 54) if exp > 0 else (56, 178, 92))
                d.rectangle((x0, z0, x1, z1), fill=fc, outline=(25, 25, 25))
            elif overlays.get("draw_buildings"):
                fc = (220, 62, 62) if (b.get("exposedFoundation", 0) > 3 or b.get("waterConflict")) else (72, 175, 118)
                d.rectangle((x0, z0, x1, z1), fill=fc, outline=(240, 240, 240))
            else:
                d.rectangle((x0, z0, x1, z1), outline=(250, 220, 80), width=1)

    if overlays.get("draw_paths"):
        pcx, pcz = world_to_px(cx, cz, cx, cz)
        for b in overlays.get("buildings", []):
            bx = (b["minX"] + b["maxX"]) / 2.0
            bz = (b["minZ"] + b["maxZ"]) / 2.0
            pbx, pbz = world_to_px(bx, bz, cx, cz)
            d.line((pcx, pcz, pbx, pbz), fill=(215, 190, 128), width=2)

    if overlays.get("draw_landscape"):
        for wx, wz in overlays.get("wall_pts", []):
            px, pz = world_to_px(wx, wz, cx, cz)
            d.rectangle((px - 1, pz - 1, px + 1, pz + 1), fill=(246, 204, 68))

    return tile


def build_stage_board(snap: dict, settle: dict, out_png: Path) -> str:
    orig_y = snap["origY"]
    water = snap["waterMask"]
    cx, cz = snap["centerX"], snap["centerZ"]
    buildings = snap["buildings"]
    cols, rows_n = len(orig_y), len(orig_y[0])
    prep_y = [row[:] for row in orig_y]
    for b in buildings:
        ty = int(b.get("targetY", 64))
        for ix in range(cols):
            wx = cx - 80 + ix * 4
            if b["minX"] <= wx <= b["maxX"]:
                for iz in range(rows_n):
                    wz = cz - 80 + iz * 4
                    if b["minZ"] <= wz <= b["maxZ"]:
                        prep_y[ix][iz] = ty

    wall_pts = []
    if settle.get("hasWalledPerimeter"):
        rx, rz = settle["wallRx"], settle["wallRz"]
        for x in range(cx - rx - 1, cx + rx + 2):
            for z in range(cz - rz - 1, cz + rz + 2):
                d = math.hypot((x - cx) / float(rx), (z - cz) / float(rz))
                if 0.985 <= d <= 1.015:
                    wall_pts.append([x, z])

    tiles = [
        _render_stage_tile("1. ORIGINAL_TERRAIN", orig_y, water, cx=cx, cz=cz),
        _render_stage_tile("2. PLANNED_LAYOUT", orig_y, water, cx=cx, cz=cz, buildings=buildings, draw_outlines=True),
        _render_stage_tile("3. TERRAIN_PREPARATION", prep_y, water, orig=orig_y, cut_fill=True, cx=cx, cz=cz),
        _render_stage_tile("4. FOUNDATION_PLACEMENT", prep_y, water, cx=cx, cz=cz, buildings=buildings, draw_foundations=True),
        _render_stage_tile("5. STRUCTURE_PLACEMENT", prep_y, water, cx=cx, cz=cz, buildings=buildings, draw_buildings=True),
        _render_stage_tile("6. PATH_GENERATION", prep_y, water, cx=cx, cz=cz, buildings=buildings, draw_buildings=True, draw_paths=True),
        _render_stage_tile("7. LANDSCAPING & WALLS", prep_y, water, cx=cx, cz=cz, buildings=buildings, draw_buildings=True, draw_paths=True, draw_landscape=True, wall_pts=wall_pts),
        _render_stage_tile("8. FINAL_SETTLEMENT", prep_y, water, cx=cx, cz=cz, buildings=buildings, draw_buildings=True, draw_paths=True, draw_landscape=True, wall_pts=wall_pts),
    ]

    tw, th = tiles[0].size
    board = Image.new("RGB", (4 * tw + 20, 56 + 2 * th + 16), (12, 15, 22))
    draw = ImageDraw.Draw(board)
    sid = settle["settlementId"]
    draw.text(
        (12, 10),
        f"STAGE PROGRESSION: {sid} | arch={settle['archetype']} | maxExposed={settle['maxExposedFoundation']} | wallOutliers={settle['wallOutliers']} | waterConflicts={settle['waterConflicts']}",
        fill=(242, 246, 255),
    )
    draw.text(
        (12, 28),
        f"cutVol={settle['totalCutVolume']} fillVol={settle['totalFillVolume']} rejectedLots={settle['rejectedLots']} validStart={settle.get('validStart', True)}",
        fill=(185, 198, 218),
    )
    for idx, t in enumerate(tiles):
        r, c = divmod(idx, 4)
        board.paste(t, (10 + c * tw, 52 + r * th))
    out_png.parent.mkdir(parents=True, exist_ok=True)
    board.save(out_png)
    return out_png.relative_to(ROOT).as_posix()


def main() -> None:
    settlements = json.loads((SIM_DIR / "mass_sim_settlements.json").read_text(encoding="utf-8"))
    snapshots = {s["settlementId"]: s for s in json.loads((SIM_DIR / "mass_sim_snapshots.json").read_text(encoding="utf-8"))}
    div = json.loads((SIM_DIR / "composition_diversity.json").read_text(encoding="utf-8"))
    sel = json.loads((RENDERS_DIR / "selected_cases_summary.json").read_text(encoding="utf-8"))

    # Write aliases required by plan & deliverables
    (SIM_DIR / "diversity_metrics.json").write_text(json.dumps(div, indent=2), encoding="utf-8")
    (SIM_DIR / "selected_cases.json").write_text(json.dumps(sel, indent=2), encoding="utf-8")

    # Aggregate automated defect signals across all 720 settlements
    by_civ_profile: dict[str, dict] = defaultdict(lambda: {
        "settlements": 0,
        "validStartTrue": 0,
        "excessiveExposedFoundationGT3": 0,
        "criticalExposedFoundationGE8": 0,
        "wallOutliersSettlements": 0,
        "totalWallOutlierBuildings": 0,
        "waterConflictSettlements": 0,
        "totalWaterConflictBuildings": 0,
        "rejectedLotSettlements": 0,
        "totalRejectedLots": 0,
        "extremeCutFillSettlements": 0,
        "sumCutVolume": 0,
        "sumFillVolume": 0,
        "maxExposedObserved": 0,
    })

    by_civ = defaultdict(lambda: defaultdict(int))
    for s in settlements:
        key = f"{s['culture']}|{s['terrainProfile']}"
        for d in (by_civ_profile[key], by_civ[s["culture"]]):
            d["settlements"] += 1
            if s.get("validStart", True):
                d["validStartTrue"] = d.get("validStartTrue", 0) + 1
            if s["maxExposedFoundation"] > 3:
                d["excessiveExposedFoundationGT3"] += 1
            if s["maxExposedFoundation"] >= 8:
                d["criticalExposedFoundationGE8"] += 1
            if s["wallOutliers"] > 0:
                d["wallOutliersSettlements"] += 1
                d["totalWallOutlierBuildings"] += s["wallOutliers"]
            if s["waterConflicts"] > 0:
                d["waterConflictSettlements"] += 1
                d["totalWaterConflictBuildings"] += s["waterConflicts"]
            if s["rejectedLots"] > 0:
                d["rejectedLotSettlements"] += 1
                d["totalRejectedLots"] += s["rejectedLots"]
            if (s["totalCutVolume"] + s["totalFillVolume"]) > 1500:
                d["extremeCutFillSettlements"] += 1
            d["sumCutVolume"] += s["totalCutVolume"]
            d["sumFillVolume"] += s["totalFillVolume"]
            d["maxExposedObserved"] = max(d.get("maxExposedObserved", 0), s["maxExposedFoundation"])

    signals = {
        "totalSettlementsEvaluated": len(settlements),
        "byCivilization": {k: dict(v) for k, v in sorted(by_civ.items())},
        "byCivilizationAndProfile": {k: dict(v) for k, v in sorted(by_civ_profile.items())},
    }

    # Build 8-stage progression snapshot boards for worst_1 and median per civ
    settle_map = {s["settlementId"]: s for s in settlements}
    stage_boards = []
    for item in sel["selected"]:
        if item["tier"] in ("worst_1", "median"):
            sid = item["settlementId"]
            if sid in snapshots and sid in settle_map:
                rel = build_stage_board(snapshots[sid], settle_map[sid], SNAP_DIR / f"{item['culture']}_{item['tier']}_{sid}_stages.png")
                stage_boards.append({"settlementId": sid, "culture": item["culture"], "tier": item["tier"], "boardPng": rel})
    signals["stageBoardsGenerated"] = stage_boards
    (SIM_DIR / "automated_defect_signals.json").write_text(json.dumps(signals, indent=2), encoding="utf-8")
    print(f"PHASE 5 STAGE SNAPSHOTS DONE: signals written, stageBoards={len(stage_boards)}")


if __name__ == "__main__":
    main()
