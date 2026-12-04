"""Prepare Pirate flat-world (structures + 3D ships) and multi-seed coastal settlement QA capture harness."""
from pathlib import Path

root = Path(__file__).resolve().parent
out = root / 'qa2100'
out.mkdir(exist_ok=True)

for name in ('probe.init.gradle', 'java/qa/VisualProbe.java', 'resources/META-INF/mods.toml', 'resources/pack.mcmeta', 'run.py'):
    p = out / name
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text((root / 'qa2000' / name).read_text(encoding='utf8').replace('2000', '2100'), encoding='utf8')

probe_java = (root / 'qa2000/java/qa/Probe.java').read_text(encoding='utf8')
probe_java = probe_java.replace('2000', '2100').replace('nordic_village', 'pirates_village').replace('NORDIC', 'PIRATES')
(out / 'java/qa/Probe.java').write_text(probe_java, encoding='utf8')

flat_py = (root / 'qa2000/visual_flat.py').read_text(encoding='utf8')
flat_py = flat_py.replace('2000', '2100').replace('modular/nordic/rev20_', 'modular/pirates/rev21_').replace('modular/nordic/', 'modular/pirates/')
flat_py = flat_py.replace('villages-2100.json', 'villages-2100.json').replace('Nordic', 'Pirate')
flat_py = flat_py.replace(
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
        }''',
    '''        modules = (
            "house_small", "house_medium", "house_large",
            "captains_tavern", "cargo_warehouse", "sailmakers_loft",
            "covered_shipyard", "coastal_fort", "captains_residence",
            "signal_tower", "harbor_square",
            "ocean_sloop", "ocean_brigantine", "ocean_galleon",
        )
        legacy_map = {
            "house_small": "harbor_house_small",
            "house_medium": "harbor_house_medium",
            "house_large": "harbor_house_large",
            "captains_tavern": "captains_tavern",
            "cargo_warehouse": "cargo_warehouse",
            "sailmakers_loft": "sailmakers_loft",
            "signal_tower": "signal_tower",
            "harbor_square": "harbor_square",
            "ocean_sloop": "drydock_ship",
        }'''
)
flat_py = flat_py.replace('row = next(r for r in manifest["templates"] if r["id"].endswith("/rev20_" + name))',
                          'row = next(r for r in manifest["templates"] if r["id"].endswith("/rev21_" + name))')
flat_py = flat_py.replace(
    '''            if name in legacy_set:
                command(f"place template tribesofmca:modular/pirates/{name} {bx} -62 80")''',
    '''            if name in legacy_map:
                command(f"place template tribesofmca:modular/pirates/{legacy_map[name]} {bx} -62 80")'''
)
flat_py = flat_py.replace(
    '''            target_y = -62 + (8.0 if name in ("chieftain_hall", "watchtower", "timber_gate") else 5.5)''',
    '''            target_y = -62 + (9.0 if name in ("coastal_fort", "captains_residence", "signal_tower", "ocean_brigantine", "ocean_galleon") else 5.5)'''
)
flat_py = flat_py.replace(
    '''            if name in ("timber_longhouse_small", "timber_longhouse_medium", "timber_longhouse_large", "chieftain_hall", "smithy", "barn_stable"):
                subject_cameras[f"{name}_interior"] = (cx, -62 + 4.5, cz + 3.0, 180.0, 6.0)''',
    '''            if name in ("house_small", "house_medium", "house_large", "captains_tavern", "cargo_warehouse", "sailmakers_loft", "captains_residence", "coastal_fort"):
                subject_cameras[f"{name}_interior"] = (cx, -62 + 4.5, cz + 2.5, 180.0, 6.0)'''
)
flat_py = flat_py.replace(
    '''            if name in legacy_set:
                subject_cameras[f"{name}_before"] = (''',
    '''            if name in legacy_map:
                subject_cameras[f"{name}_before"] = ('''
)
(out / 'visual_flat.py').write_text(flat_py, encoding='utf8')

city_py = (root / 'qa2000/visual_city.py').read_text(encoding='utf8')
city_py = city_py.replace('2000', '2100').replace('NORDIC', 'PIRATES').replace('nordic_seed_', 'pirates_seed_').replace('Nordic settlement', 'Pirate port city')
(out / 'visual_city.py').write_text(city_py, encoding='utf8')
print('QA2100 harness prepared.')
