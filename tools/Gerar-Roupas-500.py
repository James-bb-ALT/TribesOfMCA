"""Add twenty deterministic color and trim variants per culture and gender."""
from pathlib import Path
from PIL import Image
import colorsys,json
root=Path(__file__).resolve().parents[1]/'src/main/resources'
base=root/'assets/tribesofmca/skins/clothing/normal'
entries=[]
for culture in ('nordic','guarani','maya','hausa','haudenosaunee','pirates'):
 for gender in ('male','female'):
  for i in range(1,21):
   folder=base/gender/culture/'civilian'
   source=folder/(f'variant_{i:02}.png' if culture!='pirates' else f'variant_{i:02}.png')
   dest=folder/(f'variant_{i+50:02}.png' if culture!='pirates' else f'variant_{i+36:02}.png')
   if dest.exists():raise RuntimeError(f'refusing overwrite {dest}')
   im=Image.open(source).convert('RGBA');pix=im.load();scale=im.width//64
   for y in range(im.height):
    for x in range(im.width):
     r,g,b,a=pix[x,y]
     if not a:continue
     h,s,v=colorsys.rgb_to_hsv(r/255,g/255,b/255)
     if s>.12 and v>.12:
      h=(h+(.055+(i%5)*.012))%1;s=min(1,s*.93);v=min(1,v*(.91+(i%3)*.06))
      if (x//scale+3*(y//scale)+i)%29==0:v=min(1,v*1.18)
      r,g,b=(round(c*255) for c in colorsys.hsv_to_rgb(h,s,v))
     pix[x,y]=(r,g,b,a)
   im.save(dest,optimize=True)
   rel=dest.relative_to(base).as_posix()
   entries.append({'id':'tribesofmca:skins/clothing/normal/'+rel,'gender':gender,'profession':'minecraft:none','exclude':False,'temperature':0})
   if culture!='pirates':
    cpath=root/'data/tribesofmca/culture'/f'{culture}.json'
    data=json.loads(cpath.read_text(encoding='utf8'))
    data['clothing']['skins'].append({'pattern':entries[-1]['id'],'rate':1})
    cpath.write_text(json.dumps(data,indent=2,ensure_ascii=False)+'\n',encoding='utf8')
reg=root/'data/tribesofmca/skins/clothing/extra_500.json'
if reg.exists():raise RuntimeError(f'refusing overwrite {reg}')
reg.write_text(json.dumps(entries,indent=2,ensure_ascii=False)+'\n',encoding='utf8')
print('generated',len(entries))
