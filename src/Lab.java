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
}
