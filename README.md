# island-rescue-sim

This offline Java simulation follows a civilian rescue on a fictional island. Can you afford one more step? Explore an island with a limited movement budget. Bring stranded travelers back to camp. Compare two runs on the same shoreline and see exactly where the search turns back.

## Try it

Use JDK 21 and a POSIX shell on a filesystem with symbolic links. No downloads, accounts or network access are needed. Run from this directory.

```sh
./check.sh examples/spit.txt 4
./check.sh examples/spit.txt 3
./demo.sh
```

Each command builds in a temporary directory, runs the checks and prints a trip. Run `./check.sh` alone for tests. The [spit](examples/spit.txt) is a single row, `C??#?`. Camp is tile 0. Two travelers can walk back. Water cuts off the third.

| Moves | Missed observations | Last event | Safe | Moves left | Trace |
| --- | --- | --- | --- | --- | --- |
| 4 | none | CLEAR | 2 | 0 | [Full](examples/returns.txt) |
| 3 | none | LIMIT | 1 | 1 | [Short](examples/short.txt) |
| 4 | 3 and 4 | FAULT | 1 | 0 | [Interrupted](examples/interrupted.txt) |

At tile 1 with two moves left, reaching tile 2 costs one and returning costs two. The shorter trip turns back with a move unused. In the interrupted trip the explorer reaches tile 2 but learns nothing there.

## Inside a trip

[Board](src/Board.java) owns terrain. [Survey](src/Survey.java) reveals nearby paths. [Routes](src/Routes.java) measures distance over known land. [Choice](src/Choice.java) checks the return cost before [Mission](src/Mission.java) spends a move. [Shoal](src/Shoal.java) renders the event log.

Try [the cove](examples/cove.txt) with eight moves for a detour or [the lagoon](examples/lagoon.txt) with forty for a loop. See the [format](docs/Format.md), [design](docs/Design.md), [test guide](docs/Checks.md) and [troubleshooting guide](runbooks/Replay.md).

This fictional puzzle uses static terrain, free observations and unlimited carrying capacity. CLEAR covers reachable ground only. Greedy exploration can miss a better rescue order. There is no live navigation or external control interface.

[Browse the decisions, test cases and verification records](docs/Review.md)
