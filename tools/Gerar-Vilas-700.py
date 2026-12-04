"""Generate original Forge 1.20.1 village modules. Requires nbtlib 2.0.4."""
from pathlib import Path
import gzip
import hashlib
import io
import json
import nbtlib as n

ROOT = Path(__file__).resolve().parents[1]
DATA = ROOT / 'src/main/resources/data/tribesofmca'
NS = 'tribesofmca'
STYLES = {
    'nordic': ('spruce_planks', 'stripped_spruce_log', 'dark_oak', 'stone_bricks', 'blue',
               'moot_hall', ('forge', 'hunter_lodge', 'winter_store')),
    'guarani': ('jungle_planks', 'stripped_jungle_log', 'jungle', 'packed_mud', 'green',
                'craft_courtyard', ('weaving_shelter', 'community_garden', 'woodcraft')),
    'maya': ('smooth_sandstone', 'cut_sandstone', 'jungle', 'smooth_sandstone', 'cyan',
             'terraced_temple', ('scribe_house', 'terrace_farm', 'stone_yard')),
    'hausa': ('terracotta', 'cut_red_sandstone', 'acacia', 'mud_bricks', 'orange',
              'market_court', ('dyer_workshop', 'leather_court', 'grain_store')),
    'haudenosaunee': ('dark_oak_planks', 'stripped_dark_oak_log', 'dark_oak', 'packed_mud', 'red',
                      'council_longhouse', ('carver_shelter', 'three_sisters_garden', 'fiber_workshop')),
    'pirates': ('oak_planks', 'spruce_log', 'spruce', 'cobblestone', 'black',
                'harbor_tavern', ('net_loft', 'ropewalk', 'supply_warehouse')),
}
JOBS = {
    'forge':'blast_furnace', 'hunter_lodge':'fletching_table', 'winter_store':'composter',
    'weaving_shelter':'loom', 'community_garden':'composter', 'woodcraft':'fletching_table',
    'scribe_house':'lectern', 'terrace_farm':'composter', 'stone_yard':'stonecutter',
    'dyer_workshop':'loom', 'leather_court':'cauldron', 'grain_store':'composter',
    'carver_shelter':'fletching_table', 'three_sisters_garden':'composter', 'fiber_workshop':'loom',
    'net_loft':'barrel', 'ropewalk':'loom', 'supply_warehouse':'smoker',
}
MANIFEST = []

def write_json(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False)+'\n', encoding='utf-8')

class Piece:
    def __init__(self, culture, name, width, length):
        self.culture, self.name, self.w, self.d = culture, name, width, length
        self.blocks, self.entities, self.links = {}, [], []
        self.id = f'{NS}:modular/{culture}/{name}'
        
    def block(self,x,y,z,name,props=None,tag=None):
        assert 0<=x<self.w and 0<=z<self.d and 0<=y<64, (self.name,x,y,z)
        self.blocks[x,y,z] = (name,tuple(sorted((props or {}).items())),tag)

    def box(self,x,y,z,x2,y2,z2,name,props=None):
        for xx in range(x,x2+1):
            for yy in range(y,y2+1):
                for zz in range(z,z2+1):
                    self.block(xx,yy,zz,name,props)
    
    def connector(self,x,y,z,direction,pool='minecraft:empty',name=None,final='minecraft:air'):
        name = name or ('entrance' if pool=='minecraft:empty' else 'outlet')
        data={'id':'minecraft:jigsaw','name':f'{NS}:{name}','target':f'{NS}:entrance',
              'pool':pool,'final_state':final,'joint':'aligned'}
        self.block(x,y,z,'jigsaw',{'orientation':direction},n.Compound({k:n.String(v) for k,v in data.items()}))
        self.links.append({'position':[x,y,z],**data})

    def fixture(self,x,y,z,name,props=None):
        aliases={'blast_furnace':'blast_furnace','smoker':'smoker','barrel':'barrel','lectern':'lectern','bell':'bell'}
        self.block(x,y,z,name,props,n.Compound({'id':n.String('minecraft:'+aliases[name])}) if name in aliases else None)

    def bed_and_resident(self,x,z,number,y=3,*,initial_job=None,bed_color=None):
        color=bed_color or STYLES[self.culture][4]
        self.block(x,y,z,color+'_bed',{'part':'foot','facing':'north','occupied':'false'})
        self.block(x,y,z-1,color+'_bed',{'part':'head','facing':'north','occupied':'false'})
        spawn=(x,y,z+1)
        self.block(*spawn,'air')
        sex=('male','female')[number%2]
        entity=n.Compound({'id':n.String(f'mca:{sex}_villager'),'Age':n.Int(0),'AgeState':n.Int(5),
                    'PersistenceRequired':n.Byte(1),'ForgeData':n.Compound({'tribes_structure_culture':n.String(f'{NS}:{self.culture}')})})
        if initial_job is not None:
            entity['ForgeData']['tribes_initial_job']=n.String(initial_job)
        self.entities.append(n.Compound({'pos':n.List[n.Double]([x+.5,y,z+1.5]),
                        'blockPos':n.List[n.Int](spawn),'nbt':entity}))

    def save(self):
        palette, indices, blocks = [], {}, []
        # Match vanilla ordering: full blocks, non-solid blocks, then block entities.
        def order(item):
            (x,y,z),(name,props,tag)=item
            return (2 if tag is not None else 1 if props or name=='air' else 0,y,x,z)
        for pos,(name,props,tag) in sorted(self.blocks.items(),key=order):
            key=(name,props)
            if key not in indices:
                indices[key]=len(palette)
                state=n.Compound({'Name':n.String('minecraft:'+name)})
                if props:
                    state['Properties']=n.Compound({k:n.String(v) for k,v in props})
                palette.append(state)
            tile=n.Compound({'pos':n.List[n.Int](pos),'state':n.Int(indices[key])})
            if tag is not None:
                tile['nbt']=tag
            blocks.append(tile)
        size=[self.w,max(y for _,y,_ in self.blocks)+1,self.d]
        template=n.File({'DataVersion':n.Int(3465),'size':n.List[n.Int](size),
              'palette':n.List[n.Compound](palette),'blocks':n.List[n.Compound](blocks),'entities':n.List[n.Compound](self.entities)})
        out=io.BytesIO()
        template.write(out)
        target=DATA/'structures'/f'modular/{self.culture}/{self.name}.nbt'
        target.parent.mkdir(parents=True, exist_ok=True)
        target.write_bytes(gzip.compress(out.getvalue(),mtime=0))
        MANIFEST.append({'id':self.id,'size':size,'residents':len(self.entities),
            'connectors':self.links,'sha256':hashlib.sha256(target.read_bytes()).hexdigest()})

def stair(piece,x,y,z,wood,face):
    piece.block(x,y,z,wood+'_stairs',{'facing':face,'half':'bottom','shape':'straight','waterlogged':'false'})

def column(piece,x,z,top,material,y=3):
    piece.box(x,y,z,x,top,z,material,{'axis':'y'} if material.endswith('_log') else None)

def door(piece,x,z,wood='oak',y=3):
    for offset,half in enumerate(('lower','upper')):
        piece.block(x,y+offset,z,wood+'_door',{'facing':'north','half':half,'hinge':'left','open':'false','powered':'false'})

def lamp(piece,x,y,z,hanging=False):
    piece.block(x,y,z,'lantern',{'hanging':str(hanging).lower(),'waterlogged':'false'})

def ground(piece,x,z,x2,z2,material):
    piece.box(x,0,z,x2,2,z2,material)

def roof(piece,x,z,x2,z2,y):
    culture=piece.culture
    wall,pillar,wood,base,color,*_=STYLES[culture]
    if culture in ('hausa','maya'):
        piece.box(x,y,z,x2,y,z2,wall)
        accent='chiseled_sandstone' if culture=='maya' else 'orange_terracotta'
        for xx in range(x,x2+1):
            piece.block(xx,y+int(xx%2==0),z,accent)
            piece.block(xx,y+int(xx%2==0),z2,accent)
        for zz in range(z+1,z2):
            piece.block(x,y+1,zz,wall)
            piece.block(x2,y+1,zz,wall)
        return
    mid=(x2-x)//2
    for step in range(mid+1):
        height=step if culture in ('nordic','guarani') else int((2*mid*step-step*step)**.5)
        yy=y+height
        if culture=='guarani':
            material='hay_block'
        elif culture=='haudenosaunee':
            material='stripped_spruce_log'
        else:
            material=wood+'_planks'
        for xx in {x+step,x2-step}:
            piece.box(xx,yy,z,xx,yy,z2,material)
            if culture in ('nordic','pirates') and step<mid:
                for zz in range(z,z2+1):
                    stair(piece,xx,yy,zz,wood,'east' if xx==x+step else 'west')
            if step:
                for zz in (z+1,z2-1):
                    piece.box(xx,y-1,zz,xx,yy-1,zz,wall)
    if culture=='nordic':
        for xx,face in ((x,'east'),(x2,'west')):
            for zz in (z+2,z2-2):
                column(piece,xx,zz,y-2,pillar)
                stair(piece,xx,y-1,zz,wood,face)

def room(piece,x,z,x2,z2,top=6,entrance=True):
    wall,pillar,wood,base,color,*_=STYLES[piece.culture]
    ground(piece,x,z,x2,z2,base)
    piece.box(x,2,z,x2,2,z2,wall)
    piece.box(x,3,z,x2,top,z2,wall)
    piece.box(x+1,3,z+1,x2-1,top,z2-1,'air')
    for xx in (x,x2):
        for zz in range(z+1,z2,3):
            column(piece,xx,zz,top,pillar)
    for xx in (x,x2):
        for zz in (z,z2):
            column(piece,xx,zz,top,pillar)
    mid=(x+x2)//2
    if entrance:
        door(piece,mid,z,wood)
    if piece.culture not in ('haudenosaunee','guarani'):
        for xx in (x+1,x2-1):
            piece.block(xx,4,z,'glass_pane',{'east':'true','west':'true','north':'false','south':'false','waterlogged':'false'})
    elif piece.culture=='guarani':
        for xx in (x+1,x2-1):
            piece.block(xx,4,z,'oak_fence')
    lamp(piece,mid,top,z+2,True)
    roof(piece,x-1,z-1,x2+1,z2+1,top+1)

def approach(piece,z,cx=None):
    center=piece.w//2 if cx is None else cx
    base=STYLES[piece.culture][3]
    ground(piece,center-1,0,center+1,z,base)
    piece.box(center-1,3,0,center+1,5,z,'air')
    piece.connector(center,3,0,'north_up')

def home(culture,section):
    if section=='small':
        p=Piece(culture,'house_small',9,12)
        approach(p,2)
        room(p,1,3,7,10)
        p.bed_and_resident(2,7,int(culture in ('guarani','hausa','pirates')))
        p.fixture(6,3,8,'barrel')
    elif section=='medium':
        p=Piece(culture,'house_medium',13,16)
        approach(p,3)
        room(p,1,4,11,14,7)
        p.bed_and_resident(3,8,0);p.bed_and_resident(9,8,1)
        p.box(3,6,4,9,6,4,STYLES[culture][2]+'_planks')
        for x in (3,9):
            column(p,x,3,5,STYLES[culture][1]);lamp(p,x,6,3)
        for x in (2,10):
            p.block(x,3,12,STYLES[culture][2]+'_slab',{'type':'bottom','waterlogged':'false'})
    else:
        p=Piece(culture,'house_large',15,21)
        approach(p,4)
        if culture=='hausa':
            room(p,1,7,13,19,7)
            ground(p,1,2,13,6,'packed_mud')
            for x in (1,13):p.box(x,3,2,x,6,6,'terracotta')
            p.box(1,3,2,5,6,2,'terracotta');p.box(9,3,2,13,6,2,'terracotta')
            p.box(5,6,2,9,6,2,'cut_red_sandstone')
            p.block(4,3,5,'flower_pot');p.block(10,3,5,'flower_pot')
            start=11
        else:
            room(p,1,5,13,19,7)
            start=9
            wall,pillar,wood,*_=STYLES[culture]
            for x in (3,11):
                for zz in (7,14,18):column(p,x,zz,6,pillar)
            p.box(3,6,7,11,6,7,wood+'_planks')
            p.box(3,6,14,11,6,14,wood+'_planks')
            # Entry porch and a side yard with a roofed annex.
            for x in (4,10):column(p,x,3,5,pillar)
            p.box(3,6,3,11,6,4,wood+'_planks')
            if culture in ('nordic','pirates'):
                for x in range(2,13):
                    p.block(x,7,16,wood+'_planks')
                    p.block(x,8,16,wood+'_fence')
                for z in range(15,19):
                    p.block(2,3+(z-15),z,'ladder',{'facing':'east','waterlogged':'false'})
        for i,(x,z) in enumerate(((4,start),(10,start),(10,start+5))):
            p.bed_and_resident(x,z,i)
        p.fixture(6,3,17,'barrel')
    p.save()
    return p.name

def workshop(culture, name):
    p=Piece(culture,name,13,16)
    wall,pillar,wood,base,color,*_=STYLES[culture]
    job=JOBS[name]
    approach(p,3)
    if job=='composter':
        ground(p,1,4,11,14,base)
        for x in range(2,11):
            for z in range(5,14):
                if x==6:
                    p.block(x,2,z,'water',{'level':'0'})
                elif z not in (8,12):
                    p.block(x,2,z,'farmland',{'moisture':'7'})
                    p.block(x,3,z,('wheat','carrots','potatoes')[x%3],{'age':'7'})
        for x in (1,11):
            p.box(x,3,4,x,3,14,wood+'_fence')
        p.fixture(7,3,4,job)
        p.fixture(8,3,4,'barrel')
        for x in (2,10): column(p,x,5,6,pillar)
        p.box(1,7,4,11,7,6,wood+'_planks')
    else:
        room(p,1,4,11,14,6)
        p.box(5,3,4,7,4,4,'air')
        p.fixture(3,3,11,job)
        p.fixture(3,3,12,'barrel')
        p.block(9,3,10,'crafting_table')
        p.box(8,3,13,10,3,13,wood+'_planks')
        if job=='loom':
            p.box(8,4,13,10,4,13,color+'_wool')
        elif job in ('stonecutter','blast_furnace'):
            p.box(8,4,13,10,4,13,'andesite')
            p.box(3,4,11,3,8,11,'stone_bricks')
        elif job=='cauldron':
            p.block(9,3,11,'water_cauldron',{'level':'3'})
        elif job in ('barrel','smoker'):
            p.fixture(9,3,7,'barrel')
            p.fixture(9,4,7,'barrel')
    p.save()

def landmark(culture,name):
    p=Piece(culture,name,17,20)
    wall,pillar,wood,base,color,*_=STYLES[culture]
    approach(p,3)
    if culture=='maya':
        ground(p,1,4,15,18,'smooth_sandstone')
        for i in range(5):
            p.box(1+i,3+i,4+i,15-i,3+i,18-i,'cut_sandstone')
            for x in range(6,11):
                stair(p,x,3+i,3+i,'smooth_sandstone','south')
        p.box(5,8,10,11,11,15,'smooth_sandstone')
        p.box(6,8,11,10,10,14,'air')
        p.box(7,8,10,9,10,10,'air')
        p.box(4,12,9,12,12,16,'chiseled_sandstone')
        p.box(6,13,12,10,14,13,'cut_sandstone')
        lamp(p,9,10,12,True)
        for x in (4,12):column(p,x,8,5,'chiseled_sandstone')
    elif culture=='hausa':
        ground(p,1,4,15,18,'packed_mud')
        for x in (1,15):p.box(x,3,4,x,7,18,'terracotta')
        p.box(1,3,18,15,7,18,'terracotta')
        p.box(1,3,4,5,7,4,'terracotta');p.box(11,3,4,15,7,4,'terracotta')
        p.box(5,7,4,11,7,4,'cut_red_sandstone')
        for x in (3,11):
            for z in (8,13):
                for a,b in [(x,z),(x+2,z),(x,z+2),(x+2,z+2)]:column(p,a,b,5,'stripped_acacia_log')
                p.box(x-1,6,z-1,x+3,6,z+3,('orange_wool','yellow_wool')[z%2])
                p.fixture(x,3,z+1,'barrel')
    elif culture=='guarani':
        ground(p,1,4,15,18,'packed_mud')
        for x in (2,14):
            for z in (6,11,16):column(p,x,z,6,pillar)
        roof(p,1,5,15,17,7)
        # Open sides and end panels leave the shared workspace accessible.
        for x in range(4,13):
            for z in (6,16):
                p.box(x,6,z,x,10,z,'air')
        p.box(3,3,8,3,3,14,'jungle_planks')
        p.box(13,3,8,13,3,14,'jungle_planks')
        p.block(5,3,12,'loom');p.block(10,3,12,'crafting_table')
        for x in (4,12):lamp(p,x,7,11,True)
    else:
        room(p,1,5,15,18,7)
        p.box(7,3,5,9,5,5,'air')
        for x in (3,13):
            p.box(x,3,8,x,3,16,wood+'_slab',{'type':'bottom','waterlogged':'false'})
        p.block(8,3,13,'campfire',{'facing':'north','lit':'false','signal_fire':'false','waterlogged':'false'})
        if culture=='pirates':
            p.box(11,8,12,15,14,16,'spruce_planks')
            p.box(12,8,13,14,14,15,'air')
            p.box(10,15,11,16,15,17,'dark_oak_planks')
            for z in range(11,18):p.block(16,16,z,'oak_fence')
            for y in range(8,15):p.block(12,y,14,'ladder',{'facing':'east','waterlogged':'false'})
            p.box(13,16,14,13,20,14,'spruce_fence')
            p.box(10,19,14,12,20,14,'black_wool')
            p.fixture(5,3,10,'barrel')
        elif culture=='nordic':
            for x in (3,13):column(p,x,4,8,'stripped_spruce_log')
            p.box(3,8,4,13,8,4,'dark_oak_planks')
            p.box(6,9,4,10,9,4,'blue_wool')
        else:
            p.box(6,3,15,10,3,15,'dark_oak_planks')
            for x in (4,12):lamp(p,x,6,14,True)
    p.save()

def pool(culture,name,pieces):
    ident=f'{NS}:modular/{culture}/{name}'
    write_json(DATA/'worldgen/template_pool'/f'modular/{culture}/{name}.json',{
         'name':ident,'fallback':'minecraft:empty','elements':[
           {'weight':1,'element':{'element_type':'minecraft:single_pool_element','location':f'{NS}:modular/{culture}/{p}',
                                  'processors':'minecraft:empty','projection':'rigid'}} for p in pieces]})
    return ident

def roads_and_plaza(culture,landmark_name,jobs,*,layout=None,prefix=""):
    wall,pillar,wood,base,color,*_=STYLES[culture]
    # The four branches have different pools. Across the four, all sizes, jobs
    # and the landmark can appear once per settlement.
    branches=layout or (('house_small','house_large'),(jobs[0],jobs[1]),('house_medium',jobs[2]),('house_small',landmark_name))
    street_pools=[]
    for index,(near,far) in enumerate(branches):
        p=Piece(culture,f'{prefix}street_{index+1}',5,35)
        ground(p,0,0,4,34,base)
        p.box(0,3,0,4,5,34,'air')
        path='spruce_planks' if culture=='pirates' else 'gravel' if culture in ('nordic','maya') else 'packed_mud'
        p.box(1,2,0,3,2,34,path)
        for z in (5,18,33):
            column(p,4,z,4,pillar);lamp(p,4,5,z)
        p.connector(2,3,0,'north_up')
        p.connector(0,3,11,'west_up',pool(culture,f'{near}_lot',[near]))
        p.connector(0,3,27,'west_up',pool(culture,f'{far}_lot',[far]))
        p.save()
        street_pools.append(pool(culture,f'{prefix}street_{index+1}_pool',[p.name]))
    p=Piece(culture,prefix+'plaza',23,23)
    path='spruce_planks' if culture=='pirates' else base
    ground(p,0,0,22,22,path)
    p.box(0,3,0,22,5,22,'air')
    for x,z in ((4,4),(4,18),(18,4),(18,18)):
        p.box(x-1,2,z-1,x+1,2,z+1,wall)
        column(p,x,z,5,pillar);lamp(p,x,6,z)
    p.box(8,2,8,14,2,14,wall)
    for x,z in ((8,8),(8,14),(14,8),(14,14)):p.block(x,3,z,wood+'_fence')
    p.fixture(12,3,10,'bell',{'attachment':'floor','facing':'north','powered':'false'})
    p.connector(11,3,11,'up_north',name='village_origin')
    for (x,z,face),street in zip(((11,0,'north_up'),(22,11,'east_up'),(11,22,'south_up'),(0,11,'west_up')),street_pools):
        p.connector(x,3,z,face,street)
    p.save()
    start=pool(culture,prefix+'start',[p.name])
    path=DATA/'worldgen/structure'/f'{culture}_village.json'
    config=json.loads(path.read_text(encoding='utf-8'))
    config.update(start_pool=start, start_jigsaw=f'{NS}:village_origin', depth=3)
    write_json(path,config)

if __name__ == "__main__":
    for culture,(*_,landmark_name,jobs) in STYLES.items():
        for section in ('small','medium','large'):
            home(culture,section)
        for job in jobs:
            workshop(culture,job)
        landmark(culture,landmark_name)
        roads_and_plaza(culture,landmark_name,jobs)
    write_json(ROOT/'docs/villages-700.json',{'templates':MANIFEST,'jobs':JOBS})
    print(f'Generated {len(MANIFEST)} modular templates and {sum(p["residents"] for p in MANIFEST)} resident slots across the six styles')
