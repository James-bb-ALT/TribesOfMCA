"""Generate rebuilt Maya (rev19) templates with limestone/stucco monuments, corbel vaults, stelae and apsidal thatch homes."""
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

CULTURE = 'maya'
NS = base.NS
ROLES = {
    'thatched_home_small': ('farmer',),
    'thatched_home_medium': ('mason', 'mason'),
    'thatched_home_large': ('shepherd', 'farmer', 'farmer', 'farmer'),
}
WORKPLACES = {
    'terrace_workyard': {'composter': 4, 'stonecutter': 2, 'loom': 1},
}


class MayaPiece(base.Piece):
    def __init__(self, name, width, length):
        super().__init__(CULTURE, f'rev19_{name}', width, length)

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


def m(name):
    return f'{NS}:{name}'


def stairs(p, x0, x1, z0, count, y0=3, balustrade=True):
    for i in range(count):
        z = z0 + i
        y = y0 + i
        for x in range(x0, x1 + 1):
            p.box(x, 2, z, x, y - 1, z, m('limestone_bricks'))
            p.block(x, y, z, m('limestone_stairs'), {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
            p.box(x, y + 1, z, x, y + 3, z, 'air')
        if balustrade:
            for bx in (x0 - 1, x1 + 1):
                p.box(bx, 2, z, bx, y - 1, z, m('limestone_bricks'))
                p.block(bx, y, z, m('maya_stair_balustrade'), {'facing': 'south'})


def brazier(p, x, y, z):
    p.block(x, y, z, m('carved_limestone'))
    p.block(x, y + 1, z, 'campfire', {'facing': 'north', 'lit': 'true', 'signal_fire': 'false', 'waterlogged': 'false'})


def frieze_band(p, x0, z0, x1, z1, y, block_name='maya_geometric_frieze'):
    for x in range(x0, x1 + 1):
        p.block(x, y, z0, m(block_name), {'facing': 'north'})
        p.block(x, y, z1, m(block_name), {'facing': 'south'})
    for z in range(z0 + 1, z1):
        p.block(x0, y, z, m(block_name), {'facing': 'west'})
        p.block(x1, y, z, m(block_name), {'facing': 'east'})


def build_pyramid(variant='large'):
    if variant == 'small':
        p = MayaPiece('pyramid_temple_small', 15, 17)
        tiers, base_lo, base_hi, base_z0, base_z1, stair_lo, stair_hi, stair_n = 4, 2, 12, 3, 13, 6, 8, 8
    elif variant == 'medium':
        p = MayaPiece('pyramid_temple_medium', 19, 21)
        tiers, base_lo, base_hi, base_z0, base_z1, stair_lo, stair_hi, stair_n = 5, 2, 16, 3, 17, 7, 11, 10
    else:
        p = MayaPiece('pyramid_temple', 23, 25)
        tiers, base_lo, base_hi, base_z0, base_z1, stair_lo, stair_hi, stair_n = 6, 2, 20, 3, 21, 9, 13, 12

    w, d = p.w, p.d
    p.box(0, 2, 0, w - 1, 2, d - 1, m('weathered_limestone'))
    p.box(stair_lo, 2, 0, stair_hi, 2, base_z0, m('limestone_block'))
    p.box(0, 3, 0, w - 1, 26, d - 1, 'air')

    # Continuous limestone stepped tiers with red stucco & carved cornice bands (NO checkerboards!)
    for t in range(tiers):
        lo, hi = base_lo + t, base_hi - t
        z0, z1 = base_z0 + t, base_z1 - t
        yb = 3 + t * 2
        p.box(lo, yb, z0, hi, yb + 1, z1, m('weathered_limestone' if t == 0 else 'limestone_bricks'))
        if t % 2 == 1:
            frieze_band(p, lo, z0, hi, z1, yb + 1, 'red_stucco' if t == 1 else 'maya_geometric_frieze')
        else:
            frieze_band(p, lo, z0, hi, z1, yb + 1, 'maya_decorated_cornice')

    stairs(p, stair_lo, stair_hi, 2, stair_n, y0=3, balustrade=True)

    # Elevated sanctuary on top tier
    top_y = 3 + tiers * 2
    s_lo, s_hi = base_lo + tiers, base_hi - tiers
    sz0, sz1 = base_z0 + tiers, base_z1 - tiers
    mid = (s_lo + s_hi) // 2
    p.box(s_lo, top_y, sz0, s_hi, top_y + 4, sz1, m('white_stucco'))
    p.box(s_lo + 1, top_y, sz0 + 1, s_hi - 1, top_y + 3, sz1 - 1, 'air')
    # Monumental entry & flanking decorative masks
    p.box(mid - 1, top_y, sz0, mid + 1, top_y + 2, sz0, 'air')
    p.block(mid - 2, top_y + 2, sz0, m('maya_decorative_mask'), {'facing': 'north'})
    p.block(mid + 2, top_y + 2, sz0, m('maya_decorative_mask'), {'facing': 'north'})
    frieze_band(p, s_lo, sz0, s_hi, sz1, top_y + 4, 'maya_geometric_frieze')
    p.box(s_lo, top_y + 5, sz0, s_hi, top_y + 5, sz1, m('limestone_bricks'))
    # Sanctuary interior altar & lighting
    p.block(mid, top_y, sz1 - 2, m('maya_altar'))
    p.block(mid, top_y + 3, (sz0 + sz1) // 2, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})
    # Perforated Tikal-style roof comb
    comb_z = (sz0 + sz1) // 2
    for x in range(s_lo + 1, s_hi):
        p.box(x, top_y + 6, comb_z, x, top_y + 8, comb_z, m('maya_roof_comb'), {'facing': 'north'})
    brazier(p, s_lo, top_y, sz0 - 1)
    brazier(p, s_hi, top_y, sz0 - 1)
    p.save()


def build_palace():
    p = MayaPiece('courtyard_palace', 27, 21)
    p.box(0, 2, 0, 26, 2, 20, m('weathered_limestone'))
    p.box(1, 2, 3, 25, 4, 19, m('limestone_bricks'))
    p.box(1, 4, 3, 25, 4, 19, m('limestone_block'))
    p.box(0, 5, 0, 26, 15, 20, 'air')
    stairs(p, 11, 15, 1, 2, y0=3, balustrade=True)

    # Front colonnade & covered galleries with corbel vaults
    for x in (3, 7, 11, 15, 19, 23):
        p.block(x, 5, 4, m('maya_carved_column'))
        p.block(x, 6, 4, m('limestone_column'))
        p.block(x, 7, 4, m('limestone_capital'))
    p.box(2, 8, 4, 24, 9, 7, m('white_stucco'))
    p.box(3, 5, 5, 23, 7, 7, 'air')
    for x in range(3, 24):
        p.block(x, 8, 5, m('corbel_vault'), {'facing': 'north'})
    frieze_band(p, 2, 4, 24, 18, 9, 'maya_geometric_frieze')
    frieze_band(p, 2, 4, 24, 18, 10, 'maya_decorated_cornice')

    # Side & rear enclosed wings around planted inner courtyard (x=7..19, z=8..14)
    p.box(2, 5, 8, 6, 8, 18, m('white_stucco'))
    p.box(3, 5, 9, 5, 7, 17, 'air')
    p.box(20, 5, 8, 24, 8, 18, m('white_stucco'))
    p.box(21, 5, 9, 23, 7, 17, 'air')
    p.box(7, 5, 15, 19, 8, 18, m('white_stucco'))
    p.box(8, 5, 16, 18, 7, 17, 'air')
    for x in (6, 20):
        p.box(x, 5, 10, x, 6, 12, 'air')
    p.box(12, 5, 15, 14, 7, 15, 'air')
    p.block(11, 6, 15, m('maya_decorative_mask'), {'facing': 'north'})
    p.block(15, 6, 15, m('maya_decorative_mask'), {'facing': 'north'})

    # Courtyard garden (low azalea, benches, clay jars — NO large tree!)
    p.box(9, 4, 9, 17, 4, 13, m('limestone_slab'), {'type': 'double', 'waterlogged': 'false'})
    p.block(13, 4, 11, 'grass_block')
    p.block(13, 5, 11, 'flowering_azalea')
    for bx, bz in ((10, 11), (16, 11)):
        p.block(bx, 5, bz, m('limestone_slab'), {'type': 'bottom', 'waterlogged': 'false'})
    p.block(9, 5, 9, m('clay_storage_jar'))
    p.block(17, 5, 9, m('clay_storage_jar'))

    # Interior admin & reception furnishings
    p.fixture(13, 5, 16, 'lectern', {'facing': 'north', 'has_book': 'false', 'powered': 'false'})
    p.block(10, 5, 16, 'chest', {'facing': 'north', 'type': 'single', 'waterlogged': 'false'},
            n.Compound({'id': n.String('minecraft:chest')}))
    p.block(4, 5, 12, m('decorative_mat'))
    p.block(22, 5, 12, m('decorative_mat'))
    brazier(p, 9, 5, 4)
    brazier(p, 17, 5, 4)
    p.save()


def build_ballcourt():
    p = MayaPiece('ball_court', 23, 13)
    p.box(0, 2, 0, 22, 2, 12, m('limestone_block'))
    p.box(0, 3, 0, 22, 10, 12, 'air')

    # Symmetric lateral platforms with sloped talud walls and open-center stone rings!
    for z_side, face, ring_z in ((1, 'south', 4), (9, 'north', 8)):
        z0, z1 = (1, 3) if z_side == 1 else (9, 11)
        p.box(3, 3, z0, 19, 6, z1, m('limestone_bricks'))
        slope_z = 4 if z_side == 1 else 8
        for x in range(4, 19):
            p.block(x, 3, slope_z, m('sloped_stone_wall'), {'facing': face})
            p.block(x, 6, z0 if z_side == 9 else z1, m('maya_geometric_frieze'), {'facing': face})
        # Open-center stone ring at center of lateral wall!
        p.block(11, 5, ring_z, m('ballcourt_stone_ring'), {'facing': face})

    # End viewing terraces & braziers
    for x in (1, 21):
        p.box(x, 3, 1, x + (1 if x == 1 else -1), 4, 11, m('weathered_limestone'))
    brazier(p, 3, 7, 3)
    brazier(p, 19, 7, 3)
    brazier(p, 3, 7, 9)
    brazier(p, 19, 7, 9)
    p.save()


def build_observatory():
    p = MayaPiece('round_observatory', 17, 17)
    p.box(0, 2, 0, 16, 2, 16, m('weathered_limestone'))
    p.box(0, 3, 0, 16, 18, 16, 'air')

    # Two stepped rectangular limestone platforms
    p.box(2, 3, 2, 14, 4, 14, m('limestone_bricks'))
    frieze_band(p, 2, 2, 14, 14, 4, 'maya_decorated_cornice')
    p.box(4, 5, 4, 12, 6, 12, m('limestone_block'))
    frieze_band(p, 4, 4, 12, 12, 6, 'red_stucco')
    stairs(p, 7, 9, 1, 4, y0=3, balustrade=True)

    # Octagonal/cylindrical El Caracol stone tower (y=7..13)
    cx, cz = 8, 8
    for y in range(7, 13):
        for x in range(5, 12):
            for z in range(5, 12):
                if abs(x - cx) + abs(z - cz) <= 4:
                    p.block(x, y, z, m('red_stucco') if y == 11 else m('limestone_bricks'))
        for x in range(6, 11):
            for z in range(6, 11):
                if abs(x - cx) + abs(z - cz) <= 3:
                    p.block(x, y, z, 'air')
    # Chamfered outer corners
    for y in range(7, 13):
        p.block(5, y, 6, m('rounded_stone_wall'), {'facing': 'north'})
        p.block(11, y, 6, m('rounded_stone_wall'), {'facing': 'east'})
        p.block(11, y, 10, m('rounded_stone_wall'), {'facing': 'south'})
        p.block(5, y, 10, m('rounded_stone_wall'), {'facing': 'west'})
    # Observation slits & internal ladder
    for ox, oz in ((8, 5), (8, 11), (5, 8), (11, 8)):
        p.block(ox, 10, oz, 'air')
    p.box(8, 7, 5, 8, 8, 5, 'air')
    for y in range(7, 13):
        p.block(9, y, 9, 'ladder', {'facing': 'west', 'waterlogged': 'false'})
    p.block(7, 7, 8, m('limestone_slab'), {'type': 'bottom', 'waterlogged': 'false'})
    p.block(8, 7, 8, m('clay_storage_jar'))
    p.block(8, 11, 8, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})

    # Integrated stone dome cap (NO gray medieval roof!)
    for x in range(6, 11):
        p.block(x, 13, 5, m('rounded_stone_roof'), {'facing': 'north'})
        p.block(x, 13, 11, m('rounded_stone_roof'), {'facing': 'south'})
    for z in range(6, 11):
        p.block(5, 13, z, m('rounded_stone_roof'), {'facing': 'west'})
        p.block(11, 13, z, m('rounded_stone_roof'), {'facing': 'east'})
    p.box(6, 13, 6, 10, 14, 10, m('limestone_block'))
    p.box(7, 15, 7, 9, 15, 9, m('limestone_slab'), {'type': 'bottom', 'waterlogged': 'false'})
    p.save()


def build_apsidal_house(size, w, d, beds):
    p = MayaPiece(f'thatched_home_{size}', w, d)
    p.box(0, 2, 0, w - 1, 2, d - 1, 'packed_mud')
    mid = w // 2
    p.box(mid - 1, 2, 0, mid + 1, 2, 2, 'dirt_path')
    p.box(0, 3, 0, w - 1, 11, d - 1, 'air')

    x0, x1 = 1, w - 2
    z0, z1 = 2, d - 2
    # Low Yucatecan apsidal walls (rounded corners + woven_wooden_wall + white_stucco base)
    for x in range(x0, x1 + 1):
        for z in range(z0, z1 + 1):
            is_corner = (x in (x0, x1) and z in (z0, z1))
            if is_corner:
                p.block(x, 3, z, m('rounded_stone_wall'))
                p.block(x, 4, z, m('woven_wooden_wall'))
            elif x in (x0, x1) or z in (z0, z1):
                p.block(x, 3, z, m('white_stucco'))
                p.block(x, 4, z, m('woven_wooden_wall'))
            else:
                p.block(x, 2, z, 'packed_mud')
    base.door(p, mid, z0, 'jungle')
    steps = (x1 - x0) // 2
    for z_end in (z0, z1):
        for step in range(1, steps):
            for x in range(x0 + step, x1 - step + 1):
                p.block(x, 4 + step, z_end, m('woven_wooden_wall'))

    # High-pitched continuous palm thatch roof with rounded apsidal ends!
    for z in range(z0, z1 + 1):
        for step in range(steps):
            ry = 5 + step
            p.block(x0 + step, ry, z, m('palm_thatch_roof'), {'facing': 'east'})
            p.block(x1 - step, ry, z, m('palm_thatch_roof'), {'facing': 'west'})
        p.block(mid, 5 + steps, z, m('thatch_ridge'), {'type': 'bottom', 'waterlogged': 'false'})
    # Rounded apsidal thatch caps at front & back
    p.block(mid, 4 + steps, z0, m('rounded_thatch_end'), {'facing': 'north'})
    p.block(mid, 4 + steps, z1, m('rounded_thatch_end'), {'facing': 'south'})

    for i, ((bx, bz), job) in enumerate(zip(beds, ROLES[f'thatched_home_{size}'], strict=True)):
        p.bed_and_resident(bx, bz, i, initial_job=f'minecraft:{job}', bed_color='cyan')
        p.block(bx, 3, bz + 1, m('decorative_mat'))
    p.block(x0 + 1, 3, z1 - 1, m('woven_basket'))
    p.block(x1 - 1, 3, z1 - 1, m('clay_storage_jar'))
    if size == 'large':
        p.block(mid, 3, (z0 + z1) // 2, 'campfire', {'facing': 'north', 'lit': 'true', 'signal_fire': 'false', 'waterlogged': 'false'})
        p.block(x0 + 1, 3, z0 + 2, m('clay_storage_jar'))
    p.block(mid, 5, (z0 + z1) // 2, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})
    p.save()


def build_ceremonial_square():
    p = MayaPiece('ceremonial_square', 17, 17)
    p.box(0, 2, 0, 16, 2, 16, m('limestone_block'))
    p.box(0, 3, 0, 16, 10, 16, 'air')
    # Stepped ceremonial dais
    p.box(4, 3, 4, 12, 3, 12, m('limestone_bricks'))
    p.box(5, 4, 5, 11, 4, 11, m('white_stucco'))
    for x in range(7, 10):
        p.block(x, 3, 3, m('limestone_stairs'), {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
        p.block(x, 4, 4, m('limestone_stairs'), {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
    # Central altar + 4 carved stelae
    p.block(8, 5, 8, m('maya_altar'))
    brazier(p, 8, 5, 6)
    for sx, sz, face in ((5, 5, 'north'), (11, 5, 'north'), (5, 11, 'south'), (11, 11, 'south')):
        p.block(sx, 5, sz, m('maya_stela'), {'facing': face})
        p.block(sx, 6, sz, m('maya_stela'), {'facing': face})
    for fx, fz in ((1, 2), (1, 14), (15, 2), (15, 14)):
        p.block(fx, 3, fz, 'fern')
    p.save()


def build_workyard():
    p = MayaPiece('terrace_workyard', 15, 13)
    p.box(0, 2, 0, 14, 2, 12, 'packed_mud')
    p.box(6, 2, 0, 8, 2, 12, 'dirt_path')
    p.box(0, 3, 0, 14, 9, 12, 'air')

    # Tropical thatch-roofed work shelter (z=7..11)
    for x in (2, 7, 12):
        for z in (7, 11):
            p.box(x, 3, z, x, 5, z, m('wooden_roof_beam'), {'axis': 'y'})
    for z in range(7, 12):
        p.block(2, 6, z, m('palm_thatch_roof'), {'facing': 'east'})
        p.block(12, 6, z, m('palm_thatch_roof'), {'facing': 'west'})
        p.box(3, 7, z, 11, 7, z, m('thatch_ridge'), {'type': 'bottom', 'waterlogged': 'false'})
    # Preserve all POIs: 2 stonecutters, 1 loom, 4 composters
    p.block(4, 3, 9, 'stonecutter', {'facing': 'north'})
    p.block(6, 3, 9, 'stonecutter', {'facing': 'north'})
    p.block(10, 3, 9, 'loom')
    p.block(11, 3, 10, m('clay_storage_jar'))
    p.block(3, 3, 10, m('woven_basket'))
    p.block(7, 6, 9, m('hanging_maize'))

    # Milpa crop clusters & 4 composters
    for cx in (2, 4, 10, 12):
        p.block(cx, 3, 1, 'composter', {'level': '2'})
    for mx, mz in ((3, 4), (11, 4)):
        p.block(mx, 2, mz, 'water', {'level': '0'})
        p.block(mx, 3, mz, 'moss_carpet')
        for dx in range(-1, 2):
            for dz in range(-1, 2):
                if dx == 0 and dz == 0:
                    continue
                p.block(mx + dx, 2, mz + dz, 'farmland', {'moisture': '7'})
                p.block(mx + dx, 3, mz + dz, 'pumpkin' if dx == 1 and dz == 1 else ('wheat' if (dx + dz) % 2 == 0 else 'beetroots'),
                        {} if dx == 1 and dz == 1 else {'age': '7' if (dx + dz) % 2 == 0 else '3'})
    p.save()


if __name__ == '__main__':
    build_pyramid('large')
    build_pyramid('medium')
    build_pyramid('small')
    build_palace()
    build_ballcourt()
    build_observatory()
    build_apsidal_house('small', 9, 7, [(2, 4)])
    build_apsidal_house('medium', 13, 9, [(2, 5), (10, 5)])
    build_apsidal_house('large', 17, 11, [(2, 5), (14, 5), (2, 8), (14, 8)])
    build_ceremonial_square()
    build_workyard()
    base.write_json(base.ROOT / 'docs/villages-1900-maya.json', {
        'templates': base.MANIFEST,
        'workplaces': WORKPLACES,
        'roles': ROLES,
    })
    print(f'Maya rev19: {len(base.MANIFEST)} rebuilt templates generated.')
