"""Generate rebuilt Haudenosaunee (rev17) modular templates with bark-arch architecture."""
from importlib.util import module_from_spec, spec_from_file_location
from pathlib import Path
import gzip
import hashlib
import io
import json

spec = spec_from_file_location('vilas700', Path(__file__).with_name('Gerar-Vilas-700.py'))
base = module_from_spec(spec)
spec.loader.exec_module(base)
n = base.n

CULTURE = 'haudenosaunee'
NS = base.NS
ROLES = {
    'bark_longhouse_small': ('farmer',),
    'bark_longhouse_medium': ('fletcher', 'shepherd'),
    'bark_longhouse_large': ('fletcher', 'farmer', 'farmer', 'farmer'),
}
WORKPLACES = {
    'open_workshop': {'fletching_table': 2, 'loom': 1},
    'arched_council_house': {'lectern': 1},
    'three_sisters_field': {'composter': 4},
}


class HaudenPiece(base.Piece):
    def __init__(self, name, width, length):
        super().__init__(CULTURE, f'rev17_{name}', width, length)

    def save(self):
        super().save()
        path = base.DATA / 'structures' / (self.id.split(':')[1] + '.nbt')
        data = n.load(path)
        for state in data['palette']:
            state['Name'] = n.String(str(state['Name']).replace('minecraft:tribesofmca:', 'tribesofmca:'))
        stream = io.BytesIO()
        data.write(stream)
        path.write_bytes(gzip.compress(stream.getvalue(), mtime=0))
        base.MANIFEST[-1]['sha256'] = hashlib.sha256(path.read_bytes()).hexdigest()


def mod(name):
    return f'{NS}:{name}'


def beam(p, x, y0, y1, z, axis='y'):
    for y in range(y0, y1 + 1):
        p.block(x, y, z, mod('bound_wooden_beam'), {'axis': axis})


def banner(p, x, y, z, facing):
    patterns = n.List[n.Compound]([
        n.Compound({'Pattern': n.String(pat), 'Color': n.Int(0)})
        for pat in ('ts', 'cs', 'bt', 'bts')
    ])
    p.block(x, y, z, 'purple_wall_banner', {'facing': facing}, n.Compound({
        'id': n.String('minecraft:banner'), 'Patterns': patterns,
    }))


def hearth(p, x, z):
    p.block(x, 2, z, 'mossy_cobblestone')
    p.block(x, 3, z, 'campfire', {'facing': 'north', 'lit': 'true', 'signal_fire': 'false', 'waterlogged': 'false'})
    for dx, dz in ((-1, 0), (1, 0), (0, -1), (0, 1)):
        p.block(x + dx, 3, z + dz, 'cobblestone_slab', {'type': 'bottom', 'waterlogged': 'false'})


def arched_roof(p, x0, x1, z0, z1, wall_top, smoke_zs=()):
    """Build a continuous parabolic bark arch with inner bent-wood ribs and smoke vents."""
    width = x1 - x0 + 1
    mid = (x0 + x1) // 2
    if width == 7:
        # (offset_from_edge, y_offset, block_name)
        layers = [
            (0, 1, 'bark_roof_slope_67'),
            (1, 2, 'bark_roof_slope_45'),
            (2, 3, 'bark_roof_slope_22'),
        ]
        cap_xs = (mid,)
        cap_y = wall_top + 3
    elif width == 9:
        layers = [
            (0, 1, 'bark_roof_slope_67'),
            (1, 2, 'bark_roof_slope_45'),
            (2, 3, 'bark_roof_slope_45'),
            (3, 4, 'bark_roof_slope_22'),
        ]
        cap_xs = (mid,)
        cap_y = wall_top + 4
    elif width == 11:
        layers = [
            (0, 1, 'bark_roof_slope_67'),
            (1, 2, 'bark_roof_slope_67'),
            (2, 3, 'bark_roof_slope_45'),
            (3, 4, 'bark_roof_slope_45'),
            (4, 5, 'bark_roof_slope_22'),
        ]
        cap_xs = (mid,)
        cap_y = wall_top + 5
    elif width == 13:
        layers = [
            (0, 1, 'bark_roof_slope_67'),
            (1, 2, 'bark_roof_slope_67'),
            (2, 3, 'bark_roof_slope_45'),
            (3, 4, 'bark_roof_slope_45'),
            (4, 5, 'bark_roof_slope_22'),
        ]
        cap_xs = (mid - 1, mid, mid + 1)
        cap_y = wall_top + 5
    else:
        raise ValueError(f'Unsupported arch width: {width}')

    for z in range(z0, z1 + 1):
        is_rib = (z == z0 or z == z1 or (z - z0) % 4 == 0)
        for off, dy, block_name in layers:
            y = wall_top + dy
            p.block(x0 + off, y, z, mod(block_name), {'facing': 'east'})
            p.block(x1 - off, y, z, mod(block_name), {'facing': 'west'})
            if is_rib and dy >= 2 and off >= 1:
                p.block(x0 + off, y - 1, z, mod('bent_wooden_beam'), {'facing': 'east'})
                p.block(x1 - off, y - 1, z, mod('bent_wooden_beam'), {'facing': 'west'})
        for cx in cap_xs:
            if z in smoke_zs and cx == mid:
                p.block(cx, cap_y, z, mod('wooden_lattice'), {'facing': 'north'})
            elif cx == mid:
                p.block(cx, cap_y, z, mod('bark_roof_cap'), {'axis': 'z'})
            else:
                p.block(cx, cap_y, z, mod('bark_roof'))

    # Rounded hood ends
    p.block(mid, wall_top + 2, z0 - 1, mod('bark_roof_end'), {'facing': 'north'})
    p.block(mid, wall_top + 2, z1 + 1, mod('bark_roof_end'), {'facing': 'south'})


def longhouse_floor(p, x0, x1, z0, z1):
    """Natural packed-mud and coarse-dirt floor with woven mats along the central corridor."""
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            mat = 'coarse_dirt' if (x + z) % 5 == 0 else 'packed_mud'
            p.block(x, 2, z, mat)
            p.box(x, 3, z, x, 8, z, 'air')
    mid = (x0 + x1) // 2
    for z in range(z0 + 2, z1 - 1):
        if z % 2 == 0:
            p.block(mid, 3, z, 'brown_carpet')


def family_bay(p, side_x, z, is_left, bed_job=None, resident_idx=0):
    """Reusable family sleeping platform, partition, storage basket and hanging maize."""
    inward = 1 if is_left else -1
    # Partition posts & woven bark divider
    p.block(side_x, 3, z - 2, mod('woven_bark_panel'))
    p.block(side_x, 4, z - 2, mod('woven_bark_panel'))
    # Raised sleeping platform (y=3 slab/planks shelf)
    p.block(side_x, 3, z - 1, 'spruce_planks')
    p.block(side_x, 3, z, 'spruce_planks')
    p.block(side_x, 3, z + 1, 'spruce_slab', {'type': 'top', 'waterlogged': 'false'})
    if bed_job is not None:
        # Place bed on the floor/platform with head at z-1, foot at z, resident spawning at z+1
        p.block(side_x, 3, z - 1, 'purple_bed', {'part': 'head', 'facing': 'north', 'occupied': 'false'})
        p.block(side_x, 3, z, 'purple_bed', {'part': 'foot', 'facing': 'north', 'occupied': 'false'})
        p.block(side_x, 3, z + 1, 'air')
        sex = ('male', 'female')[resident_idx % 2]
        entity = n.Compound({
            'id': n.String(f'mca:{sex}_villager'),
            'Age': n.Int(0),
            'AgeState': n.Int(5),
            'PersistenceRequired': n.Byte(1),
            'ForgeData': n.Compound({
                'tribes_structure_culture': n.String(f'{NS}:{CULTURE}'),
                'tribes_initial_job': n.String(f'minecraft:{bed_job}'),
            }),
        })
        p.entities.append(n.Compound({
            'pos': n.List[n.Double]([side_x + 0.5, 3.0, z + 1.5]),
            'blockPos': n.List[n.Int]([side_x, 3, z + 1]),
            'nbt': entity,
        }))
    else:
        p.block(side_x, 4, z, 'brown_carpet')
    # Storage basket & hanging maize
    p.block(side_x + inward, 3, z - 2, mod('woven_basket'))
    p.block(side_x, 5, z, mod('hanging_maize'))


def build_longhouse(size, width, length, hearths, bays):
    name = f'bark_longhouse_{size}'
    w = width + 2
    d = length + 4
    p = HaudenPiece(name, w, d)
    x0, x1 = 1, w - 2
    z0, z1 = 2, d - 3
    mid = (x0 + x1) // 2

    # Entrance path & ground
    p.box(mid - 1, 2, 0, mid + 1, 2, z0, 'dirt_path')
    longhouse_floor(p, x0, x1, z0, z1)

    # Side walls: bark_wall + slender bound_wooden_beam posts every 4 blocks
    for z in range(z0, z1 + 1):
        is_post = (z == z0 or z == z1 or (z - z0) % 4 == 0)
        for x in (x0, x1):
            if is_post:
                beam(p, x, 3, 5, z)
            else:
                p.box(x, 3, z, x, 5, z, mod('bark_wall'))

    # Front and rear gable walls (bark_wall + portal beams + entrances)
    for z_end in (z0, z1):
        for x in range(x0 + 1, x1):
            p.box(x, 3, z_end, x, 6, z_end, mod('bark_wall'))
        for x in range(x0 + 2, x1 - 1):
            p.box(x, 7, z_end, x, 7 + (width >= 9), z_end, mod('bark_wall'))
        if width >= 11:
            p.box(mid - 2, 9, z_end, mid + 2, 9, z_end, mod('bark_wall'))
        beam(p, mid - 1, 3, 6, z_end)
        beam(p, mid + 1, 3, 6, z_end)
        base.door(p, mid, z_end, 'dark_oak')
        p.block(mid, 5, z_end + (-1 if z_end == z0 else 1), mod('wooden_lattice'), {'facing': 'north' if z_end == z0 else 'south'})

    banner(p, mid - 1, 5, z0 - 1, 'north')
    banner(p, mid + 1, 5, z0 - 1, 'north')

    # Arched bark roof (no flat ceiling!)
    arched_roof(p, x0, x1, z0, z1, 5, smoke_zs=hearths)

    # Central hearths & warm wall torches
    for hz in hearths:
        hearth(p, mid, hz)
        p.block(x0 + 1, 5, hz, 'wall_torch', {'facing': 'east'})
        p.block(x1 - 1, 5, hz, 'wall_torch', {'facing': 'west'})

    # Family bays
    jobs = list(ROLES[name])
    job_idx = 0
    for bx, bz, is_left, has_bed in bays:
        job = jobs[job_idx] if has_bed and job_idx < len(jobs) else None
        if has_bed:
            job_idx += 1
        family_bay(p, bx, bz, is_left, bed_job=job, resident_idx=job_idx)

    p.save()


def build_council():
    p = HaudenPiece('arched_council_house', 15, 19)
    x0, x1, z0, z1 = 1, 13, 2, 16
    mid = 7
    p.box(mid - 1, 2, 0, mid + 1, 2, z0, 'dirt_path')
    longhouse_floor(p, x0, x1, z0, z1)

    # Side walls & slender posts
    for z in range(z0, z1 + 1):
        is_post = (z in (z0, 5, 9, 13, z1))
        for x in (x0, x1):
            if is_post:
                beam(p, x, 3, 5, z)
            else:
                p.box(x, 3, z, x, 5, z, mod('bark_wall'))

    # Open front portico (z0=2) with prominent pillars and wide 3-block entrance
    for x in (x0 + 1, x0 + 2, x1 - 2, x1 - 1):
        p.box(x, 3, z0, x, 5, z0, mod('wooden_lattice'), {'facing': 'north'})
    beam(p, mid - 2, 3, 6, z0)
    beam(p, mid + 2, 3, 6, z0)
    p.box(mid - 1, 3, z0, mid + 1, 5, z0, 'air')
    p.box(mid - 2, 6, z0, mid + 2, 6, z0, mod('bound_wooden_beam'), {'axis': 'x'})
    banner(p, mid - 2, 5, z0 - 1, 'north')
    banner(p, mid + 2, 5, z0 - 1, 'north')

    # Closed rear wall
    for x in range(x0 + 1, x1):
        p.box(x, 3, z1, x, 8, z1, mod('bark_wall'))
    p.box(mid - 2, 9, z1, mid + 2, 9, z1, mod('bark_wall'))

    arched_roof(p, x0, x1, z0, z1, 5, smoke_zs=(9,))

    # Central council fire
    hearth(p, mid, 9)

    # Semicircular / U-shaped council benches (no beds!)
    for z in range(6, 13):
        p.block(x0 + 2, 3, z, 'spruce_slab', {'type': 'bottom', 'waterlogged': 'false'})
        if z < 10:
            p.block(x1 - 2, 3, z, 'spruce_slab', {'type': 'bottom', 'waterlogged': 'false'})
    # Leadership dais at rear
    for x in range(mid - 2, mid + 3):
        p.block(x, 3, z1 - 2, 'spruce_planks')
    p.block(mid, 4, z1 - 2, 'purple_carpet')
    p.block(mid - 1, 4, z1 - 1, mod('wampum_rack'), {'facing': 'south'})
    p.block(mid + 1, 4, z1 - 1, mod('wampum_rack'), {'facing': 'south'})

    # Cultural record alcove (preserves lectern POI without medieval bookshelf look)
    p.block(11, 3, 12, mod('woven_basket'))
    p.block(11, 3, 13, 'crafting_table')
    p.block(12, 4, 13, mod('wampum_rack'), {'facing': 'west'})
    p.fixture(11, 3, 11, 'lectern', {'facing': 'west', 'has_book': 'false', 'powered': 'false'})
    p.block(x0 + 1, 5, 9, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})
    p.block(x1 - 1, 5, 9, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})
    p.save()


def build_granary():
    p = HaudenPiece('stilt_granary', 9, 11)
    # 6 independent stilts raising floor to y=5; y=3..4 remain completely open air!
    for x in (2, 6):
        for z in (3, 6, 9):
            beam(p, x, 3, 5, z)
    # Floor joists & raised woven bark chamber (y=5..7)
    p.box(2, 5, 3, 6, 5, 9, 'spruce_planks')
    p.box(2, 6, 3, 6, 7, 9, mod('woven_bark_panel'))
    p.box(3, 6, 4, 5, 7, 8, 'air')
    # Corner posts & small ventilation openings
    for x in (2, 6):
        for z in (3, 9):
            beam(p, x, 6, 7, z)
        p.block(x, 7, 6, mod('wooden_lattice'), {'facing': 'east' if x == 2 else 'west'})

    # Compact arched bark roof (y=8..9)
    for z in range(3, 10):
        p.block(2, 8, z, mod('bark_roof_slope_45'), {'facing': 'east'})
        p.block(6, 8, z, mod('bark_roof_slope_45'), {'facing': 'west'})
        p.block(3, 9, z, mod('bark_roof_slope_22'), {'facing': 'east'})
        p.block(5, 9, z, mod('bark_roof_slope_22'), {'facing': 'west'})
        p.block(4, 9, z, mod('bark_roof_cap'), {'axis': 'z'})

    # External access stair (z=0..2) up to elevated door at (4, 6, 3)
    p.block(4, 3, 0, 'spruce_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
    p.block(4, 4, 1, 'spruce_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
    p.block(4, 5, 2, 'spruce_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
    p.block(4, 5, 3, 'spruce_planks')
    base.door(p, 4, 3, 'dark_oak', y=6)

    # Interior chests, baskets, and hanging maize
    p.block(3, 6, 8, 'chest', {'facing': 'north', 'type': 'single', 'waterlogged': 'false'},
            n.Compound({'id': n.String('minecraft:chest')}))
    p.block(5, 6, 8, 'chest', {'facing': 'north', 'type': 'single', 'waterlogged': 'false'},
            n.Compound({'id': n.String('minecraft:chest')}))
    p.block(3, 6, 6, mod('woven_basket'))
    p.block(5, 6, 6, mod('woven_basket'))
    p.block(4, 8, 5, mod('hanging_maize'))
    p.block(4, 8, 7, mod('hanging_maize'))
    p.save()


def build_workshop():
    p = HaudenPiece('open_workshop', 13, 11)
    x0, x1, z0, z1 = 1, 11, 2, 8
    mid = 6
    p.box(mid - 1, 2, 0, mid + 1, 2, z0, 'dirt_path')
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            p.block(x, 2, z, 'coarse_dirt' if (x + z) % 3 == 0 else 'packed_mud')
            p.box(x, 3, z, x, 8, z, 'air')

    # 6 slender structural posts (open sides!)
    for x in (x0, mid, x1):
        for z in (z0, z1):
            beam(p, x, 3, 5, z)
    # Longitudinal purlins
    for x in range(x0, x1 + 1):
        p.block(x, 5, z0, mod('bound_wooden_beam'), {'axis': 'x'})
        p.block(x, 5, z1, mod('bound_wooden_beam'), {'axis': 'x'})

    # Arched bark roof over the open pavilion (transverse or longitudinal)
    for z in range(z0, z1 + 1):
        p.block(x0, 6, z, mod('bark_roof_slope_45'), {'facing': 'east'})
        p.block(x1, 6, z, mod('bark_roof_slope_45'), {'facing': 'west'})
        p.block(x0 + 1, 7, z, mod('bark_roof_slope_22'), {'facing': 'east'})
        p.block(x1 - 1, 7, z, mod('bark_roof_slope_22'), {'facing': 'west'})
        for x in range(x0 + 2, x1 - 1):
            p.block(x, 7, z, mod('bark_roof_cap') if x == mid else mod('bark_roof'), {'axis': 'z'} if x == mid else None)

    # Drying racks & functional workstations
    p.block(2, 3, 4, 'fletching_table')
    p.block(2, 3, 6, 'fletching_table')
    p.block(4, 3, 7, 'crafting_table')
    p.block(8, 3, 7, 'loom')
    p.block(10, 3, 5, 'grindstone', {'face': 'floor', 'facing': 'west'})
    p.block(3, 3, 3, mod('woven_basket'))
    p.block(9, 3, 3, mod('woven_basket'))
    p.block(10, 3, 7, 'barrel', {'facing': 'north', 'open': 'false'}, n.Compound({'id': n.String('minecraft:barrel')}))
    # Hide/fiber drying rack
    p.box(5, 3, 7, 7, 4, 7, mod('wooden_lattice'), {'facing': 'north'})
    p.block(6, 5, 5, mod('hanging_maize'))
    hearth(p, mid, 4)
    p.block(x0, 5, 5, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})
    p.block(x1, 5, 5, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})
    p.save()


def build_plaza():
    p = HaudenPiece('ceremonial_plaza', 15, 15)
    mid = 7
    for x in range(15):
        for z in range(15):
            dist = ((x - mid) ** 2 + (z - mid) ** 2) ** 0.5
            if dist <= 6.5:
                p.block(x, 2, z, 'coarse_dirt' if (x + z) % 4 == 0 else 'packed_mud')
            else:
                p.block(x, 2, z, 'grass_block')
            p.box(x, 3, z, x, 8, z, 'air')

    # Central stone-ringed fire
    hearth(p, mid, mid)

    # Ring of wooden benches at radius ~3
    for bx, bz in ((mid - 3, mid), (mid + 3, mid), (mid, mid - 3), (mid, mid + 3)):
        p.block(bx, 3, bz, 'spruce_slab', {'type': 'bottom', 'waterlogged': 'false'})
    for bx, bz in ((mid - 2, mid - 2), (mid + 2, mid - 2), (mid - 2, mid + 2), (mid + 2, mid + 2)):
        p.block(bx, 3, bz, 'spruce_slab', {'type': 'bottom', 'waterlogged': 'false'})

    # 4 corner ceremonial posts with warm lanterns & subtle faction banners
    for cx, cz, face in ((2, 2, 'south'), (12, 2, 'south'), (2, 12, 'north'), (12, 12, 'north')):
        beam(p, cx, 3, 6, cz)
        p.block(cx, 7, cz, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})
        banner(p, cx, 5, cz + (1 if face == 'south' else -1), face)

    # Low perimeter greenery (never blocking center or paths)
    for fx, fz in ((1, 5), (1, 9), (13, 5), (13, 9), (5, 1), (9, 1), (5, 13), (9, 13)):
        p.block(fx, 3, fz, 'fern')
    p.save()


def build_palisade_gate():
    p = HaudenPiece('palisade_gate', 17, 9)
    for x in range(17):
        for z in range(9):
            p.block(x, 2, z, 'dirt_path' if 6 <= x <= 10 else 'coarse_dirt')
            p.box(x, 3, z, x, 11, z, 'air')

    # Outer palisade wings (x=0..1 and x=15..16)
    for x in (0, 1, 15, 16):
        h = 4 + (x % 2)
        for y in range(3, 3 + h):
            p.block(x, y, 4, mod('palisade_log'))
        p.block(x, 3 + h, 4, mod('palisade_spike'))
        p.block(x, 5, 3, mod('palisade_brace'), {'facing': 'south'})

    # Two compact lateral watchtowers (x=2..5 and x=11..14, z=2..6)
    for tx0 in (2, 11):
        for x in (tx0, tx0 + 3):
            for z in (2, 6):
                beam(p, x, 3, 8, z)
        p.box(tx0, 6, 2, tx0 + 3, 6, 6, 'spruce_planks')
        # Parapet lattice & observation platform
        for x in range(tx0, tx0 + 4):
            p.block(x, 7, 2, mod('wooden_lattice'), {'facing': 'north'})
            p.block(x, 7, 6, mod('wooden_lattice'), {'facing': 'south'})
        # Ladder access on inner face
        for y in range(3, 7):
            p.block(tx0 + 1, y, 3, 'ladder', {'facing': 'south', 'waterlogged': 'false'})
        # Compact arched bark roof
        for z in range(2, 7):
            p.block(tx0, 9, z, mod('bark_roof_slope_45'), {'facing': 'east'})
            p.block(tx0 + 3, 9, z, mod('bark_roof_slope_45'), {'facing': 'west'})
            p.block(tx0 + 1, 9, z, mod('bark_roof_cap'), {'axis': 'z'})
            p.block(tx0 + 2, 9, z, mod('bark_roof_cap'), {'axis': 'z'})
        p.block(tx0 + 1, 5, 7, 'wall_torch', {'facing': 'south'})
        banner(p, tx0 + 2, 5, 7, 'south')

    # Central 5-block wide fortified gateway (x=6..10)
    p.box(6, 7, 3, 10, 7, 5, 'spruce_planks')
    for x in range(6, 11):
        p.block(x, 8, 3, mod('wooden_lattice'), {'facing': 'north'})
        p.block(x, 8, 5, mod('wooden_lattice'), {'facing': 'south'})
        if x in (7, 8, 9):
            p.block(x, 3, 4, mod('palisade_gate'), {'facing': 'south', 'open': 'true', 'in_wall': 'false', 'powered': 'false'})
        else:
            beam(p, x, 3, 6, 4)
    p.save()


def build_three_sisters():
    p = HaudenPiece('three_sisters_field', 15, 15)
    for x in range(15):
        for z in range(15):
            p.block(x, 2, z, 'grass_block')
            p.box(x, 3, z, x, 6, z, 'air')

    # Organic Three Sisters mounds (maize + beans + squash) with concealed water hydration
    mounds = [(4, 5), (10, 5), (4, 10), (10, 10), (7, 8)]
    for mx, mz in mounds:
        p.block(mx, 2, mz, 'water', {'level': '0'})
        p.block(mx, 3, mz, 'moss_carpet')
        for dx in range(-2, 3):
            for dz in range(-2, 3):
                if dx == 0 and dz == 0:
                    continue
                if abs(dx) + abs(dz) <= 3:
                    px, pz = mx + dx, mz + dz
                    p.block(px, 2, pz, 'farmland', {'moisture': '7'})
                    if (px + pz) % 5 == 0:
                        p.block(px, 3, pz, 'pumpkin')
                    elif (px + pz) % 2 == 0:
                        p.block(px, 3, pz, 'wheat', {'age': '7'})
                    else:
                        p.block(px, 3, pz, 'beetroots', {'age': '3'})

    # Narrow internal dirt paths
    for z in range(15):
        p.block(7, 2, z, 'dirt_path')
    for x in range(15):
        p.block(x, 2, 2, 'dirt_path')

    # 4 composters + harvest baskets + maize drying rack
    for cx in (2, 5, 9, 12):
        p.block(cx, 3, 1, 'composter', {'level': '2'})
    p.block(3, 3, 2, mod('woven_basket'))
    p.block(11, 3, 2, mod('woven_basket'))
    p.save()


if __name__ == '__main__':
    build_longhouse('small', 7, 13, (8,), [
        (2, 8, True, True),
        (6, 8, False, False),
    ])
    build_longhouse('medium', 9, 23, (9, 17), [
        (2, 8, True, True),
        (8, 8, False, False),
        (2, 16, True, False),
        (8, 16, False, True),
    ])
    build_longhouse('large', 11, 31, (9, 17, 25), [
        (2, 8, True, True),
        (10, 8, False, True),
        (2, 16, True, True),
        (10, 16, False, False),
        (2, 24, True, False),
        (10, 24, False, True),
    ])
    build_council()
    build_granary()
    build_workshop()
    build_plaza()
    build_palisade_gate()
    build_three_sisters()

    base.write_json(base.ROOT / 'docs/villages-1700-haudenosaunee.json', {
        'templates': base.MANIFEST,
        'workplaces': WORKPLACES,
        'roles': ROLES,
    })
    print(f'Haudenosaunee rev17: {len(base.MANIFEST)} rebuilt templates generated.')
