"""Fail closed: package only the binary validated by all three natural worlds."""
from pathlib import Path
import json,hashlib,zipfile,shutil,subprocess,sys,re
root=Path(__file__).resolve().parents[2];qa=root/'dist/qa-1600'
artifact=root/'build-qa1600/libs/TribesOfMCA-Forge-1.20.1-16.0.0-rc.1.jar'
digest=lambda p:hashlib.sha256(p.read_bytes()).hexdigest()
tested_hash=digest(artifact)
build=(root/'QA-1600-release-build.log').read_text(encoding='utf8',errors='replace')
assert 'BUILD SUCCESSFUL' in build
suites=len(re.findall(r'^> Task :regression',build,re.M))
subprocess.run([sys.executable,str(Path(__file__).with_name('verify_saves.py'))],check=True)
with zipfile.ZipFile(artifact) as production:
    assert 'dev/arandu/tribes/GuaraniVegetationCleanup.class' in production.namelist()
    assert not any(n.startswith('qa/') or 'tribesqa1600' in n for n in production.namelist())
    resources={n:hashlib.sha256(production.read(n)).hexdigest() for n in production.namelist()
               if n.startswith('assets/tribesofmca/') or '/structures/modular/guarani/' in n}
scenarios=[]
for mode in ['minimal','terrain','seed2']:
    folder=qa/mode;result=json.loads((folder/'result.json').read_text())
    assert result['pass'] and result['exit']==0
    log=(folder/'server.log').read_text()
    assert 'PASS no_post_decoration_tree_intrusions 0' in log and 'PASS four_granary_poles' in log
    mods=json.loads((folder/'mods.json').read_text())
    assert next(m['sha256'] for m in mods if m['file'].startswith('TribesOfMCA-'))==tested_hash
    frames=json.loads((folder/'captures/captures.json').read_text())
    assert frames['production_sha256']==tested_hash and len(frames['frames'])==10
    for f in frames['frames']:assert digest(folder/'captures'/f['file'])==f['sha256']
    scenarios.append({'scenario':mode,'mods':len(mods),'pass':True,'captures':10})
flat=json.loads((qa/'visual/captures.json').read_text());assert len(flat['frames'])==56
for f in flat['frames']:assert digest(qa/'visual'/f['file'])==f['sha256']
flat_jar=next((Path(flat['run'])/'mods').glob('TribesOfMCA-*.jar'))
with zipfile.ZipFile(flat_jar) as old:
    assert all(hashlib.sha256(old.read(n)).hexdigest()==h for n,h in resources.items()),'Visual resources changed; recapture flat world.'
subprocess.run([sys.executable,str(Path(__file__).with_name('gallery.py'))],check=True)
target=root/'dist/TribesOfMCA-16.0.0-rc.1-Forge-1.20.1.jar'
metadata=['pack.mcmeta','META-INF/mods.toml']
assert json.loads((root/'src/main/resources/pack.mcmeta').read_text(encoding='utf8'))['pack']['pack_format']==15
assert 'version="16.0.0-rc.1"' in (root/'src/main/resources/META-INF/mods.toml').read_text(encoding='utf8')
with zipfile.ZipFile(artifact) as source,zipfile.ZipFile(target,'w') as destination:
    assert not any(n.upper().endswith(('.SF','.RSA','.DSA')) for n in source.namelist())
    for entry in source.infolist():
        data=(root/'src/main/resources'/entry.filename).read_bytes() if entry.filename in metadata else source.read(entry)
        destination.writestr(entry,data)
with zipfile.ZipFile(artifact) as tested,zipfile.ZipFile(target) as delivered:
    assert tested.namelist()==delivered.namelist()
    assert all(tested.read(n)==delivered.read(n) for n in tested.namelist() if n not in metadata)
release_hash=digest(target)
Path(str(target)+'.sha256').write_text(release_hash+'  '+target.name+'\n')
proof={'version':'16.0.0-rc.1','sha256':release_hash,'tested_binary_sha256':tested_hash,'final_description_updates_only':metadata,'bytes':target.stat().st_size,
       'regression_tasks':suites,'scenarios':scenarios,'flat_captures':56,'natural_captures':30,
       'flat_visual_resources_identical_to_release':True,'production_contains_probe':False}
(qa/'release-verification.json').write_text(json.dumps(proof,indent=2))
(qa/'artifact.json').write_text(json.dumps({'file':target.name,**proof},indent=2))
(qa/'README.md').write_text(f'''# Guarani 16.0.0-rc.1 — validação concluída

[JAR de produção](../TribesOfMCA-16.0.0-rc.1-Forge-1.20.1.jar) · [comparação antes/referência/depois](gallery/antes-referencia-depois.jpg) · [revisão técnica](../../docs/REVISAO-GUARANI-1600.md)

Build Java 17 aprovado, com {suites} tarefas de regressão. Os cenários minimal (seed 713), seed2 (12345) e terrain (713, com addons e geradores do perfil Optimized fps) passaram. Cada cenário registrou oito módulos e caminhos, serialização das nove peças, ausência de troncos/folhas invadindo os lotes após decoração, quatro pilares apoiados e sete moradores com IA ativa. Foram conferidos os sete vínculos de cama, trabalho e residência no MCA também nos arquivos salvos após parada limpa.

## Capturas reais

56 imagens no cenário plano: seis vistas por módulo e oito imagens históricas. Mais 30 imagens de implantação natural: oito módulos e duas vistas gerais por cenário. Originais e hashes em `visual/captures.json` e `<cenário>/captures/captures.json`.

As capturas planas usam exatamente os mesmos recursos visuais e templates Guarani do JAR entregue; a igualdade dos arquivos foi verificada. O código de servidor mudou depois delas para concluir a limpeza de vegetação e os apoios. Os três cenários naturais e suas capturas usam o mesmo binário de teste. No empacotamento final foram atualizadas apenas as descrições de `pack.mcmeta` e `mods.toml`, preservando versão e formato; todas as demais entradas do JAR foram comparadas byte a byte. Os dois hashes estão registrados no comprovante. A verificação é reproduzível por `tools/qa1600/finish.py`.

| Construção | Seis vistas |
|---|---|
| Oga pequena | [Prancha](gallery/oga_small.jpg) |
| Oga média | [Prancha](gallery/oga_medium.jpg) |
| Oga grande | [Prancha](gallery/oga_large.jpg) |
| Casa comunal | [Prancha](gallery/tatyi_communal_house.jpg) |
| Opy | [Prancha](gallery/opy_prayer_house.jpg) |
| Cozinha | [Prancha](gallery/kitchen_work_shelter.jpg) |
| Celeiro | [Prancha](gallery/raised_granary.jpg) |
| Abrigo agrícola | [Prancha](gallery/farm_shelter.jpg) |

Implantação: [MCA mínimo](gallery/natural-minimal.jpg), [segunda seed](gallery/natural-seed2.jpg), [terrenos e addons](gallery/natural-terrain.jpg).

## Inspeção e limites

A avaliação individual usa silhueta, cobertura, materiais, estrutura e função: varanda longitudinal da casa comunal; fachada triangular e fogo da Opy; cozinha aberta com caldeirão suspenso; três casas habitáveis distintas; celeiro vazado com escada; roça integrada ao abrigo. Beirais, amarrações, recipientes e interiores foram fotografados. A implantação foi inspecionada separadamente nas três amostras naturais. A primeira rodada detectou vegetação tardia invadindo os edifícios; suas imagens estão preservadas em `iteration-vegetation`. A correção processa somente chunks novos, em uma fila limitada ao fim do tick, evitando reentrância durante a carga do chunk. Não faz varredura contínua do mundo nem altera chunks antigos.

Os pesos artísticos do pedido orientaram a inspeção; não há uma porcentagem automática de fidelidade. Esta aprovação cobre as vistas e amostras registradas, não todas as seeds nem uma campanha longa de jogo. O cenário terrain usa a seleção de mods listada no manifesto, não o modpack inteiro. Testes visuais desta revisão cobrem construções Guarani; não revalidam todas as combinações animadas de roupas dos NPCs.

## Artefato

SHA-256: `{release_hash}`. Tamanho: {target.stat().st_size} bytes. O probe fica fora do JAR de produção. Evidência consolidada em [release-verification.json](release-verification.json). Entrega local: este diretório não possui repositório Git ou remoto configurado.
''',encoding='utf8')
print(json.dumps(proof,indent=2))
