# Decisions and regression checks

Each row connects a design choice to a concrete test and its observed result. The evidence describes the fixture at the point the behavior was introduced. The verification record gives the local result and the size of the suite at that point.

Run `./check.sh` from the project root to exercise the current suite. Each named test program runs with Java assertions enabled. The numbered methods run from their program’s main method.

## Exploration and return

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 001 | [Validate island rows and keep neighbors inside the grid](decisions/001.md) | [Evidence](evidence/001.txt) | [Verification](verification/001.txt) |
| 002 | [Reveal nearby land and collect each traveler once](decisions/002.md) | [Evidence](evidence/002.txt) | [Verification](verification/002.txt) |
| 003 | [Find shortest walks through known land](decisions/003.md) | [Evidence](evidence/003.txt) | [Verification](verification/003.txt) |
| 004 | [Reserve the walk back before exploring a new tile](decisions/004.md) | [Evidence](evidence/004.txt) | [Verification](verification/004.txt) |
| 005 | [Bring travelers home before counting them safe](decisions/005.md) | [Evidence](evidence/005.txt) | [Verification](verification/005.txt) |

## Classic faults and replay

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 006 | [Replay missed observations and bound retries](decisions/006.md) | [Evidence](evidence/006.txt) | [Verification](verification/006.txt) |
| 007 | [Run fictional maps from bounded local text files](decisions/007.md) | [Evidence](evidence/007.txt) | [Verification](verification/007.txt) |
| 008 | [Check reachable islands against an independent flood fill](decisions/008.md) | [Evidence](evidence/008.txt) | [Verification](verification/008.txt) |
| 009 | [Compare full event traces for three return trips](decisions/009.md) | [Evidence](evidence/009.txt) | [Verification](verification/009.txt) |
| 010 | [Verify input rejection and document recovery for reviewers](decisions/010.md) | [Evidence](evidence/010.txt) | [Verification](verification/010.txt) |

## Paid trips and capacity

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 011 | [Price the next observation and the final return together](decisions/011.md) | [Evidence](evidence/011.txt) | [Verification](verification/011.txt) |
| 012 | [Charge failed looks without spending the return reserve](decisions/012.md) | [Evidence](evidence/012.txt) | [Verification](verification/012.txt) |
| 013 | [Unload full parties and resume from known ground](decisions/013.md) | [Evidence](evidence/013.txt) | [Verification](verification/013.txt) |
| 014 | [Set prices and seats when starting a trip](decisions/014.md) | [Evidence](evidence/014.txt) | [Verification](verification/014.txt) |
| 015 | [Reconcile every event with the map and remaining balance](decisions/015.md) | [Evidence](evidence/015.txt) | [Verification](verification/015.txt) |

## Scenario stress tests

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 016 | [Cover two prices and three capacities under missed looks](decisions/016.md) | [Evidence](evidence/016.txt) | [Verification](verification/016.txt) |
| 017 | [Generate repeatable islands with adjustable water coverage](decisions/017.md) | [Evidence](evidence/017.txt) | [Verification](verification/017.txt) |
| 018 | [Check reachable travelers after rotating rectangular maps](decisions/018.md) | [Evidence](evidence/018.txt) | [Verification](verification/018.txt) |
| 019 | [Check narrow shores and the final outage index](decisions/019.md) | [Evidence](evidence/019.txt) | [Verification](verification/019.txt) |
| 020 | [Exercise every tile with a missed first observation](decisions/020.md) | [Evidence](evidence/020.txt) | [Verification](verification/020.txt) |

## Comparative experiments

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 021 | [Pin rescue outcomes for five more island shapes](decisions/021.md) | [Evidence](evidence/021.txt) | [Verification](verification/021.txt) |
| 022 | [Find budget thresholds across successive trips](decisions/022.md) | [Evidence](evidence/022.txt) | [Verification](verification/022.txt) |
| 023 | [Measure the cost of exploring the wrong side of a fork](decisions/023.md) | [Evidence](evidence/023.txt) | [Verification](verification/023.txt) |
| 024 | [Locate the first mismatch in a saved trip](decisions/024.md) | [Evidence](evidence/024.txt) | [Verification](verification/024.txt) |
| 025 | [Reproduce the budget and information trade-offs in one run](decisions/025.md) | [Evidence](evidence/025.txt) | [Verification](verification/025.txt) |

## Trip integrity

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 026 | [Freeze event lists when accepting a trip result](decisions/026.md) | [Evidence](evidence/026.txt) | [Verification](verification/026.txt) |
| 027 | [Reject imported balances outside the playable range](decisions/027.md) | [Evidence](evidence/027.txt) | [Verification](verification/027.txt) |
| 028 | [Keep an affordable retry on the tile that missed](decisions/028.md) | [Evidence](evidence/028.txt) | [Verification](verification/028.txt) |
| 029 | [Require direct returns after a fault or a full pickup](decisions/029.md) | [Evidence](evidence/029.txt) | [Verification](verification/029.txt) |
| 030 | [Reject a budget cutoff that still funds a round trip](decisions/030.md) | [Evidence](evidence/030.txt) | [Verification](verification/030.txt) |
| 031 | [Check missed attempts against the declared fault schedule](decisions/031.md) | [Evidence](evidence/031.txt) | [Verification](verification/031.txt) |
| 032 | [Separate movement, successful looks and misses on the bill](decisions/032.md) | [Evidence](evidence/032.txt) | [Verification](verification/032.txt) |

## Portable trip records

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 033 | [Read event rows without silently repairing bad fields](decisions/033.md) | [Evidence](evidence/033.txt) | [Verification](verification/033.txt) |
| 034 | [Require one terminal event before the survey footer](decisions/034.md) | [Evidence](evidence/034.txt) | [Verification](verification/034.txt) |
| 035 | [Bind the map, prices and outage list to each replay](decisions/035.md) | [Evidence](evidence/035.txt) | [Verification](verification/035.txt) |
| 036 | [Inspect a trip receipt without rerunning the explorer](decisions/036.md) | [Evidence](evidence/036.txt) | [Verification](verification/036.txt) |
| 037 | [Distinguish a balanced trip from the chosen tie order](decisions/037.md) | [Evidence](evidence/037.txt) | [Verification](verification/037.txt) |
| 038 | [Bound receipt input before creating event objects](decisions/038.md) | [Evidence](evidence/038.txt) | [Verification](verification/038.txt) |
| 039 | [Capture and check a complete trip through standard streams](decisions/039.md) | [Evidence](evidence/039.txt) | [Verification](verification/039.txt) |

## Known shores and travel time

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 040 | [Represent walking time separately from map visibility](decisions/040.md) | [Evidence](evidence/040.txt) | [Verification](verification/040.txt) |
| 041 | [Charge the destination on each step of a walk](decisions/041.md) | [Evidence](evidence/041.txt) | [Verification](verification/041.txt) |
| 042 | [Choose a longer walk when it reaches the traveler sooner](decisions/042.md) | [Evidence](evidence/042.txt) | [Verification](verification/042.txt) |
| 043 | [Compute home times against the direction of entry fees](decisions/043.md) | [Evidence](evidence/043.txt) | [Verification](verification/043.txt) |
| 044 | [Reconstruct a cheapest return with stable ties](decisions/044.md) | [Evidence](evidence/044.txt) | [Verification](verification/044.txt) |
| 045 | [List individual rescues that can fit a round trip](decisions/045.md) | [Evidence](evidence/045.txt) | [Verification](verification/045.txt) |
| 046 | [Cross-check weighted travel with repeated edge relaxation](decisions/046.md) | [Evidence](evidence/046.txt) | [Verification](verification/046.txt) |

## Tidal crossings

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 047 | [Model periodic crossings that stay open past tick zero](decisions/047.md) | [Evidence](evidence/047.txt) | [Verification](verification/047.txt) |
| 048 | [Wait for an open arrival tick before crossing](decisions/048.md) | [Evidence](evidence/048.txt) | [Verification](verification/048.txt) |
| 049 | [Compare waiting at a crossing with walking around it](decisions/049.md) | [Evidence](evidence/049.txt) | [Verification](verification/049.txt) |
| 050 | [Reconcile crossing waits with individual walking legs](decisions/050.md) | [Evidence](evidence/050.txt) | [Verification](verification/050.txt) |
| 051 | [Reserve a timed return after helping a traveler](decisions/051.md) | [Evidence](evidence/051.txt) | [Verification](verification/051.txt) |
| 052 | [Find the last departure that still meets the deadline](decisions/052.md) | [Evidence](evidence/052.txt) | [Verification](verification/052.txt) |
| 053 | [Check tide routing against a tick-by-tick island model](decisions/053.md) | [Evidence](evidence/053.txt) | [Verification](verification/053.txt) |

## Household returns

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 054 | [Match each marked tile to one fictional household](decisions/054.md) | [Evidence](evidence/054.txt) | [Verification](verification/054.txt) |
| 055 | [Explain why a household cannot return on its own](decisions/055.md) | [Evidence](evidence/055.txt) | [Verification](verification/055.txt) |
| 056 | [Pick up several households without splitting a group](decisions/056.md) | [Evidence](evidence/056.txt) | [Verification](verification/056.txt) |
| 057 | [Carry elapsed time across multiple returns to camp](decisions/057.md) | [Evidence](evidence/057.txt) | [Verification](verification/057.txt) |
| 058 | [Audit the passenger count and service clock independently](decisions/058.md) | [Evidence](evidence/058.txt) | [Verification](verification/058.txt) |
| 059 | [Compare three rules for single-household outings](decisions/059.md) | [Evidence](evidence/059.txt) | [Verification](verification/059.txt) |
| 060 | [Combine compatible pickups before returning to camp](decisions/060.md) | [Evidence](evidence/060.txt) | [Verification](verification/060.txt) |

## Bounded schedule search

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 061 | [Enumerate feasible household loads without duplicate pickups](decisions/061.md) | [Evidence](evidence/061.txt) | [Verification](verification/061.txt) |
| 062 | [Compare pickup orders for a fixed passenger list](decisions/062.md) | [Evidence](evidence/062.txt) | [Verification](verification/062.txt) |
| 063 | [Keep the earliest return for each rescued subset](decisions/063.md) | [Evidence](evidence/063.txt) | [Verification](verification/063.txt) |
| 064 | [Maximize people home and break ties by completion time](decisions/064.md) | [Evidence](evidence/064.txt) | [Verification](verification/064.txt) |
| 065 | [Show the earliest finish for each improvement in rescues](decisions/065.md) | [Evidence](evidence/065.txt) | [Verification](verification/065.txt) |
| 066 | [Separate shared pickups from equally good alternatives](decisions/066.md) | [Evidence](evidence/066.txt) | [Verification](verification/066.txt) |
| 067 | [Cross-check the subset search by enumerating trip boundaries](decisions/067.md) | [Evidence](evidence/067.txt) | [Verification](verification/067.txt) |

## Disruption and recovery

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 068 | [Shift crossing windows without changing the original coast](decisions/068.md) | [Evidence](evidence/068.txt) | [Verification](verification/068.txt) |
| 069 | [Close transit tiles while preserving the passenger roster](decisions/069.md) | [Evidence](evidence/069.txt) | [Verification](verification/069.txt) |
| 070 | [Extend one pickup time without moving its deadline](decisions/070.md) | [Evidence](evidence/070.txt) | [Verification](verification/070.txt) |
| 071 | [Checkpoint only completed returns at camp](decisions/071.md) | [Evidence](evidence/071.txt) | [Verification](verification/071.txt) |
| 072 | [Reject incompatible boards when resuming a trip](decisions/072.md) | [Evidence](evidence/072.txt) | [Verification](verification/072.txt) |
| 073 | [Resume with remaining households on the updated coast](decisions/073.md) | [Evidence](evidence/073.txt) | [Verification](verification/073.txt) |
| 074 | [Measure how closing a footpath changes the best return](decisions/074.md) | [Evidence](evidence/074.txt) | [Verification](verification/074.txt) |

## Paired comparisons

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 075 | [Break return time into walking, waiting and assistance](decisions/075.md) | [Evidence](evidence/075.txt) | [Verification](verification/075.txt) |
| 076 | [Compare all five schedules against the same feasible bound](decisions/076.md) | [Evidence](evidence/076.txt) | [Verification](verification/076.txt) |
| 077 | [Find the smallest useful increase in carrying capacity](decisions/077.md) | [Evidence](evidence/077.txt) | [Verification](verification/077.txt) |
| 078 | [Measure sensitivity to the crossing clock](decisions/078.md) | [Evidence](evidence/078.txt) | [Verification](verification/078.txt) |
| 079 | [Report each household’s margin at the shared return](decisions/079.md) | [Evidence](evidence/079.txt) | [Verification](verification/079.txt) |
| 080 | [Keep losses visible in paired policy comparisons](decisions/080.md) | [Evidence](evidence/080.txt) | [Verification](verification/080.txt) |
| 081 | [Enumerate a reproducible family of small corridor dilemmas](decisions/081.md) | [Evidence](evidence/081.txt) | [Verification](verification/081.txt) |

## Scenario exchange

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 082 | [Read a bounded coast and closing clock from one line](decisions/082.md) | [Evidence](evidence/082.txt) | [Verification](verification/082.txt) |
| 083 | [Parse household and crossing records with explicit limits](decisions/083.md) | [Evidence](evidence/083.txt) | [Verification](verification/083.txt) |
| 084 | [Export a portable scenario in deterministic order](decisions/084.md) | [Evidence](evidence/084.txt) | [Verification](verification/084.txt) |
| 085 | [Publish a checkable comparison table for a lost rescue](decisions/085.md) | [Evidence](evidence/085.txt) | [Verification](verification/085.txt) |
| 086 | [Show exactly where a return waited for the tide](decisions/086.md) | [Evidence](evidence/086.txt) | [Verification](verification/086.txt) |
| 087 | [Run scenario comparisons from bounded standard input](decisions/087.md) | [Evidence](evidence/087.txt) | [Verification](verification/087.txt) |
| 088 | [Verify the scenario command rejects private or malformed text](decisions/088.md) | [Evidence](evidence/088.txt) | [Verification](verification/088.txt) |

## Discovery under uncertainty

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 089 | [Reverse frontier ties without changing shortest distances](decisions/089.md) | [Evidence](evidence/089.txt) | [Verification](verification/089.txt) |
| 090 | [Run a mirrored explorer on the same hidden island](decisions/090.md) | [Evidence](evidence/090.txt) | [Verification](verification/090.txt) |
| 091 | [Locate the first changed event in paired exploration runs](decisions/091.md) | [Evidence](evidence/091.txt) | [Verification](verification/091.txt) |
| 092 | [Count wins and divergent traces on a fixed hidden-map sample](decisions/092.md) | [Evidence](evidence/092.txt) | [Verification](verification/092.txt) |
| 093 | [Move a two-attempt outage through every observed pickup](decisions/093.md) | [Evidence](evidence/093.txt) | [Verification](verification/093.txt) |
| 094 | [Measure how often both tie orders miss an informed rescue](decisions/094.md) | [Evidence](evidence/094.txt) | [Verification](verification/094.txt) |

## Reviewer experiments

| ID | Decision | Fixture | Result |
| --- | --- | --- | --- |
| 095 | [Export the first packing loss as a replayable scenario](decisions/095.md) | [Evidence](evidence/095.txt) | [Verification](verification/095.txt) |
| 096 | [Contrast hidden-map sensitivity with full information](decisions/096.md) | [Evidence](evidence/096.txt) | [Verification](verification/096.txt) |
| 097 | [Explain unmet demand beside the best schedule](decisions/097.md) | [Evidence](evidence/097.txt) | [Verification](verification/097.txt) |
| 098 | [Compare clock shifts, seat thresholds and single closures](decisions/098.md) | [Evidence](evidence/098.txt) | [Verification](verification/098.txt) |
| 099 | [Replay a path closure after the first return](decisions/099.md) | [Evidence](evidence/099.txt) | [Verification](verification/099.txt) |
| 100 | [Run the public experiments against their saved examples](decisions/100.md) | [Evidence](evidence/100.txt) | [Verification](verification/100.txt) |
