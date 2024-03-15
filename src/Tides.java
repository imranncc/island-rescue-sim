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

    int waitTime(Route route) {
        int waits = 0;
        for (Leg leg : route.legs) waits += leg.elapsed()-coast.entry(leg.to);
        return waits;
    }

    void verify(Route route,int from,int to) {
        int p=from, clock=route.start;
        for (Leg leg : route.legs) {
            if (leg.from!=p || leg.depart!=clock || arrival(p,leg.to,clock)!=leg.arrive)
                throw new IllegalArgumentException("leg");
            p=leg.to;
            clock=leg.arrive;
        }
        if (p!=to || clock!=route.end) throw new IllegalArgumentException("end");
    }

    record Excursion(Route out,Route home) {}

    Optional<Excursion> visit(int tile,int start,int service,int deadline) {
        if (service<0 || service>100 || deadline<start || deadline>100000)
            throw new IllegalArgumentException("trip clock");
        int camp = coast.board.camp;
        var out = route(camp,tile,start);
        if (out.isEmpty() || out.get().end+service>deadline) return Optional.empty();
        return route(tile,camp,out.get().end+service).filter(r -> r.end<=deadline)
                .map(home -> new Excursion(out.get(),home));
    }

    OptionalInt latest(int tile,int service,int deadline) {
        if (deadline<0 || deadline>100000) throw new IllegalArgumentException("deadline");
        int low = -1, high = deadline+1;
        while (high-low>1) {
            int mid = (low+high)/2;
            if (visit(tile,mid,service,deadline).isPresent()) low=mid;
            else high=mid;
        }
        return low<0 ? OptionalInt.empty() : OptionalInt.of(low);
    }
}
