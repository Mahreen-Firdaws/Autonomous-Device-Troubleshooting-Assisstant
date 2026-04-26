# Autonomous Device Troubleshooting Assistant

This desktop application helps diagnose common router, printer, and laptop problems.
Choose a device and an error in the GUI, then the app shows:

- Java handles the app flow and orchestration
- Lisp provides troubleshooting steps
- Prolog provides a likely root cause

## Release Status

Release packaging is available through the included scripts.

Build output is created under `dist/Troubleshooter`.
You can run this folder directly or archive it as a ZIP for distribution.

Platform note:

- Build and run scripts are provided for both Windows and macOS/Linux.
- If you receive platform-specific runtime issues, build the release package on the target OS.

## Package Naming Convention

Use a consistent ZIP filename so users can quickly identify platform and version.

Recommended format:

`troubleshooter-<platform>-v<version>.zip`

Examples:

- `troubleshooter-windows-v1.0.0.zip`

Current repository package target:

- `troubleshooter-windows-v<version>.zip`

## Project Structure

```text
src/              Java source files
scripts/          Lisp and Prolog logic
assets/           GUI assets (icon, etc.)
bin/              Compiled .class output (created at build time)
run.bat           Windows build + run helper
run.sh            macOS/Linux build + run helper
build-release.bat Windows release packager (bundles runtime)
build-release.sh  macOS/Linux release packager (bundles runtime)
README.md         Project documentation
```

## Quick Start (Choose One Path)

Use the same launcher names in both source and packaged folders: run.bat on Windows, run.sh on macOS/Linux.

### Path A: End Users (recommended)

Use `dist/Troubleshooter` (or a ZIP made from it).

- Windows: run `dist/Troubleshooter/run.bat`
- macOS/Linux: run `dist/Troubleshooter/run.sh`

You can also run `dist/Troubleshooter/app/troubleshooter.lnk` directly, it's a shorcut to the main path.
The release build copies `scripts/` and `assets/` into both `dist/Troubleshooter` and `dist/Troubleshooter/app` so relative paths resolve in either launch mode.

### Path B: Developers (run from source)

From the project root, run one command. The script compiles and launches the app automatically.
Source mode requires Java tools to compile and run. The app logic also requires SBCL and SWI-Prolog at runtime.

- Windows:

```powershell
.\run.bat
```

- macOS/Linux:

```bash
chmod +x run.sh
./run.sh
```

## Dependencies

### End-user dependencies (recommended)

End users only need:

- [SBCL (Common Lisp)](https://www.sbcl.org/platform-table.html)
- [SWI-Prolog](https://www.swi-prolog.org/Download.html)

Commands required on PATH for end users:

- sbcl
- swipl

Quick end-user setup:

1. Open `dist/Troubleshooter` directly, or extract a packaged ZIP
2. Install SBCL and SWI-Prolog if needed
3. Run `run.bat` on Windows or `run.sh` on macOS/Linux

For macOS/Unix-based distro users, use `run.sh` from the packaged folder or compile from source.

### Developer dependencies (build from source or create releases)

Developers need:

- [Java JDK 17 or newer (Eclipse Temurin)](https://adoptium.net/temurin/releases/?version=17)
- [SBCL (Common Lisp)](https://www.sbcl.org/platform-table.html)
- [SWI-Prolog](https://www.swi-prolog.org/Download.html)

Commands required on PATH for developers:

- java
- javac
- jar
- jlink

Developer mode works with any JDK 17+ distribution. The scripts compile with --release 17, so you do not need a specific vendor.

### Windows

Install with winget:

```powershell
winget install EclipseAdoptium.Temurin.17.JDK
winget install SteelBankCommonLisp.SBCL
winget install SWIProlog.SWIProlog
```

Alternative package manager (Chocolatey):

```powershell
choco install temurin17 sbcl swi-prolog
```

### macOS

Install with Homebrew:

```bash
brew install openjdk@17 sbcl swi-prolog
```

### Linux (Debian/Ubuntu)

```bash
sudo apt update
sudo apt install -y openjdk-17-jdk sbcl swi-prolog
```

### Verify End-user Dependencies

Run:

```powershell
sbcl --version
swipl --version
```

### Verify Developer Dependencies

Run:

```powershell
java -version
javac -version
jar --help
jlink --version
sbcl --version
swipl --version
```

If any command is not found, restart your terminal and ensure that tool is on PATH.

## Create a No-JDK Release (Developer Task)

This creates a distributable package from source. End users do not need Java installed.

- Windows:

```powershell
.\build-release.bat
```

- macOS/Linux:

```bash
chmod +x build-release.sh
./build-release.sh
```

The output is created in:

- dist/Troubleshooter

Distribution note:

- Zip the `dist/Troubleshooter` folder and share that package with end users.

Package contents:

- troubleshooter.jar (shortcut JAR)
- app/troubleshooter.jar
- app/scripts/
- app/assets/
- runtime/ (bundled Java runtime from jlink)
- scripts/
- assets/
- run.bat
- run.sh

End users run:

- Windows: dist/Troubleshooter/run.bat
- macOS/Linux: dist/Troubleshooter/run.sh

Optional launch modes:

- Shortcut JAR: dist/Troubleshooter/troubleshooter.jar
- Direct JAR: dist/Troubleshooter/app/troubleshooter.jar

Maintainer note: `build-release.bat` and `build-release.sh` create `app/troubleshooter.jar` and copy it to `dist/Troubleshooter/troubleshooter.jar`.
This keeps the shortcut JAR user-agnostic and avoids machine-specific path issues.


## Manual Build and Run

Use this only if you want to run the commands yourself instead of using run.bat or run.sh.

Compile:

```powershell
javac --release 17 -d bin src/*.java
```

Run:

```powershell
java -cp bin TroubleshooterGUI
```

## Core Files

- src/TroubleshooterGUI.java: main GUI entry point
- src/Backend.java: invokes Lisp and Prolog scripts
- src/Device.java, src/Router.java, src/Printer.java, src/Laptop.java, src/Component.java, src/State.java: device model and state handling
- scripts/run.lisp: generates troubleshooting steps
- scripts/fault.pl: infers likely root cause

## Troubleshooting

### Command not found or is not recognized

Install the missing dependency and ensure it is available on PATH.

### GUI opens but no diagnosis appears

Use the packaged launchers (`run.bat` or `run.sh`) from `dist/Troubleshooter`, or run either packaged JAR:

- `dist/Troubleshooter/troubleshooter.jar` (shortcut)
- `dist/Troubleshooter/app/troubleshooter.jar` (direct app JAR)

Current release builds include `scripts/` and `assets/` in both `dist/Troubleshooter` and `dist/Troubleshooter/app`.

### Java compile errors

Use JDK 17+ and re-run compilation.

## Example Usage

1. Select Router
2. Select no_internet
3. Click Diagnose
4. Review troubleshooting steps and root cause

## License

MIT License. See `LICENSE`.