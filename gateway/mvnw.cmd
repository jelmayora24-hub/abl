@ECHO OFF
setlocal
set "MAVEN_BASEDIR=%~dp0"
if "%MAVEN_BASEDIR:~-1%"=="\" set "MAVEN_BASEDIR=%MAVEN_BASEDIR:~0,-1%"

set "MVN_CMD=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.16\0daed3be3ebd1c706f0e69e8b07c6b73f5cc4ea3dfce72a8d0ec2e849ca2ddb0\bin\mvn.cmd"
if exist "%MVN_CMD%" goto runMvn

set "MVN_CMD=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.10.0\2aaba761688b1a6ea5a46e7e5f4d5406ed7a75ee8da95e5e3079863a23461c9b\bin\mvn.cmd"
if exist "%MVN_CMD%" goto runMvn

set "MVN_CMD=mvn"

:runMvn
for /f "tokens=5" %%a in ('netstat -aon ^| findstr ":9001 " ^| findstr "LISTENING"') do taskkill /F /PID %%a >nul 2>&1
call "%MVN_CMD%" %*
exit /b %ERRORLEVEL%
