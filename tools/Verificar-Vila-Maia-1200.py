"""Validate Maya geometry, initial assignments and preserved historical templates."""
from pathlib import Path
from hashlib import sha256
from collections import Counter
import json
import nbtlib
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-1200.json').read_text())
assert len(manifest['templates'])==10
historical={}
for version in (700,900,1000,1100):
 for item in json.loads((ROOT/f'docs/villages-{version}.json').read_text())['templates']:
  historical[item['id']]=item['sha256']
for ident,digest in historical.items():
 assert sha256((DATA/'structures'/(ident.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,ident
jobs=Counter()
stairs=0
for item in manifest['templates']:
 path=DATA/'structures'/(item['id'].split(':')[1]+'.nbt')
 assert sha256(path.read_bytes()).hexdigest()==item['sha256']
 f=nbtlib.load(path)
 assert list(f['size'])==item['size']
 assert all(str(state['Name']).startswith('minecraft:') for state in f['palette'])
 blocks={tuple(map(int,b['pos'])):f['palette'][b['state']] for b in f['blocks']}
 assert len(blocks)==len(f['blocks'])
 assert all(0<=v<item['size'][i] for pos in blocks for i,v in enumerate(pos))
 for (x,y,z),state in blocks.items():
  if state['Name']=='minecraft:sandstone_stairs':
   stairs+=1
   assert all(blocks.get((x,y+dy,z),{}).get('Name')=='minecraft:air' for dy in (1,2)),(item['id'],x,y,z)
 assert len(f['entities'])==item['residents']
 for e in f['entities']:
  x,y,z=map(int,e['blockPos'])
  assert blocks[x,y,z]['Name']==blocks[x,y+1,z]['Name']=='minecraft:air'
  assert blocks[x,y,z-2]['Properties']['part']=='head'
  data=e['nbt']['ForgeData']
  assert data['tribes_structure_culture']=='tribesofmca:maya'
  jobs[str(data['tribes_initial_job'])]+=1
 assert sum(1 for b in f['blocks'] if 'nbt' in b and b['nbt']['id']=='minecraft:jigsaw')==len(item['connectors']),item['id']
 for block in f['blocks']:
  if 'nbt' not in block or block['nbt']['id']!='minecraft:jigsaw':continue
  pool=str(block['nbt']['pool'])
  if pool=='minecraft:empty':continue
  config=json.loads((DATA/'worldgen/template_pool'/(pool.split(':')[1]+'.json')).read_text())
  assert config['name']==pool
  assert all((DATA/'structures'/(row['element']['location'].split(':')[1]+'.nbt')).is_file() for row in config['elements'])
assert stairs>=60 and jobs=={'minecraft:farmer':4,'minecraft:mason':2,'minecraft:shepherd':1}
print(f'PASS: 10 Maya templates, 7 assigned beds, {stairs} clear stair blocks and {len(historical)} historical templates.')
