import java.util.*;

final class Recovery {

    static Relief shift(Relief r,int ticks) {
        var gates=new HashMap<Integer,Tides.Window>();
        for (var e : r.tides.gates.entrySet()) {
            var w=e.getValue();
            int start=Math.floorMod(w.start()+Math.floorMod(ticks,w.period()),w.period());
            gates.put(e.getKey(),new Tides.Window(w.period(),start,w.length()));
        }
        return new Relief(new Tides(r.tides.coast,gates),r.parties,r.seats,r.closing);
    }
}
