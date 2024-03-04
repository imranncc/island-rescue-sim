# What the checks cover

Run ./check.sh with assertions enabled by the script. A failing check stops the demo.

OracleTest enumerates 256 arrangements of land around a central camp. Every open tile outside camp holds a traveler. A bit mask spreads across rows and columns independently of the route code. Budgets 0 through 16 exercise individual moves and terminal classifications. At 80 moves even eight trips of eight steps plus the return fit. Compare the final count with reachable land minus camp.

This checks 4608 trips. It cannot prove optimal ordering, larger board behavior or outage handling. ReplayTest separately compares every line for three trips. OutagesTest checks recovery on retry. InputTest checks process status and diagnostic output for six rejected inputs. Try changing the reserve comparison from inclusive to strict in a disposable copy. ChoiceTest should reject the exact return boundary.
