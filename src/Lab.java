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
}
