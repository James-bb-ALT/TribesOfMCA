"""Generate gender-specific cultural, leader and profession MCA clothing.
Derived pixel art uses existing alpha/UV masks and keeps all historical IDs intact.
Requires Pillow; refuses to overwrite existing files.
"""
from pathlib import Path
import colorsys,json
from PIL import Image
ROOT=Path(__file__).resolve().parents[1]/'src/main/resources'
ASSETS=ROOT/'assets/tribesofmca/skins/clothing/normal'
DATA=ROOT/'data/tribesofmca'
LAND=('nordic','guarani','maya','hausa','haudenosaunee')
PROFS=('armorer','butcher','cartographer','cleric','farmer','fisherman','fletcher','leatherworker','librarian','mason','shepherd','toolsmith','weaponsmith','baker','beverage_artisan','climatologist','cook','hunter','scribe','tailor','witch')
ENTRIES=[]
def build(source,dest,sex,index,category):
 if dest.exists(): raise RuntimeError(f'Refusing to overwrite {dest}')
 im=Image.open(source).convert('RGBA');px=im.load();scale=im.width//64
 # Colours and woven motifs vary by model; maintain alpha and source UV exactly.
 for y in range(im.height):
  for x in range(im.width):
   r,g,b,a=px[x,y]
   if not a:continue
   h,s,v=colorsys.rgb_to_hsv(r/255,g/255,b/255)
   if s>.12 and v>.12:
    h=(h+(0.015 if sex=='male' else -0.025))%1
    s=min(1,s*(1.04 if sex=='male' else .91))
    # Distinct decorative stitching on existing cloth pixels, never on transparent skin.
    if s>.22 and ((x//scale+2*(y//scale)+index)%19==0 if sex=='female' else (x//scale-2*(y//scale)+index)%23==0):v=min(1,v*1.18)
    r,g,b=(round(c*255) for c in colorsys.hsv_to_rgb(h,s,v))
   px[x,y]=(r,g,b,a)
 # Female variants use a diagonal woven sash on the front of the torso.
 # Paint only already-opaque clothing pixels, never fill skin/transparent areas.
 if sex=='female':
  for y0 in range(21,31):
   center=20+((y0-21)*7//9)
   for x0 in (center,center+1):
    for dy in range(scale):
     for dx in range(scale):
      xx,yy=x0*scale+dx,y0*scale+dy
      r,g,b,a=px[xx,yy]
      if a:
       lum=(r+g+b)//3
       color=(210,192,150) if lum<130 else (79,93,99)
       px[xx,yy]=(*color,a)
 # Front torso insignia: atlas body front; only replace pixels already painted.
 # Each profession has a different 5x7 motif and accent, leader uses gold.
 if category!='civilian':
  x0,y0=21*scale,22*scale
  pal=[(180,120,58),(89,154,118),(146,112,184),(190,141,86),(110,150,184),(177,85,75),(196,175,96)]
  color=(221,183,78) if category=='leader' else pal[index%len(pal)]
  glyph=index+1
  for gy in range(7):
   for gx in range(5):
    border=(gy in (0,6) and 0<gx<4) or (gx in (0,4) and 0<gy<6)
    bit=((glyph>>((gx+gy*3)%6))&1)!=0
    if not (border if category=='leader' else bit and (gx+gy)%2==0):continue
    for dy in range(scale):
     for dx in range(scale):
      xx,yy=x0+gx*scale+dx,y0+gy*scale+dy
      r,g,b,a=px[xx,yy]
      if a>0: px[xx,yy]=(*color,a)
 dest.parent.mkdir(parents=True,exist_ok=True);im.save(dest,optimize=True)
def add(path,gender,profession='minecraft:none',exclude=False):
 ENTRIES.append({'id':'tribesofmca:skins/clothing/normal/'+path,'gender':gender,'profession':profession,'exclude':exclude,'temperature':0})
for culture in LAND:
 definition=DATA/'culture'/f'{culture}.json';obj=json.loads(definition.read_text(encoding='utf8'));patterns=[]
 for gender in ('male','female'):
  for i in range(50):
   j=i if gender=='male' else 49-i
   base=ASSETS/'neutral'/culture/('a.png' if j==0 else 'b.png' if j==1 else f'variant_{j-1:02}.png')
   rel=f'{gender}/{culture}/civilian/variant_{i+1:02}.png';build(base,ASSETS/rel,gender,i,'civilian');add(rel,gender);patterns.append({'pattern':'tribesofmca:skins/clothing/normal/'+rel,'rate':1})
 obj['clothing']['skins']=patterns;definition.write_text(json.dumps(obj,indent=2,ensure_ascii=False)+'\n',encoding='utf8')
for culture in (*LAND,'pirates'):
 for gender in ('male','female'):
  for i in range(3):
   source=(ASSETS/'neutral'/culture/'leader.png') if culture!='pirates' else (ASSETS/gender/'pirates/captain/captain_civilian.png')
   rel=f'{gender}/{culture}/leaders/leader_{i+1:02}.png';build(source,ASSETS/rel,gender,i,'leader');add(rel,gender,exclude=True)
  for i,profession in enumerate(PROFS):
   source=(ASSETS/'neutral'/culture/('a.png' if i%2==0 else 'b.png')) if culture!='pirates' else (ASSETS/gender/'pirates/civilian'/('deckhand.png' if i%2==0 else 'harbor_merchant.png'))
   rel=f'{gender}/{culture}/professions/{profession}.png';build(source,ASSETS/rel,gender,i,'profession')
   namespace='minecraft' if i<13 else 'townstead';add(rel,gender,f'{namespace}:{profession}',True)
path=DATA/'skins/clothing/expanded.json'
if path.exists():raise RuntimeError(f'Refusing to overwrite {path}')
path.write_text(json.dumps(ENTRIES,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
print('Generated and registered',len(ENTRIES),'additional textures; professions=',len(PROFS))
