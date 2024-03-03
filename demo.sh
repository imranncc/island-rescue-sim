#!/bin/sh
set -eu
cd "$(dirname "$0")"
./check.sh examples/spit.txt 4 3,4
