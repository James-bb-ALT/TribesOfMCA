"""Capture 30 real Overworld settlements (5 per culture across seeds 713 & 2024) and build 6 comparative boards."""
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import time
from PIL import Image, ImageDraw

repo = Path(__file__).resolve().parents[1]
qa = Path(os.environ["TEMP"]) / "tribesofmca-qa-stack"
out_root = Path(os.environ.get("QA2300_OUTPUT", repo / "dist/qa-2300-ambientation"))
out_root.mkdir(parents=True, exist_ok=True)
java = Path.home() / ".jdks/temurin-17/bin/java.exe"

DEFAULT_CULTURES = ["guarani", "haudenosaunee", "hausa", "maya", "nordic", "pirates"]
CULTURES = os.environ.get("QA2300_CULTURES", ",".join(DEFAULT_CULTURES)).split(",")
DEFAULT_SEED_PASSES = [
    ("713", [(0, 0), (8000, 8000)]),
    ("2024", [(0, 0), (8000, -8000), (-8000, 8000)]),
]
requested_seeds = os.environ.get("QA2300_SEEDS")
SEED_PASSES = [row for row in DEFAULT_SEED_PASSES if not requested_seeds or row[0] in requested_seeds.split(",")]


def wait_for(predicate, seconds, proc=None):
    deadline = time.monotonic() + seconds
    while time.monotonic() < deadline:
        result = predicate()
        if result:
            return result
        if proc is not None and proc.poll() is not None:
            raise RuntimeError("Process exited unexpectedly")
        time.sleep(0.5)
    raise TimeoutError("Timed out waiting for predicate")


def complete_png(path):
    try:
        with path.open("rb") as f:
            f.seek(-12, 2)
            return f.read() == b"\x00\x00\x00\x00IEND\xaeB\x60\x82"
    except OSError:
        return False


def content(path):
    return path.read_text(encoding="utf-8", errors="replace") if path.exists() else ""


def run_seed_pass(seed, anchors, manifest_rows):
    env = os.environ.copy()
    env["QA2100_SEED"] = seed
    if os.environ.get("TRIBES_QA_JAR"):
        env["TRIBES_QA_JAR"] = os.environ["TRIBES_QA_JAR"]
    server_out = out_root / f"launcher_{seed}.log"
    server = subprocess.Popen(
        [sys.executable, str(repo / "tools/qa2100/run.py"), "visual", "--keep"],
        cwd=repo, env=env, stdout=server_out.open("w", encoding="utf-8"), stderr=subprocess.STDOUT,
    )
    client = None
    try:
        srv_out = wait_for(lambda: server_out.read_text(encoding="utf-8", errors="replace") if "QA2100_RUN=" in content(server_out) else None, 60, server)
        instance = Path(re.search(r"QA2100_RUN=(.+)", srv_out).group(1).strip())
        queue = instance / "commands.txt"
        srv_log = instance / "logs/latest.log"
        wait_for(lambda: "Done (" in content(srv_log), 240, server)

        game = instance / f"qa2300-client-{seed}"
        game.mkdir()
        shutil.copytree(instance / "mods", game / "mods")
        (game / "config").mkdir()
        (game / "config/fml.toml").write_text("earlyWindowControl=false\n", encoding="ascii")
        (game / "options.txt").write_text(
            "version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:8\n"
            "tutorialStep:none\nrenderClouds:false\nfov:-0.3\nbobView:false\nsoundCategory_master:0.0\n",
            encoding="ascii",
        )

        args = (qa / "client/launch.args").read_text(encoding="utf-8").splitlines()
        cache = Path(os.environ["APPDATA"]) / "ModrinthApp/meta"
        prefix = str(qa / "client").replace("\\", "\\\\") + "\\\\"
        pattern = re.compile(re.escape(prefix) + r'[^;"\r\n]+?\.jar')

        def resolve(match):
            original = Path(match.group().replace("\\\\", "\\"))
            if original.is_file():
                return match.group()
            relative = original.relative_to(qa / "client")
            alternate = cache / relative
            if relative.as_posix() == "versions/1.20.1/1.20.1.jar":
                alternate = game / "1.20.1.jar"
                if not alternate.exists():
                    shutil.copy2(cache / "versions/1.20.1-47.4.28/1.20.1-47.4.28.jar", alternate)
            return str(alternate).replace("\\", "\\\\") if alternate.exists() else match.group()

        args = [pattern.sub(resolve, line) for line in args]
        args = [('"-Xmx1792M"' if "-Xmx" in line else '"-Xms256M"' if "-Xms" in line else line) for line in args]
        args[args.index('"--gameDir"') + 1] = '"' + str(game).replace("\\", "\\\\") + '"'
        args[:0] = ['"-Dqa2100.visual=true"']
        args += ['"--server"', '"127.0.0.1"', '"--port"', '"25579"']
        argfile = game / "launch.args"
        argfile.write_text("\n".join(args), encoding="utf-8")

        def send(*lines):
            with queue.open("a", encoding="utf-8") as f:
                for line in lines:
                    f.write(line + "\n")

        client = subprocess.Popen([str(java), "@" + str(argfile)], cwd=game,
                                  stdout=(out_root / f"client_{seed}.log").open("w", encoding="utf-8"),
                                  stderr=subprocess.STDOUT)
        wait_for(lambda: "TribesVqa2 joined the game" in content(srv_log), 180, client)
        send("gamemode spectator TribesVqa2", "time set noon", "weather clear",
             "gamerule doDaylightCycle false", "gamerule doWeatherCycle false")

        frame_idx = 0
        request = game / "capture-request.txt"
        seen_coords = set()

        for culture in CULTURES:
            for a_idx, (ax, az) in enumerate(anchors):
                send(f"tp TribesVqa2 {ax} 130 {az}")
                time.sleep(1.5)
                before_loc = content(srv_log).count(f"tribesofmca:{culture}_village")
                send(f"locate structure tribesofmca:{culture}_village")
                found_line = wait_for(
                    lambda: next(
                        (ln for ln in reversed(content(srv_log).splitlines())
                         if f"tribesofmca:{culture}_village" in ln and "The nearest" in ln),
                        None
                    ) if content(srv_log).count(f"tribesofmca:{culture}_village") > before_loc else None,
                    60, server
                )
                m = re.search(r"\[(-?\d+),\s*~,\s*(-?\d+)\]", found_line)
                if not m:
                    continue
                vx, vz = int(m.group(1)), int(m.group(2))
                if (culture, vx, vz) in seen_coords:
                    # Offset anchor slightly if same village returned
                    vx += 2000
                    continue
                seen_coords.add((culture, vx, vz))

                # Teleport above village so chunks generate and settle
                send(f"tp TribesVqa2 {vx} 135 {vz}")
                time.sleep(7.0)

                sdir = out_root / culture / f"seed_{seed}_a{a_idx}"
                sdir.mkdir(parents=True, exist_ok=True)
                views = [
                    ("aerea", vx - 55, 118, vz - 55, -45.0, 32.0),
                    ("superior", vx, 155, vz, 0.0, 88.0),
                    ("solo", vx + 6, 86, vz + 26, 155.0, 12.0),
                ]
                for vname, cx, cy, cz, yaw, pitch in views:
                    tcount = content(srv_log).count("Teleported TribesVqa2 to")
                    send(f"tp TribesVqa2 {cx:.1f} {cy:.1f} {cz:.1f} {yaw:.1f} {pitch:.1f}")
                    wait_for(lambda: content(srv_log).count("Teleported TribesVqa2 to") > tcount, 25, server)
                    time.sleep(3.0)
                    request.write_text(f"frame-{frame_idx}", encoding="ascii")
                    img = game / "screenshots" / f"frame-{frame_idx}.png"
                    wait_for(lambda: complete_png(img), 35, client)
                    shutil.copy2(img, sdir / f"{vname}.png")
                    frame_idx += 1
                    print(f"Captured {culture}/seed_{seed}_a{a_idx}/{vname}.png at ({vx},{vz})", flush=True)

                manifest_rows.append({
                    "culture": culture,
                    "seed": seed,
                    "anchor": [ax, az],
                    "located": [vx, vz],
                    "dir": str(sdir.relative_to(out_root)),
                })

        send("stop")
        server.wait(timeout=30)
    finally:
        if client is not None and client.poll() is None:
            client.terminate()
        if server.poll() is None:
            server.terminate()


def main():
    manifest_rows = []
    for seed, anchors in SEED_PASSES:
        run_seed_pass(seed, anchors, manifest_rows)

    (out_root / "manifest.json").write_text(json.dumps(manifest_rows, indent=2) + "\n", encoding="utf-8")

    # Build 6 comparative boards (5 settlements x 3 views per culture)
    for culture in CULTURES:
        rows = [r for r in manifest_rows if r["culture"] == culture]
        if not rows:
            continue
        bw, bh = 380, 230
        board = Image.new("RGB", (bw * 3 + 40, len(rows) * (bh + 32) + 20), (24, 24, 28))
        draw = ImageDraw.Draw(board)
        for idx, row in enumerate(rows):
            y0 = 16 + idx * (bh + 32)
            sdir = out_root / row["dir"]
            for col, vname in enumerate(["aerea", "superior", "solo"]):
                p = sdir / f"{vname}.png"
                if not p.exists():
                    continue
                img = Image.open(p).convert("RGB").resize((bw, bh), Image.Resampling.LANCZOS)
                x0 = 12 + col * (bw + 10)
                board.paste(img, (x0, y0 + 18))
                draw.text((x0 + 4, y0 + 2), f"seed {row['seed']} ({row['located'][0]},{row['located'][1]}) - {vname}", fill=(235, 235, 235))
        board.save(out_root / f"comparativo_{culture}.png")
    print("All 6 comparative settlement boards generated.", flush=True)


if __name__ == "__main__":
    main()
