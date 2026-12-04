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
results = repo / "dist/qa-1600/visual"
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
    match = wait_for(lambda: re.search(r"QA1600_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "Done (" in content(server_out), 300)
    x,y,z=0,-62,0
    game = instance / "client"
    shutil.copytree(instance / "mods", game / "mods")
    (game / "config").mkdir(parents=True, exist_ok=True)
    (game / "config/fml.toml").write_text('earlyWindowControl=false\n', encoding="utf-8")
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
    args.insert(0, '"-Dqa1600.visual=true"')
    argfile = game / "launch.args"
    argfile.write_text("\n".join(args), encoding="utf-8")
    command("defaultgamemode spectator")
    with (results / "client.log").open("w", encoding="utf-8") as log:
        client = subprocess.Popen([str(java), "@"+str(argfile)], cwd=game, stdout=log, stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(results / "server.log"), 120)
        command("gamemode spectator TribesVqa2", "time set noon", "weather clear",
                "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")
        subject_cameras = {}
        modules=("oga_small","oga_medium","oga_large","tatyi_communal_house","opy_prayer_house","kitchen_work_shelter","raised_granary","farm_shelter")
        manifest=__import__('json').loads((repo/'docs/villages-1600-prototypes.json').read_text())
        for i,name in enumerate(modules):
            for variant,dz in (("before",80),("after",0)):
                ident=("rev16_" if variant=="after" else "")+name
                command(f"place template tribesofmca:modular/guarani/{ident} {i*80} -63 {dz}")
            row=manifest['templates'][i]
            # Look up by ID since communal/work buildings use their own ordering.
            row=next(r for r in manifest['templates'] if r['id'].endswith('/rev16_'+name))
            w,h,d=row['size'];cx=i*80+w/2;cz=d/2;target=-62+6
            for view,dx,dy,dz in (("front_iso",-22,19,-25),("rear_iso",22,19,25),("front",0,8,-28),("side",28,8,0),("top",0,35,0),("interior",0,4,-2)):
                cy=-62+dy
                yaw=math.degrees(math.atan2(dx,-dz)) if dx or dz else 0
                pitch=math.degrees(math.atan2(cy-target,math.hypot(dx,dz))) if dx or dz else 90
                subject_cameras[name+'_'+view]=(cx+dx,cy,cz+dz,yaw,pitch)
            subject_cameras[name+'_before']=(cx-22,-43,cz+80-25,math.degrees(math.atan2(-22,25)),math.degrees(math.atan2(13,math.hypot(22,25))))
            # Interiors need eye-height views rather than the exterior focal point.
            subject_cameras[name+'_interior']=(cx,-60,cz-2,0,10)
            if name=='raised_granary':subject_cameras[name+'_interior']=(cx,-56,7.5,0,15)
            if name=='farm_shelter':subject_cameras[name+'_interior']=(cx,-60,13,0,10)
        time.sleep(8)
        request=game/"capture-request.txt"
        for i,(name,(cx,cy,cz,yaw,pitch)) in enumerate(subject_cameras.items()):
            teleports=content(results/"server.log").count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx} {cy} {cz} {yaw:.2f} {pitch:.2f}")
            wait_for(lambda: content(results/"server.log").count("Teleported TribesVqa2 to")>teleports, 25)
            time.sleep(12 if i==0 or False else 3)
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
