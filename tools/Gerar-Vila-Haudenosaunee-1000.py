"""Generate the Haudenosaunee palisaded village from the supplied reference."""
from importlib.util import module_from_spec, spec_from_file_location
from pathlib import Path
import json

spec = spec_from_file_location('vilas700', Path(__file__).with_name('Gerar-Vilas-700.py'))
base = module_from_spec(spec)
spec.loader.exec_module(base)
n = base.n

CULTURE = 'haudenosaunee'
CULTURE_PATH = f'{base.NS}:modular/{CULTURE}'
LOG = 'dark_oak_log'
BEAM = 'stripped_spruce_log'
BOARD = 'spruce_planks'
SLAB = {'type': 'bottom', 'waterlogged': 'false'}
FIRE = {'facing': 'north', 'lit': 'true', 'signal_fire': 'false', 'waterlogged': 'false'}
FENCE_JOIN = 'minecraft:dark_oak_log[axis=y]'
SLOTS = (
    (7, 0, 'north_up', 'bark_longhouse_large'),
    (22, 0, 'north_up', 'arched_council_house'),
    (29, 7, 'east_up', 'palisade_gate'),
    (29, 22, 'east_up', 'stilt_granary'),
    (22, 29, 'south_up', 'bark_longhouse_medium'),
    (7, 29, 'south_up', 'open_workshop'),
    (0, 22, 'west_up', 'three_sisters_field'),
    (0, 7, 'west_up', 'bark_longhouse_small'),
)
CORNER_OWNERS = {entry[3] for entry in SLOTS[::2]}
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


def banner(p, x, y, z, facing):
    # White branching motif built from vanilla banner patterns.
    patterns = n.List[n.Compound]([
        n.Compound({'Pattern': n.String(pattern), 'Color': n.Int(0)})
        for pattern in ('ts', 'cs', 'bt', 'bts')
    ])
    p.block(x, y, z, 'purple_wall_banner', {'facing': facing}, n.Compound({
        'id': n.String('minecraft:banner'), 'Patterns': patterns,
    }))


def path(p, x0, z0, x1, z1, material='packed_mud'):
    base.ground(p, x0, z0, x1, z1, material)
    p.box(x0, 3, z0, x1, 5, z1, 'air')


def palisade_post(p, x, z, height=6):
    base.column(p, x, z, height, LOG)
    p.block(x, height+1, z, 'spruce_slab', SLAB)


def lot(name):
    p = base.Piece(CULTURE, name, 15, 25)
    path(p, 0, 0, 14, 2)
    path(p, 5, 3, 9, 5)
    p.connector(7, 3, 0, 'north_up')
    if name != 'palisade_gate':
        base.ground(p, 0, 24, 14, 24, 'coarse_dirt')
        for x in range(15):
            palisade_post(p, x, 24, 6+(x%3==1))
        if name in CORNER_OWNERS:
            p.connector(14, 3, 24, 'east_up', f'{CULTURE_PATH}/palisade_corner_lot', final=FENCE_JOIN)
    return p


def corner():
    p = base.Piece(CULTURE, 'palisade_corner', 25, 25)
    base.ground(p, 0, 24, 24, 24, 'coarse_dirt')
    base.ground(p, 24, 0, 24, 23, 'coarse_dirt')
    for i in range(25):
        palisade_post(p, i, 24, 6+(i%3==1))
        palisade_post(p, 24, i, 6+(i%3==0))
    p.connector(0, 3, 24, 'west_up', final=FENCE_JOIN)
    for x,z in ((2,23),(23,2),(23,23)):
        p.block(x, 2, z, 'coarse_dirt')
        p.block(x, 3, z, 'cobblestone_wall')
        base.lamp(p, x, 4, z)
    p.save()


def arch(p, x0, z0, x1, z1, y, profile, closed=True):
    """Longitudinal bark courses with full ribs and sealed gable ends."""
    assert len(profile) == x1-x0+1
    for i, lift in enumerate(profile):
        x = x0+i
        side = min(profile[max(0,i-1)],profile[min(i+1,len(profile)-1)])
        for z in range(z0, z1+1):
            rib = z in (z0,z1) or (z-z0)%4==0
            bottom = min(lift,side)
            p.box(x,y+bottom,z,x,y+lift,z,BEAM if rib else LOG,{'axis':'x' if rib else 'z'})
        if closed and lift > 0:
            for z in (z0+1,z1-1):
                p.box(x, y, z, x, y+lift-1, z, BOARD)


def longhouse(size, width, front, back, beds):
    name = f'bark_longhouse_{size}'
    p = lot(name)
    lo, hi = 7-width//2, 7+width//2
    path(p, lo, front-2, hi, back, BOARD)
    p.box(lo, 3, front, hi, 6, back, BOARD)
    p.box(lo+1, 3, front+1, hi-1, 6, back-1, 'air')
    for x in (lo,hi):
        for z in (*range(front,back,4),back):
            base.column(p,x,z,6,LOG)
    for z in (front,back):
        for x in (6,8):
            base.column(p,x,z,6,BEAM)
    base.door(p,7,front,'dark_oak')
    for i, ((x,z), job) in enumerate(zip(beds, ROLES[name], strict=True)):
        p.bed_and_resident(x,z,i+(size=='small'),initial_job=f'minecraft:{job}',bed_color='purple')
        p.block(x+(1 if x<7 else -1),3,z,'spruce_slab',SLAB)
    profile = {7:(0,2,3,4,3,2,0),9:(0,1,3,4,4,4,3,1,0),11:(0,1,2,3,4,4,4,3,2,1,0)}[width]
    arch(p,lo,front-1,hi,back+1,7,profile)
    # A solid inner crown lets MCA detect the entire room without seeing roof seams.
    p.box(lo,7,front,hi,7,back,BOARD)
    for z in range(front+3,back,5):
        base.lamp(p,7,6,z,True)
    banner(p,7,6,front-1,'north')
    p.save()


def council():
    p = lot('arched_council_house')
    path(p, 2, 3, 12, 21, BOARD)
    for x in (2,12):
        p.box(x,3,7,x,6,20,'dark_oak_planks')
        for z in (5,9,13,17,20):
            base.column(p,x,z,6,LOG)
    p.box(2,3,20,12,6,20,BOARD)
    for x in (3,11):
        p.box(x,3,9,x,3,18,'spruce_slab',SLAB)
        for z in (6,14):
            base.lamp(p,x,6,z,True)
    for x in (5,9):
        base.column(p,x,5,6,BEAM)
    p.box(2,6,5,12,6,5,BEAM,{'axis':'x'})
    arch(p,1,4,13,21,7,(0,1,2,3,4,5,5,5,4,3,2,1,0))
    banner(p,7,6,4,'north')
    p.block(7,2,12,'mossy_cobblestone')
    p.block(7,3,12,'campfire',dict(FIRE,lit='false'))
    for x,z in ((6,12),(8,12),(7,11),(7,13)):
        p.block(x,3,z,'cobblestone_slab',SLAB)
    # The council hall stays open. Its enclosed archive is a native library worksite.
    p.box(8,3,8,12,7,14,BOARD)
    p.box(9,3,9,11,6,13,'air')
    base.door(p,10,8,'dark_oak')
    for x in (10,11):
        p.box(x,3,13,x,4,13,'bookshelf')
    p.fixture(11,3,11,'lectern',{'facing':'north','has_book':'false','powered':'false'})
    base.lamp(p,9,6,11,True)
    p.save()


def granary():
    p = lot('stilt_granary')
    path(p,3,5,11,19,'coarse_dirt')
    for x in (3,11):
        for z in (9,17):
            base.column(p,x,z,9,LOG)
    p.box(3,6,9,11,6,17,BOARD)
    p.box(3,7,9,11,9,17,BOARD)
    p.box(4,7,10,10,9,16,'air')
    for x in (3,11):
        for z in (11,15):
            base.column(p,x,z,9,BEAM,y=7)
    for z in range(6,10):
        p.block(7,2+(z-6),z,BOARD)
        base.stair(p,7,3+(z-6),z,'spruce','south')
    base.door(p,7,9,'dark_oak',7)
    for x in (5,9):
        p.block(x,7,15,'chest',{'facing':'north','type':'single','waterlogged':'false'},
                n.Compound({'id':n.String('minecraft:chest')}))
        p.block(x,3,14,'hay_block',{'axis':'y'})
        base.lamp(p,x,6,10,True)
    arch(p,2,8,12,18,10,(0,0,1,2,2,3,2,2,1,0,0))
    p.save()


def workshop():
    p = lot('open_workshop')
    path(p,2,5,12,20,'coarse_dirt')
    for x in (2,12):
        for z in (6,12,18):
            base.column(p,x,z,7,LOG)
        p.box(x,7,6,x,7,18,BEAM,{'axis':'z'})
    p.box(2,7,6,12,7,6,BEAM,{'axis':'x'})
    arch(p,1,5,13,19,8,(0,0,1,1,2,2,2,2,2,1,1,0,0),closed=False)
    for x in (4,6):
        p.block(x,3,15,'fletching_table')
    p.block(10,3,15,'loom')
    p.block(10,3,12,'crafting_table')
    p.box(4,3,17,10,3,17,BOARD)
    for x,color in ((5,'purple'),(7,'white'),(9,'brown')):
        p.block(x,4,17,f'{color}_wool')
    for x in (2,12):
        base.lamp(p,x,6,12,True)
    banner(p,7,7,5,'north')
    p.save()


def field():
    p = lot('three_sisters_field')
    path(p,1,4,13,22,'coarse_dirt')
    for x in (1,13):
        p.box(x,3,6,x,3,21,'spruce_fence')
    p.box(1,3,21,13,3,21,'spruce_fence')
    for x in range(2,13):
        for z in range(9,20):
            if x == 7 or z == 14:
                continue
            if x in (4,10):
                p.block(x,2,z,'water',{'level':'0'})
            else:
                p.block(x,2,z,'farmland',{'moisture':'7'})
                if x in (3,11) and z%3==0:
                    p.block(x,3,z,'pumpkin')
                else:
                    p.block(x,3,z,'wheat' if x%2==0 else 'beetroots',{'age':'7' if x%2==0 else '3'})
    for x in (3,5,9,11):
        p.block(x,3,7,'composter',{'level':'2'})
    p.save()


def gate():
    p = lot('palisade_gate')
    path(p,5,3,9,24)
    base.ground(p,0,24,4,24,'coarse_dirt')
    base.ground(p,10,24,14,24,'coarse_dirt')
    for x in (*range(5),*range(10,15)):
        palisade_post(p,x,24,6+(x%3==1))
    for x0 in (1,10):
        base.ground(p,x0,18,x0+3,23,'coarse_dirt')
        for x in (x0,x0+3):
            for z in (18,23):
                base.column(p,x,z,9,LOG)
        p.box(x0,7,18,x0+3,7,23,BOARD)
        for z in (18,23):
            p.box(x0+1,8,z,x0+2,8,z,'spruce_fence')
        for x in (x0,x0+3):
            p.box(x,8,19,x,8,22,'spruce_fence')
        p.box(x0-1,10,17,x0+4,10,24,'spruce_slab',SLAB)
        p.box(x0,11,18,x0+3,11,23,BOARD)
        p.box(x0+1,12,19,x0+2,12,22,'spruce_slab',SLAB)
        p.block(x0+1,6,23,BEAM,{'axis':'x'})
        banner(p,x0+1,6,24,'south')
        p.block(x0+2,5,23,LOG,{'axis':'y'})
        p.block(x0+2,5,24,'wall_torch',{'facing':'south'})
    p.box(4,7,23,10,7,24,BEAM,{'axis':'x'})
    for x in range(5,10):
        palisade_post(p,x,24,8+(x in (5,9)))
        p.box(x,3,24,x,7,24,'air')
        p.block(x,7,24,BEAM,{'axis':'x'})
    if p.name in CORNER_OWNERS:
        p.connector(14,3,24,'east_up',f'{CULTURE_PATH}/palisade_corner_lot',final=FENCE_JOIN)
    p.save()


def plaza():
    p = base.Piece(CULTURE, 'ceremonial_plaza', 30, 30)
    path(p,0,0,29,29,'coarse_dirt')
    path(p,8,8,21,21)
    p.box(12,2,12,17,2,17,'mossy_cobblestone')
    p.box(13,2,13,16,2,16,'cobblestone')
    for x,z in ((14,14),(15,14),(14,15),(15,15)):
        p.block(x,3,z,'campfire',FIRE)
    for x in (13,16):
        p.box(x,3,13,x,3,16,'cobblestone_wall')
    for z in (13,16):
        p.box(14,3,z,15,3,z,'cobblestone_wall')
    for x,z,facing in ((10,10,'north'),(19,10,'north'),(10,19,'south'),(19,19,'south')):
        base.column(p,x,z,8,BEAM)
        p.box(x-1,7,z,x+1,7,z,BEAM,{'axis':'x'})
        dz = -1 if facing=='north' else 1
        for bx in (x-1,x+1):
            banner(p,bx,7,z+dz,facing)
        base.lamp(p,x,6,z+dz,True)
        p.box(x-1,3,z-dz,x+1,3,z-dz,'spruce_slab',SLAB)
    for x,z,face,name in SLOTS:
        base.pool(CULTURE,f'{name}_lot',[name])
        if face in ('north_up','south_up'):
            path(p,x-1,min(z,8),x+1,max(z,21))
        else:
            path(p,min(x,8),z-1,max(x,21),z+1)
        p.connector(x,3,z,face,f'{CULTURE_PATH}/{name}_lot')
    p.connector(15,3,10,'up_north',name='village_origin')
    p.save()


if __name__ == '__main__':
    longhouse('small',7,6,16,[(5,11)])
    longhouse('medium',9,5,20,[(4,11),(10,14)])
    longhouse('large',11,3,22,[(3,9),(11,9),(3,16),(11,16)])
    council()
    granary()
    workshop()
    field()
    gate()
    corner()
    base.pool(CULTURE,'palisade_corner_lot',['palisade_corner'])
    plaza()
    start = base.pool(CULTURE,'palisaded_start',['ceremonial_plaza'])
    structure = base.DATA/'worldgen/structure/haudenosaunee_village.json'
    config = json.loads(structure.read_text(encoding='utf-8'))
    config.update(start_pool=start, depth=2)
    base.write_json(structure,config)
    base.write_json(base.ROOT/'docs/villages-1000.json',{
        'templates':base.MANIFEST,'workplaces':WORKPLACES,'roles':ROLES,'slots':SLOTS,
    })
    print('Haudenosaunee: 10 templates, 13 placed modules, 7 residents.')
