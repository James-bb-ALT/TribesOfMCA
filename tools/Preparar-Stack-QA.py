import pathlib,urllib.request,subprocess,os,json,shutil
root=pathlib.Path(os.environ['TEMP'])/'tribesofmca-qa-stack'
root.mkdir(exist_ok=True); server=root/'server';server.mkdir(exist_ok=True)
installer=root/'forge-1.20.1-47.4.28-installer.jar'
if not installer.exists():subprocess.run(['curl.exe','-L','--fail','--max-time','60','-A','Mozilla/5.0','https://maven.minecraftforge.net/net/minecraftforge/forge/1.20.1-47.4.28/forge-1.20.1-47.4.28-installer.jar','-o',str(installer)],check=True)
with (root/'install.log').open('w') as log:
 r=subprocess.run([str(pathlib.Path.home()/'.jdks/temurin-17/bin/java.exe'),'-jar',str(installer),'--installServer'],cwd=server,stdout=log,stderr=subprocess.STDOUT)
print('INSTALL_EXIT',r.returncode)
if r.returncode:raise SystemExit(r.returncode)
inv=json.loads(pathlib.Path('QA-STACK-INVENTORY.json').read_text()); profile=pathlib.Path(inv['profile'])
(server/'mods').mkdir(exist_ok=True)
for m in inv['mods']:shutil.copy2(profile/'mods'/m['file'],server/'mods'/m['file'])
shutil.copy2('dist/TribesOfMCA-2.0.0-rc.1-Forge-1.20.1.jar',server/'mods'/'TribesOfMCA-2.0.0-rc.1.jar')
(server/'eula.txt').write_text('eula=true\n')
(server/'user_jvm_args.txt').write_text('-Xms256M\n-Xmx2G\n')
(server/'server.properties').write_text('server-ip=127.0.0.1\nserver-port=25577\nonline-mode=false\nlevel-name=qa-stack\nlevel-seed=240112026\nmax-players=2\nview-distance=3\nsimulation-distance=3\nspawn-protection=0\n')
# Copy only MCA gameplay settings. Never copy AI credentials or the profile worlds.
(server/'config').mkdir(exist_ok=True)
mca=json.loads((profile/'config/mca.json').read_text())
for k in list(mca):
 if any(x in k.lower() for x in ['token','apikey','endpoint','url','systemprompt','resourcenames']):mca.pop(k)
mca['enableVillagerChatAI']=False;mca['enableOnlineTTS']=False
(server/'config/mca.json').write_text(json.dumps(mca,indent=2))
for f in (profile/'config').glob('*.toml'):
 if f.name.startswith(('mcacapitals','mcaconversations','mcacrime','mcamobcompat','mcaquests','mcareputation','mca-descendants','guardvillagers','townstead')):shutil.copy2(f,server/'config'/f.name)
print('QA_ROOT',root)
