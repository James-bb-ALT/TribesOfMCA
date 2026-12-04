"""Generate before/after comparison board and 6-view overview sheet from real Minecraft screenshots."""
from pathlib import Path
from PIL import Image, ImageDraw

root = Path(__file__).resolve().parents[2]
flat = root / 'dist/qa-1700/flat'
out_dir = root / 'dist/qa-1700'

modules = [
    ('bark_longhouse_large', 'Longhouse Grande'),
    ('bark_longhouse_medium', 'Longhouse Média'),
    ('bark_longhouse_small', 'Longhouse Pequena'),
    ('arched_council_house', 'Casa do Conselho'),
    ('stilt_granary', 'Celeiro Elevado'),
    ('open_workshop', 'Oficina Aberta'),
    ('ceremonial_plaza', 'Praça Cerimonial'),
    ('palisade_gate', 'Portão e Paliçada'),
    ('three_sisters_field', 'Horta Três Irmãs'),
]

tw, th = 440, 288
pad = 16
header = 44

# 1. Before vs After comparison board (9 rows x 2 cols)
board = Image.new('RGB', (tw * 2 + pad * 3, (th + 28) * len(modules) + header + pad), (28, 26, 24))
draw = ImageDraw.Draw(board)
draw.text((pad, 14), 'Haudenosaunee — Comparação Antes (Implementação Anterior) vs Depois (Reconstrução Arqueada)', fill=(240, 232, 220))

for idx, (mod, label) in enumerate(modules):
    y = header + idx * (th + 28)
    before_img = Image.open(flat / f'{mod}_before.png').resize((tw, th), Image.Resampling.LANCZOS)
    after_img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    board.paste(before_img, (pad, y))
    board.paste(after_img, (pad * 2 + tw, y))
    draw.text((pad, y + th + 4), f'{label} — Antes', fill=(190, 175, 160))
    draw.text((pad * 2 + tw, y + th + 4), f'{label} — Depois (rev17)', fill=(225, 210, 180))

board.save(out_dir / 'comparacao_antes_depois.png')

# 2. Compact 3x3 overview grid of all 9 rebuilt structures
grid = Image.new('RGB', (tw * 3 + pad * 4, (th + 26) * 3 + header + pad), (28, 26, 24))
gdraw = ImageDraw.Draw(grid)
gdraw.text((pad, 14), 'Haudenosaunee (rev17) — Estruturas Reconstruídas em Minecraft 1.20.1', fill=(240, 232, 220))
for idx, (mod, label) in enumerate(modules):
    r, c = divmod(idx, 3)
    x = pad + c * (tw + pad)
    y = header + r * (th + 26)
    img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    grid.paste(img, (x, y))
    gdraw.text((x, y + th + 4), label, fill=(230, 220, 200))
grid.save(out_dir / 'prancha_estruturas_rev17.png')
print('Saved comparacao_antes_depois.png and prancha_estruturas_rev17.png')
