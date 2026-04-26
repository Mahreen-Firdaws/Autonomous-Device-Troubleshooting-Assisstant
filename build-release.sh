#!/usr/bin/env bash
set -u

# Build a distributable package with a bundled Java runtime (no user JDK needed)
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR" || exit 1

DIST_DIR="dist/Troubleshooter"
OUT_DIR="out"
APP_DIR="$DIST_DIR/app"
RUNTIME_DIR="$DIST_DIR/runtime"

printf '[1/6] Checking required build tools...\n'
for cmd in javac jar jlink; do
  if ! command -v "$cmd" >/dev/null 2>&1; then
    printf 'ERROR: %s not found on PATH\n' "$cmd"
    exit 1
  fi
done

printf '[2/6] Cleaning previous build output...\n'
rm -rf "$OUT_DIR" dist
mkdir -p "$OUT_DIR" "$APP_DIR"

printf '[3/6] Compiling Java sources with --release 17...\n'
if ! javac --release 17 -d "$OUT_DIR" src/*.java; then
  printf 'ERROR: Compilation failed\n'
  exit 1
fi

printf '[4/6] Creating application JAR...\n'
if ! jar --create --file "$APP_DIR/troubleshooter.jar" --main-class TroubleshooterGUI -C "$OUT_DIR" .; then
  printf 'ERROR: JAR packaging failed\n'
  exit 1
fi
if ! cp "$APP_DIR/troubleshooter.jar" "$DIST_DIR/troubleshooter.jar"; then
  printf 'ERROR: Shortcut JAR copy failed\n'
  exit 1
fi

printf '[5/6] Building minimal runtime with jlink...\n'
if ! jlink --add-modules java.base,java.desktop --strip-debug --no-header-files --no-man-pages --compress=2 --output "$RUNTIME_DIR"; then
  printf 'ERROR: Runtime creation failed\n'
  exit 1
fi

printf '[6/6] Copying scripts, assets, and launchers...\n'
cp -R scripts "$DIST_DIR/"
cp -R assets "$DIST_DIR/"
cp -R scripts "$APP_DIR/"
cp -R assets "$APP_DIR/"
cp run.bat "$DIST_DIR/run.bat"
cp run.sh "$DIST_DIR/run.sh"
chmod +x "$DIST_DIR/run.sh"

printf '\nRelease package created at: %s\n' "$DIST_DIR"
printf 'End users can run: dist/Troubleshooter/run.sh\n'
