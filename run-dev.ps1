$ErrorActionPreference = 'Stop'

$jdkHome = 'C:\Users\gelle\.jdk\jdk-21.0.8'
$env:JAVA_HOME = $jdkHome
$env:Path = "$jdkHome\bin;" + $env:Path

Write-Host "Using JAVA_HOME=$env:JAVA_HOME"
& .\mvnw.cmd -v
& .\mvnw.cmd --% spring-boot:run -Dmaven.test.skip=true
