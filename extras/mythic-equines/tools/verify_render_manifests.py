import json
from pathlib import Path
from PIL import Image

project_root = Path(__file__).resolve().parents[3]
model_root = Path(__file__).resolve().parents[1]
for rel in ("reports/visual/RENDER_MANIFEST.json", "reports/visual/SOURCE_BODY_RENDER_MANIFEST.json", "reports/visual/ANIMATION_RENDER_MANIFEST.json"):
    data = json.loads((model_root / rel).read_text(encoding="utf-8"))
    rows = data.get("renders", data) if isinstance(data, dict) else data
    missing, wrong_size = [], []
    for row in rows:
        relative = Path(row["path_relative"])
        candidates = (model_root / relative, project_root / relative)
        path = next((candidate for candidate in candidates if candidate.is_file()), candidates[0])
        if not path.is_file():
            missing.append(str(path))
            continue
        expected = tuple(int(value) for value in row["resolution_px"].lower().split("x"))
        with Image.open(path) as image:
            if image.size != expected:
                wrong_size.append((str(path), image.size, expected))
    print(f"{rel}: rows={len(rows)}, missing={len(missing)}, wrong_dimensions={len(wrong_size)}")
