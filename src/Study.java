import java.util.*;

final class Study {

    record Score(int safe, int households, int end, int walking, int waiting, int helping) {}

    static Score score(Relief r, Relief.Plan plan) {
        r.audit(plan);
        int help=0, wait=0, groups=0;
        for (var trip : plan.trips()) {
            wait+=r.tides.waitTime(trip.back());
            for (var stop : trip.stops()) {
                groups++;
                help+=stop.ready()-stop.path().end();
                wait+=r.tides.waitTime(stop.path());
            }
        }
        return new Score(plan.safe(),groups,plan.end(),plan.end()-wait-help,wait,help);
    }
}
