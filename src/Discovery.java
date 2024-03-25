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

    record Census(int forwardWins,int reverseWins,int equal,int changed) {}

    static Census census(int budget,String misses,Rules rules) {
        int forward=0,reverse=0,equal=0,changed=0;
        for (int seed=0;seed<64;seed++) {
            Board b=new Board(Islands.scatter(5,5,25,seed));
            var result=compare(new TripFile.Ticket(b,budget,rules,misses));
            if (result.forward>result.reverse) forward++;
            else if (result.reverse>result.forward) reverse++;
            else equal++;
            if (result.diverged>0) changed++;
        }
        return new Census(forward,reverse,equal,changed);
    }
}
