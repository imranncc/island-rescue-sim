import java.util.*;

// Check the trace from terrain and event fields without calling the planner.
final class Ledger {
    private static void require(boolean condition, int line) {
        if (!condition) throw new IllegalArgumentException("invalid event " + line);
    }

    private static int distance(Board b, boolean[] known, int goal) {
        int[] d = new int[b.size];
        Arrays.fill(d,-1);
        d[b.camp] = 0;
        ArrayDeque<Integer> todo = new ArrayDeque<>();
        todo.add(b.camp);
        while (!todo.isEmpty()) {
            int p = todo.remove();
            if (p == goal) return d[p];
            for (int q : b.neighbors(p)) {
                if (known[q] && d[q] < 0) {
                    d[q] = d[p] + 1;
                    todo.add(q);
                }
            }
        }
        return -1;
    }

    static void check(Board b, int budget, Rules rules, Mission.Result trip) {
        require(budget >= rules.close() && budget <= 100000,0);
        boolean[] seen = new boolean[b.size], known = new boolean[b.size];
        known[b.camp] = true;
        int p = b.camp, left = budget, safe = 0, load = 0, surveyed = 0, misses = 0, line = 0;
        boolean ended = false;
        for (var e : trip.events()) {
            line++;
            require(!ended,line);
            if (misses == 1 && left >= distance(b,known,p) + rules.close() + rules.look())
                require(e.kind().equals("LOOK") || e.kind().equals("MISS"),line);
            if (misses == 2 || load == rules.seats()) {
                if (p == b.camp) require(e.kind().equals(misses == 2 ? "FAULT" : "DROP"),line);
                else require(e.kind().equals("MOVE") && b.neighbors(p).contains(e.position())
                        && distance(b,known,e.position()) == distance(b,known,p)-1,line);
            }
            switch (e.kind()) {
                case "MOVE" -> {
                    require(b.neighbors(p).contains(e.position()) && known[e.position()],line);
                    p = e.position();
                    left--;
                }
                case "MISS", "LOOK" -> {
                    require(!seen[p] && load < rules.seats() && misses < 2,line);
                    left -= rules.look();
                    if (e.kind().equals("MISS")) {
                        misses++;
                    } else {
                        misses = 0;
                        surveyed++;
                        seen[p] = true;
                        for (int q : b.neighbors(p)) known[q] = b.tile(q) != '#';
                        if (b.tile(p) == '?') load++;
                    }
                }
                case "DROP" -> {
                    require(p == b.camp && load == rules.seats(),line);
                    safe += load;
                    load = 0;
                }
                case "CLEAR", "LIMIT", "FAULT" -> {
                    require(p == b.camp && trip.reason().equals(e.kind()),line);
                    require(e.kind().equals("FAULT") == (misses == 2),line);
                    boolean complete = true;
                    for (int q = 0; q < b.size; q++) if (known[q] && !seen[q]) complete = false;
                    require(complete == e.kind().equals("CLEAR"),line);
                    if (e.kind().equals("LIMIT")) {
                        for (int q = 0; q < b.size; q++) {
                            if (known[q] && !seen[q])
                                require(left < 2*distance(b,known,q) + rules.look() + rules.close(),line);
                        }
                    }
                    left -= rules.close();
                    safe += load;
                    load = 0;
                    ended = true;
                }
                default -> throw new IllegalArgumentException("unknown event");
            }
            require(e.left() == left && e.position() == p && e.aboard() == load && e.safe() == safe,line);
            int back = distance(b,known,p);
            require(back >= 0 && left >= back + (ended ? 0 : rules.close()),line);
        }
        require(ended && surveyed == trip.surveyed(),line);
    }
}
