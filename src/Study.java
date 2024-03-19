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

    record Row(String policy,Score score,int gap) {}

    static List<Row> compare(Relief world) {
        var optimal=new Planner(world).best();
        var plans=new LinkedHashMap<String,Relief.Plan>();
        for (var rule : Relief.Order.values()) plans.put(rule.name(),world.singles(rule));
        plans.put("PACK",world.pack());
        plans.put("EXACT",optimal);
        var rows=new ArrayList<Row>();
        plans.forEach((name,plan) -> {
            Score s=score(world,plan);
            if (s.safe>optimal.safe()) throw new IllegalStateException("invalid bound");
            rows.add(new Row(name,s,optimal.safe()-s.safe));
        });
        return List.copyOf(rows);
    }
}
