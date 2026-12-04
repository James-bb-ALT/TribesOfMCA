$ErrorActionPreference = 'Stop'
Set-StrictMode -Version Latest
Push-Location $PSScriptRoot
try {
  if (-not (Get-Command javac -ErrorAction SilentlyContinue)) { throw 'JDK nao encontrado (JDK 17+ requerido).' }
  $src = Get-ChildItem '.\src\main\java\dev\arandu\tribes\politics' -Filter '*.java' -File | ForEach-Object FullName
  $tests = Get-ChildItem '.\src\test\java\dev\arandu\tribes\politics' -Filter '*.java' -File | ForEach-Object FullName
  $destination = Join-Path ([IO.Path]::GetTempPath()) ('tribes-core-' + [guid]::NewGuid().ToString('N'))
  New-Item -ItemType Directory -Path $destination | Out-Null
  try {
    & javac --release 17 -encoding UTF-8 -d $destination @src @tests
    if ($LASTEXITCODE -ne 0) { throw 'Compilacao Java do nucleo falhou.' }
    foreach ($suite in ($tests | ForEach-Object { [IO.Path]::GetFileNameWithoutExtension($_) } | Sort-Object)) {
      & java -ea -cp $destination ("dev.arandu.tribes.politics." + $suite)
      if ($LASTEXITCODE -ne 0) { throw "Suite falhou: $suite" }
    }
  } finally {
    Remove-Item $destination -Recurse -Force -ErrorAction SilentlyContinue
  }
} finally { Pop-Location }
