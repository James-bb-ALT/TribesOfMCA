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
results = repo / "dist/qa-1500/visual"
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
    match = wait_for(lambda: re.search(r"QA1500_RUN=(.+)", content(server_out)), 40)
    instance = Path(match.group(1).strip())
    queue = instance / "commands.txt"
    wait_for(lambda: "[QA1500] ALL_PASS" in content(server_out), 800)
    camera = re.search(r"QA1500\] CAMERA (-?\d+) (-?\d+) (-?\d+) (\w+)", content(server_out))
    if not camera:
        raise RuntimeError("No natural village camera coordinates")
    x,y,z = map(int,camera.groups()[:3])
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
    args.insert(0, '"-Dqa1500.visual=true"')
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
            r"QA1500\] CLOSEUP (\w+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (\w+)",content(server_out))}
        for name in ("caribbean_house_small","caribbean_house_medium","captains_residence",
                     "caribbean_tavern","crane_warehouse","covered_shipyard",
                     "coastal_watchtower","coastal_fort","caribbean_square",
                     "sloop","brigantine","galleon"):
            cx,base_y,top,cz=map(int,observed[name][:4])
            u,v=directions[observed[name][4]]
            ship=name in ("sloop","brigantine","galleon")
            distance=({"sloop":22,"brigantine":27,"galleon":32}[name] if ship else 26)
            side=distance*.65 if ship else 10
            cy=top+5 if ship else top+6
            dx,dz=u*distance-v*side,v*distance+u*side
            yaw=math.degrees(math.atan2(dx,-dz))
            pitch=math.degrees(math.atan2(cy-(base_y+(top-base_y)*.5 if ship else base_y+5),math.hypot(dx,dz)))
            subject_cameras[name]=(cx+dx,cy,cz+dz,yaw,pitch)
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
        # Pose only the visual world's crew after the active-AI checks and wide
        # captures. Production templates retain normal AI and natural positions.
        bounds={m[0]:tuple(map(int,m[1:])) for m in re.findall(
            r"QA1500\] SAMPLE (\w+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+)",content(server_out))}
        for number,(name,w,d,count) in enumerate((("sloop",11,25,3),("brigantine",15,39,5),("galleon",19,51,7))):
            ax,ay,az,bx,by,bz=bounds[name]
            rotation=observed[name][4]
            def world(lx,lz):
                return {"NONE":(ax+lx,az+lz),"CLOCKWISE_90":(bx-lz,az+lx),
                        "CLOCKWISE_180":(bx-lx,bz-lz),"COUNTERCLOCKWISE_90":(ax+lz,bz-lx)}[rotation]
            uuids=re.findall(r"QA1500\] PASS crew_onboard_and_active "+name+r" ([a-f0-9-]{36})",content(server_out))
            assert len(uuids)==count
            line=8 if count==7 else 6
            facing={"NONE":180,"CLOCKWISE_90":-90,"CLOCKWISE_180":0,"COUNTERCLOCKWISE_90":90}[rotation]
            for index,uid in enumerate(uuids):
                px,pz=world(w//2-(count-1)//2+index,line)
                command(f"data merge entity {uid} {{NoAI:1b}}",f"tp {uid} {px+.5} {ay+6} {pz+.5} {facing} 0")
            cx,cz=world(w//2,line-9)
            teleports=content(results/"server.log").count("Teleported TribesVqa2 to")
            command(f"tp TribesVqa2 {cx+.5} {ay+9} {cz+.5} {(facing+180)%360} 13")
            wait_for(lambda: content(results/"server.log").count("Teleported TribesVqa2 to")>teleports,25)
            time.sleep(4)
            frame=f"frame-{20+number}"
            request.write_text(frame,encoding="ascii")
            image=game/"screenshots"/(frame+".png")
            wait_for(lambda:complete_png(image),35)
            shutil.copy2(image,results/(name+"_crew.png"))
            print(f"Captured posed {name} crew",flush=True)
finally:
    if client is not None and client.poll() is None:
        client.terminate()
    if queue is not None and server.poll() is None:
        command("stop")
        server.wait(timeout=90)
