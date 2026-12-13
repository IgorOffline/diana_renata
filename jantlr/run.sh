#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

JDK="../jdk/jdk-25.0.5.1+2"
ANTLR="lib/antlr-4.13.2-complete.jar"
GEN="build/gen"
CLASSES="build/classes"

rm -rf build
mkdir -p "$GEN" "$CLASSES"

"$JDK/bin/java" -jar "$ANTLR" -visitor -no-listener -Xexact-output-dir -o "$GEN" g4/DianaRenata.g4

"$JDK/bin/javac" -cp "$ANTLR" -d "$CLASSES" "$GEN"/*.java src/*.java

"$JDK/bin/java" -cp "$ANTLR:$CLASSES" Main "${1:-input.txt}"
