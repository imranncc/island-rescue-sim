#!/bin/sh
set -eu
cd "$(dirname "$0")"
out=$(mktemp -d "${TMPDIR:-/tmp}/shoal.XXXXXXXX")
trap 'rm -rf "$out"' EXIT
javac --release 17 -d "$out" src/*.java tests/*.java
for file in tests/*Test.java; do
    name=$(basename "$file" .java)
    java -ea -cp "$out" "$name"
    echo "passed $name"
done
if [ "$#" -gt 0 ]; then java -cp "$out" Shoal "$@"; fi
