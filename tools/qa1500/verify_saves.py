"""Read the stopped QA worlds and verify both native save records."""
from collections import Counter
from io import BytesIO
from pathlib import Path
from uuid import UUID
import gzip
import json
import re
import zlib
import nbtlib

ROOT = Path(__file__).resolve().parents[2]
REPORT = ROOT/'dist/qa-1500'


def saved_entities(file):
    region = file.read_bytes()
    for entry in range(0, 4096, 4):
        offset = int.from_bytes(region[entry:entry+3], 'big') * 4096
        if offset == 0:
            continue
        length = int.from_bytes(region[offset:offset+4], 'big')
        decode = {1:gzip.decompress, 2:zlib.decompress}[region[offset+4]]
        chunk = nbtlib.File.parse(BytesIO(decode(region[offset+5:offset+4+length])))
        yield from chunk['Entities']


def entity_id(entity):
    return str(UUID(bytes=b''.join(int(part).to_bytes(4,'big',signed=True) for part in entity['UUID'])))


def pack_position(pos):
    x,y,z = map(int,pos)
    number = ((x & 0x3ffffff) << 38) | ((z & 0x3ffffff) << 12) | (y & 0xfff)
    return number if number < 1<<63 else number-(1<<64)


def verify(mode):
    evidence = REPORT/mode
    end = json.loads((evidence/'result.json').read_text(encoding='utf-8'))
    assert end['pass'] and end['exit'] == 0
    assert end['run'] == (evidence/'environment.txt').read_text(encoding='utf-8').strip()
    world = Path(end['run'])/'world'
    log = (evidence/'server.log').read_text(encoding='utf-8')
    expected = set(re.findall(r'\[QA1500\] PASS mca_registered_residence ([a-f0-9-]{36})',log))
    assert len(expected) == 22
    boxes = [tuple(map(int,m[1:])) for m in re.findall(
        r'\[QA1500\] SAMPLE (\w+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+) (-?\d+)',log)]
    assert len(boxes)==4
    regions = {(x,z) for ax,ay,az,bx,by,bz in boxes
               for x in range((ax-128)>>9,((bx+128)>>9)+1)
               for z in range((az-128)>>9,((bz+128)>>9)+1)}
    homes = {}
    jobs = set()
    roles = Counter()
    populations = Counter()
    for x,z in regions:
            file = world/'entities'/f'r.{x}.{z}.mca'
            if not file.is_file():
                continue
            for npc in saved_entities(file):
                if 'UUID' not in npc or (uid:=entity_id(npc)) not in expected:
                    continue
                data = npc['ForgeData']
                assert not int(npc.get('NoAI',0))
                assert data['tribes_structure_culture'] == 'tribesofmca:pirates'
                populations[str(data.get('tribes_initial_structure','tribesofmca:pirates_village'))] += 1
                assert 'tribes_initial_assignment' not in data
                memories = npc['Brain']['memories']
                home,job = (memories[key]['value'] for key in ('minecraft:home','minecraft:job_site'))
                assert home['dimension'] == job['dimension'] == 'minecraft:overworld'
                homes[uid] = pack_position(home['pos'])
                jobs.add(tuple(job['pos']))
                roles[str(npc['VillagerData']['profession'])] += 1

    assert homes.keys() == expected and len(set(homes.values())) == len(jobs) == 22
    assert roles == {'minecraft:fisherman':18,'minecraft:shepherd':2,'minecraft:butcher':2}
    assert populations == {'tribesofmca:pirates_village':7,'tribesofmca:pirate_sloop':3,
                           'tribesofmca:pirate_brigantine':5,'tribesofmca:pirate_galleon':7}
    villages = nbtlib.load(world/'data/mca_villages.dat')['data']['villages']
    assert all(any(village['residentHomes'].get(uid)==pos for village in villages) for uid,pos in homes.items())
    print(f'{mode}: 22 saved beds in MCA, 22 saved workplaces, professions match.')


def verify_reload_homes():
    evidence=REPORT/'reload'
    end=json.loads((evidence/'result.json').read_text())
    assert end['pass'] and end['exit']==0
    world=Path(end['run'])/'world'
    log=(evidence/'server.log').read_text(encoding='utf8')
    expected=set(re.findall(r'\[QA1500\] PASS mca_registered_residence ([a-f0-9-]{36})',log))
    assert len(expected)==22
    homes={}
    roles=Counter()
    for file in (world/'entities').glob('r.*.mca'):
        for npc in saved_entities(file):
            if 'UUID' not in npc or (uid:=entity_id(npc)) not in expected:continue
            assert not int(npc.get('NoAI',0)) and float(npc['Health'])>0
            data=npc['ForgeData']
            assert data['tribes_birth_culture']==data['tribes_structure_culture']=='tribesofmca:pirates'
            home=npc['Brain']['memories']['minecraft:home']['value']
            assert home['dimension']=='minecraft:overworld'
            homes[uid]=pack_position(home['pos'])
            roles[str(npc['VillagerData']['profession'])]+=1
    assert homes.keys()==expected and len(set(homes.values()))==22
    villages=nbtlib.load(world/'data/mca_villages.dat')['data']['villages']
    assert all(any(v['residentHomes'].get(uid)==pos for v in villages) for uid,pos in homes.items())
    print(f'reload: 22 living residents, 22 native MCA homes; autonomous careers {dict(roles)}')


if __name__ == '__main__':
    for scenario in ('minimal','terrain'):
        verify(scenario)
    if (REPORT/'reload/result.json').exists():verify_reload_homes()
