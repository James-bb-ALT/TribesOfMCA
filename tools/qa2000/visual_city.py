"""Locate and capture a naturally generated Nordic settlement across seeds."""
import math
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import time

repo = Path(__file__).resolve().parents[2]
qa = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
seed = sys.argv[1] if len(sys.argv) > 1 else "713"
results = repo / f"dist/qa-1606/nordic_seed_{seed}"
results.mkdir(parents=True, exist_ok=True)
server_log = repo / "dist/qa-1606/visual/server.log"
server_out = results / "launcher.log"
java = Path.home() / ".jdks/temurin-17/bin/java.exe"

env = os.environ.copy()
env["QA2000_SEED"] = seed
server = subprocess.Popen(
    [sys.executable, str(Path(__file__).with_name("run.py")), "visual", "--keep"],
    cwd=repo, env=env, stdout=server_out.open("w", encoding="utf-8"), stderr=subprocess.STDOUT,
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
    match = wait_for(lambda: re.search(r"QA2000_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "Done (" in content(server_out), 240)

    loc_match = wait_for(
        lambda: re.search(r"QA2000\] NORDIC (-?\d+) (-?\d+) (-?\d+) (\d+)", content(server_out)),
        200,
    )
    vx, vy, vz, pieces = map(int, loc_match.groups())
    print(f"Seed {seed}: located Nordic settlement at ({vx}, {vy}, {vz}) with {pieces} pieces", flush=True)
    wait_for(lambda: "[QA2000] ALL_PASS" in content(server_log), 120)

    game = instance / "client"
    shutil.copytree(instance / "mods", game / "mods")
    (game / "options.txt").write_text(
        "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:12\ntutorialStep:none\nrenderClouds:false\n",
        encoding="utf-8",
    )
    args = (qa / "client/launch.args").read_text(encoding="utf-8").splitlines()
    args = [line for line in args if not line.strip().startswith(('"-Xms', '"-Xmx'))]
    args[0:0] = ['"-Xms1G"', '"-Xmx5G"']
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
    args.insert(0, '"-Dqa2000.visual=true"')
    args.insert(0, '"-Dqa2000.port=25589"')
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")

    with (results / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@" + str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(server_log), 180)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear",
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")
        command(f"tp TribesVqa2 {vx} {vy + 45} {vz}")
        time.sleep(10)

        cameras = [
            ("aerial_overview", vx, vy + 55, vz - 38, 0.0, 56.0),
            ("aerial_iso", vx - 42, vy + 36, vz + 42, -135.0, 38.0),
            ("plaza_ground", vx, vy + 22, vz - 12, 0.0, 14.0),
            ("gate_approach", vx, vy + 23, vz + 52, 180.0, 12.0),
        ]
        request = game / "capture-request.txt"
        for i, (name, cx, cy, cz, yaw, pitch) in enumerate(cameras):
            teleports = content(server_log).count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx:.2f} {cy:.2f} {cz:.2f} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(server_log).count("Teleported TribesVqa2 to") > teleports, 25)
            time.sleep(5 if i == 0 else 3)
            request.write_text(f"frame-{i}", encoding="ascii")
            image = game / "screenshots" / f"frame-{i}.png"
            wait_for(lambda: complete_png(image), 35)
            target = results / f"{name}.png"
            shutil.copy2(image, target)
            print(f"Captured {target.name}", flush=True)
finally:
    if client is not None and client.poll() is None:
        client.terminate()
        client.wait(timeout=15)
    if queue is not None and server.poll() is None:
        command("stop")
    server.wait(timeout=45)
