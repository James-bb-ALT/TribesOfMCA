"""Deterministic 16px bark/wood textures and static baked block resources for Haudenosaunee."""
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


def generate_textures():
    rng = random.Random(1700)

    # 1. Bark sheathing (grayish-brown overlapping bark plates)
    bark = Image.new('RGB', (16, 16))
    shades = [(92, 81, 71), (106, 93, 81), (78, 69, 60), (118, 104, 90), (85, 75, 65)]
    for y in range(16):
        row_base = rng.randrange(len(shades))
        seam = y in (0, 5, 11)
        for x in range(16):
            if seam and (x + y) % 5 != 0:
                c = (56, 48, 42)
            else:
                c = shades[(row_base + (1 if rng.random() < 0.22 else 0)) % len(shades)]
            bark.putpixel((x, y), c)
    bark.save(TEX / 'bark_sheathing.png')

    # 2. Aged bark (darker weathered grayish-brown for roof contrast)
    aged = Image.new('RGB', (16, 16))
    aged_shades = [(76, 68, 61), (89, 79, 70), (65, 58, 52), (98, 88, 78)]
    for y in range(16):
        seam = y in (3, 9, 15)
        for x in range(16):
            if seam and (x + 2 * y) % 4 != 0:
                c = (48, 42, 37)
            else:
                c = aged_shades[(x // 4 + y + rng.randint(0, 1)) % len(aged_shades)]
            aged.putpixel((x, y), c)
    aged.save(TEX / 'bark_aged.png')

    # 3. Bark with lashing seam
    lashing_bark = bark.copy()
    draw = ImageDraw.Draw(lashing_bark)
    draw.line([(0, 4), (15, 4)], fill=(196, 173, 132), width=1)
    draw.line([(0, 12), (15, 12)], fill=(182, 158, 118), width=1)
    for x in (3, 11):
        draw.point((x, 3), fill=(210, 188, 146))
        draw.point((x, 11), fill=(210, 188, 146))
    lashing_bark.save(TEX / 'bark_lashing.png')

    # 4. Bent sapling wood (warm natural brown contrasting with grayish bark)
    wood = Image.new('RGB', (16, 16))
    wood_shades = [(114, 79, 47), (128, 90, 54), (100, 68, 40), (138, 98, 60)]
    for x in range(16):
        col = wood_shades[x % len(wood_shades)]
        for y in range(16):
            c = wood_shades[(x + (1 if rng.random() < 0.2 else 0)) % len(wood_shades)]
            wood.putpixel((x, y), c if rng.random() > 0.1 else col)
    wood.save(TEX / 'bent_wood.png')

    # 5. Plant-fiber lashing
    fiber = Image.new('RGB', (16, 16))
    fiber_shades = [(198, 174, 132), (214, 192, 150), (178, 154, 112)]
    for y in range(16):
        for x in range(16):
            fiber.putpixel((x, y), fiber_shades[(x + y * 2 + rng.randint(0, 1)) % len(fiber_shades)])
    fiber.save(TEX / 'fiber_lashing.png')

    # 6. Woven bark panel
    wb = Image.new('RGB', (16, 16))
    for x in range(16):
        for y in range(16):
            if x % 4 == 0 or y % 4 == 0:
                c = (78, 60, 40)
            elif (x // 4 + y // 4) % 2 == 0:
                c = (132, 104, 70)
            else:
                c = (108, 84, 56)
            wb.putpixel((x, y), c)
    wb.save(TEX / 'woven_bark.png')

    # 7. Palisade rough vertical bark
    pal = Image.new('RGB', (16, 16))
    pal_shades = [(76, 61, 49), (89, 73, 58), (62, 50, 40), (96, 80, 64)]
    for x in range(16):
        base_idx = rng.randrange(len(pal_shades))
        for y in range(16):
            c = pal_shades[(base_idx + (1 if rng.random() < 0.18 else 0)) % len(pal_shades)]
            pal.putpixel((x, y), c)
    pal.save(TEX / 'palisade_bark.png')

    # 8. Sharpened palisade wood tip
    tip = Image.new('RGB', (16, 16))
    tip_shades = [(182, 149, 102), (199, 167, 118), (165, 133, 88)]
    for x in range(16):
        for y in range(16):
            tip.putpixel((x, y), tip_shades[(x + y + rng.randint(0, 1)) % len(tip_shades)])
    tip.save(TEX / 'palisade_tip.png')

    # 9. Wampum shell-bead band
    wampum = Image.new('RGB', (16, 16), (91, 44, 120))
    wd = ImageDraw.Draw(wampum)
    for y in (2, 7, 12):
        wd.line([(0, y), (15, y)], fill=(230, 224, 212), width=2)
    for x in (4, 5, 10, 11):
        wd.line([(x, 4), (x, 10)], fill=(230, 224, 212), width=1)
    wampum.save(TEX / 'wampum_beads.png')


def facing_variants(model_path):
    return {
        'variants': {
            'facing=north': {'model': model_path},
            'facing=east': {'model': model_path, 'y': 90},
            'facing=south': {'model': model_path, 'y': 180},
            'facing=west': {'model': model_path, 'y': 270},
        }
    }


def generate_models_and_states():
    # Simple full blocks
    write(A / 'models/block/bark_wall.json', {
        'parent': 'minecraft:block/cube_all',
        'textures': {'all': 'tribesofmca:block/bark_sheathing'},
    })
    write(A / 'blockstates/bark_wall.json', {'variants': {'': {'model': 'tribesofmca:block/bark_wall'}}})

    write(A / 'models/block/bark_roof.json', {
        'parent': 'minecraft:block/cube_all',
        'textures': {'all': 'tribesofmca:block/bark_aged'},
    })
    write(A / 'blockstates/bark_roof.json', {'variants': {'': {'model': 'tribesofmca:block/bark_roof'}}})

    write(A / 'models/block/woven_bark_panel.json', {
        'parent': 'minecraft:block/cube_all',
        'textures': {'all': 'tribesofmca:block/woven_bark'},
    })
    write(A / 'blockstates/woven_bark_panel.json', {'variants': {'': {'model': 'tribesofmca:block/woven_bark_panel'}}})

    # Bark panel (thin 4px sheathing with lashing)
    write(A / 'models/block/bark_panel.json', {
        'textures': {'bark': 'tribesofmca:block/bark_lashing', 'wood': 'tribesofmca:block/bent_wood', 'particle': 'tribesofmca:block/bark_sheathing'},
        'elements': [
            cube([0, 0, 12], [16, 16, 16], '#bark'),
            cube([0, 7, 11], [16, 9, 12], '#wood'),
        ],
    })
    write(A / 'blockstates/bark_panel.json', facing_variants('tribesofmca:block/bark_panel'))

    # Bark roof slope 67 (steep lower arch, rises toward north z=0)
    write(A / 'models/block/bark_roof_slope_67.json', {
        'textures': {'bark': 'tribesofmca:block/bark_aged', 'seam': 'tribesofmca:block/bark_lashing', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bark_aged'},
        'elements': [
            cube([0, 0, 10], [16, 6, 16], '#bark'),
            cube([0, 5, 6], [16, 12, 14], '#seam'),
            cube([0, 11, 0], [16, 16, 10], '#bark'),
            # Inner bent wooden arch rib
            cube([6, 0, 9], [10, 6, 11], '#wood'),
            cube([6, 6, 6], [10, 12, 8], '#wood'),
            cube([6, 12, 3], [10, 16, 5], '#wood'),
            cube([5, 7, 7], [11, 9, 10], '#tie'),
        ],
    })
    write(A / 'blockstates/bark_roof_slope_67.json', facing_variants('tribesofmca:block/bark_roof_slope_67'))

    # Bark roof slope 45 (medium arch, rises toward north z=0)
    write(A / 'models/block/bark_roof_slope_45.json', {
        'textures': {'bark': 'tribesofmca:block/bark_aged', 'seam': 'tribesofmca:block/bark_lashing', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bark_aged'},
        'elements': [
            cube([0, 0, 9], [16, 6, 16], '#bark'),
            cube([0, 5, 4], [16, 12, 12], '#seam'),
            cube([0, 11, 0], [16, 16, 8], '#bark'),
            # Inner bent wooden arch rib
            cube([6, 0, 8], [10, 5, 10], '#wood'),
            cube([6, 5, 3], [10, 11, 6], '#wood'),
            cube([6, 11, 0], [10, 14, 3], '#wood'),
            cube([5, 8, 4], [11, 10, 7], '#tie'),
        ],
    })
    write(A / 'blockstates/bark_roof_slope_45.json', facing_variants('tribesofmca:block/bark_roof_slope_45'))

    # Bark roof slope 22 (gentle upper arch, rises toward north z=0)
    write(A / 'models/block/bark_roof_slope_22.json', {
        'textures': {'bark': 'tribesofmca:block/bark_aged', 'seam': 'tribesofmca:block/bark_lashing', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bark_aged'},
        'elements': [
            cube([0, 0, 9], [16, 5, 16], '#bark'),
            cube([0, 4, 4], [16, 9, 11], '#seam'),
            cube([0, 8, 0], [16, 12, 7], '#bark'),
            # Inner bent wooden arch rib
            cube([6, 0, 9], [10, 4, 11], '#wood'),
            cube([6, 3, 4], [10, 7, 7], '#wood'),
            cube([6, 6, 0], [10, 9, 3], '#wood'),
            cube([5, 5, 4], [11, 7, 6], '#tie'),
        ],
    })
    write(A / 'blockstates/bark_roof_slope_22.json', facing_variants('tribesofmca:block/bark_roof_slope_22'))

    # Bark roof cap (arched crown running N-S on axis=z, E-W on axis=x)
    write(A / 'models/block/bark_roof_cap.json', {
        'textures': {'bark': 'tribesofmca:block/bark_aged', 'seam': 'tribesofmca:block/bark_lashing', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bark_aged'},
        'elements': [
            cube([0, 8, 0], [16, 12, 16], '#bark'),
            cube([3, 12, 0], [13, 14, 16], '#seam'),
            cube([6, 14, 0], [10, 16, 16], '#bark'),
            # Inner arch rib & longitudinal ridge pole
            cube([0, 6, 6], [16, 8, 10], '#wood'),
            cube([7, 7, 0], [9, 9, 16], '#wood'),
            cube([5, 14, 6], [11, 16, 10], '#tie'),
        ],
    })
    write(A / 'blockstates/bark_roof_cap.json', {
        'variants': {
            'axis=z': {'model': 'tribesofmca:block/bark_roof_cap'},
            'axis=x': {'model': 'tribesofmca:block/bark_roof_cap', 'y': 90},
            'axis=y': {'model': 'tribesofmca:block/bark_roof'},
        }
    })

    # Bark roof end (rounded hood at gable ends)
    write(A / 'models/block/bark_roof_end.json', {
        'textures': {'bark': 'tribesofmca:block/bark_sheathing', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bark_sheathing'},
        'elements': [
            cube([0, 0, 8], [16, 10, 16], '#bark'),
            cube([2, 10, 10], [14, 14, 16], '#bark'),
            cube([4, 0, 6], [12, 12, 8], '#wood'),
            cube([5, 8, 5], [11, 10, 8], '#tie'),
        ],
    })
    write(A / 'blockstates/bark_roof_end.json', facing_variants('tribesofmca:block/bark_roof_end'))

    # Bent wooden beam (slender curved sapling rib)
    write(A / 'models/block/bent_wooden_beam.json', {
        'textures': {'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bent_wood'},
        'elements': [
            cube([6, 0, 10], [10, 7, 14], '#wood'),
            cube([6, 6, 6], [10, 12, 11], '#wood'),
            cube([6, 11, 1], [10, 15, 7], '#wood'),
            cube([5, 7, 7], [11, 9, 10], '#tie'),
        ],
    })
    write(A / 'blockstates/bent_wooden_beam.json', facing_variants('tribesofmca:block/bent_wooden_beam'))

    # Bound wooden beam (slender 8x8 pole with fiber lashings)
    write(A / 'models/block/bound_wooden_beam.json', {
        'textures': {'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bent_wood'},
        'elements': [
            cube([4, 0, 4], [12, 16, 12], '#wood'),
            cube([3, 3, 3], [13, 5, 13], '#tie'),
            cube([3, 11, 3], [13, 13, 13], '#tie'),
        ],
    })
    write(A / 'blockstates/bound_wooden_beam.json', {
        'variants': {
            'axis=y': {'model': 'tribesofmca:block/bound_wooden_beam'},
            'axis=x': {'model': 'tribesofmca:block/bound_wooden_beam', 'x': 90, 'y': 90},
            'axis=z': {'model': 'tribesofmca:block/bound_wooden_beam', 'x': 90},
        }
    })

    # Wooden lattice (open drying/ventilation pole screen)
    write(A / 'models/block/wooden_lattice.json', {
        'textures': {'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bent_wood'},
        'elements': [
            cube([2, 0, 7], [4, 16, 9], '#wood'),
            cube([12, 0, 7], [14, 16, 9], '#wood'),
            cube([0, 3, 6], [16, 5, 8], '#wood'),
            cube([0, 11, 6], [16, 13, 8], '#wood'),
            cube([2, 3, 6], [4, 5, 9], '#tie'),
            cube([12, 11, 6], [14, 13, 9], '#tie'),
        ],
    })
    write(A / 'blockstates/wooden_lattice.json', facing_variants('tribesofmca:block/wooden_lattice'))

    # Palisade log (vertical 12x12 rough bark log)
    write(A / 'models/block/palisade_log.json', {
        'textures': {'bark': 'tribesofmca:block/palisade_bark', 'particle': 'tribesofmca:block/palisade_bark'},
        'elements': [cube([2, 0, 2], [14, 16, 14], '#bark')],
    })
    write(A / 'blockstates/palisade_log.json', {'variants': {'': {'model': 'tribesofmca:block/palisade_log'}}})

    # Palisade spike (sharpened vertical tip)
    write(A / 'models/block/palisade_spike.json', {
        'textures': {'bark': 'tribesofmca:block/palisade_bark', 'tip': 'tribesofmca:block/palisade_tip', 'particle': 'tribesofmca:block/palisade_tip'},
        'elements': [
            cube([2, 0, 2], [14, 5, 14], '#bark'),
            cube([4, 5, 4], [12, 10, 12], '#tip'),
            cube([6, 10, 6], [10, 14, 10], '#tip'),
            cube([7, 14, 7], [9, 16, 9], '#tip'),
        ],
    })
    write(A / 'blockstates/palisade_spike.json', {'variants': {'': {'model': 'tribesofmca:block/palisade_spike'}}})

    # Palisade brace (horizontal inner pole + lashings)
    write(A / 'models/block/palisade_brace.json', {
        'textures': {'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/bent_wood'},
        'elements': [
            cube([0, 6, 11], [16, 10, 15], '#wood'),
            cube([6, 5, 10], [10, 11, 16], '#tie'),
        ],
    })
    write(A / 'blockstates/palisade_brace.json', facing_variants('tribesofmca:block/palisade_brace'))

    # Palisade corner (corner log + perpendicular brace stubs)
    write(A / 'models/block/palisade_corner.json', {
        'textures': {'bark': 'tribesofmca:block/palisade_bark', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/palisade_bark'},
        'elements': [
            cube([2, 0, 2], [14, 16, 14], '#bark'),
            cube([0, 6, 11], [8, 10, 15], '#wood'),
            cube([11, 6, 0], [15, 10, 8], '#wood'),
            cube([1, 5, 1], [15, 7, 15], '#tie'),
        ],
    })
    write(A / 'blockstates/palisade_corner.json', facing_variants('tribesofmca:block/palisade_corner'))

    # Palisade gate (functional FenceGateBlock)
    write(A / 'models/block/palisade_gate.json', {
        'textures': {'bark': 'tribesofmca:block/palisade_bark', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/palisade_bark'},
        'elements': [
            cube([0, 0, 6], [3, 16, 10], '#bark'),
            cube([13, 0, 6], [16, 16, 10], '#bark'),
            cube([3, 2, 7], [13, 5, 9], '#wood'),
            cube([3, 10, 7], [13, 13, 9], '#wood'),
            cube([6, 1, 7], [8, 15, 9], '#wood'),
            cube([8, 1, 7], [10, 15, 9], '#wood'),
            cube([2, 10, 6], [4, 13, 10], '#tie'),
            cube([12, 10, 6], [14, 13, 10], '#tie'),
        ],
    })
    write(A / 'models/block/palisade_gate_open.json', {
        'textures': {'bark': 'tribesofmca:block/palisade_bark', 'wood': 'tribesofmca:block/bent_wood', 'tie': 'tribesofmca:block/fiber_lashing', 'particle': 'tribesofmca:block/palisade_bark'},
        'elements': [
            cube([0, 0, 6], [3, 16, 10], '#bark'),
            cube([13, 0, 6], [16, 16, 10], '#bark'),
            cube([0, 2, 10], [2, 14, 16], '#wood'),
            cube([14, 2, 10], [16, 14, 16], '#wood'),
        ],
    })
    gate_variants = {}
    for facing, y in (('south', 0), ('west', 90), ('north', 180), ('east', 270)):
        for open_state in ('false', 'true'):
            for in_wall in ('false', 'true'):
                m = 'tribesofmca:block/palisade_gate' + ('_open' if open_state == 'true' else '')
                gate_variants[f'facing={facing},in_wall={in_wall},open={open_state}'] = {'model': m, 'y': y, 'uvlock': True}
    write(A / 'blockstates/palisade_gate.json', {'variants': gate_variants})

    # Wampum rack (record frame with purple & white shell-bead strings)
    write(A / 'models/block/wampum_rack.json', {
        'textures': {'wood': 'tribesofmca:block/bent_wood', 'beads': 'tribesofmca:block/wampum_beads', 'particle': 'tribesofmca:block/wampum_beads'},
        'elements': [
            cube([1, 2, 13], [3, 15, 15], '#wood'),
            cube([13, 2, 13], [15, 15, 15], '#wood'),
            cube([1, 13, 13], [15, 15, 15], '#wood'),
            cube([3, 3, 13], [13, 13, 14], '#beads'),
        ],
    })
    write(A / 'blockstates/wampum_rack.json', facing_variants('tribesofmca:block/wampum_rack'))


def generate_items_loot_recipes_lang():
    names = (
        'bark_panel', 'bark_wall', 'bark_roof', 'bark_roof_slope_22',
        'bark_roof_slope_45', 'bark_roof_slope_67', 'bark_roof_cap', 'bark_roof_end',
        'bent_wooden_beam', 'bound_wooden_beam', 'wooden_lattice', 'woven_bark_panel',
        'palisade_log', 'palisade_spike', 'palisade_brace', 'palisade_corner',
        'palisade_gate', 'wampum_rack'
    )
    for name in names:
        write(A / f'models/item/{name}.json', {'parent': f'tribesofmca:block/{name}'})
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}'}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    recipes = {
        'bark_panel': ['minecraft:dark_oak_log', 'minecraft:string'],
        'bark_wall': ['tribesofmca:bark_panel', 'tribesofmca:bark_panel'],
        'bark_roof': ['tribesofmca:bark_panel', 'minecraft:spruce_planks'],
        'bark_roof_slope_22': ['tribesofmca:bark_roof', 'minecraft:stick'],
        'bark_roof_slope_45': ['tribesofmca:bark_roof'],
        'bark_roof_slope_67': ['tribesofmca:bark_roof', 'tribesofmca:bark_panel'],
        'bark_roof_cap': ['tribesofmca:bark_roof', 'minecraft:string'],
        'bark_roof_end': ['tribesofmca:bark_roof', 'tribesofmca:bent_wooden_beam'],
        'bent_wooden_beam': ['minecraft:spruce_log', 'minecraft:string'],
        'bound_wooden_beam': ['minecraft:spruce_log', 'minecraft:stick'],
        'wooden_lattice': ['minecraft:stick', 'minecraft:string'],
        'woven_bark_panel': ['tribesofmca:bark_panel', 'minecraft:bamboo'],
        'palisade_log': ['minecraft:dark_oak_log'],
        'palisade_spike': ['tribesofmca:palisade_log', 'minecraft:stick'],
        'palisade_brace': ['minecraft:spruce_log', 'minecraft:string'],
        'palisade_corner': ['tribesofmca:palisade_log', 'tribesofmca:palisade_brace'],
        'palisade_gate': ['tribesofmca:palisade_log', 'minecraft:dark_oak_fence_gate'],
        'wampum_rack': ['minecraft:stick', 'minecraft:purple_dye'],
    }
    for name, items in recipes.items():
        write(ROOT / f'data/tribesofmca/recipes/{name}.json', {
            'type': 'minecraft:crafting_shapeless',
            'ingredients': [{'item': item} for item in items],
            'result': {'item': f'tribesofmca:{name}'},
        })

    # Append to mineable/axe.json
    axe_path = ROOT / 'data/minecraft/tags/blocks/mineable/axe.json'
    axe_data = json.loads(axe_path.read_text(encoding='utf8'))
    existing = set(axe_data.get('values', []))
    for name in names:
        bid = f'tribesofmca:{name}'
        if bid not in existing:
            axe_data['values'].append(bid)
    write(axe_path, axe_data)

    # Fence gates tag for palisade_gate
    write(ROOT / 'data/minecraft/tags/blocks/fence_gates.json', {
        'replace': False,
        'values': ['tribesofmca:palisade_gate']
    })

    labels_pt = {
        'bark_panel': 'Painel de casca',
        'bark_wall': 'Parede de casca',
        'bark_roof': 'Telhado de casca',
        'bark_roof_slope_22': 'Inclinação de casca 22°',
        'bark_roof_slope_45': 'Inclinação de casca 45°',
        'bark_roof_slope_67': 'Inclinação de casca 67°',
        'bark_roof_cap': 'Cumeeira arqueada de casca',
        'bark_roof_end': 'Extremidade de telhado de casca',
        'bent_wooden_beam': 'Arco de madeira flexionada',
        'bound_wooden_beam': 'Viga de madeira amarrada',
        'wooden_lattice': 'Treliça de madeira',
        'woven_bark_panel': 'Painel de casca trançada',
        'palisade_log': 'Tronco de paliçada',
        'palisade_spike': 'Ponta afiada de paliçada',
        'palisade_brace': 'Travessa interna de paliçada',
        'palisade_corner': 'Canto de paliçada',
        'palisade_gate': 'Portão de paliçada',
        'wampum_rack': 'Suporte de contas wampum',
    }
    labels_en = {
        'bark_panel': 'Bark panel',
        'bark_wall': 'Bark wall',
        'bark_roof': 'Bark roof',
        'bark_roof_slope_22': 'Bark roof slope 22°',
        'bark_roof_slope_45': 'Bark roof slope 45°',
        'bark_roof_slope_67': 'Bark roof slope 67°',
        'bark_roof_cap': 'Arched bark roof cap',
        'bark_roof_end': 'Bark roof end',
        'bent_wooden_beam': 'Bent wooden beam',
        'bound_wooden_beam': 'Bound wooden beam',
        'wooden_lattice': 'Wooden lattice',
        'woven_bark_panel': 'Woven bark panel',
        'palisade_log': 'Palisade log',
        'palisade_spike': 'Palisade spike',
        'palisade_brace': 'Palisade brace',
        'palisade_corner': 'Palisade corner',
        'palisade_gate': 'Palisade gate',
        'wampum_rack': 'Wampum bead rack',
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
    print('18 Haudenosaunee static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
