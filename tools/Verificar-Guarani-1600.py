"""Validate reconstruction assets independently of the rendering implementation."""
from pathlib import Path
from hashlib import sha256
from collections import Counter
import json,re,nbtlib
root=Path(__file__).resolve().parents[1];res=root/'src/main/resources'
data=res/'data/tribesofmca';assets=res/'assets/tribesofmca'
manifest=json.loads((root/'docs/villages-1600-prototypes.json').read_text())
all_registered=set(re.findall(r'register\("([a-z_]+)"',(root/'src/main/java/dev/arandu/tribes/ArchitecturalBlocks.java').read_text()))
registered={'thatch_block','thatch_stairs','thatch_slab','thatch_ridge','thatch_eave','thatch_corner','bound_log','woven_panel','painted_clay','round_log','crossed_rafters','woven_basket','hanging_maize'}
assert registered<=all_registered
for name in registered:
    state=json.loads((assets/f'blockstates/{name}.json').read_text())
    for variant in state['variants'].values():
        for row in variant if isinstance(variant,list) else [variant]:
            model=row['model'];assert model.startswith('tribesofmca:')
            assert (assets/'models'/(model.split(':')[1]+'.json')).is_file(),model
    assert (assets/f'models/item/{name}.json').exists()
    assert (data/f'recipes/{name}.json').exists()
    assert (data/f'loot_tables/blocks/{name}.json').exists()
previous={}
for version in (700,900,1000,1100,1200,1300,1400,1500):
    for row in json.loads((root/f'docs/villages-{version}.json').read_text())['templates']:previous[row['id']]=row['sha256']
for ident,digest in previous.items():assert sha256((data/'structures'/(ident.split(':')[1]+'.nbt')).read_bytes()).hexdigest()==digest,ident
jobs=Counter()
for row in manifest['templates']:
    file=data/'structures'/(row['id'].split(':')[1]+'.nbt');assert sha256(file.read_bytes()).hexdigest()==row['sha256']
    f=nbtlib.load(file);states={tuple(map(int,b['pos'])):f['palette'][b['state']] for b in f['blocks']}
    assert len(states)==len(f['blocks'])
    for pos,state in states.items():
        assert all(0<=v<row['size'][i] for i,v in enumerate(pos))
        name=str(state['Name']);assert name.startswith(('minecraft:','tribesofmca:'))
        if name.startswith('tribesofmca:'):assert name.split(':')[1] in registered,name
    assert sum(s['Name']=='minecraft:hay_block' for s in states.values())<=1
    assert any(s['Name']=='tribesofmca:thatch_stairs' for s in states.values())
    assert any(s['Name']=='tribesofmca:thatch_eave' for s in states.values())
    for entity in f['entities']:
        x,y,z=map(int,entity['blockPos']);assert states[x,y,z]['Name']==states[x,y+1,z]['Name']=='minecraft:air'
        assert states[x,y-1,z]['Name']!='minecraft:air'
        assert states[x,y,z-2]['Properties']['part']=='head'
        jobs[str(entity['nbt']['ForgeData']['tribes_initial_job'])]+=1
    if row['id'].endswith('raised_granary'):
        for x in range(3,6):
            for y in range(3,6):
                for z in range(7,10):assert states[x,y,z]['Name']=='minecraft:air'
        assert sum(s['Name']=='minecraft:barrel' for s in states.values())==2
    if row['id'].endswith('farm_shelter'):
        assert sum(s['Name']=='minecraft:composter' for s in states.values())==3
        assert sum(s['Name']=='tribesofmca:hanging_maize' for s in states.values())==4
    if row['id'].endswith('kitchen_work_shelter'):
        assert states[5,5,8]['Name']=='minecraft:cauldron'
        assert sum(s['Name']=='minecraft:smoker' for s in states.values())==2
assert len(manifest['templates'])==8 and jobs=={'minecraft:butcher':2,'minecraft:fisherman':2,'minecraft:farmer':3}
print(f'PASS: 13 static materials, 8 buildings, 7 residents, native job fixtures, open granary, hanging pot and {len(previous)} unchanged historical templates.')
