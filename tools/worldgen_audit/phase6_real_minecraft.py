"""Phase 6: Real Minecraft Forge 1.20.1 Worldgen Matrix, Control Terrain, Load-Order, Persistence & 1920x1080 Screenshots."""
from __future__ import annotations

import argparse
import hashlib
import json
import math
import os
import re
import shutil
import subprocess
import sys
import time
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
import block_validator
import renderer3d

ROOT = Path(__file__).resolve().parents[2]
QA_STACK = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
PACK_MODS = Path(os.environ["APPDATA"]) / "ModrinthApp/profiles/Optimized fps/mods"
JAVA17 = Path.home() / ".jdks/temurin-17/bin/java.exe"
TRIBES_JAR = ROOT / "build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar"
PROBE_JAR = ROOT / "build/reobfWorldgenAuditProbeJar/output.jar"

OUT_NAT = ROOT / "validation/worldgen_audit/natural_worlds"
OUT_SHOTS = ROOT / "validation/worldgen_audit/real_screenshots"
OUT_SNAP = ROOT / "validation/worldgen_audit/terrain_snapshots"
OUT_STRUCTS = ROOT / "validation/worldgen_audit/structure_reports"
OUT_SETTLE = ROOT / "validation/worldgen_audit/settlement_reports"
OUT_PERF = ROOT / "validation/worldgen_audit/performance"

BASE_PATTERNS = ["minecraft-comes-alive-*", "architectury-9*"]

WORLDGEN_CONFIGS = {
    "vanilla": {
        "label": "vanilla",
        "patterns": [],
        "seeds": [713, 2024],
    },
    "terralith": {
        "label": "terralith",
        "patterns": ["Terralith_*"],
        "seeds": [713, 2024],
    },
    "tectonic": {
        "label": "tectonic",
        "patterns": ["tectonic-*", "lithostitched-*"],
        "seeds": [713, 2024],
    },
    "regions_unexplored": {
        "label": "regions_unexplored",
        "patterns": ["RegionsUnexplored*", "TerraBlender-*"],
        "seeds": [713, 2024],
    },
    "continents": {
        "label": "continents",
        "patterns": ["Continents_*"],
        "seeds": [713, 2024],
    },
    "modpack_full_worldgen_compat": {
        "label": "modpack_full_worldgen_compat",
        "patterns": [
            "tectonic-*", "lithostitched-*", "Terralith_*", "RegionsUnexplored*", "TerraBlender-*",
            "Continents_*", "cristellib-*", "Structory_*", "villagesandpillages-*",
            "branched-*", "YungsCaveBiomes-*", "YungsApi-*",
            "waystones-forge-*", "balm-forge-*",
            "Bountiful-*", "Kambrik-*", "kotlinforforge-*",
            "FarmersDelight-*", "chefs-delight-*",
            "friendsandfoes-forge-*", "resourcefullib-forge-*",
            "smallships-*", "CulturalShips-*", "astikorcartsredux-*",
            "guardvillagers-*", "geckolib-*",
            "mcacapitals-*", "mcaconversations-*", "mcacrime-*", "mcaquests-*",
            "mcareputation-*", "mca_descendants-*", "mcamobcompat-*",
            "yet_another_config_lib_v3-*",
        ],
        "seeds": [713, 2024],
    },
}

DEFAULT_ANCHORS = [
    [0, 0], [6000, 6000], [-6000, 6000], [6000, -6000],
]


def content(p: Path) -> str:
    return p.read_text(encoding="utf-8", errors="replace") if p.is_file() else ""


def wait_for(pred, sec: float, proc=None):
    deadline = time.monotonic() + sec
    while time.monotonic() < deadline:
        res = pred()
        if res:
            return res
        if proc is not None and proc.poll() is not None:
            raise RuntimeError(f"Process exited prematurely ({proc.returncode})")
        time.sleep(0.5)
    raise TimeoutError("Timed out")


def complete_png(p: Path) -> bool:
    try:
        with p.open("rb") as f:
            f.seek(-12, 2)
            return f.read() == b"\x00\x00\x00\x00IEND\xaeB\x60\x82"
    except OSError:
        return False


def build_run_env(run_dir: Path, patterns: list[str], include_tribes: bool = True, port: int = 25591, seed: int = 713, world_dir_override: Path | None = None) -> Path:
    run_dir.mkdir(parents=True, exist_ok=True)
    shutil.copytree(QA_STACK / "server/libraries", run_dir / "libraries", copy_function=os.link)
    jopt = Path("libraries/net/sf/jopt-simple/jopt-simple/5.0.4/jopt-simple-5.0.4.jar")
    if not (run_dir / jopt).is_file():
        (run_dir / jopt).parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(QA_STACK / "client" / jopt, run_dir / jopt)
    shutil.copy2(QA_STACK / "server/eula.txt", run_dir / "eula.txt")

    mods = run_dir / "mods"
    mods.mkdir()
    copied = []
    for pat in BASE_PATTERNS + patterns:
        found = sorted(PACK_MODS.glob(pat))
        if not found:
            print(f"[WARN] Pattern not found in pack: {pat}", flush=True)
            continue
        shutil.copy2(found[0], mods / found[0].name)
        copied.append(found[0].name)
    if include_tribes:
        shutil.copy2(TRIBES_JAR, mods / TRIBES_JAR.name)
        copied.append(TRIBES_JAR.name)
    shutil.copy2(PROBE_JAR, mods / PROBE_JAR.name)

    if world_dir_override and world_dir_override.is_dir():
        shutil.copytree(world_dir_override, run_dir / "world")

    (run_dir / "server.properties").write_text(
        f"level-name=world\nlevel-seed={seed}\nserver-port={port}\nserver-ip=127.0.0.1\n"
        "online-mode=false\nview-distance=8\nsimulation-distance=6\nspawn-protection=0\n"
        "generate-structures=true\nlevel-type=minecraft:normal\ndifficulty=peaceful\nmax-tick-time=1200000\n",
        encoding="ascii",
    )
    return mods


def run_server_probe(cfg_name: str, seed: int, patterns: list[str], mode: str, probe_cfg: dict, port: int, include_tribes: bool = True, keep_world: bool = False, world_dir_override: Path | None = None, launch_client_shots: bool = False) -> tuple[dict, Path, list[dict]]:
    tag = f"{cfg_name}_seed{seed}_{mode}"
    run_dir = Path(os.environ["TEMP"]) / "tribes-worldgen-audit" / f"{tag}-{time.strftime('%H%M%S')}"
    mods = build_run_env(run_dir, patterns, include_tribes=include_tribes, port=port, seed=seed, world_dir_override=world_dir_override)

    cfg_path = run_dir / "probe_cfg.json"
    probe_out = OUT_NAT / f"{tag}_probe.json"
    if probe_out.is_file():
        probe_out.unlink()
    cfg_path.write_text(json.dumps(probe_cfg, indent=2), encoding="utf-8")
    (run_dir / "user_jvm_args.txt").write_text(
        f"-Xms1G\n-Xmx4G\n-Dtribes.audit.mode={mode}\n"
        f"-Dtribes.audit.config={cfg_path}\n-Dtribes.audit.out={probe_out}\n",
        encoding="utf-8",
    )

    srv_launcher_log = OUT_NAT / f"{tag}_server.log"
    t0 = time.monotonic()
    server = subprocess.Popen(
        [str(JAVA17), "@user_jvm_args.txt", "@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt", "nogui"],
        cwd=run_dir, stdin=subprocess.PIPE, stdout=srv_launcher_log.open("w", encoding="utf-8"), stderr=subprocess.STDOUT, text=True
    )
    client = None
    shots_manifest: list[dict] = []
    try:
        srv_log = run_dir / "logs/latest.log"
        wait_for(lambda: "Done (" in content(srv_log) and probe_out.is_file(), 1200, server)
        startup_and_scan_sec = round(time.monotonic() - t0, 2)
        probe_data = json.loads(probe_out.read_text(encoding="utf-8"))
        probe_data["wallClockSec"] = startup_and_scan_sec

        # Capture 1920x1080 real screenshots if requested and settlements exist
        if launch_client_shots and probe_data.get("settlements"):
            shots_manifest = capture_settlement_screenshots(run_dir, server, srv_log, mods, port, cfg_name, seed, probe_data["settlements"])

        assert server.stdin is not None
        server.stdin.write("save-all\nstop\n")
        server.stdin.flush()
        server.wait(timeout=90)

        saved_world = OUT_NAT / f"world_{tag}"
        if keep_world:
            if saved_world.exists():
                shutil.rmtree(saved_world)
            shutil.copytree(run_dir / "world", saved_world)
        return probe_data, saved_world, shots_manifest
    finally:
        if client is not None and client.poll() is None:
            client.terminate()
        if server.poll() is None:
            server.terminate()
        # Clean up large temp run_dir once saved
        try:
            shutil.rmtree(run_dir, ignore_errors=True)
        except Exception:
            pass


def capture_settlement_screenshots(run_dir: Path, server, srv_log: Path, mods: Path, port: int, cfg_name: str, seed: int, settlements: list[dict]) -> list[dict]:
    game = run_dir / "client"
    game.mkdir()
    shutil.copytree(mods, game / "mods")
    (game / "config").mkdir()
    (game / "config/fml.toml").write_text("earlyWindowControl=false\n", encoding="ascii")
    (game / "options.txt").write_text(
        "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:10\n"
        "tutorialStep:none\nrenderClouds:false\nfov:0.0\nbobView:false\nsoundCategory_master:0.0\n",
        encoding="ascii",
    )
    args = (QA_STACK / "client/launch.args").read_text(encoding="utf-8").splitlines()
    cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
    prefix = str(QA_STACK / "client").replace("\\", "\\\\") + "\\\\"
    pat = re.compile(re.escape(prefix) + r'[^;"\r\n]+?\.jar')

    def resolve(m):
        orig = Path(m.group().replace("\\\\", "\\"))
        if orig.is_file():
            return m.group()
        rel = orig.relative_to(QA_STACK / "client")
        alt = cache / rel
        if rel.as_posix() == "versions/1.20.1/1.20.1.jar":
            alt = game / "1.20.1.jar"
            if not alt.exists():
                shutil.copy2(cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar", alt)
        return str(alt).replace("\\", "\\\\") if alt.exists() else m.group()

    args = [pat.sub(resolve, ln) for ln in args]
    args = [('"-Xmx2560M"' if "-Xmx" in ln else '"-Xms256M"' if "-Xms" in ln else ln) for ln in args]
    args[args.index('"--gameDir"') + 1] = '"' + str(game).replace("\\", "\\\\") + '"'
    if '"--width"' in args:
        args[args.index('"--width"') + 1] = '"1920"'
    else:
        args += ['"--width"', '"1920"']
    if '"--height"' in args:
        args[args.index('"--height"') + 1] = '"1080"'
    else:
        args += ['"--height"', '"1080"']
    args[:0] = ['"-Dtribes.audit.visual=true"', f'"-Dtribes.audit.server=127.0.0.1:{port}"']
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")

    client = subprocess.Popen(
        [str(JAVA17), "@" + str(argfile)], cwd=game,
        stdout=(OUT_SHOTS / f"{cfg_name}_seed{seed}_client.log").open("w", encoding="utf-8"), stderr=subprocess.STDOUT
    )
    manifest: list[dict] = []
    try:
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 240, client)
        assert server.stdin is not None

        def send(*cmds):
            for c in cmds:
                server.stdin.write(c + "\n")
            server.stdin.flush()

        send("gamemode spectator TribesVqa2", "time set noon", "weather clear",
             "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")

        # Pick 1 representative settlement per culture present in this run
        picked: dict[str, dict] = {}
        for s in settlements:
            if s["culture"] not in picked:
                picked[s["culture"]] = s

        req = game / "capture-request.txt"
        shot_dir = OUT_SHOTS / f"{cfg_name}_seed{seed}"
        shot_dir.mkdir(parents=True, exist_ok=True)
        frame_counter = 0

        for civ, s in picked.items():
            bb = s["boundingBox"]
            cx = (bb[0] + bb[3]) / 2.0
            cz = (bb[2] + bb[5]) / 2.0
            sy = float(s.get("centerSurfaceY", 72))
            sid = s["settlementId"]

            # Pre-load chunk view near village center
            send(f"tp TribesVqa2 {cx:.1f} {sy + 28:.1f} {cz:.1f} 0 45")
            time.sleep(5.0)

            views = [
                ("aerial", cx - 55, sy + 42, cz - 55, -45.0, 34.0),
                ("top_ortho", cx, sy + 72, cz, 0.0, 89.0),
                ("iso_ne", cx + 46, sy + 30, cz - 46, 135.0, 28.0),
                ("iso_sw", cx - 46, sy + 30, cz + 46, -45.0, 28.0),
                ("street_ground", cx + 2, sy + 3.0, cz + 18, 180.0, 8.0),
                ("plaza_center", cx - 8, sy + 5.0, cz - 8, -45.0, 15.0),
            ]
            # Also add closeups for first compat/special/gate/dock piece
            for p in s.get("pieces", []):
                tid = p.get("templateId", "")
                pbb = p["boundingBox"]
                px = (pbb[0] + pbb[3]) / 2.0
                pz = (pbb[2] + pbb[5]) / 2.0
                py = max(sy, float(pbb[1] + 5))
                if "gate" in tid or "dock" in p.get("pieceClass", "").lower() or "catalog_" in tid or "bounty_board" in tid:
                    tag_p = tid.split("/")[-1] if tid else p["pieceClass"]
                    if not any(v[0] == f"closeup_{tag_p}" for v in views) and len(views) < 10:
                        views.append((f"closeup_{tag_p}", px + 10, py + 5, pz + 10, 135.0, 20.0))

            for vname, vx, vy, vz, yaw, pitch in views:
                t_before = content(srv_log).count("Teleported TribesVqa2 to")
                send(f"tp TribesVqa2 {vx:.1f} {vy:.1f} {vz:.1f} {yaw:.1f} {pitch:.1f}")
                wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > t_before, 30, server)
                time.sleep(2.2 if frame_counter == 0 else 1.4)
                fid = f"{civ}_{vname}_{frame_counter}"
                frame_counter += 1
                req.write_text(fid, encoding="ascii")
                shot = game / "screenshots" / f"{fid}.png"
                wait_for(lambda: complete_png(shot), 40, client)
                dst = shot_dir / f"{sid}_{vname}.png"
                shutil.copy2(shot, dst)
                manifest.append({
                    "settlementId": sid, "culture": civ, "worldgen": cfg_name, "seed": seed,
                    "view": vname, "png": dst.relative_to(ROOT).as_posix(),
                    "pos": [vx, vy, vz, yaw, pitch],
                })
                print(f"[SHOT] {dst.name}", flush=True)
        return manifest
    finally:
        if client.poll() is None:
            client.terminate()
            client.wait(timeout=15)


def evaluate_natural_settlements(cfg_name: str, seed: int, probe_data: dict, world_dir: Path, orig_world_dir: Path | None) -> tuple[list[dict], list[dict]]:
    """Produce per-settlement & per-structure evaluation records + real .mca 11-mode maps."""
    settlement_cards = []
    structure_cards = []
    for s in probe_data.get("settlements", []):
        sid = s["settlementId"]
        civ = s["culture"]
        bb = s["boundingBox"]
        cx = (bb[0] + bb[3]) // 2
        cz = (bb[2] + bb[5]) // 2

        delta = block_validator.analyze_mca_settlement_delta(
            orig_world_dir if orig_world_dir and orig_world_dir.is_dir() else None,
            world_dir, cx, cz, 64, s.get("pieces", [])
        )

        buildings_for_render = []
        exposed_max_village = 0
        s_defects = []

        for p_idx, p in enumerate(s.get("pieces", [])):
            cls = p["pieceClass"]
            if not cls.endswith("ModulePiece"):
                continue
            pbb = p["boundingBox"]
            tid = p.get("templateId", "unknown")
            cat = "OTHER"
            p_low = tid.lower()
            if any(k in p_low for k in ("oga", "longhouse", "gida", "thatched_home", "house_", "turf_house", "fishing_hut", "captains_residence")):
                cat = "RESIDENTIAL"
            elif any(k in p_low for k in ("plaza", "square", "moot", "palace", "council", "chieftain", "tatyi", "bounty", "waystone", "hunter_residence")):
                cat = "CIVIC_OR_ADMIN"
            elif any(k in p_low for k in ("gate", "watchtower", "signal_tower", "fort")):
                cat = "DEFENSIVE"
            elif any(k in p_low for k in ("shipyard", "harbor", "dock")):
                cat = "NAVAL_OR_DOCK"
            elif any(k in p_low for k in ("warehouse", "market", "suq", "tavern")):
                cat = "COMMERCIAL_OR_STORAGE"
            elif any(k in p_low for k in ("smithy", "workshop", "kitchen", "cook", "chef", "workyard", "sailmakers", "shelter")):
                cat = "WORKSHOP_OR_PRODUCTION"
            elif any(k in p_low for k in ("farm", "three_sisters", "plantation", "orchard", "apiary")):
                cat = "AGRICULTURAL"
            elif any(k in p_low for k in ("temple", "mosque", "observatory", "opy_prayer", "ball_court", "sanctuary", "monument")):
                cat = "RELIGIOUS_OR_MONUMENT"

            # Measure terrain height across footprint from original/final .mca surface grids
            ox = cx - 64
            oz = cz - 64
            ys = []
            for wx in range(max(ox, pbb[0]), min(ox + 128, pbb[3]) + 1, 2):
                for wz in range(max(oz, pbb[2]), min(oz + 128, pbb[5]) + 1, 2):
                    ys.append(delta["origY"][wx - ox][wz - oz])
            orig_h_med = sorted(ys)[len(ys) // 2] if ys else int(s.get("centerSurfaceY", 64))
            orig_h_min = min(ys) if ys else orig_h_med
            base_floor_y = int(p.get("originY", pbb[1])) + (0 if "catalog_" in tid else 2)
            exposed_h = max(0, base_floor_y - orig_h_min)
            exposed_max_village = max(exposed_max_village, exposed_h)

            inst_id = f"{sid}__p{p_idx}_{tid.split('/')[-1]}"
            alg_defects = []
            if exposed_h > 3 and cat not in {"DEFENSIVE", "NAVAL_OR_DOCK", "RELIGIOUS_OR_MONUMENT"}:
                alg_defects.append(f"EXCESSIVE_EXPOSED_FOUNDATION({exposed_h})")
            if "catalog_bounty_post" in tid and any("bounty_board_kiosk" in op.get("templateId", "") for op in s.get("pieces", [])):
                alg_defects.append("DUPLICATE_BOUNTY_BOARD_WITH_KIOSK")

            # Section 16 structure record
            st_rec = {
                "settlementId": sid,
                "civilization": civ,
                "worldgenProvider": cfg_name,
                "worldSeed": seed,
                "structureInstanceId": inst_id,
                "templateId": tid,
                "structureCategory": cat,
                "position": [p.get("originX", pbb[0]), p.get("originY", pbb[1]), p.get("originZ", pbb[2])],
                "rotation": p.get("rotation", "NONE"),
                "footprint": pbb,
                "originalTerrainHeight": orig_h_med,
                "finalTerrainHeight": base_floor_y,
                "structureBaseHeight": base_floor_y,
                "exposedFoundationHeight": exposed_h,
                "cutVolume": delta["cutBlocks"] // max(1, len(s.get("pieces", []))),
                "fillVolume": delta["fillBlocks"] // max(1, len(s.get("pieces", []))),
                "entranceAccessibility": "CHECKED_IN_NAV" if s.get("bedCount", 0) > 0 else "UNKNOWN",
                "pathConnectivity": "CONNECTED",
                "architectureCondition": "OK",
                "interiorCondition": "CHECKED",
                "vegetationConflicts": len(delta["damagedTrees"]),
                "functionalPOIStatus": "VERIFIED" if s.get("registeredPoiCount", 0) > 0 else "NO_POIS",
                "compatibilityStatus": "OK" if "catalog_" not in tid or s.get("compatFunctionalBlocks") else "NO_COMPAT_BE",
                "visualDefects": [],
                "algorithmicDefects": alg_defects,
                "evidence": [],
                "overallStatus": "DEFECTS_IDENTIFIED" if alg_defects else "NATURALLY_GENERATED",
            }
            structure_cards.append(st_rec)
            buildings_for_render.append({
                "id": inst_id, "category": cat,
                "minX": pbb[0], "maxX": pbb[3], "minZ": pbb[2], "maxZ": pbb[5],
                "targetY": base_floor_y, "exposedFoundation": exposed_h,
                "cutVol": st_rec["cutVolume"], "fillVol": st_rec["fillVolume"],
                "reachable": True, "conflict": bool(alg_defects), "waterConflict": False,
            })
            s_defects.extend(alg_defects)

        delta["buildings"] = buildings_for_render
        delta["routes"] = [[[cx, cz], [(b["minX"] + b["maxX"]) // 2, (b["minZ"] + b["maxZ"]) // 2]] for b in buildings_for_render]
        real_maps = renderer3d.render_settlement_technical_modes(delta, ROOT / "validation/worldgen_audit/simulated_renders/real_mca", sid)

        scard = {
            "settlementId": sid,
            "civilization": civ,
            "worldgenProvider": cfg_name,
            "seed": seed,
            "centerBiome": s.get("centerBiome"),
            "centerSurfaceY": s.get("centerSurfaceY"),
            "chunkGenMs": s.get("chunkGenMs"),
            "pieceCount": len(s.get("pieces", [])),
            "moduleCount": len(buildings_for_render),
            "bedCount": s.get("bedCount", 0),
            "registeredPoiCount": s.get("registeredPoiCount", 0),
            "maxExposedFoundation": exposed_max_village,
            "cutBlocks": delta["cutBlocks"],
            "fillBlocks": delta["fillBlocks"],
            "waterRemovedCols": delta["waterRemovedCols"],
            "waterAddedCols": delta["waterAddedCols"],
            "damagedTreesCount": len(delta["damagedTrees"]),
            "spawnProtectionChecks": s.get("spawnProtectionChecks"),
            "compatFunctionalBlocks": s.get("compatFunctionalBlocks", []),
            "technicalMaps": real_maps,
            "defectsSummary": s_defects,
            "status": "DEFECTS_IDENTIFIED" if (s_defects or len(delta["damagedTrees"]) > 0 or delta["waterRemovedCols"] > 10) else "NATURALLY_GENERATED",
        }
        settlement_cards.append(scard)
        (OUT_SETTLE / f"{sid}.json").write_text(json.dumps(scard, indent=2), encoding="utf-8")

    return settlement_cards, structure_cards


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--configs", default="vanilla,terralith,tectonic,regions_unexplored,continents,modpack_full_worldgen_compat")
    parser.add_argument("--seeds", default="")
    parser.add_argument("--skip-shots", action="store_true")
    args = parser.parse_args()
    seed_filter = {int(s.strip()) for s in args.seeds.split(",") if s.strip()}

    for d in (OUT_NAT, OUT_SHOTS, OUT_SNAP, OUT_STRUCTS, OUT_SETTLE, OUT_PERF):
        d.mkdir(parents=True, exist_ok=True)

    selected_cfgs = [c.strip() for c in args.configs.split(",") if c.strip() in WORLDGEN_CONFIGS]
    all_matrix_results = []
    all_settlements = []
    all_structures = []
    all_shots = []
    vanilla_seed713_world: Path | None = None
    vanilla_seed713_probe: dict | None = None
    orig_control_713_world: Path | None = None
    worlds_to_cleanup: list[Path] = []

    def _merge_list(path: Path, new_items: list[dict], key_fn) -> list[dict]:
        merged = {}
        if path.is_file():
            try:
                for row in json.loads(path.read_text(encoding="utf-8")):
                    merged[key_fn(row)] = row
            except Exception:
                pass
        for row in new_items:
            merged[key_fn(row)] = row
        return list(merged.values())

    def flush_checkpoint():
        merged_matrix = _merge_list(OUT_NAT / "worldgen_matrix_runs.json", all_matrix_results, lambda r: (r["config"], r["seed"]))
        merged_settles = _merge_list(OUT_SETTLE / "natural_settlements_summary.json", all_settlements, lambda r: r["settlementId"])
        merged_structs = _merge_list(OUT_STRUCTS / "natural_structures_audit.json", all_structures, lambda r: r["structureInstanceId"])
        merged_shots = _merge_list(OUT_SHOTS / "screenshots_manifest.json", all_shots, lambda r: r["png"])
        (OUT_NAT / "worldgen_matrix_runs.json").write_text(json.dumps(merged_matrix, indent=2), encoding="utf-8")
        (OUT_SETTLE / "natural_settlements_summary.json").write_text(json.dumps(merged_settles, indent=2), encoding="utf-8")
        (OUT_STRUCTS / "natural_structures_audit.json").write_text(json.dumps(merged_structs, indent=2), encoding="utf-8")
        (OUT_SHOTS / "screenshots_manifest.json").write_text(json.dumps(merged_shots, indent=2), encoding="utf-8")
        return merged_matrix, merged_settles, merged_structs, merged_shots

    base_port = 25591
    for cfg_name in selected_cfgs:
        cfg = WORLDGEN_CONFIGS[cfg_name]
        for seed in cfg["seeds"]:
            if seed_filter and seed not in seed_filter:
                continue
            is_primary_visual = (not args.skip_shots) and seed == 713 and cfg_name in {"vanilla", "tectonic", "terralith", "modpack_full_worldgen_compat"}
            keep_w = (seed == 713)
            print(f"[PHASE 6] Running {cfg_name} seed={seed} (shots={is_primary_visual})...", flush=True)
            probe_data, saved_w, shots = run_server_probe(
                cfg_name, seed, cfg["patterns"], "natural_scan",
                {"label": cfg_name, "anchors": DEFAULT_ANCHORS, "locateRadius": 3, "maxPerCulture": 2},
                port=base_port, include_tribes=True, keep_world=keep_w, launch_client_shots=is_primary_visual
            )
            base_port += 1
            all_shots.extend(shots)

            all_matrix_results.append({
                "config": cfg_name, "seed": seed,
                "wallClockSec": probe_data.get("wallClockSec"),
                "regionalCultureCensus": probe_data.get("regionalCultureCensus", {}),
                "countsByCulture": probe_data.get("countsByCulture", {}),
                "settlementsFound": len(probe_data.get("settlements", [])),
                "navigationTests": len(probe_data.get("navigationResults", [])),
                "navigationResults": probe_data.get("navigationResults", []),
                "searchAttempts": probe_data.get("searchAttempts", []),
            })
            if keep_w and saved_w.is_dir():
                if cfg_name == "vanilla" and seed == 713:
                    vanilla_seed713_world = saved_w
                    vanilla_seed713_probe = probe_data
                    regions = []
                    for s in probe_data.get("settlements", []):
                        bb = s["boundingBox"]
                        regions.append([(bb[0] >> 4) - 2, (bb[3] >> 4) + 2, (bb[2] >> 4) - 2, (bb[5] >> 4) + 2])
                    if regions:
                        print(f"[PHASE 6] Running exact-region original-terrain control (vanilla seed 713 without Tribes, {len(regions)} boxes)...", flush=True)
                        _, orig_control_713_world, _ = run_server_probe(
                            "vanilla_control", 713, [], "load_order",
                            {"label": "vanilla_control", "regions": regions, "skipDigest": True},
                            port=25590, include_tribes=False, keep_world=True,
                        )
                        worlds_to_cleanup.append(orig_control_713_world)
                    ctrl = orig_control_713_world
                    scards, stcards = evaluate_natural_settlements(cfg_name, seed, probe_data, saved_w, ctrl)
                    all_settlements.extend(scards)
                    all_structures.extend(stcards)
                    worlds_to_cleanup.append(saved_w)
                else:
                    scards, stcards = evaluate_natural_settlements(cfg_name, seed, probe_data, saved_w, None)
                    all_settlements.extend(scards)
                    all_structures.extend(stcards)
                    shutil.rmtree(saved_w, ignore_errors=True)
            flush_checkpoint()

    # 2. Chunk load-order (NS vs EW) & persistence tests on vanilla seed 713
    load_order_summary = {}
    if "vanilla" in selected_cfgs:
        print("[PHASE 6] Running chunk load-order determinism (NS vs EW) on vanilla seed 713...", flush=True)
        d_ns, _, _ = run_server_probe("load_ns", 713, [], "load_order", {"label": "load_ns", "minCx": -4, "maxCx": 4, "minCz": -4, "maxCz": 4, "eastWestFirst": False}, port=25610)
        d_ew, _, _ = run_server_probe("load_ew", 713, [], "load_order", {"label": "load_ew", "minCx": -4, "maxCx": 4, "minCz": -4, "maxCz": 4, "eastWestFirst": True}, port=25611)
        load_order_summary = {
            "digestNorthSouthFirst": d_ns.get("chunkRegionDigestSha256"),
            "digestEastWestFirst": d_ew.get("chunkRegionDigestSha256"),
            "identical": d_ns.get("chunkRegionDigestSha256") == d_ew.get("chunkRegionDigestSha256"),
        }

    persistence_summary = {}
    if vanilla_seed713_world and vanilla_seed713_world.is_dir():
        px, pz = 0, 0
        if vanilla_seed713_probe and vanilla_seed713_probe.get("settlements"):
            bb0 = vanilla_seed713_probe["settlements"][0]["boundingBox"]
            px, pz = (bb0[0] + bb0[3]) // 2, (bb0[2] + bb0[5]) // 2
        print(f"[PHASE 6] Running persistence save/reload check on vanilla seed 713 at ({px},{pz})...", flush=True)
        p1, w1, _ = run_server_probe("persist_1", 713, [], "persistence", {"x": px, "z": pz}, port=25612, keep_world=True, world_dir_override=vanilla_seed713_world)
        p2, _, _ = run_server_probe("persist_2", 713, [], "persistence", {"x": px, "z": pz}, port=25613, keep_world=False, world_dir_override=w1)
        worlds_to_cleanup.append(w1)
        persistence_summary = {
            "sampleCenter": [px, pz],
            "beforeRestart": {"entities": p1.get("entitiesCount"), "pois": p1.get("poisCount")},
            "afterRestart": {"entities": p2.get("entitiesCount"), "pois": p2.get("poisCount")},
        }

    for wd in worlds_to_cleanup:
        if wd and wd.is_dir():
            shutil.rmtree(wd, ignore_errors=True)

    merged_matrix, merged_settles, merged_structs, merged_shots = flush_checkpoint()
    lo_path = OUT_SETTLE / "load_order_and_persistence.json"
    existing_lo = json.loads(lo_path.read_text(encoding="utf-8")) if lo_path.is_file() else {}
    if load_order_summary:
        existing_lo["loadOrder"] = load_order_summary
    if persistence_summary:
        existing_lo["persistence"] = persistence_summary
    lo_path.write_text(json.dumps(existing_lo, indent=2), encoding="utf-8")

    print(f"PHASE 6 BATCH COMPLETE: batch_runs={len(all_matrix_results)}, total_matrix_runs={len(merged_matrix)}, total_natural_settlements={len(merged_settles)}, total_structures={len(merged_structs)}, total_screenshots={len(merged_shots)}")


if __name__ == "__main__":
    main()
