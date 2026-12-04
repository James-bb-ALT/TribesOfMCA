"""Build the Guarani village lots from the supplied architecture board, using vanilla blocks."""
from importlib.util import module_from_spec, spec_from_file_location
from pathlib import Path

spec = spec_from_file_location('vilas700', Path(__file__).with_name('Gerar-Vilas-700.py'))
base = module_from_spec(spec)
spec.loader.exec_module(base)
Piece, ground, column, lamp, door = base.Piece, base.ground, base.column, base.lamp, base.door
CULTURE = 'guarani'
POST = 'stripped_jungle_log'
CLAY = 'terracotta'
RED = 'orange_terracotta'
SLAB = {'type':'bottom','waterlogged':'false'}

def piece(name, w, d):
    return Piece(CULTURE, name, w, d)

def floor(p, material='packed_mud'):
    ground(p,1,3,p.w-2,p.d-2,material)
    base.approach(p,3)
    p.box(1,3,3,p.w-2,5,p.d-2,'air')

def thatch(p, x0, z0, x1, z1, y, *, gables=False, steep=False):
    """Gable with overhanging eaves, straw rows, wood ridge and bamboo rafters."""
    for x in range(x0,x1+1):
        depth = min(x-x0,x1-x)
        lift = depth if steep else (depth+1)//2
        for z in range(z0,z1+1):
            p.block(x,y+lift,z,'hay_block',{'axis':'z'})
            if z in (z0,z1):
                p.block(x,y+lift,z,'bamboo_slab',SLAB)
                if gables and lift:
                    for yy in range(y,y+lift):
                        p.block(x,yy,z0+1 if z==z0 else z1-1,'bamboo_mosaic')
    peak=(x0+x1)//2
    peak_lift=(peak-x0) if steep else (peak-x0+1)//2
    p.box(peak,y+peak_lift+1,z0,peak,y+peak_lift+1,z1,POST,{'axis':'z'})
    for x in (x0,x1):
        p.box(x,y-1,z0,x,y-1,z1,'bamboo_trapdoor',
              {'facing':'north','half':'top','open':'false','powered':'false','waterlogged':'false'})

def earthen_room(p, x0,z0,x1,z1,top):
    for x in (x0,x1):
        p.box(x,3,z0,x,top,z1,RED)
        p.box(x,3,z0,x,3,z1,CLAY)
        for z in range(z0,z1+1,4):
            column(p,x,z,top,POST)
    for z in (z0,z1):
        p.box(x0,3,z,x1,top,z,RED)
        p.box(x0,3,z,x1,3,z,CLAY)
        for x in (x0,x1):
            column(p,x,z,top,POST)
    for x in (x0+1,x1-1):
        p.block(x,4,z0,'bamboo_fence')
    p.box(x0,top,z0,x1,top,z0,POST,{'axis':'x'})
    p.box(x0,top,z1,x1,top,z1,POST,{'axis':'x'})

def oga(size,w,d,beds):
    p=piece('oga_'+size,w,d)
    floor(p,'jungle_planks')
    top=7 if size=='large' else 6
    front=6 if size!='small' else 4
    back=d-3
    earthen_room(p,2,front,w-3,back,top)
    door(p,w//2,front,'bamboo')
    if size!='small':
        for x in (2,w-3):
            column(p,x,4,top,POST)
            p.block(x+1 if x==2 else x-1,3,5,'bamboo_mosaic_slab',SLAB)
        lamp(p,w//2,top,4,True)
    jobs={'small':('butcher',),'medium':('fisherman','fisherman'),
          'large':('butcher','farmer','farmer','farmer')}[size]
    for i,(x,z) in enumerate(beds):
        p.bed_and_resident(x,z,i if size!='small' else 1,initial_job='minecraft:'+jobs[i])
    if size=='large':
        # Low divider between both sleeping bays, with central aisle.
        p.box(3,3,11,5,4,11,'bamboo_mosaic')
        p.box(w-6,3,11,w-4,4,11,'bamboo_mosaic')
    p.block(w//2,3,back-1,'crafting_table')
    lamp(p,w//2,top,front+2,True)
    thatch(p,1,3,w-2,back+1,top+1,gables=True)
    p.box(2,top+1,front,w-3,top+1,back,'bamboo_planks')
    p.save()

def tatyi():
    p=piece('tatyi_communal_house',15,19)
    floor(p)
    # Broad open veranda in front of a hall with benches on both sides.
    earthen_room(p,2,8,12,16,7)
    p.box(4,3,8,10,6,8,'air')
    for x in (2,7,12):
        column(p,x,4,7,POST)
    p.box(2,7,4,12,7,4,POST,{'axis':'x'})
    for x in (3,11):
        p.box(x,3,10,x,3,14,'bamboo_mosaic_slab',SLAB)
        lamp(p,x,7,11,True)
    p.box(5,3,15,9,3,15,'bamboo_planks')
    thatch(p,1,3,13,17,8,gables=True)
    p.save()

def opy():
    p=piece('opy_prayer_house',13,16)
    floor(p)
    earthen_room(p,2,5,10,13,7)
    p.box(5,3,5,7,6,5,'air')
    # Stepped geometric trim inspired by the reference facade.
    for x,y in ((3,4),(3,5),(4,5),(8,5),(9,5),(9,4),(6,8),(5,9),(6,9),(7,9)):
        p.block(x,y,5,'white_terracotta')
    p.block(6,3,10,'campfire',{'facing':'north','lit':'false','signal_fire':'false','waterlogged':'false'})
    lamp(p,4,7,8,True)
    lamp(p,8,7,8,True)
    thatch(p,1,4,11,14,8,steep=True)
    p.save()

def kitchen():
    p=piece('kitchen_work_shelter',11,14)
    floor(p)
    for x in (2,8):
        for z in (4,11):
            column(p,x,z,6,POST)
        p.box(x,6,4,x,6,11,POST,{'axis':'z'})
    for z in (7,8):
        p.fixture(2,3,z,'smoker',{'facing':'east','lit':'false'})
    p.block(8,3,8,'crafting_table')
    p.block(8,3,9,'water_cauldron',{'level':'2'})
    p.box(4,2,7,6,2,9,'cobblestone')
    p.block(5,3,8,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})
    p.block(5,5,8,'chain',{'axis':'y','waterlogged':'false'})
    for x,z in ((4,8),(6,8),(5,7),(5,9)):
        p.block(x,3,z,'cobblestone_slab',SLAB)
    p.box(2,3,10,3,3,10,'bamboo_mosaic')
    p.box(7,3,11,8,3,11,'bamboo_mosaic')
    thatch(p,1,3,9,12,7)
    p.save()

def granary():
    p=piece('raised_granary',9,13)
    floor(p)
    for x in (2,6):
        for z in (6,10):
            column(p,x,z,9,POST)
    p.box(2,6,6,6,6,10,'jungle_planks')
    for x in (2,6):
        p.box(x,7,6,x,9,10,'bamboo_mosaic')
    for z in (6,10):
        p.box(2,7,z,6,9,z,'bamboo_mosaic')
    p.box(3,7,7,5,9,9,'air')
    door(p,4,6,'bamboo',7)
    column(p,4,6,5,POST)
    for y in range(3,7):
        p.block(4,y,5,'ladder',{'facing':'north','waterlogged':'false'})
    p.fixture(3,7,9,'barrel',{'facing':'up','open':'false'})
    p.fixture(5,7,9,'barrel',{'facing':'up','open':'false'})
    thatch(p,1,5,7,11,10,gables=True)
    p.save()

def farm():
    p=piece('farm_shelter',13,19)
    floor(p)
    for x in (1,11):
        p.box(x,3,5,x,3,17,'bamboo_fence')
    p.box(1,3,17,11,3,17,'bamboo_fence')
    for x in range(2,11):
        if x in (5,6,7): continue
        for z in range(5,12):
            p.block(x,2,z,'farmland',{'moisture':'7'})
            p.block(x,3,z,('wheat','carrots','potatoes')[(x+z//3)%3],{'age':str(4+(z%4))})
    for z in range(5,12):
        p.block(5,2,z,'water',{'level':'0'})
    for x in (2,10):
        for z in (12,16):
            column(p,x,z,6,POST)
    p.box(2,3,15,4,3,15,'bamboo_mosaic')
    p.block(3,4,15,'hay_block',{'axis':'x'})
    for z in (13,14,15):
        p.fixture(9,3,z,'composter',{'level':'2'})
    lamp(p,6,6,14,True)
    thatch(p,1,11,11,17,7)
    p.save()

if __name__=='__main__':
    oga('small',9,13,[(3,8)])
    oga('medium',11,16,[(3,10),(7,10)])
    oga('large',15,21,[(3,9),(11,9),(3,15),(11,15)])
    tatyi()
    opy()
    kitchen()
    granary()
    farm()
    jobs={'kitchen_work_shelter':'smoker','raised_granary':'barrel','farm_shelter':'composter'}
    base.roads_and_plaza(CULTURE,'opy_prayer_house',(),prefix='tekoa_',
        layout=(('oga_small','oga_large'),('kitchen_work_shelter','tatyi_communal_house'),
                ('oga_medium','raised_granary'),('farm_shelter','opy_prayer_house')))
    base.write_json(base.ROOT/'docs/villages-900.json',{'templates':base.MANIFEST,'jobs':jobs})
    print('Guarani: 13 modulos vanilla, 7 moradores, 8 lotes.')

