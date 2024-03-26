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

    record Loss(int firstMiss,int safe,int lost,String reason) {}

    static List<Loss> interruptions(TripFile.Ticket t) {
        if (!t.misses().equals("-") || t.board().size>64) throw new IllegalArgumentException("baseline");
        var normal=Mission.run(t.board(),t.budget(),i -> false,t.rules());
        var rows=new ArrayList<Loss>();
        for (int i=1;i<=normal.surveyed();i++) {
            final int start=i;
            var trip=Mission.run(t.board(),t.budget(),n -> n==start || n==start+1,t.rules());
            Ledger.check(t.board(),t.budget(),t.rules(),trip);
            rows.add(new Loss(i,trip.last().safe(),normal.last().safe()-trip.last().safe(),trip.reason()));
        }
        return List.copyOf(rows);
    }

    record Gap(String grid,int forward,int reverse,int informed) {}

    static List<Gap> censusForks(int moves) {
        List<Gap> result=new ArrayList<>();
        for (int n=0;n<81;n++) {
            char[] row="..C..".toCharArray();
            int code=n;
            for (int x : new int[]{0,1,3,4}) {
                row[x]=".#?".charAt(code%3);
                code/=3;
            }
            Board b=new Board(new String(row));
            var pair=compare(new TripFile.Ticket(b,moves,Rules.CLASSIC,"-"));
            result.add(new Gap(new String(row),pair.forward,pair.reverse,Hindsight.best(b,moves)));
        }
        return List.copyOf(result);
    }
}
