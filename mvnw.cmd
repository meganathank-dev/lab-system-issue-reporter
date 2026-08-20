@echo off
setlocal
set "MAVEN_VERSION=3.9.11"
set "MAVEN_DIR=%~dp0.mvn\apache-maven-%MAVEN_VERSION%"
set "MAVEN_ZIP=%~dp0.mvn\apache-maven-%MAVEN_VERSION%-bin.zip"
if not exist "%MAVEN_DIR%\bin\mvn.cmd" (
  echo Maven is being downloaded into this project on first use...
  if not exist "%~dp0.mvn" mkdir "%~dp0.mvn"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest 'https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip' -OutFile '%MAVEN_ZIP%'; Expand-Archive -Path '%MAVEN_ZIP%' -DestinationPath '%~dp0.mvn' -Force"
  if errorlevel 1 exit /b 1
  del "%MAVEN_ZIP%" >nul 2>&1
)
call "%MAVEN_DIR%\bin\mvn.cmd" %*
endlocal
