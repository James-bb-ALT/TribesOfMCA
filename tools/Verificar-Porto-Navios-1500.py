"""Check port and crewed ship geometry against the generated manifests."""
from pathlib import Path
from collections import Counter
from hashlib import sha256
import json,nbtlib
ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-1500.json').read_text())
previous={}
for version in (700,900,1000,1100,1200,1300,1400):
 for row in json.loads((ROOT/f'docs/villages-{version}.json').read_text())['templates']:
  previous[row['id']]=row['sha256']
for ident,digest in previous.items():
 assert sha256((DATA/'structures'/(ident.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,ident
port_jobs=Counter()
crew_counts={}
for row in manifest['templates']:
 path=DATA/'structures'/(row['id'].split(':')[1]+'.nbt')
 assert sha256(path.read_bytes()).hexdigest()==row['sha256']
 f=nbtlib.load(path)
 blocks={tuple(map(int,b['pos'])):f['palette'][b['state']] for b in f['blocks']}
 assert len(blocks)==len(f['blocks'])
 assert all(str(state['Name']).startswith('minecraft:') for state in f['palette'])
 assert all(0<=v<row['size'][i] for pos in blocks for i,v in enumerate(pos))
 for (x,y,z),state in blocks.items():
  if not str(state['Name']).endswith('_fence'):continue
  for direction,(dx,dz) in {'north':(0,-1),'south':(0,1),'east':(1,0),'west':(-1,0)}.items():
   neighbor=blocks.get((x+dx,y,z+dz),{'Name':''})
   if str(neighbor['Name']).endswith('_fence'):
    assert state['Properties'][direction]=='true',(row['id'],x,y,z,direction)
 assert sum(1 for b in f['blocks'] if 'nbt' in b and b['nbt']['id']=='minecraft:jigsaw')==len(row['connectors'])
 assert len(f['entities'])==row['residents']
 beds=sum(1 for state in blocks.values() if str(state['Name']).endswith('_bed'))
 assert beds==len(f['entities'])*2
 name=row['id'].rsplit('/',1)[1]
 ship=name.startswith('ocean_')
 if name=='coastal_fort':
  assert all(blocks[x,8,z]['Name']=='minecraft:stone_bricks' for x in (4,22) for z in (13,19))
  assert sum(state['Name']=='minecraft:ladder' for state in blocks.values())==36
 if name=='captains_residence':
  for x in range(7):
   assert blocks[x,3+x,5]['Name']=='minecraft:stone_brick_stairs'
   assert blocks[x,4+x,5]['Name']==blocks[x,5+x,5]['Name']=='minecraft:air'
  assert blocks.get((7,10,5),{'Name':'minecraft:air'})['Name']=='minecraft:air'
  assert blocks.get((7,11,5),{'Name':'minecraft:air'})['Name']=='minecraft:air'
  def passable(pos):
   state=blocks.get(pos,{'Name':'minecraft:air'})
   return state['Name']=='minecraft:air' or str(state['Name']).endswith('_door')
  seen={(13,5,7)}
  pending=list(seen)
  while pending:
   x,y,z=pending.pop()
   for dx,dz in ((1,0),(-1,0),(0,1),(0,-1)):
    step=(x+dx,y,z+dz)
    if step in seen or not (2<=step[0]<=24 and 7<=step[2]<=27):continue
    if passable(step) and passable((step[0],y+1,step[2])):
     seen.add(step);pending.append(step)
  assert all(tuple(map(int,e['blockPos'])) in seen for e in f['entities']),'Captain bedrooms must connect to the entrance'
 for e in f['entities']:
  x,y,z=map(int,e['blockPos'])
  assert blocks[x,y,z]['Name']==blocks[x,y+1,z]['Name']=='minecraft:air',(name,x,y,z)
  assert blocks[x,y-1,z]['Name']!='minecraft:air'
  assert blocks[x,y,z-2]['Properties']['part']=='head'
  data=e['nbt']['ForgeData']
  assert data['tribes_structure_culture']=='tribesofmca:pirates'
  if ship:
   assert data['tribes_initial_structure']=='tribesofmca:pirate_'+name.removeprefix('ocean_')
   assert data['tribes_initial_building']=='fishermans_hut'
   assert data['tribes_initial_job']=='minecraft:fisherman'
  else:port_jobs[str(data['tribes_initial_job'])]+=1
 if ship:
  kind=name.removeprefix('ocean_')
  crew_counts[kind]=len(f['entities'])
  assert len(f['entities'])==manifest['ships'][kind][2]
  assert sum(1 for state in blocks.values() if state['Name']=='minecraft:barrel')==len(f['entities'])
  assert blocks[0,2,0]['Name']=='minecraft:water'
  assert all(blocks[x,6,1]['Name']=='minecraft:dark_oak_fence' for x in range(row['size'][0]//2-1,row['size'][0]//2+2))
 for b in f['blocks']:
  if 'nbt' not in b or b['nbt']['id']!='minecraft:jigsaw':continue
  pool=str(b['nbt']['pool'])
  if pool=='minecraft:empty':continue
  cfg=json.loads((DATA/'worldgen/template_pool'/(pool.split(':')[1]+'.json')).read_text())
  assert cfg['name']==pool
  assert all((DATA/'structures'/(entry['element']['location'].split(':')[1]+'.nbt')).is_file() for entry in cfg['elements'])
assert len(manifest['templates'])==13
assert port_jobs=={'minecraft:fisherman':3,'minecraft:shepherd':2,'minecraft:butcher':2}
assert crew_counts=={'sloop':3,'brigantine':5,'galleon':7}
print(f'PASS: 13 templates, 7 port residents, ocean crews {crew_counts}, {len(previous)} previous templates.')
