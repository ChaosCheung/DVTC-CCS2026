#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
BUILD="$ROOT/build/classes"
rm -rf "$BUILD"
mkdir -p "$BUILD"
find "$ROOT/src/main/java" -name '*.java' > "$ROOT/build/sources.list"
javac -encoding UTF-8 -d "$BUILD" @"$ROOT/build/sources.list"
java -cp "$BUILD" dvtc.Main "${1:-128}" "${2:-64}" "${3:-14}" "${4:-1000}"
