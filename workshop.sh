#!/bin/sh
set -eu
cd "$(dirname "$0")"
out=$(mktemp -d "${TMPDIR:-/tmp}/shoal-lab.XXXXXXXX")
trap 'rm -rf "$out"' EXIT
javac --release 17 -d "$out" src/*.java
java -cp "$out" Sweep 'C??' 1,2,1 12
echo "moves greedy informed"
java -cp "$out" Hindsight
java -cp "$out" Islands 7 5 25 14 > "$out/island.txt"
cat "$out/island.txt"
java -cp "$out" Shoal "$out/island.txt" 30 2 1,2,3
