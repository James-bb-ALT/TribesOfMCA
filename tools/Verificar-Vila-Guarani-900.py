from pathlib import Path
from collections import Counter
import hashlib
import json
import nbtlib

ROOT=Path(__file__).resolve().parents[1]
DATA=ROOT/'src/main/resources/data/tribesofmca'
manifest=json.loads((ROOT/'docs/villages-900.json').read_text(encoding='utf-8'))
entries={entry['id']:entry for entry in manifest['templates']}
assert len(entries)==13
jobs=Counter()
for key,entry in entries.items():
    path=DATA/'structures'/(key.split(':')[1]+'.nbt')
    assert hashlib.sha256(path.read_bytes()).hexdigest()==entry['sha256']
    template=nbtlib.load(path)
    assert int(template['DataVersion'])==3465 and list(template['size'])==entry['size']
    palette=template['palette']
    assert all(str(state['Name']).startswith('minecraft:') for state in palette)
    placed={}
    for block in template['blocks']:
        pos=tuple(map(int,block['pos']))
        assert pos not in placed and all(0<=v<entry['size'][i] for i,v in enumerate(pos))
        placed[pos]=str(palette[int(block['state'])]['Name'])
    count=entry['residents']
    assert len(template['entities'])==count
    assert sum(b.endswith('_bed') for b in placed.values())==2*count
    for e in template['entities']:
        x,y,z=map(int,e['blockPos'])
        assert placed[x,y,z]=='minecraft:air' and placed[x,y+1,z]=='minecraft:air'
        assert placed[x,y-1,z]!='minecraft:air'
        assert 'UUID' not in e['nbt']
        jobs[str(e['nbt']['ForgeData']['tribes_initial_job'])]+=1
    module=key.rsplit('/',1)[-1]
    if module in manifest['jobs']:
        assert 'minecraft:'+manifest['jobs'][module] in placed.values()
    connectors=[b for b in template['blocks'] if placed[tuple(b['pos'])]=='minecraft:jigsaw']
    assert len(connectors)==len(entry['connectors'])
    for c in connectors:
        pool=str(c['nbt']['pool'])
        if pool!='minecraft:empty':
            p=DATA/'worldgen/template_pool'/(pool.split(':')[1]+'.json')
            cfg=json.loads(p.read_text(encoding='utf-8'))
            assert cfg['name']==pool
            assert all(a['element']['location'] in entries for a in cfg['elements'])
required={'oga_small','oga_medium','oga_large','tatyi_communal_house','opy_prayer_house',
          'kitchen_work_shelter','raised_granary','farm_shelter'}
assert {part.rsplit('/',1)[-1] for part in entries} >= required
assert sum(item['residents'] for item in entries.values())==7
assert jobs=={"minecraft:butcher":2,"minecraft:fisherman":2,"minecraft:farmer":3}
print('PASS: 13 Guarani templates, 8 buildings, 7 residents, all block palettes vanilla')
