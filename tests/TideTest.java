import java.util.*;

class TideTest {
    public static void main(String[] args) throws Exception {
        check47();
        check48();
        check49();
        check50();
        check51();
        check52();
    }

    static void check47() throws Exception {
        var w = new Tides.Window(6,5,2);
        assert w.delay(5)==0 && w.delay(6)==0 && w.delay(7)==4 && w.delay(4)==1;
        BoardTest.bad(() -> new Tides.Window(0,0,1));
        BoardTest.bad(() -> new Tides.Window(4,1,5));
    }

    static void check48() throws Exception {
        var c = new Coast("C3#");
        var w = new Tides.Window(6,5,1);
        var map = new HashMap<Integer,Tides.Window>();
        map.put(1,w);
        var t = new Tides(c,map);
        map.clear();
        assert t.arrival(0,1,0)==5 && t.arrival(0,1,3)==11;
        BoardTest.bad(() -> new Tides(c,Map.of(0,w)));
        BoardTest.bad(() -> new Tides(c,Map.of(2,w)));
    }

    static void check49() throws Exception {
        var t = new Tides(new Coast("C.?","..."),Map.of(1,new Tides.Window(10,8,1)));
        assert t.route(0,2,0).orElseThrow().end()==4;
        assert t.route(0,2,7).orElseThrow().end()==9;
        assert t.route(1,1,3).orElseThrow().legs().isEmpty();
        assert new Tides(new Coast("C#?"),Map.of()).route(0,2,0).isEmpty();
    }

    static void check50() throws Exception {
        var t = new Tides(new Coast("C?"),Map.of(1,new Tides.Window(6,5,1)));
        var r = t.route(0,1,0).orElseThrow();
        t.verify(r,0,1);
        assert t.waitTime(r)==4;
        BoardTest.bad(() -> t.verify(new Tides.Route(0,1,List.of(new Tides.Leg(0,1,0,1))),0,1));
    }

    static void check51() throws Exception {
        var t = new Tides(new Coast("C.?"),Map.of(1,new Tides.Window(5,1,1)));
        assert t.visit(2,0,1,6).isEmpty();
        assert t.visit(2,0,1,7).orElseThrow().home().end()==7;
    }

    static void check52() throws Exception {
        var t = new Tides(new Coast("C2?"),Map.of(1,new Tides.Window(7,6,2)));
        for (int end=0;end<=30;end++) {
            int last=-1;
            for (int i=0;i<=end;i++) if (t.visit(2,i,2,end).isPresent()) last=i;
            assert t.latest(2,2,end).orElse(-1)==last;
        }
    }
}
