class HindsightTest {
    public static void main(String[] args) {
        Board fork = new Board("?C.");
        assert Hindsight.best(fork,1) == 0;
        assert Hindsight.best(fork,2) == 1 && Mission.run(fork,2,i -> false).last().safe() == 0;
        assert Hindsight.best(new Board("C?#?"),8) == 1;
        BoardTest.bad(() -> Hindsight.best(new Board("C"+".".repeat(12)),10));
        for (int mask = 0; mask < 81; mask++) {
            StringBuilder line = new StringBuilder("C");
            for (int i = 0, n = mask; i < 4; i++, n /= 3) line.append(".#?".charAt(n%3));
            Board b = new Board(line.toString());
            for (int moves = 0; moves <= 8; moves++) {
                int actual = Mission.run(b,moves,i -> false).last().safe();
                assert actual == Hindsight.best(b,moves);
            }
        }
    }
}
