import java.util.*;

class DiscoveryTest {
    public static void main(String[] args) throws Exception {
        check89();
        check90();
        check91();
        check92();
        check93();
        check94();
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

    static void check90() throws Exception {
        for (String row : List.of("?C.",".C?")) {
            var b=new Board(row);
            var normal=Mission.run(b,2,i -> false);
            var other=Mission.explore(b,2,i -> false,Rules.CLASSIC,true);
            assert other.last().safe()==(row.startsWith("?") ? 1 : 0);
            assert normal.last().safe()+other.last().safe()==1;
            assert Mission.run(b,2,i -> false).equals(normal);
            Ledger.check(b,2,Rules.CLASSIC,other);
        }
    }

    static void check91() throws Exception {
        assert Discovery.compare(TripFile.ticket("SHOAL1 ?C? 2 - 0,0,1")).equals(new Discovery.Pair(1,1,2));
        assert Discovery.compare(TripFile.ticket("SHOAL1 C? 3 2 0,0,1")).diverged()==0;
    }

    static void check92() throws Exception {
        var c=Discovery.census(14,"-",new Rules(1,1,2));
        assert c.forwardWins()+c.reverseWins()+c.equal()==64 && c.changed()>0;
        assert Discovery.census(14,"1,2",Rules.CLASSIC).equals(new Discovery.Census(0,0,64,0));
        System.out.println(c);
    }

    static void check93() throws Exception {
        var rows=Discovery.interruptions(TripFile.ticket("SHOAL1 C?? 11 - 1,2,1"));
        assert rows.size()==3 && rows.get(0).lost()==2;
        assert rows.get(2).equals(new Discovery.Loss(3,1,1,"LIMIT"));
        assert rows.get(0).reason().equals("FAULT");
    }

    static void check94() throws Exception {
        for (int budget=0;budget<=8;budget++) {
            var rows=Discovery.censusForks(budget);
            assert rows.size()==81;
            assert rows.stream().allMatch(g -> Math.max(g.forward(),g.reverse())<=g.informed());
            assert rows.stream().filter(g -> g.forward()>g.reverse()).count()
                    == rows.stream().filter(g -> g.reverse()>g.forward()).count();
        }
    }
}
