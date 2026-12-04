"""Prepare Maya flat-world and multi-seed settlement QA capture harness."""
from pathlib import Path

root = Path(__file__).resolve().parent
out = root / 'qa1900'
out.mkdir(exist_ok=True)

for name in ('probe.init.gradle', 'java/qa/VisualProbe.java', 'resources/META-INF/mods.toml', 'resources/pack.mcmeta', 'run.py'):
    p = out / name
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text((root / 'qa1800' / name).read_text(encoding='utf8').replace('1800', '1900'), encoding='utf8')

probe_java = (root / 'qa1800/java/qa/Probe.java').read_text(encoding='utf8')
probe_java = probe_java.replace('1800', '1900').replace('hausa_village', 'maya_village').replace('CITY', 'MAYA')
(out / 'java/qa/Probe.java').write_text(probe_java, encoding='utf8')

flat_py = (root / 'qa1800/visual_flat.py').read_text(encoding='utf8')
flat_py = flat_py.replace('1800', '1900').replace('modular/hausa', 'modular/maya').replace('villages-1800-hausa.json', 'villages-1900-maya.json')
flat_py = flat_py.replace(
    '''        modules = (
            "gida_small", "gida_medium", "gida_large",
            "mosque", "royal_palace", "suq_market",
            "granary_court", "city_gate", "adobe_plaza",
        )''',
    '''        modules = (
            "pyramid_temple", "courtyard_palace", "ball_court",
            "round_observatory", "thatched_home_small", "thatched_home_medium",
            "thatched_home_large", "ceremonial_square", "terrace_workyard",
        )'''
)
flat_py = flat_py.replace('"mosque", "royal_palace"', '"pyramid_temple", "courtyard_palace", "round_observatory"')
flat_py = flat_py.replace('"gida_small", "gida_medium", "gida_large", "mosque", "royal_palace", "suq_market"', '"pyramid_temple", "courtyard_palace", "round_observatory", "thatched_home_small", "thatched_home_medium", "thatched_home_large"')
(out / 'visual_flat.py').write_text(flat_py, encoding='utf8')

city_py = (root / 'qa1800/visual_city.py').read_text(encoding='utf8')
city_py = city_py.replace('1800', '1900').replace('CITY', 'MAYA').replace('city_seed_', 'maya_seed_').replace('Hausa city', 'Maya city')
(out / 'visual_city.py').write_text(city_py, encoding='utf8')
print('QA1900 harness prepared.')
