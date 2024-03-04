# Search decisions

## 1 · Discover locally

A full-board shortest tour could prefer dense groups of travelers. It would also know what lies beyond the first bend. Survey instead learns which neighbors are walkable only after a successful look. Arrival alone earns no pickup. SurveyTest checks the hidden second tile. Revisit this choice for puzzles that start with a published map.

## 2 · Price the trip home

Counting the outbound route twice works at camp. Away from camp it can underestimate the walk back. Choice builds two breadth-first trees over known land. Visit the nearest unobserved tile whose two distances, observation price and closing fee fit, breaking ties by discovery order north, east, south, west. A shortest path to a feasible frontier cannot cross an earlier unobserved tile without making that tile feasible too.

Every outward trip therefore ends with a known return route. New observations only add edges. Each successful look removes one tile from consideration permanently. On V reachable tiles the search takes at most V looks that succeed and two attempts per tile. Rebuilding trees takes O(V²) total time with O(V) working space plus the event log. Weighted terrain would invalidate the shortest-step rule. Use a weighted search before adding it.

## 3 · Count at camp

Immediate credit would make a failed observation indistinguishable from a pickup if arrival also scored. Keep discoveries aboard until a full-party drop or the final event. Retry once if the extra look is affordable, then walk back on known land. This forfeits possible discoveries during an outage and keeps termination independent of recovery. Revisit if the cost of a look changes after departure. The interrupted trace pins both the lost opportunity and the safe return.
