@echo off
setlocal

REM Keep the window open on errors so users can read the message when double-clicking the launcher.
set "PAUSE_ON_ERROR=1"

goto START

:FAIL
echo.
echo Press any key to close this window.
if defined PAUSE_ON_ERROR pause >nul
exit /b 1

:START

REM Works in both contexts:
REM 1) Source mode in project root: compile and run
REM 2) Packaged mode in dist/Troubleshooter: run bundled runtime
cd /d "%~dp0"

if exist "runtime\bin\java.exe" if exist "app\troubleshooter.jar" goto PACKAGED_MODE

REM ---------- Source mode ----------

REM Step 1: Verify required commands are installed and available on PATH
echo [1/3] Checking required commands...
where javac >nul 2>nul || (
  echo ERROR: javac not found on PATH
  goto FAIL
)
where java >nul 2>nul || (
  echo ERROR: java not found on PATH
  goto FAIL
)

REM Verify Java toolchain is 17+ (any vendor/distribution is fine)
for /f "tokens=2 delims= " %%v in ('javac -version 2^>^&1') do set "JAVAC_VERSION=%%v"
for /f "tokens=2 delims= " %%v in ('java -version 2^>^&1') do set "JAVA_VERSION=%%v"
for /f "tokens=1 delims=." %%m in ("%JAVAC_VERSION%") do set "JAVAC_MAJOR=%%m"
for /f "tokens=1 delims=." %%m in ("%JAVA_VERSION%") do set "JAVA_MAJOR=%%m"

if not defined JAVAC_MAJOR (
  echo ERROR: Could not detect javac version
  goto FAIL
)
if not defined JAVA_MAJOR (
  echo ERROR: Could not detect java version
  goto FAIL
)
if %JAVAC_MAJOR% LSS 17 (
  echo ERROR: javac %JAVAC_VERSION% detected. JDK 17+ is required.
  goto FAIL
)
if %JAVA_MAJOR% LSS 17 (
  echo ERROR: java %JAVA_VERSION% detected. Java 17+ is required.
  goto FAIL
)

REM Create output folder for compiled .class files if needed
if not exist "bin" mkdir "bin"

REM Step 2: Compile Java sources into the bin folder
echo [2/3] Compiling Java sources...
javac --release 17 -d bin src\*.java
if errorlevel 1 (
  echo ERROR: Compilation failed
  goto FAIL
)

REM Step 3: Launch the GUI application
echo [3/3] Launching Troubleshooting Assistant...
java -cp bin TroubleshooterGUI
if errorlevel 1 (
  echo ERROR: Application exited with an error
  goto FAIL
)

goto END

:PACKAGED_MODE
echo [1/3] Checking required external tools...
where sbcl >nul 2>nul || (
  echo ERROR: sbcl not found on PATH
  goto FAIL
)
where swipl >nul 2>nul || (
  echo ERROR: swipl not found on PATH
  goto FAIL
)

echo [2/3] Checking packaged runtime and app files...
if not exist "runtime\bin\java.exe" (
  echo ERROR: Bundled Java runtime not found at runtime\bin\java.exe
  goto FAIL
)
if not exist "app\troubleshooter.jar" (
  echo ERROR: app\troubleshooter.jar not found
  goto FAIL
)

echo [3/3] Launching Troubleshooting Assistant...
"runtime\bin\java.exe" -jar "app\troubleshooter.jar"

:END

REM End local environment scope started by setlocal
endlocal
