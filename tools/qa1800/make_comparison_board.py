"""Generate Hausa before/after comparison board and 3x3 overview sheet from real Minecraft screenshots."""
from pathlib import Path
from PIL import Image, ImageDraw

root = Path(__file__).resolve().parents[2]
flat = root / 'dist/qa-1800/flat'
out_dir = root / 'dist/qa-1800'

modules = [
    ('gida_small', 'Gida Pequena'),
    ('gida_medium', 'Gida Média'),
    ('gida_large', 'Gida Grande'),
    ('mosque', 'Mesquita e Minarete'),
    ('royal_palace', 'Palácio Real'),
    ('suq_market', 'Mercado (Suq)'),
    ('granary_court', 'Celeiros e Horta'),
    ('city_gate', 'Portão Monumental'),
    ('adobe_plaza', 'Praça e Fonte'),
]

tw, th = 440, 288
pad = 16
header = 44

board = Image.new('RGB', (tw * 2 + pad * 3, (th + 28) * len(modules) + header + pad), (32, 24, 20))
draw = ImageDraw.Draw(board)
draw.text((pad, 14), 'Hausa — Comparação Antes (Arenito Genérico) vs Depois (Adobe, Relevos e Zankwaye)', fill=(244, 232, 214))

for idx, (mod, label) in enumerate(modules):
    y = header + idx * (th + 28)
    before_img = Image.open(flat / f'{mod}_before.png').resize((tw, th), Image.Resampling.LANCZOS)
    after_img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    board.paste(before_img, (pad, y))
    board.paste(after_img, (pad * 2 + tw, y))
    draw.text((pad, y + th + 4), f'{label} — Antes', fill=(195, 175, 160))
    draw.text((pad * 2 + tw, y + th + 4), f'{label} — Depois (rev18)', fill=(235, 215, 180))

board.save(out_dir / 'comparacao_antes_depois.png')

grid = Image.new('RGB', (tw * 3 + pad * 4, (th + 26) * 3 + header + pad), (32, 24, 20))
gdraw = ImageDraw.Draw(grid)
gdraw.text((pad, 14), 'Hausa (rev18) — Estruturas Reconstruídas em Minecraft 1.20.1', fill=(244, 232, 214))
for idx, (mod, label) in enumerate(modules):
    r, c = divmod(idx, 3)
    x = pad + c * (tw + pad)
    y = header + r * (th + 26)
    img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    grid.paste(img, (x, y))
    gdraw.text((x, y + th + 4), label, fill=(235, 220, 195))
grid.save(out_dir / 'prancha_estruturas_rev18.png')
print('Saved comparacao_antes_depois.png and prancha_estruturas_rev18.png')
