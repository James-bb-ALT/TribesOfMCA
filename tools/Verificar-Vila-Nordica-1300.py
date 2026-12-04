"""Validate Nordic templates, initial assignments, gate and tower access."""
from pathlib import Path
from hashlib import sha256
from collections import Counter
import json
import nbtlib
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-1300.json').read_text())
assert len(manifest['templates'])==10
prior={}
for version in (700,900,1000,1100,1200):
 for item in json.loads((ROOT/f'docs/villages-{version}.json').read_text())['templates']:
  prior[item['id']]=item['sha256']
for ident,digest in prior.items():
 assert sha256((DATA/'structures'/(ident.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,ident
jobs=Counter()
for item in manifest['templates']:
 path=DATA/'structures'/(item['id'].split(':')[1]+'.nbt')
 assert sha256(path.read_bytes()).hexdigest()==item['sha256']
 f=nbtlib.load(path)
 blocks={tuple(map(int,b['pos'])):f['palette'][b['state']] for b in f['blocks']}
 assert len(blocks)==len(f['blocks'])
 assert all(str(state['Name']).startswith('minecraft:') for state in f['palette'])
 assert all(0<=v<item['size'][i] for pos in blocks for i,v in enumerate(pos))
 assert sum(1 for b in f['blocks'] if 'nbt' in b and b['nbt']['id']=='minecraft:jigsaw')==len(item['connectors']),item['id']
 assert len(f['entities'])==item['residents']
 for e in f['entities']:
  x,y,z=map(int,e['blockPos'])
  assert blocks[x,y,z]['Name']==blocks[x,y+1,z]['Name']=='minecraft:air'
  assert blocks[x,y,z-2]['Properties']['part']=='head'
  data=e['nbt']['ForgeData']
  assert data['tribes_structure_culture']=='tribesofmca:nordic'
  jobs[str(data['tribes_initial_job'])]+=1
 name=item['id'].rsplit('/',1)[1]
 if name not in ('moot_square','timber_corner'):
  for x in range(19):
   if name=='timber_gate' and 7<=x<=11:
    assert blocks[x,2,28]['Name']=='minecraft:gravel'
    assert blocks[x,3,28]['Name']==blocks[x,4,28]['Name']=='minecraft:air'
   else:
    assert blocks[x,3,28]['Name'] in ('minecraft:spruce_log','minecraft:jigsaw')
 for (x,y,z),state in blocks.items():
  if str(state['Name']).endswith('_wall_banner'):
   facing=str(state['Properties']['facing'])
   dx,dz={'north':(0,1),'south':(0,-1),'east':(-1,0),'west':(1,0)}[facing]
   assert blocks.get((x+dx,y,z+dz),{}).get('Name') in ('minecraft:spruce_log','minecraft:stripped_spruce_log'),(name,x,y,z)
 if name=='watchtower':
  assert sum(1 for state in blocks.values() if state['Name']=='minecraft:ladder')==8
  for (x,y,z),state in blocks.items():
   if state['Name']=='minecraft:cobblestone_stairs':
    assert all(blocks[x,y+dy,z]['Name']=='minecraft:air' for dy in (1,2))
   if state['Name']=='minecraft:ladder':
    assert blocks[x,y,z+1]['Name'] in ('minecraft:spruce_log','minecraft:spruce_planks')
assert jobs=={'minecraft:farmer':4,'minecraft:armorer':3}
print(f'PASS: 10 Nordic templates, 7 assigned beds, gate, tower and {len(prior)} historical templates.')
