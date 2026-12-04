"""Generate rebuilt Nordic (rev20) modular templates with authentic Viking timber, shingle, turf and stone architecture."""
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

CULTURE = 'nordic'
NS = base.NS

ROLES = {
    'timber_longhouse_small': ('farmer',),
    'timber_longhouse_medium': ('farmer', 'armorer'),
    'timber_longhouse_large': ('farmer', 'farmer', 'armorer', 'armorer'),
}


class NordicPiece(base.Piece):
    def __init__(self, name, width, length):
        super().__init__(CULTURE, f'rev20_{name}', width, length)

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


def beam(p, x, y0, y1, z, axis='y', carved=False):
    b = mod('norse_carved_beam' if carved else 'norse_wooden_beam')
    for y in range(y0, y1 + 1):
        p.block(x, y, z, b, {'axis': axis})


def stone_plinth(p, x0, x1, z0, z1, top_y=2, floor_block='spruce_planks'):
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            p.block(x, 0, z, mod('stone_foundation'))
            if x in (x0, x1) or z in (z0, z1):
                for y in range(1, top_y + 1):
                    p.block(x, y, z, mod('stone_foundation'))
            else:
                p.block(x, 1, z, 'cobblestone')
                p.block(x, 2, z, floor_block)


def banner(p, x, y, z, facing):
    patterns = n.List[n.Compound]([
        n.Compound({'Pattern': n.String(pat), 'Color': n.Int(14)})
        for pat in ('sc', 'cs', 'bo')
    ])
    p.block(x, y, z, 'red_wall_banner', {'facing': facing}, n.Compound({
        'id': n.String('minecraft:banner'), 'Patterns': patterns,
    }))


def central_hearth(p, x, z, y=3):
    p.block(x, y - 1, z, mod('stone_foundation'))
    p.block(x, y, z, mod('norse_stone_hearth'))
    p.block(x, y + 1, z, 'campfire', {'facing': 'north', 'lit': 'true', 'signal_fire': 'false', 'waterlogged': 'false'})


def pitched_shingle_roof(p, x0, x1, z0, z1, wall_top, ridge_carved=True, shields=True):
    """Build a steep Viking pitched shingle roof running along the Z axis with carved gables and dragon finials."""
    mid = (x0 + x1) // 2
    half = (x1 - x0) // 2
    for z in range(z0 - 1, z1 + 2):
        is_gable = z in (z0 - 1, z1 + 1)
        g_facing = 'north' if z == z0 - 1 else 'south'
        # Eaves
        p.block(x0 - 1, wall_top, z, mod('wooden_shingle_eave'), {'facing': 'west'})
        p.block(x1 + 1, wall_top, z, mod('wooden_shingle_eave'), {'facing': 'east'})
        for step in range(half):
            ry = wall_top + 1 + step
            lx = x0 + step
            rx = x1 - step
            if is_gable:
                p.block(lx, ry, z, mod('norse_carved_roof_end'), {'facing': g_facing})
                p.block(rx, ry, z, mod('norse_carved_roof_end'), {'facing': g_facing})
            else:
                p.block(lx, ry, z, mod('wooden_shingle_stairs'), {'facing': 'east', 'half': 'bottom', 'shape': 'straight'})
                p.block(rx, ry, z, mod('wooden_shingle_stairs'), {'facing': 'west', 'half': 'bottom', 'shape': 'straight'})
            # Interior diagonal braces every 4 blocks
            if not is_gable and (z - z0) % 4 == 0 and step == 1:
                p.block(lx, ry - 1, z, mod('norse_diagonal_brace'), {'facing': 'east'})
                p.block(rx, ry - 1, z, mod('norse_diagonal_brace'), {'facing': 'west'})
            if not is_gable and (z - z0) % 4 == 0 and step == half - 1 and half >= 3:
                p.block(mid - 1, ry, z, mod('norse_roof_support'), {'facing': 'east'})
                p.block(mid + 1, ry, z, mod('norse_roof_support'), {'facing': 'west'})
        ridge_y = wall_top + 1 + half
        if is_gable and ridge_carved:
            p.block(mid, ridge_y, z, mod('norse_crossed_beam'), {'facing': g_facing})
            p.block(mid, ridge_y + 1, z, mod('norse_dragon_roof_finial'), {'facing': g_facing})
        else:
            p.block(mid, ridge_y, z, mod('wooden_shingle_ridge'), {'type': 'bottom', 'waterlogged': 'false'})
        # Gable infill
        if z in (z0, z1):
            for step in range(1, half):
                gy_max = wall_top + step
                for gx in range(x0 + step, x1 - step + 1):
                    for gy in range(wall_top + 1, gy_max + 1):
                        if gx == mid and gy == gy_max:
                            p.block(gx, gy, z, mod('norse_knotwork_panel'), {'facing': 'north' if z == z0 else 'south'})
                        else:
                            p.block(gx, gy, z, mod('norse_vertical_planks'))
        # Shields along outer eaves
        if shields and not is_gable and (z - z0) % 3 == 1 and z0 + 1 <= z <= z1 - 1:
            p.block(x0 - 1, wall_top - 1, z, mod('norse_round_shield'), {'facing': 'west'})
            p.block(x1 + 1, wall_top - 1, z, mod('norse_round_shield'), {'facing': 'east'})


def pitched_turf_roof(p, x0, x1, z0, z1, wall_top):
    """Build a Nordic sod/turf pitched roof running along the Z axis."""
    mid = (x0 + x1) // 2
    half = (x1 - x0) // 2
    for z in range(z0 - 1, z1 + 2):
        is_gable = z in (z0 - 1, z1 + 1)
        g_facing = 'north' if z == z0 - 1 else 'south'
        p.block(x0 - 1, wall_top, z, mod('turf_roof_edge'), {'facing': 'west'})
        p.block(x1 + 1, wall_top, z, mod('turf_roof_edge'), {'facing': 'east'})
        for step in range(half):
            ry = wall_top + 1 + step
            lx = x0 + step
            rx = x1 - step
            if is_gable:
                p.block(lx, ry, z, mod('wooden_roof_end'), {'facing': g_facing})
                p.block(rx, ry, z, mod('wooden_roof_end'), {'facing': g_facing})
            else:
                p.block(lx, ry, z, mod('turf_roof_stairs'), {'facing': 'east', 'half': 'bottom', 'shape': 'straight'})
                p.block(rx, ry, z, mod('turf_roof_stairs'), {'facing': 'west', 'half': 'bottom', 'shape': 'straight'})
        ridge_y = wall_top + 1 + half
        p.block(mid, ridge_y, z, mod('turf_roof_ridge'), {'type': 'bottom', 'waterlogged': 'false'})
        if z in (z0, z1):
            for step in range(1, half):
                for gx in range(x0 + step, x1 - step + 1):
                    for gy in range(wall_top + 1, wall_top + step + 1):
                        p.block(gx, gy, z, mod('norse_vertical_planks'))


def longhouse_walls(p, x0, x1, z0, z1, wall_top=5, door_x=None):
    if door_x is None:
        door_x = (x0 + x1) // 2
    for z in range(z0, z1 + 1):
        for x in (x0, x1):
            is_post = (z in (z0, z1)) or ((z - z0) % 4 == 0)
            for y in range(3, wall_top + 1):
                if is_post:
                    p.block(x, y, z, mod('norse_wooden_beam'), {'axis': 'y'})
                elif y == wall_top:
                    p.block(x, y, z, mod('norse_decorative_frieze'), {'facing': 'west' if x == x0 else 'east'})
                else:
                    p.block(x, y, z, mod('norse_vertical_planks'))
    for x in range(x0 + 1, x1):
        for z in (z0, z1):
            facing = 'north' if z == z0 else 'south'
            for y in range(3, wall_top + 1):
                if y == wall_top:
                    p.block(x, y, z, mod('norse_decorative_frieze'), {'facing': facing})
                else:
                    p.block(x, y, z, mod('norse_vertical_planks'))
    # Carved front doorway at z1 (south)
    p.block(door_x - 1, 3, z1, mod('norse_carved_pillar'))
    p.block(door_x - 1, 4, z1, mod('norse_carved_pillar'))
    p.block(door_x + 1, 3, z1, mod('norse_carved_pillar'))
    p.block(door_x + 1, 4, z1, mod('norse_carved_pillar'))
    p.block(door_x, 5, z1, mod('norse_carved_door_frame'), {'facing': 'south'})
    base.door(p, door_x, z1, 'spruce', y=3)
    for px in (door_x - 1, door_x, door_x + 1):
        for py in (0, 1, 2):
            p.block(px, py, z1 + 1, mod('stone_foundation'))
    p.block(door_x - 1, 3, z1 + 1, mod('norse_carved_pillar'))
    p.block(door_x + 1, 3, z1 + 1, mod('norse_carved_pillar'))
    base.lamp(p, door_x - 1, 4, z1 + 1)
    base.lamp(p, door_x + 1, 4, z1 + 1)


def build_longhouse(name, width, length, bx0, bx1, bz0, bz1, wall_top, beds_cfg):
    p = NordicPiece(name, width, length)
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    longhouse_walls(p, bx0, bx1, bz0, bz1, wall_top=wall_top)
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=wall_top, ridge_carved=True, shields=True)
    mid = (bx0 + bx1) // 2
    central_hearth(p, mid, (bz0 + bz1) // 2, y=3)
    p.block(mid, 3, bz0 + 2, mod('norse_long_table'))
    p.block(mid - 1, 3, bz0 + 2, mod('norse_wooden_bench'), {'facing': 'east'})
    p.block(mid + 1, 3, bz0 + 2, mod('norse_wooden_bench'), {'facing': 'west'})
    p.block(bx0 + 1, 3, bz0 + 1, mod('norse_storage_barrel'))
    p.block(bx1 - 1, 3, bz0 + 1, mod('norse_food_rack'), {'facing': 'south'})
    p.block(bx0 + 1, 4, bz1 - 2, mod('norse_weapon_rack'), {'facing': 'east'})
    base.lamp(p, mid, 5, bz0 + 3, hanging=True)
    base.lamp(p, mid, 5, bz1 - 3, hanging=True)
    roles = ROLES[name]
    for idx, (bx, bz) in enumerate(beds_cfg):
        p.block(bx, 3, bz + 1, mod('norse_sleeping_platform'), {'facing': 'north'})
        p.bed_and_resident(bx, bz, idx, y=3, initial_job=roles[idx], bed_color='red')
    p.connector(mid, 2, length - 1, 'south')
    p.save()


def build_chieftain_hall():
    p = NordicPiece('chieftain_hall', 17, 25)
    bx0, bx1, bz0, bz1 = 2, 14, 2, 22
    mid = 8
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    longhouse_walls(p, bx0, bx1, bz0, bz1, wall_top=6, door_x=mid)
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=6, ridge_carved=True, shields=True)
    # Interior colonnade + high hall trusses
    for z in range(bz0 + 3, bz1 - 2, 4):
        beam(p, bx0 + 3, 3, 7, z, carved=True)
        beam(p, bx1 - 3, 3, 7, z, carved=True)
        base.lamp(p, bx0 + 3, 6, z)
        base.lamp(p, bx1 - 3, 6, z)
    # Long stone hearth & feast tables
    for hz in (9, 12, 15):
        central_hearth(p, mid, hz, y=3)
    for tz in (8, 10, 14, 16):
        p.block(mid - 2, 3, tz, mod('norse_long_table'))
        p.block(mid + 2, 3, tz, mod('norse_long_table'))
        p.block(mid - 3, 3, tz, mod('norse_wooden_bench'), {'facing': 'east'})
        p.block(mid + 3, 3, tz, mod('norse_wooden_bench'), {'facing': 'west'})
    # Chieftain high-seat dais at north end
    p.fixture(mid, 3, bz0 + 2, 'lectern', {'facing': 'south', 'has_book': 'true'})
    p.block(mid - 1, 3, bz0 + 1, mod('norse_carved_pillar'))
    p.block(mid + 1, 3, bz0 + 1, mod('norse_carved_pillar'))
    p.block(mid, 4, bz0 + 1, mod('norse_knotwork_panel'), {'facing': 'south'})
    p.block(bx0 + 1, 3, bz0 + 1, 'chest', {'facing': 'south'})
    p.block(bx1 - 1, 3, bz0 + 1, mod('norse_storage_barrel'))
    p.block(bx0 + 1, 4, bz0 + 5, mod('norse_weapon_rack'), {'facing': 'east'})
    p.block(bx1 - 1, 4, bz0 + 5, mod('norse_weapon_rack'), {'facing': 'west'})
    p.block(bx0 + 1, 3, bz1 - 2, mod('norse_food_rack'), {'facing': 'north'})
    banner(p, mid - 2, 5, bz0 + 1, 'south')
    banner(p, mid + 2, 5, bz0 + 1, 'south')
    p.connector(mid, 2, 24, 'south')
    p.save()


def build_smithy():
    p = NordicPiece('smithy', 15, 17)
    bx0, bx1, bz0, bz1 = 2, 12, 2, 14
    mid = 7
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2, floor_block='cobblestone')
    longhouse_walls(p, bx0, bx1, bz0, bz1, wall_top=5, door_x=mid)
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=5, ridge_carved=True, shields=False)
    # 3 blast furnaces (preserved POI count!) + forge hearth & bellows
    for fx in (5, 7, 9):
        p.fixture(fx, 3, bz0 + 1, 'blast_furnace', {'facing': 'south', 'lit': 'true'})
    p.block(4, 3, bz0 + 2, mod('norse_forge_hearth'), {'facing': 'south'})
    p.block(10, 3, bz0 + 2, mod('norse_forge_bellows'), {'facing': 'west'})
    p.block(mid, 3, bz0 + 4, 'anvil', {'facing': 'east'})
    p.block(mid + 2, 3, bz0 + 4, 'grindstone', {'face': 'floor', 'facing': 'west'})
    p.block(bx0 + 1, 3, bz0 + 5, 'cauldron')
    p.block(bx1 - 1, 3, bz0 + 6, mod('norse_storage_barrel'))
    p.block(bx0 + 1, 4, bz0 + 7, mod('norse_weapon_rack'), {'facing': 'east'})
    p.block(bx1 - 1, 4, bz0 + 7, mod('norse_round_shield'), {'facing': 'west'})
    base.lamp(p, mid, 5, bz0 + 5, hanging=True)
    base.lamp(p, mid, 5, bz1 - 2, hanging=True)
    p.connector(mid, 2, 16, 'south')
    p.save()


def build_barn_stable():
    p = NordicPiece('barn_stable', 15, 19)
    bx0, bx1, bz0, bz1 = 2, 12, 2, 16
    mid = 7
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2, floor_block='packed_mud')
    longhouse_walls(p, bx0, bx1, bz0, bz1, wall_top=5, door_x=mid)
    pitched_turf_roof(p, bx0, bx1, bz0, bz1, wall_top=5)
    # 4 composters (preserved POI count!) + hay racks & troughs
    for cx, cz in ((bx0 + 1, bz0 + 2), (bx1 - 1, bz0 + 2), (bx0 + 1, bz0 + 5), (bx1 - 1, bz0 + 5)):
        p.block(cx, 3, cz, 'composter', {'level': '6'})
    for tz in (8, 11):
        p.block(bx0 + 1, 3, tz, mod('norse_animal_trough'), {'facing': 'east'})
        p.block(bx1 - 1, 3, tz, mod('norse_animal_trough'), {'facing': 'west'})
        p.block(bx0 + 1, 4, tz, mod('norse_hay_rack'), {'facing': 'east'})
        p.block(bx1 - 1, 4, tz, mod('norse_hay_rack'), {'facing': 'west'})
    p.block(bx0 + 2, 3, bz0 + 1, 'hay_block', {'axis': 'y'})
    p.block(bx1 - 2, 3, bz0 + 1, 'hay_block', {'axis': 'y'})
    p.block(bx0 + 1, 3, bz1 - 2, mod('norse_storage_barrel'))
    base.lamp(p, mid, 5, bz0 + 4, hanging=True)
    base.lamp(p, mid, 5, bz1 - 3, hanging=True)
    p.connector(mid, 2, 18, 'south')
    p.save()


def build_watchtower():
    p = NordicPiece('watchtower', 11, 11)
    bx0, bx1, bz0, bz1 = 2, 8, 2, 8
    mid = 5
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=4, floor_block='cobblestone')
    for x in (bx0, bx1):
        for z in (bz0, bz1):
            beam(p, x, 5, 12, z, carved=True)
    # Timber upper story & diagonal braces
    for x in range(bx0, bx1 + 1):
        for z in (bz0, bz1):
            if x not in (bx0, bx1):
                p.block(x, 5, z, mod('norse_vertical_planks'))
                p.block(x, 6, z, mod('norse_vertical_planks'))
                p.block(x, 7, z, mod('norse_knotwork_panel'), {'facing': 'north' if z == bz0 else 'south'})
    for z in range(bz0 + 1, bz1):
        for x in (bx0, bx1):
            p.block(x, 5, z, mod('norse_vertical_planks'))
            p.block(x, 6, z, mod('norse_vertical_planks'))
            p.block(x, 7, z, mod('norse_knotwork_panel'), {'facing': 'west' if x == bx0 else 'east'})
    # Doorway
    p.block(mid, 3, bz1, 'air')
    p.block(mid, 4, bz1, 'air')
    base.door(p, mid, bz1, 'spruce', y=3)
    # Lookout platform at y=8
    for x in range(bx0 - 1, bx1 + 2):
        for z in range(bz0 - 1, bz1 + 2):
            p.block(x, 8, z, 'spruce_planks')
    for x in range(bx0, bx1 + 1):
        p.block(x, 9, bz0 - 1, mod('norse_wooden_railing'), {'facing': 'north'})
        p.block(x, 9, bz1 + 1, mod('norse_wooden_railing'), {'facing': 'south'})
    for z in range(bz0, bz1 + 1):
        p.block(bx0 - 1, 9, z, mod('norse_wooden_railing'), {'facing': 'west'})
        p.block(bx1 + 1, 9, z, mod('norse_wooden_railing'), {'facing': 'east'})
    # Shields on balcony
    p.block(mid, 8, bz0 - 1, mod('norse_round_shield'), {'facing': 'north'})
    p.block(mid, 8, bz1 + 1, mod('norse_round_shield'), {'facing': 'south'})
    # Ladder inside against north wall
    for y in range(3, 9):
        p.block(mid, y, bz0 + 1, 'ladder', {'facing': 'south', 'waterlogged': 'false'})
    p.block(mid, 8, bz0 + 1, 'air')
    # Steep pyramid shingle roof
    for x in range(bx0 - 1, bx1 + 2):
        for z in range(bz0 - 1, bz1 + 2):
            if x in (bx0 - 1, bx1 + 1) or z in (bz0 - 1, bz1 + 1):
                p.block(x, 12, z, mod('wooden_shingle_eave'), {'facing': 'south'})
            else:
                p.block(x, 12, z, mod('norse_wooden_beam'), {'axis': 'y'})
    for x in range(bx0, bx1 + 1):
        for z in range(bz0, bz1 + 1):
            p.block(x, 13, z, mod('wooden_shingle_block'))
    for x in range(bx0 + 1, bx1):
        for z in range(bz0 + 1, bz1):
            p.block(x, 14, z, mod('wooden_shingle_block'))
    p.block(mid, 15, mid, mod('wooden_shingle_block'))
    p.block(mid, 16, mid, mod('norse_dragon_roof_finial'), {'facing': 'south'})
    base.lamp(p, bx0, 10, bz1)
    base.lamp(p, bx1, 10, bz1)
    p.connector(mid, 2, 10, 'south')
    p.save()


def build_timber_gate():
    p = NordicPiece('timber_gate', 15, 11)
    # Stone piers flanking central road (x=5..9)
    stone_plinth(p, 1, 4, 2, 8, top_y=4)
    stone_plinth(p, 10, 13, 2, 8, top_y=4)
    for x in range(5, 10):
        for z in range(0, 11):
            p.block(x, 0, z, mod('stone_foundation'))
            p.block(x, 1, z, 'cobblestone')
            p.block(x, 2, z, 'gravel')
    # Carved gate pillars & lintel arch
    for x in (4, 10):
        for z in (3, 7):
            beam(p, x, 5, 8, z, carved=True)
    for x in range(2, 13):
        for z in range(3, 8):
            p.block(x, 7, z, 'spruce_planks')
    p.block(7, 6, 3, mod('norse_carved_door_frame'), {'facing': 'north'})
    p.block(7, 6, 7, mod('norse_carved_door_frame'), {'facing': 'south'})
    # Gatehouse walkway & roof
    for x in range(2, 13):
        p.block(x, 8, 3, mod('norse_wooden_railing'), {'facing': 'north'})
        p.block(x, 8, 7, mod('norse_wooden_railing'), {'facing': 'south'})
    pitched_shingle_roof(p, 3, 11, 3, 7, wall_top=8, ridge_carved=True, shields=True)
    p.block(4, 5, 8, mod('norse_round_shield'), {'facing': 'south'})
    p.block(10, 5, 8, mod('norse_round_shield'), {'facing': 'south'})
    base.lamp(p, 4, 5, 2)
    base.lamp(p, 10, 5, 2)
    base.lamp(p, 4, 5, 8)
    base.lamp(p, 10, 5, 8)
    p.connector(7, 2, 10, 'south')
    p.save()


def build_moot_square():
    p = NordicPiece('moot_square', 17, 17)
    cx, cz = 8, 8
    for x in range(17):
        for z in range(17):
            d2 = (x - cx) ** 2 + (z - cz) ** 2
            if d2 <= 64:
                p.block(x, 0, z, mod('stone_foundation'))
                p.block(x, 1, z, 'cobblestone' if d2 <= 25 else 'gravel')
                p.block(x, 2, z, 'cobblestone' if d2 <= 9 else 'packed_mud')
    central_hearth(p, cx, cz, y=3)
    # Standing rune stones & carved pillars in a ring
    for sx, sz, f in ((cx - 5, cz, 'east'), (cx + 5, cz, 'west'), (cx, cz - 5, 'south'), (cx, cz + 5, 'north')):
        p.block(sx, 3, sz, mod('norse_carved_pillar'))
        p.block(sx, 4, sz, mod('norse_carved_pillar'))
        p.block(sx, 5, sz, mod('norse_knotwork_panel'), {'facing': f})
        base.lamp(p, sx, 6, sz)
    for bx, bz, f in ((cx - 3, cz, 'east'), (cx + 3, cz, 'west'), (cx, cz - 3, 'south')):
        p.block(bx, 3, bz, mod('norse_wooden_bench'), {'facing': f})
    p.fixture(cx + 2, 3, cz + 3, 'lectern', {'facing': 'north', 'has_book': 'true'})
    p.block(cx - 3, 3, cz + 3, mod('norse_storage_barrel'))
    p.block(cx - 4, 3, cz - 4, mod('norse_food_rack'), {'facing': 'south'})
    p.connector(cx, 2, 16, 'south')
    p.save()


def build_turf_house():
    p = NordicPiece('turf_house', 13, 15)
    bx0, bx1, bz0, bz1 = 2, 10, 2, 12
    mid = 6
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=3)
    for x in range(bx0, bx1 + 1):
        for z in (bz0, bz1):
            p.block(x, 4, z, mod('norse_vertical_planks'))
    for z in range(bz0, bz1 + 1):
        for x in (bx0, bx1):
            p.block(x, 4, z, mod('rough_stone_wall'))
    base.door(p, mid, bz1, 'spruce', y=3)
    p.block(mid, 5, bz1, mod('norse_carved_door_frame'), {'facing': 'south'})
    pitched_turf_roof(p, bx0, bx1, bz0, bz1, wall_top=4)
    central_hearth(p, mid, (bz0 + bz1) // 2, y=3)
    p.block(bx0 + 1, 3, bz0 + 2, mod('norse_sleeping_platform'), {'facing': 'east'})
    p.block(bx1 - 1, 3, bz0 + 2, mod('norse_storage_barrel'))
    base.lamp(p, mid, 5, bz0 + 2, hanging=True)
    p.connector(mid, 2, 14, 'south')
    p.save()


def build_carpentry_workshop():
    p = NordicPiece('carpentry_workshop', 13, 13)
    bx0, bx1, bz0, bz1 = 2, 10, 2, 10
    mid = 6
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    for x in (bx0, bx1):
        for z in (bz0, mid, bz1):
            beam(p, x, 3, 5, z, carved=(z == bz1))
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=5, ridge_carved=True, shields=False)
    p.block(bx0 + 1, 3, bz0 + 1, 'crafting_table')
    p.block(bx0 + 2, 3, bz0 + 1, 'stonecutter', {'facing': 'south'})
    p.block(bx1 - 1, 3, bz0 + 2, mod('norse_storage_barrel'))
    p.block(bx1 - 1, 3, bz0 + 4, mod('norse_food_rack'), {'facing': 'west'})
    p.block(mid, 3, mid, mod('norse_long_table'))
    base.lamp(p, mid, 5, mid, hanging=True)
    p.connector(mid, 2, 12, 'south')
    p.save()


def build_fishing_hut():
    p = NordicPiece('fishing_hut', 11, 13)
    bx0, bx1, bz0, bz1 = 2, 8, 2, 10
    mid = 5
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2)
    longhouse_walls(p, bx0, bx1, bz0, bz1, wall_top=4, door_x=mid)
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=4, ridge_carved=True, shields=False)
    p.fixture(bx0 + 1, 3, bz0 + 1, 'smoker', {'facing': 'south', 'lit': 'true'})
    p.block(bx1 - 1, 3, bz0 + 1, mod('norse_storage_barrel'))
    p.block(bx0 + 1, 3, bz0 + 3, mod('norse_food_rack'), {'facing': 'east'})
    p.block(bx1 - 1, 3, bz0 + 3, mod('norse_food_rack'), {'facing': 'west'})
    base.lamp(p, mid, 4, mid, hanging=True)
    p.connector(mid, 2, 12, 'south')
    p.save()


def build_norse_shipyard():
    p = NordicPiece('norse_shipyard', 15, 21)
    bx0, bx1, bz0, bz1 = 2, 12, 2, 18
    mid = 7
    stone_plinth(p, bx0, bx1, bz0, bz1, top_y=2, floor_block='spruce_planks')
    for x in (bx0, bx1):
        for z in range(bz0, bz1 + 1, 4):
            beam(p, x, 3, 6, z, carved=True)
    pitched_shingle_roof(p, bx0, bx1, bz0, bz1, wall_top=6, ridge_carved=True, shields=False)
    # Timber longship keel & ribs under construction down the center
    for z in range(bz0 + 2, bz1 - 1):
        p.block(mid, 3, z, 'dark_oak_planks')
    for z in range(bz0 + 3, bz1 - 2):
        p.block(mid - 1, 3, z, 'spruce_stairs', {'facing': 'east', 'half': 'top', 'shape': 'straight'})
        p.block(mid + 1, 3, z, 'spruce_stairs', {'facing': 'west', 'half': 'top', 'shape': 'straight'})
    p.block(mid, 4, bz0 + 2, mod('norse_dragon_roof_finial'), {'facing': 'north'})
    p.block(mid, 4, bz1 - 2, mod('norse_carved_beam'), {'axis': 'y'})
    p.block(bx0 + 1, 3, bz0 + 2, 'crafting_table')
    p.block(bx1 - 1, 3, bz0 + 2, mod('norse_storage_barrel'))
    base.lamp(p, mid, 6, bz0 + 5, hanging=True)
    base.lamp(p, mid, 6, bz1 - 5, hanging=True)
    p.connector(mid, 2, 20, 'south')
    p.save()


def build_norse_harbor():
    p = NordicPiece('norse_harbor', 15, 19)
    mid = 7
    # Raised timber dock deck on pilings + small harbor storehouse at north end
    for x in range(2, 13):
        for z in range(2, 17):
            if x in (2, 12) and z % 3 == 2:
                beam(p, x, 0, 2, z)
            p.block(x, 2, z, 'spruce_planks')
            if z >= 10 and x in (2, 12):
                p.block(x, 3, z, mod('norse_wooden_railing'), {'facing': 'west' if x == 2 else 'east'})
    # Dockhouse (x=4..10, z=2..8)
    stone_plinth(p, 4, 10, 2, 8, top_y=2)
    longhouse_walls(p, 4, 10, 2, 8, wall_top=4, door_x=mid)
    pitched_shingle_roof(p, 4, 10, 2, 8, wall_top=4, ridge_carved=True, shields=True)
    p.block(5, 3, 4, mod('norse_storage_barrel'))
    p.block(9, 3, 4, mod('norse_food_rack'), {'facing': 'west'})
    p.block(4, 3, 12, mod('norse_storage_barrel'))
    p.block(10, 3, 12, mod('norse_storage_barrel'))
    base.lamp(p, 3, 4, 15)
    base.lamp(p, 11, 4, 15)
    p.connector(mid, 2, 18, 'south')
    p.save()


def main():
    build_longhouse('timber_longhouse_small', 13, 15, 2, 10, 2, 12, wall_top=5, beds_cfg=((4, 4),))
    build_longhouse('timber_longhouse_medium', 15, 19, 2, 12, 2, 16, wall_top=5, beds_cfg=((4, 4), (10, 4)))
    build_longhouse('timber_longhouse_large', 15, 23, 2, 12, 2, 20, wall_top=6, beds_cfg=((4, 4), (10, 4), (4, 8), (10, 8)))
    build_chieftain_hall()
    build_smithy()
    build_barn_stable()
    build_watchtower()
    build_timber_gate()
    build_moot_square()
    build_turf_house()
    build_carpentry_workshop()
    build_fishing_hut()
    build_norse_shipyard()
    build_norse_harbor()
    manifest_path = Path(__file__).resolve().parents[1] / 'docs/villages-2000.json'
    manifest_path.write_text(json.dumps({'templates': base.MANIFEST}, indent=2) + '\n', encoding='utf8')
    print(f'Generated {len(base.MANIFEST)} Nordic rev20 templates into modular/nordic/rev20_*.nbt')


if __name__ == '__main__':
    main()
