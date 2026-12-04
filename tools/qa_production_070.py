"""Isolated production Forge smoke runner. Requires minecraft-launcher-lib and nbtlib.

Only writes to LOCALAPPDATA/TribesOfMCA-QA070-Forge4730-root and project dist.
No launcher credentials, user worlds, or Modrinth profile are accessed.
"""
import json
import os
from pathlib import Path
import shutil
import subprocess
import uuid

import minecraft_launcher_lib
from nbtlib import File, Compound, String, Int, Long, Byte, List, IntArray

PROJECT = Path(__file__).resolve().parents[1]
RUNTIME = Path(os.environ['LOCALAPPDATA']) / 'TribesOfMCA-QA070-Forge4730-root'
GAME = RUNTIME / 'game'
CULTURE = os.environ.get('TRIBES_QA_CULTURE', 'pirates')
assert CULTURE in ('nordic', 'guarani', 'maya', 'hausa', 'haudenosaunee', 'pirates')
WORLD_NAME = 'TribesQA070-' + CULTURE if 'TRIBES_QA_CULTURE' in os.environ else 'TribesQA070'
if os.environ.get('TRIBES_QA_RUN_ID'):
    WORLD_NAME += '-' + os.environ['TRIBES_QA_RUN_ID']
WORLD = GAME / 'saves' / WORLD_NAME
JAVA = Path(os.environ.get('TRIBES_QA_JAVA', str(Path(os.environ['TEMP']) / 'tribes070-runtime/jdk17/jdk-17.0.21+9/bin/java.exe')))


def prepare():
    mods = GAME / 'mods'
    mods.mkdir(parents=True, exist_ok=True)
    for source in [PROJECT / 'dist/TribesOfMCA-0.7.0-alpha.1-Forge-1.20.1.jar',
                   PROJECT / 'minecraft-comes-alive-7.7.1-beta.5+1.20.1-universal.jar',
                   PROJECT / 'townstead-0.8.0-1.20.1.jar']:
        shutil.copy2(source, mods / source.name)
    (GAME / 'options.txt').write_text('pauseOnLostFocus:false\nrenderDistance:6\nsimulationDistance:5\nmaxFps:30\n', encoding='utf-8')
    WORLD.mkdir(parents=True, exist_ok=True)
    if not (WORLD / 'level.dat').exists():
        dimensions = Compound({
            'minecraft:overworld': Compound({'type': String('minecraft:overworld'),
                'generator': Compound({'type': String('minecraft:flat'), 'settings': Compound({
                    'biome': String('minecraft:plains'), 'lakes': Byte(0), 'features': Byte(0),
                    'layers': List[Compound]([Compound({'height': Int(h), 'block': String(b)})
                        for h, b in [(1, 'minecraft:bedrock'), (2, 'minecraft:dirt'), (1, 'minecraft:grass_block')]]),
                    'structure_overrides': List[String]([])})})}),
            'minecraft:the_nether': Compound({'type': String('minecraft:the_nether'), 'generator': Compound({
                'type': String('minecraft:noise'), 'settings': String('minecraft:nether'),
                'biome_source': Compound({'type': String('minecraft:multi_noise'), 'preset': String('minecraft:nether')})})}),
            'minecraft:the_end': Compound({'type': String('minecraft:the_end'), 'generator': Compound({
                'type': String('minecraft:noise'), 'settings': String('minecraft:end'),
                'biome_source': Compound({'type': String('minecraft:the_end')})})}),
        })
        data = Compound({'DataVersion': Int(3465), 'Version': Compound({'Id': Int(3465), 'Name': String('1.20.1'), 'Series': String('main'), 'Snapshot': Byte(0)}),
            'LevelName': String('Tribes QA070 ROOT isolated'), 'GameType': Int(1), 'allowCommands': Byte(1),
            'hardcore': Byte(0), 'Difficulty': Byte(2), 'initialized': Byte(1), 'SpawnX': Int(0), 'SpawnY': Int(5), 'SpawnZ': Int(0),
            'Time': Long(0), 'DayTime': Long(1000), 'LastPlayed': Long(0),
            'DragonFight': Compound({'NeedsStateScanning': Byte(1), 'DragonKilled': Byte(0),
                'PreviouslyKilled': Byte(0), 'Gateways': IntArray(list(range(20)))}),
            'DataPacks': Compound({'Enabled': List[String]([String('vanilla'), String('file/qa070')]), 'Disabled': List[String]([])}),
            'WorldGenSettings': Compound({'seed': Long(700), 'generate_features': Byte(0), 'bonus_chest': Byte(0), 'dimensions': dimensions})})
        File({'Data': data}, gzipped=True).save(WORLD / 'level.dat')
    pack = WORLD / 'datapacks/qa070'
    functions = pack / 'data/tribesqa/functions'
    functions.mkdir(parents=True, exist_ok=True)
    (pack / 'pack.mcmeta').write_text(json.dumps({'pack': {'pack_format': 15, 'description': 'Disposable Tribes QA070 command smoke'}}))
    tags = pack / 'data/minecraft/tags/functions'
    tags.mkdir(parents=True, exist_ok=True)
    (tags / 'tick.json').write_text(json.dumps({'values': ['tribesqa:tick']}))
    entity_tags = pack / 'data/tribesqa/tags/entity_types'
    entity_tags.mkdir(parents=True, exist_ok=True)
    (entity_tags / 'villagers.json').write_text(json.dumps({'values': ['mca:male_villager', 'mca:female_villager']}))
    (functions / 'tick.mcfunction').write_text('execute as @a[tag=!tribesqa_stage2] at @s run function tribesqa:start\n')
    commands = ['tribes doctor', 'tribes culture list', 'tribes culture inspect', 'tribes civic catalog', 'tribes civic status', 'tribes crew status', 'tribes wardrobe status']
    lines = ['tag @s add tribesqa_stage2', 'say [QA070] BASE_BEGIN']
    for i, command in enumerate(commands):
        lines += [f'execute store result storage tribesqa:results command_{i} int 1 run {command}']
    lines += ['say [QA070] BASE_COMPLETE', 'function tribesqa:templates',
              'townstead founding profiles', f'say [QA070] CULTURE_BEGIN {CULTURE}',
              f'execute store result storage tribesqa:results village_spawn int 1 run townstead debug village "tribesofmca:{CULTURE}_village" 8',
              'execute at @e[type=#tribesqa:villagers,nbt={Age:0},sort=nearest,limit=1] run tp @s ~ ~ ~',
              'tribes culture inspect', 'tribes civic catalog']
    for key, command in [('found', 'tribes crew force'), ('status', 'tribes crew status'),
                         ('civic', 'tribes civic status'), ('follow', 'tribes order follow'),
                         ('hold', 'tribes order hold'), ('guard', 'tribes order guard'),
                         ('retreat', 'tribes order retreat'), ('social_menu', 'tribes social menu'),
                         ('social_greet', 'tribes social greet')]:
        lines.append(f'execute store result storage tribesqa:results {key} int 1 run {command}')
    lines += [f'say [QA070] CULTURE_END {CULTURE}', 'data get storage tribesqa:results']
    (functions / 'start.mcfunction').write_text('\n'.join(lines) + '\n')
    manifest = json.loads((PROJECT / 'docs/civic/template-manifest.json').read_text(encoding='utf-8-sig'))
    lines = ['say [QA070] TEMPLATES_BEGIN']
    for i, template in enumerate(manifest['templates']):
        x, z = (i % 5) * 32 - 64, (i // 5) * 32 - 64
        lines.append(f'execute store success storage tribesqa:results template_{i} byte 1 run place template {template["id"]} {x} 5 {z}')
    lines += ['say [QA070] TEMPLATES_COMPLETE', 'data get storage tribesqa:results']
    (functions / 'templates.mcfunction').write_text('\n'.join(lines) + '\n')


def launch(log_name=None):
    if not JAVA.is_file():
        raise SystemExit('Set TRIBES_QA_JAVA to a Java 17 executable.')
    if not (RUNTIME / 'versions/1.20.1-forge-47.3.0/1.20.1-forge-47.3.0.json').exists():
        minecraft_launcher_lib.forge.install_forge_version('1.20.1-47.3.0', str(RUNTIME), java=str(JAVA))
    prepare()
    versions = [p.stem for p in (RUNTIME / 'versions').glob('*/*.json') if 'forge-47.3.0' in p.stem]
    assert len(versions) == 1, versions
    options = {'username': 'QA070_Root', 'uuid': str(uuid.uuid3(uuid.NAMESPACE_DNS, 'OfflinePlayer:QA070_Root')), 'token': '0',
        'executablePath': str(JAVA), 'gameDirectory': str(GAME), 'jvmArguments': ['-Xmx3G', '-Xms512M'],
        'customResolution': True, 'resolutionWidth': '960', 'resolutionHeight': '540',
        'quickPlaySingleplayer': WORLD_NAME, 'launcherName': 'Tribes-QA070-isolated', 'launcherVersion': '1'}
    command = minecraft_launcher_lib.command.get_minecraft_command(versions[0], str(RUNTIME), options)
    if log_name is None:
        log_name = f'CLIENT-PRODUCTION-070-{CULTURE}.log' if 'TRIBES_QA_CULTURE' in os.environ else 'CLIENT-PRODUCTION-070.log'
    log = (PROJECT / 'dist' / log_name).open('w', encoding='utf-8')
    process = subprocess.Popen(command, cwd=GAME, stdout=log, stderr=subprocess.STDOUT)
    record = {'pid': process.pid, 'runtime': str(RUNTIME), 'game': str(GAME), 'world': str(WORLD), 'version': versions[0]}
    (PROJECT / 'dist/QA-070-client-process.json').write_text(json.dumps(record, indent=2))
    print(json.dumps(record), flush=True)
    return process


if __name__ == '__main__':
    process = launch()
    raise SystemExit(process.wait())
