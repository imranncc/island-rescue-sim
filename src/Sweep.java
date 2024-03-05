import java.util.*;

final class Sweep {
    record Row(int budget, String reason, int surveyed, int safe, int spent) {}

    static List<Row> compare(Board board, Rules rules, int top) {
        if (board.size > 64 || top < rules.close() || top > 200)
            throw new IllegalArgumentException("sweep range");
        List<Row> rows = new ArrayList<>();
        for (int budget = rules.close(); budget <= top; budget++) {
            var t = Mission.run(board,budget,i -> false,rules);
            Ledger.check(board,budget,rules,t);
            var row = new Row(budget,t.reason(),t.surveyed(),t.last().safe(),budget-t.last().left());
            if (!rows.isEmpty()) {
                Row prev = rows.get(rows.size()-1);
                if (prev.reason().equals(row.reason()) && prev.surveyed() == row.surveyed()
                        && prev.safe() == row.safe() && prev.spent() == row.spent()) continue;
            }
            rows.add(row);
        }
        return List.copyOf(rows);
    }

    public static void main(String[] args) {
        try {
            if (args.length != 3 || args[0].length() > 128) throw new IllegalArgumentException();
            var rows = compare(new Board(args[0].split("/",-1)),Shoal.rules(args[1]),Integer.parseInt(args[2]));
            System.out.println("budget reason surveyed safe spent");
            for (var row : rows)
                System.out.println(row.budget()+" "+row.reason()+" "+row.surveyed()+" "+row.safe()+" "+row.spent());
        } catch (IllegalArgumentException ex) {
            System.err.println("Use rows separated by /, rules and maximum budget");
            System.exit(2);
        }
    }
}
