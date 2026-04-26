@echo off
setlocal

REM Build a distributable package with a bundled Java runtime (no user JDK needed)
cd /d "%~dp0"

set "DIST_DIR=dist\Troubleshooter"
set "OUT_DIR=out"
set "APP_DIR=%DIST_DIR%\app"
set "RUNTIME_DIR=%DIST_DIR%\runtime"

echo [1/6] Checking required build tools...
where javac >nul 2>nul || (
  echo ERROR: javac not found on PATH
  exit /b 1
)
where jar >nul 2>nul || (
  echo ERROR: jar not found on PATH
  exit /b 1
)
where jlink >nul 2>nul || (
  echo ERROR: jlink not found on PATH
  exit /b 1
)

echo [2/6] Cleaning previous build output...
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"
if exist "dist" rmdir /s /q "dist"
mkdir "%OUT_DIR%"
mkdir "%APP_DIR%"

echo [3/6] Compiling Java sources with --release 17...
javac --release 17 -d "%OUT_DIR%" src\*.java
if errorlevel 1 (
  echo ERROR: Compilation failed
  exit /b 1
)

echo [4/6] Creating application JAR...
jar --create --file "%APP_DIR%\troubleshooter.jar" --main-class TroubleshooterGUI -C "%OUT_DIR%" .
if errorlevel 1 (
  echo ERROR: JAR packaging failed
  exit /b 1
)
copy /Y "%APP_DIR%\troubleshooter.jar" "%DIST_DIR%\troubleshooter.jar" >nul
if errorlevel 1 (
  echo ERROR: Shortcut JAR copy failed
  exit /b 1
)

echo [5/6] Building minimal runtime with jlink...
jlink --add-modules java.base,java.desktop --strip-debug --no-header-files --no-man-pages --compress=2 --output "%RUNTIME_DIR%"
if errorlevel 1 (
  echo ERROR: Runtime creation failed
  exit /b 1
)

echo [6/6] Copying scripts, assets, and launchers...
xcopy /E /I /Y scripts "%DIST_DIR%\scripts" >nul
xcopy /E /I /Y assets "%DIST_DIR%\assets" >nul
xcopy /E /I /Y scripts "%APP_DIR%\scripts" >nul
xcopy /E /I /Y assets "%APP_DIR%\assets" >nul
copy /Y run.bat "%DIST_DIR%\run.bat" >nul
copy /Y run.sh "%DIST_DIR%\run.sh" >nul

echo.
echo Release package created at: %DIST_DIR%
echo End users can run: dist\Troubleshooter\run.bat

endlocal
