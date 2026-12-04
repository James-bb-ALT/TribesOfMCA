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
REPORT = ROOT/'dist/qa-1000'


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
    expected = set(re.findall(r'\[QA1000\] PASS mca_registered_residence ([a-f0-9-]{36})',log))
    assert len(expected) == 7
    cx,cz = map(int,re.search(r'\[QA1000\] CAMERA (-?\d+) \d+ (-?\d+) haudenosaunee',log).groups())
    homes = {}
    jobs = set()
    roles = Counter()
    for x in range((cx-45)>>9,((cx+45)>>9)+1):
        for z in range((cz-45)>>9,((cz+45)>>9)+1):
            file = world/'entities'/f'r.{x}.{z}.mca'
            if not file.is_file():
                continue
            for npc in saved_entities(file):
                if 'UUID' not in npc or (uid:=entity_id(npc)) not in expected:
                    continue
                data = npc['ForgeData']
                assert data['tribes_structure_culture'] == 'tribesofmca:haudenosaunee'
                assert 'tribes_initial_assignment' not in data
                memories = npc['Brain']['memories']
                home,job = (memories[key]['value'] for key in ('minecraft:home','minecraft:job_site'))
                assert home['dimension'] == job['dimension'] == 'minecraft:overworld'
                homes[uid] = pack_position(home['pos'])
                jobs.add(tuple(job['pos']))
                roles[str(npc['VillagerData']['profession'])] += 1

    assert homes.keys() == expected and len(set(homes.values())) == len(jobs) == 7
    assert roles == {'minecraft:fletcher':2,'minecraft:shepherd':1,'minecraft:farmer':4}
    villages = nbtlib.load(world/'data/mca_villages.dat')['data']['villages']
    assert any(all(village['residentHomes'].get(uid)==pos for uid,pos in homes.items()) for village in villages)
    print(f'{mode}: 7 saved beds in MCA, 7 saved workplaces, professions match.')


if __name__ == '__main__':
    for scenario in ('minimal','terrain'):
        verify(scenario)
