#!/usr/bin/env zsh
set -euo pipefail

OUT_DIR=out
mkdir -p "$OUT_DIR"

echo "Compiling Java sources..."
javac -d "$OUT_DIR" $(find src -name "*.java")

echo "Running App:"
java -cp "$OUT_DIR" com.example.App

echo "Running tests:"
java -cp "$OUT_DIR" com.example.AppTest

echo "Done."
