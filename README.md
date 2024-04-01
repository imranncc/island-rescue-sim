# island-rescue-sim

A family is waiting just outside camp. Another lives farther along the same shore and has an earlier deadline. With one seat, going to the nearest family first leaves someone behind.

An offline Java simulation of civilian rescues on fictional islands. Explore a hidden island on a limited budget or compare household schedules on a known coast.

## Run the experiments

The checks passed on JDK 21 targeting Java 17. A native JDK 17 run is still unverified. Use a POSIX shell with `diff` and temporary storage. The tests use symbolic links. No network, service credentials or external libraries are needed.

```sh
./review.sh
./check.sh
```

The review checks a saved trip, a policy table and a timed return before printing the experiments. The test command builds in a fresh directory and runs the regression suite. Both scripts clean up temporary files.

## Try one decision

```sh
javac --release 17 -d OUT src/*.java
java -cp OUT Scenario compare < examples/first-loss.txt
```

On this [three-tile coast](examples/first-loss.txt), the nearest trip takes two ticks. The farther trip takes four and must finish by tick five. The deadline rule gets both households home by tick six. The packing rule starts nearby and gets one home. Change the seat count from one to two in a copy of the example. The packing rule can then bring both households home in four ticks.

| Experiment | Question | Starting point |
| --- | --- | --- |
| Discovery | Can one more look leave enough for the walk home? | [Classic workshop](docs/Workshop.md) |
| Recovery | What happens when a paid attempt fails twice? | [Fares](docs/Fares.md) and [receipts](docs/Receipts.md) |
| Timed travel | Is walking around a closed crossing faster? | [Known coast](docs/Coast.md) |
| Scheduling | Which households can share a return? | [Decisions](docs/Scheduling.md) |
| Comparison | How often does packing help or hurt? | [Reproducible results](docs/Experiments.md) |

## How it works

The explorer learns neighbors through Survey. Choice reserves a known return before Mission spends points. Ledger audits the saved events and Trace tests exact replay. See the [trip format](docs/Format.md), [search design](docs/Design.md) and [accounting rules](docs/Invariants.md).

On a known coast, Tides finds the earliest arrivals, Relief checks household outings and Planner compares schedules. Study measures differences. Recovery preserves completed returns when the shore changes. Neither model receives live data. Grid cells and ticks have no physical calibration.

The greedy explorer can miss a rescue. The bounded exact comparison assumes a complete roster, safe waiting and at most six households. The two models use different budgets and information. Their results are not interchangeable.

See the [test guide](docs/Checks.md), [comparison runbook](runbooks/Compare.md) and [trip troubleshooting](runbooks/Replay.md).

[Browse the decisions, test cases and verification records](docs/Review.md)
