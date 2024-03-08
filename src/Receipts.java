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
}
