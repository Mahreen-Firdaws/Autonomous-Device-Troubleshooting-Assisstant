#!/usr/bin/env bash
set -u

# Works in both contexts:
# 1) Source mode in project root: compile and run
# 2) Packaged mode in dist/Troubleshooter: run bundled runtime
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR" || exit 1

if [ -x "runtime/bin/java" ] && [ -f "app/troubleshooter.jar" ]; then
  printf '[1/3] Checking required external tools...\n'
  for cmd in sbcl swipl; do
    if ! command -v "$cmd" >/dev/null 2>&1; then
      printf 'ERROR: %s not found on PATH\n' "$cmd"
      exit 1
    fi
  done

  printf '[2/3] Checking packaged runtime and app files...\n'
  if [ ! -x "runtime/bin/java" ]; then
    printf 'ERROR: Bundled Java runtime not found at runtime/bin/java\n'
    exit 1
  fi
  if [ ! -f "app/troubleshooter.jar" ]; then
    printf 'ERROR: app/troubleshooter.jar not found\n'
    exit 1
  fi

  printf '[3/3] Launching Troubleshooting Assistant...\n'
  "runtime/bin/java" -jar "app/troubleshooter.jar"
  exit 0
fi

# Step 1: Verify required commands are installed and available on PATH
printf '[1/3] Checking required commands...\n'
for cmd in javac java; do
  if ! command -v "$cmd" >/dev/null 2>&1; then
    printf 'ERROR: %s not found on PATH\n' "$cmd"
    exit 1
  fi
done

# Verify Java toolchain is 17+ (any vendor/distribution is fine)
JAVAC_VERSION="$(javac -version 2>&1 | awk '{print $2}')"
JAVA_VERSION="$(java -version 2>&1 | awk 'NR==1{print $2}' | tr -d '"')"
JAVAC_MAJOR="${JAVAC_VERSION%%.*}"
JAVA_MAJOR="${JAVA_VERSION%%.*}"

if [ -z "$JAVAC_MAJOR" ] || [ -z "$JAVA_MAJOR" ]; then
  printf 'ERROR: Could not detect Java version\n'
  exit 1
fi
if [ "$JAVAC_MAJOR" -lt 17 ]; then
  printf 'ERROR: javac %s detected. JDK 17+ is required.\n' "$JAVAC_VERSION"
  exit 1
fi
if [ "$JAVA_MAJOR" -lt 17 ]; then
  printf 'ERROR: java %s detected. Java 17+ is required.\n' "$JAVA_VERSION"
  exit 1
fi

# Create output folder for compiled .class files if needed
mkdir -p bin

# Step 2: Compile Java sources into the bin folder
printf '[2/3] Compiling Java sources...\n'
if ! javac --release 17 -d bin src/*.java; then
  printf 'ERROR: Compilation failed\n'
  exit 1
fi

# Step 3: Launch the GUI application
printf '[3/3] Launching Troubleshooting Assistant...\n'
if ! java -cp bin TroubleshooterGUI; then
  printf 'ERROR: Application exited with an error\n'
  exit 1
fi
