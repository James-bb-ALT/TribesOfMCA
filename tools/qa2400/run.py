"""Run an isolated Forge server with the minimum public MCA runtime and the village QA probe."""
from __future__ import annotations

import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import time
from urllib.request import urlopen

ROOT = Path(__file__).resolve().parents[2]
TEMP = Path(os.environ.get("TEMP", r"C:\Windows\Temp"))
STACK = TEMP / "tribes-village-stack"
SEED = os.environ.get("TRIBES_QA_SEED", "713")
LABEL = os.environ.get("TRIBES_QA_LABEL", "run")
JAR_OVERRIDE = os.environ.get("TRIBES_QA_JAR")
SOURCE_SERVER = TEMP / "tribesofmca-qa-stack" / "server"
FORGE_ARGS = Path("libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt")
MCA_URL = "https://cdn.modrinth.com/data/1W98a849/versions/XBEkQGTd/minecraft-comes-alive-7.7.1-beta.6%2B1.20.1-universal.jar"
MCA_SHA1 = "618c86fac048679fe3adde1ff06bff1daa064e16"


def download_mca(target: Path) -> None:
    if target.exists() and hashlib.sha1(target.read_bytes()).hexdigest() == MCA_SHA1:
        return
    target.parent.mkdir(parents=True, exist_ok=True)
    with urlopen(MCA_URL, timeout=90) as response, target.open("wb") as output:
        shutil.copyfileobj(response, output)
    digest = hashlib.sha1(target.read_bytes()).hexdigest()
    if digest != MCA_SHA1:
        target.unlink(missing_ok=True)
        raise RuntimeError(f"MCA hash mismatch: {digest}")


def main() -> int:
    if len(sys.argv) > 1 and sys.argv[1] == "--prepare-only":
        prepare()
        return 0

    run = prepare()
    java = Path.home() / ".jdks/temurin-17/bin/java.exe"
    cmd = [str(java), "@user_jvm_args.txt", "@" + FORGE_ARGS.as_posix(), "nogui"]
    print(f"QA2400_RUN={run}", flush=True)
    output_path = ROOT / "dist/qa-2400" / f"server-{LABEL}-seed-{SEED}.log"
    output_path.parent.mkdir(parents=True, exist_ok=True)
    done = False
    started = time.monotonic()
    with output_path.open("w", encoding="utf-8") as log:
        process = subprocess.Popen(cmd, cwd=run, stdin=subprocess.PIPE, stdout=subprocess.PIPE,
                                   stderr=subprocess.STDOUT, text=True, encoding="utf-8", errors="replace",
                                   bufsize=1)
        try:
            assert process.stdout is not None and process.stdin is not None
            for line in process.stdout:
                print(line, end="", flush=True)
                log.write(line)
                log.flush()
                if "[QA2400] ALL_CULTURES_SCANNED" in line and not done:
                    done = True
                    process.stdin.write("stop\n")
                    process.stdin.flush()
                if time.monotonic() - started > 2400 and process.poll() is None:
                    process.stdin.write("stop\n")
                    process.stdin.flush()
                    break
            return_code = process.wait(timeout=120)
        finally:
            if process.poll() is None:
                process.kill()
        (output_path.parent / f"server-{LABEL}-seed-{SEED}.json").write_text(json.dumps({
            "seed": SEED, "exit": process.returncode, "probe_completed": done,
            "run_directory": str(run), "log": str(output_path),
        }, indent=2), encoding="utf-8")
    return 0 if return_code == 0 and done else 1


def prepare() -> Path:
    if not SOURCE_SERVER.is_dir():
        raise RuntimeError(f"Forge server library cache not found: {SOURCE_SERVER}")
    timestamp = time.strftime("%Y%m%d-%H%M%S")
    run = STACK / f"qa2400-seed-{SEED}-{timestamp}"
    run.mkdir(parents=True)
    shutil.copytree(SOURCE_SERVER / "libraries", run / "libraries", copy_function=os.link)
    jopt=Path("libraries/net/sf/jopt-simple/jopt-simple/5.0.4/jopt-simple-5.0.4.jar")
    if not (run / jopt).is_file():
        source=TEMP / "tribesofmca-qa-stack" / "client" / jopt
        if not source.is_file():
            raise RuntimeError(f"Minecraft runtime library not found: {source}")
        (run / jopt).parent.mkdir(parents=True,exist_ok=True)
        shutil.copy2(source,run / jopt)
    mca = STACK / "downloads" / "minecraft-comes-alive-7.7.1-beta.6-1.20.1.jar"
    download_mca(mca)
    (run / "mods").mkdir()
    shutil.copy2(mca, run / "mods" / mca.name)
    if JAR_OVERRIDE:
        tribes_jar = Path(JAR_OVERRIDE).resolve()
        if not tribes_jar.is_file():
            raise RuntimeError(f"QA jar override does not exist: {tribes_jar}")
    else:
        version_match=re.search(r"^version\s*=\s*'([^']+)'",(ROOT / "build.gradle").read_text(encoding="utf-8"),re.MULTILINE)
        if version_match is None:
            raise RuntimeError("Could not read the declared Tribes version from build.gradle")
        tribes_jars = list((ROOT / "build/libs").glob(f"TribesOfMCA-Forge-1.20.1-{version_match.group(1)}.jar"))
        if len(tribes_jars) != 1:
            raise RuntimeError(f"Expected one versioned Tribes jar; got {tribes_jars}")
        tribes_jar = tribes_jars[0]
    shutil.copy2(tribes_jar, run / "mods" / tribes_jar.name)
    probe = ROOT / "build/reobfQa2400Jar/output.jar"
    if not probe.is_file():
        raise RuntimeError(f"QA probe jar not found; build it with tools/qa2400/probe.init.gradle: {probe}")
    shutil.copy2(probe, run / "mods" / probe.name)
    (run / "eula.txt").write_text("eula=true\n", encoding="ascii")
    (run / "user_jvm_args.txt").write_text(
        "-Xms1G\n-Xmx4G\n-Dtribesqa2400.run=true\n", encoding="ascii")
    (run / "server.properties").write_text(
        f"level-name=tribes-village-{SEED}\nlevel-seed={SEED}\nserver-ip=127.0.0.1\n"
        "server-port=25587\nonline-mode=false\nview-distance=6\nsimulation-distance=6\n"
        "spawn-protection=0\ngenerate-structures=true\nlevel-type=minecraft:normal\n"
        "difficulty=peaceful\nmax-tick-time=600000\n", encoding="ascii")
    mod_manifest = []
    for jar in sorted((run / "mods").glob("*.jar")):
        mod_manifest.append({"file": jar.name, "sha1": hashlib.sha1(jar.read_bytes()).hexdigest()})
    (run / "mods.json").write_text(json.dumps(mod_manifest, indent=2), encoding="utf-8")
    manifest = ROOT / "dist/qa-2400" / f"mods-{LABEL}-seed-{SEED}.json"
    manifest.parent.mkdir(parents=True, exist_ok=True)
    manifest.write_text(json.dumps(mod_manifest, indent=2), encoding="utf-8")
    (manifest.parent / f"environment-{LABEL}-seed-{SEED}.txt").write_text(str(run), encoding="utf-8")
    return run


if __name__ == "__main__":
    raise SystemExit(main())
