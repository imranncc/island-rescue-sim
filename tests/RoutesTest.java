import java.util.*;
class RoutesTest {
    public static void main(String[] args) {
        Board b = new Board("C#?","...");
        Survey s = new Survey(b);
        s.observe(0);
        BoardTest.bad(() -> new Routes(b,s,0).path(2));
        for (int p : List.of(3,4,5)) s.observe(p);
        Routes r = new Routes(b,s,0);
        assert r.path(2).equals(List.of(3,4,5,2)) && r.distance(2) == 4;
        assert r.path(0).isEmpty();
    }
}
