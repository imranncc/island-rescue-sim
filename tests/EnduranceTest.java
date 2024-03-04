import java.util.*;
class EnduranceTest {
    public static void main(String[] args) {
        String[] rows = new String[32];
        Arrays.fill(rows,"?".repeat(32));
        rows[0] = "C" + "?".repeat(31);
        Board b = new Board(rows);
        Rules r = new Rules(1,7,8);
        var t = Mission.run(b,100000,i -> i%2 == 1,r);
        assert t.reason().equals("CLEAR") && t.last().safe() == 1023;
        assert t.events().stream().filter(e -> e.kind().equals("MISS")).count() == 1024;
        assert t.events().stream().filter(e -> e.kind().equals("DROP")).count() == 127;
        assert t.events().size() > 4000;
        int moves = (int)t.events().stream().filter(e -> e.kind().equals("MOVE")).count();
        assert t.last().left() == 100000 - 2048 - moves - 7;
        System.out.println("dense events=" + t.events().size() + " moves=" + moves + " left=" + t.last().left());
    }
}
