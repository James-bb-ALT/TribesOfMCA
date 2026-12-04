"""Generate Maya before/after comparison board and 3x3 overview sheet from real Minecraft screenshots."""
from pathlib import Path
from PIL import Image, ImageDraw

root = Path(__file__).resolve().parents[2]
flat = root / 'dist/qa-1900/flat'
out_dir = root / 'dist/qa-1900'

modules = [
    ('pyramid_temple', 'Templo-Pirâmide'),
    ('courtyard_palace', 'Palácio e Pátio'),
    ('ball_court', 'Quadra de Jogo de Bola'),
    ('round_observatory', 'Observatório (El Caracol)'),
    ('thatched_home_small', 'Casa Pequena'),
    ('thatched_home_medium', 'Casa Média'),
    ('thatched_home_large', 'Casa Grande'),
    ('ceremonial_square', 'Altar e Praça Cerimonial'),
    ('terrace_workyard', 'Milpa e Oficina'),
]

tw, th = 440, 288
pad = 16
header = 44

board = Image.new('RGB', (tw * 2 + pad * 3, (th + 28) * len(modules) + header + pad), (28, 30, 26))
draw = ImageDraw.Draw(board)
draw.text((pad, 14), 'Maia — Comparação Antes (Quadriculado/Feno) vs Depois (Calcário, Estuque e Palha)', fill=(240, 236, 224))

for idx, (mod, label) in enumerate(modules):
    y = header + idx * (th + 28)
    before_img = Image.open(flat / f'{mod}_before.png').resize((tw, th), Image.Resampling.LANCZOS)
    after_img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    board.paste(before_img, (pad, y))
    board.paste(after_img, (pad * 2 + tw, y))
    draw.text((pad, y + th + 4), f'{label} — Antes', fill=(190, 180, 165))
    draw.text((pad * 2 + tw, y + th + 4), f'{label} — Depois (rev19)', fill=(225, 220, 195))

board.save(out_dir / 'comparacao_antes_depois.png')

grid = Image.new('RGB', (tw * 3 + pad * 4, (th + 26) * 3 + header + pad), (28, 30, 26))
gdraw = ImageDraw.Draw(grid)
gdraw.text((pad, 14), 'Maia (rev19) — Estruturas Reconstruídas em Minecraft 1.20.1', fill=(240, 236, 224))
for idx, (mod, label) in enumerate(modules):
    r, c = divmod(idx, 3)
    x = pad + c * (tw + pad)
    y = header + r * (th + 26)
    img = Image.open(flat / f'{mod}_front_iso.png').resize((tw, th), Image.Resampling.LANCZOS)
    grid.paste(img, (x, y))
    gdraw.text((x, y + th + 4), label, fill=(230, 225, 205))
grid.save(out_dir / 'prancha_estruturas_rev19.png')
print('Saved comparacao_antes_depois.png and prancha_estruturas_rev19.png')
