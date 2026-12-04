"""Capture real Minecraft 1.20.1 interior screenshots and civilization boards across all 6 cultures."""
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import time
import nbtlib
from PIL import Image, ImageDraw

repo = Path(__file__).resolve().parents[1]
qa = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
out_root = repo / "dist/qa-2200-interiores"
out_root.mkdir(parents=True, exist_ok=True)
server_out = out_root / "launcher.log"
java = Path.home() / ".jdks/temurin-17/bin/java.exe"

STRUCTS = repo / "src/main/resources/data/tribesofmca/structures/modular"

TARGETS = {
    "guarani": [
        "rev16_oga_small", "rev16_oga_medium", "rev16_oga_large",
        "rev16_tatyi_communal_house", "rev16_opy_prayer_house",
        "rev16_kitchen_work_shelter", "rev16_raised_granary", "rev16_farm_shelter",
    ],
    "haudenosaunee": [
        "rev17_bark_longhouse_small", "rev17_bark_longhouse_medium", "rev17_bark_longhouse_large",
        "rev17_arched_council_house", "rev17_stilt_granary", "rev17_open_workshop",
    ],
    "hausa": [
        "rev18_gida_small", "rev18_gida_medium", "rev18_gida_large",
        "rev18_mosque", "rev18_royal_palace", "rev18_suq_market", "rev18_granary_court",
    ],
    "maya": [
        "rev19_pyramid_temple", "rev19_courtyard_palace", "rev19_round_observatory",
        "rev19_thatched_home_small", "rev19_thatched_home_medium", "rev19_thatched_home_large",
        "rev19_terrace_workyard",
    ],
    "nordic": [
        "rev20_timber_longhouse_small", "rev20_timber_longhouse_medium", "rev20_timber_longhouse_large",
        "rev20_chieftain_hall", "rev20_smithy", "rev20_barn_stable", "rev20_carpentry_workshop",
    ],
    "pirates": [
        "rev21_house_small", "rev21_house_medium", "rev21_house_large",
        "rev21_captains_tavern", "rev21_cargo_warehouse", "rev21_sailmakers_loft",
        "rev21_covered_shipyard", "rev21_coastal_fort", "rev21_captains_residence",
    ],
}

server = subprocess.Popen(
    [sys.executable, str(repo / "tools/qa2100/run.py"), "flat", "--keep"],
    cwd=repo, stdout=server_out.open("w", encoding="utf-8"), stderr=subprocess.STDOUT,
)
client = None
queue = None


def wait_for(predicate, seconds):
    deadline = time.monotonic() + seconds
    while time.monotonic() < deadline:
        result = predicate()
        if result:
            return result
        if server.poll() is not None or (client is not None and client.poll() is not None):
            raise RuntimeError("Minecraft process exited; inspect logs")
        time.sleep(1)
    raise TimeoutError("Minecraft QA timed out; inspect logs")


def content(path):
    return path.read_text(encoding="utf-8", errors="replace") if path.is_file() else ""


def complete_png(path):
    try:
        with path.open("rb") as file:
            file.seek(-12, os.SEEK_END)
            return file.read() == b"\x00\x00\x00\x00IEND\xaeB\x60\x82"
    except OSError:
        return False


def command(*lines):
    with queue.open("a", encoding="utf-8") as target:
        for line in lines:
            target.write(line + "\n")


try:
    match = wait_for(lambda: re.search(r"QA2100_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "Done (" in content(server_out), 240)
    game = instance / "client"
    shutil.copytree(instance / "mods", game / "mods")
    (game / "options.txt").write_text(
        "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:10\ntutorialStep:none\nrenderClouds:false\n",
        encoding="utf-8",
    )
    args = (qa / "client/launch.args").read_text(encoding="utf-8").splitlines()
    cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
    prefix = str(qa / "client").replace("\\", "\\\\") + "\\\\"
    jar_pattern = re.compile(re.escape(prefix) + r"[^;\"\r\n]+?\.jar")

    def resolve_jar(m):
        original = Path(m.group().replace("\\\\", "\\"))
        if original.is_file():
            return m.group()
        relative = original.relative_to(qa / "client")
        alternate = cache / relative
        if relative.as_posix() == "versions/1.20.1/1.20.1.jar":
            alternate = game / "1.20.1.jar"
            source = cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar"
            if not alternate.is_file():
                shutil.copy2(source, alternate)
        return str(alternate).replace("\\", "\\\\") if alternate.is_file() else m.group()

    args = [jar_pattern.sub(resolve_jar, line) for line in args]
    args[args.index('"--gameDir"') + 1] = '"' + str(game).replace("\\", "\\\\") + '"'
    args.insert(0, '"-Dqa2100.visual=true"')
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")

    with (out_root / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@" + str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        srv_log = instance / "logs/latest.log"
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 180)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear",
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")

        cameras = []
        manifest_rows = []
        for c_idx, (culture, names) in enumerate(TARGETS.items()):
            bz = c_idx * 64
            for m_idx, name in enumerate(names):
                bx = m_idx * 48
                nbt = nbtlib.load(STRUCTS / culture / f"{name}.nbt")
                w, h, d = map(int, nbt["size"])
                command(f"tp TribesVqa2 {bx + w / 2:.1f} -50 {bz + d / 2:.1f}")
                time.sleep(1.0)
                command(f"place template tribesofmca:modular/{culture}/{name} {bx} -62 {bz}")
                cx, cz = bx + w / 2.0, bz + d / 2.0
                # Entry view (looking inward) and reverse view (looking toward entry)
                y_eye = -62 + (6.8 if "stilt_granary" in name or "raised_granary" in name else (16.5 if "pyramid_temple" in name else 4.5))
                z_in, z_rev = bz + d * 0.72, bz + d * 0.28
                yaw_in, yaw_rev, pitch = 180.0, 0.0, 8.0
                if culture == "guarani" and ("oga_" in name or "tatyi_" in name):
                    z_rev, pitch = bz + d * 0.44, 5.0
                elif "stilt_granary" in name:
                    cx, y_eye = bx + 3.2, -62 + 6.6
                elif culture == "hausa":
                    y_eye = -62 + (5.2 if "mosque" in name else 4.8)
                    z_in, z_rev = bz + d * 0.62, bz + d * 0.42
                elif "pyramid_temple" in name:
                    z_in, z_rev = bz + d * 0.50, bz + d * 0.50
                    yaw_in, yaw_rev = 0.0, 180.0
                elif "round_observatory" in name:
                    y_eye = -62 + 9.2
                    z_in, z_rev = bz + d * 0.55, bz + d * 0.45
                elif "house_large" in name or "captains_residence" in name:
                    y_eye = -62 + 4.8
                    z_in, z_rev = bz + d * 0.58, bz + d * 0.38
                cameras.append((culture, name, "entrada", cx, y_eye, z_in, yaw_in, pitch))
                cameras.append((culture, name, "inversa", cx, y_eye, z_rev, yaw_rev, pitch))
                manifest_rows.append({"culture": culture, "id": name, "size": [w, h, d], "views": ["entrada.png", "inversa.png"]})

        time.sleep(5)
        request = game / "capture-request.txt"
        for i, (culture, name, view, cx, cy, cz, yaw, pitch) in enumerate(cameras):
            teleports = content(srv_log).count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx:.2f} {cy:.2f} {cz:.2f} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > teleports, 25)
            time.sleep(4 if i == 0 else 2)
            request.write_text(f"frame-{i}", encoding="ascii")
            image = game / "screenshots" / f"frame-{i}.png"
            wait_for(lambda: complete_png(image), 35)
            tdir = out_root / culture / name
            tdir.mkdir(parents=True, exist_ok=True)
            shutil.copy2(image, tdir / f"{view}.png")
            print(f"Captured {culture}/{name}/{view}.png", flush=True)

        (out_root / "manifest.json").write_text(json.dumps(manifest_rows, indent=2) + "\n", encoding="utf8")

        # Generate one board per civilization
        for culture, names in TARGETS.items():
            bw, bh = 420, 260
            board = Image.new("RGB", (bw * 2 + 30, len(names) * (bh + 32) + 20), (24, 24, 28))
            draw = ImageDraw.Draw(board)
            for idx, name in enumerate(names):
                y = 14 + idx * (bh + 32)
                e_img = Image.open(out_root / culture / name / "entrada.png").resize((bw, bh), Image.Resampling.LANCZOS)
                r_img = Image.open(out_root / culture / name / "inversa.png").resize((bw, bh), Image.Resampling.LANCZOS)
                board.paste(e_img, (10, y + 20))
                board.paste(r_img, (bw + 20, y + 20))
                draw.text((14, y + 4), f"{name} — entrada", fill=(230, 220, 195))
                draw.text((bw + 24, y + 4), f"{name} — inversa", fill=(195, 225, 230))
            board.save(out_root / f"prancha_interiores_{culture}.png")
        print("All 6 civilization interior boards generated.")
finally:
    if client is not None and client.poll() is None:
        client.terminate()
        client.wait(timeout=15)
    if queue is not None and server.poll() is None:
        command("stop")
    server.wait(timeout=45)
