"""Read-only architectural resource checks. Run with Python 3.10+ and Pillow."""
from pathlib import Path
import json
import sys
import zipfile
from io import BytesIO

from PIL import Image

root = Path(__file__).resolve().parents[1] / 'src/main/resources'
jar = zipfile.ZipFile(sys.argv[1]) if len(sys.argv) > 1 else None
prefix = 'assets/tribesofmca/'
namespace = 'tribesofmca:block/'


def files(group, ext):
    values = {}
    for f in (root / prefix / group).rglob('*.' + ext):
        data = f.read_bytes()
        if jar:
            assert data == jar.read(f.relative_to(root).as_posix()), f
        values[f.stem] = json.loads(data) if ext == 'json' else data
    return values


def targets(obj):
    if isinstance(obj, list):
        for value in obj:
            yield from targets(value)
    elif isinstance(obj, dict):
        for key, value in obj.items():
            if key == 'model' and value.startswith(namespace):
                yield value[len(namespace):]
            else:
                yield from targets(value)


models = files('models/block', 'json')
states = files('blockstates', 'json')
tiles = files('textures/block', 'png')
active = set(targets(states))
assert active <= models.keys(), active - models.keys()
used = set()
for name, model in models.items():
    tex = model['textures']
    for resource in tex.values():
        if resource.startswith(namespace):
            key = resource[len(namespace):]
            assert key in tiles, (name, key)
            if name in active:
                used.add(key)
    for el in model.get('elements', []):
        lo, hi = el['from'], el['to']
        assert all(-16 <= a <= b <= 32 for a, b in zip(lo, hi)), name
        for face, params in el['faces'].items():
            ref = params['texture']
            assert not ref.startswith('#') or ref[1:] in tex, (name, ref)
            if 'uv' in params:
                u, v, U, V = params['uv']
                assert u != U and v != V and all(0 <= i <= 16 for i in [u,v,U,V]), name
            else:
                # Implicit UV projects the two axes parallel to the face.
                axis = {'west':0, 'east':0, 'up':1, 'down':1, 'north':2, 'south':2}[face]
                for i in range(3):
                    if i != axis:
                        assert 0 <= lo[i] < hi[i] <= 16, (name, face, lo, hi)
assert tiles.keys() == used, tiles.keys() - used
for name, data in tiles.items():
    im = Image.open(BytesIO(data)).convert('RGBA')
    assert im.size == (16, 16), name
    alpha = {color[3] for _, color in im.getcolors(256)}
    assert alpha == ({0, 255} if name == 'thatch_fringe' else {255}), name
for k in ('thatch_eave', 'thatch_eave_top'):
    for fringe in models[k]['elements'][1:]:
        assert set(fringe['faces']) in ({'north','south'}, {'east','west'})
        a, b = [f['uv'] for f in fringe['faces'].values()]
        assert b == [a[2],a[1],a[0],a[3]]
for k in ('bark_roof_slope_45','bark_roof_slope_67','conical_thatch_roof'):
    # Next step starts one cell higher and one cell north, before rotation.
    elements = models[k]['elements']
    lip = elements[-1]
    for box, offset in [(elements[2],(0,0,0)), (elements[0],(0,16,-16))]:
        for i, delta in enumerate(offset):
            assert min(lip['to'][i],box['to'][i]+delta) > max(lip['from'][i],box['from'][i]+delta), k
for k in targets(states['palm_thatch_roof']):
    assert models[k]['textures']['top'] == namespace + 'thatch_top'
print(f'OK: {len(tiles)} tiles, {len(models)} models, {len(states)} blockstates, UV, alpha, roof joints')
