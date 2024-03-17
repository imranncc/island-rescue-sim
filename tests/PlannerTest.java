import java.util.*;

class PlannerTest {
    public static void main(String[] args) throws Exception {
        check61();
        check62();
        check63();
        check64();
        check65();
        check66();
    }

    static void check61() throws Exception {
        var p = new Planner(new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,2,0,7),new Relief.Party(2,1,0,7)),2,7));
        assert p.loads(0).equals(List.of(1,2)) && p.loads(1).equals(List.of(2));
        BoardTest.bad(() -> p.loads(4));
    }

    static void check62() throws Exception {
        var t = new Tides(new Coast("?C?"),Map.of(0,new Tides.Window(6,3,1)));
        var p = new Planner(new Relief(t,List.of(new Relief.Party(0,1,0,4),new Relief.Party(2,1,0,4)),2,4));
        assert p.world.outing(0,List.of(0,1)).isEmpty();
        assert p.fastest(3,0).orElseThrow().stops().get(0).id()==1;
        assert p.fastest(3,1).isEmpty();
    }

    static void check63() throws Exception {
        var p = new Planner(new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,1,0,4)),1,6));
        var rows=p.table();
        assert rows.get(3).orElseThrow().orders().equals(List.of(List.of(1),List.of(0)));
        assert rows.get(3).get().end()==6;
    }

    static void check64() throws Exception {
        var t = new Tides(new Coast("C??"),Map.of());
        for (int n : List.of(2,4)) {
            var p = new Planner(new Relief(t,List.of(new Relief.Party(1,2,0,4),new Relief.Party(2,n,0,4)),n,4));
            var best=p.best();
            assert best.safe()==n && best.end()==(n==2?2:4);
            p.world.audit(best);
        }
    }

    static void check65() throws Exception {
        var p = new Planner(new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,1,0,6)),1,6));
        assert p.frontier().stream().map(Relief.Plan::end).toList().equals(List.of(0,2,6));
    }

    static void check66() throws Exception {
        var t = new Tides(new Coast("?C?"),Map.of());
        var roster=List.of(new Relief.Party(0,1,0,4),new Relief.Party(2,1,0,4));
        assert new Planner(new Relief(t,roster,1,2)).unavoidable().isEmpty();
        assert new Planner(new Relief(t,roster,1,4)).unavoidable().equals(List.of(0,1));
    }
}
