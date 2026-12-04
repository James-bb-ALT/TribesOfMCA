"""Generate deterministic, pixel-aligned wardrobe variations from bundled Tribes textures.
Requires Pillow. Existing hand-authored textures are never overwritten.
"""
from pathlib import Path
import colorsys, json
from PIL import Image

ROOT=Path(__file__).resolve().parents[1]/'src/main/resources'
ASSETS=ROOT/'assets/tribesofmca/skins/clothing/normal'
DATA=ROOT/'data/tribesofmca'
CULTURES=('nordic','guarani','maya','hausa','haudenosaunee')

def transform(src,dest,index,leader=False):
    if dest.exists():
        raise RuntimeError(f'Refusing to overwrite {dest}')
    image=Image.open(src).convert('RGBA')
    out=image.copy(); pix=out.load(); inp=image.load()
    # Eight cloth palettes, six woven accents. Keep every original alpha value,
    # skin UV layout and fine shading; only recolour already-painted pixels.
    hue=((index//6)%8-3)*0.027
    warmth=((index//6)%3-1)*0.025
    pattern=index%6
    for y in range(image.height):
        for x in range(image.width):
            r,g,b,a=inp[x,y]
            if not a: continue
            h,s,v=colorsys.rgb_to_hsv(r/255,g/255,b/255)
            if s>0.12 and v>0.12:
                h=(h+hue)%1.0
                s=max(0,min(1,s*(0.83+((index//12)%3)*0.13)))
                if pattern and s>0.22 and (y+pattern*3)%max(5,12-pattern)==0:
                    v=min(1,v*(1.06+0.018*pattern))
                v=max(0,min(1,v+warmth))
                if leader and s>0.16 and (y%16 in (4,5) or (x+y)%31==0):
                    h,s,v=0.12,0.62,max(v,0.72)
                rr,gg,bb=colorsys.hsv_to_rgb(h,s,v)
                pix[x,y]=(round(rr*255),round(gg*255),round(bb*255),a)
    dest.parent.mkdir(parents=True,exist_ok=True);out.save(dest,optimize=True)

def entry(path,gender,profession,exclude=False):
    return {'id':'tribesofmca:skins/clothing/normal/'+path,'gender':gender,'profession':profession,'exclude':exclude,'temperature':0}

neutral_path=DATA/'skins/clothing/neutral.json'
pirate_path=DATA/'skins/clothing/pirates.json'
neutral=json.loads(neutral_path.read_text(encoding='utf8'))
pirates=json.loads(pirate_path.read_text(encoding='utf8'))
for culture in CULTURES:
    folder=ASSETS/'neutral'/culture
    for i in range(1,49):
        name=f'variant_{i:02}.png';transform(folder/('a.png' if i%2 else 'b.png'),folder/name,i)
        neutral.append(entry(f'neutral/{culture}/{name}','neutral','minecraft:none'))
    transform(folder/'a.png',folder/'leader.png',37,True)
    neutral.append(entry(f'neutral/{culture}/leader.png','neutral','minecraft:none',True))
    definition=DATA/'culture'/f'{culture}.json'; obj=json.loads(definition.read_text(encoding='utf8'))
    obj['clothing']['skins']=[{'pattern':'tribesofmca:skins/clothing/normal/neutral/'+culture+'/'+name,'rate':1} for name in ['a.png','b.png']+[f'variant_{i:02}.png' for i in range(1,49)]]
    definition.write_text(json.dumps(obj,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
for gender in ('male','female'):
    folder=ASSETS/gender/'pirates'/'civilian'
    originals=sorted(folder.glob('*.png'))
    assert len(originals)==14
    for i in range(1,37):
        name=f'variant_{i:02}.png';transform(originals[(i-1)%len(originals)],folder/name,i)
        pirates.append(entry(f'{gender}/pirates/civilian/{name}',gender,'tribesofmca:pirate'))
neutral_path.write_text(json.dumps(neutral,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
pirate_path.write_text(json.dumps(pirates,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
print(f'Generated {5*49+2*36} textures; registered {len(neutral)} neutral and {len(pirates)} pirate entries')
