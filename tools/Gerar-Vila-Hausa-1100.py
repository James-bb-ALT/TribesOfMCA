"""Build a modular Hausa town using vanilla blocks."""
from importlib.util import module_from_spec, spec_from_file_location
from pathlib import Path
import json
spec=spec_from_file_location('villages',Path(__file__).with_name('Gerar-Vilas-700.py'))
base=module_from_spec(spec)
spec.loader.exec_module(base)
n=base.n
CULTURE='hausa'
PREFIX='tribesofmca:modular/hausa'
CLAY='orange_terracotta'
TRIM='cut_sandstone'
SLAB={'type':'bottom','waterlogged':'false'}
SLOTS=((9,0,'north_up','gida_large'),(28,0,'north_up','royal_palace'),
       (37,9,'east_up','city_gate'),(37,28,'east_up','mosque'),
       (28,37,'south_up','gida_medium'),(9,37,'south_up','suq_market'),
       (0,28,'west_up','granary_court'),(0,9,'west_up','gida_small'))
OWNERS={row[3] for row in SLOTS[::2]}
ROLES={'gida_small':('farmer',),'gida_medium':('shepherd','shepherd'),
       'gida_large':('butcher','farmer','farmer','farmer')}

def ground(p,x,z,x1,z1):
    base.ground(p,x,z,x1,z1,'sandstone')
    p.box(x,3,z,x1,5,z1,'air')

def trim(p,x0,z0,x1,z1,y):
    for x in range(x0,x1+1):
        for z in (z0,z1):
            p.block(x,y,z,TRIM)
            if (x-x0)%3==0:p.block(x,y+1,z,'sandstone_wall')
    for z in range(z0+1,z1):
        for x in (x0,x1):
            p.block(x,y,z,TRIM)
            if (z-z0)%3==0:p.block(x,y+1,z,'sandstone_wall')

def motif(p,x,y,z):
    for dx,dy in ((0,0),(-1,1),(1,1),(0,2)):
        p.block(x+dx,y+dy,z,'white_terracotta')

def banner(p,x,y,z,face='north'):
    p.block(x,y,z,'orange_wall_banner',{'facing':face},n.Compound({
        'id':n.String('minecraft:banner'),'Patterns':n.List[n.Compound]([
            n.Compound({'Pattern':n.String('mc'),'Color':n.Int(0)}),
            n.Compound({'Pattern':n.String('bo'),'Color':n.Int(0)})])}))

def wall(p,x,z):
    p.box(x,3,z,x,7,z,CLAY)
    p.block(x,7,z,TRIM)
    if (x+z)%3==0:p.block(x,8,z,'sandstone_wall')

def lot(name):
    p=base.Piece(CULTURE,name,19,25)
    ground(p,0,0,18,23)
    p.connector(9,3,0,'north_up')
    base.ground(p,0,24,18,24,'sandstone')
    for x in range(19):wall(p,x,24)
    if name in OWNERS:
        p.connector(18,3,24,'east_up',PREFIX+'/wall_corner_lot',
                    final='minecraft:orange_terracotta')
    return p

def room(p,x0,z0,x1,z1,top=7,entry=None):
    p.box(x0,3,z0,x1,top,z1,CLAY)
    p.box(x0+1,3,z0+1,x1-1,top-1,z1-1,'air')
    p.box(x0,top,z0,x1,top,z1,'smooth_sandstone')
    trim(p,x0,z0,x1,z1,top+1)
    if entry is not None:base.door(p,entry,z0,'dark_oak')
    for x in (x0,x1):
        p.box(x,3,z0,x,top,z0,TRIM)

def arch(p,cx,z,y,width=3,height=4):
    half=width//2
    p.box(cx-half,y,z,cx+half,y+height-1,z,'air')
    p.box(cx-half+1,y+height,z,cx+half-1,y+height,z,'air')
    for x,face in ((cx-half-1,'east'),(cx+half+1,'west')):
        p.box(x,y,z,x,y+height,z,TRIM)
        base.stair(p,x,y+height,z,'sandstone',face)

def gida(size,bed_locations):
    p=lot('gida_'+size)
    # Rooms surround an open planted courtyard.
    right=12 if size=='small' else 16
    back=21 if size=='large' else 19
    court=8 if size=='small' else 12
    entry=7 if size=='small' else 9
    room(p,2,5,right,back,7,entry)
    p.box(6,4,9,court,9,15,'air')
    p.box(6,3,9,court,3,15,'air')
    p.box(7,2,10,court-1,2,14,'grass_block')
    p.block(entry,3,12,'flowering_azalea')
    # Side bays remain enclosed for MCA room scanning.
    p.box(6,3,8,court,6,8,CLAY)
    base.door(p,entry,8,'dark_oak')
    for x in (6,court):
        p.box(x,3,9,x,6,15,CLAY)
    p.box(6,3,16,court,6,16,CLAY)
    for x in (5,court+1):
        base.door(p,x,10,'dark_oak')
    for index,((x,z),job) in enumerate(zip(bed_locations,ROLES[p.name],strict=True)):
        p.bed_and_resident(x,z,index,initial_job='minecraft:'+job)
    # Shade at entrance and contrasting facade relief.
    for x in (entry-3,entry+3):
        base.column(p,x,3,6,'dark_oak_log')
    p.box(entry-3,7,2,entry+3,7,4,'dark_oak_slab',SLAB)
    motif(p,4,4,5)
    motif(p,right-2,4,5)
    base.lamp(p,entry,6,6,True)
    for x,z in ((4,9),(right-2,9),(4,18),(right-2,18)):base.lamp(p,x,6,z,True)
    if size=='large':
        room(p,7,17,11,21,11,9)
        for y in range(3,9):
            p.block(8,y,20,'ladder',{'facing':'east','waterlogged':'false'})
        p.box(9,7,20,9,8,20,'air')
    p.save()

def dome(p,cx,cz,y,r):
    for dy in range(r+1):
        radius=max(0,r-dy)
        for x in range(cx-radius,cx+radius+1):
            for z in range(cz-radius,cz+radius+1):
                if (x-cx)**2+(z-cz)**2<=radius*radius+1:
                    p.block(x,y+dy,z,'smooth_sandstone')
    p.block(cx,y+r+1,cz,'lightning_rod',{'facing':'up','powered':'false','waterlogged':'false'})

def mosque():
    p=lot('mosque')
    room(p,2,7,16,21,8,9)
    # Arched colonnade across the courtyard-facing facade.
    p.box(2,3,4,16,7,6,CLAY)
    for x in (5,9,13):
        arch(p,x,4,3,3,3)
        p.box(x-1,3,5,x+1,5,6,'air')
    p.box(2,8,4,16,8,8,'smooth_sandstone')
    trim(p,2,4,16,21,9)
    p.box(4,3,12,14,3,18,'orange_carpet')
    dome(p,8,15,9,4)
    # Minaret, door, vertical access and open upper chamber.
    room(p,13,5,16,9,18,14)
    p.box(14,4,6,15,17,8,'air')
    for y in range(3,18):
        p.block(15,y,8,'ladder',{'facing':'west','waterlogged':'false'})
    p.box(14,14,5,15,16,5,'air')
    dome(p,14,7,20,2)
    motif(p,14,9,5)
    base.lamp(p,9,7,10,True)
    p.save()

def palace():
    p=lot('royal_palace')
    room(p,1,5,17,22,9)
    p.box(6,3,10,12,9,17,'air')
    p.box(6,2,10,12,2,17,'sandstone')
    p.block(9,3,14,'water_cauldron',{'level':'3'})
    for x0 in (1,13):
        room(p,x0,5,x0+4,10,13)
        motif(p,x0+2,6,5)
    arch(p,9,5,3,5,5)
    for x in (6,12):
        banner(p,x,8,4)
    p.box(7,3,19,11,3,20,'dark_oak_planks')
    p.block(9,4,20,'orange_wool')
    p.block(9,5,21,'white_terracotta')
    base.lamp(p,5,7,13,True)
    base.lamp(p,13,7,13,True)
    p.save()

def market():
    p=lot('suq_market')
    room(p,2,17,16,22,7,9)
    for x,color in ((3,'orange'),(10,'white')):
        for xx in (x,x+5):
            for z in (5,12):base.column(p,xx,z,6,'dark_oak_log')
        for xx in range(x,x+6):
            p.box(xx,7,4,xx,7,13,('white' if xx%2 else color)+'_wool')
        p.box(x,3,10,x+5,3,10,'dark_oak_planks')
    for x in (4,6):p.block(x,3,8,'loom',{'facing':'north'})
    p.fixture(12,3,8,'smoker',{'facing':'north','lit':'false'})
    for x in (4,12):
        p.block(x,3,20,'chest',{'facing':'north','type':'single','waterlogged':'false'},
                n.Compound({'id':n.String('minecraft:chest')}))
    base.lamp(p,9,6,18,True)
    p.save()

def granary():
    p=lot('granary_court')
    for cx,cz,r in ((5,9,3),(13,9,3),(9,18,3)):
        for x in range(cx-r,cx+r+1):
            for z in range(cz-r,cz+r+1):
                d=(x-cx)**2+(z-cz)**2
                if d<=r*r:
                    p.box(x,3,z,x,6,z,CLAY)
                    if d<(r-1)**2:p.box(x,3,z,x,5,z,'air')
        base.door(p,cx,cz-r,'dark_oak')
        dome(p,cx,cz,7,r+1)
        p.block(cx,3,cz,'hay_block',{'axis':'y'})
    for x in (2,4,14,16):
        p.block(x,3,3,'composter',{'level':'2'})
    for x in (1,2,3,15,16,17):
        for z in range(14,22):
            p.block(x,2,z,'farmland',{'moisture':'7'})
            p.block(x,3,z,'wheat',{'age':'7'})
    for x in (4,14):
        p.box(x,2,14,x,2,21,'water',{'level':'0'})
    p.save()

def gate():
    p=lot('city_gate')
    for x0 in (2,12):
        room(p,x0,17,x0+4,23,13)
        motif(p,x0+2,6,16)
    p.box(6,9,22,12,11,24,CLAY)
    for z in (22,23,24):arch(p,9,z,3,5,5)
    # A five-block opening through the city boundary.
    p.box(7,3,24,11,8,24,'air')
    p.box(7,2,22,11,2,24,'sandstone')
    for x in (5,13):banner(p,x,9,24,'south')
    if p.name in OWNERS:p.connector(18,3,24,'east_up',PREFIX+'/wall_corner_lot',final='minecraft:orange_terracotta')
    p.save()

def corner():
    p=base.Piece(CULTURE,'wall_corner',25,25)
    for x,z in [(i,24) for i in range(25)]+[(24,i) for i in range(24)]:
        base.ground(p,x,z,x,z,'sandstone')
        wall(p,x,z)
    p.connector(0,3,24,'west_up',final='minecraft:orange_terracotta')
    p.save()

def plaza():
    p=base.Piece(CULTURE,'adobe_plaza',38,38)
    ground(p,0,0,37,37)
    p.box(15,2,15,22,2,22,'cut_sandstone')
    for x,z in ((15,15),(22,15),(15,22),(22,22)):p.block(x,3,z,'sandstone_wall')
    p.box(17,3,17,20,3,20,'smooth_sandstone')
    p.box(18,3,18,19,3,19,'water',{'level':'0'})
    for x,z in ((8,8),(29,8),(8,29),(29,29)):
        p.box(x-1,2,z-1,x+1,2,z+1,'grass_block')
        p.block(x,3,z,'azalea')
        base.column(p,x+2,z,4,'sandstone_wall')
        base.lamp(p,x+2,5,z)
    for x,z,face,name in SLOTS:
        base.pool(CULTURE,name+'_lot',[name])
        p.connector(x,3,z,face,PREFIX+'/'+name+'_lot')
    p.connector(19,3,12,'up_north',name='village_origin')
    p.save()

if __name__=='__main__':
    gida('small',[(4,13)])
    gida('medium',[(4,13),(14,13)])
    gida('large',[(4,13),(14,13),(4,18),(14,18)])
    mosque()
    palace()
    market()
    granary()
    gate()
    corner()
    base.pool(CULTURE,'wall_corner_lot',['wall_corner'])
    plaza()
    start=base.pool(CULTURE,'adobe_start',['adobe_plaza'])
    target=base.DATA/'worldgen/structure/hausa_village.json'
    cfg=json.loads(target.read_text())
    cfg.update(start_pool=start,depth=2)
    base.write_json(target,cfg)
    base.write_json(base.ROOT/'docs/villages-1100.json',{'templates':base.MANIFEST,'roles':ROLES})
    print('Hausa: 10 templates, 13 pieces, 7 residents.')

