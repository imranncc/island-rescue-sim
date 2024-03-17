import java.util.*;

class PlannerTest {
    public static void main(String[] args) throws Exception {
        check61();
        check62();
        check63();
        check64();
        check65();
        check66();
        check67();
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

    static void check67() throws Exception {
        for (int seats=1;seats<=4;seats++) for (int close=1;close<=12;close++) {
            var r = new Relief(new Tides(new Coast("?C??"),Map.of(2,new Tides.Window(4,1,2))),List.of(
                    new Relief.Party(0,1,0,4),new Relief.Party(2,2,1,10),new Relief.Party(3,1,0,9)),seats,close);
            int best=0, earliest=0;
            for (int a=0;a<3;a++) for (int b=0;b<3;b++) if (a!=b)
                for (int size=1;size<=3;size++) for (int cuts=0;cuts<(1<<(size-1));cuts++) {
                    var order=List.of(a,b,3-a-b);
                    var trips=new ArrayList<List<Integer>>();
                    for (int j=0;j<size;j++) {
                        if (j==0 || (cuts & 1<<(j-1))!=0) trips.add(new ArrayList<>());
                        trips.get(trips.size()-1).add(order.get(j));
                    }
                    var possible=r.play(trips);
                    if (possible.isEmpty()) continue;
                    var plan=possible.get();
                    if (plan.safe()>best || plan.safe()==best && plan.end()<earliest) {
                        best=plan.safe();
                        earliest=plan.end();
                    }
                }
            var result=new Planner(r).best();
            assert result.safe()==best && result.end()==earliest;
            r.audit(result);
        }
    }
}
