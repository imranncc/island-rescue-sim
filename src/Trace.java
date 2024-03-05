import java.util.*;

final class Trace {
    static List<String> lines(Mission.Result result) {
        var lines = new ArrayList<String>();
        lines.add("event tile left aboard safe");
        for (var e : result.events())
            lines.add(e.kind()+" "+e.position()+" "+e.left()+" "+e.aboard()+" "+e.safe());
        lines.add("surveyed " + result.surveyed());
        return List.copyOf(lines);
    }

    static void verify(Board board, int budget, Rules rules, String misses, List<String> saved) {
        var result = Mission.run(board,budget,Outages.parse(misses),rules);
        Ledger.check(board,budget,rules,result);
        var expected = lines(result);
        for (int i = 0; i < Math.min(saved.size(),expected.size()); i++)
            if (!expected.get(i).equals(saved.get(i))) throw new IllegalArgumentException("line "+(i+1));
        if (expected.size() != saved.size())
            throw new IllegalArgumentException("line "+(Math.min(saved.size(),expected.size())+1));
    }
}
