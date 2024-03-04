import java.util.*;
class IslandsTest {
    public static void main(String[] args) {
        assert Arrays.equals(Islands.scatter(3,2,100,7), new String[]{"###","#C#"});
        BoardTest.bad(() -> Islands.scatter(33,2,0,0));
        BoardTest.bad(() -> Islands.scatter(1,1,101,0));
        for (long seed = 0; seed < 32; seed++) {
            var before = Islands.scatter(7,5,25,seed);
            assert Arrays.equals(before,Islands.scatter(7,5,25,seed));
            Board low = new Board(before), high = new Board(Islands.scatter(7,5,60,seed));
            for (int p = 0; p < low.size; p++)
                assert high.tile(p) == '#' || low.tile(p) == high.tile(p);
            var t = Mission.run(low,5000,i -> false);
            Ledger.check(low,5000,Rules.CLASSIC,t);
            assert t.reason().equals("CLEAR");
        }
    }
}
