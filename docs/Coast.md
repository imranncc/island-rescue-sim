# Read a known coast

This experiment starts with a complete fictional map and passenger roster. The exploration puzzle starts with only camp. Their scores answer different questions.

```sh
javac --release 17 -d OUT src/*.java
java -cp OUT Scenario compare < examples/dilemma.txt
java -cp OUT Scenario plan < examples/channel.txt
java -cp OUT Scenario normalize < examples/channel.txt
```

Use ASCII rows, one space between fields, LF or CRLF, 4096 bytes maximum. The first row is `COAST1 GRID SEATS CLOSING`. Separate grid rows with /. Use one C, ? for each household, # for water, . or 1 for normal walking and 2 through 9 for slower land. The bounds are 32 per axis and 64 cells total. Seats range from 1 to 20. Closing and due times are whole ticks from 0 through 100000. Tile numbers start at zero in row order.

- `party TILE PEOPLE HELP DUE` lists one group per question mark. Supply 1–20 people and 0–100 ticks of help. At most six groups. IDs start at zero in file order. A group can exceed the available seats and stay behind.
- `gate TILE PERIOD START LENGTH` optionally restricts entry to land outside camp. Use one gate per tile, period 1–60, start from zero through period minus one, and length from one through the period. Starting at START, the next LENGTH arrival ticks including START are open in each cycle. Waiting at the previous tile is allowed.

Trips begin at camp. Entry costs the destination price. Passing through a marked tile is free of assistance obligations until the party is selected. Each outing returns to camp by the earliest deadline aboard and by closing. A passenger counts only on return. There is no extra charge for unloading. All clock values are puzzle ticks.

Inspect [expected scores](../examples/dilemma-expected.txt) and [the channel return](../examples/channel-expected.txt). An invalid input exits 2 without a partial table. Exit 3 means output failed.
