"""Deterministic 16px Maya limestone, stucco, relief textures and static baked block resources."""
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


def cube(lo, hi, texture):
    return {'from': lo, 'to': hi, 'faces': {f: {'texture': texture} for f in ('up', 'down', 'north', 'south', 'east', 'west')}}


def facing_variants(model_path):
    return {
        'variants': {
            'facing=north': {'model': model_path},
            'facing=east': {'model': model_path, 'y': 90},
            'facing=south': {'model': model_path, 'y': 180},
            'facing=west': {'model': model_path, 'y': 270},
        }
    }


def generate_textures():
    rng = random.Random(1900)

    # 1. Warm pale Yucatecan limestone
    lime = Image.new('RGB', (16, 16))
    shades = [(214, 208, 190), (204, 197, 178), (223, 218, 201), (194, 187, 166)]
    for y in range(16):
        for x in range(16):
            lime.putpixel((x, y), shades[(x + y * 2 + rng.randint(0, 2)) % len(shades)])
    lime.save(TEX / 'limestone_block.png')

    # 2. Limestone ashlar bricks
    bricks = Image.new('RGB', (16, 16))
    for y in range(16):
        seam_y = y in (0, 8)
        off = 4 if y >= 8 else 0
        for x in range(16):
            if seam_y or (x + off) % 8 == 0:
                c = (165, 158, 140)
            else:
                c = shades[(x // 4 + y + rng.randint(0, 1)) % len(shades)]
            bricks.putpixel((x, y), c)
    bricks.save(TEX / 'limestone_bricks.png')

    # 3. Weathered limestone with subtle moss flecks
    weathered = lime.copy()
    for _ in range(28):
        wx, wy = rng.randrange(16), rng.randrange(16)
        weathered.putpixel((wx, wy), (138, 150, 108) if rng.random() < 0.6 else (152, 145, 128))
    weathered.save(TEX / 'weathered_limestone.png')

    # 4. Carved limestone (stepped geometric fret)
    carved = lime.copy()
    cd = ImageDraw.Draw(carved)
    cd.rectangle([1, 1, 14, 14], outline=(158, 150, 132))
    cd.line([(3, 12), (3, 4), (12, 4), (12, 10), (7, 10), (7, 7), (9, 7)], fill=(142, 134, 118), width=1)
    carved.save(TEX / 'carved_limestone.png')

    # 5. White, Red, Ochre & Painted Stucco
    for name, pal in (
        ('white_stucco', [(232, 226, 210), (239, 234, 224), (222, 215, 198)]),
        ('red_stucco', [(154, 56, 46), (168, 66, 55), (135, 46, 37)]),
        ('ochre_stucco', [(201, 150, 72), (214, 164, 86), (186, 136, 62)]),
    ):
        im = Image.new('RGB', (16, 16))
        for y in range(16):
            for x in range(16):
                im.putpixel((x, y), pal[(x * 2 + y + rng.randint(0, 1)) % len(pal)])
        im.save(TEX / f'{name}.png')

    painted = Image.open(TEX / 'white_stucco.png')
    pd = ImageDraw.Draw(painted)
    pd.line([(0, 3), (15, 3)], fill=(154, 56, 46), width=2)
    pd.line([(0, 12), (15, 12)], fill=(62, 126, 140), width=2)
    for x in range(2, 15, 4):
        pd.rectangle([x, 6, x + 1, 9], fill=(201, 150, 72))
    painted.save(TEX / 'painted_stucco.png')

    # 6. Maya geometric frieze (red background + limestone stepped fret)
    frieze = Image.open(TEX / 'red_stucco.png')
    fd = ImageDraw.Draw(frieze)
    fd.line([(0, 1), (15, 1)], fill=(223, 218, 201), width=2)
    fd.line([(0, 14), (15, 14)], fill=(223, 218, 201), width=2)
    for x0 in (1, 9):
        fd.rectangle([x0, 5, x0 + 5, 10], outline=(223, 218, 201))
        fd.rectangle([x0 + 2, 7, x0 + 3, 8], fill=(62, 126, 140))
    frieze.save(TEX / 'maya_frieze.png')

    # 7. Woven wooden wall (tropical pole & mud bahareque)
    ww = Image.new('RGB', (16, 16))
    for y in range(16):
        for x in range(16):
            if y % 4 == 0:
                c = (112, 82, 50)
            elif x % 3 == 0:
                c = (134, 99, 62)
            else:
                c = (182, 156, 118)
            ww.putpixel((x, y), c)
    ww.save(TEX / 'woven_wooden_wall.png')

    # 8. Tropical wooden roof beam
    beam = Image.new('RGB', (16, 16))
    bshades = [(96, 66, 38), (112, 78, 46), (82, 56, 32)]
    for x in range(16):
        for y in range(16):
            beam.putpixel((x, y), bshades[(x + (1 if rng.random() < 0.2 else 0)) % len(bshades)])
    beam.save(TEX / 'wooden_roof_beam.png')


def generate_models_and_states():
    # Simple full blocks
    for name in (
        'limestone_block', 'limestone_bricks', 'weathered_limestone', 'carved_limestone',
        'white_stucco', 'red_stucco', 'ochre_stucco', 'woven_wooden_wall',
    ):
        write(A / f'models/block/{name}.json', {
            'parent': 'minecraft:block/cube_all',
            'textures': {'all': f'tribesofmca:block/{name}'},
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    write(A / 'models/block/painted_stucco.json', {
        'parent': 'minecraft:block/cube_all',
        'textures': {'all': 'tribesofmca:block/painted_stucco'},
    })
    write(A / 'blockstates/painted_stucco.json', facing_variants('tribesofmca:block/painted_stucco'))

    # Limestone stairs
    ltex = {k: 'tribesofmca:block/limestone_block' for k in ('bottom', 'top', 'side')}
    for suffix, parent in (('', 'stairs'), ('_inner', 'inner_stairs'), ('_outer', 'outer_stairs')):
        write(A / f'models/block/limestone_stairs{suffix}.json', {'parent': 'minecraft:block/' + parent, 'textures': ltex})
    variants = {}
    for facing, angle in (('east', 0), ('south', 90), ('west', 180), ('north', 270)):
        for half in ('bottom', 'top'):
            for shape in ('straight', 'inner_left', 'inner_right', 'outer_left', 'outer_right'):
                turn = angle + (-90 if shape.endswith('left') else 0) + (90 if half == 'top' and shape != 'straight' else 0)
                m = {'model': 'tribesofmca:block/limestone_stairs' + ('_inner' if shape.startswith('inner') else '_outer' if shape.startswith('outer') else ''), 'y': turn % 360, 'uvlock': True}
                if half == 'top':
                    m['x'] = 180
                variants[f'facing={facing},half={half},shape={shape}'] = m
    write(A / 'blockstates/limestone_stairs.json', {'variants': variants})

    # Limestone slab
    write(A / 'models/block/limestone_slab.json', {'parent': 'minecraft:block/slab', 'textures': ltex})
    write(A / 'models/block/limestone_slab_top.json', {'parent': 'minecraft:block/slab_top', 'textures': ltex})
    write(A / 'blockstates/limestone_slab.json', {
        'variants': {
            'type=bottom': {'model': 'tribesofmca:block/limestone_slab'},
            'type=top': {'model': 'tribesofmca:block/limestone_slab_top'},
            'type=double': {'model': 'tribesofmca:block/limestone_block'},
        }
    })

    # Limestone wall
    for part, parent in (('post', 'template_wall_post'), ('side', 'template_wall_side'), ('side_tall', 'template_wall_side_tall'), ('inventory', 'wall_inventory')):
        write(A / f'models/block/limestone_wall_{part}.json', {
            'parent': f'minecraft:block/{parent}',
            'textures': {'wall': 'tribesofmca:block/limestone_bricks'},
        })
    mp = [{'when': {'up': 'true'}, 'apply': {'model': 'tribesofmca:block/limestone_wall_post'}}]
    for d, y in (('north', 0), ('east', 90), ('south', 180), ('west', 270)):
        mp.append({'when': {d: 'low'}, 'apply': {'model': 'tribesofmca:block/limestone_wall_side', 'y': y, 'uvlock': True}})
        mp.append({'when': {d: 'tall'}, 'apply': {'model': 'tribesofmca:block/limestone_wall_side_tall', 'y': y, 'uvlock': True}})
    write(A / 'blockstates/limestone_wall.json', {'multipart': mp})

    # Friezes, panels, cornices, relief, architrave
    for name, tex, elem in (
        ('maya_geometric_frieze', 'maya_frieze', [cube([0, 0, 2], [16, 16, 16], '#f'), cube([0, 3, 0], [16, 13, 2], '#f')]),
        ('maya_carved_panel', 'carved_limestone', [cube([0, 0, 2], [16, 16, 16], '#f'), cube([2, 2, 0], [14, 14, 2], '#f')]),
        ('maya_relief_block', 'carved_limestone', [cube([0, 0, 2], [16, 16, 16], '#f'), cube([3, 3, 0], [13, 13, 2], '#f')]),
        ('limestone_architrave', 'limestone_bricks', [cube([0, 0, 0], [16, 16, 16], '#f')]),
    ):
        write(A / f'models/block/{name}.json', {'textures': {'f': f'tribesofmca:block/{tex}', 'particle': f'tribesofmca:block/{tex}'}, 'elements': elem})
        write(A / f'blockstates/{name}.json', facing_variants(f'tribesofmca:block/{name}'))

    write(A / 'models/block/maya_decorated_cornice.json', {
        'textures': {'stone': 'tribesofmca:block/carved_limestone', 'red': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [
            cube([0, 0, 3], [16, 6, 16], '#red'),
            cube([0, 6, 0], [16, 12, 16], '#stone'),
            cube([0, 12, 2], [16, 16, 16], '#stone'),
        ],
    })
    write(A / 'blockstates/maya_decorated_cornice.json', facing_variants('tribesofmca:block/maya_decorated_cornice'))

    # Columns & capitals
    for name, tex in (('limestone_column', 'limestone_block'), ('maya_carved_column', 'carved_limestone')):
        write(A / f'models/block/{name}.json', {
            'textures': {'c': f'tribesofmca:block/{tex}', 'particle': f'tribesofmca:block/{tex}'},
            'elements': [cube([2, 0, 2], [14, 3, 14], '#c'), cube([3, 3, 3], [13, 13, 13], '#c'), cube([2, 13, 2], [14, 16, 14], '#c')],
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    write(A / 'models/block/limestone_capital.json', {
        'textures': {'c': 'tribesofmca:block/carved_limestone', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [cube([3, 0, 3], [13, 6, 13], '#c'), cube([1, 6, 1], [15, 16, 15], '#c')],
    })
    write(A / 'blockstates/limestone_capital.json', {'variants': {'': {'model': 'tribesofmca:block/limestone_capital'}}})

    # Stela & Altar
    write(A / 'models/block/maya_stela.json', {
        'textures': {'s': 'tribesofmca:block/carved_limestone', 'b': 'tribesofmca:block/weathered_limestone', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [cube([2, 0, 4], [14, 4, 12], '#b'), cube([3, 4, 5], [13, 14, 11], '#s'), cube([4, 14, 6], [12, 16, 10], '#s')],
    })
    write(A / 'blockstates/maya_stela.json', facing_variants('tribesofmca:block/maya_stela'))

    write(A / 'models/block/maya_altar.json', {
        'textures': {'s': 'tribesofmca:block/carved_limestone', 'r': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [cube([1, 0, 1], [15, 4, 15], '#s'), cube([2, 4, 2], [14, 8, 14], '#r'), cube([4, 8, 4], [12, 10, 12], '#s')],
    })
    write(A / 'blockstates/maya_altar.json', {'variants': {'': {'model': 'tribesofmca:block/maya_altar'}}})

    # Slotted Roof Comb (Tikal/Palenque style)
    write(A / 'models/block/maya_roof_comb.json', {
        'textures': {'s': 'tribesofmca:block/white_stucco', 'r': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/white_stucco'},
        'elements': [
            cube([1, 0, 5], [5, 16, 11], '#s'),
            cube([11, 0, 5], [15, 16, 11], '#s'),
            cube([5, 0, 6], [11, 4, 10], '#r'),
            cube([5, 8, 6], [11, 11, 10], '#s'),
            cube([5, 13, 6], [11, 16, 10], '#r'),
        ],
    })
    write(A / 'blockstates/maya_roof_comb.json', facing_variants('tribesofmca:block/maya_roof_comb'))

    # Stylized Mask
    write(A / 'models/block/maya_decorative_mask.json', {
        'textures': {'s': 'tribesofmca:block/carved_limestone', 'r': 'tribesofmca:block/red_stucco', 'g': 'tribesofmca:block/painted_stucco', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [
            cube([0, 0, 2], [16, 16, 16], '#s'),
            cube([2, 10, 0], [14, 14, 2], '#r'),
            cube([3, 5, 0], [6, 9, 2], '#g'),
            cube([10, 5, 0], [13, 9, 2], '#g'),
            cube([6, 2, 0], [10, 7, 2], '#s'),
        ],
    })
    write(A / 'blockstates/maya_decorative_mask.json', facing_variants('tribesofmca:block/maya_decorative_mask'))

    # Stair Balustrade (alfarda)
    write(A / 'models/block/maya_stair_balustrade.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'r': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [cube([3, 0, 8], [13, 16, 16], '#s'), cube([3, 0, 0], [13, 8, 8], '#s'), cube([2, 13, 7], [14, 16, 16], '#r')],
    })
    write(A / 'blockstates/maya_stair_balustrade.json', facing_variants('tribesofmca:block/maya_stair_balustrade'))

    # True stepped Maya Corbel Vault
    write(A / 'models/block/corbel_vault.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'c': 'tribesofmca:block/carved_limestone', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [
            cube([0, 0, 10], [16, 6, 16], '#s'),
            cube([0, 6, 5], [16, 11, 16], '#c'),
            cube([0, 11, 0], [16, 16, 16], '#s'),
        ],
    })
    write(A / 'blockstates/corbel_vault.json', facing_variants('tribesofmca:block/corbel_vault'))

    write(A / 'models/block/corbel_vault_corner.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [cube([0, 0, 8], [8, 16, 16], '#s'), cube([0, 10, 0], [16, 16, 16], '#s')],
    })
    write(A / 'blockstates/corbel_vault_corner.json', facing_variants('tribesofmca:block/corbel_vault_corner'))

    # Stepped platform edge & sloped stone wall (talud)
    write(A / 'models/block/stepped_platform_edge.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'r': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [cube([0, 0, 2], [16, 10, 16], '#s'), cube([0, 10, 0], [16, 16, 16], '#r')],
    })
    write(A / 'blockstates/stepped_platform_edge.json', facing_variants('tribesofmca:block/stepped_platform_edge'))

    write(A / 'models/block/sloped_stone_wall.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'w': 'tribesofmca:block/weathered_limestone', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [cube([0, 0, 0], [16, 6, 16], '#w'), cube([0, 6, 5], [16, 11, 16], '#s'), cube([0, 11, 10], [16, 16, 16], '#s')],
    })
    write(A / 'blockstates/sloped_stone_wall.json', facing_variants('tribesofmca:block/sloped_stone_wall'))

    # Open-center Ballcourt Stone Ring
    write(A / 'models/block/ballcourt_stone_ring.json', {
        'textures': {'s': 'tribesofmca:block/carved_limestone', 'r': 'tribesofmca:block/red_stucco', 'particle': 'tribesofmca:block/carved_limestone'},
        'elements': [
            cube([2, 12, 2], [14, 15, 13], '#s'),
            cube([2, 2, 2], [14, 5, 13], '#s'),
            cube([2, 5, 2], [5, 12, 13], '#r'),
            cube([11, 5, 2], [14, 12, 13], '#r'),
            cube([6, 6, 13], [10, 10, 16], '#s'),
        ],
    })
    write(A / 'blockstates/ballcourt_stone_ring.json', facing_variants('tribesofmca:block/ballcourt_stone_ring'))

    # Rounded stone wall & roof (for El Caracol observatory)
    write(A / 'models/block/rounded_stone_wall.json', {
        'textures': {'s': 'tribesofmca:block/limestone_block', 'particle': 'tribesofmca:block/limestone_block'},
        'elements': [cube([0, 0, 4], [12, 16, 16], '#s'), cube([4, 0, 0], [16, 16, 12], '#s')],
    })
    write(A / 'blockstates/rounded_stone_wall.json', facing_variants('tribesofmca:block/rounded_stone_wall'))

    write(A / 'models/block/rounded_stone_roof.json', {
        'textures': {'s': 'tribesofmca:block/limestone_bricks', 'w': 'tribesofmca:block/weathered_limestone', 'particle': 'tribesofmca:block/limestone_bricks'},
        'elements': [cube([0, 0, 4], [16, 7, 16], '#w'), cube([0, 7, 8], [16, 13, 16], '#s'), cube([0, 13, 11], [16, 16, 16], '#s')],
    })
    write(A / 'blockstates/rounded_stone_roof.json', facing_variants('tribesofmca:block/rounded_stone_roof'))

    # Apsidal thatch & wooden roof beam
    write(A / 'models/block/rounded_thatch_end.json', {
        'textures': {'t': 'tribesofmca:block/thatch', 'w': 'tribesofmca:block/wooden_roof_beam', 'particle': 'tribesofmca:block/thatch'},
        'elements': [cube([0, 0, 6], [16, 7, 16], '#t'), cube([2, 7, 9], [14, 13, 16], '#t'), cube([4, 0, 5], [12, 4, 7], '#w')],
    })
    write(A / 'blockstates/rounded_thatch_end.json', facing_variants('tribesofmca:block/rounded_thatch_end'))

    write(A / 'models/block/palm_thatch_roof.json', {
        'textures': {'t': 'tribesofmca:block/thatch', 'w': 'tribesofmca:block/wooden_roof_beam', 'particle': 'tribesofmca:block/thatch'},
        'elements': [cube([0, 0, 9], [16, 6, 16], '#t'), cube([0, 5, 4], [16, 11, 12], '#t'), cube([0, 11, 0], [16, 16, 8], '#t'), cube([6, 0, 7], [10, 4, 10], '#w')],
    })
    write(A / 'blockstates/palm_thatch_roof.json', facing_variants('tribesofmca:block/palm_thatch_roof'))

    write(A / 'models/block/wooden_roof_beam.json', {
        'textures': {'w': 'tribesofmca:block/wooden_roof_beam', 'particle': 'tribesofmca:block/wooden_roof_beam'},
        'elements': [cube([4, 0, 4], [12, 16, 12], '#w')],
    })
    write(A / 'blockstates/wooden_roof_beam.json', {
        'variants': {
            'axis=y': {'model': 'tribesofmca:block/wooden_roof_beam'},
            'axis=x': {'model': 'tribesofmca:block/wooden_roof_beam', 'x': 90, 'y': 90},
            'axis=z': {'model': 'tribesofmca:block/wooden_roof_beam', 'x': 90},
        }
    })


def generate_items_loot_recipes_lang():
    names = (
        'limestone_block', 'limestone_bricks', 'limestone_stairs', 'limestone_slab', 'limestone_wall',
        'weathered_limestone', 'carved_limestone', 'white_stucco', 'red_stucco', 'ochre_stucco', 'painted_stucco',
        'maya_geometric_frieze', 'maya_carved_panel', 'maya_decorated_cornice', 'maya_relief_block',
        'maya_carved_column', 'maya_stela', 'maya_altar', 'maya_roof_comb', 'maya_decorative_mask', 'maya_stair_balustrade',
        'limestone_column', 'limestone_capital', 'limestone_architrave', 'corbel_vault', 'corbel_vault_corner',
        'stepped_platform_edge', 'sloped_stone_wall', 'ballcourt_stone_ring', 'rounded_stone_wall', 'rounded_stone_roof',
        'rounded_thatch_end', 'palm_thatch_roof', 'woven_wooden_wall', 'wooden_roof_beam',
    )
    for name in names:
        parent = 'tribesofmca:block/limestone_wall_inventory' if name == 'limestone_wall' else f'tribesofmca:block/{name}'
        write(A / f'models/item/{name}.json', {'parent': parent})
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}'}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    write(ROOT / 'data/tribesofmca/loot_tables/blocks/limestone_slab.json', {
        'type': 'minecraft:block',
        'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': 'tribesofmca:limestone_slab',
                   'functions': [{'function': 'minecraft:set_count', 'count': 2,
                                  'conditions': [{'condition': 'minecraft:block_state_property',
                                                  'block': 'tribesofmca:limestone_slab', 'properties': {'type': 'double'}}]}]}],
                   'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
    })

    recipes = {n: ['minecraft:stone', 'minecraft:sandstone'] for n in names}
    recipes['rounded_thatch_end'] = ['tribesofmca:thatch_block', 'minecraft:stick']
    recipes['palm_thatch_roof'] = ['tribesofmca:thatch_stairs']
    recipes['woven_wooden_wall'] = ['minecraft:jungle_planks', 'minecraft:bamboo']
    recipes['wooden_roof_beam'] = ['minecraft:jungle_log']
    for name, items in recipes.items():
        write(ROOT / f'data/tribesofmca/recipes/{name}.json', {
            'type': 'minecraft:crafting_shapeless',
            'ingredients': [{'item': item} for item in items],
            'result': {'item': f'tribesofmca:{name}'},
        })

    pick_ids = [f'tribesofmca:{n}' for n in names[:31]]
    axe_ids = [f'tribesofmca:{n}' for n in names[31:]]
    for tool, ids in (('pickaxe', pick_ids), ('axe', axe_ids)):
        tpath = ROOT / f'data/minecraft/tags/blocks/mineable/{tool}.json'
        tdata = json.loads(tpath.read_text(encoding='utf8'))
        existing = set(tdata.get('values', []))
        for bid in ids:
            if bid not in existing:
                tdata['values'].append(bid)
        write(tpath, tdata)

    wpath = ROOT / 'data/minecraft/tags/blocks/walls.json'
    wdata = json.loads(wpath.read_text(encoding='utf8'))
    if 'tribesofmca:limestone_wall' not in wdata['values']:
        wdata['values'].append('tribesofmca:limestone_wall')
    write(wpath, wdata)

    labels_pt = {n: n.replace('_', ' ').capitalize() for n in names}
    labels_pt.update({
        'limestone_block': 'Bloco de calcário', 'limestone_bricks': 'Tijolos de calcário',
        'limestone_stairs': 'Escadas de calcário', 'limestone_slab': 'Laje de calcário',
        'limestone_wall': 'Muro de calcário', 'weathered_limestone': 'Calcário envelhecido',
        'carved_limestone': 'Calcário esculpido', 'white_stucco': 'Estuque branco',
        'red_stucco': 'Estuque vermelho maia', 'ochre_stucco': 'Estuque ocre',
        'painted_stucco': 'Estuque pintado', 'maya_geometric_frieze': 'Friso geométrico maia',
        'maya_carved_panel': 'Painel esculpido maia', 'maya_decorated_cornice': 'Cornija maia',
        'maya_relief_block': 'Relevo de calcário maia', 'maya_carved_column': 'Coluna esculpida maia',
        'maya_stela': 'Estela maia esculpida', 'maya_altar': 'Altar maia esculpido',
        'maya_roof_comb': 'Crista arquitetônica maia', 'maya_decorative_mask': 'Máscara estilizada maia',
        'maya_stair_balustrade': 'Balaustrada de escadaria maia', 'limestone_column': 'Coluna de calcário',
        'limestone_capital': 'Capitel de calcário', 'limestone_architrave': 'Arquitrave de calcário',
        'corbel_vault': 'Abóbada maia por aproximação', 'corbel_vault_corner': 'Canto de abóbada maia',
        'stepped_platform_edge': 'Borda de plataforma escalonada', 'sloped_stone_wall': 'Parede inclinada de pedra',
        'ballcourt_stone_ring': 'Aro de pedra de jogo de bola', 'rounded_stone_wall': 'Parede de pedra arredondada',
        'rounded_stone_roof': 'Cobertura de pedra arredondada', 'rounded_thatch_end': 'Extremidade arredondada de palha',
        'palm_thatch_roof': 'Telhado de palha de palmeira', 'woven_wooden_wall': 'Parede de madeira e barro',
        'wooden_roof_beam': 'Viga de telhado tropical',
    })
    labels_en = {n: n.replace('_', ' ').capitalize() for n in names}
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
    print('35 Maya static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
