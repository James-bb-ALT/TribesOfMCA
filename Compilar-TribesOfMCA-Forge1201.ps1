#Requires -Version 5.1
<#
  Corrige o erro "$home is read-only" do compilador 0.2.8 e compila o
  projeto Forge 1.20.1. Usa as fontes existentes na pasta indicada.
  Requer Internet para ForgeGradle/MDK e um JDK 17.
  Sintaxe:
    powershell -ExecutionPolicy Bypass -File "$env:USERPROFILE\Downloads\Compilar-TribesOfMCA-Forge1201.ps1" -ProjectPath "C:\...\TribesOfMCA-2.0.0-rc.1-Codigo-Fonte-Forge1201"
#>
[CmdletBinding()]
param(
  [string]$ProjectPath = $PSScriptRoot,
  [switch]$NoRunTests,
  [string]$DestinationPath = "$env:USERPROFILE\Downloads"
)
$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest

function Assert-Exit([string]$step) {
  if ($LASTEXITCODE -ne 0) { throw "Falha em $step (codigo $LASTEXITCODE)." }
}
function Test-Jdk17([string]$jdkFolder) {
  if (-not $jdkFolder) { return $false }
  $javaExe = Join-Path $jdkFolder 'bin\java.exe'
  $javacExe = Join-Path $jdkFolder 'bin\javac.exe'
  if (-not ((Test-Path -LiteralPath $javaExe) -and (Test-Path -LiteralPath $javacExe))) { return $false }
  try {
    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $javaExe
    $psi.Arguments = '-version'
    $psi.UseShellExecute = $false
    $psi.RedirectStandardError = $true
    $psi.RedirectStandardOutput = $true
    $psi.CreateNoWindow = $true
    $proc = [System.Diagnostics.Process]::Start($psi)
    try {
      $versionOutput = $proc.StandardError.ReadToEnd() + $proc.StandardOutput.ReadToEnd()
      $proc.WaitForExit()
      return ($proc.ExitCode -eq 0 -and $versionOutput -match 'version\s+"17[.]')
    } finally { $proc.Dispose() }
  } catch { return $false }
}

$project = (Resolve-Path -LiteralPath $ProjectPath).ProviderPath
if (-not (Test-Path -LiteralPath (Join-Path $project 'build.gradle'))) {
  throw "Projeto nao encontrado: $project (faltou build.gradle)."
}
if (-not (Test-Path -LiteralPath (Join-Path $project 'src\main\java'))) {
  throw "Projeto incompleto em $project (faltou src\main\java)."
}
if (-not (Test-Path -LiteralPath $DestinationPath -PathType Container)) {
  New-Item -Path $DestinationPath -ItemType Directory -Force | Out-Null
}

# 0.6.0: script autossuficiente; nao reescreve nem substitui a si mesmo.

Write-Host 'Tribes of MCA 2.0.0-rc.1 | Forge 1.20.1 | Java 17' -ForegroundColor Cyan
Write-Host "Projeto: $project"

# Procura JDK 17 sem declarar a variavel reservada $HOME.
$jdkCandidates = New-Object 'System.Collections.Generic.List[string]'
foreach ($candidate in @($env:JAVA_HOME, $env:JDK_HOME)) {
  if ($candidate) { $jdkCandidates.Add($candidate) }
}
$searchRoots = New-Object 'System.Collections.Generic.List[string]'
if ($env:USERPROFILE) { $searchRoots.Add((Join-Path $env:USERPROFILE '.jdks')) }
if ($env:ProgramFiles) {
  $searchRoots.Add((Join-Path $env:ProgramFiles 'Eclipse Adoptium'))
  $searchRoots.Add((Join-Path $env:ProgramFiles 'Java'))
  $searchRoots.Add((Join-Path $env:ProgramFiles 'Microsoft'))
  $searchRoots.Add((Join-Path $env:ProgramFiles 'Amazon Corretto'))
  $searchRoots.Add((Join-Path $env:ProgramFiles 'Zulu'))
}
if ($env:LOCALAPPDATA) { $searchRoots.Add((Join-Path $env:LOCALAPPDATA 'Programs\Eclipse Adoptium')) }
foreach ($jdkRoot in $searchRoots) {
  if (Test-Path -LiteralPath $jdkRoot -PathType Container) {
    Get-ChildItem -LiteralPath $jdkRoot -Directory -ErrorAction SilentlyContinue |
      Where-Object { $_.Name -match '(?:^|[^0-9])17(?:[^0-9]|$)' } |
      ForEach-Object { $jdkCandidates.Add($_.FullName) }
  }
}
$javaCommand = Get-Command 'java.exe' -ErrorAction SilentlyContinue
if ($javaCommand) { $jdkCandidates.Add((Split-Path -Parent (Split-Path -Parent $javaCommand.Source))) }

$selectedJdk = $null
foreach ($jdkCandidate in ($jdkCandidates | Select-Object -Unique)) {
  if (Test-Jdk17 $jdkCandidate) { $selectedJdk = $jdkCandidate; break }
}
if (-not $selectedJdk) {
  throw 'JDK 17 nao encontrado. Instale pelo PowerShell: winget install --id EclipseAdoptium.Temurin.17.JDK -e  (depois abra novo PowerShell).'
}
$env:JAVA_HOME = $selectedJdk
$env:PATH = (Join-Path $selectedJdk 'bin') + ';' + $env:PATH
Write-Host "JDK 17 selecionado: $selectedJdk" -ForegroundColor Green

Push-Location -LiteralPath $project
try {
  if (-not (Test-Path -LiteralPath '.\gradlew.bat')) {
    $forgeVersion = '1.20.1-47.3.0'
    $url = "https://maven.minecraftforge.net/net/minecraftforge/forge/$forgeVersion/forge-$forgeVersion-mdk.zip"
    $knownSha1 = 'debdc4cb1e51f46bc50e814e9c7dc0ff92efc56c' # MDK oficial Forge 47.3.0
    $temporary = Join-Path $env:TEMP ('tribes-mdk-' + [guid]::NewGuid().ToString('N'))
    New-Item -ItemType Directory -Path $temporary | Out-Null
    try {
      $mdkFile = Join-Path $temporary 'mdk.zip'
      Write-Host 'Baixando wrapper oficial do Forge 47.3.0...'
      [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
      Invoke-WebRequest -Uri $url -OutFile $mdkFile -UseBasicParsing
      $actualSha1 = (Get-FileHash -LiteralPath $mdkFile -Algorithm SHA1).Hash.ToLowerInvariant()
      if ($actualSha1 -ne $knownSha1) {
        throw "MDK Forge com SHA1 incorreto: $actualSha1. Esperado: $knownSha1. Abortando."
      }
      $unpacked = Join-Path $temporary 'unpacked'
      Expand-Archive -LiteralPath $mdkFile -DestinationPath $unpacked
      foreach ($f in @('gradlew.bat','gradlew')) {
        $origin = Join-Path $unpacked $f
        if (-not (Test-Path -LiteralPath $origin)) { throw "MDK sem $f" }
        Copy-Item -LiteralPath $origin -Destination (Join-Path $project $f) -Force
      }
      $wrapperOrigin = Join-Path $unpacked 'gradle\wrapper'
      $wrapperDest = Join-Path $project 'gradle\wrapper'
      if (-not (Test-Path -LiteralPath $wrapperOrigin)) { throw 'MDK sem gradle/wrapper.' }
      New-Item -ItemType Directory -Path $wrapperDest -Force | Out-Null
      Copy-Item -Path (Join-Path $wrapperOrigin '*') -Destination $wrapperDest -Force
    } finally {
      if (Test-Path -LiteralPath $temporary) { Remove-Item -LiteralPath $temporary -Recurse -Force }
    }
  }

  # Gera ZIP de fontes reais, sem caches, arquivos compilados ou mundos.
  $stage = Join-Path $env:TEMP ('tribes-source-' + [guid]::NewGuid().ToString('N'))
  New-Item -ItemType Directory -Path $stage | Out-Null
  try {
    foreach ($folder in @('src','gradle','.github','tools','docs')) {
      $from = Join-Path $project $folder
      if (Test-Path -LiteralPath $from -PathType Container) {
        Copy-Item -LiteralPath $from -Destination (Join-Path $stage $folder) -Recurse -Force
      }
    }
    foreach ($name in @('build.gradle','settings.gradle','gradle.properties','README.md','QA-STATUS.md',
                        'Compilar-TribesOfMCA-Forge1201.ps1','Testar-Nucleo-Politico.ps1',
                        'CODEX.md','CODEX_HANDOFF_095.md','RC1_RELEASE_PLAN.md','CODEX_HANDOFF_100.md','CODEX_PROMPT_100_LUNA_LOW.md','QA-100-STATUS.md','CODEX_PROMPT_095_LUNA_LOW.md','VISUAL_FESTIVAIS_095.md','CHANGELOG_095.md','CODEX_HANDOFF_094.md','CODEX_PROMPT_094_LUNA_LOW.md','ECONOMIA_FISICA_ROTAS_094.md','CHANGELOG_094.md','CODEX_PROMPT_080_LUNA_LOW.md','CODEX_PROMPT_081_LUNA_LOW.md','PORTING_BACKLOG.md','MIGRATION_MATRIX.md','FISH_OF_THIEVES_1201.md',
                        'Verificar-Recursos.py','Verificar-APIs-MCA-Townstead.py','Verificar-Conversations-ABI.py','qa-api-contract.json',
                        'CULTURAL_PARITY_AUDIT.md','KINGDOMS_READONLY_060.md','Verificar-APIs-Kingdoms.py','INTEGRACAO_MCA_TOWNSTEAD_CONVERSATIONS_081.md','CODEX_HANDOFF_081.md',
                        'Testar-Nucleo-Multitribo.py','Verificar-Estruturas-070.py','CIVIC_DEVELOPMENT_070.md','WORLD_DYNAMICS_080.md','QA-080-GRADLE-BLOCKER.log','CODEX_HANDOFF_070.md','SOCIAL_MCA_1201.md','Verificar-JAR-Forge.py','RELEASE_GATE_062.md',
                        'VALIDACAO_REAL_062.md','CODEX_HANDOFF_062.md',
                        'FIXES_063.md','CODEX_HANDOFF_063.md','MCA_CONVERSATIONS_SCOPE_063.md',
                        'QA-RUN-064.txt','TribesOfMCA-0.6.4-Prompt-Codex.md',
                        'gradlew.bat','gradlew','.gitignore','LICENSE',
                        'QA-101-STATUS.md','CHANGELOG_101.md','RELEASE_NOTES_101.md',
                        'QA-200-STATUS.md','CHANGELOG_200.md','RELEASE_NOTES_200.md','DWARVEN_INTEGRATION_200.md','QA-STACK-INVENTORY.json',
                        'CHANGELOG_100.md','Verificar-Preflight-100.py','MANIFEST_SHA256.txt',
                        'AUTOMACAO_090.md','CHANGELOG_090.md','CODEX_HANDOFF_090.md','CODEX_HANDOFF_091.md','CODEX_HANDOFF_092.md','CODEX_HANDOFF_093.md','CHANGELOG_093.md','CODEX_PROMPT_093_LUNA_LOW.md','PROTECAO_MUNDO_092.md','CHANGELOG_092.md','Verificar-Conversations-Native-092.py','CODEX_PROMPT_092_LUNA_LOW.md','CODEX_PROMPT_091_LUNA_LOW.md','CHANGELOG_091.md','INTEGRACAO_CAPITALS_DIALOGO_091.md','Verificar-APIs-Capitals.py','CODEX_PROMPT_090_LUNA_LOW.md')) {
      $from = Join-Path $project $name
      if (Test-Path -LiteralPath $from -PathType Leaf) {
        Copy-Item -LiteralPath $from -Destination (Join-Path $stage $name) -Force
      }
    }
    $sourceArchive = Join-Path $DestinationPath 'TribesOfMCA-2.0.0-rc.1-Fontes-Completas-Forge1201.zip'
    if (Test-Path -LiteralPath $sourceArchive) { Remove-Item -LiteralPath $sourceArchive -Force }
    Compress-Archive -Path (Join-Path $stage '*') -DestinationPath $sourceArchive -CompressionLevel Optimal
    Write-Host "FONTES CORRIGIDAS: $sourceArchive" -ForegroundColor Green
  } finally {
    if (Test-Path -LiteralPath $stage) { Remove-Item -LiteralPath $stage -Recurse -Force }
  }

  if (-not $NoRunTests) {
    & python (Join-Path $project 'Testar-Nucleo-Multitribo.py')
    Assert-Exit 'Regressoes Java 17 e modelos civicos'
  }

  $taskNames = if ($NoRunTests) { @('clean','build') } else { @('clean','check','build') }
  Write-Host "Gradle: $($taskNames -join ', ')"
  & .\gradlew.bat --no-daemon @taskNames
  Assert-Exit 'Gradle/ForgeGradle'

  $outputFiles = @(Get-ChildItem -LiteralPath (Join-Path $project 'build\libs') -Filter 'TribesOfMCA-Forge-1.20.1-2.0.0-rc.1.jar' -File |
    Where-Object { $_.Name -notmatch '(?:-sources|-dev|-api)\.jar$' } |
    Sort-Object LastWriteTime -Descending)
  if ($outputFiles.Count -eq 0) { throw 'Nao encontrei o JAR de gameplay em build\libs.' }
  $compiledJar = $outputFiles[0].FullName
  Add-Type -AssemblyName System.IO.Compression
  Add-Type -AssemblyName System.IO.Compression.FileSystem
  $zip = [IO.Compression.ZipFile]::OpenRead($compiledJar)
  try {
    $jarNames = @($zip.Entries | ForEach-Object { $_.FullName })
    foreach ($required in @('META-INF/mods.toml','dev/arandu/tribes/TribesOfMCA.class',
        'dev/arandu/tribes/FishOfThievesSeapostBridge.class',
        'dev/arandu/tribes/politics/SeapostRegistry.class',
        'dev/arandu/tribes/politics/CultureCatalog.class',
        'dev/arandu/tribes/politics/NativeConversationReader.class',
        'dev/arandu/tribes/politics/NativeConversationPolicy.class',
        'dev/arandu/tribes/politics/TownsteadWorkerBridge.class',
        'dev/arandu/tribes/KingdomsReadOnlyBridge.class',
        'pack.mcmeta')) {
      if ($jarNames -notcontains $required) { throw "O JAR gerado nao inclui: $required" }
    }
    if (@($jarNames | Where-Object { $_ -like 'data/tribesofmca/culture/*.json' }).Count -lt 6) {
      throw 'JAR nao contem as seis culturas esperadas.'
    }
  } finally { $zip.Dispose() }

  $finalJar = Join-Path $DestinationPath 'TribesOfMCA-2.0.0-rc.1-Forge-1.20.1.jar'
  Copy-Item -LiteralPath $compiledJar -Destination $finalJar -Force
  & python (Join-Path $project 'Verificar-JAR-Forge.py') --jar $finalJar
  Assert-Exit 'Verificacao rigorosa do JAR 2.0.0-rc.1'
  Write-Host "JAR COMPILADO: $finalJar" -ForegroundColor Green
  Get-FileHash -LiteralPath $finalJar -Algorithm SHA256 | Format-List


} finally {
  Pop-Location
}
