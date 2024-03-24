import java.util.*;

final class Discovery {

    record Pair(int forward,int reverse,int diverged) {}

    static Pair compare(TripFile.Ticket t) {
        var b=t.board();
        var misses=Outages.parse(t.misses());
        var a=Mission.run(b,t.budget(),misses,t.rules());
        var z=Mission.explore(b,t.budget(),misses,t.rules(),true);
        for (var trip : List.of(a,z)) {
            Ledger.check(b,t.budget(),t.rules(),trip);
            Receipts.schedule(trip,t.misses());
        }
        int common=0;
        while (common<Math.min(a.events().size(),z.events().size())
                && a.events().get(common).equals(z.events().get(common))) common++;
        return new Pair(a.last().safe(),z.last().safe(),a.equals(z)?0:common+1);
    }
}
