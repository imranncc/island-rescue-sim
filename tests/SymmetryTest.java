class SymmetryTest {
    static Mission.Result complete(String[] rows) {
        Board b = new Board(rows);
        var t = Mission.run(b,5000,i -> false);
        assert t.reason().equals("CLEAR");
        Ledger.check(b,5000,Rules.CLASSIC,t);
        return t;
    }

    static String[] rotate(String[] rows) {
        String[] next = new String[rows[0].length()];
        for (int x = 0; x < next.length; x++) {
            StringBuilder line = new StringBuilder();
            for (int y = rows.length-1; y >= 0; y--) line.append(rows[y].charAt(x));
            next[x] = line.toString();
        }
        return next;
    }

    public static void main(String[] args) {
        for (int seed = 0; seed < 20; seed++) {
            var rows = Islands.scatter(8,5,33,seed);
            var baseline = complete(rows);
            for (int turn = 1; turn <= 4; turn++) {
                rows = rotate(rows);
                var result = complete(rows);
                assert result.surveyed() == baseline.surveyed();
                assert result.last().safe() == baseline.last().safe();
                if (turn == 4) assert result.equals(baseline);
            }
        }
    }
}
