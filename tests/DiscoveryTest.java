import java.util.*;

class DiscoveryTest {
    public static void main(String[] args) throws Exception {
        check89();
    }

    static void check89() throws Exception {
        var b=new Board("C.","..");
        var s=new Survey(b);
        s.observe(0); s.observe(1); s.observe(2);
        var first=new Routes(b,s,0);
        var other=new Routes(b,s,0,true);
        assert first.path(3).equals(List.of(1,3)) && other.path(3).equals(List.of(2,3));
        for (int p : first.order()) assert first.distance(p)==other.distance(p);
    }
}
