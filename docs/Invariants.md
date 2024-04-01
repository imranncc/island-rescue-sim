# Accounting for a trip

Let B be the starting budget, M the number of moves and A the count of LOOK and MISS together. Before termination the remaining balance equals B − M − A × look. Subtract the closing fee exactly once at termination. DROP costs zero.

| Event | Must already hold | What changes |
| --- | --- | --- |
| MOVE | Adjacent known land | Spend one and change tile |
| LOOK | Unseen tile and spare seat | Pay, reveal neighbors, collect at most once |
| MISS | Same reserve as LOOK | Pay without revealing land |
| DROP | Full party at camp | Transfer everyone aboard to safe |
| CLEAR, LIMIT, FAULT | Back at camp | Pay closing fee and unload |

After each nonterminal event the remaining balance covers a known walk home and closing. The outward path and the destination's return distance are reserved before departure. Any suffix of that path followed by the reserved return remains feasible. A successful observation can only add routes. A failed retry cannot remove the old route.

The sum of safe and aboard equals the number of observed traveler tiles. A return never clears observations. Each successful look consumes one new tile. Every failed look leads to a single retry or a return. At most twice the number of tiles can be attempted.

## Decision 4 · Keep the closing fee separate

Taking the fee at departure would simplify the planner but hide the actual balance from the trace. Keep it visible and check it before each trip and retry. FareTest distinguishes an affordable first look from an unaffordable retry. Revisit for multiple fees or changing terrain.

## Decision 5 · Check both accounting and exact policy

Ledger recomputes balances and reachable paths without Choice or Routes. It shares Board and rejects a cutoff that still funds another visit at camp. It cannot prove that the earlier path followed the tie rule. Trace compares the exact replay, including the fault schedule, but shares the implementation. The bit-mask oracle and hand-written cases cover failures common to both. Revisit if independent producers need a versioned interchange format.

## Decision 6 · Bound the informed comparison

Hindsight explores tile and pickup-mask pairs. Arriving earlier at the same pair dominates arriving later because looks are free and seats unlimited in this comparison. Score only at camp. Up to V × 2^V pairs are possible. Restrict the experiment to twelve tiles and twenty-four moves. This is an upper bound for the classic puzzle. It does not optimize paid searches.
