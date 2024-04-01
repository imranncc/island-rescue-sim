# Known-coast decisions

## 7 · Keep the clocks separate

Classic trips spend points to learn the map. The known-coast study starts with a roster, uses elapsed ticks and has no observation fee. Feeding the roster into the explorer would remove its central uncertainty. Use the fork comparison to test what information changes. Merge the models only after defining what the explorer knows at each tick.

## 8 · Price entry and wait before crossing

A path with more steps can arrive earlier on slow ground. Coast orders visits by time and reverses the entry fee when computing all return costs. Tides evaluates each neighboring tile at the earliest open arrival tick. Earlier arrival at the same tile dominates later arrival because waiting is always possible. One label per tile therefore suffices. The queue breaks equal times by tile number.

A search costs O((V + E) log V) on V tiles and E edges. The tick-by-tick test checks 2448 opening and departure combinations. If standing still becomes unsafe or costly, an earlier arrival may no longer dominate a later one. Revisit the state representation before adding that rule.

## 9 · Credit the whole party at camp

A trip commits to ordered, indivisible households. Add assistance time after arrival and meet the earliest onboard deadline at camp. A household passed en route may wait for a later visit. Only the final return unloads the outing. Relief.audit checks each edge, service interval and roster entry independently of trip selection. It shares the crossing function with the planner.

## 10 · Bound exact comparisons

For each subset of delivered households, store the earliest known completion at camp. From each reachable subset try each fitting unused load and every order in that load. Earlier camp time dominates because nothing is consumed except time, all households are initially available and seats reset. Each transition adds at least one household, so increasing subset order visits parents first.

Prefer more people, then a smaller finish time. For a complete tie keep the first enumerated plan. Earliest arrival paths and subset dominance justify this objective only under these rules. A time frontier drops outcomes dominated in both count and finish. Common pickups are intersected before the finish-time tie break.

The table has 2^n entries and can enumerate factorially many orders. Keep the exact study within six groups and 64 tiles. Choosing the nearest group is faster and can miss an attainable return. PlannerTest checks the table against exhaustive order and trip splits across 48 settings. Both methods use the same outing evaluator.

## 11 · Resume only at camp

Keep the audited completed prefix, the original clock and stable household IDs. Recheck the roster before continuing. The remaining trip rule chooses the first feasible return by time, with file order breaking ties. Resuming mid-walk would require a separate model for onboard passengers, partially completed help and valid standing places. The current experiment accepts no partial trip.
