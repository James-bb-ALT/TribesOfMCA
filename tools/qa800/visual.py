"""Render a naturally assembled village in an isolated Minecraft client."""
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
results = repo / "dist/qa-800/visual"
results.mkdir(parents=True, exist_ok=True)
server_out = results / "launcher.log"
java = Path.home() / ".jdks/temurin-17/bin/java.exe"
server = subprocess.Popen(
    [sys.executable, str(Path(__file__).with_name("run.py")), "visual", "--keep"],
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
    match = wait_for(lambda: re.search(r"QA800_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "[QA800] ALL_PASS" in content(server_out), 230)
    camera = re.search(r"QA800\] CAMERA (-?\d+) (-?\d+) (-?\d+) (\w+)", content(server_out))
    if not camera:
        raise RuntimeError("No natural village camera coordinates")
    x,y,z = map(int,camera.groups()[:3])
    game = instance / "client"
    shutil.copytree(instance / "mods", game / "mods")
    (game / "options.txt").write_text(
        "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:12\ntutorialStep:none\nrenderClouds:false\n",
        encoding="utf-8",
    )
    args = (qa / "client/launch.args").read_text(encoding="utf-8").splitlines()
    cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
    prefix = str(qa / "client").replace("\\", "\\\\") + "\\\\"
    jar_pattern = re.compile(re.escape(prefix) + r"[^;\"\r\n]+?\.jar")

    def resolve_jar(match):
        original = Path(match.group().replace("\\\\", "\\"))
        if original.is_file():
            return match.group()
        relative = original.relative_to(qa / "client")
        alternate = cache / relative
        if relative.as_posix() == "versions/1.20.1/1.20.1.jar":
            # Forge's ignore list expects the vanilla filename, otherwise both
            # vanilla and the patched client can end up as separate modules.
            alternate = game / "1.20.1.jar"
            source = cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar"
            if not alternate.is_file():
                shutil.copy2(source, alternate)
        return str(alternate).replace("\\", "\\\\") if alternate.is_file() else match.group()

    args = [jar_pattern.sub(resolve_jar, line) for line in args]
    args[args.index('"--gameDir"')+1] = '"' + str(game).replace("\\", "\\\\") + '"'
    args.insert(0, '"-Dqa800.visual=true"')
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")
    with (results / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@"+str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(results / "server.log"), 120)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear")
        subject_cameras = {"aldeia":(x,y+49,z-52,0,49)}
        directions = {"NONE":(0,-1),"CLOCKWISE_90":(1,0),
                      "CLOCKWISE_180":(0,1),"COUNTERCLOCKWISE_90":(-1,0)}
        observed = {m[0]:m[1:] for m in re.findall(
            r"QA800\] CLOSEUP (\w+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (\w+)",content(server_out))}
        for name in ("tatyi_communal_house","opy_prayer_house","kitchen_work_shelter",
                     "oga_medium","raised_granary","farm_shelter"):
            cx,base_y,top,cz=map(int,observed[name][:4])
            u,v=directions[observed[name][4]]
            distance=21 if name=="tatyi_communal_house" else 17
            dx,dz=u*distance-v*6,v*distance+u*6
            cy=top+6
            yaw=math.degrees(math.atan2(dx,-dz))
            pitch=math.degrees(math.atan2(cy-(base_y+5),math.hypot(dx,dz)))
            subject_cameras[name]=(cx+dx,cy,cz+dz,yaw,pitch)
        for i,(name,(cx,cy,cz,yaw,pitch)) in enumerate(subject_cameras.items()):
            command(f"tp TribesVqa2 {cx} {cy} {cz} {yaw:.2f} {pitch:.2f}")
            image=game/"screenshots"/f"frame-{i}.png"
            wait_for(lambda: complete_png(image),35)
            target=results/f"{name}.png"
            shutil.copy2(image,target)
            print(f"Captured {target}",flush=True)
finally:
    if client is not None and client.poll() is None:
        client.terminate()
    if queue is not None and server.poll() is None:
        command("stop")
        server.wait(timeout=90)
