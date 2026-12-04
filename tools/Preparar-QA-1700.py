"""Prepare Haudenosaunee flat-world (54+9 views) and natural-village QA capture harness."""
from pathlib import Path
import json

root = Path(__file__).resolve().parent
out = root / 'qa1700'
out.mkdir(exist_ok=True)

for name in ('probe.init.gradle', 'java/qa/VisualProbe.java', 'resources/META-INF/mods.toml', 'resources/pack.mcmeta'):
    p = out / name
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text((root / 'qa1500' / name).read_text(encoding='utf8').replace('1500', '1700'), encoding='utf8')

(out / 'java/qa/Probe.java').write_text(
    'package qa;\n@net.minecraftforge.fml.common.Mod("tribesqa1700")\npublic final class Probe {}\n',
    encoding='utf8',
)

run_py = (root / 'qa1500/run.py').read_text(encoding='utf8')
run_py = run_py.replace('1500', '1700').replace('TribesOfMCA-Forge-1.20.1-17.0.0-rc.1.jar', 'TribesOfMCA-Forge-1.20.1-16.0.0-dev.1.jar')
run_py = run_py.replace("ports={'minimal':'25577','terrain':'25578','visual':'25579'}", "ports={'minimal':'25577','terrain':'25578','visual':'25579','flat':'25580'}")
run_py = run_py.replace("level-type=minecraft:normal", "level-type=' + ('minecraft:flat' if mode=='flat' else 'minecraft:normal') + '")
run_py = run_py.replace("level-seed=713", "level-seed=' + os.environ.get('QA1700_SEED', '713') + '")
run_py = run_py.replace("if '[QA1700] ALL_PASS' in line:passed=True;done.set()", "if 'Done (' in line:passed=True;done.set()")
(out / 'run.py').write_text(run_py, encoding='utf8')

flat_py = '''"""Capture 6 views per rebuilt Haudenosaunee structure + before views in a flat world."""
import json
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
results = repo / "dist/qa-1700/flat"
results.mkdir(parents=True, exist_ok=True)
server_out = results / "launcher.log"
java = Path.home() / ".jdks/temurin-17/bin/java.exe"
server = subprocess.Popen(
    [sys.executable, str(Path(__file__).with_name("run.py")), "flat", "--keep"],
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
            return file.read() == b"\\x00\\x00\\x00\\x00IEND\\xaeB\\x60\\x82"
    except OSError:
        return False


def command(*lines):
    with queue.open("a", encoding="utf-8") as target:
        for line in lines:
            target.write(line + "\\n")


try:
    match = wait_for(lambda: re.search(r"QA1700_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "Done (" in content(server_out), 240)
    game = instance / "client"
    shutil.copytree(instance / "mods", game / "mods")
    (game / "options.txt").write_text(
        "version:3465\\nonboardAccessibility:false\\npauseOnLostFocus:false\\nrenderDistance:12\\ntutorialStep:none\\nrenderClouds:false\\n",
        encoding="utf-8",
    )
    args = (qa / "client/launch.args").read_text(encoding="utf-8").splitlines()
    cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
    prefix = str(qa / "client").replace("\\\\", "\\\\\\\\") + "\\\\\\\\"
    jar_pattern = re.compile(re.escape(prefix) + r"[^;\\"\\r\\n]+?\\.jar")

    def resolve_jar(m):
        original = Path(m.group().replace("\\\\\\\\", "\\\\"))
        if original.is_file():
            return m.group()
        relative = original.relative_to(qa / "client")
        alternate = cache / relative
        if relative.as_posix() == "versions/1.20.1/1.20.1.jar":
            alternate = game / "1.20.1.jar"
            source = cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar"
            if not alternate.is_file():
                shutil.copy2(source, alternate)
        return str(alternate).replace("\\\\", "\\\\\\\\") if alternate.is_file() else m.group()

    args = [jar_pattern.sub(resolve_jar, line) for line in args]
    args[args.index('"--gameDir"') + 1] = '"' + str(game).replace("\\\\", "\\\\\\\\") + '"'
    args.insert(0, '"-Dqa1700.visual=true"')
    args = [a.replace("25579", "25580") for a in args]
    argfile = game / "launch.args"
    argfile.write_text("\\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")
    with (results / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@" + str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(results / "server.log"), 120)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear",
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")

        modules = (
            "bark_longhouse_small", "bark_longhouse_medium", "bark_longhouse_large",
            "arched_council_house", "stilt_granary", "open_workshop",
            "ceremonial_plaza", "palisade_gate", "three_sisters_field",
        )
        manifest = json.loads((repo / "docs/villages-1700-haudenosaunee.json").read_text(encoding="utf-8"))
        subject_cameras = {}
        for i, name in enumerate(modules):
            bx = i * 80
            command(f"tp TribesVqa2 {bx + 5} -50 5")
            time.sleep(2)
            command(f"place template tribesofmca:modular/haudenosaunee/rev17_{name} {bx} -62 0")
            command(f"place template tribesofmca:modular/haudenosaunee/{name} {bx} -62 80")
            row = next(r for r in manifest["templates"] if r["id"].endswith("/rev17_" + name))
            w, h, d = row["size"]
            cx, cz = bx + w / 2.0, d / 2.0
            target_y = -62 + 5.5
            dist = max(w, d) * 0.72 + 8
            views = [
                ("front_iso", -dist * 0.65, 13, -dist * 0.75),
                ("rear_iso", dist * 0.65, 13, dist * 0.75),
                ("front", 0, 7, -dist * 0.85),
                ("side", dist * 0.85, 7, 0),
                ("top", 0, max(w, d) * 0.95 + 14, 0.1),
            ]
            if name in ("bark_longhouse_small", "bark_longhouse_medium", "bark_longhouse_large",
                        "arched_council_house", "stilt_granary", "open_workshop"):
                iz = 4.5 if name != "stilt_granary" else 4.5
                iy = -62 + (6.5 if name == "stilt_granary" else 4.8)
                subject_cameras[f"{name}_interior"] = (cx, iy, iz, 0.0, 2.0)
            for view, dx, dy, dz in views:
                cy = -62 + dy
                yaw = math.degrees(math.atan2(dx, -dz))
                pitch = math.degrees(math.atan2(cy - target_y, math.hypot(dx, dz)))
                subject_cameras[f"{name}_{view}"] = (cx + dx, cy, cz + dz, yaw, pitch)
            subject_cameras[f"{name}_before"] = (
                cx - dist * 0.65, -49, 80 + cz - dist * 0.75,
                math.degrees(math.atan2(-dist * 0.65, dist * 0.75)),
                math.degrees(math.atan2(7.5, dist)),
            )

        time.sleep(5)
        request = game / "capture-request.txt"
        for i, (cam_name, (cx, cy, cz, yaw, pitch)) in enumerate(subject_cameras.items()):
            teleports = content(results / "server.log").count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx:.2f} {cy:.2f} {cz:.2f} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(results / "server.log").count("Teleported TribesVqa2 to") > teleports, 25)
            time.sleep(4 if i == 0 else 2)
            request.write_text(f"frame-{i}", encoding="ascii")
            image = game / "screenshots" / f"frame-{i}.png"
            wait_for(lambda: complete_png(image), 35)
            target = results / f"{cam_name}.png"
            shutil.copy2(image, target)
            print(f"Captured {target.name}", flush=True)
finally:
    if client is not None and client.poll() is None:
        client.terminate()
        client.wait(timeout=15)
    if queue is not None and server.poll() is None:
        command("stop")
    server.wait(timeout=45)
'''
(out / 'visual_flat.py').write_text(flat_py, encoding='utf8')
print('QA1700 harness prepared.')
