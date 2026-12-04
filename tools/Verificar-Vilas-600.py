from pathlib import Path
import json,hashlib
import nbtlib
r=Path(__file__).resolve().parents[1];data=r/'src/main/resources/data';manifest=json.loads((r/'docs/villages-600.json').read_text(encoding='utf8'))
assert len(manifest['templates'])==6
for info in manifest['templates']:
 c=info['culture'];p=data/'tribesofmca/structures/villages'/f'{c}.nbt';t=nbtlib.load(p)
 assert int(t['DataVersion'])==3465
 assert list(t['size'])==[49,24,49]
 assert len(t['entities'])==8 and info['beds']==8
 assert hashlib.sha256(p.read_bytes()).hexdigest()==info['sha256']
 positions=set();solids={}
 for b in t['blocks']:
  pos=tuple(map(int,b['pos']));assert pos not in positions;positions.add(pos)
  assert all(0<=v<int(t['size'][i]) for i,v in enumerate(pos))
  assert 0<=int(b['state'])<len(t['palette'])
  solids[pos]=str(t['palette'][int(b['state'])]['Name'])
 for e in t['entities']:
  n=e['nbt'];assert str(n['id']) in ['mca:male_villager','mca:female_villager'];assert 'UUID' not in n
  assert str(n['ForgeData']['tribes_structure_culture'])=='tribesofmca:'+c
  x,y,z=map(int,e['blockPos']);assert solids[x,y,z]=='minecraft:air' and solids[x,y+1,z]=='minecraft:air'
  assert solids[x,y-1,z]!='minecraft:air'
 pool=json.loads((data/'tribesofmca/worldgen/template_pool/villages'/f'{c}.json').read_text(encoding='utf8'));assert pool['elements'][0]['element']['location']=='tribesofmca:villages/'+c
 print('PASS',c,'beds=8 residents=8 space/floor/palette/checksum valid')
