"""Validate pirate harbor geometry, workplaces and preserved previous structures."""
from pathlib import Path
from collections import Counter
from hashlib import sha256
import json,nbtlib
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-1400.json').read_text())
historical={}
for version in (700,900,1000,1100,1200,1300):
 for row in json.loads((ROOT/f'docs/villages-{version}.json').read_text())['templates']:
  historical[row['id']]=row['sha256']
for ident,digest in historical.items():
 assert sha256((DATA/'structures'/(ident.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,ident
jobs=Counter()
workplaces=Counter()
assert len(manifest['templates'])==10
for row in manifest['templates']:
 path=DATA/'structures'/(row['id'].split(':')[1]+'.nbt')
 assert sha256(path.read_bytes()).hexdigest()==row['sha256']
 f=nbtlib.load(path)
 blocks={tuple(map(int,b['pos'])):f['palette'][b['state']] for b in f['blocks']}
 assert len(blocks)==len(f['blocks'])
 assert all(str(state['Name']).startswith('minecraft:') for state in f['palette'])
 assert all(0<=v<row['size'][i] for pos in blocks for i,v in enumerate(pos))
 assert sum(1 for b in f['blocks'] if 'nbt' in b and b['nbt']['id']=='minecraft:jigsaw')==len(row['connectors'])
 for state in blocks.values():
  if state['Name'] in ('minecraft:barrel','minecraft:smoker','minecraft:loom'):
   workplaces[str(state['Name'])]+=1
 assert len(f['entities'])==row['residents']
 for e in f['entities']:
  x,y,z=map(int,e['blockPos'])
  assert blocks[x,y,z]['Name']==blocks[x,y+1,z]['Name']=='minecraft:air'
  assert blocks[x,y,z-2]['Properties']['part']=='head'
  data=e['nbt']['ForgeData']
  assert data['tribes_structure_culture']=='tribesofmca:pirates'
  jobs[str(data['tribes_initial_job'])]+=1
 for b in f['blocks']:
  if 'nbt' not in b or b['nbt']['id']!='minecraft:jigsaw':continue
  pool=str(b['nbt']['pool'])
  if pool=='minecraft:empty':continue
  cfg=json.loads((DATA/'worldgen/template_pool'/(pool.split(':')[1]+'.json')).read_text())
  assert cfg['name']==pool
  assert all((DATA/'structures'/(r['element']['location'].split(':')[1]+'.nbt')).is_file() for r in cfg['elements'])
assert jobs=={'minecraft:fisherman':3,'minecraft:shepherd':2,'minecraft:butcher':2}
assert workplaces=={'minecraft:barrel':3,'minecraft:loom':2,'minecraft:smoker':2}
print(f'PASS: 10 pirate modules, 7 assigned beds and workplaces, {len(historical)} previous templates.')
