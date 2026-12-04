"""Deterministic 16px Caribbean colonial, clay-tile, harbor & fort textures and static baked block resources for Pirates (rev21_)."""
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
                    if shape in ('inner_right', 'outer_right'):
                        sy = (y + 90) % 360
                if sy:
                    entry['y'] = sy
                if 'x' in entry or 'y' in entry:
                    entry['uvlock'] = True
                variants[f'facing={facing},half={half},shape={shape}'] = entry
    return {'variants': variants}


def generate_textures():
    rng = random.Random(2100)

    # 1. Terracotta barrel clay roof tiles (warm red-orange curved courses)
    tile = Image.new('RGB', (16, 16))
    t_cols = [(168, 72, 46), (184, 84, 54), (150, 62, 40), (196, 98, 64)]
    for y in range(16):
        for x in range(16):
            ridge = x % 4 == 0
            course = y % 5 == 4
            if course:
                c = (102, 42, 26)
            elif ridge:
                c = (132, 54, 34)
            else:
                c = t_cols[(x // 4 + y // 5 + rng.randint(0, 1)) % len(t_cols)]
            tile.putpixel((x, y), c)
    tile.save(TEX / 'pirate_clay_tile.png')

    # 2. Weathered clay roof tiles
    wtile = Image.new('RGB', (16, 16))
    wt_cols = [(146, 70, 50), (160, 82, 58), (126, 60, 44), (112, 74, 52)]
    for y in range(16):
        for x in range(16):
            if y % 5 == 4 or x % 4 == 0:
                c = (94, 46, 34)
            else:
                c = wt_cols[(x // 4 + y // 5 + rng.randint(0, 1)) % len(wt_cols)]
            wtile.putpixel((x, y), c)
    wtile.save(TEX / 'pirate_clay_tile_weathered.png')

    # 3. White colonial lime plaster
    plaster = Image.new('RGB', (16, 16))
    p_cols = [(236, 229, 214), (228, 220, 204), (242, 236, 222), (220, 211, 195)]
    for y in range(16):
        for x in range(16):
            plaster.putpixel((x, y), p_cols[rng.randrange(len(p_cols))])
    plaster.save(TEX / 'pirate_white_plaster.png')

    # 4. Weathered warm beige-cream plaster
    wplaster = Image.new('RGB', (16, 16))
    wp_cols = [(214, 198, 170), (204, 188, 158), (222, 206, 178), (190, 174, 146)]
    for y in range(16):
        for x in range(16):
            wplaster.putpixel((x, y), wp_cols[rng.randrange(len(wp_cols))])
    wplaster.save(TEX / 'pirate_weathered_plaster.png')

    # 5. Colonial fired brick
    brick = Image.new('RGB', (16, 16))
    b_cols = [(154, 72, 54), (168, 82, 62), (138, 64, 48), (178, 92, 68)]
    for y in range(16):
        row = y // 4
        for x in range(16):
            mortar = (y % 4 == 0) or ((x + (row % 2) * 4) % 8 == 0)
            brick.putpixel((x, y), (206, 196, 178) if mortar else b_cols[(row + rng.randint(0, 2)) % len(b_cols)])
    brick.save(TEX / 'pirate_colonial_brick.png')

    # 6. Colonial coral/limestone ashlar & coastal fort stone
    fstone = Image.new('RGB', (16, 16))
    fs_cols = [(164, 158, 142), (150, 144, 128), (176, 170, 154), (138, 132, 118)]
    for y in range(16):
        row = y // 5
        for x in range(16):
            mortar = (y % 5 == 0) or ((x + (row % 2) * 4) % 8 == 0)
            fstone.putpixel((x, y), (108, 102, 90) if mortar else fs_cols[(x // 4 + row + rng.randint(0, 1)) % len(fs_cols)])
    fstone.save(TEX / 'pirate_fort_stone.png')

    # 7. Weathered tropical hardwood & dock planks
    wood = Image.new('RGB', (16, 16))
    w_cols = [(126, 88, 54), (114, 78, 46), (138, 98, 62), (102, 70, 42)]
    for y in range(16):
        seam = y % 4 == 0
        for x in range(16):
            wood.putpixel((x, y), (68, 46, 28) if seam else w_cols[(y // 4 + (1 if rng.random() < 0.25 else 0)) % len(w_cols)])
    wood.save(TEX / 'pirate_weathered_wood.png')

    # 8. Dock planks with iron bolts
    dock = wood.copy()
    for x in (2, 13):
        for y in (2, 6, 10, 14):
            dock.putpixel((x, y), (54, 56, 60))
    dock.save(TEX / 'pirate_dock_planks.png')

    # 9. Rope coil / hemp cordage
    rope = Image.new('RGB', (16, 16))
    r_cols = [(186, 158, 106), (170, 142, 92), (198, 172, 120)]
    for y in range(16):
        for x in range(16):
            rope.putpixel((x, y), r_cols[(x + y) % len(r_cols)])
    rope.save(TEX / 'pirate_rope.png')

    # 10. Striped colonial awning fabric (cream & crimson)
    awning = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            c = (172, 48, 42) if (x // 4) % 2 == 0 else (232, 222, 198)
            awning.putpixel((x, y), c)
    awning.save(TEX / 'pirate_awning.png')

    # 11. Wooden crate & iron cannon/anchor
    crate = Image.new('RGB', (16, 16))
    d = ImageDraw.Draw(crate)
    crate.paste((136, 96, 58), [0, 0, 16, 16])
    d.rectangle([0, 0, 15, 15], outline=(78, 52, 30), width=2)
    d.line([(2, 2), (13, 13)], fill=(92, 62, 36), width=2)
    crate.save(TEX / 'pirate_crate.png')

    iron = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            iron.putpixel((x, y), (52, 54, 58) if (x + y + rng.randint(0, 1)) % 2 == 0 else (40, 42, 46))
    iron.save(TEX / 'pirate_iron.png')

    # 12. Bottle shelf & navigation chart
    bottles = Image.new('RGB', (16, 16))
    bottles.paste((86, 58, 36), [0, 0, 16, 16])
    bd = ImageDraw.Draw(bottles)
    bd.rectangle([2, 3, 4, 7], fill=(56, 132, 74))
    bd.rectangle([7, 2, 9, 7], fill=(168, 112, 42))
    bd.rectangle([11, 3, 13, 7], fill=(48, 96, 148))
    bd.rectangle([3, 10, 5, 14], fill=(154, 62, 48))
    bd.rectangle([9, 10, 12, 14], fill=(64, 138, 82))
    bottles.save(TEX / 'pirate_bottles.png')

    chart = Image.new('RGB', (16, 16))
    chart.paste((224, 208, 174), [0, 0, 16, 16])
    cd = ImageDraw.Draw(chart)
    cd.rectangle([1, 1, 14, 14], outline=(112, 82, 52))
    cd.line([(3, 4), (7, 7), (12, 5)], fill=(168, 52, 42))
    cd.ellipse([9, 8, 12, 11], outline=(58, 98, 138))
    chart.save(TEX / 'pirate_chart.png')


def generate_models_and_states():
    # Simple full-cube blocks
    for name, tex in (
        ('clay_roof_tile', 'pirate_clay_tile'),
        ('weathered_clay_roof_tile', 'pirate_clay_tile_weathered'),
        ('white_plaster_wall', 'pirate_white_plaster'),
        ('weathered_plaster_wall', 'pirate_weathered_plaster'),
        ('colonial_brick_wall', 'pirate_colonial_brick'),
        ('colonial_stone_base', 'pirate_fort_stone'),
        ('dock_planks', 'pirate_dock_planks'),
        ('wooden_crate', 'pirate_crate'),
        ('coastal_fort_stone', 'pirate_fort_stone'),
    ):
        write(A / f'models/block/{name}.json', {
            'parent': 'minecraft:block/cube_all',
            'textures': {'all': f'tribesofmca:block/{tex}'},
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    # Clay roof stairs & corners
    for name in ('clay_roof_tile_stairs', 'clay_roof_corner'):
        for suffix, parent in (('', 'stairs'), ('_inner', 'inner_stairs'), ('_outer', 'outer_stairs')):
            write(A / f'models/block/{name}{suffix}.json', {
                'parent': f'minecraft:block/{parent}',
                'textures': {
                    'bottom': 'tribesofmca:block/pirate_weathered_wood',
                    'top': 'tribesofmca:block/pirate_clay_tile',
                    'side': 'tribesofmca:block/pirate_clay_tile',
                },
            })
        write(A / f'blockstates/{name}.json', stair_variants(f'tribesofmca:block/{name}'))

    # Clay roof slab & ridge
    for name in ('clay_roof_tile_slab', 'clay_roof_ridge'):
        for suffix, parent in (('', 'slab'), ('_top', 'slab_top')):
            write(A / f'models/block/{name}{suffix}.json', {
                'parent': f'minecraft:block/{parent}',
                'textures': {
                    'bottom': 'tribesofmca:block/pirate_weathered_wood',
                    'top': 'tribesofmca:block/pirate_clay_tile',
                    'side': 'tribesofmca:block/pirate_clay_tile',
                },
            })
        write(A / f'blockstates/{name}.json', {
            'variants': {
                'type=bottom': {'model': f'tribesofmca:block/{name}'},
                'type=top': {'model': f'tribesofmca:block/{name}_top'},
                'type=double': {'model': 'tribesofmca:block/clay_roof_tile'},
            }
        })

    write(A / 'models/block/clay_roof_eave.json', {
        'textures': {'t': 'tribesofmca:block/pirate_clay_tile', 'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_clay_tile'},
        'elements': [
            cube([0, 4, 0], [16, 10, 16], '#t'),
            cube([2, 0, 2], [5, 4, 15], '#w'),
            cube([11, 0, 2], [14, 4, 15], '#w'),
        ],
    })
    write(A / 'blockstates/clay_roof_eave.json', facing_variants('tribesofmca:block/clay_roof_eave'))

    # Colonial columns, arches, arcades, balconies, shutters, frames, cornice, lantern
    write(A / 'models/block/colonial_wooden_column.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 's': 'tribesofmca:block/pirate_fort_stone', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([2, 0, 2], [14, 3, 14], '#s'), cube([4, 3, 4], [12, 13, 12], '#w'), cube([2, 13, 2], [14, 16, 14], '#w')],
    })
    write(A / 'blockstates/colonial_wooden_column.json', {'variants': {'': {'model': 'tribesofmca:block/colonial_wooden_column'}}})

    for name in ('colonial_arch', 'colonial_arcade'):
        write(A / f'models/block/{name}.json', {
            'textures': {'p': 'tribesofmca:block/pirate_white_plaster', 'b': 'tribesofmca:block/pirate_colonial_brick', 'particle': 'tribesofmca:block/pirate_white_plaster'},
            'elements': [
                cube([0, 10, 0], [16, 16, 16], '#p'),
                cube([0, 0, 0], [4, 10, 16], '#b'),
                cube([12, 0, 0], [16, 10, 16], '#b'),
            ],
        })
        write(A / f'blockstates/{name}.json', facing_variants(f'tribesofmca:block/{name}'))

    write(A / 'models/block/colonial_balcony.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [
            cube([0, 0, 0], [16, 3, 16], '#w'),
            cube([0, 3, 0], [16, 13, 2], '#w'),
            cube([2, 3, 0], [4, 11, 2], '#w'),
            cube([12, 3, 0], [14, 11, 2], '#w'),
        ],
    })
    write(A / 'blockstates/colonial_balcony.json', facing_variants('tribesofmca:block/colonial_balcony'))

    write(A / 'models/block/colonial_railing.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [
            cube([1, 0, 6], [4, 13, 10], '#w'),
            cube([12, 0, 6], [15, 13, 10], '#w'),
            cube([0, 11, 5], [16, 14, 11], '#w'),
            cube([0, 4, 7], [16, 6, 9], '#w'),
        ],
    })
    write(A / 'blockstates/colonial_railing.json', facing_variants('tribesofmca:block/colonial_railing'))

    write(A / 'models/block/wooden_shutters.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'p': 'tribesofmca:block/pirate_white_plaster', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [
            cube([0, 0, 12], [5, 16, 15], '#w'),
            cube([11, 0, 12], [16, 16, 15], '#w'),
            cube([5, 0, 14], [11, 3, 16], '#p'),
            cube([5, 13, 14], [11, 16, 16], '#p'),
        ],
    })
    write(A / 'blockstates/wooden_shutters.json', facing_variants('tribesofmca:block/wooden_shutters'))

    write(A / 'models/block/colonial_window_frame.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [
            cube([0, 0, 12], [3, 16, 16], '#w'),
            cube([13, 0, 12], [16, 16, 16], '#w'),
            cube([3, 0, 12], [13, 3, 16], '#w'),
            cube([3, 13, 12], [13, 16, 16], '#w'),
        ],
    })
    write(A / 'blockstates/colonial_window_frame.json', facing_variants('tribesofmca:block/colonial_window_frame'))

    write(A / 'models/block/colonial_door_frame.json', {
        'textures': {'b': 'tribesofmca:block/pirate_colonial_brick', 'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_colonial_brick'},
        'elements': [cube([0, 0, 0], [3, 16, 16], '#b'), cube([13, 0, 0], [16, 16, 16], '#b'), cube([0, 12, 0], [16, 16, 16], '#w')],
    })
    write(A / 'blockstates/colonial_door_frame.json', facing_variants('tribesofmca:block/colonial_door_frame'))

    write(A / 'models/block/colonial_cornice.json', {
        'textures': {'p': 'tribesofmca:block/pirate_white_plaster', 'b': 'tribesofmca:block/pirate_colonial_brick', 'particle': 'tribesofmca:block/pirate_white_plaster'},
        'elements': [cube([0, 0, 3], [16, 10, 16], '#p'), cube([0, 10, 0], [16, 16, 16], '#b')],
    })
    write(A / 'blockstates/colonial_cornice.json', facing_variants('tribesofmca:block/colonial_cornice'))

    write(A / 'models/block/colonial_wall_lantern.json', {
        'textures': {'i': 'tribesofmca:block/pirate_iron', 'c': 'tribesofmca:block/pirate_chart', 'particle': 'tribesofmca:block/pirate_iron'},
        'elements': [cube([6, 10, 8], [10, 13, 16], '#i'), cube([5, 3, 5], [11, 10, 11], '#c'), cube([4, 1, 4], [12, 3, 12], '#i')],
    })
    write(A / 'blockstates/colonial_wall_lantern.json', facing_variants('tribesofmca:block/colonial_wall_lantern'))

    # Harbor & naval infrastructure
    write(A / 'models/block/dock_support_pillar.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'r': 'tribesofmca:block/pirate_rope', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([2, 0, 2], [14, 16, 14], '#w'), cube([1.5, 10, 1.5], [14.5, 13, 14.5], '#r')],
    })
    write(A / 'blockstates/dock_support_pillar.json', {'variants': {'': {'model': 'tribesofmca:block/dock_support_pillar'}}})

    write(A / 'models/block/dock_cross_brace.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([5, 0, 11], [11, 5, 16], '#w'), cube([5, 5, 6], [11, 11, 12], '#w'), cube([5, 11, 0], [11, 16, 7], '#w')],
    })
    write(A / 'blockstates/dock_cross_brace.json', facing_variants('tribesofmca:block/dock_cross_brace'))

    write(A / 'models/block/dock_mooring_post.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'r': 'tribesofmca:block/pirate_rope', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([4, 0, 4], [12, 16, 12], '#w'), cube([3.5, 8, 3.5], [12.5, 12, 12.5], '#r')],
    })
    write(A / 'blockstates/dock_mooring_post.json', {'variants': {'': {'model': 'tribesofmca:block/dock_mooring_post'}}})

    write(A / 'models/block/rope_coil.json', {
        'textures': {'r': 'tribesofmca:block/pirate_rope', 'particle': 'tribesofmca:block/pirate_rope'},
        'elements': [cube([2, 0, 2], [14, 4, 14], '#r'), cube([4, 4, 4], [12, 7, 12], '#r')],
    })
    write(A / 'blockstates/rope_coil.json', {'variants': {'': {'model': 'tribesofmca:block/rope_coil'}}})

    write(A / 'models/block/cargo_net.json', {
        'textures': {'r': 'tribesofmca:block/pirate_rope', 'c': 'tribesofmca:block/pirate_crate', 'particle': 'tribesofmca:block/pirate_rope'},
        'elements': [cube([2, 0, 2], [14, 10, 14], '#c'), cube([1.5, 2, 1.5], [14.5, 12, 14.5], '#r')],
    })
    write(A / 'blockstates/cargo_net.json', facing_variants('tribesofmca:block/cargo_net'))

    write(A / 'models/block/cargo_barrel.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'i': 'tribesofmca:block/pirate_iron', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([2, 0, 2], [14, 15, 14], '#w'), cube([1.5, 3, 1.5], [14.5, 5, 14.5], '#i'), cube([1.5, 11, 1.5], [14.5, 13, 14.5], '#i')],
    })
    write(A / 'blockstates/cargo_barrel.json', {'variants': {'': {'model': 'tribesofmca:block/cargo_barrel'}}})

    write(A / 'models/block/harbor_crane.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'r': 'tribesofmca:block/pirate_rope', 'i': 'tribesofmca:block/pirate_iron', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [
            cube([5, 0, 5], [11, 16, 11], '#w'),
            cube([6, 10, 0], [10, 15, 12], '#w'),
            cube([7, 2, 1], [9, 10, 3], '#r'),
            cube([6, 0, 0], [10, 3, 4], '#i'),
        ],
    })
    write(A / 'blockstates/harbor_crane.json', facing_variants('tribesofmca:block/harbor_crane'))

    write(A / 'models/block/anchor_decoration.json', {
        'textures': {'i': 'tribesofmca:block/pirate_iron', 'r': 'tribesofmca:block/pirate_rope', 'particle': 'tribesofmca:block/pirate_iron'},
        'elements': [cube([7, 2, 12], [9, 14, 15], '#i'), cube([3, 2, 12], [13, 5, 15], '#i'), cube([5, 12, 12], [11, 14, 15], '#r')],
    })
    write(A / 'blockstates/anchor_decoration.json', facing_variants('tribesofmca:block/anchor_decoration'))

    # Tavern, sail loft & navigation furniture
    write(A / 'models/block/tavern_table.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([1, 11, 1], [15, 14, 15], '#w'), cube([6, 0, 6], [10, 11, 10], '#w'), cube([3, 0, 3], [13, 2, 13], '#w')],
    })
    write(A / 'blockstates/tavern_table.json', {'variants': {'': {'model': 'tribesofmca:block/tavern_table'}}})

    write(A / 'models/block/tavern_bench.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([0, 6, 3], [16, 9, 13], '#w'), cube([1, 0, 4], [4, 6, 12], '#w'), cube([12, 0, 4], [15, 6, 12], '#w')],
    })
    write(A / 'blockstates/tavern_bench.json', facing_variants('tribesofmca:block/tavern_bench'))

    write(A / 'models/block/tavern_counter.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'b': 'tribesofmca:block/pirate_colonial_brick', 'particle': 'tribesofmca:block/pirate_weathered_wood'},
        'elements': [cube([0, 0, 2], [16, 13, 14], '#b'), cube([0, 13, 0], [16, 16, 16], '#w')],
    })
    write(A / 'blockstates/tavern_counter.json', facing_variants('tribesofmca:block/tavern_counter'))

    write(A / 'models/block/bottle_shelf.json', {
        'textures': {'b': 'tribesofmca:block/pirate_bottles', 'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_bottles'},
        'elements': [cube([1, 1, 10], [15, 15, 16], '#b'), cube([0, 0, 9], [16, 2, 16], '#w')],
    })
    write(A / 'blockstates/bottle_shelf.json', facing_variants('tribesofmca:block/bottle_shelf'))

    write(A / 'models/block/fabric_awning.json', {
        'textures': {'a': 'tribesofmca:block/pirate_awning', 'w': 'tribesofmca:block/pirate_weathered_wood', 'particle': 'tribesofmca:block/pirate_awning'},
        'elements': [cube([0, 10, 0], [16, 13, 16], '#a'), cube([1, 0, 12], [4, 10, 15], '#w'), cube([12, 0, 12], [15, 10, 15], '#w')],
    })
    write(A / 'blockstates/fabric_awning.json', facing_variants('tribesofmca:block/fabric_awning'))

    write(A / 'models/block/navigation_table.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'c': 'tribesofmca:block/pirate_chart', 'particle': 'tribesofmca:block/pirate_chart'},
        'elements': [cube([1, 11, 1], [15, 14, 15], '#w'), cube([2, 14, 2], [14, 14.4, 14], '#c'), cube([2, 0, 2], [5, 11, 5], '#w'), cube([11, 0, 2], [14, 11, 5], '#w'), cube([2, 0, 11], [5, 11, 14], '#w'), cube([11, 0, 11], [14, 11, 14], '#w')],
    })
    write(A / 'blockstates/navigation_table.json', facing_variants('tribesofmca:block/navigation_table'))

    # Coastal fort blocks
    write(A / 'models/block/fort_bastion_corner.json', {
        'textures': {'s': 'tribesofmca:block/pirate_fort_stone', 'b': 'tribesofmca:block/pirate_colonial_brick', 'particle': 'tribesofmca:block/pirate_fort_stone'},
        'elements': [cube([0, 0, 0], [16, 12, 16], '#s'), cube([0, 12, 0], [16, 16, 16], '#b')],
    })
    write(A / 'blockstates/fort_bastion_corner.json', facing_variants('tribesofmca:block/fort_bastion_corner'))

    write(A / 'models/block/fort_parapet.json', {
        'textures': {'s': 'tribesofmca:block/pirate_fort_stone', 'particle': 'tribesofmca:block/pirate_fort_stone'},
        'elements': [cube([0, 0, 6], [16, 10, 14], '#s'), cube([1, 10, 6], [6, 16, 14], '#s'), cube([10, 10, 6], [15, 16, 14], '#s')],
    })
    write(A / 'blockstates/fort_parapet.json', facing_variants('tribesofmca:block/fort_parapet'))

    write(A / 'models/block/fort_embrasure.json', {
        'textures': {'s': 'tribesofmca:block/pirate_fort_stone', 'particle': 'tribesofmca:block/pirate_fort_stone'},
        'elements': [cube([0, 0, 4], [16, 6, 14], '#s'), cube([0, 6, 4], [4, 16, 14], '#s'), cube([12, 6, 4], [16, 16, 14], '#s')],
    })
    write(A / 'blockstates/fort_embrasure.json', facing_variants('tribesofmca:block/fort_embrasure'))

    write(A / 'models/block/fort_cannon_mount.json', {
        'textures': {'w': 'tribesofmca:block/pirate_weathered_wood', 'i': 'tribesofmca:block/pirate_iron', 'particle': 'tribesofmca:block/pirate_iron'},
        'elements': [cube([3, 0, 4], [13, 5, 14], '#w'), cube([5, 5, 0], [11, 10, 14], '#i')],
    })
    write(A / 'blockstates/fort_cannon_mount.json', facing_variants('tribesofmca:block/fort_cannon_mount'))


def generate_items_loot_recipes_lang():
    names = (
        'clay_roof_tile', 'clay_roof_tile_stairs', 'clay_roof_tile_slab', 'clay_roof_ridge',
        'clay_roof_corner', 'clay_roof_eave', 'weathered_clay_roof_tile',
        'white_plaster_wall', 'weathered_plaster_wall', 'colonial_brick_wall', 'colonial_stone_base',
        'colonial_wooden_column', 'colonial_arch', 'colonial_arcade', 'colonial_balcony',
        'colonial_railing', 'wooden_shutters', 'colonial_window_frame', 'colonial_door_frame',
        'colonial_cornice', 'colonial_wall_lantern',
        'dock_planks', 'dock_support_pillar', 'dock_cross_brace', 'dock_mooring_post',
        'rope_coil', 'cargo_net', 'wooden_crate', 'cargo_barrel', 'harbor_crane', 'anchor_decoration',
        'tavern_table', 'tavern_bench', 'tavern_counter', 'bottle_shelf', 'fabric_awning', 'navigation_table',
        'coastal_fort_stone', 'fort_bastion_corner', 'fort_parapet', 'fort_embrasure', 'fort_cannon_mount',
    )
    for name in names:
        write(A / f'models/item/{name}.json', {'parent': f'tribesofmca:block/{name}'})
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}'}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    recipes = {
        'clay_roof_tile': ['minecraft:terracotta', 'minecraft:brick'],
        'clay_roof_tile_stairs': ['tribesofmca:clay_roof_tile', 'minecraft:brick'],
        'clay_roof_tile_slab': ['tribesofmca:clay_roof_tile'],
        'clay_roof_ridge': ['tribesofmca:clay_roof_tile_slab', 'minecraft:terracotta'],
        'clay_roof_corner': ['tribesofmca:clay_roof_tile_stairs', 'minecraft:brick'],
        'clay_roof_eave': ['tribesofmca:clay_roof_tile', 'minecraft:oak_planks'],
        'weathered_clay_roof_tile': ['tribesofmca:clay_roof_tile', 'minecraft:dirt'],
        'white_plaster_wall': ['minecraft:white_terracotta', 'minecraft:sand'],
        'weathered_plaster_wall': ['tribesofmca:white_plaster_wall', 'minecraft:sandstone'],
        'colonial_brick_wall': ['minecraft:bricks', 'tribesofmca:white_plaster_wall'],
        'colonial_stone_base': ['minecraft:sandstone', 'minecraft:cobblestone'],
        'colonial_wooden_column': ['minecraft:oak_log', 'minecraft:dark_oak_planks'],
        'colonial_arch': ['tribesofmca:white_plaster_wall', 'minecraft:bricks'],
        'colonial_arcade': ['tribesofmca:colonial_arch', 'tribesofmca:colonial_wooden_column'],
        'colonial_balcony': ['minecraft:dark_oak_planks', 'minecraft:oak_fence'],
        'colonial_railing': ['minecraft:oak_fence', 'minecraft:stick'],
        'wooden_shutters': ['minecraft:dark_oak_trapdoor', 'minecraft:oak_planks'],
        'colonial_window_frame': ['minecraft:oak_planks', 'minecraft:glass_pane'],
        'colonial_door_frame': ['minecraft:bricks', 'minecraft:oak_planks'],
        'colonial_cornice': ['tribesofmca:white_plaster_wall', 'minecraft:brick'],
        'colonial_wall_lantern': ['minecraft:lantern', 'minecraft:iron_nugget'],
        'dock_planks': ['minecraft:oak_planks', 'minecraft:spruce_planks'],
        'dock_support_pillar': ['minecraft:dark_oak_log', 'minecraft:string'],
        'dock_cross_brace': ['minecraft:spruce_planks', 'minecraft:stick'],
        'dock_mooring_post': ['minecraft:oak_log', 'minecraft:string'],
        'rope_coil': ['minecraft:string', 'minecraft:wheat'],
        'cargo_net': ['minecraft:string', 'tribesofmca:wooden_crate'],
        'wooden_crate': ['minecraft:oak_planks', 'minecraft:stick'],
        'cargo_barrel': ['minecraft:barrel', 'minecraft:iron_nugget'],
        'harbor_crane': ['minecraft:oak_log', 'tribesofmca:rope_coil'],
        'anchor_decoration': ['minecraft:iron_ingot', 'tribesofmca:rope_coil'],
        'tavern_table': ['minecraft:dark_oak_planks', 'minecraft:stick'],
        'tavern_bench': ['minecraft:oak_slab', 'minecraft:stick'],
        'tavern_counter': ['minecraft:bricks', 'minecraft:dark_oak_planks'],
        'bottle_shelf': ['minecraft:oak_planks', 'minecraft:glass_bottle'],
        'fabric_awning': ['minecraft:red_wool', 'minecraft:white_wool'],
        'navigation_table': ['minecraft:cartography_table', 'minecraft:compass'],
        'coastal_fort_stone': ['minecraft:stone_bricks', 'minecraft:sandstone'],
        'fort_bastion_corner': ['tribesofmca:coastal_fort_stone', 'minecraft:bricks'],
        'fort_parapet': ['tribesofmca:coastal_fort_stone', 'minecraft:stone_brick_wall'],
        'fort_embrasure': ['tribesofmca:coastal_fort_stone', 'minecraft:cobblestone_wall'],
        'fort_cannon_mount': ['minecraft:iron_block', 'minecraft:dark_oak_planks'],
    }
    for name, items in recipes.items():
        write(ROOT / f'data/tribesofmca/recipes/{name}.json', {
            'type': 'minecraft:crafting_shapeless',
            'ingredients': [{'item': item} for item in items],
            'result': {'item': f'tribesofmca:{name}'},
        })

    pick_blocks = {
        'clay_roof_tile', 'clay_roof_tile_stairs', 'clay_roof_tile_slab', 'clay_roof_ridge',
        'clay_roof_corner', 'clay_roof_eave', 'weathered_clay_roof_tile',
        'white_plaster_wall', 'weathered_plaster_wall', 'colonial_brick_wall', 'colonial_stone_base',
        'colonial_arch', 'colonial_arcade', 'colonial_door_frame', 'colonial_cornice',
        'coastal_fort_stone', 'fort_bastion_corner', 'fort_parapet', 'fort_embrasure', 'anchor_decoration',
    }
    axe_path = ROOT / 'data/minecraft/tags/blocks/mineable/axe.json'
    axe_data = json.loads(axe_path.read_text(encoding='utf8'))
    axe_existing = set(axe_data.get('values', []))
    pick_path = ROOT / 'data/minecraft/tags/blocks/mineable/pickaxe.json'
    pick_data = json.loads(pick_path.read_text(encoding='utf8'))
    pick_existing = set(pick_data.get('values', []))
    for name in names:
        bid = f'tribesofmca:{name}'
        if name in pick_blocks:
            if bid not in pick_existing:
                pick_data['values'].append(bid)
        else:
            if bid not in axe_existing:
                axe_data['values'].append(bid)
    write(axe_path, axe_data)
    write(pick_path, pick_data)

    labels_pt = {
        'clay_roof_tile': 'Telha cerâmica colonial',
        'clay_roof_tile_stairs': 'Escada de telha cerâmica',
        'clay_roof_tile_slab': 'Laje de telha cerâmica',
        'clay_roof_ridge': 'Cumeeira de telha cerâmica',
        'clay_roof_corner': 'Canto de telha cerâmica',
        'clay_roof_eave': 'Beiral de telha cerâmica',
        'weathered_clay_roof_tile': 'Telha cerâmica envelhecida',
        'white_plaster_wall': 'Parede de reboco branco',
        'weathered_plaster_wall': 'Parede de reboco envelhecido',
        'colonial_brick_wall': 'Alvenaria colonial de tijolos',
        'colonial_stone_base': 'Base colonial de pedra coralina',
        'colonial_wooden_column': 'Coluna colonial de madeira',
        'colonial_arch': 'Arco colonial de reboco',
        'colonial_arcade': 'Arcada colonial',
        'colonial_balcony': 'Varanda colonial de madeira',
        'colonial_railing': 'Guarda-corpo colonial',
        'wooden_shutters': 'Venezianas de madeira',
        'colonial_window_frame': 'Moldura de janela colonial',
        'colonial_door_frame': 'Portal colonial de tijolos',
        'colonial_cornice': 'Cornija colonial',
        'colonial_wall_lantern': 'Lanterna de parede colonial',
        'dock_planks': 'Tábuas de cais portuário',
        'dock_support_pillar': 'Pilar submerso de cais',
        'dock_cross_brace': 'Travessa diagonal de cais',
        'dock_mooring_post': 'Cabeço de amarração',
        'rope_coil': 'Rolo de corda náutica',
        'cargo_net': 'Rede de carga portuária',
        'wooden_crate': 'Caixote de madeira',
        'cargo_barrel': 'Barril de carga portuário',
        'harbor_crane': 'Guindaste portuário',
        'anchor_decoration': 'Âncora decorativa de ferro',
        'tavern_table': 'Mesa de taverna colonial',
        'tavern_bench': 'Banco de taverna',
        'tavern_counter': 'Balcão de taverna',
        'bottle_shelf': 'Prateleira de garrafas',
        'fabric_awning': 'Toldo listrado colonial',
        'navigation_table': 'Mesa de navegação marítima',
        'coastal_fort_stone': 'Alvenaria de fortaleza costeira',
        'fort_bastion_corner': 'Canto de bastião costeiro',
        'fort_parapet': 'Parapeito de fortaleza',
        'fort_embrasure': 'Canhoneira de fortaleza',
        'fort_cannon_mount': 'Canhão costeiro decorativo',
    }
    labels_en = {
        'clay_roof_tile': 'Colonial clay roof tile',
        'clay_roof_tile_stairs': 'Colonial clay roof stairs',
        'clay_roof_tile_slab': 'Colonial clay roof slab',
        'clay_roof_ridge': 'Colonial clay roof ridge',
        'clay_roof_corner': 'Colonial clay roof corner',
        'clay_roof_eave': 'Colonial clay roof eave',
        'weathered_clay_roof_tile': 'Weathered clay roof tile',
        'white_plaster_wall': 'Colonial white plaster wall',
        'weathered_plaster_wall': 'Weathered plaster wall',
        'colonial_brick_wall': 'Colonial brick masonry',
        'colonial_stone_base': 'Colonial coral-stone base',
        'colonial_wooden_column': 'Colonial wooden column',
        'colonial_arch': 'Colonial plaster arch',
        'colonial_arcade': 'Colonial arcade',
        'colonial_balcony': 'Colonial wooden balcony',
        'colonial_railing': 'Colonial wooden railing',
        'wooden_shutters': 'Colonial wooden shutters',
        'colonial_window_frame': 'Colonial window frame',
        'colonial_door_frame': 'Colonial brick door frame',
        'colonial_cornice': 'Colonial cornice',
        'colonial_wall_lantern': 'Colonial wall lantern',
        'dock_planks': 'Harbor dock planks',
        'dock_support_pillar': 'Harbor dock support pillar',
        'dock_cross_brace': 'Harbor dock cross brace',
        'dock_mooring_post': 'Dock mooring post',
        'rope_coil': 'Nautical rope coil',
        'cargo_net': 'Harbor cargo net',
        'wooden_crate': 'Harbor wooden crate',
        'cargo_barrel': 'Harbor cargo barrel',
        'harbor_crane': 'Harbor cargo crane',
        'anchor_decoration': 'Decorative iron anchor',
        'tavern_table': 'Colonial tavern table',
        'tavern_bench': 'Colonial tavern bench',
        'tavern_counter': 'Colonial tavern counter',
        'bottle_shelf': 'Tavern bottle shelf',
        'fabric_awning': 'Striped colonial awning',
        'navigation_table': 'Captain navigation table',
        'coastal_fort_stone': 'Coastal fort stone',
        'fort_bastion_corner': 'Coastal fort bastion corner',
        'fort_parapet': 'Coastal fort parapet',
        'fort_embrasure': 'Coastal fort embrasure',
        'fort_cannon_mount': 'Decorative coastal cannon',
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
    print('42 Pirate colonial & naval static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
