#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"

export JAVA_HOME="$(cd ../jdk/jdk-25.0.5.1+2 && pwd)"
SCALA="$(echo lib/scala3-*/)"
CLASSES="build/classes"

if [[ ! -x "$SCALA/bin/scalac" ]]; then
  echo "Scala 3 distribution not found under lib/ (expected lib/scala3-<version>/bin/scalac)" >&2
  exit 1
fi

rm -rf build
mkdir -p "$CLASSES"

"$SCALA/bin/scalac" -d "$CLASSES" src/*.scala

"$JAVA_HOME/bin/java" -cp "$SCALA/lib/*:$CLASSES" Main "${1:-../antlr_output}"
