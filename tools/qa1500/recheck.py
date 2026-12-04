"""Inspect or reverify a stopped disposable terrain world after reload."""
from pathlib import Path
import subprocess,shutil,sys,json,hashlib
repo=Path(__file__).resolve().parents[2]
source=repo/'dist/qa-1500/terrain'
run=Path((source/'environment.txt').read_text().strip())
verify='--verify' in sys.argv
out=repo/'dist/qa-1500/reload' if verify else source
out.mkdir(parents=True,exist_ok=True)
shutil.copy2(repo/'build/libs/qa1500-probe-1.0.jar',run/'mods/qa1500-probe-1.0.jar')
manifest=[{'file':f.name,'sha256':hashlib.sha256(f.read_bytes()).hexdigest()} for f in (run/'mods').glob('*.jar')]
if verify:
    shutil.copy2(source/'server.log',out/'before-reload.log')
    (out/'environment.txt').write_text(str(run))
    (out/'mods.json').write_text(json.dumps(manifest,indent=2))
    (run/'mods.json').write_text(json.dumps(manifest,indent=2))
args=[str(Path.home()/'.jdks/temurin-17/bin/java.exe')]
if not verify:args+=['-Dqa1500.diagnostic=true']
else:
    args+=['-Dqa1500.reload=true']
    prop=run/'server.properties'
    prop.write_text(prop.read_text().replace('server-port=25578','server-port=25580'))
args+=['@user_jvm_args.txt','@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt','nogui']
p=subprocess.Popen(args,cwd=run,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf8',errors='replace')
print('QA1500_RELOAD_RUN='+str(run),flush=True)
passed=False
stopping=False
target=out/'server.log' if verify else out.parent/'diagnostic-terrain.log'
with target.open('w',encoding='utf8') as log:
    for line in p.stdout:
        log.write(line);log.flush()
        if '[QA1500]' in line:print(line.strip(),flush=True)
        if '[QA1500] ALL_PASS' in line:passed=True
        if not stopping and ('[QA1500] DIAG_END' in line or '[QA1500] FAILURE' in line or passed):
            stopping=True
            p.stdin.write('stop\n');p.stdin.flush()
p.wait()
if verify:(out/'result.json').write_text(json.dumps({'exit':p.returncode,'pass':passed,'mode':'terrain-reload','run':str(run)},indent=2))
print('EXIT',p.returncode,'PASS',passed)
sys.exit(0 if p.returncode==0 and (passed or not verify) else 1)
