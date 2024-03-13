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
}
