"""Generate modular Maya architecture inspired by the supplied reference."""
from importlib.util import module_from_spec,spec_from_file_location
from pathlib import Path
import json
spec=spec_from_file_location('base',Path(__file__).with_name('Gerar-Vilas-700.py'))
base=module_from_spec(spec)
spec.loader.exec_module(base)
n=base.n
CULTURE='maya'
PREFIX='tribesofmca:modular/maya'
STONE='stone_bricks'
PALE='smooth_sandstone'
RED='red_terracotta'
SLAB={'type':'bottom','waterlogged':'false'}
SLOTS=((13,0,'north_up','pyramid_temple'),(40,0,'north_up','courtyard_palace'),
       (53,13,'east_up','ball_court'),(53,40,'east_up','round_observatory'),
       (40,53,'south_up','thatched_home_medium'),(13,53,'south_up','terrace_workyard'),
       (0,40,'west_up','thatched_home_small'),(0,13,'west_up','thatched_home_large'))
ROLES={'thatched_home_small':('farmer',),'thatched_home_medium':('mason','mason'),
       'thatched_home_large':('shepherd','farmer','farmer','farmer')}

def piece(name,w=27,d=29):
    return base.Piece(CULTURE,name,w,d)

def platform(p,x0,z0,x1,z1,y=2):
    p.box(x0,0,z0,x1,y,z1,STONE)
    p.box(x0,y,z0,x1,y,z1,PALE)
    p.box(x0,y+1,z0,x1,y+3,z1,'air')

def lot(name):
    p=piece(name)
    platform(p,11,0,15,3)
    p.connector(13,3,0,'north_up')
    if name in {row[3] for row in SLOTS[::2]}:
        platform(p,26,28,26,28)
        p.connector(26,3,28,'east_up',PREFIX+'/jungle_garden_lot')
    return p

def frieze(p,x0,z0,x1,z1,y):
    for x in range(x0,x1+1):
        for z in (z0,z1):
            p.block(x,y,z,RED if (x-x0)%3 else 'orange_terracotta')
            if (x-x0)%3==0:p.block(x,y+1,z,'chiseled_sandstone')
    for z in range(z0+1,z1):
        for x in (x0,x1):
            p.block(x,y,z,RED if (z-z0)%3 else 'chiseled_sandstone')

def post(p,x,z,y=3,top=7):
    p.box(x,y,z,x,top,z,PALE)
    p.block(x,y,z,'chiseled_stone_bricks')
    p.block(x,top,z,'chiseled_sandstone')

def steps(p,x0,x1,z0,count,y=3):
    for i in range(count):
        for x in range(x0,x1+1):
            p.box(x,2,z0+i,x,y+i-1,z0+i,STONE)
            base.stair(p,x,y+i,z0+i,'sandstone','south')
            p.box(x,y+i+1,z0+i,x,y+i+2,z0+i,'air')

def brazier(p,x,y,z):
    p.block(x,y,z,'chiseled_stone_bricks')
    p.block(x,y+1,z,'campfire',{'facing':'north','lit':'true','signal_fire':'false','waterlogged':'false'})

def pyramid():
    p=lot('pyramid_temple')
    platform(p,2,3,24,26)
    for tier in range(6):
        lo,hi=3+tier,23-tier
        bottom=3+tier*2
        p.box(lo,bottom,4+tier,hi,bottom+1,24-tier,STONE)
        frieze(p,lo,4+tier,hi,24-tier,bottom+1)
    steps(p,12,14,3,12)
    # Open upper sanctuary with lintel and roof comb.
    p.box(9,15,15,17,20,21,PALE)
    p.box(10,15,16,16,19,20,'air')
    p.box(12,15,15,14,18,15,'air')
    frieze(p,9,15,17,21,19)
    p.box(10,21,18,16,23,18,PALE)
    for x in (10,13,16):p.block(x,22,17,'chiseled_sandstone')
    for x,z in ((9,14),(17,14)):brazier(p,x,15,z)
    p.save()

def palace():
    p=lot('courtyard_palace')
    platform(p,1,3,25,26,4)
    p.box(11,0,2,15,4,3,STONE)
    steps(p,11,15,1,2)
    for x in (2,24):p.box(x,5,6,x,9,25,PALE)
    p.box(2,5,25,24,9,25,PALE)
    p.box(3,10,6,23,10,10,PALE)
    p.box(3,10,21,23,10,25,PALE)
    for x in (3,23):p.box(x,10,6,x+1,10,25,PALE)
    for z in (6,11,16,21,25):
        for x in (3,23):post(p,x,z,5,9)
    for x in (7,11,15,19):post(p,x,6,5,9)
    frieze(p,2,6,24,25,11)
    p.box(8,4,13,18,4,19,'grass_block')
    for x,z in ((10,15),(16,17)):p.block(x,5,z,'flowering_azalea')
    for x0 in (3,19):
        p.box(x0,12,21,x0+4,15,25,PALE)
        p.box(x0+1,12,21,x0+3,14,24,'air')
        frieze(p,x0,21,x0+4,25,15)
    for x in (7,19):brazier(p,x,5,7)
    p.save()

def court():
    p=lot('ball_court')
    platform(p,2,3,24,26)
    # Long playing alley with sloping side benches and open end access.
    for x in (4,22):
        p.box(x,3,6,x,7,23,STONE)
        p.box(x,7,6,x,7,23,RED)
        dx=1 if x==4 else -1
        for z in range(6,24):
            base.stair(p,x+dx,3,z,'stone_brick','east' if dx==1 else 'west')
    for x in (4,22):
        for z in (6,23):
            post(p,x,z,3,9)
            p.box(x-1,9,z-1,x+1,9,z+1,PALE)
            frieze(p,x-1,z-1,x+1,z+1,10)
        # Block ring mounted on each wall.
        inner=x+1 if x==4 else x-1
        for dz,dy in ((-1,0),(1,0),(0,-1),(0,1)):
            p.block(inner,6+dy,14+dz,'chiseled_sandstone')
    for x in (8,18):
        for z in (5,24):brazier(p,x,3,z)
    p.save()

def observatory():
    p=lot('round_observatory')
    platform(p,4,5,22,25)
    for tier in range(3):
        p.box(5+tier,3+tier*2,6+tier,21-tier,4+tier*2,24-tier,STONE)
        frieze(p,5+tier,6+tier,21-tier,24-tier,4+tier*2)
    steps(p,12,14,3,6)
    cx,cz=13,16
    for x in range(7,20):
        for z in range(10,23):
            dist=(x-cx)**2+(z-cz)**2
            if dist<=36:
                p.box(x,9,z,x,15,z,PALE)
                if dist<20:p.box(x,9,z,x,14,z,'air')
                if dist>=25:p.block(x,14,z,RED)
    base.door(p,13,10,'jungle',9)
    # Stepped rounded crown, separated by the red equatorial frieze.
    for y,r in ((16,6),(17,5),(18,4),(19,2)):
        for x in range(cx-r,cx+r+1):
            for z in range(cz-r,cz+r+1):
                if (x-cx)**2+(z-cz)**2<=r*r:
                    p.block(x,y,z,STONE)
    for y in range(9,17):
        p.block(15,y,18,'ladder',{'facing':'east','waterlogged':'false'})
        p.block(14,y,18,PALE)
    p.block(15,16,18,'air')
    p.box(12,11,21,14,12,22,'air')
    p.save()

def home(size):
    p=lot('thatched_home_'+size)
    width,depth={'small':(9,11),'medium':(13,14),'large':(17,19)}[size]
    left,right=13-width//2,13+width//2
    front,back=6,6+depth-1
    platform(p,left-1,4,right+1,back+1)
    p.box(left,3,front,right,6,back,PALE)
    p.box(left+1,3,front+1,right-1,6,back-1,'air')
    for x in (left,right):
        for z in (front,back):post(p,x,z)
    base.door(p,13,front,'jungle')
    frieze(p,left,front,right,back,6)
    p.box(left,7,front,right,7,back,'jungle_planks')
    for x in range(left-1,right+2):
        lift=min(x-left+1,right+1-x)//2
        for z in range(4,back+2):
            p.block(x,8+lift,z,'hay_block',{'axis':'z'})
    positions={'small':[(11,11)],'medium':[(9,11),(17,11)],
               'large':[(7,11),(19,11),(7,18),(19,18)]}[size]
    for index,((x,z),job) in enumerate(zip(positions,ROLES[p.name],strict=True)):
        p.bed_and_resident(x,z,index,initial_job='minecraft:'+job)
    base.lamp(p,13,6,9,True)
    for x in (left-1,right+1):
        for z in (5,back):p.block(x,3,z,'jungle_fence')
    p.save()

def workyard():
    p=lot('terrace_workyard')
    platform(p,2,3,24,26)
    for x in (3,5,21,23):
        p.block(x,3,5,'composter',{'level':'2'})
    for x in range(3,24):
        for z in range(8,16):
            if x in (7,19):p.block(x,2,z,'water',{'level':'0'})
            elif 10<=x<=16:continue
            else:
                p.block(x,2,z,'farmland',{'moisture':'7'})
                p.block(x,3,z,'wheat',{'age':'7'})
    for x in (4,22):
        for z in (18,25):post(p,x,z,3,7)
    p.box(3,8,17,23,8,26,'jungle_planks')
    p.box(3,9,17,23,9,26,'hay_block',{'axis':'x'})
    for x in (6,9):p.block(x,3,23,'stonecutter',{'facing':'north'})
    p.block(20,3,23,'loom',{'facing':'north'})
    p.block(16,3,24,'crafting_table')
    p.save()

def garden():
    p=piece('jungle_garden',29,29)
    platform(p,26,0,28,28)
    platform(p,0,26,25,28)
    p.box(20,2,20,24,2,24,'grass_block')
    for x,z in ((20,20),(24,24)):
        p.block(x,3,z,'azalea')
    p.connector(0,3,28,'west_up')
    p.save()

def plaza():
    p=piece('ceremonial_square',54,54)
    platform(p,0,0,53,53)
    # Four broad approaches and a raised central altar.
    for i in range(3):
        p.box(17+i,3+i,17+i,36-i,3+i,36-i,STONE)
    frieze(p,17,17,36,36,3)
    p.box(20,6,20,33,6,33,PALE)
    for x in (20,33):
        for z in (20,33):
            post(p,x,z,7,10)
            p.block(x,11,z,'chiseled_sandstone')
    p.box(25,7,25,28,7,28,'chiseled_stone_bricks')
    brazier(p,26,8,26)
    p.box(25,7,31,28,13,31,PALE)
    for y in (8,10,12):
        for x in (25,27):p.block(x,y,30,'chiseled_sandstone')
    steps(p,25,28,14,4)
    p.box(25,6,18,28,6,20,PALE)
    for x,z in ((8,8),(45,8),(8,45),(45,45)):
        p.box(x-2,2,z-2,x+2,2,z+2,'grass_block')
        p.block(x,3,z,'flowering_azalea')
    for index,(x,z,face,name) in enumerate(SLOTS):
        base.pool(CULTURE,name+'_lot',[name])
        p.connector(x,3,z,face,PREFIX+'/'+name+'_lot')
    p.connector(27,3,27,'up_north',name='village_origin')
    p.save()

if __name__=='__main__':
    pyramid()
    palace()
    court()
    observatory()
    for size in ('small','medium','large'):home(size)
    workyard()
    garden()
    base.pool(CULTURE,'jungle_garden_lot',['jungle_garden'])
    plaza()
    start=base.pool(CULTURE,'ceremonial_start',['ceremonial_square'])
    path=base.DATA/'worldgen/structure/maya_village.json'
    config=json.loads(path.read_text())
    config.update(start_pool=start,depth=2)
    base.write_json(path,config)
    base.write_json(base.ROOT/'docs/villages-1200.json',{'templates':base.MANIFEST,'roles':ROLES})
    print('Maya: 10 templates, 13 placed pieces, 7 residents.')
