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
results = repo / "dist/qa-1000/visual"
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
    match = wait_for(lambda: re.search(r"QA1000_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "[QA1000] ALL_PASS" in content(server_out), 230)
    camera = re.search(r"QA1000\] CAMERA (-?\d+) (-?\d+) (-?\d+) (\w+)", content(server_out))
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
    args.insert(0, '"-Dqa1000.visual=true"')
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")
    with (results / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@"+str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(results / "server.log"), 120)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear",
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")
        subject_cameras = {}
        directions = {"NONE":(0,-1),"CLOCKWISE_90":(1,0),
                      "CLOCKWISE_180":(0,1),"COUNTERCLOCKWISE_90":(-1,0)}
        observed = {m[0]:m[1:] for m in re.findall(
            r"QA1000\] CLOSEUP (\w+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (\w+)",content(server_out))}
        for name in ("bark_longhouse_large", "bark_longhouse_medium", "bark_longhouse_small",
                     "arched_council_house", "stilt_granary", "open_workshop",
                     "ceremonial_plaza", "palisade_gate", "three_sisters_field"):
            cx,base_y,top,cz=map(int,observed[name][:4])
            u,v=directions[observed[name][4]]
            distance=19 if name.startswith("bark_longhouse") else 17
            side=13 if name=="arched_council_house" else 9
            cy=top+7
            if name=="bark_longhouse_large":
                distance,side,cy=16,-7,top+12
            if name=="stilt_granary":
                distance,side=13,-6
            if name=="palisade_gate":
                cx-=u*10
                cz-=v*10
                distance=-14
                subject_cameras["palisade_gate_inside"]=(cx+u*16,top+5,cz+v*16,
                    math.degrees(math.atan2(u,-v)),math.degrees(math.atan2(top-base_y,16)))
            dx,dz=u*distance-v*side,v*distance+u*side
            yaw=math.degrees(math.atan2(dx,-dz))
            pitch=math.degrees(math.atan2(cy-(base_y+5),math.hypot(dx,dz)))
            subject_cameras[name]=(cx+dx,cy,cz+dz,yaw,pitch)
        cx,base_y,top,cz=map(int,observed["bark_longhouse_large"][:4])
        u,v=directions[observed["bark_longhouse_large"][4]]
        subject_cameras["interior_longhouse"]=(cx+.5+u*6,base_y+4.2,cz+.5+v*6,
                                               math.degrees(math.atan2(u,-v)),3)
        cx,base_y,_,cz=map(int,observed["arched_council_house"][:4])
        u,v=directions[observed["arched_council_house"][4]]
        dx,dz=-v*1.5-u*2,u*1.5-v*2
        subject_cameras["council_archive"]=(cx+.5-v*2+u*3,base_y+3.1,cz+.5+u*2+v*3,
                                           math.degrees(math.atan2(-dx,dz)),25)
        subject_cameras["aldeia"]=(x+.5,y+79,z-30,0,71)
        request=game/"capture-request.txt"
        for i,(name,(cx,cy,cz,yaw,pitch)) in enumerate(subject_cameras.items()):
            teleports=content(results/"server.log").count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx} {cy} {cz} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(results/"server.log").count("Teleported TribesVqa2 to")>teleports, 25)
            time.sleep(12 if i==0 or name=="aldeia" else 4)
            request.write_text(f"frame-{i}",encoding="ascii")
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
