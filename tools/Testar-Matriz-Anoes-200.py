from pathlib import Path
import argparse,subprocess,os,time,threading,json,shutil,ctypes,hashlib
p=argparse.ArgumentParser();p.add_argument('--mode',choices=['both','none','simple','tyranny','simple_legacy'],required=True);a=p.parse_args()
root=Path(os.environ['TEMP'])/'tribesofmca-qa-stack';server=root/'server';reserve=root/'optional-jars';reserve.mkdir(exist_ok=True)
while (root/'build-in-progress').exists():time.sleep(1)
names=['simpledwarves-1.2-1.20.1.jar','dwarfs_tyranny-1.0.8f-forge-1.20.1.jar','mca_dwarven_legacy-0.5.0-alpha.1.jar']
for name in names:
 f=server/'mods'/name
 if f.exists() and not (reserve/name).exists():shutil.copy2(f,reserve/name)
wanted={'both':names,'none':[],'simple':names[:1],'tyranny':names[1:2],'simple_legacy':[names[0],names[2]]}[a.mode]
for name in names:
 f=server/'mods'/name
 if name in wanted:shutil.copy2(reserve/name,f)
 elif f.exists():f.unlink()
shutil.copy2('build/libs/TribesOfMCA-Forge-1.20.1-2.0.0-rc.1.jar',server/'mods/TribesOfMCA-2.0.0-rc.1.jar')
shutil.copy2('build/libs/qa-probe-1.0.jar',server/'mods/qa-probe-1.0.jar')
prop=server/'server.properties';s=prop.read_text();s='\n'.join('level-name=qa-matrix-'+a.mode+'-verified' if line.startswith('level-name=') else line for line in s.splitlines());prop.write_text(s+'\n')
class MS(ctypes.Structure):_fields_=[('length',ctypes.c_ulong),('load',ctypes.c_ulong)]+[(n,ctypes.c_ulonglong) for n in ['total','available','pageTotal','pageAvailable','virtualTotal','virtualAvailable','extended']]
while True:
 m=MS();m.length=ctypes.sizeof(m);ctypes.windll.kernel32.GlobalMemoryStatusEx(ctypes.byref(m))
 if m.available>=2*1024**3:break
 print('WAITING_MEMORY_MB',m.available//1024**2,flush=True);time.sleep(10)
log=Path('QA-200-server-'+a.mode+'.log');lines=[];stopped=False
proc=subprocess.Popen([str(Path.home()/'.jdks/temurin-17/bin/java.exe'),'@user_jvm_args.txt','@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt','nogui'],cwd=server,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf-8',errors='replace')
print('MODE',a.mode,'SERVER_PID',proc.pid,flush=True)
def deadline():
 time.sleep(420)
 if proc.poll() is None:
  print('QA_TIMEOUT: requesting stop',flush=True)
  try:proc.stdin.write('stop\n');proc.stdin.flush()
  except Exception:pass
threading.Thread(target=deadline,daemon=True).start()
with log.open('w',encoding='utf-8') as out:
 for line in proc.stdout:
  lines.append(line);out.write(line);out.flush()
  if '[QA200]' in line or 'Done (' in line:print(line.strip(),flush=True)
  if not stopped and ('SCENARIOS_DONE' in line or 'SCENARIO_FAILURE' in line or (a.mode=='none' and 'FIRST_CONTACT_DONE' in line)):
   stopped=True;proc.stdin.write('stop\n');proc.stdin.flush()
code=proc.wait();text=''.join(lines);n=int(a.mode in ['both','simple','simple_legacy'])+int(a.mode in ['both','tyranny'])
checks={'startup':'Done (' in text,'no_probe_failure':'SCENARIO_FAILURE' not in text,'clean_exit':code==0,'register_count':text.count('Posto comercial registrado')==n,'pact_count':text.count('Pacto comercial local firmado')==n,'trade_count':text.count('Troca fisica confirmada')==n,'fot_factory':'FOT_FACTORY_FIXTURE_PASS' in text,'native_role_count':text.count('[QA200] ROLES ')=={'none':0,'simple':5,'tyranny':6,'simple_legacy':5,'both':11}[a.mode],'no_livestock_roles':not any('[QA200] ROLES' in line and 'LIVESTOCK' in line for line in lines),'completed':('SCENARIOS_DONE' in text if n else 'FIRST_CONTACT_DONE' in text)}
result={'mode':a.mode,'checks':checks,'pass':all(checks.values()),'exit_code':code,'real_client':False,'log':str(log),'jar_sha256':hashlib.sha256((server/'mods/TribesOfMCA-2.0.0-rc.1.jar').read_bytes()).hexdigest()}
Path('QA-200-matrix-'+a.mode+'.json').write_text(json.dumps(result,indent=2),encoding='utf-8');print(json.dumps(result),flush=True)
raise SystemExit(0 if result['pass'] else 1)
