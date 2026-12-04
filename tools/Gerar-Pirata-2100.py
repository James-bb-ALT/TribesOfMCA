"""Generate rebuilt Pirate (rev21) Caribbean colonial structures, coastal fort, harbor buildings and 3D sailing vessels."""
from importlib.util import module_from_spec, spec_from_file_location
from pathlib import Path
import gzip
import hashlib
import io
import json
import math

spec = spec_from_file_location('vilas700', Path(__file__).with_name('Gerar-Vilas-700.py'))
base = module_from_spec(spec)
spec.loader.exec_module(base)
n = base.n

CULTURE = 'pirates'
NS = base.NS


class PiratePiece(base.Piece):
    def __init__(self, name, width, length):
        super().__init__(CULTURE, f'rev21_{name}', width, length)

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


def banner(p, x, y, z, facing='south'):
    patterns = n.List[n.Compound]([
        n.Compound({'Pattern': n.String('mc'), 'Color': n.Int(0)}),
        n.Compound({'Pattern': n.String('bs'), 'Color': n.Int(0)}),
    ])
    p.block(x, y, z, 'black_wall_banner', {'facing': facing}, n.Compound({
        'id': n.String('minecraft:banner'), 'Patterns': patterns,
    }))


def plinth(p, x0, x1, z0, z1, top_y=2, floor_block='oak_planks', base_block='colonial_stone_base'):
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            p.block(x, 0, z, mod(base_block))
            if x in (x0, x1) or z in (z0, z1):
                for y in range(1, top_y + 1):
                    p.block(x, y, z, mod(base_block))
            else:
                p.block(x, 1, z, 'cobblestone')
                p.block(x, 2, z, floor_block)


def colonial_walls(p, x0, x1, z0, z1, y0, y1, wall_block='white_plaster_wall', quoin_block='colonial_brick_wall'):
    for x in range(x0, x1 + 1):
        for z in (z0, z1):
            for y in range(y0, y1 + 1):
                is_corner = x in (x0, x1)
                if is_corner:
                    p.block(x, y, z, mod(quoin_block))
                elif y == y1:
                    p.block(x, y, z, mod('colonial_cornice'), {'facing': 'north' if z == z0 else 'south'})
                else:
                    p.block(x, y, z, mod(wall_block))
    for z in range(z0 + 1, z1):
        for x in (x0, x1):
            for y in range(y0, y1 + 1):
                if y == y1:
                    p.block(x, y, z, mod('colonial_cornice'), {'facing': 'west' if x == x0 else 'east'})
                else:
                    p.block(x, y, z, mod(wall_block))


def clay_roof(p, x0, x1, z0, z1, wall_top, hipped=True):
    """Build a sealed Caribbean terracotta clay-tile pitched or hipped roof."""
    mid = (x0 + x1) // 2
    half_x = (x1 - x0) // 2
    half_z = (z1 - z0) // 2
    steps = min(half_x, half_z) if hipped else half_x
    # Seal wall-top collar & overhang eaves
    for x in range(x0, x1 + 1):
        for z in (z0, z1):
            p.block(x, wall_top, z, mod('clay_roof_tile'))
    for z in range(z0 + 1, z1):
        for x in (x0, x1):
            p.block(x, wall_top, z, mod('clay_roof_tile'))
    for z in range(z0 - 1, z1 + 2):
        p.block(x0 - 1, wall_top, z, mod('clay_roof_eave'), {'facing': 'west'})
        p.block(x1 + 1, wall_top, z, mod('clay_roof_eave'), {'facing': 'east'})
    for x in range(x0, x1 + 1):
        p.block(x, wall_top, z0 - 1, mod('clay_roof_eave'), {'facing': 'north'})
        p.block(x, wall_top, z1 + 1, mod('clay_roof_eave'), {'facing': 'south'})
    for step in range(steps):
        ry = wall_top + 1 + step
        lx, rx = x0 + step, x1 - step
        lz, rz = (z0 + step, z1 - step) if hipped else (z0 - 1, z1 + 1)
        for z in range(lz, rz + 1):
            p.block(lx, ry, z, mod('clay_roof_tile_stairs'), {'facing': 'east', 'half': 'bottom', 'shape': 'straight'})
            p.block(rx, ry, z, mod('clay_roof_tile_stairs'), {'facing': 'west', 'half': 'bottom', 'shape': 'straight'})
        if hipped:
            for x in range(lx + 1, rx):
                p.block(x, ry, lz, mod('clay_roof_tile_stairs'), {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
                p.block(x, ry, rz, mod('clay_roof_tile_stairs'), {'facing': 'north', 'half': 'bottom', 'shape': 'straight'})
            p.block(lx, ry, lz, mod('clay_roof_corner'), {'facing': 'east', 'half': 'bottom', 'shape': 'outer_right'})
            p.block(rx, ry, lz, mod('clay_roof_corner'), {'facing': 'south', 'half': 'bottom', 'shape': 'outer_right'})
            p.block(lx, ry, rz, mod('clay_roof_corner'), {'facing': 'north', 'half': 'bottom', 'shape': 'outer_right'})
            p.block(rx, ry, rz, mod('clay_roof_corner'), {'facing': 'west', 'half': 'bottom', 'shape': 'outer_right'})
        else:
            for z in (z0, z1):
                for gx in range(lx + 1, rx):
                    p.block(gx, ry, z, mod('white_plaster_wall'))
    # Cap ridge flush across the top
    cap_y = wall_top + steps + 1
    if hipped:
        for x in range(x0 + steps, x1 - steps + 1):
            for z in range(z0 + steps, z1 - steps + 1):
                p.block(x, cap_y, z, mod('clay_roof_ridge'), {'type': 'bottom', 'waterlogged': 'false'})
    else:
        for z in range(z0 - 1, z1 + 2):
            p.block(mid, cap_y, z, mod('clay_roof_ridge'), {'type': 'bottom', 'waterlogged': 'false'})


def windows_and_door(p, x0, x1, z0, z1, door_x, y=3, front_z=None):
    fz = front_z if front_z is not None else z1
    base.door(p, door_x, fz, 'oak', y=y)
    p.block(door_x, y + 2, fz, mod('colonial_door_frame'), {'facing': 'south'})
    p.block(door_x - 1, y + 1, fz, mod('colonial_wall_lantern'), {'facing': 'south'})
    p.block(door_x + 1, y + 1, fz, mod('colonial_wall_lantern'), {'facing': 'south'})
    for wx in (x0 + 2, x1 - 2):
        if abs(wx - door_x) >= 2:
            p.block(wx, y + 1, fz, mod('wooden_shutters'), {'facing': 'south'})
            p.block(wx, y + 1, z0, mod('wooden_shutters'), {'facing': 'north'})


def build_house_small():
    p = PiratePiece('house_small', 11, 11)
    bx0, bx1, bz0, bz1 = 2, 8, 2, 8
    mid = 5
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    colonial_walls(p, bx0, bx1, bz0, bz1, 3, 5)
    windows_and_door(p, bx0, bx1, bz0, bz1, mid, y=3)
    # Small front awning porch
    for x in range(mid - 1, mid + 2):
        p.block(x, 5, bz1 + 1, mod('fabric_awning'), {'facing': 'south'})
    for x in (bx0, bx1):
        for y in (0, 1, 2):
            p.block(x, y, bz1 + 1, mod('colonial_stone_base'))
    p.block(bx0, 3, bz1 + 1, mod('cargo_barrel'))
    p.block(bx1, 3, bz1 + 1, 'flower_pot')
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=6, hipped=True)
    # Interior
    p.block(bx0 + 1, 3, bz0 + 1, mod('tavern_table'))
    p.block(bx0 + 2, 3, bz0 + 1, mod('tavern_bench'), {'facing': 'west'})
    p.block(bx1 - 1, 3, bz0 + 1, 'chest', {'facing': 'south'})
    p.bed_and_resident(bx1 - 1, bz0 + 3, 0, y=3, initial_job='minecraft:fisherman', bed_color='red')
    base.lamp(p, mid, 5, mid, hanging=True)
    p.connector(mid, 2, 10, 'south')
    p.save()


def build_house_medium():
    p = PiratePiece('house_medium', 15, 13)
    bx0, bx1, bz0, bz1 = 2, 12, 2, 10
    mid = 7
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    colonial_walls(p, bx0, bx1, bz0, bz1, 3, 6, wall_block='white_plaster_wall')
    # Second floor slab & walls
    for x in range(bx0 + 1, bx1):
        for z in range(bz0 + 1, bz1):
            p.block(x, 6, z, 'oak_planks')
    colonial_walls(p, bx0, bx1, bz0, bz1, 7, 9, wall_block='weathered_plaster_wall')
    windows_and_door(p, bx0, bx1, bz0, bz1, mid, y=3)
    # Upper colonial balcony on south facade
    for x in range(bx0 + 2, bx1 - 1):
        p.block(x, 6, bz1 + 1, mod('colonial_balcony'), {'facing': 'south'})
    p.block(mid, 7, bz1, 'air')
    p.block(mid, 8, bz1, 'air')
    base.door(p, mid, bz1, 'oak', y=7)
    for wx in (bx0 + 2, bx1 - 2):
        p.block(wx, 8, bz1, mod('wooden_shutters'), {'facing': 'south'})
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=10, hipped=True)
    # Interior stairs & rooms
    for i in range(4):
        p.block(bx0 + 1, 3 + i, bz0 + 2 + i, 'oak_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
        p.block(bx0 + 1, 6, bz0 + 2 + i, 'air')
    p.block(bx1 - 1, 3, bz0 + 1, mod('tavern_table'))
    p.block(bx1 - 2, 3, bz0 + 1, mod('tavern_bench'), {'facing': 'east'})
    p.block(bx0 + 1, 3, bz1 - 1, mod('cargo_barrel'))
    p.block(bx1 - 1, 7, bz0 + 1, 'chest', {'facing': 'south'})
    p.bed_and_resident(bx0 + 3, bz0 + 3, 0, y=7, initial_job='minecraft:shepherd', bed_color='blue')
    p.bed_and_resident(bx1 - 2, bz0 + 3, 1, y=7, initial_job='minecraft:shepherd', bed_color='blue')
    base.lamp(p, mid, 5, mid, hanging=True)
    base.lamp(p, mid, 9, mid, hanging=True)
    p.connector(mid, 2, 12, 'south')
    p.save()


def build_house_large():
    p = PiratePiece('house_large', 19, 17)
    bx0, bx1, bz0, bz1 = 2, 16, 2, 14
    mid = 9
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    # Front ground-floor arcade loggia at z=bz1
    colonial_walls(p, bx0, bx1, bz0, bz1 - 2, 3, 6, wall_block='white_plaster_wall')
    for x in range(bx0, bx1 + 1, 2):
        p.block(x, 3, bz1, mod('colonial_wooden_column'))
        p.block(x, 4, bz1, mod('colonial_wooden_column'))
        p.block(x, 5, bz1, mod('colonial_arcade'), {'facing': 'south'})
    for x in range(bx0 + 1, bx1):
        p.block(x, 6, bz1 - 1, 'oak_planks')
        p.block(x, 6, bz1, 'oak_planks')
    windows_and_door(p, bx0, bx1, bz0, bz1 - 2, mid, y=3, front_z=bz1 - 2)
    # Second floor
    for x in range(bx0 + 1, bx1):
        for z in range(bz0 + 1, bz1 - 2):
            p.block(x, 6, z, 'oak_planks')
    colonial_walls(p, bx0, bx1, bz0, bz1 - 2, 7, 10, wall_block='weathered_plaster_wall')
    for x in range(bx0 + 1, bx1):
        p.block(x, 7, bz1, mod('colonial_railing'), {'facing': 'south'})
    base.door(p, mid, bz1 - 2, 'oak', y=7)
    for wx in (bx0 + 3, bx1 - 3):
        p.block(wx, 8, bz1 - 2, mod('wooden_shutters'), {'facing': 'south'})
        p.block(wx, 8, bz0, mod('wooden_shutters'), {'facing': 'north'})
    clay_roof(p, bx0, bx1, bz0, bz1 - 2, wall_top=11, hipped=True)
    # Stairs + interior
    for i in range(4):
        p.block(bx0 + 1, 3 + i, bz0 + 2 + i, 'oak_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
        p.block(bx0 + 1, 6, bz0 + 2 + i, 'air')
    p.block(mid, 3, bz0 + 3, mod('tavern_table'))
    p.block(mid - 1, 3, bz0 + 3, mod('tavern_bench'), {'facing': 'east'})
    p.block(mid + 1, 3, bz0 + 3, mod('tavern_bench'), {'facing': 'west'})
    p.block(bx1 - 1, 3, bz0 + 1, 'chest', {'facing': 'south'})
    p.block(bx1 - 2, 3, bz0 + 1, mod('cargo_barrel'))
    for idx, (bx, bz, job) in enumerate((
        (bx0 + 3, bz0 + 3, 'butcher'),
        (bx1 - 3, bz0 + 3, 'butcher'),
        (bx0 + 3, bz0 + 7, 'fisherman'),
        (bx1 - 3, bz0 + 7, 'fisherman'),
    )):
        p.bed_and_resident(bx, bz, idx, y=7, initial_job=f'minecraft:{job}', bed_color='red')
    base.lamp(p, mid, 5, bz0 + 5, hanging=True)
    base.lamp(p, mid, 9, bz0 + 5, hanging=True)
    p.connector(mid, 2, 16, 'south')
    p.save()


def build_captains_tavern():
    p = PiratePiece('captains_tavern', 19, 17)
    bx0, bx1, bz0, bz1 = 2, 16, 2, 13
    mid = 9
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    colonial_walls(p, bx0, bx1, bz0, bz1, 3, 6, wall_block='white_plaster_wall')
    for x in range(bx0 + 1, bx1):
        for z in range(bz0 + 1, bz1):
            p.block(x, 6, z, 'oak_planks')
    colonial_walls(p, bx0, bx1, bz0, bz1, 7, 10, wall_block='weathered_plaster_wall')
    windows_and_door(p, bx0, bx1, bz0, bz1, mid, y=3)
    # Outdoor tavern patio with awnings, tables & barrels
    for x in range(bx0 + 1, bx1):
        for z in (bz1 + 1, bz1 + 2):
            for y in (0, 1, 2):
                p.block(x, y, z, mod('colonial_stone_base'))
    for x in (bx0 + 2, bx0 + 3, bx1 - 3, bx1 - 2):
        p.block(x, 5, bz1 + 1, mod('fabric_awning'), {'facing': 'south'})
        p.block(x, 3, bz1 + 2, mod('tavern_table') if x % 2 == 0 else mod('tavern_bench'), {'facing': 'north'})
    p.block(bx0 + 1, 3, bz1 + 1, mod('cargo_barrel'))
    p.block(bx1 - 1, 3, bz1 + 1, mod('cargo_barrel'))
    banner(p, mid, 7, bz1 + 1, 'south')
    # Upper balcony
    for x in range(bx0 + 2, bx1 - 1):
        p.block(x, 6, bz1 + 1, mod('colonial_balcony'), {'facing': 'south'})
    base.door(p, mid, bz1, 'oak', y=7)
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=11, hipped=True)
    # Interior: counter, bottle shelves, 2 smokers (preserved POI!), tables & stairs
    for cx in range(bx0 + 3, bx0 + 7):
        p.block(cx, 3, bz0 + 3, mod('tavern_counter'), {'facing': 'south'})
    p.block(bx0 + 3, 4, bz0 + 1, mod('bottle_shelf'), {'facing': 'south'})
    p.block(bx0 + 5, 4, bz0 + 1, mod('bottle_shelf'), {'facing': 'south'})
    p.fixture(bx0 + 1, 3, bz0 + 1, 'smoker', {'facing': 'south', 'lit': 'true'})
    p.fixture(bx0 + 2, 3, bz0 + 1, 'smoker', {'facing': 'south', 'lit': 'true'})
    for tz in (bz0 + 5, bz0 + 8):
        p.block(bx1 - 3, 3, tz, mod('tavern_table'))
        p.block(bx1 - 4, 3, tz, mod('tavern_bench'), {'facing': 'east'})
        p.block(bx1 - 2, 3, tz, mod('tavern_bench'), {'facing': 'west'})
    for i in range(4):
        p.block(bx1 - 1, 3 + i, bz0 + 2 + i, 'oak_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
        p.block(bx1 - 1, 6, bz0 + 2 + i, 'air')
    p.block(bx0 + 2, 7, bz0 + 2, 'red_bed', {'part': 'head', 'facing': 'north', 'occupied': 'false'})
    p.block(bx0 + 2, 7, bz0 + 3, 'red_bed', {'part': 'foot', 'facing': 'north', 'occupied': 'false'})
    p.block(bx0 + 5, 7, bz0 + 2, 'chest', {'facing': 'south'})
    base.lamp(p, mid, 5, mid, hanging=True)
    base.lamp(p, mid, 9, mid, hanging=True)
    p.connector(mid, 2, 16, 'south')
    p.save()


def build_cargo_warehouse():
    p = PiratePiece('cargo_warehouse', 21, 15)
    bx0, bx1, bz0, bz1 = 2, 18, 2, 12
    mid = 10
    plinth(p, bx0, bx1, bz0, bz1, top_y=2, floor_block='oak_planks')
    for x in range(bx0, bx1 + 1):
        for z in (bz0, bz1):
            for y in range(3, 7):
                if abs(x - mid) <= 1 and z == bz1 and y <= 5:
                    continue
                p.block(x, y, z, mod('dock_planks') if x % 4 != 0 else 'dark_oak_log', {'axis': 'y'} if x % 4 == 0 and not (abs(x - mid) <= 1 and z == bz1 and y <= 5) else None)
    for z in range(bz0 + 1, bz1):
        for x in (bx0, bx1):
            for y in range(3, 7):
                p.block(x, y, z, mod('dock_planks') if z % 3 != 0 else 'dark_oak_log', {'axis': 'y'} if z % 3 == 0 else None)
    # External harbor crane & loading goods on south quay side
    for x in (mid - 3, mid + 3, mid + 4):
        for z in (bz1 + 1, bz1 + 2):
            for y in (0, 1, 2):
                p.block(x, y, z, mod('colonial_stone_base'))
    p.block(mid - 3, 3, bz1 + 1, mod('harbor_crane'), {'facing': 'south'})
    p.block(mid - 3, 4, bz1 + 1, mod('harbor_crane'), {'facing': 'south'})
    p.block(mid - 3, 3, bz1 + 2, mod('cargo_net'), {'facing': 'south'})
    p.block(mid + 3, 3, bz1 + 1, mod('wooden_crate'))
    p.block(mid + 4, 3, bz1 + 1, mod('cargo_barrel'))
    p.block(mid + 4, 4, bz1 + 1, mod('rope_coil'))
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=7, hipped=False)
    # 3 barrel workplaces (preserved POI!) + interior crates
    for bx in (5, 7, 9):
        p.fixture(bx, 3, bz0 + 1, 'barrel', {'facing': 'south', 'open': 'false'})
    for cx in (12, 14, 16):
        p.block(cx, 3, bz0 + 1, mod('wooden_crate'))
        p.block(cx, 4, bz0 + 1, mod('wooden_crate'))
    p.block(bx0 + 1, 3, bz0 + 4, mod('cargo_net'), {'facing': 'east'})
    p.block(bx0 + 1, 3, bz0 + 5, mod('wooden_crate'))
    p.block(bx0 + 1, 4, bz0 + 5, mod('cargo_barrel'))
    p.block(bx1 - 1, 3, bz0 + 4, mod('cargo_barrel'))
    p.block(bx1 - 1, 3, bz0 + 5, mod('navigation_table'), {'facing': 'west'})
    base.lamp(p, mid, 6, mid - 2, hanging=True)
    base.lamp(p, bx0 + 3, 6, bz0 + 3, hanging=True)
    base.lamp(p, bx1 - 3, 6, bz0 + 3, hanging=True)
    p.connector(mid, 2, 14, 'south')
    p.save()


def build_sailmakers_loft():
    p = PiratePiece('sailmakers_loft', 15, 11)
    bx0, bx1, bz0, bz1 = 2, 12, 2, 8
    mid = 7
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    for x in (bx0, mid, bx1):
        for z in (bz0, bz1):
            for y in range(3, 6):
                p.block(x, y, z, mod('colonial_wooden_column'))
    for x in range(bx0 + 1, bx1):
        for y in range(3, 6):
            p.block(x, y, bz0, mod('white_plaster_wall'))
    for x in range(bx0 + 1, bx1):
        p.block(x, 5, bz1 + 1, mod('fabric_awning'), {'facing': 'south'})
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=6, hipped=True)
    # 2 loom workplaces (preserved POI!) + sailcloth & ropes
    p.block(bx0 + 2, 3, bz0 + 1, 'loom', {'facing': 'south'})
    p.block(bx1 - 2, 3, bz0 + 1, 'loom', {'facing': 'south'})
    p.block(mid, 3, bz0 + 2, mod('tavern_table'))
    p.block(bx0 + 1, 3, bz0 + 3, mod('rope_coil'))
    p.block(bx1 - 1, 3, bz0 + 3, mod('cargo_barrel'))
    p.block(bx0 + 1, 3, bz0 + 5, mod('wooden_crate'))
    p.block(bx1 - 1, 3, bz0 + 5, mod('cargo_net'), {'facing': 'west'})
    base.lamp(p, mid, 5, 5, hanging=True)
    p.connector(mid, 2, 10, 'south')
    p.save()


def build_covered_shipyard():
    p = PiratePiece('covered_shipyard', 23, 13)
    bx0, bx1, bz0, bz1 = 2, 20, 2, 10
    mid_z = 6
    for x in range(bx0, bx1 + 1):
        for z in range(bz0, bz1 + 1):
            p.block(x, 0, z, mod('colonial_stone_base'))
            p.block(x, 1, z, 'cobblestone')
            p.block(x, 2, z, mod('dock_planks'))
    for x in range(bx0, bx1 + 1, 4):
        for z in (bz0, bz1):
            for y in range(3, 7):
                p.block(x, y, z, mod('dock_support_pillar'))
            p.block(x, 5, z + (1 if z == bz0 else -1), mod('dock_cross_brace'), {'facing': 'south' if z == bz0 else 'north'})
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=7, hipped=False)
    # Hull under construction along X axis (x=5..17)
    for x in range(5, 18):
        p.block(x, 3, mid_z, 'dark_oak_planks')
        if 7 <= x <= 15:
            p.block(x, 3, mid_z - 1, 'oak_stairs', {'facing': 'south', 'half': 'top', 'shape': 'straight'})
            p.block(x, 3, mid_z + 1, 'oak_stairs', {'facing': 'north', 'half': 'top', 'shape': 'straight'})
    p.block(bx0 + 1, 3, bz0 + 1, 'crafting_table')
    p.block(bx0 + 2, 3, bz0 + 1, mod('rope_coil'))
    p.block(bx1 - 1, 3, bz0 + 1, mod('harbor_crane'), {'facing': 'west'})
    base.lamp(p, 11, 6, mid_z, hanging=True)
    p.connector(11, 2, 12, 'south')
    p.save()


def build_coastal_fort():
    p = PiratePiece('coastal_fort', 25, 25)
    bx0, bx1, bz0, bz1 = 2, 22, 2, 22
    mid = 12
    for x in range(bx0, bx1 + 1):
        for z in range(bz0, bz1 + 1):
            p.block(x, 0, z, mod('coastal_fort_stone'))
            p.block(x, 1, z, mod('coastal_fort_stone'))
            p.block(x, 2, z, 'cobblestone')
    # Thick outer stone walls + 4 corner bastions
    for x in range(bx0, bx1 + 1):
        for z in range(bz0, bz1 + 1):
            on_edge = x in (bx0, bx0 + 1, bx1 - 1, bx1) or z in (bz0, bz0 + 1, bz1 - 1, bz1)
            in_bastion = (x <= bx0 + 3 or x >= bx1 - 3) and (z <= bz0 + 3 or z >= bz1 - 3)
            if on_edge or in_bastion:
                for y in range(3, 9):
                    p.block(x, y, z, mod('coastal_fort_stone'))
                if x in (bx0, bx1) or z in (bz0, bz1):
                    if (x + z) % 3 == 0:
                        p.block(x, 9, z, mod('fort_embrasure'), {'facing': 'north' if z == bz0 else ('south' if z == bz1 else ('west' if x == bx0 else 'east'))})
                    else:
                        p.block(x, 9, z, mod('fort_parapet'), {'facing': 'north' if z == bz0 else ('south' if z == bz1 else ('west' if x == bx0 else 'east'))})
    # Cannons on seaward corners/walls
    p.block(mid - 4, 9, bz0 + 1, mod('fort_cannon_mount'), {'facing': 'north'})
    p.block(mid + 4, 9, bz0 + 1, mod('fort_cannon_mount'), {'facing': 'north'})
    p.block(bx0 + 1, 9, mid, mod('fort_cannon_mount'), {'facing': 'west'})
    p.block(bx1 - 1, 9, mid, mod('fort_cannon_mount'), {'facing': 'east'})
    # Fortified south gate
    for x in range(mid - 1, mid + 2):
        for y in range(3, 7):
            p.block(x, y, bz1, 'air')
            p.block(x, y, bz1 - 1, 'air')
    p.block(mid, 7, bz1, mod('colonial_door_frame'), {'facing': 'south'})
    banner(p, mid - 2, 7, bz1 + 1, 'south')
    banner(p, mid + 2, 7, bz1 + 1, 'south')
    # Inner stairs to ramparts & courtyard barracks + command/supply shelter
    for i in range(6):
        p.block(bx0 + 3, 3 + i, bz0 + 5 + i, 'stone_brick_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
    # Covered garrison lean-to on east courtyard (x=17..20, z=6..15)
    for x in range(bx1 - 5, bx1 - 1):
        for z in range(bz0 + 4, bz0 + 13):
            p.block(x, 6, z, mod('dock_planks'))
    for z in (bz0 + 4, bz0 + 8, bz0 + 12):
        for y in range(3, 6):
            p.block(bx1 - 5, y, z, mod('colonial_wooden_column'))
    p.block(bx1 - 3, 3, bz0 + 5, 'red_bed', {'part': 'head', 'facing': 'north', 'occupied': 'false'})
    p.block(bx1 - 3, 3, bz0 + 6, 'red_bed', {'part': 'foot', 'facing': 'north', 'occupied': 'false'})
    p.block(bx1 - 3, 3, bz0 + 9, mod('navigation_table'), {'facing': 'west'})
    p.block(bx1 - 3, 3, bz0 + 11, mod('tavern_bench'), {'facing': 'north'})
    p.block(bx1 - 4, 4, bz0 + 8, mod('colonial_wall_lantern'), {'facing': 'west'})
    p.block(mid, 3, mid, mod('cargo_barrel'))
    p.block(mid + 1, 3, mid, mod('wooden_crate'))
    p.block(mid, 3, mid + 1, mod('rope_coil'))
    p.block(bx1 - 4, 3, bz0 + 4, 'chest', {'facing': 'west'})
    base.lamp(p, mid - 2, 6, bz1 + 1)
    base.lamp(p, mid + 2, 6, bz1 + 1)
    p.connector(mid, 2, 24, 'south')
    p.save()


def build_captains_residence():
    p = PiratePiece('captains_residence', 21, 17)
    bx0, bx1, bz0, bz1 = 2, 18, 2, 14
    mid = 10
    plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    colonial_walls(p, bx0, bx1, bz0, bz1 - 2, 3, 6, wall_block='white_plaster_wall')
    for x in range(bx0, bx1 + 1, 2):
        p.block(x, 3, bz1, mod('colonial_wooden_column'))
        p.block(x, 4, bz1, mod('colonial_wooden_column'))
        p.block(x, 5, bz1, mod('colonial_arcade'), {'facing': 'south'})
    for x in range(bx0 + 1, bx1):
        p.block(x, 6, bz1 - 1, 'oak_planks')
        p.block(x, 6, bz1, 'oak_planks')
    windows_and_door(p, bx0, bx1, bz0, bz1 - 2, mid, y=3, front_z=bz1 - 2)
    for x in range(bx0 + 1, bx1):
        for z in range(bz0 + 1, bz1 - 2):
            p.block(x, 6, z, 'oak_planks')
    colonial_walls(p, bx0, bx1, bz0, bz1 - 2, 7, 10, wall_block='white_plaster_wall')
    for x in range(bx0 + 1, bx1):
        p.block(x, 7, bz1, mod('colonial_railing'), {'facing': 'south'})
    base.door(p, mid, bz1 - 2, 'oak', y=7)
    clay_roof(p, bx0, bx1, bz0, bz1 - 2, wall_top=11, hipped=True)
    # Interior: navigation table, lectern, reception table, chest & captain bed
    p.block(mid, 3, bz0 + 3, mod('navigation_table'), {'facing': 'south'})
    p.fixture(mid - 2, 3, bz0 + 2, 'lectern', {'facing': 'south', 'has_book': 'true'})
    p.block(bx1 - 2, 3, bz0 + 2, 'chest', {'facing': 'south'})
    for i in range(4):
        p.block(bx0 + 1, 3 + i, bz0 + 2 + i, 'oak_stairs', {'facing': 'south', 'half': 'bottom', 'shape': 'straight'})
        p.block(bx0 + 1, 6, bz0 + 2 + i, 'air')
    p.block(mid, 7, bz0 + 2, 'red_bed', {'part': 'head', 'facing': 'north', 'occupied': 'false'})
    p.block(mid, 7, bz0 + 3, 'red_bed', {'part': 'foot', 'facing': 'north', 'occupied': 'false'})
    p.block(bx1 - 2, 7, bz0 + 2, mod('bottle_shelf'), {'facing': 'south'})
    banner(p, mid - 2, 9, bz1 - 1, 'south')
    banner(p, mid + 2, 9, bz1 - 1, 'south')
    base.lamp(p, mid, 5, bz0 + 5, hanging=True)
    base.lamp(p, mid, 9, bz0 + 5, hanging=True)
    p.connector(mid, 2, 16, 'south')
    p.save()


def build_signal_tower():
    p = PiratePiece('signal_tower', 9, 9)
    bx0, bx1, bz0, bz1 = 2, 6, 2, 6
    mid = 4
    plinth(p, bx0, bx1, bz0, bz1, top_y=4, floor_block='cobblestone', base_block='coastal_fort_stone')
    for x in (bx0, bx1):
        for z in (bz0, bz1):
            for y in range(5, 13):
                p.block(x, y, z, mod('colonial_wooden_column'))
    for x in range(bx0 - 1, bx1 + 2):
        for z in range(bz0 - 1, bz1 + 2):
            p.block(x, 10, z, mod('dock_planks'))
            if x in (bx0 - 1, bx1 + 1) or z in (bz0 - 1, bz1 + 1):
                p.block(x, 11, z, mod('colonial_railing'), {'facing': 'north' if z == bz0 - 1 else ('south' if z == bz1 + 1 else ('west' if x == bx0 - 1 else 'east'))})
    for y in range(3, 11):
        p.block(mid, y, bz0 + 1, 'ladder', {'facing': 'south', 'waterlogged': 'false'})
    p.block(mid, 10, bz0 + 1, 'air')
    p.block(mid, 11, mid, 'campfire', {'facing': 'north', 'lit': 'true', 'signal_fire': 'true', 'waterlogged': 'false'})
    clay_roof(p, bx0, bx1, bz0, bz1, wall_top=13, hipped=True)
    banner(p, mid, 4, bz1 + 1, 'south')
    base.lamp(p, bx0, 12, bz1 + 1)
    base.lamp(p, bx1, 12, bz1 + 1)
    p.connector(mid, 2, 8, 'south')
    p.save()


def build_harbor_square():
    p = PiratePiece('harbor_square', 17, 17)
    cx, cz = 8, 8
    for x in range(17):
        for z in range(17):
            p.block(x, 0, z, mod('colonial_stone_base'))
            p.block(x, 1, z, 'cobblestone')
            p.block(x, 2, z, 'stone_bricks' if (x + z) % 2 == 0 and 4 <= x <= 12 and 4 <= z <= 12 else 'packed_mud')
    # Central stone well/fountain
    for dx in (-1, 0, 1):
        for dz in (-1, 0, 1):
            p.block(cx + dx, 3, cz + dz, mod('colonial_stone_base') if (dx or dz) else 'water')
    # 2 market stalls with striped awnings
    for sx in (3, 12):
        p.block(sx, 3, 4, mod('wooden_crate'))
        p.block(sx + 1, 3, 4, mod('cargo_barrel'))
        p.block(sx, 5, 4, mod('fabric_awning'), {'facing': 'south'})
        p.block(sx + 1, 5, 4, mod('fabric_awning'), {'facing': 'south'})
    p.block(4, 3, 12, mod('tavern_table'))
    p.block(5, 3, 12, mod('tavern_bench'), {'facing': 'west'})
    p.block(12, 3, 12, mod('rope_coil'))
    p.block(13, 3, 12, mod('anchor_decoration'), {'facing': 'north'})
    base.lamp(p, 4, 4, 4)
    base.lamp(p, 12, 4, 4)
    base.lamp(p, 4, 4, 12)
    base.lamp(p, 12, 4, 12)
    p.connector(cx, 2, 16, 'south')
    p.save()


def build_vessel(name, width, length, masts):
    """Build a 3D curved-hull sailing vessel (sloop, brigantine, or galleon) floating at y=2."""
    p = PiratePiece(name, width, length)
    cx = width // 2
    half_w = width // 2 - 1
    for z in range(1, length - 1):
        t = (z - 1) / max(1, length - 3)
        # Taper bow (z near 1) and stern (z near length-2)
        beam_w = max(1, round(half_w * math.sin(math.pi * (0.15 + 0.72 * t))))
        stern_lift = 1 if z >= length - 5 and len(masts) >= 2 else 0
        # Keel & underwater hull (y=0..1)
        p.block(cx, 0, z, 'dark_oak_planks')
        for x in range(cx - max(0, beam_w - 1), cx + max(0, beam_w - 1) + 1):
            p.block(x, 1, z, 'dark_oak_planks')
        # Main deck & curved bulwarks (y=2..3)
        for x in range(cx - beam_w, cx + beam_w + 1):
            if abs(x - cx) == beam_w:
                p.block(x, 2, z, 'dark_oak_planks')
                p.block(x, 3 + stern_lift, z, mod('dock_planks'))
                if z % 3 == 0 and len(masts) >= 2 and 6 <= z <= length - 6:
                    p.block(x, 4 + stern_lift, z, mod('fort_cannon_mount'), {'facing': 'west' if x < cx else 'east'})
            else:
                p.block(x, 2 + stern_lift, z, 'spruce_planks')
    # Bowsprit at z=0
    p.block(cx, 3, 0, 'oak_log', {'axis': 'z'})
    p.block(cx, 3, 1, mod('anchor_decoration'), {'facing': 'north'})
    p.block(cx, 4 if len(masts) >= 2 else 3, length - 3, mod('cargo_barrel'))
    if len(masts) >= 2:
        p.block(cx, 4, length - 4, mod('navigation_table'), {'facing': 'north'})
        p.block(cx - 1, 3, length // 2, mod('wooden_crate'))
        p.block(cx + 1, 3, length // 2, mod('rope_coil'))
        if len(masts) >= 3:
            p.block(cx - 1, 4, length - 3, 'chest', {'facing': 'north'})
            p.block(cx + 1, 4, length - 3, mod('bottle_shelf'), {'facing': 'north'})
        base.lamp(p, cx, 4, length - 2)
    # Masts & full billowed sails
    for mz, mheight, sail_w in masts:
        for y in range(3, 3 + mheight):
            p.block(cx, y, mz, 'spruce_log', {'axis': 'y'})
        # Main lower sail + upper topsail
        for yard_y, h_sail, w_sail in ((3 + mheight - 3, 4, sail_w), (3 + mheight - 7, 3, max(2, sail_w - 1))):
            if yard_y < 6:
                continue
            for sx in range(cx - w_sail, cx + w_sail + 1):
                p.block(sx, yard_y, mz, 'oak_fence')
                for sy in range(yard_y - h_sail, yard_y):
                    if sy >= 4:
                        p.block(sx, sy, mz - 1 if abs(sx - cx) < w_sail else mz, 'white_wool')
        banner(p, cx, 3 + mheight - 1, mz + 1, 'south')
    p.save()


def main():
    build_house_small()
    build_house_medium()
    build_house_large()
    build_captains_tavern()
    build_cargo_warehouse()
    build_sailmakers_loft()
    build_covered_shipyard()
    build_coastal_fort()
    build_captains_residence()
    build_signal_tower()
    build_harbor_square()
    build_vessel('ocean_sloop', 9, 21, [(10, 10, 2)])
    build_vessel('ocean_brigantine', 11, 33, [(10, 13, 3), (21, 14, 3)])
    build_vessel('ocean_galleon', 13, 43, [(11, 14, 3), (22, 17, 4), (32, 13, 3)])
    manifest_path = Path(__file__).resolve().parents[1] / 'docs/villages-2100.json'
    manifest_path.write_text(json.dumps({'templates': base.MANIFEST}, indent=2) + '\n', encoding='utf8')
    print(f'Generated {len(base.MANIFEST)} Pirate rev21 templates into modular/pirates/rev21_*.nbt')


if __name__ == '__main__':
    main()
