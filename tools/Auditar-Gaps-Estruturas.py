"""Automated geometric & semantic gap auditor across all 6 civilizations' active NBT templates."""
from pathlib import Path
import nbtlib

ROOT = Path(__file__).resolve().parents[1]
STRUCTS = ROOT / 'src/main/resources/data/tribesofmca/structures/modular'

ATTACHABLE_WALL_PREFIXES = (
    'minecraft:ladder', 'minecraft:vine', 'minecraft:wall_torch', 'minecraft:soul_wall_torch',
)
ROOF_OR_OVERHANG = (
    'stairs', 'slab', 'eave', 'ridge', 'corner', 'finial', 'crossed_beam', 'roof',
    'awning', 'leaves', 'wool', 'fence', 'wall_banner', 'lantern', 'torch', 'shutter',
    'shield', 'weapon_rack', 'bottle_shelf', 'hay_rack', 'wall_lantern', 'support',
    'brace', 'arch', 'arcade', 'balcony', 'cornice', 'pinnacle', 'comb', 'gate',
)
POIS = {
    'minecraft:barrel', 'minecraft:blast_furnace', 'minecraft:smoker',
    'minecraft:loom', 'minecraft:composter', 'minecraft:lectern',
}


def is_roof_or_decor(name):
    return any(tok in name for tok in ROOF_OR_OVERHANG)


def audit_template(path):
    f = nbtlib.load(path)
    palette = f['palette']
    blocks = {}
    for b in f['blocks']:
        pos = tuple(map(int, b['pos']))
        blocks[pos] = palette[int(b['state'])]

    def name_at(x, y, z):
        st = blocks.get((x, y, z))
        return str(st['Name']) if st is not None else 'minecraft:air'

    issues = []
    # 1. Floating structural/furniture blocks & detached wall banners
    for (x, y, z), st in blocks.items():
        nm = str(st['Name'])
        if nm in ('minecraft:air', 'minecraft:jigsaw', 'minecraft:water', 'minecraft:campfire'):
            continue
        if nm.endswith('_wall_banner'):
            props = st.get('Properties', {})
            facing = str(props.get('facing', 'north'))
            dx, dz = {'north': (0, 1), 'south': (0, -1), 'east': (-1, 0), 'west': (1, 0)}.get(facing, (0, 0))
            if name_at(x + dx, y, z + dz) == 'minecraft:air':
                issues.append(f'detached_banner@{x},{y},{z}')
            continue
        if y > 0 and name_at(x, y - 1, z) == 'minecraft:air' and not is_roof_or_decor(nm):
            # Check if it's a bed, chest, or table/bench/barrel/hearth/block that should be supported
            if not (nm.endswith('_log') or nm.endswith('_planks') or nm.endswith('_wall')):
                issues.append(f'floating:{nm}@{x},{y},{z}')

    # 2. Check ridge continuity / floating ridge above roof
    for (x, y, z), st in blocks.items():
        nm = str(st['Name'])
        if 'ridge' in nm or 'roof_cap' in nm or 'finial' in nm:
            below = name_at(x, y - 1, z)
            adj_roof = any(
                'stairs' in name_at(x + dx, y - 1, z + dz) or 'roof' in name_at(x + dx, y - 1, z + dz)
                or 'block' in name_at(x + dx, y - 1, z + dz)
                for dx, dz in ((0, 0), (1, 0), (-1, 0), (0, 1), (0, -1))
            )
            if below == 'minecraft:air' and not adj_roof:
                issues.append(f'floating_ridge:{nm}@{x},{y},{z}')

    # 3. Check doors have walkable air on at least one side
    for (x, y, z), st in blocks.items():
        nm = str(st['Name'])
        if nm.endswith('_door') and str(st.get('Properties', {}).get('half', '')) == 'lower':
            free = any(name_at(x + dx, y, z + dz) == 'minecraft:air' for dx, dz in ((0, 1), (0, -1), (1, 0), (-1, 0)))
            if not free:
                issues.append(f'blocked_door@{x},{y},{z}')

    # 4. Check POIs have adjacent walkable air
    poi_count = 0
    for (x, y, z), st in blocks.items():
        nm = str(st['Name'])
        if nm in POIS:
            poi_count += 1
            adj = any(
                name_at(x + dx, y, z + dz) == 'minecraft:air' and name_at(x + dx, y + 1, z + dz) == 'minecraft:air'
                for dx, dz in ((0, 1), (0, -1), (1, 0), (-1, 0))
            )
            if not adj:
                issues.append(f'blocked_poi:{nm}@{x},{y},{z}')

    return len(blocks), len(f['entities']), poi_count, issues


def main():
    cultures = {
        'guarani': sorted((STRUCTS / 'guarani').glob('*.nbt')),
        'haudenosaunee': sorted((STRUCTS / 'haudenosaunee').glob('rev17_*.nbt')),
        'hausa': sorted((STRUCTS / 'hausa').glob('rev18_*.nbt')),
        'maya': sorted((STRUCTS / 'maya').glob('rev19_*.nbt')),
        'nordic': sorted((STRUCTS / 'nordic').glob('rev20_*.nbt')),
        'pirates': sorted((STRUCTS / 'pirates').glob('rev21_*.nbt')),
    }
    total_templates = 0
    total_issues = 0
    for culture, paths in cultures.items():
        print(f'=== {culture.upper()} ({len(paths)} templates) ===')
        for p in paths:
            total_templates += 1
            bcount, res, pois, issues = audit_template(p)
            total_issues += len(issues)
            status = 'OK' if not issues else f'ISSUES({len(issues)}): ' + ', '.join(issues[:5])
            print(f'  {p.stem}: blocks={bcount}, residents={res}, pois={pois} -> {status}')
    print(f'TOTAL: {total_templates} active templates audited, {total_issues} geometric/access issues found.')


if __name__ == '__main__':
    main()
