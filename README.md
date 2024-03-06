# island-rescue-sim

A traveler is one step away. Can you afford to look, walk back and close the trip? This offline Java puzzle reveals an island one tile at a time. Every move, failed observation and return appears in the trace.

## Start with a decision

Use a JDK 17 or 21, a POSIX shell and a filesystem with symbolic links. Run these commands from this folder. Each builds in a temporary directory. The first runs the tests and prints one trip. The second runs three experiments.

```sh
./check.sh examples/spit.txt 11 - 1,2,1
./workshop.sh
```

The [spit](examples/spit.txt) reads `C??#?`. Two travelers can reach camp. Water separates the third. A look costs one point and closing costs two. With one seat the explorer must walk home twice. Try the same command with a budget of 10 or two seats.

| Budget | Seats | Missed attempts | Safe | Outcome |
| ---: | ---: | --- | ---: | --- |
| 9 | 2 | none | 2 | CLEAR |
| 10 | 1 | none | 1 | LIMIT |
| 11 | 1 | none | 2 | CLEAR |
| 12 | 1 | 3,4 | 1 | FAULT |

Only a full party or a final return unloads at camp. CLEAR covers reachable tiles. Try `./demo.sh` for a [failed pickup](examples/interrupted.txt) with free observations and ample seats.

## What the explorer misses

On [the fork](examples/fork.txt), the explorer goes east first. With two moves it gets home empty. A search that knows where everyone is can walk west and save one. [Compare the results](examples/thresholds.txt) and [try other boards](docs/Workshop.md).

## Read the code

[Board](src/Board.java) owns immutable terrain. [Survey](src/Survey.java) reveals neighboring land. [Routes](src/Routes.java) finds shortest known paths. [Choice](src/Choice.java) checks the return reserve. [Mission](src/Mission.java) changes the party and budget. [Ledger](src/Ledger.java) checks event accounting separately. [Trace](src/Trace.java) compares saved lines with a fresh run.

Run `./check.sh` for the suite. See the [trip contract](docs/Format.md), [search decisions](docs/Design.md), [budget rules](docs/Fares.md), [invariants](docs/Invariants.md), [test guide](docs/Checks.md) and [runbook](runbooks/Replay.md).

This is a fictional grid puzzle. Terrain is static, every step costs one, and the explorer has no knowledge of travelers beyond observed tiles. No network, external service or equipment is required.

[Browse the decisions, test cases and verification records](docs/Review.md)
