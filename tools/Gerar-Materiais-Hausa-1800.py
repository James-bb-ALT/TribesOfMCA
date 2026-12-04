"""Deterministic 16px Hausa adobe/relief textures and static baked block resources."""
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
    rng = random.Random(1800)

    # 1. Warm ochre adobe plaster
    adobe = Image.new('RGB', (16, 16))
    ochre = [(181, 107, 61), (194, 118, 70), (166, 96, 54), (202, 129, 79), (173, 101, 57)]
    for y in range(16):
        for x in range(16):
            adobe.putpixel((x, y), ochre[(x + y * 2 + rng.randint(0, 2)) % len(ochre)])
    adobe.save(TEX / 'adobe_block.png')

    # 2. Warm reddish mudbricks
    bricks = Image.new('RGB', (16, 16))
    red_adobe = [(158, 75, 46), (173, 85, 54), (140, 64, 38), (186, 98, 66)]
    for y in range(16):
        seam_y = y in (0, 8)
        off = 4 if y >= 8 else 0
        for x in range(16):
            if seam_y or (x + off) % 8 == 0:
                c = (126, 62, 40)
            else:
                c = red_adobe[(x // 4 + y + rng.randint(0, 1)) % len(red_adobe)]
            bricks.putpixel((x, y), c)
    bricks.save(TEX / 'adobe_bricks.png')

    # 3. Warm cream-ochre lime plaster (controlled accent, not stark white)
    plaster = Image.new('RGB', (16, 16))
    cream = [(215, 190, 150), (224, 201, 162), (201, 175, 134), (210, 184, 144)]
    for y in range(16):
        for x in range(16):
            plaster.putpixel((x, y), cream[(x * 3 + y + rng.randint(0, 1)) % len(cream)])
    plaster.save(TEX / 'adobe_plaster.png')

    # 4. Hausa geometric relief (interlocking diamond & knot in warm ochre + cream-ochre)
    relief = adobe.copy()
    rd = ImageDraw.Draw(relief)
    rd.polygon([(8, 1), (14, 8), (8, 14), (1, 8)], outline=(224, 201, 162))
    rd.polygon([(8, 4), (11, 8), (8, 11), (4, 8)], outline=(140, 64, 38))
    rd.rectangle([7, 7, 8, 8], fill=(224, 201, 162))
    relief.save(TEX / 'hausa_relief.png')

    # 5. Hausa decorated adobe (stepped knot pattern)
    dec = bricks.copy()
    dd = ImageDraw.Draw(dec)
    for px, py in ((2, 2), (10, 2), (2, 10), (10, 10)):
        dd.rectangle([px, py, px + 3, py + 3], outline=(215, 190, 150))
        dd.point((px + 1, py + 1), fill=(224, 201, 162))
    dec.save(TEX / 'hausa_decorated_adobe.png')

    # 6. Horizontal & vertical friezes
    hf = adobe.copy()
    hd = ImageDraw.Draw(hf)
    hd.line([(0, 3), (15, 3)], fill=(224, 201, 162), width=2)
    hd.line([(0, 12), (15, 12)], fill=(140, 64, 38), width=2)
    for x in range(1, 16, 4):
        hd.rectangle([x, 6, x + 1, 9], fill=(215, 190, 150))
    hf.save(TEX / 'hausa_frieze.png')

    # 7. Dark palm wood
    palm = Image.new('RGB', (16, 16))
    palm_shades = [(74, 51, 33), (89, 62, 40), (60, 40, 25), (98, 69, 45)]
    for x in range(16):
        for y in range(16):
            palm.putpixel((x, y), palm_shades[(x + (1 if rng.random() < 0.2 else 0)) % len(palm_shades)])
    palm.save(TEX / 'palm_wood.png')

    # 8. Market awning (warm red, indigo, ochre, cream stripes)
    awning = Image.new('RGB', (16, 16))
    stripes = [(168, 56, 44), (224, 201, 162), (46, 68, 114), (202, 129, 58)]
    for x in range(16):
        c = stripes[(x // 2) % len(stripes)]
        for y in range(16):
            awning.putpixel((x, y), c)
    awning.save(TEX / 'market_awning.png')

    # 9. Hanging fabric
    fab = Image.new('RGB', (16, 16), (156, 52, 42))
    fd = ImageDraw.Draw(fab)
    fd.line([(0, 3), (15, 3)], fill=(224, 201, 162), width=1)
    fd.line([(0, 12), (15, 12)], fill=(46, 68, 114), width=2)
    fd.rectangle([6, 6, 9, 9], fill=(215, 190, 150))
    fab.save(TEX / 'hanging_fabric.png')

    # 10. Decorative mat
    mat = Image.new('RGB', (16, 16), (192, 154, 96))
    md = ImageDraw.Draw(mat)
    md.rectangle([1, 1, 14, 14], outline=(158, 75, 46))
    md.rectangle([4, 4, 11, 11], outline=(46, 68, 114))
    mat.save(TEX / 'decorative_mat.png')

    # 11. Clay storage jar
    jar = Image.new('RGB', (16, 16))
    jar_shades = [(156, 78, 45), (172, 88, 52), (138, 66, 38)]
    for y in range(16):
        for x in range(16):
            jar.putpixel((x, y), jar_shades[(x + y + rng.randint(0, 1)) % len(jar_shades)])
    jar.save(TEX / 'clay_jar.png')


def generate_models_and_states():
    # Simple full blocks
    for name, tex in (
        ('adobe_block', 'adobe_block'),
        ('adobe_bricks', 'adobe_bricks'),
        ('adobe_plaster', 'adobe_plaster'),
        ('hausa_decorated_adobe', 'hausa_decorated_adobe'),
    ):
        write(A / f'models/block/{name}.json', {
            'parent': 'minecraft:block/cube_all',
            'textures': {'all': f'tribesofmca:block/{tex}'},
        })
        write(A / f'blockstates/{name}.json', {'variants': {'': {'model': f'tribesofmca:block/{name}'}}})

    # Adobe stairs
    adobe_tex = {k: 'tribesofmca:block/adobe_block' for k in ('bottom', 'top', 'side')}
    for suffix, parent in (('', 'stairs'), ('_inner', 'inner_stairs'), ('_outer', 'outer_stairs')):
        write(A / f'models/block/adobe_stairs{suffix}.json', {'parent': 'minecraft:block/' + parent, 'textures': adobe_tex})
    variants = {}
    for facing, angle in (('east', 0), ('south', 90), ('west', 180), ('north', 270)):
        for half in ('bottom', 'top'):
            for shape in ('straight', 'inner_left', 'inner_right', 'outer_left', 'outer_right'):
                turn = angle + (-90 if shape.endswith('left') else 0) + (90 if half == 'top' and shape != 'straight' else 0)
                m = {'model': 'tribesofmca:block/adobe_stairs' + ('_inner' if shape.startswith('inner') else '_outer' if shape.startswith('outer') else ''), 'y': turn % 360, 'uvlock': True}
                if half == 'top':
                    m['x'] = 180
                variants[f'facing={facing},half={half},shape={shape}'] = m
    write(A / 'blockstates/adobe_stairs.json', {'variants': variants})

    # Adobe slab & woven_palm_roof slab
    for name, tex_id in (('adobe_slab', 'tribesofmca:block/adobe_block'), ('woven_palm_roof', 'tribesofmca:block/palm_wood')):
        stex = {k: tex_id for k in ('bottom', 'top', 'side')}
        write(A / f'models/block/{name}.json', {'parent': 'minecraft:block/slab', 'textures': stex})
        write(A / f'models/block/{name}_top.json', {'parent': 'minecraft:block/slab_top', 'textures': stex})
        write(A / f'blockstates/{name}.json', {
            'variants': {
                'type=bottom': {'model': f'tribesofmca:block/{name}'},
                'type=top': {'model': f'tribesofmca:block/{name}_top'},
                'type=double': {'model': 'tribesofmca:block/adobe_block' if name == 'adobe_slab' else 'tribesofmca:block/palm_wood_beam'},
            }
        })

    # Adobe wall (standard WallBlock multipart)
    for part, parent in (('post', 'template_wall_post'), ('side', 'template_wall_side'), ('side_tall', 'template_wall_side_tall'), ('inventory', 'wall_inventory')):
        write(A / f'models/block/adobe_wall_{part}.json', {
            'parent': f'minecraft:block/{parent}',
            'textures': {'wall': 'tribesofmca:block/adobe_bricks'},
        })
    mp = [{'when': {'up': 'true'}, 'apply': {'model': 'tribesofmca:block/adobe_wall_post'}}]
    for d, y in (('north', 0), ('east', 90), ('south', 180), ('west', 270)):
        mp.append({'when': {d: 'low'}, 'apply': {'model': 'tribesofmca:block/adobe_wall_side', 'y': y, 'uvlock': True}})
        mp.append({'when': {d: 'tall'}, 'apply': {'model': 'tribesofmca:block/adobe_wall_side_tall', 'y': y, 'uvlock': True}})
    write(A / 'blockstates/adobe_wall.json', {'multipart': mp})

    # Palm wood beam (RotatedPillarBlock)
    write(A / 'models/block/palm_wood_beam.json', {
        'textures': {'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/palm_wood'},
        'elements': [cube([3, 0, 3], [13, 16, 13], '#wood')],
    })
    write(A / 'blockstates/palm_wood_beam.json', {
        'variants': {
            'axis=y': {'model': 'tribesofmca:block/palm_wood_beam'},
            'axis=x': {'model': 'tribesofmca:block/palm_wood_beam', 'x': 90, 'y': 90},
            'axis=z': {'model': 'tribesofmca:block/palm_wood_beam', 'x': 90},
        }
    })

    # Adobe pillar & decorated column
    write(A / 'models/block/adobe_pillar.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([2, 0, 2], [14, 3, 14], '#adobe'),
            cube([3, 3, 3], [13, 13, 13], '#adobe'),
            cube([2, 13, 2], [14, 16, 14], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_pillar.json', {'variants': {'': {'model': 'tribesofmca:block/adobe_pillar'}}})

    write(A / 'models/block/hausa_decorated_column.json', {
        'textures': {'adobe': 'tribesofmca:block/hausa_relief', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/hausa_relief'},
        'elements': [
            cube([2, 0, 2], [14, 3, 14], '#trim'),
            cube([3, 3, 3], [13, 13, 13], '#adobe'),
            cube([2, 13, 2], [14, 16, 14], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_decorated_column.json', {'variants': {'': {'model': 'tribesofmca:block/hausa_decorated_column'}}})

    # Sculpted geometric reliefs & friezes (with real 3D recessed/raised voxel relief!)
    write(A / 'models/block/hausa_geometric_relief.json', {
        'textures': {'base': 'tribesofmca:block/adobe_block', 'relief': 'tribesofmca:block/hausa_relief', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/hausa_relief'},
        'elements': [
            cube([0, 0, 2], [16, 16, 16], '#base'),
            cube([2, 2, 0], [14, 14, 2], '#relief'),
            cube([5, 5, 0], [11, 11, 1], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_geometric_relief.json', facing_variants('tribesofmca:block/hausa_geometric_relief'))

    write(A / 'models/block/hausa_horizontal_frieze.json', {
        'textures': {'base': 'tribesofmca:block/adobe_bricks', 'frieze': 'tribesofmca:block/hausa_frieze', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/hausa_frieze'},
        'elements': [
            cube([0, 0, 2], [16, 16, 16], '#base'),
            cube([0, 4, 0], [16, 12, 2], '#frieze'),
            cube([0, 11, 0], [16, 13, 1], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_horizontal_frieze.json', facing_variants('tribesofmca:block/hausa_horizontal_frieze'))

    write(A / 'models/block/hausa_vertical_frieze.json', {
        'textures': {'base': 'tribesofmca:block/adobe_bricks', 'frieze': 'tribesofmca:block/hausa_relief', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/hausa_relief'},
        'elements': [
            cube([0, 0, 2], [16, 16, 16], '#base'),
            cube([4, 0, 0], [12, 16, 2], '#frieze'),
            cube([6, 0, 0], [10, 16, 1], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_vertical_frieze.json', facing_variants('tribesofmca:block/hausa_vertical_frieze'))

    # Sculpted door frame & window frame
    write(A / 'models/block/hausa_door_frame.json', {
        'textures': {'base': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'relief': 'tribesofmca:block/hausa_relief', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 0, 0], [4, 16, 16], '#base'),
            cube([12, 0, 0], [16, 16, 16], '#base'),
            cube([0, 12, 0], [16, 16, 16], '#relief'),
            cube([3, 0, 0], [5, 13, 3], '#trim'),
            cube([11, 0, 0], [13, 13, 3], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_door_frame.json', facing_variants('tribesofmca:block/hausa_door_frame'))

    write(A / 'models/block/hausa_window_frame.json', {
        'textures': {'base': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 0, 2], [16, 4, 14], '#base'),
            cube([0, 12, 2], [16, 16, 14], '#base'),
            cube([0, 4, 2], [4, 12, 14], '#trim'),
            cube([12, 4, 2], [16, 12, 14], '#trim'),
            cube([7, 4, 7], [9, 12, 9], '#wood'),
        ],
    })
    write(A / 'blockstates/hausa_window_frame.json', facing_variants('tribesofmca:block/hausa_window_frame'))

    # Zankwaye pinnacles
    write(A / 'models/block/hausa_pinnacle.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([3, 0, 3], [13, 5, 13], '#adobe'),
            cube([4, 5, 4], [12, 10, 12], '#adobe'),
            cube([6, 10, 6], [10, 14, 10], '#adobe'),
            cube([7, 14, 7], [9, 16, 9], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_pinnacle.json', {'variants': {'': {'model': 'tribesofmca:block/hausa_pinnacle'}}})

    write(A / 'models/block/hausa_pinnacle_corner.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_bricks', 'trim': 'tribesofmca:block/adobe_plaster', 'relief': 'tribesofmca:block/hausa_relief', 'particle': 'tribesofmca:block/adobe_bricks'},
        'elements': [
            cube([2, 0, 2], [14, 6, 14], '#relief'),
            cube([4, 6, 4], [12, 11, 12], '#adobe'),
            cube([5, 11, 5], [11, 14, 11], '#adobe'),
            cube([7, 14, 7], [9, 16, 9], '#trim'),
        ],
    })
    write(A / 'blockstates/hausa_pinnacle_corner.json', {'variants': {'': {'model': 'tribesofmca:block/hausa_pinnacle_corner'}}})

    # Buttress
    write(A / 'models/block/adobe_buttress.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_bricks', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_bricks'},
        'elements': [
            cube([2, 0, 4], [14, 6, 16], '#adobe'),
            cube([3, 6, 8], [13, 12, 16], '#adobe'),
            cube([4, 12, 12], [12, 16, 16], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_buttress.json', facing_variants('tribesofmca:block/adobe_buttress'))

    # Arches (open passage underneath!)
    write(A / 'models/block/adobe_arch.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 12, 0], [16, 16, 16], '#adobe'),
            cube([0, 8, 0], [4, 12, 16], '#adobe'),
            cube([12, 8, 0], [16, 12, 16], '#adobe'),
            cube([3, 11, 0], [13, 13, 2], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_arch.json', facing_variants('tribesofmca:block/adobe_arch'))

    write(A / 'models/block/adobe_arch_pointed.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_bricks', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_bricks'},
        'elements': [
            cube([0, 13, 0], [16, 16, 16], '#adobe'),
            cube([0, 9, 0], [5, 13, 16], '#adobe'),
            cube([11, 9, 0], [16, 13, 16], '#adobe'),
            cube([0, 5, 0], [3, 9, 16], '#trim'),
            cube([13, 5, 0], [16, 9, 16], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_arch_pointed.json', facing_variants('tribesofmca:block/adobe_arch_pointed'))

    write(A / 'models/block/adobe_arch_corner.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 10, 0], [16, 16, 16], '#adobe'),
            cube([0, 0, 0], [6, 10, 16], '#adobe'),
            cube([5, 6, 0], [10, 10, 16], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_arch_corner.json', facing_variants('tribesofmca:block/adobe_arch_corner'))

    # Vault & Dome
    write(A / 'models/block/adobe_vault.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 8, 0], [16, 16, 16], '#adobe'),
            cube([0, 6, 6], [16, 8, 10], '#wood'),
        ],
    })
    write(A / 'blockstates/adobe_vault.json', {
        'variants': {
            'axis=z': {'model': 'tribesofmca:block/adobe_vault'},
            'axis=x': {'model': 'tribesofmca:block/adobe_vault', 'y': 90},
            'axis=y': {'model': 'tribesofmca:block/adobe_block'},
        }
    })

    write(A / 'models/block/adobe_dome.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 0, 6], [16, 6, 16], '#adobe'),
            cube([0, 6, 2], [16, 12, 16], '#adobe'),
            cube([0, 12, 0], [16, 16, 12], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_dome.json', facing_variants('tribesofmca:block/adobe_dome'))

    write(A / 'models/block/adobe_dome_cap.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([2, 0, 2], [14, 6, 14], '#adobe'),
            cube([4, 6, 4], [12, 10, 12], '#trim'),
            cube([7, 10, 7], [9, 14, 9], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_dome_cap.json', {'variants': {'': {'model': 'tribesofmca:block/adobe_dome_cap'}}})

    # Parapet & Roof Edge (with projecting indororo drain spout)
    write(A / 'models/block/adobe_parapet.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_bricks', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/adobe_bricks'},
        'elements': [
            cube([0, 0, 4], [16, 10, 12], '#adobe'),
            cube([2, 10, 5], [7, 14, 11], '#trim'),
            cube([9, 10, 5], [14, 14, 11], '#trim'),
        ],
    })
    write(A / 'blockstates/adobe_parapet.json', facing_variants('tribesofmca:block/adobe_parapet'))

    write(A / 'models/block/adobe_roof_edge.json', {
        'textures': {'adobe': 'tribesofmca:block/adobe_block', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/adobe_block'},
        'elements': [
            cube([0, 0, 2], [16, 16, 16], '#adobe'),
            cube([6, 10, 0], [10, 13, 3], '#wood'),
        ],
    })
    write(A / 'blockstates/adobe_roof_edge.json', facing_variants('tribesofmca:block/adobe_roof_edge'))

    # Conical thatch roof (reuses Guarani thatch texture!)
    write(A / 'models/block/conical_thatch_roof.json', {
        'textures': {'thatch': 'tribesofmca:block/thatch', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/thatch'},
        'elements': [
            cube([0, 0, 9], [16, 6, 16], '#thatch'),
            cube([0, 5, 4], [16, 11, 12], '#thatch'),
            cube([0, 11, 0], [16, 16, 8], '#thatch'),
            cube([6, 0, 8], [10, 4, 11], '#wood'),
        ],
    })
    write(A / 'blockstates/conical_thatch_roof.json', facing_variants('tribesofmca:block/conical_thatch_roof'))

    # Market awning, clay storage jar, hanging fabric, decorative mat
    write(A / 'models/block/market_awning.json', {
        'textures': {'cloth': 'tribesofmca:block/market_awning', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/market_awning'},
        'elements': [
            cube([0, 11, 0], [16, 14, 10], '#cloth'),
            cube([0, 8, 9], [16, 11, 16], '#cloth'),
            cube([1, 0, 13], [3, 9, 15], '#wood'),
            cube([13, 0, 13], [15, 9, 15], '#wood'),
        ],
    })
    write(A / 'blockstates/market_awning.json', facing_variants('tribesofmca:block/market_awning'))

    write(A / 'models/block/clay_storage_jar.json', {
        'textures': {'jar': 'tribesofmca:block/clay_jar', 'trim': 'tribesofmca:block/adobe_plaster', 'particle': 'tribesofmca:block/clay_jar'},
        'elements': [
            cube([5, 0, 5], [11, 3, 11], '#jar'),
            cube([3, 3, 3], [13, 10, 13], '#jar'),
            cube([5, 10, 5], [11, 12, 11], '#trim'),
            cube([4, 12, 4], [12, 14, 12], '#jar'),
        ],
    })
    write(A / 'blockstates/clay_storage_jar.json', {'variants': {'': {'model': 'tribesofmca:block/clay_storage_jar'}}})

    write(A / 'models/block/hanging_fabric.json', {
        'textures': {'fab': 'tribesofmca:block/hanging_fabric', 'wood': 'tribesofmca:block/palm_wood', 'particle': 'tribesofmca:block/hanging_fabric'},
        'elements': [
            cube([1, 13, 13], [15, 15, 15], '#wood'),
            cube([2, 1, 14], [14, 13, 15], '#fab'),
        ],
    })
    write(A / 'blockstates/hanging_fabric.json', facing_variants('tribesofmca:block/hanging_fabric'))

    write(A / 'models/block/decorative_mat.json', {
        'textures': {'mat': 'tribesofmca:block/decorative_mat', 'particle': 'tribesofmca:block/decorative_mat'},
        'elements': [cube([0, 0, 0], [16, 1, 16], '#mat')],
    })
    write(A / 'blockstates/decorative_mat.json', {'variants': {'': {'model': 'tribesofmca:block/decorative_mat'}}})


def generate_items_loot_recipes_lang():
    names = (
        'adobe_block', 'adobe_bricks', 'adobe_plaster', 'adobe_stairs', 'adobe_slab',
        'adobe_wall', 'adobe_pillar', 'adobe_buttress',
        'hausa_geometric_relief', 'hausa_decorated_adobe', 'hausa_horizontal_frieze',
        'hausa_vertical_frieze', 'hausa_decorated_column', 'hausa_door_frame',
        'hausa_window_frame', 'hausa_pinnacle', 'hausa_pinnacle_corner',
        'adobe_arch', 'adobe_arch_corner', 'adobe_arch_pointed', 'adobe_vault',
        'adobe_dome', 'adobe_dome_cap', 'adobe_parapet', 'adobe_roof_edge',
        'palm_wood_beam', 'woven_palm_roof', 'conical_thatch_roof',
        'market_awning', 'clay_storage_jar', 'hanging_fabric', 'decorative_mat',
    )
    for name in names:
        parent = 'tribesofmca:block/adobe_wall_inventory' if name == 'adobe_wall' else f'tribesofmca:block/{name}'
        write(A / f'models/item/{name}.json', {'parent': parent})
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}'}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    for name in ('adobe_slab', 'woven_palm_roof'):
        write(ROOT / f'data/tribesofmca/loot_tables/blocks/{name}.json', {
            'type': 'minecraft:block',
            'pools': [{'rolls': 1, 'entries': [{'type': 'minecraft:item', 'name': f'tribesofmca:{name}',
                       'functions': [{'function': 'minecraft:set_count', 'count': 2,
                                      'conditions': [{'condition': 'minecraft:block_state_property',
                                                      'block': f'tribesofmca:{name}', 'properties': {'type': 'double'}}]}]}],
                       'conditions': [{'condition': 'minecraft:survives_explosion'}]}]
        })

    recipes = {
        'adobe_block': ['minecraft:terracotta', 'minecraft:mud'],
        'adobe_bricks': ['tribesofmca:adobe_block', 'minecraft:clay_ball'],
        'adobe_plaster': ['tribesofmca:adobe_block', 'minecraft:sand'],
        'adobe_stairs': ['tribesofmca:adobe_block'],
        'adobe_slab': ['tribesofmca:adobe_block'],
        'adobe_wall': ['tribesofmca:adobe_bricks'],
        'adobe_pillar': ['tribesofmca:adobe_block', 'tribesofmca:adobe_plaster'],
        'adobe_buttress': ['tribesofmca:adobe_bricks', 'tribesofmca:adobe_block'],
        'hausa_geometric_relief': ['tribesofmca:adobe_block', 'tribesofmca:adobe_plaster'],
        'hausa_decorated_adobe': ['tribesofmca:adobe_bricks', 'tribesofmca:adobe_plaster'],
        'hausa_horizontal_frieze': ['tribesofmca:hausa_geometric_relief', 'minecraft:stick'],
        'hausa_vertical_frieze': ['tribesofmca:hausa_geometric_relief', 'minecraft:clay_ball'],
        'hausa_decorated_column': ['tribesofmca:adobe_pillar', 'tribesofmca:hausa_geometric_relief'],
        'hausa_door_frame': ['tribesofmca:adobe_block', 'tribesofmca:hausa_geometric_relief'],
        'hausa_window_frame': ['tribesofmca:adobe_plaster', 'tribesofmca:palm_wood_beam'],
        'hausa_pinnacle': ['tribesofmca:adobe_block', 'minecraft:clay_ball'],
        'hausa_pinnacle_corner': ['tribesofmca:hausa_pinnacle', 'tribesofmca:hausa_geometric_relief'],
        'adobe_arch': ['tribesofmca:adobe_block', 'tribesofmca:adobe_slab'],
        'adobe_arch_corner': ['tribesofmca:adobe_arch', 'tribesofmca:adobe_plaster'],
        'adobe_arch_pointed': ['tribesofmca:adobe_arch', 'tribesofmca:adobe_bricks'],
        'adobe_vault': ['tribesofmca:adobe_block', 'tribesofmca:palm_wood_beam'],
        'adobe_dome': ['tribesofmca:adobe_block', 'tribesofmca:adobe_stairs'],
        'adobe_dome_cap': ['tribesofmca:adobe_dome', 'tribesofmca:adobe_plaster'],
        'adobe_parapet': ['tribesofmca:adobe_wall', 'tribesofmca:adobe_plaster'],
        'adobe_roof_edge': ['tribesofmca:adobe_block', 'tribesofmca:palm_wood_beam'],
        'palm_wood_beam': ['minecraft:dark_oak_log'],
        'woven_palm_roof': ['tribesofmca:palm_wood_beam', 'minecraft:wheat'],
        'conical_thatch_roof': ['tribesofmca:thatch_stairs', 'tribesofmca:palm_wood_beam'],
        'market_awning': ['minecraft:orange_wool', 'tribesofmca:palm_wood_beam'],
        'clay_storage_jar': ['minecraft:terracotta', 'minecraft:clay_ball'],
        'hanging_fabric': ['minecraft:red_wool', 'minecraft:string'],
        'decorative_mat': ['minecraft:wheat', 'minecraft:orange_dye'],
    }
    for name, items in recipes.items():
        write(ROOT / f'data/tribesofmca/recipes/{name}.json', {
            'type': 'minecraft:crafting_shapeless',
            'ingredients': [{'item': item} for item in items],
            'result': {'item': f'tribesofmca:{name}'},
        })

    # Mineable tags
    pickaxe_ids = [f'tribesofmca:{n}' for n in names[:25] + ('clay_storage_jar',)]
    axe_ids = [f'tribesofmca:{n}' for n in ('palm_wood_beam', 'woven_palm_roof', 'conical_thatch_roof')]
    for tool, ids in (('pickaxe', pickaxe_ids), ('axe', axe_ids)):
        tpath = ROOT / f'data/minecraft/tags/blocks/mineable/{tool}.json'
        tdata = json.loads(tpath.read_text(encoding='utf8'))
        existing = set(tdata.get('values', []))
        for bid in ids:
            if bid not in existing:
                tdata['values'].append(bid)
        write(tpath, tdata)

    # Walls tag
    write(ROOT / 'data/minecraft/tags/blocks/walls.json', {
        'replace': False,
        'values': ['tribesofmca:adobe_wall']
    })

    labels_pt = {
        'adobe_block': 'Bloco de adobe ocre', 'adobe_bricks': 'Tijolos de adobe', 'adobe_plaster': 'Reboco de adobe claro',
        'adobe_stairs': 'Escadas de adobe', 'adobe_slab': 'Laje de adobe', 'adobe_wall': 'Muro de adobe',
        'adobe_pillar': 'Pilar de adobe', 'adobe_buttress': 'Contraforte de adobe',
        'hausa_geometric_relief': 'Relevo geométrico hauçá', 'hausa_decorated_adobe': 'Adobe ornamentado hauçá',
        'hausa_horizontal_frieze': 'Friso horizontal hauçá', 'hausa_vertical_frieze': 'Friso vertical hauçá',
        'hausa_decorated_column': 'Coluna ornamentada hauçá', 'hausa_door_frame': 'Moldura de porta hauçá',
        'hausa_window_frame': 'Moldura de janela hauçá', 'hausa_pinnacle': 'Pináculo zankwaye',
        'hausa_pinnacle_corner': 'Pináculo zankwaye angular', 'adobe_arch': 'Arco de adobe',
        'adobe_arch_corner': 'Canto de arco de adobe', 'adobe_arch_pointed': 'Arco apontado de adobe',
        'adobe_vault': 'Abóbada de adobe', 'adobe_dome': 'Segmento de cúpula de adobe',
        'adobe_dome_cap': 'Coroa de cúpula de adobe', 'adobe_parapet': 'Parapeito de adobe',
        'adobe_roof_edge': 'Borda de terraço com gárgula', 'palm_wood_beam': 'Viga de palmeira',
        'woven_palm_roof': 'Cobertura de palmeira trançada', 'conical_thatch_roof': 'Telhado cônico de palha',
        'market_awning': 'Toldo de mercado', 'clay_storage_jar': 'Vaso de barro',
        'hanging_fabric': 'Tecido suspenso', 'decorative_mat': 'Esteira decorativa',
    }
    labels_en = {
        'adobe_block': 'Ochre adobe block', 'adobe_bricks': 'Adobe bricks', 'adobe_plaster': 'Light adobe plaster',
        'adobe_stairs': 'Adobe stairs', 'adobe_slab': 'Adobe slab', 'adobe_wall': 'Adobe wall',
        'adobe_pillar': 'Adobe pillar', 'adobe_buttress': 'Adobe buttress',
        'hausa_geometric_relief': 'Hausa geometric relief', 'hausa_decorated_adobe': 'Hausa decorated adobe',
        'hausa_horizontal_frieze': 'Hausa horizontal frieze', 'hausa_vertical_frieze': 'Hausa vertical frieze',
        'hausa_decorated_column': 'Hausa decorated column', 'hausa_door_frame': 'Hausa door frame',
        'hausa_window_frame': 'Hausa window frame', 'hausa_pinnacle': 'Zankwaye pinnacle',
        'hausa_pinnacle_corner': 'Corner zankwaye pinnacle', 'adobe_arch': 'Adobe arch',
        'adobe_arch_corner': 'Adobe arch corner', 'adobe_arch_pointed': 'Pointed adobe arch',
        'adobe_vault': 'Adobe vault', 'adobe_dome': 'Adobe dome segment',
        'adobe_dome_cap': 'Adobe dome cap', 'adobe_parapet': 'Adobe parapet',
        'adobe_roof_edge': 'Adobe roof edge with spout', 'palm_wood_beam': 'Palm wood beam',
        'woven_palm_roof': 'Woven palm roof', 'conical_thatch_roof': 'Conical thatch roof',
        'market_awning': 'Market awning', 'clay_storage_jar': 'Clay storage jar',
        'hanging_fabric': 'Hanging fabric', 'decorative_mat': 'Decorative mat',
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
    print('32 Hausa static architectural blocks, 16px textures, baked models, recipes, loot and translations generated.')
