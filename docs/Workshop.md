# Three experiments

Run ./workshop.sh. Compare the first eleven lines with [thresholds](../examples/thresholds.txt). For individual experiments compile once with `javac --release 17 -d OUT src/*.java` in a disposable copy.

## Find the first useful extra point

Run `java -cp OUT Sweep 'C??' 1,2,1 12`. Each row starts a range with identical outcome, surveyed count, safe count and expenditure. The first pickup needs six points. The second needs eleven. Change the last component of the rules to 2. The second threshold drops to nine.

Use / between rows. The sweep permits up to 64 cells and a maximum budget from the closing fee through 200. Every budget is evaluated independently with reliable observations. Row compression makes no assumption that extra points always improve a greedy decision.

## Give the reviewer more information

Run `java -cp OUT Hindsight` to compare the fork at five budgets. The columns give moves, greedy rescues and fully informed rescues. East precedes west in the tie order. Mirroring the fork changes the short trip even though the number of reachable travelers stays the same.

## Repeat a generated island

Run `java -cp OUT Islands 7 5 25 14`. The parameters are width, height, water percentage and a signed long seed. Each axis ranges from 1 to 32. java.util.Random draws one number below 1000 per cell in row order. Values below ten times the percentage become water. Other multiples of five hold travelers. Camp overrides the center draw, using the higher index on even axes.

The workshop sends that map to Shoal with 30 points, a missed second attempt and rules 1,2,3. Compare its final balance with the number of movements, observations and misses. Try 100 percent water to isolate camp. Use [the case table](../examples/cases.tsv) to compare hand-built islands.
