#!/usr/bin/env python3
"""Launch a standalone windowed Forge 1.20.1 client with TribesOfMCA 16.0.8 and all integration mods for interactive playtesting."""
from __future__ import annotations

import os
import re
import shutil
import subprocess
import sys
import time
from pathlib import Path

ROOT = Path(__file__).absolute().parent.parent
QA_STACK = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
PACK_MODS = Path(os.environ["APPDATA"]) / "ModrinthApp/profiles/Optimized fps/mods"
JAVA17 = Path.home() / ".jdks/temurin-17/bin/java.exe"
TRIBES_JAR = ROOT / "build/libs/TribesOfMCA-Forge-1.20.1-16.0.8.jar"
GAME_DIR = Path(os.environ["TEMP"]) / "tribesofmca-interactive-playtest"

PATTERNS = [
    "minecraft-comes-alive-*", "architectury-9*",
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
    "structure_layout_optimizer-forge-*", "superchunk-forge-*", "ferritecore-*", "tonistructures-*",
]


def prepare_instance() -> tuple[Path, list[str]]:
    if not TRIBES_JAR.is_file():
        raise FileNotFoundError(f"Missing mod JAR: {TRIBES_JAR}")
    if not (QA_STACK / "client/launch.args").is_file():
        raise FileNotFoundError(f"Missing QA client stack: {QA_STACK / 'client/launch.args'}")

    GAME_DIR.mkdir(parents=True, exist_ok=True)
    mods_dir = GAME_DIR / "mods"
    if mods_dir.exists():
        shutil.rmtree(mods_dir)
    mods_dir.mkdir()

    loaded_names = [TRIBES_JAR.name]
    shutil.copy2(TRIBES_JAR, mods_dir / TRIBES_JAR.name)

    for pat in PATTERNS:
        found = sorted(p for p in PACK_MODS.glob(pat) if p.name.endswith(".jar"))
        if found:
            shutil.copy2(found[0], mods_dir / found[0].name)
            loaded_names.append(found[0].name)

    cfg_dir = GAME_DIR / "config"
    cfg_dir.mkdir(exist_ok=True)
    (cfg_dir / "fml.toml").write_text("earlyWindowControl=false\n", encoding="ascii")

    opts = GAME_DIR / "options.txt"
    if not opts.exists():
        opts.write_text(
            "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:12\n"
            "tutorialStep:none\nsoundCategory_master:0.5\n",
            encoding="ascii",
        )

    args = (QA_STACK / "client/launch.args").read_text(encoding="utf-8").splitlines()
    cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
    prefix = str(QA_STACK / "client").replace("\\", "\\\\") + "\\\\"
    pat = re.compile(re.escape(prefix) + r'[^;"\r\n]+?\.jar')

    def resolve(m: re.Match[str]) -> str:
        orig = Path(m.group().replace("\\\\", "\\"))
        if orig.is_file():
            return m.group()
        rel = orig.relative_to(QA_STACK / "client")
        alt = cache / rel
        if rel.as_posix() == "versions/1.20.1/1.20.1.jar":
            alt = GAME_DIR / "1.20.1.jar"
            if not alt.exists():
                shutil.copy2(cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar", alt)
        return str(alt).replace("\\", "\\\\") if alt.exists() else m.group()

    args = [pat.sub(resolve, ln) for ln in args]
    args = [('"-Xmx4096M"' if "-Xmx" in ln else '"-Xms512M"' if "-Xms" in ln else ln) for ln in args]
    args[args.index('"--gameDir"') + 1] = '"' + str(GAME_DIR).replace("\\", "\\\\") + '"'
    for flag, val in [('"--width"', '"1600"'), ('"--height"', '"900"')]:
        if flag in args:
            args[args.index(flag) + 1] = val
        else:
            args += [flag, val]

    argfile = GAME_DIR / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    return argfile, loaded_names


def main() -> int:
    argfile, loaded_names = prepare_instance()
    if "--prepare-only" in sys.argv:
        print(f"PREPARED_ARGS={argfile}")
        print(f"GAME_DIR={GAME_DIR}")
        print(f"MODS_COUNT={len(loaded_names)}")
        return 0
    latest_log = GAME_DIR / "logs/latest.log"
    if latest_log.exists():
        latest_log.unlink()

    creationflags = subprocess.DETACHED_PROCESS | subprocess.CREATE_NEW_PROCESS_GROUP
    proc = subprocess.Popen(
        [str(JAVA17), f"@{argfile}"],
        cwd=str(GAME_DIR),
        stdout=subprocess.DEVNULL,
        stderr=subprocess.DEVNULL,
        creationflags=creationflags,
        close_fds=True,
    )

    # Wait up to 45s to verify Forge reaches LWJGL / Mod loading cleanly without crashing
    deadline = time.monotonic() + 45.0
    window_started = False
    while time.monotonic() < deadline:
        if proc.poll() is not None:
            print(f"LAUNCH_FAILED: exited early with code {proc.returncode}")
            return 1
        if latest_log.is_file():
            txt = latest_log.read_text(encoding="utf-8", errors="replace")
            if "Backend library: LWJGL" in txt or "Narrator" in txt or "Sound engine started" in txt:
                window_started = True
            if "Sound engine started" in txt or "Created: 2048x" in txt or "Created: 1024x" in txt:
                break
        time.sleep(1.0)

    print(f"LAUNCHED_PID={proc.pid}")
    print(f"GAME_DIR={GAME_DIR}")
    print(f"MODS_COUNT={len(loaded_names)}")
    print(f"WINDOW_STARTED={window_started}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
