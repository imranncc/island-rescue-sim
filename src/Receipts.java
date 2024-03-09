import java.util.*;

final class Receipts {

    static void schedule(Mission.Result trip, String misses) {
        var missing = Outages.parse(misses);
        int n = 0;
        for (var e : trip.events()) {
            if (!e.kind().equals("LOOK") && !e.kind().equals("MISS")) continue;
            if (missing.test(++n) != e.kind().equals("MISS"))
                throw new IllegalArgumentException("attempt " + n);
        }
    }

    record Bill(int moves, int looks, int misses, int closing, int unspent) {
        int spent() { return moves + looks + misses + closing; }
    }

    static Bill bill(Board board, int budget, Rules rules, Mission.Result trip) {
        Ledger.check(board,budget,rules,trip);
        int move = 0, look = 0, miss = 0;
        for (var event : trip.events()) {
            switch (event.kind()) {
                case "MOVE" -> move++;
                case "LOOK" -> look += rules.look();
                case "MISS" -> miss += rules.look();
            }
        }
        var bill = new Bill(move,look,miss,rules.close(),trip.last().left());
        if (bill.spent()+bill.unspent() != budget) throw new IllegalArgumentException("balance");
        return bill;
    }
}
