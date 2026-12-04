#!/usr/bin/env python3
"""Run all standalone Java 17 suites and resource audit; no Forge dependencies."""
from pathlib import Path
import subprocess,tempfile,sys
root=Path(__file__).resolve().parent
main=list((root/'src/main/java/dev/arandu/tribes/politics').glob('*.java'))
tests=sorted((root/'src/test/java/dev/arandu/tribes/politics').glob('*Test.java'))
with tempfile.TemporaryDirectory(prefix='tribes062qa_') as work:
    subprocess.run(['javac','--release','17','-encoding','UTF-8','-d',work,*map(str,main),*map(str,tests)],check=True)
    for test in tests:
        subprocess.run(['java','-ea','-cp',work,'dev.arandu.tribes.politics.'+test.stem],check=True)
subprocess.run([sys.executable,str(root/'Verificar-Recursos.py')],check=True)
print(f'PASS: {len(tests)} standalone Java suites | 6 cultures | resources (not a Forge runtime check)')
