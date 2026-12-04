"""Phase 3b: Real Minecraft 1.20.1 flat-world forced-template cross-check at 1920x1080."""
from __future__ import annotations

import json
import os
import re
import shutil
import subprocess
import sys
import time
from pathlib import Path
import nbtlib

ROOT = Path(__file__).resolve().parents[2]
QA_STACK = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
PACK_MODS = Path(os.environ["APPDATA"]) / "ModrinthApp/profiles/Optimized fps/mods"
JAVA17 = Path.home() / ".jdks/temurin-17/bin/java.exe"
TRIBES_JAR = ROOT / "build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar"
PROBE_JAR = ROOT / "build/reobfWorldgenAuditProbeJar/output.jar"
STRUCTS = ROOT / "src/main/resources/data/tribesofmca/structures"
OUT_DIR = ROOT / "validation/worldgen_audit/isolated_templates/flat_cross_check"

# Curated templates: compat structures + flagged defects across all 6 cultures
TARGETS = [
    ("guarani_bounty_kiosk", "tribesofmca:modular/guarani/rev16_bounty_board_kiosk"),
    ("guarani_oga_large", "tribesofmca:modular/guarani/rev16_oga_large"),
    ("guarani_catalog_bounty_post", "tribesofmca:modular/guarani/catalog_bounty_post"),
    ("guarani_catalog_cook_house", "tribesofmca:modular/guarani/catalog_cook_house"),
    ("haud_catalog_waystone", "tribesofmca:modular/haudenosaunee/catalog_waystone_monument"),
    ("hausa_bounty_kiosk", "tribesofmca:modular/hausa/rev18_bounty_board_kiosk"),
    ("hausa_gida_large", "tribesofmca:modular/hausa/rev18_gida_large"),
    ("maya_catalog_chef_house", "tribesofmca:modular/maya/catalog_chef_house"),
    ("nordic_catalog_copper_workshop", "tribesofmca:modular/nordic/catalog_copper_golem_workshop"),
    ("nordic_longhouse_large", "tribesofmca:modular/nordic/rev21_timber_longhouse_large"),
    ("pirates_catalog_apiary", "tribesofmca:modular/pirates/catalog_apiary"),
    ("pirates_captains_tavern", "tribesofmca:modular/pirates/rev22_captains_tavern"),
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


def main() -> int:
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    run_dir = Path(os.environ["TEMP"]) / "tribes-worldgen-audit" / f"flat-crosscheck-{time.strftime('%Y%m%d-%H%M%S')}"
    run_dir.mkdir(parents=True, exist_ok=True)
    shutil.copytree(QA_STACK / "server/libraries", run_dir / "libraries", copy_function=os.link)
    jopt = Path("libraries/net/sf/jopt-simple/jopt-simple/5.0.4/jopt-simple-5.0.4.jar")
    if not (run_dir / jopt).is_file():
        (run_dir / jopt).parent.mkdir(parents=True, exist_ok=True)
        shutil.copy2(QA_STACK / "client" / jopt, run_dir / jopt)
    shutil.copy2(QA_STACK / "server/eula.txt", run_dir / "eula.txt")

    mods = run_dir / "mods"
    mods.mkdir()
    patterns = [
        "minecraft-comes-alive-*", "architectury-9*",
        "waystones-forge-*", "balm-forge-*",
        "Bountiful-*", "Kambrik-*", "kotlinforforge-*",
        "FarmersDelight-*", "chefs-delight-*",
        "friendsandfoes-forge-*", "resourcefullib-forge-*",
    ]
    for pat in patterns:
        found = list(PACK_MODS.glob(pat))
        if found:
            shutil.copy2(found[0], mods / found[0].name)
    shutil.copy2(TRIBES_JAR, mods / TRIBES_JAR.name)
    shutil.copy2(PROBE_JAR, mods / PROBE_JAR.name)

    port = 25589
    (run_dir / "server.properties").write_text(
        f"level-name=world\nlevel-seed=713\nserver-port={port}\nserver-ip=127.0.0.1\n"
        "online-mode=false\nview-distance=8\nsimulation-distance=6\nspawn-protection=0\n"
        "generate-structures=false\nlevel-type=minecraft:flat\ndifficulty=peaceful\nmax-tick-time=240000\n",
        encoding="ascii",
    )

    placements = []
    cameras = []
    for idx, (label, tid) in enumerate(TARGETS):
        rel = tid.split(":", 1)[1] + ".nbt"
        nbt = nbtlib.load(STRUCTS / rel)
        w, h, d = [int(v) for v in nbt["size"]]
        bx = idx * 40
        bz = 0
        by = -60
        placements.append({"label": label, "templateId": tid, "x": bx, "y": by, "z": bz, "size": [w, h, d]})
        cx, cz = bx + w / 2.0, bz + d / 2.0
        cameras.append((f"{label}_iso", cx + w * 0.9, by + h * 0.9 + 4, cz + d * 0.9, 135.0, 26.0))
        cameras.append((f"{label}_interior", cx, by + 3.6, cz + d * 0.35, 0.0, 12.0))

    cfg_path = run_dir / "probe_cfg.json"
    probe_out = OUT_DIR / "flat_probe_report.json"
    cfg_path.write_text(json.dumps({"label": "flat_crosscheck", "templates": placements}, indent=2), encoding="utf-8")
    (run_dir / "user_jvm_args.txt").write_text(
        f"-Xms1G\n-Xmx3G\n-Dtribes.audit.mode=forced_templates\n"
        f"-Dtribes.audit.config={cfg_path}\n-Dtribes.audit.out={probe_out}\n",
        encoding="utf-8",
    )

    srv_log_out = OUT_DIR / "server_launcher.log"
    server = subprocess.Popen(
        [str(JAVA17), "@user_jvm_args.txt", "@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt", "nogui"],
        cwd=run_dir, stdin=subprocess.PIPE, stdout=srv_log_out.open("w", encoding="utf-8"), stderr=subprocess.STDOUT, text=True
    )
    client = None
    try:
        srv_log = run_dir / "logs/latest.log"
        wait_for(lambda: "Done (" in content(srv_log) and probe_out.is_file(), 240, server)

        game = run_dir / "client"
        game.mkdir()
        shutil.copytree(mods, game / "mods")
        (game / "config").mkdir()
        (game / "config/fml.toml").write_text("earlyWindowControl=false\n", encoding="ascii")
        (game / "options.txt").write_text(
            "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:8\n"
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
            stdout=(OUT_DIR / "client.log").open("w", encoding="utf-8"), stderr=subprocess.STDOUT
        )
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 180, client)

        def send(*cmds):
            assert server.stdin is not None
            for c in cmds:
                server.stdin.write(c + "\n")
            server.stdin.flush()

        send("gamemode spectator TribesVqa2", "time set noon", "weather clear",
             "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")

        req = game / "capture-request.txt"
        manifest = []
        for idx, (frame_id, cx, cy, cz, yaw, pitch) in enumerate(cameras):
            t_before = content(srv_log).count("Teleported TribesVqa2 to")
            send(f"tp TribesVqa2 {cx:.2f} {cy:.2f} {cz:.2f} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > t_before, 25, server)
            time.sleep(2.5 if idx == 0 else 1.3)
            req.write_text(frame_id, encoding="ascii")
            shot = game / "screenshots" / f"{frame_id}.png"
            wait_for(lambda: complete_png(shot), 35, client)
            dst = OUT_DIR / f"{frame_id}.png"
            shutil.copy2(shot, dst)
            manifest.append({"frame": frame_id, "png": dst.relative_to(ROOT).as_posix(), "pos": [cx, cy, cz, yaw, pitch]})
            print(f"Captured {frame_id}.png", flush=True)

        (OUT_DIR / "flat_screenshots_manifest.json").write_text(json.dumps(manifest, indent=2), encoding="utf-8")
        send("stop")
        server.wait(timeout=45)
        return 0
    finally:
        if client is not None and client.poll() is None:
            client.terminate()
        if server.poll() is None:
            server.terminate()


if __name__ == "__main__":
    raise SystemExit(main())
