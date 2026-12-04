#!/usr/bin/env python3
"""Read-only static binary contract check against exact MCA/Townstead Java JARs.

No Java or Forge code is loaded, and no JARs are copied into the project.
Usage:
  python Verificar-APIs-MCA-Townstead.py --mca "...universal.jar" --townstead "...townstead.jar"
Run under JDK 17+; javap must be on PATH.
"""
import argparse
import json
import re
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

CONTRACTS = {
    'mca': {
        'forge/net/conczin/mca/entity/VillagerEntityMCA.class':[
            'getResidency()', 'getVillagerBrain()'
        ],
        'forge/net/conczin/mca/entity/VillagerLike.class':['getAgeState()', 'getClothes()', 'setClothes(java.lang.String)', 'isClothingLocked()', 'setClothingLocked(boolean)'],
        'forge/net/conczin/mca/resources/ClothingList.class':['getInstance()', 'clothing'],
        'forge/net/conczin/mca/entity/ai/Residency.class':['getHomeVillage()'],
        'forge/net/conczin/mca/server/world/data/Village.class':['getId()'],
        'forge/net/conczin/mca/server/world/data/VillageManager.class':['get(net.minecraft.server.level.ServerLevel)', 'findNearestVillage(net.minecraft.core.BlockPos, int)'],
        'forge/net/conczin/mca/entity/ai/brain/VillagerBrain.class':['getMemories()', 'getPersonalityId()'],
        'forge/net/conczin/mca/entity/ai/Memories.class':['getHearts()'],
    },
    'townstead': {
        'com/aetherianartificer/townstead/culture/CultureAssignment.class':[
            'recorded(', 'ofVillage(', 'ensure('
        ],
        'com/aetherianartificer/townstead/culture/Culture.class':['id()'],
        'com/aetherianartificer/townstead/api/TownsteadAPI.class':['villager(forge.net.conczin.mca.entity.VillagerEntityMCA)'],
        'com/aetherianartificer/townstead/api/TownsteadVillagerSnapshot.class':['professionId()', 'needs()'],
        'com/aetherianartificer/townstead/api/TownsteadNeedsSnapshot.class':['collapsed()'],
    }
}

def verify(label, jar_path, issues):
    evidence=[]
    with zipfile.ZipFile(jar_path) as jar:
        if jar.testzip() is not None:
            issues.append(f'{label}: CRC invalid')
            return evidence
        entries=set(jar.namelist())
        if 'META-INF/mods.toml' not in entries:
            issues.append(f'{label}: missing META-INF/mods.toml')
        else:
            mods=jar.read('META-INF/mods.toml').decode('utf-8',errors='replace')
            if not re.search(r'^modId\s*=\s*["\']'+re.escape(label)+r'["\']',mods,re.M):
                issues.append(f'{label}: modId mismatch')
        for class_path, required in CONTRACTS[label].items():
            if class_path not in entries:
                issues.append(f'{label}: missing class {class_path}')
                continue
            class_name=class_path.removesuffix('.class').replace('/','.')
            proc=subprocess.run(['javap','-classpath',str(jar_path),'-public',class_name],
                                text=True,capture_output=True,timeout=30)
            if proc.returncode!=0:
                issues.append(f'{label}: javap {class_name} failed: {proc.stderr[-400:]}')
                continue
            present=[signature for signature in required if signature in proc.stdout]
            missing=[signature for signature in required if signature not in proc.stdout]
            evidence.append({'class':class_name,'found':present,'missing':missing})
            for signature in missing:
                issues.append(f'{label}: missing method {class_name}.{signature}')
    return evidence

parser=argparse.ArgumentParser()
parser.add_argument('--mca',type=Path,required=True)
parser.add_argument('--townstead',type=Path,required=True)
parser.add_argument('--output',type=Path,default=Path('qa-api-contract.json'))
args=parser.parse_args()
if shutil.which('javap') is None:
    sys.exit('ERROR: javap missing; install JDK 17+')
errors=[]
report={'target':'Minecraft Forge 1.20.1 / MCA 7.7.1-beta.5 / Townstead 0.8.0',
        'scope':'static JAR signatures only (NOT a runtime/ForgeGradle test)',
        'results':{},'errors':errors}
for label,path in [('mca',args.mca),('townstead',args.townstead)]:
    if not path.is_file():
        errors.append(f'{label}: file not found: {path}')
        continue
    report['results'][label]=verify(label,path,errors)
report['pass']=not errors
args.output.parent.mkdir(parents=True,exist_ok=True)
args.output.write_text(json.dumps(report,ensure_ascii=False,indent=2)+'\n',encoding='utf-8')
print(('PASS' if report['pass'] else 'FAIL')+': '+str(args.output)+'; classes checked='+
      str(sum(len(r) for r in report['results'].values())))
for err in errors:print('  - '+err)
sys.exit(1 if errors else 0)
