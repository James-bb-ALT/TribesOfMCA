"""Generate rebuilt Hausa (rev18) modular templates with sculpted adobe, reliefs, arches, domes and zankwaye."""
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

CULTURE = 'hausa'
NS = base.NS
ROLES = {
    'gida_small': ('farmer',),
    'gida_medium': ('shepherd', 'shepherd'),
    'gida_large': ('butcher', 'farmer', 'farmer', 'farmer'),
}
WORKPLACES = {
    'suq_market': {'loom': 2, 'smoker': 1},
    'granary_court': {'composter': 4},
}


class HausaPiece(base.Piece):
    def __init__(self, name, width, length):
        super().__init__(CULTURE, f'rev18_{name}', width, length)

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


def parapet_ring(p, x0, z0, x1, z1, y, corner_ornate=False):
    for x in range(x0, x1 + 1):
        for z in (z0, z1):
            p.block(x, y, z, m('adobe_roof_edge'), {'facing': 'north' if z == z0 else 'south'})
            if (x - x0) % 3 == 0 and x not in (x0, x1):
                p.block(x, y + 1, z, m('hausa_pinnacle'))
    for z in range(z0 + 1, z1):
        for x in (x0, x1):
            p.block(x, y, z, m('adobe_roof_edge'), {'facing': 'west' if x == x0 else 'east'})
            if (z - z0) % 3 == 0:
                p.block(x, y + 1, z, m('hausa_pinnacle'))
    pinn = m('hausa_pinnacle_corner' if corner_ornate else 'hausa_pinnacle')
    for x in (x0, x1):
        for z in (z0, z1):
            p.block(x, y + 1, z, pinn)


def adobe_room(p, x0, z0, x1, z1, top=7, frieze_y=6):
    p.box(x0, 3, z0, x1, top, z1, m('adobe_block'))
    p.box(x0 + 1, 3, z0 + 1, x1 - 1, top - 1, z1 - 1, 'air')
    p.box(x0, top, z0, x1, top, z1, m('adobe_bricks'))
    for x in range(x0 + 1, x1):
        p.block(x, frieze_y, z0, m('hausa_horizontal_frieze'), {'facing': 'north'})
        p.block(x, frieze_y, z1, m('hausa_horizontal_frieze'), {'facing': 'south'})
    for x in (x0, x1):
        p.box(x, 3, z0, x, top - 1, z0, m('hausa_vertical_frieze'), {'facing': 'north'})
        p.box(x, 3, z1, x, top - 1, z1, m('hausa_vertical_frieze'), {'facing': 'south'})


def resident_bed(p, x, z, idx, job):
    p.bed_and_resident(x, z, idx, initial_job=f'minecraft:{job}', bed_color='orange')
    p.block(x, 3, z + 1, m('decorative_mat'))


def build_gida_small():
    p = HausaPiece('gida_small', 11, 13)
    p.box(0, 2, 0, 10, 2, 12, 'packed_mud')
    p.box(4, 2, 0, 6, 2, 3, 'dirt_path')
    p.box(0, 3, 0, 10, 10, 12, 'air')

    # Main compound walls & enclosed rooms around small courtyard
    adobe_room(p, 1, 4, 9, 11, top=7, frieze_y=6)
    # Recessed zaure porch at front (x=4..6, z=2..4)
    p.block(3, 3, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.block(3, 4, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.block(3, 5, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.block(7, 3, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.block(7, 4, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.block(7, 5, 2, m('palm_wood_beam'), {'axis': 'y'})
    p.box(3, 6, 2, 7, 6, 3, m('woven_palm_roof'), {'type': 'bottom', 'waterlogged': 'false'})
    p.block(5, 5, 4, m('hausa_door_frame'), {'facing': 'north'})
    base.door(p, 5, 4, 'dark_oak')
    p.block(2, 4, 4, m('hausa_geometric_relief'), {'facing': 'north'})
    p.block(8, 4, 4, m('hausa_geometric_relief'), {'facing': 'north'})

    # Open planted courtyard (x=4..6, z=7..8)
    p.box(4, 3, 7, 6, 8, 8, 'air')
    p.block(5, 2, 7, 'grass_block')
    p.block(5, 3, 7, 'flowering_azalea')
    p.block(4, 3, 8, m('clay_storage_jar'))
    # Enclosed sleeping bay on left (x=2..3, z=6..10)
    p.box(3, 3, 6, 3, 6, 10, m('adobe_block'))
    base.door(p, 3, 7, 'dark_oak')
    resident_bed(p, 2, 9, 0, 'farmer')
    # Food prep & storage on right (x=7..8)
    p.block(8, 3, 6, m('woven_basket'))
    p.block(8, 3, 8, 'furnace', {'facing': 'west', 'lit': 'false'}, n.Compound({'id': n.String('minecraft:furnace')}))
    p.block(8, 3, 10, m('clay_storage_jar'))
    p.block(7, 4, 10, m('hanging_fabric'), {'facing': 'south'})
    p.block(5, 6, 5, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})
    parapet_ring(p, 1, 4, 9, 11, 7)
    p.save()


def build_gida_medium():
    p = HausaPiece('gida_medium', 15, 17)
    p.box(0, 2, 0, 14, 2, 16, 'packed_mud')
    p.box(6, 2, 0, 8, 2, 3, 'dirt_path')
    p.box(0, 3, 0, 14, 11, 16, 'air')

    # Main compound (x=1..13, z=5..15) + projecting Zaure gatehouse (x=5..9, z=2..5)
    adobe_room(p, 1, 5, 13, 15, top=7, frieze_y=6)
    adobe_room(p, 5, 2, 9, 5, top=7, frieze_y=6)
    p.block(7, 5, 2, m('adobe_arch_pointed'), {'facing': 'north'})
    p.box(7, 3, 2, 7, 4, 2, 'air')
    base.door(p, 7, 5, 'dark_oak')
    p.block(6, 4, 2, m('hausa_geometric_relief'), {'facing': 'north'})
    p.block(8, 4, 2, m('hausa_geometric_relief'), {'facing': 'north'})
    p.block(3, 4, 5, m('hausa_window_frame'), {'facing': 'north'})
    p.block(11, 4, 5, m('hausa_window_frame'), {'facing': 'north'})

    # Central open courtyard (x=5..9, z=8..12) with arcaded side gallery
    p.box(5, 3, 8, 9, 8, 12, 'air')
    p.box(6, 2, 9, 8, 2, 11, 'grass_block')
    p.block(7, 3, 10, 'flowering_azalea')
    p.block(6, 3, 9, m('clay_storage_jar'))
    # Side enclosed rooms for 2 shepherds
    for sx, wall_x in ((2, 4), (12, 10)):
        p.box(wall_x, 3, 6, wall_x, 6, 14, m('adobe_block'))
        base.door(p, wall_x, 9, 'dark_oak')
        p.block(wall_x, 5, 11, m('adobe_arch'), {'facing': 'east' if sx == 2 else 'west'})
    resident_bed(p, 2, 8, 0, 'shepherd')
    resident_bed(p, 12, 8, 1, 'shepherd')
    p.block(2, 3, 13, m('woven_basket'))
    p.block(12, 3, 13, m('woven_basket'))
    p.block(7, 3, 14, m('decorative_mat'))
    p.block(7, 4, 14, m('hanging_fabric'), {'facing': 'south'})
    p.block(7, 6, 7, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})

    # Upper terrace volume at rear
    adobe_room(p, 4, 12, 10, 15, top=9, frieze_y=8)
    for y in range(3, 8):
        p.block(5, y, 14, 'ladder', {'facing': 'east', 'waterlogged': 'false'})
    p.block(6, 7, 14, 'air')
    parapet_ring(p, 1, 5, 13, 15, 7)
    parapet_ring(p, 4, 12, 10, 15, 9, corner_ornate=True)
    parapet_ring(p, 5, 2, 9, 5, 7, corner_ornate=True)
    p.save()


def build_gida_large():
    p = HausaPiece('gida_large', 19, 21)
    p.box(0, 2, 0, 18, 2, 20, 'packed_mud')
    p.box(8, 2, 0, 10, 2, 3, 'dirt_path')
    p.box(0, 3, 0, 18, 13, 20, 'air')

    # Main compound + monumental zaure entrance
    adobe_room(p, 1, 5, 17, 19, top=7, frieze_y=6)
    adobe_room(p, 6, 2, 12, 5, top=8, frieze_y=7)
    p.block(9, 5, 2, m('adobe_arch_pointed'), {'facing': 'north'})
    p.box(9, 3, 2, 9, 4, 2, 'air')
    p.block(9, 5, 5, m('hausa_door_frame'), {'facing': 'north'})
    base.door(p, 9, 5, 'dark_oak')
    for rx in (7, 11):
        p.block(rx, 4, 2, m('hausa_geometric_relief'), {'facing': 'north'})
        p.block(rx, 6, 2, m('hausa_decorated_adobe'))
    for wx in (3, 15):
        p.block(wx, 4, 5, m('hausa_window_frame'), {'facing': 'north'})
        p.block(wx, 5, 5, m('hausa_geometric_relief'), {'facing': 'north'})

    # Primary central courtyard (x=6..12, z=8..13) with arcaded gallery
    p.box(6, 3, 8, 12, 8, 13, 'air')
    p.box(8, 2, 9, 10, 2, 11, 'grass_block')
    p.block(9, 3, 10, 'flowering_azalea')
    for x in (6, 12):
        p.block(x, 3, 9, m('hausa_decorated_column'))
        p.block(x, 4, 9, m('hausa_decorated_column'))
        p.block(x, 5, 9, m('adobe_arch'), {'facing': 'east' if x == 6 else 'west'})

    # Enclosed side wings for 4 residents (butcher + 3 farmers)
    for wall_x in (5, 13):
        p.box(wall_x, 3, 6, wall_x, 6, 18, m('adobe_block'))
        base.door(p, wall_x, 8, 'dark_oak')
        base.door(p, wall_x, 15, 'dark_oak')
    resident_bed(p, 3, 8, 0, 'butcher')
    resident_bed(p, 15, 8, 1, 'farmer')
    resident_bed(p, 3, 15, 2, 'farmer')
    resident_bed(p, 15, 15, 3, 'farmer')

    for x, z in ((2, 12), (16, 12), (2, 17), (16, 17)):
        p.block(x, 3, z, m('clay_storage_jar'))
        p.block(x + (1 if x < 9 else -1), 3, z, m('woven_basket'))

    # Upper multi-level tower & terrace (x=6..12, z=15..19)
    adobe_room(p, 6, 15, 12, 19, top=10, frieze_y=9)
    for y in range(3, 8):
        p.block(7, y, 18, 'ladder', {'facing': 'east', 'waterlogged': 'false'})
    p.block(8, 7, 18, 'air')
    p.block(9, 8, 17, m('decorative_mat'))
    p.block(9, 9, 18, m('hanging_fabric'), {'facing': 'south'})
    parapet_ring(p, 1, 5, 17, 19, 7)
    parapet_ring(p, 6, 2, 12, 5, 8, corner_ornate=True)
    parapet_ring(p, 6, 15, 12, 19, 10, corner_ornate=True)
    p.save()


def build_mosque():
    p = HausaPiece('mosque', 17, 15)
    p.box(0, 2, 0, 16, 2, 14, 'packed_mud')
    p.box(7, 2, 0, 9, 2, 2, 'dirt_path')
    p.box(0, 3, 0, 16, 22, 14, 'air')

    # Main prayer hall (x=2..14, z=5..13)
    adobe_room(p, 2, 5, 14, 13, top=9, frieze_y=8)
    # Front arcaded portico (z=3..5)
    for x in (3, 6, 10, 13):
        p.block(x, 3, 3, m('hausa_decorated_column'))
        p.block(x, 4, 3, m('hausa_decorated_column'))
        p.block(x, 5, 3, m('adobe_arch_pointed'), {'facing': 'north'})
    p.block(8, 3, 3, m('hausa_decorated_column'))
    p.block(8, 4, 3, m('hausa_decorated_column'))
    p.box(3, 6, 3, 13, 6, 5, m('adobe_bricks'))
    p.box(3, 7, 3, 13, 7, 3, m('hausa_horizontal_frieze'), {'facing': 'north'})
    p.block(8, 5, 5, m('adobe_arch_pointed'), {'facing': 'north'})
    p.box(8, 3, 5, 8, 4, 5, 'air')

    # Interior prayer mats & quiet mihrab niche
    for x in range(4, 13):
        for z in range(7, 12):
            p.block(x, 3, z, m('decorative_mat'))
    p.block(8, 4, 13, m('adobe_arch_pointed'), {'facing': 'south'})
    p.block(8, 5, 13, m('hausa_geometric_relief'), {'facing': 'south'})
    p.block(6, 7, 8, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})
    p.block(10, 7, 8, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})

    # Rounded mudbrick dome (y=10..12) centered at (8, 9)
    for x in range(5, 12):
        for z in range(6, 13):
            p.block(x, 9, z, m('adobe_block'))
    for x in (6, 7, 8, 9, 10):
        p.block(x, 10, 6, m('adobe_dome'), {'facing': 'north'})
        p.block(x, 10, 12, m('adobe_dome'), {'facing': 'south'})
    for z in (7, 8, 9, 10, 11):
        p.block(5, 10, z, m('adobe_dome'), {'facing': 'west'})
        p.block(11, 10, z, m('adobe_dome'), {'facing': 'east'})
    p.box(6, 10, 7, 10, 10, 11, m('adobe_block'))
    for x in (7, 8, 9):
        p.block(x, 11, 7, m('adobe_dome'), {'facing': 'north'})
        p.block(x, 11, 11, m('adobe_dome'), {'facing': 'south'})
    for z in (8, 9, 10):
        p.block(6, 11, z, m('adobe_dome'), {'facing': 'west'})
        p.block(10, 11, z, m('adobe_dome'), {'facing': 'east'})
    p.box(7, 11, 8, 9, 11, 10, m('adobe_block'))
    p.block(8, 12, 9, m('adobe_dome_cap'))

    # Integrated minaret at (12..15, 3..6) rising to y=18
    adobe_room(p, 12, 3, 15, 6, top=17, frieze_y=16)
    p.block(11, 3, 4, m('adobe_buttress'), {'facing': 'west'})
    p.block(13, 13, 3, m('hausa_window_frame'), {'facing': 'north'})
    p.block(15, 13, 4, m('hausa_window_frame'), {'facing': 'east'})
    for y in range(3, 17):
        p.block(14, y, 5, 'ladder', {'facing': 'west', 'waterlogged': 'false'})
    p.block(13, 18, 4, m('adobe_dome_cap'))
    parapet_ring(p, 2, 5, 14, 13, 9, corner_ornate=True)
    parapet_ring(p, 12, 3, 15, 6, 17, corner_ornate=True)
    p.save()


def build_royal_palace():
    p = HausaPiece('royal_palace', 19, 17)
    p.box(0, 2, 0, 18, 2, 16, 'packed_mud')
    p.box(8, 2, 0, 10, 2, 3, 'dirt_path')
    p.box(0, 3, 0, 18, 16, 16, 'air')

    # Main palace volume (x=1..17, z=4..15)
    adobe_room(p, 1, 4, 17, 15, top=9, frieze_y=8)
    # Monumental central entry & stairs
    p.box(7, 3, 2, 11, 3, 3, 'adobe_stairs' if False else m('adobe_stairs'), {'facing': 'south', 'half': 'bottom', 'shape': 'straight', 'waterlogged': 'false'})
    p.block(9, 5, 4, m('adobe_arch_pointed'), {'facing': 'north'})
    p.block(9, 6, 4, m('hausa_decorated_adobe'))
    p.box(9, 3, 4, 9, 4, 4, 'air')
    p.block(8, 4, 4, m('hausa_geometric_relief'), {'facing': 'north'})
    p.block(10, 4, 4, m('hausa_geometric_relief'), {'facing': 'north'})

    # Two integrated flanking towers (x=1..4 and x=14..17, z=3..7) up to y=13
    for tx0 in (1, 14):
        adobe_room(p, tx0, 3, tx0 + 3, 7, top=13, frieze_y=12)
        p.block(tx0 + 1, 3, 2, m('adobe_buttress'), {'facing': 'north'})
        p.block(tx0 + 2, 3, 2, m('adobe_buttress'), {'facing': 'north'})
        p.block(tx0 + 1, 10, 3, m('hausa_window_frame'), {'facing': 'north'})
        parapet_ring(p, tx0, 3, tx0 + 3, 7, 13, corner_ornate=True)

    # Interior: reception hall, inner shaded courtyard, administrative & leader chambers
    p.box(6, 3, 8, 12, 9, 11, 'air')  # central courtyard
    p.block(9, 3, 9, 'water', {'level': '0'})
    for dx, dz in ((-1, 0), (1, 0), (0, -1), (0, 1)):
        p.block(9 + dx, 3, 9 + dz, m('adobe_slab'), {'type': 'bottom', 'waterlogged': 'false'})
    for x in (6, 12):
        p.block(x, 3, 9, m('hausa_decorated_column'))
        p.block(x, 4, 9, m('hausa_decorated_column'))
    # Rear leader dais & administrative rooms
    p.box(5, 3, 12, 13, 6, 12, m('adobe_block'))
    p.block(9, 5, 12, m('adobe_arch_pointed'), {'facing': 'north'})
    p.box(9, 3, 12, 9, 4, 12, 'air')
    p.block(9, 3, 14, m('decorative_mat'))
    p.block(9, 4, 15, m('hanging_fabric'), {'facing': 'south'})
    p.fixture(6, 3, 14, 'lectern', {'facing': 'east', 'has_book': 'false', 'powered': 'false'})
    p.block(12, 3, 14, 'chest', {'facing': 'west', 'type': 'single', 'waterlogged': 'false'},
            n.Compound({'id': n.String('minecraft:chest')}))
    p.block(3, 3, 13, m('clay_storage_jar'))
    p.block(15, 3, 13, m('clay_storage_jar'))
    p.block(9, 7, 6, 'lantern', {'hanging': 'true', 'waterlogged': 'false'})
    parapet_ring(p, 1, 4, 17, 15, 9, corner_ornate=True)
    p.save()


def build_market():
    p = HausaPiece('suq_market', 15, 13)
    p.box(0, 2, 0, 14, 2, 12, 'packed_mud')
    p.box(6, 2, 0, 8, 2, 12, 'dirt_path')
    p.box(0, 3, 0, 14, 9, 12, 'air')

    # Rear adobe storehouse & artisan arcade (z=8..11)
    adobe_room(p, 1, 8, 13, 11, top=7, frieze_y=6)
    for ax in (4, 7, 10):
        p.block(ax, 5, 8, m('adobe_arch'), {'facing': 'north'})
        p.box(ax, 3, 8, ax, 4, 8, 'air')
    # Preserve all 3 required market POIs: 2 looms + 1 smoker
    p.block(3, 3, 10, 'loom')
    p.block(5, 3, 10, 'loom')
    p.fixture(11, 3, 10, 'smoker', {'facing': 'north', 'lit': 'true'})
    p.block(9, 3, 10, 'barrel', {'facing': 'north', 'open': 'false'}, n.Compound({'id': n.String('minecraft:barrel')}))
    p.block(7, 3, 10, m('clay_storage_jar'))
    parapet_ring(p, 1, 8, 13, 11, 7)

    # 4 Covered market stalls along left & right aisles
    for sx, face in ((2, 'east'), (12, 'west')):
        for sz in (3, 6):
            p.block(sx, 5, sz, m('market_awning'), {'facing': face})
            p.block(sx, 5, sz + 1, m('market_awning'), {'facing': face})
            p.block(sx, 3, sz, 'oak_slab', {'type': 'top', 'waterlogged': 'false'})
            p.block(sx, 3, sz + 1, m('woven_basket'))
            p.block(sx + (1 if sx == 2 else -1), 3, sz, m('clay_storage_jar'))
    p.block(2, 4, 3, 'pumpkin')
    p.block(12, 4, 3, 'hay_block', {'axis': 'y'})
    p.block(7, 5, 5, m('hanging_fabric'), {'facing': 'north'})
    p.save()


def build_granary():
    p = HausaPiece('granary_court', 13, 13)
    p.box(0, 2, 0, 12, 2, 12, 'packed_mud')
    p.box(5, 2, 0, 7, 2, 6, 'dirt_path')
    p.box(0, 3, 0, 12, 11, 12, 'air')

    # 3 rounded adobe silos with conical thatch roofs (reusing Guarani thatch!)
    silos = [(3, 4, 7), (9, 4, 8), (6, 9, 6)]
    for cx, cz, top in silos:
        for x in range(cx - 1, cx + 2):
            for z in range(cz - 1, cz + 2):
                p.box(x, 3, z, x, top, z, m('adobe_bricks'))
        p.box(cx, 3, cz, cx, top - 1, cz, 'air')
        p.block(cx, 3, cz - 1, 'air')
        p.block(cx, 4, cz - 1, 'air')
        p.block(cx, 3, cz, m('woven_basket'))
        # Conical thatch roof
        for x in range(cx - 1, cx + 2):
            p.block(x, top + 1, cz - 2, m('conical_thatch_roof'), {'facing': 'south'})
            p.block(x, top + 1, cz + 2, m('conical_thatch_roof'), {'facing': 'north'})
        for z in range(cz - 1, cz + 2):
            p.block(cx - 2, top + 1, z, m('conical_thatch_roof'), {'facing': 'east'})
            p.block(cx + 2, top + 1, z, m('conical_thatch_roof'), {'facing': 'west'})
        p.box(cx - 1, top + 1, cz - 1, cx + 1, top + 1, cz + 1, m('thatch_block'))
        p.block(cx, top + 2, cz, m('thatch_slab'), {'type': 'bottom', 'waterlogged': 'false'})

    # Agricultural plots & 4 composters (preserving POIs)
    for x in (2, 4, 8, 10):
        p.block(x, 3, 1, 'composter', {'level': '2'})
    for x in range(1, 4):
        for z in range(8, 12):
            p.block(x, 2, z, 'farmland', {'moisture': '7'})
            p.block(x, 3, z, 'wheat', {'age': '7'})
    p.block(2, 2, 10, 'water', {'level': '0'})
    p.block(2, 3, 10, 'moss_carpet')
    p.block(10, 3, 9, m('clay_storage_jar'))
    p.save()


def build_city_gate():
    p = HausaPiece('city_gate', 21, 9)
    p.box(0, 2, 0, 20, 2, 8, 'packed_mud')
    p.box(8, 2, 0, 12, 2, 8, 'dirt_path')
    p.box(0, 3, 0, 20, 14, 8, 'air')

    # Outer wall wings (x=0..2 and x=18..20)
    for x in (0, 1, 2, 18, 19, 20):
        p.box(x, 3, 4, x, 7, 4, m('adobe_bricks'))
        p.block(x, 8, 4, m('adobe_parapet'), {'facing': 'north'})

    # Two robust flanking towers (x=3..7 and x=13..17, z=2..6)
    for tx0 in (3, 13):
        adobe_room(p, tx0, 2, tx0 + 4, 6, top=11, frieze_y=10)
        p.block(tx0 + 1, 3, 1, m('adobe_buttress'), {'facing': 'north'})
        p.block(tx0 + 3, 3, 1, m('adobe_buttress'), {'facing': 'north'})
        p.block(tx0 + 2, 7, 2, m('hausa_window_frame'), {'facing': 'north'})
        for y in range(3, 11):
            p.block(tx0 + 2, y, 5, 'ladder', {'facing': 'north', 'waterlogged': 'false'})
        parapet_ring(p, tx0, 2, tx0 + 4, 6, 11, corner_ornate=True)

    # Monumental central arch & recessed passage (x=8..12)
    p.box(8, 8, 2, 12, 10, 6, m('adobe_block'))
    p.box(8, 9, 2, 12, 9, 2, m('hausa_horizontal_frieze'), {'facing': 'north'})
    p.box(8, 9, 6, 12, 9, 6, m('hausa_horizontal_frieze'), {'facing': 'south'})
    for z in (2, 4, 6):
        p.block(8, 7, z, m('adobe_arch_corner'), {'facing': 'east'})
        p.block(12, 7, z, m('adobe_arch_corner'), {'facing': 'west'})
        for x in (9, 10, 11):
            p.block(x, 7, z, m('adobe_arch_pointed'), {'facing': 'north' if z == 2 else 'south'})
    for x in (9, 10, 11):
        p.block(x, 3, 4, 'dark_oak_fence_gate', {'facing': 'south', 'open': 'true', 'in_wall': 'false', 'powered': 'false'})
    parapet_ring(p, 8, 2, 12, 6, 10)
    p.save()


def build_plaza():
    p = HausaPiece('adobe_plaza', 15, 15)
    mid = 7
    for x in range(15):
        for z in range(15):
            dist = ((x - mid) ** 2 + (z - mid) ** 2) ** 0.5
            mat = 'coarse_dirt' if dist <= 6.5 and (x + z) % 4 == 0 else ('packed_mud' if dist <= 6.5 else 'grass_block')
            p.block(x, 2, z, mat)
            p.box(x, 3, z, x, 9, z, 'air')

    # Central stone/adobe community fountain (water recessed at y=2 inside basin so it never overflows)
    for x in range(mid - 1, mid + 2):
        for z in range(mid - 1, mid + 2):
            p.block(x, 2, z, m('adobe_bricks'))
            p.block(x, 3, z, m('adobe_slab'), {'type': 'bottom', 'waterlogged': 'false'})
    p.block(mid, 2, mid, 'water', {'level': '0'})
    p.block(mid, 3, mid, m('hausa_decorated_column'))
    p.block(mid, 4, mid, 'lantern', {'hanging': 'false', 'waterlogged': 'false'})

    # Benches, clay jars & shade posts
    for bx, bz in ((mid - 3, mid), (mid + 3, mid), (mid, mid - 3), (mid, mid + 3)):
        p.block(bx, 3, bz, 'dark_oak_slab', {'type': 'bottom', 'waterlogged': 'false'})
    for cx, cz in ((3, 3), (11, 3), (3, 11), (11, 11)):
        p.block(cx, 3, cz, m('clay_storage_jar'))
        p.block(cx + (1 if cx < 7 else -1), 3, cz, m('woven_basket'))
    p.save()


if __name__ == '__main__':
    build_gida_small()
    build_gida_medium()
    build_gida_large()
    build_mosque()
    build_royal_palace()
    build_market()
    build_granary()
    build_city_gate()
    build_plaza()
    base.write_json(base.ROOT / 'docs/villages-1800-hausa.json', {
        'templates': base.MANIFEST,
        'workplaces': WORKPLACES,
        'roles': ROLES,
    })
    print(f'Hausa rev18: {len(base.MANIFEST)} rebuilt templates generated.')
