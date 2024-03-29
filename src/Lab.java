import java.util.*;

final class Lab {

    static List<String> policy() {
        var family=Study.corridorFamily();
        var counts=Study.paired(family);
        var rows=new ArrayList<String>();
        rows.add("pack versus due");
        rows.add("wins "+counts.wins()+" ties "+counts.ties()+" losses "+counts.losses());
        rows.add("largest loss "+counts.largestLoss());
        if (counts.firstLoss()>=0) {
            rows.add("first loss "+counts.firstLoss());
            var example=family.get(counts.firstLoss());
            rows.addAll(Scenario.encode(example));
            rows.addAll(Scenario.comparison(example));
        }
        return List.copyOf(rows);
    }

    static List<String> explore() {
        var output=new ArrayList<String>();
        var c=Discovery.census(14,"-",new Rules(1,1,2));
        output.add("forward "+c.forwardWins()+" reverse "+c.reverseWins()+" ties "+c.equal()+" diverged "+c.changed());
        output.add("moves both_below_informed total");
        for (int n=0;n<=8;n++) {
            var rows=Discovery.censusForks(n);
            long missed=rows.stream().filter(g -> Math.max(g.forward(),g.reverse())<g.informed()).count();
            output.add(n+" "+missed+" "+rows.size());
        }
        return List.copyOf(output);
    }

    static List<String> constraints(Relief r) {
        var out=new ArrayList<String>();
        var planner=new Planner(r);
        out.add("household status latest_start");
        for (int i=0;i<r.parties.size();i++) {
            var p=r.parties.get(i);
            var latest=p.people()>r.seats ? OptionalInt.empty() :
                    r.tides.latest(p.tile(),p.help(),Math.min(p.due(),r.closing));
            out.add(i+" "+r.status(i,0)+" "+latest.orElse(-1));
        }
        out.add("finish safe");
        for (var point : planner.frontier()) out.add(point.end()+" "+point.safe());
        out.add("in every maximum "+planner.unavoidable());
        out.add("slack "+Study.margins(r,planner.best()));
        return List.copyOf(out);
    }

    static List<String> stress(Relief r) {
        var out=new ArrayList<String>();
        out.add("clock shifts 0 through 5");
        Study.phases(r,6).forEach(p -> out.add(p.toString()));
        out.add("seat thresholds");
        Study.capacities(r,20).forEach(p -> out.add(p.toString()));
        out.add("single closures");
        Recovery.cuts(r).forEach(p -> out.add(p.toString()));
        return List.copyOf(out);
    }
}
