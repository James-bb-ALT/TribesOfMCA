"""Apply the 17.0.0 architecture resources without replacing local gameplay code."""
from pathlib import Path
from zipfile import ZipFile, ZIP_DEFLATED
from hashlib import sha256
import sys

source, built, dest = map(Path, sys.argv[1:])
expected = 'b5f3e259bb10af4c11bc424603e22814548f0971723c0990130f45d3601d05b8'
if sha256(source.read_bytes()).hexdigest() != expected:
    raise SystemExit('Expected the Optimized fps 16.0.13 build. No changes made.')
assets = tuple('assets/tribesofmca/' + part + '/' for part in ('blockstates','models/block','textures/block'))
meta = {'META-INF/mods.toml','META-INF/MANIFEST.MF'}
with ZipFile(source) as old, ZipFile(built) as new:
    paths = [p for p in new.namelist() if p.startswith(assets) and not p.endswith('/')]
    assert b'version="17.0.0"' in new.read('META-INF/mods.toml')
    assert not any(n.endswith(('.SF','.RSA','.DSA')) for n in old.namelist())
    with ZipFile(dest, 'x', compression=ZIP_DEFLATED) as output:
        for entry in old.infolist():
            path = entry.filename
            if path not in paths:
                data = old.read(path)
                if path in meta:
                    data = data.replace(b'16.0.13', b'17.0.0')
                    if path.endswith('.toml'):
                        mark = b"description='''"
                        intro = new.read(path).split(mark)[1].split(b'Reconstru')[0]
                        assert len(intro) < 250 and b'16' in intro
                        data = data.replace(mark, mark + intro, 1)
                output.writestr(path, data)
        for path in paths:
            output.writestr(path, new.read(path))
    with ZipFile(dest) as installed:
        assert installed.testzip() is None
        assert len(installed.namelist()) == len(set(installed.namelist()))
        for path in old.namelist():
            if path not in meta and path not in paths:
                assert old.read(path) == installed.read(path), path
        for path in paths:
            assert new.read(path) == installed.read(path), path
        print('Verified',len(paths),'assets, unchanged gameplay and world generation')
