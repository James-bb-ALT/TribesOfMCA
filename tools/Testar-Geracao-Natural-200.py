from pathlib import Path
import os,shutil,subprocess,threading,time,json,hashlib,re
root=Path(os.environ['TEMP'])/'tribesofmca-qa-stack';server=root/'server'
shutil.copy2('build/libs/qa-probe-1.0.jar',server/'mods/qa-probe-1.0.jar')
prop=server/'server.properties';old=prop.read_text();(root/'properties-before-worldgen.txt').write_text(old)
s='\n'.join('level-name=qa-natural-village' if line.startswith('level-name=') else 'level-type=minecraft:normal' if line.startswith('level-type=') else 'generate-structures=true' if line.startswith('generate-structures=') else line for line in old.splitlines());prop.write_text(s+'\n')
(server/'user_jvm_args.txt').write_text('-Xms256M\n-Xmx3G\n-Dqa.server.worldgen=true\n')
p=subprocess.Popen([str(Path.home()/'.jdks/temurin-17/bin/java.exe'),'@user_jvm_args.txt','@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt','nogui'],cwd=server,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf-8',errors='replace')
print('WORLDGEN_SERVER_PID',p.pid,flush=True);lines=[];stopped=False
def stop():
 try:p.stdin.write('forceload remove all\nstop\n');p.stdin.flush()
 except Exception:pass
def deadline():
 time.sleep(360)
 if p.poll() is None:print('WORLDGEN_TIMEOUT',flush=True);stop()
threading.Thread(target=deadline,daemon=True).start()
with Path('QA-200-server-worldgen.log').open('w',encoding='utf-8') as out:
 for line in p.stdout:
  out.write(line);out.flush();lines.append(line)
  if '[QA200]' in line or 'Done (' in line:print(line.strip(),flush=True)
  if not stopped and ('NATURAL_WORLDGEN_PASS' in line or 'SCENARIO_FAILURE' in line):stopped=True;stop()
code=p.wait();text=''.join(lines);checks={'startup':'Done (' in text,'no_probe_failure':'SCENARIO_FAILURE' not in text,'natural_generation':'NATURAL_WORLDGEN_PASS' in text,'released_qa_tickets':'remaining_forced=0' in text,'clean_exit':code==0}
counts=re.search(r'NATURAL_WORLDGEN_PASS mca=(\d+) vanilla=(\d+)',text)
result={'checks':checks,'pass':all(checks.values()),'mca_npcs':int(counts[1]) if counts else 0,'vanilla_npcs':int(counts[2]) if counts else None,'exit_code':code,'jar_sha256':hashlib.sha256((server/'mods/TribesOfMCA-2.0.0-rc.1.jar').read_bytes()).hexdigest(),'real_client':False}
Path('QA-200-worldgen.json').write_text(json.dumps(result,indent=2),encoding='utf-8');prop.write_text(old)
print(json.dumps(result),flush=True);raise SystemExit(0 if result['pass'] else 1)
