"""Prepare Nordic flat-world and multi-seed settlement QA capture harness."""
from pathlib import Path

root = Path(__file__).resolve().parent
out = root / 'qa2000'
out.mkdir(exist_ok=True)

for name in ('probe.init.gradle', 'java/qa/VisualProbe.java', 'resources/META-INF/mods.toml', 'resources/pack.mcmeta', 'run.py'):
    p = out / name
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text((root / 'qa1900' / name).read_text(encoding='utf8').replace('1900', '2000'), encoding='utf8')

probe_java = (root / 'qa1900/java/qa/Probe.java').read_text(encoding='utf8')
probe_java = probe_java.replace('1900', '2000').replace('maya_village', 'nordic_village').replace('MAYA', 'NORDIC')
(out / 'java/qa/Probe.java').write_text(probe_java, encoding='utf8')

flat_py = (root / 'qa1900/visual_flat.py').read_text(encoding='utf8')
flat_py = flat_py.replace('1900', '2000').replace('modular/maya/rev19_', 'modular/nordic/rev20_').replace('modular/maya/', 'modular/nordic/')
flat_py = flat_py.replace('villages-2000-maya.json', 'villages-2000.json').replace('Maya', 'Nordic')
flat_py = flat_py.replace(
    '''        modules = (
            "pyramid_temple", "courtyard_palace", "ball_court",
            "round_observatory", "thatched_home_small", "thatched_home_medium",
            "thatched_home_large", "ceremonial_square", "terrace_workyard",
        )''',
    '''        modules = (
            "timber_longhouse_small", "timber_longhouse_medium", "timber_longhouse_large",
            "chieftain_hall", "smithy", "barn_stable",
            "watchtower", "timber_gate", "moot_square",
            "turf_house", "carpentry_workshop", "fishing_hut",
            "norse_shipyard", "norse_harbor",
        )
        legacy_set = {
            "timber_longhouse_small", "timber_longhouse_medium", "timber_longhouse_large",
            "chieftain_hall", "smithy", "barn_stable",
            "watchtower", "timber_gate", "moot_square",
        }'''
)
flat_py = flat_py.replace('row = next(r for r in manifest["templates"] if r["id"].endswith("/rev19_" + name))',
                          'row = next(r for r in manifest["templates"] if r["id"].endswith("/rev20_" + name))')
flat_py = flat_py.replace(
    '''            command(f"place template tribesofmca:modular/nordic/{name} {bx} -62 80")''',
    '''            if name in legacy_set:
                command(f"place template tribesofmca:modular/nordic/{name} {bx} -62 80")'''
)
flat_py = flat_py.replace(
    '''            target_y = -62 + (8.0 if name in ("pyramid_temple", "courtyard_palace", "round_observatory") else 5.5)''',
    '''            target_y = -62 + (8.0 if name in ("chieftain_hall", "watchtower", "timber_gate") else 5.5)'''
)
flat_py = flat_py.replace(
    '''            if name in ("gida_small", "gida_medium", "gida_large", "pyramid_temple", "courtyard_palace", "round_observatory", "suq_market"):
                subject_cameras[f"{name}_interior"] = (cx, -62 + 4.8, 6.0, 0.0, 4.0)''',
    '''            if name in ("timber_longhouse_small", "timber_longhouse_medium", "timber_longhouse_large", "chieftain_hall", "smithy", "barn_stable"):
                subject_cameras[f"{name}_interior"] = (cx, -62 + 4.5, cz + 3.0, 180.0, 6.0)'''
)
flat_py = flat_py.replace(
    '''            subject_cameras[f"{name}_before"] = (
                cx - dist * 0.65, -48, 80 + cz - dist * 0.75,
                math.degrees(math.atan2(-dist * 0.65, dist * 0.75)),
                math.degrees(math.atan2(7.5, dist)),
            )''',
    '''            if name in legacy_set:
                subject_cameras[f"{name}_before"] = (
                    cx - dist * 0.65, -48, 80 + cz - dist * 0.75,
                    math.degrees(math.atan2(-dist * 0.65, dist * 0.75)),
                    math.degrees(math.atan2(7.5, dist)),
                )'''
)
(out / 'visual_flat.py').write_text(flat_py, encoding='utf8')

city_py = (root / 'qa1900/visual_city.py').read_text(encoding='utf8')
city_py = city_py.replace('1900', '2000').replace('MAYA', 'NORDIC').replace('maya_seed_', 'nordic_seed_').replace('Maya city', 'Nordic settlement')
(out / 'visual_city.py').write_text(city_py, encoding='utf8')
print('QA2000 harness prepared.')
