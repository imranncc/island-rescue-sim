#!/bin/sh
set -eu
cd "$(dirname "$0")"
out=$(mktemp -d "${TMPDIR:-/tmp}/shoal-review.XXXXXXXX")
trap 'rm -rf "$out"' EXIT
javac --release 17 -d "$out" src/*.java
java -cp "$out" TripFile capture 'SHOAL1 C? 11 2 2,3,1' > "$out/receipt"
diff -u examples/receipt.txt "$out/receipt"
java -cp "$out" TripFile exact < "$out/receipt"
java -cp "$out" Scenario compare < examples/dilemma.txt > "$out/compare"
diff -u examples/dilemma-expected.txt "$out/compare"
cat "$out/compare"
java -cp "$out" Scenario plan < examples/channel.txt > "$out/plan"
diff -u examples/channel-expected.txt "$out/plan"
cat "$out/plan"
java -cp "$out" Lab policy
java -cp "$out" Lab explore
java -cp "$out" Lab limits < examples/isolated.txt
java -cp "$out" Lab stress < examples/channel.txt
java -cp "$out" Lab close 1 2 < examples/bridge.txt
