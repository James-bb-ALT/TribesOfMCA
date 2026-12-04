"""Inventory actual native bed pairs and residents without modifying templates."""
from pathlib import Path
import collections,hashlib,json,nbtlib
ROOT=Path(__file__).resolve().parents[1]
BASE=ROOT/'src/main/resources/data/tribesofmca/structures/modular'
CULTURES={'guarani':'rev16_','haudenosaunee':'rev17_','hausa':'rev18_',
          'maya':'rev19_','nordic':'rev20_','pirates':'rev21_'}
DIRECTIONS={'north':(0,-1),'south':(0,1),'west':(-1,0),'east':(1,0)}
result={}
for culture,prefix in CULTURES.items():
    rows=[]
    for path in sorted((BASE/culture).glob(prefix+'*.nbt')):
        data=nbtlib.load(path);palette=data['palette'];blocks={tuple(map(int,b['pos'])):palette[int(b['state'])] for b in data['blocks']}
        heads=[];feet=[]
        for pos,state in blocks.items():
            if not str(state['Name']).endswith('_bed'):continue
            props=state.get('Properties',{});part=str(props.get('part',''));facing=str(props.get('facing',''))
            if part=='head':heads.append((pos,str(state['Name']),facing))
            elif part=='foot':feet.append((pos,str(state['Name']),facing))
        valid=[]
        for pos,name,facing in heads:
            if facing not in DIRECTIONS:continue
            dx,dz=DIRECTIONS[facing];foot=(pos[0]-dx,pos[1],pos[2]-dz)
            if (foot,name,facing) in feet:valid.append(pos)
        residents=len(data.get('entities',[]))
        if residents or heads or feet:
            rows.append({'template':path.stem,'sha256':hashlib.sha256(path.read_bytes()).hexdigest(),
                'bed_heads':len(heads),'bed_feet':len(feet),'valid_bed_pairs':len(valid),'embedded_entities':residents,
                'incomplete_bed_heads':len(heads)-len(valid),'incomplete_bed_feet':len(feet)-len(valid)})
    result[culture]=rows
out=ROOT/'AMBIENTATION_CAPACITY_INVENTORY.json';out.write_text(json.dumps(result,indent=2),encoding='utf8')
for culture,rows in result.items():
    problems=[r for r in rows if r['embedded_entities']>r['valid_bed_pairs'] or r['incomplete_bed_heads'] or r['incomplete_bed_feet']]
    print(f'{culture}: {len(rows)} templates with beds/entities; {len(problems)} with mismatches')
    for r in problems:print(' ',r['template'],f"valid_beds={r['valid_bed_pairs']}",f"heads={r['bed_heads']}",f"feet={r['bed_feet']}",f"entities={r['embedded_entities']}")
