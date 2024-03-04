# Trip contract

Run `./check.sh MAP BUDGET [MISSES [LOOK,CLOSE,SEATS]]`. The script prints test status first. For just the trace, compile `javac --release 17 -d OUT src/*.java` and run `java -cp OUT Shoal MAP BUDGET [MISSES [LOOK,CLOSE,SEATS]]` with a disposable OUT directory.

Use a trusted local regular file of at most 1088 bytes. A final symbolic link is rejected. Supply 1–32 rows of equal length, each 1–32 ASCII cells. LF, CRLF and CR separate rows. One trailing line ending is optional. Use one C for camp, . for land, # for water and ? for a traveler. Tile numbers start at zero and increase across each row, then down.

BUDGET is a decimal integer from 0 through 100000. MISSES defaults to - for reliable observations. Otherwise give up to 64 distinct comma-separated attempt numbers from 1 through 2048. Attempts start at 1 at camp and include retries. Unused numbers have no effect. Use no signs, spaces or leading zeros.

Each event gives the kind, tile number, remaining points, travelers aboard and travelers safe after that event. LOOK surveys the tile, MISS records no discovery and MOVE spends one point. CLEAR means every reachable tile was surveyed. DROP unloads a full party at camp. LIMIT means a new search or retry would consume the reserve. FAULT follows two consecutive misses. The final event unloads everyone at camp. The surveyed count includes camp if observed.

See [fares](Fares.md) for prices, seat limits and examples.

The Java program exits 0 for all completed simulations, 2 for rejected input and 3 for detected output failure. Read the terminal event to distinguish outcomes.
