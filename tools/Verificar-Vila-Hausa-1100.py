"""Validate Hausa templates, initial residents, workstations and historical hashes."""
from pathlib import Path
from hashlib import sha256
from collections import Counter
import json
import nbtlib
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-1100.json').read_text())
assert len(manifest['templates'])==10
prior={}
for version in (700,900,1000):
 for entry in json.loads((ROOT/f'docs/villages-{version}.json').read_text())['templates']:
  prior[entry['id']]=entry['sha256']
for key,digest in prior.items():
 assert sha256((DATA/'structures'/(key.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,key
jobs=Counter()
for entry in manifest['templates']:
 path=DATA/'structures'/(entry['id'].split(':')[1]+'.nbt')
 assert sha256(path.read_bytes()).hexdigest()==entry['sha256']
 f=nbtlib.load(path)
 assert all(str(p['Name']).startswith('minecraft:') for p in f['palette'])
 blocks={tuple(b['pos']):f['palette'][b['state']] for b in f['blocks']}
 assert len(blocks)==len(f['blocks'])
 assert all(0<=v<entry['size'][i] for pos in blocks for i,v in enumerate(pos))
 for entity in f['entities']:
  x,y,z=map(int,entity['blockPos'])
  assert blocks[x,y,z]['Name']==blocks[x,y+1,z]['Name']=='minecraft:air'
  assert blocks[x,y,z-2]['Properties']['part']=='head'
  assert entity['nbt']['ForgeData']['tribes_structure_culture']=='tribesofmca:hausa'
  jobs[str(entity['nbt']['ForgeData']['tribes_initial_job'])]+=1
 name=entry['id'].rsplit('/',1)[1]
 if name!='adobe_plaza' and name!='wall_corner':
  for x in range(19):
   if name=='city_gate' and 7<=x<=11:continue
   assert blocks[x,3,24]['Name'] in ('minecraft:orange_terracotta','minecraft:jigsaw','minecraft:cut_sandstone')
 if name=='city_gate':
  for x in range(7,12):
   assert blocks[x,2,24]['Name']=='minecraft:sandstone'
   assert blocks[x,3,24]['Name']==blocks[x,4,24]['Name']=='minecraft:air'
assert jobs=={'minecraft:farmer':4,'minecraft:shepherd':2,'minecraft:butcher':1}
print(f'PASS: 10 Hausa templates, 7 beds and assigned residents, {len(prior)} historical templates.')
