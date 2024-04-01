# What changes the outcome?

Run `./review.sh` from the project directory. It compiles the production classes, checks three saved examples and prints the comparisons below. For individual commands, compile once with `javac --release 17 -d OUT src/*.java`.

## Test a rule against its counterexample

```sh
java -cp OUT Lab policy
java -cp OUT Scenario compare < examples/first-loss.txt
```

The family uses C?? with a one-person household at tile 1 due at eight and a second household due at five. The outer loop varies the second household from one through three people. The next loops vary seats from one through four, closing from three through eight and help at tile 1 from zero through one. There are 144 cases. These are deliberately chosen settings, not a statistical sample of people or places.

Packing wins 24, ties 92 and loses 28 against the deadline rule. Its worst loss is three people. At zero-based case six, a single seat and closing at six make the order decisive. Serving the nearby group first uses two ticks. The far household then arrives at six, past its deadline of five. Going far first gets both home by six.

## Compare hidden maps

```sh
java -cp OUT Lab explore
```

The 64 seeds from 0 through 63 use five rows, five columns, 25 percent water, fourteen points, reliable looks, price one, closing fee one and two seats. Reverse changes the breadth-first neighbor order. It leaves the board, rules and missed attempts unchanged. Every trace diverges. The original order saves more people on 19 boards, the reverse on 14 and they tie on 31.

The next nine rows use every five-tile corridor with camp in the center and three possible symbols in each other cell. At four and five moves one of 81 boards defeats both rules. At the other tested budgets at least one rule matches full information on every board. Choosing the winner after observing the board is not an online policy.

## Investigate a disruption

```sh
java -cp OUT Lab limits < examples/isolated.txt
java -cp OUT Lab stress < examples/channel.txt
java -cp OUT Lab close 1 2 < examples/bridge.txt
```

Limits shows solo feasibility, the last solo departure (-1 means impossible), the time frontier, common pickups across maximum counts and spare ticks on one best plan. Stress shifts all crossings by zero through five ticks, tries one through twenty seats and closes each transit tile separately. Use up to four households and 25 cells. A negative change in finish time can accompany fewer rescues.

Close takes a count of completed outings and the tile to close. Both continuations use single outings ranked by earliest return. On the bridge the first traveler is safe at tick two. Closing tile two leaves that traveler safe but prevents the other return. The unchanged continuation finishes at six. No state is persisted.
