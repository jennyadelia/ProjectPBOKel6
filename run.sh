#!/bin/sh
cd "$(dirname "$0")"
ls lib/*.jar >/dev/null 2>&1 || { echo "[ERROR] Taruh MySQL Connector/J (.jar) di folder lib/"; exit 1; }
mkdir -p build/classes
javac -encoding UTF-8 -cp "lib/*" -d build/classes $(find src -name "*.java") || exit 1
java -cp "build/classes:lib/*" view.MainView
