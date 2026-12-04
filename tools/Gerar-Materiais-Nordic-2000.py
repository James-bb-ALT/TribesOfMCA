"""Deterministic 16px Norse textures and static baked block resources for Nordic (rev20_)."""
from pathlib import Path
import json
import random
from PIL import Image, ImageDraw

ROOT = Path(__file__).resolve().parents[1] / 'src/main/resources'
A = ROOT / 'assets/tribesofmca'
TEX = A / 'textures/block'
TEX.mkdir(parents=True, exist_ok=True)


def write(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + '\n', encoding='utf8')


def cube(lo, hi, texture, uv=None):
    faces = {}
    for f in ('up', 'down', 'north', 'south', 'east', 'west'):
        face = {'texture': texture}
        if uv:
            face['uv'] = uv
        faces[f] = face
    return {'from': lo, 'to': hi, 'faces': faces}


def facing_variants(model):
    return {
        'variants': {
            'facing=north': {'model': model},
            'facing=east': {'model': model, 'y': 90},
            'facing=south': {'model': model, 'y': 180},
            'facing=west': {'model': model, 'y': 270},
        }
    }


def pillar_variants(model, hmodel=None):
    hm = hmodel or model
    return {
        'variants': {
            'axis=y': {'model': model},
            'axis=z': {'model': hm, 'x': 90},
            'axis=x': {'model': hm, 'x': 90, 'y': 90},
        }
    }


def stair_variants(base):
    variants = {}
    rot_y = {'east': 0, 'south': 90, 'west': 180, 'north': 270}
    for facing, y in rot_y.items():
        for half in ('bottom', 'top'):
            for shape in ('straight', 'inner_left', 'inner_right', 'outer_left', 'outer_right'):
                suffix = '' if shape == 'straight' else ('_inner' if 'inner' in shape else '_outer')
                sy = y
                if shape in ('inner_left', 'outer_left'):
                    sy = (y + 270) % 360
                entry = {'model': f'{base}{suffix}'}
                if half == 'top':
                    entry['x'] = 180
                    if shape == 'straight':
                        sy = y
                    elif shape in ('inner_right', 'outer_right'):
                        sy = (y + 90) % 360
                    else:
                        sy = y
                if sy:
                    entry['y'] = sy
                if 'x' in entry or 'y' in entry:
                    entry['uvlock'] = True
                variants[f'facing={facing},half={half},shape={shape}'] = entry
    return {'variants': variants}


def generate_textures():
    rng = random.Random(2000)

    # 1. Weathered dark wooden shingles (overlapping diamond/rounded scale courses)
    shingle = Image.new('RGB', (16, 16))
    s_cols = [(64, 48, 36), (76, 57, 42), (54, 40, 30), (86, 65, 48), (44, 32, 24)]
    for y in range(16):
        course = y // 4
        for x in range(16):
            offset = (course % 2) * 2
            edge = (y % 4 == 3) or ((x + offset) % 4 == 0 and y % 4 >= 2)
            if edge:
                c = (32, 23, 17)
            else:
                c = s_cols[(course + (x + offset) // 4 + rng.randint(0, 1)) % len(s_cols)]
            shingle.putpixel((x, y), c)
    shingle.save(TEX / 'norse_wooden_shingle.png')

    # 2. Turf roof top (lush Nordic moss, grass & heather)
    turf_top = Image.new('RGB', (16, 16))
    t_cols = [(68, 98, 44), (82, 114, 52), (56, 84, 36), (95, 126, 58), (74, 102, 48)]
    for y in range(16):
        for x in range(16):
            c = t_cols[(x * 3 + y * 5 + rng.randint(0, 2)) % len(t_cols)]
            if rng.random() < 0.08:
                c = (114, 134, 66)
            turf_top.putpixel((x, y), c)
    turf_top.save(TEX / 'norse_turf_top.png')

    # 3. Turf roof side (sod + dark peat soil + birch/bark underlay)
    turf_side = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            if y < 5 or (y == 5 and (x + rng.randint(0, 1)) % 2 == 0):
                c = t_cols[(x + y) % len(t_cols)]
            elif y < 12:
                c = (66, 48, 34) if (x + y) % 3 else (54, 38, 26)
            else:
                c = (84, 64, 46) if x % 2 == 0 else (72, 54, 38)
            turf_side.putpixel((x, y), c)
    turf_side.save(TEX / 'norse_turf_side.png')

    # 4. Norse structural timber (dark smoked pine / oak grain)
    timber = Image.new('RGB', (16, 16))
    w_cols = [(72, 50, 34), (84, 59, 40), (60, 41, 28), (94, 67, 45)]
    for x in range(16):
        for y in range(16):
            c = w_cols[(x + (1 if rng.random() < 0.25 else 0)) % len(w_cols)]
            if x in (0, 15):
                c = (46, 31, 21)
            timber.putpixel((x, y), c)
    timber.save(TEX / 'norse_timber.png')

    # 5. Norse timber end grain
    end = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            d = max(abs(x - 7.5), abs(y - 7.5))
            if d > 6.5:
                c = (46, 31, 21)
            elif int(d) % 2 == 0:
                c = (118, 86, 56)
            else:
                c = (94, 67, 44)
            end.putpixel((x, y), c)
    end.save(TEX / 'norse_timber_end.png')

    # 6. Norse vertical planks (stave-wall style with recessed grooves)
    vplanks = Image.new('RGB', (16, 16))
    for x in range(16):
        groove = x % 4 == 0
        for y in range(16):
            if groove:
                c = (38, 26, 18)
            else:
                c = w_cols[(x // 4 + (1 if rng.random() < 0.2 else 0)) % len(w_cols)]
            vplanks.putpixel((x, y), c)
    vplanks.save(TEX / 'norse_vertical_planks.png')

    # 7. Norse carved knotwork (interlaced warm amber-ochre on dark oak)
    knot = timber.copy()
    d = ImageDraw.Draw(knot)
    gold = (168, 126, 72)
    hi = (196, 154, 94)
    shadow = (38, 25, 16)
    d.rectangle([1, 1, 14, 14], outline=shadow)
    for i in range(2, 14, 4):
        d.line([(i, 2), (i + 3, 5), (i, 8), (i + 3, 11), (i, 13)], fill=gold, width=1)
        d.point((i + 1, 4), fill=hi)
        d.point((i + 1, 10), fill=hi)
    d.line([(2, 7), (13, 7)], fill=hi, width=1)
    knot.save(TEX / 'norse_knotwork.png')

    # 8. Norse frieze (diamond & rune-band carving)
    frieze = timber.copy()
    d = ImageDraw.Draw(frieze)
    d.line([(0, 2), (15, 2)], fill=(154, 112, 62))
    d.line([(0, 13), (15, 13)], fill=(154, 112, 62))
    for x0 in (2, 7, 12):
        d.polygon([(x0, 5), (x0 + 2, 7), (x0, 10), (x0 - 2, 7)], outline=(188, 144, 86))
    frieze.save(TEX / 'norse_frieze.png')

    # 9. Glacial fieldstone foundation (irregular grey/blue-grey granite with dark mortar)
    stone = Image.new('RGB', (16, 16))
    st_cols = [(98, 102, 106), (114, 118, 122), (82, 86, 90), (128, 130, 132), (90, 95, 102)]
    for y in range(16):
        for x in range(16):
            mortar = (y in (0, 5, 11)) or (x in (0, 7, 13) and y % 5 != 0)
            if mortar:
                c = (56, 58, 62)
            else:
                c = st_cols[(x // 3 + y // 4 + rng.randint(0, 1)) % len(st_cols)]
            stone.putpixel((x, y), c)
    stone.save(TEX / 'norse_stone_foundation.png')

    # 10. Round shield face (quartered crimson & bone with iron rim & central boss)
    shield = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            dx, dy = x - 7.5, y - 7.5
            r2 = dx * dx + dy * dy
            if r2 > 58:
                c = (44, 30, 20)
            elif r2 > 44:
                c = (118, 124, 130)  # iron rim
            elif r2 < 7:
                c = (148, 154, 160)  # iron boss
            elif (dx >= 0 and dy >= 0) or (dx < 0 and dy < 0):
                c = (156, 44, 38)    # crimson quarter
            else:
                c = (204, 186, 146)  # bone/ochre quarter
            shield.putpixel((x, y), c)
    shield.save(TEX / 'norse_shield.png')

    # 11. Iron & forge ember textures
    iron = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            iron.putpixel((x, y), (74, 78, 84) if (x + y + rng.randint(0, 1)) % 2 == 0 else (58, 62, 68))
    iron.save(TEX / 'norse_iron.png')

    ember = Image.new('RGB', (16, 16))
    e_cols = [(224, 96, 24), (246, 158, 42), (132, 34, 16), (48, 36, 32)]
    for y in range(16):
        for x in range(16):
            ember.putpixel((x, y), e_cols[rng.randrange(len(e_cols))])
    ember.save(TEX / 'norse_ember.png')

    # 12. Dried fish / provisions rack & hay texture
    hay = Image.new('RGB', (16, 16))
    h_cols = [(186, 152, 68), (168, 132, 54), (204, 170, 82), (148, 114, 44)]
    for y in range(16):
        for x in range(16):
            hay.putpixel((x, y), h_cols[(x + y * 2 + rng.randint(0, 1)) % len(h_cols)])
    hay.save(TEX / 'norse_hay.png')

    provisions = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            if y < 3:
                c = (84, 59, 40)
            elif x in (3, 4, 8, 9, 12, 13) and 3 <= y <= 13:
                c = (164, 124, 92) if y % 2 == 0 else (138, 98, 70)
            else:
                c = (56, 40, 28)
            provisions.putpixel((x, y), c)
    provisions.save(TEX / 'norse_provisions.png')


def generate_models_and_states():
    # Shingle & Turf full blocks
    for name, top, side in (
        ('wooden_shingle_block', 'norse_wooden_shingle', 'norse_wooden_shingle'),
        ('turf_roof_block', 'norse_turf_top', 'norse_turf_side'),
        ('norse_vertical_planks', 'norse_timber_end', 'norse_vertical_planks'),
        ('stone_foundation', 'norse_stone_foundation', 'norse_stone_foundation'),
    ):
        write(A / f'models/block/{name}.json', {
            'parent': 'minecraft:block/cube_column',
            'textures': {'end': f'tribesofmca:block/{top}', 'side': f'tribesofmca:block/{side}'},
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    # Stairs & corners
    for name, top, side in (
        ('wooden_shingle_stairs', 'norse_wooden_shingle', 'norse_wooden_shingle'),
        ('wooden_shingle_corner', 'norse_wooden_shingle', 'norse_wooden_shingle'),
        ('turf_roof_stairs', 'norse_turf_top', 'norse_turf_side'),
        ('turf_roof_corner', 'norse_turf_top', 'norse_turf_side'),
    ):
        for suffix, parent in (('', 'stairs'), ('_inner', 'inner_stairs'), ('_outer', 'outer_stairs')):
            write(A / f'models/block/{name}{suffix}.json', {
                'parent': f'minecraft:block/{parent}',
                'textures': {
                    'bottom': f'tribesofmca:block/{side}',
                    'top': f'tribesofmca:block/{top}',
                    'side': f'tribesofmca:block/{side}',
                },
            })
        write(A / f'blockstates/{name}.json', stair_variants(f'tribesofmca:block/{name}'))

    # Slabs & ridges
    for name, full_model, top, side in (
        ('wooden_shingle_slab', 'wooden_shingle_block', 'norse_wooden_shingle', 'norse_wooden_shingle'),
        ('wooden_shingle_ridge', 'wooden_shingle_block', 'norse_wooden_shingle', 'norse_wooden_shingle'),
        ('turf_roof_slab', 'turf_roof_block', 'norse_turf_top', 'norse_turf_side'),
        ('turf_roof_ridge', 'turf_roof_block', 'norse_turf_top', 'norse_turf_side'),
    ):
        for suffix, parent in (('', 'slab'), ('_top', 'slab_top')):
            write(A / f'models/block/{name}{suffix}.json', {
                'parent': f'minecraft:block/{parent}',
                'textures': {
                    'bottom': f'tribesofmca:block/{side}',
                    'top': f'tribesofmca:block/{top}',
                    'side': f'tribesofmca:block/{side}',
                },
            })
        write(A / f'blockstates/{name}.json', {
            'variants': {
                'type=bottom': {'model': f'tribesofmca:block/{name}'},
                'type=top': {'model': f'tribesofmca:block/{name}_top'},
                'type=double': {'model': f'tribesofmca:block/{full_model}'},
            }
        })

    # Rough stone wall
    for part, parent in (('post', 'template_wall_post'), ('side', 'template_wall_side'), ('side_tall', 'template_wall_side_tall'), ('inventory', 'wall_inventory')):
        write(A / f'models/block/rough_stone_wall_{part}.json', {
            'parent': f'minecraft:block/{parent}',
            'textures': {'wall': 'tribesofmca:block/norse_stone_foundation'},
        })
    mp = [{'when': {'up': 'true'}, 'apply': {'model': 'tribesofmca:block/rough_stone_wall_post'}}]
    for d, y in (('north', 0), ('east', 90), ('south', 180), ('west', 270)):
        mp.append({'when': {d: 'low'}, 'apply': {'model': 'tribesofmca:block/rough_stone_wall_side', 'y': y, 'uvlock': True}})
        mp.append({'when': {d: 'tall'}, 'apply': {'model': 'tribesofmca:block/rough_stone_wall_side_tall', 'y': y, 'uvlock': True}})
    write(A / 'blockstates/rough_stone_wall.json', {'multipart': mp})

    # Shingle eave, curved roof, roof end, turf roof edge
    write(A / 'models/block/wooden_shingle_eave.json', {
        'textures': {'s': 'tribesofmca:block/norse_wooden_shingle', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_wooden_shingle'},
        'elements': [
            cube([0, 4, 0], [16, 10, 16], '#s'),
            cube([0, 0, 8], [16, 4, 16], '#t'),
            cube([2, 1, 2], [5, 4, 14], '#t'),
            cube([11, 1, 2], [14, 4, 14], '#t'),
        ],
    })
    write(A / 'blockstates/wooden_shingle_eave.json', facing_variants('tribesofmca:block/wooden_shingle_eave'))

    write(A / 'models/block/curved_wooden_roof.json', {
        'textures': {'s': 'tribesofmca:block/norse_wooden_shingle', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_wooden_shingle'},
        'elements': [
            cube([0, 0, 10], [16, 8, 16], '#s'),
            cube([0, 5, 5], [16, 12, 12], '#s'),
            cube([0, 10, 0], [16, 16, 7], '#s'),
            cube([0, 0, 12], [16, 3, 16], '#t'),
        ],
    })
    write(A / 'blockstates/curved_wooden_roof.json', facing_variants('tribesofmca:block/curved_wooden_roof'))

    write(A / 'models/block/wooden_roof_end.json', {
        'textures': {'s': 'tribesofmca:block/norse_wooden_shingle', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_wooden_shingle'},
        'elements': [
            cube([0, 0, 0], [16, 10, 16], '#s'),
            cube([2, 10, 0], [14, 16, 16], '#s'),
            cube([0, 0, 0], [16, 3, 3], '#t'),
        ],
    })
    write(A / 'blockstates/wooden_roof_end.json', facing_variants('tribesofmca:block/wooden_roof_end'))

    write(A / 'models/block/turf_roof_edge.json', {
        'textures': {'g': 'tribesofmca:block/norse_turf_top', 's': 'tribesofmca:block/norse_turf_side', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_turf_top'},
        'elements': [
            cube([0, 5, 0], [16, 11, 16], '#g'),
            cube([0, 2, 2], [16, 5, 16], '#s'),
            cube([0, 0, 0], [16, 4, 3], '#t'),
        ],
    })
    write(A / 'blockstates/turf_roof_edge.json', facing_variants('tribesofmca:block/turf_roof_edge'))

    # Timber beams, columns, braces, supports, railings
    for name, side_tex in (('norse_wooden_beam', 'norse_timber'), ('norse_carved_beam', 'norse_knotwork')):
        write(A / f'models/block/{name}.json', {
            'textures': {'s': f'tribesofmca:block/{side_tex}', 'e': 'tribesofmca:block/norse_timber_end', 'particle': f'tribesofmca:block/{side_tex}'},
            'elements': [cube([3, 0, 3], [13, 16, 13], '#s')],
        })
        write(A / f'blockstates/{name}.json', pillar_variants(f'tribesofmca:block/{name}'))

    for name, tex in (('norse_wooden_column', 'norse_timber'), ('norse_carved_pillar', 'norse_knotwork')):
        write(A / f'models/block/{name}.json', {
            'textures': {'c': f'tribesofmca:block/{tex}', 'particle': f'tribesofmca:block/{tex}'},
            'elements': [
                cube([2, 0, 2], [14, 3, 14], '#c'),
                cube([3, 3, 3], [13, 13, 13], '#c'),
                cube([2, 13, 2], [14, 16, 14], '#c'),
            ],
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    write(A / 'models/block/norse_diagonal_brace.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([5, 0, 11], [11, 5, 16], '#t'),
            cube([5, 5, 6], [11, 11, 12], '#t'),
            cube([5, 11, 0], [11, 16, 7], '#t'),
        ],
    })
    write(A / 'blockstates/norse_diagonal_brace.json', facing_variants('tribesofmca:block/norse_diagonal_brace'))

    write(A / 'models/block/norse_roof_support.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'k': 'tribesofmca:block/norse_knotwork', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([0, 11, 0], [16, 16, 16], '#t'),
            cube([6, 0, 10], [10, 11, 15], '#k'),
            cube([6, 5, 4], [10, 11, 10], '#t'),
        ],
    })
    write(A / 'blockstates/norse_roof_support.json', facing_variants('tribesofmca:block/norse_roof_support'))

    write(A / 'models/block/norse_wooden_railing.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'k': 'tribesofmca:block/norse_knotwork', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([1, 0, 6], [4, 13, 10], '#t'),
            cube([12, 0, 6], [15, 13, 10], '#t'),
            cube([0, 11, 5], [16, 14, 11], '#k'),
            cube([0, 4, 7], [16, 7, 9], '#t'),
        ],
    })
    write(A / 'blockstates/norse_wooden_railing.json', facing_variants('tribesofmca:block/norse_wooden_railing'))

    # Carvings & ornamentation
    write(A / 'models/block/norse_dragon_roof_finial.json', {
        'textures': {'k': 'tribesofmca:block/norse_knotwork', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_knotwork'},
        'elements': [
            cube([6, 0, 6], [10, 8, 14], '#t'),
            cube([6, 6, 3], [10, 14, 10], '#k'),
            cube([5, 11, 0], [11, 16, 7], '#k'),
            cube([6, 15, 3], [10, 18, 6], '#t'),
        ],
    })
    write(A / 'blockstates/norse_dragon_roof_finial.json', facing_variants('tribesofmca:block/norse_dragon_roof_finial'))

    write(A / 'models/block/norse_carved_roof_end.json', {
        'textures': {'k': 'tribesofmca:block/norse_knotwork', 's': 'tribesofmca:block/norse_wooden_shingle', 'particle': 'tribesofmca:block/norse_knotwork'},
        'elements': [
            cube([0, 0, 2], [16, 10, 16], '#s'),
            cube([0, 0, 0], [16, 4, 4], '#k'),
            cube([4, 10, 0], [12, 16, 4], '#k'),
        ],
    })
    write(A / 'blockstates/norse_carved_roof_end.json', facing_variants('tribesofmca:block/norse_carved_roof_end'))

    write(A / 'models/block/norse_crossed_beam.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'k': 'tribesofmca:block/norse_knotwork', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([0, 1, 5], [16, 5, 11], '#t'),
            cube([2, 5, 6], [6, 11, 10], '#t'),
            cube([10, 5, 6], [14, 11, 10], '#t'),
            cube([5, 9, 5], [11, 15, 11], '#k'),
            cube([1, 12, 6], [5, 16, 10], '#k'),
            cube([11, 12, 6], [15, 16, 10], '#k'),
        ],
    })
    write(A / 'blockstates/norse_crossed_beam.json', facing_variants('tribesofmca:block/norse_crossed_beam'))

    for name, tex in (('norse_knotwork_panel', 'norse_knotwork'), ('norse_decorative_frieze', 'norse_frieze')):
        write(A / f'models/block/{name}.json', {
            'textures': {'f': f'tribesofmca:block/{tex}', 't': 'tribesofmca:block/norse_timber', 'particle': f'tribesofmca:block/{tex}'},
            'elements': [cube([0, 0, 2], [16, 16, 16], '#t'), cube([1, 1, 0], [15, 15, 2], '#f')],
        })
        write(A / f'blockstates/{name}.json', facing_variants(f'tribesofmca:block/{name}'))

    write(A / 'models/block/norse_carved_door_frame.json', {
        'textures': {'k': 'tribesofmca:block/norse_knotwork', 't': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_knotwork'},
        'elements': [
            cube([0, 0, 0], [4, 16, 16], '#k'),
            cube([12, 0, 0], [16, 16, 16], '#k'),
            cube([0, 12, 0], [16, 16, 16], '#t'),
        ],
    })
    write(A / 'blockstates/norse_carved_door_frame.json', facing_variants('tribesofmca:block/norse_carved_door_frame'))

    write(A / 'models/block/norse_round_shield.json', {
        'textures': {'s': 'tribesofmca:block/norse_shield', 'i': 'tribesofmca:block/norse_iron', 'particle': 'tribesofmca:block/norse_shield'},
        'elements': [
            cube([2, 2, 14], [14, 14, 16], '#s'),
            cube([6, 6, 13], [10, 10, 14], '#i'),
        ],
    })
    write(A / 'blockstates/norse_round_shield.json', facing_variants('tribesofmca:block/norse_round_shield'))

    # Furniture & workshop props
    write(A / 'models/block/norse_long_table.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'k': 'tribesofmca:block/norse_knotwork', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([1, 11, 0], [15, 14, 16], '#t'),
            cube([2, 0, 2], [5, 11, 5], '#k'),
            cube([11, 0, 2], [14, 11, 5], '#k'),
            cube([2, 0, 11], [5, 11, 14], '#k'),
            cube([11, 0, 11], [14, 11, 14], '#k'),
        ],
    })
    write(A / 'blockstates/norse_long_table.json', {'variants': {'': {'model': 'tribesofmca:block/norse_long_table'}}})

    write(A / 'models/block/norse_wooden_bench.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([0, 6, 3], [16, 9, 13], '#t'),
            cube([1, 0, 4], [4, 6, 12], '#t'),
            cube([12, 0, 4], [15, 6, 12], '#t'),
        ],
    })
    write(A / 'blockstates/norse_wooden_bench.json', facing_variants('tribesofmca:block/norse_wooden_bench'))

    write(A / 'models/block/norse_sleeping_platform.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'h': 'tribesofmca:block/norse_hay', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([0, 0, 0], [16, 4, 16], '#t'),
            cube([1, 4, 1], [15, 7, 15], '#h'),
            cube([0, 0, 14], [16, 10, 16], '#t'),
        ],
    })
    write(A / 'blockstates/norse_sleeping_platform.json', facing_variants('tribesofmca:block/norse_sleeping_platform'))

    write(A / 'models/block/norse_food_rack.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'p': 'tribesofmca:block/norse_provisions', 'particle': 'tribesofmca:block/norse_provisions'},
        'elements': [
            cube([1, 0, 6], [3, 16, 10], '#t'),
            cube([13, 0, 6], [15, 16, 10], '#t'),
            cube([1, 13, 6], [15, 16, 10], '#t'),
            cube([3, 4, 7], [13, 13, 9], '#p'),
        ],
    })
    write(A / 'blockstates/norse_food_rack.json', facing_variants('tribesofmca:block/norse_food_rack'))

    write(A / 'models/block/norse_weapon_rack.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'i': 'tribesofmca:block/norse_iron', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([1, 2, 13], [15, 14, 16], '#t'),
            cube([3, 3, 12], [5, 13, 13], '#i'),
            cube([7, 3, 12], [9, 13, 13], '#i'),
            cube([11, 3, 12], [13, 13, 13], '#i'),
        ],
    })
    write(A / 'blockstates/norse_weapon_rack.json', facing_variants('tribesofmca:block/norse_weapon_rack'))

    write(A / 'models/block/norse_storage_barrel.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'i': 'tribesofmca:block/norse_iron', 'e': 'tribesofmca:block/norse_timber_end', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([2, 0, 2], [14, 15, 14], '#t'),
            cube([1.5, 3, 1.5], [14.5, 5, 14.5], '#i'),
            cube([1.5, 11, 1.5], [14.5, 13, 14.5], '#i'),
            cube([3, 14, 3], [13, 15.2, 13], '#e'),
        ],
    })
    write(A / 'blockstates/norse_storage_barrel.json', {'variants': {'': {'model': 'tribesofmca:block/norse_storage_barrel'}}})

    write(A / 'models/block/norse_hay_rack.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'h': 'tribesofmca:block/norse_hay', 'particle': 'tribesofmca:block/norse_hay'},
        'elements': [
            cube([1, 0, 10], [3, 14, 14], '#t'),
            cube([13, 0, 10], [15, 14, 14], '#t'),
            cube([2, 5, 8], [14, 13, 15], '#h'),
            cube([1, 4, 7], [15, 6, 9], '#t'),
        ],
    })
    write(A / 'blockstates/norse_hay_rack.json', facing_variants('tribesofmca:block/norse_hay_rack'))

    write(A / 'models/block/norse_animal_trough.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'h': 'tribesofmca:block/norse_hay', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([0, 0, 2], [16, 4, 14], '#t'),
            cube([0, 4, 2], [16, 9, 4], '#t'),
            cube([0, 4, 12], [16, 9, 14], '#t'),
            cube([0, 4, 4], [2, 9, 12], '#t'),
            cube([14, 4, 4], [16, 9, 12], '#t'),
            cube([2, 4, 4], [14, 7, 12], '#h'),
        ],
    })
    write(A / 'blockstates/norse_animal_trough.json', facing_variants('tribesofmca:block/norse_animal_trough'))

    write(A / 'models/block/norse_forge_hearth.json', {
        'textures': {'s': 'tribesofmca:block/norse_stone_foundation', 'e': 'tribesofmca:block/norse_ember', 'i': 'tribesofmca:block/norse_iron', 'particle': 'tribesofmca:block/norse_stone_foundation'},
        'elements': [
            cube([0, 0, 0], [16, 10, 16], '#s'),
            cube([0, 10, 10], [16, 16, 16], '#s'),
            cube([2, 10, 2], [14, 12, 10], '#e'),
            cube([1, 10, 0], [15, 13, 2], '#i'),
        ],
    })
    write(A / 'blockstates/norse_forge_hearth.json', facing_variants('tribesofmca:block/norse_forge_hearth'))

    write(A / 'models/block/norse_forge_bellows.json', {
        'textures': {'t': 'tribesofmca:block/norse_timber', 'i': 'tribesofmca:block/norse_iron', 'k': 'tribesofmca:block/norse_knotwork', 'particle': 'tribesofmca:block/norse_timber'},
        'elements': [
            cube([2, 0, 4], [14, 4, 14], '#t'),
            cube([3, 4, 6], [13, 10, 14], '#k'),
            cube([2, 10, 4], [14, 13, 15], '#t'),
            cube([6, 3, 0], [10, 7, 6], '#i'),
        ],
    })
    write(A / 'blockstates/norse_forge_bellows.json', facing_variants('tribesofmca:block/norse_forge_bellows'))

    write(A / 'models/block/norse_stone_hearth.json', {
        'textures': {'s': 'tribesofmca:block/norse_stone_foundation', 'e': 'tribesofmca:block/norse_ember', 'particle': 'tribesofmca:block/norse_stone_foundation'},
        'elements': [
            cube([0, 0, 0], [16, 5, 3], '#s'),
            cube([0, 0, 13], [16, 5, 16], '#s'),
            cube([0, 0, 3], [3, 5, 13], '#s'),
            cube([13, 0, 3], [16, 5, 13], '#s'),
            cube([3, 0, 3], [13, 3, 13], '#e'),
        ],
    })
    write(A / 'blockstates/norse_stone_hearth.json', {'variants': {'': {'model': 'tribesofmca:block/norse_stone_hearth'}}})


def generate_items_loot_recipes_lang():
    names = (
        'wooden_shingle_block', 'wooden_shingle_stairs', 'wooden_shingle_slab',
        'wooden_shingle_corner', 'wooden_shingle_ridge', 'wooden_shingle_eave',
        'curved_wooden_roof', 'wooden_roof_end',
        'turf_roof_block', 'turf_roof_stairs', 'turf_roof_slab',
        'turf_roof_corner', 'turf_roof_edge', 'turf_roof_ridge',
        'norse_wooden_beam', 'norse_carved_beam', 'norse_diagonal_brace',
        'norse_wooden_column', 'norse_roof_support', 'norse_vertical_planks',
        'norse_wooden_railing', 'stone_foundation', 'rough_stone_wall',
        'norse_dragon_roof_finial', 'norse_carved_roof_end', 'norse_crossed_beam',
        'norse_carved_pillar', 'norse_knotwork_panel', 'norse_carved_door_frame',
        'norse_round_shield', 'norse_decorative_frieze',
        'norse_long_table', 'norse_wooden_bench', 'norse_sleeping_platform',
        'norse_food_rack', 'norse_weapon_rack', 'norse_storage_barrel',
        'norse_hay_rack', 'norse_animal_trough', 'norse_forge_hearth',
        'norse_forge_bellows', 'norse_stone_hearth',
    )
    for name in names:
        parent = 'tribesofmca:block/rough_stone_wall_inventory' if name == 'rough_stone_wall' else f'tribesofmca:block/{name}'
        write(A / f'models/item/{name}.json', {'parent': parent})
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}'}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    recipes = {
        'wooden_shingle_block': ['minecraft:spruce_planks', 'minecraft:dark_oak_planks'],
        'wooden_shingle_stairs': ['tribesofmca:wooden_shingle_block', 'minecraft:spruce_stairs'],
        'wooden_shingle_slab': ['tribesofmca:wooden_shingle_block'],
        'wooden_shingle_corner': ['tribesofmca:wooden_shingle_stairs', 'minecraft:stick'],
        'wooden_shingle_ridge': ['tribesofmca:wooden_shingle_slab', 'minecraft:stick'],
        'wooden_shingle_eave': ['tribesofmca:wooden_shingle_block', 'minecraft:stick'],
        'curved_wooden_roof': ['tribesofmca:wooden_shingle_block', 'tribesofmca:norse_wooden_beam'],
        'wooden_roof_end': ['tribesofmca:wooden_shingle_block', 'minecraft:spruce_slab'],
        'turf_roof_block': ['minecraft:dirt', 'minecraft:moss_block'],
        'turf_roof_stairs': ['tribesofmca:turf_roof_block', 'minecraft:spruce_stairs'],
        'turf_roof_slab': ['tribesofmca:turf_roof_block'],
        'turf_roof_corner': ['tribesofmca:turf_roof_stairs', 'minecraft:moss_carpet'],
        'turf_roof_edge': ['tribesofmca:turf_roof_block', 'minecraft:stick'],
        'turf_roof_ridge': ['tribesofmca:turf_roof_slab', 'minecraft:moss_carpet'],
        'norse_wooden_beam': ['minecraft:spruce_log', 'minecraft:dark_oak_log'],
        'norse_carved_beam': ['tribesofmca:norse_wooden_beam', 'minecraft:stick'],
        'norse_diagonal_brace': ['tribesofmca:norse_wooden_beam', 'minecraft:spruce_planks'],
        'norse_wooden_column': ['minecraft:spruce_log', 'minecraft:spruce_fence'],
        'norse_roof_support': ['tribesofmca:norse_wooden_beam', 'tribesofmca:norse_diagonal_brace'],
        'norse_vertical_planks': ['minecraft:dark_oak_planks', 'minecraft:spruce_planks'],
        'norse_wooden_railing': ['minecraft:spruce_fence', 'minecraft:stick'],
        'stone_foundation': ['minecraft:cobblestone', 'minecraft:andesite'],
        'rough_stone_wall': ['tribesofmca:stone_foundation'],
        'norse_dragon_roof_finial': ['tribesofmca:norse_carved_beam', 'minecraft:spruce_planks'],
        'norse_carved_roof_end': ['tribesofmca:wooden_roof_end', 'tribesofmca:norse_carved_beam'],
        'norse_crossed_beam': ['tribesofmca:norse_wooden_beam', 'tribesofmca:norse_dragon_roof_finial'],
        'norse_carved_pillar': ['tribesofmca:norse_wooden_column', 'tribesofmca:norse_carved_beam'],
        'norse_knotwork_panel': ['tribesofmca:norse_vertical_planks', 'minecraft:stick'],
        'norse_carved_door_frame': ['tribesofmca:norse_carved_pillar', 'minecraft:dark_oak_planks'],
        'norse_round_shield': ['minecraft:spruce_planks', 'minecraft:iron_ingot'],
        'norse_decorative_frieze': ['tribesofmca:norse_vertical_planks', 'tribesofmca:norse_knotwork_panel'],
        'norse_long_table': ['minecraft:dark_oak_planks', 'minecraft:dark_oak_fence'],
        'norse_wooden_bench': ['minecraft:spruce_slab', 'minecraft:stick'],
        'norse_sleeping_platform': ['minecraft:spruce_planks', 'minecraft:hay_block'],
        'norse_food_rack': ['minecraft:spruce_fence', 'minecraft:cod'],
        'norse_weapon_rack': ['minecraft:spruce_planks', 'minecraft:iron_nugget'],
        'norse_storage_barrel': ['minecraft:barrel', 'minecraft:iron_nugget'],
        'norse_hay_rack': ['minecraft:spruce_fence', 'minecraft:wheat'],
        'norse_animal_trough': ['minecraft:spruce_planks', 'minecraft:wheat'],
        'norse_forge_hearth': ['tribesofmca:stone_foundation', 'minecraft:coal'],
        'norse_forge_bellows': ['minecraft:leather', 'minecraft:spruce_planks'],
        'norse_stone_hearth': ['tribesofmca:stone_foundation', 'minecraft:charcoal'],
    }
    for name, items in recipes.items():
        write(ROOT / f'data/tribesofmca/recipes/{name}.json', {
            'type': 'minecraft:crafting_shapeless',
            'ingredients': [{'item': item} for item in items],
            'result': {'item': f'tribesofmca:{name}'},
        })

    # Tags
    stone_blocks = {'stone_foundation', 'rough_stone_wall', 'norse_forge_hearth', 'norse_stone_hearth'}
    axe_path = ROOT / 'data/minecraft/tags/blocks/mineable/axe.json'
    axe_data = json.loads(axe_path.read_text(encoding='utf8'))
    axe_existing = set(axe_data.get('values', []))
    pick_path = ROOT / 'data/minecraft/tags/blocks/mineable/pickaxe.json'
    pick_data = json.loads(pick_path.read_text(encoding='utf8'))
    pick_existing = set(pick_data.get('values', []))
    for name in names:
        bid = f'tribesofmca:{name}'
        if name in stone_blocks:
            if bid not in pick_existing:
                pick_data['values'].append(bid)
        else:
            if bid not in axe_existing:
                axe_data['values'].append(bid)
    write(axe_path, axe_data)
    write(pick_path, pick_data)

    walls_path = ROOT / 'data/minecraft/tags/blocks/walls.json'
    walls_data = json.loads(walls_path.read_text(encoding='utf8'))
    if 'tribesofmca:rough_stone_wall' not in walls_data.get('values', []):
        walls_data['values'].append('tribesofmca:rough_stone_wall')
    write(walls_path, walls_data)

    labels_pt = {
        'wooden_shingle_block': 'Bloco de telha de madeira nórdica',
        'wooden_shingle_stairs': 'Escada de telha de madeira nórdica',
        'wooden_shingle_slab': 'Laje de telha de madeira nórdica',
        'wooden_shingle_corner': 'Canto de telha de madeira nórdica',
        'wooden_shingle_ridge': 'Cumeeira de telha de madeira',
        'wooden_shingle_eave': 'Beiral de telha de madeira',
        'curved_wooden_roof': 'Telhado curvo de madeira nórdica',
        'wooden_roof_end': 'Extremidade de telhado de madeira',
        'turf_roof_block': 'Bloco de telhado de turfa nórdica',
        'turf_roof_stairs': 'Escada de telhado de turfa',
        'turf_roof_slab': 'Laje de telhado de turfa',
        'turf_roof_corner': 'Canto de telhado de turfa',
        'turf_roof_edge': 'Borda de telhado de turfa',
        'turf_roof_ridge': 'Cumeeira de telhado de turfa',
        'norse_wooden_beam': 'Viga estrutural nórdica',
        'norse_carved_beam': 'Viga entalhada nórdica',
        'norse_diagonal_brace': 'Mão-francesa nórdica',
        'norse_wooden_column': 'Coluna de madeira nórdica',
        'norse_roof_support': 'Suporte de cobertura nórdico',
        'norse_vertical_planks': 'Tábuas verticais nórdicas',
        'norse_wooden_railing': 'Guarda-corpo nórdico',
        'stone_foundation': 'Fundação de pedra nórdica',
        'rough_stone_wall': 'Muro de pedra bruta nórdica',
        'norse_dragon_roof_finial': 'Pináculo de dragão nórdico',
        'norse_carved_roof_end': 'Empena entalhada nórdica',
        'norse_crossed_beam': 'Cumeeira cruzada nórdica',
        'norse_carved_pillar': 'Pilar entalhado nórdico',
        'norse_knotwork_panel': 'Painel de entrelaçamento nórdico',
        'norse_carved_door_frame': 'Portal entalhado nórdico',
        'norse_round_shield': 'Escudo redondo nórdico',
        'norse_decorative_frieze': 'Friso decorativo nórdico',
        'norse_long_table': 'Mesa longa de banquete nórdica',
        'norse_wooden_bench': 'Banco de madeira nórdico',
        'norse_sleeping_platform': 'Plataforma de dormir nórdica',
        'norse_food_rack': 'Suporte de provisões nórdico',
        'norse_weapon_rack': 'Suporte de armas nórdico',
        'norse_storage_barrel': 'Barril de armazenamento nórdico',
        'norse_hay_rack': 'Manjedoura suspensa de feno',
        'norse_animal_trough': 'Cocho de madeira nórdico',
        'norse_forge_hearth': 'Forja de pedra nórdica',
        'norse_forge_bellows': 'Fole de ferraria nórdico',
        'norse_stone_hearth': 'Lareira central de pedra nórdica',
    }
    labels_en = {
        'wooden_shingle_block': 'Norse wooden shingle block',
        'wooden_shingle_stairs': 'Norse wooden shingle stairs',
        'wooden_shingle_slab': 'Norse wooden shingle slab',
        'wooden_shingle_corner': 'Norse wooden shingle corner',
        'wooden_shingle_ridge': 'Norse wooden shingle ridge',
        'wooden_shingle_eave': 'Norse wooden shingle eave',
        'curved_wooden_roof': 'Norse curved wooden roof',
        'wooden_roof_end': 'Norse wooden roof end',
        'turf_roof_block': 'Norse turf roof block',
        'turf_roof_stairs': 'Norse turf roof stairs',
        'turf_roof_slab': 'Norse turf roof slab',
        'turf_roof_corner': 'Norse turf roof corner',
        'turf_roof_edge': 'Norse turf roof edge',
        'turf_roof_ridge': 'Norse turf roof ridge',
        'norse_wooden_beam': 'Norse wooden beam',
        'norse_carved_beam': 'Norse carved beam',
        'norse_diagonal_brace': 'Norse diagonal brace',
        'norse_wooden_column': 'Norse wooden column',
        'norse_roof_support': 'Norse roof support',
        'norse_vertical_planks': 'Norse vertical planks',
        'norse_wooden_railing': 'Norse wooden railing',
        'stone_foundation': 'Norse stone foundation',
        'rough_stone_wall': 'Norse rough stone wall',
        'norse_dragon_roof_finial': 'Norse dragon roof finial',
        'norse_carved_roof_end': 'Norse carved roof end',
        'norse_crossed_beam': 'Norse crossed gable beam',
        'norse_carved_pillar': 'Norse carved pillar',
        'norse_knotwork_panel': 'Norse knotwork panel',
        'norse_carved_door_frame': 'Norse carved door frame',
        'norse_round_shield': 'Norse round shield',
        'norse_decorative_frieze': 'Norse decorative frieze',
        'norse_long_table': 'Norse long feast table',
        'norse_wooden_bench': 'Norse wooden bench',
        'norse_sleeping_platform': 'Norse sleeping platform',
        'norse_food_rack': 'Norse provisions rack',
        'norse_weapon_rack': 'Norse weapon rack',
        'norse_storage_barrel': 'Norse storage barrel',
        'norse_hay_rack': 'Norse hay rack',
        'norse_animal_trough': 'Norse animal trough',
        'norse_forge_hearth': 'Norse stone forge hearth',
        'norse_forge_bellows': 'Norse forge bellows',
        'norse_stone_hearth': 'Norse central stone hearth',
    }
    for lang, labels in (('pt_br', labels_pt), ('en_us', labels_en)):
        lang_path = A / f'lang/{lang}.json'
        data = json.loads(lang_path.read_text(encoding='utf8'))
        for name, label in labels.items():
            data[f'block.tribesofmca.{name}'] = label
        write(lang_path, data)


if __name__ == '__main__':
    generate_textures()
    generate_models_and_states()
    generate_items_loot_recipes_lang()
    print('42 Nordic static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
