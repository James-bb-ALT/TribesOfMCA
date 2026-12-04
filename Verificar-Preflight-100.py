#!/usr/bin/env python3
"""RC1 source + dependency ABI preflight; never claims successful Forge gameplay.
Usage: python Verificar-Preflight-100.py [--deps-dir <path>]
"""
from pathlib import Path
from zipfile import ZipFile
import argparse,json,subprocess,sys
p=argparse.ArgumentParser()
p.add_argument('--deps-dir',type=Path)
a=p.parse_args()
root=Path(__file__).resolve().parent
checks={}
def run(name,command):
    result=subprocess.run(command,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,text=True)
    checks[name]={'status':'PASS' if result.returncode==0 else 'FAIL','output':result.stdout[-1800:]}
    print(name,checks[name]['status'])
    if result.returncode!=0:print(result.stdout[-1500:])
run('core_java17', [sys.executable,str(root/'Testar-Nucleo-Multitribo.py')])
run('structures_and_resources', [sys.executable,str(root/'Verificar-Recursos.py')])
# An optional JAR is searched only in a user-specified folder, never downloaded.
if a.deps_dir:
    patterns={
        'mca_armor_layer':'minecraft-comes-alive-7.7.1-beta.5+1.20.1-universal.jar',
        'kingdoms_politics':'mcakingdoms-0.3.0.jar',
        'capitals_read_only':'mcacapitals-1.3.7.jar',
        'conversations_preview':'mcaconversations-1.8.0.jar',
        'townstead':'townstead-0.8.0-1.20.1.jar'}
    for name,filename in patterns.items():
        path=a.deps_dir/filename
        if not path.is_file():checks[name]={'status':'NOT_RUN','output':f'Missing supplied JAR: {filename}'};continue
        if name=='kingdoms_politics':run(name,[sys.executable,str(root/'Verificar-APIs-Kingdoms.py'),'--kingdoms',str(path)])
        elif name=='capitals_read_only':run(name,[sys.executable,str(root/'Verificar-APIs-Capitals.py'),'--capitals',str(path)])
        elif name=='conversations_preview':run(name,[sys.executable,str(root/'Verificar-Conversations-Native-092.py'),'--jar',str(path)])
        elif name=='mca_armor_layer':
            # prove the real MCA renderer still contains the game's built-in armor layer.
            try:
                with ZipFile(path) as jar:
                    content=jar.read('forge/net/conczin/mca/client/render/VillagerLikeEntityMCARenderer.class')
                    good=b'HumanoidArmorLayer' in content
                checks[name]={'status':'PASS' if good else 'FAIL','output':'MCA 7.7.1 renderer references vanilla HumanoidArmorLayer' if good else 'MCA renderer lacks expected armor layer'}
            except Exception as e:checks[name]={'status':'FAIL','output':repr(e)}
            print(name,checks[name]['status'])
        elif name=='townstead':
            try:
                with ZipFile(path) as jar:good='com/aetherianartificer/townstead/api/TownsteadAPI.class' in jar.namelist()
                checks[name]={'status':'PASS' if good else 'FAIL','output':'Townstead public API marker'}
            except Exception as e:checks[name]={'status':'FAIL','output':repr(e)}
            print(name,checks[name]['status'])
result={'version':'2.0.0-rc.1','mode':'STATIC-SOURCE-ABI',
        'checks':checks,'forge_build':'NOT_RUN','client_gameplay':'NOT_RUN','dedicated_server':'NOT_RUN',
        'known_feature_gaps':['native Conversations menu','claims authorization','Capitals writes','custom headgear geometry']}
(root/'QA-200-PREFLIGHT.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
failed=[n for n,c in checks.items() if c['status']=='FAIL']
print('STATUS','FAIL' if failed else 'STATIC-PASS','; external integrations NOT runtime tested')
sys.exit(1 if failed else 0)
