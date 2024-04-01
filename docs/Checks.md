# What the checks cover

Run ./check.sh with assertions enabled by the script. A failing check stops the demo.

OracleTest enumerates 256 arrangements of land around a central camp. Every open tile outside camp holds a traveler. A bit mask spreads across rows and columns independently of the route code. Budgets 0 through 16 exercise individual moves and terminal classifications. At 80 moves even eight trips of eight steps plus the return fit. Compare the final count with reachable land minus camp.

This checks 4608 trips. It cannot prove optimal ordering, larger board behavior or outage handling. ReplayTest separately compares every line for three trips. OutagesTest checks recovery on retry. InputTest checks process status and diagnostic output for six rejected inputs. Try changing the reserve comparison from inclusive to strict in a disposable copy. ChoiceTest should reject the exact return boundary.

## Beyond the small-board oracle

- FaultGridTest checks 64 six-attempt patterns across 41 budgets, two observation prices and three capacities. Ledger validates each of the 15744 trips.
- IslandsTest varies water on 32 seeds. SymmetryTest rotates 20 rectangular boards four times. Only the fourth rotation must reproduce the entire trace.
- EnduranceTest fills the largest board, misses every first observation and counts drops, movement and remaining points. BoundariesTest checks thin boards and the last accepted fault index.
- CasebookTest reads eight rows. SweepTest pins threshold changes. HindsightTest checks 729 line-board comparisons and a fork where greed loses.
- LedgerTest introduces false credit, jumps and malformed endings. TraceTest changes every line separately and rejects truncation, appended data and the wrong fault list. WorkshopTest checks the two tables and a generated trip.

For the known-coast study see [scheduling](Scheduling.md) and [experiments](Experiments.md). The large board uses aggregate checks. Recomputing reachability after every event on that board would add work without an independent large-board oracle. No timing guarantee is assumed.
