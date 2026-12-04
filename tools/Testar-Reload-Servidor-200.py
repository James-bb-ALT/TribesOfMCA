from pathlib import Path
import os,shutil,subprocess,threading,time,json,hashlib
root=Path(os.environ['TEMP'])/'tribesofmca-qa-stack';server=root/'server'
shutil.copy2('build/libs/qa-probe-1.0.jar',server/'mods/qa-probe-1.0.jar')
(server/'user_jvm_args.txt').write_text('-Xms256M\n-Xmx2G\n-Dqa.server.reload=true\n')
p=server/'server.properties';s=p.read_text();assert 'level-name=qa-matrix-both-verified' in s
proc=subprocess.Popen([str(Path.home()/'.jdks/temurin-17/bin/java.exe'),'@user_jvm_args.txt','@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt','nogui'],cwd=server,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf-8',errors='replace')
print('RELOAD_SERVER_PID',proc.pid,flush=True);lines=[];stopped=False
def timeout():
 time.sleep(180)
 if proc.poll() is None:
  try:proc.stdin.write('stop\n');proc.stdin.flush()
  except Exception:pass
threading.Thread(target=timeout,daemon=True).start()
with Path('QA-200-server-reload.log').open('w',encoding='utf-8') as out:
 for line in proc.stdout:
  out.write(line);out.flush();lines.append(line)
  if '[QA200]' in line:print(line.strip(),flush=True)
  if not stopped and ('RELOAD_DONE' in line or 'SCENARIO_FAILURE' in line):stopped=True;proc.stdin.write('stop\n');proc.stdin.flush()
code=proc.wait();text=''.join(lines)
checks={'startup':'Done (' in text,'no_probe_failure':'SCENARIO_FAILURE' not in text,'clean_exit':code==0,'loaded_pacts':'confianca local=-20 | pacto=false | PENDING=false' in text and 'confianca local=20 | pacto=true | PENDING=false' in text,'loaded_receipts':'recibo=minecraft:wheat / minecraft:cobblestone / 8' in text and 'recibo=minecraft:wheat / minecraft:paper / 8' in text,'human_inventory':'INVENTORY human [minecraft:paper=8, minecraft:cobblestone=8]' in text,'simple_inventory':'INVENTORY simple [minecraft:wheat=8]' in text,'tyranny_inventory':'INVENTORY tyranny [minecraft:wheat=8]' in text,'fot_preserved':'FOT_RELOAD_PRESERVED' in text,'completed':'RELOAD_DONE' in text}
result={'checks':checks,'pass':all(checks.values()),'exit_code':code,'real_client':False,'jar_sha256':hashlib.sha256((server/'mods/TribesOfMCA-2.0.0-rc.1.jar').read_bytes()).hexdigest()}
Path('QA-200-reload.json').write_text(json.dumps(result,indent=2),encoding='utf-8');print(json.dumps(result),flush=True)
raise SystemExit(0 if result['pass'] else 1)
