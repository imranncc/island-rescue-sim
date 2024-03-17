import java.util.*;

class PartyTest {
    public static void main(String[] args) throws Exception {
        check54();
        check55();
        check56();
        check57();
        check58();
        check59();
        check60();
    }

    static void check54() throws Exception {
        var t = new Tides(new Coast("C?"),Map.of());
        var a = new Relief.Party(1,4,2,12);
        assert new Relief(t,List.of(a),2,10).parties.size()==1;
        BoardTest.bad(() -> new Relief(t,List.of(a,a),2,10));
        BoardTest.bad(() -> new Relief(t,List.of(),2,10));
        BoardTest.bad(() -> new Relief(t,List.of(new Relief.Party(0,1,0,4)),2,10));
    }

    static void check55() throws Exception {
        var r = new Relief(new Tides(new Coast("C???#?"),Map.of()),List.of(
                new Relief.Party(1,1,0,2),new Relief.Party(2,3,0,8),
                new Relief.Party(3,1,2,7),new Relief.Party(5,1,0,9)),2,9);
        assert r.status(0,0)==Relief.Status.ELIGIBLE && r.status(1,0)==Relief.Status.TOO_LARGE;
        assert r.status(2,0)==Relief.Status.TOO_LATE && r.status(3,0)==Relief.Status.CUT_OFF;
    }

    static void check56() throws Exception {
        var t = new Tides(new Coast("C??"),Map.of());
        var b = new Relief.Party(2,2,1,8);
        var r = new Relief(t,List.of(new Relief.Party(1,1,1,6),b),3,10);
        assert r.outing(0,List.of(0,1)).orElseThrow().end()==6;
        assert r.outing(1,List.of(0,1)).isEmpty();
        BoardTest.bad(() -> r.outing(0,List.of(0,0)));
        assert new Relief(t,r.parties,2,10).outing(0,List.of(0,1)).isEmpty();
    }

    static void check57() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,1,0,6)),1,6);
        var orders=List.of(List.of(0),List.of(1));
        assert r.play(orders).orElseThrow().end()==6;
        assert new Relief(r.tides,r.parties,1,5).play(orders).isEmpty();
        BoardTest.bad(() -> r.play(List.of(List.of(0),List.of(0))));
    }

    static void check58() throws Exception {
        var r = new Relief(new Tides(new Coast("C?"),Map.of()),List.of(new Relief.Party(1,2,1,5)),3,5);
        var run=r.outing(0,List.of(0)).orElseThrow();
        r.audit(new Relief.Plan(List.of(run)));
        var fake = new Relief.Run(0,run.stops(),run.back(),3);
        BoardTest.bad(() -> r.audit(new Relief.Plan(List.of(fake))));
        BoardTest.bad(() -> r.audit(new Relief.Plan(List.of(run,run))));
        var changed = new Relief.Run(0,List.of(new Relief.Stop(0,run.stops().get(0).path(),0)),run.back(),2);
        BoardTest.bad(() -> r.audit(new Relief.Plan(List.of(changed))));
    }

    static void check59() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,6),new Relief.Party(2,3,0,4)),3,4);
        assert r.singles(Relief.Order.FIRST_HOME).safe()==1;
        assert r.singles(Relief.Order.DUE).safe()==3 && r.singles(Relief.Order.LARGEST).safe()==3;
        for (var rule : Relief.Order.values()) r.audit(r.singles(rule));
    }

    static void check60() throws Exception {
        var r = new Relief(new Tides(new Coast("C??"),Map.of()),List.of(
                new Relief.Party(1,1,0,4),new Relief.Party(2,1,0,4)),2,4);
        assert r.pack().safe()==2 && r.pack().trips().size()==1;
        assert r.singles(Relief.Order.DUE).safe()==1;
        var tight = new Relief(r.tides,List.of(new Relief.Party(1,1,0,2),r.parties.get(1)),2,4);
        assert tight.pack().safe()==1;
        r.audit(r.pack());
    }
}
