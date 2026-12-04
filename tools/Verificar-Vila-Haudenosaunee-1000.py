"""Check the palisaded village templates and their compatibility with older saves."""
from collections import Counter
from hashlib import sha256
from pathlib import Path
import json
import nbtlib

ROOT = Path(__file__).resolve().parents[1]
DATA = ROOT/'src/main/resources/data/tribesofmca'
manifest = json.loads((ROOT/'docs/villages-1000.json').read_text(encoding='utf-8'))
entries = {entry['id']:entry for entry in manifest['templates']}
assert len(entries) == 10


def structure_path(ident):
    return DATA/'structures'/(ident.split(':')[1]+'.nbt')


previous = {}
for release in (700, 900):
    catalogue = json.loads((ROOT/f'docs/villages-{release}.json').read_text(encoding='utf-8'))
    previous.update({entry['id']:entry['sha256'] for entry in catalogue['templates']})
for ident, digest in previous.items():
    assert sha256(structure_path(ident).read_bytes()).hexdigest() == digest, ident

for ident, entry in entries.items():
    name = ident.rsplit('/',1)[1]
    file = structure_path(ident)
    assert sha256(file.read_bytes()).hexdigest() == entry['sha256']
    template = nbtlib.load(file)
    assert int(template['DataVersion']) == 3465 and list(template['size']) == entry['size']
    palette = template['palette']
    assert all(str(state['Name']).startswith('minecraft:') for state in palette)
    blocks = {tuple(block['pos']):palette[block['state']] for block in template['blocks']}
    assert len(blocks) == len(template['blocks'])
    assert all(0 <= v < entry['size'][i] for pos in blocks for i,v in enumerate(pos))
    names = Counter(str(state['Name']).removeprefix('minecraft:') for state in blocks.values())
    assert len(template['entities']) == entry['residents']
    assert names['purple_bed'] == entry['residents']*2
    observed = []
    for entity in template['entities']:
        x,y,z = map(int,entity['blockPos'])
        assert blocks[x,y,z]['Name'] == blocks[x,y+1,z]['Name'] == 'minecraft:air'
        assert blocks[x,y-1,z]['Name'] == 'minecraft:spruce_planks'
        assert blocks[x,y,z-2]['Properties']['part'] == 'head'
        assert blocks[x,y,z-1]['Properties']['part'] == 'foot'
        data = entity['nbt']['ForgeData']
        assert data['tribes_structure_culture'] == 'tribesofmca:haudenosaunee'
        assert 'UUID' not in entity['nbt'] and entity['nbt']['Age'] == 0
        observed.append(str(data['tribes_initial_job']).removeprefix('minecraft:'))
    assert observed == manifest['roles'].get(name,[]), (name,observed)
    for site, count in manifest['workplaces'].get(name,{}).items():
        assert names[site] == count, (name,site,names[site])

    connectors = [block['nbt'] for block in template['blocks'] if 'nbt' in block
                  and block['nbt']['id'] == 'minecraft:jigsaw']
    assert len(connectors) == len(entry['connectors'])
    for connector in connectors:
        pool = str(connector['pool'])
        if pool != 'minecraft:empty':
            source = DATA/'worldgen/template_pool'/(pool.split(':')[1]+'.json')
            config = json.loads(source.read_text(encoding='utf-8'))
            assert config['name'] == pool
            for item in config['elements']:
                assert item['element']['location'] in entries, (name, pool)

    if name == 'palisade_gate':
        for x in range(5,10):
            assert blocks[x,2,24]['Name'] == 'minecraft:packed_mud'
            assert all(blocks[x,y,24]['Name'] == 'minecraft:air' for y in range(3,7))
        assert names['purple_wall_banner'] == 2
    if name == 'arched_council_house':
        assert names['bookshelf'] == 4
    if name == 'ceremonial_plaza':
        assert len(connectors) == 9 and names['campfire'] == 4
    elif name == 'palisade_corner':
        assert len(connectors) == 1 and names['dark_oak_log'] >= 49*4-1
    else:
        for x in range(15):
            if name == 'palisade_gate' and 5 <= x <= 9:
                continue
            for y in range(3,7):
                kind = blocks[x,y,24]['Name']
                if kind == 'minecraft:jigsaw':
                    assert (x,y) == (14,3)
                    assert any(c['final_state'] == 'minecraft:dark_oak_log[axis=y]' for c in connectors)
                elif name == 'palisade_gate' and y in (5,6) and kind in (
                        'minecraft:wall_torch','minecraft:purple_wall_banner'):
                    continue
                else:
                    assert kind == 'minecraft:dark_oak_log', (name,x,y,kind)

assert sum(entry['residents'] for entry in entries.values()) == 7
assert len(manifest['slots']) == 8
print(f'PASS: {len(entries)} vanilla templates, 7 assigned residents, {len(previous)} prior templates preserved.')
