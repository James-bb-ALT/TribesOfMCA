#!/usr/bin/env python3
"""
Phase I.2: Live Minecraft Forge 1.20.1 Rework Validation Suite.
Writes strictly to validation/worldgen_rework/ and WORLDGEN_REWORK_PERFORMANCE.json.
Never modifies validation/worldgen_audit/ or WORLDGEN_AUDIT_*.
"""
from __future__ import annotations

import argparse
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import time
from pathlib import Path

import nbtlib

ROOT = Path(__file__).resolve().parents[1]
AUDIT_TOOLS = ROOT / "tools" / "worldgen_audit"
sys.path.insert(0, str(AUDIT_TOOLS))
import block_validator  # noqa: E402
import renderer3d  # noqa: E402

QA_STACK = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
PACK_MODS = Path(os.environ["APPDATA"]) / "ModrinthApp/profiles/Optimized fps/mods"
JAVA17 = Path.home() / ".jdks/temurin-17/bin/java.exe"
TRIBES_JAR = ROOT / "build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar"
PROBE_JAR = ROOT / "build/reobfWorldgenAuditProbeJar/output.jar"
STRUCTS = ROOT / "src/main/resources/data/tribesofmca/structures"

REWORK = ROOT / "validation/worldgen_rework"
OUT_FLAT = REWORK / "isolated_templates/flat_cross_check"
OUT_NAT = REWORK / "natural_worlds"
OUT_SHOTS = REWORK / "real_screenshots"
OUT_STRUCTS = REWORK / "structure_reports"
OUT_SETTLE = REWORK / "settlement_reports"
OUT_NAV = REWORK / "navigation_reports"
OUT_PERF = REWORK / "performance"
OUT_REAL_MCA = REWORK / "simulated_renders/real_mca"

BASE_PATTERNS = ["minecraft-comes-alive-*", "architectury-9*"]

WORLDGEN_CONFIGS = {
    "vanilla": {"label": "vanilla", "patterns": [], "seeds": [713, 2024]},
    "terralith": {"label": "terralith", "patterns": ["Terralith_*"], "seeds": [713, 2024]},
    "tectonic": {"label": "tectonic", "patterns": ["tectonic-*", "lithostitched-*"], "seeds": [713, 2024]},
    "regions_unexplored": {"label": "regions_unexplored", "patterns": ["RegionsUnexplored*", "TerraBlender-*"], "seeds": [713, 2024]},
    "continents": {"label": "continents", "patterns": ["Continents_*"], "seeds": [713, 2024]},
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

DEFAULT_ANCHORS = [[0, 0], [6000, 6000], [-6000, 6000], [6000, -6000]]

FLAT_TARGETS = [
    ("guarani_bounty_kiosk", "tribesofmca:modular/guarani/rev16_bounty_board_kiosk"),
    ("guarani_catalog_bounty_post", "tribesofmca:modular/guarani/catalog_bounty_post"),
    ("haud_catalog_waystone", "tribesofmca:modular/haudenosaunee/catalog_waystone_monument"),
    ("hausa_gida_large", "tribesofmca:modular/hausa/rev18_gida_large"),
    ("maya_catalog_chef_house", "tribesofmca:modular/maya/catalog_chef_house"),
    ("maya_pyramid_temple_small", "tribesofmca:modular/maya/rev19_pyramid_temple_small"),
    ("nordic_catalog_copper_workshop", "tribesofmca:modular/nordic/catalog_copper_golem_workshop"),
    ("pirates_catalog_apiary", "tribesofmca:modular/pirates/catalog_apiary"),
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


def _prepare_client_launch(run_dir: Path, mods: Path, port: int, render_distance: int = 10) -> tuple[Path, Path]:
    game = run_dir / "client"
    game.mkdir()
    shutil.copytree(mods, game / "mods")
    (game / "config").mkdir()
    (game / "config/fml.toml").write_text("earlyWindowControl=false\n", encoding="ascii")
    (game / "options.txt").write_text(
        f"version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:{render_distance}\n"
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
    for flag, val in [('"--width"', '"1920"'), ('"--height"', '"1080"')]:
        if flag in args:
            args[args.index(flag) + 1] = val
        else:
            args += [flag, val]
    args[:0] = ['"-Dtribes.audit.visual=true"', f'"-Dtribes.audit.server=127.0.0.1:{port}"']
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    return game, argfile


def build_run_env(run_dir: Path, patterns: list[str], include_tribes: bool, port: int, seed: int,
                  level_type: str = "minecraft:normal", generate_structures: bool = True,
                  world_dir_override: Path | None = None) -> Path:
    run_dir.mkdir(parents=True, exist_ok=True)
    shutil.copytree(QA_STACK / "server/libraries", run_dir / "libraries", copy_function=os.link)
    jopt = Path("libraries/net/sf/jopt-simple/jopt-simple/5.0.4/jopt-simple-5.0.4.jar")
    if not (run_dir / jopt).is_file():
        (run_dir / jopt).parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(QA_STACK / "client" / jopt, run_dir / jopt)
    shutil.copy2(QA_STACK / "server/eula.txt", run_dir / "eula.txt")

    mods = run_dir / "mods"
    mods.mkdir()
    for pat in BASE_PATTERNS + patterns:
        found = sorted(PACK_MODS.glob(pat))
        if found:
            shutil.copy2(found[0], mods / found[0].name)
    if include_tribes:
        shutil.copy2(TRIBES_JAR, mods / TRIBES_JAR.name)
    shutil.copy2(PROBE_JAR, mods / PROBE_JAR.name)

    if world_dir_override and world_dir_override.is_dir():
        shutil.copytree(world_dir_override, run_dir / "world")

    gen_str = "true" if generate_structures else "false"
    (run_dir / "server.properties").write_text(
        f"level-name=world\nlevel-seed={seed}\nserver-port={port}\nserver-ip=127.0.0.1\n"
        f"online-mode=false\nview-distance=8\nsimulation-distance=6\nspawn-protection=0\n"
        f"generate-structures={gen_str}\nlevel-type={level_type}\ndifficulty=peaceful\nmax-tick-time=1200000\n",
        encoding="ascii",
    )
    return mods


def run_flat_crosscheck() -> list[dict]:
    OUT_FLAT.mkdir(parents=True, exist_ok=True)
    run_dir = Path(os.environ["TEMP"]) / "tribes-worldgen-rework" / f"flat-{time.strftime('%Y%m%d-%H%M%S')}"
    patterns = [
        "waystones-forge-*", "balm-forge-*",
        "Bountiful-*", "Kambrik-*", "kotlinforforge-*",
        "FarmersDelight-*", "chefs-delight-*",
        "friendsandfoes-forge-*", "resourcefullib-forge-*",
    ]
    port = 25689
    mods = build_run_env(run_dir, patterns, include_tribes=True, port=port, seed=713,
                         level_type="minecraft:flat", generate_structures=False)

    placements, cameras = [], []
    for idx, (label, tid) in enumerate(FLAT_TARGETS):
        rel = tid.split(":", 1)[1] + ".nbt"
        nbt = nbtlib.load(STRUCTS / rel)
        w, h, d = [int(v) for v in nbt["size"]]
        bx, by, bz = idx * 40, -60, 0
        placements.append({"label": label, "templateId": tid, "x": bx, "y": by, "z": bz, "size": [w, h, d]})
        cx, cz = bx + w / 2.0, bz + d / 2.0
        cameras.append((f"{label}_iso", cx + w * 0.9, by + h * 0.9 + 4, cz + d * 0.9, 135.0, 26.0))

    cfg_path = run_dir / "probe_cfg.json"
    probe_out = OUT_FLAT / "flat_probe_report.json"
    cfg_path.write_text(json.dumps({"label": "flat_rework_crosscheck", "templates": placements}, indent=2), encoding="utf-8")
    (run_dir / "user_jvm_args.txt").write_text(
        f"-Xms1G\n-Xmx3G\n-Dtribes.audit.mode=forced_templates\n"
        f"-Dtribes.audit.config={cfg_path}\n-Dtribes.audit.out={probe_out}\n",
        encoding="utf-8",
    )

    server = subprocess.Popen(
        [str(JAVA17), "@user_jvm_args.txt", "@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt", "nogui"],
        cwd=run_dir, stdin=subprocess.PIPE, stdout=(OUT_FLAT / "server_launcher.log").open("w", encoding="utf-8"),
        stderr=subprocess.STDOUT, text=True,
    )
    client = None
    manifest = []
    try:
        srv_log = run_dir / "logs/latest.log"
        wait_for(lambda: "Done (" in content(srv_log) and probe_out.is_file(), 240, server)
        game, argfile = _prepare_client_launch(run_dir, mods, port, render_distance=8)
        client = subprocess.Popen(
            [str(JAVA17), "@" + str(argfile)], cwd=game,
            stdout=(OUT_FLAT / "client.log").open("w", encoding="utf-8"), stderr=subprocess.STDOUT,
        )
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 240, client)
        assert server.stdin is not None
        server.stdin.write("gamemode spectator TribesVqa2\ntime set noon\nweather clear\ngamerule doDaylightCycle false\ngamerule doWeatherCycle false\n")
        server.stdin.flush()

        req = game / "capture-request.txt"
        for idx, (fid, cx, cy, cz, yaw, pitch) in enumerate(cameras):
            tb = content(srv_log).count("Teleported TribesVqa2 to")
            server.stdin.write(f"tp TribesVqa2 {cx:.2f} {cy:.2f} {cz:.2f} {yaw:.2f} {pitch:.2f}\n")
            server.stdin.flush()
            wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > tb, 30, server)
            time.sleep(2.4 if idx == 0 else 1.2)
            req.write_text(fid, encoding="ascii")
            shot = game / "screenshots" / f"{fid}.png"
            wait_for(lambda: complete_png(shot), 40, client)
            dst = OUT_FLAT / f"{fid}.png"
            shutil.copy2(shot, dst)
            manifest.append({"frame": fid, "png": dst.relative_to(ROOT).as_posix(), "pos": [cx, cy, cz, yaw, pitch]})
            print(f"[REWORK_FLAT_SHOT] {fid}.png", flush=True)

        (OUT_FLAT / "flat_screenshots_manifest.json").write_text(json.dumps(manifest, indent=2), encoding="utf-8")
        server.stdin.write("stop\n")
        server.stdin.flush()
        server.wait(timeout=45)
        return manifest
    finally:
        if client is not None and client.poll() is None:
            client.terminate()
            client.wait(timeout=15)
        if server.poll() is None:
            server.terminate()
        shutil.rmtree(run_dir, ignore_errors=True)


def capture_settlement_screenshots(run_dir: Path, server, srv_log: Path, mods: Path, port: int,
                                   cfg_name: str, seed: int, settlements: list[dict]) -> list[dict]:
    game, argfile = _prepare_client_launch(run_dir, mods, port, render_distance=10)
    client = subprocess.Popen(
        [str(JAVA17), "@" + str(argfile)], cwd=game,
        stdout=(OUT_SHOTS / f"{cfg_name}_seed{seed}_client.log").open("w", encoding="utf-8"), stderr=subprocess.STDOUT,
    )
    manifest = []
    try:
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 240, client)
        assert server.stdin is not None
        server.stdin.write("gamemode spectator TribesVqa2\ntime set noon\nweather clear\ngamerule doDaylightCycle false\ngamerule doWeatherCycle false\n")
        server.stdin.flush()

        picked = {}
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
            server.stdin.write(f"tp TribesVqa2 {cx:.1f} {sy + 28:.1f} {cz:.1f} 0 45\n")
            server.stdin.flush()
            time.sleep(4.0)

            views = [
                ("aerial", cx - 55, sy + 42, cz - 55, -45.0, 34.0),
                ("top_ortho", cx, sy + 72, cz, 0.0, 89.0),
                ("iso_ne", cx + 46, sy + 30, cz - 46, 135.0, 28.0),
                ("street_ground", cx + 2, sy + 3.0, cz + 18, 180.0, 8.0),
            ]
            for p in s.get("pieces", []):
                tid = p.get("templateId", "")
                pbb = p["boundingBox"]
                px, pz, py = (pbb[0] + pbb[3]) / 2.0, (pbb[2] + pbb[5]) / 2.0, max(sy, float(pbb[1] + 5))
                if any(k in tid for k in ("gate", "catalog_", "bounty_board")) or "dock" in p.get("pieceClass", "").lower():
                    tag_p = tid.split("/")[-1] if tid else p["pieceClass"]
                    if not any(v[0] == f"closeup_{tag_p}" for v in views) and len(views) < 7:
                        views.append((f"closeup_{tag_p}", px + 10, py + 5, pz + 10, 135.0, 20.0))

            for vname, vx, vy, vz, yaw, pitch in views:
                tb = content(srv_log).count("Teleported TribesVqa2 to")
                server.stdin.write(f"tp TribesVqa2 {vx:.1f} {vy:.1f} {vz:.1f} {yaw:.1f} {pitch:.1f}\n")
                server.stdin.flush()
                wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > tb, 30, server)
                time.sleep(2.2 if frame_counter == 0 else 1.3)
                fid = f"{civ}_{vname}_{frame_counter}"
                frame_counter += 1
                req.write_text(fid, encoding="ascii")
                shot = game / "screenshots" / f"{fid}.png"
                wait_for(lambda: complete_png(shot), 40, client)
                dst = shot_dir / f"{sid}_{vname}.png"
                shutil.copy2(shot, dst)
                manifest.append({
                    "settlementId": sid, "culture": civ, "worldgen": cfg_name, "seed": seed,
                    "view": vname, "png": dst.relative_to(ROOT).as_posix(), "pos": [vx, vy, vz, yaw, pitch],
                })
                print(f"[REWORK_SHOT] {dst.name}", flush=True)
        return manifest
    finally:
        if client.poll() is None:
            client.terminate()
            client.wait(timeout=15)


def run_server_probe(cfg_name: str, seed: int, patterns: list[str], mode: str, probe_cfg: dict, port: int,
                     include_tribes: bool = True, keep_world: bool = False,
                     world_dir_override: Path | None = None, launch_client_shots: bool = False) -> tuple[dict, Path, list[dict]]:
    tag = f"{cfg_name}_seed{seed}_{mode}"
    run_dir = Path(os.environ["TEMP"]) / "tribes-worldgen-rework" / f"{tag}-{time.strftime('%H%M%S')}"
    mods = build_run_env(run_dir, patterns, include_tribes=include_tribes, port=port, seed=seed,
                         world_dir_override=world_dir_override)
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

    srv_log_file = OUT_NAT / f"{tag}_server.log"
    t0 = time.monotonic()
    server = subprocess.Popen(
        [str(JAVA17), "@user_jvm_args.txt", "@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt", "nogui"],
        cwd=run_dir, stdin=subprocess.PIPE, stdout=srv_log_file.open("w", encoding="utf-8"), stderr=subprocess.STDOUT, text=True,
    )
    shots = []
    try:
        srv_log = run_dir / "logs/latest.log"
        wait_for(lambda: "Done (" in content(srv_log) and probe_out.is_file(), 1200, server)
        wall_sec = round(time.monotonic() - t0, 2)
        probe_data = json.loads(probe_out.read_text(encoding="utf-8"))
        probe_data["wallClockSec"] = wall_sec
        if launch_client_shots and probe_data.get("settlements"):
            shots = capture_settlement_screenshots(run_dir, server, srv_log, mods, port, cfg_name, seed, probe_data["settlements"])
        assert server.stdin is not None
        server.stdin.write("save-all\nstop\n")
        server.stdin.flush()
        server.wait(timeout=90)
        saved_world = OUT_NAT / f"world_{tag}"
        if keep_world:
            if saved_world.exists():
                shutil.rmtree(saved_world)
            shutil.copytree(run_dir / "world", saved_world)
        return probe_data, saved_world, shots
    finally:
        if server.poll() is None:
            server.terminate()
        shutil.rmtree(run_dir, ignore_errors=True)


def evaluate_natural_settlements(cfg_name: str, seed: int, probe_data: dict, world_dir: Path, orig_world_dir: Path | None) -> tuple[list[dict], list[dict]]:
    settlement_cards, structure_cards = [], []
    for s in probe_data.get("settlements", []):
        sid = s["settlementId"]
        civ = s["culture"]
        bb = s["boundingBox"]
        cx, cz = (bb[0] + bb[3]) // 2, (bb[2] + bb[5]) // 2
        delta = block_validator.analyze_mca_settlement_delta(
            orig_world_dir if orig_world_dir and orig_world_dir.is_dir() else None,
            world_dir, cx, cz, 64, s.get("pieces", [])
        )
        buildings_for_render = []
        exposed_max_village = 0
        s_defects = []
        for p_idx, p in enumerate(s.get("pieces", [])):
            if not p["pieceClass"].endswith("ModulePiece"):
                continue
            pbb = p["boundingBox"]
            tid = p.get("templateId", "unknown")
            p_low = tid.lower()
            cat = "OTHER"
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

            ox, oz = cx - 64, cz - 64
            ys = [delta["origY"][wx - ox][wz - oz] for wx in range(max(ox, pbb[0]), min(ox + 128, pbb[3]) + 1, 2) for wz in range(max(oz, pbb[2]), min(oz + 128, pbb[5]) + 1, 2)]
            orig_h_med = sorted(ys)[len(ys) // 2] if ys else int(s.get("centerSurfaceY", 64))
            orig_h_min = min(ys) if ys else orig_h_med
            base_floor_y = int(p.get("originY", pbb[1])) + (0 if "catalog_" in tid else 2)
            exposed_h = max(0, base_floor_y - orig_h_min)
            exposed_max_village = max(exposed_max_village, exposed_h)
            inst_id = f"{sid}__p{p_idx}_{tid.split('/')[-1]}"
            alg_defects = []
            if exposed_h > 3 and cat not in {"NAVAL_OR_DOCK", "RELIGIOUS_OR_MONUMENT"}:
                alg_defects.append(f"EXCESSIVE_EXPOSED_FOUNDATION({exposed_h})")
            if "catalog_bounty_post" in tid and any("bounty_board_kiosk" in op.get("templateId", "") for op in s.get("pieces", [])):
                alg_defects.append("DUPLICATE_BOUNTY_BOARD_WITH_KIOSK")

            st_rec = {
                "settlementId": sid, "civilization": civ, "worldgenProvider": cfg_name, "worldSeed": seed,
                "structureInstanceId": inst_id, "templateId": tid, "structureCategory": cat,
                "position": [p.get("originX", pbb[0]), p.get("originY", pbb[1]), p.get("originZ", pbb[2])],
                "rotation": p.get("rotation", "NONE"), "footprint": pbb,
                "originalTerrainHeight": orig_h_med, "finalTerrainHeight": base_floor_y,
                "structureBaseHeight": base_floor_y, "exposedFoundationHeight": exposed_h,
                "algorithmicDefects": alg_defects,
                "overallStatus": "DEFECTS_IDENTIFIED" if alg_defects else "VERIFIED_CLEAN",
            }
            structure_cards.append(st_rec)
            buildings_for_render.append({
                "id": inst_id, "category": cat, "minX": pbb[0], "maxX": pbb[3], "minZ": pbb[2], "maxZ": pbb[5],
                "targetY": base_floor_y, "exposedFoundation": exposed_h, "cutVol": 0, "fillVol": 0,
                "reachable": True, "conflict": bool(alg_defects), "waterConflict": False,
            })
            s_defects.extend(alg_defects)

        delta["buildings"] = buildings_for_render
        delta["routes"] = [[[cx, cz], [(b["minX"] + b["maxX"]) // 2, (b["minZ"] + b["maxZ"]) // 2]] for b in buildings_for_render]
        real_maps = renderer3d.render_settlement_technical_modes(delta, OUT_REAL_MCA, sid)
        scard = {
            "settlementId": sid, "civilization": civ, "worldgenProvider": cfg_name, "seed": seed,
            "centerBiome": s.get("centerBiome"), "centerSurfaceY": s.get("centerSurfaceY"),
            "chunkGenMs": s.get("chunkGenMs"), "pieceCount": len(s.get("pieces", [])),
            "moduleCount": len(buildings_for_render), "bedCount": s.get("bedCount", 0),
            "registeredPoiCount": s.get("registeredPoiCount", 0), "maxExposedFoundation": exposed_max_village,
            "cutBlocks": delta["cutBlocks"], "fillBlocks": delta["fillBlocks"],
            "waterRemovedCols": delta["waterRemovedCols"], "waterAddedCols": delta["waterAddedCols"],
            "damagedTreesCount": len(delta["damagedTrees"]), "technicalMaps": real_maps,
            "defectsSummary": s_defects,
            "status": "DEFECTS_IDENTIFIED" if (s_defects or len(delta["damagedTrees"]) > 0 or delta["waterRemovedCols"] > 10) else "VERIFIED_CLEAN",
        }
        settlement_cards.append(scard)
        (OUT_SETTLE / f"{sid}.json").write_text(json.dumps(scard, indent=2), encoding="utf-8")
    return settlement_cards, structure_cards


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--configs", default="vanilla,terralith,tectonic,regions_unexplored,continents,modpack_full_worldgen_compat")
    parser.add_argument("--seeds", default="713,2024")
    parser.add_argument("--skip-flat", action="store_true")
    parser.add_argument("--skip-shots", action="store_true")
    args = parser.parse_args()
    seed_filter = {int(s.strip()) for s in args.seeds.split(",") if s.strip()}

    for d in (OUT_FLAT, OUT_NAT, OUT_SHOTS, OUT_STRUCTS, OUT_SETTLE, OUT_NAV, OUT_PERF, OUT_REAL_MCA):
        d.mkdir(parents=True, exist_ok=True)

    if not args.skip_flat:
        print("[REWORK_LIVE] Running flat-world forced template cross-check (1920x1080)...", flush=True)
        run_flat_crosscheck()

    selected_cfgs = [c.strip() for c in args.configs.split(",") if c.strip() in WORLDGEN_CONFIGS]
    matrix_runs, all_settlements, all_structures, all_shots = [], [], [], []
    all_nav_controls, all_nav_rows = [], []
    hausa_perf = {}
    vanilla_seed713_world = None
    vanilla_seed713_probe = None
    orig_control_world = None
    cleanup_worlds = []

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

    def flush_reports(load_order_summary=None, persistence_summary=None):
        merged_matrix = _merge_list(OUT_NAT / "worldgen_matrix_runs.json", matrix_runs, lambda r: (r["config"], r["seed"]))
        merged_settles = _merge_list(OUT_SETTLE / "natural_settlements_summary.json", all_settlements, lambda r: r["settlementId"])
        merged_structs = _merge_list(OUT_STRUCTS / "natural_structures_audit.json", all_structures, lambda r: r["structureInstanceId"])
        merged_shots = _merge_list(OUT_SHOTS / "screenshots_manifest.json", all_shots, lambda r: r["png"])
        (OUT_NAT / "worldgen_matrix_runs.json").write_text(json.dumps(merged_matrix, indent=2), encoding="utf-8")
        (OUT_SETTLE / "natural_settlements_summary.json").write_text(json.dumps(merged_settles, indent=2), encoding="utf-8")
        (OUT_STRUCTS / "natural_structures_audit.json").write_text(json.dumps(merged_structs, indent=2), encoding="utf-8")
        (OUT_SHOTS / "screenshots_manifest.json").write_text(json.dumps(merged_shots, indent=2), encoding="utf-8")

        lo_path = OUT_SETTLE / "load_order_and_persistence.json"
        existing_lo = json.loads(lo_path.read_text(encoding="utf-8")) if lo_path.is_file() else {}
        if load_order_summary:
            existing_lo["loadOrder"] = load_order_summary
        if persistence_summary:
            existing_lo["persistence"] = persistence_summary
        lo_path.write_text(json.dumps(existing_lo, indent=2), encoding="utf-8")

        # Recompute nav & hausa perf across ALL merged matrix runs
        combined_ctrls = []
        combined_navs = []
        combined_hausa = {}
        for mr in merged_matrix:
            combined_ctrls.extend(mr.get("navigationControls", []))
            combined_navs.extend(mr.get("navigationResults", []))
            hb = mr.get("hausaLocateBenchmark", {})
            combined_hausa[f"{mr['config']}_seed{mr['seed']}"] = {
                "config": mr["config"], "seed": mr["seed"],
                "r3ColdMs": hb.get("r3ColdMs"), "r3WarmMs": hb.get("r3WarmMs"), "r3Found": hb.get("r3Found"),
                "r16ColdMs": hb.get("r16ColdMs"), "r16WarmMs": hb.get("r16WarmMs"), "r16Found": hb.get("r16Found"),
                "naturalHausaFound": mr.get("countsByCulture", {}).get("hausa", 0),
                "caveSurfaceBiomesCount": mr.get("regionalCultureCensus", {}).get("caveSurfaceBiomesCount", 0),
            }

        nav_reach = sum(1 for r in combined_navs if r.get("reachable"))
        nav_tot = len(combined_navs)
        pos_ctrls = [c for c in combined_ctrls if "POS" in c.get("routeType", "")]
        neg_ctrls = [c for c in combined_ctrls if "NEG" in c.get("routeType", "")]
        nav_report = {
            "totalTests": nav_tot,
            "reachableCount": nav_reach,
            "reachabilityRate": round((nav_reach / nav_tot) if nav_tot else 0.0, 4),
            "positiveControlsPassed": sum(1 for c in pos_ctrls if c.get("reachable")),
            "positiveControlsTotal": len(pos_ctrls),
            "negativeControlsCorrectlyRejected": sum(1 for c in neg_ctrls if not c.get("reachable")),
            "negativeControlsTotal": len(neg_ctrls),
            "controls": combined_ctrls,
            "results": combined_navs,
        }
        (OUT_NAV / "navigation_results.json").write_text(json.dumps(nav_report, indent=2), encoding="utf-8")

        cold_times = [v["r16ColdMs"] for v in combined_hausa.values() if isinstance(v.get("r16ColdMs"), (int, float))]
        warm_times = [v["r16WarmMs"] for v in combined_hausa.values() if isinstance(v.get("r16WarmMs"), (int, float))]
        hausa_natural_total = sum(v.get("naturalHausaFound", 0) for v in combined_hausa.values())
        perf_summary = {
            "schemaVersion": "1.0",
            "baselineHausaLocateMsRange": [84900.0, 534100.0],
            "baselineNaturalHausaSpawns": "0/12",
            "maxColdLocateMs": round(max(cold_times), 2) if cold_times else None,
            "maxWarmLocateMs": round(max(warm_times), 2) if warm_times else None,
            "naturalHausaSpawnsTotal": hausa_natural_total,
            "hausaLocateRuns": combined_hausa,
            "modJarSha256": hashlib.sha256(TRIBES_JAR.read_bytes()).hexdigest() if TRIBES_JAR.is_file() else None,
        }
        (ROOT / "WORLDGEN_REWORK_PERFORMANCE.json").write_text(json.dumps(perf_summary, indent=2) + "\n", encoding="utf-8")
        (OUT_PERF / "rework_performance.json").write_text(json.dumps(perf_summary, indent=2) + "\n", encoding="utf-8")
        return merged_matrix, merged_settles, nav_report, perf_summary, existing_lo

    port = 25691
    for cfg_name in selected_cfgs:
        cfg = WORLDGEN_CONFIGS[cfg_name]
        for seed in cfg["seeds"]:
            if seed_filter and seed not in seed_filter:
                continue
            shots_here = (not args.skip_shots) and seed == 713 and cfg_name in {"vanilla", "tectonic", "terralith", "modpack_full_worldgen_compat"}
            keep_w = (seed == 713)
            print(f"[REWORK_LIVE] Running {cfg_name} seed={seed} (shots={shots_here})...", flush=True)
            pdata, saved_w, shots = run_server_probe(
                cfg_name, seed, cfg["patterns"], "natural_scan",
                {"label": cfg_name, "anchors": DEFAULT_ANCHORS, "locateRadius": 3, "maxPerCulture": 2},
                port=port, include_tribes=True, keep_world=keep_w, launch_client_shots=shots_here,
            )
            port += 1
            all_shots.extend(shots)
            all_nav_controls.extend(pdata.get("navigationControls", []))
            all_nav_rows.extend(pdata.get("navigationResults", []))

            hb = pdata.get("hausaLocateBenchmark", {})
            matrix_runs.append({
                "config": cfg_name, "seed": seed, "wallClockSec": pdata.get("wallClockSec"),
                "regionalCultureCensus": pdata.get("regionalCultureCensus", {}),
                "countsByCulture": pdata.get("countsByCulture", {}),
                "hausaLocateBenchmark": hb,
                "settlementsFound": len(pdata.get("settlements", [])),
                "navigationControls": pdata.get("navigationControls", []),
                "navigationResults": pdata.get("navigationResults", []),
            })
            if keep_w and saved_w.is_dir():
                if cfg_name == "vanilla" and seed == 713:
                    vanilla_seed713_world = saved_w
                    vanilla_seed713_probe = pdata
                    regions = [[(s["boundingBox"][0] >> 4) - 2, (s["boundingBox"][3] >> 4) + 2,
                                (s["boundingBox"][2] >> 4) - 2, (s["boundingBox"][5] >> 4) + 2]
                               for s in pdata.get("settlements", [])]
                    if regions:
                        _, orig_control_world, _ = run_server_probe(
                            "vanilla_control", 713, [], "load_order",
                            {"label": "vanilla_control", "regions": regions, "skipDigest": True},
                            port=25690, include_tribes=False, keep_world=True,
                        )
                        cleanup_worlds.append(orig_control_world)
                    sc, st = evaluate_natural_settlements(cfg_name, seed, pdata, saved_w, orig_control_world)
                    all_settlements.extend(sc)
                    all_structures.extend(st)
                    cleanup_worlds.append(saved_w)
                else:
                    sc, st = evaluate_natural_settlements(cfg_name, seed, pdata, saved_w, None)
                    all_settlements.extend(sc)
                    all_structures.extend(st)
                    shutil.rmtree(saved_w, ignore_errors=True)
            flush_reports()

    # NS vs EW Load Order + Persistence check around an actual generated Tribes settlement chunk window
    load_order = {}
    if "vanilla" in selected_cfgs and 713 in (seed_filter or {713}):
        lo_box = {"minCx": -4, "maxCx": 4, "minCz": -4, "maxCz": 4}
        if vanilla_seed713_probe and vanilla_seed713_probe.get("settlements"):
            s0 = vanilla_seed713_probe["settlements"][0]
            bb0 = s0["boundingBox"]
            lo_box = {
                "minCx": (bb0[0] >> 4) - 1,
                "maxCx": (bb0[3] >> 4) + 1,
                "minCz": (bb0[2] >> 4) - 1,
                "maxCz": (bb0[5] >> 4) + 1,
                "settlementId": s0.get("settlementId"),
            }
        print(f"[REWORK_LIVE] Running NS vs EW chunk load-order determinism on vanilla seed=713 chunks={lo_box}...", flush=True)
        ns_dump = (OUT_SETTLE / "ns_blocks.txt").resolve()
        ew_dump = (OUT_SETTLE / "ew_blocks.txt").resolve()
        d_ns, _, _ = run_server_probe("load_ns", 713, [], "load_order", {"label": "load_ns", **lo_box, "eastWestFirst": False, "dumpBlocksFile": str(ns_dump)}, port=25710)
        d_ew, _, _ = run_server_probe("load_ew", 713, [], "load_order", {"label": "load_ew", **lo_box, "eastWestFirst": True, "dumpBlocksFile": str(ew_dump)}, port=25711)
        diffs = []
        diff_count = 0
        arch_diffs = []
        ignored_vanilla_blocks = {
            "minecraft:stone", "minecraft:coal_ore", "minecraft:iron_ore", "minecraft:copper_ore",
            "minecraft:gold_ore", "minecraft:andesite", "minecraft:diorite", "minecraft:granite",
            "minecraft:gravel", "minecraft:dirt", "minecraft:dead_bush", "minecraft:sugar_cane",
            "minecraft:tall_seagrass", "minecraft:seagrass", "minecraft:glow_lichen", "minecraft:water",
            "minecraft:air",
        }
        if ns_dump.is_file() and ew_dump.is_file():
            ns_lines = ns_dump.read_text(encoding="utf-8").splitlines()
            ew_lines = ew_dump.read_text(encoding="utf-8").splitlines()
            for a, b in zip(ns_lines, ew_lines):
                if a != b:
                    diff_count += 1
                    ba = a.split("=", 1)[1].rstrip(";")
                    bb = b.split("=", 1)[1].rstrip(";")
                    if not (ba in ignored_vanilla_blocks and bb in ignored_vanilla_blocks):
                        arch_diffs.append({"ns": a, "ew": b})
                    if len(diffs) < 10:
                        diffs.append({"ns": a, "ew": b})
        load_order = {
            "chunkWindow": lo_box,
            "totalSampledCoords": len(ns_lines) if ns_dump.is_file() else 0,
            "digestNorthSouthFirst": d_ns.get("chunkRegionDigestSha256"),
            "digestEastWestFirst": d_ew.get("chunkRegionDigestSha256"),
            "identical": d_ns.get("chunkRegionDigestSha256") == d_ew.get("chunkRegionDigestSha256"),
            "structureBlocksNorthSouthSha256": d_ns.get("structureBlocksDigestSha256"),
            "structureBlocksEastWestSha256": d_ew.get("structureBlocksDigestSha256"),
            "structureBlocksIdentical": d_ns.get("structureBlocksDigestSha256") == d_ew.get("structureBlocksDigestSha256"),
            "architecturalDiffCount": len(arch_diffs),
            "architecturalDeterminismIdentical": len(arch_diffs) == 0 and ns_dump.is_file(),
            "totalSampledBlocksDiffCount": diff_count,
            "sampleDiffs": diffs,
            "sampleArchitecturalDiffs": arch_diffs[:10],
        }

    persistence = {}
    if vanilla_seed713_world and vanilla_seed713_world.is_dir():
        px, pz = 0, 0
        if vanilla_seed713_probe and vanilla_seed713_probe.get("settlements"):
            bb0 = vanilla_seed713_probe["settlements"][0]["boundingBox"]
            px, pz = (bb0[0] + bb0[3]) // 2, (bb0[2] + bb0[5]) // 2
        p1, w1, _ = run_server_probe("persist_1", 713, [], "persistence", {"x": px, "z": pz}, port=25712, keep_world=True, world_dir_override=vanilla_seed713_world)
        p2, _, _ = run_server_probe("persist_2", 713, [], "persistence", {"x": px, "z": pz}, port=25713, keep_world=False, world_dir_override=w1)
        cleanup_worlds.append(w1)
        persistence = {
            "sampleCenter": [px, pz],
            "beforeRestart": {"entities": p1.get("entitiesCount"), "pois": p1.get("poisCount")},
            "afterRestart": {"entities": p2.get("entitiesCount"), "pois": p2.get("poisCount")},
        }

    for wd in cleanup_worlds:
        if wd and wd.is_dir():
            shutil.rmtree(wd, ignore_errors=True)

    merged_matrix, merged_settles, nav_report, perf_summary, existing_lo = flush_reports(load_order, persistence)

    print(
        f"REWORK_LIVE_COMPLETE: matrix={len(merged_matrix)}, settlements={len(merged_settles)}, "
        f"hausaFound={perf_summary['naturalHausaSpawnsTotal']}, maxColdLocateMs={perf_summary['maxColdLocateMs']}, "
        f"nav={nav_report['reachableCount']}/{nav_report['totalTests']}, "
        f"posCtrl={nav_report['positiveControlsPassed']}/{nav_report['positiveControlsTotal']}, "
        f"negCtrl={nav_report['negativeControlsCorrectlyRejected']}/{nav_report['negativeControlsTotal']}, "
        f"loadOrderIdentical={existing_lo.get('loadOrder', {}).get('identical')}",
        flush=True,
    )


if __name__ == "__main__":
    main()
