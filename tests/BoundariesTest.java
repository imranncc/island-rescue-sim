import java.util.*;
class BoundariesTest {
    public static void main(String[] args) {
        String[] column = new String[32];
        Arrays.fill(column,".");
        column[31] = "C";
        column[0] = "?";
        for (Board b : List.of(new Board(column),new Board("?"+".".repeat(30)+"C"))) {
            for (int budget : new int[]{61,62}) {
                var t = Mission.run(b,budget,i -> false);
                Ledger.check(b,budget,Rules.CLASSIC,t);
                assert t.last().safe() == budget - 61;
                assert t.surveyed() == (budget == 61 ? 31 : 32);
            }
        }
        assert Outages.parse("2048").test(2048);
        String all = String.join(",",java.util.stream.IntStream.rangeClosed(1,64).mapToObj(Integer::toString).toList());
        assert Outages.parse(all).test(64);
        BoardTest.bad(() -> Outages.parse(all + ",65"));
    }
}
