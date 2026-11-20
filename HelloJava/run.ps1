$ErrorActionPreference = "Stop"
$jdk = Get-ChildItem -LiteralPath "D:\Apps\Java" -Directory | Where-Object { Test-Path (Join-Path $_.FullName "bin\javac.exe") } | Select-Object -First 1
if (-not $jdk) { throw "JDK not found in D:\Apps\Java" }
New-Item -ItemType Directory -Path "$PSScriptRoot\out" -Force | Out-Null
& "$($jdk.FullName)\bin\javac.exe" -encoding UTF-8 -d "$PSScriptRoot\out" "$PSScriptRoot\HelloJava.java"
if ($LASTEXITCODE -ne 0) { throw "Compilation failed" }
& "$($jdk.FullName)\bin\java.exe" -cp "$PSScriptRoot\out" HelloJava
if ($LASTEXITCODE -ne 0) { throw "Execution failed" }
