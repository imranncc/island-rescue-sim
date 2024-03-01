import java.util.*;
class ChoiceTest {
    public static void main(String[] args) {
        Board b = new Board("C..",".##");
        Survey s = new Survey(b);
        s.observe(0);
        assert Choice.next(b,s,0,2).steps().equals(List.of(1));
        assert Choice.next(b,s,0,1).reason().equals("LIMIT");
        s.observe(1);
        assert Choice.next(b,s,1,2).steps().equals(List.of(0));
        assert Choice.next(b,s,1,3).steps().equals(List.of(2));
        Board c = new Board("C...",".###");
        Survey t = new Survey(c);
        t.observe(0); t.observe(1); t.observe(2);
        assert Choice.next(c,t,2,4).steps().equals(List.of(3));
    }
}
