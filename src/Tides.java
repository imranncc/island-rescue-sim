import java.util.*;

final class Tides {
    record Window(int period,int start,int length) {
        Window {
            if (period<1 || period>60 || start<0 || start>=period || length<1 || length>period)
                throw new IllegalArgumentException("window");
        }

        int delay(int time) {
            if (time<0) throw new IllegalArgumentException("time");
            int phase = Math.floorMod(time-start,period);
            return phase < length ? 0 : period-phase;
        }
    }

    final Coast coast;
    final Map<Integer,Window> gates;

    Tides(Coast coast, Map<Integer,Window> gates) {
        this.coast = coast;
        this.gates = Map.copyOf(gates);
        for (int p : gates.keySet()) {
            coast.entry(p);
            if (p == coast.board.camp) throw new IllegalArgumentException("camp");
        }
    }

    int arrival(int from,int to,int now) {
        coast.entry(from);
        if (now<0 || !coast.board.neighbors(from).contains(to)) throw new IllegalArgumentException("edge");
        int ready = Math.addExact(now,coast.entry(to));
        return gates.containsKey(to) ? Math.addExact(ready,gates.get(to).delay(ready)) : ready;
    }

    record Leg(int from,int to,int depart,int arrive) {
        int elapsed() { return arrive-depart; }
    }

    record Route(int start,int end,List<Leg> legs) {
        Route { legs = List.copyOf(legs); }
    }

    Optional<Route> route(int from,int goal,int start) {
        coast.entry(from);
        coast.entry(goal);
        if (start<0 || start>1000000) throw new IllegalArgumentException("start");
        int[] d = new int[coast.board.size], pred = new int[d.length];
        Arrays.fill(d,Integer.MAX_VALUE);
        d[from]=start;
        var queue = new PriorityQueue<>(Coast.EARLY);
        queue.add(new Coast.Visit(from,start));
        while (!queue.isEmpty()) {
            var v = queue.remove();
            int p = v.tile();
            if (d[p]!=v.time()) continue;
            if (p==goal) {
                var legs = new ArrayDeque<Leg>();
                while (p!=from) {
                    legs.addFirst(new Leg(pred[p],p,d[pred[p]],d[p]));
                    p=pred[p];
                }
                return Optional.of(new Route(start,v.time(),List.copyOf(legs)));
            }
            for (int q : coast.board.neighbors(p)) {
                if (coast.board.tile(q)=='#') continue;
                int time = arrival(p,q,d[p]);
                if (time<d[q]) {
                    d[q]=time;
                    pred[q]=p;
                    queue.add(new Coast.Visit(q,time));
                }
            }
        }
        return Optional.empty();
    }
}
