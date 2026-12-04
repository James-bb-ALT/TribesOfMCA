"""Compose real client captures; original PNGs remain alongside this sheet."""
from pathlib import Path
import json
from PIL import Image,ImageDraw,ImageFont,ImageOps

root=Path(__file__).resolve().parents[2]/'dist/qa-1500/visual'
result=json.loads((root/'result.json').read_text())
assert result['pass'] and result['exit']==0
frames=[('caribbean_tavern','Taverna'),('crane_warehouse','Armazém e guindaste'),
        ('covered_shipyard','Estaleiro'),('coastal_fort','Fortaleza'),
        ('captains_residence','Residência do capitão'),('coastal_watchtower','Torre'),
        ('caribbean_house_small','Casa pequena'),('caribbean_house_medium','Casa média'),
        ('caribbean_square','Praça portuária'),('sloop','Chalupa · 3 tripulantes'),
        ('brigantine','Bergantim · 5 tripulantes'),('galleon','Galeão · 7 tripulantes'),('aldeia','Porto completo'),
        ('sloop_crew','Tripulação da chalupa · pose QA'),('brigantine_crew','Tripulação do bergantim · pose QA'),
        ('galleon_crew','Tripulação do galeão · pose QA')]
canvas=Image.new('RGB',(1540,2090),'#241a16')
draw=ImageDraw.Draw(canvas)
heading=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',30)
label=ImageFont.truetype('C:/Windows/Fonts/segoeui.ttf',22)
draw.text((24,14),'Porto caribenho e navios · Minecraft 1.20.1',font=heading,fill='#fff1dc')
for i,(name,title) in enumerate(frames):
    with Image.open(root/(name+'.png')) as source:
        frame=ImageOps.contain(source.convert('RGB'),(484,282))
    x,y=24+(i%3)*504,65+(i//3)*333
    canvas.paste(frame,(x,y))
    draw.text((x,y+286),title,font=label,fill='#fff1dc')
canvas.save(root/'construcoes.png',optimize=True)
print(f'{len(frames)} real client screenshots assembled.')
