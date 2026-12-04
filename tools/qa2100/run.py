import os,pathlib,shutil,subprocess,threading,time,sys,json,hashlib
repo=pathlib.Path(__file__).resolve().parents[2]
qa=pathlib.Path(os.environ['TEMP'])/'tribesofmca-qa-stack'
mode=sys.argv[1] if len(sys.argv)>1 else 'minimal'
ports={'minimal':'25577','terrain':'25578','visual':'25579','flat':'25579'}
if mode not in ports:
 sys.exit('Usage: run.py [minimal|terrain|visual] [--keep]')
run=qa/('qa2100-'+mode+'-'+time.strftime('%Y%m%d-%H%M%S'));run.mkdir()
shutil.copytree(qa/'server/libraries',run/'libraries',copy_function=os.link)
dependency=pathlib.Path('libraries/net/sf/jopt-simple/jopt-simple/5.0.4/jopt-simple-5.0.4.jar')
if not (run/dependency).is_file():
 (run/dependency).parent.mkdir(parents=True,exist_ok=True)
 shutil.copy2(qa/'client'/dependency,run/dependency)
shutil.copy2(qa/'server/eula.txt',run/'eula.txt')
(run/'user_jvm_args.txt').write_text('-Xms512M\n-Xmx'+('2G' if mode=='visual' else '3G')+'\n'+('-Dqa2100.village=true\n' if mode=='visual' else ''))
(run/'server.properties').write_text('level-name=world\nlevel-seed=' + os.environ.get('QA2100_SEED', '713') + '\nserver-port='+ports[mode]+'\nserver-ip=127.0.0.1\nonline-mode=false\nview-distance='+('9' if mode=='visual' else '5')+'\nsimulation-distance=5\nspawn-protection=0\ngenerate-structures=true\nlevel-type=' + ('minecraft:flat' if mode=='flat' else 'minecraft:normal') + '\ndifficulty=peaceful\nmax-tick-time=210000\n')
mods=run/'mods';mods.mkdir()
pack=pathlib.Path(os.environ['APPDATA'])/'ModrinthApp/profiles/Optimized fps/mods'
patterns=['minecraft-comes-alive-*','architectury-9*']
if mode=='terrain':patterns+=['townstead-*','mcacrime-*','mcaconversations-*','mcacapitals-*','mcaquests-*','mcareputation-*','mca_descendants-*','mcamobcompat-*','guardvillagers-*','geckolib-*','simpledwarves-*','dwarfs_tyranny-*','fish_of_thieves-*','yet_another_config_lib_v3-*']
if mode=='terrain':patterns+=['tectonic-*','Terralith_*','RegionsUnexplored*','TerraBlender-*','Continents_*','[[]forge[]]ctov-*','Towns-and-Towers-*','improved-village-placement-*','villagesandpillages-*','Structory_*','lithostitched-*','cristellib-*']
for pat in patterns:
 found=list(pack.glob(pat));assert len(found)==1,(pat,found);shutil.copy2(found[0],mods/found[0].name)
tribes_jar = pathlib.Path(os.environ.get('TRIBES_QA_JAR', repo/'build/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar')).resolve()
if not tribes_jar.is_file():raise RuntimeError(f'Tribes QA jar not found: {tribes_jar}')
shutil.copy2(tribes_jar,mods/tribes_jar.name)
shutil.copy2(repo/'build/libs/qa2100-probe-1.0.jar',mods/'qa2100-probe-1.0.jar')
manifest=[{'file':f.name,'sha256':hashlib.sha256(f.read_bytes()).hexdigest()} for f in mods.glob('*.jar')]
(run/'mods.json').write_text(json.dumps(manifest,indent=2))
output=repo/'dist/qa-2100'/mode;output.mkdir(parents=True,exist_ok=True)
(output/'environment.txt').write_text(str(run));shutil.copy2(run/'mods.json',output/'mods.json')
queue=run/'commands.txt';queue.write_text('');print('QA2100_RUN='+str(run),flush=True)
p=subprocess.Popen([str(pathlib.Path.home()/'.jdks/temurin-17/bin/java.exe'),'@user_jvm_args.txt','@libraries/net/minecraftforge/forge/1.20.1-47.4.28/win_args.txt','nogui'],cwd=run,stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True,encoding='utf8',errors='replace')
print('PID='+str(p.pid),flush=True);done=threading.Event();passed=False

def read():
 global passed
 with (output/'server.log').open('w',encoding='utf8') as f:
  for line in p.stdout:
   f.write(line);f.flush()
   if '[QA2100]' in line or 'Done (' in line:print(line.strip(),flush=True)
   if 'Done (' in line:passed=True;done.set()
   if '[QA2100] FAILURE' in line:done.set()
thread=threading.Thread(target=read);thread.start();start=time.time();index=0;stopping=False
while p.poll() is None:
 if (done.is_set() and '--keep' not in sys.argv or time.time()-start>2100) and not stopping:
  stopping=True;p.stdin.write('stop\n');p.stdin.flush()
 lines=queue.read_text(encoding='utf-8-sig').splitlines()
 for line in lines[index:]:
  if line.strip():p.stdin.write(line+'\n');p.stdin.flush()
 index=len(lines);time.sleep(.5)
thread.join();print('EXIT='+str(p.returncode)+' PASS='+str(passed),flush=True)
(output/'result.json').write_text(json.dumps({'exit':p.returncode,'pass':passed,'mode':mode,'run':str(run)},indent=2))
sys.exit(0 if p.returncode==0 and passed else 1)





