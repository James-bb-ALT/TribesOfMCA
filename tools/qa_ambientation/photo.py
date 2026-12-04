"""Real client captures using one integrated-server JVM to bound memory use."""
from pathlib import Path
import os,sys,subprocess,time,shutil,re,json,math,hashlib
repo=Path(__file__).resolve().parents[2]
qa=Path(os.environ['TEMP'])/'tribesofmca-qa-stack'
mode=sys.argv[1] if len(sys.argv)>1 else 'visual'
source_results=repo/'dist/qa-ambientation'/mode
results=source_results if mode=='visual' else source_results/'captures'
results.mkdir(parents=True,exist_ok=True)
launcher=results/'stage-launcher.log'
if mode=='visual' and '--reuse' not in sys.argv:
    with launcher.open('w',encoding='utf8') as out:
        stage=subprocess.Popen([sys.executable,str(Path(__file__).with_name('run.py')),'visual'],stdout=out,stderr=subprocess.STDOUT,cwd=repo)
        try:stage.wait(timeout=400)
        except subprocess.TimeoutExpired:raise RuntimeError('Stage server timed out; inspect stage-launcher.log')
    assert stage.returncode==0,launcher.read_text(encoding='utf8')[-4000:]
elif mode!='visual':
    tested=json.loads((source_results/'result.json').read_text());assert tested['pass'] and tested['exit']==0
run=Path((source_results/'environment.txt').read_text().strip())
game=run/('photo-client-'+time.strftime('%Y%m%d-%H%M%S'));game.mkdir()
shutil.copytree(run/'mods',game/'mods')
# The photography helper may receive UI-only fixes after the server checks.
shutil.copy2(repo/'build-qa1600/libs/qa1600-probe-1.0.jar',game/'mods/qa1600-probe-1.0.jar')
shutil.copytree(run/'world',game/'saves/architecture')
(game/'config').mkdir()
(game/'config/fml.toml').write_text('earlyWindowControl=false\n')
(game/'options.txt').write_text('version:3465\nonboardAccessibility:false\npauseOnLostFocus:false\nrenderDistance:8\ntutorialStep:none\nrenderClouds:false\nfov:-0.5\nbobView:false\nsoundCategory_master:0.0\n')
queue=game/'commands.txt';queue.write_text('')
args=(qa/'client/launch.args').read_text(encoding='utf8').splitlines()
cache=Path(os.environ['APPDATA'])/'ModrinthApp/meta'
prefix=str(qa/'client').replace('\\','\\\\')+'\\\\'
pattern=re.compile(re.escape(prefix)+r'[^;"\r\n]+?\.jar')
def resolve(match):
    original=Path(match.group().replace('\\\\','\\'))
    if original.is_file():return match.group()
    relative=original.relative_to(qa/'client');alternate=cache/relative
    if relative.as_posix()=='versions/1.20.1/1.20.1.jar':
        alternate=game/'1.20.1.jar'
        if not alternate.exists():shutil.copy2(cache/'versions/1.20.1-47.4.28/1.20.1-47.4.28.jar',alternate)
    return str(alternate).replace('\\','\\\\') if alternate.exists() else match.group()
args=[pattern.sub(resolve,line) for line in args]
args=[(('"-Xmx2048M"' if mode=='terrain' else '"-Xmx1280M"') if '-Xmx' in line else '"-Xms256M"' if '-Xms' in line else line) for line in args]
args[args.index('"--gameDir"')+1]='"'+str(game).replace('\\','\\\\')+'"'
args[:0]=['"-Dqa1600.visual=true"','"-Dqa1600.photo=true"','"-Dqa1600.commands='+str(queue).replace('\\','\\\\')+'"']
args+=['"--quickPlaySingleplayer"','"architecture"']
argfile=game/'launch.args';argfile.write_text('\n'.join(args),encoding='utf8')
logfile=results/'client.log'
def content():return logfile.read_text(encoding='utf8',errors='replace') if logfile.exists() else ''
def wait(predicate,seconds):
    end=time.monotonic()+seconds
    while time.monotonic()<end:
        value=predicate()
        if value:return value
        if client.poll() is not None:raise RuntimeError('Client exited; inspect client.log')
        time.sleep(.5)
    raise TimeoutError('Capture timed out; inspect client.log')
def command(*lines):
    with queue.open('a',encoding='utf8') as file:
        for line in lines:file.write(line+'\n')
def png_complete(file):
    try:
        with file.open('rb') as f:f.seek(-12,2);return f.read()==b'\x00\x00\x00\x00IEND\xaeB\x60\x82'
    except OSError:return False
modules=['oga_small','oga_medium','oga_large','tatyi_communal_house','opy_prayer_house','kitchen_work_shelter','raised_granary','farm_shelter']
manifest=json.loads((repo/'docs/villages-1600-prototypes.json').read_text())
frames=[]
with logfile.open('w',encoding='utf8') as output:
    client=subprocess.Popen([str(Path.home()/'.jdks/temurin-17/bin/java.exe'),'@'+str(argfile)],cwd=game,stdout=output,stderr=subprocess.STDOUT)
    try:
        wait(lambda:'TribesVqa2 joined the game' in content(),240)
        wait(lambda:'[QA1600] VISUAL_READY' in content(),120)
        command('gamemode spectator TribesVqa2','time set noon','weather clear','gamerule doWeatherCycle false')
        cameras={}
        if mode=='visual':
            # /place template retains markers; worldgen uses JigsawReplacementProcessor.
            for i in range(8):
                for row in range(2):
                    command(f'fill {i*80} -63 {row*80} {i*80+28} -35 {row*80+24} minecraft:air replace minecraft:jigsaw')
        for i,name in enumerate(modules):
            row=next(r for r in manifest['templates'] if r['id'].endswith('/rev16_'+name))
            w,h,d=row['size'];cx=i*80+w/2;cz=d/2
            for view,dx,dy,dz in [('front_iso',-22,19,-25),('rear_iso',22,19,25),('front',0,10,-38),('side',38,10,0),('top',0,55,0)]:
                target_height=8 if view in ('front','side') else 6
                pitch=math.degrees(math.atan2(dy-target_height,math.hypot(dx,dz))) if dx or dz else 90
                yaw=math.degrees(math.atan2(dx,-dz)) if dx or dz else 0
                cameras[name+'_'+view]=(cx+dx,-63+dy,cz+dz,yaw,pitch)
            cameras[name+'_interior']=(cx,-60,cz-2,0,10)
            if name=='raised_granary':cameras[name+'_interior']=(cx,-56,7.5,0,15)
            if name=='farm_shelter':cameras[name+'_interior']=(cx,-60,13,0,10)
            cameras[name+'_before']=(cx-22,-44,cz+55,math.degrees(math.atan2(-22,25)),math.degrees(math.atan2(13,math.hypot(22,25))))
        if mode!='visual':
            cameras={};text=(source_results/'server.log').read_text(encoding='utf8')
            observed=re.findall(r'\[QA1600\] MODULE (\S+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (\w+)',text)
            assert len(observed)==8
            direction={'NONE':(0,-1),'CLOCKWISE_90':(1,0),'CLOCKWISE_180':(0,1),'COUNTERCLOCKWISE_90':(-1,0)}
            roofs=[];centers=[]
            for ident,ax,ay,az,bx,by,bz,rot in observed:
                ax,ay,az,bx,by,bz=map(int,(ax,ay,az,bx,by,bz));cx=(ax+bx)/2;cz=(az+bz)/2
                # Stay above the forest canopy; architectural close views are in the flat set.
                u,v=direction[rot];dx=u*15-v*9;dz=v*15+u*9;cy=by+28
                cameras[ident.rsplit('/',1)[1]]=(cx+dx,cy,cz+dz,math.degrees(math.atan2(dx,-dz)),math.degrees(math.atan2(cy-(by-6),math.hypot(dx,dz))))
                roofs.append(by);centers.append((cx,ay+10,cz))
            x=sum(c[0] for c in centers)/8;z=sum(c[2] for c in centers)/8;ground=sum(c[1] for c in centers)/8
            cameras['village_iso']=(x+55,max(roofs)+35,z+65,math.degrees(math.atan2(55,-65)),math.degrees(math.atan2(max(roofs)+35-(ground+5),math.hypot(55,65))))
            cameras['village_top']=(x,max(roofs)+58,z,0,90)
        for index,(name,(x,y,z,yaw,pitch)) in enumerate(cameras.items()):
            old=content().count('Teleported TribesVqa2 to')
            command(f'tp TribesVqa2 {x} {y} {z} {yaw:.2f} {pitch:.2f}')
            wait(lambda:content().count('Teleported TribesVqa2 to')>old,25)
            time.sleep(10 if index==0 else 5)
            (game/'capture-request.txt').write_text(f'frame-{index}',encoding='ascii')
            file=game/'screenshots'/f'frame-{index}.png';wait(lambda:png_complete(file),40)
            target=results/(name+'.png');shutil.copy2(file,target)
            frames.append({'file':target.name,'sha256':hashlib.sha256(target.read_bytes()).hexdigest()})
            print('Captured '+name,flush=True)
        (results/'captures.json').write_text(json.dumps({'run':str(run),'mode':mode,'client':'isolated integrated server','production_sha256':next(m['sha256'] for m in json.loads((run/'mods.json').read_text()) if m['file'].startswith('TribesOfMCA-')),'frames':frames},indent=2))
        # This is a disposable copy; integrated servers do not expose save-all.
        time.sleep(1)
    finally:
        if client.poll() is None:client.terminate();client.wait(timeout=30)
(results/'capture-success.json').write_text(json.dumps({'complete':True,'frames':len(frames),'mode':mode},indent=2))
print(f'Completed {len(frames)} real Minecraft captures.',flush=True)
