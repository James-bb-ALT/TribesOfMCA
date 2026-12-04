"""Sequential isolated client smoke tests; never targets an existing process."""
import importlib.util
import json
import os
from pathlib import Path
import sys
import time

import nbtlib

source = Path(__file__).with_name('qa_production_070.py')
result_path = source.parents[1] / 'dist/QA-070-cultures-runtime.json'
results = json.loads(result_path.read_text()) if result_path.exists() else {}
os.environ['TRIBES_QA_RUN_ID'] = time.strftime('%Y%m%d-%H%M%S')
for culture in (sys.argv[1:] or ['nordic', 'guarani', 'maya', 'hausa', 'haudenosaunee', 'pirates']):
    os.environ['TRIBES_QA_CULTURE'] = culture
    spec = importlib.util.spec_from_file_location('qa_' + culture, source)
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    process = module.launch()
    log_path = module.PROJECT / f'dist/CLIENT-PRODUCTION-070-{culture}.log'
    storage = module.WORLD / 'data/command_storage_tribesqa.dat'
    deadline = time.monotonic() + 180
    complete = False
    while time.monotonic() < deadline and process.poll() is None:
        text = log_path.read_text(encoding='utf-8', errors='replace')
        if f'[QA070] CULTURE_END {culture}' in text and 'Saving and pausing game' in text and storage.exists():
            time.sleep(4)
            complete = True
            break
        time.sleep(1)
    item = {'pid': process.pid, 'world': str(module.WORLD), 'completed_marker_and_save': complete}
    if complete:
        data = nbtlib.load(storage)['data']['contents']['results']
        item['command_results'] = {k: int(v) for k, v in data.items()}
        item['recognized_culture_in_chat'] = f'cultura=tribesofmca:{culture}' in text
    else:
        item['exit_code'] = process.poll()
    results[culture] = item
    (module.PROJECT / 'dist/QA-070-cultures-runtime.json').write_text(json.dumps(results, indent=2))
    print('CULTURE_RESULT', culture, json.dumps(item), flush=True)
    if process.poll() is None:
        # Only our Popen handle is terminated, after the disposable world saved.
        process.terminate()
        process.wait(timeout=30)
    if not complete:
        raise SystemExit('Stopped after failed culture startup: ' + culture)
